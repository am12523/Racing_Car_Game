import assert from 'node:assert/strict';
import test from 'node:test';
import { CAR, ROAD, hit, laneX, newGame, openLanes, speedAt, step } from '../docs/game.js';

const seeded = s => () => (s = (s * 16807) % 2147483647) / 2147483647;

test('the car stays on the road', () => {
  const g = newGame();
  for (let i = 0; i < 300; i++) step(g, 1 / 60, -1, () => .99);
  assert.ok(g.x >= 0);
});

test('touching cars collide, neighbours do not', () => {
  const a = { x: laneX(1), y: 100 };
  assert.ok(hit(a, { x: laneX(1), y: 100 + CAR.height / 2 }));
  assert.ok(!hit(a, { x: laneX(2), y: 100 }));
  assert.ok(!hit(a, { x: laneX(1), y: 100 + CAR.height + 1 }));
});

test('one lane is always left open', () => {
  const near = [0, 1, 2].map(lane => ({ lane, y: 0 }));
  assert.deepEqual(openLanes(near), []);
  assert.deepEqual(openLanes(near.slice(0, 2)), [2, 3]);
});

test('letting go of the wheel puts the car in a lane', () => {
  const g = newGame();
  for (let i = 0; i < 40; i++) step(g, 1 / 60, 0, () => 0);
  assert.equal(g.x, laneX(2));
});

test('speed rises and levels off', () => {
  assert.equal(speedAt(0), 260);
  assert.ok(speedAt(5000) > speedAt(1000) && speedAt(1e9) <= 620);
});

test('the same drive at 30 and 120 frames a second covers the same distance', () => {
  const run = fps => { const g = newGame(); for (let i = 0; i < fps * 3; i++) { step(g, 1 / fps, 0, seeded(5)); g.over = false; } return g.distance; };
  assert.ok(Math.abs(run(30) - run(120)) / run(120) < .01);
});

test('the game can be survived: a driver that looks 1.5 seconds ahead lasts a minute', () => {
  const steerTo = (g, lane) => { const dx = laneX(lane) - g.x; return Math.abs(dx) < 4 ? 0 : Math.sign(dx); };
  const lasts = (g, lane) => {
    const c = { ...g, untilNext: 99, others: g.others.map(o => ({ ...o })) };
    let t = 0;
    while (t < 1.5 && !c.over) { step(c, .02, steerTo(c, lane)); t += .02; }
    return t;
  };
  for (let seed = 1; seed <= 8; seed++) {
    const g = newGame(), random = seeded(seed);
    let lane = 1;
    for (let i = 0; i < 60 * 60 && !g.over; i++) {
      if (i % 6 === 0) {
        const t = [...Array(ROAD.lanes).keys()].map(l => lasts(g, l) - .01 * Math.abs(l - lane));
        lane = t.indexOf(Math.max(...t));
      }
      step(g, 1 / 60, steerTo(g, lane), random);
    }
    assert.ok(!g.over, `crashed with seed ${seed} after ${g.passed} cars`);
  }
});

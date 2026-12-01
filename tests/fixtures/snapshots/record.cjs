// Stand-in for a Paparazzi record task: draws one PNG per entry in screens.json into
// src/test/snapshots/images/ (Paparazzi's layout and file naming).
const fs = require('fs');
const path = require('path');
const { need } = require(path.join(process.env.UI_DIFF_SCRIPTS, 'lib.cjs'));
const { PNG } = need('pngjs');
const out = 'app/src/test/snapshots/images';
fs.mkdirSync(out, { recursive: true });
for (const s of JSON.parse(fs.readFileSync('screens.json', 'utf8'))) {
  const png = new PNG({ width: 200, height: 300 });
  const bg = s.dark ? [17, 24, 39] : [255, 255, 255];
  for (let y = 0; y < 300; y++) for (let x = 0; x < 200; x++) {
    const btn = y >= 240 && y < 280 && x >= 20 && x < 180;
    const c = btn ? s.button : bg;
    const i = (y * 200 + x) * 4;
    png.data[i] = c[0]; png.data[i + 1] = c[1]; png.data[i + 2] = c[2]; png.data[i + 3] = 255;
  }
  fs.writeFileSync(path.join(out, `com.example.app_${s.name}.png`), PNG.sync.write(png));
}

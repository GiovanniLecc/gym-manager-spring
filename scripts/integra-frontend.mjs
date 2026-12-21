import { cp, mkdir, readdir, readFile, rm, writeFile } from 'node:fs/promises';
import { join, resolve } from 'node:path';
import { fileURLToPath } from 'node:url';

const progetto = fileURLToPath(new URL('../', import.meta.url));
const build = resolve(process.argv[2] ?? join(progetto, 'gym-app', 'dist', 'gym-app', 'browser'));
const destinazione = join(progetto, 'src', 'main', 'resources', 'static');
const apiOriginale = 'https://gym-manager-q5j2.onrender.com/';
const modifiche = new Map();

for (const nome of await readdir(build)) {
    if (!nome.endsWith('.js')) {
        continue;
    }

    const sorgente = await readFile(join(build, nome), 'utf8');
    if (sorgente.includes(apiOriginale)) {
        modifiche.set(nome, sorgente.replaceAll(apiOriginale, '/api/'));
    }
}

if (modifiche.size === 0) {
    throw new Error('URL originali di Gym Manager assenti dal build Angular.');
}

await readFile(join(build, 'index.html'));
await rm(destinazione, { recursive: true, force: true });
await mkdir(destinazione, { recursive: true });
await cp(build, destinazione, { recursive: true });

for (const [nome, contenuto] of modifiche) {
    await writeFile(join(destinazione, nome), contenuto);
}

console.log('Frontend Angular integrato in Spring Boot con API locali.');

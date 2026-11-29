package world;

import java.util.ArrayList;

import core.PvZ6;
import entities.zombies.Zombie;

public class ZombieSpawner {
    private static final int WAVE_INTERVAL = PvZ6.GAME_SPEED * 30; // 30 seconds between waves
    private static final int SPAWN_INTERVAL = PvZ6.GAME_SPEED * 2; // spawns zombies every second

    private final Lawn lawn;
    private final ArrayList<Zombie> zombies; // list of zombies to spawn, not the zombies currently on the lawn- for wave
    private int waveNumber = 1;
    private int zombiesRemainingInWave;
    private int waveCountdown;
    private int spawnCountdown;

    public ZombieSpawner(Lawn lawn, ArrayList<Zombie> zombies) {
        if (lawn == null || zombies == null) {
            throw new Error("lawn and zombies cannot be null");
        }
        this.lawn = lawn;
        this.zombies = zombies;
    }

    public void update() {
        if (zombiesRemainingInWave == 0) {
            if (waveCountdown > 0) {
                waveCountdown--;
                return;
            }
            zombiesRemainingInWave = waveNumber++;
            spawnCountdown = 0;
        }

        if (spawnCountdown > 0) {
            spawnCountdown--;
            return;
        }

        LawnSquare square = lawn.getRandomSquare();
        if (square == null) {
            spawnCountdown = SPAWN_INTERVAL;
            return;
        }

        zombies.add(new Zombie(lawn.getRightEdge(), square.getYPos() + PvZ6.LAWN_SIZE));
        zombiesRemainingInWave--;
        spawnCountdown = SPAWN_INTERVAL;
        if (zombiesRemainingInWave == 0) {
            waveCountdown = WAVE_INTERVAL;
        }
    }
}

package org.filedeleter;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.io.File;
import java.time.LocalTime;

public class Filedeleter extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("FileDeleterPlugin has been enabled.");

        // Start the task that checks the time and deletes the file
        new FileDeletionTask(this).runTaskTimer(this, 0, 20 * 60); // Check every minute
    }

    @Override
    public void onDisable() {
        getLogger().info("FileDeleterPlugin has been disabled.");
    }

    public static class FileDeletionTask extends BukkitRunnable {
        private final JavaPlugin plugin;
        private final String filePath = "plugins/CommandLimiter/CL.data"; // Path to the file to delete

        public FileDeletionTask(JavaPlugin plugin) {
            this.plugin = plugin;
        }


        @Override
        public void run() {
            // Get the current time
            LocalTime now = LocalTime.now();

            // Check if it's 23:00
            if (now.getHour() == 23 && now.getMinute() == 50) {
                File file = new File(filePath);
                if (file.exists()) {
                    if (file.delete()) {
                        plugin.getLogger().info("Successfully deleted the file: " + filePath);
                    } else {
                        plugin.getLogger().warning("Failed to delete the file: " + filePath);
                    }
                } else {
                    plugin.getLogger().info("The file does not exist: " + filePath);
                }
            }
        }
    }
}

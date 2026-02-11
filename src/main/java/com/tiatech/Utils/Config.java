// java
package com.tiatech.Utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

public final class Config {
    public static final class Reader {
        private static final String CONFIG_PATH = "/config.properties";
        private final Properties props = new Properties();

        public Reader() {
            try (InputStream in = getClass().getResourceAsStream(CONFIG_PATH)) {
                if (in == null) {
                    throw new IllegalStateException("Could not find " + CONFIG_PATH + " on classpath");
                }
                props.load(in);
            } catch (IOException e) {
                throw new RuntimeException("Failed to load config properties", e);
            }
        }

        public String get(String key) {
            return props.getProperty(key);
        }

        public String getOrDefault(String key, String defaultValue) {
            return props.getProperty(key, defaultValue);
        }

        public int getInt(String key, int defaultValue) {
            String v = props.getProperty(key);
            if (v == null || v.isBlank()) return defaultValue;
            try {
                return Integer.parseInt(v.trim());
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        }

        public boolean getBoolean(String key, boolean defaultValue) {
            String v = props.getProperty(key);
            if (v == null || v.isBlank()) return defaultValue;
            return Boolean.parseBoolean(v.trim());
        }

        public List<String> getChromeArgs() {
            String raw = props.getProperty("chrome.args", "");
            if (raw == null || raw.isBlank()) return Collections.emptyList();
            String[] parts = raw.split(",");
            List<String> result = new ArrayList<>();
            for (String p : parts) {
                if (p != null) {
                    String t = p.trim();
                    if (!t.isEmpty()) result.add(t);
                }
            }
            return result;
        }

        // convenience accessors for this project
        public String getBrowser() {
            return getOrDefault("browser", "chrome");
        }

        public String getBaseUrl() {
            return get("base.url");
        }

        public boolean isHeadless() {
            return getBoolean("headless", false);
        }

        public boolean isStartMaximized() {
            return getBoolean("start-maximized", true);
        }

        public int getImplicitWaitSeconds() {
            return getInt("implicit-wait", 5);
        }

        public int getPageLoadTimeoutSeconds() {
            return getInt("page-load-timeout", 30);
        }
    }
}

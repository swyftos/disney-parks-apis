package ch.qos.logback.classic.turbo;

import ch.qos.logback.classic.Level;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class MDCValueLevelPair {
    private Level level;
    private String value;

    public Level getLevel() {
        return this.level;
    }

    public String getValue() {
        return this.value;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public void setValue(String str) {
        this.value = str;
    }
}

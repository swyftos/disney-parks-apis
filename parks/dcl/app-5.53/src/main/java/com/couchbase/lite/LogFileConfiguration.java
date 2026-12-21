package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Deprecated
public final class LogFileConfiguration {
    private final String directory;
    private int maxRotateCount;
    private long maxSize;
    private final boolean readonly;
    private boolean usePlaintext;

    public LogFileConfiguration(String str) {
        this(str, null);
    }

    public LogFileConfiguration(LogFileConfiguration logFileConfiguration) {
        this(logFileConfiguration == null ? null : logFileConfiguration.getDirectory(), logFileConfiguration);
    }

    public LogFileConfiguration(String str, LogFileConfiguration logFileConfiguration) {
        this(str, logFileConfiguration, false);
    }

    LogFileConfiguration(String str, LogFileConfiguration logFileConfiguration, boolean z) {
        this(str, logFileConfiguration == null ? null : Long.valueOf(logFileConfiguration.maxSize), logFileConfiguration == null ? null : Integer.valueOf(logFileConfiguration.maxRotateCount), logFileConfiguration != null ? Boolean.valueOf(logFileConfiguration.usePlaintext) : null, z);
    }

    LogFileConfiguration(String str, Long l, Integer num, Boolean bool, boolean z) {
        this.directory = (String) Preconditions.assertNotNull(str, "directory");
        this.maxSize = l != null ? l.longValue() : 524288L;
        this.maxRotateCount = num != null ? num.intValue() : 1;
        this.usePlaintext = bool != null ? bool.booleanValue() : false;
        this.readonly = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogFileConfiguration)) {
            return false;
        }
        LogFileConfiguration logFileConfiguration = (LogFileConfiguration) obj;
        return this.maxSize == logFileConfiguration.maxSize && this.maxRotateCount == logFileConfiguration.maxRotateCount && this.usePlaintext == logFileConfiguration.usePlaintext && this.directory.equals(logFileConfiguration.directory);
    }

    public int hashCode() {
        return Objects.hash(this.directory);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LogFileConfig{");
        sb.append(this.readonly ? "" : "!");
        sb.append(this.usePlaintext ? "+" : "");
        sb.append(this.directory);
        sb.append(", ");
        sb.append(this.maxSize);
        sb.append(", ");
        sb.append(this.maxRotateCount);
        sb.append("}");
        return sb.toString();
    }

    public LogFileConfiguration setMaxSize(long j) {
        if (this.readonly) {
            throw new CouchbaseLiteError("LogFileConfiguration is readonly mode.");
        }
        this.maxSize = Preconditions.assertNotNegative(j, "max size");
        return this;
    }

    public LogFileConfiguration setMaxRotateCount(int i) {
        if (this.readonly) {
            throw new CouchbaseLiteError("LogFileConfiguration is readonly mode.");
        }
        this.maxRotateCount = Preconditions.assertNotNegative(i, "max rotation count");
        return this;
    }

    public LogFileConfiguration setUsePlaintext(boolean z) {
        if (this.readonly) {
            throw new CouchbaseLiteError("LogFileConfiguration is readonly mode.");
        }
        this.usePlaintext = z;
        return this;
    }

    public String getDirectory() {
        return this.directory;
    }

    public long getMaxSize() {
        return this.maxSize;
    }

    public int getMaxRotateCount() {
        return this.maxRotateCount;
    }

    public boolean usesPlaintext() {
        return this.usePlaintext;
    }
}

package com.couchbase.lite.logging;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.LogLevel;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.logging.AbstractLogSink;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.logging.LogSinksImpl;
import com.couchbase.lite.internal.utils.Preconditions;
import java.io.File;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class FileLogSink extends AbstractLogSink {
    private final String directory;
    private final long maxFileSize;
    private final int maxKeptFiles;
    private final boolean plainText;

    protected FileLogSink(Builder builder) {
        super(builder.level, LogDomain.ALL);
        String str = builder.directory;
        if (str == null) {
            throw new IllegalStateException("A file logger must specify a log file directory path");
        }
        this.directory = str;
        this.maxKeptFiles = builder.maxKeptFiles;
        this.maxFileSize = builder.maxFileSize;
        this.plainText = builder.plainText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileLogSink)) {
            return false;
        }
        FileLogSink fileLogSink = (FileLogSink) obj;
        return similar(fileLogSink) && similarLevels(fileLogSink) && similarDomains(fileLogSink);
    }

    public final String getDirectory() {
        return this.directory;
    }

    public final long getMaxFileSize() {
        return this.maxFileSize;
    }

    public final int getMaxKeptFiles() {
        return this.maxKeptFiles;
    }

    public final int hashCode() {
        return Objects.hash(getLevel(), this.directory, Integer.valueOf(this.maxKeptFiles), Long.valueOf(this.maxFileSize));
    }

    public final boolean isPlainText() {
        return this.plainText;
    }

    public final boolean similar(FileLogSink fileLogSink) {
        return fileLogSink != null && this.directory.equals(fileLogSink.directory) && this.maxKeptFiles == fileLogSink.maxKeptFiles && this.maxFileSize == fileLogSink.maxFileSize && this.plainText == fileLogSink.plainText;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FileLogSink{");
        boolean zIsLegacy = isLegacy();
        String str = C4Constants.LogDomain.DEFAULT;
        sb.append(zIsLegacy ? "!" : C4Constants.LogDomain.DEFAULT);
        if (this.plainText) {
            str = "+";
        }
        sb.append(str);
        sb.append(AbstractLogSink.listDomains(getDomains()));
        sb.append("@");
        sb.append(getLevel());
        sb.append(": ");
        sb.append(this.directory);
        sb.append(", ");
        sb.append(this.maxFileSize);
        sb.append(", ");
        sb.append(this.maxKeptFiles);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.couchbase.lite.internal.logging.AbstractLogSink
    protected void writeLog(LogLevel logLevel, LogDomain logDomain, String str) {
        LogSinksImpl.logToCore(logLevel, logDomain, str);
    }

    public static final class Builder {
        private String directory;
        private LogLevel level;
        private long maxFileSize;
        private int maxKeptFiles;
        private boolean plainText;

        public Builder() {
            this.level = LogLevel.WARNING;
            this.maxKeptFiles = 2;
            this.maxFileSize = 524288L;
            this.plainText = false;
        }

        public FileLogSink build() {
            return new FileLogSink(this);
        }

        public String getDirectory() {
            return this.directory;
        }

        public LogLevel getLevel() {
            return this.level;
        }

        public long getMaxFileSize() {
            return this.maxFileSize;
        }

        public int getMaxKeptFiles() {
            return this.maxKeptFiles;
        }

        public boolean isPlainText() {
            return this.plainText;
        }

        public Builder setDirectory(String str) {
            String strAssertNotEmpty = Preconditions.assertNotEmpty(str, "directory");
            File file = new File(strAssertNotEmpty);
            if (file.exists()) {
                if (!file.isDirectory()) {
                    Log.w(LogDomain.DATABASE, file.getAbsolutePath() + " is not a directory");
                }
            } else if (!file.mkdirs()) {
                Log.w(LogDomain.DATABASE, "Cannot create log directory: " + file.getAbsolutePath());
            }
            if (!file.canWrite()) {
                Log.w(LogDomain.DATABASE, file.getAbsolutePath() + " is not writable");
            }
            this.directory = strAssertNotEmpty;
            return this;
        }

        public Builder setLevel(LogLevel logLevel) {
            this.level = (LogLevel) Preconditions.assertNotNull(logLevel, "log level");
            return this;
        }

        public Builder setMaxFileSize(long j) {
            this.maxFileSize = Preconditions.assertNotNegative(j, "max file size");
            return this;
        }

        public Builder setMaxKeptFiles(int i) {
            this.maxKeptFiles = Preconditions.assertNotNegative(i, "max kept files");
            return this;
        }

        public Builder setPlainText(boolean z) {
            this.plainText = z;
            return this;
        }

        public String toString() {
            return "FileLogger.Builder{" + this.directory + ", " + this.level + ", " + this.maxFileSize + ", " + this.maxKeptFiles + "}";
        }

        public Builder(Builder builder) {
            this.level = LogLevel.WARNING;
            this.maxKeptFiles = 2;
            this.maxFileSize = 524288L;
            this.plainText = false;
            this.directory = builder.directory;
            this.level = builder.getLevel();
            this.maxKeptFiles = builder.maxKeptFiles;
            this.maxFileSize = builder.maxFileSize;
            this.plainText = builder.plainText;
        }

        public Builder(FileLogSink fileLogSink) {
            this.level = LogLevel.WARNING;
            this.maxKeptFiles = 2;
            this.maxFileSize = 524288L;
            this.plainText = false;
            this.directory = fileLogSink.directory;
            this.level = fileLogSink.getLevel();
            this.maxKeptFiles = fileLogSink.maxKeptFiles;
            this.maxFileSize = fileLogSink.maxFileSize;
            this.plainText = fileLogSink.plainText;
        }
    }
}

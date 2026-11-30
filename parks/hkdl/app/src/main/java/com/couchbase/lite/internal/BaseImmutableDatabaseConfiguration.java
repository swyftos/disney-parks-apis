package com.couchbase.lite.internal;

import com.couchbase.lite.DatabaseConfiguration;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class BaseImmutableDatabaseConfiguration {
    private final String dbDir;
    private final boolean fullSync;
    private final boolean mmapEnabled;

    protected BaseImmutableDatabaseConfiguration(DatabaseConfiguration databaseConfiguration) {
        String directory = databaseConfiguration == null ? null : databaseConfiguration.getDirectory();
        this.dbDir = directory == null ? CouchbaseLiteInternal.getDefaultDbDirPath() : directory;
        this.fullSync = databaseConfiguration == null ? false : databaseConfiguration.isFullSync();
        this.mmapEnabled = databaseConfiguration == null ? true : databaseConfiguration.isMMapEnabled();
    }

    public final String getDirectory() {
        return this.dbDir;
    }

    public final boolean isFullSync() {
        return this.fullSync;
    }

    public final boolean isMMapEnabled() {
        return this.mmapEnabled;
    }
}

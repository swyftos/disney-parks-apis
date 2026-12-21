package com.couchbase.lite.internal;

import com.couchbase.lite.DatabaseConfiguration;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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

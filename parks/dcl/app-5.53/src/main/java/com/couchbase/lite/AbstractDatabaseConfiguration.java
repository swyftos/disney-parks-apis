package com.couchbase.lite;

import com.couchbase.lite.internal.BaseImmutableDatabaseConfiguration;
import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.utils.FileUtils;
import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
abstract class AbstractDatabaseConfiguration {
    private String dbDirectory;
    private boolean fullSync;
    private boolean mmapEnabled;

    protected abstract DatabaseConfiguration getDatabaseConfiguration();

    protected AbstractDatabaseConfiguration() {
        this(null, false, true);
    }

    protected AbstractDatabaseConfiguration(AbstractDatabaseConfiguration abstractDatabaseConfiguration) {
        this(abstractDatabaseConfiguration == null ? null : abstractDatabaseConfiguration.getDirectory(), abstractDatabaseConfiguration == null ? false : abstractDatabaseConfiguration.isFullSync(), abstractDatabaseConfiguration == null ? true : abstractDatabaseConfiguration.isMMapEnabled());
    }

    protected AbstractDatabaseConfiguration(BaseImmutableDatabaseConfiguration baseImmutableDatabaseConfiguration) {
        this(baseImmutableDatabaseConfiguration.getDirectory(), baseImmutableDatabaseConfiguration.isFullSync(), baseImmutableDatabaseConfiguration.isMMapEnabled());
    }

    private AbstractDatabaseConfiguration(String str, boolean z, boolean z2) {
        CouchbaseLiteInternal.requireInit("Cannot create database configuration");
        this.dbDirectory = str == null ? CouchbaseLiteInternal.getDefaultDbDirPath() : str;
        this.fullSync = z;
        this.mmapEnabled = z2;
    }

    public DatabaseConfiguration setDirectory(String str) {
        Preconditions.assertNotNull(str, "directory");
        this.dbDirectory = FileUtils.verifyDir(str).getAbsolutePath();
        return getDatabaseConfiguration();
    }

    public String getDirectory() {
        return this.dbDirectory;
    }

    public DatabaseConfiguration setFullSync(boolean z) {
        this.fullSync = z;
        return getDatabaseConfiguration();
    }

    public boolean isFullSync() {
        return this.fullSync;
    }

    public DatabaseConfiguration setMMapEnabled(boolean z) {
        this.mmapEnabled = z;
        return getDatabaseConfiguration();
    }

    public boolean isMMapEnabled() {
        return this.mmapEnabled;
    }
}

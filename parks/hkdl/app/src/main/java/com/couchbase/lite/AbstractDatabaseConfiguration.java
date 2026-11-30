package com.couchbase.lite;

import com.couchbase.lite.internal.BaseImmutableDatabaseConfiguration;
import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.utils.FileUtils;
import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
abstract class AbstractDatabaseConfiguration {
    private String dbDirectory;
    private boolean fullSync;
    private boolean mmapEnabled;

    protected AbstractDatabaseConfiguration() {
        this(null, false, true);
    }

    protected abstract DatabaseConfiguration getDatabaseConfiguration();

    public String getDirectory() {
        return this.dbDirectory;
    }

    public boolean isFullSync() {
        return this.fullSync;
    }

    public boolean isMMapEnabled() {
        return this.mmapEnabled;
    }

    public DatabaseConfiguration setDirectory(String str) {
        Preconditions.assertNotNull(str, "directory");
        this.dbDirectory = FileUtils.verifyDir(str).getAbsolutePath();
        return getDatabaseConfiguration();
    }

    public DatabaseConfiguration setFullSync(boolean z) {
        this.fullSync = z;
        return getDatabaseConfiguration();
    }

    public DatabaseConfiguration setMMapEnabled(boolean z) {
        this.mmapEnabled = z;
        return getDatabaseConfiguration();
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
}

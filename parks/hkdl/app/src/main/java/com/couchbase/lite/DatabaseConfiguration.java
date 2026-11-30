package com.couchbase.lite;

import com.couchbase.lite.internal.ImmutableDatabaseConfiguration;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class DatabaseConfiguration extends AbstractDatabaseConfiguration {
    private EncryptionKey encryptionKey;

    public DatabaseConfiguration() {
    }

    @Override // com.couchbase.lite.AbstractDatabaseConfiguration
    protected DatabaseConfiguration getDatabaseConfiguration() {
        return this;
    }

    @Override // com.couchbase.lite.AbstractDatabaseConfiguration
    public /* bridge */ /* synthetic */ String getDirectory() {
        return super.getDirectory();
    }

    public EncryptionKey getEncryptionKey() {
        return this.encryptionKey;
    }

    @Override // com.couchbase.lite.AbstractDatabaseConfiguration
    public /* bridge */ /* synthetic */ boolean isFullSync() {
        return super.isFullSync();
    }

    @Override // com.couchbase.lite.AbstractDatabaseConfiguration
    public /* bridge */ /* synthetic */ boolean isMMapEnabled() {
        return super.isMMapEnabled();
    }

    @Override // com.couchbase.lite.AbstractDatabaseConfiguration
    public /* bridge */ /* synthetic */ DatabaseConfiguration setDirectory(String str) {
        return super.setDirectory(str);
    }

    public DatabaseConfiguration setEncryptionKey(EncryptionKey encryptionKey) {
        this.encryptionKey = encryptionKey;
        return this;
    }

    @Override // com.couchbase.lite.AbstractDatabaseConfiguration
    public /* bridge */ /* synthetic */ DatabaseConfiguration setFullSync(boolean z) {
        return super.setFullSync(z);
    }

    @Override // com.couchbase.lite.AbstractDatabaseConfiguration
    public /* bridge */ /* synthetic */ DatabaseConfiguration setMMapEnabled(boolean z) {
        return super.setMMapEnabled(z);
    }

    public DatabaseConfiguration(DatabaseConfiguration databaseConfiguration) {
        super(databaseConfiguration);
        this.encryptionKey = databaseConfiguration == null ? null : databaseConfiguration.encryptionKey;
    }

    DatabaseConfiguration(ImmutableDatabaseConfiguration immutableDatabaseConfiguration) {
        super(immutableDatabaseConfiguration);
        this.encryptionKey = immutableDatabaseConfiguration == null ? null : immutableDatabaseConfiguration.getEncryptionKey();
    }
}

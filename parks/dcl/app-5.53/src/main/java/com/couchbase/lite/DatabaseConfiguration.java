package com.couchbase.lite;

import com.couchbase.lite.internal.ImmutableDatabaseConfiguration;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DatabaseConfiguration extends AbstractDatabaseConfiguration {
    private EncryptionKey encryptionKey;

    @Override // com.couchbase.lite.AbstractDatabaseConfiguration
    protected DatabaseConfiguration getDatabaseConfiguration() {
        return this;
    }

    @Override // com.couchbase.lite.AbstractDatabaseConfiguration
    public /* bridge */ /* synthetic */ String getDirectory() {
        return super.getDirectory();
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

    @Override // com.couchbase.lite.AbstractDatabaseConfiguration
    public /* bridge */ /* synthetic */ DatabaseConfiguration setFullSync(boolean z) {
        return super.setFullSync(z);
    }

    @Override // com.couchbase.lite.AbstractDatabaseConfiguration
    public /* bridge */ /* synthetic */ DatabaseConfiguration setMMapEnabled(boolean z) {
        return super.setMMapEnabled(z);
    }

    public DatabaseConfiguration() {
    }

    public DatabaseConfiguration(DatabaseConfiguration databaseConfiguration) {
        super(databaseConfiguration);
        this.encryptionKey = databaseConfiguration == null ? null : databaseConfiguration.encryptionKey;
    }

    DatabaseConfiguration(ImmutableDatabaseConfiguration immutableDatabaseConfiguration) {
        super(immutableDatabaseConfiguration);
        this.encryptionKey = immutableDatabaseConfiguration == null ? null : immutableDatabaseConfiguration.getEncryptionKey();
    }

    public DatabaseConfiguration setEncryptionKey(EncryptionKey encryptionKey) {
        this.encryptionKey = encryptionKey;
        return this;
    }

    public EncryptionKey getEncryptionKey() {
        return this.encryptionKey;
    }
}

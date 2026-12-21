package com.couchbase.lite.internal;

import com.couchbase.lite.DatabaseConfiguration;
import com.couchbase.lite.EncryptionKey;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ImmutableDatabaseConfiguration extends BaseImmutableDatabaseConfiguration {
    private final EncryptionKey encryptionKey;

    public ImmutableDatabaseConfiguration(DatabaseConfiguration databaseConfiguration) {
        super(databaseConfiguration);
        this.encryptionKey = databaseConfiguration == null ? null : databaseConfiguration.getEncryptionKey();
    }

    public EncryptionKey getEncryptionKey() {
        return this.encryptionKey;
    }
}

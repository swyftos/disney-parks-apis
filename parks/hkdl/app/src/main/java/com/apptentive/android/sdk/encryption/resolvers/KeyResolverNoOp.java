package com.apptentive.android.sdk.encryption.resolvers;

import android.content.Context;
import com.apptentive.android.sdk.encryption.EncryptionKey;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class KeyResolverNoOp implements KeyResolver {
    KeyResolverNoOp() {
    }

    @Override // com.apptentive.android.sdk.encryption.resolvers.KeyResolver
    public EncryptionKey resolveKey(Context context, String str) {
        return EncryptionKey.NULL;
    }
}

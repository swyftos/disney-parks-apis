package com.apptentive.android.sdk.encryption.resolvers;

import android.content.Context;
import com.apptentive.android.sdk.encryption.EncryptionKey;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public interface KeyResolver {
    EncryptionKey resolveKey(Context context, String str) throws Exception;
}

package com.apptentive.android.sdk.encryption.resolvers;

import android.content.Context;
import com.apptentive.android.sdk.encryption.EncryptionKey;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public interface KeyResolver {
    EncryptionKey resolveKey(Context context, String str) throws Exception;
}

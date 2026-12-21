package com.disney.id.android.crypto;

import com.couchbase.lite.internal.core.C4Constants;
import java.security.GeneralSecurityException;
import kotlin.Metadata;

/* JADX INFO: compiled from: Crypto.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/disney/id/android/crypto/Crypto;", "", "", "plainBytes", "encrypt", "([B)[B", "cipherBytes", "decrypt", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface Crypto {
    byte[] decrypt(byte[] cipherBytes) throws GeneralSecurityException;

    byte[] encrypt(byte[] plainBytes) throws GeneralSecurityException;
}

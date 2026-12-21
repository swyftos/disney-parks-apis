package com.disney.id.android.crypto;

import android.content.Context;
import android.content.SharedPreferences;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.logging.Logger;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: BasicCrypto.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\"\u0010\u0012\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/crypto/BasicCrypto;", "Lcom/disney/id/android/crypto/Crypto;", "Landroid/content/Context;", "context", "", "entity", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "isAvailable", "()Z", "", "plainBytes", "encrypt", "([B)[B", "cipherBytes", "decrypt", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/crypto/AesCbcWithIntegrity$SecretKeys;", "keys", "Lcom/disney/id/android/crypto/AesCbcWithIntegrity$SecretKeys;", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BasicCrypto implements Crypto {
    private static final String TAG = BasicCrypto.class.getSimpleName();
    private AesCbcWithIntegrity.SecretKeys keys;

    @Inject
    public Logger logger;

    public BasicCrypto(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "entity");
        OneIDDagger.getComponent().inject(this);
        if (str.length() == 0) {
            throw new IllegalArgumentException("Entity must be a non-blank value");
        }
        if (str.length() > 100 || !new Regex("^[a-zA-Z0-9_.\\-]+$").matches(str)) {
            throw new IllegalArgumentException("Entity must be 100 characters or less and contain only letters, numbers, underscore, hyphen, or period.");
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("bc_keys_" + str, 0);
        if (sharedPreferences.contains("key")) {
            try {
                this.keys = AesCbcWithIntegrity.keys(sharedPreferences.getString("key", ""));
            } catch (IllegalArgumentException e) {
                Logger logger$OneID_release = getLogger$OneID_release();
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                logger$OneID_release.e(str2, "Unable to recreate keys.  Generating new keys.", e);
            }
        }
        if (this.keys == null) {
            try {
                this.keys = AesCbcWithIntegrity.generateKey();
                sharedPreferences.edit().putString("key", AesCbcWithIntegrity.keyString(this.keys)).apply();
            } catch (GeneralSecurityException unused) {
                Logger logger$OneID_release2 = getLogger$OneID_release();
                String str3 = TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                Logger.DefaultImpls.e$default(logger$OneID_release2, str3, "Unable to generate keys.  Disable crypto.", null, 4, null);
            }
        }
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public boolean isAvailable() {
        return this.keys != null;
    }

    @Override // com.disney.id.android.crypto.Crypto
    public byte[] encrypt(byte[] plainBytes) throws GeneralSecurityException {
        Intrinsics.checkNotNullParameter(plainBytes, "plainBytes");
        AesCbcWithIntegrity.SecretKeys secretKeys = this.keys;
        if (secretKeys == null) {
            return null;
        }
        String string = AesCbcWithIntegrity.encrypt(plainBytes, secretKeys).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Charset charsetForName = Charset.forName("UTF8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        byte[] bytes = string.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    @Override // com.disney.id.android.crypto.Crypto
    public byte[] decrypt(byte[] cipherBytes) throws GeneralSecurityException {
        Intrinsics.checkNotNullParameter(cipherBytes, "cipherBytes");
        if (this.keys == null) {
            return null;
        }
        Charset charsetForName = Charset.forName("UTF8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        return AesCbcWithIntegrity.decrypt(new AesCbcWithIntegrity.CipherTextIvMac(new String(cipherBytes, charsetForName)), this.keys);
    }
}

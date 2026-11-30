package com.disney.id.android.core.migration.crypto;

import android.content.Context;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.dependencyinjection.DIDagger;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: BasicCrypto.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0013H\u0016R\u001e\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/core/migration/crypto/BasicCrypto;", "Lcom/disney/id/android/core/migration/crypto/Crypto;", "context", "Landroid/content/Context;", "entity", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "keys", "Lcom/disney/id/android/core/migration/crypto/AesCbcWithIntegrity$SecretKeys;", "isAvailable", "", "encrypt", "", "plainBytes", "decrypt", "cipherBytes", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class BasicCrypto implements Crypto {
    public static final String KEY_STORAGE_FILE_PREFIX = "bc_keys_";
    public static final String KEY_STORAGE_KEY = "key";
    private AesCbcWithIntegrity.SecretKeys keys;

    @Inject
    public Stumper stumper;
    public static final int $stable = 8;
    private static final String TAG = "BasicCrypto";

    public BasicCrypto(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "entity");
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        String str2 = str;
        if (str2.length() == 0) {
            throw new IllegalArgumentException("Entity must be a non-blank value");
        }
        if (str.length() > 100 || !new Regex("^[a-zA-Z0-9_.\\-]+$").matches(str2)) {
            throw new IllegalArgumentException("Entity must be 100 characters or less and contain only letters, numbers, underscore, hyphen, or period.");
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("bc_keys_" + str, 0);
        if (sharedPreferences.contains("key")) {
            try {
                this.keys = AesCbcWithIntegrity.keys(sharedPreferences.getString("key", ""));
            } catch (IllegalArgumentException e) {
                Stumper stumper$IdentitySDK_release = getStumper$IdentitySDK_release();
                String str3 = TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                Stumper.e$default(stumper$IdentitySDK_release, str3, "Unable to recreate keys.  Generating new keys.", null, e, 4, null);
            }
        }
        if (this.keys == null) {
            try {
                this.keys = AesCbcWithIntegrity.generateKey();
                sharedPreferences.edit().putString("key", AesCbcWithIntegrity.keyString(this.keys)).apply();
            } catch (GeneralSecurityException unused) {
                Stumper stumper$IdentitySDK_release2 = getStumper$IdentitySDK_release();
                String str4 = TAG;
                Intrinsics.checkNotNullExpressionValue(str4, "TAG");
                Stumper.e$default(stumper$IdentitySDK_release2, str4, "Unable to generate keys.  Disable crypto.", null, null, 12, null);
            }
        }
    }

    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    @Override // com.disney.id.android.core.migration.crypto.Crypto
    public boolean isAvailable() {
        return this.keys != null;
    }

    @Override // com.disney.id.android.core.migration.crypto.Crypto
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

    @Override // com.disney.id.android.core.migration.crypto.Crypto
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

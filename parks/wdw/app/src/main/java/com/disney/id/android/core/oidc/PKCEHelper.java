package com.disney.id.android.core.oidc;

import android.util.Base64;
import com.couchbase.lite.internal.core.C4Constants;
import java.security.MessageDigest;
import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002J\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/id/android/core/oidc/PKCEHelper;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "CODE_VERIFIER_LENGTH", C4Constants.LogDomain.DEFAULT, "CODE_VERIFIER_CHARSET", C4Constants.LogDomain.DEFAULT, "generateCodeVerifier", "generateCodeChallenge", "codeVerifier", "generatePKCEPair", "Lkotlin/Pair;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PKCEHelper {
    public static final int $stable = 0;

    @NotNull
    private static final String CODE_VERIFIER_CHARSET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-._~";
    private static final int CODE_VERIFIER_LENGTH = 64;

    @NotNull
    public static final PKCEHelper INSTANCE = new PKCEHelper();

    private PKCEHelper() {
    }

    private final String generateCodeChallenge(String codeVerifier) {
        byte[] bytes = codeVerifier.getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(bytes), 11);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    private final String generateCodeVerifier() {
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb = new StringBuilder(64);
        for (int i = 0; i < 64; i++) {
            sb.append(CODE_VERIFIER_CHARSET.charAt(secureRandom.nextInt(66)));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final Pair<String, String> generatePKCEPair() {
        String strGenerateCodeVerifier = generateCodeVerifier();
        return new Pair<>(strGenerateCodeVerifier, generateCodeChallenge(strGenerateCodeVerifier));
    }
}

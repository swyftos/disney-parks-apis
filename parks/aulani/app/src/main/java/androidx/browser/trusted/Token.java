package androidx.browser.trusted;

import android.content.pm.PackageManager;
import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class Token {
    private static final String TAG = "Token";
    private final TokenContents mContents;

    public static Token create(String r2, PackageManager r3) {
        List<byte[]> r4 = PackageIdentityUtils.getFingerprintsForPackage(r2, r3);
        if (r4 != null) goto L10;
        return null;
    L10:
        return new Token(TokenContents.create(r2, r4));
    L7:
        e = move-exception;
        Log.e(TAG, "Exception when creating token.", e);
        return null;
    }

    public static Token deserialize(byte[] r1) {
        return new Token(TokenContents.deserialize(r1));
    }

    private Token(TokenContents r1) {
        this.mContents = r1;
    }

    public byte[] serialize() {
        return this.mContents.serialize();
    }

    public boolean matches(String r1, PackageManager r2) {
        return PackageIdentityUtils.packageMatchesToken(r1, r2, this.mContents);
    }
}

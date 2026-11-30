package androidx.browser.trusted;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.util.Log;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class PackageIdentityUtils {
    private static final String TAG = "PackageIdentity";

    static class Api28Implementation implements SignaturesCompat {
        Api28Implementation() {
        }

        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        public List<byte[]> getFingerprintsForPackage(String r3, PackageManager r4) throws PackageManager.NameNotFoundException {
            PackageInfo r2 = r4.getPackageInfo(r3, 134217728);
            ArrayList r5 = new ArrayList();
            SigningInfo r6 = r2.signingInfo;
            int r0 = 0;
            if (r6.hasMultipleSigners() == false) goto L8;
            Signature[] r7 = r6.getApkContentsSigners();
            int r8 = r7.length;
        L5:
            if (r0 >= r8) goto L7;
            r5.add(PackageIdentityUtils.getCertificateSHA256Fingerprint(r7[r0]));
            r0 = r0 + 1;
            goto L5
        L7:
            return r5;
        L8:
            r5.add(PackageIdentityUtils.getCertificateSHA256Fingerprint(r6.getSigningCertificateHistory()[0]));
            return r5;
        }

        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        public boolean packageMatchesToken(String r4, PackageManager r5, TokenContents r6) throws PackageManager.NameNotFoundException, IOException {
            if (r6.getPackageName().equals(r4) == true) goto L5;
            return false;
        L5:
            List<byte[]> r3 = getFingerprintsForPackage(r4, r5);
            if (r3 != null) goto L9;
            return false;
        L9:
            if (r3.size() != 1) goto L13;
            return r5.hasSigningCertificate(r4, r6.getFingerprint(0), 1);
        L13:
            return r6.equals(TokenContents.create(r4, r3));
        }
    }

    static class Pre28Implementation implements SignaturesCompat {
        Pre28Implementation() {
        }

        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        public List<byte[]> getFingerprintsForPackage(String r3, PackageManager r4) throws PackageManager.NameNotFoundException {
            PackageInfo r2 = r4.getPackageInfo(r3, 64);
            ArrayList r5 = new ArrayList(r2.signatures.length);
            Signature[] r6 = r2.signatures;
            int r7 = r6.length;
            int r0 = 0;
        L3:
            if (r0 >= r7) goto L9;
            byte[] r1 = PackageIdentityUtils.getCertificateSHA256Fingerprint(r6[r0]);
            if (r1 == null) goto L6;
            r5.add(r1);
            r0 = r0 + 1;
            goto L3
        L6:
            return null;
        L9:
            return r5;
        }

        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        public boolean packageMatchesToken(String r3, PackageManager r4, TokenContents r5) throws IOException, PackageManager.NameNotFoundException {
            if (r3.equals(r5.getPackageName()) == true) goto L5;
            return false;
        L5:
            List<byte[]> r2 = getFingerprintsForPackage(r3, r4);
            if (r2 != null) goto L9;
            return false;
        L9:
            return r5.equals(TokenContents.create(r3, r2));
        }
    }

    interface SignaturesCompat {
        List<byte[]> getFingerprintsForPackage(String r1, PackageManager r2) throws PackageManager.NameNotFoundException;

        boolean packageMatchesToken(String r1, PackageManager r2, TokenContents r3) throws IOException, PackageManager.NameNotFoundException;
    }

    private PackageIdentityUtils() {
    }

    static List<byte[]> getFingerprintsForPackage(String r1, PackageManager r2) {
        return getImpl().getFingerprintsForPackage(r1, r2);
    L4:
        e = move-exception;
        Log.e(TAG, "Could not get fingerprint for package.", e);
        return null;
    }

    static boolean packageMatchesToken(String r1, PackageManager r2, TokenContents r3) {
        return getImpl().packageMatchesToken(r1, r2, r3);
    L4:
        e = move-exception;
        Log.e(TAG, "Could not check if package matches token.", e);
        return false;
    }

    private static SignaturesCompat getImpl() {
        return new Api28Implementation();
    }

    static byte[] getCertificateSHA256Fingerprint(Signature r1) {
        return MessageDigest.getInstance("SHA256").digest(r1.toByteArray());
    L4:
        return null;
    }
}

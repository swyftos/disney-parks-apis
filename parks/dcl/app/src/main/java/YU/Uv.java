package YU;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import kotlin.UByte;

/* JADX INFO: loaded from: classes.dex */
public class Uv {
    static String AdVlTM;

    static {
        AGc(false);
    }

    public static /* synthetic */ void AGc(boolean z) {
        if (z) {
            AGc(false);
        }
        AdVlTM = CircleProgressBar.zw("JM^");
    }

    public static List<String> getApplicationSignature(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            SigningInfo signingInfo = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo;
            int i = 0;
            if (signingInfo.hasMultipleSigners()) {
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                int length = apkContentsSigners.length;
                while (i < length) {
                    arrayList.add(getSignatureHash(apkContentsSigners[i]));
                    i++;
                }
            } else {
                Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                int length2 = signingCertificateHistory.length;
                while (i < length2) {
                    arrayList.add(getSignatureHash(signingCertificateHistory[i]));
                    i++;
                }
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return new ArrayList();
        }
    }

    public static String getSignatureHash(Signature signature) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(AdVlTM);
        messageDigest.update(signature.toByteArray());
        return vETjRd(messageDigest.digest());
    }

    private static String vETjRd(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & UByte.MAX_VALUE);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }
}

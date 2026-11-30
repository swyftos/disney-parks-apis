package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.File;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iw1 implements yd1 {
    public final yd1 a;

    public iw1(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        boolean z;
        a7 a7Var = (a7) this.a.get();
        vc0.j(a7Var, Constants.userAgentKey);
        p66 p66Var = fd.c;
        byte[] bArrF = p66Var.f("Fjwy5FwKzUJPoi8Ekv9aEQ==");
        byte[] bArr = new byte[Cipher.getInstance("AES/CBC/PKCS5Padding").getBlockSize()];
        ((SecureRandom) cz0.a.getValue()).nextBytes(bArr);
        jn2 jn2Var = jn2.b;
        dc2 dc2VarY = im2.y();
        String str = a7Var.b.a;
        dc2VarY.c();
        im2.s((im2) dc2VarY.b, str);
        String string = a7Var.toString();
        dc2VarY.c();
        im2.v((im2) dc2VarY.b, string);
        String str2 = a7Var.b.b;
        dc2VarY.c();
        im2.w((im2) dc2VarY.b, str2);
        String str3 = (String) jn2Var.a();
        dc2VarY.c();
        im2.u((im2) dc2VarY.b, str3);
        String[] strArr = {"/data/local/bin/su", "/data/local/xbin/su", "/data/local/su", "/sbin/su", "/su/bin/su", "/system/app/Superuser.apk", "/system/bin/failsafe/su", "/system/bin/su", "/system/sd/xbin/su", "/system/xbin/su"};
        int i = 0;
        while (true) {
            if (i >= 10) {
                z = false;
                break;
            }
            if (new File(strArr[i]).exists()) {
                z = true;
                break;
            }
            i++;
        }
        dc2VarY.c();
        im2.t((im2) dc2VarY.b, z);
        try {
            byte[] bArrE = ((im2) dc2VarY.a()).e();
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            vc0.i(cipher, "getInstance(\"AES/CBC/PKC…ding\" /*transformation*/)");
            cipher.init(1, new SecretKeySpec(bArrF, "AES"), new IvParameterSpec(bArr));
            byte[] bArrDoFinal = cipher.doFinal(bArrE);
            vc0.i(bArrDoFinal, "cipher.doFinal(data)");
            String strC = p66Var.c(az2.d(bArr, bArrDoFinal));
            fu0.a.a("AbuseMonitoring", "Generated abuse monitoring evidence data:\n" + strC, new Object[0]);
            return strC;
        } catch (IllegalArgumentException e) {
            fu0.a.d("AbuseMonitoring", e, "Failed to initialize abuse monitoring evidence encryption, returning null", new Object[0]);
            return null;
        } catch (IndexOutOfBoundsException e2) {
            fu0.a.d("AbuseMonitoring", e2, "Failed to base64 encode abuse monitoring evidence, returning null", new Object[0]);
            return null;
        } catch (GeneralSecurityException e3) {
            fu0.a.d("AbuseMonitoring", e3, "Failed to encrypt abuse monitoring evidence, returning null", new Object[0]);
            return null;
        }
    }
}

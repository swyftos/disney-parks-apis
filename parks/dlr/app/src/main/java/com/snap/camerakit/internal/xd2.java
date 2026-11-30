package com.snap.camerakit.internal;

import io.jsonwebtoken.JwtParser;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class xd2 {
    public static final boolean a(String str, String str2, String str3) throws SignatureException {
        if (str == null) {
            return false;
        }
        String str4 = "Signature provided for [" + str3 + "] has failed verification: " + str;
        try {
            Signature signature = Signature.getInstance("SHA256withECDSA");
            p66 p66Var = fd.c;
            signature.initVerify(KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(p66Var.f("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE2CsIOH7Hf7Kz/w0TIwl3N4gwZ6nBairdCVE5pMh1lyaERCMxQtw+7uW8ahOH9TvgTNQevqKwkxOAPYTHrXxUaw=="))));
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(JwtParser.SEPARATOR_CHAR);
            String strReplace = str3.replace(JwtParser.SEPARATOR_CHAR, '_');
            vc0.i(strReplace, "this as java.lang.String…replace(oldChar, newChar)");
            sb.append(strReplace);
            String string = sb.toString();
            Charset charset = ox0.b;
            vc0.i(charset, "UTF_8");
            byte[] bytes = string.getBytes(charset);
            vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
            signature.update(bytes);
            if (signature.verify(p66Var.f(str))) {
                return true;
            }
            throw new SignatureException(str4);
        } catch (Exception e) {
            fu0.a.d("ApplicationInfo", e, "Failure while verifying signature [" + str + "] for property: " + str3, new Object[0]);
            throw new SignatureException(str4, e);
        }
    }
}

package o90;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes30.dex */
public class d {
    private final byte[] key;

    public d(String str) {
        this.key = rb0.b.b().c(str.replace('-', '+').replace('_', '/'));
    }

    public String a(String str) throws NoSuchAlgorithmException, InvalidKeyException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.key, "HmacSHA1");
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(secretKeySpec);
        return (str + "&signature=" + rb0.b.b().f(mac.doFinal(str.getBytes())).replace('+', '-').replace('/', '_')).substring(1);
    }
}

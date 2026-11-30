package ug;

import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface f {
    public static final Charset a = Charset.forName("UTF-8");

    void a(MessageDigest messageDigest);

    boolean equals(Object obj);

    int hashCode();
}

package com.apptentive.android.sdk.encryption;

import com.apptentive.android.sdk.util.StringUtils;
import java.security.Key;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class EncryptionKey {
    public static final EncryptionKey NULL = new EncryptionKey();
    private final Key key;
    private final String transformation;

    public static final class Transformation {
        public final String algorithm;
        public final String mode;
        public final String padding;

        public Transformation(String str, String str2, String str3) {
            this.algorithm = str;
            this.mode = str2;
            this.padding = str3;
        }

        public static Transformation parse(String str) {
            if (StringUtils.isNullOrEmpty(str)) {
                throw new IllegalArgumentException("Transformation is null or empty");
            }
            String[] strArrSplit = str.split("/");
            if (strArrSplit.length == 3) {
                return new Transformation(strArrSplit[0].toUpperCase(), strArrSplit[1].toUpperCase(), strArrSplit[2].toUpperCase());
            }
            throw new IllegalStateException("Invalid transformation: '" + str + "'");
        }
    }

    private EncryptionKey() {
        this.key = null;
        this.transformation = null;
    }

    Key getSecretKey() {
        return this.key;
    }

    String getTransformation() {
        return this.transformation;
    }

    boolean isNull() {
        return this.key == null;
    }

    public EncryptionKey(Key key, String str) {
        if (key != null) {
            if (!StringUtils.isNullOrEmpty(str)) {
                this.key = key;
                this.transformation = str;
                return;
            }
            throw new IllegalArgumentException("Cipher transformation is null or empty");
        }
        throw new IllegalArgumentException("Key is null");
    }

    public EncryptionKey(String str, String str2) {
        if (!StringUtils.isNullOrEmpty(str)) {
            this.key = new SecretKeySpec(StringUtils.hexToBytes(str), Transformation.parse(str2).algorithm);
            this.transformation = str2;
            return;
        }
        throw new IllegalArgumentException("Hex key is null or empty");
    }
}

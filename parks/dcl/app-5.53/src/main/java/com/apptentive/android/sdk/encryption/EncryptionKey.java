package com.apptentive.android.sdk.encryption;

import com.apptentive.android.sdk.util.StringUtils;
import java.security.Key;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class EncryptionKey {
    public static final EncryptionKey NULL = new EncryptionKey();
    private final Key key;
    private final String transformation;

    private EncryptionKey() {
        this.key = null;
        this.transformation = null;
    }

    public EncryptionKey(Key key, String str) {
        if (key == null) {
            throw new IllegalArgumentException("Key is null");
        }
        if (StringUtils.isNullOrEmpty(str)) {
            throw new IllegalArgumentException("Cipher transformation is null or empty");
        }
        this.key = key;
        this.transformation = str;
    }

    public EncryptionKey(String str, String str2) {
        if (StringUtils.isNullOrEmpty(str)) {
            throw new IllegalArgumentException("Hex key is null or empty");
        }
        this.key = new SecretKeySpec(StringUtils.hexToBytes(str), Transformation.parse(str2).algorithm);
        this.transformation = str2;
    }

    boolean isNull() {
        return this.key == null;
    }

    Key getSecretKey() {
        return this.key;
    }

    String getTransformation() {
        return this.transformation;
    }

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
            if (strArrSplit.length != 3) {
                throw new IllegalStateException("Invalid transformation: '" + str + "'");
            }
            return new Transformation(strArrSplit[0].toUpperCase(), strArrSplit[1].toUpperCase(), strArrSplit[2].toUpperCase());
        }
    }
}

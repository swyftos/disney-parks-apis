package com.disney.cruise.disneycruise.crypto;

import android.util.Base64;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Crypto.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/cruise/disneycruise/crypto/Crypto;", "", "transformation", "Lcom/disney/cruise/disneycruise/crypto/Transformation;", "encryptionBlockSize", "", "<init>", "(Lcom/disney/cruise/disneycruise/crypto/Transformation;I)V", "encrypt", "", Guest.DATA, "key", "Ljava/security/Key;", "decode", "", "cipher", "Ljavax/crypto/Cipher;", "plainData", "bufferLength", "append", "prefix", "suffix", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class Crypto {
    private final int encryptionBlockSize;
    private final Transformation transformation;

    public Crypto(Transformation transformation, int i) {
        Intrinsics.checkNotNullParameter(transformation, "transformation");
        this.transformation = transformation;
        this.encryptionBlockSize = i;
    }

    public final String encrypt(String data, Key key) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArrDecode;
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        Intrinsics.checkNotNullParameter(key, "key");
        Cipher cipher = Cipher.getInstance(this.transformation.getTransformationName());
        cipher.init(1, key);
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        byte[] bytes = data.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        int i = this.encryptionBlockSize;
        if (i > 0 && bytes.length > i) {
            Intrinsics.checkNotNull(cipher);
            bArrDecode = decode(cipher, bytes, this.encryptionBlockSize);
        } else {
            Intrinsics.checkNotNull(cipher);
            bArrDecode = decode(cipher, bytes);
        }
        String strEncodeToString = Base64.encodeToString(bArrDecode, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    private final byte[] decode(Cipher cipher, byte[] plainData) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArrDoFinal = cipher.doFinal(plainData);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    private final byte[] decode(Cipher cipher, byte[] plainData, int bufferLength) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArrAppend = new byte[0];
        byte[] bArr = new byte[plainData.length > bufferLength ? bufferLength : plainData.length];
        int length = plainData.length;
        for (int i = 0; i < length; i++) {
            if (i > 0 && i % bufferLength == 0) {
                bArrAppend = append(bArrAppend, cipher.doFinal(bArr));
                bArr = new byte[i + bufferLength > plainData.length ? plainData.length - i : bufferLength];
            }
            bArr[i % bufferLength] = plainData[i];
        }
        return append(bArrAppend, cipher.doFinal(bArr));
    }

    private final byte[] append(byte[] prefix, byte[] suffix) {
        byte[] bArr = new byte[prefix.length + suffix.length];
        int length = prefix.length;
        for (int i = 0; i < length; i++) {
            bArr[i] = prefix[i];
        }
        int length2 = suffix.length;
        for (int i2 = 0; i2 < length2; i2++) {
            bArr[prefix.length + i2] = suffix[i2];
        }
        return bArr;
    }
}

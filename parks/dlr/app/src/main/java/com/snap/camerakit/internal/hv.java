package com.snap.camerakit.internal;

import android.os.Parcel;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hv implements fx1 {
    public final byte[] a;
    public final byte[] b;

    public hv(byte[] bArr, byte[] bArr2) {
        vc0.j(bArr, "key");
        vc0.j(bArr2, "iv");
        this.a = bArr;
        this.b = bArr2;
    }

    @Override // com.snap.camerakit.internal.fx1
    public final byte[] a(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        vc0.i(cipher, "getInstance(\"AES/CBC/PKC…ding\" /*transformation*/)");
        cipher.init(2, new SecretKeySpec(this.a, "AES"), new IvParameterSpec(this.b));
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        vc0.i(bArrDoFinal, "cipher.doFinal(data)");
        return bArrDoFinal;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        vc0.j(parcel, "dest");
        parcel.writeByteArray(this.a);
        parcel.writeByteArray(this.b);
    }
}

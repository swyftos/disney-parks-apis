package com.disney.hkdlprofile.utils;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/hkdlprofile/utils/EncryptedData;", "", "ciphertext", "", "initializationVector", "<init>", "([B[B)V", "getCiphertext", "()[B", "getInitializationVector", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EncryptedData {
    private final byte[] ciphertext;
    private final byte[] initializationVector;

    public EncryptedData(byte[] bArr, byte[] bArr2) {
        Intrinsics.checkNotNullParameter(bArr, "ciphertext");
        Intrinsics.checkNotNullParameter(bArr2, "initializationVector");
        this.ciphertext = bArr;
        this.initializationVector = bArr2;
    }

    public static /* synthetic */ EncryptedData copy$default(EncryptedData encryptedData, byte[] bArr, byte[] bArr2, int i, Object obj) {
        if ((i & 1) != 0) {
            bArr = encryptedData.ciphertext;
        }
        if ((i & 2) != 0) {
            bArr2 = encryptedData.initializationVector;
        }
        return encryptedData.copy(bArr, bArr2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte[] getCiphertext() {
        return this.ciphertext;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getInitializationVector() {
        return this.initializationVector;
    }

    public final EncryptedData copy(byte[] ciphertext, byte[] initializationVector) {
        Intrinsics.checkNotNullParameter(ciphertext, "ciphertext");
        Intrinsics.checkNotNullParameter(initializationVector, "initializationVector");
        return new EncryptedData(ciphertext, initializationVector);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EncryptedData)) {
            return false;
        }
        EncryptedData encryptedData = (EncryptedData) other;
        return Intrinsics.areEqual(this.ciphertext, encryptedData.ciphertext) && Intrinsics.areEqual(this.initializationVector, encryptedData.initializationVector);
    }

    public final byte[] getCiphertext() {
        return this.ciphertext;
    }

    public final byte[] getInitializationVector() {
        return this.initializationVector;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.ciphertext) * 31) + Arrays.hashCode(this.initializationVector);
    }

    public String toString() {
        return "EncryptedData(ciphertext=" + Arrays.toString(this.ciphertext) + ", initializationVector=" + Arrays.toString(this.initializationVector) + ")";
    }
}

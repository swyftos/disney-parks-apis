package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1110m0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1115n0;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1115n0<MessageType extends AbstractC1115n0<MessageType, BuilderType>, BuilderType extends AbstractC1110m0<MessageType, BuilderType>> implements I1 {
    protected int zza = 0;

    int a(InterfaceC1057b2 interfaceC1057b2) {
        throw null;
    }

    public final byte[] h() {
        try {
            int iP = p();
            byte[] bArr = new byte[iP];
            I0 i0 = new I0(bArr, 0, iP);
            b(i0);
            i0.c();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.I1
    public final D0 l() {
        try {
            int iP = p();
            D0 d0 = D0.b;
            byte[] bArr = new byte[iP];
            I0 i0 = new I0(bArr, 0, iP);
            b(i0);
            i0.c();
            return new C0(bArr);
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
        }
    }
}

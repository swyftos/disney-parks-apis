package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2899m0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2904n0;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC2904n0<MessageType extends AbstractC2904n0<MessageType, BuilderType>, BuilderType extends AbstractC2899m0<MessageType, BuilderType>> implements I1 {
    protected int zza = 0;

    int a(InterfaceC2846b2 interfaceC2846b2) {
        throw null;
    }

    public final byte[] h() {
        try {
            int iP = p();
            byte[] bArr = new byte[iP];
            I0 i10 = new I0(bArr, 0, iP);
            b(i10);
            i10.c();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.I1
    public final D0 l() {
        try {
            int iP = p();
            D0 d10 = D0.f27767b;
            byte[] bArr = new byte[iP];
            I0 i10 = new I0(bArr, 0, iP);
            b(i10);
            i10.c();
            return new C0(bArr);
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e10);
        }
    }
}

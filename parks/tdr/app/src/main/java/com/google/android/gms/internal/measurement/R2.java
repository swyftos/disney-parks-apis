package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.R2;
import com.google.android.gms.internal.measurement.S2;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class R2<MessageType extends S2<MessageType, BuilderType>, BuilderType extends R2<MessageType, BuilderType>> implements InterfaceC0957m4 {
    @Override // com.google.android.gms.internal.measurement.InterfaceC0957m4
    public final /* synthetic */ InterfaceC0957m4 Q(byte[] bArr) throws zzko {
        return m(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0957m4
    public final /* synthetic */ InterfaceC0957m4 R(byte[] bArr, C1018v3 c1018v3) throws zzko {
        return n(bArr, 0, bArr.length, c1018v3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0957m4
    public final /* bridge */ /* synthetic */ InterfaceC0957m4 T(InterfaceC0964n4 interfaceC0964n4) {
        if (g().getClass().isInstance(interfaceC0964n4)) {
            return l((S2) interfaceC0964n4);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    protected abstract R2 l(S2 s2);

    public abstract R2 m(byte[] bArr, int i, int i2) throws zzko;

    public abstract R2 n(byte[] bArr, int i, int i2, C1018v3 c1018v3) throws zzko;
}

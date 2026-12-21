package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.R2;
import com.google.android.gms.internal.measurement.S2;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class R2<MessageType extends S2<MessageType, BuilderType>, BuilderType extends R2<MessageType, BuilderType>> implements InterfaceC2746m4 {
    @Override // com.google.android.gms.internal.measurement.InterfaceC2746m4
    public final /* synthetic */ InterfaceC2746m4 R(byte[] bArr) throws zzko {
        return m(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2746m4
    public final /* synthetic */ InterfaceC2746m4 S(byte[] bArr, C2807v3 c2807v3) throws zzko {
        return n(bArr, 0, bArr.length, c2807v3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2746m4
    public final /* bridge */ /* synthetic */ InterfaceC2746m4 T(InterfaceC2753n4 interfaceC2753n4) {
        if (g().getClass().isInstance(interfaceC2753n4)) {
            return l((S2) interfaceC2753n4);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    protected abstract R2 l(S2 s10);

    public abstract R2 m(byte[] bArr, int i10, int i11) throws zzko;

    public abstract R2 n(byte[] bArr, int i10, int i11, C2807v3 c2807v3) throws zzko;
}

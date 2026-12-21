package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.G3;
import com.google.android.gms.internal.measurement.J3;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class G3<MessageType extends J3<MessageType, BuilderType>, BuilderType extends G3<MessageType, BuilderType>> extends R2<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J3 f27123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected J3 f27124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f27125c = false;

    protected G3(MessageType messagetype) {
        this.f27123a = messagetype;
        this.f27124b = (J3) messagetype.v(4, null, null);
    }

    private static final void o(J3 j10, J3 j11) {
        C2808v4.a().b(j10.getClass()).d(j10, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2760o4
    public final /* synthetic */ InterfaceC2753n4 g() {
        return this.f27123a;
    }

    @Override // com.google.android.gms.internal.measurement.R2
    protected final /* synthetic */ R2 l(S2 s10) {
        q((J3) s10);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.R2
    public final /* bridge */ /* synthetic */ R2 m(byte[] bArr, int i10, int i11) throws zzko {
        r(bArr, 0, i11, C2807v3.a());
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.R2
    public final /* bridge */ /* synthetic */ R2 n(byte[] bArr, int i10, int i11, C2807v3 c2807v3) throws zzko {
        r(bArr, 0, i11, c2807v3);
        return this;
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final G3 clone() {
        G3 g10 = (G3) this.f27123a.v(5, null, null);
        g10.q(K());
        return g10;
    }

    public final G3 q(J3 j10) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        o(this.f27124b, j10);
        return this;
    }

    public final G3 r(byte[] bArr, int i10, int i11, C2807v3 c2807v3) throws zzko {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        try {
            C2808v4.a().b(this.f27124b.getClass()).i(this.f27124b, bArr, 0, i11, new V2(c2807v3));
            return this;
        } catch (zzko e10) {
            throw e10;
        } catch (IOException e11) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
        } catch (IndexOutOfBoundsException unused) {
            throw zzko.f();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (r2 != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MessageType s() {
        MessageType messagetype = (MessageType) K();
        byte bByteValue = ((Byte) messagetype.v(1, null, null)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue != 0) {
                boolean zG = C2808v4.a().b(messagetype.getClass()).g(messagetype);
                messagetype.v(2, true != zG ? null : messagetype, null);
            }
            throw new zzmm(messagetype);
        }
        return messagetype;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2746m4
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public MessageType K() {
        if (this.f27125c) {
            return (MessageType) this.f27124b;
        }
        J3 j10 = this.f27124b;
        C2808v4.a().b(j10.getClass()).b(j10);
        this.f27125c = true;
        return (MessageType) this.f27124b;
    }

    protected void u() {
        J3 j10 = (J3) this.f27124b.v(4, null, null);
        o(j10, this.f27124b);
        this.f27124b = j10;
    }
}

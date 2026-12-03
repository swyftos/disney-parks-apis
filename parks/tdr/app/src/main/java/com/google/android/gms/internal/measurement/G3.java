package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.G3;
import com.google.android.gms.internal.measurement.J3;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class G3<MessageType extends J3<MessageType, BuilderType>, BuilderType extends G3<MessageType, BuilderType>> extends R2<MessageType, BuilderType> {
    private final J3 a;
    protected J3 b;
    protected boolean c = false;

    protected G3(MessageType messagetype) {
        this.a = messagetype;
        this.b = (J3) messagetype.v(4, null, null);
    }

    private static final void o(J3 j3, J3 j4) {
        C1019v4.a().b(j3.getClass()).d(j3, j4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0971o4
    public final /* synthetic */ InterfaceC0964n4 g() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.R2
    protected final /* synthetic */ R2 l(S2 s2) {
        q((J3) s2);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.R2
    public final /* bridge */ /* synthetic */ R2 m(byte[] bArr, int i, int i2) throws zzko {
        r(bArr, 0, i2, C1018v3.a());
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.R2
    public final /* bridge */ /* synthetic */ R2 n(byte[] bArr, int i, int i2, C1018v3 c1018v3) throws zzko {
        r(bArr, 0, i2, c1018v3);
        return this;
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final G3 clone() {
        G3 g3 = (G3) this.a.v(5, null, null);
        g3.q(P());
        return g3;
    }

    public final G3 q(J3 j3) {
        if (this.c) {
            u();
            this.c = false;
        }
        o(this.b, j3);
        return this;
    }

    public final G3 r(byte[] bArr, int i, int i2, C1018v3 c1018v3) throws zzko {
        if (this.c) {
            u();
            this.c = false;
        }
        try {
            C1019v4.a().b(this.b.getClass()).i(this.b, bArr, 0, i2, new V2(c1018v3));
            return this;
        } catch (zzko e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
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
        MessageType messagetype = (MessageType) P();
        byte bByteValue = ((Byte) messagetype.v(1, null, null)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue != 0) {
                boolean zG = C1019v4.a().b(messagetype.getClass()).g(messagetype);
                messagetype.v(2, true != zG ? null : messagetype, null);
            }
            throw new zzmm(messagetype);
        }
        return messagetype;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0957m4
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public MessageType P() {
        if (this.c) {
            return (MessageType) this.b;
        }
        J3 j3 = this.b;
        C1019v4.a().b(j3.getClass()).b(j3);
        this.c = true;
        return (MessageType) this.b;
    }

    protected void u() {
        J3 j3 = (J3) this.b.v(4, null, null);
        o(j3, this.b);
        this.b = j3;
    }
}

package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.C1304z1;
import com.google.android.gms.internal.play_billing.D1;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C1304z1<MessageType extends D1<MessageType, BuilderType>, BuilderType extends C1304z1<MessageType, BuilderType>> extends L0<MessageType, BuilderType> {
    private final D1 a;
    protected D1 b;

    protected C1304z1(MessageType messagetype) {
        this.a = messagetype;
        if (messagetype.D()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.b = messagetype.s();
    }

    private static void g(Object obj, Object obj2) {
        C1241m2.a().b(obj.getClass()).d(obj, obj2);
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final C1304z1 clone() {
        C1304z1 c1304z1 = (C1304z1) this.a.l(5, null, null);
        c1304z1.b = h();
        return c1304z1;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1211g2
    public final boolean k() {
        return D1.j(this.b, false);
    }

    public final C1304z1 l(D1 d1) {
        if (!this.a.equals(d1)) {
            if (!this.b.D()) {
                p();
            }
            g(this.b, d1);
        }
        return this;
    }

    public final MessageType m() {
        MessageType messagetype = (MessageType) h();
        if (messagetype.k()) {
            return messagetype;
        }
        throw new zzhg(messagetype);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1201e2
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public MessageType h() {
        if (!this.b.D()) {
            return (MessageType) this.b;
        }
        this.b.y();
        return (MessageType) this.b;
    }

    protected final void o() {
        if (this.b.D()) {
            return;
        }
        p();
    }

    protected void p() {
        D1 d1S = this.a.s();
        g(d1S, this.b);
        this.b = d1S;
    }
}

package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.C3093z1;
import com.google.android.gms.internal.play_billing.D1;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C3093z1<MessageType extends D1<MessageType, BuilderType>, BuilderType extends C3093z1<MessageType, BuilderType>> extends L0<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D1 f29290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected D1 f29291b;

    protected C3093z1(MessageType messagetype) {
        this.f29290a = messagetype;
        if (messagetype.D()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f29291b = messagetype.s();
    }

    private static void g(Object obj, Object obj2) {
        C3030m2.a().b(obj.getClass()).d(obj, obj2);
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final C3093z1 clone() {
        C3093z1 c3093z1 = (C3093z1) this.f29290a.l(5, null, null);
        c3093z1.f29291b = h();
        return c3093z1;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC3000g2
    public final boolean k() {
        return D1.j(this.f29291b, false);
    }

    public final C3093z1 l(D1 d10) {
        if (!this.f29290a.equals(d10)) {
            if (!this.f29291b.D()) {
                p();
            }
            g(this.f29291b, d10);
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

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2990e2
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public MessageType h() {
        if (!this.f29291b.D()) {
            return (MessageType) this.f29291b;
        }
        this.f29291b.y();
        return (MessageType) this.f29291b;
    }

    protected final void o() {
        if (this.f29291b.D()) {
            return;
        }
        p();
    }

    protected void p() {
        D1 d1S = this.f29290a.s();
        g(d1S, this.f29291b);
        this.f29291b = d1S;
    }
}

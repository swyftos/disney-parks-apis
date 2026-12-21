package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2860e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.Z0;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Z0<MessageType extends AbstractC2860e1<MessageType, BuilderType>, BuilderType extends Z0<MessageType, BuilderType>> extends AbstractC2899m0<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC2860e1 f27919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected AbstractC2860e1 f27920b;

    protected Z0(MessageType messagetype) {
        this.f27919a = messagetype;
        if (messagetype.F()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f27920b = messagetype.r();
    }

    private static void j(Object obj, Object obj2) {
        Q1.a().b(obj.getClass()).d(obj, obj2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1
    public final boolean f() {
        return AbstractC2860e1.E(this.f27920b, false);
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final Z0 clone() {
        Z0 z10 = (Z0) this.f27919a.I(5, null, null);
        z10.f27920b = k();
        return z10;
    }

    public final Z0 n(AbstractC2860e1 abstractC2860e1) {
        if (!this.f27919a.equals(abstractC2860e1)) {
            if (!this.f27920b.F()) {
                s();
            }
            j(this.f27920b, abstractC2860e1);
        }
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H1
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final MessageType i() {
        MessageType messagetype = (MessageType) k();
        if (AbstractC2860e1.E(messagetype, true)) {
            return messagetype;
        }
        throw new zzgr(messagetype);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H1
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public MessageType k() {
        if (!this.f27920b.F()) {
            return (MessageType) this.f27920b;
        }
        this.f27920b.A();
        return (MessageType) this.f27920b;
    }

    protected final void r() {
        if (this.f27920b.F()) {
            return;
        }
        s();
    }

    protected void s() {
        AbstractC2860e1 abstractC2860e1R = this.f27919a.r();
        j(abstractC2860e1R, this.f27920b);
        this.f27920b = abstractC2860e1R;
    }
}

package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1071e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.Z0;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class Z0<MessageType extends AbstractC1071e1<MessageType, BuilderType>, BuilderType extends Z0<MessageType, BuilderType>> extends AbstractC1110m0<MessageType, BuilderType> {
    private final AbstractC1071e1 a;
    protected AbstractC1071e1 b;

    protected Z0(MessageType messagetype) {
        this.a = messagetype;
        if (messagetype.F()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.b = messagetype.r();
    }

    private static void j(Object obj, Object obj2) {
        Q1.a().b(obj.getClass()).d(obj, obj2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.J1
    public final boolean f() {
        return AbstractC1071e1.E(this.b, false);
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final Z0 clone() {
        Z0 z0 = (Z0) this.a.I(5, null, null);
        z0.b = k();
        return z0;
    }

    public final Z0 n(AbstractC1071e1 abstractC1071e1) {
        if (!this.a.equals(abstractC1071e1)) {
            if (!this.b.F()) {
                s();
            }
            j(this.b, abstractC1071e1);
        }
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H1
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final MessageType i() {
        MessageType messagetype = (MessageType) k();
        if (AbstractC1071e1.E(messagetype, true)) {
            return messagetype;
        }
        throw new zzgr(messagetype);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H1
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public MessageType k() {
        if (!this.b.F()) {
            return (MessageType) this.b;
        }
        this.b.A();
        return (MessageType) this.b;
    }

    protected final void r() {
        if (this.b.F()) {
            return;
        }
        s();
    }

    protected void s() {
        AbstractC1071e1 abstractC1071e1R = this.a.r();
        j(abstractC1071e1R, this.b);
        this.b = abstractC1071e1R;
    }
}

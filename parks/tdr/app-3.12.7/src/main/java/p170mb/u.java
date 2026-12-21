package p170mb;

import Ua.J;
import Ua.s;
import p104hb.b;
import p117ib.a;
import p130jb.e;
import p130jb.f;
import p130jb.l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p182nb.r;
import p337za.B;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lmb/u;", "Lhb/b;", "Lmb/t;", "<init>", "()V", "Lkb/f;", "encoder", "value", "Lza/G;", "c", "(Lkb/f;Lmb/t;)V", "Lkb/e;", "decoder", "b", "(Lkb/e;)Lmb/t;", "Ljb/f;", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class u implements b<t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f48046a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final f descriptor = l.b("kotlinx.serialization.json.JsonLiteral", e.i.f37680a);

    private u() {
    }

    @Override // p104hb.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t deserialize(p143kb.e decoder) {
        C4448t.f(decoder, "decoder");
        h hVarL = q.d(decoder).l();
        if (hVarL instanceof t) {
            return (t) hVarL;
        }
        throw r.e(-1, "Unexpected JSON element, expected JsonLiteral, had " + O.b(hVarL.getClass()), hVarL.toString());
    }

    @Override // p104hb.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(p143kb.f encoder, t value) {
        C4448t.f(encoder, "encoder");
        C4448t.f(value, "value");
        q.h(encoder);
        if (value.getIsString()) {
            encoder.G(value.getContent());
            return;
        }
        if (value.getCoerceToInlineType() != null) {
            encoder.t(value.getCoerceToInlineType()).G(value.getContent());
            return;
        }
        Long lR = s.r(value.getContent());
        if (lR != null) {
            encoder.r(lR.longValue());
            return;
        }
        B bH = J.h(value.getContent());
        if (bH != null) {
            encoder.t(a.H(B.INSTANCE).getDescriptor()).r(bH.getCom.disney.id.android.Guest.DATA java.lang.String());
            return;
        }
        Double dN = s.n(value.getContent());
        if (dN != null) {
            encoder.g(dN.doubleValue());
            return;
        }
        Boolean boolC1 = s.c1(value.getContent());
        if (boolC1 != null) {
            encoder.y(boolC1.booleanValue());
        } else {
            encoder.G(value.getContent());
        }
    }

    @Override // p104hb.b, p104hb.j, p104hb.a
    public f getDescriptor() {
        return descriptor;
    }
}

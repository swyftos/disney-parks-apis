package p038mb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p028jb.a;
import p028jb.d;
import p028jb.f;
import p028jb.l;
import p031kb.e;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lmb/p;", "Lhb/b;", "Lmb/h;", "<init>", "()V", "Lkb/f;", "encoder", "value", "Lza/G;", "o", "(Lkb/f;Lmb/h;)V", "Lkb/e;", "decoder", "n", "(Lkb/e;)Lmb/h;", "Ljb/f;", "b", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class p implements b<h> {
    public static final p a = new p();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final f descriptor = l.d("kotlinx.serialization.json.JsonElement", d.b.a, new f[0], new Ka.l() { // from class: mb.j
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return p.h((a) obj);
        }
    });

    private p() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h(a buildSerialDescriptor) {
        C1346t.f(buildSerialDescriptor, "$this$buildSerialDescriptor");
        a.b(buildSerialDescriptor, "JsonPrimitive", q.f(new Ka.a() { // from class: mb.k
            @Override // Ka.a
            public final Object invoke() {
                return p.i();
            }
        }), null, false, 12, null);
        a.b(buildSerialDescriptor, "JsonNull", q.f(new Ka.a() { // from class: mb.l
            @Override // Ka.a
            public final Object invoke() {
                return p.j();
            }
        }), null, false, 12, null);
        a.b(buildSerialDescriptor, "JsonLiteral", q.f(new Ka.a() { // from class: mb.m
            @Override // Ka.a
            public final Object invoke() {
                return p.k();
            }
        }), null, false, 12, null);
        a.b(buildSerialDescriptor, "JsonObject", q.f(new Ka.a() { // from class: mb.n
            @Override // Ka.a
            public final Object invoke() {
                return p.l();
            }
        }), null, false, 12, null);
        a.b(buildSerialDescriptor, "JsonArray", q.f(new Ka.a() { // from class: mb.o
            @Override // Ka.a
            public final Object invoke() {
                return p.m();
            }
        }), null, false, 12, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f i() {
        return D.a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f j() {
        return y.a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f k() {
        return u.a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f l() {
        return B.a.getDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f m() {
        return C1417d.a.getDescriptor();
    }

    @Override // p022hb.b, p022hb.j, p022hb.a
    public f getDescriptor() {
        return descriptor;
    }

    @Override // p022hb.a
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public h deserialize(e decoder) {
        C1346t.f(decoder, "decoder");
        return q.d(decoder).l();
    }

    @Override // p022hb.j
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void serialize(p031kb.f encoder, h value) {
        C1346t.f(encoder, "encoder");
        C1346t.f(value, "value");
        q.h(encoder);
        if (value instanceof C) {
            encoder.z(D.a, value);
        } else if (value instanceof A) {
            encoder.z(B.a, value);
        } else {
            if (!(value instanceof C1416c)) {
                throw new NoWhenBranchMatchedException();
            }
            encoder.z(C1417d.a, value);
        }
    }
}

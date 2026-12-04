package p038mb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p028jb.e;
import p028jb.f;
import p028jb.l;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p041nb.r;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lmb/D;", "Lhb/b;", "Lmb/C;", "<init>", "()V", "Lkb/f;", "encoder", "value", "Lza/G;", "c", "(Lkb/f;Lmb/C;)V", "Lkb/e;", "decoder", "b", "(Lkb/e;)Lmb/C;", "Ljb/f;", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class D implements b<C> {
    public static final D a = new D();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final f descriptor = l.e("kotlinx.serialization.json.JsonPrimitive", e.i.a, new f[0], null, 8, null);

    private D() {
    }

    @Override // p022hb.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C deserialize(p031kb.e decoder) {
        C1346t.f(decoder, "decoder");
        h hVarL = q.d(decoder).l();
        if (hVarL instanceof C) {
            return (C) hVarL;
        }
        throw r.e(-1, "Unexpected JSON element, expected JsonPrimitive, had " + O.b(hVarL.getClass()), hVarL.toString());
    }

    @Override // p022hb.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(p031kb.f encoder, C value) {
        C1346t.f(encoder, "encoder");
        C1346t.f(value, "value");
        q.h(encoder);
        if (value instanceof x) {
            encoder.z(y.a, x.INSTANCE);
        } else {
            encoder.z(u.a, (t) value);
        }
    }

    @Override // p022hb.b, p022hb.j, p022hb.a
    public f getDescriptor() {
        return descriptor;
    }
}

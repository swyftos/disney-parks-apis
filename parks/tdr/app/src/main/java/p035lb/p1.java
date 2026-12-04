package p035lb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p031kb.e;
import p031kb.f;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Llb/p1;", "Lhb/b;", "Lza/G;", "<init>", "()V", "Lkb/f;", "encoder", "value", "c", "(Lkb/f;Lza/G;)V", "Lkb/e;", "decoder", "b", "(Lkb/e;)V", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class p1 implements b<G> {
    public static final p1 b = new p1();
    private final /* synthetic */ C1405v0<G> a = new C1405v0<>("kotlin.Unit", G.a);

    private p1() {
    }

    public void b(e decoder) {
        C1346t.f(decoder, "decoder");
        this.a.deserialize(decoder);
    }

    @Override // p022hb.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(f encoder, G value) {
        C1346t.f(encoder, "encoder");
        C1346t.f(value, "value");
        this.a.serialize(encoder, value);
    }

    @Override // p022hb.a
    public /* bridge */ /* synthetic */ Object deserialize(e eVar) {
        b(eVar);
        return G.a;
    }

    @Override // p022hb.b, p022hb.j, p022hb.a
    public p028jb.f getDescriptor() {
        return this.a.getDescriptor();
    }
}

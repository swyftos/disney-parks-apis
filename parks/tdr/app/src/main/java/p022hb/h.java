package p022hb;

import Qa.d;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p031kb.c;
import p031kb.f;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p035lb.AbstractC1365b;
import p079za.k;

/* JADX INFO: compiled from: SealedSerializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J)\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR0\u0010!\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0011\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R(\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 ¨\u0006#"}, d2 = {"Lhb/h;", "", "T", "Llb/b;", "Lkb/c;", "decoder", "", "klassName", "Lhb/a;", "d", "(Lkb/c;Ljava/lang/String;)Lhb/a;", "Lkb/f;", "encoder", "value", "Lhb/j;", "e", "(Lkb/f;Ljava/lang/Object;)Lhb/j;", "LQa/d;", "a", "LQa/d;", "f", "()LQa/d;", "baseClass", "Ljb/f;", "b", "Lza/k;", "getDescriptor", "()Ljb/f;", "descriptor", "", "Lhb/b;", "c", "Ljava/util/Map;", "class2Serializer", "serialName2Serializer", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class h<T> extends AbstractC1365b<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final d<T> baseClass;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final k descriptor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Map<d<? extends T>, b<? extends T>> class2Serializer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Map<String, b<? extends T>> serialName2Serializer;

    @Override // p035lb.AbstractC1365b
    public a<T> d(c decoder, String klassName) {
        C1346t.f(decoder, "decoder");
        b<? extends T> bVar = this.serialName2Serializer.get(klassName);
        return bVar != null ? bVar : super.d(decoder, klassName);
    }

    @Override // p035lb.AbstractC1365b
    public j<T> e(f encoder, T value) {
        C1346t.f(encoder, "encoder");
        C1346t.f(value, "value");
        b<? extends T> bVarE = this.class2Serializer.get(O.b(value.getClass()));
        if (bVarE == null) {
            bVarE = super.e(encoder, value);
        }
        if (bVarE != null) {
            return bVarE;
        }
        return null;
    }

    @Override // p035lb.AbstractC1365b
    public d<T> f() {
        return this.baseClass;
    }

    @Override // p022hb.b, p022hb.j, p022hb.a
    public p028jb.f getDescriptor() {
        return (p028jb.f) this.descriptor.getValue();
    }
}

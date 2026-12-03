package p022hb;

import Ka.a;
import Qa.d;
import java.lang.annotation.Annotation;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.b;
import p028jb.m;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.U;
import p035lb.AbstractC1365b;
import p079za.G;
import p079za.k;
import p079za.l;
import p079za.o;

/* JADX INFO: compiled from: PolymorphicSerializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lhb/f;", "", "T", "Llb/b;", "LQa/d;", "baseClass", "<init>", "(LQa/d;)V", "", "toString", "()Ljava/lang/String;", "a", "LQa/d;", "f", "()LQa/d;", "", "", "b", "Ljava/util/List;", "_annotations", "Ljb/f;", "c", "Lza/k;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class f<T> extends AbstractC1365b<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final d<T> baseClass;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<? extends Annotation> _annotations;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final k descriptor;

    public f(d<T> baseClass) {
        C1346t.f(baseClass, "baseClass");
        this.baseClass = baseClass;
        this._annotations = C1321q.k();
        this.descriptor = l.b(o.PUBLICATION, new a() { // from class: hb.d
            @Override // Ka.a
            public final Object invoke() {
                return f.i(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p028jb.f i(final f fVar) {
        return b.c(p028jb.l.d("kotlinx.serialization.Polymorphic", jb.d.a.a, new p028jb.f[0], new Ka.l() { // from class: hb.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return f.j(this.a, (p028jb.a) obj);
            }
        }), fVar.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j(f fVar, p028jb.a buildSerialDescriptor) {
        C1346t.f(buildSerialDescriptor, "$this$buildSerialDescriptor");
        p028jb.a.b(buildSerialDescriptor, "type", p025ib.a.E(U.a).getDescriptor(), null, false, 12, null);
        p028jb.a.b(buildSerialDescriptor, "value", p028jb.l.e("kotlinx.serialization.Polymorphic<" + fVar.f().getSimpleName() + '>', m.a.a, new p028jb.f[0], null, 8, null), null, false, 12, null);
        buildSerialDescriptor.h(fVar._annotations);
        return G.a;
    }

    @Override // p035lb.AbstractC1365b
    public d<T> f() {
        return this.baseClass;
    }

    @Override // p022hb.b, p022hb.j, p022hb.a
    public p028jb.f getDescriptor() {
        return (p028jb.f) this.descriptor.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + f() + ')';
    }
}

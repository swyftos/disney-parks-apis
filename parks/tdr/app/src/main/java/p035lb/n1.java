package p035lb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p025ib.a;
import p031kb.c;
import p031kb.d;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.E;
import p079za.F;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Llb/n1;", "Lhb/b;", "Lza/F;", "Llb/M0;", "Lza/E;", "Llb/m1;", "<init>", "()V", "", "w", "([S)I", "z", "([S)Llb/m1;", "x", "()[S", "Lkb/c;", "decoder", "index", "builder", "", "checkIndex", "Lza/G;", "y", "(Lkb/c;ILlb/m1;Z)V", "Lkb/d;", "encoder", "content", "size", "A", "(Lkb/d;[SI)V", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class n1 extends M0<E, F, m1> implements b<F> {
    public static final n1 c = new n1();

    private n1() {
        super(a.I(E.INSTANCE));
    }

    protected void A(d encoder, short[] content, int size) {
        C1346t.f(encoder, "encoder");
        C1346t.f(content, "content");
        for (int i = 0; i < size; i++) {
            encoder.p(getDescriptor(), i).x(F.r(content, i));
        }
    }

    @Override // p035lb.AbstractC1363a
    public /* bridge */ /* synthetic */ int f(Object obj) {
        return w(((F) obj).getStorage());
    }

    @Override // p035lb.AbstractC1363a
    public /* bridge */ /* synthetic */ Object l(Object obj) {
        return z(((F) obj).getStorage());
    }

    @Override // p035lb.M0
    public /* bridge */ /* synthetic */ F s() {
        return F.a(x());
    }

    @Override // p035lb.M0
    public /* bridge */ /* synthetic */ void v(d dVar, F f, int i) {
        A(dVar, f.getStorage(), i);
    }

    protected int w(short[] collectionSize) {
        C1346t.f(collectionSize, "$this$collectionSize");
        return F.t(collectionSize);
    }

    protected short[] x() {
        return F.d(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1406w, p035lb.AbstractC1363a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void i(c decoder, int index, m1 builder, boolean checkIndex) {
        C1346t.f(decoder, "decoder");
        C1346t.f(builder, "builder");
        builder.e(E.b(decoder.g(getDescriptor(), index).v()));
    }

    protected m1 z(short[] toBuilder) {
        C1346t.f(toBuilder, "$this$toBuilder");
        return new m1(toBuilder, null);
    }
}

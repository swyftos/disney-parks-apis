package p035lb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p025ib.a;
import p031kb.c;
import p031kb.d;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.C1349w;

/* JADX INFO: renamed from: lb.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Llb/g0;", "Lhb/b;", "", "Llb/M0;", "", "Llb/f0;", "<init>", "()V", "", "w", "([J)I", "z", "([J)Llb/f0;", "x", "()[J", "Lkb/c;", "decoder", "index", "builder", "", "checkIndex", "Lza/G;", "y", "(Lkb/c;ILlb/f0;Z)V", "Lkb/d;", "encoder", "content", "size", "A", "(Lkb/d;[JI)V", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1376g0 extends M0<Long, long[], C1374f0> implements b<long[]> {
    public static final C1376g0 c = new C1376g0();

    private C1376g0() {
        super(a.C(C1349w.a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.M0
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void v(d encoder, long[] content, int size) {
        C1346t.f(encoder, "encoder");
        C1346t.f(content, "content");
        for (int i = 0; i < size; i++) {
            encoder.o(getDescriptor(), i, content[i]);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int f(long[] jArr) {
        C1346t.f(jArr, "<this>");
        return jArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.M0
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public long[] s() {
        return new long[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1406w, p035lb.AbstractC1363a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void i(c decoder, int index, C1374f0 builder, boolean checkIndex) {
        C1346t.f(decoder, "decoder");
        C1346t.f(builder, "builder");
        builder.e(decoder.i(getDescriptor(), index));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public C1374f0 l(long[] jArr) {
        C1346t.f(jArr, "<this>");
        return new C1374f0(jArr);
    }
}

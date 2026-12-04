package p035lb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p025ib.a;
import p031kb.c;
import p031kb.d;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1345s;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Llb/V;", "Lhb/b;", "", "Llb/M0;", "", "Llb/U;", "<init>", "()V", "w", "([I)I", "z", "([I)Llb/U;", "x", "()[I", "Lkb/c;", "decoder", "index", "builder", "", "checkIndex", "Lza/G;", "y", "(Lkb/c;ILlb/U;Z)V", "Lkb/d;", "encoder", "content", "size", "A", "(Lkb/d;[II)V", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class V extends M0<Integer, int[], U> implements b<int[]> {
    public static final V c = new V();

    private V() {
        super(a.B(C1345s.a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.M0
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void v(d encoder, int[] content, int size) {
        C1346t.f(encoder, "encoder");
        C1346t.f(content, "content");
        for (int i = 0; i < size; i++) {
            encoder.j(getDescriptor(), i, content[i]);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int f(int[] iArr) {
        C1346t.f(iArr, "<this>");
        return iArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.M0
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public int[] s() {
        return new int[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1406w, p035lb.AbstractC1363a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void i(c decoder, int index, U builder, boolean checkIndex) {
        C1346t.f(decoder, "decoder");
        C1346t.f(builder, "builder");
        builder.e(decoder.I(getDescriptor(), index));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public U l(int[] iArr) {
        C1346t.f(iArr, "<this>");
        return new U(iArr);
    }
}

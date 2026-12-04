package p035lb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p025ib.a;
import p031kb.c;
import p031kb.d;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1332e;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: lb.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Llb/k;", "Lhb/b;", "", "Llb/M0;", "", "Llb/j;", "<init>", "()V", "", "w", "([B)I", "z", "([B)Llb/j;", "x", "()[B", "Lkb/c;", "decoder", "index", "builder", "", "checkIndex", "Lza/G;", "y", "(Lkb/c;ILlb/j;Z)V", "Lkb/d;", "encoder", "content", "size", "A", "(Lkb/d;[BI)V", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1383k extends M0<Byte, byte[], C1381j> implements b<byte[]> {
    public static final C1383k c = new C1383k();

    private C1383k() {
        super(a.x(C1332e.a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.M0
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void v(d encoder, byte[] content, int size) {
        C1346t.f(encoder, "encoder");
        C1346t.f(content, "content");
        for (int i = 0; i < size; i++) {
            encoder.i(getDescriptor(), i, content[i]);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int f(byte[] bArr) {
        C1346t.f(bArr, "<this>");
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.M0
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public byte[] s() {
        return new byte[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1406w, p035lb.AbstractC1363a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void i(c decoder, int index, C1381j builder, boolean checkIndex) {
        C1346t.f(decoder, "decoder");
        C1346t.f(builder, "builder");
        builder.e(decoder.e(getDescriptor(), index));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.AbstractC1363a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public C1381j l(byte[] bArr) {
        C1346t.f(bArr, "<this>");
        return new C1381j(bArr);
    }
}

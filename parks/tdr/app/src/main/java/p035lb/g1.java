package p035lb;

import Pa.f;
import java.util.Arrays;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.A;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0010@RX\u0090\u000e¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Llb/g1;", "Llb/K0;", "Lza/A;", "bufferWithData", "<init>", "([ILkotlin/jvm/internal/k;)V", "", "requiredCapacity", "Lza/G;", "b", "(I)V", "Lza/z;", "c", "e", "f", "()[I", "a", "[I", "buffer", "value", "I", "d", "()I", "position", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class g1 extends K0<A> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int[] buffer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int position;

    public /* synthetic */ g1(int[] iArr, C1338k c1338k) {
        this(iArr);
    }

    @Override // p035lb.K0
    public /* bridge */ /* synthetic */ A a() {
        return A.a(f());
    }

    @Override // p035lb.K0
    public void b(int requiredCapacity) {
        if (A.t(this.buffer) < requiredCapacity) {
            int[] iArr = this.buffer;
            int[] iArrCopyOf = Arrays.copyOf(iArr, f.c(requiredCapacity, A.t(iArr) * 2));
            C1346t.e(iArrCopyOf, "copyOf(...)");
            this.buffer = A.g(iArrCopyOf);
        }
    }

    @Override // p035lb.K0
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getPosition() {
        return this.position;
    }

    public final void e(int c) {
        K0.c(this, 0, 1, null);
        int[] iArr = this.buffer;
        int position = getPosition();
        this.position = position + 1;
        A.x(iArr, position, c);
    }

    public int[] f() {
        int[] iArrCopyOf = Arrays.copyOf(this.buffer, getPosition());
        C1346t.e(iArrCopyOf, "copyOf(...)");
        return A.g(iArrCopyOf);
    }

    private g1(int[] bufferWithData) {
        C1346t.f(bufferWithData, "bufferWithData");
        this.buffer = bufferWithData;
        this.position = A.t(bufferWithData);
        b(10);
    }
}

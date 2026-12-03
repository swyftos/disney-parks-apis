package p035lb;

import Pa.f;
import java.util.Arrays;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.C;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0010@RX\u0090\u000e¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Llb/j1;", "Llb/K0;", "Lza/C;", "bufferWithData", "<init>", "([JLkotlin/jvm/internal/k;)V", "", "requiredCapacity", "Lza/G;", "b", "(I)V", "Lza/B;", "c", "e", "(J)V", "f", "()[J", "a", "[J", "buffer", "value", "I", "d", "()I", "position", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class j1 extends K0<C> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private long[] buffer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int position;

    public /* synthetic */ j1(long[] jArr, C1338k c1338k) {
        this(jArr);
    }

    @Override // p035lb.K0
    public /* bridge */ /* synthetic */ C a() {
        return C.a(f());
    }

    @Override // p035lb.K0
    public void b(int requiredCapacity) {
        if (C.t(this.buffer) < requiredCapacity) {
            long[] jArr = this.buffer;
            long[] jArrCopyOf = Arrays.copyOf(jArr, f.c(requiredCapacity, C.t(jArr) * 2));
            C1346t.e(jArrCopyOf, "copyOf(...)");
            this.buffer = C.g(jArrCopyOf);
        }
    }

    @Override // p035lb.K0
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getPosition() {
        return this.position;
    }

    public final void e(long c) {
        K0.c(this, 0, 1, null);
        long[] jArr = this.buffer;
        int position = getPosition();
        this.position = position + 1;
        C.x(jArr, position, c);
    }

    public long[] f() {
        long[] jArrCopyOf = Arrays.copyOf(this.buffer, getPosition());
        C1346t.e(jArrCopyOf, "copyOf(...)");
        return C.g(jArrCopyOf);
    }

    private j1(long[] bufferWithData) {
        C1346t.f(bufferWithData, "bufferWithData");
        this.buffer = bufferWithData;
        this.position = C.t(bufferWithData);
        b(10);
    }
}

package vk0;

import android.os.Handler;
import androidx.media3.exoplayer.m;
import com.twobigears.audio360exo2.OpusJNI;
import h6.o0;
import h6.u;
import h6.v;
import x5.y;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class e extends o0<c> {
    private int V;
    private int W;

    public e(v vVar) {
        super((Handler) null, (u) null, vVar);
        this.V = 0;
        this.W = 0;
    }

    protected int M0(androidx.media3.common.a aVar) {
        boolean z = OpusJNI.a;
        boolean zEqualsIgnoreCase = "audio/opus".equalsIgnoreCase(aVar.o);
        if (z && zEqualsIgnoreCase) {
            return 4;
        }
        return aVar.s != null ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [vk0.d] */
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public c x0(androidx.media3.common.a aVar, e6.b bVar) {
        c cVar = new c(16, 16, 5760, aVar.r);
        this.V = cVar.B();
        this.W = cVar.C();
        return cVar;
    }

    public void P(float f, float f2) throws m {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public androidx.media3.common.a C0(c cVar) {
        return new androidx.media3.common.a.b().y0("audio/raw").T(this.V).z0(this.W).s0(2).P();
    }

    public void b(y yVar) {
    }

    public y c() {
        return y.d;
    }

    public String getName() {
        return "OpusRenderer";
    }
}

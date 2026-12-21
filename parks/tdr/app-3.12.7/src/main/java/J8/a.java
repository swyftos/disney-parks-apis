package J8;

import Ka.q;
import androidx.camera.core.f;
import androidx.camera.core.n;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: CaptureCodeAnalysis.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR<\u0010\u0012\u001a\u001c\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, d2 = {"LJ8/a;", "Landroidx/camera/core/f$a;", "<init>", "()V", "Landroidx/camera/core/n;", "image", "Lza/G;", "b", "(Landroidx/camera/core/n;)V", "Lkotlin/Function3;", "", "", "a", "LKa/q;", "getOnCaptured", "()LKa/q;", "c", "(LKa/q;)V", "onCaptured", "", "J", "lastAnalyzedTimestamp", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private q<? super byte[], ? super Integer, ? super Integer, G> onCaptured;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long lastAnalyzedTimestamp;

    @Override // androidx.camera.core.f.a
    public void b(n image) {
        C4448t.f(image, "image");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastAnalyzedTimestamp >= TimeUnit.MILLISECONDS.toMillis(200L)) {
            this.lastAnalyzedTimestamp = jCurrentTimeMillis;
            byte[] bArr = new byte[(image.j() * image.g()) + ((image.j() * image.g()) / 2)];
            int i10 = 0;
            for (n.a aVar : image.j0()) {
                ByteBuffer byteBufferB = aVar.b();
                C4448t.e(byteBufferB, "getBuffer(...)");
                int iA = aVar.a();
                int iC = aVar.c();
                int iJ = image.j() / iC;
                int iG = image.g() / iC;
                for (int i11 = 0; i11 < iG; i11++) {
                    byteBufferB.position((iA / iC) * i11);
                    byteBufferB.get(bArr, i10, iJ);
                    i10 += iJ;
                }
            }
            q<? super byte[], ? super Integer, ? super Integer, G> qVar = this.onCaptured;
            if (qVar != null) {
                qVar.invoke(bArr, Integer.valueOf(image.j()), Integer.valueOf(image.g()));
            }
        }
        image.close();
    }

    public final void c(q<? super byte[], ? super Integer, ? super Integer, G> qVar) {
        this.onCaptured = qVar;
    }
}

package K8;

import Ka.q;
import androidx.camera.core.f;
import androidx.camera.core.n;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: CaptureCodeAnalysis.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR<\u0010\u0012\u001a\u001c\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, d2 = {"LK8/a;", "Landroidx/camera/core/f$a;", "<init>", "()V", "Landroidx/camera/core/n;", "image", "Lza/G;", "b", "(Landroidx/camera/core/n;)V", "Lkotlin/Function3;", "", "", "a", "LKa/q;", "getOnCaptured", "()LKa/q;", "c", "(LKa/q;)V", "onCaptured", "", "J", "lastAnalyzedTimestamp", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a implements f.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private q<? super byte[], ? super Integer, ? super Integer, G> onCaptured;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long lastAnalyzedTimestamp;

    public void b(n image) {
        C1346t.f(image, "image");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastAnalyzedTimestamp >= TimeUnit.MILLISECONDS.toMillis(200L)) {
            this.lastAnalyzedTimestamp = jCurrentTimeMillis;
            byte[] bArr = new byte[(image.j() * image.g()) + ((image.j() * image.g()) / 2)];
            int i = 0;
            for (n.a aVar : image.g0()) {
                ByteBuffer byteBufferB = aVar.b();
                C1346t.e(byteBufferB, "getBuffer(...)");
                int iA = aVar.a();
                int iC = aVar.c();
                int iJ = image.j() / iC;
                int iG = image.g() / iC;
                for (int i2 = 0; i2 < iG; i2++) {
                    byteBufferB.position((iA / iC) * i2);
                    byteBufferB.get(bArr, i, iJ);
                    i += iJ;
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

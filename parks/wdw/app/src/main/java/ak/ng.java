package ak;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nPerViewBitmapCapturer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PerViewBitmapCapturer.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/PerViewBitmapCapturer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n1855#2,2:53\n*S KotlinDebug\n*F\n+ 1 PerViewBitmapCapturer.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/PerViewBitmapCapturer\n*L\n44#1:53,2\n*E\n"})
public final class ng {
    public int a;

    @NotNull
    public final cj.c b = new cj.c("BitmapCapturer");

    public final void a(@NotNull yi.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        try {
            this.a = 0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            b(cVar);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            this.b.f("CreateBitmap Stats: t=" + jCurrentTimeMillis2 + " c=" + this.a);
        } catch (Throwable th2) {
            this.b.i(th2, "Bitmap creation fails");
        }
    }

    public final void b(yi.c cVar) {
        try {
            if (!cVar.getIsWebView() && cVar.getViewAlpha() > 0.0f && cVar.getIsVisible() && !cVar.getIsTransparent()) {
                yi.d renderer = cVar.getRenderer();
                if (renderer != null) {
                    renderer.a();
                }
                this.a++;
            }
        } catch (Throwable th2) {
            wd.a(this.b, "Fatal error drawing: " + cVar, th2);
        }
        Iterator<T> it = cVar.h().iterator();
        while (it.hasNext()) {
            b((yi.c) it.next());
        }
    }
}

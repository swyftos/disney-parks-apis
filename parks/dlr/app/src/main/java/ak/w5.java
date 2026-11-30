package ak;

import android.graphics.Bitmap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nIndividualRecyclableViewAppearance.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndividualRecyclableViewAppearance.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/viewappearance/IndividualRecyclableViewAppearance\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,114:1\n1855#2,2:115\n*S KotlinDebug\n*F\n+ 1 IndividualRecyclableViewAppearance.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/viewappearance/IndividualRecyclableViewAppearance\n*L\n59#1:115,2\n*E\n"})
public final class w5 extends ba {

    @NotNull
    public final fj.e h;

    @NotNull
    public final d9 i;

    @NotNull
    public final ln j;

    @NotNull
    public final yi.a k;

    @NotNull
    public final cj.c l;

    public w5(fj.e eVar) {
        d9 d9Var = new d9();
        jg.a aVar = new jg.a();
        hd hdVar = new hd();
        sc scVar = new sc(0);
        ln lnVar = new ln();
        kh khVar = new kh();
        jf jfVar = new jf();
        yi.a aVar2 = new yi.a(1, 1, null, null, 12, null);
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(d9Var, "recyclableBitmapScale");
        Intrinsics.checkNotNullParameter(aVar, "bitmapPixelFactory");
        Intrinsics.checkNotNullParameter(hdVar, "bitmapColorAnalyzer");
        Intrinsics.checkNotNullParameter(scVar, "bitmapChangeDetector");
        Intrinsics.checkNotNullParameter(lnVar, "viewMasker");
        Intrinsics.checkNotNullParameter(khVar, "perceptualHashGenerator");
        Intrinsics.checkNotNullParameter(jfVar, "bitmapHashCache");
        Intrinsics.checkNotNullParameter(aVar2, "reusableCropBitmap");
        super(d9Var, aVar, hdVar, scVar, khVar, new he(), jfVar);
        this.h = eVar;
        this.i = d9Var;
        this.j = lnVar;
        this.k = aVar2;
        this.l = new cj.c("IndividualRecyclableViewAppearance");
    }

    @Override // ak.ba
    public final void d(@NotNull yi.c cVar, @NotNull gn.c cVar2) {
        Intrinsics.checkNotNullParameter(cVar, "root");
        Intrinsics.checkNotNullParameter(cVar2, "screenCaptureResult");
        h(cVar);
        b();
    }

    @Override // ak.ba
    public final boolean f() {
        return true;
    }

    public final void g(yi.c cVar) {
        Unit unit;
        Integer backgroundColor;
        if (cVar.getIsTransparent()) {
            Intrinsics.checkNotNullParameter(cVar, "<this>");
            cVar.Q(0);
            cVar.q0(null);
            cVar.X(null);
            return;
        }
        yi.d renderer = cVar.getRenderer();
        if (renderer == null || (backgroundColor = renderer.getBackgroundColor()) == null) {
            unit = null;
        } else {
            cVar.Q(backgroundColor.intValue());
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            yi.d renderer2 = cVar.getRenderer();
            Bitmap bitmap = renderer2 != null ? renderer2.getBitmap() : null;
            if (bitmap != null) {
                this.k.f(bitmap, (int) (cVar.getPosX() - cVar.getOriginalPosX()), (int) (cVar.getPosY() - cVar.getOriginalPosY()), cVar.getWidth(), cVar.getHeight(), this.h.t(cVar.getWidth()), this.h.t(cVar.getHeight()));
                jg jgVarA = a(this.k.getBitmap(), cVar);
                ln lnVar = this.j;
                Bitmap bitmap2 = this.k.getBitmap();
                d9 d9Var = this.i;
                lnVar.getClass();
                Bitmap bitmapA = ln.a(bitmap2, cVar, d9Var);
                c(cVar, jgVarA);
                Intrinsics.checkNotNullParameter(cVar, "viewLight");
                Intrinsics.checkNotNullParameter(bitmapA, "viewBitmap");
                Intrinsics.checkNotNullParameter(jgVarA, "scaledDownBitmapPixel");
                if (jgVarA.c != 1 || jgVarA.e >= 0.1d) {
                    e(bitmapA, cVar);
                    return;
                }
                Intrinsics.checkNotNullParameter(cVar, "viewLight");
                Intrinsics.checkNotNullParameter(jgVarA, "bitmapPixel");
                cVar.Q(jgVarA.b | (-16777216));
                cVar.q0(null);
                cVar.X(null);
            }
        }
    }

    public final void h(yi.c cVar) {
        try {
            if (!cVar.getIsWebView()) {
                g(cVar);
            }
        } catch (Exception e) {
            wd.a(this.l, "Fatal error processing: " + cVar, e);
        }
        Iterator<T> it = cVar.h().iterator();
        while (it.hasNext()) {
            h((yi.c) it.next());
        }
    }
}

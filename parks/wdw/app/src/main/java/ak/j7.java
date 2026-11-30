package ak;

import android.graphics.Bitmap;
import com.assaabloy.seos.access.apdu.ApduCommand;
import java.util.LinkedList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class j7 extends ba {

    @NotNull
    public final q9 h;

    @NotNull
    public final ln i;

    @NotNull
    public final d9 j;

    public j7() {
        q9 q9Var = new q9();
        ln lnVar = new ln();
        d9 d9Var = new d9();
        jg.a aVar = new jg.a();
        hd hdVar = new hd();
        sc scVar = new sc(0);
        kh khVar = new kh();
        he heVar = new he();
        jf jfVar = new jf();
        Intrinsics.checkNotNullParameter(q9Var, "reduceBorderBetweenViews");
        Intrinsics.checkNotNullParameter(lnVar, "viewMasker");
        Intrinsics.checkNotNullParameter(d9Var, "recyclableBitmapScale");
        Intrinsics.checkNotNullParameter(aVar, "bitmapPixelFactory");
        Intrinsics.checkNotNullParameter(hdVar, "bitmapColorAnalyzer");
        Intrinsics.checkNotNullParameter(scVar, "bitmapChangeDetector");
        Intrinsics.checkNotNullParameter(khVar, "perceptualHashGenerator");
        Intrinsics.checkNotNullParameter(heVar, "bitmapCompressor");
        Intrinsics.checkNotNullParameter(jfVar, "bitmapHashCache");
        super(d9Var, aVar, hdVar, scVar, khVar, heVar, jfVar);
        this.h = q9Var;
        this.i = lnVar;
        this.j = d9Var;
    }

    @Override // ak.ba
    public final void d(@NotNull yi.c cVar, @NotNull gn.c cVar2) {
        Intrinsics.checkNotNullParameter(cVar, "root");
        Intrinsics.checkNotNullParameter(cVar2, "screenCaptureResult");
        Pair<LinkedList<yi.c>, LinkedList<yi.c>> pairV0 = cVar.v0();
        for (yi.c cVar3 : (LinkedList) pairV0.getFirst()) {
            Intrinsics.checkNotNullExpressionValue(cVar3, "viewLight");
            g(cVar3, cVar2);
        }
        for (yi.c cVar4 : (LinkedList) pairV0.getSecond()) {
            Intrinsics.checkNotNullExpressionValue(cVar4, "viewLight");
            g(cVar4, cVar2);
        }
        b();
    }

    @Override // ak.ba
    public final boolean f() {
        return false;
    }

    public final void g(yi.c cVar, gn.c cVar2) {
        if (cVar.getIsTransparent()) {
            Intrinsics.checkNotNullParameter(cVar, "<this>");
            cVar.Q(0);
            cVar.q0(null);
            cVar.X(null);
            return;
        }
        cVar2.getClass();
        Intrinsics.checkNotNullParameter(cVar, "view");
        int iRoundToInt = MathKt.roundToInt(cVar.getPosX() / cVar2.c);
        int iRoundToInt2 = MathKt.roundToInt(cVar.getPosY() / cVar2.c);
        int iRoundToInt3 = MathKt.roundToInt(cVar.getWidth() / cVar2.c);
        int iRoundToInt4 = MathKt.roundToInt(cVar.getHeight() / cVar2.c);
        cVar2.b.e(cVar2.a.getBitmap(), iRoundToInt, iRoundToInt2, iRoundToInt3, iRoundToInt4);
        cVar2.a.a(iRoundToInt, iRoundToInt2, iRoundToInt3, iRoundToInt4);
        Bitmap bitmap = cVar2.b.getBitmap();
        jg jgVarA = a(bitmap, cVar);
        q9 q9Var = this.h;
        q9Var.getClass();
        Intrinsics.checkNotNullParameter(bitmap, "viewBitmap");
        Intrinsics.checkNotNullParameter(jgVarA, "bitmapPixel");
        int i = jgVarA.b;
        int i2 = i | (-16777216);
        int i3 = (i >> 24) & ApduCommand.APDU_DATA_MAX_LENGTH;
        if (i3 != 0 && i3 != 255) {
            q9Var.a.i(bitmap, bitmap.getWidth(), bitmap.getHeight(), i2);
            bitmap = q9Var.a.getBitmap();
        }
        ln lnVar = this.i;
        d9 d9Var = this.j;
        lnVar.getClass();
        Bitmap bitmapA = ln.a(bitmap, cVar, d9Var);
        c(cVar, jgVarA);
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(bitmapA, "viewBitmap");
        Intrinsics.checkNotNullParameter(jgVarA, "scaledDownBitmapPixel");
        if (jgVarA.c == 1) {
            Intrinsics.checkNotNullParameter(cVar, "viewLight");
            Intrinsics.checkNotNullParameter(jgVarA, "bitmapPixel");
            cVar.Q(jgVarA.b | (-16777216));
            cVar.q0(null);
            cVar.X(null);
            return;
        }
        if (((jgVarA.b >> 24) & ApduCommand.APDU_DATA_MAX_LENGTH) != 0) {
            e(bitmapA, cVar);
            return;
        }
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        cVar.Q(0);
        cVar.q0(null);
        cVar.X(null);
    }
}

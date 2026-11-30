package j2;

import androidx.compose.ui.graphics.a1;
import androidx.compose.ui.graphics.b1;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x;
import androidx.compose.ui.graphics.z0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007JF\u0010\u0013\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\u0002\b\u0011¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bR*\u0010#\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010\u001d\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010'R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010)R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lj2/a;", "", "<init>", "()V", "Lg2/f;", "", "a", "(Lg2/f;)V", "Landroidx/compose/ui/graphics/a1;", "config", "Lu3/r;", "size", "Lu3/d;", "density", "Lu3/t;", "layoutDirection", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "b", "(IJLu3/d;Lu3/t;Lkotlin/jvm/functions/Function1;)V", "target", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "c", "(Lg2/f;FLandroidx/compose/ui/graphics/j0;)V", "Landroidx/compose/ui/graphics/z0;", "Landroidx/compose/ui/graphics/z0;", "d", "()Landroidx/compose/ui/graphics/z0;", "setMCachedImage", "(Landroidx/compose/ui/graphics/z0;)V", "getMCachedImage$annotations", "mCachedImage", "Landroidx/compose/ui/graphics/c0;", "Landroidx/compose/ui/graphics/c0;", "cachedCanvas", "Lu3/d;", "scopeDensity", "Lu3/t;", "e", "J", "f", "I", "Lg2/a;", "g", "Lg2/a;", "cacheScope", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawCache.kt\nandroidx/compose/ui/graphics/vector/DrawCache\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,107:1\n54#2:108\n59#2:110\n54#2:112\n59#2:114\n85#3:109\n90#3:111\n85#3:113\n90#3:115\n536#4,17:116\n57#5,4:133\n*S KotlinDebug\n*F\n+ 1 DrawCache.kt\nandroidx/compose/ui/graphics/vector/DrawCache\n*L\n70#1:108\n71#1:110\n74#1:112\n74#1:114\n70#1:109\n71#1:111\n74#1:113\n74#1:115\n82#1:116,17\n92#1:133,4\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private z0 mCachedImage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private c0 cachedCanvas;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private u3.d scopeDensity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private t layoutDirection = t.Ltr;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long size = u3.r.INSTANCE.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int config = a1.INSTANCE.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final g2.a cacheScope = new g2.a();

    private final void a(g2.f fVar) {
        g2.f.L1(fVar, i0.INSTANCE.a(), 0L, 0L, 0.0f, null, null, x.INSTANCE.a(), 62, null);
    }

    public final void b(int config, long size, u3.d density, t layoutDirection, Function1<? super g2.f, Unit> block) {
        this.scopeDensity = density;
        this.layoutDirection = layoutDirection;
        z0 z0VarB = this.mCachedImage;
        c0 c0VarA = this.cachedCanvas;
        if (z0VarB == null || c0VarA == null || ((int) (size >> 32)) > z0VarB.getWidth() || ((int) (size & 4294967295L)) > z0VarB.getHeight() || !a1.i(this.config, config)) {
            z0VarB = b1.b((int) (size >> 32), (int) (4294967295L & size), config, false, null, 24, null);
            c0VarA = e0.a(z0VarB);
            this.mCachedImage = z0VarB;
            this.cachedCanvas = c0VarA;
            this.config = config;
        }
        this.size = size;
        g2.a aVar = this.cacheScope;
        long jD = u3.s.d(size);
        g2.a.DrawParams drawParams = aVar.getDrawParams();
        u3.d density2 = drawParams.getDensity();
        t layoutDirection2 = drawParams.getLayoutDirection();
        c0 canvas = drawParams.getCanvas();
        long size2 = drawParams.getSize();
        g2.a.DrawParams drawParams2 = aVar.getDrawParams();
        drawParams2.j(density);
        drawParams2.k(layoutDirection);
        drawParams2.i(c0VarA);
        drawParams2.l(jD);
        c0VarA.u();
        a(aVar);
        block.invoke(aVar);
        c0VarA.n();
        g2.a.DrawParams drawParams3 = aVar.getDrawParams();
        drawParams3.j(density2);
        drawParams3.k(layoutDirection2);
        drawParams3.i(canvas);
        drawParams3.l(size2);
        z0VarB.a();
    }

    public final void c(g2.f target, float alpha, j0 colorFilter) {
        z0 z0Var = this.mCachedImage;
        if (!(z0Var != null)) {
            t2.a.b("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        g2.f.t1(target, z0Var, 0L, this.size, 0L, 0L, alpha, null, colorFilter, 0, 0, 858, null);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final z0 getMCachedImage() {
        return this.mCachedImage;
    }
}

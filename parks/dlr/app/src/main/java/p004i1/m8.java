package p004i1;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.a;
import x2.c0;
import z2.e0;
import z2.h;
import z2.i;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0019\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Li1/m8;", "Landroidx/compose/ui/e$c;", "Lz2/h;", "Lz2/e0;", "<init>", "()V", "", "sizePx", "Landroidx/compose/ui/layout/v;", "placeable", "", "P2", "(ILandroidx/compose/ui/layout/v;)V", "", "Lx2/a;", "N2", "()Ljava/util/Map;", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "a", "Ljava/util/Map;", "alignmentLinesCache", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInteractiveComponentSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InteractiveComponentSize.kt\nandroidx/compose/material3/MinimumInteractiveModifierNode\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,200:1\n113#2:201\n152#2:202\n97#2:203\n113#2:204\n97#2:205\n26#3:206\n26#3:207\n1#4:208\n*S KotlinDebug\n*F\n+ 1 InteractiveComponentSize.kt\nandroidx/compose/material3/MinimumInteractiveModifierNode\n*L\n102#1:201\n102#1:202\n104#1:203\n104#1:204\n106#1:205\n151#1:206\n153#1:207\n*E\n"})
public final class m8 extends e.c implements h, e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Map<a, Integer> alignmentLinesCache;

    private final Map<a, Integer> N2() {
        Map<a, Integer> map = this.alignmentLinesCache;
        if (map != null) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(2);
        this.alignmentLinesCache = linkedHashMap;
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O2(int i6, v vVar, int i7, v.a aVar) {
        v.a.K(aVar, vVar, MathKt.roundToInt((i6 - vVar.getWidth()) / 2.0f), MathKt.roundToInt((i7 - vVar.getHeight()) / 2.0f), 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    private final void P2(int sizePx, v placeable) {
        Map<a, Integer> mapN2 = N2();
        mapN2.put(w7.f(), Integer.valueOf(RangesKt.coerceAtLeast(Math.round((sizePx - placeable.getWidth()) / 2.0f), 0)));
        mapN2.put(w7.g(), Integer.valueOf(RangesKt.coerceAtLeast(Math.round((sizePx - placeable.getHeight()) / 2.0f), 0)));
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull m mVar, @NotNull c0 c0Var, long j6) {
        float f6 = 0;
        float fH = x3.h.h(RangesKt.coerceAtLeast(((x3.h) i.a(this, w7.e())).getValue(), x3.h.h(f6)));
        final v vVarU0 = c0Var.u0(j6);
        boolean z5 = getIsAttached() && !Float.isNaN(fH) && x3.h.g(fH, x3.h.h(f6)) > 0;
        int iR1 = Float.isNaN(fH) ? 0 : mVar.r1(fH);
        final int iMax = z5 ? Math.max(vVarU0.getWidth(), iR1) : vVarU0.getWidth();
        final int iMax2 = z5 ? Math.max(vVarU0.getHeight(), iR1) : vVarU0.getHeight();
        if (z5) {
            P2(iR1, vVarU0);
        }
        Map<a, Integer> mapEmptyMap = this.alignmentLinesCache;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        return mVar.E1(iMax, iMax2, mapEmptyMap, new Function1() { // from class: i1.l8
            public final Object invoke(Object obj) {
                return m8.O2(iMax, vVarU0, iMax2, (v.a) obj);
            }
        });
    }
}

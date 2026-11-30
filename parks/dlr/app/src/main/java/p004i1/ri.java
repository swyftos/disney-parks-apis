package p004i1;

import a0.a1;
import a0.i2;
import a0.q3;
import a0.t2;
import a0.w2;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.t1;
import androidx.compose.ui.graphics.e1;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.s0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.y0;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.p3;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.y1;
import androidx.core.app.NotificationCompat;
import j1.f0;
import j1.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.b3;
import p008n1.h0;
import p008n1.i0;
import p008n1.m;
import p008n1.q4;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import v1.v;
import x2.c0;
import x2.d0;
import x2.e0;
import x2.r;
import x2.s;
import x3.b;
import x3.h;
import x3.t;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a\u0080\u0001\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001as\u0010\u001e\u001a\u00020\u0004*\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00162\b\b\u0002\u0010\u001d\u001a\u00020\u00162\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a-\u0010$\u001a\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\r2\b\b\u0002\u0010!\u001a\u00020\r2\b\b\u0002\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%\u001a!\u0010(\u001a\u00020\t*\u00020\t2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0&H\u0000¢\u0006\u0004\b(\u0010)\u001a'\u00100\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b0\u00101\u001aT\u0010<\u001a\u00020\t*\u00020\t2\f\u00104\u001a\b\u0012\u0004\u0012\u000203022\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\u0019\u0010;\u001a\u0015\u0012\u0004\u0012\u000209\u0012\u0006\u0012\u0004\u0018\u00010:0\u0002¢\u0006\u0002\b\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b<\u0010=\"\u001a\u0010B\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u001a\u0010E\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010?\u001a\u0004\bD\u0010A\"\u001a\u0010H\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\bF\u0010?\u001a\u0004\bG\u0010A\"\u0014\u0010J\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010?\"\u0014\u0010L\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010?\"\u001a\u0010R\u001a\u00020M8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u001a\u0010T\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010?\u001a\u0004\bS\u0010A\"\u001a\u0010W\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\bU\u0010?\u001a\u0004\bV\u0010A\"\u0014\u0010Y\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010?\"\u0014\u0010Z\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010?\"\u001a\u0010]\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b[\u0010?\u001a\u0004\b\\\u0010A\"\u001a\u0010`\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b^\u0010?\u001a\u0004\b_\u0010A¨\u0006c²\u0006\f\u0010a\u001a\u00020*8\nX\u008a\u0084\u0002²\u0006\f\u0010b\u001a\u00020*8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/window/q;", "positionProvider", "Lkotlin/Function1;", "Li1/ui;", "", "Lkotlin/ExtensionFunctionType;", "tooltip", "Li1/wi;", "state", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "onDismissRequest", "", "focusable", "enableUserInput", "hasAction", "content", "j", "(Landroidx/compose/ui/window/q;Lkotlin/jvm/functions/Function3;Li1/wi;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Ln1/m;II)V", "Landroidx/compose/ui/graphics/x1;", "caretShape", "Lx3/h;", "maxWidth", "shape", "Landroidx/compose/ui/graphics/i0;", "contentColor", "containerColor", "tonalElevation", "shadowElevation", "g", "(Li1/ui;Landroidx/compose/ui/e;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/x1;JJFFLkotlin/jvm/functions/Function2;Ln1/m;II)V", "initialIsVisible", "isPersistent", "Landroidx/compose/foundation/t1;", "mutatorMutex", "v", "(ZZLandroidx/compose/foundation/t1;Ln1/m;II)Li1/wi;", "La0/i2;", "transition", "m", "(Landroidx/compose/ui/e;La0/i2;)Landroidx/compose/ui/e;", "", "tooltipWidth", "", "screenWidthPx", "Lh2/g;", "anchorBounds", "n", "(FILh2/g;)F", "Ln1/b2;", "Landroidx/compose/ui/graphics/e1;", "transformationMatrix", "Lx3/d;", "density", "Lx3/r;", "windowContainerSize", "Landroidx/compose/ui/layout/m;", "Lx2/r;", "getAnchorLayoutCoordinates", "s", "(Landroidx/compose/ui/e;Ln1/b2;Lx3/d;JLkotlin/jvm/functions/Function1;Landroidx/compose/ui/window/q;)Landroidx/compose/ui/e;", "a", "F", "p", "()F", "SpacingBetweenTooltipAndAnchor", "b", "q", "TooltipMinHeight", "c", "r", "TooltipMinWidth", "d", "PlainTooltipVerticalPadding", "e", "PlainTooltipHorizontalPadding", "Landroidx/compose/foundation/layout/s2;", "f", "Landroidx/compose/foundation/layout/s2;", "o", "()Landroidx/compose/foundation/layout/s2;", "PlainTooltipContentPadding", "getRichTooltipHorizontalPadding", "RichTooltipHorizontalPadding", "h", "getHeightToSubheadFirstLine", "HeightToSubheadFirstLine", "i", "HeightFromSubheadToTextFirstLine", "TextBottomPadding", "k", "getActionLabelMinHeight", "ActionLabelMinHeight", "l", "getActionLabelBottomPadding", "ActionLabelBottomPadding", "scale", "alpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1654:1\n1282#2,6:1655\n1282#2,6:1661\n1282#2,6:1671\n1282#2,6:1679\n1282#2,6:1685\n1282#2,6:1691\n1282#2,6:1699\n1282#2,6:1705\n1282#2,6:1711\n113#3:1667\n113#3:1668\n113#3:1669\n113#3:1670\n113#3:1751\n113#3:1752\n113#3:1753\n113#3:1754\n113#3:1755\n113#3:1756\n113#3:1757\n113#3:1758\n113#3:1759\n113#3:1760\n113#3:1761\n75#4:1677\n75#4:1678\n75#4:1697\n75#4:1698\n110#5:1717\n54#6:1718\n59#6:1720\n85#7:1719\n90#7:1721\n53#7,3:1723\n53#7,3:1727\n53#7,3:1731\n53#7,3:1735\n53#7,3:1739\n53#7,3:1743\n60#7:1747\n70#7:1750\n30#8:1722\n30#8:1726\n30#8:1730\n30#8:1734\n30#8:1738\n30#8:1742\n65#9:1746\n69#9:1749\n22#10:1748\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt\n*L\n313#1:1655,6\n314#1:1661,6\n435#1:1671,6\n443#1:1679,6\n448#1:1685,6\n547#1:1691,6\n555#1:1699,6\n560#1:1705,6\n963#1:1711,6\n386#1:1667\n387#1:1668\n428#1:1669\n429#1:1670\n1641#1:1751\n1642#1:1752\n1643#1:1753\n1644#1:1754\n1645#1:1755\n1648#1:1756\n1649#1:1757\n1650#1:1758\n1651#1:1759\n1652#1:1760\n1653#1:1761\n436#1:1677\n437#1:1678\n548#1:1697\n549#1:1698\n1263#1:1717\n1330#1:1718\n1331#1:1720\n1330#1:1719\n1331#1:1721\n1405#1:1723,3\n1418#1:1727,3\n1440#1:1731,3\n1462#1:1735,3\n1465#1:1739,3\n1472#1:1743,3\n1477#1:1747\n1477#1:1750\n1405#1:1722\n1418#1:1726\n1440#1:1730\n1462#1:1734\n1465#1:1738\n1472#1:1742\n1477#1:1746\n1477#1:1749\n1477#1:1748\n*E\n"})
public final class ri {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f14913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f14914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f14915c = h.h(40);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f14916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f14917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final s2 f14918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f14919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f14920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f14921i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f14922j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f14923k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f14924l;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$PlainTooltip$4\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1654:1\n70#2:1655\n67#2,9:1656\n77#2:1695\n79#3,6:1665\n86#3,3:1680\n89#3,2:1689\n93#3:1694\n347#4,9:1671\n356#4,3:1691\n4206#5,6:1683\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$PlainTooltip$4\n*L\n463#1:1655\n463#1:1656,9\n463#1:1695\n463#1:1665,6\n463#1:1680,3\n463#1:1689,2\n463#1:1694\n463#1:1671,9\n463#1:1691,3\n463#1:1683,6\n*E\n"})
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f14925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f14926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f14927c;

        /* JADX WARN: Multi-variable type inference failed */
        a(float f6, long j6, Function2<? super m, ? super Integer, Unit> function2) {
            this.f14925a = f6;
            this.f14926b = j6;
            this.f14927c = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1573998995, i6, -1, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.kt:462)");
            }
            androidx.compose.ui.e eVarL = p2.l(i3.v(androidx.compose.ui.e.INSTANCE, ri.r(), ri.q(), this.f14925a, 0.0f, 8, null), ri.o());
            long j6 = this.f14926b;
            Function2<m, Integer, Unit> function2 = this.f14927c;
            d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarL);
            g.Companion companion = g.INSTANCE;
            Function0<g> function0A = companion.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion.e());
            z4.b(mVarA, i0VarF, companion.g());
            Function2<g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            h0.d(new x2[]{r2.a().d(androidx.compose.ui.graphics.i0.m(j6)), jg.q().d(hj.e(m1.h0.f18415a.d(), mVar, 6))}, function2, mVar, x2.f19849i);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$TooltipBox$3\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1654:1\n70#2:1655\n67#2,9:1656\n77#2:1695\n79#3,6:1665\n86#3,3:1680\n89#3,2:1689\n93#3:1694\n347#4,9:1671\n356#4,3:1691\n4206#5,6:1683\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$TooltipBox$3\n*L\n322#1:1655\n322#1:1656,9\n322#1:1695\n322#1:1665,6\n322#1:1680,3\n322#1:1689,2\n322#1:1694\n322#1:1671,9\n322#1:1691,3\n322#1:1683,6\n*E\n"})
    static final class b implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i2<Boolean> f14928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<ui, m, Integer, Unit> f14929b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ vi f14930c;

        /* JADX WARN: Multi-variable type inference failed */
        b(i2<Boolean> i2Var, Function3<? super ui, ? super m, ? super Integer, Unit> function3, vi viVar) {
            this.f14928a = i2Var;
            this.f14929b = function3;
            this.f14930c = viVar;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-527401546, i6, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:321)");
            }
            androidx.compose.ui.e eVarM = ri.m(androidx.compose.ui.e.INSTANCE, this.f14928a);
            Function3<ui, m, Integer, Unit> function3 = this.f14929b;
            vi viVar = this.f14930c;
            d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarM);
            g.Companion companion = g.INSTANCE;
            Function0<g> function0A = companion.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion.e());
            z4.b(mVarA, i0VarF, companion.g());
            Function2<g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function3.invoke(viVar, mVar, 6);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$TooltipBox$wrappedContent$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1654:1\n1282#2,6:1655\n70#3:1661\n67#3,9:1662\n77#3:1701\n79#4,6:1671\n86#4,3:1686\n89#4,2:1695\n93#4:1700\n347#5,9:1677\n356#5,3:1697\n4206#6,6:1689\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$TooltipBox$wrappedContent$1\n*L\n317#1:1655,6\n317#1:1661\n317#1:1662,9\n317#1:1701\n317#1:1671,6\n317#1:1686,3\n317#1:1695,2\n317#1:1700\n317#1:1677,9\n317#1:1697,3\n317#1:1689,6\n*E\n"})
    static final class c implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b2<r> f14931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f14932b;

        /* JADX WARN: Multi-variable type inference failed */
        c(b2<r> b2Var, Function2<? super m, ? super Integer, Unit> function2) {
            this.f14931a = b2Var;
            this.f14932b = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(b2 b2Var, r rVar) {
            b2Var.setValue(rVar);
            return Unit.INSTANCE;
        }

        public final void b(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-23901870, i6, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:316)");
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            final b2<r> b2Var = this.f14931a;
            Object objN = mVar.N();
            if (objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.si
                    public final Object invoke(Object obj) {
                        return ri.c.c(b2Var, (r) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarA = o.a(companion, (Function1) objN);
            Function2<m, Integer, Unit> function2 = this.f14932b;
            d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarA);
            g.Companion companion2 = g.INSTANCE;
            Function0<g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVar, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Tooltip.kt\nandroidx/compose/material3/TooltipKt\n*L\n1#1,110:1\n1264#2,3:111\n*E\n"})
    public static final class d extends Lambda implements Function1<y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ i2 f14933l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(i2 i2Var) {
            super(1);
            this.f14933l = i2Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(y1 y1Var) {
            y1Var.d("animateTooltip");
            y1Var.getProperties().a("transition", this.f14933l);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$animateTooltip$2\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1654:1\n1925#2:1655\n1832#2,7:1656\n1925#2:1663\n1832#2,7:1664\n85#3:1671\n85#3:1672\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$animateTooltip$2\n*L\n1272#1:1655\n1272#1:1656,7\n1280#1:1663\n1280#1:1664,7\n1272#1:1671\n1280#1:1672\n*E\n"})
    static final class e implements Function3<androidx.compose.ui.e, m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i2<Boolean> f14934a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function3<i2.b<Boolean>, m, Integer, a0.h0<Float>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a0.h0<Float> f14935a;

            a(a0.h0<Float> h0Var) {
                this.f14935a = h0Var;
            }

            public final a0.h0<Float> a(i2.b<Boolean> bVar, m mVar, int i6) {
                mVar.s(-281714272);
                if (w.P()) {
                    w.Y(-281714272, i6, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1280)");
                }
                a0.h0<Float> h0Var = this.f14935a;
                if (w.P()) {
                    w.X();
                }
                mVar.q();
                return h0Var;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a((i2.b) obj, (m) obj2, ((Number) obj3).intValue());
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class b implements Function3<i2.b<Boolean>, m, Integer, a0.h0<Float>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a0.h0<Float> f14936a;

            b(a0.h0<Float> h0Var) {
                this.f14936a = h0Var;
            }

            public final a0.h0<Float> a(i2.b<Boolean> bVar, m mVar, int i6) {
                mVar.s(386845748);
                if (w.P()) {
                    w.Y(386845748, i6, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1272)");
                }
                a0.h0<Float> h0Var = this.f14936a;
                if (w.P()) {
                    w.X();
                }
                mVar.q();
                return h0Var;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a((i2.b) obj, (m) obj2, ((Number) obj3).intValue());
            }
        }

        e(i2<Boolean> i2Var) {
            this.f14934a = i2Var;
        }

        private static final float b(v4<Float> v4Var) {
            return v4Var.getValue().floatValue();
        }

        private static final float c(v4<Float> v4Var) {
            return v4Var.getValue().floatValue();
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, m mVar, int i6) {
            mVar.s(-1498516085);
            if (w.P()) {
                w.Y(-1498516085, i6, -1, "androidx.compose.material3.animateTooltip.<anonymous> (Tooltip.kt:1268)");
            }
            a0.h0 h0VarB = s9.b(b0.FastSpatial, mVar, 6);
            a0.h0 h0VarB2 = s9.b(b0.FastEffects, mVar, 6);
            i2<Boolean> i2Var = this.f14934a;
            b bVar = new b(h0VarB);
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            w2<Float, a0.o> w2VarO = q3.O(floatCompanionObject);
            boolean zBooleanValue = i2Var.p().booleanValue();
            mVar.s(-1553362193);
            if (w.P()) {
                w.Y(-1553362193, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1275)");
            }
            float f6 = zBooleanValue ? 1.0f : 0.8f;
            if (w.P()) {
                w.X();
            }
            mVar.q();
            Float fValueOf = Float.valueOf(f6);
            boolean zBooleanValue2 = i2Var.w().booleanValue();
            mVar.s(-1553362193);
            if (w.P()) {
                w.Y(-1553362193, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1275)");
            }
            float f7 = zBooleanValue2 ? 1.0f : 0.8f;
            if (w.P()) {
                w.X();
            }
            mVar.q();
            v4 v4VarT = t2.t(i2Var, fValueOf, Float.valueOf(f7), (a0.h0) bVar.invoke(i2Var.u(), mVar, 0), w2VarO, "tooltip transition: scaling", mVar, 196608);
            i2<Boolean> i2Var2 = this.f14934a;
            a aVar = new a(h0VarB2);
            w2<Float, a0.o> w2VarO2 = q3.O(floatCompanionObject);
            boolean zBooleanValue3 = i2Var2.p().booleanValue();
            mVar.s(2073045083);
            if (w.P()) {
                w.Y(2073045083, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1283)");
            }
            float f8 = zBooleanValue3 ? 1.0f : 0.0f;
            if (w.P()) {
                w.X();
            }
            mVar.q();
            Float fValueOf2 = Float.valueOf(f8);
            boolean zBooleanValue4 = i2Var2.w().booleanValue();
            mVar.s(2073045083);
            if (w.P()) {
                w.Y(2073045083, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1283)");
            }
            float f9 = zBooleanValue4 ? 1.0f : 0.0f;
            if (w.P()) {
                w.X();
            }
            mVar.q();
            androidx.compose.ui.e eVarB = w0.b(eVar, (124895 & 1) != 0 ? 1.0f : b(v4VarT), (124895 & 2) != 0 ? 1.0f : b(v4VarT), (124895 & 4) == 0 ? c(t2.t(i2Var2, fValueOf2, Float.valueOf(f9), (a0.h0) aVar.invoke(i2Var2.u(), mVar, 0), w2VarO2, "tooltip transition: alpha", mVar, 196608)) : 1.0f, (124895 & 8) != 0 ? 0.0f : 0.0f, (124895 & 16) != 0 ? 0.0f : 0.0f, (124895 & 32) != 0 ? 0.0f : 0.0f, (124895 & 64) != 0 ? 0.0f : 0.0f, (124895 & 128) != 0 ? 0.0f : 0.0f, (124895 & 256) == 0 ? 0.0f : 0.0f, (124895 & 512) != 0 ? 8.0f : 0.0f, (124895 & 1024) != 0 ? f2.INSTANCE.a() : 0L, (124895 & 2048) != 0 ? q1.a() : null, (124895 & NotificationCompat.FLAG_BUBBLE) != 0 ? false : false, (124895 & 8192) != 0 ? null : null, (124895 & 16384) != 0 ? y0.a() : 0L, (32768 & 124895) != 0 ? y0.a() : 0L, (124895 & 65536) != 0 ? s0.INSTANCE.a() : 0);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return eVarB;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    static {
        float f6 = 4;
        f14913a = h.h(f6);
        float f7 = 24;
        f14914b = h.h(f7);
        float fH = h.h(f6);
        f14916d = fH;
        float f8 = 8;
        float fH2 = h.h(f8);
        f14917e = fH2;
        f14918f = p2.f(fH2, fH);
        float f9 = 16;
        f14919g = h.h(f9);
        f14920h = h.h(28);
        f14921i = h.h(f7);
        f14922j = h.h(f9);
        f14923k = h.h(36);
        f14924l = h.h(f8);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0125  */
    /* JADX WARN: Code duplicated, block: B:105:0x0128  */
    /* JADX WARN: Code duplicated, block: B:107:0x012c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0132  */
    /* JADX WARN: Code duplicated, block: B:110:0x0135  */
    /* JADX WARN: Code duplicated, block: B:114:0x0145  */
    /* JADX WARN: Code duplicated, block: B:115:0x0147  */
    /* JADX WARN: Code duplicated, block: B:118:0x0150  */
    /* JADX WARN: Code duplicated, block: B:120:0x015e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0193  */
    /* JADX WARN: Code duplicated, block: B:137:0x0198  */
    /* JADX WARN: Code duplicated, block: B:139:0x019b  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:153:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:160:0x0200  */
    /* JADX WARN: Code duplicated, block: B:162:0x0208  */
    /* JADX WARN: Code duplicated, block: B:164:0x021a  */
    /* JADX WARN: Code duplicated, block: B:167:0x024b  */
    /* JADX WARN: Code duplicated, block: B:173:0x0258  */
    /* JADX WARN: Code duplicated, block: B:176:0x025f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0265  */
    /* JADX WARN: Code duplicated, block: B:181:0x0291  */
    /* JADX WARN: Code duplicated, block: B:183:0x0297  */
    /* JADX WARN: Code duplicated, block: B:189:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:190:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:193:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:195:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:197:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:200:0x030a  */
    /* JADX WARN: Code duplicated, block: B:202:0x031a  */
    /* JADX WARN: Code duplicated, block: B:205:0x0331  */
    /* JADX WARN: Code duplicated, block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:93:0x0103  */
    /* JADX WARN: Code duplicated, block: B:95:0x010a  */
    /* JADX WARN: Code duplicated, block: B:97:0x010e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0118  */
    public static final void g(@NotNull final ui uiVar, @Nullable androidx.compose.ui.e eVar, @Nullable x1 x1Var, float f6, @Nullable x1 x1Var2, long j6, long j7, float f7, float f8, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        x1 x1Var3;
        int i10;
        int i11;
        float fD;
        int i12;
        x1 x1VarB;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z5;
        m mVar2;
        final float f9;
        final androidx.compose.ui.e eVar3;
        final x1 x1Var4;
        final x1 x1Var5;
        final float f10;
        final long j8;
        final long j9;
        final float f11;
        w3 w3VarC;
        long jC;
        long jA;
        float fH;
        float fH2;
        float f12;
        int i20;
        long j10;
        long j11;
        androidx.compose.ui.e eVar4;
        x1 x1Var6;
        Object objN;
        m.Companion companion;
        b2 b2Var;
        boolean z6;
        Object objN2;
        boolean z7;
        boolean z8;
        Object objN3;
        int i21;
        m mVarA = mVar.A(-343758958);
        if ((Integer.MIN_VALUE & i7) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? mVarA.changed(uiVar) : mVarA.P(uiVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i22 = i7 & 1;
        if (i22 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 2;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    x1Var3 = x1Var;
                    if (mVarA.changed(x1Var3)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 4;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        fD = f6;
                        if (mVarA.u(fD)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    if ((i6 & 24576) == 0) {
                        if ((i7 & 8) == 0) {
                            x1VarB = x1Var2;
                            int i23 = mVarA.changed(x1VarB) ? 16384 : 8192;
                            i8 |= i23;
                        } else {
                            x1VarB = x1Var2;
                        }
                        i8 |= i23;
                    } else {
                        x1VarB = x1Var2;
                    }
                    if ((i6 & 196608) == 0) {
                        if ((i7 & 16) == 0) {
                            i13 = i22;
                            int i24 = mVarA.x(j6) ? 131072 : 65536;
                            i8 |= i24;
                        } else {
                            i13 = i22;
                        }
                        i8 |= i24;
                    } else {
                        i13 = i22;
                    }
                    if ((i6 & 1572864) != 0) {
                        if ((i7 & 32) == 0 || !mVarA.x(j7)) {
                            i21 = 524288;
                        } else {
                            i21 = 1048576;
                        }
                        i8 |= i21;
                    }
                    i14 = i7 & 64;
                    if (i14 != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (mVarA.u(f7)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i8 |= i15;
                    }
                    i16 = i7 & 128;
                    if (i16 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.u(f8)) {
                                i17 = 67108864;
                            } else {
                                i17 = 33554432;
                            }
                            i8 |= i17;
                        }
                        if ((i7 & 256) != 0) {
                            i8 |= 805306368;
                        } else if ((i6 & 805306368) == 0) {
                            if (mVarA.P(function2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((306783379 & i8) != 306783378) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i19 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0 || mVarA.p()) {
                                if (i13 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if (i9 != 0) {
                                    x1Var3 = null;
                                }
                                if (i11 != 0) {
                                    fD = ki.f14071a.d();
                                }
                                if ((i7 & 8) != 0) {
                                    i19 &= -57345;
                                    x1VarB = ki.f14071a.b(mVarA, 6);
                                }
                                if ((i7 & 16) != 0) {
                                    jC = ki.f14071a.c(mVarA, 6);
                                    i19 &= -458753;
                                } else {
                                    jC = j6;
                                }
                                if ((i7 & 32) != 0) {
                                    jA = ki.f14071a.a(mVarA, 6);
                                    i19 &= -3670017;
                                } else {
                                    jA = j7;
                                }
                                if (i14 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f7;
                                }
                                if (i16 != 0) {
                                    fH2 = h.h(0);
                                } else {
                                    fH2 = f8;
                                }
                                f12 = fD;
                                i20 = i19;
                                j10 = jA;
                                j11 = jC;
                            } else {
                                mVarA.n();
                                if ((i7 & 8) != 0) {
                                    i19 &= -57345;
                                }
                                if ((i7 & 16) != 0) {
                                    i19 &= -458753;
                                }
                                if ((i7 & 32) != 0) {
                                    i19 &= -3670017;
                                }
                                j11 = j6;
                                j10 = j7;
                                fH = f7;
                                fH2 = f8;
                                f12 = fD;
                                i20 = i19;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                            }
                            if (x1Var3 != null) {
                                mVarA.s(-1720477287);
                                objN = mVarA.N();
                                companion = m.INSTANCE;
                                if (objN == companion.a()) {
                                    objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                                    mVarA.G(objN);
                                }
                                b2Var = (b2) objN;
                                x3.d dVar = (x3.d) mVarA.l(g1.f());
                                long jA2 = ((p3) mVarA.l(g1.t())).a();
                                androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
                                if ((i20 & 14) != 4 || ((i20 & 8) != 0 && mVarA.P(uiVar))) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                objN2 = mVarA.N();
                                if (z6 || objN2 == companion.a()) {
                                    objN2 = new Function1() { // from class: i1.li
                                        public final Object invoke(Object obj) {
                                            return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                        }
                                    };
                                    mVarA.G(objN2);
                                }
                                androidx.compose.ui.e eVarThen = s(companion2, b2Var, dVar, jA2, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                                boolean z9 = (((57344 & i20) ^ 24576) <= 16384 && mVarA.changed(x1VarB)) || (i20 & 24576) == 16384;
                                if ((i20 & 896) == 256) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                z8 = z9 | z7;
                                objN3 = mVarA.N();
                                if (z8 || objN3 == companion.a()) {
                                    objN3 = new ji(b2Var, x1VarB, x1Var3);
                                    mVarA.G(objN3);
                                }
                                mVarA.q();
                                eVar4 = eVarThen;
                                x1Var6 = (ji) objN3;
                            } else {
                                mVarA.s(-1719831991);
                                mVarA.q();
                                eVar4 = eVar2;
                                x1Var6 = x1VarB;
                            }
                            long j12 = j11;
                            float f13 = f12;
                            int i25 = i20 >> 9;
                            mVar2 = mVarA;
                            gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j12, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i25) | (i25 & 458752), 72);
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar2;
                            x1Var5 = x1Var3;
                            f11 = fH;
                            f9 = fH2;
                            j8 = j12;
                            x1Var4 = x1VarB;
                            j9 = j10;
                            f10 = f13;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            f9 = f8;
                            eVar3 = eVar2;
                            x1Var4 = x1VarB;
                            x1Var5 = x1Var3;
                            f10 = fD;
                            j8 = j6;
                            j9 = j7;
                            f11 = f7;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.mi
                                public final Object invoke(Object obj, Object obj2) {
                                    return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    if ((i7 & 256) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((306783379 & i8) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ki.f14071a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ki.f14071a.b(mVarA, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ki.f14071a.c(mVarA, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ki.f14071a.a(mVarA, 6);
                                i19 &= -3670017;
                            } else {
                                jA = j7;
                            }
                            if (i14 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f7;
                            }
                            if (i16 != 0) {
                                fH2 = h.h(0);
                            } else {
                                fH2 = f8;
                            }
                            f12 = fD;
                            i20 = i19;
                            j10 = jA;
                            j11 = jC;
                        } else {
                            if (i13 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ki.f14071a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ki.f14071a.b(mVarA, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ki.f14071a.c(mVarA, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ki.f14071a.a(mVarA, 6);
                                i19 &= -3670017;
                            } else {
                                jA = j7;
                            }
                            if (i14 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f7;
                            }
                            if (i16 != 0) {
                                fH2 = h.h(0);
                            } else {
                                fH2 = f8;
                            }
                            f12 = fD;
                            i20 = i19;
                            j10 = jA;
                            j11 = jC;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                        }
                        if (x1Var3 != null) {
                            mVarA.s(-1720477287);
                            objN = mVarA.N();
                            companion = m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            x3.d dVar2 = (x3.d) mVarA.l(g1.f());
                            long jA3 = ((p3) mVarA.l(g1.t())).a();
                            androidx.compose.ui.e.Companion companion3 = androidx.compose.ui.e.INSTANCE;
                            if ((i20 & 14) != 4) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            objN2 = mVarA.N();
                            if (z6) {
                                objN2 = new Function1() { // from class: i1.li
                                    public final Object invoke(Object obj) {
                                        return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            } else {
                                objN2 = new Function1() { // from class: i1.li
                                    public final Object invoke(Object obj) {
                                        return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            androidx.compose.ui.e eVarThen2 = s(companion3, b2Var, dVar2, jA3, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                            if (((57344 & i20) ^ 24576) <= 16384) {
                            }
                            if ((i20 & 896) == 256) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z8 = z9 | z7;
                            objN3 = mVarA.N();
                            if (z8) {
                                objN3 = new ji(b2Var, x1VarB, x1Var3);
                                mVarA.G(objN3);
                            } else {
                                objN3 = new ji(b2Var, x1VarB, x1Var3);
                                mVarA.G(objN3);
                            }
                            mVarA.q();
                            eVar4 = eVarThen2;
                            x1Var6 = (ji) objN3;
                        } else {
                            mVarA.s(-1719831991);
                            mVarA.q();
                            eVar4 = eVar2;
                            x1Var6 = x1VarB;
                        }
                        long j13 = j11;
                        float f14 = f12;
                        int i26 = i20 >> 9;
                        mVar2 = mVarA;
                        gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j13, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i26) | (i26 & 458752), 72);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar2;
                        x1Var5 = x1Var3;
                        f11 = fH;
                        f9 = fH2;
                        j8 = j13;
                        x1Var4 = x1VarB;
                        j9 = j10;
                        f10 = f14;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        f9 = f8;
                        eVar3 = eVar2;
                        x1Var4 = x1VarB;
                        x1Var5 = x1Var3;
                        f10 = fD;
                        j8 = j6;
                        j9 = j7;
                        f11 = f7;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.mi
                            public final Object invoke(Object obj, Object obj2) {
                                return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                fD = f6;
                if ((i6 & 24576) == 0) {
                    if ((i7 & 8) == 0) {
                        x1VarB = x1Var2;
                        if (mVarA.changed(x1VarB)) {
                        }
                        i8 |= i23;
                    } else {
                        x1VarB = x1Var2;
                    }
                    i8 |= i23;
                } else {
                    x1VarB = x1Var2;
                }
                if ((i6 & 196608) == 0) {
                    if ((i7 & 16) == 0) {
                        i13 = i22;
                        if (mVarA.x(j6)) {
                        }
                        i8 |= i24;
                    } else {
                        i13 = i22;
                    }
                    i8 |= i24;
                } else {
                    i13 = i22;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i7 & 32) == 0) {
                        i21 = 524288;
                    } else {
                        i21 = 524288;
                    }
                    i8 |= i21;
                }
                i14 = i7 & 64;
                if (i14 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (mVarA.u(f7)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i8 |= i15;
                }
                i16 = i7 & 128;
                if (i16 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.u(f8)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i8 |= i17;
                    }
                    if ((i7 & 256) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((306783379 & i8) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ki.f14071a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ki.f14071a.b(mVarA, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ki.f14071a.c(mVarA, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ki.f14071a.a(mVarA, 6);
                                i19 &= -3670017;
                            } else {
                                jA = j7;
                            }
                            if (i14 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f7;
                            }
                            if (i16 != 0) {
                                fH2 = h.h(0);
                            } else {
                                fH2 = f8;
                            }
                            f12 = fD;
                            i20 = i19;
                            j10 = jA;
                            j11 = jC;
                        } else {
                            if (i13 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ki.f14071a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ki.f14071a.b(mVarA, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ki.f14071a.c(mVarA, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ki.f14071a.a(mVarA, 6);
                                i19 &= -3670017;
                            } else {
                                jA = j7;
                            }
                            if (i14 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f7;
                            }
                            if (i16 != 0) {
                                fH2 = h.h(0);
                            } else {
                                fH2 = f8;
                            }
                            f12 = fD;
                            i20 = i19;
                            j10 = jA;
                            j11 = jC;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                        }
                        if (x1Var3 != null) {
                            mVarA.s(-1720477287);
                            objN = mVarA.N();
                            companion = m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            x3.d dVar3 = (x3.d) mVarA.l(g1.f());
                            long jA4 = ((p3) mVarA.l(g1.t())).a();
                            androidx.compose.ui.e.Companion companion4 = androidx.compose.ui.e.INSTANCE;
                            if ((i20 & 14) != 4) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            objN2 = mVarA.N();
                            if (z6) {
                                objN2 = new Function1() { // from class: i1.li
                                    public final Object invoke(Object obj) {
                                        return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            } else {
                                objN2 = new Function1() { // from class: i1.li
                                    public final Object invoke(Object obj) {
                                        return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            androidx.compose.ui.e eVarThen3 = s(companion4, b2Var, dVar3, jA4, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                            if (((57344 & i20) ^ 24576) <= 16384) {
                            }
                            if ((i20 & 896) == 256) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z8 = z9 | z7;
                            objN3 = mVarA.N();
                            if (z8) {
                                objN3 = new ji(b2Var, x1VarB, x1Var3);
                                mVarA.G(objN3);
                            } else {
                                objN3 = new ji(b2Var, x1VarB, x1Var3);
                                mVarA.G(objN3);
                            }
                            mVarA.q();
                            eVar4 = eVarThen3;
                            x1Var6 = (ji) objN3;
                        } else {
                            mVarA.s(-1719831991);
                            mVarA.q();
                            eVar4 = eVar2;
                            x1Var6 = x1VarB;
                        }
                        long j14 = j11;
                        float f15 = f12;
                        int i27 = i20 >> 9;
                        mVar2 = mVarA;
                        gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j14, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i27) | (i27 & 458752), 72);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar2;
                        x1Var5 = x1Var3;
                        f11 = fH;
                        f9 = fH2;
                        j8 = j14;
                        x1Var4 = x1VarB;
                        j9 = j10;
                        f10 = f15;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        f9 = f8;
                        eVar3 = eVar2;
                        x1Var4 = x1VarB;
                        x1Var5 = x1Var3;
                        f10 = fD;
                        j8 = j6;
                        j9 = j7;
                        f11 = f7;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.mi
                            public final Object invoke(Object obj, Object obj2) {
                                return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i7 & 256) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((306783379 & i8) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ki.f14071a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ki.f14071a.b(mVarA, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ki.f14071a.c(mVarA, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ki.f14071a.a(mVarA, 6);
                            i19 &= -3670017;
                        } else {
                            jA = j7;
                        }
                        if (i14 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f7;
                        }
                        if (i16 != 0) {
                            fH2 = h.h(0);
                        } else {
                            fH2 = f8;
                        }
                        f12 = fD;
                        i20 = i19;
                        j10 = jA;
                        j11 = jC;
                    } else {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ki.f14071a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ki.f14071a.b(mVarA, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ki.f14071a.c(mVarA, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ki.f14071a.a(mVarA, 6);
                            i19 &= -3670017;
                        } else {
                            jA = j7;
                        }
                        if (i14 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f7;
                        }
                        if (i16 != 0) {
                            fH2 = h.h(0);
                        } else {
                            fH2 = f8;
                        }
                        f12 = fD;
                        i20 = i19;
                        j10 = jA;
                        j11 = jC;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                    }
                    if (x1Var3 != null) {
                        mVarA.s(-1720477287);
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        x3.d dVar4 = (x3.d) mVarA.l(g1.f());
                        long jA5 = ((p3) mVarA.l(g1.t())).a();
                        androidx.compose.ui.e.Companion companion5 = androidx.compose.ui.e.INSTANCE;
                        if ((i20 & 14) != 4) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        objN2 = mVarA.N();
                        if (z6) {
                            objN2 = new Function1() { // from class: i1.li
                                public final Object invoke(Object obj) {
                                    return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.li
                                public final Object invoke(Object obj) {
                                    return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        androidx.compose.ui.e eVarThen4 = s(companion5, b2Var, dVar4, jA5, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                        if (((57344 & i20) ^ 24576) <= 16384) {
                        }
                        if ((i20 & 896) == 256) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z9 | z7;
                        objN3 = mVarA.N();
                        if (z8) {
                            objN3 = new ji(b2Var, x1VarB, x1Var3);
                            mVarA.G(objN3);
                        } else {
                            objN3 = new ji(b2Var, x1VarB, x1Var3);
                            mVarA.G(objN3);
                        }
                        mVarA.q();
                        eVar4 = eVarThen4;
                        x1Var6 = (ji) objN3;
                    } else {
                        mVarA.s(-1719831991);
                        mVarA.q();
                        eVar4 = eVar2;
                        x1Var6 = x1VarB;
                    }
                    long j15 = j11;
                    float f16 = f12;
                    int i28 = i20 >> 9;
                    mVar2 = mVarA;
                    gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j15, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i28) | (i28 & 458752), 72);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar2;
                    x1Var5 = x1Var3;
                    f11 = fH;
                    f9 = fH2;
                    j8 = j15;
                    x1Var4 = x1VarB;
                    j9 = j10;
                    f10 = f16;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    f9 = f8;
                    eVar3 = eVar2;
                    x1Var4 = x1VarB;
                    x1Var5 = x1Var3;
                    f10 = fD;
                    j8 = j6;
                    j9 = j7;
                    f11 = f7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.mi
                        public final Object invoke(Object obj, Object obj2) {
                            return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            x1Var3 = x1Var;
            i11 = i7 & 4;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    fD = f6;
                    if (mVarA.u(fD)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 8) == 0) {
                        x1VarB = x1Var2;
                        if (mVarA.changed(x1VarB)) {
                        }
                        i8 |= i23;
                    } else {
                        x1VarB = x1Var2;
                    }
                    i8 |= i23;
                } else {
                    x1VarB = x1Var2;
                }
                if ((i6 & 196608) == 0) {
                    if ((i7 & 16) == 0) {
                        i13 = i22;
                        if (mVarA.x(j6)) {
                        }
                        i8 |= i24;
                    } else {
                        i13 = i22;
                    }
                    i8 |= i24;
                } else {
                    i13 = i22;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i7 & 32) == 0) {
                        i21 = 524288;
                    } else {
                        i21 = 524288;
                    }
                    i8 |= i21;
                }
                i14 = i7 & 64;
                if (i14 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (mVarA.u(f7)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i8 |= i15;
                }
                i16 = i7 & 128;
                if (i16 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.u(f8)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i8 |= i17;
                    }
                    if ((i7 & 256) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((306783379 & i8) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ki.f14071a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ki.f14071a.b(mVarA, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ki.f14071a.c(mVarA, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ki.f14071a.a(mVarA, 6);
                                i19 &= -3670017;
                            } else {
                                jA = j7;
                            }
                            if (i14 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f7;
                            }
                            if (i16 != 0) {
                                fH2 = h.h(0);
                            } else {
                                fH2 = f8;
                            }
                            f12 = fD;
                            i20 = i19;
                            j10 = jA;
                            j11 = jC;
                        } else {
                            if (i13 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ki.f14071a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ki.f14071a.b(mVarA, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ki.f14071a.c(mVarA, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ki.f14071a.a(mVarA, 6);
                                i19 &= -3670017;
                            } else {
                                jA = j7;
                            }
                            if (i14 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f7;
                            }
                            if (i16 != 0) {
                                fH2 = h.h(0);
                            } else {
                                fH2 = f8;
                            }
                            f12 = fD;
                            i20 = i19;
                            j10 = jA;
                            j11 = jC;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                        }
                        if (x1Var3 != null) {
                            mVarA.s(-1720477287);
                            objN = mVarA.N();
                            companion = m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            x3.d dVar5 = (x3.d) mVarA.l(g1.f());
                            long jA6 = ((p3) mVarA.l(g1.t())).a();
                            androidx.compose.ui.e.Companion companion6 = androidx.compose.ui.e.INSTANCE;
                            if ((i20 & 14) != 4) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            objN2 = mVarA.N();
                            if (z6) {
                                objN2 = new Function1() { // from class: i1.li
                                    public final Object invoke(Object obj) {
                                        return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            } else {
                                objN2 = new Function1() { // from class: i1.li
                                    public final Object invoke(Object obj) {
                                        return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            androidx.compose.ui.e eVarThen5 = s(companion6, b2Var, dVar5, jA6, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                            if (((57344 & i20) ^ 24576) <= 16384) {
                            }
                            if ((i20 & 896) == 256) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z8 = z9 | z7;
                            objN3 = mVarA.N();
                            if (z8) {
                                objN3 = new ji(b2Var, x1VarB, x1Var3);
                                mVarA.G(objN3);
                            } else {
                                objN3 = new ji(b2Var, x1VarB, x1Var3);
                                mVarA.G(objN3);
                            }
                            mVarA.q();
                            eVar4 = eVarThen5;
                            x1Var6 = (ji) objN3;
                        } else {
                            mVarA.s(-1719831991);
                            mVarA.q();
                            eVar4 = eVar2;
                            x1Var6 = x1VarB;
                        }
                        long j16 = j11;
                        float f17 = f12;
                        int i29 = i20 >> 9;
                        mVar2 = mVarA;
                        gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j16, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i29) | (i29 & 458752), 72);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar2;
                        x1Var5 = x1Var3;
                        f11 = fH;
                        f9 = fH2;
                        j8 = j16;
                        x1Var4 = x1VarB;
                        j9 = j10;
                        f10 = f17;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        f9 = f8;
                        eVar3 = eVar2;
                        x1Var4 = x1VarB;
                        x1Var5 = x1Var3;
                        f10 = fD;
                        j8 = j6;
                        j9 = j7;
                        f11 = f7;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.mi
                            public final Object invoke(Object obj, Object obj2) {
                                return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i7 & 256) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((306783379 & i8) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ki.f14071a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ki.f14071a.b(mVarA, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ki.f14071a.c(mVarA, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ki.f14071a.a(mVarA, 6);
                            i19 &= -3670017;
                        } else {
                            jA = j7;
                        }
                        if (i14 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f7;
                        }
                        if (i16 != 0) {
                            fH2 = h.h(0);
                        } else {
                            fH2 = f8;
                        }
                        f12 = fD;
                        i20 = i19;
                        j10 = jA;
                        j11 = jC;
                    } else {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ki.f14071a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ki.f14071a.b(mVarA, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ki.f14071a.c(mVarA, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ki.f14071a.a(mVarA, 6);
                            i19 &= -3670017;
                        } else {
                            jA = j7;
                        }
                        if (i14 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f7;
                        }
                        if (i16 != 0) {
                            fH2 = h.h(0);
                        } else {
                            fH2 = f8;
                        }
                        f12 = fD;
                        i20 = i19;
                        j10 = jA;
                        j11 = jC;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                    }
                    if (x1Var3 != null) {
                        mVarA.s(-1720477287);
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        x3.d dVar6 = (x3.d) mVarA.l(g1.f());
                        long jA7 = ((p3) mVarA.l(g1.t())).a();
                        androidx.compose.ui.e.Companion companion7 = androidx.compose.ui.e.INSTANCE;
                        if ((i20 & 14) != 4) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        objN2 = mVarA.N();
                        if (z6) {
                            objN2 = new Function1() { // from class: i1.li
                                public final Object invoke(Object obj) {
                                    return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.li
                                public final Object invoke(Object obj) {
                                    return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        androidx.compose.ui.e eVarThen6 = s(companion7, b2Var, dVar6, jA7, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                        if (((57344 & i20) ^ 24576) <= 16384) {
                        }
                        if ((i20 & 896) == 256) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z9 | z7;
                        objN3 = mVarA.N();
                        if (z8) {
                            objN3 = new ji(b2Var, x1VarB, x1Var3);
                            mVarA.G(objN3);
                        } else {
                            objN3 = new ji(b2Var, x1VarB, x1Var3);
                            mVarA.G(objN3);
                        }
                        mVarA.q();
                        eVar4 = eVarThen6;
                        x1Var6 = (ji) objN3;
                    } else {
                        mVarA.s(-1719831991);
                        mVarA.q();
                        eVar4 = eVar2;
                        x1Var6 = x1VarB;
                    }
                    long j17 = j11;
                    float f18 = f12;
                    int i210 = i20 >> 9;
                    mVar2 = mVarA;
                    gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j17, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i210) | (i210 & 458752), 72);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar2;
                    x1Var5 = x1Var3;
                    f11 = fH;
                    f9 = fH2;
                    j8 = j17;
                    x1Var4 = x1VarB;
                    j9 = j10;
                    f10 = f18;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    f9 = f8;
                    eVar3 = eVar2;
                    x1Var4 = x1VarB;
                    x1Var5 = x1Var3;
                    f10 = fD;
                    j8 = j6;
                    j9 = j7;
                    f11 = f7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.mi
                        public final Object invoke(Object obj, Object obj2) {
                            return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            fD = f6;
            if ((i6 & 24576) == 0) {
                if ((i7 & 8) == 0) {
                    x1VarB = x1Var2;
                    if (mVarA.changed(x1VarB)) {
                    }
                    i8 |= i23;
                } else {
                    x1VarB = x1Var2;
                }
                i8 |= i23;
            } else {
                x1VarB = x1Var2;
            }
            if ((i6 & 196608) == 0) {
                if ((i7 & 16) == 0) {
                    i13 = i22;
                    if (mVarA.x(j6)) {
                    }
                    i8 |= i24;
                } else {
                    i13 = i22;
                }
                i8 |= i24;
            } else {
                i13 = i22;
            }
            if ((i6 & 1572864) != 0) {
                if ((i7 & 32) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i8 |= i21;
            }
            i14 = i7 & 64;
            if (i14 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (mVarA.u(f7)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i8 |= i15;
            }
            i16 = i7 & 128;
            if (i16 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.u(f8)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((306783379 & i8) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ki.f14071a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ki.f14071a.b(mVarA, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ki.f14071a.c(mVarA, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ki.f14071a.a(mVarA, 6);
                            i19 &= -3670017;
                        } else {
                            jA = j7;
                        }
                        if (i14 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f7;
                        }
                        if (i16 != 0) {
                            fH2 = h.h(0);
                        } else {
                            fH2 = f8;
                        }
                        f12 = fD;
                        i20 = i19;
                        j10 = jA;
                        j11 = jC;
                    } else {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ki.f14071a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ki.f14071a.b(mVarA, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ki.f14071a.c(mVarA, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ki.f14071a.a(mVarA, 6);
                            i19 &= -3670017;
                        } else {
                            jA = j7;
                        }
                        if (i14 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f7;
                        }
                        if (i16 != 0) {
                            fH2 = h.h(0);
                        } else {
                            fH2 = f8;
                        }
                        f12 = fD;
                        i20 = i19;
                        j10 = jA;
                        j11 = jC;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                    }
                    if (x1Var3 != null) {
                        mVarA.s(-1720477287);
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        x3.d dVar7 = (x3.d) mVarA.l(g1.f());
                        long jA8 = ((p3) mVarA.l(g1.t())).a();
                        androidx.compose.ui.e.Companion companion8 = androidx.compose.ui.e.INSTANCE;
                        if ((i20 & 14) != 4) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        objN2 = mVarA.N();
                        if (z6) {
                            objN2 = new Function1() { // from class: i1.li
                                public final Object invoke(Object obj) {
                                    return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.li
                                public final Object invoke(Object obj) {
                                    return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        androidx.compose.ui.e eVarThen7 = s(companion8, b2Var, dVar7, jA8, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                        if (((57344 & i20) ^ 24576) <= 16384) {
                        }
                        if ((i20 & 896) == 256) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z9 | z7;
                        objN3 = mVarA.N();
                        if (z8) {
                            objN3 = new ji(b2Var, x1VarB, x1Var3);
                            mVarA.G(objN3);
                        } else {
                            objN3 = new ji(b2Var, x1VarB, x1Var3);
                            mVarA.G(objN3);
                        }
                        mVarA.q();
                        eVar4 = eVarThen7;
                        x1Var6 = (ji) objN3;
                    } else {
                        mVarA.s(-1719831991);
                        mVarA.q();
                        eVar4 = eVar2;
                        x1Var6 = x1VarB;
                    }
                    long j18 = j11;
                    float f19 = f12;
                    int i211 = i20 >> 9;
                    mVar2 = mVarA;
                    gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j18, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i211) | (i211 & 458752), 72);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar2;
                    x1Var5 = x1Var3;
                    f11 = fH;
                    f9 = fH2;
                    j8 = j18;
                    x1Var4 = x1VarB;
                    j9 = j10;
                    f10 = f19;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    f9 = f8;
                    eVar3 = eVar2;
                    x1Var4 = x1VarB;
                    x1Var5 = x1Var3;
                    f10 = fD;
                    j8 = j6;
                    j9 = j7;
                    f11 = f7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.mi
                        public final Object invoke(Object obj, Object obj2) {
                            return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i7 & 256) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (mVarA.P(function2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i8 |= i18;
            }
            i19 = i8;
            if ((306783379 & i8) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i19 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ki.f14071a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ki.f14071a.b(mVarA, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ki.f14071a.c(mVarA, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ki.f14071a.a(mVarA, 6);
                        i19 &= -3670017;
                    } else {
                        jA = j7;
                    }
                    if (i14 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f7;
                    }
                    if (i16 != 0) {
                        fH2 = h.h(0);
                    } else {
                        fH2 = f8;
                    }
                    f12 = fD;
                    i20 = i19;
                    j10 = jA;
                    j11 = jC;
                } else {
                    if (i13 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ki.f14071a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ki.f14071a.b(mVarA, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ki.f14071a.c(mVarA, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ki.f14071a.a(mVarA, 6);
                        i19 &= -3670017;
                    } else {
                        jA = j7;
                    }
                    if (i14 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f7;
                    }
                    if (i16 != 0) {
                        fH2 = h.h(0);
                    } else {
                        fH2 = f8;
                    }
                    f12 = fD;
                    i20 = i19;
                    j10 = jA;
                    j11 = jC;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                }
                if (x1Var3 != null) {
                    mVarA.s(-1720477287);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    x3.d dVar8 = (x3.d) mVarA.l(g1.f());
                    long jA9 = ((p3) mVarA.l(g1.t())).a();
                    androidx.compose.ui.e.Companion companion9 = androidx.compose.ui.e.INSTANCE;
                    if ((i20 & 14) != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    objN2 = mVarA.N();
                    if (z6) {
                        objN2 = new Function1() { // from class: i1.li
                            public final Object invoke(Object obj) {
                                return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.li
                            public final Object invoke(Object obj) {
                                return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarThen8 = s(companion9, b2Var, dVar8, jA9, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                    if (((57344 & i20) ^ 24576) <= 16384) {
                    }
                    if ((i20 & 896) == 256) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z9 | z7;
                    objN3 = mVarA.N();
                    if (z8) {
                        objN3 = new ji(b2Var, x1VarB, x1Var3);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new ji(b2Var, x1VarB, x1Var3);
                        mVarA.G(objN3);
                    }
                    mVarA.q();
                    eVar4 = eVarThen8;
                    x1Var6 = (ji) objN3;
                } else {
                    mVarA.s(-1719831991);
                    mVarA.q();
                    eVar4 = eVar2;
                    x1Var6 = x1VarB;
                }
                long j19 = j11;
                float f110 = f12;
                int i212 = i20 >> 9;
                mVar2 = mVarA;
                gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j19, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i212) | (i212 & 458752), 72);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar2;
                x1Var5 = x1Var3;
                f11 = fH;
                f9 = fH2;
                j8 = j19;
                x1Var4 = x1VarB;
                j9 = j10;
                f10 = f110;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                f9 = f8;
                eVar3 = eVar2;
                x1Var4 = x1VarB;
                x1Var5 = x1Var3;
                f10 = fD;
                j8 = j6;
                j9 = j7;
                f11 = f7;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.mi
                    public final Object invoke(Object obj, Object obj2) {
                        return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 2;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                x1Var3 = x1Var;
                if (mVarA.changed(x1Var3)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 4;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    fD = f6;
                    if (mVarA.u(fD)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 8) == 0) {
                        x1VarB = x1Var2;
                        if (mVarA.changed(x1VarB)) {
                        }
                        i8 |= i23;
                    } else {
                        x1VarB = x1Var2;
                    }
                    i8 |= i23;
                } else {
                    x1VarB = x1Var2;
                }
                if ((i6 & 196608) == 0) {
                    if ((i7 & 16) == 0) {
                        i13 = i22;
                        if (mVarA.x(j6)) {
                        }
                        i8 |= i24;
                    } else {
                        i13 = i22;
                    }
                    i8 |= i24;
                } else {
                    i13 = i22;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i7 & 32) == 0) {
                        i21 = 524288;
                    } else {
                        i21 = 524288;
                    }
                    i8 |= i21;
                }
                i14 = i7 & 64;
                if (i14 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (mVarA.u(f7)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i8 |= i15;
                }
                i16 = i7 & 128;
                if (i16 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.u(f8)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i8 |= i17;
                    }
                    if ((i7 & 256) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((306783379 & i8) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i19 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ki.f14071a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ki.f14071a.b(mVarA, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ki.f14071a.c(mVarA, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ki.f14071a.a(mVarA, 6);
                                i19 &= -3670017;
                            } else {
                                jA = j7;
                            }
                            if (i14 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f7;
                            }
                            if (i16 != 0) {
                                fH2 = h.h(0);
                            } else {
                                fH2 = f8;
                            }
                            f12 = fD;
                            i20 = i19;
                            j10 = jA;
                            j11 = jC;
                        } else {
                            if (i13 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ki.f14071a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ki.f14071a.b(mVarA, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ki.f14071a.c(mVarA, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ki.f14071a.a(mVarA, 6);
                                i19 &= -3670017;
                            } else {
                                jA = j7;
                            }
                            if (i14 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f7;
                            }
                            if (i16 != 0) {
                                fH2 = h.h(0);
                            } else {
                                fH2 = f8;
                            }
                            f12 = fD;
                            i20 = i19;
                            j10 = jA;
                            j11 = jC;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                        }
                        if (x1Var3 != null) {
                            mVarA.s(-1720477287);
                            objN = mVarA.N();
                            companion = m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            x3.d dVar9 = (x3.d) mVarA.l(g1.f());
                            long jA10 = ((p3) mVarA.l(g1.t())).a();
                            androidx.compose.ui.e.Companion companion10 = androidx.compose.ui.e.INSTANCE;
                            if ((i20 & 14) != 4) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            objN2 = mVarA.N();
                            if (z6) {
                                objN2 = new Function1() { // from class: i1.li
                                    public final Object invoke(Object obj) {
                                        return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            } else {
                                objN2 = new Function1() { // from class: i1.li
                                    public final Object invoke(Object obj) {
                                        return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            androidx.compose.ui.e eVarThen9 = s(companion10, b2Var, dVar9, jA10, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                            if (((57344 & i20) ^ 24576) <= 16384) {
                            }
                            if ((i20 & 896) == 256) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z8 = z9 | z7;
                            objN3 = mVarA.N();
                            if (z8) {
                                objN3 = new ji(b2Var, x1VarB, x1Var3);
                                mVarA.G(objN3);
                            } else {
                                objN3 = new ji(b2Var, x1VarB, x1Var3);
                                mVarA.G(objN3);
                            }
                            mVarA.q();
                            eVar4 = eVarThen9;
                            x1Var6 = (ji) objN3;
                        } else {
                            mVarA.s(-1719831991);
                            mVarA.q();
                            eVar4 = eVar2;
                            x1Var6 = x1VarB;
                        }
                        long j110 = j11;
                        float f111 = f12;
                        int i213 = i20 >> 9;
                        mVar2 = mVarA;
                        gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j110, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i213) | (i213 & 458752), 72);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar2;
                        x1Var5 = x1Var3;
                        f11 = fH;
                        f9 = fH2;
                        j8 = j110;
                        x1Var4 = x1VarB;
                        j9 = j10;
                        f10 = f111;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        f9 = f8;
                        eVar3 = eVar2;
                        x1Var4 = x1VarB;
                        x1Var5 = x1Var3;
                        f10 = fD;
                        j8 = j6;
                        j9 = j7;
                        f11 = f7;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.mi
                            public final Object invoke(Object obj, Object obj2) {
                                return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i7 & 256) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((306783379 & i8) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ki.f14071a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ki.f14071a.b(mVarA, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ki.f14071a.c(mVarA, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ki.f14071a.a(mVarA, 6);
                            i19 &= -3670017;
                        } else {
                            jA = j7;
                        }
                        if (i14 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f7;
                        }
                        if (i16 != 0) {
                            fH2 = h.h(0);
                        } else {
                            fH2 = f8;
                        }
                        f12 = fD;
                        i20 = i19;
                        j10 = jA;
                        j11 = jC;
                    } else {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ki.f14071a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ki.f14071a.b(mVarA, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ki.f14071a.c(mVarA, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ki.f14071a.a(mVarA, 6);
                            i19 &= -3670017;
                        } else {
                            jA = j7;
                        }
                        if (i14 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f7;
                        }
                        if (i16 != 0) {
                            fH2 = h.h(0);
                        } else {
                            fH2 = f8;
                        }
                        f12 = fD;
                        i20 = i19;
                        j10 = jA;
                        j11 = jC;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                    }
                    if (x1Var3 != null) {
                        mVarA.s(-1720477287);
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        x3.d dVar10 = (x3.d) mVarA.l(g1.f());
                        long jA11 = ((p3) mVarA.l(g1.t())).a();
                        androidx.compose.ui.e.Companion companion11 = androidx.compose.ui.e.INSTANCE;
                        if ((i20 & 14) != 4) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        objN2 = mVarA.N();
                        if (z6) {
                            objN2 = new Function1() { // from class: i1.li
                                public final Object invoke(Object obj) {
                                    return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.li
                                public final Object invoke(Object obj) {
                                    return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        androidx.compose.ui.e eVarThen10 = s(companion11, b2Var, dVar10, jA11, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                        if (((57344 & i20) ^ 24576) <= 16384) {
                        }
                        if ((i20 & 896) == 256) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z9 | z7;
                        objN3 = mVarA.N();
                        if (z8) {
                            objN3 = new ji(b2Var, x1VarB, x1Var3);
                            mVarA.G(objN3);
                        } else {
                            objN3 = new ji(b2Var, x1VarB, x1Var3);
                            mVarA.G(objN3);
                        }
                        mVarA.q();
                        eVar4 = eVarThen10;
                        x1Var6 = (ji) objN3;
                    } else {
                        mVarA.s(-1719831991);
                        mVarA.q();
                        eVar4 = eVar2;
                        x1Var6 = x1VarB;
                    }
                    long j111 = j11;
                    float f112 = f12;
                    int i214 = i20 >> 9;
                    mVar2 = mVarA;
                    gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j111, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i214) | (i214 & 458752), 72);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar2;
                    x1Var5 = x1Var3;
                    f11 = fH;
                    f9 = fH2;
                    j8 = j111;
                    x1Var4 = x1VarB;
                    j9 = j10;
                    f10 = f112;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    f9 = f8;
                    eVar3 = eVar2;
                    x1Var4 = x1VarB;
                    x1Var5 = x1Var3;
                    f10 = fD;
                    j8 = j6;
                    j9 = j7;
                    f11 = f7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.mi
                        public final Object invoke(Object obj, Object obj2) {
                            return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            fD = f6;
            if ((i6 & 24576) == 0) {
                if ((i7 & 8) == 0) {
                    x1VarB = x1Var2;
                    if (mVarA.changed(x1VarB)) {
                    }
                    i8 |= i23;
                } else {
                    x1VarB = x1Var2;
                }
                i8 |= i23;
            } else {
                x1VarB = x1Var2;
            }
            if ((i6 & 196608) == 0) {
                if ((i7 & 16) == 0) {
                    i13 = i22;
                    if (mVarA.x(j6)) {
                    }
                    i8 |= i24;
                } else {
                    i13 = i22;
                }
                i8 |= i24;
            } else {
                i13 = i22;
            }
            if ((i6 & 1572864) != 0) {
                if ((i7 & 32) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i8 |= i21;
            }
            i14 = i7 & 64;
            if (i14 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (mVarA.u(f7)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i8 |= i15;
            }
            i16 = i7 & 128;
            if (i16 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.u(f8)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((306783379 & i8) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ki.f14071a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ki.f14071a.b(mVarA, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ki.f14071a.c(mVarA, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ki.f14071a.a(mVarA, 6);
                            i19 &= -3670017;
                        } else {
                            jA = j7;
                        }
                        if (i14 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f7;
                        }
                        if (i16 != 0) {
                            fH2 = h.h(0);
                        } else {
                            fH2 = f8;
                        }
                        f12 = fD;
                        i20 = i19;
                        j10 = jA;
                        j11 = jC;
                    } else {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ki.f14071a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ki.f14071a.b(mVarA, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ki.f14071a.c(mVarA, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ki.f14071a.a(mVarA, 6);
                            i19 &= -3670017;
                        } else {
                            jA = j7;
                        }
                        if (i14 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f7;
                        }
                        if (i16 != 0) {
                            fH2 = h.h(0);
                        } else {
                            fH2 = f8;
                        }
                        f12 = fD;
                        i20 = i19;
                        j10 = jA;
                        j11 = jC;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                    }
                    if (x1Var3 != null) {
                        mVarA.s(-1720477287);
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        x3.d dVar11 = (x3.d) mVarA.l(g1.f());
                        long jA12 = ((p3) mVarA.l(g1.t())).a();
                        androidx.compose.ui.e.Companion companion12 = androidx.compose.ui.e.INSTANCE;
                        if ((i20 & 14) != 4) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        objN2 = mVarA.N();
                        if (z6) {
                            objN2 = new Function1() { // from class: i1.li
                                public final Object invoke(Object obj) {
                                    return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.li
                                public final Object invoke(Object obj) {
                                    return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        androidx.compose.ui.e eVarThen11 = s(companion12, b2Var, dVar11, jA12, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                        if (((57344 & i20) ^ 24576) <= 16384) {
                        }
                        if ((i20 & 896) == 256) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z9 | z7;
                        objN3 = mVarA.N();
                        if (z8) {
                            objN3 = new ji(b2Var, x1VarB, x1Var3);
                            mVarA.G(objN3);
                        } else {
                            objN3 = new ji(b2Var, x1VarB, x1Var3);
                            mVarA.G(objN3);
                        }
                        mVarA.q();
                        eVar4 = eVarThen11;
                        x1Var6 = (ji) objN3;
                    } else {
                        mVarA.s(-1719831991);
                        mVarA.q();
                        eVar4 = eVar2;
                        x1Var6 = x1VarB;
                    }
                    long j112 = j11;
                    float f113 = f12;
                    int i215 = i20 >> 9;
                    mVar2 = mVarA;
                    gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j112, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i215) | (i215 & 458752), 72);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar2;
                    x1Var5 = x1Var3;
                    f11 = fH;
                    f9 = fH2;
                    j8 = j112;
                    x1Var4 = x1VarB;
                    j9 = j10;
                    f10 = f113;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    f9 = f8;
                    eVar3 = eVar2;
                    x1Var4 = x1VarB;
                    x1Var5 = x1Var3;
                    f10 = fD;
                    j8 = j6;
                    j9 = j7;
                    f11 = f7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.mi
                        public final Object invoke(Object obj, Object obj2) {
                            return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i7 & 256) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (mVarA.P(function2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i8 |= i18;
            }
            i19 = i8;
            if ((306783379 & i8) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i19 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ki.f14071a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ki.f14071a.b(mVarA, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ki.f14071a.c(mVarA, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ki.f14071a.a(mVarA, 6);
                        i19 &= -3670017;
                    } else {
                        jA = j7;
                    }
                    if (i14 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f7;
                    }
                    if (i16 != 0) {
                        fH2 = h.h(0);
                    } else {
                        fH2 = f8;
                    }
                    f12 = fD;
                    i20 = i19;
                    j10 = jA;
                    j11 = jC;
                } else {
                    if (i13 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ki.f14071a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ki.f14071a.b(mVarA, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ki.f14071a.c(mVarA, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ki.f14071a.a(mVarA, 6);
                        i19 &= -3670017;
                    } else {
                        jA = j7;
                    }
                    if (i14 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f7;
                    }
                    if (i16 != 0) {
                        fH2 = h.h(0);
                    } else {
                        fH2 = f8;
                    }
                    f12 = fD;
                    i20 = i19;
                    j10 = jA;
                    j11 = jC;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                }
                if (x1Var3 != null) {
                    mVarA.s(-1720477287);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    x3.d dVar12 = (x3.d) mVarA.l(g1.f());
                    long jA13 = ((p3) mVarA.l(g1.t())).a();
                    androidx.compose.ui.e.Companion companion13 = androidx.compose.ui.e.INSTANCE;
                    if ((i20 & 14) != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    objN2 = mVarA.N();
                    if (z6) {
                        objN2 = new Function1() { // from class: i1.li
                            public final Object invoke(Object obj) {
                                return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.li
                            public final Object invoke(Object obj) {
                                return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarThen12 = s(companion13, b2Var, dVar12, jA13, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                    if (((57344 & i20) ^ 24576) <= 16384) {
                    }
                    if ((i20 & 896) == 256) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z9 | z7;
                    objN3 = mVarA.N();
                    if (z8) {
                        objN3 = new ji(b2Var, x1VarB, x1Var3);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new ji(b2Var, x1VarB, x1Var3);
                        mVarA.G(objN3);
                    }
                    mVarA.q();
                    eVar4 = eVarThen12;
                    x1Var6 = (ji) objN3;
                } else {
                    mVarA.s(-1719831991);
                    mVarA.q();
                    eVar4 = eVar2;
                    x1Var6 = x1VarB;
                }
                long j113 = j11;
                float f114 = f12;
                int i216 = i20 >> 9;
                mVar2 = mVarA;
                gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j113, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i216) | (i216 & 458752), 72);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar2;
                x1Var5 = x1Var3;
                f11 = fH;
                f9 = fH2;
                j8 = j113;
                x1Var4 = x1VarB;
                j9 = j10;
                f10 = f114;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                f9 = f8;
                eVar3 = eVar2;
                x1Var4 = x1VarB;
                x1Var5 = x1Var3;
                f10 = fD;
                j8 = j6;
                j9 = j7;
                f11 = f7;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.mi
                    public final Object invoke(Object obj, Object obj2) {
                        return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        x1Var3 = x1Var;
        i11 = i7 & 4;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                fD = f6;
                if (mVarA.u(fD)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 8) == 0) {
                    x1VarB = x1Var2;
                    if (mVarA.changed(x1VarB)) {
                    }
                    i8 |= i23;
                } else {
                    x1VarB = x1Var2;
                }
                i8 |= i23;
            } else {
                x1VarB = x1Var2;
            }
            if ((i6 & 196608) == 0) {
                if ((i7 & 16) == 0) {
                    i13 = i22;
                    if (mVarA.x(j6)) {
                    }
                    i8 |= i24;
                } else {
                    i13 = i22;
                }
                i8 |= i24;
            } else {
                i13 = i22;
            }
            if ((i6 & 1572864) != 0) {
                if ((i7 & 32) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i8 |= i21;
            }
            i14 = i7 & 64;
            if (i14 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (mVarA.u(f7)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i8 |= i15;
            }
            i16 = i7 & 128;
            if (i16 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.u(f8)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((306783379 & i8) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i19 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ki.f14071a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ki.f14071a.b(mVarA, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ki.f14071a.c(mVarA, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ki.f14071a.a(mVarA, 6);
                            i19 &= -3670017;
                        } else {
                            jA = j7;
                        }
                        if (i14 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f7;
                        }
                        if (i16 != 0) {
                            fH2 = h.h(0);
                        } else {
                            fH2 = f8;
                        }
                        f12 = fD;
                        i20 = i19;
                        j10 = jA;
                        j11 = jC;
                    } else {
                        if (i13 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ki.f14071a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ki.f14071a.b(mVarA, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ki.f14071a.c(mVarA, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ki.f14071a.a(mVarA, 6);
                            i19 &= -3670017;
                        } else {
                            jA = j7;
                        }
                        if (i14 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f7;
                        }
                        if (i16 != 0) {
                            fH2 = h.h(0);
                        } else {
                            fH2 = f8;
                        }
                        f12 = fD;
                        i20 = i19;
                        j10 = jA;
                        j11 = jC;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                    }
                    if (x1Var3 != null) {
                        mVarA.s(-1720477287);
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        x3.d dVar13 = (x3.d) mVarA.l(g1.f());
                        long jA14 = ((p3) mVarA.l(g1.t())).a();
                        androidx.compose.ui.e.Companion companion14 = androidx.compose.ui.e.INSTANCE;
                        if ((i20 & 14) != 4) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        objN2 = mVarA.N();
                        if (z6) {
                            objN2 = new Function1() { // from class: i1.li
                                public final Object invoke(Object obj) {
                                    return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.li
                                public final Object invoke(Object obj) {
                                    return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        androidx.compose.ui.e eVarThen13 = s(companion14, b2Var, dVar13, jA14, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                        if (((57344 & i20) ^ 24576) <= 16384) {
                        }
                        if ((i20 & 896) == 256) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z9 | z7;
                        objN3 = mVarA.N();
                        if (z8) {
                            objN3 = new ji(b2Var, x1VarB, x1Var3);
                            mVarA.G(objN3);
                        } else {
                            objN3 = new ji(b2Var, x1VarB, x1Var3);
                            mVarA.G(objN3);
                        }
                        mVarA.q();
                        eVar4 = eVarThen13;
                        x1Var6 = (ji) objN3;
                    } else {
                        mVarA.s(-1719831991);
                        mVarA.q();
                        eVar4 = eVar2;
                        x1Var6 = x1VarB;
                    }
                    long j114 = j11;
                    float f115 = f12;
                    int i217 = i20 >> 9;
                    mVar2 = mVarA;
                    gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j114, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i217) | (i217 & 458752), 72);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar2;
                    x1Var5 = x1Var3;
                    f11 = fH;
                    f9 = fH2;
                    j8 = j114;
                    x1Var4 = x1VarB;
                    j9 = j10;
                    f10 = f115;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    f9 = f8;
                    eVar3 = eVar2;
                    x1Var4 = x1VarB;
                    x1Var5 = x1Var3;
                    f10 = fD;
                    j8 = j6;
                    j9 = j7;
                    f11 = f7;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.mi
                        public final Object invoke(Object obj, Object obj2) {
                            return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i7 & 256) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (mVarA.P(function2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i8 |= i18;
            }
            i19 = i8;
            if ((306783379 & i8) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i19 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ki.f14071a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ki.f14071a.b(mVarA, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ki.f14071a.c(mVarA, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ki.f14071a.a(mVarA, 6);
                        i19 &= -3670017;
                    } else {
                        jA = j7;
                    }
                    if (i14 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f7;
                    }
                    if (i16 != 0) {
                        fH2 = h.h(0);
                    } else {
                        fH2 = f8;
                    }
                    f12 = fD;
                    i20 = i19;
                    j10 = jA;
                    j11 = jC;
                } else {
                    if (i13 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ki.f14071a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ki.f14071a.b(mVarA, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ki.f14071a.c(mVarA, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ki.f14071a.a(mVarA, 6);
                        i19 &= -3670017;
                    } else {
                        jA = j7;
                    }
                    if (i14 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f7;
                    }
                    if (i16 != 0) {
                        fH2 = h.h(0);
                    } else {
                        fH2 = f8;
                    }
                    f12 = fD;
                    i20 = i19;
                    j10 = jA;
                    j11 = jC;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                }
                if (x1Var3 != null) {
                    mVarA.s(-1720477287);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    x3.d dVar14 = (x3.d) mVarA.l(g1.f());
                    long jA15 = ((p3) mVarA.l(g1.t())).a();
                    androidx.compose.ui.e.Companion companion15 = androidx.compose.ui.e.INSTANCE;
                    if ((i20 & 14) != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    objN2 = mVarA.N();
                    if (z6) {
                        objN2 = new Function1() { // from class: i1.li
                            public final Object invoke(Object obj) {
                                return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.li
                            public final Object invoke(Object obj) {
                                return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarThen14 = s(companion15, b2Var, dVar14, jA15, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                    if (((57344 & i20) ^ 24576) <= 16384) {
                    }
                    if ((i20 & 896) == 256) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z9 | z7;
                    objN3 = mVarA.N();
                    if (z8) {
                        objN3 = new ji(b2Var, x1VarB, x1Var3);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new ji(b2Var, x1VarB, x1Var3);
                        mVarA.G(objN3);
                    }
                    mVarA.q();
                    eVar4 = eVarThen14;
                    x1Var6 = (ji) objN3;
                } else {
                    mVarA.s(-1719831991);
                    mVarA.q();
                    eVar4 = eVar2;
                    x1Var6 = x1VarB;
                }
                long j115 = j11;
                float f116 = f12;
                int i218 = i20 >> 9;
                mVar2 = mVarA;
                gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j115, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i218) | (i218 & 458752), 72);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar2;
                x1Var5 = x1Var3;
                f11 = fH;
                f9 = fH2;
                j8 = j115;
                x1Var4 = x1VarB;
                j9 = j10;
                f10 = f116;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                f9 = f8;
                eVar3 = eVar2;
                x1Var4 = x1VarB;
                x1Var5 = x1Var3;
                f10 = fD;
                j8 = j6;
                j9 = j7;
                f11 = f7;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.mi
                    public final Object invoke(Object obj, Object obj2) {
                        return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        fD = f6;
        if ((i6 & 24576) == 0) {
            if ((i7 & 8) == 0) {
                x1VarB = x1Var2;
                if (mVarA.changed(x1VarB)) {
                }
                i8 |= i23;
            } else {
                x1VarB = x1Var2;
            }
            i8 |= i23;
        } else {
            x1VarB = x1Var2;
        }
        if ((i6 & 196608) == 0) {
            if ((i7 & 16) == 0) {
                i13 = i22;
                if (mVarA.x(j6)) {
                }
                i8 |= i24;
            } else {
                i13 = i22;
            }
            i8 |= i24;
        } else {
            i13 = i22;
        }
        if ((i6 & 1572864) != 0) {
            if ((i7 & 32) == 0) {
                i21 = 524288;
            } else {
                i21 = 524288;
            }
            i8 |= i21;
        }
        i14 = i7 & 64;
        if (i14 != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (mVarA.u(f7)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i8 |= i15;
        }
        i16 = i7 & 128;
        if (i16 != 0) {
            if ((i6 & 100663296) == 0) {
                if (mVarA.u(f8)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i8 |= i17;
            }
            if ((i7 & 256) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (mVarA.P(function2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i8 |= i18;
            }
            i19 = i8;
            if ((306783379 & i8) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i19 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ki.f14071a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ki.f14071a.b(mVarA, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ki.f14071a.c(mVarA, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ki.f14071a.a(mVarA, 6);
                        i19 &= -3670017;
                    } else {
                        jA = j7;
                    }
                    if (i14 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f7;
                    }
                    if (i16 != 0) {
                        fH2 = h.h(0);
                    } else {
                        fH2 = f8;
                    }
                    f12 = fD;
                    i20 = i19;
                    j10 = jA;
                    j11 = jC;
                } else {
                    if (i13 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ki.f14071a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ki.f14071a.b(mVarA, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ki.f14071a.c(mVarA, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ki.f14071a.a(mVarA, 6);
                        i19 &= -3670017;
                    } else {
                        jA = j7;
                    }
                    if (i14 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f7;
                    }
                    if (i16 != 0) {
                        fH2 = h.h(0);
                    } else {
                        fH2 = f8;
                    }
                    f12 = fD;
                    i20 = i19;
                    j10 = jA;
                    j11 = jC;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                }
                if (x1Var3 != null) {
                    mVarA.s(-1720477287);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    x3.d dVar15 = (x3.d) mVarA.l(g1.f());
                    long jA16 = ((p3) mVarA.l(g1.t())).a();
                    androidx.compose.ui.e.Companion companion16 = androidx.compose.ui.e.INSTANCE;
                    if ((i20 & 14) != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    objN2 = mVarA.N();
                    if (z6) {
                        objN2 = new Function1() { // from class: i1.li
                            public final Object invoke(Object obj) {
                                return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.li
                            public final Object invoke(Object obj) {
                                return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarThen15 = s(companion16, b2Var, dVar15, jA16, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                    if (((57344 & i20) ^ 24576) <= 16384) {
                    }
                    if ((i20 & 896) == 256) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z9 | z7;
                    objN3 = mVarA.N();
                    if (z8) {
                        objN3 = new ji(b2Var, x1VarB, x1Var3);
                        mVarA.G(objN3);
                    } else {
                        objN3 = new ji(b2Var, x1VarB, x1Var3);
                        mVarA.G(objN3);
                    }
                    mVarA.q();
                    eVar4 = eVarThen15;
                    x1Var6 = (ji) objN3;
                } else {
                    mVarA.s(-1719831991);
                    mVarA.q();
                    eVar4 = eVar2;
                    x1Var6 = x1VarB;
                }
                long j116 = j11;
                float f117 = f12;
                int i219 = i20 >> 9;
                mVar2 = mVarA;
                gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j116, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i219) | (i219 & 458752), 72);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar2;
                x1Var5 = x1Var3;
                f11 = fH;
                f9 = fH2;
                j8 = j116;
                x1Var4 = x1VarB;
                j9 = j10;
                f10 = f117;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                f9 = f8;
                eVar3 = eVar2;
                x1Var4 = x1VarB;
                x1Var5 = x1Var3;
                f10 = fD;
                j8 = j6;
                j9 = j7;
                f11 = f7;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.mi
                    public final Object invoke(Object obj, Object obj2) {
                        return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 100663296;
        if ((i7 & 256) != 0) {
            i8 |= 805306368;
        } else if ((i6 & 805306368) == 0) {
            if (mVarA.P(function2)) {
                i18 = 536870912;
            } else {
                i18 = 268435456;
            }
            i8 |= i18;
        }
        i19 = i8;
        if ((306783379 & i8) != 306783378) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i19 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i13 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    x1Var3 = null;
                }
                if (i11 != 0) {
                    fD = ki.f14071a.d();
                }
                if ((i7 & 8) != 0) {
                    i19 &= -57345;
                    x1VarB = ki.f14071a.b(mVarA, 6);
                }
                if ((i7 & 16) != 0) {
                    jC = ki.f14071a.c(mVarA, 6);
                    i19 &= -458753;
                } else {
                    jC = j6;
                }
                if ((i7 & 32) != 0) {
                    jA = ki.f14071a.a(mVarA, 6);
                    i19 &= -3670017;
                } else {
                    jA = j7;
                }
                if (i14 != 0) {
                    fH = h.h(0);
                } else {
                    fH = f7;
                }
                if (i16 != 0) {
                    fH2 = h.h(0);
                } else {
                    fH2 = f8;
                }
                f12 = fD;
                i20 = i19;
                j10 = jA;
                j11 = jC;
            } else {
                if (i13 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    x1Var3 = null;
                }
                if (i11 != 0) {
                    fD = ki.f14071a.d();
                }
                if ((i7 & 8) != 0) {
                    i19 &= -57345;
                    x1VarB = ki.f14071a.b(mVarA, 6);
                }
                if ((i7 & 16) != 0) {
                    jC = ki.f14071a.c(mVarA, 6);
                    i19 &= -458753;
                } else {
                    jC = j6;
                }
                if ((i7 & 32) != 0) {
                    jA = ki.f14071a.a(mVarA, 6);
                    i19 &= -3670017;
                } else {
                    jA = j7;
                }
                if (i14 != 0) {
                    fH = h.h(0);
                } else {
                    fH = f7;
                }
                if (i16 != 0) {
                    fH2 = h.h(0);
                } else {
                    fH2 = f8;
                }
                f12 = fD;
                i20 = i19;
                j10 = jA;
                j11 = jC;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
            }
            if (x1Var3 != null) {
                mVarA.s(-1720477287);
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = q4.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                x3.d dVar16 = (x3.d) mVarA.l(g1.f());
                long jA17 = ((p3) mVarA.l(g1.t())).a();
                androidx.compose.ui.e.Companion companion17 = androidx.compose.ui.e.INSTANCE;
                if ((i20 & 14) != 4) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                objN2 = mVarA.N();
                if (z6) {
                    objN2 = new Function1() { // from class: i1.li
                        public final Object invoke(Object obj) {
                            return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: i1.li
                        public final Object invoke(Object obj) {
                            return ri.i(uiVar, (androidx.compose.ui.layout.m) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarThen16 = s(companion17, b2Var, dVar16, jA17, (Function1) objN2, uiVar.getPositionProvider()).then(eVar2);
                if (((57344 & i20) ^ 24576) <= 16384) {
                }
                if ((i20 & 896) == 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z9 | z7;
                objN3 = mVarA.N();
                if (z8) {
                    objN3 = new ji(b2Var, x1VarB, x1Var3);
                    mVarA.G(objN3);
                } else {
                    objN3 = new ji(b2Var, x1VarB, x1Var3);
                    mVarA.G(objN3);
                }
                mVarA.q();
                eVar4 = eVarThen16;
                x1Var6 = (ji) objN3;
            } else {
                mVarA.s(-1719831991);
                mVarA.q();
                eVar4 = eVar2;
                x1Var6 = x1VarB;
            }
            long j117 = j11;
            float f118 = f12;
            int i2110 = i20 >> 9;
            mVar2 = mVarA;
            gf.c(eVar4, x1Var6, j10, 0L, fH, fH2, null, v.e(-1573998995, true, new a(f12, j117, function2), mVarA, 54), mVar2, ((i20 >> 12) & 896) | 12582912 | (57344 & i2110) | (i2110 & 458752), 72);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar2;
            x1Var5 = x1Var3;
            f11 = fH;
            f9 = fH2;
            j8 = j117;
            x1Var4 = x1VarB;
            j9 = j10;
            f10 = f118;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            f9 = f8;
            eVar3 = eVar2;
            x1Var4 = x1VarB;
            x1Var5 = x1Var3;
            f10 = fD;
            j8 = j6;
            j9 = j7;
            f11 = f7;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.mi
                public final Object invoke(Object obj, Object obj2) {
                    return ri.h(uiVar, eVar3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(ui uiVar, androidx.compose.ui.e eVar, x1 x1Var, float f6, x1 x1Var2, long j6, long j7, float f7, float f8, Function2 function2, int i6, int i7, m mVar, int i8) {
        g(uiVar, eVar, x1Var, f6, x1Var2, j6, j7, f7, f8, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r i(ui uiVar, androidx.compose.ui.layout.m mVar) {
        return uiVar.b(mVar);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0117  */
    /* JADX WARN: Code duplicated, block: B:103:0x0119  */
    /* JADX WARN: Code duplicated, block: B:106:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0124  */
    /* JADX WARN: Code duplicated, block: B:109:0x0129  */
    /* JADX WARN: Code duplicated, block: B:111:0x012c  */
    /* JADX WARN: Code duplicated, block: B:112:0x012e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0132  */
    /* JADX WARN: Code duplicated, block: B:116:0x0134  */
    /* JADX WARN: Code duplicated, block: B:118:0x0138  */
    /* JADX WARN: Code duplicated, block: B:119:0x013a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0142  */
    /* JADX WARN: Code duplicated, block: B:125:0x0167  */
    /* JADX WARN: Code duplicated, block: B:126:0x0173  */
    /* JADX WARN: Code duplicated, block: B:129:0x0181  */
    /* JADX WARN: Code duplicated, block: B:132:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:95:0x0102  */
    /* JADX WARN: Code duplicated, block: B:97:0x0108  */
    /* JADX WARN: Code duplicated, block: B:98:0x010b  */
    public static final void j(@NotNull final androidx.compose.ui.window.q qVar, @NotNull final Function3<? super ui, ? super m, ? super Integer, Unit> function3, @NotNull final wi wiVar, @Nullable androidx.compose.ui.e eVar, @Nullable Function0<Unit> function0, boolean z5, boolean z6, boolean z7, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        Function0<Unit> function1;
        int i10;
        int i11;
        boolean z8;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z9;
        final boolean z10;
        final androidx.compose.ui.e eVar3;
        final Function0<Unit> function4;
        final boolean z11;
        final boolean z12;
        w3 w3VarC;
        boolean z13;
        boolean z14;
        boolean z15;
        Object objN;
        m.Companion companion;
        final b2 b2Var;
        Object objN2;
        m mVarA = mVar.A(-293753984);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(qVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.P(function3) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= (i6 & 512) == 0 ? mVarA.changed(wiVar) : mVarA.P(wiVar) ? 256 : 128;
        }
        int i18 = i7 & 8;
        if (i18 == 0) {
            if ((i6 & 3072) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 2048 : 1024;
            }
            i9 = i7 & 16;
            if (i9 != 0) {
                if ((i6 & 24576) == 0) {
                    function1 = function0;
                    if (mVarA.P(function1)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 32;
                if (i11 != 0) {
                    if ((196608 & i6) == 0) {
                        z8 = z5;
                        if (mVarA.t(z8)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 64;
                    if (i13 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (mVarA.t(z6)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (mVarA.t(z7)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i8 |= i16;
                        }
                        if ((i7 & 256) != 0) {
                            i8 |= 100663296;
                        } else if ((i6 & 100663296) == 0) {
                            if (mVarA.P(function2)) {
                                i17 = 67108864;
                            } else {
                                i17 = 33554432;
                            }
                            i8 |= i17;
                        }
                        if ((38347923 & i8) != 38347922) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (mVarA.e(z9, i8 & 1)) {
                            if (i18 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function1 = null;
                            }
                            if (i11 != 0) {
                                z13 = false;
                            } else {
                                z13 = z8;
                            }
                            androidx.compose.ui.e eVar4 = eVar2;
                            if (i13 != 0) {
                                z14 = true;
                            } else {
                                z14 = z6;
                            }
                            if (i15 != 0) {
                                z15 = false;
                            } else {
                                z15 = z7;
                            }
                            if (w.P()) {
                                w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                            }
                            i2 i2VarY = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                            objN = mVarA.N();
                            companion = m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = q4.d(null, null, 2, null);
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new vi(new Function0() { // from class: i1.ni
                                    public final Object invoke() {
                                        return ri.k(b2Var);
                                    }
                                }, qVar);
                                mVarA.G(objN2);
                            }
                            Function0<Unit> function5 = function1;
                            o0.i(qVar, v.e(-527401546, true, new b(i2VarY, function3, (vi) objN2), mVarA, 54), wiVar, eVar4, function5, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                            if (w.P()) {
                                w.X();
                            }
                            z12 = z15;
                            z10 = z14;
                            z11 = z13;
                            function4 = function5;
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            z10 = z6;
                            eVar3 = eVar2;
                            function4 = function1;
                            z11 = z8;
                            z12 = z7;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.oi
                                public final Object invoke(Object obj, Object obj2) {
                                    return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 12582912;
                    if ((i7 & 256) != 0) {
                        i8 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.P(function2)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i8 |= i17;
                    }
                    if ((38347923 & i8) != 38347922) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i8 & 1)) {
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function1 = null;
                        }
                        if (i11 != 0) {
                            z13 = false;
                        } else {
                            z13 = z8;
                        }
                        androidx.compose.ui.e eVar5 = eVar2;
                        if (i13 != 0) {
                            z14 = true;
                        } else {
                            z14 = z6;
                        }
                        if (i15 != 0) {
                            z15 = false;
                        } else {
                            z15 = z7;
                        }
                        if (w.P()) {
                            w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                        }
                        i2 i2VarY2 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(null, null, 2, null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new vi(new Function0() { // from class: i1.ni
                                public final Object invoke() {
                                    return ri.k(b2Var);
                                }
                            }, qVar);
                            mVarA.G(objN2);
                        }
                        Function0<Unit> function6 = function1;
                        o0.i(qVar, v.e(-527401546, true, new b(i2VarY2, function3, (vi) objN2), mVarA, 54), wiVar, eVar5, function6, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                        if (w.P()) {
                            w.X();
                        }
                        z12 = z15;
                        z10 = z14;
                        z11 = z13;
                        function4 = function6;
                        eVar3 = eVar5;
                    } else {
                        mVarA.n();
                        z10 = z6;
                        eVar3 = eVar2;
                        function4 = function1;
                        z11 = z8;
                        z12 = z7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.oi
                            public final Object invoke(Object obj, Object obj2) {
                                return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                z8 = z5;
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.t(z6)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.t(z7)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 256) != 0) {
                        i8 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.P(function2)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i8 |= i17;
                    }
                    if ((38347923 & i8) != 38347922) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i8 & 1)) {
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function1 = null;
                        }
                        if (i11 != 0) {
                            z13 = false;
                        } else {
                            z13 = z8;
                        }
                        androidx.compose.ui.e eVar6 = eVar2;
                        if (i13 != 0) {
                            z14 = true;
                        } else {
                            z14 = z6;
                        }
                        if (i15 != 0) {
                            z15 = false;
                        } else {
                            z15 = z7;
                        }
                        if (w.P()) {
                            w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                        }
                        i2 i2VarY3 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(null, null, 2, null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new vi(new Function0() { // from class: i1.ni
                                public final Object invoke() {
                                    return ri.k(b2Var);
                                }
                            }, qVar);
                            mVarA.G(objN2);
                        }
                        Function0<Unit> function7 = function1;
                        o0.i(qVar, v.e(-527401546, true, new b(i2VarY3, function3, (vi) objN2), mVarA, 54), wiVar, eVar6, function7, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                        if (w.P()) {
                            w.X();
                        }
                        z12 = z15;
                        z10 = z14;
                        z11 = z13;
                        function4 = function7;
                        eVar3 = eVar6;
                    } else {
                        mVarA.n();
                        z10 = z6;
                        eVar3 = eVar2;
                        function4 = function1;
                        z11 = z8;
                        z12 = z7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.oi
                            public final Object invoke(Object obj, Object obj2) {
                                return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.P(function2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((38347923 & i8) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i8 & 1)) {
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    }
                    if (i11 != 0) {
                        z13 = false;
                    } else {
                        z13 = z8;
                    }
                    androidx.compose.ui.e eVar7 = eVar2;
                    if (i13 != 0) {
                        z14 = true;
                    } else {
                        z14 = z6;
                    }
                    if (i15 != 0) {
                        z15 = false;
                    } else {
                        z15 = z7;
                    }
                    if (w.P()) {
                        w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                    }
                    i2 i2VarY4 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(null, null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new vi(new Function0() { // from class: i1.ni
                            public final Object invoke() {
                                return ri.k(b2Var);
                            }
                        }, qVar);
                        mVarA.G(objN2);
                    }
                    Function0<Unit> function8 = function1;
                    o0.i(qVar, v.e(-527401546, true, new b(i2VarY4, function3, (vi) objN2), mVarA, 54), wiVar, eVar7, function8, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                    if (w.P()) {
                        w.X();
                    }
                    z12 = z15;
                    z10 = z14;
                    z11 = z13;
                    function4 = function8;
                    eVar3 = eVar7;
                } else {
                    mVarA.n();
                    z10 = z6;
                    eVar3 = eVar2;
                    function4 = function1;
                    z11 = z8;
                    z12 = z7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.oi
                        public final Object invoke(Object obj, Object obj2) {
                            return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function1 = function0;
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    z8 = z5;
                    if (mVarA.t(z8)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.t(z6)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.t(z7)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 256) != 0) {
                        i8 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.P(function2)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i8 |= i17;
                    }
                    if ((38347923 & i8) != 38347922) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i8 & 1)) {
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function1 = null;
                        }
                        if (i11 != 0) {
                            z13 = false;
                        } else {
                            z13 = z8;
                        }
                        androidx.compose.ui.e eVar8 = eVar2;
                        if (i13 != 0) {
                            z14 = true;
                        } else {
                            z14 = z6;
                        }
                        if (i15 != 0) {
                            z15 = false;
                        } else {
                            z15 = z7;
                        }
                        if (w.P()) {
                            w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                        }
                        i2 i2VarY5 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(null, null, 2, null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new vi(new Function0() { // from class: i1.ni
                                public final Object invoke() {
                                    return ri.k(b2Var);
                                }
                            }, qVar);
                            mVarA.G(objN2);
                        }
                        Function0<Unit> function9 = function1;
                        o0.i(qVar, v.e(-527401546, true, new b(i2VarY5, function3, (vi) objN2), mVarA, 54), wiVar, eVar8, function9, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                        if (w.P()) {
                            w.X();
                        }
                        z12 = z15;
                        z10 = z14;
                        z11 = z13;
                        function4 = function9;
                        eVar3 = eVar8;
                    } else {
                        mVarA.n();
                        z10 = z6;
                        eVar3 = eVar2;
                        function4 = function1;
                        z11 = z8;
                        z12 = z7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.oi
                            public final Object invoke(Object obj, Object obj2) {
                                return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.P(function2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((38347923 & i8) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i8 & 1)) {
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    }
                    if (i11 != 0) {
                        z13 = false;
                    } else {
                        z13 = z8;
                    }
                    androidx.compose.ui.e eVar9 = eVar2;
                    if (i13 != 0) {
                        z14 = true;
                    } else {
                        z14 = z6;
                    }
                    if (i15 != 0) {
                        z15 = false;
                    } else {
                        z15 = z7;
                    }
                    if (w.P()) {
                        w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                    }
                    i2 i2VarY6 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(null, null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new vi(new Function0() { // from class: i1.ni
                            public final Object invoke() {
                                return ri.k(b2Var);
                            }
                        }, qVar);
                        mVarA.G(objN2);
                    }
                    Function0<Unit> function10 = function1;
                    o0.i(qVar, v.e(-527401546, true, new b(i2VarY6, function3, (vi) objN2), mVarA, 54), wiVar, eVar9, function10, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                    if (w.P()) {
                        w.X();
                    }
                    z12 = z15;
                    z10 = z14;
                    z11 = z13;
                    function4 = function10;
                    eVar3 = eVar9;
                } else {
                    mVarA.n();
                    z10 = z6;
                    eVar3 = eVar2;
                    function4 = function1;
                    z11 = z8;
                    z12 = z7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.oi
                        public final Object invoke(Object obj, Object obj2) {
                            return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            z8 = z5;
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.t(z6)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (mVarA.t(z7)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.P(function2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((38347923 & i8) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i8 & 1)) {
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    }
                    if (i11 != 0) {
                        z13 = false;
                    } else {
                        z13 = z8;
                    }
                    androidx.compose.ui.e eVar10 = eVar2;
                    if (i13 != 0) {
                        z14 = true;
                    } else {
                        z14 = z6;
                    }
                    if (i15 != 0) {
                        z15 = false;
                    } else {
                        z15 = z7;
                    }
                    if (w.P()) {
                        w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                    }
                    i2 i2VarY7 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(null, null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new vi(new Function0() { // from class: i1.ni
                            public final Object invoke() {
                                return ri.k(b2Var);
                            }
                        }, qVar);
                        mVarA.G(objN2);
                    }
                    Function0<Unit> function11 = function1;
                    o0.i(qVar, v.e(-527401546, true, new b(i2VarY7, function3, (vi) objN2), mVarA, 54), wiVar, eVar10, function11, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                    if (w.P()) {
                        w.X();
                    }
                    z12 = z15;
                    z10 = z14;
                    z11 = z13;
                    function4 = function11;
                    eVar3 = eVar10;
                } else {
                    mVarA.n();
                    z10 = z6;
                    eVar3 = eVar2;
                    function4 = function1;
                    z11 = z8;
                    z12 = z7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.oi
                        public final Object invoke(Object obj, Object obj2) {
                            return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.P(function2)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i8 |= i17;
            }
            if ((38347923 & i8) != 38347922) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i8 & 1)) {
                if (i18 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    function1 = null;
                }
                if (i11 != 0) {
                    z13 = false;
                } else {
                    z13 = z8;
                }
                androidx.compose.ui.e eVar11 = eVar2;
                if (i13 != 0) {
                    z14 = true;
                } else {
                    z14 = z6;
                }
                if (i15 != 0) {
                    z15 = false;
                } else {
                    z15 = z7;
                }
                if (w.P()) {
                    w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                }
                i2 i2VarY8 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = q4.d(null, null, 2, null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                objN2 = mVarA.N();
                if (objN2 == companion.a()) {
                    objN2 = new vi(new Function0() { // from class: i1.ni
                        public final Object invoke() {
                            return ri.k(b2Var);
                        }
                    }, qVar);
                    mVarA.G(objN2);
                }
                Function0<Unit> function12 = function1;
                o0.i(qVar, v.e(-527401546, true, new b(i2VarY8, function3, (vi) objN2), mVarA, 54), wiVar, eVar11, function12, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                if (w.P()) {
                    w.X();
                }
                z12 = z15;
                z10 = z14;
                z11 = z13;
                function4 = function12;
                eVar3 = eVar11;
            } else {
                mVarA.n();
                z10 = z6;
                eVar3 = eVar2;
                function4 = function1;
                z11 = z8;
                z12 = z7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.oi
                    public final Object invoke(Object obj, Object obj2) {
                        return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        eVar2 = eVar;
        i9 = i7 & 16;
        if (i9 != 0) {
            if ((i6 & 24576) == 0) {
                function1 = function0;
                if (mVarA.P(function1)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i8 |= i10;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    z8 = z5;
                    if (mVarA.t(z8)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (mVarA.t(z6)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (mVarA.t(z7)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 256) != 0) {
                        i8 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.P(function2)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i8 |= i17;
                    }
                    if ((38347923 & i8) != 38347922) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (mVarA.e(z9, i8 & 1)) {
                        if (i18 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function1 = null;
                        }
                        if (i11 != 0) {
                            z13 = false;
                        } else {
                            z13 = z8;
                        }
                        androidx.compose.ui.e eVar12 = eVar2;
                        if (i13 != 0) {
                            z14 = true;
                        } else {
                            z14 = z6;
                        }
                        if (i15 != 0) {
                            z15 = false;
                        } else {
                            z15 = z7;
                        }
                        if (w.P()) {
                            w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                        }
                        i2 i2VarY9 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(null, null, 2, null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new vi(new Function0() { // from class: i1.ni
                                public final Object invoke() {
                                    return ri.k(b2Var);
                                }
                            }, qVar);
                            mVarA.G(objN2);
                        }
                        Function0<Unit> function13 = function1;
                        o0.i(qVar, v.e(-527401546, true, new b(i2VarY9, function3, (vi) objN2), mVarA, 54), wiVar, eVar12, function13, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                        if (w.P()) {
                            w.X();
                        }
                        z12 = z15;
                        z10 = z14;
                        z11 = z13;
                        function4 = function13;
                        eVar3 = eVar12;
                    } else {
                        mVarA.n();
                        z10 = z6;
                        eVar3 = eVar2;
                        function4 = function1;
                        z11 = z8;
                        z12 = z7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.oi
                            public final Object invoke(Object obj, Object obj2) {
                                return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.P(function2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((38347923 & i8) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i8 & 1)) {
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    }
                    if (i11 != 0) {
                        z13 = false;
                    } else {
                        z13 = z8;
                    }
                    androidx.compose.ui.e eVar13 = eVar2;
                    if (i13 != 0) {
                        z14 = true;
                    } else {
                        z14 = z6;
                    }
                    if (i15 != 0) {
                        z15 = false;
                    } else {
                        z15 = z7;
                    }
                    if (w.P()) {
                        w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                    }
                    i2 i2VarY10 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(null, null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new vi(new Function0() { // from class: i1.ni
                            public final Object invoke() {
                                return ri.k(b2Var);
                            }
                        }, qVar);
                        mVarA.G(objN2);
                    }
                    Function0<Unit> function14 = function1;
                    o0.i(qVar, v.e(-527401546, true, new b(i2VarY10, function3, (vi) objN2), mVarA, 54), wiVar, eVar13, function14, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                    if (w.P()) {
                        w.X();
                    }
                    z12 = z15;
                    z10 = z14;
                    z11 = z13;
                    function4 = function14;
                    eVar3 = eVar13;
                } else {
                    mVarA.n();
                    z10 = z6;
                    eVar3 = eVar2;
                    function4 = function1;
                    z11 = z8;
                    z12 = z7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.oi
                        public final Object invoke(Object obj, Object obj2) {
                            return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            z8 = z5;
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.t(z6)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (mVarA.t(z7)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.P(function2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((38347923 & i8) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i8 & 1)) {
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    }
                    if (i11 != 0) {
                        z13 = false;
                    } else {
                        z13 = z8;
                    }
                    androidx.compose.ui.e eVar14 = eVar2;
                    if (i13 != 0) {
                        z14 = true;
                    } else {
                        z14 = z6;
                    }
                    if (i15 != 0) {
                        z15 = false;
                    } else {
                        z15 = z7;
                    }
                    if (w.P()) {
                        w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                    }
                    i2 i2VarY11 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(null, null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new vi(new Function0() { // from class: i1.ni
                            public final Object invoke() {
                                return ri.k(b2Var);
                            }
                        }, qVar);
                        mVarA.G(objN2);
                    }
                    Function0<Unit> function15 = function1;
                    o0.i(qVar, v.e(-527401546, true, new b(i2VarY11, function3, (vi) objN2), mVarA, 54), wiVar, eVar14, function15, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                    if (w.P()) {
                        w.X();
                    }
                    z12 = z15;
                    z10 = z14;
                    z11 = z13;
                    function4 = function15;
                    eVar3 = eVar14;
                } else {
                    mVarA.n();
                    z10 = z6;
                    eVar3 = eVar2;
                    function4 = function1;
                    z11 = z8;
                    z12 = z7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.oi
                        public final Object invoke(Object obj, Object obj2) {
                            return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.P(function2)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i8 |= i17;
            }
            if ((38347923 & i8) != 38347922) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i8 & 1)) {
                if (i18 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    function1 = null;
                }
                if (i11 != 0) {
                    z13 = false;
                } else {
                    z13 = z8;
                }
                androidx.compose.ui.e eVar15 = eVar2;
                if (i13 != 0) {
                    z14 = true;
                } else {
                    z14 = z6;
                }
                if (i15 != 0) {
                    z15 = false;
                } else {
                    z15 = z7;
                }
                if (w.P()) {
                    w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                }
                i2 i2VarY12 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = q4.d(null, null, 2, null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                objN2 = mVarA.N();
                if (objN2 == companion.a()) {
                    objN2 = new vi(new Function0() { // from class: i1.ni
                        public final Object invoke() {
                            return ri.k(b2Var);
                        }
                    }, qVar);
                    mVarA.G(objN2);
                }
                Function0<Unit> function16 = function1;
                o0.i(qVar, v.e(-527401546, true, new b(i2VarY12, function3, (vi) objN2), mVarA, 54), wiVar, eVar15, function16, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                if (w.P()) {
                    w.X();
                }
                z12 = z15;
                z10 = z14;
                z11 = z13;
                function4 = function16;
                eVar3 = eVar15;
            } else {
                mVarA.n();
                z10 = z6;
                eVar3 = eVar2;
                function4 = function1;
                z11 = z8;
                z12 = z7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.oi
                    public final Object invoke(Object obj, Object obj2) {
                        return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        function1 = function0;
        i11 = i7 & 32;
        if (i11 != 0) {
            if ((196608 & i6) == 0) {
                z8 = z5;
                if (mVarA.t(z8)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i8 |= i12;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.t(z6)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (mVarA.t(z7)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.P(function2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((38347923 & i8) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i8 & 1)) {
                    if (i18 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    }
                    if (i11 != 0) {
                        z13 = false;
                    } else {
                        z13 = z8;
                    }
                    androidx.compose.ui.e eVar16 = eVar2;
                    if (i13 != 0) {
                        z14 = true;
                    } else {
                        z14 = z6;
                    }
                    if (i15 != 0) {
                        z15 = false;
                    } else {
                        z15 = z7;
                    }
                    if (w.P()) {
                        w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                    }
                    i2 i2VarY13 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(null, null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new vi(new Function0() { // from class: i1.ni
                            public final Object invoke() {
                                return ri.k(b2Var);
                            }
                        }, qVar);
                        mVarA.G(objN2);
                    }
                    Function0<Unit> function17 = function1;
                    o0.i(qVar, v.e(-527401546, true, new b(i2VarY13, function3, (vi) objN2), mVarA, 54), wiVar, eVar16, function17, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                    if (w.P()) {
                        w.X();
                    }
                    z12 = z15;
                    z10 = z14;
                    z11 = z13;
                    function4 = function17;
                    eVar3 = eVar16;
                } else {
                    mVarA.n();
                    z10 = z6;
                    eVar3 = eVar2;
                    function4 = function1;
                    z11 = z8;
                    z12 = z7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.oi
                        public final Object invoke(Object obj, Object obj2) {
                            return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.P(function2)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i8 |= i17;
            }
            if ((38347923 & i8) != 38347922) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i8 & 1)) {
                if (i18 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    function1 = null;
                }
                if (i11 != 0) {
                    z13 = false;
                } else {
                    z13 = z8;
                }
                androidx.compose.ui.e eVar17 = eVar2;
                if (i13 != 0) {
                    z14 = true;
                } else {
                    z14 = z6;
                }
                if (i15 != 0) {
                    z15 = false;
                } else {
                    z15 = z7;
                }
                if (w.P()) {
                    w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                }
                i2 i2VarY14 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = q4.d(null, null, 2, null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                objN2 = mVarA.N();
                if (objN2 == companion.a()) {
                    objN2 = new vi(new Function0() { // from class: i1.ni
                        public final Object invoke() {
                            return ri.k(b2Var);
                        }
                    }, qVar);
                    mVarA.G(objN2);
                }
                Function0<Unit> function18 = function1;
                o0.i(qVar, v.e(-527401546, true, new b(i2VarY14, function3, (vi) objN2), mVarA, 54), wiVar, eVar17, function18, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                if (w.P()) {
                    w.X();
                }
                z12 = z15;
                z10 = z14;
                z11 = z13;
                function4 = function18;
                eVar3 = eVar17;
            } else {
                mVarA.n();
                z10 = z6;
                eVar3 = eVar2;
                function4 = function1;
                z11 = z8;
                z12 = z7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.oi
                    public final Object invoke(Object obj, Object obj2) {
                        return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        z8 = z5;
        i13 = i7 & 64;
        if (i13 != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (mVarA.t(z6)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i8 |= i14;
        }
        i15 = i7 & 128;
        if (i15 != 0) {
            if ((i6 & 12582912) == 0) {
                if (mVarA.t(z7)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i8 |= i16;
            }
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.P(function2)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i8 |= i17;
            }
            if ((38347923 & i8) != 38347922) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (mVarA.e(z9, i8 & 1)) {
                if (i18 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    function1 = null;
                }
                if (i11 != 0) {
                    z13 = false;
                } else {
                    z13 = z8;
                }
                androidx.compose.ui.e eVar18 = eVar2;
                if (i13 != 0) {
                    z14 = true;
                } else {
                    z14 = z6;
                }
                if (i15 != 0) {
                    z15 = false;
                } else {
                    z15 = z7;
                }
                if (w.P()) {
                    w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                }
                i2 i2VarY15 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = q4.d(null, null, 2, null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                objN2 = mVarA.N();
                if (objN2 == companion.a()) {
                    objN2 = new vi(new Function0() { // from class: i1.ni
                        public final Object invoke() {
                            return ri.k(b2Var);
                        }
                    }, qVar);
                    mVarA.G(objN2);
                }
                Function0<Unit> function19 = function1;
                o0.i(qVar, v.e(-527401546, true, new b(i2VarY15, function3, (vi) objN2), mVarA, 54), wiVar, eVar18, function19, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                if (w.P()) {
                    w.X();
                }
                z12 = z15;
                z10 = z14;
                z11 = z13;
                function4 = function19;
                eVar3 = eVar18;
            } else {
                mVarA.n();
                z10 = z6;
                eVar3 = eVar2;
                function4 = function1;
                z11 = z8;
                z12 = z7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.oi
                    public final Object invoke(Object obj, Object obj2) {
                        return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 12582912;
        if ((i7 & 256) != 0) {
            i8 |= 100663296;
        } else if ((i6 & 100663296) == 0) {
            if (mVarA.P(function2)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i8 |= i17;
        }
        if ((38347923 & i8) != 38347922) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (mVarA.e(z9, i8 & 1)) {
            if (i18 != 0) {
                eVar2 = androidx.compose.ui.e.INSTANCE;
            }
            if (i9 != 0) {
                function1 = null;
            }
            if (i11 != 0) {
                z13 = false;
            } else {
                z13 = z8;
            }
            androidx.compose.ui.e eVar19 = eVar2;
            if (i13 != 0) {
                z14 = true;
            } else {
                z14 = z6;
            }
            if (i15 != 0) {
                z15 = false;
            } else {
                z15 = z7;
            }
            if (w.P()) {
                w.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
            }
            i2 i2VarY16 = t2.y(wiVar.a(), "tooltip transition", mVarA, a1.f10d | 48, 0);
            objN = mVarA.N();
            companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = q4.d(null, null, 2, null);
                mVarA.G(objN);
            }
            b2Var = (b2) objN;
            objN2 = mVarA.N();
            if (objN2 == companion.a()) {
                objN2 = new vi(new Function0() { // from class: i1.ni
                    public final Object invoke() {
                        return ri.k(b2Var);
                    }
                }, qVar);
                mVarA.G(objN2);
            }
            Function0<Unit> function110 = function1;
            o0.i(qVar, v.e(-527401546, true, new b(i2VarY16, function3, (vi) objN2), mVarA, 54), wiVar, eVar19, function110, z13, z14, z15, v.e(-23901870, true, new c(b2Var, function2), mVarA, 54), mVarA, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
            if (w.P()) {
                w.X();
            }
            z12 = z15;
            z10 = z14;
            z11 = z13;
            function4 = function110;
            eVar3 = eVar19;
        } else {
            mVarA.n();
            z10 = z6;
            eVar3 = eVar2;
            function4 = function1;
            z11 = z8;
            z12 = z7;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.oi
                public final Object invoke(Object obj, Object obj2) {
                    return ri.l(qVar, function3, wiVar, eVar3, function4, z11, z10, z12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r k(b2 b2Var) {
        return (r) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.window.q qVar, Function3 function3, wi wiVar, androidx.compose.ui.e eVar, Function0 function0, boolean z5, boolean z6, boolean z7, Function2 function2, int i6, int i7, m mVar, int i8) {
        j(qVar, function3, wiVar, eVar, function0, z5, z6, z7, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final androidx.compose.ui.e m(@NotNull androidx.compose.ui.e eVar, @NotNull i2<Boolean> i2Var) {
        return androidx.compose.ui.c.b(eVar, w1.b() ? new d(i2Var) : w1.a(), new e(i2Var));
    }

    public static final float n(float f6, int i6, @NotNull h2.g gVar) {
        float fMin;
        float left = gVar.getLeft();
        float right = gVar.getRight();
        float f7 = 2;
        float f8 = (left + right) / f7;
        float f9 = i6;
        if (f6 >= f9) {
            return f8;
        }
        float f10 = f6 / f7;
        if (f8 - f10 < 0.0f) {
            fMin = Math.max(f6 - f9, -left);
        } else {
            if (f8 + f10 <= f9) {
                return f10;
            }
            fMin = Math.min(f6 - right, 0.0f);
        }
        return f8 + fMin;
    }

    @NotNull
    public static final s2 o() {
        return f14918f;
    }

    public static final float p() {
        return f14913a;
    }

    public static final float q() {
        return f14914b;
    }

    public static final float r() {
        return f14915c;
    }

    private static final androidx.compose.ui.e s(androidx.compose.ui.e eVar, final b2<e1> b2Var, final x3.d dVar, final long j6, final Function1<? super androidx.compose.ui.layout.m, ? extends r> function1, final androidx.compose.ui.window.q qVar) {
        return j.a(eVar, new Function3() { // from class: i1.pi
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ri.t(j6, function1, dVar, qVar, b2Var, (androidx.compose.ui.layout.m) obj, (c0) obj2, (b) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x009a A[PHI: r24 r25
  0x009a: PHI (r24v3 float) = (r24v1 float), (r24v4 float), (r24v4 float), (r24v4 float) binds: [B:30:0x00c5, B:26:0x00b5, B:23:0x00ad, B:18:0x0098] A[DONT_GENERATE, DONT_INLINE]
  0x009a: PHI (r25v2 char) = (r25v0 char), (r25v3 char), (r25v3 char), (r25v3 char) binds: [B:30:0x00c5, B:26:0x00b5, B:23:0x00ad, B:18:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0150, code lost:
    
        r7 = r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final e0 t(long j6, Function1 function1, x3.d dVar, androidx.compose.ui.window.q qVar, b2 b2Var, androidx.compose.ui.layout.m mVar, c0 c0Var, x3.b bVar) {
        char c6;
        float f6;
        long jE;
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(bVar.getValue());
        int width = vVarU0.getWidth();
        int height = vVarU0.getHeight();
        int i6 = (int) (j6 >> 32);
        int i7 = (int) (j6 & 4294967295L);
        float f7 = width;
        float f8 = height;
        r rVar = (r) function1.invoke(mVar);
        if (rVar != null) {
            int iR1 = dVar.r1(f14913a);
            h2.g gVarC = s.c(rVar);
            float top = gVarC.getTop();
            float bottom = gVarC.getBottom();
            float right = gVarC.getRight();
            float left = gVarC.getLeft();
            boolean z5 = qVar instanceof ti;
            if (z5) {
                f6 = 0.0f;
                int type = ((ti) qVar).getType();
                ii.Companion companion = ii.INSTANCE;
                c6 = ' ';
                if (ii.h(type, companion.d()) || ii.h(type, companion.e()) || ii.h(type, companion.f()) || ii.h(type, companion.c())) {
                    f8 /= 2;
                } else if (!ii.h(type, companion.a()) ? !(!ii.h(type, companion.b()) ? (top - f8) - iR1 >= 0.0f : bottom + f8 + iR1 > i7) : (top - f8) - iR1 < 0.0f) {
                    f8 = f6;
                }
            } else {
                c6 = ' ';
                f6 = 0.0f;
                if ((top - f8) - iR1 < 0.0f) {
                    f8 = f6;
                }
            }
            if (z5) {
                int type2 = ((ti) qVar).getType();
                ii.Companion companion2 = ii.INSTANCE;
                if (ii.h(type2, companion2.d())) {
                    jE = h2.e.e((((long) Float.floatToRawIntBits((left - ((float) iR1)) - f7 < f6 ? f6 : f7)) << c6) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L));
                } else if (ii.h(type2, companion2.e())) {
                    jE = h2.e.e((((long) Float.floatToRawIntBits((right + ((float) iR1)) + f7 > ((float) i6) ? f7 : f6)) << c6) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L));
                } else if (ii.h(type2, companion2.f())) {
                    float f9 = mVar.getLayoutDirection() == t.Ltr ? f6 : f6;
                    jE = h2.e.e((((long) Float.floatToRawIntBits(f9)) << c6) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L));
                } else if (ii.h(type2, companion2.c())) {
                    jE = h2.e.e((((long) Float.floatToRawIntBits((mVar.getLayoutDirection() != t.Ltr ? (left - ((float) iR1)) - f7 >= f6 : (right + ((float) iR1)) + f7 > ((float) i6)) ? f7 : f6)) << c6) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L));
                } else {
                    jE = h2.e.e((((long) Float.floatToRawIntBits(n(f7, i6, gVarC))) << c6) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L));
                }
            } else {
                jE = h2.e.e((((long) Float.floatToRawIntBits(n(f7, i6, gVarC))) << c6) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L));
            }
            float[] fArrC = e1.c(null, 1, null);
            e1.q(fArrC, Float.intBitsToFloat((int) (jE >> c6)), Float.intBitsToFloat((int) (jE & 4294967295L)), 0.0f, 4, null);
            if (z5) {
                int type3 = ((ti) qVar).getType();
                ii.Companion companion3 = ii.INSTANCE;
                if (ii.h(type3, companion3.d())) {
                    if ((left - iR1) - f7 < f6) {
                        e1.l(fArrC, 90.0f);
                    } else {
                        e1.l(fArrC, -90.0f);
                    }
                } else if (ii.h(type3, companion3.e())) {
                    if (right + iR1 + f7 > i6) {
                        e1.l(fArrC, -90.0f);
                    } else {
                        e1.l(fArrC, 90.0f);
                    }
                } else if (ii.h(type3, companion3.f())) {
                    if (mVar.getLayoutDirection() == t.Ltr) {
                        if ((left - iR1) - f7 < f6) {
                            e1.l(fArrC, 90.0f);
                        } else {
                            e1.l(fArrC, -90.0f);
                        }
                    } else if (right + iR1 + f7 > i6) {
                        e1.l(fArrC, -90.0f);
                    } else {
                        e1.l(fArrC, 90.0f);
                    }
                } else if (ii.h(type3, companion3.c())) {
                    if (mVar.getLayoutDirection() == t.Ltr) {
                        if (right + iR1 + f7 > i6) {
                            e1.l(fArrC, -90.0f);
                        } else {
                            e1.l(fArrC, 90.0f);
                        }
                    } else if ((left - iR1) - f7 < f6) {
                        e1.l(fArrC, 90.0f);
                    } else {
                        e1.l(fArrC, -90.0f);
                    }
                } else if (f8 == f6) {
                    e1.k(fArrC, 180.0f);
                }
            } else if (f8 == f6) {
                e1.k(fArrC, 180.0f);
            }
            b2Var.setValue(e1.a(fArrC));
        }
        return androidx.compose.ui.layout.m.s1(mVar, width, height, null, new Function1() { // from class: i1.qi
            public final Object invoke(Object obj) {
                return ri.u(vVarU0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.K(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final wi v(boolean z5, boolean z6, @Nullable t1 t1Var, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 1) != 0) {
            z5 = false;
        }
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        if ((i7 & 4) != 0) {
            t1Var = f0.f16510a.a();
        }
        if (w.P()) {
            w.Y(-1413230530, i6, -1, "androidx.compose.material3.rememberTooltipState (Tooltip.kt:962)");
        }
        boolean z7 = ((((i6 & 112) ^ 48) > 32 && mVar.t(z6)) || (i6 & 48) == 32) | ((((i6 & 896) ^ 384) > 256 && mVar.changed(t1Var)) || (i6 & 384) == 256);
        Object objN = mVar.N();
        if (z7 || objN == m.INSTANCE.a()) {
            objN = new xi(z5, z6, t1Var);
            mVar.G(objN);
        }
        xi xiVar = (xi) objN;
        if (w.P()) {
            w.X();
        }
        return xiVar;
    }
}

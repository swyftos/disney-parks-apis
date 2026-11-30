package p005g1;

import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.t1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.e1;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.s0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.y0;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.y1;
import androidx.compose.ui.window.q;
import com.baidu.location.LocationConst;
import h1.f0;
import h1.o0;
import j1.a0;
import j1.g0;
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
import p008k1.b0;
import p008k1.c0;
import p008k1.d3;
import p008k1.g;
import p008k1.h2;
import p008k1.k2;
import p008k1.n3;
import p008k1.o1;
import p008k1.q3;
import u2.d0;
import u2.e0;
import u2.r;
import u2.s;
import u3.b;
import u3.h;
import u3.t;
import z.a1;
import z.h0;
import z.p3;
import z.s2;
import z.v2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a\u0080\u0001\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001as\u0010\u001e\u001a\u00020\u0004*\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00162\b\b\u0002\u0010\u001d\u001a\u00020\u00162\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a-\u0010$\u001a\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\r2\b\b\u0002\u0010!\u001a\u00020\r2\b\b\u0002\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%\u001a!\u0010(\u001a\u00020\t*\u00020\t2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0&H\u0000¢\u0006\u0004\b(\u0010)\u001a'\u00100\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b0\u00101\u001aT\u0010<\u001a\u00020\t*\u00020\t2\f\u00104\u001a\b\u0012\u0004\u0012\u000203022\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\u0019\u0010;\u001a\u0015\u0012\u0004\u0012\u000209\u0012\u0006\u0012\u0004\u0018\u00010:0\u0002¢\u0006\u0002\b\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b<\u0010=\"\u001a\u0010B\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u001a\u0010E\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010?\u001a\u0004\bD\u0010A\"\u001a\u0010H\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\bF\u0010?\u001a\u0004\bG\u0010A\"\u0014\u0010J\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010?\"\u0014\u0010L\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010?\"\u001a\u0010R\u001a\u00020M8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u001a\u0010T\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010?\u001a\u0004\bS\u0010A\"\u001a\u0010W\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\bU\u0010?\u001a\u0004\bV\u0010A\"\u0014\u0010Y\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010?\"\u0014\u0010Z\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010?\"\u001a\u0010]\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b[\u0010?\u001a\u0004\b\\\u0010A\"\u001a\u0010`\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b^\u0010?\u001a\u0004\b_\u0010A¨\u0006c²\u0006\f\u0010a\u001a\u00020*8\nX\u008a\u0084\u0002²\u0006\f\u0010b\u001a\u00020*8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/window/q;", "positionProvider", "Lkotlin/Function1;", "Lg1/mh;", "", "Lkotlin/ExtensionFunctionType;", "tooltip", "Lg1/oh;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "onDismissRequest", "", "focusable", "enableUserInput", "hasAction", "content", "j", "(Landroidx/compose/ui/window/q;Lkotlin/jvm/functions/Function3;Lg1/oh;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/x1;", "caretShape", "Lu3/h;", "maxWidth", "shape", "Landroidx/compose/ui/graphics/i0;", "contentColor", "containerColor", "tonalElevation", "shadowElevation", "g", "(Lg1/mh;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/x1;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "initialIsVisible", "isPersistent", "Landroidx/compose/foundation/t1;", "mutatorMutex", "v", "(ZZLandroidx/compose/foundation/t1;Landroidx/compose/runtime/Composer;II)Lg1/oh;", "Lz/h2;", "transition", "m", "(Landroidx/compose/ui/Modifier;Lz/h2;)Landroidx/compose/ui/Modifier;", "", "tooltipWidth", "", "screenWidthPx", "Le2/g;", "anchorBounds", "n", "(FILe2/g;)F", "Lk1/o1;", "Landroidx/compose/ui/graphics/e1;", "transformationMatrix", "Lu3/d;", "density", "Lu3/r;", "windowContainerSize", "Landroidx/compose/ui/layout/m;", "Lu2/r;", "getAnchorLayoutCoordinates", "s", "(Landroidx/compose/ui/Modifier;Lk1/o1;Lu3/d;JLkotlin/jvm/functions/Function1;Landroidx/compose/ui/window/q;)Landroidx/compose/ui/Modifier;", "a", "F", "p", "()F", "SpacingBetweenTooltipAndAnchor", "b", "q", "TooltipMinHeight", "c", "r", "TooltipMinWidth", "d", "PlainTooltipVerticalPadding", "e", "PlainTooltipHorizontalPadding", "Landroidx/compose/foundation/layout/r2;", "f", "Landroidx/compose/foundation/layout/r2;", "o", "()Landroidx/compose/foundation/layout/r2;", "PlainTooltipContentPadding", "getRichTooltipHorizontalPadding", "RichTooltipHorizontalPadding", "h", "getHeightToSubheadFirstLine", "HeightToSubheadFirstLine", "i", "HeightFromSubheadToTextFirstLine", "TextBottomPadding", "k", "getActionLabelMinHeight", "ActionLabelMinHeight", "l", "getActionLabelBottomPadding", "ActionLabelBottomPadding", "scale", "alpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1654:1\n1282#2,6:1655\n1282#2,6:1661\n1282#2,6:1671\n1282#2,6:1679\n1282#2,6:1685\n1282#2,6:1691\n1282#2,6:1699\n1282#2,6:1705\n1282#2,6:1711\n113#3:1667\n113#3:1668\n113#3:1669\n113#3:1670\n113#3:1751\n113#3:1752\n113#3:1753\n113#3:1754\n113#3:1755\n113#3:1756\n113#3:1757\n113#3:1758\n113#3:1759\n113#3:1760\n113#3:1761\n75#4:1677\n75#4:1678\n75#4:1697\n75#4:1698\n110#5:1717\n54#6:1718\n59#6:1720\n85#7:1719\n90#7:1721\n53#7,3:1723\n53#7,3:1727\n53#7,3:1731\n53#7,3:1735\n53#7,3:1739\n53#7,3:1743\n60#7:1747\n70#7:1750\n30#8:1722\n30#8:1726\n30#8:1730\n30#8:1734\n30#8:1738\n30#8:1742\n65#9:1746\n69#9:1749\n22#10:1748\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt\n*L\n313#1:1655,6\n314#1:1661,6\n435#1:1671,6\n443#1:1679,6\n448#1:1685,6\n547#1:1691,6\n555#1:1699,6\n560#1:1705,6\n963#1:1711,6\n386#1:1667\n387#1:1668\n428#1:1669\n429#1:1670\n1641#1:1751\n1642#1:1752\n1643#1:1753\n1644#1:1754\n1645#1:1755\n1648#1:1756\n1649#1:1757\n1650#1:1758\n1651#1:1759\n1652#1:1760\n1653#1:1761\n436#1:1677\n437#1:1678\n548#1:1697\n549#1:1698\n1263#1:1717\n1330#1:1718\n1331#1:1720\n1330#1:1719\n1331#1:1721\n1405#1:1723,3\n1418#1:1727,3\n1440#1:1731,3\n1462#1:1735,3\n1465#1:1739,3\n1472#1:1743,3\n1477#1:1747\n1477#1:1750\n1405#1:1722\n1418#1:1726\n1440#1:1730\n1462#1:1734\n1465#1:1738\n1472#1:1742\n1477#1:1746\n1477#1:1749\n1477#1:1748\n*E\n"})
public final class jh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f13717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f13718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f13719c = h.h(40);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f13720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f13721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final r2 f13722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f13723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f13724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f13725i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f13726j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f13727k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f13728l;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$PlainTooltip$4\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1654:1\n70#2:1655\n67#2,9:1656\n77#2:1695\n79#3,6:1665\n86#3,3:1680\n89#3,2:1689\n93#3:1694\n347#4,9:1671\n356#4,3:1691\n4206#5,6:1683\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$PlainTooltip$4\n*L\n463#1:1655\n463#1:1656,9\n463#1:1695\n463#1:1665,6\n463#1:1680,3\n463#1:1689,2\n463#1:1694\n463#1:1671,9\n463#1:1691,3\n463#1:1683,6\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f13729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f13730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13731c;

        /* JADX WARN: Multi-variable type inference failed */
        a(float f6, long j6, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f13729a = f6;
            this.f13730b = j6;
            this.f13731c = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1573998995, i6, -1, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.kt:462)");
            }
            Modifier modifierL = o2.l(g3.v(Modifier.INSTANCE, jh.r(), jh.q(), this.f13729a, 0.0f, 8, null), jh.o());
            long j6 = this.f13730b;
            Function2<Composer, Integer, Unit> function2 = this.f13731c;
            d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierL);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            v vVar = v.f3649a;
            b0.d(new h2[]{n2.a().d(i0.l(j6)), af.i().d(zh.e(g0.f17757a.d(), composer, 6))}, function2, composer, h2.f19058i);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$TooltipBox$3\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1654:1\n70#2:1655\n67#2,9:1656\n77#2:1695\n79#3,6:1665\n86#3,3:1680\n89#3,2:1689\n93#3:1694\n347#4,9:1671\n356#4,3:1691\n4206#5,6:1683\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$TooltipBox$3\n*L\n322#1:1655\n322#1:1656,9\n322#1:1695\n322#1:1665,6\n322#1:1680,3\n322#1:1689,2\n322#1:1694\n322#1:1671,9\n322#1:1691,3\n322#1:1683,6\n*E\n"})
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z.h2<Boolean> f13732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<mh, Composer, Integer, Unit> f13733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ nh f13734c;

        /* JADX WARN: Multi-variable type inference failed */
        b(z.h2<Boolean> h2Var, Function3<? super mh, ? super Composer, ? super Integer, Unit> function3, nh nhVar) {
            this.f13732a = h2Var;
            this.f13733b = function3;
            this.f13734c = nhVar;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-527401546, i6, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:321)");
            }
            Modifier modifierM = jh.m(Modifier.INSTANCE, this.f13732a);
            Function3<mh, Composer, Integer, Unit> function3 = this.f13733b;
            nh nhVar = this.f13734c;
            d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierM);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            v vVar = v.f3649a;
            function3.invoke(nhVar, composer, 6);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$TooltipBox$wrappedContent$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1654:1\n1282#2,6:1655\n70#3:1661\n67#3,9:1662\n77#3:1701\n79#4,6:1671\n86#4,3:1686\n89#4,2:1695\n93#4:1700\n347#5,9:1677\n356#5,3:1697\n4206#6,6:1689\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$TooltipBox$wrappedContent$1\n*L\n317#1:1655,6\n317#1:1661\n317#1:1662,9\n317#1:1701\n317#1:1671,6\n317#1:1686,3\n317#1:1695,2\n317#1:1700\n317#1:1677,9\n317#1:1697,3\n317#1:1689,6\n*E\n"})
    static final class c implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o1<r> f13735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13736b;

        /* JADX WARN: Multi-variable type inference failed */
        c(o1<r> o1Var, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f13735a = o1Var;
            this.f13736b = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(o1 o1Var, r rVar) {
            o1Var.setValue(rVar);
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-23901870, i6, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:316)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            final o1<r> o1Var = this.f13735a;
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.kh
                    public final Object invoke(Object obj) {
                        return jh.c.c(o1Var, (r) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierA = o.a(companion, (Function1) objO);
            Function2<Composer, Integer, Unit> function2 = this.f13736b;
            d0 d0VarI = p.i(y1.e.INSTANCE.o(), false);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierA);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            v vVar = v.f3649a;
            function2.invoke(composer, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Tooltip.kt\nandroidx/compose/material3/TooltipKt\n*L\n1#1,110:1\n1264#2,3:111\n*E\n"})
    public static final class d extends Lambda implements Function1<y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z.h2 f13737a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(z.h2 h2Var) {
            super(1);
            this.f13737a = h2Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(y1 y1Var) {
            y1Var.d("animateTooltip");
            y1Var.getProperties().a("transition", this.f13737a);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$animateTooltip$2\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1654:1\n1925#2:1655\n1832#2,7:1656\n1925#2:1663\n1832#2,7:1664\n85#3:1671\n85#3:1672\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$animateTooltip$2\n*L\n1272#1:1655\n1272#1:1656,7\n1280#1:1663\n1280#1:1664,7\n1272#1:1671\n1280#1:1672\n*E\n"})
    static final class e implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z.h2<Boolean> f13738a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function3<z.h2.b<Boolean>, Composer, Integer, h0<Float>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0<Float> f13739a;

            a(h0<Float> h0Var) {
                this.f13739a = h0Var;
            }

            public final h0<Float> a(z.h2.b<Boolean> bVar, Composer composer, int i6) {
                composer.v(-281714272);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-281714272, i6, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1280)");
                }
                h0<Float> h0Var = this.f13739a;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                composer.t();
                return h0Var;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a((z.h2.b) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class b implements Function3<z.h2.b<Boolean>, Composer, Integer, h0<Float>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0<Float> f13740a;

            b(h0<Float> h0Var) {
                this.f13740a = h0Var;
            }

            public final h0<Float> a(z.h2.b<Boolean> bVar, Composer composer, int i6) {
                composer.v(386845748);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(386845748, i6, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1272)");
                }
                h0<Float> h0Var = this.f13740a;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                composer.t();
                return h0Var;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a((z.h2.b) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        }

        e(z.h2<Boolean> h2Var) {
            this.f13738a = h2Var;
        }

        private static final float b(n3<Float> n3Var) {
            return n3Var.getValue().floatValue();
        }

        private static final float c(n3<Float> n3Var) {
            return n3Var.getValue().floatValue();
        }

        public final Modifier a(Modifier modifier, Composer composer, int i6) {
            composer.v(-1498516085);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1498516085, i6, -1, "androidx.compose.material3.animateTooltip.<anonymous> (Tooltip.kt:1268)");
            }
            h0 h0VarB = n9.b(a0.FastSpatial, composer, 6);
            h0 h0VarB2 = n9.b(a0.FastEffects, composer, 6);
            z.h2<Boolean> h2Var = this.f13738a;
            b bVar = new b(h0VarB);
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            v2<Float, z.o> v2VarO = p3.O(floatCompanionObject);
            boolean zBooleanValue = h2Var.p().booleanValue();
            composer.v(-1553362193);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1553362193, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1275)");
            }
            float f6 = zBooleanValue ? 1.0f : 0.8f;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            Float fValueOf = Float.valueOf(f6);
            boolean zBooleanValue2 = h2Var.w().booleanValue();
            composer.v(-1553362193);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1553362193, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1275)");
            }
            float f7 = zBooleanValue2 ? 1.0f : 0.8f;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            n3 n3VarT = s2.t(h2Var, fValueOf, Float.valueOf(f7), (h0) bVar.invoke(h2Var.u(), composer, 0), v2VarO, "tooltip transition: scaling", composer, 196608);
            z.h2<Boolean> h2Var2 = this.f13738a;
            a aVar = new a(h0VarB2);
            v2<Float, z.o> v2VarO2 = p3.O(floatCompanionObject);
            boolean zBooleanValue3 = h2Var2.p().booleanValue();
            composer.v(2073045083);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2073045083, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1283)");
            }
            float f8 = zBooleanValue3 ? 1.0f : 0.0f;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            Float fValueOf2 = Float.valueOf(f8);
            boolean zBooleanValue4 = h2Var2.w().booleanValue();
            composer.v(2073045083);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2073045083, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1283)");
            }
            float f9 = zBooleanValue4 ? 1.0f : 0.0f;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            Modifier modifierB = w0.b(modifier, (124895 & 1) != 0 ? 1.0f : b(n3VarT), (124895 & 2) != 0 ? 1.0f : b(n3VarT), (124895 & 4) == 0 ? c(s2.t(h2Var2, fValueOf2, Float.valueOf(f9), (h0) aVar.invoke(h2Var2.u(), composer, 0), v2VarO2, "tooltip transition: alpha", composer, 196608)) : 1.0f, (124895 & 8) != 0 ? 0.0f : 0.0f, (124895 & 16) != 0 ? 0.0f : 0.0f, (124895 & 32) != 0 ? 0.0f : 0.0f, (124895 & 64) != 0 ? 0.0f : 0.0f, (124895 & 128) != 0 ? 0.0f : 0.0f, (124895 & 256) == 0 ? 0.0f : 0.0f, (124895 & 512) != 0 ? 8.0f : 0.0f, (124895 & 1024) != 0 ? f2.INSTANCE.a() : 0L, (124895 & 2048) != 0 ? q1.a() : null, (124895 & 4096) != 0 ? false : false, (124895 & 8192) != 0 ? null : null, (124895 & 16384) != 0 ? y0.a() : 0L, (32768 & 124895) != 0 ? y0.a() : 0L, (124895 & 65536) != 0 ? s0.INSTANCE.a() : 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return modifierB;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    static {
        float f6 = 4;
        f13717a = h.h(f6);
        float f7 = 24;
        f13718b = h.h(f7);
        float fH = h.h(f6);
        f13720d = fH;
        float f8 = 8;
        float fH2 = h.h(f8);
        f13721e = fH2;
        f13722f = o2.f(fH2, fH);
        float f9 = 16;
        f13723g = h.h(f9);
        f13724h = h.h(28);
        f13725i = h.h(f7);
        f13726j = h.h(f9);
        f13727k = h.h(36);
        f13728l = h.h(f8);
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
    public static final void g(final mh mhVar, Modifier modifier, x1 x1Var, float f6, x1 x1Var2, long j6, long j7, float f7, float f8, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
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
        boolean z6;
        Composer composer2;
        final float f9;
        final Modifier modifier3;
        final x1 x1Var4;
        final x1 x1Var5;
        final float f10;
        final long j8;
        final long j9;
        final float f11;
        d3 d3VarF;
        long jC;
        long jA;
        float fH;
        float fH2;
        float f12;
        int i20;
        long j10;
        long j11;
        Modifier modifier4;
        x1 x1Var6;
        Object objO;
        Composer.Companion companion;
        o1 o1Var;
        boolean z7;
        Object objO2;
        boolean z8;
        boolean z9;
        Object objO3;
        int i21;
        Composer composerD = composer.D(-343758958);
        if ((Integer.MIN_VALUE & i7) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = ((i6 & 8) == 0 ? composerD.changed(mhVar) : composerD.R(mhVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i22 = i7 & 1;
        if (i22 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i9 = i7 & 2;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    x1Var3 = x1Var;
                    if (composerD.changed(x1Var3)) {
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
                        if (composerD.x(fD)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    if ((i6 & 24576) == 0) {
                        if ((i7 & 8) == 0) {
                            x1VarB = x1Var2;
                            int i23 = composerD.changed(x1VarB) ? 16384 : 8192;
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
                            int i24 = composerD.A(j6) ? 131072 : 65536;
                            i8 |= i24;
                        } else {
                            i13 = i22;
                        }
                        i8 |= i24;
                    } else {
                        i13 = i22;
                    }
                    if ((i6 & 1572864) != 0) {
                        if ((i7 & 32) == 0 || !composerD.A(j7)) {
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
                        if (composerD.x(f7)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i8 |= i15;
                    }
                    i16 = i7 & 128;
                    if (i16 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.x(f8)) {
                                i17 = 67108864;
                            } else {
                                i17 = 33554432;
                            }
                            i8 |= i17;
                        }
                        if ((i7 & 256) != 0) {
                            i8 |= 805306368;
                        } else if ((i6 & 805306368) == 0) {
                            if (composerD.R(function2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i8 |= i18;
                        }
                        i19 = i8;
                        if ((306783379 & i8) != 306783378) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i19 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0 || composerD.s()) {
                                if (i13 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i9 != 0) {
                                    x1Var3 = null;
                                }
                                if (i11 != 0) {
                                    fD = ch.f12918a.d();
                                }
                                if ((i7 & 8) != 0) {
                                    i19 &= -57345;
                                    x1VarB = ch.f12918a.b(composerD, 6);
                                }
                                if ((i7 & 16) != 0) {
                                    jC = ch.f12918a.c(composerD, 6);
                                    i19 &= -458753;
                                } else {
                                    jC = j6;
                                }
                                if ((i7 & 32) != 0) {
                                    jA = ch.f12918a.a(composerD, 6);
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
                                composerD.r();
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
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                            }
                            if (x1Var3 != null) {
                                composerD.v(-1720477287);
                                objO = composerD.O();
                                companion = Composer.INSTANCE;
                                if (objO == companion.a()) {
                                    objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                                    composerD.I(objO);
                                }
                                o1Var = (o1) objO;
                                u3.d dVar = (u3.d) composerD.p(g1.f());
                                long jA2 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                if ((i20 & 14) != 4 || ((i20 & 8) != 0 && composerD.R(mhVar))) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                objO2 = composerD.O();
                                if (z7 || objO2 == companion.a()) {
                                    objO2 = new Function1() { // from class: g1.dh
                                        public final Object invoke(Object obj) {
                                            return jh.i(mhVar, (m) obj);
                                        }
                                    };
                                    composerD.I(objO2);
                                }
                                Modifier modifierThen = s(companion2, o1Var, dVar, jA2, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                                boolean z10 = (((57344 & i20) ^ 24576) <= 16384 && composerD.changed(x1VarB)) || (i20 & 24576) == 16384;
                                if ((i20 & 896) == 256) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                z9 = z10 | z8;
                                objO3 = composerD.O();
                                if (z9 || objO3 == companion.a()) {
                                    objO3 = new bh(o1Var, x1VarB, x1Var3);
                                    composerD.I(objO3);
                                }
                                composerD.t();
                                modifier4 = modifierThen;
                                x1Var6 = (bh) objO3;
                            } else {
                                composerD.v(-1719831991);
                                composerD.t();
                                modifier4 = modifier2;
                                x1Var6 = x1VarB;
                            }
                            long j12 = j11;
                            float f13 = f12;
                            int i25 = i20 >> 9;
                            composer2 = composerD;
                            pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j12, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i25) | (i25 & 458752), 72);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier2;
                            x1Var5 = x1Var3;
                            f11 = fH;
                            f9 = fH2;
                            j8 = j12;
                            x1Var4 = x1VarB;
                            j9 = j10;
                            f10 = f13;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            f9 = f8;
                            modifier3 = modifier2;
                            x1Var4 = x1VarB;
                            x1Var5 = x1Var3;
                            f10 = fD;
                            j8 = j6;
                            j9 = j7;
                            f11 = f7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.eh
                                public final Object invoke(Object obj, Object obj2) {
                                    return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    if ((i7 & 256) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((306783379 & i8) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ch.f12918a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ch.f12918a.b(composerD, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ch.f12918a.c(composerD, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ch.f12918a.a(composerD, 6);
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
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ch.f12918a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ch.f12918a.b(composerD, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ch.f12918a.c(composerD, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ch.f12918a.a(composerD, 6);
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
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                        }
                        if (x1Var3 != null) {
                            composerD.v(-1720477287);
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            u3.d dVar2 = (u3.d) composerD.p(g1.f());
                            long jA3 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            if ((i20 & 14) != 4) {
                                z7 = true;
                            } else {
                                z7 = true;
                            }
                            objO2 = composerD.O();
                            if (z7) {
                                objO2 = new Function1() { // from class: g1.dh
                                    public final Object invoke(Object obj) {
                                        return jh.i(mhVar, (m) obj);
                                    }
                                };
                                composerD.I(objO2);
                            } else {
                                objO2 = new Function1() { // from class: g1.dh
                                    public final Object invoke(Object obj) {
                                        return jh.i(mhVar, (m) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            Modifier modifierThen2 = s(companion3, o1Var, dVar2, jA3, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                            if (((57344 & i20) ^ 24576) <= 16384) {
                            }
                            if ((i20 & 896) == 256) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            z9 = z10 | z8;
                            objO3 = composerD.O();
                            if (z9) {
                                objO3 = new bh(o1Var, x1VarB, x1Var3);
                                composerD.I(objO3);
                            } else {
                                objO3 = new bh(o1Var, x1VarB, x1Var3);
                                composerD.I(objO3);
                            }
                            composerD.t();
                            modifier4 = modifierThen2;
                            x1Var6 = (bh) objO3;
                        } else {
                            composerD.v(-1719831991);
                            composerD.t();
                            modifier4 = modifier2;
                            x1Var6 = x1VarB;
                        }
                        long j13 = j11;
                        float f14 = f12;
                        int i26 = i20 >> 9;
                        composer2 = composerD;
                        pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j13, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i26) | (i26 & 458752), 72);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier2;
                        x1Var5 = x1Var3;
                        f11 = fH;
                        f9 = fH2;
                        j8 = j13;
                        x1Var4 = x1VarB;
                        j9 = j10;
                        f10 = f14;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        f9 = f8;
                        modifier3 = modifier2;
                        x1Var4 = x1VarB;
                        x1Var5 = x1Var3;
                        f10 = fD;
                        j8 = j6;
                        j9 = j7;
                        f11 = f7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.eh
                            public final Object invoke(Object obj, Object obj2) {
                                return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                fD = f6;
                if ((i6 & 24576) == 0) {
                    if ((i7 & 8) == 0) {
                        x1VarB = x1Var2;
                        if (composerD.changed(x1VarB)) {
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
                        if (composerD.A(j6)) {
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
                    if (composerD.x(f7)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i8 |= i15;
                }
                i16 = i7 & 128;
                if (i16 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.x(f8)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i8 |= i17;
                    }
                    if ((i7 & 256) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((306783379 & i8) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ch.f12918a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ch.f12918a.b(composerD, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ch.f12918a.c(composerD, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ch.f12918a.a(composerD, 6);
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
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ch.f12918a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ch.f12918a.b(composerD, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ch.f12918a.c(composerD, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ch.f12918a.a(composerD, 6);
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
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                        }
                        if (x1Var3 != null) {
                            composerD.v(-1720477287);
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            u3.d dVar3 = (u3.d) composerD.p(g1.f());
                            long jA4 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                            Modifier.Companion companion4 = Modifier.INSTANCE;
                            if ((i20 & 14) != 4) {
                                z7 = true;
                            } else {
                                z7 = true;
                            }
                            objO2 = composerD.O();
                            if (z7) {
                                objO2 = new Function1() { // from class: g1.dh
                                    public final Object invoke(Object obj) {
                                        return jh.i(mhVar, (m) obj);
                                    }
                                };
                                composerD.I(objO2);
                            } else {
                                objO2 = new Function1() { // from class: g1.dh
                                    public final Object invoke(Object obj) {
                                        return jh.i(mhVar, (m) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            Modifier modifierThen3 = s(companion4, o1Var, dVar3, jA4, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                            if (((57344 & i20) ^ 24576) <= 16384) {
                            }
                            if ((i20 & 896) == 256) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            z9 = z10 | z8;
                            objO3 = composerD.O();
                            if (z9) {
                                objO3 = new bh(o1Var, x1VarB, x1Var3);
                                composerD.I(objO3);
                            } else {
                                objO3 = new bh(o1Var, x1VarB, x1Var3);
                                composerD.I(objO3);
                            }
                            composerD.t();
                            modifier4 = modifierThen3;
                            x1Var6 = (bh) objO3;
                        } else {
                            composerD.v(-1719831991);
                            composerD.t();
                            modifier4 = modifier2;
                            x1Var6 = x1VarB;
                        }
                        long j14 = j11;
                        float f15 = f12;
                        int i27 = i20 >> 9;
                        composer2 = composerD;
                        pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j14, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i27) | (i27 & 458752), 72);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier2;
                        x1Var5 = x1Var3;
                        f11 = fH;
                        f9 = fH2;
                        j8 = j14;
                        x1Var4 = x1VarB;
                        j9 = j10;
                        f10 = f15;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        f9 = f8;
                        modifier3 = modifier2;
                        x1Var4 = x1VarB;
                        x1Var5 = x1Var3;
                        f10 = fD;
                        j8 = j6;
                        j9 = j7;
                        f11 = f7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.eh
                            public final Object invoke(Object obj, Object obj2) {
                                return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i7 & 256) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.R(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((306783379 & i8) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ch.f12918a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ch.f12918a.b(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ch.f12918a.c(composerD, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ch.f12918a.a(composerD, 6);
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
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ch.f12918a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ch.f12918a.b(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ch.f12918a.c(composerD, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ch.f12918a.a(composerD, 6);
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
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                    }
                    if (x1Var3 != null) {
                        composerD.v(-1720477287);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        u3.d dVar4 = (u3.d) composerD.p(g1.f());
                        long jA5 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        if ((i20 & 14) != 4) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        objO2 = composerD.O();
                        if (z7) {
                            objO2 = new Function1() { // from class: g1.dh
                                public final Object invoke(Object obj) {
                                    return jh.i(mhVar, (m) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.dh
                                public final Object invoke(Object obj) {
                                    return jh.i(mhVar, (m) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        Modifier modifierThen4 = s(companion5, o1Var, dVar4, jA5, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                        if (((57344 & i20) ^ 24576) <= 16384) {
                        }
                        if ((i20 & 896) == 256) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = z10 | z8;
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = new bh(o1Var, x1VarB, x1Var3);
                            composerD.I(objO3);
                        } else {
                            objO3 = new bh(o1Var, x1VarB, x1Var3);
                            composerD.I(objO3);
                        }
                        composerD.t();
                        modifier4 = modifierThen4;
                        x1Var6 = (bh) objO3;
                    } else {
                        composerD.v(-1719831991);
                        composerD.t();
                        modifier4 = modifier2;
                        x1Var6 = x1VarB;
                    }
                    long j15 = j11;
                    float f16 = f12;
                    int i28 = i20 >> 9;
                    composer2 = composerD;
                    pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j15, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i28) | (i28 & 458752), 72);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    x1Var5 = x1Var3;
                    f11 = fH;
                    f9 = fH2;
                    j8 = j15;
                    x1Var4 = x1VarB;
                    j9 = j10;
                    f10 = f16;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    f9 = f8;
                    modifier3 = modifier2;
                    x1Var4 = x1VarB;
                    x1Var5 = x1Var3;
                    f10 = fD;
                    j8 = j6;
                    j9 = j7;
                    f11 = f7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.eh
                        public final Object invoke(Object obj, Object obj2) {
                            return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (composerD.x(fD)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 8) == 0) {
                        x1VarB = x1Var2;
                        if (composerD.changed(x1VarB)) {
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
                        if (composerD.A(j6)) {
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
                    if (composerD.x(f7)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i8 |= i15;
                }
                i16 = i7 & 128;
                if (i16 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.x(f8)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i8 |= i17;
                    }
                    if ((i7 & 256) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((306783379 & i8) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ch.f12918a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ch.f12918a.b(composerD, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ch.f12918a.c(composerD, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ch.f12918a.a(composerD, 6);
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
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ch.f12918a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ch.f12918a.b(composerD, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ch.f12918a.c(composerD, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ch.f12918a.a(composerD, 6);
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
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                        }
                        if (x1Var3 != null) {
                            composerD.v(-1720477287);
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            u3.d dVar5 = (u3.d) composerD.p(g1.f());
                            long jA6 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                            Modifier.Companion companion6 = Modifier.INSTANCE;
                            if ((i20 & 14) != 4) {
                                z7 = true;
                            } else {
                                z7 = true;
                            }
                            objO2 = composerD.O();
                            if (z7) {
                                objO2 = new Function1() { // from class: g1.dh
                                    public final Object invoke(Object obj) {
                                        return jh.i(mhVar, (m) obj);
                                    }
                                };
                                composerD.I(objO2);
                            } else {
                                objO2 = new Function1() { // from class: g1.dh
                                    public final Object invoke(Object obj) {
                                        return jh.i(mhVar, (m) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            Modifier modifierThen5 = s(companion6, o1Var, dVar5, jA6, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                            if (((57344 & i20) ^ 24576) <= 16384) {
                            }
                            if ((i20 & 896) == 256) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            z9 = z10 | z8;
                            objO3 = composerD.O();
                            if (z9) {
                                objO3 = new bh(o1Var, x1VarB, x1Var3);
                                composerD.I(objO3);
                            } else {
                                objO3 = new bh(o1Var, x1VarB, x1Var3);
                                composerD.I(objO3);
                            }
                            composerD.t();
                            modifier4 = modifierThen5;
                            x1Var6 = (bh) objO3;
                        } else {
                            composerD.v(-1719831991);
                            composerD.t();
                            modifier4 = modifier2;
                            x1Var6 = x1VarB;
                        }
                        long j16 = j11;
                        float f17 = f12;
                        int i29 = i20 >> 9;
                        composer2 = composerD;
                        pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j16, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i29) | (i29 & 458752), 72);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier2;
                        x1Var5 = x1Var3;
                        f11 = fH;
                        f9 = fH2;
                        j8 = j16;
                        x1Var4 = x1VarB;
                        j9 = j10;
                        f10 = f17;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        f9 = f8;
                        modifier3 = modifier2;
                        x1Var4 = x1VarB;
                        x1Var5 = x1Var3;
                        f10 = fD;
                        j8 = j6;
                        j9 = j7;
                        f11 = f7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.eh
                            public final Object invoke(Object obj, Object obj2) {
                                return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i7 & 256) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.R(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((306783379 & i8) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ch.f12918a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ch.f12918a.b(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ch.f12918a.c(composerD, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ch.f12918a.a(composerD, 6);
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
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ch.f12918a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ch.f12918a.b(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ch.f12918a.c(composerD, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ch.f12918a.a(composerD, 6);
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
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                    }
                    if (x1Var3 != null) {
                        composerD.v(-1720477287);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        u3.d dVar6 = (u3.d) composerD.p(g1.f());
                        long jA7 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                        Modifier.Companion companion7 = Modifier.INSTANCE;
                        if ((i20 & 14) != 4) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        objO2 = composerD.O();
                        if (z7) {
                            objO2 = new Function1() { // from class: g1.dh
                                public final Object invoke(Object obj) {
                                    return jh.i(mhVar, (m) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.dh
                                public final Object invoke(Object obj) {
                                    return jh.i(mhVar, (m) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        Modifier modifierThen6 = s(companion7, o1Var, dVar6, jA7, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                        if (((57344 & i20) ^ 24576) <= 16384) {
                        }
                        if ((i20 & 896) == 256) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = z10 | z8;
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = new bh(o1Var, x1VarB, x1Var3);
                            composerD.I(objO3);
                        } else {
                            objO3 = new bh(o1Var, x1VarB, x1Var3);
                            composerD.I(objO3);
                        }
                        composerD.t();
                        modifier4 = modifierThen6;
                        x1Var6 = (bh) objO3;
                    } else {
                        composerD.v(-1719831991);
                        composerD.t();
                        modifier4 = modifier2;
                        x1Var6 = x1VarB;
                    }
                    long j17 = j11;
                    float f18 = f12;
                    int i210 = i20 >> 9;
                    composer2 = composerD;
                    pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j17, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i210) | (i210 & 458752), 72);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    x1Var5 = x1Var3;
                    f11 = fH;
                    f9 = fH2;
                    j8 = j17;
                    x1Var4 = x1VarB;
                    j9 = j10;
                    f10 = f18;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    f9 = f8;
                    modifier3 = modifier2;
                    x1Var4 = x1VarB;
                    x1Var5 = x1Var3;
                    f10 = fD;
                    j8 = j6;
                    j9 = j7;
                    f11 = f7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.eh
                        public final Object invoke(Object obj, Object obj2) {
                            return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            fD = f6;
            if ((i6 & 24576) == 0) {
                if ((i7 & 8) == 0) {
                    x1VarB = x1Var2;
                    if (composerD.changed(x1VarB)) {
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
                    if (composerD.A(j6)) {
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
                if (composerD.x(f7)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i8 |= i15;
            }
            i16 = i7 & 128;
            if (i16 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.x(f8)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.R(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((306783379 & i8) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ch.f12918a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ch.f12918a.b(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ch.f12918a.c(composerD, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ch.f12918a.a(composerD, 6);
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
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ch.f12918a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ch.f12918a.b(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ch.f12918a.c(composerD, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ch.f12918a.a(composerD, 6);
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
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                    }
                    if (x1Var3 != null) {
                        composerD.v(-1720477287);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        u3.d dVar7 = (u3.d) composerD.p(g1.f());
                        long jA8 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                        Modifier.Companion companion8 = Modifier.INSTANCE;
                        if ((i20 & 14) != 4) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        objO2 = composerD.O();
                        if (z7) {
                            objO2 = new Function1() { // from class: g1.dh
                                public final Object invoke(Object obj) {
                                    return jh.i(mhVar, (m) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.dh
                                public final Object invoke(Object obj) {
                                    return jh.i(mhVar, (m) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        Modifier modifierThen7 = s(companion8, o1Var, dVar7, jA8, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                        if (((57344 & i20) ^ 24576) <= 16384) {
                        }
                        if ((i20 & 896) == 256) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = z10 | z8;
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = new bh(o1Var, x1VarB, x1Var3);
                            composerD.I(objO3);
                        } else {
                            objO3 = new bh(o1Var, x1VarB, x1Var3);
                            composerD.I(objO3);
                        }
                        composerD.t();
                        modifier4 = modifierThen7;
                        x1Var6 = (bh) objO3;
                    } else {
                        composerD.v(-1719831991);
                        composerD.t();
                        modifier4 = modifier2;
                        x1Var6 = x1VarB;
                    }
                    long j18 = j11;
                    float f19 = f12;
                    int i211 = i20 >> 9;
                    composer2 = composerD;
                    pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j18, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i211) | (i211 & 458752), 72);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    x1Var5 = x1Var3;
                    f11 = fH;
                    f9 = fH2;
                    j8 = j18;
                    x1Var4 = x1VarB;
                    j9 = j10;
                    f10 = f19;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    f9 = f8;
                    modifier3 = modifier2;
                    x1Var4 = x1VarB;
                    x1Var5 = x1Var3;
                    f10 = fD;
                    j8 = j6;
                    j9 = j7;
                    f11 = f7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.eh
                        public final Object invoke(Object obj, Object obj2) {
                            return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i7 & 256) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (composerD.R(function2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i8 |= i18;
            }
            i19 = i8;
            if ((306783379 & i8) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i19 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ch.f12918a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ch.f12918a.b(composerD, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ch.f12918a.c(composerD, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ch.f12918a.a(composerD, 6);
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
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ch.f12918a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ch.f12918a.b(composerD, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ch.f12918a.c(composerD, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ch.f12918a.a(composerD, 6);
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
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                }
                if (x1Var3 != null) {
                    composerD.v(-1720477287);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    u3.d dVar8 = (u3.d) composerD.p(g1.f());
                    long jA9 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                    Modifier.Companion companion9 = Modifier.INSTANCE;
                    if ((i20 & 14) != 4) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    objO2 = composerD.O();
                    if (z7) {
                        objO2 = new Function1() { // from class: g1.dh
                            public final Object invoke(Object obj) {
                                return jh.i(mhVar, (m) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.dh
                            public final Object invoke(Object obj) {
                                return jh.i(mhVar, (m) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierThen8 = s(companion9, o1Var, dVar8, jA9, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                    if (((57344 & i20) ^ 24576) <= 16384) {
                    }
                    if ((i20 & 896) == 256) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z10 | z8;
                    objO3 = composerD.O();
                    if (z9) {
                        objO3 = new bh(o1Var, x1VarB, x1Var3);
                        composerD.I(objO3);
                    } else {
                        objO3 = new bh(o1Var, x1VarB, x1Var3);
                        composerD.I(objO3);
                    }
                    composerD.t();
                    modifier4 = modifierThen8;
                    x1Var6 = (bh) objO3;
                } else {
                    composerD.v(-1719831991);
                    composerD.t();
                    modifier4 = modifier2;
                    x1Var6 = x1VarB;
                }
                long j19 = j11;
                float f110 = f12;
                int i212 = i20 >> 9;
                composer2 = composerD;
                pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j19, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i212) | (i212 & 458752), 72);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier2;
                x1Var5 = x1Var3;
                f11 = fH;
                f9 = fH2;
                j8 = j19;
                x1Var4 = x1VarB;
                j9 = j10;
                f10 = f110;
            } else {
                composer2 = composerD;
                composer2.r();
                f9 = f8;
                modifier3 = modifier2;
                x1Var4 = x1VarB;
                x1Var5 = x1Var3;
                f10 = fD;
                j8 = j6;
                j9 = j7;
                f11 = f7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.eh
                    public final Object invoke(Object obj, Object obj2) {
                        return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        i9 = i7 & 2;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                x1Var3 = x1Var;
                if (composerD.changed(x1Var3)) {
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
                    if (composerD.x(fD)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 8) == 0) {
                        x1VarB = x1Var2;
                        if (composerD.changed(x1VarB)) {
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
                        if (composerD.A(j6)) {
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
                    if (composerD.x(f7)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i8 |= i15;
                }
                i16 = i7 & 128;
                if (i16 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.x(f8)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i8 |= i17;
                    }
                    if ((i7 & 256) != 0) {
                        i8 |= 805306368;
                    } else if ((i6 & 805306368) == 0) {
                        if (composerD.R(function2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i8 |= i18;
                    }
                    i19 = i8;
                    if ((306783379 & i8) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerD.g(z6, i19 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ch.f12918a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ch.f12918a.b(composerD, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ch.f12918a.c(composerD, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ch.f12918a.a(composerD, 6);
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
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                x1Var3 = null;
                            }
                            if (i11 != 0) {
                                fD = ch.f12918a.d();
                            }
                            if ((i7 & 8) != 0) {
                                i19 &= -57345;
                                x1VarB = ch.f12918a.b(composerD, 6);
                            }
                            if ((i7 & 16) != 0) {
                                jC = ch.f12918a.c(composerD, 6);
                                i19 &= -458753;
                            } else {
                                jC = j6;
                            }
                            if ((i7 & 32) != 0) {
                                jA = ch.f12918a.a(composerD, 6);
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
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                        }
                        if (x1Var3 != null) {
                            composerD.v(-1720477287);
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            u3.d dVar9 = (u3.d) composerD.p(g1.f());
                            long jA10 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                            Modifier.Companion companion10 = Modifier.INSTANCE;
                            if ((i20 & 14) != 4) {
                                z7 = true;
                            } else {
                                z7 = true;
                            }
                            objO2 = composerD.O();
                            if (z7) {
                                objO2 = new Function1() { // from class: g1.dh
                                    public final Object invoke(Object obj) {
                                        return jh.i(mhVar, (m) obj);
                                    }
                                };
                                composerD.I(objO2);
                            } else {
                                objO2 = new Function1() { // from class: g1.dh
                                    public final Object invoke(Object obj) {
                                        return jh.i(mhVar, (m) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            Modifier modifierThen9 = s(companion10, o1Var, dVar9, jA10, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                            if (((57344 & i20) ^ 24576) <= 16384) {
                            }
                            if ((i20 & 896) == 256) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            z9 = z10 | z8;
                            objO3 = composerD.O();
                            if (z9) {
                                objO3 = new bh(o1Var, x1VarB, x1Var3);
                                composerD.I(objO3);
                            } else {
                                objO3 = new bh(o1Var, x1VarB, x1Var3);
                                composerD.I(objO3);
                            }
                            composerD.t();
                            modifier4 = modifierThen9;
                            x1Var6 = (bh) objO3;
                        } else {
                            composerD.v(-1719831991);
                            composerD.t();
                            modifier4 = modifier2;
                            x1Var6 = x1VarB;
                        }
                        long j110 = j11;
                        float f111 = f12;
                        int i213 = i20 >> 9;
                        composer2 = composerD;
                        pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j110, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i213) | (i213 & 458752), 72);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier2;
                        x1Var5 = x1Var3;
                        f11 = fH;
                        f9 = fH2;
                        j8 = j110;
                        x1Var4 = x1VarB;
                        j9 = j10;
                        f10 = f111;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        f9 = f8;
                        modifier3 = modifier2;
                        x1Var4 = x1VarB;
                        x1Var5 = x1Var3;
                        f10 = fD;
                        j8 = j6;
                        j9 = j7;
                        f11 = f7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.eh
                            public final Object invoke(Object obj, Object obj2) {
                                return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i7 & 256) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.R(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((306783379 & i8) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ch.f12918a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ch.f12918a.b(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ch.f12918a.c(composerD, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ch.f12918a.a(composerD, 6);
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
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ch.f12918a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ch.f12918a.b(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ch.f12918a.c(composerD, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ch.f12918a.a(composerD, 6);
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
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                    }
                    if (x1Var3 != null) {
                        composerD.v(-1720477287);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        u3.d dVar10 = (u3.d) composerD.p(g1.f());
                        long jA11 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                        Modifier.Companion companion11 = Modifier.INSTANCE;
                        if ((i20 & 14) != 4) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        objO2 = composerD.O();
                        if (z7) {
                            objO2 = new Function1() { // from class: g1.dh
                                public final Object invoke(Object obj) {
                                    return jh.i(mhVar, (m) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.dh
                                public final Object invoke(Object obj) {
                                    return jh.i(mhVar, (m) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        Modifier modifierThen10 = s(companion11, o1Var, dVar10, jA11, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                        if (((57344 & i20) ^ 24576) <= 16384) {
                        }
                        if ((i20 & 896) == 256) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = z10 | z8;
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = new bh(o1Var, x1VarB, x1Var3);
                            composerD.I(objO3);
                        } else {
                            objO3 = new bh(o1Var, x1VarB, x1Var3);
                            composerD.I(objO3);
                        }
                        composerD.t();
                        modifier4 = modifierThen10;
                        x1Var6 = (bh) objO3;
                    } else {
                        composerD.v(-1719831991);
                        composerD.t();
                        modifier4 = modifier2;
                        x1Var6 = x1VarB;
                    }
                    long j111 = j11;
                    float f112 = f12;
                    int i214 = i20 >> 9;
                    composer2 = composerD;
                    pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j111, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i214) | (i214 & 458752), 72);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    x1Var5 = x1Var3;
                    f11 = fH;
                    f9 = fH2;
                    j8 = j111;
                    x1Var4 = x1VarB;
                    j9 = j10;
                    f10 = f112;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    f9 = f8;
                    modifier3 = modifier2;
                    x1Var4 = x1VarB;
                    x1Var5 = x1Var3;
                    f10 = fD;
                    j8 = j6;
                    j9 = j7;
                    f11 = f7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.eh
                        public final Object invoke(Object obj, Object obj2) {
                            return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            fD = f6;
            if ((i6 & 24576) == 0) {
                if ((i7 & 8) == 0) {
                    x1VarB = x1Var2;
                    if (composerD.changed(x1VarB)) {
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
                    if (composerD.A(j6)) {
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
                if (composerD.x(f7)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i8 |= i15;
            }
            i16 = i7 & 128;
            if (i16 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.x(f8)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.R(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((306783379 & i8) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ch.f12918a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ch.f12918a.b(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ch.f12918a.c(composerD, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ch.f12918a.a(composerD, 6);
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
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ch.f12918a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ch.f12918a.b(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ch.f12918a.c(composerD, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ch.f12918a.a(composerD, 6);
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
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                    }
                    if (x1Var3 != null) {
                        composerD.v(-1720477287);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        u3.d dVar11 = (u3.d) composerD.p(g1.f());
                        long jA12 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                        Modifier.Companion companion12 = Modifier.INSTANCE;
                        if ((i20 & 14) != 4) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        objO2 = composerD.O();
                        if (z7) {
                            objO2 = new Function1() { // from class: g1.dh
                                public final Object invoke(Object obj) {
                                    return jh.i(mhVar, (m) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.dh
                                public final Object invoke(Object obj) {
                                    return jh.i(mhVar, (m) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        Modifier modifierThen11 = s(companion12, o1Var, dVar11, jA12, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                        if (((57344 & i20) ^ 24576) <= 16384) {
                        }
                        if ((i20 & 896) == 256) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = z10 | z8;
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = new bh(o1Var, x1VarB, x1Var3);
                            composerD.I(objO3);
                        } else {
                            objO3 = new bh(o1Var, x1VarB, x1Var3);
                            composerD.I(objO3);
                        }
                        composerD.t();
                        modifier4 = modifierThen11;
                        x1Var6 = (bh) objO3;
                    } else {
                        composerD.v(-1719831991);
                        composerD.t();
                        modifier4 = modifier2;
                        x1Var6 = x1VarB;
                    }
                    long j112 = j11;
                    float f113 = f12;
                    int i215 = i20 >> 9;
                    composer2 = composerD;
                    pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j112, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i215) | (i215 & 458752), 72);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    x1Var5 = x1Var3;
                    f11 = fH;
                    f9 = fH2;
                    j8 = j112;
                    x1Var4 = x1VarB;
                    j9 = j10;
                    f10 = f113;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    f9 = f8;
                    modifier3 = modifier2;
                    x1Var4 = x1VarB;
                    x1Var5 = x1Var3;
                    f10 = fD;
                    j8 = j6;
                    j9 = j7;
                    f11 = f7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.eh
                        public final Object invoke(Object obj, Object obj2) {
                            return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i7 & 256) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (composerD.R(function2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i8 |= i18;
            }
            i19 = i8;
            if ((306783379 & i8) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i19 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ch.f12918a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ch.f12918a.b(composerD, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ch.f12918a.c(composerD, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ch.f12918a.a(composerD, 6);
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
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ch.f12918a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ch.f12918a.b(composerD, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ch.f12918a.c(composerD, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ch.f12918a.a(composerD, 6);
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
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                }
                if (x1Var3 != null) {
                    composerD.v(-1720477287);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    u3.d dVar12 = (u3.d) composerD.p(g1.f());
                    long jA13 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                    Modifier.Companion companion13 = Modifier.INSTANCE;
                    if ((i20 & 14) != 4) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    objO2 = composerD.O();
                    if (z7) {
                        objO2 = new Function1() { // from class: g1.dh
                            public final Object invoke(Object obj) {
                                return jh.i(mhVar, (m) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.dh
                            public final Object invoke(Object obj) {
                                return jh.i(mhVar, (m) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierThen12 = s(companion13, o1Var, dVar12, jA13, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                    if (((57344 & i20) ^ 24576) <= 16384) {
                    }
                    if ((i20 & 896) == 256) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z10 | z8;
                    objO3 = composerD.O();
                    if (z9) {
                        objO3 = new bh(o1Var, x1VarB, x1Var3);
                        composerD.I(objO3);
                    } else {
                        objO3 = new bh(o1Var, x1VarB, x1Var3);
                        composerD.I(objO3);
                    }
                    composerD.t();
                    modifier4 = modifierThen12;
                    x1Var6 = (bh) objO3;
                } else {
                    composerD.v(-1719831991);
                    composerD.t();
                    modifier4 = modifier2;
                    x1Var6 = x1VarB;
                }
                long j113 = j11;
                float f114 = f12;
                int i216 = i20 >> 9;
                composer2 = composerD;
                pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j113, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i216) | (i216 & 458752), 72);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier2;
                x1Var5 = x1Var3;
                f11 = fH;
                f9 = fH2;
                j8 = j113;
                x1Var4 = x1VarB;
                j9 = j10;
                f10 = f114;
            } else {
                composer2 = composerD;
                composer2.r();
                f9 = f8;
                modifier3 = modifier2;
                x1Var4 = x1VarB;
                x1Var5 = x1Var3;
                f10 = fD;
                j8 = j6;
                j9 = j7;
                f11 = f7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.eh
                    public final Object invoke(Object obj, Object obj2) {
                        return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.x(fD)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 8) == 0) {
                    x1VarB = x1Var2;
                    if (composerD.changed(x1VarB)) {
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
                    if (composerD.A(j6)) {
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
                if (composerD.x(f7)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i8 |= i15;
            }
            i16 = i7 & 128;
            if (i16 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.x(f8)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 805306368;
                } else if ((i6 & 805306368) == 0) {
                    if (composerD.R(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i8 |= i18;
                }
                i19 = i8;
                if ((306783379 & i8) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerD.g(z6, i19 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ch.f12918a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ch.f12918a.b(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ch.f12918a.c(composerD, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ch.f12918a.a(composerD, 6);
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
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            x1Var3 = null;
                        }
                        if (i11 != 0) {
                            fD = ch.f12918a.d();
                        }
                        if ((i7 & 8) != 0) {
                            i19 &= -57345;
                            x1VarB = ch.f12918a.b(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            jC = ch.f12918a.c(composerD, 6);
                            i19 &= -458753;
                        } else {
                            jC = j6;
                        }
                        if ((i7 & 32) != 0) {
                            jA = ch.f12918a.a(composerD, 6);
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
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                    }
                    if (x1Var3 != null) {
                        composerD.v(-1720477287);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        u3.d dVar13 = (u3.d) composerD.p(g1.f());
                        long jA14 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                        Modifier.Companion companion14 = Modifier.INSTANCE;
                        if ((i20 & 14) != 4) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        objO2 = composerD.O();
                        if (z7) {
                            objO2 = new Function1() { // from class: g1.dh
                                public final Object invoke(Object obj) {
                                    return jh.i(mhVar, (m) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.dh
                                public final Object invoke(Object obj) {
                                    return jh.i(mhVar, (m) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        Modifier modifierThen13 = s(companion14, o1Var, dVar13, jA14, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                        if (((57344 & i20) ^ 24576) <= 16384) {
                        }
                        if ((i20 & 896) == 256) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = z10 | z8;
                        objO3 = composerD.O();
                        if (z9) {
                            objO3 = new bh(o1Var, x1VarB, x1Var3);
                            composerD.I(objO3);
                        } else {
                            objO3 = new bh(o1Var, x1VarB, x1Var3);
                            composerD.I(objO3);
                        }
                        composerD.t();
                        modifier4 = modifierThen13;
                        x1Var6 = (bh) objO3;
                    } else {
                        composerD.v(-1719831991);
                        composerD.t();
                        modifier4 = modifier2;
                        x1Var6 = x1VarB;
                    }
                    long j114 = j11;
                    float f115 = f12;
                    int i217 = i20 >> 9;
                    composer2 = composerD;
                    pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j114, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i217) | (i217 & 458752), 72);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier2;
                    x1Var5 = x1Var3;
                    f11 = fH;
                    f9 = fH2;
                    j8 = j114;
                    x1Var4 = x1VarB;
                    j9 = j10;
                    f10 = f115;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    f9 = f8;
                    modifier3 = modifier2;
                    x1Var4 = x1VarB;
                    x1Var5 = x1Var3;
                    f10 = fD;
                    j8 = j6;
                    j9 = j7;
                    f11 = f7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.eh
                        public final Object invoke(Object obj, Object obj2) {
                            return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i7 & 256) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (composerD.R(function2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i8 |= i18;
            }
            i19 = i8;
            if ((306783379 & i8) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i19 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ch.f12918a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ch.f12918a.b(composerD, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ch.f12918a.c(composerD, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ch.f12918a.a(composerD, 6);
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
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ch.f12918a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ch.f12918a.b(composerD, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ch.f12918a.c(composerD, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ch.f12918a.a(composerD, 6);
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
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                }
                if (x1Var3 != null) {
                    composerD.v(-1720477287);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    u3.d dVar14 = (u3.d) composerD.p(g1.f());
                    long jA15 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                    Modifier.Companion companion15 = Modifier.INSTANCE;
                    if ((i20 & 14) != 4) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    objO2 = composerD.O();
                    if (z7) {
                        objO2 = new Function1() { // from class: g1.dh
                            public final Object invoke(Object obj) {
                                return jh.i(mhVar, (m) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.dh
                            public final Object invoke(Object obj) {
                                return jh.i(mhVar, (m) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierThen14 = s(companion15, o1Var, dVar14, jA15, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                    if (((57344 & i20) ^ 24576) <= 16384) {
                    }
                    if ((i20 & 896) == 256) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z10 | z8;
                    objO3 = composerD.O();
                    if (z9) {
                        objO3 = new bh(o1Var, x1VarB, x1Var3);
                        composerD.I(objO3);
                    } else {
                        objO3 = new bh(o1Var, x1VarB, x1Var3);
                        composerD.I(objO3);
                    }
                    composerD.t();
                    modifier4 = modifierThen14;
                    x1Var6 = (bh) objO3;
                } else {
                    composerD.v(-1719831991);
                    composerD.t();
                    modifier4 = modifier2;
                    x1Var6 = x1VarB;
                }
                long j115 = j11;
                float f116 = f12;
                int i218 = i20 >> 9;
                composer2 = composerD;
                pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j115, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i218) | (i218 & 458752), 72);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier2;
                x1Var5 = x1Var3;
                f11 = fH;
                f9 = fH2;
                j8 = j115;
                x1Var4 = x1VarB;
                j9 = j10;
                f10 = f116;
            } else {
                composer2 = composerD;
                composer2.r();
                f9 = f8;
                modifier3 = modifier2;
                x1Var4 = x1VarB;
                x1Var5 = x1Var3;
                f10 = fD;
                j8 = j6;
                j9 = j7;
                f11 = f7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.eh
                    public final Object invoke(Object obj, Object obj2) {
                        return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        fD = f6;
        if ((i6 & 24576) == 0) {
            if ((i7 & 8) == 0) {
                x1VarB = x1Var2;
                if (composerD.changed(x1VarB)) {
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
                if (composerD.A(j6)) {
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
            if (composerD.x(f7)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i8 |= i15;
        }
        i16 = i7 & 128;
        if (i16 != 0) {
            if ((i6 & 100663296) == 0) {
                if (composerD.x(f8)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i8 |= i17;
            }
            if ((i7 & 256) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (composerD.R(function2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i8 |= i18;
            }
            i19 = i8;
            if ((306783379 & i8) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i19 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ch.f12918a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ch.f12918a.b(composerD, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ch.f12918a.c(composerD, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ch.f12918a.a(composerD, 6);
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
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        x1Var3 = null;
                    }
                    if (i11 != 0) {
                        fD = ch.f12918a.d();
                    }
                    if ((i7 & 8) != 0) {
                        i19 &= -57345;
                        x1VarB = ch.f12918a.b(composerD, 6);
                    }
                    if ((i7 & 16) != 0) {
                        jC = ch.f12918a.c(composerD, 6);
                        i19 &= -458753;
                    } else {
                        jC = j6;
                    }
                    if ((i7 & 32) != 0) {
                        jA = ch.f12918a.a(composerD, 6);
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
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                }
                if (x1Var3 != null) {
                    composerD.v(-1720477287);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    u3.d dVar15 = (u3.d) composerD.p(g1.f());
                    long jA16 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                    Modifier.Companion companion16 = Modifier.INSTANCE;
                    if ((i20 & 14) != 4) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    objO2 = composerD.O();
                    if (z7) {
                        objO2 = new Function1() { // from class: g1.dh
                            public final Object invoke(Object obj) {
                                return jh.i(mhVar, (m) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.dh
                            public final Object invoke(Object obj) {
                                return jh.i(mhVar, (m) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierThen15 = s(companion16, o1Var, dVar15, jA16, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                    if (((57344 & i20) ^ 24576) <= 16384) {
                    }
                    if ((i20 & 896) == 256) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z10 | z8;
                    objO3 = composerD.O();
                    if (z9) {
                        objO3 = new bh(o1Var, x1VarB, x1Var3);
                        composerD.I(objO3);
                    } else {
                        objO3 = new bh(o1Var, x1VarB, x1Var3);
                        composerD.I(objO3);
                    }
                    composerD.t();
                    modifier4 = modifierThen15;
                    x1Var6 = (bh) objO3;
                } else {
                    composerD.v(-1719831991);
                    composerD.t();
                    modifier4 = modifier2;
                    x1Var6 = x1VarB;
                }
                long j116 = j11;
                float f117 = f12;
                int i219 = i20 >> 9;
                composer2 = composerD;
                pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j116, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i219) | (i219 & 458752), 72);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier2;
                x1Var5 = x1Var3;
                f11 = fH;
                f9 = fH2;
                j8 = j116;
                x1Var4 = x1VarB;
                j9 = j10;
                f10 = f117;
            } else {
                composer2 = composerD;
                composer2.r();
                f9 = f8;
                modifier3 = modifier2;
                x1Var4 = x1VarB;
                x1Var5 = x1Var3;
                f10 = fD;
                j8 = j6;
                j9 = j7;
                f11 = f7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.eh
                    public final Object invoke(Object obj, Object obj2) {
                        return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 100663296;
        if ((i7 & 256) != 0) {
            i8 |= 805306368;
        } else if ((i6 & 805306368) == 0) {
            if (composerD.R(function2)) {
                i18 = 536870912;
            } else {
                i18 = 268435456;
            }
            i8 |= i18;
        }
        i19 = i8;
        if ((306783379 & i8) != 306783378) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i19 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    x1Var3 = null;
                }
                if (i11 != 0) {
                    fD = ch.f12918a.d();
                }
                if ((i7 & 8) != 0) {
                    i19 &= -57345;
                    x1VarB = ch.f12918a.b(composerD, 6);
                }
                if ((i7 & 16) != 0) {
                    jC = ch.f12918a.c(composerD, 6);
                    i19 &= -458753;
                } else {
                    jC = j6;
                }
                if ((i7 & 32) != 0) {
                    jA = ch.f12918a.a(composerD, 6);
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
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    x1Var3 = null;
                }
                if (i11 != 0) {
                    fD = ch.f12918a.d();
                }
                if ((i7 & 8) != 0) {
                    i19 &= -57345;
                    x1VarB = ch.f12918a.b(composerD, 6);
                }
                if ((i7 & 16) != 0) {
                    jC = ch.f12918a.c(composerD, 6);
                    i19 &= -458753;
                } else {
                    jC = j6;
                }
                if ((i7 & 32) != 0) {
                    jA = ch.f12918a.a(composerD, 6);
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
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
            }
            if (x1Var3 != null) {
                composerD.v(-1720477287);
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = k0.d(e1.a(e1.c(null, 1, null)), null, 2, null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                u3.d dVar16 = (u3.d) composerD.p(g1.f());
                long jA17 = ((androidx.compose.ui.platform.n3) composerD.p(g1.t())).a();
                Modifier.Companion companion17 = Modifier.INSTANCE;
                if ((i20 & 14) != 4) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                objO2 = composerD.O();
                if (z7) {
                    objO2 = new Function1() { // from class: g1.dh
                        public final Object invoke(Object obj) {
                            return jh.i(mhVar, (m) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: g1.dh
                        public final Object invoke(Object obj) {
                            return jh.i(mhVar, (m) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierThen16 = s(companion17, o1Var, dVar16, jA17, (Function1) objO2, mhVar.getPositionProvider()).then(modifier2);
                if (((57344 & i20) ^ 24576) <= 16384) {
                }
                if ((i20 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z10 | z8;
                objO3 = composerD.O();
                if (z9) {
                    objO3 = new bh(o1Var, x1VarB, x1Var3);
                    composerD.I(objO3);
                } else {
                    objO3 = new bh(o1Var, x1VarB, x1Var3);
                    composerD.I(objO3);
                }
                composerD.t();
                modifier4 = modifierThen16;
                x1Var6 = (bh) objO3;
            } else {
                composerD.v(-1719831991);
                composerD.t();
                modifier4 = modifier2;
                x1Var6 = x1VarB;
            }
            long j117 = j11;
            float f118 = f12;
            int i2110 = i20 >> 9;
            composer2 = composerD;
            pd.c(modifier4, x1Var6, j10, 0L, fH, fH2, null, s1.v.e(-1573998995, true, new a(f12, j117, function2), composerD, 54), composer2, ((i20 >> 12) & 896) | 12582912 | (57344 & i2110) | (i2110 & 458752), 72);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier2;
            x1Var5 = x1Var3;
            f11 = fH;
            f9 = fH2;
            j8 = j117;
            x1Var4 = x1VarB;
            j9 = j10;
            f10 = f118;
        } else {
            composer2 = composerD;
            composer2.r();
            f9 = f8;
            modifier3 = modifier2;
            x1Var4 = x1VarB;
            x1Var5 = x1Var3;
            f10 = fD;
            j8 = j6;
            j9 = j7;
            f11 = f7;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.eh
                public final Object invoke(Object obj, Object obj2) {
                    return jh.h(mhVar, modifier3, x1Var5, f10, x1Var4, j8, j9, f11, f9, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(mh mhVar, Modifier modifier, x1 x1Var, float f6, x1 x1Var2, long j6, long j7, float f7, float f8, Function2 function2, int i6, int i7, Composer composer, int i8) {
        g(mhVar, modifier, x1Var, f6, x1Var2, j6, j7, f7, f8, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r i(mh mhVar, m mVar) {
        return mhVar.b(mVar);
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
    /* JADX WARN: Code duplicated, block: B:125:0x0166  */
    /* JADX WARN: Code duplicated, block: B:126:0x0172  */
    /* JADX WARN: Code duplicated, block: B:129:0x0180  */
    /* JADX WARN: Code duplicated, block: B:132:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f5  */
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
    public static final void j(final q qVar, final Function3<? super mh, ? super Composer, ? super Integer, Unit> function3, final oh ohVar, Modifier modifier, Function0<Unit> function0, boolean z6, boolean z7, boolean z8, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        Function0<Unit> function1;
        int i10;
        int i11;
        boolean z9;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z10;
        final boolean z11;
        final Modifier modifier3;
        final Function0<Unit> function4;
        final boolean z12;
        final boolean z13;
        d3 d3VarF;
        boolean z14;
        boolean z15;
        boolean z16;
        Object objO;
        Composer.Companion companion;
        final o1 o1Var;
        Object objO2;
        Composer composerD = composer.D(-293753984);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(qVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.R(function3) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= (i6 & 512) == 0 ? composerD.changed(ohVar) : composerD.R(ohVar) ? 256 : 128;
        }
        int i18 = i7 & 8;
        if (i18 == 0) {
            if ((i6 & 3072) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 2048 : 1024;
            }
            i9 = i7 & 16;
            if (i9 != 0) {
                if ((i6 & 24576) == 0) {
                    function1 = function0;
                    if (composerD.R(function1)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 32;
                if (i11 != 0) {
                    if ((196608 & i6) == 0) {
                        z9 = z6;
                        if (composerD.w(z9)) {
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
                        if (composerD.w(z7)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (composerD.w(z8)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i8 |= i16;
                        }
                        if ((i7 & 256) != 0) {
                            i8 |= 100663296;
                        } else if ((i6 & 100663296) == 0) {
                            if (composerD.R(function2)) {
                                i17 = 67108864;
                            } else {
                                i17 = 33554432;
                            }
                            i8 |= i17;
                        }
                        if ((38347923 & i8) != 38347922) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (composerD.g(z10, i8 & 1)) {
                            if (i18 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                function1 = null;
                            }
                            if (i11 != 0) {
                                z14 = false;
                            } else {
                                z14 = z9;
                            }
                            Modifier modifier4 = modifier2;
                            if (i13 != 0) {
                                z15 = true;
                            } else {
                                z15 = z7;
                            }
                            if (i15 != 0) {
                                z16 = false;
                            } else {
                                z16 = z8;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                            }
                            z.h2 h2VarZ = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = k0.d(null, null, 2, null);
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new nh(new Function0() { // from class: g1.fh
                                    public final Object invoke() {
                                        return jh.k(o1Var);
                                    }
                                }, qVar);
                                composerD.I(objO2);
                            }
                            Function0<Unit> function5 = function1;
                            o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ, function3, (nh) objO2), composerD, 54), ohVar, modifier4, function5, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            z13 = z16;
                            z11 = z15;
                            z12 = z14;
                            function4 = function5;
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            z11 = z7;
                            modifier3 = modifier2;
                            function4 = function1;
                            z12 = z9;
                            z13 = z8;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.gh
                                public final Object invoke(Object obj, Object obj2) {
                                    return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 12582912;
                    if ((i7 & 256) != 0) {
                        i8 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.R(function2)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i8 |= i17;
                    }
                    if ((38347923 & i8) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i8 & 1)) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function1 = null;
                        }
                        if (i11 != 0) {
                            z14 = false;
                        } else {
                            z14 = z9;
                        }
                        Modifier modifier5 = modifier2;
                        if (i13 != 0) {
                            z15 = true;
                        } else {
                            z15 = z7;
                        }
                        if (i15 != 0) {
                            z16 = false;
                        } else {
                            z16 = z8;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                        }
                        z.h2 h2VarZ2 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = k0.d(null, null, 2, null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new nh(new Function0() { // from class: g1.fh
                                public final Object invoke() {
                                    return jh.k(o1Var);
                                }
                            }, qVar);
                            composerD.I(objO2);
                        }
                        Function0<Unit> function6 = function1;
                        o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ2, function3, (nh) objO2), composerD, 54), ohVar, modifier5, function6, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z13 = z16;
                        z11 = z15;
                        z12 = z14;
                        function4 = function6;
                        modifier3 = modifier5;
                    } else {
                        composerD.r();
                        z11 = z7;
                        modifier3 = modifier2;
                        function4 = function1;
                        z12 = z9;
                        z13 = z8;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.gh
                            public final Object invoke(Object obj, Object obj2) {
                                return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                z9 = z6;
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.w(z7)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.w(z8)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 256) != 0) {
                        i8 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.R(function2)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i8 |= i17;
                    }
                    if ((38347923 & i8) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i8 & 1)) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function1 = null;
                        }
                        if (i11 != 0) {
                            z14 = false;
                        } else {
                            z14 = z9;
                        }
                        Modifier modifier6 = modifier2;
                        if (i13 != 0) {
                            z15 = true;
                        } else {
                            z15 = z7;
                        }
                        if (i15 != 0) {
                            z16 = false;
                        } else {
                            z16 = z8;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                        }
                        z.h2 h2VarZ3 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = k0.d(null, null, 2, null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new nh(new Function0() { // from class: g1.fh
                                public final Object invoke() {
                                    return jh.k(o1Var);
                                }
                            }, qVar);
                            composerD.I(objO2);
                        }
                        Function0<Unit> function7 = function1;
                        o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ3, function3, (nh) objO2), composerD, 54), ohVar, modifier6, function7, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z13 = z16;
                        z11 = z15;
                        z12 = z14;
                        function4 = function7;
                        modifier3 = modifier6;
                    } else {
                        composerD.r();
                        z11 = z7;
                        modifier3 = modifier2;
                        function4 = function1;
                        z12 = z9;
                        z13 = z8;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.gh
                            public final Object invoke(Object obj, Object obj2) {
                                return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((38347923 & i8) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i8 & 1)) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    }
                    if (i11 != 0) {
                        z14 = false;
                    } else {
                        z14 = z9;
                    }
                    Modifier modifier7 = modifier2;
                    if (i13 != 0) {
                        z15 = true;
                    } else {
                        z15 = z7;
                    }
                    if (i15 != 0) {
                        z16 = false;
                    } else {
                        z16 = z8;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                    }
                    z.h2 h2VarZ4 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(null, null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new nh(new Function0() { // from class: g1.fh
                            public final Object invoke() {
                                return jh.k(o1Var);
                            }
                        }, qVar);
                        composerD.I(objO2);
                    }
                    Function0<Unit> function8 = function1;
                    o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ4, function3, (nh) objO2), composerD, 54), ohVar, modifier7, function8, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z13 = z16;
                    z11 = z15;
                    z12 = z14;
                    function4 = function8;
                    modifier3 = modifier7;
                } else {
                    composerD.r();
                    z11 = z7;
                    modifier3 = modifier2;
                    function4 = function1;
                    z12 = z9;
                    z13 = z8;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.gh
                        public final Object invoke(Object obj, Object obj2) {
                            return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function1 = function0;
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    z9 = z6;
                    if (composerD.w(z9)) {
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
                    if (composerD.w(z7)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.w(z8)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 256) != 0) {
                        i8 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.R(function2)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i8 |= i17;
                    }
                    if ((38347923 & i8) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i8 & 1)) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function1 = null;
                        }
                        if (i11 != 0) {
                            z14 = false;
                        } else {
                            z14 = z9;
                        }
                        Modifier modifier8 = modifier2;
                        if (i13 != 0) {
                            z15 = true;
                        } else {
                            z15 = z7;
                        }
                        if (i15 != 0) {
                            z16 = false;
                        } else {
                            z16 = z8;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                        }
                        z.h2 h2VarZ5 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = k0.d(null, null, 2, null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new nh(new Function0() { // from class: g1.fh
                                public final Object invoke() {
                                    return jh.k(o1Var);
                                }
                            }, qVar);
                            composerD.I(objO2);
                        }
                        Function0<Unit> function9 = function1;
                        o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ5, function3, (nh) objO2), composerD, 54), ohVar, modifier8, function9, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z13 = z16;
                        z11 = z15;
                        z12 = z14;
                        function4 = function9;
                        modifier3 = modifier8;
                    } else {
                        composerD.r();
                        z11 = z7;
                        modifier3 = modifier2;
                        function4 = function1;
                        z12 = z9;
                        z13 = z8;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.gh
                            public final Object invoke(Object obj, Object obj2) {
                                return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((38347923 & i8) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i8 & 1)) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    }
                    if (i11 != 0) {
                        z14 = false;
                    } else {
                        z14 = z9;
                    }
                    Modifier modifier9 = modifier2;
                    if (i13 != 0) {
                        z15 = true;
                    } else {
                        z15 = z7;
                    }
                    if (i15 != 0) {
                        z16 = false;
                    } else {
                        z16 = z8;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                    }
                    z.h2 h2VarZ6 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(null, null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new nh(new Function0() { // from class: g1.fh
                            public final Object invoke() {
                                return jh.k(o1Var);
                            }
                        }, qVar);
                        composerD.I(objO2);
                    }
                    Function0<Unit> function10 = function1;
                    o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ6, function3, (nh) objO2), composerD, 54), ohVar, modifier9, function10, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z13 = z16;
                    z11 = z15;
                    z12 = z14;
                    function4 = function10;
                    modifier3 = modifier9;
                } else {
                    composerD.r();
                    z11 = z7;
                    modifier3 = modifier2;
                    function4 = function1;
                    z12 = z9;
                    z13 = z8;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.gh
                        public final Object invoke(Object obj, Object obj2) {
                            return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            z9 = z6;
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.w(z7)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.w(z8)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((38347923 & i8) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i8 & 1)) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    }
                    if (i11 != 0) {
                        z14 = false;
                    } else {
                        z14 = z9;
                    }
                    Modifier modifier10 = modifier2;
                    if (i13 != 0) {
                        z15 = true;
                    } else {
                        z15 = z7;
                    }
                    if (i15 != 0) {
                        z16 = false;
                    } else {
                        z16 = z8;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                    }
                    z.h2 h2VarZ7 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(null, null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new nh(new Function0() { // from class: g1.fh
                            public final Object invoke() {
                                return jh.k(o1Var);
                            }
                        }, qVar);
                        composerD.I(objO2);
                    }
                    Function0<Unit> function11 = function1;
                    o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ7, function3, (nh) objO2), composerD, 54), ohVar, modifier10, function11, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z13 = z16;
                    z11 = z15;
                    z12 = z14;
                    function4 = function11;
                    modifier3 = modifier10;
                } else {
                    composerD.r();
                    z11 = z7;
                    modifier3 = modifier2;
                    function4 = function1;
                    z12 = z9;
                    z13 = z8;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.gh
                        public final Object invoke(Object obj, Object obj2) {
                            return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.R(function2)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i8 |= i17;
            }
            if ((38347923 & i8) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i8 & 1)) {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    function1 = null;
                }
                if (i11 != 0) {
                    z14 = false;
                } else {
                    z14 = z9;
                }
                Modifier modifier11 = modifier2;
                if (i13 != 0) {
                    z15 = true;
                } else {
                    z15 = z7;
                }
                if (i15 != 0) {
                    z16 = false;
                } else {
                    z16 = z8;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                }
                z.h2 h2VarZ8 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = k0.d(null, null, 2, null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = new nh(new Function0() { // from class: g1.fh
                        public final Object invoke() {
                            return jh.k(o1Var);
                        }
                    }, qVar);
                    composerD.I(objO2);
                }
                Function0<Unit> function12 = function1;
                o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ8, function3, (nh) objO2), composerD, 54), ohVar, modifier11, function12, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z13 = z16;
                z11 = z15;
                z12 = z14;
                function4 = function12;
                modifier3 = modifier11;
            } else {
                composerD.r();
                z11 = z7;
                modifier3 = modifier2;
                function4 = function1;
                z12 = z9;
                z13 = z8;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.gh
                    public final Object invoke(Object obj, Object obj2) {
                        return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        modifier2 = modifier;
        i9 = i7 & 16;
        if (i9 != 0) {
            if ((i6 & 24576) == 0) {
                function1 = function0;
                if (composerD.R(function1)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i8 |= i10;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    z9 = z6;
                    if (composerD.w(z9)) {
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
                    if (composerD.w(z7)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerD.w(z8)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    if ((i7 & 256) != 0) {
                        i8 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.R(function2)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i8 |= i17;
                    }
                    if ((38347923 & i8) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (composerD.g(z10, i8 & 1)) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            function1 = null;
                        }
                        if (i11 != 0) {
                            z14 = false;
                        } else {
                            z14 = z9;
                        }
                        Modifier modifier12 = modifier2;
                        if (i13 != 0) {
                            z15 = true;
                        } else {
                            z15 = z7;
                        }
                        if (i15 != 0) {
                            z16 = false;
                        } else {
                            z16 = z8;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                        }
                        z.h2 h2VarZ9 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = k0.d(null, null, 2, null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new nh(new Function0() { // from class: g1.fh
                                public final Object invoke() {
                                    return jh.k(o1Var);
                                }
                            }, qVar);
                            composerD.I(objO2);
                        }
                        Function0<Unit> function13 = function1;
                        o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ9, function3, (nh) objO2), composerD, 54), ohVar, modifier12, function13, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z13 = z16;
                        z11 = z15;
                        z12 = z14;
                        function4 = function13;
                        modifier3 = modifier12;
                    } else {
                        composerD.r();
                        z11 = z7;
                        modifier3 = modifier2;
                        function4 = function1;
                        z12 = z9;
                        z13 = z8;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.gh
                            public final Object invoke(Object obj, Object obj2) {
                                return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((38347923 & i8) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i8 & 1)) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    }
                    if (i11 != 0) {
                        z14 = false;
                    } else {
                        z14 = z9;
                    }
                    Modifier modifier13 = modifier2;
                    if (i13 != 0) {
                        z15 = true;
                    } else {
                        z15 = z7;
                    }
                    if (i15 != 0) {
                        z16 = false;
                    } else {
                        z16 = z8;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                    }
                    z.h2 h2VarZ10 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(null, null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new nh(new Function0() { // from class: g1.fh
                            public final Object invoke() {
                                return jh.k(o1Var);
                            }
                        }, qVar);
                        composerD.I(objO2);
                    }
                    Function0<Unit> function14 = function1;
                    o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ10, function3, (nh) objO2), composerD, 54), ohVar, modifier13, function14, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z13 = z16;
                    z11 = z15;
                    z12 = z14;
                    function4 = function14;
                    modifier3 = modifier13;
                } else {
                    composerD.r();
                    z11 = z7;
                    modifier3 = modifier2;
                    function4 = function1;
                    z12 = z9;
                    z13 = z8;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.gh
                        public final Object invoke(Object obj, Object obj2) {
                            return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            z9 = z6;
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.w(z7)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.w(z8)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((38347923 & i8) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i8 & 1)) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    }
                    if (i11 != 0) {
                        z14 = false;
                    } else {
                        z14 = z9;
                    }
                    Modifier modifier14 = modifier2;
                    if (i13 != 0) {
                        z15 = true;
                    } else {
                        z15 = z7;
                    }
                    if (i15 != 0) {
                        z16 = false;
                    } else {
                        z16 = z8;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                    }
                    z.h2 h2VarZ11 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(null, null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new nh(new Function0() { // from class: g1.fh
                            public final Object invoke() {
                                return jh.k(o1Var);
                            }
                        }, qVar);
                        composerD.I(objO2);
                    }
                    Function0<Unit> function15 = function1;
                    o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ11, function3, (nh) objO2), composerD, 54), ohVar, modifier14, function15, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z13 = z16;
                    z11 = z15;
                    z12 = z14;
                    function4 = function15;
                    modifier3 = modifier14;
                } else {
                    composerD.r();
                    z11 = z7;
                    modifier3 = modifier2;
                    function4 = function1;
                    z12 = z9;
                    z13 = z8;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.gh
                        public final Object invoke(Object obj, Object obj2) {
                            return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.R(function2)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i8 |= i17;
            }
            if ((38347923 & i8) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i8 & 1)) {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    function1 = null;
                }
                if (i11 != 0) {
                    z14 = false;
                } else {
                    z14 = z9;
                }
                Modifier modifier15 = modifier2;
                if (i13 != 0) {
                    z15 = true;
                } else {
                    z15 = z7;
                }
                if (i15 != 0) {
                    z16 = false;
                } else {
                    z16 = z8;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                }
                z.h2 h2VarZ12 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = k0.d(null, null, 2, null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = new nh(new Function0() { // from class: g1.fh
                        public final Object invoke() {
                            return jh.k(o1Var);
                        }
                    }, qVar);
                    composerD.I(objO2);
                }
                Function0<Unit> function16 = function1;
                o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ12, function3, (nh) objO2), composerD, 54), ohVar, modifier15, function16, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z13 = z16;
                z11 = z15;
                z12 = z14;
                function4 = function16;
                modifier3 = modifier15;
            } else {
                composerD.r();
                z11 = z7;
                modifier3 = modifier2;
                function4 = function1;
                z12 = z9;
                z13 = z8;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.gh
                    public final Object invoke(Object obj, Object obj2) {
                        return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        function1 = function0;
        i11 = i7 & 32;
        if (i11 != 0) {
            if ((196608 & i6) == 0) {
                z9 = z6;
                if (composerD.w(z9)) {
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
                if (composerD.w(z7)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerD.w(z8)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((38347923 & i8) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (composerD.g(z10, i8 & 1)) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        function1 = null;
                    }
                    if (i11 != 0) {
                        z14 = false;
                    } else {
                        z14 = z9;
                    }
                    Modifier modifier16 = modifier2;
                    if (i13 != 0) {
                        z15 = true;
                    } else {
                        z15 = z7;
                    }
                    if (i15 != 0) {
                        z16 = false;
                    } else {
                        z16 = z8;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                    }
                    z.h2 h2VarZ13 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(null, null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new nh(new Function0() { // from class: g1.fh
                            public final Object invoke() {
                                return jh.k(o1Var);
                            }
                        }, qVar);
                        composerD.I(objO2);
                    }
                    Function0<Unit> function17 = function1;
                    o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ13, function3, (nh) objO2), composerD, 54), ohVar, modifier16, function17, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z13 = z16;
                    z11 = z15;
                    z12 = z14;
                    function4 = function17;
                    modifier3 = modifier16;
                } else {
                    composerD.r();
                    z11 = z7;
                    modifier3 = modifier2;
                    function4 = function1;
                    z12 = z9;
                    z13 = z8;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.gh
                        public final Object invoke(Object obj, Object obj2) {
                            return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.R(function2)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i8 |= i17;
            }
            if ((38347923 & i8) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i8 & 1)) {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    function1 = null;
                }
                if (i11 != 0) {
                    z14 = false;
                } else {
                    z14 = z9;
                }
                Modifier modifier17 = modifier2;
                if (i13 != 0) {
                    z15 = true;
                } else {
                    z15 = z7;
                }
                if (i15 != 0) {
                    z16 = false;
                } else {
                    z16 = z8;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                }
                z.h2 h2VarZ14 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = k0.d(null, null, 2, null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = new nh(new Function0() { // from class: g1.fh
                        public final Object invoke() {
                            return jh.k(o1Var);
                        }
                    }, qVar);
                    composerD.I(objO2);
                }
                Function0<Unit> function18 = function1;
                o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ14, function3, (nh) objO2), composerD, 54), ohVar, modifier17, function18, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z13 = z16;
                z11 = z15;
                z12 = z14;
                function4 = function18;
                modifier3 = modifier17;
            } else {
                composerD.r();
                z11 = z7;
                modifier3 = modifier2;
                function4 = function1;
                z12 = z9;
                z13 = z8;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.gh
                    public final Object invoke(Object obj, Object obj2) {
                        return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        z9 = z6;
        i13 = i7 & 64;
        if (i13 != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (composerD.w(z7)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i8 |= i14;
        }
        i15 = i7 & 128;
        if (i15 != 0) {
            if ((i6 & 12582912) == 0) {
                if (composerD.w(z8)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i8 |= i16;
            }
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.R(function2)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i8 |= i17;
            }
            if ((38347923 & i8) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (composerD.g(z10, i8 & 1)) {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    function1 = null;
                }
                if (i11 != 0) {
                    z14 = false;
                } else {
                    z14 = z9;
                }
                Modifier modifier18 = modifier2;
                if (i13 != 0) {
                    z15 = true;
                } else {
                    z15 = z7;
                }
                if (i15 != 0) {
                    z16 = false;
                } else {
                    z16 = z8;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                }
                z.h2 h2VarZ15 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = k0.d(null, null, 2, null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = new nh(new Function0() { // from class: g1.fh
                        public final Object invoke() {
                            return jh.k(o1Var);
                        }
                    }, qVar);
                    composerD.I(objO2);
                }
                Function0<Unit> function19 = function1;
                o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ15, function3, (nh) objO2), composerD, 54), ohVar, modifier18, function19, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z13 = z16;
                z11 = z15;
                z12 = z14;
                function4 = function19;
                modifier3 = modifier18;
            } else {
                composerD.r();
                z11 = z7;
                modifier3 = modifier2;
                function4 = function1;
                z12 = z9;
                z13 = z8;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.gh
                    public final Object invoke(Object obj, Object obj2) {
                        return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 12582912;
        if ((i7 & 256) != 0) {
            i8 |= 100663296;
        } else if ((i6 & 100663296) == 0) {
            if (composerD.R(function2)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i8 |= i17;
        }
        if ((38347923 & i8) != 38347922) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (composerD.g(z10, i8 & 1)) {
            if (i18 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i9 != 0) {
                function1 = null;
            }
            if (i11 != 0) {
                z14 = false;
            } else {
                z14 = z9;
            }
            Modifier modifier19 = modifier2;
            if (i13 != 0) {
                z15 = true;
            } else {
                z15 = z7;
            }
            if (i15 != 0) {
                z16 = false;
            } else {
                z16 = z8;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-293753984, i8, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
            }
            z.h2 h2VarZ16 = s2.z(ohVar.a(), "tooltip transition", composerD, a1.f24045d | 48, 0);
            objO = composerD.O();
            companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = k0.d(null, null, 2, null);
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            objO2 = composerD.O();
            if (objO2 == companion.a()) {
                objO2 = new nh(new Function0() { // from class: g1.fh
                    public final Object invoke() {
                        return jh.k(o1Var);
                    }
                }, qVar);
                composerD.I(objO2);
            }
            Function0<Unit> function110 = function1;
            o0.i(qVar, s1.v.e(-527401546, true, new b(h2VarZ16, function3, (nh) objO2), composerD, 54), ohVar, modifier19, function110, z14, z15, z16, s1.v.e(-23901870, true, new c(o1Var, function2), composerD, 54), composerD, (i8 & 14) | 100663344 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (29360128 & i8), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z13 = z16;
            z11 = z15;
            z12 = z14;
            function4 = function110;
            modifier3 = modifier19;
        } else {
            composerD.r();
            z11 = z7;
            modifier3 = modifier2;
            function4 = function1;
            z12 = z9;
            z13 = z8;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.gh
                public final Object invoke(Object obj, Object obj2) {
                    return jh.l(qVar, function3, ohVar, modifier3, function4, z12, z11, z13, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r k(o1 o1Var) {
        return (r) o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(q qVar, Function3 function3, oh ohVar, Modifier modifier, Function0 function0, boolean z6, boolean z7, boolean z8, Function2 function2, int i6, int i7, Composer composer, int i8) {
        j(qVar, function3, ohVar, modifier, function0, z6, z7, z8, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final Modifier m(Modifier modifier, z.h2<Boolean> h2Var) {
        return androidx.compose.ui.c.b(modifier, w1.b() ? new d(h2Var) : w1.a(), new e(h2Var));
    }

    public static final float n(float f6, int i6, e2.g gVar) {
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

    public static final r2 o() {
        return f13722f;
    }

    public static final float p() {
        return f13717a;
    }

    public static final float q() {
        return f13718b;
    }

    public static final float r() {
        return f13719c;
    }

    private static final Modifier s(Modifier modifier, final o1<e1> o1Var, final u3.d dVar, final long j6, final Function1<? super m, ? extends r> function1, final q qVar) {
        return j.a(modifier, new Function3() { // from class: g1.hh
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return jh.t(j6, function1, dVar, qVar, o1Var, (m) obj, (u2.c0) obj2, (b) obj3);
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
    public static final e0 t(long j6, Function1 function1, u3.d dVar, q qVar, o1 o1Var, m mVar, u2.c0 c0Var, u3.b bVar) {
        char c7;
        float f6;
        long jE;
        final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(bVar.getValue());
        int width = vVarN0.getWidth();
        int height = vVarN0.getHeight();
        int i6 = (int) (j6 >> 32);
        int i7 = (int) (j6 & 4294967295L);
        float f7 = width;
        float f8 = height;
        r rVar = (r) function1.invoke(mVar);
        if (rVar != null) {
            int iO1 = dVar.o1(f13717a);
            e2.g gVarC = s.c(rVar);
            float top = gVarC.getTop();
            float bottom = gVarC.getBottom();
            float right = gVarC.getRight();
            float left = gVarC.getLeft();
            boolean z6 = qVar instanceof lh;
            if (z6) {
                f6 = 0.0f;
                int type = ((lh) qVar).getType();
                ah.Companion companion = ah.INSTANCE;
                c7 = ' ';
                if (ah.h(type, companion.d()) || ah.h(type, companion.e()) || ah.h(type, companion.f()) || ah.h(type, companion.c())) {
                    f8 /= 2;
                } else if (!ah.h(type, companion.a()) ? !(!ah.h(type, companion.b()) ? (top - f8) - iO1 >= 0.0f : bottom + f8 + iO1 > i7) : (top - f8) - iO1 < 0.0f) {
                    f8 = f6;
                }
            } else {
                c7 = ' ';
                f6 = 0.0f;
                if ((top - f8) - iO1 < 0.0f) {
                    f8 = f6;
                }
            }
            if (z6) {
                int type2 = ((lh) qVar).getType();
                ah.Companion companion2 = ah.INSTANCE;
                if (ah.h(type2, companion2.d())) {
                    jE = e2.e.e((((long) Float.floatToRawIntBits((left - ((float) iO1)) - f7 < f6 ? f6 : f7)) << c7) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L));
                } else if (ah.h(type2, companion2.e())) {
                    jE = e2.e.e((((long) Float.floatToRawIntBits((right + ((float) iO1)) + f7 > ((float) i6) ? f7 : f6)) << c7) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L));
                } else if (ah.h(type2, companion2.f())) {
                    float f9 = mVar.getLayoutDirection() == t.Ltr ? f6 : f6;
                    jE = e2.e.e((((long) Float.floatToRawIntBits(f9)) << c7) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L));
                } else if (ah.h(type2, companion2.c())) {
                    jE = e2.e.e((((long) Float.floatToRawIntBits((mVar.getLayoutDirection() != t.Ltr ? (left - ((float) iO1)) - f7 >= f6 : (right + ((float) iO1)) + f7 > ((float) i6)) ? f7 : f6)) << c7) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L));
                } else {
                    jE = e2.e.e((((long) Float.floatToRawIntBits(n(f7, i6, gVarC))) << c7) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L));
                }
            } else {
                jE = e2.e.e((((long) Float.floatToRawIntBits(n(f7, i6, gVarC))) << c7) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L));
            }
            float[] fArrC = e1.c(null, 1, null);
            e1.q(fArrC, Float.intBitsToFloat((int) (jE >> c7)), Float.intBitsToFloat((int) (jE & 4294967295L)), 0.0f, 4, null);
            if (z6) {
                int type3 = ((lh) qVar).getType();
                ah.Companion companion3 = ah.INSTANCE;
                if (ah.h(type3, companion3.d())) {
                    if ((left - iO1) - f7 < f6) {
                        e1.l(fArrC, 90.0f);
                    } else {
                        e1.l(fArrC, -90.0f);
                    }
                } else if (ah.h(type3, companion3.e())) {
                    if (right + iO1 + f7 > i6) {
                        e1.l(fArrC, -90.0f);
                    } else {
                        e1.l(fArrC, 90.0f);
                    }
                } else if (ah.h(type3, companion3.f())) {
                    if (mVar.getLayoutDirection() == t.Ltr) {
                        if ((left - iO1) - f7 < f6) {
                            e1.l(fArrC, 90.0f);
                        } else {
                            e1.l(fArrC, -90.0f);
                        }
                    } else if (right + iO1 + f7 > i6) {
                        e1.l(fArrC, -90.0f);
                    } else {
                        e1.l(fArrC, 90.0f);
                    }
                } else if (ah.h(type3, companion3.c())) {
                    if (mVar.getLayoutDirection() == t.Ltr) {
                        if (right + iO1 + f7 > i6) {
                            e1.l(fArrC, -90.0f);
                        } else {
                            e1.l(fArrC, 90.0f);
                        }
                    } else if ((left - iO1) - f7 < f6) {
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
            o1Var.setValue(e1.a(fArrC));
        }
        return m.q1(mVar, width, height, null, new Function1() { // from class: g1.ih
            public final Object invoke(Object obj) {
                return jh.u(vVarN0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.J(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public static final oh v(boolean z6, boolean z7, t1 t1Var, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        if ((i7 & 2) != 0) {
            z7 = false;
        }
        if ((i7 & 4) != 0) {
            t1Var = f0.f16149a.a();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1413230530, i6, -1, "androidx.compose.material3.rememberTooltipState (Tooltip.kt:962)");
        }
        boolean z8 = ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.w(z7)) || (i6 & 48) == 32) | ((((i6 & 896) ^ 384) > 256 && composer.changed(t1Var)) || (i6 & 384) == 256);
        Object objO = composer.O();
        if (z8 || objO == Composer.INSTANCE.a()) {
            objO = new ph(z6, z7, t1Var);
            composer.I(objO);
        }
        ph phVar = (ph) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return phVar;
    }
}

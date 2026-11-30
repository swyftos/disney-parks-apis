package p004i1;

import androidx.compose.foundation.layout.b4;
import androidx.compose.foundation.layout.f2;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.u3;
import androidx.compose.foundation.layout.x3;
import androidx.compose.ui.e;
import androidx.compose.ui.focus.k;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import androidx.core.app.NotificationCompat;
import b1.SelectionColors;
import b1.q2;
import f0.f;
import f0.l;
import g2.i;
import j1.a2;
import j1.b2;
import j1.c2;
import j1.p2;
import j3.TextStyle;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z0;
import m1.b0;
import m1.k0;
import m1.l0;
import o3.e1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.g0;
import p002g3.u;
import p008n1.b3;
import p008n1.h;
import p008n1.i0;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import p009p0.KeyboardOptions;
import p009p0.l2;
import p009p0.m2;
import p009p0.s;
import p010z.t;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJõ\u0001\u0010$\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u00042\b\b\u0002\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\u0004H\u0007¢\u0006\u0004\b$\u0010%J»\u0001\u00109\u001a\u00020)2\u0006\u0010'\u001a\u00020&2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020)0(2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020)0(2\u0006\u0010-\u001a\u00020,2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020)0(2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020,2\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020)\u0018\u0001022\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020)\u0018\u0001022\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020)\u0018\u0001022\b\b\u0002\u00106\u001a\u00020\u00072\n\b\u0002\u00108\u001a\u0004\u0018\u000107H\u0007¢\u0006\u0004\b9\u0010:R\u0017\u0010@\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010C\u001a\u00020;8\u0006¢\u0006\f\n\u0004\bA\u0010=\u001a\u0004\bB\u0010?R \u0010G\u001a\u00020;8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u0010=\u0012\u0004\bF\u0010\u0003\u001a\u0004\bE\u0010?R\u0017\u0010I\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b9\u0010=\u001a\u0004\bH\u0010?R\u0011\u0010M\u001a\u00020J8G¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0011\u0010O\u001a\u00020J8G¢\u0006\u0006\u001a\u0004\bN\u0010LR\u0011\u0010S\u001a\u00020P8G¢\u0006\u0006\u001a\u0004\bQ\u0010R¨\u0006U²\u0006\f\u0010T\u001a\u00020,8\nX\u008a\u0084\u0002"}, d2 = {"Li1/qb;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "containerColor", "dividerColor", "Li1/nf;", "inputFieldColors", "Li1/lb;", "j", "(JJLi1/nf;Ln1/m;II)Li1/lb;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "cursorColor", "Lb1/o2;", "selectionColors", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "q", "(JJJJLb1/o2;JJJJJJJJJJJJJJJJJJLn1/m;IIII)Li1/nf;", "", "query", "Lkotlin/Function1;", "", "onQueryChange", "onSearch", "", "expanded", "onExpandedChange", "Landroidx/compose/ui/e;", "modifier", "enabled", "Lkotlin/Function0;", "placeholder", "leadingIcon", "trailingIcon", "colors", "Lf0/m;", "interactionSource", "e", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Li1/nf;Lf0/m;Ln1/m;III)V", "Lx3/h;", "b", "F", "o", "()F", "TonalElevation", "c", "n", "ShadowElevation", "d", "getElevation-D9Ej5fM", "getElevation-D9Ej5fM$annotations", "Elevation", "l", "InputFieldHeight", "Landroidx/compose/ui/graphics/x1;", "m", "(Ln1/m;I)Landroidx/compose/ui/graphics/x1;", "inputFieldShape", "k", "fullScreenShape", "Landroidx/compose/foundation/layout/u3;", "p", "(Ln1/m;I)Landroidx/compose/foundation/layout/u3;", "windowInsets", "focused", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2758:1\n1282#2,6:2759\n1282#2,6:2765\n1282#2,6:2773\n1282#2,3:2792\n1285#2,3:2796\n1282#2,6:2799\n1282#2,6:2805\n1282#2,6:2811\n1282#2,6:2817\n1282#2,6:2823\n1282#2,6:2829\n1282#2,6:2835\n1282#2,6:2842\n1282#2,6:2848\n1282#2,6:2859\n1282#2,6:2865\n1282#2,6:2871\n1282#2,6:2877\n1282#2,6:2883\n1282#2,6:2889\n1282#2,6:2901\n1282#2,6:2907\n1282#2,6:2914\n1282#2,6:2920\n75#3:2771\n75#3:2772\n75#3:2779\n75#3:2780\n75#3:2841\n75#3:2854\n75#3:2895\n75#3:2898\n75#3:2913\n75#3:2926\n75#3:2927\n81#4:2781\n84#4:2782\n81#4:2855\n84#4:2856\n81#4:2896\n84#4:2897\n646#5:2783\n635#5:2784\n646#5:2857\n635#5:2858\n646#5:2899\n635#5:2900\n607#6:2785\n604#6,6:2786\n605#7:2795\n85#8:2928\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults\n*L\n1089#1:2759,6\n1106#1:2765,6\n1313#1:2773,6\n1337#1:2792,3\n1337#1:2796,3\n1343#1:2799,6\n1361#1:2805,6\n1366#1:2811,6\n1378#1:2817,6\n1422#1:2823,6\n1429#1:2829,6\n1447#1:2835,6\n1523#1:2842,6\n1526#1:2848,6\n1548#1:2859,6\n1549#1:2865,6\n1561#1:2871,6\n1603#1:2877,6\n1658#1:2883,6\n1661#1:2889,6\n1683#1:2901,6\n1684#1:2907,6\n1695#1:2914,6\n1738#1:2920,6\n1186#1:2771\n1299#1:2772\n1325#1:2779\n1326#1:2780\n1509#1:2841\n1527#1:2854\n1662#1:2895\n1668#1:2898\n1692#1:2913\n1775#1:2926\n1836#1:2927\n1328#1:2781\n1329#1:2782\n1529#1:2855\n1530#1:2856\n1664#1:2896\n1665#1:2897\n1332#1:2783\n1332#1:2784\n1533#1:2857\n1533#1:2858\n1668#1:2899\n1668#1:2900\n1337#1:2785\n1337#1:2786,6\n1337#1:2795\n1324#1:2928\n*E\n"})
public final class qb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final qb f14095a = new qb();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float TonalElevation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ShadowElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float Elevation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float InputFieldHeight;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f14100f = 0;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<Function2<? super m, ? super Integer, ? extends Unit>, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f14101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f14102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f0.m f14103c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f14104d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f14105e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f14106f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ nf f14107g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f14108h;

        /* JADX INFO: renamed from: i1.qb$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$23$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n70#2:2759\n67#2,9:2760\n77#2:2799\n79#3,6:2769\n86#3,3:2784\n89#3,2:2793\n93#3:2798\n347#4,9:2775\n356#4,3:2795\n4206#5,6:2787\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$23$1$1\n*L\n1709#1:2759\n1709#1:2760,9\n1709#1:2799\n1709#1:2769,6\n1709#1:2784,3\n1709#1:2793,2\n1709#1:2798\n1709#1:2775,9\n1709#1:2795,3\n1709#1:2787,6\n*E\n"})
        static final class C0182a implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f14109a;

            /* JADX WARN: Multi-variable type inference failed */
            C0182a(Function2<? super m, ? super Integer, Unit> function2) {
                this.f14109a = function2;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(1718822048, i6, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.kt:1708)");
                }
                e eVarF = f2.f(e.INSTANCE, C0312yb.f15215h, 0.0f, 2, null);
                Function2<m, Integer, Unit> function2 = this.f14109a;
                d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
                int iA = h.a(mVar, 0);
                i0 i0VarF = mVar.f();
                e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
                g.Companion companion = g.INSTANCE;
                Function0<g> function0A = companion.a();
                if (mVar.B() == null) {
                    h.d();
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
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
                function2.invoke(mVar, 0);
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
        @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$23$2$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n55#2:2759\n70#3:2760\n67#3,9:2761\n77#3:2800\n79#4,6:2770\n86#4,3:2785\n89#4,2:2794\n93#4:2799\n347#5,9:2776\n356#5,3:2796\n4206#6,6:2788\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$23$2$1\n*L\n1713#1:2759\n1713#1:2760\n1713#1:2761,9\n1713#1:2800\n1713#1:2770,6\n1713#1:2785,3\n1713#1:2794,2\n1713#1:2799\n1713#1:2776,9\n1713#1:2796,3\n1713#1:2788,6\n*E\n"})
        static final class b implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f14110a;

            /* JADX WARN: Multi-variable type inference failed */
            b(Function2<? super m, ? super Integer, Unit> function2) {
                this.f14110a = function2;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-305306680, i6, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.kt:1712)");
                }
                e eVarF = f2.f(e.INSTANCE, x3.h.h(-C0312yb.f15215h), 0.0f, 2, null);
                Function2<m, Integer, Unit> function2 = this.f14110a;
                d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
                int iA = h.a(mVar, 0);
                i0 i0VarF = mVar.f();
                e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
                g.Companion companion = g.INSTANCE;
                Function0<g> function0A = companion.a();
                if (mVar.B() == null) {
                    h.d();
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
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
                function2.invoke(mVar, 0);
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
        static final class c implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ nf f14111a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f14112b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f14113c;

            c(nf nfVar, boolean z5, boolean z6) {
                this.f14111a = nfVar;
                this.f14112b = z5;
                this.f14113c = z6;
            }

            public final void a(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-1197464330, i6, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous> (SearchBar.kt:1718)");
                }
                q.b(p2.N(e.INSTANCE, new C0312yb.f(new PropertyReference0Impl(t.b(this.f14111a.b(this.f14112b, false, this.f14113c), s9.b(b0.FastEffects, mVar, 6), null, null, mVar, 0, 12)) { // from class: i1.qb.a.c.a
                    public Object get() {
                        return ((v4) ((CallableReference) this).receiver).getValue();
                    }
                }), qb.f14095a.m(mVar, 6)), mVar, 0);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(String str, boolean z5, f0.m mVar, Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3, Function2<? super m, ? super Integer, Unit> function4, nf nfVar, boolean z6) {
            this.f14101a = str;
            this.f14102b = z5;
            this.f14103c = mVar;
            this.f14104d = function2;
            this.f14105e = function3;
            this.f14106f = function4;
            this.f14107g = nfVar;
            this.f14108h = z6;
        }

        public final void a(Function2<? super m, ? super Integer, Unit> function2, m mVar, int i6) {
            int i7;
            v1.b bVar;
            if ((i6 & 6) == 0) {
                i7 = i6 | (mVar.P(function2) ? 4 : 2);
            } else {
                i7 = i6;
            }
            if (!mVar.e((i7 & 19) != 18, i7 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-813926844, i7, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.kt:1698)");
            }
            qf qfVar = qf.f14129a;
            String str = this.f14101a;
            int i8 = i7;
            boolean z5 = this.f14102b;
            e1 e1VarC = e1.INSTANCE.c();
            f0.m mVar2 = this.f14103c;
            Function2<m, Integer, Unit> function3 = this.f14104d;
            Function2<m, Integer, Unit> function4 = this.f14105e;
            v1.b bVarE = null;
            if (function4 == null) {
                mVar.s(1691265870);
                mVar.q();
                bVar = null;
            } else {
                mVar.s(1691265871);
                v1.b bVarE2 = v.e(1718822048, true, new C0182a(function4), mVar, 54);
                mVar.q();
                bVar = bVarE2;
            }
            Function2<m, Integer, Unit> function5 = this.f14106f;
            if (function5 == null) {
                mVar.s(1691490155);
            } else {
                mVar.s(1691490156);
                bVarE = v.e(-305306680, true, new b(function5), mVar, 54);
            }
            mVar.q();
            qfVar.e(str, function2, z5, true, e1VarC, mVar2, false, null, function3, bVar, bVarE, null, null, null, qb.f14095a.m(mVar, 6), this.f14107g, qf.l(qfVar, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), v.e(-1197464330, true, new c(this.f14107g, this.f14102b, this.f14108h), mVar, 54), mVar, ((i8 << 3) & 112) | 27648, 113246208, 14528);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Function2) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarDefaults$InputField$24$1", f = "SearchBar.kt", i = {}, l = {1742}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14114o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f14115p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ i f14116q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z5, i iVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f14115p = z5;
            this.f14116q = iVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f14115p, this.f14116q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14114o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.f14115p) {
                    this.f14114o = 1;
                    if (z0.b(100L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            i.k(this.f14116q, false, 1, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        m1.t tVar = m1.t.f18104a;
        float fA = tVar.a();
        TonalElevation = fA;
        ShadowElevation = tVar.a();
        Elevation = fA;
        InputFieldHeight = k0.f17829a.b();
    }

    private qb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function1 function1, g2.q qVar) {
        if (qVar.isFocused()) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, boolean z5, String str2, g0 g0Var) {
        p002g3.d0.f0(g0Var, str);
        if (z5) {
            p002g3.d0.v0(g0Var, str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function1 function1, String str, l2 l2Var) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(qb qbVar, String str, Function1 function1, Function1 function2, boolean z5, Function1 function3, e eVar, boolean z6, Function2 function4, Function2 function5, Function2 function6, nf nfVar, f0.m mVar, int i6, int i7, int i8, m mVar2, int i9) {
        qbVar.e(str, function1, function2, z5, function3, eVar, z6, function4, function5, function6, nfVar, mVar, mVar2, b3.a(i6 | 1), b3.a(i7), i8);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0127  */
    /* JADX WARN: Code duplicated, block: B:104:0x012a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0132  */
    /* JADX WARN: Code duplicated, block: B:110:0x0136  */
    /* JADX WARN: Code duplicated, block: B:113:0x0141 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x0148  */
    /* JADX WARN: Code duplicated, block: B:119:0x0150  */
    /* JADX WARN: Code duplicated, block: B:121:0x0157  */
    /* JADX WARN: Code duplicated, block: B:123:0x015f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0165  */
    /* JADX WARN: Code duplicated, block: B:126:0x0168  */
    /* JADX WARN: Code duplicated, block: B:130:0x0171  */
    /* JADX WARN: Code duplicated, block: B:132:0x0176  */
    /* JADX WARN: Code duplicated, block: B:134:0x017a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0182  */
    /* JADX WARN: Code duplicated, block: B:140:0x0190  */
    /* JADX WARN: Code duplicated, block: B:144:0x0199  */
    /* JADX WARN: Code duplicated, block: B:147:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:149:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:156:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:160:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:161:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:163:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:165:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:166:0x01de  */
    /* JADX WARN: Code duplicated, block: B:168:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:169:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:172:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:173:0x0233  */
    /* JADX WARN: Code duplicated, block: B:175:0x0238  */
    /* JADX WARN: Code duplicated, block: B:176:0x0241  */
    /* JADX WARN: Code duplicated, block: B:179:0x0252  */
    /* JADX WARN: Code duplicated, block: B:180:0x025d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0261  */
    /* JADX WARN: Code duplicated, block: B:184:0x0273  */
    /* JADX WARN: Code duplicated, block: B:187:0x0281  */
    /* JADX WARN: Code duplicated, block: B:190:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:194:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:197:0x0327  */
    /* JADX WARN: Code duplicated, block: B:198:0x0329  */
    /* JADX WARN: Code duplicated, block: B:201:0x0330  */
    /* JADX WARN: Code duplicated, block: B:203:0x0336  */
    /* JADX WARN: Code duplicated, block: B:206:0x0350  */
    /* JADX WARN: Code duplicated, block: B:207:0x0352  */
    /* JADX WARN: Code duplicated, block: B:210:0x035f  */
    /* JADX WARN: Code duplicated, block: B:212:0x0365  */
    /* JADX WARN: Code duplicated, block: B:215:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:216:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:219:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:220:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:223:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:225:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:228:0x047f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:230:0x0484  */
    /* JADX WARN: Code duplicated, block: B:233:0x049b  */
    /* JADX WARN: Code duplicated, block: B:235:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:238:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:240:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:243:0x04df  */
    /* JADX WARN: Code duplicated, block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108  */
    /* JADX WARN: Code duplicated, block: B:97:0x0112  */
    /* JADX WARN: Code duplicated, block: B:99:0x0119  */
    public final void e(@NotNull final String str, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function1<? super String, Unit> function2, final boolean z5, @NotNull final Function1<? super Boolean, Unit> function3, @Nullable e eVar, boolean z6, @Nullable Function2<? super m, ? super Integer, Unit> function4, @Nullable Function2<? super m, ? super Integer, Unit> function5, @Nullable Function2<? super m, ? super Integer, Unit> function6, @Nullable nf nfVar, @Nullable f0.m mVar, @Nullable m mVar2, final int i6, final int i7, final int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Function2<? super m, ? super Integer, Unit> function7;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z7;
        m mVar3;
        final e eVar2;
        final Function2<? super m, ? super Integer, Unit> function8;
        final Function2<? super m, ? super Integer, Unit> function9;
        final nf nfVar2;
        final f0.m mVar4;
        final Function2<? super m, ? super Integer, Unit> function10;
        final boolean z8;
        w3 w3VarC;
        e eVar3;
        boolean z9;
        Function2<? super m, ? super Integer, Unit> function11;
        Function2<? super m, ? super Integer, Unit> function12;
        m mVar5;
        nf nfVarQ;
        f0.m mVar6;
        int i28;
        nf nfVar3;
        boolean z10;
        Function2<? super m, ? super Integer, Unit> function13;
        f0.m mVar7;
        boolean zBooleanValue;
        Object objN;
        m.Companion companion;
        i iVar;
        final String strB;
        final String strB2;
        long jH;
        boolean z11;
        Object objN2;
        boolean z12;
        boolean zChanged;
        Object objN3;
        boolean z13;
        int i29;
        boolean z14;
        boolean z15;
        Object objN4;
        boolean z16;
        boolean zT;
        Object objN5;
        Object objN6;
        m mVarA = mVar2.A(748018311);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (mVarA.changed(str) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 2) == 0) {
            if ((i6 & 48) == 0) {
                i9 |= mVarA.P(function1) ? 32 : 16;
            }
            if ((i8 & 4) != 0) {
                i9 |= 384;
            } else if ((i6 & 384) == 0) {
                if (mVarA.P(function2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i9 |= i10;
            }
            if ((i8 & 8) != 0) {
                i9 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (mVarA.t(z5)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i9 |= i11;
            }
            if ((i8 & 16) != 0) {
                i9 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (mVarA.P(function3)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i9 |= i12;
            }
            i13 = i8 & 32;
            if (i13 != 0) {
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.changed(eVar)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i9 |= i14;
            }
            i15 = i8 & 64;
            if (i15 != 0) {
                i9 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.t(z6)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i9 |= i16;
            }
            i17 = i8 & 128;
            if (i17 != 0) {
                i9 |= 12582912;
                function7 = function4;
            } else {
                function7 = function4;
                if ((i6 & 12582912) == 0) {
                    if (mVarA.P(function7)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i9 |= i18;
                }
            }
            i19 = i8 & 256;
            if (i19 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.P(function5)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i9 |= i20;
                }
                i21 = i8 & 512;
                if (i21 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function6)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i9 |= i22;
                    }
                    if ((i7 & 6) == 0) {
                        i23 = i7 | (((i8 & 1024) == 0 || !mVarA.changed(nfVar)) ? 2 : 4);
                    } else {
                        i23 = i7;
                    }
                    i24 = i8 & 2048;
                    if (i24 != 0) {
                        i23 |= 48;
                        i25 = i24;
                    } else {
                        i25 = i24;
                        if ((i7 & 48) == 0) {
                            if (mVarA.changed(mVar)) {
                                i26 = 32;
                            } else {
                                i26 = 16;
                            }
                            i23 |= i26;
                        }
                    }
                    i27 = i23;
                    if ((i8 & NotificationCompat.FLAG_BUBBLE) != 0) {
                        if ((i7 & 384) == 0) {
                            i27 |= mVarA.changed(this) ? 256 : 128;
                        }
                        if ((i9 & 306783379) == 306783378 || (i27 & 147) != 146) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0 || mVarA.p()) {
                                if (i13 != 0) {
                                    eVar3 = e.INSTANCE;
                                } else {
                                    eVar3 = eVar;
                                }
                                if (i15 != 0) {
                                    z9 = true;
                                } else {
                                    z9 = z6;
                                }
                                if (i17 != 0) {
                                    function7 = null;
                                }
                                if (i19 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function5;
                                }
                                if (i21 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function6;
                                }
                                if ((i8 & 1024) != 0) {
                                    nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                                    mVar5 = mVarA;
                                    i27 &= -15;
                                } else {
                                    mVar5 = mVarA;
                                    nfVarQ = nfVar;
                                }
                                if (i25 != 0) {
                                    i28 = i27;
                                    nfVar3 = nfVarQ;
                                    z10 = z9;
                                    function13 = function12;
                                    mVar6 = null;
                                } else {
                                    mVar6 = mVar;
                                    i28 = i27;
                                    nfVar3 = nfVarQ;
                                    z10 = z9;
                                    function13 = function12;
                                }
                            } else {
                                mVarA.n();
                                if ((i8 & 1024) != 0) {
                                    i27 &= -15;
                                }
                                eVar3 = eVar;
                                function11 = function5;
                                function13 = function6;
                                mVar6 = mVar;
                                i28 = i27;
                                mVar5 = mVarA;
                                z10 = z6;
                                nfVar3 = nfVar;
                            }
                            mVar5.H();
                            if (w.P()) {
                                w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                            }
                            if (mVar6 == null) {
                                mVar5.s(1923851092);
                                objN6 = mVar5.N();
                                if (objN6 == m.INSTANCE.a()) {
                                    objN6 = l.a();
                                    mVar5.G(objN6);
                                }
                                mVar7 = (f0.m) objN6;
                                mVar5.q();
                            } else {
                                mVar5.s(1586079715);
                                mVar5.q();
                                mVar7 = mVar6;
                            }
                            zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                            objN = mVar5.N();
                            companion = m.INSTANCE;
                            f0.m mVar8 = mVar7;
                            if (objN == companion.a()) {
                                objN = new k();
                                mVar5.G(objN);
                            }
                            k kVar = (k) objN;
                            iVar = (i) mVar5.l(g1.g());
                            a2.Companion companion2 = a2.INSTANCE;
                            Function2<? super m, ? super Integer, Unit> function14 = function13;
                            strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                            Function2<? super m, ? super Integer, Unit> function15 = function11;
                            strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                            jH = ((TextStyle) mVar5.l(jg.q())).h();
                            if (jH == 16) {
                                jH = nfVar3.p(z10, false, zBooleanValue);
                            }
                            long j6 = jH;
                            e eVar4 = eVar3;
                            e eVarA = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar);
                            boolean z17 = z10;
                            if ((57344 & i9) == 16384) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objN2 = mVar5.N();
                            if (z11 || objN2 == companion.a()) {
                                objN2 = new Function1() { // from class: i1.mb
                                    public final Object invoke(Object obj) {
                                        return qb.f(function3, (g2.q) obj);
                                    }
                                };
                                mVar5.G(objN2);
                            }
                            e eVarA2 = androidx.compose.ui.focus.b.a(eVarA, (Function1) objN2);
                            boolean zChanged2 = mVar5.changed(strB);
                            if ((i9 & 7168) == 2048) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            zChanged = z12 | zChanged2 | mVar5.changed(strB2);
                            objN3 = mVar5.N();
                            if (zChanged || objN3 == companion.a()) {
                                objN3 = new Function1() { // from class: i1.nb
                                    public final Object invoke(Object obj) {
                                        return qb.g(strB, z5, strB2, (g0) obj);
                                    }
                                };
                                mVar5.G(objN3);
                            }
                            e eVarF = u.f(eVarA2, false, (Function1) objN3, 1, null);
                            TextStyle textStyleK = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j6, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                            SolidColor solidColor = new SolidColor(nfVar3.f(false), null);
                            KeyboardOptions keyboardOptions = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                            if ((i9 & 896) == 256) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            i29 = i9 & 14;
                            if (i29 == 4) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            z15 = z13 | z14;
                            objN4 = mVar5.N();
                            if (z15 || objN4 == companion.a()) {
                                objN4 = new Function1() { // from class: i1.ob
                                    public final Object invoke(Object obj) {
                                        return qb.h(function2, str, (l2) obj);
                                    }
                                };
                                mVar5.G(objN4);
                            }
                            m2 m2Var = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                            int i30 = i9;
                            nf nfVar4 = nfVar3;
                            Function2<? super m, ? super Integer, Unit> function16 = function7;
                            v1.b bVarE = v.e(-813926844, true, new a(str, z17, mVar8, function16, function15, function14, nfVar4, zBooleanValue), mVar5, 54);
                            int i31 = i29 | 102236160 | (i30 & 112);
                            int i32 = i30 >> 9;
                            m mVar9 = mVar5;
                            s.h(str, function1, eVarF, z17, false, textStyleK, keyboardOptions, m2Var, true, 0, 0, null, null, mVar8, solidColor, bVarE, mVar9, i31 | (i32 & 7168), 196608, 7696);
                            mVar3 = mVar9;
                            if (z5 && zBooleanValue) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            Boolean boolValueOf = Boolean.valueOf(z5);
                            zT = mVar3.t(z16) | mVar3.P(iVar);
                            objN5 = mVar3.N();
                            if (zT || objN5 == companion.a()) {
                                objN5 = new b(z16, iVar, null);
                                mVar3.G(objN5);
                            }
                            p008n1.Function0.g(boolValueOf, (Function2) objN5, mVar3, i32 & 14);
                            if (w.P()) {
                                w.X();
                            }
                            z8 = z17;
                            mVar4 = mVar6;
                            eVar2 = eVar4;
                            nfVar2 = nfVar4;
                            function10 = function16;
                            function8 = function15;
                            function9 = function14;
                        } else {
                            mVar3 = mVarA;
                            mVar3.n();
                            eVar2 = eVar;
                            function8 = function5;
                            function9 = function6;
                            nfVar2 = nfVar;
                            mVar4 = mVar;
                            function10 = function7;
                            z8 = z6;
                        }
                        w3VarC = mVar3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.pb
                                public final Object invoke(Object obj, Object obj2) {
                                    return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i27 |= 384;
                    if ((i9 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                eVar3 = e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i15 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i17 != 0) {
                                function7 = null;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i8 & 1024) != 0) {
                                nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                                mVar5 = mVarA;
                                i27 &= -15;
                            } else {
                                mVar5 = mVarA;
                                nfVarQ = nfVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                                mVar6 = null;
                            } else {
                                mVar6 = mVar;
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                            }
                        } else {
                            if (i13 != 0) {
                                eVar3 = e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i15 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i17 != 0) {
                                function7 = null;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i8 & 1024) != 0) {
                                nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                                mVar5 = mVarA;
                                i27 &= -15;
                            } else {
                                mVar5 = mVarA;
                                nfVarQ = nfVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                                mVar6 = null;
                            } else {
                                mVar6 = mVar;
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                            }
                        }
                        mVar5.H();
                        if (w.P()) {
                            w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                        }
                        if (mVar6 == null) {
                            mVar5.s(1923851092);
                            objN6 = mVar5.N();
                            if (objN6 == m.INSTANCE.a()) {
                                objN6 = l.a();
                                mVar5.G(objN6);
                            }
                            mVar7 = (f0.m) objN6;
                            mVar5.q();
                        } else {
                            mVar5.s(1586079715);
                            mVar5.q();
                            mVar7 = mVar6;
                        }
                        zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                        objN = mVar5.N();
                        companion = m.INSTANCE;
                        f0.m mVar10 = mVar7;
                        if (objN == companion.a()) {
                            objN = new k();
                            mVar5.G(objN);
                        }
                        k kVar2 = (k) objN;
                        iVar = (i) mVar5.l(g1.g());
                        a2.Companion companion3 = a2.INSTANCE;
                        Function2<? super m, ? super Integer, Unit> function17 = function13;
                        strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                        Function2<? super m, ? super Integer, Unit> function18 = function11;
                        strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                        jH = ((TextStyle) mVar5.l(jg.q())).h();
                        if (jH == 16) {
                            jH = nfVar3.p(z10, false, zBooleanValue);
                        }
                        long j7 = jH;
                        e eVar5 = eVar3;
                        e eVarA3 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar2);
                        boolean z18 = z10;
                        if ((57344 & i9) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objN2 = mVar5.N();
                        if (z11) {
                            objN2 = new Function1() { // from class: i1.mb
                                public final Object invoke(Object obj) {
                                    return qb.f(function3, (g2.q) obj);
                                }
                            };
                            mVar5.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.mb
                                public final Object invoke(Object obj) {
                                    return qb.f(function3, (g2.q) obj);
                                }
                            };
                            mVar5.G(objN2);
                        }
                        e eVarA4 = androidx.compose.ui.focus.b.a(eVarA3, (Function1) objN2);
                        boolean zChanged3 = mVar5.changed(strB);
                        if ((i9 & 7168) == 2048) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        zChanged = z12 | zChanged3 | mVar5.changed(strB2);
                        objN3 = mVar5.N();
                        if (zChanged) {
                            objN3 = new Function1() { // from class: i1.nb
                                public final Object invoke(Object obj) {
                                    return qb.g(strB, z5, strB2, (g0) obj);
                                }
                            };
                            mVar5.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: i1.nb
                                public final Object invoke(Object obj) {
                                    return qb.g(strB, z5, strB2, (g0) obj);
                                }
                            };
                            mVar5.G(objN3);
                        }
                        e eVarF2 = u.f(eVarA4, false, (Function1) objN3, 1, null);
                        TextStyle textStyleK2 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j7, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                        SolidColor solidColor2 = new SolidColor(nfVar3.f(false), null);
                        KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                        if ((i9 & 896) == 256) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        i29 = i9 & 14;
                        if (i29 == 4) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z13 | z14;
                        objN4 = mVar5.N();
                        if (z15) {
                            objN4 = new Function1() { // from class: i1.ob
                                public final Object invoke(Object obj) {
                                    return qb.h(function2, str, (l2) obj);
                                }
                            };
                            mVar5.G(objN4);
                        } else {
                            objN4 = new Function1() { // from class: i1.ob
                                public final Object invoke(Object obj) {
                                    return qb.h(function2, str, (l2) obj);
                                }
                            };
                            mVar5.G(objN4);
                        }
                        m2 m2Var2 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                        int i33 = i9;
                        nf nfVar5 = nfVar3;
                        Function2<? super m, ? super Integer, Unit> function19 = function7;
                        v1.b bVarE2 = v.e(-813926844, true, new a(str, z18, mVar10, function19, function18, function17, nfVar5, zBooleanValue), mVar5, 54);
                        int i34 = i29 | 102236160 | (i33 & 112);
                        int i35 = i33 >> 9;
                        m mVar11 = mVar5;
                        s.h(str, function1, eVarF2, z18, false, textStyleK2, keyboardOptions2, m2Var2, true, 0, 0, null, null, mVar10, solidColor2, bVarE2, mVar11, i34 | (i35 & 7168), 196608, 7696);
                        mVar3 = mVar11;
                        if (z5) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        Boolean boolValueOf2 = Boolean.valueOf(z5);
                        zT = mVar3.t(z16) | mVar3.P(iVar);
                        objN5 = mVar3.N();
                        if (zT) {
                            objN5 = new b(z16, iVar, null);
                            mVar3.G(objN5);
                        } else {
                            objN5 = new b(z16, iVar, null);
                            mVar3.G(objN5);
                        }
                        p008n1.Function0.g(boolValueOf2, (Function2) objN5, mVar3, i35 & 14);
                        if (w.P()) {
                            w.X();
                        }
                        z8 = z18;
                        mVar4 = mVar6;
                        eVar2 = eVar5;
                        nfVar2 = nfVar5;
                        function10 = function19;
                        function8 = function18;
                        function9 = function17;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        eVar2 = eVar;
                        function8 = function5;
                        function9 = function6;
                        nfVar2 = nfVar;
                        mVar4 = mVar;
                        function10 = function7;
                        z8 = z6;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.pb
                            public final Object invoke(Object obj, Object obj2) {
                                return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i7 & 6) == 0) {
                    i23 = i7 | (((i8 & 1024) == 0 || !mVarA.changed(nfVar)) ? 2 : 4);
                } else {
                    i23 = i7;
                }
                i24 = i8 & 2048;
                if (i24 != 0) {
                    i23 |= 48;
                    i25 = i24;
                } else {
                    i25 = i24;
                    if ((i7 & 48) == 0) {
                        if (mVarA.changed(mVar)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                }
                i27 = i23;
                if ((i8 & NotificationCompat.FLAG_BUBBLE) != 0) {
                    if ((i7 & 384) == 0) {
                        i27 |= mVarA.changed(this) ? 256 : 128;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                eVar3 = e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i15 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i17 != 0) {
                                function7 = null;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i8 & 1024) != 0) {
                                nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                                mVar5 = mVarA;
                                i27 &= -15;
                            } else {
                                mVar5 = mVarA;
                                nfVarQ = nfVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                                mVar6 = null;
                            } else {
                                mVar6 = mVar;
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                            }
                        } else {
                            if (i13 != 0) {
                                eVar3 = e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i15 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i17 != 0) {
                                function7 = null;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i8 & 1024) != 0) {
                                nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                                mVar5 = mVarA;
                                i27 &= -15;
                            } else {
                                mVar5 = mVarA;
                                nfVarQ = nfVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                                mVar6 = null;
                            } else {
                                mVar6 = mVar;
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                            }
                        }
                        mVar5.H();
                        if (w.P()) {
                            w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                        }
                        if (mVar6 == null) {
                            mVar5.s(1923851092);
                            objN6 = mVar5.N();
                            if (objN6 == m.INSTANCE.a()) {
                                objN6 = l.a();
                                mVar5.G(objN6);
                            }
                            mVar7 = (f0.m) objN6;
                            mVar5.q();
                        } else {
                            mVar5.s(1586079715);
                            mVar5.q();
                            mVar7 = mVar6;
                        }
                        zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                        objN = mVar5.N();
                        companion = m.INSTANCE;
                        f0.m mVar12 = mVar7;
                        if (objN == companion.a()) {
                            objN = new k();
                            mVar5.G(objN);
                        }
                        k kVar3 = (k) objN;
                        iVar = (i) mVar5.l(g1.g());
                        a2.Companion companion4 = a2.INSTANCE;
                        Function2<? super m, ? super Integer, Unit> function110 = function13;
                        strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                        Function2<? super m, ? super Integer, Unit> function111 = function11;
                        strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                        jH = ((TextStyle) mVar5.l(jg.q())).h();
                        if (jH == 16) {
                            jH = nfVar3.p(z10, false, zBooleanValue);
                        }
                        long j8 = jH;
                        e eVar6 = eVar3;
                        e eVarA5 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar3);
                        boolean z19 = z10;
                        if ((57344 & i9) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objN2 = mVar5.N();
                        if (z11) {
                            objN2 = new Function1() { // from class: i1.mb
                                public final Object invoke(Object obj) {
                                    return qb.f(function3, (g2.q) obj);
                                }
                            };
                            mVar5.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.mb
                                public final Object invoke(Object obj) {
                                    return qb.f(function3, (g2.q) obj);
                                }
                            };
                            mVar5.G(objN2);
                        }
                        e eVarA6 = androidx.compose.ui.focus.b.a(eVarA5, (Function1) objN2);
                        boolean zChanged4 = mVar5.changed(strB);
                        if ((i9 & 7168) == 2048) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        zChanged = z12 | zChanged4 | mVar5.changed(strB2);
                        objN3 = mVar5.N();
                        if (zChanged) {
                            objN3 = new Function1() { // from class: i1.nb
                                public final Object invoke(Object obj) {
                                    return qb.g(strB, z5, strB2, (g0) obj);
                                }
                            };
                            mVar5.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: i1.nb
                                public final Object invoke(Object obj) {
                                    return qb.g(strB, z5, strB2, (g0) obj);
                                }
                            };
                            mVar5.G(objN3);
                        }
                        e eVarF3 = u.f(eVarA6, false, (Function1) objN3, 1, null);
                        TextStyle textStyleK3 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j8, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                        SolidColor solidColor3 = new SolidColor(nfVar3.f(false), null);
                        KeyboardOptions keyboardOptions3 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                        if ((i9 & 896) == 256) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        i29 = i9 & 14;
                        if (i29 == 4) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z13 | z14;
                        objN4 = mVar5.N();
                        if (z15) {
                            objN4 = new Function1() { // from class: i1.ob
                                public final Object invoke(Object obj) {
                                    return qb.h(function2, str, (l2) obj);
                                }
                            };
                            mVar5.G(objN4);
                        } else {
                            objN4 = new Function1() { // from class: i1.ob
                                public final Object invoke(Object obj) {
                                    return qb.h(function2, str, (l2) obj);
                                }
                            };
                            mVar5.G(objN4);
                        }
                        m2 m2Var3 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                        int i36 = i9;
                        nf nfVar6 = nfVar3;
                        Function2<? super m, ? super Integer, Unit> function112 = function7;
                        v1.b bVarE3 = v.e(-813926844, true, new a(str, z19, mVar12, function112, function111, function110, nfVar6, zBooleanValue), mVar5, 54);
                        int i37 = i29 | 102236160 | (i36 & 112);
                        int i38 = i36 >> 9;
                        m mVar13 = mVar5;
                        s.h(str, function1, eVarF3, z19, false, textStyleK3, keyboardOptions3, m2Var3, true, 0, 0, null, null, mVar12, solidColor3, bVarE3, mVar13, i37 | (i38 & 7168), 196608, 7696);
                        mVar3 = mVar13;
                        if (z5) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        Boolean boolValueOf3 = Boolean.valueOf(z5);
                        zT = mVar3.t(z16) | mVar3.P(iVar);
                        objN5 = mVar3.N();
                        if (zT) {
                            objN5 = new b(z16, iVar, null);
                            mVar3.G(objN5);
                        } else {
                            objN5 = new b(z16, iVar, null);
                            mVar3.G(objN5);
                        }
                        p008n1.Function0.g(boolValueOf3, (Function2) objN5, mVar3, i38 & 14);
                        if (w.P()) {
                            w.X();
                        }
                        z8 = z19;
                        mVar4 = mVar6;
                        eVar2 = eVar6;
                        nfVar2 = nfVar6;
                        function10 = function112;
                        function8 = function111;
                        function9 = function110;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        eVar2 = eVar;
                        function8 = function5;
                        function9 = function6;
                        nfVar2 = nfVar;
                        mVar4 = mVar;
                        function10 = function7;
                        z8 = z6;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.pb
                            public final Object invoke(Object obj, Object obj2) {
                                return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i27 |= 384;
                if ((i9 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i15 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i17 != 0) {
                            function7 = null;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i8 & 1024) != 0) {
                            nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                            mVar5 = mVarA;
                            i27 &= -15;
                        } else {
                            mVar5 = mVarA;
                            nfVarQ = nfVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                            mVar6 = null;
                        } else {
                            mVar6 = mVar;
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i15 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i17 != 0) {
                            function7 = null;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i8 & 1024) != 0) {
                            nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                            mVar5 = mVarA;
                            i27 &= -15;
                        } else {
                            mVar5 = mVarA;
                            nfVarQ = nfVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                            mVar6 = null;
                        } else {
                            mVar6 = mVar;
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                        }
                    }
                    mVar5.H();
                    if (w.P()) {
                        w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                    }
                    if (mVar6 == null) {
                        mVar5.s(1923851092);
                        objN6 = mVar5.N();
                        if (objN6 == m.INSTANCE.a()) {
                            objN6 = l.a();
                            mVar5.G(objN6);
                        }
                        mVar7 = (f0.m) objN6;
                        mVar5.q();
                    } else {
                        mVar5.s(1586079715);
                        mVar5.q();
                        mVar7 = mVar6;
                    }
                    zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                    objN = mVar5.N();
                    companion = m.INSTANCE;
                    f0.m mVar14 = mVar7;
                    if (objN == companion.a()) {
                        objN = new k();
                        mVar5.G(objN);
                    }
                    k kVar4 = (k) objN;
                    iVar = (i) mVar5.l(g1.g());
                    a2.Companion companion5 = a2.INSTANCE;
                    Function2<? super m, ? super Integer, Unit> function113 = function13;
                    strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                    Function2<? super m, ? super Integer, Unit> function114 = function11;
                    strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                    jH = ((TextStyle) mVar5.l(jg.q())).h();
                    if (jH == 16) {
                        jH = nfVar3.p(z10, false, zBooleanValue);
                    }
                    long j9 = jH;
                    e eVar7 = eVar3;
                    e eVarA7 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar4);
                    boolean z110 = z10;
                    if ((57344 & i9) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objN2 = mVar5.N();
                    if (z11) {
                        objN2 = new Function1() { // from class: i1.mb
                            public final Object invoke(Object obj) {
                                return qb.f(function3, (g2.q) obj);
                            }
                        };
                        mVar5.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.mb
                            public final Object invoke(Object obj) {
                                return qb.f(function3, (g2.q) obj);
                            }
                        };
                        mVar5.G(objN2);
                    }
                    e eVarA8 = androidx.compose.ui.focus.b.a(eVarA7, (Function1) objN2);
                    boolean zChanged5 = mVar5.changed(strB);
                    if ((i9 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z12 | zChanged5 | mVar5.changed(strB2);
                    objN3 = mVar5.N();
                    if (zChanged) {
                        objN3 = new Function1() { // from class: i1.nb
                            public final Object invoke(Object obj) {
                                return qb.g(strB, z5, strB2, (g0) obj);
                            }
                        };
                        mVar5.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: i1.nb
                            public final Object invoke(Object obj) {
                                return qb.g(strB, z5, strB2, (g0) obj);
                            }
                        };
                        mVar5.G(objN3);
                    }
                    e eVarF4 = u.f(eVarA8, false, (Function1) objN3, 1, null);
                    TextStyle textStyleK4 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j9, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                    SolidColor solidColor4 = new SolidColor(nfVar3.f(false), null);
                    KeyboardOptions keyboardOptions4 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                    if ((i9 & 896) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    i29 = i9 & 14;
                    if (i29 == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z13 | z14;
                    objN4 = mVar5.N();
                    if (z15) {
                        objN4 = new Function1() { // from class: i1.ob
                            public final Object invoke(Object obj) {
                                return qb.h(function2, str, (l2) obj);
                            }
                        };
                        mVar5.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.ob
                            public final Object invoke(Object obj) {
                                return qb.h(function2, str, (l2) obj);
                            }
                        };
                        mVar5.G(objN4);
                    }
                    m2 m2Var4 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                    int i39 = i9;
                    nf nfVar7 = nfVar3;
                    Function2<? super m, ? super Integer, Unit> function115 = function7;
                    v1.b bVarE4 = v.e(-813926844, true, new a(str, z110, mVar14, function115, function114, function113, nfVar7, zBooleanValue), mVar5, 54);
                    int i310 = i29 | 102236160 | (i39 & 112);
                    int i311 = i39 >> 9;
                    m mVar15 = mVar5;
                    s.h(str, function1, eVarF4, z110, false, textStyleK4, keyboardOptions4, m2Var4, true, 0, 0, null, null, mVar14, solidColor4, bVarE4, mVar15, i310 | (i311 & 7168), 196608, 7696);
                    mVar3 = mVar15;
                    if (z5) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    Boolean boolValueOf4 = Boolean.valueOf(z5);
                    zT = mVar3.t(z16) | mVar3.P(iVar);
                    objN5 = mVar3.N();
                    if (zT) {
                        objN5 = new b(z16, iVar, null);
                        mVar3.G(objN5);
                    } else {
                        objN5 = new b(z16, iVar, null);
                        mVar3.G(objN5);
                    }
                    p008n1.Function0.g(boolValueOf4, (Function2) objN5, mVar3, i311 & 14);
                    if (w.P()) {
                        w.X();
                    }
                    z8 = z110;
                    mVar4 = mVar6;
                    eVar2 = eVar7;
                    nfVar2 = nfVar7;
                    function10 = function115;
                    function8 = function114;
                    function9 = function113;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    eVar2 = eVar;
                    function8 = function5;
                    function9 = function6;
                    nfVar2 = nfVar;
                    mVar4 = mVar;
                    function10 = function7;
                    z8 = z6;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.pb
                        public final Object invoke(Object obj, Object obj2) {
                            return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            i21 = i8 & 512;
            if (i21 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function6)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i9 |= i22;
                }
                if ((i7 & 6) == 0) {
                    i23 = i7 | (((i8 & 1024) == 0 || !mVarA.changed(nfVar)) ? 2 : 4);
                } else {
                    i23 = i7;
                }
                i24 = i8 & 2048;
                if (i24 != 0) {
                    i23 |= 48;
                    i25 = i24;
                } else {
                    i25 = i24;
                    if ((i7 & 48) == 0) {
                        if (mVarA.changed(mVar)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                }
                i27 = i23;
                if ((i8 & NotificationCompat.FLAG_BUBBLE) != 0) {
                    if ((i7 & 384) == 0) {
                        i27 |= mVarA.changed(this) ? 256 : 128;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                eVar3 = e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i15 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i17 != 0) {
                                function7 = null;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i8 & 1024) != 0) {
                                nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                                mVar5 = mVarA;
                                i27 &= -15;
                            } else {
                                mVar5 = mVarA;
                                nfVarQ = nfVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                                mVar6 = null;
                            } else {
                                mVar6 = mVar;
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                            }
                        } else {
                            if (i13 != 0) {
                                eVar3 = e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i15 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i17 != 0) {
                                function7 = null;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i8 & 1024) != 0) {
                                nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                                mVar5 = mVarA;
                                i27 &= -15;
                            } else {
                                mVar5 = mVarA;
                                nfVarQ = nfVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                                mVar6 = null;
                            } else {
                                mVar6 = mVar;
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                            }
                        }
                        mVar5.H();
                        if (w.P()) {
                            w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                        }
                        if (mVar6 == null) {
                            mVar5.s(1923851092);
                            objN6 = mVar5.N();
                            if (objN6 == m.INSTANCE.a()) {
                                objN6 = l.a();
                                mVar5.G(objN6);
                            }
                            mVar7 = (f0.m) objN6;
                            mVar5.q();
                        } else {
                            mVar5.s(1586079715);
                            mVar5.q();
                            mVar7 = mVar6;
                        }
                        zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                        objN = mVar5.N();
                        companion = m.INSTANCE;
                        f0.m mVar16 = mVar7;
                        if (objN == companion.a()) {
                            objN = new k();
                            mVar5.G(objN);
                        }
                        k kVar5 = (k) objN;
                        iVar = (i) mVar5.l(g1.g());
                        a2.Companion companion6 = a2.INSTANCE;
                        Function2<? super m, ? super Integer, Unit> function116 = function13;
                        strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                        Function2<? super m, ? super Integer, Unit> function117 = function11;
                        strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                        jH = ((TextStyle) mVar5.l(jg.q())).h();
                        if (jH == 16) {
                            jH = nfVar3.p(z10, false, zBooleanValue);
                        }
                        long j10 = jH;
                        e eVar8 = eVar3;
                        e eVarA9 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar5);
                        boolean z111 = z10;
                        if ((57344 & i9) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objN2 = mVar5.N();
                        if (z11) {
                            objN2 = new Function1() { // from class: i1.mb
                                public final Object invoke(Object obj) {
                                    return qb.f(function3, (g2.q) obj);
                                }
                            };
                            mVar5.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.mb
                                public final Object invoke(Object obj) {
                                    return qb.f(function3, (g2.q) obj);
                                }
                            };
                            mVar5.G(objN2);
                        }
                        e eVarA10 = androidx.compose.ui.focus.b.a(eVarA9, (Function1) objN2);
                        boolean zChanged6 = mVar5.changed(strB);
                        if ((i9 & 7168) == 2048) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        zChanged = z12 | zChanged6 | mVar5.changed(strB2);
                        objN3 = mVar5.N();
                        if (zChanged) {
                            objN3 = new Function1() { // from class: i1.nb
                                public final Object invoke(Object obj) {
                                    return qb.g(strB, z5, strB2, (g0) obj);
                                }
                            };
                            mVar5.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: i1.nb
                                public final Object invoke(Object obj) {
                                    return qb.g(strB, z5, strB2, (g0) obj);
                                }
                            };
                            mVar5.G(objN3);
                        }
                        e eVarF5 = u.f(eVarA10, false, (Function1) objN3, 1, null);
                        TextStyle textStyleK5 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j10, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                        SolidColor solidColor5 = new SolidColor(nfVar3.f(false), null);
                        KeyboardOptions keyboardOptions5 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                        if ((i9 & 896) == 256) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        i29 = i9 & 14;
                        if (i29 == 4) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z13 | z14;
                        objN4 = mVar5.N();
                        if (z15) {
                            objN4 = new Function1() { // from class: i1.ob
                                public final Object invoke(Object obj) {
                                    return qb.h(function2, str, (l2) obj);
                                }
                            };
                            mVar5.G(objN4);
                        } else {
                            objN4 = new Function1() { // from class: i1.ob
                                public final Object invoke(Object obj) {
                                    return qb.h(function2, str, (l2) obj);
                                }
                            };
                            mVar5.G(objN4);
                        }
                        m2 m2Var5 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                        int i312 = i9;
                        nf nfVar8 = nfVar3;
                        Function2<? super m, ? super Integer, Unit> function118 = function7;
                        v1.b bVarE5 = v.e(-813926844, true, new a(str, z111, mVar16, function118, function117, function116, nfVar8, zBooleanValue), mVar5, 54);
                        int i313 = i29 | 102236160 | (i312 & 112);
                        int i314 = i312 >> 9;
                        m mVar17 = mVar5;
                        s.h(str, function1, eVarF5, z111, false, textStyleK5, keyboardOptions5, m2Var5, true, 0, 0, null, null, mVar16, solidColor5, bVarE5, mVar17, i313 | (i314 & 7168), 196608, 7696);
                        mVar3 = mVar17;
                        if (z5) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        Boolean boolValueOf5 = Boolean.valueOf(z5);
                        zT = mVar3.t(z16) | mVar3.P(iVar);
                        objN5 = mVar3.N();
                        if (zT) {
                            objN5 = new b(z16, iVar, null);
                            mVar3.G(objN5);
                        } else {
                            objN5 = new b(z16, iVar, null);
                            mVar3.G(objN5);
                        }
                        p008n1.Function0.g(boolValueOf5, (Function2) objN5, mVar3, i314 & 14);
                        if (w.P()) {
                            w.X();
                        }
                        z8 = z111;
                        mVar4 = mVar6;
                        eVar2 = eVar8;
                        nfVar2 = nfVar8;
                        function10 = function118;
                        function8 = function117;
                        function9 = function116;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        eVar2 = eVar;
                        function8 = function5;
                        function9 = function6;
                        nfVar2 = nfVar;
                        mVar4 = mVar;
                        function10 = function7;
                        z8 = z6;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.pb
                            public final Object invoke(Object obj, Object obj2) {
                                return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i27 |= 384;
                if ((i9 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i15 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i17 != 0) {
                            function7 = null;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i8 & 1024) != 0) {
                            nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                            mVar5 = mVarA;
                            i27 &= -15;
                        } else {
                            mVar5 = mVarA;
                            nfVarQ = nfVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                            mVar6 = null;
                        } else {
                            mVar6 = mVar;
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i15 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i17 != 0) {
                            function7 = null;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i8 & 1024) != 0) {
                            nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                            mVar5 = mVarA;
                            i27 &= -15;
                        } else {
                            mVar5 = mVarA;
                            nfVarQ = nfVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                            mVar6 = null;
                        } else {
                            mVar6 = mVar;
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                        }
                    }
                    mVar5.H();
                    if (w.P()) {
                        w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                    }
                    if (mVar6 == null) {
                        mVar5.s(1923851092);
                        objN6 = mVar5.N();
                        if (objN6 == m.INSTANCE.a()) {
                            objN6 = l.a();
                            mVar5.G(objN6);
                        }
                        mVar7 = (f0.m) objN6;
                        mVar5.q();
                    } else {
                        mVar5.s(1586079715);
                        mVar5.q();
                        mVar7 = mVar6;
                    }
                    zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                    objN = mVar5.N();
                    companion = m.INSTANCE;
                    f0.m mVar18 = mVar7;
                    if (objN == companion.a()) {
                        objN = new k();
                        mVar5.G(objN);
                    }
                    k kVar6 = (k) objN;
                    iVar = (i) mVar5.l(g1.g());
                    a2.Companion companion7 = a2.INSTANCE;
                    Function2<? super m, ? super Integer, Unit> function119 = function13;
                    strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                    Function2<? super m, ? super Integer, Unit> function1110 = function11;
                    strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                    jH = ((TextStyle) mVar5.l(jg.q())).h();
                    if (jH == 16) {
                        jH = nfVar3.p(z10, false, zBooleanValue);
                    }
                    long j11 = jH;
                    e eVar9 = eVar3;
                    e eVarA11 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar6);
                    boolean z112 = z10;
                    if ((57344 & i9) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objN2 = mVar5.N();
                    if (z11) {
                        objN2 = new Function1() { // from class: i1.mb
                            public final Object invoke(Object obj) {
                                return qb.f(function3, (g2.q) obj);
                            }
                        };
                        mVar5.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.mb
                            public final Object invoke(Object obj) {
                                return qb.f(function3, (g2.q) obj);
                            }
                        };
                        mVar5.G(objN2);
                    }
                    e eVarA12 = androidx.compose.ui.focus.b.a(eVarA11, (Function1) objN2);
                    boolean zChanged7 = mVar5.changed(strB);
                    if ((i9 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z12 | zChanged7 | mVar5.changed(strB2);
                    objN3 = mVar5.N();
                    if (zChanged) {
                        objN3 = new Function1() { // from class: i1.nb
                            public final Object invoke(Object obj) {
                                return qb.g(strB, z5, strB2, (g0) obj);
                            }
                        };
                        mVar5.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: i1.nb
                            public final Object invoke(Object obj) {
                                return qb.g(strB, z5, strB2, (g0) obj);
                            }
                        };
                        mVar5.G(objN3);
                    }
                    e eVarF6 = u.f(eVarA12, false, (Function1) objN3, 1, null);
                    TextStyle textStyleK6 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j11, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                    SolidColor solidColor6 = new SolidColor(nfVar3.f(false), null);
                    KeyboardOptions keyboardOptions6 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                    if ((i9 & 896) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    i29 = i9 & 14;
                    if (i29 == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z13 | z14;
                    objN4 = mVar5.N();
                    if (z15) {
                        objN4 = new Function1() { // from class: i1.ob
                            public final Object invoke(Object obj) {
                                return qb.h(function2, str, (l2) obj);
                            }
                        };
                        mVar5.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.ob
                            public final Object invoke(Object obj) {
                                return qb.h(function2, str, (l2) obj);
                            }
                        };
                        mVar5.G(objN4);
                    }
                    m2 m2Var6 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                    int i315 = i9;
                    nf nfVar9 = nfVar3;
                    Function2<? super m, ? super Integer, Unit> function1111 = function7;
                    v1.b bVarE6 = v.e(-813926844, true, new a(str, z112, mVar18, function1111, function1110, function119, nfVar9, zBooleanValue), mVar5, 54);
                    int i316 = i29 | 102236160 | (i315 & 112);
                    int i317 = i315 >> 9;
                    m mVar19 = mVar5;
                    s.h(str, function1, eVarF6, z112, false, textStyleK6, keyboardOptions6, m2Var6, true, 0, 0, null, null, mVar18, solidColor6, bVarE6, mVar19, i316 | (i317 & 7168), 196608, 7696);
                    mVar3 = mVar19;
                    if (z5) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    Boolean boolValueOf6 = Boolean.valueOf(z5);
                    zT = mVar3.t(z16) | mVar3.P(iVar);
                    objN5 = mVar3.N();
                    if (zT) {
                        objN5 = new b(z16, iVar, null);
                        mVar3.G(objN5);
                    } else {
                        objN5 = new b(z16, iVar, null);
                        mVar3.G(objN5);
                    }
                    p008n1.Function0.g(boolValueOf6, (Function2) objN5, mVar3, i317 & 14);
                    if (w.P()) {
                        w.X();
                    }
                    z8 = z112;
                    mVar4 = mVar6;
                    eVar2 = eVar9;
                    nfVar2 = nfVar9;
                    function10 = function1111;
                    function8 = function1110;
                    function9 = function119;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    eVar2 = eVar;
                    function8 = function5;
                    function9 = function6;
                    nfVar2 = nfVar;
                    mVar4 = mVar;
                    function10 = function7;
                    z8 = z6;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.pb
                        public final Object invoke(Object obj, Object obj2) {
                            return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i7 & 6) == 0) {
                i23 = i7 | (((i8 & 1024) == 0 || !mVarA.changed(nfVar)) ? 2 : 4);
            } else {
                i23 = i7;
            }
            i24 = i8 & 2048;
            if (i24 != 0) {
                i23 |= 48;
                i25 = i24;
            } else {
                i25 = i24;
                if ((i7 & 48) == 0) {
                    if (mVarA.changed(mVar)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
            }
            i27 = i23;
            if ((i8 & NotificationCompat.FLAG_BUBBLE) != 0) {
                if ((i7 & 384) == 0) {
                    i27 |= mVarA.changed(this) ? 256 : 128;
                }
                if ((i9 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i15 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i17 != 0) {
                            function7 = null;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i8 & 1024) != 0) {
                            nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                            mVar5 = mVarA;
                            i27 &= -15;
                        } else {
                            mVar5 = mVarA;
                            nfVarQ = nfVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                            mVar6 = null;
                        } else {
                            mVar6 = mVar;
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i15 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i17 != 0) {
                            function7 = null;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i8 & 1024) != 0) {
                            nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                            mVar5 = mVarA;
                            i27 &= -15;
                        } else {
                            mVar5 = mVarA;
                            nfVarQ = nfVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                            mVar6 = null;
                        } else {
                            mVar6 = mVar;
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                        }
                    }
                    mVar5.H();
                    if (w.P()) {
                        w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                    }
                    if (mVar6 == null) {
                        mVar5.s(1923851092);
                        objN6 = mVar5.N();
                        if (objN6 == m.INSTANCE.a()) {
                            objN6 = l.a();
                            mVar5.G(objN6);
                        }
                        mVar7 = (f0.m) objN6;
                        mVar5.q();
                    } else {
                        mVar5.s(1586079715);
                        mVar5.q();
                        mVar7 = mVar6;
                    }
                    zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                    objN = mVar5.N();
                    companion = m.INSTANCE;
                    f0.m mVar110 = mVar7;
                    if (objN == companion.a()) {
                        objN = new k();
                        mVar5.G(objN);
                    }
                    k kVar7 = (k) objN;
                    iVar = (i) mVar5.l(g1.g());
                    a2.Companion companion8 = a2.INSTANCE;
                    Function2<? super m, ? super Integer, Unit> function1112 = function13;
                    strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                    Function2<? super m, ? super Integer, Unit> function1113 = function11;
                    strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                    jH = ((TextStyle) mVar5.l(jg.q())).h();
                    if (jH == 16) {
                        jH = nfVar3.p(z10, false, zBooleanValue);
                    }
                    long j12 = jH;
                    e eVar10 = eVar3;
                    e eVarA13 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar7);
                    boolean z113 = z10;
                    if ((57344 & i9) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objN2 = mVar5.N();
                    if (z11) {
                        objN2 = new Function1() { // from class: i1.mb
                            public final Object invoke(Object obj) {
                                return qb.f(function3, (g2.q) obj);
                            }
                        };
                        mVar5.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.mb
                            public final Object invoke(Object obj) {
                                return qb.f(function3, (g2.q) obj);
                            }
                        };
                        mVar5.G(objN2);
                    }
                    e eVarA14 = androidx.compose.ui.focus.b.a(eVarA13, (Function1) objN2);
                    boolean zChanged8 = mVar5.changed(strB);
                    if ((i9 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z12 | zChanged8 | mVar5.changed(strB2);
                    objN3 = mVar5.N();
                    if (zChanged) {
                        objN3 = new Function1() { // from class: i1.nb
                            public final Object invoke(Object obj) {
                                return qb.g(strB, z5, strB2, (g0) obj);
                            }
                        };
                        mVar5.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: i1.nb
                            public final Object invoke(Object obj) {
                                return qb.g(strB, z5, strB2, (g0) obj);
                            }
                        };
                        mVar5.G(objN3);
                    }
                    e eVarF7 = u.f(eVarA14, false, (Function1) objN3, 1, null);
                    TextStyle textStyleK7 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j12, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                    SolidColor solidColor7 = new SolidColor(nfVar3.f(false), null);
                    KeyboardOptions keyboardOptions7 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                    if ((i9 & 896) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    i29 = i9 & 14;
                    if (i29 == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z13 | z14;
                    objN4 = mVar5.N();
                    if (z15) {
                        objN4 = new Function1() { // from class: i1.ob
                            public final Object invoke(Object obj) {
                                return qb.h(function2, str, (l2) obj);
                            }
                        };
                        mVar5.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.ob
                            public final Object invoke(Object obj) {
                                return qb.h(function2, str, (l2) obj);
                            }
                        };
                        mVar5.G(objN4);
                    }
                    m2 m2Var7 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                    int i318 = i9;
                    nf nfVar10 = nfVar3;
                    Function2<? super m, ? super Integer, Unit> function1114 = function7;
                    v1.b bVarE7 = v.e(-813926844, true, new a(str, z113, mVar110, function1114, function1113, function1112, nfVar10, zBooleanValue), mVar5, 54);
                    int i319 = i29 | 102236160 | (i318 & 112);
                    int i3110 = i318 >> 9;
                    m mVar111 = mVar5;
                    s.h(str, function1, eVarF7, z113, false, textStyleK7, keyboardOptions7, m2Var7, true, 0, 0, null, null, mVar110, solidColor7, bVarE7, mVar111, i319 | (i3110 & 7168), 196608, 7696);
                    mVar3 = mVar111;
                    if (z5) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    Boolean boolValueOf7 = Boolean.valueOf(z5);
                    zT = mVar3.t(z16) | mVar3.P(iVar);
                    objN5 = mVar3.N();
                    if (zT) {
                        objN5 = new b(z16, iVar, null);
                        mVar3.G(objN5);
                    } else {
                        objN5 = new b(z16, iVar, null);
                        mVar3.G(objN5);
                    }
                    p008n1.Function0.g(boolValueOf7, (Function2) objN5, mVar3, i3110 & 14);
                    if (w.P()) {
                        w.X();
                    }
                    z8 = z113;
                    mVar4 = mVar6;
                    eVar2 = eVar10;
                    nfVar2 = nfVar10;
                    function10 = function1114;
                    function8 = function1113;
                    function9 = function1112;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    eVar2 = eVar;
                    function8 = function5;
                    function9 = function6;
                    nfVar2 = nfVar;
                    mVar4 = mVar;
                    function10 = function7;
                    z8 = z6;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.pb
                        public final Object invoke(Object obj, Object obj2) {
                            return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i27 |= 384;
            if ((i9 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (mVarA.e(z7, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i15 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i17 != 0) {
                        function7 = null;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i8 & 1024) != 0) {
                        nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                        mVar5 = mVarA;
                        i27 &= -15;
                    } else {
                        mVar5 = mVarA;
                        nfVarQ = nfVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                        mVar6 = null;
                    } else {
                        mVar6 = mVar;
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                    }
                } else {
                    if (i13 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i15 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i17 != 0) {
                        function7 = null;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i8 & 1024) != 0) {
                        nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                        mVar5 = mVarA;
                        i27 &= -15;
                    } else {
                        mVar5 = mVarA;
                        nfVarQ = nfVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                        mVar6 = null;
                    } else {
                        mVar6 = mVar;
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                    }
                }
                mVar5.H();
                if (w.P()) {
                    w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                }
                if (mVar6 == null) {
                    mVar5.s(1923851092);
                    objN6 = mVar5.N();
                    if (objN6 == m.INSTANCE.a()) {
                        objN6 = l.a();
                        mVar5.G(objN6);
                    }
                    mVar7 = (f0.m) objN6;
                    mVar5.q();
                } else {
                    mVar5.s(1586079715);
                    mVar5.q();
                    mVar7 = mVar6;
                }
                zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                objN = mVar5.N();
                companion = m.INSTANCE;
                f0.m mVar112 = mVar7;
                if (objN == companion.a()) {
                    objN = new k();
                    mVar5.G(objN);
                }
                k kVar8 = (k) objN;
                iVar = (i) mVar5.l(g1.g());
                a2.Companion companion9 = a2.INSTANCE;
                Function2<? super m, ? super Integer, Unit> function1115 = function13;
                strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                Function2<? super m, ? super Integer, Unit> function1116 = function11;
                strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                jH = ((TextStyle) mVar5.l(jg.q())).h();
                if (jH == 16) {
                    jH = nfVar3.p(z10, false, zBooleanValue);
                }
                long j13 = jH;
                e eVar11 = eVar3;
                e eVarA15 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar8);
                boolean z114 = z10;
                if ((57344 & i9) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objN2 = mVar5.N();
                if (z11) {
                    objN2 = new Function1() { // from class: i1.mb
                        public final Object invoke(Object obj) {
                            return qb.f(function3, (g2.q) obj);
                        }
                    };
                    mVar5.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: i1.mb
                        public final Object invoke(Object obj) {
                            return qb.f(function3, (g2.q) obj);
                        }
                    };
                    mVar5.G(objN2);
                }
                e eVarA16 = androidx.compose.ui.focus.b.a(eVarA15, (Function1) objN2);
                boolean zChanged9 = mVar5.changed(strB);
                if ((i9 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zChanged = z12 | zChanged9 | mVar5.changed(strB2);
                objN3 = mVar5.N();
                if (zChanged) {
                    objN3 = new Function1() { // from class: i1.nb
                        public final Object invoke(Object obj) {
                            return qb.g(strB, z5, strB2, (g0) obj);
                        }
                    };
                    mVar5.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: i1.nb
                        public final Object invoke(Object obj) {
                            return qb.g(strB, z5, strB2, (g0) obj);
                        }
                    };
                    mVar5.G(objN3);
                }
                e eVarF8 = u.f(eVarA16, false, (Function1) objN3, 1, null);
                TextStyle textStyleK8 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j13, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                SolidColor solidColor8 = new SolidColor(nfVar3.f(false), null);
                KeyboardOptions keyboardOptions8 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                if ((i9 & 896) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                i29 = i9 & 14;
                if (i29 == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z13 | z14;
                objN4 = mVar5.N();
                if (z15) {
                    objN4 = new Function1() { // from class: i1.ob
                        public final Object invoke(Object obj) {
                            return qb.h(function2, str, (l2) obj);
                        }
                    };
                    mVar5.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: i1.ob
                        public final Object invoke(Object obj) {
                            return qb.h(function2, str, (l2) obj);
                        }
                    };
                    mVar5.G(objN4);
                }
                m2 m2Var8 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                int i3111 = i9;
                nf nfVar11 = nfVar3;
                Function2<? super m, ? super Integer, Unit> function1117 = function7;
                v1.b bVarE8 = v.e(-813926844, true, new a(str, z114, mVar112, function1117, function1116, function1115, nfVar11, zBooleanValue), mVar5, 54);
                int i3112 = i29 | 102236160 | (i3111 & 112);
                int i3113 = i3111 >> 9;
                m mVar113 = mVar5;
                s.h(str, function1, eVarF8, z114, false, textStyleK8, keyboardOptions8, m2Var8, true, 0, 0, null, null, mVar112, solidColor8, bVarE8, mVar113, i3112 | (i3113 & 7168), 196608, 7696);
                mVar3 = mVar113;
                if (z5) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                Boolean boolValueOf8 = Boolean.valueOf(z5);
                zT = mVar3.t(z16) | mVar3.P(iVar);
                objN5 = mVar3.N();
                if (zT) {
                    objN5 = new b(z16, iVar, null);
                    mVar3.G(objN5);
                } else {
                    objN5 = new b(z16, iVar, null);
                    mVar3.G(objN5);
                }
                p008n1.Function0.g(boolValueOf8, (Function2) objN5, mVar3, i3113 & 14);
                if (w.P()) {
                    w.X();
                }
                z8 = z114;
                mVar4 = mVar6;
                eVar2 = eVar11;
                nfVar2 = nfVar11;
                function10 = function1117;
                function8 = function1116;
                function9 = function1115;
            } else {
                mVar3 = mVarA;
                mVar3.n();
                eVar2 = eVar;
                function8 = function5;
                function9 = function6;
                nfVar2 = nfVar;
                mVar4 = mVar;
                function10 = function7;
                z8 = z6;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.pb
                    public final Object invoke(Object obj, Object obj2) {
                        return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        if ((i8 & 4) != 0) {
            i9 |= 384;
        } else if ((i6 & 384) == 0) {
            if (mVarA.P(function2)) {
                i10 = 256;
            } else {
                i10 = 128;
            }
            i9 |= i10;
        }
        if ((i8 & 8) != 0) {
            i9 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (mVarA.t(z5)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i9 |= i11;
        }
        if ((i8 & 16) != 0) {
            i9 |= 24576;
        } else if ((i6 & 24576) == 0) {
            if (mVarA.P(function3)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i9 |= i12;
        }
        i13 = i8 & 32;
        if (i13 != 0) {
            i9 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (mVarA.changed(eVar)) {
                i14 = 131072;
            } else {
                i14 = 65536;
            }
            i9 |= i14;
        }
        i15 = i8 & 64;
        if (i15 != 0) {
            i9 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (mVarA.t(z6)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i9 |= i16;
        }
        i17 = i8 & 128;
        if (i17 != 0) {
            i9 |= 12582912;
            function7 = function4;
        } else {
            function7 = function4;
            if ((i6 & 12582912) == 0) {
                if (mVarA.P(function7)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i9 |= i18;
            }
        }
        i19 = i8 & 256;
        if (i19 != 0) {
            if ((i6 & 100663296) == 0) {
                if (mVarA.P(function5)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i9 |= i20;
            }
            i21 = i8 & 512;
            if (i21 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function6)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i9 |= i22;
                }
                if ((i7 & 6) == 0) {
                    i23 = i7 | (((i8 & 1024) == 0 || !mVarA.changed(nfVar)) ? 2 : 4);
                } else {
                    i23 = i7;
                }
                i24 = i8 & 2048;
                if (i24 != 0) {
                    i23 |= 48;
                    i25 = i24;
                } else {
                    i25 = i24;
                    if ((i7 & 48) == 0) {
                        if (mVarA.changed(mVar)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                }
                i27 = i23;
                if ((i8 & NotificationCompat.FLAG_BUBBLE) != 0) {
                    if ((i7 & 384) == 0) {
                        i27 |= mVarA.changed(this) ? 256 : 128;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (mVarA.e(z7, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                eVar3 = e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i15 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i17 != 0) {
                                function7 = null;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i8 & 1024) != 0) {
                                nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                                mVar5 = mVarA;
                                i27 &= -15;
                            } else {
                                mVar5 = mVarA;
                                nfVarQ = nfVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                                mVar6 = null;
                            } else {
                                mVar6 = mVar;
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                            }
                        } else {
                            if (i13 != 0) {
                                eVar3 = e.INSTANCE;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i15 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
                            }
                            if (i17 != 0) {
                                function7 = null;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i8 & 1024) != 0) {
                                nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                                mVar5 = mVarA;
                                i27 &= -15;
                            } else {
                                mVar5 = mVarA;
                                nfVarQ = nfVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                                mVar6 = null;
                            } else {
                                mVar6 = mVar;
                                i28 = i27;
                                nfVar3 = nfVarQ;
                                z10 = z9;
                                function13 = function12;
                            }
                        }
                        mVar5.H();
                        if (w.P()) {
                            w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                        }
                        if (mVar6 == null) {
                            mVar5.s(1923851092);
                            objN6 = mVar5.N();
                            if (objN6 == m.INSTANCE.a()) {
                                objN6 = l.a();
                                mVar5.G(objN6);
                            }
                            mVar7 = (f0.m) objN6;
                            mVar5.q();
                        } else {
                            mVar5.s(1586079715);
                            mVar5.q();
                            mVar7 = mVar6;
                        }
                        zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                        objN = mVar5.N();
                        companion = m.INSTANCE;
                        f0.m mVar114 = mVar7;
                        if (objN == companion.a()) {
                            objN = new k();
                            mVar5.G(objN);
                        }
                        k kVar9 = (k) objN;
                        iVar = (i) mVar5.l(g1.g());
                        a2.Companion companion10 = a2.INSTANCE;
                        Function2<? super m, ? super Integer, Unit> function1118 = function13;
                        strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                        Function2<? super m, ? super Integer, Unit> function1119 = function11;
                        strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                        jH = ((TextStyle) mVar5.l(jg.q())).h();
                        if (jH == 16) {
                            jH = nfVar3.p(z10, false, zBooleanValue);
                        }
                        long j14 = jH;
                        e eVar12 = eVar3;
                        e eVarA17 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar9);
                        boolean z115 = z10;
                        if ((57344 & i9) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objN2 = mVar5.N();
                        if (z11) {
                            objN2 = new Function1() { // from class: i1.mb
                                public final Object invoke(Object obj) {
                                    return qb.f(function3, (g2.q) obj);
                                }
                            };
                            mVar5.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: i1.mb
                                public final Object invoke(Object obj) {
                                    return qb.f(function3, (g2.q) obj);
                                }
                            };
                            mVar5.G(objN2);
                        }
                        e eVarA18 = androidx.compose.ui.focus.b.a(eVarA17, (Function1) objN2);
                        boolean zChanged10 = mVar5.changed(strB);
                        if ((i9 & 7168) == 2048) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        zChanged = z12 | zChanged10 | mVar5.changed(strB2);
                        objN3 = mVar5.N();
                        if (zChanged) {
                            objN3 = new Function1() { // from class: i1.nb
                                public final Object invoke(Object obj) {
                                    return qb.g(strB, z5, strB2, (g0) obj);
                                }
                            };
                            mVar5.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: i1.nb
                                public final Object invoke(Object obj) {
                                    return qb.g(strB, z5, strB2, (g0) obj);
                                }
                            };
                            mVar5.G(objN3);
                        }
                        e eVarF9 = u.f(eVarA18, false, (Function1) objN3, 1, null);
                        TextStyle textStyleK9 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j14, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                        SolidColor solidColor9 = new SolidColor(nfVar3.f(false), null);
                        KeyboardOptions keyboardOptions9 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                        if ((i9 & 896) == 256) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        i29 = i9 & 14;
                        if (i29 == 4) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z13 | z14;
                        objN4 = mVar5.N();
                        if (z15) {
                            objN4 = new Function1() { // from class: i1.ob
                                public final Object invoke(Object obj) {
                                    return qb.h(function2, str, (l2) obj);
                                }
                            };
                            mVar5.G(objN4);
                        } else {
                            objN4 = new Function1() { // from class: i1.ob
                                public final Object invoke(Object obj) {
                                    return qb.h(function2, str, (l2) obj);
                                }
                            };
                            mVar5.G(objN4);
                        }
                        m2 m2Var9 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                        int i3114 = i9;
                        nf nfVar12 = nfVar3;
                        Function2<? super m, ? super Integer, Unit> function11110 = function7;
                        v1.b bVarE9 = v.e(-813926844, true, new a(str, z115, mVar114, function11110, function1119, function1118, nfVar12, zBooleanValue), mVar5, 54);
                        int i3115 = i29 | 102236160 | (i3114 & 112);
                        int i3116 = i3114 >> 9;
                        m mVar115 = mVar5;
                        s.h(str, function1, eVarF9, z115, false, textStyleK9, keyboardOptions9, m2Var9, true, 0, 0, null, null, mVar114, solidColor9, bVarE9, mVar115, i3115 | (i3116 & 7168), 196608, 7696);
                        mVar3 = mVar115;
                        if (z5) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        Boolean boolValueOf9 = Boolean.valueOf(z5);
                        zT = mVar3.t(z16) | mVar3.P(iVar);
                        objN5 = mVar3.N();
                        if (zT) {
                            objN5 = new b(z16, iVar, null);
                            mVar3.G(objN5);
                        } else {
                            objN5 = new b(z16, iVar, null);
                            mVar3.G(objN5);
                        }
                        p008n1.Function0.g(boolValueOf9, (Function2) objN5, mVar3, i3116 & 14);
                        if (w.P()) {
                            w.X();
                        }
                        z8 = z115;
                        mVar4 = mVar6;
                        eVar2 = eVar12;
                        nfVar2 = nfVar12;
                        function10 = function11110;
                        function8 = function1119;
                        function9 = function1118;
                    } else {
                        mVar3 = mVarA;
                        mVar3.n();
                        eVar2 = eVar;
                        function8 = function5;
                        function9 = function6;
                        nfVar2 = nfVar;
                        mVar4 = mVar;
                        function10 = function7;
                        z8 = z6;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.pb
                            public final Object invoke(Object obj, Object obj2) {
                                return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i27 |= 384;
                if ((i9 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i15 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i17 != 0) {
                            function7 = null;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i8 & 1024) != 0) {
                            nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                            mVar5 = mVarA;
                            i27 &= -15;
                        } else {
                            mVar5 = mVarA;
                            nfVarQ = nfVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                            mVar6 = null;
                        } else {
                            mVar6 = mVar;
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i15 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i17 != 0) {
                            function7 = null;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i8 & 1024) != 0) {
                            nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                            mVar5 = mVarA;
                            i27 &= -15;
                        } else {
                            mVar5 = mVarA;
                            nfVarQ = nfVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                            mVar6 = null;
                        } else {
                            mVar6 = mVar;
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                        }
                    }
                    mVar5.H();
                    if (w.P()) {
                        w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                    }
                    if (mVar6 == null) {
                        mVar5.s(1923851092);
                        objN6 = mVar5.N();
                        if (objN6 == m.INSTANCE.a()) {
                            objN6 = l.a();
                            mVar5.G(objN6);
                        }
                        mVar7 = (f0.m) objN6;
                        mVar5.q();
                    } else {
                        mVar5.s(1586079715);
                        mVar5.q();
                        mVar7 = mVar6;
                    }
                    zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                    objN = mVar5.N();
                    companion = m.INSTANCE;
                    f0.m mVar116 = mVar7;
                    if (objN == companion.a()) {
                        objN = new k();
                        mVar5.G(objN);
                    }
                    k kVar10 = (k) objN;
                    iVar = (i) mVar5.l(g1.g());
                    a2.Companion companion11 = a2.INSTANCE;
                    Function2<? super m, ? super Integer, Unit> function11111 = function13;
                    strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                    Function2<? super m, ? super Integer, Unit> function11112 = function11;
                    strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                    jH = ((TextStyle) mVar5.l(jg.q())).h();
                    if (jH == 16) {
                        jH = nfVar3.p(z10, false, zBooleanValue);
                    }
                    long j15 = jH;
                    e eVar13 = eVar3;
                    e eVarA19 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar10);
                    boolean z116 = z10;
                    if ((57344 & i9) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objN2 = mVar5.N();
                    if (z11) {
                        objN2 = new Function1() { // from class: i1.mb
                            public final Object invoke(Object obj) {
                                return qb.f(function3, (g2.q) obj);
                            }
                        };
                        mVar5.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.mb
                            public final Object invoke(Object obj) {
                                return qb.f(function3, (g2.q) obj);
                            }
                        };
                        mVar5.G(objN2);
                    }
                    e eVarA110 = androidx.compose.ui.focus.b.a(eVarA19, (Function1) objN2);
                    boolean zChanged11 = mVar5.changed(strB);
                    if ((i9 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z12 | zChanged11 | mVar5.changed(strB2);
                    objN3 = mVar5.N();
                    if (zChanged) {
                        objN3 = new Function1() { // from class: i1.nb
                            public final Object invoke(Object obj) {
                                return qb.g(strB, z5, strB2, (g0) obj);
                            }
                        };
                        mVar5.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: i1.nb
                            public final Object invoke(Object obj) {
                                return qb.g(strB, z5, strB2, (g0) obj);
                            }
                        };
                        mVar5.G(objN3);
                    }
                    e eVarF10 = u.f(eVarA110, false, (Function1) objN3, 1, null);
                    TextStyle textStyleK10 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j15, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                    SolidColor solidColor10 = new SolidColor(nfVar3.f(false), null);
                    KeyboardOptions keyboardOptions10 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                    if ((i9 & 896) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    i29 = i9 & 14;
                    if (i29 == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z13 | z14;
                    objN4 = mVar5.N();
                    if (z15) {
                        objN4 = new Function1() { // from class: i1.ob
                            public final Object invoke(Object obj) {
                                return qb.h(function2, str, (l2) obj);
                            }
                        };
                        mVar5.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.ob
                            public final Object invoke(Object obj) {
                                return qb.h(function2, str, (l2) obj);
                            }
                        };
                        mVar5.G(objN4);
                    }
                    m2 m2Var10 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                    int i3117 = i9;
                    nf nfVar13 = nfVar3;
                    Function2<? super m, ? super Integer, Unit> function11113 = function7;
                    v1.b bVarE10 = v.e(-813926844, true, new a(str, z116, mVar116, function11113, function11112, function11111, nfVar13, zBooleanValue), mVar5, 54);
                    int i3118 = i29 | 102236160 | (i3117 & 112);
                    int i3119 = i3117 >> 9;
                    m mVar117 = mVar5;
                    s.h(str, function1, eVarF10, z116, false, textStyleK10, keyboardOptions10, m2Var10, true, 0, 0, null, null, mVar116, solidColor10, bVarE10, mVar117, i3118 | (i3119 & 7168), 196608, 7696);
                    mVar3 = mVar117;
                    if (z5) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    Boolean boolValueOf10 = Boolean.valueOf(z5);
                    zT = mVar3.t(z16) | mVar3.P(iVar);
                    objN5 = mVar3.N();
                    if (zT) {
                        objN5 = new b(z16, iVar, null);
                        mVar3.G(objN5);
                    } else {
                        objN5 = new b(z16, iVar, null);
                        mVar3.G(objN5);
                    }
                    p008n1.Function0.g(boolValueOf10, (Function2) objN5, mVar3, i3119 & 14);
                    if (w.P()) {
                        w.X();
                    }
                    z8 = z116;
                    mVar4 = mVar6;
                    eVar2 = eVar13;
                    nfVar2 = nfVar13;
                    function10 = function11113;
                    function8 = function11112;
                    function9 = function11111;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    eVar2 = eVar;
                    function8 = function5;
                    function9 = function6;
                    nfVar2 = nfVar;
                    mVar4 = mVar;
                    function10 = function7;
                    z8 = z6;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.pb
                        public final Object invoke(Object obj, Object obj2) {
                            return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i7 & 6) == 0) {
                i23 = i7 | (((i8 & 1024) == 0 || !mVarA.changed(nfVar)) ? 2 : 4);
            } else {
                i23 = i7;
            }
            i24 = i8 & 2048;
            if (i24 != 0) {
                i23 |= 48;
                i25 = i24;
            } else {
                i25 = i24;
                if ((i7 & 48) == 0) {
                    if (mVarA.changed(mVar)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
            }
            i27 = i23;
            if ((i8 & NotificationCompat.FLAG_BUBBLE) != 0) {
                if ((i7 & 384) == 0) {
                    i27 |= mVarA.changed(this) ? 256 : 128;
                }
                if ((i9 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i15 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i17 != 0) {
                            function7 = null;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i8 & 1024) != 0) {
                            nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                            mVar5 = mVarA;
                            i27 &= -15;
                        } else {
                            mVar5 = mVarA;
                            nfVarQ = nfVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                            mVar6 = null;
                        } else {
                            mVar6 = mVar;
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i15 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i17 != 0) {
                            function7 = null;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i8 & 1024) != 0) {
                            nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                            mVar5 = mVarA;
                            i27 &= -15;
                        } else {
                            mVar5 = mVarA;
                            nfVarQ = nfVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                            mVar6 = null;
                        } else {
                            mVar6 = mVar;
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                        }
                    }
                    mVar5.H();
                    if (w.P()) {
                        w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                    }
                    if (mVar6 == null) {
                        mVar5.s(1923851092);
                        objN6 = mVar5.N();
                        if (objN6 == m.INSTANCE.a()) {
                            objN6 = l.a();
                            mVar5.G(objN6);
                        }
                        mVar7 = (f0.m) objN6;
                        mVar5.q();
                    } else {
                        mVar5.s(1586079715);
                        mVar5.q();
                        mVar7 = mVar6;
                    }
                    zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                    objN = mVar5.N();
                    companion = m.INSTANCE;
                    f0.m mVar118 = mVar7;
                    if (objN == companion.a()) {
                        objN = new k();
                        mVar5.G(objN);
                    }
                    k kVar11 = (k) objN;
                    iVar = (i) mVar5.l(g1.g());
                    a2.Companion companion12 = a2.INSTANCE;
                    Function2<? super m, ? super Integer, Unit> function11114 = function13;
                    strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                    Function2<? super m, ? super Integer, Unit> function11115 = function11;
                    strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                    jH = ((TextStyle) mVar5.l(jg.q())).h();
                    if (jH == 16) {
                        jH = nfVar3.p(z10, false, zBooleanValue);
                    }
                    long j16 = jH;
                    e eVar14 = eVar3;
                    e eVarA111 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar11);
                    boolean z117 = z10;
                    if ((57344 & i9) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objN2 = mVar5.N();
                    if (z11) {
                        objN2 = new Function1() { // from class: i1.mb
                            public final Object invoke(Object obj) {
                                return qb.f(function3, (g2.q) obj);
                            }
                        };
                        mVar5.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.mb
                            public final Object invoke(Object obj) {
                                return qb.f(function3, (g2.q) obj);
                            }
                        };
                        mVar5.G(objN2);
                    }
                    e eVarA112 = androidx.compose.ui.focus.b.a(eVarA111, (Function1) objN2);
                    boolean zChanged12 = mVar5.changed(strB);
                    if ((i9 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z12 | zChanged12 | mVar5.changed(strB2);
                    objN3 = mVar5.N();
                    if (zChanged) {
                        objN3 = new Function1() { // from class: i1.nb
                            public final Object invoke(Object obj) {
                                return qb.g(strB, z5, strB2, (g0) obj);
                            }
                        };
                        mVar5.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: i1.nb
                            public final Object invoke(Object obj) {
                                return qb.g(strB, z5, strB2, (g0) obj);
                            }
                        };
                        mVar5.G(objN3);
                    }
                    e eVarF11 = u.f(eVarA112, false, (Function1) objN3, 1, null);
                    TextStyle textStyleK11 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j16, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                    SolidColor solidColor11 = new SolidColor(nfVar3.f(false), null);
                    KeyboardOptions keyboardOptions11 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                    if ((i9 & 896) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    i29 = i9 & 14;
                    if (i29 == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z13 | z14;
                    objN4 = mVar5.N();
                    if (z15) {
                        objN4 = new Function1() { // from class: i1.ob
                            public final Object invoke(Object obj) {
                                return qb.h(function2, str, (l2) obj);
                            }
                        };
                        mVar5.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.ob
                            public final Object invoke(Object obj) {
                                return qb.h(function2, str, (l2) obj);
                            }
                        };
                        mVar5.G(objN4);
                    }
                    m2 m2Var11 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                    int i31110 = i9;
                    nf nfVar14 = nfVar3;
                    Function2<? super m, ? super Integer, Unit> function11116 = function7;
                    v1.b bVarE11 = v.e(-813926844, true, new a(str, z117, mVar118, function11116, function11115, function11114, nfVar14, zBooleanValue), mVar5, 54);
                    int i31111 = i29 | 102236160 | (i31110 & 112);
                    int i31112 = i31110 >> 9;
                    m mVar119 = mVar5;
                    s.h(str, function1, eVarF11, z117, false, textStyleK11, keyboardOptions11, m2Var11, true, 0, 0, null, null, mVar118, solidColor11, bVarE11, mVar119, i31111 | (i31112 & 7168), 196608, 7696);
                    mVar3 = mVar119;
                    if (z5) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    Boolean boolValueOf11 = Boolean.valueOf(z5);
                    zT = mVar3.t(z16) | mVar3.P(iVar);
                    objN5 = mVar3.N();
                    if (zT) {
                        objN5 = new b(z16, iVar, null);
                        mVar3.G(objN5);
                    } else {
                        objN5 = new b(z16, iVar, null);
                        mVar3.G(objN5);
                    }
                    p008n1.Function0.g(boolValueOf11, (Function2) objN5, mVar3, i31112 & 14);
                    if (w.P()) {
                        w.X();
                    }
                    z8 = z117;
                    mVar4 = mVar6;
                    eVar2 = eVar14;
                    nfVar2 = nfVar14;
                    function10 = function11116;
                    function8 = function11115;
                    function9 = function11114;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    eVar2 = eVar;
                    function8 = function5;
                    function9 = function6;
                    nfVar2 = nfVar;
                    mVar4 = mVar;
                    function10 = function7;
                    z8 = z6;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.pb
                        public final Object invoke(Object obj, Object obj2) {
                            return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i27 |= 384;
            if ((i9 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (mVarA.e(z7, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i15 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i17 != 0) {
                        function7 = null;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i8 & 1024) != 0) {
                        nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                        mVar5 = mVarA;
                        i27 &= -15;
                    } else {
                        mVar5 = mVarA;
                        nfVarQ = nfVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                        mVar6 = null;
                    } else {
                        mVar6 = mVar;
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                    }
                } else {
                    if (i13 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i15 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i17 != 0) {
                        function7 = null;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i8 & 1024) != 0) {
                        nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                        mVar5 = mVarA;
                        i27 &= -15;
                    } else {
                        mVar5 = mVarA;
                        nfVarQ = nfVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                        mVar6 = null;
                    } else {
                        mVar6 = mVar;
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                    }
                }
                mVar5.H();
                if (w.P()) {
                    w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                }
                if (mVar6 == null) {
                    mVar5.s(1923851092);
                    objN6 = mVar5.N();
                    if (objN6 == m.INSTANCE.a()) {
                        objN6 = l.a();
                        mVar5.G(objN6);
                    }
                    mVar7 = (f0.m) objN6;
                    mVar5.q();
                } else {
                    mVar5.s(1586079715);
                    mVar5.q();
                    mVar7 = mVar6;
                }
                zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                objN = mVar5.N();
                companion = m.INSTANCE;
                f0.m mVar1110 = mVar7;
                if (objN == companion.a()) {
                    objN = new k();
                    mVar5.G(objN);
                }
                k kVar12 = (k) objN;
                iVar = (i) mVar5.l(g1.g());
                a2.Companion companion13 = a2.INSTANCE;
                Function2<? super m, ? super Integer, Unit> function11117 = function13;
                strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                Function2<? super m, ? super Integer, Unit> function11118 = function11;
                strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                jH = ((TextStyle) mVar5.l(jg.q())).h();
                if (jH == 16) {
                    jH = nfVar3.p(z10, false, zBooleanValue);
                }
                long j17 = jH;
                e eVar15 = eVar3;
                e eVarA113 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar12);
                boolean z118 = z10;
                if ((57344 & i9) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objN2 = mVar5.N();
                if (z11) {
                    objN2 = new Function1() { // from class: i1.mb
                        public final Object invoke(Object obj) {
                            return qb.f(function3, (g2.q) obj);
                        }
                    };
                    mVar5.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: i1.mb
                        public final Object invoke(Object obj) {
                            return qb.f(function3, (g2.q) obj);
                        }
                    };
                    mVar5.G(objN2);
                }
                e eVarA114 = androidx.compose.ui.focus.b.a(eVarA113, (Function1) objN2);
                boolean zChanged13 = mVar5.changed(strB);
                if ((i9 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zChanged = z12 | zChanged13 | mVar5.changed(strB2);
                objN3 = mVar5.N();
                if (zChanged) {
                    objN3 = new Function1() { // from class: i1.nb
                        public final Object invoke(Object obj) {
                            return qb.g(strB, z5, strB2, (g0) obj);
                        }
                    };
                    mVar5.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: i1.nb
                        public final Object invoke(Object obj) {
                            return qb.g(strB, z5, strB2, (g0) obj);
                        }
                    };
                    mVar5.G(objN3);
                }
                e eVarF12 = u.f(eVarA114, false, (Function1) objN3, 1, null);
                TextStyle textStyleK12 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j17, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                SolidColor solidColor12 = new SolidColor(nfVar3.f(false), null);
                KeyboardOptions keyboardOptions12 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                if ((i9 & 896) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                i29 = i9 & 14;
                if (i29 == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z13 | z14;
                objN4 = mVar5.N();
                if (z15) {
                    objN4 = new Function1() { // from class: i1.ob
                        public final Object invoke(Object obj) {
                            return qb.h(function2, str, (l2) obj);
                        }
                    };
                    mVar5.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: i1.ob
                        public final Object invoke(Object obj) {
                            return qb.h(function2, str, (l2) obj);
                        }
                    };
                    mVar5.G(objN4);
                }
                m2 m2Var12 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                int i31113 = i9;
                nf nfVar15 = nfVar3;
                Function2<? super m, ? super Integer, Unit> function11119 = function7;
                v1.b bVarE12 = v.e(-813926844, true, new a(str, z118, mVar1110, function11119, function11118, function11117, nfVar15, zBooleanValue), mVar5, 54);
                int i31114 = i29 | 102236160 | (i31113 & 112);
                int i31115 = i31113 >> 9;
                m mVar1111 = mVar5;
                s.h(str, function1, eVarF12, z118, false, textStyleK12, keyboardOptions12, m2Var12, true, 0, 0, null, null, mVar1110, solidColor12, bVarE12, mVar1111, i31114 | (i31115 & 7168), 196608, 7696);
                mVar3 = mVar1111;
                if (z5) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                Boolean boolValueOf12 = Boolean.valueOf(z5);
                zT = mVar3.t(z16) | mVar3.P(iVar);
                objN5 = mVar3.N();
                if (zT) {
                    objN5 = new b(z16, iVar, null);
                    mVar3.G(objN5);
                } else {
                    objN5 = new b(z16, iVar, null);
                    mVar3.G(objN5);
                }
                p008n1.Function0.g(boolValueOf12, (Function2) objN5, mVar3, i31115 & 14);
                if (w.P()) {
                    w.X();
                }
                z8 = z118;
                mVar4 = mVar6;
                eVar2 = eVar15;
                nfVar2 = nfVar15;
                function10 = function11119;
                function8 = function11118;
                function9 = function11117;
            } else {
                mVar3 = mVarA;
                mVar3.n();
                eVar2 = eVar;
                function8 = function5;
                function9 = function6;
                nfVar2 = nfVar;
                mVar4 = mVar;
                function10 = function7;
                z8 = z6;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.pb
                    public final Object invoke(Object obj, Object obj2) {
                        return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 100663296;
        i21 = i8 & 512;
        if (i21 != 0) {
            if ((i6 & 805306368) == 0) {
                if (mVarA.P(function6)) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i9 |= i22;
            }
            if ((i7 & 6) == 0) {
                i23 = i7 | (((i8 & 1024) == 0 || !mVarA.changed(nfVar)) ? 2 : 4);
            } else {
                i23 = i7;
            }
            i24 = i8 & 2048;
            if (i24 != 0) {
                i23 |= 48;
                i25 = i24;
            } else {
                i25 = i24;
                if ((i7 & 48) == 0) {
                    if (mVarA.changed(mVar)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
            }
            i27 = i23;
            if ((i8 & NotificationCompat.FLAG_BUBBLE) != 0) {
                if ((i7 & 384) == 0) {
                    i27 |= mVarA.changed(this) ? 256 : 128;
                }
                if ((i9 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (mVarA.e(z7, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i15 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i17 != 0) {
                            function7 = null;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i8 & 1024) != 0) {
                            nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                            mVar5 = mVarA;
                            i27 &= -15;
                        } else {
                            mVar5 = mVarA;
                            nfVarQ = nfVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                            mVar6 = null;
                        } else {
                            mVar6 = mVar;
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                        }
                    } else {
                        if (i13 != 0) {
                            eVar3 = e.INSTANCE;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i15 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (i17 != 0) {
                            function7 = null;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i8 & 1024) != 0) {
                            nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                            mVar5 = mVarA;
                            i27 &= -15;
                        } else {
                            mVar5 = mVarA;
                            nfVarQ = nfVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                            mVar6 = null;
                        } else {
                            mVar6 = mVar;
                            i28 = i27;
                            nfVar3 = nfVarQ;
                            z10 = z9;
                            function13 = function12;
                        }
                    }
                    mVar5.H();
                    if (w.P()) {
                        w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                    }
                    if (mVar6 == null) {
                        mVar5.s(1923851092);
                        objN6 = mVar5.N();
                        if (objN6 == m.INSTANCE.a()) {
                            objN6 = l.a();
                            mVar5.G(objN6);
                        }
                        mVar7 = (f0.m) objN6;
                        mVar5.q();
                    } else {
                        mVar5.s(1586079715);
                        mVar5.q();
                        mVar7 = mVar6;
                    }
                    zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                    objN = mVar5.N();
                    companion = m.INSTANCE;
                    f0.m mVar1112 = mVar7;
                    if (objN == companion.a()) {
                        objN = new k();
                        mVar5.G(objN);
                    }
                    k kVar13 = (k) objN;
                    iVar = (i) mVar5.l(g1.g());
                    a2.Companion companion14 = a2.INSTANCE;
                    Function2<? super m, ? super Integer, Unit> function111110 = function13;
                    strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                    Function2<? super m, ? super Integer, Unit> function111111 = function11;
                    strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                    jH = ((TextStyle) mVar5.l(jg.q())).h();
                    if (jH == 16) {
                        jH = nfVar3.p(z10, false, zBooleanValue);
                    }
                    long j18 = jH;
                    e eVar16 = eVar3;
                    e eVarA115 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar13);
                    boolean z119 = z10;
                    if ((57344 & i9) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objN2 = mVar5.N();
                    if (z11) {
                        objN2 = new Function1() { // from class: i1.mb
                            public final Object invoke(Object obj) {
                                return qb.f(function3, (g2.q) obj);
                            }
                        };
                        mVar5.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: i1.mb
                            public final Object invoke(Object obj) {
                                return qb.f(function3, (g2.q) obj);
                            }
                        };
                        mVar5.G(objN2);
                    }
                    e eVarA116 = androidx.compose.ui.focus.b.a(eVarA115, (Function1) objN2);
                    boolean zChanged14 = mVar5.changed(strB);
                    if ((i9 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zChanged = z12 | zChanged14 | mVar5.changed(strB2);
                    objN3 = mVar5.N();
                    if (zChanged) {
                        objN3 = new Function1() { // from class: i1.nb
                            public final Object invoke(Object obj) {
                                return qb.g(strB, z5, strB2, (g0) obj);
                            }
                        };
                        mVar5.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: i1.nb
                            public final Object invoke(Object obj) {
                                return qb.g(strB, z5, strB2, (g0) obj);
                            }
                        };
                        mVar5.G(objN3);
                    }
                    e eVarF13 = u.f(eVarA116, false, (Function1) objN3, 1, null);
                    TextStyle textStyleK13 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j18, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                    SolidColor solidColor13 = new SolidColor(nfVar3.f(false), null);
                    KeyboardOptions keyboardOptions13 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                    if ((i9 & 896) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    i29 = i9 & 14;
                    if (i29 == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z13 | z14;
                    objN4 = mVar5.N();
                    if (z15) {
                        objN4 = new Function1() { // from class: i1.ob
                            public final Object invoke(Object obj) {
                                return qb.h(function2, str, (l2) obj);
                            }
                        };
                        mVar5.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: i1.ob
                            public final Object invoke(Object obj) {
                                return qb.h(function2, str, (l2) obj);
                            }
                        };
                        mVar5.G(objN4);
                    }
                    m2 m2Var13 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                    int i31116 = i9;
                    nf nfVar16 = nfVar3;
                    Function2<? super m, ? super Integer, Unit> function111112 = function7;
                    v1.b bVarE13 = v.e(-813926844, true, new a(str, z119, mVar1112, function111112, function111111, function111110, nfVar16, zBooleanValue), mVar5, 54);
                    int i31117 = i29 | 102236160 | (i31116 & 112);
                    int i31118 = i31116 >> 9;
                    m mVar1113 = mVar5;
                    s.h(str, function1, eVarF13, z119, false, textStyleK13, keyboardOptions13, m2Var13, true, 0, 0, null, null, mVar1112, solidColor13, bVarE13, mVar1113, i31117 | (i31118 & 7168), 196608, 7696);
                    mVar3 = mVar1113;
                    if (z5) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    Boolean boolValueOf13 = Boolean.valueOf(z5);
                    zT = mVar3.t(z16) | mVar3.P(iVar);
                    objN5 = mVar3.N();
                    if (zT) {
                        objN5 = new b(z16, iVar, null);
                        mVar3.G(objN5);
                    } else {
                        objN5 = new b(z16, iVar, null);
                        mVar3.G(objN5);
                    }
                    p008n1.Function0.g(boolValueOf13, (Function2) objN5, mVar3, i31118 & 14);
                    if (w.P()) {
                        w.X();
                    }
                    z8 = z119;
                    mVar4 = mVar6;
                    eVar2 = eVar16;
                    nfVar2 = nfVar16;
                    function10 = function111112;
                    function8 = function111111;
                    function9 = function111110;
                } else {
                    mVar3 = mVarA;
                    mVar3.n();
                    eVar2 = eVar;
                    function8 = function5;
                    function9 = function6;
                    nfVar2 = nfVar;
                    mVar4 = mVar;
                    function10 = function7;
                    z8 = z6;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.pb
                        public final Object invoke(Object obj, Object obj2) {
                            return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i27 |= 384;
            if ((i9 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (mVarA.e(z7, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i15 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i17 != 0) {
                        function7 = null;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i8 & 1024) != 0) {
                        nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                        mVar5 = mVarA;
                        i27 &= -15;
                    } else {
                        mVar5 = mVarA;
                        nfVarQ = nfVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                        mVar6 = null;
                    } else {
                        mVar6 = mVar;
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                    }
                } else {
                    if (i13 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i15 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i17 != 0) {
                        function7 = null;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i8 & 1024) != 0) {
                        nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                        mVar5 = mVarA;
                        i27 &= -15;
                    } else {
                        mVar5 = mVarA;
                        nfVarQ = nfVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                        mVar6 = null;
                    } else {
                        mVar6 = mVar;
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                    }
                }
                mVar5.H();
                if (w.P()) {
                    w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                }
                if (mVar6 == null) {
                    mVar5.s(1923851092);
                    objN6 = mVar5.N();
                    if (objN6 == m.INSTANCE.a()) {
                        objN6 = l.a();
                        mVar5.G(objN6);
                    }
                    mVar7 = (f0.m) objN6;
                    mVar5.q();
                } else {
                    mVar5.s(1586079715);
                    mVar5.q();
                    mVar7 = mVar6;
                }
                zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                objN = mVar5.N();
                companion = m.INSTANCE;
                f0.m mVar1114 = mVar7;
                if (objN == companion.a()) {
                    objN = new k();
                    mVar5.G(objN);
                }
                k kVar14 = (k) objN;
                iVar = (i) mVar5.l(g1.g());
                a2.Companion companion15 = a2.INSTANCE;
                Function2<? super m, ? super Integer, Unit> function111113 = function13;
                strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                Function2<? super m, ? super Integer, Unit> function111114 = function11;
                strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                jH = ((TextStyle) mVar5.l(jg.q())).h();
                if (jH == 16) {
                    jH = nfVar3.p(z10, false, zBooleanValue);
                }
                long j19 = jH;
                e eVar17 = eVar3;
                e eVarA117 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar14);
                boolean z1110 = z10;
                if ((57344 & i9) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objN2 = mVar5.N();
                if (z11) {
                    objN2 = new Function1() { // from class: i1.mb
                        public final Object invoke(Object obj) {
                            return qb.f(function3, (g2.q) obj);
                        }
                    };
                    mVar5.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: i1.mb
                        public final Object invoke(Object obj) {
                            return qb.f(function3, (g2.q) obj);
                        }
                    };
                    mVar5.G(objN2);
                }
                e eVarA118 = androidx.compose.ui.focus.b.a(eVarA117, (Function1) objN2);
                boolean zChanged15 = mVar5.changed(strB);
                if ((i9 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zChanged = z12 | zChanged15 | mVar5.changed(strB2);
                objN3 = mVar5.N();
                if (zChanged) {
                    objN3 = new Function1() { // from class: i1.nb
                        public final Object invoke(Object obj) {
                            return qb.g(strB, z5, strB2, (g0) obj);
                        }
                    };
                    mVar5.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: i1.nb
                        public final Object invoke(Object obj) {
                            return qb.g(strB, z5, strB2, (g0) obj);
                        }
                    };
                    mVar5.G(objN3);
                }
                e eVarF14 = u.f(eVarA118, false, (Function1) objN3, 1, null);
                TextStyle textStyleK14 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j19, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                SolidColor solidColor14 = new SolidColor(nfVar3.f(false), null);
                KeyboardOptions keyboardOptions14 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                if ((i9 & 896) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                i29 = i9 & 14;
                if (i29 == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z13 | z14;
                objN4 = mVar5.N();
                if (z15) {
                    objN4 = new Function1() { // from class: i1.ob
                        public final Object invoke(Object obj) {
                            return qb.h(function2, str, (l2) obj);
                        }
                    };
                    mVar5.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: i1.ob
                        public final Object invoke(Object obj) {
                            return qb.h(function2, str, (l2) obj);
                        }
                    };
                    mVar5.G(objN4);
                }
                m2 m2Var14 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                int i31119 = i9;
                nf nfVar17 = nfVar3;
                Function2<? super m, ? super Integer, Unit> function111115 = function7;
                v1.b bVarE14 = v.e(-813926844, true, new a(str, z1110, mVar1114, function111115, function111114, function111113, nfVar17, zBooleanValue), mVar5, 54);
                int i311110 = i29 | 102236160 | (i31119 & 112);
                int i311111 = i31119 >> 9;
                m mVar1115 = mVar5;
                s.h(str, function1, eVarF14, z1110, false, textStyleK14, keyboardOptions14, m2Var14, true, 0, 0, null, null, mVar1114, solidColor14, bVarE14, mVar1115, i311110 | (i311111 & 7168), 196608, 7696);
                mVar3 = mVar1115;
                if (z5) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                Boolean boolValueOf14 = Boolean.valueOf(z5);
                zT = mVar3.t(z16) | mVar3.P(iVar);
                objN5 = mVar3.N();
                if (zT) {
                    objN5 = new b(z16, iVar, null);
                    mVar3.G(objN5);
                } else {
                    objN5 = new b(z16, iVar, null);
                    mVar3.G(objN5);
                }
                p008n1.Function0.g(boolValueOf14, (Function2) objN5, mVar3, i311111 & 14);
                if (w.P()) {
                    w.X();
                }
                z8 = z1110;
                mVar4 = mVar6;
                eVar2 = eVar17;
                nfVar2 = nfVar17;
                function10 = function111115;
                function8 = function111114;
                function9 = function111113;
            } else {
                mVar3 = mVarA;
                mVar3.n();
                eVar2 = eVar;
                function8 = function5;
                function9 = function6;
                nfVar2 = nfVar;
                mVar4 = mVar;
                function10 = function7;
                z8 = z6;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.pb
                    public final Object invoke(Object obj, Object obj2) {
                        return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        if ((i7 & 6) == 0) {
            i23 = i7 | (((i8 & 1024) == 0 || !mVarA.changed(nfVar)) ? 2 : 4);
        } else {
            i23 = i7;
        }
        i24 = i8 & 2048;
        if (i24 != 0) {
            i23 |= 48;
            i25 = i24;
        } else {
            i25 = i24;
            if ((i7 & 48) == 0) {
                if (mVarA.changed(mVar)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i23 |= i26;
            }
        }
        i27 = i23;
        if ((i8 & NotificationCompat.FLAG_BUBBLE) != 0) {
            if ((i7 & 384) == 0) {
                i27 |= mVarA.changed(this) ? 256 : 128;
            }
            if ((i9 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (mVarA.e(z7, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i15 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i17 != 0) {
                        function7 = null;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i8 & 1024) != 0) {
                        nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                        mVar5 = mVarA;
                        i27 &= -15;
                    } else {
                        mVar5 = mVarA;
                        nfVarQ = nfVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                        mVar6 = null;
                    } else {
                        mVar6 = mVar;
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                    }
                } else {
                    if (i13 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i15 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (i17 != 0) {
                        function7 = null;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i8 & 1024) != 0) {
                        nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                        mVar5 = mVarA;
                        i27 &= -15;
                    } else {
                        mVar5 = mVarA;
                        nfVarQ = nfVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                        mVar6 = null;
                    } else {
                        mVar6 = mVar;
                        i28 = i27;
                        nfVar3 = nfVarQ;
                        z10 = z9;
                        function13 = function12;
                    }
                }
                mVar5.H();
                if (w.P()) {
                    w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                }
                if (mVar6 == null) {
                    mVar5.s(1923851092);
                    objN6 = mVar5.N();
                    if (objN6 == m.INSTANCE.a()) {
                        objN6 = l.a();
                        mVar5.G(objN6);
                    }
                    mVar7 = (f0.m) objN6;
                    mVar5.q();
                } else {
                    mVar5.s(1586079715);
                    mVar5.q();
                    mVar7 = mVar6;
                }
                zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
                objN = mVar5.N();
                companion = m.INSTANCE;
                f0.m mVar1116 = mVar7;
                if (objN == companion.a()) {
                    objN = new k();
                    mVar5.G(objN);
                }
                k kVar15 = (k) objN;
                iVar = (i) mVar5.l(g1.g());
                a2.Companion companion16 = a2.INSTANCE;
                Function2<? super m, ? super Integer, Unit> function111116 = function13;
                strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
                Function2<? super m, ? super Integer, Unit> function111117 = function11;
                strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
                jH = ((TextStyle) mVar5.l(jg.q())).h();
                if (jH == 16) {
                    jH = nfVar3.p(z10, false, zBooleanValue);
                }
                long j110 = jH;
                e eVar18 = eVar3;
                e eVarA119 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar15);
                boolean z1111 = z10;
                if ((57344 & i9) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objN2 = mVar5.N();
                if (z11) {
                    objN2 = new Function1() { // from class: i1.mb
                        public final Object invoke(Object obj) {
                            return qb.f(function3, (g2.q) obj);
                        }
                    };
                    mVar5.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: i1.mb
                        public final Object invoke(Object obj) {
                            return qb.f(function3, (g2.q) obj);
                        }
                    };
                    mVar5.G(objN2);
                }
                e eVarA1110 = androidx.compose.ui.focus.b.a(eVarA119, (Function1) objN2);
                boolean zChanged16 = mVar5.changed(strB);
                if ((i9 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zChanged = z12 | zChanged16 | mVar5.changed(strB2);
                objN3 = mVar5.N();
                if (zChanged) {
                    objN3 = new Function1() { // from class: i1.nb
                        public final Object invoke(Object obj) {
                            return qb.g(strB, z5, strB2, (g0) obj);
                        }
                    };
                    mVar5.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: i1.nb
                        public final Object invoke(Object obj) {
                            return qb.g(strB, z5, strB2, (g0) obj);
                        }
                    };
                    mVar5.G(objN3);
                }
                e eVarF15 = u.f(eVarA1110, false, (Function1) objN3, 1, null);
                TextStyle textStyleK15 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j110, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                SolidColor solidColor15 = new SolidColor(nfVar3.f(false), null);
                KeyboardOptions keyboardOptions15 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
                if ((i9 & 896) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                i29 = i9 & 14;
                if (i29 == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z13 | z14;
                objN4 = mVar5.N();
                if (z15) {
                    objN4 = new Function1() { // from class: i1.ob
                        public final Object invoke(Object obj) {
                            return qb.h(function2, str, (l2) obj);
                        }
                    };
                    mVar5.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: i1.ob
                        public final Object invoke(Object obj) {
                            return qb.h(function2, str, (l2) obj);
                        }
                    };
                    mVar5.G(objN4);
                }
                m2 m2Var15 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
                int i311112 = i9;
                nf nfVar18 = nfVar3;
                Function2<? super m, ? super Integer, Unit> function111118 = function7;
                v1.b bVarE15 = v.e(-813926844, true, new a(str, z1111, mVar1116, function111118, function111117, function111116, nfVar18, zBooleanValue), mVar5, 54);
                int i311113 = i29 | 102236160 | (i311112 & 112);
                int i311114 = i311112 >> 9;
                m mVar1117 = mVar5;
                s.h(str, function1, eVarF15, z1111, false, textStyleK15, keyboardOptions15, m2Var15, true, 0, 0, null, null, mVar1116, solidColor15, bVarE15, mVar1117, i311113 | (i311114 & 7168), 196608, 7696);
                mVar3 = mVar1117;
                if (z5) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                Boolean boolValueOf15 = Boolean.valueOf(z5);
                zT = mVar3.t(z16) | mVar3.P(iVar);
                objN5 = mVar3.N();
                if (zT) {
                    objN5 = new b(z16, iVar, null);
                    mVar3.G(objN5);
                } else {
                    objN5 = new b(z16, iVar, null);
                    mVar3.G(objN5);
                }
                p008n1.Function0.g(boolValueOf15, (Function2) objN5, mVar3, i311114 & 14);
                if (w.P()) {
                    w.X();
                }
                z8 = z1111;
                mVar4 = mVar6;
                eVar2 = eVar18;
                nfVar2 = nfVar18;
                function10 = function111118;
                function8 = function111117;
                function9 = function111116;
            } else {
                mVar3 = mVarA;
                mVar3.n();
                eVar2 = eVar;
                function8 = function5;
                function9 = function6;
                nfVar2 = nfVar;
                mVar4 = mVar;
                function10 = function7;
                z8 = z6;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.pb
                    public final Object invoke(Object obj, Object obj2) {
                        return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i27 |= 384;
        if ((i9 & 306783379) == 306783378) {
            z7 = true;
        } else {
            z7 = true;
        }
        if (mVarA.e(z7, i9 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i13 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar;
                }
                if (i15 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (i17 != 0) {
                    function7 = null;
                }
                if (i19 != 0) {
                    function11 = null;
                } else {
                    function11 = function5;
                }
                if (i21 != 0) {
                    function12 = null;
                } else {
                    function12 = function6;
                }
                if ((i8 & 1024) != 0) {
                    nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                    mVar5 = mVarA;
                    i27 &= -15;
                } else {
                    mVar5 = mVarA;
                    nfVarQ = nfVar;
                }
                if (i25 != 0) {
                    i28 = i27;
                    nfVar3 = nfVarQ;
                    z10 = z9;
                    function13 = function12;
                    mVar6 = null;
                } else {
                    mVar6 = mVar;
                    i28 = i27;
                    nfVar3 = nfVarQ;
                    z10 = z9;
                    function13 = function12;
                }
            } else {
                if (i13 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar;
                }
                if (i15 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (i17 != 0) {
                    function7 = null;
                }
                if (i19 != 0) {
                    function11 = null;
                } else {
                    function11 = function5;
                }
                if (i21 != 0) {
                    function12 = null;
                } else {
                    function12 = function6;
                }
                if ((i8 & 1024) != 0) {
                    nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, (i27 << 3) & 7168, 8388607);
                    mVar5 = mVarA;
                    i27 &= -15;
                } else {
                    mVar5 = mVarA;
                    nfVarQ = nfVar;
                }
                if (i25 != 0) {
                    i28 = i27;
                    nfVar3 = nfVarQ;
                    z10 = z9;
                    function13 = function12;
                    mVar6 = null;
                } else {
                    mVar6 = mVar;
                    i28 = i27;
                    nfVar3 = nfVarQ;
                    z10 = z9;
                    function13 = function12;
                }
            }
            mVar5.H();
            if (w.P()) {
                w.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
            }
            if (mVar6 == null) {
                mVar5.s(1923851092);
                objN6 = mVar5.N();
                if (objN6 == m.INSTANCE.a()) {
                    objN6 = l.a();
                    mVar5.G(objN6);
                }
                mVar7 = (f0.m) objN6;
                mVar5.q();
            } else {
                mVar5.s(1586079715);
                mVar5.q();
                mVar7 = mVar6;
            }
            zBooleanValue = f.a(mVar7, mVar5, 0).getValue().booleanValue();
            objN = mVar5.N();
            companion = m.INSTANCE;
            f0.m mVar1118 = mVar7;
            if (objN == companion.a()) {
                objN = new k();
                mVar5.G(objN);
            }
            k kVar16 = (k) objN;
            iVar = (i) mVar5.l(g1.g());
            a2.Companion companion17 = a2.INSTANCE;
            Function2<? super m, ? super Integer, Unit> function111119 = function13;
            strB = b2.b(a2.a(wa.m3c_search_bar_search), mVar5, 0);
            Function2<? super m, ? super Integer, Unit> function1111110 = function11;
            strB2 = b2.b(a2.a(wa.m3c_suggestions_available), mVar5, 0);
            jH = ((TextStyle) mVar5.l(jg.q())).h();
            if (jH == 16) {
                jH = nfVar3.p(z10, false, zBooleanValue);
            }
            long j111 = jH;
            e eVar19 = eVar3;
            e eVarA1111 = androidx.compose.ui.focus.l.a(i3.v(eVar3, C0312yb.G(), InputFieldHeight, C0312yb.f15213f, 0.0f, 8, null), kVar16);
            boolean z1112 = z10;
            if ((57344 & i9) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            objN2 = mVar5.N();
            if (z11) {
                objN2 = new Function1() { // from class: i1.mb
                    public final Object invoke(Object obj) {
                        return qb.f(function3, (g2.q) obj);
                    }
                };
                mVar5.G(objN2);
            } else {
                objN2 = new Function1() { // from class: i1.mb
                    public final Object invoke(Object obj) {
                        return qb.f(function3, (g2.q) obj);
                    }
                };
                mVar5.G(objN2);
            }
            e eVarA1112 = androidx.compose.ui.focus.b.a(eVarA1111, (Function1) objN2);
            boolean zChanged17 = mVar5.changed(strB);
            if ((i9 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            zChanged = z12 | zChanged17 | mVar5.changed(strB2);
            objN3 = mVar5.N();
            if (zChanged) {
                objN3 = new Function1() { // from class: i1.nb
                    public final Object invoke(Object obj) {
                        return qb.g(strB, z5, strB2, (g0) obj);
                    }
                };
                mVar5.G(objN3);
            } else {
                objN3 = new Function1() { // from class: i1.nb
                    public final Object invoke(Object obj) {
                        return qb.g(strB, z5, strB2, (g0) obj);
                    }
                };
                mVar5.G(objN3);
            }
            e eVarF16 = u.f(eVarA1112, false, (Function1) objN3, 1, null);
            TextStyle textStyleK16 = ((TextStyle) mVar5.l(jg.q())).K(new TextStyle(j111, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
            SolidColor solidColor16 = new SolidColor(nfVar3.f(false), null);
            KeyboardOptions keyboardOptions16 = new KeyboardOptions(0, null, 0, o3.t.INSTANCE.g(), null, null, null, 119, null);
            if ((i9 & 896) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            i29 = i9 & 14;
            if (i29 == 4) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z13 | z14;
            objN4 = mVar5.N();
            if (z15) {
                objN4 = new Function1() { // from class: i1.ob
                    public final Object invoke(Object obj) {
                        return qb.h(function2, str, (l2) obj);
                    }
                };
                mVar5.G(objN4);
            } else {
                objN4 = new Function1() { // from class: i1.ob
                    public final Object invoke(Object obj) {
                        return qb.h(function2, str, (l2) obj);
                    }
                };
                mVar5.G(objN4);
            }
            m2 m2Var16 = new m2(null, null, null, null, (Function1) objN4, null, 47, null);
            int i311115 = i9;
            nf nfVar19 = nfVar3;
            Function2<? super m, ? super Integer, Unit> function1111111 = function7;
            v1.b bVarE16 = v.e(-813926844, true, new a(str, z1112, mVar1118, function1111111, function1111110, function111119, nfVar19, zBooleanValue), mVar5, 54);
            int i311116 = i29 | 102236160 | (i311115 & 112);
            int i311117 = i311115 >> 9;
            m mVar1119 = mVar5;
            s.h(str, function1, eVarF16, z1112, false, textStyleK16, keyboardOptions16, m2Var16, true, 0, 0, null, null, mVar1118, solidColor16, bVarE16, mVar1119, i311116 | (i311117 & 7168), 196608, 7696);
            mVar3 = mVar1119;
            if (z5) {
                z16 = false;
            } else {
                z16 = false;
            }
            Boolean boolValueOf16 = Boolean.valueOf(z5);
            zT = mVar3.t(z16) | mVar3.P(iVar);
            objN5 = mVar3.N();
            if (zT) {
                objN5 = new b(z16, iVar, null);
                mVar3.G(objN5);
            } else {
                objN5 = new b(z16, iVar, null);
                mVar3.G(objN5);
            }
            p008n1.Function0.g(boolValueOf16, (Function2) objN5, mVar3, i311117 & 14);
            if (w.P()) {
                w.X();
            }
            z8 = z1112;
            mVar4 = mVar6;
            eVar2 = eVar19;
            nfVar2 = nfVar19;
            function10 = function1111111;
            function8 = function1111110;
            function9 = function111119;
        } else {
            mVar3 = mVarA;
            mVar3.n();
            eVar2 = eVar;
            function8 = function5;
            function9 = function6;
            nfVar2 = nfVar;
            mVar4 = mVar;
            function10 = function7;
            z8 = z6;
        }
        w3VarC = mVar3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.pb
                public final Object invoke(Object obj, Object obj2) {
                    return qb.i(this.f13994a, str, function1, function2, z5, function3, eVar2, z8, function10, function8, function9, nfVar2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final lb j(long j6, long j7, @Nullable nf nfVar, @Nullable m mVar, int i6, int i7) {
        nf nfVarQ;
        long jN = (i7 & 1) != 0 ? h2.n(k0.f17829a.a(), mVar, 6) : j6;
        long jN2 = (i7 & 2) != 0 ? h2.n(l0.f17871a.a(), mVar, 6) : j7;
        if ((i7 & 4) != 0) {
            nfVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, jN, jN, jN, mVar, 0, 0, (i6 & 14) | ((i6 << 3) & 112) | ((i6 << 6) & 896) | (i6 & 7168), 1048575);
        } else {
            nfVarQ = nfVar;
        }
        if (w.P()) {
            w.Y(701925149, i6, -1, "androidx.compose.material3.SearchBarDefaults.colors (SearchBar.kt:1137)");
        }
        lb lbVar = new lb(jN, jN2, nfVarQ, null);
        if (w.P()) {
            w.X();
        }
        return lbVar;
    }

    @JvmName(name = "getFullScreenShape")
    @NotNull
    public final x1 k(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-2009956471, i6, -1, "androidx.compose.material3.SearchBarDefaults.<get-fullScreenShape> (SearchBar.kt:1043)");
        }
        x1 x1VarI = vc.i(l0.f17871a.b(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return x1VarI;
    }

    public final float l() {
        return InputFieldHeight;
    }

    @JvmName(name = "getInputFieldShape")
    @NotNull
    public final x1 m(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1770571533, i6, -1, "androidx.compose.material3.SearchBarDefaults.<get-inputFieldShape> (SearchBar.kt:1039)");
        }
        x1 x1VarI = vc.i(k0.f17829a.c(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return x1VarI;
    }

    public final float n() {
        return ShadowElevation;
    }

    public final float o() {
        return TonalElevation;
    }

    @JvmName(name = "getWindowInsets")
    @NotNull
    public final u3 p(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1795925906, i6, -1, "androidx.compose.material3.SearchBarDefaults.<get-windowInsets> (SearchBar.kt:1053)");
        }
        u3 u3VarA = c2.a(u3.INSTANCE, mVar, 6);
        b4.Companion companion = b4.INSTANCE;
        u3 u3VarI = x3.i(u3VarA, b4.l(companion.f(), companion.g()));
        if (w.P()) {
            w.X();
        }
        return u3VarI;
    }

    @NotNull
    public final nf q(long j6, long j7, long j8, long j9, @Nullable SelectionColors selectionColors, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, @Nullable m mVar, int i6, int i7, int i8, int i9) {
        long jQ;
        long jQ2;
        long jQ3;
        long jQ4;
        long jQ5;
        long jQ6;
        long jN = (i9 & 1) != 0 ? h2.n(k0.f17829a.d(), mVar, 6) : j6;
        long jN2 = (i9 & 2) != 0 ? h2.n(k0.f17829a.d(), mVar, 6) : j7;
        if ((i9 & 4) != 0) {
            m1.w wVar = m1.w.f18212a;
            jQ = androidx.compose.ui.graphics.i0.q(h2.n(wVar.g(), mVar, 6), wVar.h(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jQ = j8;
        }
        long jN3 = (i9 & 8) != 0 ? h2.n(m1.w.f18212a.b(), mVar, 6) : j9;
        SelectionColors selectionColors2 = (i9 & 16) != 0 ? (SelectionColors) mVar.l(q2.c()) : selectionColors;
        long jN4 = (i9 & 32) != 0 ? h2.n(k0.f17829a.e(), mVar, 6) : j10;
        long jN5 = (i9 & 64) != 0 ? h2.n(k0.f17829a.e(), mVar, 6) : j11;
        if ((i9 & 128) != 0) {
            m1.w wVar2 = m1.w.f18212a;
            jQ2 = androidx.compose.ui.graphics.i0.q(h2.n(wVar2.k(), mVar, 6), wVar2.l(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jQ2 = j12;
        }
        long jN6 = (i9 & 256) != 0 ? h2.n(k0.f17829a.g(), mVar, 6) : j13;
        long jN7 = (i9 & 512) != 0 ? h2.n(k0.f17829a.g(), mVar, 6) : j14;
        if ((i9 & 1024) != 0) {
            m1.w wVar3 = m1.w.f18212a;
            jQ3 = androidx.compose.ui.graphics.i0.q(h2.n(wVar3.o(), mVar, 6), wVar3.p(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jQ3 = j15;
        }
        long jN8 = (i9 & 2048) != 0 ? h2.n(k0.f17829a.f(), mVar, 6) : j16;
        long jN9 = (i9 & NotificationCompat.FLAG_BUBBLE) != 0 ? h2.n(k0.f17829a.f(), mVar, 6) : j17;
        if ((i9 & 8192) != 0) {
            m1.w wVar4 = m1.w.f18212a;
            jQ4 = androidx.compose.ui.graphics.i0.q(h2.n(wVar4.g(), mVar, 6), wVar4.h(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jQ4 = j18;
        }
        long jN10 = (i9 & 16384) != 0 ? h2.n(m1.w.f18212a.F(), mVar, 6) : j19;
        long jN11 = (32768 & i9) != 0 ? h2.n(m1.w.f18212a.F(), mVar, 6) : j20;
        if ((65536 & i9) != 0) {
            m1.w wVar5 = m1.w.f18212a;
            jQ5 = androidx.compose.ui.graphics.i0.q(h2.n(wVar5.F(), mVar, 6), wVar5.h(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jQ5 = j21;
        }
        long jN12 = (131072 & i9) != 0 ? h2.n(m1.w.f18212a.G(), mVar, 6) : j22;
        long jN13 = (262144 & i9) != 0 ? h2.n(m1.w.f18212a.G(), mVar, 6) : j23;
        if ((524288 & i9) != 0) {
            m1.w wVar6 = m1.w.f18212a;
            jQ6 = androidx.compose.ui.graphics.i0.q(h2.n(wVar6.G(), mVar, 6), wVar6.h(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jQ6 = j24;
        }
        long jN14 = (1048576 & i9) != 0 ? h2.n(k0.f17829a.a(), mVar, 6) : j25;
        long jN15 = (2097152 & i9) != 0 ? h2.n(k0.f17829a.a(), mVar, 6) : j26;
        long jN16 = (i9 & 4194304) != 0 ? h2.n(k0.f17829a.a(), mVar, 6) : j27;
        if (w.P()) {
            w.Y(-2000124979, i6, i7, "androidx.compose.material3.SearchBarDefaults.inputFieldColors (SearchBar.kt:1220)");
        }
        int i10 = i8 << 12;
        int i11 = i7 << 3;
        int i12 = i7 << 18;
        int i13 = i7 >> 24;
        long j28 = jN2;
        nf nfVarH = qf.f14129a.h(jN, j28, jQ, 0L, jN14, jN15, jN16, 0L, jN3, 0L, selectionColors2, 0L, 0L, 0L, 0L, jN4, jN5, jQ2, 0L, jN6, jN7, jQ3, 0L, 0L, 0L, 0L, 0L, jN8, jN9, jQ4, 0L, 0L, 0L, 0L, 0L, jN10, jN11, jQ5, 0L, jN12, jN13, jQ6, 0L, mVar, (i6 & 1022) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016) | ((i6 << 15) & 234881024), ((i6 >> 12) & 14) | (i6 & 458752) | (i6 & 3670016) | (i6 & 29360128) | ((i6 << 3) & 1879048192), ((i6 >> 27) & 14) | (i11 & 112) | (i12 & 29360128) | (i12 & 234881024) | (i12 & 1879048192), (33488896 & i11) | ((i7 << 6) & 1879048192), (i13 & 14) | 3072 | (i13 & 112), 1204058760, 2191);
        if (w.P()) {
            w.X();
        }
        return nfVarH;
    }
}

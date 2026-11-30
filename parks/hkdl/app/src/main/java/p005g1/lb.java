package p005g1;

import a1.SelectionColors;
import a1.q2;
import androidx.compose.foundation.layout.e2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.s3;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.v3;
import androidx.compose.foundation.layout.z3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.k;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
import d2.i;
import d2.q;
import e0.f;
import e0.l;
import e0.m;
import g3.TextStyle;
import h1.a2;
import h1.b2;
import h1.c2;
import h1.p2;
import j1.a0;
import j1.k0;
import j1.l0;
import j1.w;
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
import l3.e1;
import p004d3.f0;
import p004d3.u;
import p008k1.c0;
import p008k1.d3;
import p008k1.g;
import p008k1.k2;
import p008k1.n3;
import p008k1.q3;
import p009o0.KeyboardOptions;
import p009o0.l2;
import p009o0.m2;
import p009o0.s;
import p010y.t;
import u2.d0;
import u3.h;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJõ\u0001\u0010$\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u00042\b\b\u0002\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\u0004H\u0007¢\u0006\u0004\b$\u0010%J»\u0001\u00109\u001a\u00020)2\u0006\u0010'\u001a\u00020&2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020)0(2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020)0(2\u0006\u0010-\u001a\u00020,2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020)0(2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020,2\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020)\u0018\u0001022\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020)\u0018\u0001022\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020)\u0018\u0001022\b\b\u0002\u00106\u001a\u00020\u00072\n\b\u0002\u00108\u001a\u0004\u0018\u000107H\u0007¢\u0006\u0004\b9\u0010:R\u0017\u0010@\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010C\u001a\u00020;8\u0006¢\u0006\f\n\u0004\bA\u0010=\u001a\u0004\bB\u0010?R \u0010G\u001a\u00020;8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u0010=\u0012\u0004\bF\u0010\u0003\u001a\u0004\bE\u0010?R\u0017\u0010I\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b9\u0010=\u001a\u0004\bH\u0010?R\u0011\u0010M\u001a\u00020J8G¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0011\u0010O\u001a\u00020J8G¢\u0006\u0006\u001a\u0004\bN\u0010LR\u0011\u0010S\u001a\u00020P8G¢\u0006\u0006\u001a\u0004\bQ\u0010R¨\u0006U²\u0006\f\u0010T\u001a\u00020,8\nX\u008a\u0084\u0002"}, d2 = {"Lg1/lb;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "containerColor", "dividerColor", "Lg1/he;", "inputFieldColors", "Lg1/gb;", "j", "(JJLg1/he;Landroidx/compose/runtime/Composer;II)Lg1/gb;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "cursorColor", "La1/o2;", "selectionColors", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "q", "(JJJJLa1/o2;JJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIII)Lg1/he;", "", "query", "Lkotlin/Function1;", "", "onQueryChange", "onSearch", "", "expanded", "onExpandedChange", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", "Lkotlin/Function0;", "placeholder", "leadingIcon", "trailingIcon", "colors", "Le0/m;", "interactionSource", "e", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lg1/he;Le0/m;Landroidx/compose/runtime/Composer;III)V", "Lu3/h;", "b", "F", "o", "()F", "TonalElevation", "c", "n", "ShadowElevation", "d", "getElevation-D9Ej5fM", "getElevation-D9Ej5fM$annotations", "Elevation", "l", "InputFieldHeight", "Landroidx/compose/ui/graphics/x1;", "m", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/x1;", "inputFieldShape", "k", "fullScreenShape", "Landroidx/compose/foundation/layout/s3;", "p", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/s3;", "windowInsets", "focused", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2758:1\n1282#2,6:2759\n1282#2,6:2765\n1282#2,6:2773\n1282#2,3:2792\n1285#2,3:2796\n1282#2,6:2799\n1282#2,6:2805\n1282#2,6:2811\n1282#2,6:2817\n1282#2,6:2823\n1282#2,6:2829\n1282#2,6:2835\n1282#2,6:2842\n1282#2,6:2848\n1282#2,6:2859\n1282#2,6:2865\n1282#2,6:2871\n1282#2,6:2877\n1282#2,6:2883\n1282#2,6:2889\n1282#2,6:2901\n1282#2,6:2907\n1282#2,6:2914\n1282#2,6:2920\n75#3:2771\n75#3:2772\n75#3:2779\n75#3:2780\n75#3:2841\n75#3:2854\n75#3:2895\n75#3:2898\n75#3:2913\n75#3:2926\n75#3:2927\n81#4:2781\n84#4:2782\n81#4:2855\n84#4:2856\n81#4:2896\n84#4:2897\n646#5:2783\n635#5:2784\n646#5:2857\n635#5:2858\n646#5:2899\n635#5:2900\n607#6:2785\n604#6,6:2786\n605#7:2795\n85#8:2928\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults\n*L\n1089#1:2759,6\n1106#1:2765,6\n1313#1:2773,6\n1337#1:2792,3\n1337#1:2796,3\n1343#1:2799,6\n1361#1:2805,6\n1366#1:2811,6\n1378#1:2817,6\n1422#1:2823,6\n1429#1:2829,6\n1447#1:2835,6\n1523#1:2842,6\n1526#1:2848,6\n1548#1:2859,6\n1549#1:2865,6\n1561#1:2871,6\n1603#1:2877,6\n1658#1:2883,6\n1661#1:2889,6\n1683#1:2901,6\n1684#1:2907,6\n1695#1:2914,6\n1738#1:2920,6\n1186#1:2771\n1299#1:2772\n1325#1:2779\n1326#1:2780\n1509#1:2841\n1527#1:2854\n1662#1:2895\n1668#1:2898\n1692#1:2913\n1775#1:2926\n1836#1:2927\n1328#1:2781\n1329#1:2782\n1529#1:2855\n1530#1:2856\n1664#1:2896\n1665#1:2897\n1332#1:2783\n1332#1:2784\n1533#1:2857\n1533#1:2858\n1668#1:2899\n1668#1:2900\n1337#1:2785\n1337#1:2786,6\n1337#1:2795\n1324#1:2928\n*E\n"})
public final class lb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lb f13890a = new lb();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float TonalElevation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ShadowElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float Elevation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float InputFieldHeight;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f13895f = 0;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f13896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f13897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f13898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13899d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13900e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13901f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ he f13902g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f13903h;

        /* JADX INFO: renamed from: g1.lb$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$23$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n70#2:2759\n67#2,9:2760\n77#2:2799\n79#3,6:2769\n86#3,3:2784\n89#3,2:2793\n93#3:2798\n347#4,9:2775\n356#4,3:2795\n4206#5,6:2787\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$23$1$1\n*L\n1709#1:2759\n1709#1:2760,9\n1709#1:2799\n1709#1:2769,6\n1709#1:2784,3\n1709#1:2793,2\n1709#1:2798\n1709#1:2775,9\n1709#1:2795,3\n1709#1:2787,6\n*E\n"})
        static final class C0189a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13904a;

            /* JADX WARN: Multi-variable type inference failed */
            C0189a(Function2<? super Composer, ? super Integer, Unit> function2) {
                this.f13904a = function2;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(1718822048, i6, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.kt:1708)");
                }
                Modifier modifierF = e2.f(Modifier.INSTANCE, C0339tb.f14861h, 0.0f, 2, null);
                Function2<Composer, Integer, Unit> function2 = this.f13904a;
                d0 d0VarI = p.i(e.INSTANCE.o(), false);
                int iA = g.a(composer, 0);
                c0 c0VarI = composer.i();
                Modifier modifierE = androidx.compose.ui.c.e(composer, modifierF);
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
                function2.invoke(composer, 0);
                composer.l();
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$23$2$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n55#2:2759\n70#3:2760\n67#3,9:2761\n77#3:2800\n79#4,6:2770\n86#4,3:2785\n89#4,2:2794\n93#4:2799\n347#5,9:2776\n356#5,3:2796\n4206#6,6:2788\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$23$2$1\n*L\n1713#1:2759\n1713#1:2760\n1713#1:2761,9\n1713#1:2800\n1713#1:2770,6\n1713#1:2785,3\n1713#1:2794,2\n1713#1:2799\n1713#1:2776,9\n1713#1:2796,3\n1713#1:2788,6\n*E\n"})
        static final class b implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f13905a;

            /* JADX WARN: Multi-variable type inference failed */
            b(Function2<? super Composer, ? super Integer, Unit> function2) {
                this.f13905a = function2;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(-305306680, i6, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.kt:1712)");
                }
                Modifier modifierF = e2.f(Modifier.INSTANCE, h.h(-C0339tb.f14861h), 0.0f, 2, null);
                Function2<Composer, Integer, Unit> function2 = this.f13905a;
                d0 d0VarI = p.i(e.INSTANCE.o(), false);
                int iA = g.a(composer, 0);
                c0 c0VarI = composer.i();
                Modifier modifierE = androidx.compose.ui.c.e(composer, modifierF);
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
                function2.invoke(composer, 0);
                composer.l();
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class c implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ he f13906a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f13907b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f13908c;

            c(he heVar, boolean z6, boolean z7) {
                this.f13906a = heVar;
                this.f13907b = z6;
                this.f13908c = z7;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(-1197464330, i6, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous> (SearchBar.kt:1718)");
                }
                p.b(p2.N(Modifier.INSTANCE, new C0339tb.f(new PropertyReference0Impl(t.b(this.f13906a.b(this.f13907b, false, this.f13908c), n9.b(a0.FastEffects, composer, 6), null, null, composer, 0, 12)) { // from class: g1.lb.a.c.a
                    public Object get() {
                        return ((n3) ((CallableReference) this).receiver).getValue();
                    }
                }), lb.f13890a.m(composer, 6)), composer, 0);
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(String str, boolean z6, m mVar, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, he heVar, boolean z7) {
            this.f13896a = str;
            this.f13897b = z6;
            this.f13898c = mVar;
            this.f13899d = function2;
            this.f13900e = function3;
            this.f13901f = function4;
            this.f13902g = heVar;
            this.f13903h = z7;
        }

        public final void a(Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6) {
            int i7;
            s1.b bVar;
            if ((i6 & 6) == 0) {
                i7 = i6 | (composer.R(function2) ? 4 : 2);
            } else {
                i7 = i6;
            }
            if (!composer.g((i7 & 19) != 18, i7 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-813926844, i7, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.kt:1698)");
            }
            ke keVar = ke.f13800a;
            String str = this.f13896a;
            int i8 = i7;
            boolean z6 = this.f13897b;
            e1 e1VarC = e1.INSTANCE.c();
            m mVar = this.f13898c;
            Function2<Composer, Integer, Unit> function3 = this.f13899d;
            Function2<Composer, Integer, Unit> function4 = this.f13900e;
            s1.b bVarE = null;
            if (function4 == null) {
                composer.v(1691265870);
                composer.t();
                bVar = null;
            } else {
                composer.v(1691265871);
                s1.b bVarE2 = s1.v.e(1718822048, true, new C0189a(function4), composer, 54);
                composer.t();
                bVar = bVarE2;
            }
            Function2<Composer, Integer, Unit> function5 = this.f13901f;
            if (function5 == null) {
                composer.v(1691490155);
            } else {
                composer.v(1691490156);
                bVarE = s1.v.e(-305306680, true, new b(function5), composer, 54);
            }
            composer.t();
            keVar.e(str, function2, z6, true, e1VarC, mVar, false, null, function3, bVar, bVarE, null, null, null, lb.f13890a.m(composer, 6), this.f13902g, ke.l(keVar, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), s1.v.e(-1197464330, true, new c(this.f13902g, this.f13897b, this.f13903h), composer, 54), composer, ((i8 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 27648, 113246208, 14528);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarDefaults$InputField$24$1", f = "SearchBar.kt", i = {}, l = {1742}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f13909j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f13910k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ i f13911l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z6, i iVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f13910k = z6;
            this.f13911l = iVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f13910k, this.f13911l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f13909j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.f13910k) {
                    this.f13909j = 1;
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
            i.n(this.f13911l, false, 1, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        j1.t tVar = j1.t.f18131a;
        float fA = tVar.a();
        TonalElevation = fA;
        ShadowElevation = tVar.a();
        Elevation = fA;
        InputFieldHeight = k0.f17869a.b();
    }

    private lb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function1 function1, q qVar) {
        if (qVar.isFocused()) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, boolean z6, String str2, f0 f0Var) {
        p004d3.d0.d0(f0Var, str);
        if (z6) {
            p004d3.d0.r0(f0Var, str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function1 function1, String str, l2 l2Var) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(lb lbVar, String str, Function1 function1, Function1 function2, boolean z6, Function1 function3, Modifier modifier, boolean z7, Function2 function4, Function2 function5, Function2 function6, he heVar, m mVar, int i6, int i7, int i8, Composer composer, int i9) {
        lbVar.e(str, function1, function2, z6, function3, modifier, z7, function4, function5, function6, heVar, mVar, composer, k2.a(i6 | 1), k2.a(i7), i8);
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
    public final void e(final String str, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, final boolean z6, final Function1<? super Boolean, Unit> function3, Modifier modifier, boolean z7, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, Function2<? super Composer, ? super Integer, Unit> function6, he heVar, m mVar, Composer composer, final int i6, final int i7, final int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Function2<? super Composer, ? super Integer, Unit> function7;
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
        boolean z8;
        Composer composer2;
        final Modifier modifier2;
        final Function2<? super Composer, ? super Integer, Unit> function8;
        final Function2<? super Composer, ? super Integer, Unit> function9;
        final he heVar2;
        final m mVar2;
        final Function2<? super Composer, ? super Integer, Unit> function10;
        final boolean z9;
        d3 d3VarF;
        Modifier modifier3;
        boolean z10;
        Function2<? super Composer, ? super Integer, Unit> function11;
        Function2<? super Composer, ? super Integer, Unit> function12;
        Composer composer3;
        he heVarQ;
        m mVar3;
        int i28;
        he heVar3;
        boolean z11;
        Function2<? super Composer, ? super Integer, Unit> function13;
        m mVar4;
        boolean zBooleanValue;
        Object objO;
        Composer.Companion companion;
        i iVar;
        final String strB;
        final String strB2;
        long jH;
        boolean z12;
        Object objO2;
        boolean z13;
        boolean zChanged;
        Object objO3;
        boolean z14;
        int i29;
        boolean z15;
        boolean z16;
        Object objO4;
        boolean z17;
        boolean zW;
        Object objO5;
        Object objO6;
        Composer composerD = composer.D(748018311);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (composerD.changed(str) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 2) == 0) {
            if ((i6 & 48) == 0) {
                i9 |= composerD.R(function1) ? 32 : 16;
            }
            if ((i8 & 4) != 0) {
                i9 |= 384;
            } else if ((i6 & 384) == 0) {
                if (composerD.R(function2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i9 |= i10;
            }
            if ((i8 & 8) != 0) {
                i9 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (composerD.w(z6)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i9 |= i11;
            }
            if ((i8 & 16) != 0) {
                i9 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (composerD.R(function3)) {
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
                if (composerD.changed(modifier)) {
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
                if (composerD.w(z7)) {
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
                    if (composerD.R(function7)) {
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
                    if (composerD.R(function5)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i9 |= i20;
                }
                i21 = i8 & 512;
                if (i21 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function6)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i9 |= i22;
                    }
                    if ((i7 & 6) == 0) {
                        i23 = i7 | (((i8 & 1024) == 0 || !composerD.changed(heVar)) ? 2 : 4);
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
                            if (composerD.changed(mVar)) {
                                i26 = 32;
                            } else {
                                i26 = 16;
                            }
                            i23 |= i26;
                        }
                    }
                    i27 = i23;
                    if ((i8 & 4096) != 0) {
                        if ((i7 & 384) == 0) {
                            i27 |= composerD.changed(this) ? 256 : 128;
                        }
                        if ((i9 & 306783379) == 306783378 || (i27 & 147) != 146) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0 || composerD.s()) {
                                if (i13 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if (i15 != 0) {
                                    z10 = true;
                                } else {
                                    z10 = z7;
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
                                    heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                                    composer3 = composerD;
                                    i27 &= -15;
                                } else {
                                    composer3 = composerD;
                                    heVarQ = heVar;
                                }
                                if (i25 != 0) {
                                    i28 = i27;
                                    heVar3 = heVarQ;
                                    z11 = z10;
                                    function13 = function12;
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                    i28 = i27;
                                    heVar3 = heVarQ;
                                    z11 = z10;
                                    function13 = function12;
                                }
                            } else {
                                composerD.r();
                                if ((i8 & 1024) != 0) {
                                    i27 &= -15;
                                }
                                modifier3 = modifier;
                                function11 = function5;
                                function13 = function6;
                                mVar3 = mVar;
                                i28 = i27;
                                composer3 = composerD;
                                z11 = z7;
                                heVar3 = heVar;
                            }
                            composer3.J();
                            if (d.P()) {
                                d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                            }
                            if (mVar3 == null) {
                                composer3.v(1923851092);
                                objO6 = composer3.O();
                                if (objO6 == Composer.INSTANCE.a()) {
                                    objO6 = l.a();
                                    composer3.I(objO6);
                                }
                                mVar4 = (m) objO6;
                                composer3.t();
                            } else {
                                composer3.v(1586079715);
                                composer3.t();
                                mVar4 = mVar3;
                            }
                            zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                            objO = composer3.O();
                            companion = Composer.INSTANCE;
                            m mVar5 = mVar4;
                            if (objO == companion.a()) {
                                objO = new k();
                                composer3.I(objO);
                            }
                            k kVar = (k) objO;
                            iVar = (i) composer3.p(g1.g());
                            a2.Companion companion2 = a2.INSTANCE;
                            Function2<? super Composer, ? super Integer, Unit> function14 = function13;
                            strB = b2.b(a2.a(ra.H), composer3, 0);
                            Function2<? super Composer, ? super Integer, Unit> function15 = function11;
                            strB2 = b2.b(a2.a(ra.K), composer3, 0);
                            jH = ((TextStyle) composer3.p(af.i())).h();
                            if (jH == 16) {
                                jH = heVar3.p(z11, false, zBooleanValue);
                            }
                            long j6 = jH;
                            Modifier modifier4 = modifier3;
                            Modifier modifierA = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar);
                            boolean z18 = z11;
                            if ((57344 & i9) == 16384) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            objO2 = composer3.O();
                            if (z12 || objO2 == companion.a()) {
                                objO2 = new Function1() { // from class: g1.hb
                                    public final Object invoke(Object obj) {
                                        return lb.f(function3, (q) obj);
                                    }
                                };
                                composer3.I(objO2);
                            }
                            Modifier modifierA2 = androidx.compose.ui.focus.b.a(modifierA, (Function1) objO2);
                            boolean zChanged2 = composer3.changed(strB);
                            if ((i9 & 7168) == 2048) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            zChanged = z13 | zChanged2 | composer3.changed(strB2);
                            objO3 = composer3.O();
                            if (zChanged || objO3 == companion.a()) {
                                objO3 = new Function1() { // from class: g1.ib
                                    public final Object invoke(Object obj) {
                                        return lb.g(strB, z6, strB2, (f0) obj);
                                    }
                                };
                                composer3.I(objO3);
                            }
                            Modifier modifierF = u.f(modifierA2, false, (Function1) objO3, 1, null);
                            TextStyle textStyleK = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j6, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                            SolidColor solidColor = new SolidColor(heVar3.f(false), null);
                            KeyboardOptions keyboardOptions = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                            if ((i9 & 896) == 256) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            i29 = i9 & 14;
                            if (i29 == 4) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            z16 = z14 | z15;
                            objO4 = composer3.O();
                            if (z16 || objO4 == companion.a()) {
                                objO4 = new Function1() { // from class: g1.jb
                                    public final Object invoke(Object obj) {
                                        return lb.h(function2, str, (l2) obj);
                                    }
                                };
                                composer3.I(objO4);
                            }
                            m2 m2Var = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                            int i30 = i9;
                            he heVar4 = heVar3;
                            Function2<? super Composer, ? super Integer, Unit> function16 = function7;
                            s1.b bVarE = s1.v.e(-813926844, true, new a(str, z18, mVar5, function16, function15, function14, heVar4, zBooleanValue), composer3, 54);
                            int i31 = i29 | 102236160 | (i30 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                            int i32 = i30 >> 9;
                            Composer composer4 = composer3;
                            s.h(str, function1, modifierF, z18, false, textStyleK, keyboardOptions, m2Var, true, 0, 0, null, null, mVar5, solidColor, bVarE, composer4, i31 | (i32 & 7168), 196608, 7696);
                            composer2 = composer4;
                            if (z6 && zBooleanValue) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            Boolean boolValueOf = Boolean.valueOf(z6);
                            zW = composer2.w(z17) | composer2.R(iVar);
                            objO5 = composer2.O();
                            if (zW || objO5 == companion.a()) {
                                objO5 = new b(z17, iVar, null);
                                composer2.I(objO5);
                            }
                            p008k1.Function0.g(boolValueOf, (Function2) objO5, composer2, i32 & 14);
                            if (d.P()) {
                                d.X();
                            }
                            z9 = z18;
                            mVar2 = mVar3;
                            modifier2 = modifier4;
                            heVar2 = heVar4;
                            function10 = function16;
                            function8 = function15;
                            function9 = function14;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            modifier2 = modifier;
                            function8 = function5;
                            function9 = function6;
                            heVar2 = heVar;
                            mVar2 = mVar;
                            function10 = function7;
                            z9 = z7;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.kb
                                public final Object invoke(Object obj, Object obj2) {
                                    return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i27 |= 384;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i15 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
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
                                heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                                composer3 = composerD;
                                i27 &= -15;
                            } else {
                                composer3 = composerD;
                                heVarQ = heVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i15 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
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
                                heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                                composer3 = composerD;
                                i27 &= -15;
                            } else {
                                composer3 = composerD;
                                heVarQ = heVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                            }
                        }
                        composer3.J();
                        if (d.P()) {
                            d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                        }
                        if (mVar3 == null) {
                            composer3.v(1923851092);
                            objO6 = composer3.O();
                            if (objO6 == Composer.INSTANCE.a()) {
                                objO6 = l.a();
                                composer3.I(objO6);
                            }
                            mVar4 = (m) objO6;
                            composer3.t();
                        } else {
                            composer3.v(1586079715);
                            composer3.t();
                            mVar4 = mVar3;
                        }
                        zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                        objO = composer3.O();
                        companion = Composer.INSTANCE;
                        m mVar6 = mVar4;
                        if (objO == companion.a()) {
                            objO = new k();
                            composer3.I(objO);
                        }
                        k kVar2 = (k) objO;
                        iVar = (i) composer3.p(g1.g());
                        a2.Companion companion3 = a2.INSTANCE;
                        Function2<? super Composer, ? super Integer, Unit> function17 = function13;
                        strB = b2.b(a2.a(ra.H), composer3, 0);
                        Function2<? super Composer, ? super Integer, Unit> function18 = function11;
                        strB2 = b2.b(a2.a(ra.K), composer3, 0);
                        jH = ((TextStyle) composer3.p(af.i())).h();
                        if (jH == 16) {
                            jH = heVar3.p(z11, false, zBooleanValue);
                        }
                        long j7 = jH;
                        Modifier modifier5 = modifier3;
                        Modifier modifierA3 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar2);
                        boolean z19 = z11;
                        if ((57344 & i9) == 16384) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objO2 = composer3.O();
                        if (z12) {
                            objO2 = new Function1() { // from class: g1.hb
                                public final Object invoke(Object obj) {
                                    return lb.f(function3, (q) obj);
                                }
                            };
                            composer3.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.hb
                                public final Object invoke(Object obj) {
                                    return lb.f(function3, (q) obj);
                                }
                            };
                            composer3.I(objO2);
                        }
                        Modifier modifierA4 = androidx.compose.ui.focus.b.a(modifierA3, (Function1) objO2);
                        boolean zChanged3 = composer3.changed(strB);
                        if ((i9 & 7168) == 2048) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        zChanged = z13 | zChanged3 | composer3.changed(strB2);
                        objO3 = composer3.O();
                        if (zChanged) {
                            objO3 = new Function1() { // from class: g1.ib
                                public final Object invoke(Object obj) {
                                    return lb.g(strB, z6, strB2, (f0) obj);
                                }
                            };
                            composer3.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: g1.ib
                                public final Object invoke(Object obj) {
                                    return lb.g(strB, z6, strB2, (f0) obj);
                                }
                            };
                            composer3.I(objO3);
                        }
                        Modifier modifierF2 = u.f(modifierA4, false, (Function1) objO3, 1, null);
                        TextStyle textStyleK2 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j7, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                        SolidColor solidColor2 = new SolidColor(heVar3.f(false), null);
                        KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                        if ((i9 & 896) == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        i29 = i9 & 14;
                        if (i29 == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z14 | z15;
                        objO4 = composer3.O();
                        if (z16) {
                            objO4 = new Function1() { // from class: g1.jb
                                public final Object invoke(Object obj) {
                                    return lb.h(function2, str, (l2) obj);
                                }
                            };
                            composer3.I(objO4);
                        } else {
                            objO4 = new Function1() { // from class: g1.jb
                                public final Object invoke(Object obj) {
                                    return lb.h(function2, str, (l2) obj);
                                }
                            };
                            composer3.I(objO4);
                        }
                        m2 m2Var2 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                        int i33 = i9;
                        he heVar5 = heVar3;
                        Function2<? super Composer, ? super Integer, Unit> function19 = function7;
                        s1.b bVarE2 = s1.v.e(-813926844, true, new a(str, z19, mVar6, function19, function18, function17, heVar5, zBooleanValue), composer3, 54);
                        int i34 = i29 | 102236160 | (i33 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                        int i35 = i33 >> 9;
                        Composer composer5 = composer3;
                        s.h(str, function1, modifierF2, z19, false, textStyleK2, keyboardOptions2, m2Var2, true, 0, 0, null, null, mVar6, solidColor2, bVarE2, composer5, i34 | (i35 & 7168), 196608, 7696);
                        composer2 = composer5;
                        if (z6) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        Boolean boolValueOf2 = Boolean.valueOf(z6);
                        zW = composer2.w(z17) | composer2.R(iVar);
                        objO5 = composer2.O();
                        if (zW) {
                            objO5 = new b(z17, iVar, null);
                            composer2.I(objO5);
                        } else {
                            objO5 = new b(z17, iVar, null);
                            composer2.I(objO5);
                        }
                        p008k1.Function0.g(boolValueOf2, (Function2) objO5, composer2, i35 & 14);
                        if (d.P()) {
                            d.X();
                        }
                        z9 = z19;
                        mVar2 = mVar3;
                        modifier2 = modifier5;
                        heVar2 = heVar5;
                        function10 = function19;
                        function8 = function18;
                        function9 = function17;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        function8 = function5;
                        function9 = function6;
                        heVar2 = heVar;
                        mVar2 = mVar;
                        function10 = function7;
                        z9 = z7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.kb
                            public final Object invoke(Object obj, Object obj2) {
                                return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i7 & 6) == 0) {
                    i23 = i7 | (((i8 & 1024) == 0 || !composerD.changed(heVar)) ? 2 : 4);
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
                        if (composerD.changed(mVar)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                }
                i27 = i23;
                if ((i8 & 4096) != 0) {
                    if ((i7 & 384) == 0) {
                        i27 |= composerD.changed(this) ? 256 : 128;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i15 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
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
                                heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                                composer3 = composerD;
                                i27 &= -15;
                            } else {
                                composer3 = composerD;
                                heVarQ = heVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i15 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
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
                                heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                                composer3 = composerD;
                                i27 &= -15;
                            } else {
                                composer3 = composerD;
                                heVarQ = heVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                            }
                        }
                        composer3.J();
                        if (d.P()) {
                            d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                        }
                        if (mVar3 == null) {
                            composer3.v(1923851092);
                            objO6 = composer3.O();
                            if (objO6 == Composer.INSTANCE.a()) {
                                objO6 = l.a();
                                composer3.I(objO6);
                            }
                            mVar4 = (m) objO6;
                            composer3.t();
                        } else {
                            composer3.v(1586079715);
                            composer3.t();
                            mVar4 = mVar3;
                        }
                        zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                        objO = composer3.O();
                        companion = Composer.INSTANCE;
                        m mVar7 = mVar4;
                        if (objO == companion.a()) {
                            objO = new k();
                            composer3.I(objO);
                        }
                        k kVar3 = (k) objO;
                        iVar = (i) composer3.p(g1.g());
                        a2.Companion companion4 = a2.INSTANCE;
                        Function2<? super Composer, ? super Integer, Unit> function110 = function13;
                        strB = b2.b(a2.a(ra.H), composer3, 0);
                        Function2<? super Composer, ? super Integer, Unit> function111 = function11;
                        strB2 = b2.b(a2.a(ra.K), composer3, 0);
                        jH = ((TextStyle) composer3.p(af.i())).h();
                        if (jH == 16) {
                            jH = heVar3.p(z11, false, zBooleanValue);
                        }
                        long j8 = jH;
                        Modifier modifier6 = modifier3;
                        Modifier modifierA5 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar3);
                        boolean z110 = z11;
                        if ((57344 & i9) == 16384) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objO2 = composer3.O();
                        if (z12) {
                            objO2 = new Function1() { // from class: g1.hb
                                public final Object invoke(Object obj) {
                                    return lb.f(function3, (q) obj);
                                }
                            };
                            composer3.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.hb
                                public final Object invoke(Object obj) {
                                    return lb.f(function3, (q) obj);
                                }
                            };
                            composer3.I(objO2);
                        }
                        Modifier modifierA6 = androidx.compose.ui.focus.b.a(modifierA5, (Function1) objO2);
                        boolean zChanged4 = composer3.changed(strB);
                        if ((i9 & 7168) == 2048) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        zChanged = z13 | zChanged4 | composer3.changed(strB2);
                        objO3 = composer3.O();
                        if (zChanged) {
                            objO3 = new Function1() { // from class: g1.ib
                                public final Object invoke(Object obj) {
                                    return lb.g(strB, z6, strB2, (f0) obj);
                                }
                            };
                            composer3.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: g1.ib
                                public final Object invoke(Object obj) {
                                    return lb.g(strB, z6, strB2, (f0) obj);
                                }
                            };
                            composer3.I(objO3);
                        }
                        Modifier modifierF3 = u.f(modifierA6, false, (Function1) objO3, 1, null);
                        TextStyle textStyleK3 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j8, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                        SolidColor solidColor3 = new SolidColor(heVar3.f(false), null);
                        KeyboardOptions keyboardOptions3 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                        if ((i9 & 896) == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        i29 = i9 & 14;
                        if (i29 == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z14 | z15;
                        objO4 = composer3.O();
                        if (z16) {
                            objO4 = new Function1() { // from class: g1.jb
                                public final Object invoke(Object obj) {
                                    return lb.h(function2, str, (l2) obj);
                                }
                            };
                            composer3.I(objO4);
                        } else {
                            objO4 = new Function1() { // from class: g1.jb
                                public final Object invoke(Object obj) {
                                    return lb.h(function2, str, (l2) obj);
                                }
                            };
                            composer3.I(objO4);
                        }
                        m2 m2Var3 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                        int i36 = i9;
                        he heVar6 = heVar3;
                        Function2<? super Composer, ? super Integer, Unit> function112 = function7;
                        s1.b bVarE3 = s1.v.e(-813926844, true, new a(str, z110, mVar7, function112, function111, function110, heVar6, zBooleanValue), composer3, 54);
                        int i37 = i29 | 102236160 | (i36 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                        int i38 = i36 >> 9;
                        Composer composer6 = composer3;
                        s.h(str, function1, modifierF3, z110, false, textStyleK3, keyboardOptions3, m2Var3, true, 0, 0, null, null, mVar7, solidColor3, bVarE3, composer6, i37 | (i38 & 7168), 196608, 7696);
                        composer2 = composer6;
                        if (z6) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        Boolean boolValueOf3 = Boolean.valueOf(z6);
                        zW = composer2.w(z17) | composer2.R(iVar);
                        objO5 = composer2.O();
                        if (zW) {
                            objO5 = new b(z17, iVar, null);
                            composer2.I(objO5);
                        } else {
                            objO5 = new b(z17, iVar, null);
                            composer2.I(objO5);
                        }
                        p008k1.Function0.g(boolValueOf3, (Function2) objO5, composer2, i38 & 14);
                        if (d.P()) {
                            d.X();
                        }
                        z9 = z110;
                        mVar2 = mVar3;
                        modifier2 = modifier6;
                        heVar2 = heVar6;
                        function10 = function112;
                        function8 = function111;
                        function9 = function110;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        function8 = function5;
                        function9 = function6;
                        heVar2 = heVar;
                        mVar2 = mVar;
                        function10 = function7;
                        z9 = z7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.kb
                            public final Object invoke(Object obj, Object obj2) {
                                return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i27 |= 384;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i15 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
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
                            heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                            composer3 = composerD;
                            i27 &= -15;
                        } else {
                            composer3 = composerD;
                            heVarQ = heVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i15 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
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
                            heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                            composer3 = composerD;
                            i27 &= -15;
                        } else {
                            composer3 = composerD;
                            heVarQ = heVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                        }
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                    }
                    if (mVar3 == null) {
                        composer3.v(1923851092);
                        objO6 = composer3.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = l.a();
                            composer3.I(objO6);
                        }
                        mVar4 = (m) objO6;
                        composer3.t();
                    } else {
                        composer3.v(1586079715);
                        composer3.t();
                        mVar4 = mVar3;
                    }
                    zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                    objO = composer3.O();
                    companion = Composer.INSTANCE;
                    m mVar8 = mVar4;
                    if (objO == companion.a()) {
                        objO = new k();
                        composer3.I(objO);
                    }
                    k kVar4 = (k) objO;
                    iVar = (i) composer3.p(g1.g());
                    a2.Companion companion5 = a2.INSTANCE;
                    Function2<? super Composer, ? super Integer, Unit> function113 = function13;
                    strB = b2.b(a2.a(ra.H), composer3, 0);
                    Function2<? super Composer, ? super Integer, Unit> function114 = function11;
                    strB2 = b2.b(a2.a(ra.K), composer3, 0);
                    jH = ((TextStyle) composer3.p(af.i())).h();
                    if (jH == 16) {
                        jH = heVar3.p(z11, false, zBooleanValue);
                    }
                    long j9 = jH;
                    Modifier modifier7 = modifier3;
                    Modifier modifierA7 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar4);
                    boolean z111 = z11;
                    if ((57344 & i9) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objO2 = composer3.O();
                    if (z12) {
                        objO2 = new Function1() { // from class: g1.hb
                            public final Object invoke(Object obj) {
                                return lb.f(function3, (q) obj);
                            }
                        };
                        composer3.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.hb
                            public final Object invoke(Object obj) {
                                return lb.f(function3, (q) obj);
                            }
                        };
                        composer3.I(objO2);
                    }
                    Modifier modifierA8 = androidx.compose.ui.focus.b.a(modifierA7, (Function1) objO2);
                    boolean zChanged5 = composer3.changed(strB);
                    if ((i9 & 7168) == 2048) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zChanged = z13 | zChanged5 | composer3.changed(strB2);
                    objO3 = composer3.O();
                    if (zChanged) {
                        objO3 = new Function1() { // from class: g1.ib
                            public final Object invoke(Object obj) {
                                return lb.g(strB, z6, strB2, (f0) obj);
                            }
                        };
                        composer3.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: g1.ib
                            public final Object invoke(Object obj) {
                                return lb.g(strB, z6, strB2, (f0) obj);
                            }
                        };
                        composer3.I(objO3);
                    }
                    Modifier modifierF4 = u.f(modifierA8, false, (Function1) objO3, 1, null);
                    TextStyle textStyleK4 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j9, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                    SolidColor solidColor4 = new SolidColor(heVar3.f(false), null);
                    KeyboardOptions keyboardOptions4 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                    if ((i9 & 896) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    i29 = i9 & 14;
                    if (i29 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z14 | z15;
                    objO4 = composer3.O();
                    if (z16) {
                        objO4 = new Function1() { // from class: g1.jb
                            public final Object invoke(Object obj) {
                                return lb.h(function2, str, (l2) obj);
                            }
                        };
                        composer3.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.jb
                            public final Object invoke(Object obj) {
                                return lb.h(function2, str, (l2) obj);
                            }
                        };
                        composer3.I(objO4);
                    }
                    m2 m2Var4 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                    int i39 = i9;
                    he heVar7 = heVar3;
                    Function2<? super Composer, ? super Integer, Unit> function115 = function7;
                    s1.b bVarE4 = s1.v.e(-813926844, true, new a(str, z111, mVar8, function115, function114, function113, heVar7, zBooleanValue), composer3, 54);
                    int i310 = i29 | 102236160 | (i39 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                    int i311 = i39 >> 9;
                    Composer composer7 = composer3;
                    s.h(str, function1, modifierF4, z111, false, textStyleK4, keyboardOptions4, m2Var4, true, 0, 0, null, null, mVar8, solidColor4, bVarE4, composer7, i310 | (i311 & 7168), 196608, 7696);
                    composer2 = composer7;
                    if (z6) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Boolean boolValueOf4 = Boolean.valueOf(z6);
                    zW = composer2.w(z17) | composer2.R(iVar);
                    objO5 = composer2.O();
                    if (zW) {
                        objO5 = new b(z17, iVar, null);
                        composer2.I(objO5);
                    } else {
                        objO5 = new b(z17, iVar, null);
                        composer2.I(objO5);
                    }
                    p008k1.Function0.g(boolValueOf4, (Function2) objO5, composer2, i311 & 14);
                    if (d.P()) {
                        d.X();
                    }
                    z9 = z111;
                    mVar2 = mVar3;
                    modifier2 = modifier7;
                    heVar2 = heVar7;
                    function10 = function115;
                    function8 = function114;
                    function9 = function113;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    function8 = function5;
                    function9 = function6;
                    heVar2 = heVar;
                    mVar2 = mVar;
                    function10 = function7;
                    z9 = z7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.kb
                        public final Object invoke(Object obj, Object obj2) {
                            return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            i21 = i8 & 512;
            if (i21 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function6)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i9 |= i22;
                }
                if ((i7 & 6) == 0) {
                    i23 = i7 | (((i8 & 1024) == 0 || !composerD.changed(heVar)) ? 2 : 4);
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
                        if (composerD.changed(mVar)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                }
                i27 = i23;
                if ((i8 & 4096) != 0) {
                    if ((i7 & 384) == 0) {
                        i27 |= composerD.changed(this) ? 256 : 128;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i15 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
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
                                heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                                composer3 = composerD;
                                i27 &= -15;
                            } else {
                                composer3 = composerD;
                                heVarQ = heVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i15 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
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
                                heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                                composer3 = composerD;
                                i27 &= -15;
                            } else {
                                composer3 = composerD;
                                heVarQ = heVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                            }
                        }
                        composer3.J();
                        if (d.P()) {
                            d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                        }
                        if (mVar3 == null) {
                            composer3.v(1923851092);
                            objO6 = composer3.O();
                            if (objO6 == Composer.INSTANCE.a()) {
                                objO6 = l.a();
                                composer3.I(objO6);
                            }
                            mVar4 = (m) objO6;
                            composer3.t();
                        } else {
                            composer3.v(1586079715);
                            composer3.t();
                            mVar4 = mVar3;
                        }
                        zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                        objO = composer3.O();
                        companion = Composer.INSTANCE;
                        m mVar9 = mVar4;
                        if (objO == companion.a()) {
                            objO = new k();
                            composer3.I(objO);
                        }
                        k kVar5 = (k) objO;
                        iVar = (i) composer3.p(g1.g());
                        a2.Companion companion6 = a2.INSTANCE;
                        Function2<? super Composer, ? super Integer, Unit> function116 = function13;
                        strB = b2.b(a2.a(ra.H), composer3, 0);
                        Function2<? super Composer, ? super Integer, Unit> function117 = function11;
                        strB2 = b2.b(a2.a(ra.K), composer3, 0);
                        jH = ((TextStyle) composer3.p(af.i())).h();
                        if (jH == 16) {
                            jH = heVar3.p(z11, false, zBooleanValue);
                        }
                        long j10 = jH;
                        Modifier modifier8 = modifier3;
                        Modifier modifierA9 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar5);
                        boolean z112 = z11;
                        if ((57344 & i9) == 16384) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objO2 = composer3.O();
                        if (z12) {
                            objO2 = new Function1() { // from class: g1.hb
                                public final Object invoke(Object obj) {
                                    return lb.f(function3, (q) obj);
                                }
                            };
                            composer3.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.hb
                                public final Object invoke(Object obj) {
                                    return lb.f(function3, (q) obj);
                                }
                            };
                            composer3.I(objO2);
                        }
                        Modifier modifierA10 = androidx.compose.ui.focus.b.a(modifierA9, (Function1) objO2);
                        boolean zChanged6 = composer3.changed(strB);
                        if ((i9 & 7168) == 2048) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        zChanged = z13 | zChanged6 | composer3.changed(strB2);
                        objO3 = composer3.O();
                        if (zChanged) {
                            objO3 = new Function1() { // from class: g1.ib
                                public final Object invoke(Object obj) {
                                    return lb.g(strB, z6, strB2, (f0) obj);
                                }
                            };
                            composer3.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: g1.ib
                                public final Object invoke(Object obj) {
                                    return lb.g(strB, z6, strB2, (f0) obj);
                                }
                            };
                            composer3.I(objO3);
                        }
                        Modifier modifierF5 = u.f(modifierA10, false, (Function1) objO3, 1, null);
                        TextStyle textStyleK5 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j10, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                        SolidColor solidColor5 = new SolidColor(heVar3.f(false), null);
                        KeyboardOptions keyboardOptions5 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                        if ((i9 & 896) == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        i29 = i9 & 14;
                        if (i29 == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z14 | z15;
                        objO4 = composer3.O();
                        if (z16) {
                            objO4 = new Function1() { // from class: g1.jb
                                public final Object invoke(Object obj) {
                                    return lb.h(function2, str, (l2) obj);
                                }
                            };
                            composer3.I(objO4);
                        } else {
                            objO4 = new Function1() { // from class: g1.jb
                                public final Object invoke(Object obj) {
                                    return lb.h(function2, str, (l2) obj);
                                }
                            };
                            composer3.I(objO4);
                        }
                        m2 m2Var5 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                        int i312 = i9;
                        he heVar8 = heVar3;
                        Function2<? super Composer, ? super Integer, Unit> function118 = function7;
                        s1.b bVarE5 = s1.v.e(-813926844, true, new a(str, z112, mVar9, function118, function117, function116, heVar8, zBooleanValue), composer3, 54);
                        int i313 = i29 | 102236160 | (i312 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                        int i314 = i312 >> 9;
                        Composer composer8 = composer3;
                        s.h(str, function1, modifierF5, z112, false, textStyleK5, keyboardOptions5, m2Var5, true, 0, 0, null, null, mVar9, solidColor5, bVarE5, composer8, i313 | (i314 & 7168), 196608, 7696);
                        composer2 = composer8;
                        if (z6) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        Boolean boolValueOf5 = Boolean.valueOf(z6);
                        zW = composer2.w(z17) | composer2.R(iVar);
                        objO5 = composer2.O();
                        if (zW) {
                            objO5 = new b(z17, iVar, null);
                            composer2.I(objO5);
                        } else {
                            objO5 = new b(z17, iVar, null);
                            composer2.I(objO5);
                        }
                        p008k1.Function0.g(boolValueOf5, (Function2) objO5, composer2, i314 & 14);
                        if (d.P()) {
                            d.X();
                        }
                        z9 = z112;
                        mVar2 = mVar3;
                        modifier2 = modifier8;
                        heVar2 = heVar8;
                        function10 = function118;
                        function8 = function117;
                        function9 = function116;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        function8 = function5;
                        function9 = function6;
                        heVar2 = heVar;
                        mVar2 = mVar;
                        function10 = function7;
                        z9 = z7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.kb
                            public final Object invoke(Object obj, Object obj2) {
                                return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i27 |= 384;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i15 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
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
                            heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                            composer3 = composerD;
                            i27 &= -15;
                        } else {
                            composer3 = composerD;
                            heVarQ = heVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i15 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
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
                            heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                            composer3 = composerD;
                            i27 &= -15;
                        } else {
                            composer3 = composerD;
                            heVarQ = heVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                        }
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                    }
                    if (mVar3 == null) {
                        composer3.v(1923851092);
                        objO6 = composer3.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = l.a();
                            composer3.I(objO6);
                        }
                        mVar4 = (m) objO6;
                        composer3.t();
                    } else {
                        composer3.v(1586079715);
                        composer3.t();
                        mVar4 = mVar3;
                    }
                    zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                    objO = composer3.O();
                    companion = Composer.INSTANCE;
                    m mVar10 = mVar4;
                    if (objO == companion.a()) {
                        objO = new k();
                        composer3.I(objO);
                    }
                    k kVar6 = (k) objO;
                    iVar = (i) composer3.p(g1.g());
                    a2.Companion companion7 = a2.INSTANCE;
                    Function2<? super Composer, ? super Integer, Unit> function119 = function13;
                    strB = b2.b(a2.a(ra.H), composer3, 0);
                    Function2<? super Composer, ? super Integer, Unit> function1110 = function11;
                    strB2 = b2.b(a2.a(ra.K), composer3, 0);
                    jH = ((TextStyle) composer3.p(af.i())).h();
                    if (jH == 16) {
                        jH = heVar3.p(z11, false, zBooleanValue);
                    }
                    long j11 = jH;
                    Modifier modifier9 = modifier3;
                    Modifier modifierA11 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar6);
                    boolean z113 = z11;
                    if ((57344 & i9) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objO2 = composer3.O();
                    if (z12) {
                        objO2 = new Function1() { // from class: g1.hb
                            public final Object invoke(Object obj) {
                                return lb.f(function3, (q) obj);
                            }
                        };
                        composer3.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.hb
                            public final Object invoke(Object obj) {
                                return lb.f(function3, (q) obj);
                            }
                        };
                        composer3.I(objO2);
                    }
                    Modifier modifierA12 = androidx.compose.ui.focus.b.a(modifierA11, (Function1) objO2);
                    boolean zChanged7 = composer3.changed(strB);
                    if ((i9 & 7168) == 2048) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zChanged = z13 | zChanged7 | composer3.changed(strB2);
                    objO3 = composer3.O();
                    if (zChanged) {
                        objO3 = new Function1() { // from class: g1.ib
                            public final Object invoke(Object obj) {
                                return lb.g(strB, z6, strB2, (f0) obj);
                            }
                        };
                        composer3.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: g1.ib
                            public final Object invoke(Object obj) {
                                return lb.g(strB, z6, strB2, (f0) obj);
                            }
                        };
                        composer3.I(objO3);
                    }
                    Modifier modifierF6 = u.f(modifierA12, false, (Function1) objO3, 1, null);
                    TextStyle textStyleK6 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j11, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                    SolidColor solidColor6 = new SolidColor(heVar3.f(false), null);
                    KeyboardOptions keyboardOptions6 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                    if ((i9 & 896) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    i29 = i9 & 14;
                    if (i29 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z14 | z15;
                    objO4 = composer3.O();
                    if (z16) {
                        objO4 = new Function1() { // from class: g1.jb
                            public final Object invoke(Object obj) {
                                return lb.h(function2, str, (l2) obj);
                            }
                        };
                        composer3.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.jb
                            public final Object invoke(Object obj) {
                                return lb.h(function2, str, (l2) obj);
                            }
                        };
                        composer3.I(objO4);
                    }
                    m2 m2Var6 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                    int i315 = i9;
                    he heVar9 = heVar3;
                    Function2<? super Composer, ? super Integer, Unit> function1111 = function7;
                    s1.b bVarE6 = s1.v.e(-813926844, true, new a(str, z113, mVar10, function1111, function1110, function119, heVar9, zBooleanValue), composer3, 54);
                    int i316 = i29 | 102236160 | (i315 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                    int i317 = i315 >> 9;
                    Composer composer9 = composer3;
                    s.h(str, function1, modifierF6, z113, false, textStyleK6, keyboardOptions6, m2Var6, true, 0, 0, null, null, mVar10, solidColor6, bVarE6, composer9, i316 | (i317 & 7168), 196608, 7696);
                    composer2 = composer9;
                    if (z6) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Boolean boolValueOf6 = Boolean.valueOf(z6);
                    zW = composer2.w(z17) | composer2.R(iVar);
                    objO5 = composer2.O();
                    if (zW) {
                        objO5 = new b(z17, iVar, null);
                        composer2.I(objO5);
                    } else {
                        objO5 = new b(z17, iVar, null);
                        composer2.I(objO5);
                    }
                    p008k1.Function0.g(boolValueOf6, (Function2) objO5, composer2, i317 & 14);
                    if (d.P()) {
                        d.X();
                    }
                    z9 = z113;
                    mVar2 = mVar3;
                    modifier2 = modifier9;
                    heVar2 = heVar9;
                    function10 = function1111;
                    function8 = function1110;
                    function9 = function119;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    function8 = function5;
                    function9 = function6;
                    heVar2 = heVar;
                    mVar2 = mVar;
                    function10 = function7;
                    z9 = z7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.kb
                        public final Object invoke(Object obj, Object obj2) {
                            return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i7 & 6) == 0) {
                i23 = i7 | (((i8 & 1024) == 0 || !composerD.changed(heVar)) ? 2 : 4);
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
                    if (composerD.changed(mVar)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
            }
            i27 = i23;
            if ((i8 & 4096) != 0) {
                if ((i7 & 384) == 0) {
                    i27 |= composerD.changed(this) ? 256 : 128;
                }
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i15 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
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
                            heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                            composer3 = composerD;
                            i27 &= -15;
                        } else {
                            composer3 = composerD;
                            heVarQ = heVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i15 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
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
                            heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                            composer3 = composerD;
                            i27 &= -15;
                        } else {
                            composer3 = composerD;
                            heVarQ = heVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                        }
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                    }
                    if (mVar3 == null) {
                        composer3.v(1923851092);
                        objO6 = composer3.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = l.a();
                            composer3.I(objO6);
                        }
                        mVar4 = (m) objO6;
                        composer3.t();
                    } else {
                        composer3.v(1586079715);
                        composer3.t();
                        mVar4 = mVar3;
                    }
                    zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                    objO = composer3.O();
                    companion = Composer.INSTANCE;
                    m mVar11 = mVar4;
                    if (objO == companion.a()) {
                        objO = new k();
                        composer3.I(objO);
                    }
                    k kVar7 = (k) objO;
                    iVar = (i) composer3.p(g1.g());
                    a2.Companion companion8 = a2.INSTANCE;
                    Function2<? super Composer, ? super Integer, Unit> function1112 = function13;
                    strB = b2.b(a2.a(ra.H), composer3, 0);
                    Function2<? super Composer, ? super Integer, Unit> function1113 = function11;
                    strB2 = b2.b(a2.a(ra.K), composer3, 0);
                    jH = ((TextStyle) composer3.p(af.i())).h();
                    if (jH == 16) {
                        jH = heVar3.p(z11, false, zBooleanValue);
                    }
                    long j12 = jH;
                    Modifier modifier10 = modifier3;
                    Modifier modifierA13 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar7);
                    boolean z114 = z11;
                    if ((57344 & i9) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objO2 = composer3.O();
                    if (z12) {
                        objO2 = new Function1() { // from class: g1.hb
                            public final Object invoke(Object obj) {
                                return lb.f(function3, (q) obj);
                            }
                        };
                        composer3.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.hb
                            public final Object invoke(Object obj) {
                                return lb.f(function3, (q) obj);
                            }
                        };
                        composer3.I(objO2);
                    }
                    Modifier modifierA14 = androidx.compose.ui.focus.b.a(modifierA13, (Function1) objO2);
                    boolean zChanged8 = composer3.changed(strB);
                    if ((i9 & 7168) == 2048) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zChanged = z13 | zChanged8 | composer3.changed(strB2);
                    objO3 = composer3.O();
                    if (zChanged) {
                        objO3 = new Function1() { // from class: g1.ib
                            public final Object invoke(Object obj) {
                                return lb.g(strB, z6, strB2, (f0) obj);
                            }
                        };
                        composer3.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: g1.ib
                            public final Object invoke(Object obj) {
                                return lb.g(strB, z6, strB2, (f0) obj);
                            }
                        };
                        composer3.I(objO3);
                    }
                    Modifier modifierF7 = u.f(modifierA14, false, (Function1) objO3, 1, null);
                    TextStyle textStyleK7 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j12, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                    SolidColor solidColor7 = new SolidColor(heVar3.f(false), null);
                    KeyboardOptions keyboardOptions7 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                    if ((i9 & 896) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    i29 = i9 & 14;
                    if (i29 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z14 | z15;
                    objO4 = composer3.O();
                    if (z16) {
                        objO4 = new Function1() { // from class: g1.jb
                            public final Object invoke(Object obj) {
                                return lb.h(function2, str, (l2) obj);
                            }
                        };
                        composer3.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.jb
                            public final Object invoke(Object obj) {
                                return lb.h(function2, str, (l2) obj);
                            }
                        };
                        composer3.I(objO4);
                    }
                    m2 m2Var7 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                    int i318 = i9;
                    he heVar10 = heVar3;
                    Function2<? super Composer, ? super Integer, Unit> function1114 = function7;
                    s1.b bVarE7 = s1.v.e(-813926844, true, new a(str, z114, mVar11, function1114, function1113, function1112, heVar10, zBooleanValue), composer3, 54);
                    int i319 = i29 | 102236160 | (i318 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                    int i3110 = i318 >> 9;
                    Composer composer10 = composer3;
                    s.h(str, function1, modifierF7, z114, false, textStyleK7, keyboardOptions7, m2Var7, true, 0, 0, null, null, mVar11, solidColor7, bVarE7, composer10, i319 | (i3110 & 7168), 196608, 7696);
                    composer2 = composer10;
                    if (z6) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Boolean boolValueOf7 = Boolean.valueOf(z6);
                    zW = composer2.w(z17) | composer2.R(iVar);
                    objO5 = composer2.O();
                    if (zW) {
                        objO5 = new b(z17, iVar, null);
                        composer2.I(objO5);
                    } else {
                        objO5 = new b(z17, iVar, null);
                        composer2.I(objO5);
                    }
                    p008k1.Function0.g(boolValueOf7, (Function2) objO5, composer2, i3110 & 14);
                    if (d.P()) {
                        d.X();
                    }
                    z9 = z114;
                    mVar2 = mVar3;
                    modifier2 = modifier10;
                    heVar2 = heVar10;
                    function10 = function1114;
                    function8 = function1113;
                    function9 = function1112;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    function8 = function5;
                    function9 = function6;
                    heVar2 = heVar;
                    mVar2 = mVar;
                    function10 = function7;
                    z9 = z7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.kb
                        public final Object invoke(Object obj, Object obj2) {
                            return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i27 |= 384;
            if ((i9 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (composerD.g(z8, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i15 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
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
                        heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                        composer3 = composerD;
                        i27 &= -15;
                    } else {
                        composer3 = composerD;
                        heVarQ = heVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                    }
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i15 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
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
                        heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                        composer3 = composerD;
                        i27 &= -15;
                    } else {
                        composer3 = composerD;
                        heVarQ = heVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                    }
                }
                composer3.J();
                if (d.P()) {
                    d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                }
                if (mVar3 == null) {
                    composer3.v(1923851092);
                    objO6 = composer3.O();
                    if (objO6 == Composer.INSTANCE.a()) {
                        objO6 = l.a();
                        composer3.I(objO6);
                    }
                    mVar4 = (m) objO6;
                    composer3.t();
                } else {
                    composer3.v(1586079715);
                    composer3.t();
                    mVar4 = mVar3;
                }
                zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                objO = composer3.O();
                companion = Composer.INSTANCE;
                m mVar12 = mVar4;
                if (objO == companion.a()) {
                    objO = new k();
                    composer3.I(objO);
                }
                k kVar8 = (k) objO;
                iVar = (i) composer3.p(g1.g());
                a2.Companion companion9 = a2.INSTANCE;
                Function2<? super Composer, ? super Integer, Unit> function1115 = function13;
                strB = b2.b(a2.a(ra.H), composer3, 0);
                Function2<? super Composer, ? super Integer, Unit> function1116 = function11;
                strB2 = b2.b(a2.a(ra.K), composer3, 0);
                jH = ((TextStyle) composer3.p(af.i())).h();
                if (jH == 16) {
                    jH = heVar3.p(z11, false, zBooleanValue);
                }
                long j13 = jH;
                Modifier modifier11 = modifier3;
                Modifier modifierA15 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar8);
                boolean z115 = z11;
                if ((57344 & i9) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objO2 = composer3.O();
                if (z12) {
                    objO2 = new Function1() { // from class: g1.hb
                        public final Object invoke(Object obj) {
                            return lb.f(function3, (q) obj);
                        }
                    };
                    composer3.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: g1.hb
                        public final Object invoke(Object obj) {
                            return lb.f(function3, (q) obj);
                        }
                    };
                    composer3.I(objO2);
                }
                Modifier modifierA16 = androidx.compose.ui.focus.b.a(modifierA15, (Function1) objO2);
                boolean zChanged9 = composer3.changed(strB);
                if ((i9 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zChanged = z13 | zChanged9 | composer3.changed(strB2);
                objO3 = composer3.O();
                if (zChanged) {
                    objO3 = new Function1() { // from class: g1.ib
                        public final Object invoke(Object obj) {
                            return lb.g(strB, z6, strB2, (f0) obj);
                        }
                    };
                    composer3.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: g1.ib
                        public final Object invoke(Object obj) {
                            return lb.g(strB, z6, strB2, (f0) obj);
                        }
                    };
                    composer3.I(objO3);
                }
                Modifier modifierF8 = u.f(modifierA16, false, (Function1) objO3, 1, null);
                TextStyle textStyleK8 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j13, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                SolidColor solidColor8 = new SolidColor(heVar3.f(false), null);
                KeyboardOptions keyboardOptions8 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                if ((i9 & 896) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                i29 = i9 & 14;
                if (i29 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z14 | z15;
                objO4 = composer3.O();
                if (z16) {
                    objO4 = new Function1() { // from class: g1.jb
                        public final Object invoke(Object obj) {
                            return lb.h(function2, str, (l2) obj);
                        }
                    };
                    composer3.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: g1.jb
                        public final Object invoke(Object obj) {
                            return lb.h(function2, str, (l2) obj);
                        }
                    };
                    composer3.I(objO4);
                }
                m2 m2Var8 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                int i3111 = i9;
                he heVar11 = heVar3;
                Function2<? super Composer, ? super Integer, Unit> function1117 = function7;
                s1.b bVarE8 = s1.v.e(-813926844, true, new a(str, z115, mVar12, function1117, function1116, function1115, heVar11, zBooleanValue), composer3, 54);
                int i3112 = i29 | 102236160 | (i3111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                int i3113 = i3111 >> 9;
                Composer composer11 = composer3;
                s.h(str, function1, modifierF8, z115, false, textStyleK8, keyboardOptions8, m2Var8, true, 0, 0, null, null, mVar12, solidColor8, bVarE8, composer11, i3112 | (i3113 & 7168), 196608, 7696);
                composer2 = composer11;
                if (z6) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                Boolean boolValueOf8 = Boolean.valueOf(z6);
                zW = composer2.w(z17) | composer2.R(iVar);
                objO5 = composer2.O();
                if (zW) {
                    objO5 = new b(z17, iVar, null);
                    composer2.I(objO5);
                } else {
                    objO5 = new b(z17, iVar, null);
                    composer2.I(objO5);
                }
                p008k1.Function0.g(boolValueOf8, (Function2) objO5, composer2, i3113 & 14);
                if (d.P()) {
                    d.X();
                }
                z9 = z115;
                mVar2 = mVar3;
                modifier2 = modifier11;
                heVar2 = heVar11;
                function10 = function1117;
                function8 = function1116;
                function9 = function1115;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                function8 = function5;
                function9 = function6;
                heVar2 = heVar;
                mVar2 = mVar;
                function10 = function7;
                z9 = z7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.kb
                    public final Object invoke(Object obj, Object obj2) {
                        return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        if ((i8 & 4) != 0) {
            i9 |= 384;
        } else if ((i6 & 384) == 0) {
            if (composerD.R(function2)) {
                i10 = 256;
            } else {
                i10 = 128;
            }
            i9 |= i10;
        }
        if ((i8 & 8) != 0) {
            i9 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (composerD.w(z6)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i9 |= i11;
        }
        if ((i8 & 16) != 0) {
            i9 |= 24576;
        } else if ((i6 & 24576) == 0) {
            if (composerD.R(function3)) {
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
            if (composerD.changed(modifier)) {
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
            if (composerD.w(z7)) {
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
                if (composerD.R(function7)) {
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
                if (composerD.R(function5)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i9 |= i20;
            }
            i21 = i8 & 512;
            if (i21 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function6)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i9 |= i22;
                }
                if ((i7 & 6) == 0) {
                    i23 = i7 | (((i8 & 1024) == 0 || !composerD.changed(heVar)) ? 2 : 4);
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
                        if (composerD.changed(mVar)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i23 |= i26;
                    }
                }
                i27 = i23;
                if ((i8 & 4096) != 0) {
                    if ((i7 & 384) == 0) {
                        i27 |= composerD.changed(this) ? 256 : 128;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i15 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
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
                                heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                                composer3 = composerD;
                                i27 &= -15;
                            } else {
                                composer3 = composerD;
                                heVarQ = heVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i15 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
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
                                heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                                composer3 = composerD;
                                i27 &= -15;
                            } else {
                                composer3 = composerD;
                                heVarQ = heVar;
                            }
                            if (i25 != 0) {
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                                i28 = i27;
                                heVar3 = heVarQ;
                                z11 = z10;
                                function13 = function12;
                            }
                        }
                        composer3.J();
                        if (d.P()) {
                            d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                        }
                        if (mVar3 == null) {
                            composer3.v(1923851092);
                            objO6 = composer3.O();
                            if (objO6 == Composer.INSTANCE.a()) {
                                objO6 = l.a();
                                composer3.I(objO6);
                            }
                            mVar4 = (m) objO6;
                            composer3.t();
                        } else {
                            composer3.v(1586079715);
                            composer3.t();
                            mVar4 = mVar3;
                        }
                        zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                        objO = composer3.O();
                        companion = Composer.INSTANCE;
                        m mVar13 = mVar4;
                        if (objO == companion.a()) {
                            objO = new k();
                            composer3.I(objO);
                        }
                        k kVar9 = (k) objO;
                        iVar = (i) composer3.p(g1.g());
                        a2.Companion companion10 = a2.INSTANCE;
                        Function2<? super Composer, ? super Integer, Unit> function1118 = function13;
                        strB = b2.b(a2.a(ra.H), composer3, 0);
                        Function2<? super Composer, ? super Integer, Unit> function1119 = function11;
                        strB2 = b2.b(a2.a(ra.K), composer3, 0);
                        jH = ((TextStyle) composer3.p(af.i())).h();
                        if (jH == 16) {
                            jH = heVar3.p(z11, false, zBooleanValue);
                        }
                        long j14 = jH;
                        Modifier modifier12 = modifier3;
                        Modifier modifierA17 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar9);
                        boolean z116 = z11;
                        if ((57344 & i9) == 16384) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objO2 = composer3.O();
                        if (z12) {
                            objO2 = new Function1() { // from class: g1.hb
                                public final Object invoke(Object obj) {
                                    return lb.f(function3, (q) obj);
                                }
                            };
                            composer3.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: g1.hb
                                public final Object invoke(Object obj) {
                                    return lb.f(function3, (q) obj);
                                }
                            };
                            composer3.I(objO2);
                        }
                        Modifier modifierA18 = androidx.compose.ui.focus.b.a(modifierA17, (Function1) objO2);
                        boolean zChanged10 = composer3.changed(strB);
                        if ((i9 & 7168) == 2048) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        zChanged = z13 | zChanged10 | composer3.changed(strB2);
                        objO3 = composer3.O();
                        if (zChanged) {
                            objO3 = new Function1() { // from class: g1.ib
                                public final Object invoke(Object obj) {
                                    return lb.g(strB, z6, strB2, (f0) obj);
                                }
                            };
                            composer3.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: g1.ib
                                public final Object invoke(Object obj) {
                                    return lb.g(strB, z6, strB2, (f0) obj);
                                }
                            };
                            composer3.I(objO3);
                        }
                        Modifier modifierF9 = u.f(modifierA18, false, (Function1) objO3, 1, null);
                        TextStyle textStyleK9 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j14, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                        SolidColor solidColor9 = new SolidColor(heVar3.f(false), null);
                        KeyboardOptions keyboardOptions9 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                        if ((i9 & 896) == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        i29 = i9 & 14;
                        if (i29 == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z14 | z15;
                        objO4 = composer3.O();
                        if (z16) {
                            objO4 = new Function1() { // from class: g1.jb
                                public final Object invoke(Object obj) {
                                    return lb.h(function2, str, (l2) obj);
                                }
                            };
                            composer3.I(objO4);
                        } else {
                            objO4 = new Function1() { // from class: g1.jb
                                public final Object invoke(Object obj) {
                                    return lb.h(function2, str, (l2) obj);
                                }
                            };
                            composer3.I(objO4);
                        }
                        m2 m2Var9 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                        int i3114 = i9;
                        he heVar12 = heVar3;
                        Function2<? super Composer, ? super Integer, Unit> function11110 = function7;
                        s1.b bVarE9 = s1.v.e(-813926844, true, new a(str, z116, mVar13, function11110, function1119, function1118, heVar12, zBooleanValue), composer3, 54);
                        int i3115 = i29 | 102236160 | (i3114 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                        int i3116 = i3114 >> 9;
                        Composer composer12 = composer3;
                        s.h(str, function1, modifierF9, z116, false, textStyleK9, keyboardOptions9, m2Var9, true, 0, 0, null, null, mVar13, solidColor9, bVarE9, composer12, i3115 | (i3116 & 7168), 196608, 7696);
                        composer2 = composer12;
                        if (z6) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        Boolean boolValueOf9 = Boolean.valueOf(z6);
                        zW = composer2.w(z17) | composer2.R(iVar);
                        objO5 = composer2.O();
                        if (zW) {
                            objO5 = new b(z17, iVar, null);
                            composer2.I(objO5);
                        } else {
                            objO5 = new b(z17, iVar, null);
                            composer2.I(objO5);
                        }
                        p008k1.Function0.g(boolValueOf9, (Function2) objO5, composer2, i3116 & 14);
                        if (d.P()) {
                            d.X();
                        }
                        z9 = z116;
                        mVar2 = mVar3;
                        modifier2 = modifier12;
                        heVar2 = heVar12;
                        function10 = function11110;
                        function8 = function1119;
                        function9 = function1118;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        modifier2 = modifier;
                        function8 = function5;
                        function9 = function6;
                        heVar2 = heVar;
                        mVar2 = mVar;
                        function10 = function7;
                        z9 = z7;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.kb
                            public final Object invoke(Object obj, Object obj2) {
                                return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i27 |= 384;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i15 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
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
                            heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                            composer3 = composerD;
                            i27 &= -15;
                        } else {
                            composer3 = composerD;
                            heVarQ = heVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i15 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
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
                            heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                            composer3 = composerD;
                            i27 &= -15;
                        } else {
                            composer3 = composerD;
                            heVarQ = heVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                        }
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                    }
                    if (mVar3 == null) {
                        composer3.v(1923851092);
                        objO6 = composer3.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = l.a();
                            composer3.I(objO6);
                        }
                        mVar4 = (m) objO6;
                        composer3.t();
                    } else {
                        composer3.v(1586079715);
                        composer3.t();
                        mVar4 = mVar3;
                    }
                    zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                    objO = composer3.O();
                    companion = Composer.INSTANCE;
                    m mVar14 = mVar4;
                    if (objO == companion.a()) {
                        objO = new k();
                        composer3.I(objO);
                    }
                    k kVar10 = (k) objO;
                    iVar = (i) composer3.p(g1.g());
                    a2.Companion companion11 = a2.INSTANCE;
                    Function2<? super Composer, ? super Integer, Unit> function11111 = function13;
                    strB = b2.b(a2.a(ra.H), composer3, 0);
                    Function2<? super Composer, ? super Integer, Unit> function11112 = function11;
                    strB2 = b2.b(a2.a(ra.K), composer3, 0);
                    jH = ((TextStyle) composer3.p(af.i())).h();
                    if (jH == 16) {
                        jH = heVar3.p(z11, false, zBooleanValue);
                    }
                    long j15 = jH;
                    Modifier modifier13 = modifier3;
                    Modifier modifierA19 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar10);
                    boolean z117 = z11;
                    if ((57344 & i9) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objO2 = composer3.O();
                    if (z12) {
                        objO2 = new Function1() { // from class: g1.hb
                            public final Object invoke(Object obj) {
                                return lb.f(function3, (q) obj);
                            }
                        };
                        composer3.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.hb
                            public final Object invoke(Object obj) {
                                return lb.f(function3, (q) obj);
                            }
                        };
                        composer3.I(objO2);
                    }
                    Modifier modifierA110 = androidx.compose.ui.focus.b.a(modifierA19, (Function1) objO2);
                    boolean zChanged11 = composer3.changed(strB);
                    if ((i9 & 7168) == 2048) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zChanged = z13 | zChanged11 | composer3.changed(strB2);
                    objO3 = composer3.O();
                    if (zChanged) {
                        objO3 = new Function1() { // from class: g1.ib
                            public final Object invoke(Object obj) {
                                return lb.g(strB, z6, strB2, (f0) obj);
                            }
                        };
                        composer3.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: g1.ib
                            public final Object invoke(Object obj) {
                                return lb.g(strB, z6, strB2, (f0) obj);
                            }
                        };
                        composer3.I(objO3);
                    }
                    Modifier modifierF10 = u.f(modifierA110, false, (Function1) objO3, 1, null);
                    TextStyle textStyleK10 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j15, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                    SolidColor solidColor10 = new SolidColor(heVar3.f(false), null);
                    KeyboardOptions keyboardOptions10 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                    if ((i9 & 896) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    i29 = i9 & 14;
                    if (i29 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z14 | z15;
                    objO4 = composer3.O();
                    if (z16) {
                        objO4 = new Function1() { // from class: g1.jb
                            public final Object invoke(Object obj) {
                                return lb.h(function2, str, (l2) obj);
                            }
                        };
                        composer3.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.jb
                            public final Object invoke(Object obj) {
                                return lb.h(function2, str, (l2) obj);
                            }
                        };
                        composer3.I(objO4);
                    }
                    m2 m2Var10 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                    int i3117 = i9;
                    he heVar13 = heVar3;
                    Function2<? super Composer, ? super Integer, Unit> function11113 = function7;
                    s1.b bVarE10 = s1.v.e(-813926844, true, new a(str, z117, mVar14, function11113, function11112, function11111, heVar13, zBooleanValue), composer3, 54);
                    int i3118 = i29 | 102236160 | (i3117 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                    int i3119 = i3117 >> 9;
                    Composer composer13 = composer3;
                    s.h(str, function1, modifierF10, z117, false, textStyleK10, keyboardOptions10, m2Var10, true, 0, 0, null, null, mVar14, solidColor10, bVarE10, composer13, i3118 | (i3119 & 7168), 196608, 7696);
                    composer2 = composer13;
                    if (z6) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Boolean boolValueOf10 = Boolean.valueOf(z6);
                    zW = composer2.w(z17) | composer2.R(iVar);
                    objO5 = composer2.O();
                    if (zW) {
                        objO5 = new b(z17, iVar, null);
                        composer2.I(objO5);
                    } else {
                        objO5 = new b(z17, iVar, null);
                        composer2.I(objO5);
                    }
                    p008k1.Function0.g(boolValueOf10, (Function2) objO5, composer2, i3119 & 14);
                    if (d.P()) {
                        d.X();
                    }
                    z9 = z117;
                    mVar2 = mVar3;
                    modifier2 = modifier13;
                    heVar2 = heVar13;
                    function10 = function11113;
                    function8 = function11112;
                    function9 = function11111;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    function8 = function5;
                    function9 = function6;
                    heVar2 = heVar;
                    mVar2 = mVar;
                    function10 = function7;
                    z9 = z7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.kb
                        public final Object invoke(Object obj, Object obj2) {
                            return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i7 & 6) == 0) {
                i23 = i7 | (((i8 & 1024) == 0 || !composerD.changed(heVar)) ? 2 : 4);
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
                    if (composerD.changed(mVar)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
            }
            i27 = i23;
            if ((i8 & 4096) != 0) {
                if ((i7 & 384) == 0) {
                    i27 |= composerD.changed(this) ? 256 : 128;
                }
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i15 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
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
                            heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                            composer3 = composerD;
                            i27 &= -15;
                        } else {
                            composer3 = composerD;
                            heVarQ = heVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i15 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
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
                            heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                            composer3 = composerD;
                            i27 &= -15;
                        } else {
                            composer3 = composerD;
                            heVarQ = heVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                        }
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                    }
                    if (mVar3 == null) {
                        composer3.v(1923851092);
                        objO6 = composer3.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = l.a();
                            composer3.I(objO6);
                        }
                        mVar4 = (m) objO6;
                        composer3.t();
                    } else {
                        composer3.v(1586079715);
                        composer3.t();
                        mVar4 = mVar3;
                    }
                    zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                    objO = composer3.O();
                    companion = Composer.INSTANCE;
                    m mVar15 = mVar4;
                    if (objO == companion.a()) {
                        objO = new k();
                        composer3.I(objO);
                    }
                    k kVar11 = (k) objO;
                    iVar = (i) composer3.p(g1.g());
                    a2.Companion companion12 = a2.INSTANCE;
                    Function2<? super Composer, ? super Integer, Unit> function11114 = function13;
                    strB = b2.b(a2.a(ra.H), composer3, 0);
                    Function2<? super Composer, ? super Integer, Unit> function11115 = function11;
                    strB2 = b2.b(a2.a(ra.K), composer3, 0);
                    jH = ((TextStyle) composer3.p(af.i())).h();
                    if (jH == 16) {
                        jH = heVar3.p(z11, false, zBooleanValue);
                    }
                    long j16 = jH;
                    Modifier modifier14 = modifier3;
                    Modifier modifierA111 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar11);
                    boolean z118 = z11;
                    if ((57344 & i9) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objO2 = composer3.O();
                    if (z12) {
                        objO2 = new Function1() { // from class: g1.hb
                            public final Object invoke(Object obj) {
                                return lb.f(function3, (q) obj);
                            }
                        };
                        composer3.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.hb
                            public final Object invoke(Object obj) {
                                return lb.f(function3, (q) obj);
                            }
                        };
                        composer3.I(objO2);
                    }
                    Modifier modifierA112 = androidx.compose.ui.focus.b.a(modifierA111, (Function1) objO2);
                    boolean zChanged12 = composer3.changed(strB);
                    if ((i9 & 7168) == 2048) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zChanged = z13 | zChanged12 | composer3.changed(strB2);
                    objO3 = composer3.O();
                    if (zChanged) {
                        objO3 = new Function1() { // from class: g1.ib
                            public final Object invoke(Object obj) {
                                return lb.g(strB, z6, strB2, (f0) obj);
                            }
                        };
                        composer3.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: g1.ib
                            public final Object invoke(Object obj) {
                                return lb.g(strB, z6, strB2, (f0) obj);
                            }
                        };
                        composer3.I(objO3);
                    }
                    Modifier modifierF11 = u.f(modifierA112, false, (Function1) objO3, 1, null);
                    TextStyle textStyleK11 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j16, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                    SolidColor solidColor11 = new SolidColor(heVar3.f(false), null);
                    KeyboardOptions keyboardOptions11 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                    if ((i9 & 896) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    i29 = i9 & 14;
                    if (i29 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z14 | z15;
                    objO4 = composer3.O();
                    if (z16) {
                        objO4 = new Function1() { // from class: g1.jb
                            public final Object invoke(Object obj) {
                                return lb.h(function2, str, (l2) obj);
                            }
                        };
                        composer3.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.jb
                            public final Object invoke(Object obj) {
                                return lb.h(function2, str, (l2) obj);
                            }
                        };
                        composer3.I(objO4);
                    }
                    m2 m2Var11 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                    int i31110 = i9;
                    he heVar14 = heVar3;
                    Function2<? super Composer, ? super Integer, Unit> function11116 = function7;
                    s1.b bVarE11 = s1.v.e(-813926844, true, new a(str, z118, mVar15, function11116, function11115, function11114, heVar14, zBooleanValue), composer3, 54);
                    int i31111 = i29 | 102236160 | (i31110 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                    int i31112 = i31110 >> 9;
                    Composer composer14 = composer3;
                    s.h(str, function1, modifierF11, z118, false, textStyleK11, keyboardOptions11, m2Var11, true, 0, 0, null, null, mVar15, solidColor11, bVarE11, composer14, i31111 | (i31112 & 7168), 196608, 7696);
                    composer2 = composer14;
                    if (z6) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Boolean boolValueOf11 = Boolean.valueOf(z6);
                    zW = composer2.w(z17) | composer2.R(iVar);
                    objO5 = composer2.O();
                    if (zW) {
                        objO5 = new b(z17, iVar, null);
                        composer2.I(objO5);
                    } else {
                        objO5 = new b(z17, iVar, null);
                        composer2.I(objO5);
                    }
                    p008k1.Function0.g(boolValueOf11, (Function2) objO5, composer2, i31112 & 14);
                    if (d.P()) {
                        d.X();
                    }
                    z9 = z118;
                    mVar2 = mVar3;
                    modifier2 = modifier14;
                    heVar2 = heVar14;
                    function10 = function11116;
                    function8 = function11115;
                    function9 = function11114;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    function8 = function5;
                    function9 = function6;
                    heVar2 = heVar;
                    mVar2 = mVar;
                    function10 = function7;
                    z9 = z7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.kb
                        public final Object invoke(Object obj, Object obj2) {
                            return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i27 |= 384;
            if ((i9 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (composerD.g(z8, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i15 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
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
                        heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                        composer3 = composerD;
                        i27 &= -15;
                    } else {
                        composer3 = composerD;
                        heVarQ = heVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                    }
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i15 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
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
                        heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                        composer3 = composerD;
                        i27 &= -15;
                    } else {
                        composer3 = composerD;
                        heVarQ = heVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                    }
                }
                composer3.J();
                if (d.P()) {
                    d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                }
                if (mVar3 == null) {
                    composer3.v(1923851092);
                    objO6 = composer3.O();
                    if (objO6 == Composer.INSTANCE.a()) {
                        objO6 = l.a();
                        composer3.I(objO6);
                    }
                    mVar4 = (m) objO6;
                    composer3.t();
                } else {
                    composer3.v(1586079715);
                    composer3.t();
                    mVar4 = mVar3;
                }
                zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                objO = composer3.O();
                companion = Composer.INSTANCE;
                m mVar16 = mVar4;
                if (objO == companion.a()) {
                    objO = new k();
                    composer3.I(objO);
                }
                k kVar12 = (k) objO;
                iVar = (i) composer3.p(g1.g());
                a2.Companion companion13 = a2.INSTANCE;
                Function2<? super Composer, ? super Integer, Unit> function11117 = function13;
                strB = b2.b(a2.a(ra.H), composer3, 0);
                Function2<? super Composer, ? super Integer, Unit> function11118 = function11;
                strB2 = b2.b(a2.a(ra.K), composer3, 0);
                jH = ((TextStyle) composer3.p(af.i())).h();
                if (jH == 16) {
                    jH = heVar3.p(z11, false, zBooleanValue);
                }
                long j17 = jH;
                Modifier modifier15 = modifier3;
                Modifier modifierA113 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar12);
                boolean z119 = z11;
                if ((57344 & i9) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objO2 = composer3.O();
                if (z12) {
                    objO2 = new Function1() { // from class: g1.hb
                        public final Object invoke(Object obj) {
                            return lb.f(function3, (q) obj);
                        }
                    };
                    composer3.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: g1.hb
                        public final Object invoke(Object obj) {
                            return lb.f(function3, (q) obj);
                        }
                    };
                    composer3.I(objO2);
                }
                Modifier modifierA114 = androidx.compose.ui.focus.b.a(modifierA113, (Function1) objO2);
                boolean zChanged13 = composer3.changed(strB);
                if ((i9 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zChanged = z13 | zChanged13 | composer3.changed(strB2);
                objO3 = composer3.O();
                if (zChanged) {
                    objO3 = new Function1() { // from class: g1.ib
                        public final Object invoke(Object obj) {
                            return lb.g(strB, z6, strB2, (f0) obj);
                        }
                    };
                    composer3.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: g1.ib
                        public final Object invoke(Object obj) {
                            return lb.g(strB, z6, strB2, (f0) obj);
                        }
                    };
                    composer3.I(objO3);
                }
                Modifier modifierF12 = u.f(modifierA114, false, (Function1) objO3, 1, null);
                TextStyle textStyleK12 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j17, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                SolidColor solidColor12 = new SolidColor(heVar3.f(false), null);
                KeyboardOptions keyboardOptions12 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                if ((i9 & 896) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                i29 = i9 & 14;
                if (i29 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z14 | z15;
                objO4 = composer3.O();
                if (z16) {
                    objO4 = new Function1() { // from class: g1.jb
                        public final Object invoke(Object obj) {
                            return lb.h(function2, str, (l2) obj);
                        }
                    };
                    composer3.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: g1.jb
                        public final Object invoke(Object obj) {
                            return lb.h(function2, str, (l2) obj);
                        }
                    };
                    composer3.I(objO4);
                }
                m2 m2Var12 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                int i31113 = i9;
                he heVar15 = heVar3;
                Function2<? super Composer, ? super Integer, Unit> function11119 = function7;
                s1.b bVarE12 = s1.v.e(-813926844, true, new a(str, z119, mVar16, function11119, function11118, function11117, heVar15, zBooleanValue), composer3, 54);
                int i31114 = i29 | 102236160 | (i31113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                int i31115 = i31113 >> 9;
                Composer composer15 = composer3;
                s.h(str, function1, modifierF12, z119, false, textStyleK12, keyboardOptions12, m2Var12, true, 0, 0, null, null, mVar16, solidColor12, bVarE12, composer15, i31114 | (i31115 & 7168), 196608, 7696);
                composer2 = composer15;
                if (z6) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                Boolean boolValueOf12 = Boolean.valueOf(z6);
                zW = composer2.w(z17) | composer2.R(iVar);
                objO5 = composer2.O();
                if (zW) {
                    objO5 = new b(z17, iVar, null);
                    composer2.I(objO5);
                } else {
                    objO5 = new b(z17, iVar, null);
                    composer2.I(objO5);
                }
                p008k1.Function0.g(boolValueOf12, (Function2) objO5, composer2, i31115 & 14);
                if (d.P()) {
                    d.X();
                }
                z9 = z119;
                mVar2 = mVar3;
                modifier2 = modifier15;
                heVar2 = heVar15;
                function10 = function11119;
                function8 = function11118;
                function9 = function11117;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                function8 = function5;
                function9 = function6;
                heVar2 = heVar;
                mVar2 = mVar;
                function10 = function7;
                z9 = z7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.kb
                    public final Object invoke(Object obj, Object obj2) {
                        return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 100663296;
        i21 = i8 & 512;
        if (i21 != 0) {
            if ((i6 & 805306368) == 0) {
                if (composerD.R(function6)) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i9 |= i22;
            }
            if ((i7 & 6) == 0) {
                i23 = i7 | (((i8 & 1024) == 0 || !composerD.changed(heVar)) ? 2 : 4);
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
                    if (composerD.changed(mVar)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i23 |= i26;
                }
            }
            i27 = i23;
            if ((i8 & 4096) != 0) {
                if ((i7 & 384) == 0) {
                    i27 |= composerD.changed(this) ? 256 : 128;
                }
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i15 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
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
                            heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                            composer3 = composerD;
                            i27 &= -15;
                        } else {
                            composer3 = composerD;
                            heVarQ = heVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i15 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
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
                            heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                            composer3 = composerD;
                            i27 &= -15;
                        } else {
                            composer3 = composerD;
                            heVarQ = heVar;
                        }
                        if (i25 != 0) {
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                            i28 = i27;
                            heVar3 = heVarQ;
                            z11 = z10;
                            function13 = function12;
                        }
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                    }
                    if (mVar3 == null) {
                        composer3.v(1923851092);
                        objO6 = composer3.O();
                        if (objO6 == Composer.INSTANCE.a()) {
                            objO6 = l.a();
                            composer3.I(objO6);
                        }
                        mVar4 = (m) objO6;
                        composer3.t();
                    } else {
                        composer3.v(1586079715);
                        composer3.t();
                        mVar4 = mVar3;
                    }
                    zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                    objO = composer3.O();
                    companion = Composer.INSTANCE;
                    m mVar17 = mVar4;
                    if (objO == companion.a()) {
                        objO = new k();
                        composer3.I(objO);
                    }
                    k kVar13 = (k) objO;
                    iVar = (i) composer3.p(g1.g());
                    a2.Companion companion14 = a2.INSTANCE;
                    Function2<? super Composer, ? super Integer, Unit> function111110 = function13;
                    strB = b2.b(a2.a(ra.H), composer3, 0);
                    Function2<? super Composer, ? super Integer, Unit> function111111 = function11;
                    strB2 = b2.b(a2.a(ra.K), composer3, 0);
                    jH = ((TextStyle) composer3.p(af.i())).h();
                    if (jH == 16) {
                        jH = heVar3.p(z11, false, zBooleanValue);
                    }
                    long j18 = jH;
                    Modifier modifier16 = modifier3;
                    Modifier modifierA115 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar13);
                    boolean z1110 = z11;
                    if ((57344 & i9) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objO2 = composer3.O();
                    if (z12) {
                        objO2 = new Function1() { // from class: g1.hb
                            public final Object invoke(Object obj) {
                                return lb.f(function3, (q) obj);
                            }
                        };
                        composer3.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: g1.hb
                            public final Object invoke(Object obj) {
                                return lb.f(function3, (q) obj);
                            }
                        };
                        composer3.I(objO2);
                    }
                    Modifier modifierA116 = androidx.compose.ui.focus.b.a(modifierA115, (Function1) objO2);
                    boolean zChanged14 = composer3.changed(strB);
                    if ((i9 & 7168) == 2048) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zChanged = z13 | zChanged14 | composer3.changed(strB2);
                    objO3 = composer3.O();
                    if (zChanged) {
                        objO3 = new Function1() { // from class: g1.ib
                            public final Object invoke(Object obj) {
                                return lb.g(strB, z6, strB2, (f0) obj);
                            }
                        };
                        composer3.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: g1.ib
                            public final Object invoke(Object obj) {
                                return lb.g(strB, z6, strB2, (f0) obj);
                            }
                        };
                        composer3.I(objO3);
                    }
                    Modifier modifierF13 = u.f(modifierA116, false, (Function1) objO3, 1, null);
                    TextStyle textStyleK13 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j18, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                    SolidColor solidColor13 = new SolidColor(heVar3.f(false), null);
                    KeyboardOptions keyboardOptions13 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                    if ((i9 & 896) == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    i29 = i9 & 14;
                    if (i29 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z14 | z15;
                    objO4 = composer3.O();
                    if (z16) {
                        objO4 = new Function1() { // from class: g1.jb
                            public final Object invoke(Object obj) {
                                return lb.h(function2, str, (l2) obj);
                            }
                        };
                        composer3.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: g1.jb
                            public final Object invoke(Object obj) {
                                return lb.h(function2, str, (l2) obj);
                            }
                        };
                        composer3.I(objO4);
                    }
                    m2 m2Var13 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                    int i31116 = i9;
                    he heVar16 = heVar3;
                    Function2<? super Composer, ? super Integer, Unit> function111112 = function7;
                    s1.b bVarE13 = s1.v.e(-813926844, true, new a(str, z1110, mVar17, function111112, function111111, function111110, heVar16, zBooleanValue), composer3, 54);
                    int i31117 = i29 | 102236160 | (i31116 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                    int i31118 = i31116 >> 9;
                    Composer composer16 = composer3;
                    s.h(str, function1, modifierF13, z1110, false, textStyleK13, keyboardOptions13, m2Var13, true, 0, 0, null, null, mVar17, solidColor13, bVarE13, composer16, i31117 | (i31118 & 7168), 196608, 7696);
                    composer2 = composer16;
                    if (z6) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Boolean boolValueOf13 = Boolean.valueOf(z6);
                    zW = composer2.w(z17) | composer2.R(iVar);
                    objO5 = composer2.O();
                    if (zW) {
                        objO5 = new b(z17, iVar, null);
                        composer2.I(objO5);
                    } else {
                        objO5 = new b(z17, iVar, null);
                        composer2.I(objO5);
                    }
                    p008k1.Function0.g(boolValueOf13, (Function2) objO5, composer2, i31118 & 14);
                    if (d.P()) {
                        d.X();
                    }
                    z9 = z1110;
                    mVar2 = mVar3;
                    modifier2 = modifier16;
                    heVar2 = heVar16;
                    function10 = function111112;
                    function8 = function111111;
                    function9 = function111110;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier2 = modifier;
                    function8 = function5;
                    function9 = function6;
                    heVar2 = heVar;
                    mVar2 = mVar;
                    function10 = function7;
                    z9 = z7;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.kb
                        public final Object invoke(Object obj, Object obj2) {
                            return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i27 |= 384;
            if ((i9 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (composerD.g(z8, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i15 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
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
                        heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                        composer3 = composerD;
                        i27 &= -15;
                    } else {
                        composer3 = composerD;
                        heVarQ = heVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                    }
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i15 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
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
                        heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                        composer3 = composerD;
                        i27 &= -15;
                    } else {
                        composer3 = composerD;
                        heVarQ = heVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                    }
                }
                composer3.J();
                if (d.P()) {
                    d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                }
                if (mVar3 == null) {
                    composer3.v(1923851092);
                    objO6 = composer3.O();
                    if (objO6 == Composer.INSTANCE.a()) {
                        objO6 = l.a();
                        composer3.I(objO6);
                    }
                    mVar4 = (m) objO6;
                    composer3.t();
                } else {
                    composer3.v(1586079715);
                    composer3.t();
                    mVar4 = mVar3;
                }
                zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                objO = composer3.O();
                companion = Composer.INSTANCE;
                m mVar18 = mVar4;
                if (objO == companion.a()) {
                    objO = new k();
                    composer3.I(objO);
                }
                k kVar14 = (k) objO;
                iVar = (i) composer3.p(g1.g());
                a2.Companion companion15 = a2.INSTANCE;
                Function2<? super Composer, ? super Integer, Unit> function111113 = function13;
                strB = b2.b(a2.a(ra.H), composer3, 0);
                Function2<? super Composer, ? super Integer, Unit> function111114 = function11;
                strB2 = b2.b(a2.a(ra.K), composer3, 0);
                jH = ((TextStyle) composer3.p(af.i())).h();
                if (jH == 16) {
                    jH = heVar3.p(z11, false, zBooleanValue);
                }
                long j19 = jH;
                Modifier modifier17 = modifier3;
                Modifier modifierA117 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar14);
                boolean z1111 = z11;
                if ((57344 & i9) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objO2 = composer3.O();
                if (z12) {
                    objO2 = new Function1() { // from class: g1.hb
                        public final Object invoke(Object obj) {
                            return lb.f(function3, (q) obj);
                        }
                    };
                    composer3.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: g1.hb
                        public final Object invoke(Object obj) {
                            return lb.f(function3, (q) obj);
                        }
                    };
                    composer3.I(objO2);
                }
                Modifier modifierA118 = androidx.compose.ui.focus.b.a(modifierA117, (Function1) objO2);
                boolean zChanged15 = composer3.changed(strB);
                if ((i9 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zChanged = z13 | zChanged15 | composer3.changed(strB2);
                objO3 = composer3.O();
                if (zChanged) {
                    objO3 = new Function1() { // from class: g1.ib
                        public final Object invoke(Object obj) {
                            return lb.g(strB, z6, strB2, (f0) obj);
                        }
                    };
                    composer3.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: g1.ib
                        public final Object invoke(Object obj) {
                            return lb.g(strB, z6, strB2, (f0) obj);
                        }
                    };
                    composer3.I(objO3);
                }
                Modifier modifierF14 = u.f(modifierA118, false, (Function1) objO3, 1, null);
                TextStyle textStyleK14 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j19, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                SolidColor solidColor14 = new SolidColor(heVar3.f(false), null);
                KeyboardOptions keyboardOptions14 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                if ((i9 & 896) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                i29 = i9 & 14;
                if (i29 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z14 | z15;
                objO4 = composer3.O();
                if (z16) {
                    objO4 = new Function1() { // from class: g1.jb
                        public final Object invoke(Object obj) {
                            return lb.h(function2, str, (l2) obj);
                        }
                    };
                    composer3.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: g1.jb
                        public final Object invoke(Object obj) {
                            return lb.h(function2, str, (l2) obj);
                        }
                    };
                    composer3.I(objO4);
                }
                m2 m2Var14 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                int i31119 = i9;
                he heVar17 = heVar3;
                Function2<? super Composer, ? super Integer, Unit> function111115 = function7;
                s1.b bVarE14 = s1.v.e(-813926844, true, new a(str, z1111, mVar18, function111115, function111114, function111113, heVar17, zBooleanValue), composer3, 54);
                int i311110 = i29 | 102236160 | (i31119 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                int i311111 = i31119 >> 9;
                Composer composer17 = composer3;
                s.h(str, function1, modifierF14, z1111, false, textStyleK14, keyboardOptions14, m2Var14, true, 0, 0, null, null, mVar18, solidColor14, bVarE14, composer17, i311110 | (i311111 & 7168), 196608, 7696);
                composer2 = composer17;
                if (z6) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                Boolean boolValueOf14 = Boolean.valueOf(z6);
                zW = composer2.w(z17) | composer2.R(iVar);
                objO5 = composer2.O();
                if (zW) {
                    objO5 = new b(z17, iVar, null);
                    composer2.I(objO5);
                } else {
                    objO5 = new b(z17, iVar, null);
                    composer2.I(objO5);
                }
                p008k1.Function0.g(boolValueOf14, (Function2) objO5, composer2, i311111 & 14);
                if (d.P()) {
                    d.X();
                }
                z9 = z1111;
                mVar2 = mVar3;
                modifier2 = modifier17;
                heVar2 = heVar17;
                function10 = function111115;
                function8 = function111114;
                function9 = function111113;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                function8 = function5;
                function9 = function6;
                heVar2 = heVar;
                mVar2 = mVar;
                function10 = function7;
                z9 = z7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.kb
                    public final Object invoke(Object obj, Object obj2) {
                        return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        if ((i7 & 6) == 0) {
            i23 = i7 | (((i8 & 1024) == 0 || !composerD.changed(heVar)) ? 2 : 4);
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
                if (composerD.changed(mVar)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i23 |= i26;
            }
        }
        i27 = i23;
        if ((i8 & 4096) != 0) {
            if ((i7 & 384) == 0) {
                i27 |= composerD.changed(this) ? 256 : 128;
            }
            if ((i9 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (composerD.g(z8, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i15 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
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
                        heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                        composer3 = composerD;
                        i27 &= -15;
                    } else {
                        composer3 = composerD;
                        heVarQ = heVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                    }
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i15 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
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
                        heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                        composer3 = composerD;
                        i27 &= -15;
                    } else {
                        composer3 = composerD;
                        heVarQ = heVar;
                    }
                    if (i25 != 0) {
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                        i28 = i27;
                        heVar3 = heVarQ;
                        z11 = z10;
                        function13 = function12;
                    }
                }
                composer3.J();
                if (d.P()) {
                    d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                }
                if (mVar3 == null) {
                    composer3.v(1923851092);
                    objO6 = composer3.O();
                    if (objO6 == Composer.INSTANCE.a()) {
                        objO6 = l.a();
                        composer3.I(objO6);
                    }
                    mVar4 = (m) objO6;
                    composer3.t();
                } else {
                    composer3.v(1586079715);
                    composer3.t();
                    mVar4 = mVar3;
                }
                zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
                objO = composer3.O();
                companion = Composer.INSTANCE;
                m mVar19 = mVar4;
                if (objO == companion.a()) {
                    objO = new k();
                    composer3.I(objO);
                }
                k kVar15 = (k) objO;
                iVar = (i) composer3.p(g1.g());
                a2.Companion companion16 = a2.INSTANCE;
                Function2<? super Composer, ? super Integer, Unit> function111116 = function13;
                strB = b2.b(a2.a(ra.H), composer3, 0);
                Function2<? super Composer, ? super Integer, Unit> function111117 = function11;
                strB2 = b2.b(a2.a(ra.K), composer3, 0);
                jH = ((TextStyle) composer3.p(af.i())).h();
                if (jH == 16) {
                    jH = heVar3.p(z11, false, zBooleanValue);
                }
                long j110 = jH;
                Modifier modifier18 = modifier3;
                Modifier modifierA119 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar15);
                boolean z1112 = z11;
                if ((57344 & i9) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objO2 = composer3.O();
                if (z12) {
                    objO2 = new Function1() { // from class: g1.hb
                        public final Object invoke(Object obj) {
                            return lb.f(function3, (q) obj);
                        }
                    };
                    composer3.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: g1.hb
                        public final Object invoke(Object obj) {
                            return lb.f(function3, (q) obj);
                        }
                    };
                    composer3.I(objO2);
                }
                Modifier modifierA1110 = androidx.compose.ui.focus.b.a(modifierA119, (Function1) objO2);
                boolean zChanged16 = composer3.changed(strB);
                if ((i9 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zChanged = z13 | zChanged16 | composer3.changed(strB2);
                objO3 = composer3.O();
                if (zChanged) {
                    objO3 = new Function1() { // from class: g1.ib
                        public final Object invoke(Object obj) {
                            return lb.g(strB, z6, strB2, (f0) obj);
                        }
                    };
                    composer3.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: g1.ib
                        public final Object invoke(Object obj) {
                            return lb.g(strB, z6, strB2, (f0) obj);
                        }
                    };
                    composer3.I(objO3);
                }
                Modifier modifierF15 = u.f(modifierA1110, false, (Function1) objO3, 1, null);
                TextStyle textStyleK15 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j110, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                SolidColor solidColor15 = new SolidColor(heVar3.f(false), null);
                KeyboardOptions keyboardOptions15 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
                if ((i9 & 896) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                i29 = i9 & 14;
                if (i29 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z14 | z15;
                objO4 = composer3.O();
                if (z16) {
                    objO4 = new Function1() { // from class: g1.jb
                        public final Object invoke(Object obj) {
                            return lb.h(function2, str, (l2) obj);
                        }
                    };
                    composer3.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: g1.jb
                        public final Object invoke(Object obj) {
                            return lb.h(function2, str, (l2) obj);
                        }
                    };
                    composer3.I(objO4);
                }
                m2 m2Var15 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
                int i311112 = i9;
                he heVar18 = heVar3;
                Function2<? super Composer, ? super Integer, Unit> function111118 = function7;
                s1.b bVarE15 = s1.v.e(-813926844, true, new a(str, z1112, mVar19, function111118, function111117, function111116, heVar18, zBooleanValue), composer3, 54);
                int i311113 = i29 | 102236160 | (i311112 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                int i311114 = i311112 >> 9;
                Composer composer18 = composer3;
                s.h(str, function1, modifierF15, z1112, false, textStyleK15, keyboardOptions15, m2Var15, true, 0, 0, null, null, mVar19, solidColor15, bVarE15, composer18, i311113 | (i311114 & 7168), 196608, 7696);
                composer2 = composer18;
                if (z6) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                Boolean boolValueOf15 = Boolean.valueOf(z6);
                zW = composer2.w(z17) | composer2.R(iVar);
                objO5 = composer2.O();
                if (zW) {
                    objO5 = new b(z17, iVar, null);
                    composer2.I(objO5);
                } else {
                    objO5 = new b(z17, iVar, null);
                    composer2.I(objO5);
                }
                p008k1.Function0.g(boolValueOf15, (Function2) objO5, composer2, i311114 & 14);
                if (d.P()) {
                    d.X();
                }
                z9 = z1112;
                mVar2 = mVar3;
                modifier2 = modifier18;
                heVar2 = heVar18;
                function10 = function111118;
                function8 = function111117;
                function9 = function111116;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier2 = modifier;
                function8 = function5;
                function9 = function6;
                heVar2 = heVar;
                mVar2 = mVar;
                function10 = function7;
                z9 = z7;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.kb
                    public final Object invoke(Object obj, Object obj2) {
                        return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i27 |= 384;
        if ((i9 & 306783379) == 306783378) {
            z8 = true;
        } else {
            z8 = true;
        }
        if (composerD.g(z8, i9 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i15 != 0) {
                    z10 = true;
                } else {
                    z10 = z7;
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
                    heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                    composer3 = composerD;
                    i27 &= -15;
                } else {
                    composer3 = composerD;
                    heVarQ = heVar;
                }
                if (i25 != 0) {
                    i28 = i27;
                    heVar3 = heVarQ;
                    z11 = z10;
                    function13 = function12;
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                    i28 = i27;
                    heVar3 = heVarQ;
                    z11 = z10;
                    function13 = function12;
                }
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i15 != 0) {
                    z10 = true;
                } else {
                    z10 = z7;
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
                    heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, (i27 << 3) & 7168, 8388607);
                    composer3 = composerD;
                    i27 &= -15;
                } else {
                    composer3 = composerD;
                    heVarQ = heVar;
                }
                if (i25 != 0) {
                    i28 = i27;
                    heVar3 = heVarQ;
                    z11 = z10;
                    function13 = function12;
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                    i28 = i27;
                    heVar3 = heVarQ;
                    z11 = z10;
                    function13 = function12;
                }
            }
            composer3.J();
            if (d.P()) {
                d.Y(748018311, i9, i28, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
            }
            if (mVar3 == null) {
                composer3.v(1923851092);
                objO6 = composer3.O();
                if (objO6 == Composer.INSTANCE.a()) {
                    objO6 = l.a();
                    composer3.I(objO6);
                }
                mVar4 = (m) objO6;
                composer3.t();
            } else {
                composer3.v(1586079715);
                composer3.t();
                mVar4 = mVar3;
            }
            zBooleanValue = f.a(mVar4, composer3, 0).getValue().booleanValue();
            objO = composer3.O();
            companion = Composer.INSTANCE;
            m mVar110 = mVar4;
            if (objO == companion.a()) {
                objO = new k();
                composer3.I(objO);
            }
            k kVar16 = (k) objO;
            iVar = (i) composer3.p(g1.g());
            a2.Companion companion17 = a2.INSTANCE;
            Function2<? super Composer, ? super Integer, Unit> function111119 = function13;
            strB = b2.b(a2.a(ra.H), composer3, 0);
            Function2<? super Composer, ? super Integer, Unit> function1111110 = function11;
            strB2 = b2.b(a2.a(ra.K), composer3, 0);
            jH = ((TextStyle) composer3.p(af.i())).h();
            if (jH == 16) {
                jH = heVar3.p(z11, false, zBooleanValue);
            }
            long j111 = jH;
            Modifier modifier19 = modifier3;
            Modifier modifierA1111 = androidx.compose.ui.focus.l.a(g3.v(modifier3, C0339tb.G(), InputFieldHeight, C0339tb.f14859f, 0.0f, 8, null), kVar16);
            boolean z1113 = z11;
            if ((57344 & i9) == 16384) {
                z12 = true;
            } else {
                z12 = false;
            }
            objO2 = composer3.O();
            if (z12) {
                objO2 = new Function1() { // from class: g1.hb
                    public final Object invoke(Object obj) {
                        return lb.f(function3, (q) obj);
                    }
                };
                composer3.I(objO2);
            } else {
                objO2 = new Function1() { // from class: g1.hb
                    public final Object invoke(Object obj) {
                        return lb.f(function3, (q) obj);
                    }
                };
                composer3.I(objO2);
            }
            Modifier modifierA1112 = androidx.compose.ui.focus.b.a(modifierA1111, (Function1) objO2);
            boolean zChanged17 = composer3.changed(strB);
            if ((i9 & 7168) == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            zChanged = z13 | zChanged17 | composer3.changed(strB2);
            objO3 = composer3.O();
            if (zChanged) {
                objO3 = new Function1() { // from class: g1.ib
                    public final Object invoke(Object obj) {
                        return lb.g(strB, z6, strB2, (f0) obj);
                    }
                };
                composer3.I(objO3);
            } else {
                objO3 = new Function1() { // from class: g1.ib
                    public final Object invoke(Object obj) {
                        return lb.g(strB, z6, strB2, (f0) obj);
                    }
                };
                composer3.I(objO3);
            }
            Modifier modifierF16 = u.f(modifierA1112, false, (Function1) objO3, 1, null);
            TextStyle textStyleK16 = ((TextStyle) composer3.p(af.i())).K(new TextStyle(j111, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
            SolidColor solidColor16 = new SolidColor(heVar3.f(false), null);
            KeyboardOptions keyboardOptions16 = new KeyboardOptions(0, null, 0, l3.t.INSTANCE.g(), null, null, null, 119, null);
            if ((i9 & 896) == 256) {
                z14 = true;
            } else {
                z14 = false;
            }
            i29 = i9 & 14;
            if (i29 == 4) {
                z15 = true;
            } else {
                z15 = false;
            }
            z16 = z14 | z15;
            objO4 = composer3.O();
            if (z16) {
                objO4 = new Function1() { // from class: g1.jb
                    public final Object invoke(Object obj) {
                        return lb.h(function2, str, (l2) obj);
                    }
                };
                composer3.I(objO4);
            } else {
                objO4 = new Function1() { // from class: g1.jb
                    public final Object invoke(Object obj) {
                        return lb.h(function2, str, (l2) obj);
                    }
                };
                composer3.I(objO4);
            }
            m2 m2Var16 = new m2(null, null, null, null, (Function1) objO4, null, 47, null);
            int i311115 = i9;
            he heVar19 = heVar3;
            Function2<? super Composer, ? super Integer, Unit> function1111111 = function7;
            s1.b bVarE16 = s1.v.e(-813926844, true, new a(str, z1113, mVar110, function1111111, function1111110, function111119, heVar19, zBooleanValue), composer3, 54);
            int i311116 = i29 | 102236160 | (i311115 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
            int i311117 = i311115 >> 9;
            Composer composer19 = composer3;
            s.h(str, function1, modifierF16, z1113, false, textStyleK16, keyboardOptions16, m2Var16, true, 0, 0, null, null, mVar110, solidColor16, bVarE16, composer19, i311116 | (i311117 & 7168), 196608, 7696);
            composer2 = composer19;
            if (z6) {
                z17 = false;
            } else {
                z17 = false;
            }
            Boolean boolValueOf16 = Boolean.valueOf(z6);
            zW = composer2.w(z17) | composer2.R(iVar);
            objO5 = composer2.O();
            if (zW) {
                objO5 = new b(z17, iVar, null);
                composer2.I(objO5);
            } else {
                objO5 = new b(z17, iVar, null);
                composer2.I(objO5);
            }
            p008k1.Function0.g(boolValueOf16, (Function2) objO5, composer2, i311117 & 14);
            if (d.P()) {
                d.X();
            }
            z9 = z1113;
            mVar2 = mVar3;
            modifier2 = modifier19;
            heVar2 = heVar19;
            function10 = function1111111;
            function8 = function1111110;
            function9 = function111119;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier2 = modifier;
            function8 = function5;
            function9 = function6;
            heVar2 = heVar;
            mVar2 = mVar;
            function10 = function7;
            z9 = z7;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.kb
                public final Object invoke(Object obj, Object obj2) {
                    return lb.i(this.f13783a, str, function1, function2, z6, function3, modifier2, z9, function10, function8, function9, heVar2, mVar2, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final gb j(long j6, long j7, he heVar, Composer composer, int i6, int i7) {
        he heVarQ;
        long jN = (i7 & 1) != 0 ? d2.n(k0.f17869a.a(), composer, 6) : j6;
        long jN2 = (i7 & 2) != 0 ? d2.n(l0.f17911a.a(), composer, 6) : j7;
        if ((i7 & 4) != 0) {
            heVarQ = q(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, jN, jN, jN, composer, 0, 0, (i6 & 14) | ((i6 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i6 << 6) & 896) | (i6 & 7168), 1048575);
        } else {
            heVarQ = heVar;
        }
        if (d.P()) {
            d.Y(701925149, i6, -1, "androidx.compose.material3.SearchBarDefaults.colors (SearchBar.kt:1137)");
        }
        gb gbVar = new gb(jN, jN2, heVarQ, null);
        if (d.P()) {
            d.X();
        }
        return gbVar;
    }

    @JvmName(name = "getFullScreenShape")
    public final x1 k(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-2009956471, i6, -1, "androidx.compose.material3.SearchBarDefaults.<get-fullScreenShape> (SearchBar.kt:1043)");
        }
        x1 x1VarI = bc.i(l0.f17911a.b(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return x1VarI;
    }

    public final float l() {
        return InputFieldHeight;
    }

    @JvmName(name = "getInputFieldShape")
    public final x1 m(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1770571533, i6, -1, "androidx.compose.material3.SearchBarDefaults.<get-inputFieldShape> (SearchBar.kt:1039)");
        }
        x1 x1VarI = bc.i(k0.f17869a.c(), composer, 6);
        if (d.P()) {
            d.X();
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
    public final s3 p(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1795925906, i6, -1, "androidx.compose.material3.SearchBarDefaults.<get-windowInsets> (SearchBar.kt:1053)");
        }
        s3 s3VarA = c2.a(s3.INSTANCE, composer, 6);
        z3.Companion companion = z3.INSTANCE;
        s3 s3VarJ = v3.j(s3VarA, z3.l(companion.f(), companion.g()));
        if (d.P()) {
            d.X();
        }
        return s3VarJ;
    }

    public final he q(long j6, long j7, long j8, long j9, SelectionColors selectionColors, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, Composer composer, int i6, int i7, int i8, int i9) {
        long jP;
        long jP2;
        long jP3;
        long jP4;
        long jP5;
        long jP6;
        long jN = (i9 & 1) != 0 ? d2.n(k0.f17869a.d(), composer, 6) : j6;
        long jN2 = (i9 & 2) != 0 ? d2.n(k0.f17869a.d(), composer, 6) : j7;
        if ((i9 & 4) != 0) {
            w wVar = w.f18247a;
            jP = i0.p(d2.n(wVar.g(), composer, 6), wVar.h(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jP = j8;
        }
        long jN3 = (i9 & 8) != 0 ? d2.n(w.f18247a.b(), composer, 6) : j9;
        SelectionColors selectionColors2 = (i9 & 16) != 0 ? (SelectionColors) composer.p(q2.c()) : selectionColors;
        long jN4 = (i9 & 32) != 0 ? d2.n(k0.f17869a.e(), composer, 6) : j10;
        long jN5 = (i9 & 64) != 0 ? d2.n(k0.f17869a.e(), composer, 6) : j11;
        if ((i9 & 128) != 0) {
            w wVar2 = w.f18247a;
            jP2 = i0.p(d2.n(wVar2.k(), composer, 6), wVar2.l(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jP2 = j12;
        }
        long jN6 = (i9 & 256) != 0 ? d2.n(k0.f17869a.g(), composer, 6) : j13;
        long jN7 = (i9 & 512) != 0 ? d2.n(k0.f17869a.g(), composer, 6) : j14;
        if ((i9 & 1024) != 0) {
            w wVar3 = w.f18247a;
            jP3 = i0.p(d2.n(wVar3.o(), composer, 6), wVar3.p(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jP3 = j15;
        }
        long jN8 = (i9 & 2048) != 0 ? d2.n(k0.f17869a.f(), composer, 6) : j16;
        long jN9 = (i9 & 4096) != 0 ? d2.n(k0.f17869a.f(), composer, 6) : j17;
        if ((i9 & 8192) != 0) {
            w wVar4 = w.f18247a;
            jP4 = i0.p(d2.n(wVar4.g(), composer, 6), wVar4.h(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jP4 = j18;
        }
        long jN10 = (i9 & 16384) != 0 ? d2.n(w.f18247a.F(), composer, 6) : j19;
        long jN11 = (32768 & i9) != 0 ? d2.n(w.f18247a.F(), composer, 6) : j20;
        if ((65536 & i9) != 0) {
            w wVar5 = w.f18247a;
            jP5 = i0.p(d2.n(wVar5.F(), composer, 6), wVar5.h(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jP5 = j21;
        }
        long jN12 = (131072 & i9) != 0 ? d2.n(w.f18247a.G(), composer, 6) : j22;
        long jN13 = (262144 & i9) != 0 ? d2.n(w.f18247a.G(), composer, 6) : j23;
        if ((524288 & i9) != 0) {
            w wVar6 = w.f18247a;
            jP6 = i0.p(d2.n(wVar6.G(), composer, 6), wVar6.h(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jP6 = j24;
        }
        long jN14 = (1048576 & i9) != 0 ? d2.n(k0.f17869a.a(), composer, 6) : j25;
        long jN15 = (2097152 & i9) != 0 ? d2.n(k0.f17869a.a(), composer, 6) : j26;
        long jN16 = (i9 & 4194304) != 0 ? d2.n(k0.f17869a.a(), composer, 6) : j27;
        if (d.P()) {
            d.Y(-2000124979, i6, i7, "androidx.compose.material3.SearchBarDefaults.inputFieldColors (SearchBar.kt:1220)");
        }
        int i10 = i8 << 12;
        int i11 = i7 << 3;
        int i12 = i7 << 18;
        int i13 = i7 >> 24;
        long j28 = jN2;
        he heVarH = ke.f13800a.h(jN, j28, jP, 0L, jN14, jN15, jN16, 0L, jN3, 0L, selectionColors2, 0L, 0L, 0L, 0L, jN4, jN5, jP2, 0L, jN6, jN7, jP3, 0L, 0L, 0L, 0L, 0L, jN8, jN9, jP4, 0L, 0L, 0L, 0L, 0L, jN10, jN11, jP5, 0L, jN12, jN13, jP6, 0L, composer, (i6 & 1022) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016) | ((i6 << 15) & 234881024), ((i6 >> 12) & 14) | (i6 & 458752) | (i6 & 3670016) | (i6 & 29360128) | ((i6 << 3) & 1879048192), ((i6 >> 27) & 14) | (i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i12 & 29360128) | (i12 & 234881024) | (i12 & 1879048192), (33488896 & i11) | ((i7 << 6) & 1879048192), (i13 & 14) | 3072 | (i13 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 1204058760, 2191);
        if (d.P()) {
            d.X();
        }
        return heVarH;
    }
}

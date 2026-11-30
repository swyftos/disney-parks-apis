package p004i1;

import a0.h0;
import androidx.compose.animation.f;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.i;
import f0.l;
import j3.TextStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.b0;
import m1.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.g0;
import p002g3.u;
import p008n1.b2;
import p008n1.b3;
import p008n1.h;
import p008n1.i0;
import p008n1.m;
import p008n1.q4;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import p010z.e;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\u001a£\u0001\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00002\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a¹\u0001\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\b\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a}\u0010$\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b$\u0010%\u001a?\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020 H\u0003¢\u0006\u0004\b&\u0010'\u001a/\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010#\u001a\u00020 H\u0003¢\u0006\u0004\b(\u0010)\u001a'\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000,\"\u0004\b\u0000\u0010*2\b\u0010+\u001a\u0004\u0018\u00018\u0000H\u0003¢\u0006\u0004\b-\u0010.\"\u0014\u00101\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\"\u0014\u00104\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103\"\u0014\u00106\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103\"\u0014\u00108\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00103¨\u00069"}, d2 = {"", "selected", "Lkotlin/Function0;", "", "onClick", "label", "Landroidx/compose/ui/e;", "modifier", "enabled", "leadingIcon", "trailingIcon", "Landroidx/compose/ui/graphics/x1;", "shape", "Li1/oc;", "colors", "Li1/pc;", "elevation", "Landroidx/compose/foundation/t;", "border", "Lf0/m;", "interactionSource", "g", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/x1;Li1/oc;Li1/pc;Landroidx/compose/foundation/t;Lf0/m;Ln1/m;III)V", "Lj3/g3;", "labelTextStyle", "avatar", "Lx3/h;", "minHeight", "Landroidx/compose/foundation/layout/s2;", "paddingValues", "i", "(ZLandroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Lj3/g3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/x1;Li1/oc;Li1/pc;Landroidx/compose/foundation/t;FLandroidx/compose/foundation/layout/s2;Lf0/m;Ln1/m;II)V", "Landroidx/compose/ui/graphics/i0;", "labelColor", "leadingIconColor", "trailingIconColor", "e", "(Lkotlin/jvm/functions/Function2;Lj3/g3;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJFLandroidx/compose/foundation/layout/s2;Ln1/m;I)V", "q", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JLn1/m;I)Lkotlin/jvm/functions/Function2;", "s", "(Lkotlin/jvm/functions/Function2;JLn1/m;I)Lkotlin/jvm/functions/Function2;", "T", "targetValue", "Ln1/v4;", "r", "(Ljava/lang/Object;Ln1/m;I)Ln1/v4;", "a", "F", "HorizontalElementsPadding", "b", "Landroidx/compose/foundation/layout/s2;", "AssistChipPadding", "c", "FilterChipPadding", "d", "SuggestionChipPadding", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2969:1\n1282#2,6:2970\n1282#2,6:2976\n1282#2,6:2982\n1282#2,6:2988\n1282#2,6:2994\n1282#2,6:3000\n1282#2,6:3007\n1282#2,6:3013\n1282#2,6:3020\n113#3:3006\n113#3:3019\n113#3:3027\n113#3:3028\n113#3:3029\n1#4:3026\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt\n*L\n230#1:2970,6\n388#1:2976,6\n827#1:2982,6\n979#1:2988,6\n1960#1:2994,6\n1963#1:3000,6\n2006#1:3007,6\n2010#1:3013,6\n2250#1:3020,6\n1967#1:3006\n2014#1:3019\n2949#1:3027\n2950#1:3028\n2955#1:3029\n*E\n"})
public final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f15279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final s2 f15280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final s2 f15281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final s2 f15282d;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,2969:1\n1282#2,6:2970\n79#3,6:2976\n86#3,3:2991\n89#3,2:3000\n79#3,6:3009\n86#3,3:3024\n89#3,2:3033\n93#3:3038\n93#3:3042\n347#4,9:2982\n356#4:3002\n347#4,9:3015\n356#4,3:3035\n357#4,2:3040\n4206#5,6:2994\n4206#5,6:3027\n99#6,6:3003\n106#6:3039\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1\n*L\n2198#1:2970,6\n2125#1:2976,6\n2125#1:2991,3\n2125#1:3000,2\n2159#1:3009,6\n2159#1:3024,3\n2159#1:3033,2\n2159#1:3038\n2125#1:3042\n2125#1:2982,9\n2125#1:3002\n2159#1:3015,9\n2159#1:3035,3\n2125#1:3040,2\n2125#1:2994,6\n2159#1:3027,6\n2159#1:3003,6\n2159#1:3039\n*E\n"})
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f15283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s2 f15284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f15285c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f15286d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f15287e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f15288f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f15289g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f15290h;

        /* JADX INFO: renamed from: i1.u1$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1$2$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2969:1\n70#2:2970\n66#2,10:2971\n77#2:3011\n79#3,6:2981\n86#3,3:2996\n89#3,2:3005\n93#3:3010\n347#4,9:2987\n356#4,3:3007\n4206#5,6:2999\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1$2$1\n*L\n2151#1:2970\n2151#1:2971,10\n2151#1:3011\n2151#1:2981,6\n2151#1:2996,3\n2151#1:3005,2\n2151#1:3010\n2151#1:2987,9\n2151#1:3007,3\n2151#1:2999,6\n*E\n"})
        static final class C0188a implements Function3<e, m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f15291a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f15292b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f15293c;

            /* JADX WARN: Multi-variable type inference failed */
            C0188a(Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3, long j6) {
                this.f15291a = function2;
                this.f15292b = function3;
                this.f15293c = j6;
            }

            public final void a(e eVar, m mVar, int i6) {
                if (w.P()) {
                    w.Y(687705959, i6, -1, "androidx.compose.material3.AnimatingChipContent.<anonymous>.<anonymous>.<anonymous> (Chip.kt:2145)");
                }
                v4 v4VarR = u1.r(u1.q(this.f15291a, this.f15292b, this.f15293c, mVar, 0), mVar, 0);
                b2.e eVarE = b2.e.INSTANCE.e();
                androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
                d0 d0VarI = q.i(eVarE, false);
                int iA = h.a(mVar, 0);
                i0 i0VarF = mVar.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, companion);
                g.Companion companion2 = g.INSTANCE;
                Function0<g> function0A = companion2.a();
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
                z4.b(mVarA, d0VarI, companion2.e());
                z4.b(mVarA, i0VarF, companion2.g());
                Function2<g, Integer, Unit> function2B = companion2.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE2, companion2.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                Function2 function2 = (Function2) v4VarR.getValue();
                if (function2 == null) {
                    mVar.s(-1538103400);
                } else {
                    mVar.s(-326710903);
                    function2.invoke(mVar, 0);
                }
                mVar.q();
                mVar.i();
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((e) obj, (m) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1$2$3\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2969:1\n70#2:2970\n66#2,10:2971\n77#2:3011\n79#3,6:2981\n86#3,3:2996\n89#3,2:3005\n93#3:3010\n347#4,9:2987\n356#4,3:3007\n4206#5,6:2999\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1$2$3\n*L\n2189#1:2970\n2189#1:2971,10\n2189#1:3011\n2189#1:2981,6\n2189#1:2996,3\n2189#1:3005,2\n2189#1:3010\n2189#1:2987,9\n2189#1:3007,3\n2189#1:2999,6\n*E\n"})
        static final class b implements Function3<e, m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<m, Integer, Unit> f15294a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f15295b;

            /* JADX WARN: Multi-variable type inference failed */
            b(Function2<? super m, ? super Integer, Unit> function2, long j6) {
                this.f15294a = function2;
                this.f15295b = j6;
            }

            public final void a(e eVar, m mVar, int i6) {
                if (w.P()) {
                    w.Y(1905252304, i6, -1, "androidx.compose.material3.AnimatingChipContent.<anonymous>.<anonymous>.<anonymous> (Chip.kt:2183)");
                }
                v4 v4VarR = u1.r(u1.s(this.f15294a, this.f15295b, mVar, 0), mVar, 0);
                b2.e eVarE = b2.e.INSTANCE.e();
                androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
                d0 d0VarI = q.i(eVarE, false);
                int iA = h.a(mVar, 0);
                i0 i0VarF = mVar.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, companion);
                g.Companion companion2 = g.INSTANCE;
                Function0<g> function0A = companion2.a();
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
                z4.b(mVarA, d0VarI, companion2.e());
                z4.b(mVarA, i0VarF, companion2.g());
                Function2<g, Integer, Unit> function2B = companion2.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE2, companion2.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                Function2 function2 = (Function2) v4VarR.getValue();
                if (function2 == null) {
                    mVar.s(-2101783313);
                } else {
                    mVar.s(-344894126);
                    function2.invoke(mVar, 0);
                }
                mVar.q();
                mVar.i();
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((e) obj, (m) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(float f6, s2 s2Var, Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3, Function2<? super m, ? super Integer, Unit> function4, long j6, Function2<? super m, ? super Integer, Unit> function5, long j7) {
            this.f15283a = f6;
            this.f15284b = s2Var;
            this.f15285c = function2;
            this.f15286d = function3;
            this.f15287e = function4;
            this.f15288f = j6;
            this.f15289g = function5;
            this.f15290h = j7;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-668234218, i6, -1, "androidx.compose.material3.AnimatingChipContent.<anonymous> (Chip.kt:2120)");
            }
            h0 h0VarB = s9.b(b0.SlowEffects, mVar, 6);
            h0 h0VarB2 = s9.b(b0.FastEffects, mVar, 6);
            h0 h0VarB3 = s9.b(b0.FastSpatial, mVar, 6);
            h0 h0VarB4 = s9.b(b0.DefaultEffects, mVar, 6);
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            androidx.compose.ui.e eVarL = p2.l(i3.b(companion, 0.0f, this.f15283a, 1, null), this.f15284b);
            Object objN = mVar.N();
            if (objN == m.INSTANCE.a()) {
                objN = new w1();
                mVar.G(objN);
            }
            w1 w1Var = (w1) objN;
            Function2<m, Integer, Unit> function2 = this.f15285c;
            Function2<m, Integer, Unit> function3 = this.f15286d;
            Function2<m, Integer, Unit> function4 = this.f15287e;
            long j6 = this.f15288f;
            Function2<m, Integer, Unit> function5 = this.f15289g;
            long j7 = this.f15290h;
            int iA = h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarL);
            g.Companion companion2 = g.INSTANCE;
            Function0<g> function0A = companion2.a();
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
            z4.b(mVarA, w1Var, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            androidx.compose.ui.e eVarB = i.b(companion, "leadingIcon");
            boolean z5 = (function2 == null && function3 == null) ? false : true;
            b2.e.Companion companion3 = b2.e.INSTANCE;
            p010z.d.g(z5, eVarB, f.i(h0VarB3, companion3.k(), false, null, 12, null).c(f.o(h0VarB, 0.0f, 2, null)), f.u(h0VarB4, companion3.k(), false, null, 12, null).c(f.q(h0VarB2, 0.0f, 2, null)), null, v.e(687705959, true, new C0188a(function2, function3, j6), mVar, 54), mVar, 196656, 16);
            androidx.compose.ui.e eVarP = p2.p(i.b(companion, "label"), u1.f15279a, 0.0f, 2, null);
            d0 d0VarB = c3.b(j.f3637a.j(), companion3.i(), mVar, 54);
            int iA2 = h.a(mVar, 0);
            i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarP);
            Function0<g> function0A2 = companion2.a();
            if (mVar.B() == null) {
                h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            m mVarA2 = z4.a(mVar);
            z4.b(mVarA2, d0VarB, companion2.e());
            z4.b(mVarA2, i0VarF2, companion2.g());
            Function2<g, Integer, Unit> function2B2 = companion2.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA2))) {
                mVarA2.G(Integer.valueOf(iA2));
                mVarA2.c(Integer.valueOf(iA2), function2B2);
            }
            z4.b(mVarA2, eVarE2, companion2.f());
            g3 g3Var = g3.f3574a;
            function5.invoke(mVar, 0);
            mVar.i();
            p010z.d.g(function4 != null, i.b(companion, "trailingIcon"), f.i(h0VarB3, companion3.j(), false, null, 12, null).c(f.o(h0VarB, 0.0f, 2, null)), f.u(h0VarB4, companion3.j(), false, null, 12, null).c(f.q(h0VarB2, 0.0f, 2, null)), null, v.e(1905252304, true, new b(function4, j7), mVar, 54), mVar, 196656, 16);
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
    static final class b implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oc f15296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f15297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f15298c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f15299d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ TextStyle f15300e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f15301f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f15302g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f15303h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f15304i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ s2 f15305j;

        /* JADX WARN: Multi-variable type inference failed */
        b(oc ocVar, boolean z5, boolean z6, Function2<? super m, ? super Integer, Unit> function2, TextStyle textStyle, Function2<? super m, ? super Integer, Unit> function3, Function2<? super m, ? super Integer, Unit> function4, Function2<? super m, ? super Integer, Unit> function5, float f6, s2 s2Var) {
            this.f15296a = ocVar;
            this.f15297b = z5;
            this.f15298c = z6;
            this.f15299d = function2;
            this.f15300e = textStyle;
            this.f15301f = function3;
            this.f15302g = function4;
            this.f15303h = function5;
            this.f15304i = f6;
            this.f15305j = s2Var;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-990050154, i6, -1, "androidx.compose.material3.SelectableChip.<anonymous> (Chip.kt:2019)");
            }
            u1.e(this.f15299d, this.f15300e, this.f15296a.c(this.f15297b, this.f15298c), this.f15301f, this.f15302g, this.f15303h, this.f15296a.d(this.f15297b, this.f15298c), this.f15296a.e(this.f15297b, this.f15298c), this.f15304i, this.f15305j, mVar, 0);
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
        final /* synthetic */ long f15306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f15307b;

        /* JADX WARN: Multi-variable type inference failed */
        c(long j6, Function2<? super m, ? super Integer, Unit> function2) {
            this.f15306a = j6;
            this.f15307b = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-237350650, i6, -1, "androidx.compose.material3.leadingContent.<anonymous> (Chip.kt:2216)");
            }
            p008n1.h0.c(r2.a().d(androidx.compose.ui.graphics.i0.m(this.f15306a)), this.f15307b, mVar, x2.f19849i);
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
    static final class d implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f15308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f15309b;

        /* JADX WARN: Multi-variable type inference failed */
        d(long j6, Function2<? super m, ? super Integer, Unit> function2) {
            this.f15308a = j6;
            this.f15309b = function2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-566924201, i6, -1, "androidx.compose.material3.trailingContent.<anonymous> (Chip.kt:2233)");
            }
            p008n1.h0.c(r2.a().d(androidx.compose.ui.graphics.i0.m(this.f15308a)), this.f15309b, mVar, x2.f19849i);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        float fH = x3.h.h(8);
        f15279a = fH;
        f15280b = p2.g(fH, 0.0f, 2, null);
        f15281c = p2.g(fH, 0.0f, 2, null);
        f15282d = p2.g(fH, 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(final Function2<? super m, ? super Integer, Unit> function2, final TextStyle textStyle, final long j6, final Function2<? super m, ? super Integer, Unit> function3, final Function2<? super m, ? super Integer, Unit> function4, final Function2<? super m, ? super Integer, Unit> function5, final long j7, final long j8, final float f6, final s2 s2Var, m mVar, final int i6) {
        int i7;
        Function2<? super m, ? super Integer, Unit> function6;
        Function2<? super m, ? super Integer, Unit> function7;
        Function2<? super m, ? super Integer, Unit> function8;
        long j9;
        long j10;
        m mVarA = mVar.A(-2070754602);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(function2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(textStyle) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.x(j6) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            function6 = function3;
            i7 |= mVarA.P(function6) ? 2048 : 1024;
        } else {
            function6 = function3;
        }
        if ((i6 & 24576) == 0) {
            function7 = function4;
            i7 |= mVarA.P(function7) ? 16384 : 8192;
        } else {
            function7 = function4;
        }
        if ((196608 & i6) == 0) {
            function8 = function5;
            i7 |= mVarA.P(function8) ? 131072 : 65536;
        } else {
            function8 = function5;
        }
        if ((1572864 & i6) == 0) {
            j9 = j7;
            i7 |= mVarA.x(j9) ? 1048576 : 524288;
        } else {
            j9 = j7;
        }
        if ((12582912 & i6) == 0) {
            j10 = j8;
            i7 |= mVarA.x(j10) ? 8388608 : 4194304;
        } else {
            j10 = j8;
        }
        if ((100663296 & i6) == 0) {
            i7 |= mVarA.u(f6) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i7 |= mVarA.changed(s2Var) ? 536870912 : 268435456;
        }
        if (mVarA.e((i7 & 306783379) != 306783378, i7 & 1)) {
            if (w.P()) {
                w.Y(-2070754602, i7, -1, "androidx.compose.material3.AnimatingChipContent (Chip.kt:2114)");
            }
            p008n1.h0.d(new x2[]{r2.a().d(androidx.compose.ui.graphics.i0.m(j6)), jg.q().d(textStyle)}, v.e(-668234218, true, new a(f6, s2Var, function7, function6, function8, j9, function2, j10), mVarA, 54), mVarA, x2.f19849i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.t1
                public final Object invoke(Object obj, Object obj2) {
                    return u1.f(function2, textStyle, j6, function3, function4, function5, j7, j8, f6, s2Var, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function2 function2, TextStyle textStyle, long j6, Function2 function3, Function2 function4, Function2 function5, long j7, long j8, float f6, s2 s2Var, int i6, m mVar, int i7) {
        e(function2, textStyle, j6, function3, function4, function5, j7, j8, f6, s2Var, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0117  */
    /* JADX WARN: Code duplicated, block: B:104:0x0122 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x0129  */
    /* JADX WARN: Code duplicated, block: B:110:0x012f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0133  */
    /* JADX WARN: Code duplicated, block: B:115:0x013e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x0145  */
    /* JADX WARN: Code duplicated, block: B:121:0x014d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0156  */
    /* JADX WARN: Code duplicated, block: B:124:0x015a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0164  */
    /* JADX WARN: Code duplicated, block: B:127:0x0167  */
    /* JADX WARN: Code duplicated, block: B:130:0x016e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0181  */
    /* JADX WARN: Code duplicated, block: B:137:0x018a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0194  */
    /* JADX WARN: Code duplicated, block: B:142:0x019c  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:165:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:168:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:169:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:171:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:172:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:175:0x0203  */
    /* JADX WARN: Code duplicated, block: B:176:0x0211  */
    /* JADX WARN: Code duplicated, block: B:179:0x0219  */
    /* JADX WARN: Code duplicated, block: B:181:0x0228  */
    /* JADX WARN: Code duplicated, block: B:184:0x022f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0252  */
    /* JADX WARN: Code duplicated, block: B:188:0x025f  */
    /* JADX WARN: Code duplicated, block: B:189:0x0287  */
    /* JADX WARN: Code duplicated, block: B:191:0x028b  */
    /* JADX WARN: Code duplicated, block: B:193:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:196:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:199:0x031e  */
    /* JADX WARN: Code duplicated, block: B:201:0x0336  */
    /* JADX WARN: Code duplicated, block: B:204:0x034e  */
    /* JADX WARN: Code duplicated, block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:92:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x0104  */
    /* JADX WARN: Code duplicated, block: B:96:0x010b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0113  */
    public static final void g(final boolean z5, @NotNull final Function0<Unit> function0, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable androidx.compose.ui.e eVar, boolean z6, @Nullable Function2<? super m, ? super Integer, Unit> function3, @Nullable Function2<? super m, ? super Integer, Unit> function4, @Nullable x1 x1Var, @Nullable oc ocVar, @Nullable pc pcVar, @Nullable BorderStroke borderStroke, @Nullable f0.m mVar, @Nullable m mVar2, final int i6, final int i7, final int i8) {
        boolean z7;
        int i9;
        Function0<Unit> function1;
        Function2<? super m, ? super Integer, Unit> function5;
        androidx.compose.ui.e eVar2;
        int i10;
        boolean z8;
        int i11;
        int i12;
        int i13;
        int i14;
        Function2<? super m, ? super Integer, Unit> function6;
        int i15;
        x1 x1Var2;
        oc ocVar2;
        int i16;
        int i17;
        f0.m mVar3;
        int i18;
        int i19;
        int i20;
        boolean z9;
        final BorderStroke borderStroke2;
        final f0.m mVar4;
        final oc ocVar3;
        final androidx.compose.ui.e eVar3;
        final Function2<? super m, ? super Integer, Unit> function7;
        final Function2<? super m, ? super Integer, Unit> function8;
        final x1 x1Var3;
        final boolean z10;
        final pc pcVar2;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        boolean z11;
        Function2<? super m, ? super Integer, Unit> function9;
        Function2<? super m, ? super Integer, Unit> function10;
        int i21;
        x1 x1VarG;
        oc ocVarB;
        int i22;
        int i23;
        pc pcVarD;
        int i24;
        BorderStroke borderStrokeA;
        f0.m mVar5;
        Function2<? super m, ? super Integer, Unit> function11;
        Function2<? super m, ? super Integer, Unit> function12;
        x1 x1Var4;
        oc ocVar4;
        androidx.compose.ui.e eVar5;
        m mVarA = mVar2.A(-1385473344);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
            z7 = z5;
        } else {
            z7 = z5;
            if ((i6 & 6) == 0) {
                i9 = (mVarA.t(z7) ? 4 : 2) | i6;
            } else {
                i9 = i6;
            }
        }
        if ((i8 & 2) != 0) {
            i9 |= 48;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i6 & 48) == 0) {
                i9 |= mVarA.P(function1) ? 32 : 16;
            }
        }
        if ((i8 & 4) != 0) {
            i9 |= 384;
            function5 = function2;
        } else {
            function5 = function2;
            if ((i6 & 384) == 0) {
                i9 |= mVarA.P(function5) ? 256 : 128;
            }
        }
        int i25 = i8 & 8;
        if (i25 == 0) {
            if ((i6 & 3072) == 0) {
                eVar2 = eVar;
                i9 |= mVarA.changed(eVar2) ? 2048 : 1024;
            }
            i10 = i8 & 16;
            if (i10 != 0) {
                if ((i6 & 24576) == 0) {
                    z8 = z6;
                    if (mVarA.t(z8)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i9 |= i11;
                }
                i12 = i8 & 32;
                if (i12 != 0) {
                    i9 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA.P(function3)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i9 |= i13;
                }
                i14 = i8 & 64;
                if (i14 != 0) {
                    i9 |= 1572864;
                    function6 = function4;
                } else {
                    function6 = function4;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.P(function6)) {
                            i15 = 1048576;
                        } else {
                            i15 = 524288;
                        }
                        i9 |= i15;
                    }
                }
                if ((i6 & 12582912) == 0) {
                    if ((i8 & 128) == 0) {
                        x1Var2 = x1Var;
                        int i26 = mVarA.changed(x1Var2) ? 8388608 : 4194304;
                        i9 |= i26;
                    } else {
                        x1Var2 = x1Var;
                    }
                    i9 |= i26;
                } else {
                    x1Var2 = x1Var;
                }
                if ((i6 & 100663296) == 0) {
                    if ((i8 & 256) == 0) {
                        ocVar2 = ocVar;
                        int i27 = mVarA.changed(ocVar2) ? 67108864 : 33554432;
                        i9 |= i27;
                    } else {
                        ocVar2 = ocVar;
                    }
                    i9 |= i27;
                } else {
                    ocVar2 = ocVar;
                }
                if ((i6 & 805306368) != 0) {
                    i9 |= ((i8 & 512) == 0 || !mVarA.changed(pcVar)) ? 268435456 : 536870912;
                }
                if ((i7 & 6) == 0) {
                    i16 = i7 | (((i8 & 1024) == 0 || !mVarA.changed(borderStroke)) ? 2 : 4);
                } else {
                    i16 = i7;
                }
                i17 = i8 & 2048;
                if (i17 != 0) {
                    i17 = i17;
                    i18 = i16 | 48;
                    mVar3 = mVar;
                } else {
                    if ((i7 & 48) == 0) {
                        mVar3 = mVar;
                        if (mVarA.changed(mVar3)) {
                            i19 = 32;
                        } else {
                            i19 = 16;
                        }
                        i16 |= i19;
                    } else {
                        mVar3 = mVar;
                    }
                    i18 = i16;
                }
                i20 = i9;
                if ((i9 & 306783379) == 306783378 || (i18 & 19) != 18) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (mVarA.e(z9, i20 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0 || mVarA.p()) {
                        if (i25 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i10 != 0) {
                            z11 = true;
                        } else {
                            z11 = z8;
                        }
                        if (i12 != 0) {
                            function9 = null;
                        } else {
                            function9 = function3;
                        }
                        if (i14 != 0) {
                            function10 = null;
                        } else {
                            function10 = function6;
                        }
                        if ((i8 & 128) != 0) {
                            i21 = i20 & (-29360129);
                            x1VarG = g7.f13434a.g(mVarA, 6);
                        } else {
                            i21 = i20;
                            x1VarG = x1Var2;
                        }
                        if ((i8 & 256) != 0) {
                            i21 &= -234881025;
                            ocVarB = g7.f13434a.b(mVarA, 6);
                        } else {
                            ocVarB = ocVar2;
                        }
                        i22 = i21;
                        if ((i8 & 512) != 0) {
                            i23 = 6;
                            pcVarD = g7.f13434a.d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 1572864, 63);
                            i24 = i22 & (-1879048193);
                        } else {
                            i23 = 6;
                            pcVarD = pcVar;
                            i24 = i22;
                        }
                        if ((i8 & 1024) != 0) {
                            borderStrokeA = g7.f13434a.a(z11, z7, 0L, 0L, 0L, 0L, 0.0f, 0.0f, mVarA, ((i24 >> 12) & 14) | 100663296 | ((i24 << 3) & 112), 252);
                            i18 &= -15;
                        } else {
                            borderStrokeA = borderStroke;
                        }
                        if (i17 != 0) {
                            mVar5 = null;
                        } else {
                            mVar5 = mVar;
                        }
                        function11 = function9;
                        function12 = function10;
                        x1Var4 = x1VarG;
                        ocVar4 = ocVarB;
                        eVar5 = eVar4;
                    } else {
                        mVarA.n();
                        int i28 = (i8 & 128) != 0 ? i20 & (-29360129) : i20;
                        if ((i8 & 256) != 0) {
                            i28 &= -234881025;
                        }
                        if ((i8 & 512) != 0) {
                            i28 &= -1879048193;
                        }
                        if ((i8 & 1024) != 0) {
                            i18 &= -15;
                        }
                        function11 = function3;
                        pcVarD = pcVar;
                        borderStrokeA = borderStroke;
                        mVar5 = mVar3;
                        function12 = function6;
                        x1Var4 = x1Var2;
                        ocVar4 = ocVar2;
                        eVar5 = eVar2;
                        z11 = z8;
                        i24 = i28;
                        i23 = 6;
                        i18 = i18;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-1385473344, i24, i18, "androidx.compose.material3.FilterChip (Chip.kt:474)");
                    }
                    int i29 = i24 << 3;
                    int i30 = i24 << 6;
                    int i31 = i24 >> 24;
                    i(z5, eVar5, function1, z11, function5, hj.e(x.f18925a.w(), mVarA, i23), function11, null, function12, x1Var4, ocVar4, pcVarD, borderStrokeA, g7.f13434a.f(), f15281c, mVar5, mVarA, (i24 & 14) | 12582912 | ((i24 >> 6) & 112) | (i29 & 896) | ((i24 >> 3) & 7168) | (57344 & i30) | (i29 & 3670016) | (234881024 & i30) | (1879048192 & i30), (i31 & 112) | (i31 & 14) | 27648 | ((i18 << 6) & 896) | ((i18 << 12) & 458752));
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z10 = z11;
                    function7 = function11;
                    function8 = function12;
                    x1Var3 = x1Var4;
                    ocVar3 = ocVar4;
                    pcVar2 = pcVarD;
                    borderStroke2 = borderStrokeA;
                    mVar4 = mVar5;
                } else {
                    mVarA.n();
                    borderStroke2 = borderStroke;
                    mVar4 = mVar;
                    ocVar3 = ocVar2;
                    eVar3 = eVar2;
                    function7 = function3;
                    function8 = function6;
                    x1Var3 = x1Var2;
                    z10 = z8;
                    pcVar2 = pcVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.q1
                        public final Object invoke(Object obj, Object obj2) {
                            return u1.h(z5, function0, function2, eVar3, z10, function7, function8, x1Var3, ocVar3, pcVar2, borderStroke2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            z8 = z6;
            i12 = i8 & 32;
            if (i12 != 0) {
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.P(function3)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i9 |= i13;
            }
            i14 = i8 & 64;
            if (i14 != 0) {
                i9 |= 1572864;
                function6 = function4;
            } else {
                function6 = function4;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function6)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i9 |= i15;
                }
            }
            if ((i6 & 12582912) == 0) {
                if ((i8 & 128) == 0) {
                    x1Var2 = x1Var;
                    if (mVarA.changed(x1Var2)) {
                    }
                    i9 |= i26;
                } else {
                    x1Var2 = x1Var;
                }
                i9 |= i26;
            } else {
                x1Var2 = x1Var;
            }
            if ((i6 & 100663296) == 0) {
                if ((i8 & 256) == 0) {
                    ocVar2 = ocVar;
                    if (mVarA.changed(ocVar2)) {
                    }
                    i9 |= i27;
                } else {
                    ocVar2 = ocVar;
                }
                i9 |= i27;
            } else {
                ocVar2 = ocVar;
            }
            if ((i6 & 805306368) != 0) {
                i9 |= ((i8 & 512) == 0 || !mVarA.changed(pcVar)) ? 268435456 : 536870912;
            }
            if ((i7 & 6) == 0) {
                i16 = i7 | (((i8 & 1024) == 0 || !mVarA.changed(borderStroke)) ? 2 : 4);
            } else {
                i16 = i7;
            }
            i17 = i8 & 2048;
            if (i17 != 0) {
                i17 = i17;
                i18 = i16 | 48;
                mVar3 = mVar;
            } else {
                if ((i7 & 48) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i19 = 32;
                    } else {
                        i19 = 16;
                    }
                    i16 |= i19;
                } else {
                    mVar3 = mVar;
                }
                i18 = i16;
            }
            i20 = i9;
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (mVarA.e(z9, i20 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i25 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i10 != 0) {
                        z11 = true;
                    } else {
                        z11 = z8;
                    }
                    if (i12 != 0) {
                        function9 = null;
                    } else {
                        function9 = function3;
                    }
                    if (i14 != 0) {
                        function10 = null;
                    } else {
                        function10 = function6;
                    }
                    if ((i8 & 128) != 0) {
                        i21 = i20 & (-29360129);
                        x1VarG = g7.f13434a.g(mVarA, 6);
                    } else {
                        i21 = i20;
                        x1VarG = x1Var2;
                    }
                    if ((i8 & 256) != 0) {
                        i21 &= -234881025;
                        ocVarB = g7.f13434a.b(mVarA, 6);
                    } else {
                        ocVarB = ocVar2;
                    }
                    i22 = i21;
                    if ((i8 & 512) != 0) {
                        i23 = 6;
                        pcVarD = g7.f13434a.d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 1572864, 63);
                        i24 = i22 & (-1879048193);
                    } else {
                        i23 = 6;
                        pcVarD = pcVar;
                        i24 = i22;
                    }
                    if ((i8 & 1024) != 0) {
                        borderStrokeA = g7.f13434a.a(z11, z7, 0L, 0L, 0L, 0L, 0.0f, 0.0f, mVarA, ((i24 >> 12) & 14) | 100663296 | ((i24 << 3) & 112), 252);
                        i18 &= -15;
                    } else {
                        borderStrokeA = borderStroke;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    function11 = function9;
                    function12 = function10;
                    x1Var4 = x1VarG;
                    ocVar4 = ocVarB;
                    eVar5 = eVar4;
                } else {
                    if (i25 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i10 != 0) {
                        z11 = true;
                    } else {
                        z11 = z8;
                    }
                    if (i12 != 0) {
                        function9 = null;
                    } else {
                        function9 = function3;
                    }
                    if (i14 != 0) {
                        function10 = null;
                    } else {
                        function10 = function6;
                    }
                    if ((i8 & 128) != 0) {
                        i21 = i20 & (-29360129);
                        x1VarG = g7.f13434a.g(mVarA, 6);
                    } else {
                        i21 = i20;
                        x1VarG = x1Var2;
                    }
                    if ((i8 & 256) != 0) {
                        i21 &= -234881025;
                        ocVarB = g7.f13434a.b(mVarA, 6);
                    } else {
                        ocVarB = ocVar2;
                    }
                    i22 = i21;
                    if ((i8 & 512) != 0) {
                        i23 = 6;
                        pcVarD = g7.f13434a.d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 1572864, 63);
                        i24 = i22 & (-1879048193);
                    } else {
                        i23 = 6;
                        pcVarD = pcVar;
                        i24 = i22;
                    }
                    if ((i8 & 1024) != 0) {
                        borderStrokeA = g7.f13434a.a(z11, z7, 0L, 0L, 0L, 0L, 0.0f, 0.0f, mVarA, ((i24 >> 12) & 14) | 100663296 | ((i24 << 3) & 112), 252);
                        i18 &= -15;
                    } else {
                        borderStrokeA = borderStroke;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    function11 = function9;
                    function12 = function10;
                    x1Var4 = x1VarG;
                    ocVar4 = ocVarB;
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1385473344, i24, i18, "androidx.compose.material3.FilterChip (Chip.kt:474)");
                }
                int i210 = i24 << 3;
                int i32 = i24 << 6;
                int i33 = i24 >> 24;
                i(z5, eVar5, function1, z11, function5, hj.e(x.f18925a.w(), mVarA, i23), function11, null, function12, x1Var4, ocVar4, pcVarD, borderStrokeA, g7.f13434a.f(), f15281c, mVar5, mVarA, (i24 & 14) | 12582912 | ((i24 >> 6) & 112) | (i210 & 896) | ((i24 >> 3) & 7168) | (57344 & i32) | (i210 & 3670016) | (234881024 & i32) | (1879048192 & i32), (i33 & 112) | (i33 & 14) | 27648 | ((i18 << 6) & 896) | ((i18 << 12) & 458752));
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                z10 = z11;
                function7 = function11;
                function8 = function12;
                x1Var3 = x1Var4;
                ocVar3 = ocVar4;
                pcVar2 = pcVarD;
                borderStroke2 = borderStrokeA;
                mVar4 = mVar5;
            } else {
                mVarA.n();
                borderStroke2 = borderStroke;
                mVar4 = mVar;
                ocVar3 = ocVar2;
                eVar3 = eVar2;
                function7 = function3;
                function8 = function6;
                x1Var3 = x1Var2;
                z10 = z8;
                pcVar2 = pcVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.q1
                    public final Object invoke(Object obj, Object obj2) {
                        return u1.h(z5, function0, function2, eVar3, z10, function7, function8, x1Var3, ocVar3, pcVar2, borderStroke2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        eVar2 = eVar;
        i10 = i8 & 16;
        if (i10 != 0) {
            if ((i6 & 24576) == 0) {
                z8 = z6;
                if (mVarA.t(z8)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i9 |= i11;
            }
            i12 = i8 & 32;
            if (i12 != 0) {
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.P(function3)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i9 |= i13;
            }
            i14 = i8 & 64;
            if (i14 != 0) {
                i9 |= 1572864;
                function6 = function4;
            } else {
                function6 = function4;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.P(function6)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i9 |= i15;
                }
            }
            if ((i6 & 12582912) == 0) {
                if ((i8 & 128) == 0) {
                    x1Var2 = x1Var;
                    if (mVarA.changed(x1Var2)) {
                    }
                    i9 |= i26;
                } else {
                    x1Var2 = x1Var;
                }
                i9 |= i26;
            } else {
                x1Var2 = x1Var;
            }
            if ((i6 & 100663296) == 0) {
                if ((i8 & 256) == 0) {
                    ocVar2 = ocVar;
                    if (mVarA.changed(ocVar2)) {
                    }
                    i9 |= i27;
                } else {
                    ocVar2 = ocVar;
                }
                i9 |= i27;
            } else {
                ocVar2 = ocVar;
            }
            if ((i6 & 805306368) != 0) {
                i9 |= ((i8 & 512) == 0 || !mVarA.changed(pcVar)) ? 268435456 : 536870912;
            }
            if ((i7 & 6) == 0) {
                i16 = i7 | (((i8 & 1024) == 0 || !mVarA.changed(borderStroke)) ? 2 : 4);
            } else {
                i16 = i7;
            }
            i17 = i8 & 2048;
            if (i17 != 0) {
                i17 = i17;
                i18 = i16 | 48;
                mVar3 = mVar;
            } else {
                if ((i7 & 48) == 0) {
                    mVar3 = mVar;
                    if (mVarA.changed(mVar3)) {
                        i19 = 32;
                    } else {
                        i19 = 16;
                    }
                    i16 |= i19;
                } else {
                    mVar3 = mVar;
                }
                i18 = i16;
            }
            i20 = i9;
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (mVarA.e(z9, i20 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i25 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i10 != 0) {
                        z11 = true;
                    } else {
                        z11 = z8;
                    }
                    if (i12 != 0) {
                        function9 = null;
                    } else {
                        function9 = function3;
                    }
                    if (i14 != 0) {
                        function10 = null;
                    } else {
                        function10 = function6;
                    }
                    if ((i8 & 128) != 0) {
                        i21 = i20 & (-29360129);
                        x1VarG = g7.f13434a.g(mVarA, 6);
                    } else {
                        i21 = i20;
                        x1VarG = x1Var2;
                    }
                    if ((i8 & 256) != 0) {
                        i21 &= -234881025;
                        ocVarB = g7.f13434a.b(mVarA, 6);
                    } else {
                        ocVarB = ocVar2;
                    }
                    i22 = i21;
                    if ((i8 & 512) != 0) {
                        i23 = 6;
                        pcVarD = g7.f13434a.d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 1572864, 63);
                        i24 = i22 & (-1879048193);
                    } else {
                        i23 = 6;
                        pcVarD = pcVar;
                        i24 = i22;
                    }
                    if ((i8 & 1024) != 0) {
                        borderStrokeA = g7.f13434a.a(z11, z7, 0L, 0L, 0L, 0L, 0.0f, 0.0f, mVarA, ((i24 >> 12) & 14) | 100663296 | ((i24 << 3) & 112), 252);
                        i18 &= -15;
                    } else {
                        borderStrokeA = borderStroke;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    function11 = function9;
                    function12 = function10;
                    x1Var4 = x1VarG;
                    ocVar4 = ocVarB;
                    eVar5 = eVar4;
                } else {
                    if (i25 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i10 != 0) {
                        z11 = true;
                    } else {
                        z11 = z8;
                    }
                    if (i12 != 0) {
                        function9 = null;
                    } else {
                        function9 = function3;
                    }
                    if (i14 != 0) {
                        function10 = null;
                    } else {
                        function10 = function6;
                    }
                    if ((i8 & 128) != 0) {
                        i21 = i20 & (-29360129);
                        x1VarG = g7.f13434a.g(mVarA, 6);
                    } else {
                        i21 = i20;
                        x1VarG = x1Var2;
                    }
                    if ((i8 & 256) != 0) {
                        i21 &= -234881025;
                        ocVarB = g7.f13434a.b(mVarA, 6);
                    } else {
                        ocVarB = ocVar2;
                    }
                    i22 = i21;
                    if ((i8 & 512) != 0) {
                        i23 = 6;
                        pcVarD = g7.f13434a.d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 1572864, 63);
                        i24 = i22 & (-1879048193);
                    } else {
                        i23 = 6;
                        pcVarD = pcVar;
                        i24 = i22;
                    }
                    if ((i8 & 1024) != 0) {
                        borderStrokeA = g7.f13434a.a(z11, z7, 0L, 0L, 0L, 0L, 0.0f, 0.0f, mVarA, ((i24 >> 12) & 14) | 100663296 | ((i24 << 3) & 112), 252);
                        i18 &= -15;
                    } else {
                        borderStrokeA = borderStroke;
                    }
                    if (i17 != 0) {
                        mVar5 = null;
                    } else {
                        mVar5 = mVar;
                    }
                    function11 = function9;
                    function12 = function10;
                    x1Var4 = x1VarG;
                    ocVar4 = ocVarB;
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1385473344, i24, i18, "androidx.compose.material3.FilterChip (Chip.kt:474)");
                }
                int i211 = i24 << 3;
                int i34 = i24 << 6;
                int i35 = i24 >> 24;
                i(z5, eVar5, function1, z11, function5, hj.e(x.f18925a.w(), mVarA, i23), function11, null, function12, x1Var4, ocVar4, pcVarD, borderStrokeA, g7.f13434a.f(), f15281c, mVar5, mVarA, (i24 & 14) | 12582912 | ((i24 >> 6) & 112) | (i211 & 896) | ((i24 >> 3) & 7168) | (57344 & i34) | (i211 & 3670016) | (234881024 & i34) | (1879048192 & i34), (i35 & 112) | (i35 & 14) | 27648 | ((i18 << 6) & 896) | ((i18 << 12) & 458752));
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                z10 = z11;
                function7 = function11;
                function8 = function12;
                x1Var3 = x1Var4;
                ocVar3 = ocVar4;
                pcVar2 = pcVarD;
                borderStroke2 = borderStrokeA;
                mVar4 = mVar5;
            } else {
                mVarA.n();
                borderStroke2 = borderStroke;
                mVar4 = mVar;
                ocVar3 = ocVar2;
                eVar3 = eVar2;
                function7 = function3;
                function8 = function6;
                x1Var3 = x1Var2;
                z10 = z8;
                pcVar2 = pcVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.q1
                    public final Object invoke(Object obj, Object obj2) {
                        return u1.h(z5, function0, function2, eVar3, z10, function7, function8, x1Var3, ocVar3, pcVar2, borderStroke2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        z8 = z6;
        i12 = i8 & 32;
        if (i12 != 0) {
            i9 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (mVarA.P(function3)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i9 |= i13;
        }
        i14 = i8 & 64;
        if (i14 != 0) {
            i9 |= 1572864;
            function6 = function4;
        } else {
            function6 = function4;
            if ((i6 & 1572864) == 0) {
                if (mVarA.P(function6)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i9 |= i15;
            }
        }
        if ((i6 & 12582912) == 0) {
            if ((i8 & 128) == 0) {
                x1Var2 = x1Var;
                if (mVarA.changed(x1Var2)) {
                }
                i9 |= i26;
            } else {
                x1Var2 = x1Var;
            }
            i9 |= i26;
        } else {
            x1Var2 = x1Var;
        }
        if ((i6 & 100663296) == 0) {
            if ((i8 & 256) == 0) {
                ocVar2 = ocVar;
                if (mVarA.changed(ocVar2)) {
                }
                i9 |= i27;
            } else {
                ocVar2 = ocVar;
            }
            i9 |= i27;
        } else {
            ocVar2 = ocVar;
        }
        if ((i6 & 805306368) != 0) {
            i9 |= ((i8 & 512) == 0 || !mVarA.changed(pcVar)) ? 268435456 : 536870912;
        }
        if ((i7 & 6) == 0) {
            i16 = i7 | (((i8 & 1024) == 0 || !mVarA.changed(borderStroke)) ? 2 : 4);
        } else {
            i16 = i7;
        }
        i17 = i8 & 2048;
        if (i17 != 0) {
            i17 = i17;
            i18 = i16 | 48;
            mVar3 = mVar;
        } else {
            if ((i7 & 48) == 0) {
                mVar3 = mVar;
                if (mVarA.changed(mVar3)) {
                    i19 = 32;
                } else {
                    i19 = 16;
                }
                i16 |= i19;
            } else {
                mVar3 = mVar;
            }
            i18 = i16;
        }
        i20 = i9;
        if ((i9 & 306783379) == 306783378) {
            z9 = true;
        } else {
            z9 = true;
        }
        if (mVarA.e(z9, i20 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i25 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i10 != 0) {
                    z11 = true;
                } else {
                    z11 = z8;
                }
                if (i12 != 0) {
                    function9 = null;
                } else {
                    function9 = function3;
                }
                if (i14 != 0) {
                    function10 = null;
                } else {
                    function10 = function6;
                }
                if ((i8 & 128) != 0) {
                    i21 = i20 & (-29360129);
                    x1VarG = g7.f13434a.g(mVarA, 6);
                } else {
                    i21 = i20;
                    x1VarG = x1Var2;
                }
                if ((i8 & 256) != 0) {
                    i21 &= -234881025;
                    ocVarB = g7.f13434a.b(mVarA, 6);
                } else {
                    ocVarB = ocVar2;
                }
                i22 = i21;
                if ((i8 & 512) != 0) {
                    i23 = 6;
                    pcVarD = g7.f13434a.d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 1572864, 63);
                    i24 = i22 & (-1879048193);
                } else {
                    i23 = 6;
                    pcVarD = pcVar;
                    i24 = i22;
                }
                if ((i8 & 1024) != 0) {
                    borderStrokeA = g7.f13434a.a(z11, z7, 0L, 0L, 0L, 0L, 0.0f, 0.0f, mVarA, ((i24 >> 12) & 14) | 100663296 | ((i24 << 3) & 112), 252);
                    i18 &= -15;
                } else {
                    borderStrokeA = borderStroke;
                }
                if (i17 != 0) {
                    mVar5 = null;
                } else {
                    mVar5 = mVar;
                }
                function11 = function9;
                function12 = function10;
                x1Var4 = x1VarG;
                ocVar4 = ocVarB;
                eVar5 = eVar4;
            } else {
                if (i25 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i10 != 0) {
                    z11 = true;
                } else {
                    z11 = z8;
                }
                if (i12 != 0) {
                    function9 = null;
                } else {
                    function9 = function3;
                }
                if (i14 != 0) {
                    function10 = null;
                } else {
                    function10 = function6;
                }
                if ((i8 & 128) != 0) {
                    i21 = i20 & (-29360129);
                    x1VarG = g7.f13434a.g(mVarA, 6);
                } else {
                    i21 = i20;
                    x1VarG = x1Var2;
                }
                if ((i8 & 256) != 0) {
                    i21 &= -234881025;
                    ocVarB = g7.f13434a.b(mVarA, 6);
                } else {
                    ocVarB = ocVar2;
                }
                i22 = i21;
                if ((i8 & 512) != 0) {
                    i23 = 6;
                    pcVarD = g7.f13434a.d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, 1572864, 63);
                    i24 = i22 & (-1879048193);
                } else {
                    i23 = 6;
                    pcVarD = pcVar;
                    i24 = i22;
                }
                if ((i8 & 1024) != 0) {
                    borderStrokeA = g7.f13434a.a(z11, z7, 0L, 0L, 0L, 0L, 0.0f, 0.0f, mVarA, ((i24 >> 12) & 14) | 100663296 | ((i24 << 3) & 112), 252);
                    i18 &= -15;
                } else {
                    borderStrokeA = borderStroke;
                }
                if (i17 != 0) {
                    mVar5 = null;
                } else {
                    mVar5 = mVar;
                }
                function11 = function9;
                function12 = function10;
                x1Var4 = x1VarG;
                ocVar4 = ocVarB;
                eVar5 = eVar4;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-1385473344, i24, i18, "androidx.compose.material3.FilterChip (Chip.kt:474)");
            }
            int i212 = i24 << 3;
            int i36 = i24 << 6;
            int i37 = i24 >> 24;
            i(z5, eVar5, function1, z11, function5, hj.e(x.f18925a.w(), mVarA, i23), function11, null, function12, x1Var4, ocVar4, pcVarD, borderStrokeA, g7.f13434a.f(), f15281c, mVar5, mVarA, (i24 & 14) | 12582912 | ((i24 >> 6) & 112) | (i212 & 896) | ((i24 >> 3) & 7168) | (57344 & i36) | (i212 & 3670016) | (234881024 & i36) | (1879048192 & i36), (i37 & 112) | (i37 & 14) | 27648 | ((i18 << 6) & 896) | ((i18 << 12) & 458752));
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
            z10 = z11;
            function7 = function11;
            function8 = function12;
            x1Var3 = x1Var4;
            ocVar3 = ocVar4;
            pcVar2 = pcVarD;
            borderStroke2 = borderStrokeA;
            mVar4 = mVar5;
        } else {
            mVarA.n();
            borderStroke2 = borderStroke;
            mVar4 = mVar;
            ocVar3 = ocVar2;
            eVar3 = eVar2;
            function7 = function3;
            function8 = function6;
            x1Var3 = x1Var2;
            z10 = z8;
            pcVar2 = pcVar;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.q1
                public final Object invoke(Object obj, Object obj2) {
                    return u1.h(z5, function0, function2, eVar3, z10, function7, function8, x1Var3, ocVar3, pcVar2, borderStroke2, mVar4, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(boolean z5, Function0 function0, Function2 function2, androidx.compose.ui.e eVar, boolean z6, Function2 function3, Function2 function4, x1 x1Var, oc ocVar, pc pcVar, BorderStroke borderStroke, f0.m mVar, int i6, int i7, int i8, m mVar2, int i9) {
        g(z5, function0, function2, eVar, z6, function3, function4, x1Var, ocVar, pcVar, borderStroke, mVar, mVar2, b3.a(i6 | 1), b3.a(i7), i8);
        return Unit.INSTANCE;
    }

    private static final void i(final boolean z5, final androidx.compose.ui.e eVar, final Function0<Unit> function0, final boolean z6, final Function2<? super m, ? super Integer, Unit> function2, final TextStyle textStyle, final Function2<? super m, ? super Integer, Unit> function3, final Function2<? super m, ? super Integer, Unit> function4, final Function2<? super m, ? super Integer, Unit> function5, final x1 x1Var, final oc ocVar, final pc pcVar, final BorderStroke borderStroke, final float f6, final s2 s2Var, final f0.m mVar, m mVar2, final int i6, final int i7) {
        int i8;
        int i9;
        m mVar3;
        f0.m mVar4;
        m mVarA = mVar2.A(1786844928);
        if ((i6 & 6) == 0) {
            i8 = (mVarA.t(z5) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i8 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i8 |= mVarA.t(z6) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i8 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if ((i6 & 196608) == 0) {
            i8 |= mVarA.changed(textStyle) ? 131072 : 65536;
        }
        if ((i6 & 1572864) == 0) {
            i8 |= mVarA.P(function3) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) == 0) {
            i8 |= mVarA.P(function4) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i8 |= mVarA.P(function5) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i8 |= mVarA.changed(x1Var) ? 536870912 : 268435456;
        }
        if ((i7 & 6) == 0) {
            i9 = i7 | (mVarA.changed(ocVar) ? 4 : 2);
        } else {
            i9 = i7;
        }
        if ((i7 & 48) == 0) {
            i9 |= mVarA.changed(pcVar) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i9 |= mVarA.changed(borderStroke) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i9 |= mVarA.u(f6) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i9 |= mVarA.changed(s2Var) ? 16384 : 8192;
        }
        if ((i7 & 196608) == 0) {
            i9 |= mVarA.changed(mVar) ? 131072 : 65536;
        }
        int i10 = i9;
        if (mVarA.e(((i8 & 306783379) == 306783378 && (74899 & i10) == 74898) ? false : true, i8 & 1)) {
            if (w.P()) {
                w.Y(1786844928, i8, i10, "androidx.compose.material3.SelectableChip (Chip.kt:2003)");
            }
            if (mVar == null) {
                mVarA.s(73215547);
                Object objN = mVarA.N();
                if (objN == m.INSTANCE.a()) {
                    objN = l.a();
                    mVarA.G(objN);
                }
                mVar4 = (f0.m) objN;
                mVarA.q();
            } else {
                mVarA.s(-828922852);
                mVarA.q();
                mVar4 = mVar;
            }
            Object objN2 = mVarA.N();
            if (objN2 == m.INSTANCE.a()) {
                objN2 = new Function1() { // from class: i1.r1
                    public final Object invoke(Object obj) {
                        return u1.j((g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            v4<x3.h> v4VarF = null;
            int i11 = i8;
            androidx.compose.ui.e eVarF = u.f(eVar, false, (Function1) objN2, 1, null);
            long jA = ocVar.a(z6, z5);
            if (pcVar == null) {
                mVarA.s(73531126);
            } else {
                mVarA.s(-828912021);
                v4VarF = pcVar.f(z6, mVar4, mVarA, ((i11 >> 9) & 14) | ((i10 << 3) & 896));
            }
            mVarA.q();
            mVar3 = mVarA;
            gf.d(z5, function0, eVarF, z6, x1Var, jA, 0L, 0.0f, v4VarF != null ? v4VarF.getValue().getValue() : x3.h.h(0), borderStroke, mVar4, v.e(-990050154, true, new b(ocVar, z6, z5, function2, textStyle, function3, function4, function5, f6, s2Var), mVar3, 54), mVar3, (i11 & 14) | ((i11 >> 3) & 112) | (i11 & 7168) | ((i11 >> 15) & 57344) | ((i10 << 21) & 1879048192), 48, 192);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar3 = mVarA;
            mVar3.n();
        }
        w3 w3VarC = mVar3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.s1
                public final Object invoke(Object obj, Object obj2) {
                    return u1.k(z5, eVar, function0, z6, function2, textStyle, function3, function4, function5, x1Var, ocVar, pcVar, borderStroke, f6, s2Var, mVar, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(g0 g0Var) {
        p002g3.d0.q0(g0Var, p002g3.j.INSTANCE.c());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(boolean z5, androidx.compose.ui.e eVar, Function0 function0, boolean z6, Function2 function2, TextStyle textStyle, Function2 function3, Function2 function4, Function2 function5, x1 x1Var, oc ocVar, pc pcVar, BorderStroke borderStroke, float f6, s2 s2Var, f0.m mVar, int i6, int i7, m mVar2, int i8) {
        i(z5, eVar, function0, z6, function2, textStyle, function3, function4, function5, x1Var, ocVar, pcVar, borderStroke, f6, s2Var, mVar, mVar2, b3.a(i6 | 1), b3.a(i7));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Function2<m, Integer, Unit> q(Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3, long j6, m mVar, int i6) {
        Function2 function4;
        if (w.P()) {
            w.Y(1330309098, i6, -1, "androidx.compose.material3.leadingContent (Chip.kt:2212)");
        }
        if (function2 != null) {
            mVar.s(-1473203984);
            mVar.q();
            function4 = function2;
        } else if (function3 != null) {
            mVar.s(1575390813);
            Function2 function2E = v.e(-237350650, true, new c(j6, function3), mVar, 54);
            mVar.q();
            function4 = function2E;
        } else {
            mVar.s(1575618259);
            mVar.q();
            function4 = null;
        }
        if (w.P()) {
            w.X();
        }
        return function4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> v4<T> r(T t5, m mVar, int i6) {
        if (w.P()) {
            w.Y(-618198444, i6, -1, "androidx.compose.material3.rememberRetainedState (Chip.kt:2248)");
        }
        Object objN = mVar.N();
        if (objN == m.INSTANCE.a()) {
            objN = q4.d(t5, null, 2, null);
            mVar.G(objN);
        }
        b2 b2Var = (b2) objN;
        if (t5 != null) {
            b2Var.setValue(t5);
        }
        if (w.P()) {
            w.X();
        }
        return b2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function2<m, Integer, Unit> s(Function2<? super m, ? super Integer, Unit> function2, long j6, m mVar, int i6) {
        v1.b bVarE;
        if (w.P()) {
            w.Y(-165980551, i6, -1, "androidx.compose.material3.trailingContent (Chip.kt:2231)");
        }
        if (function2 != null) {
            mVar.s(-1219055576);
            bVarE = v.e(-566924201, true, new d(j6, function2), mVar, 54);
            mVar.q();
        } else {
            mVar.s(-1218863531);
            mVar.q();
            bVarE = null;
        }
        if (w.P()) {
            w.X();
        }
        return bVarE;
    }
}

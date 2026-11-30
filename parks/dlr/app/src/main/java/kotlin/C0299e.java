package kotlin;

import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.h;
import p008n1.h0;
import p008n1.i0;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import x2.c0;
import x2.d0;
import x2.e0;
import z2.g;

/* JADX INFO: renamed from: c1.e, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ai\u0010\f\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001a3\u0010\u000f\u001a\u00020\u0001*\u00020\u000e2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a-\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0019\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018\"\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\"\u0014\u0010 \u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001e\"\u0014\u0010\"\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001e¨\u0006#"}, d2 = {"Lkotlin/Function0;", "", "buttons", "Landroidx/compose/ui/e;", "modifier", "title", "text", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "contentColor", "f", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/x1;JJLn1/m;II)V", "Landroidx/compose/foundation/layout/f0;", "d", "(Landroidx/compose/foundation/layout/f0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Lx3/h;", "mainAxisSpacing", "crossAxisSpacing", "content", "h", "(FFLkotlin/jvm/functions/Function2;Ln1/m;I)V", "a", "Landroidx/compose/ui/e;", "TitlePadding", "b", "TextPadding", "Lx3/v;", "c", "J", "TitleBaselineDistanceFromTop", "TextBaselineDistanceFromTitle", "e", "TextBaselineDistanceFromTop", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,450:1\n1282#2,6:451\n1282#2,6:569\n79#3,6:457\n86#3,3:472\n89#3,2:481\n79#3,6:494\n86#3,3:509\n89#3,2:518\n93#3:523\n79#3,6:535\n86#3,3:550\n89#3,2:559\n93#3:564\n93#3:568\n79#3:575\n77#3,8:576\n86#3,3:593\n89#3,2:602\n93#3:607\n347#4,9:463\n356#4:483\n347#4,9:500\n356#4,3:520\n347#4,9:541\n356#4,3:561\n357#4,2:566\n347#4,9:584\n356#4,3:604\n4206#5,6:475\n4206#5,6:512\n4206#5,6:553\n4206#5,6:596\n70#6:484\n67#6,9:485\n77#6:524\n70#6:525\n67#6,9:526\n77#6:565\n113#7:608\n113#7:609\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt\n*L\n259#1:451,6\n351#1:569,6\n249#1:457,6\n249#1:472,3\n249#1:481,2\n252#1:494,6\n252#1:509,3\n252#1:518,2\n252#1:523\n255#1:535,6\n255#1:550,3\n255#1:559,2\n255#1:564\n249#1:568\n351#1:575\n351#1:576,8\n351#1:593,3\n351#1:602,2\n351#1:607\n249#1:463,9\n249#1:483\n252#1:500,9\n252#1:520,3\n255#1:541,9\n255#1:561,3\n249#1:566,2\n351#1:584,9\n351#1:604,3\n249#1:475,6\n252#1:512,6\n255#1:553,6\n351#1:596,6\n252#1:484\n252#1:485,9\n252#1:524\n255#1:525\n255#1:526,9\n255#1:565\n441#1:608\n442#1:609\n*E\n"})
public final class C0299e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final e f8906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final e f8907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f8908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f8909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f8910e;

    /* JADX INFO: renamed from: c1.e$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,450:1\n117#2,2:451\n34#2,6:453\n119#2:459\n117#2,2:460\n34#2,6:462\n119#2:468\n1#3:469\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogBaselineLayout$2$1\n*L\n264#1:451,2\n264#1:453,6\n264#1:459\n268#1:460,2\n268#1:462,6\n268#1:468\n*E\n"})
    static final class a implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8911a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(v vVar, int i6, v vVar2, int i7, v.a aVar) {
            if (vVar != null) {
                v.a.K(aVar, vVar, 0, i6, 0.0f, 4, null);
            }
            if (vVar2 != null) {
                v.a.K(aVar, vVar2, 0, i7, 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:56:0x00ed  */
        @Override // x2.d0
        public final e0 c(m mVar, List<? extends c0> list, long j6) {
            c0 c0Var;
            c0 c0Var2;
            int iIntValue;
            int iIntValue2;
            int iIntValue3;
            final int i6;
            List<? extends c0> list2 = list;
            int size = list2.size();
            int height = 0;
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    c0Var = null;
                    break;
                }
                c0Var = list.get(i7);
                if (Intrinsics.areEqual(i.a(c0Var), "title")) {
                    break;
                }
                i7++;
            }
            c0 c0Var3 = c0Var;
            final v vVarU0 = c0Var3 != null ? c0Var3.u0(x3.b.d(j6, 0, 0, 0, 0, 11, null)) : null;
            int size2 = list2.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size2) {
                    c0Var2 = null;
                    break;
                }
                c0Var2 = list.get(i8);
                if (Intrinsics.areEqual(i.a(c0Var2), "text")) {
                    break;
                }
                i8++;
            }
            c0 c0Var4 = c0Var2;
            final v vVarU1 = c0Var4 != null ? c0Var4.u0(x3.b.d(j6, 0, 0, 0, 0, 11, null)) : null;
            int iMax = Math.max(vVarU0 != null ? vVarU0.getWidth() : 0, vVarU1 != null ? vVarU1.getWidth() : 0);
            if (vVarU0 == null) {
                iIntValue = 0;
            } else {
                int iIntValue4 = Integer.valueOf(vVarU0.H(x2.b.a())).intValue();
                Integer numValueOf = iIntValue4 == Integer.MIN_VALUE ? null : Integer.valueOf(iIntValue4);
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            if (vVarU0 == null) {
                iIntValue2 = 0;
            } else {
                int iH = vVarU0.H(x2.b.b());
                Integer numValueOf2 = iH == Integer.MIN_VALUE ? null : Integer.valueOf(iH);
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                } else {
                    iIntValue2 = 0;
                }
            }
            final int iY1 = mVar.Y1(C0299e.f8908c) - iIntValue;
            if (vVarU1 == null) {
                iIntValue3 = 0;
            } else {
                int iH2 = vVarU1.H(x2.b.a());
                Integer numValueOf3 = iH2 != Integer.MIN_VALUE ? Integer.valueOf(iH2) : null;
                if (numValueOf3 != null) {
                    iIntValue3 = numValueOf3.intValue();
                } else {
                    iIntValue3 = 0;
                }
            }
            int iY2 = vVarU0 == null ? mVar.Y1(C0299e.f8910e) : mVar.Y1(C0299e.f8909d);
            int height2 = vVarU0 != null ? vVarU0.getHeight() + iY1 : 0;
            if (vVarU0 == null) {
                i6 = iY2 - iIntValue3;
            } else {
                i6 = (iIntValue2 == 0 ? height2 - iIntValue3 : (iY1 + iIntValue2) - iIntValue3) + iY2;
            }
            if (vVarU1 != null) {
                if (iIntValue2 == 0) {
                    height = (vVarU1.getHeight() + iY2) - iIntValue3;
                } else {
                    height = ((vVarU1.getHeight() + iY2) - iIntValue3) - ((vVarU0 != null ? vVarU0.getHeight() : 0) - iIntValue2);
                }
            }
            return m.s1(mVar, iMax, height2 + height, null, new Function1() { // from class: c1.d
                public final Object invoke(Object obj) {
                    return C0299e.a.b(vVarU0, iY1, vVarU1, i6, (v.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: renamed from: c1.e$b */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogContent$1\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,450:1\n87#2:451\n83#2,10:452\n94#2:492\n79#3,6:462\n86#3,3:477\n89#3,2:486\n93#3:491\n347#4,9:468\n356#4,3:488\n4206#5,6:480\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogContent$1\n*L\n209#1:451\n209#1:452,10\n209#1:492\n209#1:462,6\n209#1:477,3\n209#1:486,2\n209#1:491\n209#1:468,9\n209#1:488,3\n209#1:480,6\n*E\n"})
    static final class b implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f8912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f8913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f8914c;

        /* JADX INFO: renamed from: c1.e$b$a */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<p008n1.m, Integer, Unit> f8915a;

            /* JADX INFO: renamed from: c1.e$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0119a implements Function2<p008n1.m, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Function2<p008n1.m, Integer, Unit> f8916a;

                /* JADX WARN: Multi-variable type inference failed */
                C0119a(Function2<? super p008n1.m, ? super Integer, Unit> function2) {
                    this.f8916a = function2;
                }

                public final void a(p008n1.m mVar, int i6) {
                    if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                        mVar.n();
                        return;
                    }
                    if (w.P()) {
                        w.Y(-1654653485, i6, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:214)");
                    }
                    oa.j(z3.f10204a.c(mVar, 6).getSubtitle1(), this.f8916a, mVar, 0);
                    if (w.P()) {
                        w.X();
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((p008n1.m) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super p008n1.m, ? super Integer, Unit> function2) {
                this.f8915a = function2;
            }

            public final void a(p008n1.m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(1737550099, i6, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:213)");
                }
                h0.c(u0.c().d(Float.valueOf(s0.f9796a.c(mVar, 6))), v1.v.e(-1654653485, true, new C0119a(this.f8915a), mVar, 54), mVar, x2.f19849i | 48);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((p008n1.m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: c1.e$b$b, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0120b implements Function2<p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<p008n1.m, Integer, Unit> f8917a;

            /* JADX INFO: renamed from: c1.e$b$b$a */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class a implements Function2<p008n1.m, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Function2<p008n1.m, Integer, Unit> f8918a;

                /* JADX WARN: Multi-variable type inference failed */
                a(Function2<? super p008n1.m, ? super Integer, Unit> function2) {
                    this.f8918a = function2;
                }

                public final void a(p008n1.m mVar, int i6) {
                    if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                        mVar.n();
                        return;
                    }
                    if (w.P()) {
                        w.Y(-2126650894, i6, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:225)");
                    }
                    oa.j(z3.f10204a.c(mVar, 6).getBody2(), this.f8918a, mVar, 0);
                    if (w.P()) {
                        w.X();
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((p008n1.m) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C0120b(Function2<? super p008n1.m, ? super Integer, Unit> function2) {
                this.f8917a = function2;
            }

            public final void a(p008n1.m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(1265552690, i6, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:222)");
                }
                h0.c(u0.c().d(Float.valueOf(s0.f9796a.d(mVar, 6))), v1.v.e(-2126650894, true, new a(this.f8917a), mVar, 54), mVar, x2.f19849i | 48);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((p008n1.m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super p008n1.m, ? super Integer, Unit> function2, Function2<? super p008n1.m, ? super Integer, Unit> function3, Function2<? super p008n1.m, ? super Integer, Unit> function4) {
            this.f8912a = function2;
            this.f8913b = function3;
            this.f8914c = function4;
        }

        public final void a(p008n1.m mVar, int i6) {
            v1.b bVarE;
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(802957984, i6, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:208)");
            }
            Function2<p008n1.m, Integer, Unit> function2 = this.f8912a;
            Function2<p008n1.m, Integer, Unit> function3 = this.f8913b;
            Function2<p008n1.m, Integer, Unit> function4 = this.f8914c;
            e.Companion companion = e.INSTANCE;
            d0 d0VarA = androidx.compose.foundation.layout.c0.a(j.f3637a.k(), b2.e.INSTANCE.k(), mVar, 0);
            int iA = h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            e eVarE = androidx.compose.ui.c.e(mVar, companion);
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
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            g0 g0Var = g0.f3571a;
            v1.b bVarE2 = null;
            if (function2 == null) {
                mVar.s(-97968969);
                mVar.q();
                bVarE = null;
            } else {
                mVar.s(-97968968);
                bVarE = v1.v.e(1737550099, true, new a(function2), mVar, 54);
                mVar.q();
            }
            if (function3 == null) {
                mVar.s(-97547524);
            } else {
                mVar.s(-97547523);
                bVarE2 = v1.v.e(1265552690, true, new C0120b(function3), mVar, 54);
            }
            mVar.q();
            C0299e.d(g0Var, bVarE, bVarE2, mVar, 6);
            function4.invoke(mVar, 0);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: c1.e$c */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogFlowRow$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,450:1\n34#2,6:451\n70#2,4:457\n70#2,6:461\n75#2:467\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogFlowRow$1$1\n*L\n389#1:451,6\n420#1:457,4\n433#1:461,6\n420#1:467\n*E\n"})
    static final class c implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f8919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f8920b;

        c(float f6, float f7) {
            this.f8919a = f6;
            this.f8920b = f7;
        }

        private static final boolean b(List<v> list, Ref.IntRef intRef, m mVar, float f6, long j6, v vVar) {
            return list.isEmpty() || (intRef.element + mVar.r1(f6)) + vVar.getWidth() <= x3.b.l(j6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(List list, m mVar, float f6, int i6, List list2, v.a aVar) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                List list3 = (List) list.get(i7);
                int size2 = list3.size();
                int[] iArr = new int[size2];
                int i8 = 0;
                while (i8 < size2) {
                    iArr[i8] = ((v) list3.get(i8)).getWidth() + (i8 < CollectionsKt.getLastIndex(list3) ? mVar.r1(f6) : 0);
                    i8++;
                }
                int[] iArr2 = new int[size2];
                j.f3637a.d().b(mVar, i6, iArr, iArr2);
                int size3 = list3.size();
                for (int i9 = 0; i9 < size3; i9++) {
                    v.a.K(aVar, (v) list3.get(i9), iArr2[i9], ((Number) list2.get(i7)).intValue(), 0.0f, 4, null);
                }
            }
            return Unit.INSTANCE;
        }

        private static final void f(List<List<v>> list, Ref.IntRef intRef, m mVar, float f6, List<v> list2, List<Integer> list3, Ref.IntRef intRef2, List<Integer> list4, Ref.IntRef intRef3, Ref.IntRef intRef4) {
            if (!list.isEmpty()) {
                intRef.element += mVar.r1(f6);
            }
            list.add(0, CollectionsKt.toList(list2));
            list3.add(Integer.valueOf(intRef2.element));
            list4.add(Integer.valueOf(intRef.element));
            intRef.element += intRef2.element;
            intRef3.element = Math.max(intRef3.element, intRef4.element);
            list2.clear();
            intRef4.element = 0;
            intRef2.element = 0;
        }

        @Override // x2.d0
        public final e0 c(final m mVar, List<? extends c0> list, long j6) {
            final ArrayList arrayList;
            List<? extends c0> list2 = list;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            Ref.IntRef intRef = new Ref.IntRef();
            Ref.IntRef intRef2 = new Ref.IntRef();
            ArrayList arrayList5 = new ArrayList();
            Ref.IntRef intRef3 = new Ref.IntRef();
            Ref.IntRef intRef4 = new Ref.IntRef();
            int i6 = 0;
            long jB = x3.c.b(0, x3.b.l(j6), 0, 0, 13, null);
            float f6 = this.f8919a;
            ArrayList arrayList6 = arrayList4;
            float f7 = this.f8920b;
            int size = list2.size();
            while (i6 < size) {
                v vVarU0 = list2.get(i6).u0(jB);
                long j7 = jB;
                int i7 = size;
                int i8 = i6;
                float f8 = f6;
                if (!b(arrayList5, intRef3, mVar, f8, j6, vVarU0)) {
                    Ref.IntRef intRef5 = intRef4;
                    ArrayList arrayList7 = arrayList3;
                    ArrayList arrayList8 = arrayList5;
                    Ref.IntRef intRef6 = intRef;
                    ArrayList arrayList9 = arrayList6;
                    f(arrayList2, intRef2, mVar, f7, arrayList8, arrayList7, intRef5, arrayList9, intRef6, intRef3);
                    arrayList5 = arrayList8;
                    arrayList3 = arrayList7;
                    intRef4 = intRef5;
                    arrayList6 = arrayList9;
                    intRef = intRef6;
                }
                if (!arrayList5.isEmpty()) {
                    intRef3.element += mVar.r1(f8);
                }
                arrayList5.add(vVarU0);
                intRef3.element += vVarU0.getWidth();
                intRef4.element = Math.max(intRef4.element, vVarU0.getHeight());
                i6 = i8 + 1;
                size = i7;
                f6 = f8;
                jB = j7;
                list2 = list;
            }
            if (arrayList5.isEmpty()) {
                arrayList = arrayList2;
            } else {
                arrayList = arrayList2;
                f(arrayList, intRef2, mVar, this.f8920b, arrayList5, arrayList3, intRef4, arrayList6, intRef, intRef3);
                intRef2 = intRef2;
            }
            final int iL = x3.b.l(j6) != Integer.MAX_VALUE ? x3.b.l(j6) : Math.max(intRef.element, x3.b.n(j6));
            int iMax = Math.max(intRef2.element, x3.b.m(j6));
            final float f9 = this.f8919a;
            final ArrayList arrayList10 = arrayList6;
            return m.s1(mVar, iL, iMax, null, new Function1() { // from class: c1.f
                public final Object invoke(Object obj) {
                    return C0299e.c.e(arrayList, mVar, f9, iL, arrayList10, (v.a) obj);
                }
            }, 4, null);
        }
    }

    static {
        e.Companion companion = e.INSTANCE;
        float f6 = 24;
        f8906a = p2.r(companion, x3.h.h(f6), 0.0f, x3.h.h(f6), 0.0f, 10, null);
        f8907b = p2.r(companion, x3.h.h(f6), 0.0f, x3.h.h(f6), x3.h.h(28), 2, null);
        f8908c = x3.w.i(40);
        f8909d = x3.w.i(36);
        f8910e = x3.w.i(38);
    }

    public static final void d(@NotNull final f0 f0Var, @Nullable final Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable final Function2<? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(1213983107);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(f0Var) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function2) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function3) ? 256 : 128;
        }
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (w.P()) {
                w.Y(1213983107, i7, -1, "androidx.compose.material.AlertDialogBaselineLayout (AlertDialog.kt:247)");
            }
            e eVarA = f0Var.a(e.INSTANCE, 1.0f, false);
            Object objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = a.f8911a;
                mVarA.G(objN);
            }
            d0 d0Var = (d0) objN;
            int iA = h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            e eVarE = androidx.compose.ui.c.e(mVarA, eVarA);
            g.Companion companion = g.INSTANCE;
            Function0<g> function0A = companion.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0Var, companion.e());
            z4.b(mVarA2, i0VarF, companion.g());
            Function2<g, Integer, Unit> function2B = companion.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion.f());
            if (function2 == null) {
                mVarA.s(1809237538);
            } else {
                mVarA.s(1809237539);
                e eVarB = i.b(f8906a, "title");
                b2.e.Companion companion2 = b2.e.INSTANCE;
                e eVarB2 = f0Var.b(eVarB, companion2.k());
                d0 d0VarI = q.i(companion2.o(), false);
                int iA2 = h.a(mVarA, 0);
                i0 i0VarF2 = mVarA.f();
                e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarB2);
                Function0<g> function0A2 = companion.a();
                if (mVarA.B() == null) {
                    h.d();
                }
                mVarA.k();
                if (mVarA.getInserting()) {
                    mVarA.T(function0A2);
                } else {
                    mVarA.g();
                }
                p008n1.m mVarA3 = z4.a(mVarA);
                z4.b(mVarA3, d0VarI, companion.e());
                z4.b(mVarA3, i0VarF2, companion.g());
                Function2<g, Integer, Unit> function2B2 = companion.b();
                if (mVarA3.getInserting() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA2))) {
                    mVarA3.G(Integer.valueOf(iA2));
                    mVarA3.c(Integer.valueOf(iA2), function2B2);
                }
                z4.b(mVarA3, eVarE2, companion.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                function2.invoke(mVarA, 0);
                mVarA.i();
            }
            mVarA.q();
            if (function3 == null) {
                mVarA.s(1809370342);
            } else {
                mVarA.s(1809370343);
                e eVarB3 = i.b(f8907b, "text");
                b2.e.Companion companion3 = b2.e.INSTANCE;
                e eVarB4 = f0Var.b(eVarB3, companion3.k());
                d0 d0VarI2 = q.i(companion3.o(), false);
                int iA3 = h.a(mVarA, 0);
                i0 i0VarF3 = mVarA.f();
                e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarB4);
                Function0<g> function0A3 = companion.a();
                if (mVarA.B() == null) {
                    h.d();
                }
                mVarA.k();
                if (mVarA.getInserting()) {
                    mVarA.T(function0A3);
                } else {
                    mVarA.g();
                }
                p008n1.m mVarA4 = z4.a(mVarA);
                z4.b(mVarA4, d0VarI2, companion.e());
                z4.b(mVarA4, i0VarF3, companion.g());
                Function2<g, Integer, Unit> function2B3 = companion.b();
                if (mVarA4.getInserting() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iA3))) {
                    mVarA4.G(Integer.valueOf(iA3));
                    mVarA4.c(Integer.valueOf(iA3), function2B3);
                }
                z4.b(mVarA4, eVarE3, companion.f());
                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3820a;
                function3.invoke(mVarA, 0);
                mVarA.i();
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.c
                public final Object invoke(Object obj, Object obj2) {
                    return C0299e.e(f0Var, function2, function3, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(f0 f0Var, Function2 function2, Function2 function3, int i6, p008n1.m mVar, int i7) {
        d(f0Var, function2, function3, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x011d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0123  */
    /* JADX WARN: Code duplicated, block: B:107:0x0126  */
    /* JADX WARN: Code duplicated, block: B:110:0x012c  */
    /* JADX WARN: Code duplicated, block: B:111:0x013a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0140  */
    /* JADX WARN: Code duplicated, block: B:115:0x014d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0152  */
    /* JADX WARN: Code duplicated, block: B:121:0x0164  */
    /* JADX WARN: Code duplicated, block: B:124:0x019e  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:48:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x007d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:56:0x008e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0095  */
    /* JADX WARN: Code duplicated, block: B:61:0x0099  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:82:0x00df  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f8  */
    public static final void f(@NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable e eVar, @Nullable Function2<? super p008n1.m, ? super Integer, Unit> function3, @Nullable Function2<? super p008n1.m, ? super Integer, Unit> function4, @Nullable x1 x1Var, long j6, long j7, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        e eVar2;
        int i9;
        Function2<? super p008n1.m, ? super Integer, Unit> function5;
        int i10;
        int i11;
        Function2<? super p008n1.m, ? super Integer, Unit> function6;
        int i12;
        x1 medium;
        long jN;
        long jD;
        int i13;
        boolean z5;
        p008n1.m mVar2;
        final e eVar3;
        final Function2<? super p008n1.m, ? super Integer, Unit> function7;
        final Function2<? super p008n1.m, ? super Integer, Unit> function8;
        final x1 x1Var2;
        final long j8;
        final long j9;
        w3 w3VarC;
        int i14;
        int i15;
        p008n1.m mVarA = mVar.A(1945098332);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(function2) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i16 = i7 & 2;
        if (i16 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    function5 = function3;
                    if (mVarA.P(function5)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        function6 = function4;
                        if (mVarA.P(function6)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    if ((i6 & 24576) == 0) {
                        if ((i7 & 16) == 0) {
                            medium = x1Var;
                            int i17 = mVarA.changed(medium) ? 16384 : 8192;
                            i8 |= i17;
                        } else {
                            medium = x1Var;
                        }
                        i8 |= i17;
                    } else {
                        medium = x1Var;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            jN = j6;
                            int i18 = mVarA.x(jN) ? 131072 : 65536;
                            i8 |= i18;
                        } else {
                            jN = j6;
                        }
                        i8 |= i18;
                    } else {
                        jN = j6;
                    }
                    if ((i6 & 1572864) == 0) {
                        if ((i7 & 64) == 0) {
                            jD = j7;
                            int i19 = mVarA.x(jD) ? 1048576 : 524288;
                            i8 |= i19;
                        } else {
                            jD = j7;
                        }
                        i8 |= i19;
                    } else {
                        jD = j7;
                    }
                    i13 = i8;
                    if ((i8 & 599187) != 599186) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i13 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0 || mVarA.p()) {
                            if (i16 != 0) {
                                eVar2 = e.INSTANCE;
                            }
                            if (i9 != 0) {
                                function5 = null;
                            }
                            if (i11 != 0) {
                                function6 = null;
                            }
                            if ((i7 & 16) != 0) {
                                i14 = i13 & (-57345);
                                medium = z3.f10204a.b(mVarA, 6).getMedium();
                            } else {
                                i14 = i13;
                            }
                            if ((i7 & 32) != 0) {
                                jN = z3.f10204a.a(mVarA, 6).n();
                                i15 = i14 & (-458753);
                            } else {
                                i15 = i14;
                            }
                            if ((i7 & 64) != 0) {
                                jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                                i15 &= -3670017;
                            }
                        } else {
                            mVarA.n();
                            i15 = (i7 & 16) != 0 ? i13 & (-57345) : i13;
                            if ((i7 & 32) != 0) {
                                i15 &= -458753;
                            }
                            if ((i7 & 64) != 0) {
                                i15 &= -3670017;
                            }
                        }
                        long j10 = jD;
                        long j11 = jN;
                        x1 x1Var3 = medium;
                        e eVar4 = eVar2;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1945098332, i15, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:201)");
                        }
                        int i20 = ((i15 >> 3) & 14) | 1572864;
                        int i21 = i15 >> 9;
                        mVar2 = mVarA;
                        v7.c(eVar4, x1Var3, j11, j10, null, 0.0f, v1.v.e(802957984, true, new b(function5, function6, function2), mVarA, 54), mVar2, i20 | (i21 & 112) | (i21 & 896) | (i21 & 7168), 48);
                        if (w.P()) {
                            w.X();
                        }
                        function7 = function5;
                        function8 = function6;
                        eVar3 = eVar4;
                        x1Var2 = x1Var3;
                        j8 = j11;
                        j9 = j10;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        eVar3 = eVar2;
                        function7 = function5;
                        function8 = function6;
                        x1Var2 = medium;
                        j8 = jN;
                        j9 = jD;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.b
                            public final Object invoke(Object obj, Object obj2) {
                                return C0299e.g(function2, eVar3, function7, function8, x1Var2, j8, j9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                function6 = function4;
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        medium = x1Var;
                        if (mVarA.changed(medium)) {
                        }
                        i8 |= i17;
                    } else {
                        medium = x1Var;
                    }
                    i8 |= i17;
                } else {
                    medium = x1Var;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        jN = j6;
                        if (mVarA.x(jN)) {
                        }
                        i8 |= i18;
                    } else {
                        jN = j6;
                    }
                    i8 |= i18;
                } else {
                    jN = j6;
                }
                if ((i6 & 1572864) == 0) {
                    if ((i7 & 64) == 0) {
                        jD = j7;
                        if (mVarA.x(jD)) {
                        }
                        i8 |= i19;
                    } else {
                        jD = j7;
                    }
                    i8 |= i19;
                } else {
                    jD = j7;
                }
                i13 = i8;
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            function6 = null;
                        }
                        if ((i7 & 16) != 0) {
                            i14 = i13 & (-57345);
                            medium = z3.f10204a.b(mVarA, 6).getMedium();
                        } else {
                            i14 = i13;
                        }
                        if ((i7 & 32) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i15 = i14 & (-458753);
                        } else {
                            i15 = i14;
                        }
                        if ((i7 & 64) != 0) {
                            jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                            i15 &= -3670017;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            function6 = null;
                        }
                        if ((i7 & 16) != 0) {
                            i14 = i13 & (-57345);
                            medium = z3.f10204a.b(mVarA, 6).getMedium();
                        } else {
                            i14 = i13;
                        }
                        if ((i7 & 32) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i15 = i14 & (-458753);
                        } else {
                            i15 = i14;
                        }
                        if ((i7 & 64) != 0) {
                            jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                            i15 &= -3670017;
                        }
                    }
                    long j12 = jD;
                    long j13 = jN;
                    x1 x1Var4 = medium;
                    e eVar5 = eVar2;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1945098332, i15, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:201)");
                    }
                    int i22 = ((i15 >> 3) & 14) | 1572864;
                    int i23 = i15 >> 9;
                    mVar2 = mVarA;
                    v7.c(eVar5, x1Var4, j13, j12, null, 0.0f, v1.v.e(802957984, true, new b(function5, function6, function2), mVarA, 54), mVar2, i22 | (i23 & 112) | (i23 & 896) | (i23 & 7168), 48);
                    if (w.P()) {
                        w.X();
                    }
                    function7 = function5;
                    function8 = function6;
                    eVar3 = eVar5;
                    x1Var2 = x1Var4;
                    j8 = j13;
                    j9 = j12;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    function7 = function5;
                    function8 = function6;
                    x1Var2 = medium;
                    j8 = jN;
                    j9 = jD;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.b
                        public final Object invoke(Object obj, Object obj2) {
                            return C0299e.g(function2, eVar3, function7, function8, x1Var2, j8, j9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            function5 = function3;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    function6 = function4;
                    if (mVarA.P(function6)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        medium = x1Var;
                        if (mVarA.changed(medium)) {
                        }
                        i8 |= i17;
                    } else {
                        medium = x1Var;
                    }
                    i8 |= i17;
                } else {
                    medium = x1Var;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        jN = j6;
                        if (mVarA.x(jN)) {
                        }
                        i8 |= i18;
                    } else {
                        jN = j6;
                    }
                    i8 |= i18;
                } else {
                    jN = j6;
                }
                if ((i6 & 1572864) == 0) {
                    if ((i7 & 64) == 0) {
                        jD = j7;
                        if (mVarA.x(jD)) {
                        }
                        i8 |= i19;
                    } else {
                        jD = j7;
                    }
                    i8 |= i19;
                } else {
                    jD = j7;
                }
                i13 = i8;
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            function6 = null;
                        }
                        if ((i7 & 16) != 0) {
                            i14 = i13 & (-57345);
                            medium = z3.f10204a.b(mVarA, 6).getMedium();
                        } else {
                            i14 = i13;
                        }
                        if ((i7 & 32) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i15 = i14 & (-458753);
                        } else {
                            i15 = i14;
                        }
                        if ((i7 & 64) != 0) {
                            jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                            i15 &= -3670017;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            function6 = null;
                        }
                        if ((i7 & 16) != 0) {
                            i14 = i13 & (-57345);
                            medium = z3.f10204a.b(mVarA, 6).getMedium();
                        } else {
                            i14 = i13;
                        }
                        if ((i7 & 32) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i15 = i14 & (-458753);
                        } else {
                            i15 = i14;
                        }
                        if ((i7 & 64) != 0) {
                            jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                            i15 &= -3670017;
                        }
                    }
                    long j14 = jD;
                    long j15 = jN;
                    x1 x1Var5 = medium;
                    e eVar6 = eVar2;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1945098332, i15, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:201)");
                    }
                    int i24 = ((i15 >> 3) & 14) | 1572864;
                    int i25 = i15 >> 9;
                    mVar2 = mVarA;
                    v7.c(eVar6, x1Var5, j15, j14, null, 0.0f, v1.v.e(802957984, true, new b(function5, function6, function2), mVarA, 54), mVar2, i24 | (i25 & 112) | (i25 & 896) | (i25 & 7168), 48);
                    if (w.P()) {
                        w.X();
                    }
                    function7 = function5;
                    function8 = function6;
                    eVar3 = eVar6;
                    x1Var2 = x1Var5;
                    j8 = j15;
                    j9 = j14;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    function7 = function5;
                    function8 = function6;
                    x1Var2 = medium;
                    j8 = jN;
                    j9 = jD;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.b
                        public final Object invoke(Object obj, Object obj2) {
                            return C0299e.g(function2, eVar3, function7, function8, x1Var2, j8, j9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            function6 = function4;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    medium = x1Var;
                    if (mVarA.changed(medium)) {
                    }
                    i8 |= i17;
                } else {
                    medium = x1Var;
                }
                i8 |= i17;
            } else {
                medium = x1Var;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    jN = j6;
                    if (mVarA.x(jN)) {
                    }
                    i8 |= i18;
                } else {
                    jN = j6;
                }
                i8 |= i18;
            } else {
                jN = j6;
            }
            if ((i6 & 1572864) == 0) {
                if ((i7 & 64) == 0) {
                    jD = j7;
                    if (mVarA.x(jD)) {
                    }
                    i8 |= i19;
                } else {
                    jD = j7;
                }
                i8 |= i19;
            } else {
                jD = j7;
            }
            i13 = i8;
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i13 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = null;
                    }
                    if ((i7 & 16) != 0) {
                        i14 = i13 & (-57345);
                        medium = z3.f10204a.b(mVarA, 6).getMedium();
                    } else {
                        i14 = i13;
                    }
                    if ((i7 & 32) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i15 = i14 & (-458753);
                    } else {
                        i15 = i14;
                    }
                    if ((i7 & 64) != 0) {
                        jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                        i15 &= -3670017;
                    }
                } else {
                    if (i16 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = null;
                    }
                    if ((i7 & 16) != 0) {
                        i14 = i13 & (-57345);
                        medium = z3.f10204a.b(mVarA, 6).getMedium();
                    } else {
                        i14 = i13;
                    }
                    if ((i7 & 32) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i15 = i14 & (-458753);
                    } else {
                        i15 = i14;
                    }
                    if ((i7 & 64) != 0) {
                        jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                        i15 &= -3670017;
                    }
                }
                long j16 = jD;
                long j17 = jN;
                x1 x1Var6 = medium;
                e eVar7 = eVar2;
                mVarA.H();
                if (w.P()) {
                    w.Y(1945098332, i15, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:201)");
                }
                int i26 = ((i15 >> 3) & 14) | 1572864;
                int i27 = i15 >> 9;
                mVar2 = mVarA;
                v7.c(eVar7, x1Var6, j17, j16, null, 0.0f, v1.v.e(802957984, true, new b(function5, function6, function2), mVarA, 54), mVar2, i26 | (i27 & 112) | (i27 & 896) | (i27 & 7168), 48);
                if (w.P()) {
                    w.X();
                }
                function7 = function5;
                function8 = function6;
                eVar3 = eVar7;
                x1Var2 = x1Var6;
                j8 = j17;
                j9 = j16;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                function7 = function5;
                function8 = function6;
                x1Var2 = medium;
                j8 = jN;
                j9 = jD;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.b
                    public final Object invoke(Object obj, Object obj2) {
                        return C0299e.g(function2, eVar3, function7, function8, x1Var2, j8, j9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                function5 = function3;
                if (mVarA.P(function5)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    function6 = function4;
                    if (mVarA.P(function6)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        medium = x1Var;
                        if (mVarA.changed(medium)) {
                        }
                        i8 |= i17;
                    } else {
                        medium = x1Var;
                    }
                    i8 |= i17;
                } else {
                    medium = x1Var;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        jN = j6;
                        if (mVarA.x(jN)) {
                        }
                        i8 |= i18;
                    } else {
                        jN = j6;
                    }
                    i8 |= i18;
                } else {
                    jN = j6;
                }
                if ((i6 & 1572864) == 0) {
                    if ((i7 & 64) == 0) {
                        jD = j7;
                        if (mVarA.x(jD)) {
                        }
                        i8 |= i19;
                    } else {
                        jD = j7;
                    }
                    i8 |= i19;
                } else {
                    jD = j7;
                }
                i13 = i8;
                if ((i8 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i13 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i16 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            function6 = null;
                        }
                        if ((i7 & 16) != 0) {
                            i14 = i13 & (-57345);
                            medium = z3.f10204a.b(mVarA, 6).getMedium();
                        } else {
                            i14 = i13;
                        }
                        if ((i7 & 32) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i15 = i14 & (-458753);
                        } else {
                            i15 = i14;
                        }
                        if ((i7 & 64) != 0) {
                            jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                            i15 &= -3670017;
                        }
                    } else {
                        if (i16 != 0) {
                            eVar2 = e.INSTANCE;
                        }
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i11 != 0) {
                            function6 = null;
                        }
                        if ((i7 & 16) != 0) {
                            i14 = i13 & (-57345);
                            medium = z3.f10204a.b(mVarA, 6).getMedium();
                        } else {
                            i14 = i13;
                        }
                        if ((i7 & 32) != 0) {
                            jN = z3.f10204a.a(mVarA, 6).n();
                            i15 = i14 & (-458753);
                        } else {
                            i15 = i14;
                        }
                        if ((i7 & 64) != 0) {
                            jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                            i15 &= -3670017;
                        }
                    }
                    long j18 = jD;
                    long j19 = jN;
                    x1 x1Var7 = medium;
                    e eVar8 = eVar2;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1945098332, i15, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:201)");
                    }
                    int i28 = ((i15 >> 3) & 14) | 1572864;
                    int i29 = i15 >> 9;
                    mVar2 = mVarA;
                    v7.c(eVar8, x1Var7, j19, j18, null, 0.0f, v1.v.e(802957984, true, new b(function5, function6, function2), mVarA, 54), mVar2, i28 | (i29 & 112) | (i29 & 896) | (i29 & 7168), 48);
                    if (w.P()) {
                        w.X();
                    }
                    function7 = function5;
                    function8 = function6;
                    eVar3 = eVar8;
                    x1Var2 = x1Var7;
                    j8 = j19;
                    j9 = j18;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    eVar3 = eVar2;
                    function7 = function5;
                    function8 = function6;
                    x1Var2 = medium;
                    j8 = jN;
                    j9 = jD;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.b
                        public final Object invoke(Object obj, Object obj2) {
                            return C0299e.g(function2, eVar3, function7, function8, x1Var2, j8, j9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            function6 = function4;
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    medium = x1Var;
                    if (mVarA.changed(medium)) {
                    }
                    i8 |= i17;
                } else {
                    medium = x1Var;
                }
                i8 |= i17;
            } else {
                medium = x1Var;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    jN = j6;
                    if (mVarA.x(jN)) {
                    }
                    i8 |= i18;
                } else {
                    jN = j6;
                }
                i8 |= i18;
            } else {
                jN = j6;
            }
            if ((i6 & 1572864) == 0) {
                if ((i7 & 64) == 0) {
                    jD = j7;
                    if (mVarA.x(jD)) {
                    }
                    i8 |= i19;
                } else {
                    jD = j7;
                }
                i8 |= i19;
            } else {
                jD = j7;
            }
            i13 = i8;
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i13 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = null;
                    }
                    if ((i7 & 16) != 0) {
                        i14 = i13 & (-57345);
                        medium = z3.f10204a.b(mVarA, 6).getMedium();
                    } else {
                        i14 = i13;
                    }
                    if ((i7 & 32) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i15 = i14 & (-458753);
                    } else {
                        i15 = i14;
                    }
                    if ((i7 & 64) != 0) {
                        jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                        i15 &= -3670017;
                    }
                } else {
                    if (i16 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = null;
                    }
                    if ((i7 & 16) != 0) {
                        i14 = i13 & (-57345);
                        medium = z3.f10204a.b(mVarA, 6).getMedium();
                    } else {
                        i14 = i13;
                    }
                    if ((i7 & 32) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i15 = i14 & (-458753);
                    } else {
                        i15 = i14;
                    }
                    if ((i7 & 64) != 0) {
                        jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                        i15 &= -3670017;
                    }
                }
                long j110 = jD;
                long j111 = jN;
                x1 x1Var8 = medium;
                e eVar9 = eVar2;
                mVarA.H();
                if (w.P()) {
                    w.Y(1945098332, i15, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:201)");
                }
                int i210 = ((i15 >> 3) & 14) | 1572864;
                int i211 = i15 >> 9;
                mVar2 = mVarA;
                v7.c(eVar9, x1Var8, j111, j110, null, 0.0f, v1.v.e(802957984, true, new b(function5, function6, function2), mVarA, 54), mVar2, i210 | (i211 & 112) | (i211 & 896) | (i211 & 7168), 48);
                if (w.P()) {
                    w.X();
                }
                function7 = function5;
                function8 = function6;
                eVar3 = eVar9;
                x1Var2 = x1Var8;
                j8 = j111;
                j9 = j110;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                function7 = function5;
                function8 = function6;
                x1Var2 = medium;
                j8 = jN;
                j9 = jD;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.b
                    public final Object invoke(Object obj, Object obj2) {
                        return C0299e.g(function2, eVar3, function7, function8, x1Var2, j8, j9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        function5 = function3;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                function6 = function4;
                if (mVarA.P(function6)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    medium = x1Var;
                    if (mVarA.changed(medium)) {
                    }
                    i8 |= i17;
                } else {
                    medium = x1Var;
                }
                i8 |= i17;
            } else {
                medium = x1Var;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    jN = j6;
                    if (mVarA.x(jN)) {
                    }
                    i8 |= i18;
                } else {
                    jN = j6;
                }
                i8 |= i18;
            } else {
                jN = j6;
            }
            if ((i6 & 1572864) == 0) {
                if ((i7 & 64) == 0) {
                    jD = j7;
                    if (mVarA.x(jD)) {
                    }
                    i8 |= i19;
                } else {
                    jD = j7;
                }
                i8 |= i19;
            } else {
                jD = j7;
            }
            i13 = i8;
            if ((i8 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i13 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i16 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = null;
                    }
                    if ((i7 & 16) != 0) {
                        i14 = i13 & (-57345);
                        medium = z3.f10204a.b(mVarA, 6).getMedium();
                    } else {
                        i14 = i13;
                    }
                    if ((i7 & 32) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i15 = i14 & (-458753);
                    } else {
                        i15 = i14;
                    }
                    if ((i7 & 64) != 0) {
                        jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                        i15 &= -3670017;
                    }
                } else {
                    if (i16 != 0) {
                        eVar2 = e.INSTANCE;
                    }
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i11 != 0) {
                        function6 = null;
                    }
                    if ((i7 & 16) != 0) {
                        i14 = i13 & (-57345);
                        medium = z3.f10204a.b(mVarA, 6).getMedium();
                    } else {
                        i14 = i13;
                    }
                    if ((i7 & 32) != 0) {
                        jN = z3.f10204a.a(mVarA, 6).n();
                        i15 = i14 & (-458753);
                    } else {
                        i15 = i14;
                    }
                    if ((i7 & 64) != 0) {
                        jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                        i15 &= -3670017;
                    }
                }
                long j112 = jD;
                long j113 = jN;
                x1 x1Var9 = medium;
                e eVar10 = eVar2;
                mVarA.H();
                if (w.P()) {
                    w.Y(1945098332, i15, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:201)");
                }
                int i212 = ((i15 >> 3) & 14) | 1572864;
                int i213 = i15 >> 9;
                mVar2 = mVarA;
                v7.c(eVar10, x1Var9, j113, j112, null, 0.0f, v1.v.e(802957984, true, new b(function5, function6, function2), mVarA, 54), mVar2, i212 | (i213 & 112) | (i213 & 896) | (i213 & 7168), 48);
                if (w.P()) {
                    w.X();
                }
                function7 = function5;
                function8 = function6;
                eVar3 = eVar10;
                x1Var2 = x1Var9;
                j8 = j113;
                j9 = j112;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                function7 = function5;
                function8 = function6;
                x1Var2 = medium;
                j8 = jN;
                j9 = jD;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.b
                    public final Object invoke(Object obj, Object obj2) {
                        return C0299e.g(function2, eVar3, function7, function8, x1Var2, j8, j9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        function6 = function4;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                medium = x1Var;
                if (mVarA.changed(medium)) {
                }
                i8 |= i17;
            } else {
                medium = x1Var;
            }
            i8 |= i17;
        } else {
            medium = x1Var;
        }
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                jN = j6;
                if (mVarA.x(jN)) {
                }
                i8 |= i18;
            } else {
                jN = j6;
            }
            i8 |= i18;
        } else {
            jN = j6;
        }
        if ((i6 & 1572864) == 0) {
            if ((i7 & 64) == 0) {
                jD = j7;
                if (mVarA.x(jD)) {
                }
                i8 |= i19;
            } else {
                jD = j7;
            }
            i8 |= i19;
        } else {
            jD = j7;
        }
        i13 = i8;
        if ((i8 & 599187) != 599186) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i13 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i16 != 0) {
                    eVar2 = e.INSTANCE;
                }
                if (i9 != 0) {
                    function5 = null;
                }
                if (i11 != 0) {
                    function6 = null;
                }
                if ((i7 & 16) != 0) {
                    i14 = i13 & (-57345);
                    medium = z3.f10204a.b(mVarA, 6).getMedium();
                } else {
                    i14 = i13;
                }
                if ((i7 & 32) != 0) {
                    jN = z3.f10204a.a(mVarA, 6).n();
                    i15 = i14 & (-458753);
                } else {
                    i15 = i14;
                }
                if ((i7 & 64) != 0) {
                    jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                    i15 &= -3670017;
                }
            } else {
                if (i16 != 0) {
                    eVar2 = e.INSTANCE;
                }
                if (i9 != 0) {
                    function5 = null;
                }
                if (i11 != 0) {
                    function6 = null;
                }
                if ((i7 & 16) != 0) {
                    i14 = i13 & (-57345);
                    medium = z3.f10204a.b(mVarA, 6).getMedium();
                } else {
                    i14 = i13;
                }
                if ((i7 & 32) != 0) {
                    jN = z3.f10204a.a(mVarA, 6).n();
                    i15 = i14 & (-458753);
                } else {
                    i15 = i14;
                }
                if ((i7 & 64) != 0) {
                    jD = n0.d(jN, mVarA, (i15 >> 15) & 14);
                    i15 &= -3670017;
                }
            }
            long j114 = jD;
            long j115 = jN;
            x1 x1Var10 = medium;
            e eVar11 = eVar2;
            mVarA.H();
            if (w.P()) {
                w.Y(1945098332, i15, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:201)");
            }
            int i214 = ((i15 >> 3) & 14) | 1572864;
            int i215 = i15 >> 9;
            mVar2 = mVarA;
            v7.c(eVar11, x1Var10, j115, j114, null, 0.0f, v1.v.e(802957984, true, new b(function5, function6, function2), mVarA, 54), mVar2, i214 | (i215 & 112) | (i215 & 896) | (i215 & 7168), 48);
            if (w.P()) {
                w.X();
            }
            function7 = function5;
            function8 = function6;
            eVar3 = eVar11;
            x1Var2 = x1Var10;
            j8 = j115;
            j9 = j114;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            function7 = function5;
            function8 = function6;
            x1Var2 = medium;
            j8 = jN;
            j9 = jD;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.b
                public final Object invoke(Object obj, Object obj2) {
                    return C0299e.g(function2, eVar3, function7, function8, x1Var2, j8, j9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function2 function2, e eVar, Function2 function3, Function2 function4, x1 x1Var, long j6, long j7, int i6, int i7, p008n1.m mVar, int i8) {
        f(function2, eVar, function3, function4, x1Var, j6, j7, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void h(final float f6, final float f7, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(1271829505);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.u(f6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.u(f7) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function2) ? 256 : 128;
        }
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (w.P()) {
                w.Y(1271829505, i7, -1, "androidx.compose.material.AlertDialogFlowRow (AlertDialog.kt:349)");
            }
            boolean z5 = ((i7 & 14) == 4) | ((i7 & 112) == 32);
            Object objN = mVarA.N();
            if (z5 || objN == p008n1.m.INSTANCE.a()) {
                objN = new c(f6, f7);
                mVarA.G(objN);
            }
            d0 d0Var = (d0) objN;
            int i8 = (i7 >> 6) & 14;
            e.Companion companion = e.INSTANCE;
            int iA = h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            e eVarE = androidx.compose.ui.c.e(mVarA, companion);
            g.Companion companion2 = g.INSTANCE;
            Function0<g> function0A = companion2.a();
            int i9 = ((i8 << 6) & 896) | 6;
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0Var, companion2.e());
            z4.b(mVarA2, i0VarF, companion2.g());
            Function2<g, Integer, Unit> function2B = companion2.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion2.f());
            function2.invoke(mVarA, Integer.valueOf((i9 >> 6) & 14));
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.a
                public final Object invoke(Object obj, Object obj2) {
                    return C0299e.i(f6, f7, function2, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(float f6, float f7, Function2 function2, int i6, p008n1.m mVar, int i7) {
        h(f6, f7, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }
}

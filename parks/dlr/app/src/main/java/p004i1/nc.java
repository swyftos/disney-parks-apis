package p004i1;

import a0.h0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.layout.u1;
import androidx.compose.foundation.layout.w1;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import f0.k;
import f0.l;
import f0.o;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import m1.b0;
import m1.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.g0;
import p002g3.u;
import p008n1.Function0;
import p008n1.b3;
import p008n1.e4;
import p008n1.i0;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.z1;
import p008n1.z4;
import v1.v;
import x2.c0;
import x2.d0;
import x2.k0;
import x3.b;
import x3.h;
import z2.g;
import zm0.i;
import zm0.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\u001a\u008d\u0001\u0010\u0015\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a<\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u0017\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0019¢\u0006\u0002\b\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a3\u0010\u001e\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0019\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!*\u00020 H\u0003¢\u0006\u0004\b#\u0010$\u001a)\u0010'\u001a\u00020\b*\u00020\b2\u0006\u0010%\u001a\u00020\u00012\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b'\u0010(\"\u0014\u0010+\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Li1/jd;", "", "selected", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/e;", "modifier", "enabled", "Li1/bc;", "colors", "Landroidx/compose/foundation/t;", "border", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "Lf0/m;", "interactionSource", "icon", "label", "g", "(Li1/jd;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/e;ZLi1/bc;Landroidx/compose/foundation/t;Landroidx/compose/foundation/layout/s2;Lf0/m;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;III)V", "Lx3/h;", "space", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "content", "l", "(Landroidx/compose/ui/e;FLkotlin/jvm/functions/Function3;Ln1/m;II)V", "j", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/s2;Ln1/m;I)V", "Lf0/k;", "Ln1/v4;", "", "p", "(Lf0/k;Ln1/m;I)Ln1/v4;", "checked", "interactionCount", "q", "(Landroidx/compose/ui/e;ZLn1/v4;)Landroidx/compose/ui/e;", "a", "F", "IconSpacing", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegmentedButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,848:1\n1282#2,6:849\n1282#2,6:855\n1282#2,6:861\n1282#2,6:901\n1282#2,6:945\n1282#2,6:995\n1282#2,6:1001\n55#3:867\n55#3:911\n99#4,6:868\n106#4:910\n99#4,6:912\n106#4:954\n79#5,6:874\n86#5,3:889\n89#5,2:898\n93#5:909\n79#5,6:918\n86#5,3:933\n89#5,2:942\n93#5:953\n79#5,6:964\n86#5,3:979\n89#5,2:988\n93#5:993\n347#6,9:880\n356#6:900\n357#6,2:907\n347#6,9:924\n356#6:944\n357#6,2:951\n347#6,9:970\n356#6,3:990\n4206#7,6:892\n4206#7,6:936\n4206#7,6:982\n70#8:955\n68#8,8:956\n77#8:994\n113#9:1007\n*S KotlinDebug\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonKt\n*L\n145#1:849,6\n225#1:855,6\n239#1:861,6\n342#1:901,6\n377#1:945,6\n461#1:995,6\n462#1:1001,6\n339#1:867\n374#1:911\n333#1:868,6\n333#1:910\n369#1:912,6\n369#1:954\n333#1:874,6\n333#1:889,3\n333#1:898,2\n333#1:909\n369#1:918,6\n369#1:933,3\n369#1:942,2\n369#1:953\n388#1:964,6\n388#1:979,3\n388#1:988,2\n388#1:993\n333#1:880,9\n333#1:900\n333#1:907,2\n369#1:924,9\n369#1:944\n369#1:951,2\n388#1:970,9\n388#1:990,3\n333#1:892,6\n369#1:936,6\n388#1:982,6\n388#1:955\n388#1:956,8\n388#1:994\n841#1:1007\n*E\n"})
public final class nc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f14312a = h.h(8);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f14313a;

        a(boolean z5) {
            this.f14313a = z5;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-643804033, i6, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:220)");
            }
            gc.f13467a.e(this.f14313a, null, null, mVar, 3072, 6);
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
        final /* synthetic */ Function2<m, Integer, Unit> f14314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f14315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s2 f14316c;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3, s2 s2Var) {
            this.f14314a = function2;
            this.f14315b = function3;
            this.f14316c = s2Var;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1208080836, i6, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:248)");
            }
            nc.j(this.f14314a, this.f14315b, this.f14316c, mVar, 0);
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
    @SourceDebugExtension({"SMAP\nSegmentedButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonKt$SegmentedButtonContent$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,848:1\n607#2:849\n604#2,6:850\n1282#3,3:856\n1285#3,3:860\n1282#3,6:863\n1247#3,6:874\n605#4:859\n165#5,5:869\n79#5,6:880\n86#5,3:895\n89#5,2:904\n93#5:909\n171#5:910\n347#6,9:886\n356#6,3:906\n4206#7,6:898\n*S KotlinDebug\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonKt$SegmentedButtonContent$1$1\n*L\n393#1:849\n393#1:850,6\n393#1:856,3\n393#1:860,3\n394#1:863,6\n398#1:874,6\n393#1:859\n398#1:869,5\n398#1:880,6\n398#1:895,3\n398#1:904,2\n398#1:909\n398#1:910\n398#1:886,9\n398#1:906,3\n398#1:898,6\n*E\n"})
    static final class c implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f14317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f14318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h0<Integer> f14319c;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3, h0<Integer> h0Var) {
            this.f14317a = function2;
            this.f14318b = function3;
            this.f14319c = h0Var;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1372614088, i6, -1, "androidx.compose.material3.SegmentedButtonContent.<anonymous>.<anonymous> (SegmentedButton.kt:392)");
            }
            Object objN = mVar.N();
            m.Companion companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = Function0.k(EmptyCoroutineContext.INSTANCE, mVar);
                mVar.G(objN);
            }
            p0 p0Var = (p0) objN;
            h0<Integer> h0Var = this.f14319c;
            Object objN2 = mVar.N();
            if (objN2 == companion.a()) {
                objN2 = new dc(p0Var, h0Var);
                mVar.G(objN2);
            }
            dc dcVar = (dc) objN2;
            e eVarA = u1.a(e.INSTANCE, w1.Min);
            Function2<m, Integer, Unit> function2A = x2.w.a(CollectionsKt.listOf(new Function2[]{this.f14317a, this.f14318b}));
            Object objN3 = mVar.N();
            if (objN3 == companion.a()) {
                objN3 = k0.a(dcVar);
                mVar.G(objN3);
            }
            d0 d0Var = (d0) objN3;
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            e eVarE = androidx.compose.ui.c.e(mVar, eVarA);
            g.Companion companion2 = g.INSTANCE;
            kotlin.jvm.functions.Function0<g> function0A = companion2.a();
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
            z4.b(mVarA, d0Var, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            function2A.invoke(mVar, 0);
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SegmentedButtonKt$interactionCountAsState$1$1", f = "SegmentedButton.kt", i = {}, l = {463}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14320o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k f14321p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z1 f14322q;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z1 f14323a;

            a(z1 z1Var) {
                this.f14323a = z1Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(f0.j jVar, Continuation<? super Unit> continuation) {
                if ((jVar instanceof o.b) || (jVar instanceof f0.d)) {
                    z1 z1Var = this.f14323a;
                    z1Var.f(z1Var.c() + 1);
                } else if ((jVar instanceof o.c) || (jVar instanceof f0.e) || (jVar instanceof o.a)) {
                    z1 z1Var2 = this.f14323a;
                    z1Var2.f(z1Var2.c() - 1);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(k kVar, z1 z1Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f14321p = kVar;
            this.f14322q = z1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f14321p, this.f14322q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14320o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                i<f0.j> iVarC = this.f14321p.c();
                a aVar = new a(this.f14322q);
                this.f14320o = 1;
                if (iVarC.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x011a  */
    /* JADX WARN: Code duplicated, block: B:102:0x011e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0128  */
    /* JADX WARN: Code duplicated, block: B:105:0x012b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0133  */
    /* JADX WARN: Code duplicated, block: B:110:0x013a  */
    /* JADX WARN: Code duplicated, block: B:112:0x013e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0148  */
    /* JADX WARN: Code duplicated, block: B:115:0x014b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0150  */
    /* JADX WARN: Code duplicated, block: B:120:0x015a  */
    /* JADX WARN: Code duplicated, block: B:122:0x015f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0163  */
    /* JADX WARN: Code duplicated, block: B:126:0x0169  */
    /* JADX WARN: Code duplicated, block: B:127:0x016c  */
    /* JADX WARN: Code duplicated, block: B:131:0x017c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0185  */
    /* JADX WARN: Code duplicated, block: B:138:0x018e  */
    /* JADX WARN: Code duplicated, block: B:140:0x019c  */
    /* JADX WARN: Code duplicated, block: B:150:0x01bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:157:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:160:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:162:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:163:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:166:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:168:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:170:0x0219  */
    /* JADX WARN: Code duplicated, block: B:173:0x0230  */
    /* JADX WARN: Code duplicated, block: B:175:0x023a  */
    /* JADX WARN: Code duplicated, block: B:177:0x024c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0259  */
    /* JADX WARN: Code duplicated, block: B:182:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:185:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:187:0x030f  */
    /* JADX WARN: Code duplicated, block: B:190:0x0320  */
    /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00df  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:91:0x0100  */
    /* JADX WARN: Code duplicated, block: B:93:0x0106  */
    /* JADX WARN: Code duplicated, block: B:94:0x0109  */
    /* JADX WARN: Code duplicated, block: B:98:0x0113  */
    public static final void g(@NotNull final jd jdVar, final boolean z5, @NotNull final kotlin.jvm.functions.Function0<Unit> function0, @NotNull final x1 x1Var, @Nullable e eVar, boolean z6, @Nullable bc bcVar, @Nullable BorderStroke borderStroke, @Nullable s2 s2Var, @Nullable f0.m mVar, @Nullable Function2<? super m, ? super Integer, Unit> function2, @NotNull final Function2<? super m, ? super Integer, Unit> function3, @Nullable m mVar2, final int i6, final int i7, final int i8) throws NoWhenBranchMatchedException {
        int i9;
        x1 x1Var2;
        int i10;
        int i11;
        e eVar2;
        int i12;
        int i13;
        final boolean z7;
        int i14;
        final bc bcVarI;
        BorderStroke borderStrokeH;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z8;
        final s2 s2Var2;
        final Function2<? super m, ? super Integer, Unit> function4;
        final BorderStroke borderStroke2;
        final e eVar3;
        final f0.m mVar3;
        w3 w3VarC;
        e eVar4;
        s2 s2VarL;
        f0.m mVar4;
        Function2<? super m, ? super Integer, Unit> function2E;
        BorderStroke borderStroke3;
        f0.m mVar5;
        Object objN;
        Object objN2;
        int i24;
        int i25;
        m mVarA = mVar2.A(1532041126);
        if ((Integer.MIN_VALUE & i8) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (mVarA.changed(jdVar) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 1) != 0) {
            i9 |= 48;
        } else if ((i6 & 48) == 0) {
            i9 |= mVarA.t(z5) ? 32 : 16;
        }
        if ((i8 & 2) == 0) {
            if ((i6 & 384) == 0) {
                i9 |= mVarA.P(function0) ? 256 : 128;
            }
            if ((i8 & 4) != 0) {
                if ((i6 & 3072) == 0) {
                    x1Var2 = x1Var;
                    if (mVarA.changed(x1Var2)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i9 |= i10;
                }
                i11 = i8 & 8;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        eVar2 = eVar;
                        if (mVarA.changed(eVar2)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i9 |= i12;
                    }
                    i13 = i8 & 16;
                    if (i13 != 0) {
                        i9 |= 196608;
                        z7 = z6;
                    } else {
                        z7 = z6;
                        if ((i6 & 196608) == 0) {
                            if (mVarA.t(z7)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i9 |= i14;
                        }
                    }
                    if ((i6 & 1572864) == 0) {
                        bcVarI = bcVar;
                        if ((i8 & 32) == 0 || !mVarA.changed(bcVarI)) {
                            i25 = 524288;
                        } else {
                            i25 = 1048576;
                        }
                        i9 |= i25;
                    } else {
                        bcVarI = bcVar;
                    }
                    if ((i6 & 12582912) == 0) {
                        borderStrokeH = borderStroke;
                        if ((i8 & 64) == 0 || !mVarA.changed(borderStrokeH)) {
                            i24 = 4194304;
                        } else {
                            i24 = 8388608;
                        }
                        i9 |= i24;
                    } else {
                        borderStrokeH = borderStroke;
                    }
                    i15 = i8 & 128;
                    if (i15 != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (mVarA.changed(s2Var)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i9 |= i16;
                    }
                    i17 = i8 & 256;
                    if (i17 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.changed(mVar)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i9 |= i18;
                        }
                        i19 = i8 & 512;
                        if (i19 != 0) {
                            i20 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (mVarA.P(function2)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i7 | i21;
                        } else {
                            i20 = i7;
                        }
                        if ((i8 & 1024) != 0) {
                            i20 |= 48;
                        } else if ((i7 & 48) == 0) {
                            if (mVarA.P(function3)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378 || (i23 & 19) != 18) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0 || mVarA.p()) {
                                if (i11 != 0) {
                                    eVar4 = e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    bcVarI = gc.f13467a.i(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if ((i8 & 64) != 0) {
                                    borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                                    i9 &= -29360129;
                                }
                                if (i15 != 0) {
                                    s2VarL = gc.f13467a.l();
                                } else {
                                    s2VarL = s2Var;
                                }
                                if (i17 != 0) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar;
                                }
                                if (i19 != 0) {
                                    eVar2 = eVar4;
                                    function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                                } else {
                                    eVar2 = eVar4;
                                    function2E = function2;
                                }
                                borderStroke3 = borderStrokeH;
                            } else {
                                mVarA.n();
                                if ((i8 & 32) != 0) {
                                    i9 &= -3670017;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -29360129;
                                }
                                mVar4 = mVar;
                                z7 = z7;
                                bcVarI = bcVarI;
                                borderStroke3 = borderStrokeH;
                                s2VarL = s2Var;
                                function2E = function2;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                            }
                            if (mVar4 == null) {
                                mVarA.s(-1579561419);
                                objN2 = mVarA.N();
                                if (objN2 == m.INSTANCE.a()) {
                                    objN2 = l.a();
                                    mVarA.G(objN2);
                                }
                                mVar5 = (f0.m) objN2;
                                mVarA.q();
                            } else {
                                mVarA.s(-882238238);
                                mVarA.q();
                                mVar5 = mVar4;
                            }
                            long jB = bcVarI.b(z7, z5);
                            long jC = bcVarI.c(z7, z5);
                            e eVar5 = eVar2;
                            e eVarQ = q(f3.d(jdVar, eVar5, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                            r0 r0Var = r0.f14685a;
                            e eVarA = i3.a(eVarQ, r0Var.n(), r0Var.m());
                            objN = mVarA.N();
                            if (objN == m.INSTANCE.a()) {
                                objN = new Function1() { // from class: i1.ic
                                    public final Object invoke(Object obj) {
                                        return nc.h((g0) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            s2 s2Var3 = s2VarL;
                            bc bcVar2 = bcVarI;
                            Function2<? super m, ? super Integer, Unit> function5 = function2E;
                            gf.d(z5, function0, u.f(eVarA, false, (Function1) objN, 1, null), z7, x1Var2, jB, jC, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                            if (w.P()) {
                                w.X();
                            }
                            z7 = z7;
                            borderStroke2 = borderStroke3;
                            mVar3 = mVar4;
                            bcVarI = bcVar2;
                            function4 = function5;
                            s2Var2 = s2Var3;
                            eVar3 = eVar5;
                        } else {
                            mVarA.n();
                            s2Var2 = s2Var;
                            function4 = function2;
                            borderStroke2 = borderStrokeH;
                            eVar3 = eVar2;
                            mVar3 = mVar;
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.jc
                                public final Object invoke(Object obj, Object obj2) {
                                    return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    i19 = i8 & 512;
                    if (i19 != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function2)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i7 | i21;
                    } else {
                        i20 = i7;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 |= 48;
                    } else if ((i7 & 48) == 0) {
                        if (mVarA.P(function3)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i11 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                bcVarI = gc.f13467a.i(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if ((i8 & 64) != 0) {
                                borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                                i9 &= -29360129;
                            }
                            if (i15 != 0) {
                                s2VarL = gc.f13467a.l();
                            } else {
                                s2VarL = s2Var;
                            }
                            if (i17 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            if (i19 != 0) {
                                eVar2 = eVar4;
                                function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                            } else {
                                eVar2 = eVar4;
                                function2E = function2;
                            }
                            borderStroke3 = borderStrokeH;
                        } else {
                            if (i11 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                bcVarI = gc.f13467a.i(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if ((i8 & 64) != 0) {
                                borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                                i9 &= -29360129;
                            }
                            if (i15 != 0) {
                                s2VarL = gc.f13467a.l();
                            } else {
                                s2VarL = s2Var;
                            }
                            if (i17 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            if (i19 != 0) {
                                eVar2 = eVar4;
                                function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                            } else {
                                eVar2 = eVar4;
                                function2E = function2;
                            }
                            borderStroke3 = borderStrokeH;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                        }
                        if (mVar4 == null) {
                            mVarA.s(-1579561419);
                            objN2 = mVarA.N();
                            if (objN2 == m.INSTANCE.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            mVar5 = (f0.m) objN2;
                            mVarA.q();
                        } else {
                            mVarA.s(-882238238);
                            mVarA.q();
                            mVar5 = mVar4;
                        }
                        long jB2 = bcVarI.b(z7, z5);
                        long jC2 = bcVarI.c(z7, z5);
                        e eVar6 = eVar2;
                        e eVarQ2 = q(f3.d(jdVar, eVar6, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                        r0 r0Var2 = r0.f14685a;
                        e eVarA2 = i3.a(eVarQ2, r0Var2.n(), r0Var2.m());
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = new Function1() { // from class: i1.ic
                                public final Object invoke(Object obj) {
                                    return nc.h((g0) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        s2 s2Var4 = s2VarL;
                        bc bcVar3 = bcVarI;
                        Function2<? super m, ? super Integer, Unit> function6 = function2E;
                        gf.d(z5, function0, u.f(eVarA2, false, (Function1) objN, 1, null), z7, x1Var2, jB2, jC2, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                        if (w.P()) {
                            w.X();
                        }
                        z7 = z7;
                        borderStroke2 = borderStroke3;
                        mVar3 = mVar4;
                        bcVarI = bcVar3;
                        function4 = function6;
                        s2Var2 = s2Var4;
                        eVar3 = eVar6;
                    } else {
                        mVarA.n();
                        s2Var2 = s2Var;
                        function4 = function2;
                        borderStroke2 = borderStrokeH;
                        eVar3 = eVar2;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.jc
                            public final Object invoke(Object obj, Object obj2) {
                                return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 24576;
                eVar2 = eVar;
                i13 = i8 & 16;
                if (i13 != 0) {
                    i9 |= 196608;
                    z7 = z6;
                } else {
                    z7 = z6;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.t(z7)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i9 |= i14;
                    }
                }
                if ((i6 & 1572864) == 0) {
                    bcVarI = bcVar;
                    if ((i8 & 32) == 0) {
                        i25 = 524288;
                    } else {
                        i25 = 524288;
                    }
                    i9 |= i25;
                } else {
                    bcVarI = bcVar;
                }
                if ((i6 & 12582912) == 0) {
                    borderStrokeH = borderStroke;
                    if ((i8 & 64) == 0) {
                        i24 = 4194304;
                    } else {
                        i24 = 4194304;
                    }
                    i9 |= i24;
                } else {
                    borderStrokeH = borderStroke;
                }
                i15 = i8 & 128;
                if (i15 != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(s2Var)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                i17 = i8 & 256;
                if (i17 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.changed(mVar)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    i19 = i8 & 512;
                    if (i19 != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function2)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i7 | i21;
                    } else {
                        i20 = i7;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 |= 48;
                    } else if ((i7 & 48) == 0) {
                        if (mVarA.P(function3)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i11 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                bcVarI = gc.f13467a.i(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if ((i8 & 64) != 0) {
                                borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                                i9 &= -29360129;
                            }
                            if (i15 != 0) {
                                s2VarL = gc.f13467a.l();
                            } else {
                                s2VarL = s2Var;
                            }
                            if (i17 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            if (i19 != 0) {
                                eVar2 = eVar4;
                                function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                            } else {
                                eVar2 = eVar4;
                                function2E = function2;
                            }
                            borderStroke3 = borderStrokeH;
                        } else {
                            if (i11 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                bcVarI = gc.f13467a.i(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if ((i8 & 64) != 0) {
                                borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                                i9 &= -29360129;
                            }
                            if (i15 != 0) {
                                s2VarL = gc.f13467a.l();
                            } else {
                                s2VarL = s2Var;
                            }
                            if (i17 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            if (i19 != 0) {
                                eVar2 = eVar4;
                                function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                            } else {
                                eVar2 = eVar4;
                                function2E = function2;
                            }
                            borderStroke3 = borderStrokeH;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                        }
                        if (mVar4 == null) {
                            mVarA.s(-1579561419);
                            objN2 = mVarA.N();
                            if (objN2 == m.INSTANCE.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            mVar5 = (f0.m) objN2;
                            mVarA.q();
                        } else {
                            mVarA.s(-882238238);
                            mVarA.q();
                            mVar5 = mVar4;
                        }
                        long jB3 = bcVarI.b(z7, z5);
                        long jC3 = bcVarI.c(z7, z5);
                        e eVar7 = eVar2;
                        e eVarQ3 = q(f3.d(jdVar, eVar7, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                        r0 r0Var3 = r0.f14685a;
                        e eVarA3 = i3.a(eVarQ3, r0Var3.n(), r0Var3.m());
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = new Function1() { // from class: i1.ic
                                public final Object invoke(Object obj) {
                                    return nc.h((g0) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        s2 s2Var5 = s2VarL;
                        bc bcVar4 = bcVarI;
                        Function2<? super m, ? super Integer, Unit> function7 = function2E;
                        gf.d(z5, function0, u.f(eVarA3, false, (Function1) objN, 1, null), z7, x1Var2, jB3, jC3, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                        if (w.P()) {
                            w.X();
                        }
                        z7 = z7;
                        borderStroke2 = borderStroke3;
                        mVar3 = mVar4;
                        bcVarI = bcVar4;
                        function4 = function7;
                        s2Var2 = s2Var5;
                        eVar3 = eVar7;
                    } else {
                        mVarA.n();
                        s2Var2 = s2Var;
                        function4 = function2;
                        borderStroke2 = borderStrokeH;
                        eVar3 = eVar2;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.jc
                            public final Object invoke(Object obj, Object obj2) {
                                return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                i19 = i8 & 512;
                if (i19 != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function2)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 1024) != 0) {
                    i20 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (mVarA.P(function3)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i11 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            bcVarI = gc.f13467a.i(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if ((i8 & 64) != 0) {
                            borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                            i9 &= -29360129;
                        }
                        if (i15 != 0) {
                            s2VarL = gc.f13467a.l();
                        } else {
                            s2VarL = s2Var;
                        }
                        if (i17 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i19 != 0) {
                            eVar2 = eVar4;
                            function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                        } else {
                            eVar2 = eVar4;
                            function2E = function2;
                        }
                        borderStroke3 = borderStrokeH;
                    } else {
                        if (i11 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            bcVarI = gc.f13467a.i(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if ((i8 & 64) != 0) {
                            borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                            i9 &= -29360129;
                        }
                        if (i15 != 0) {
                            s2VarL = gc.f13467a.l();
                        } else {
                            s2VarL = s2Var;
                        }
                        if (i17 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i19 != 0) {
                            eVar2 = eVar4;
                            function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                        } else {
                            eVar2 = eVar4;
                            function2E = function2;
                        }
                        borderStroke3 = borderStrokeH;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                    }
                    if (mVar4 == null) {
                        mVarA.s(-1579561419);
                        objN2 = mVarA.N();
                        if (objN2 == m.INSTANCE.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        mVar5 = (f0.m) objN2;
                        mVarA.q();
                    } else {
                        mVarA.s(-882238238);
                        mVarA.q();
                        mVar5 = mVar4;
                    }
                    long jB4 = bcVarI.b(z7, z5);
                    long jC4 = bcVarI.c(z7, z5);
                    e eVar8 = eVar2;
                    e eVarQ4 = q(f3.d(jdVar, eVar8, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                    r0 r0Var4 = r0.f14685a;
                    e eVarA4 = i3.a(eVarQ4, r0Var4.n(), r0Var4.m());
                    objN = mVarA.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = new Function1() { // from class: i1.ic
                            public final Object invoke(Object obj) {
                                return nc.h((g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    s2 s2Var6 = s2VarL;
                    bc bcVar5 = bcVarI;
                    Function2<? super m, ? super Integer, Unit> function8 = function2E;
                    gf.d(z5, function0, u.f(eVarA4, false, (Function1) objN, 1, null), z7, x1Var2, jB4, jC4, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                    if (w.P()) {
                        w.X();
                    }
                    z7 = z7;
                    borderStroke2 = borderStroke3;
                    mVar3 = mVar4;
                    bcVarI = bcVar5;
                    function4 = function8;
                    s2Var2 = s2Var6;
                    eVar3 = eVar8;
                } else {
                    mVarA.n();
                    s2Var2 = s2Var;
                    function4 = function2;
                    borderStroke2 = borderStrokeH;
                    eVar3 = eVar2;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.jc
                        public final Object invoke(Object obj, Object obj2) {
                            return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            x1Var2 = x1Var;
            i11 = i8 & 8;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    eVar2 = eVar;
                    if (mVarA.changed(eVar2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i9 |= i12;
                }
                i13 = i8 & 16;
                if (i13 != 0) {
                    i9 |= 196608;
                    z7 = z6;
                } else {
                    z7 = z6;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.t(z7)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i9 |= i14;
                    }
                }
                if ((i6 & 1572864) == 0) {
                    bcVarI = bcVar;
                    if ((i8 & 32) == 0) {
                        i25 = 524288;
                    } else {
                        i25 = 524288;
                    }
                    i9 |= i25;
                } else {
                    bcVarI = bcVar;
                }
                if ((i6 & 12582912) == 0) {
                    borderStrokeH = borderStroke;
                    if ((i8 & 64) == 0) {
                        i24 = 4194304;
                    } else {
                        i24 = 4194304;
                    }
                    i9 |= i24;
                } else {
                    borderStrokeH = borderStroke;
                }
                i15 = i8 & 128;
                if (i15 != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(s2Var)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                i17 = i8 & 256;
                if (i17 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.changed(mVar)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    i19 = i8 & 512;
                    if (i19 != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function2)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i7 | i21;
                    } else {
                        i20 = i7;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 |= 48;
                    } else if ((i7 & 48) == 0) {
                        if (mVarA.P(function3)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i11 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                bcVarI = gc.f13467a.i(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if ((i8 & 64) != 0) {
                                borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                                i9 &= -29360129;
                            }
                            if (i15 != 0) {
                                s2VarL = gc.f13467a.l();
                            } else {
                                s2VarL = s2Var;
                            }
                            if (i17 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            if (i19 != 0) {
                                eVar2 = eVar4;
                                function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                            } else {
                                eVar2 = eVar4;
                                function2E = function2;
                            }
                            borderStroke3 = borderStrokeH;
                        } else {
                            if (i11 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                bcVarI = gc.f13467a.i(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if ((i8 & 64) != 0) {
                                borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                                i9 &= -29360129;
                            }
                            if (i15 != 0) {
                                s2VarL = gc.f13467a.l();
                            } else {
                                s2VarL = s2Var;
                            }
                            if (i17 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            if (i19 != 0) {
                                eVar2 = eVar4;
                                function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                            } else {
                                eVar2 = eVar4;
                                function2E = function2;
                            }
                            borderStroke3 = borderStrokeH;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                        }
                        if (mVar4 == null) {
                            mVarA.s(-1579561419);
                            objN2 = mVarA.N();
                            if (objN2 == m.INSTANCE.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            mVar5 = (f0.m) objN2;
                            mVarA.q();
                        } else {
                            mVarA.s(-882238238);
                            mVarA.q();
                            mVar5 = mVar4;
                        }
                        long jB5 = bcVarI.b(z7, z5);
                        long jC5 = bcVarI.c(z7, z5);
                        e eVar9 = eVar2;
                        e eVarQ5 = q(f3.d(jdVar, eVar9, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                        r0 r0Var5 = r0.f14685a;
                        e eVarA5 = i3.a(eVarQ5, r0Var5.n(), r0Var5.m());
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = new Function1() { // from class: i1.ic
                                public final Object invoke(Object obj) {
                                    return nc.h((g0) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        s2 s2Var7 = s2VarL;
                        bc bcVar6 = bcVarI;
                        Function2<? super m, ? super Integer, Unit> function9 = function2E;
                        gf.d(z5, function0, u.f(eVarA5, false, (Function1) objN, 1, null), z7, x1Var2, jB5, jC5, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                        if (w.P()) {
                            w.X();
                        }
                        z7 = z7;
                        borderStroke2 = borderStroke3;
                        mVar3 = mVar4;
                        bcVarI = bcVar6;
                        function4 = function9;
                        s2Var2 = s2Var7;
                        eVar3 = eVar9;
                    } else {
                        mVarA.n();
                        s2Var2 = s2Var;
                        function4 = function2;
                        borderStroke2 = borderStrokeH;
                        eVar3 = eVar2;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.jc
                            public final Object invoke(Object obj, Object obj2) {
                                return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                i19 = i8 & 512;
                if (i19 != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function2)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 1024) != 0) {
                    i20 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (mVarA.P(function3)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i11 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            bcVarI = gc.f13467a.i(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if ((i8 & 64) != 0) {
                            borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                            i9 &= -29360129;
                        }
                        if (i15 != 0) {
                            s2VarL = gc.f13467a.l();
                        } else {
                            s2VarL = s2Var;
                        }
                        if (i17 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i19 != 0) {
                            eVar2 = eVar4;
                            function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                        } else {
                            eVar2 = eVar4;
                            function2E = function2;
                        }
                        borderStroke3 = borderStrokeH;
                    } else {
                        if (i11 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            bcVarI = gc.f13467a.i(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if ((i8 & 64) != 0) {
                            borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                            i9 &= -29360129;
                        }
                        if (i15 != 0) {
                            s2VarL = gc.f13467a.l();
                        } else {
                            s2VarL = s2Var;
                        }
                        if (i17 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i19 != 0) {
                            eVar2 = eVar4;
                            function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                        } else {
                            eVar2 = eVar4;
                            function2E = function2;
                        }
                        borderStroke3 = borderStrokeH;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                    }
                    if (mVar4 == null) {
                        mVarA.s(-1579561419);
                        objN2 = mVarA.N();
                        if (objN2 == m.INSTANCE.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        mVar5 = (f0.m) objN2;
                        mVarA.q();
                    } else {
                        mVarA.s(-882238238);
                        mVarA.q();
                        mVar5 = mVar4;
                    }
                    long jB6 = bcVarI.b(z7, z5);
                    long jC6 = bcVarI.c(z7, z5);
                    e eVar10 = eVar2;
                    e eVarQ6 = q(f3.d(jdVar, eVar10, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                    r0 r0Var6 = r0.f14685a;
                    e eVarA6 = i3.a(eVarQ6, r0Var6.n(), r0Var6.m());
                    objN = mVarA.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = new Function1() { // from class: i1.ic
                            public final Object invoke(Object obj) {
                                return nc.h((g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    s2 s2Var8 = s2VarL;
                    bc bcVar7 = bcVarI;
                    Function2<? super m, ? super Integer, Unit> function10 = function2E;
                    gf.d(z5, function0, u.f(eVarA6, false, (Function1) objN, 1, null), z7, x1Var2, jB6, jC6, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                    if (w.P()) {
                        w.X();
                    }
                    z7 = z7;
                    borderStroke2 = borderStroke3;
                    mVar3 = mVar4;
                    bcVarI = bcVar7;
                    function4 = function10;
                    s2Var2 = s2Var8;
                    eVar3 = eVar10;
                } else {
                    mVarA.n();
                    s2Var2 = s2Var;
                    function4 = function2;
                    borderStroke2 = borderStrokeH;
                    eVar3 = eVar2;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.jc
                        public final Object invoke(Object obj, Object obj2) {
                            return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            eVar2 = eVar;
            i13 = i8 & 16;
            if (i13 != 0) {
                i9 |= 196608;
                z7 = z6;
            } else {
                z7 = z6;
                if ((i6 & 196608) == 0) {
                    if (mVarA.t(z7)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i9 |= i14;
                }
            }
            if ((i6 & 1572864) == 0) {
                bcVarI = bcVar;
                if ((i8 & 32) == 0) {
                    i25 = 524288;
                } else {
                    i25 = 524288;
                }
                i9 |= i25;
            } else {
                bcVarI = bcVar;
            }
            if ((i6 & 12582912) == 0) {
                borderStrokeH = borderStroke;
                if ((i8 & 64) == 0) {
                    i24 = 4194304;
                } else {
                    i24 = 4194304;
                }
                i9 |= i24;
            } else {
                borderStrokeH = borderStroke;
            }
            i15 = i8 & 128;
            if (i15 != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.changed(s2Var)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i9 |= i16;
            }
            i17 = i8 & 256;
            if (i17 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.changed(mVar)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i9 |= i18;
                }
                i19 = i8 & 512;
                if (i19 != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function2)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 1024) != 0) {
                    i20 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (mVarA.P(function3)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i11 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            bcVarI = gc.f13467a.i(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if ((i8 & 64) != 0) {
                            borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                            i9 &= -29360129;
                        }
                        if (i15 != 0) {
                            s2VarL = gc.f13467a.l();
                        } else {
                            s2VarL = s2Var;
                        }
                        if (i17 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i19 != 0) {
                            eVar2 = eVar4;
                            function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                        } else {
                            eVar2 = eVar4;
                            function2E = function2;
                        }
                        borderStroke3 = borderStrokeH;
                    } else {
                        if (i11 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            bcVarI = gc.f13467a.i(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if ((i8 & 64) != 0) {
                            borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                            i9 &= -29360129;
                        }
                        if (i15 != 0) {
                            s2VarL = gc.f13467a.l();
                        } else {
                            s2VarL = s2Var;
                        }
                        if (i17 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i19 != 0) {
                            eVar2 = eVar4;
                            function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                        } else {
                            eVar2 = eVar4;
                            function2E = function2;
                        }
                        borderStroke3 = borderStrokeH;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                    }
                    if (mVar4 == null) {
                        mVarA.s(-1579561419);
                        objN2 = mVarA.N();
                        if (objN2 == m.INSTANCE.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        mVar5 = (f0.m) objN2;
                        mVarA.q();
                    } else {
                        mVarA.s(-882238238);
                        mVarA.q();
                        mVar5 = mVar4;
                    }
                    long jB7 = bcVarI.b(z7, z5);
                    long jC7 = bcVarI.c(z7, z5);
                    e eVar11 = eVar2;
                    e eVarQ7 = q(f3.d(jdVar, eVar11, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                    r0 r0Var7 = r0.f14685a;
                    e eVarA7 = i3.a(eVarQ7, r0Var7.n(), r0Var7.m());
                    objN = mVarA.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = new Function1() { // from class: i1.ic
                            public final Object invoke(Object obj) {
                                return nc.h((g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    s2 s2Var9 = s2VarL;
                    bc bcVar8 = bcVarI;
                    Function2<? super m, ? super Integer, Unit> function11 = function2E;
                    gf.d(z5, function0, u.f(eVarA7, false, (Function1) objN, 1, null), z7, x1Var2, jB7, jC7, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                    if (w.P()) {
                        w.X();
                    }
                    z7 = z7;
                    borderStroke2 = borderStroke3;
                    mVar3 = mVar4;
                    bcVarI = bcVar8;
                    function4 = function11;
                    s2Var2 = s2Var9;
                    eVar3 = eVar11;
                } else {
                    mVarA.n();
                    s2Var2 = s2Var;
                    function4 = function2;
                    borderStroke2 = borderStrokeH;
                    eVar3 = eVar2;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.jc
                        public final Object invoke(Object obj, Object obj2) {
                            return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            i19 = i8 & 512;
            if (i19 != 0) {
                i20 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function2)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i7 | i21;
            } else {
                i20 = i7;
            }
            if ((i8 & 1024) != 0) {
                i20 |= 48;
            } else if ((i7 & 48) == 0) {
                if (mVarA.P(function3)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i20 |= i22;
            }
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (mVarA.e(z8, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        bcVarI = gc.f13467a.i(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if ((i8 & 64) != 0) {
                        borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                        i9 &= -29360129;
                    }
                    if (i15 != 0) {
                        s2VarL = gc.f13467a.l();
                    } else {
                        s2VarL = s2Var;
                    }
                    if (i17 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (i19 != 0) {
                        eVar2 = eVar4;
                        function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                    } else {
                        eVar2 = eVar4;
                        function2E = function2;
                    }
                    borderStroke3 = borderStrokeH;
                } else {
                    if (i11 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        bcVarI = gc.f13467a.i(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if ((i8 & 64) != 0) {
                        borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                        i9 &= -29360129;
                    }
                    if (i15 != 0) {
                        s2VarL = gc.f13467a.l();
                    } else {
                        s2VarL = s2Var;
                    }
                    if (i17 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (i19 != 0) {
                        eVar2 = eVar4;
                        function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                    } else {
                        eVar2 = eVar4;
                        function2E = function2;
                    }
                    borderStroke3 = borderStrokeH;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                }
                if (mVar4 == null) {
                    mVarA.s(-1579561419);
                    objN2 = mVarA.N();
                    if (objN2 == m.INSTANCE.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    mVar5 = (f0.m) objN2;
                    mVarA.q();
                } else {
                    mVarA.s(-882238238);
                    mVarA.q();
                    mVar5 = mVar4;
                }
                long jB8 = bcVarI.b(z7, z5);
                long jC8 = bcVarI.c(z7, z5);
                e eVar12 = eVar2;
                e eVarQ8 = q(f3.d(jdVar, eVar12, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                r0 r0Var8 = r0.f14685a;
                e eVarA8 = i3.a(eVarQ8, r0Var8.n(), r0Var8.m());
                objN = mVarA.N();
                if (objN == m.INSTANCE.a()) {
                    objN = new Function1() { // from class: i1.ic
                        public final Object invoke(Object obj) {
                            return nc.h((g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                s2 s2Var10 = s2VarL;
                bc bcVar9 = bcVarI;
                Function2<? super m, ? super Integer, Unit> function12 = function2E;
                gf.d(z5, function0, u.f(eVarA8, false, (Function1) objN, 1, null), z7, x1Var2, jB8, jC8, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                if (w.P()) {
                    w.X();
                }
                z7 = z7;
                borderStroke2 = borderStroke3;
                mVar3 = mVar4;
                bcVarI = bcVar9;
                function4 = function12;
                s2Var2 = s2Var10;
                eVar3 = eVar12;
            } else {
                mVarA.n();
                s2Var2 = s2Var;
                function4 = function2;
                borderStroke2 = borderStrokeH;
                eVar3 = eVar2;
                mVar3 = mVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.jc
                    public final Object invoke(Object obj, Object obj2) {
                        return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 384;
        if ((i8 & 4) != 0) {
            if ((i6 & 3072) == 0) {
                x1Var2 = x1Var;
                if (mVarA.changed(x1Var2)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i9 |= i10;
            }
            i11 = i8 & 8;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    eVar2 = eVar;
                    if (mVarA.changed(eVar2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i9 |= i12;
                }
                i13 = i8 & 16;
                if (i13 != 0) {
                    i9 |= 196608;
                    z7 = z6;
                } else {
                    z7 = z6;
                    if ((i6 & 196608) == 0) {
                        if (mVarA.t(z7)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i9 |= i14;
                    }
                }
                if ((i6 & 1572864) == 0) {
                    bcVarI = bcVar;
                    if ((i8 & 32) == 0) {
                        i25 = 524288;
                    } else {
                        i25 = 524288;
                    }
                    i9 |= i25;
                } else {
                    bcVarI = bcVar;
                }
                if ((i6 & 12582912) == 0) {
                    borderStrokeH = borderStroke;
                    if ((i8 & 64) == 0) {
                        i24 = 4194304;
                    } else {
                        i24 = 4194304;
                    }
                    i9 |= i24;
                } else {
                    borderStrokeH = borderStroke;
                }
                i15 = i8 & 128;
                if (i15 != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(s2Var)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i9 |= i16;
                }
                i17 = i8 & 256;
                if (i17 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.changed(mVar)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i9 |= i18;
                    }
                    i19 = i8 & 512;
                    if (i19 != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function2)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i7 | i21;
                    } else {
                        i20 = i7;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 |= 48;
                    } else if ((i7 & 48) == 0) {
                        if (mVarA.P(function3)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i11 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                bcVarI = gc.f13467a.i(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if ((i8 & 64) != 0) {
                                borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                                i9 &= -29360129;
                            }
                            if (i15 != 0) {
                                s2VarL = gc.f13467a.l();
                            } else {
                                s2VarL = s2Var;
                            }
                            if (i17 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            if (i19 != 0) {
                                eVar2 = eVar4;
                                function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                            } else {
                                eVar2 = eVar4;
                                function2E = function2;
                            }
                            borderStroke3 = borderStrokeH;
                        } else {
                            if (i11 != 0) {
                                eVar4 = e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                bcVarI = gc.f13467a.i(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if ((i8 & 64) != 0) {
                                borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                                i9 &= -29360129;
                            }
                            if (i15 != 0) {
                                s2VarL = gc.f13467a.l();
                            } else {
                                s2VarL = s2Var;
                            }
                            if (i17 != 0) {
                                mVar4 = null;
                            } else {
                                mVar4 = mVar;
                            }
                            if (i19 != 0) {
                                eVar2 = eVar4;
                                function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                            } else {
                                eVar2 = eVar4;
                                function2E = function2;
                            }
                            borderStroke3 = borderStrokeH;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                        }
                        if (mVar4 == null) {
                            mVarA.s(-1579561419);
                            objN2 = mVarA.N();
                            if (objN2 == m.INSTANCE.a()) {
                                objN2 = l.a();
                                mVarA.G(objN2);
                            }
                            mVar5 = (f0.m) objN2;
                            mVarA.q();
                        } else {
                            mVarA.s(-882238238);
                            mVarA.q();
                            mVar5 = mVar4;
                        }
                        long jB9 = bcVarI.b(z7, z5);
                        long jC9 = bcVarI.c(z7, z5);
                        e eVar13 = eVar2;
                        e eVarQ9 = q(f3.d(jdVar, eVar13, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                        r0 r0Var9 = r0.f14685a;
                        e eVarA9 = i3.a(eVarQ9, r0Var9.n(), r0Var9.m());
                        objN = mVarA.N();
                        if (objN == m.INSTANCE.a()) {
                            objN = new Function1() { // from class: i1.ic
                                public final Object invoke(Object obj) {
                                    return nc.h((g0) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        s2 s2Var11 = s2VarL;
                        bc bcVar10 = bcVarI;
                        Function2<? super m, ? super Integer, Unit> function13 = function2E;
                        gf.d(z5, function0, u.f(eVarA9, false, (Function1) objN, 1, null), z7, x1Var2, jB9, jC9, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                        if (w.P()) {
                            w.X();
                        }
                        z7 = z7;
                        borderStroke2 = borderStroke3;
                        mVar3 = mVar4;
                        bcVarI = bcVar10;
                        function4 = function13;
                        s2Var2 = s2Var11;
                        eVar3 = eVar13;
                    } else {
                        mVarA.n();
                        s2Var2 = s2Var;
                        function4 = function2;
                        borderStroke2 = borderStrokeH;
                        eVar3 = eVar2;
                        mVar3 = mVar;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.jc
                            public final Object invoke(Object obj, Object obj2) {
                                return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                i19 = i8 & 512;
                if (i19 != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function2)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 1024) != 0) {
                    i20 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (mVarA.P(function3)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i11 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            bcVarI = gc.f13467a.i(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if ((i8 & 64) != 0) {
                            borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                            i9 &= -29360129;
                        }
                        if (i15 != 0) {
                            s2VarL = gc.f13467a.l();
                        } else {
                            s2VarL = s2Var;
                        }
                        if (i17 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i19 != 0) {
                            eVar2 = eVar4;
                            function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                        } else {
                            eVar2 = eVar4;
                            function2E = function2;
                        }
                        borderStroke3 = borderStrokeH;
                    } else {
                        if (i11 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            bcVarI = gc.f13467a.i(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if ((i8 & 64) != 0) {
                            borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                            i9 &= -29360129;
                        }
                        if (i15 != 0) {
                            s2VarL = gc.f13467a.l();
                        } else {
                            s2VarL = s2Var;
                        }
                        if (i17 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i19 != 0) {
                            eVar2 = eVar4;
                            function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                        } else {
                            eVar2 = eVar4;
                            function2E = function2;
                        }
                        borderStroke3 = borderStrokeH;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                    }
                    if (mVar4 == null) {
                        mVarA.s(-1579561419);
                        objN2 = mVarA.N();
                        if (objN2 == m.INSTANCE.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        mVar5 = (f0.m) objN2;
                        mVarA.q();
                    } else {
                        mVarA.s(-882238238);
                        mVarA.q();
                        mVar5 = mVar4;
                    }
                    long jB10 = bcVarI.b(z7, z5);
                    long jC10 = bcVarI.c(z7, z5);
                    e eVar14 = eVar2;
                    e eVarQ10 = q(f3.d(jdVar, eVar14, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                    r0 r0Var10 = r0.f14685a;
                    e eVarA10 = i3.a(eVarQ10, r0Var10.n(), r0Var10.m());
                    objN = mVarA.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = new Function1() { // from class: i1.ic
                            public final Object invoke(Object obj) {
                                return nc.h((g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    s2 s2Var12 = s2VarL;
                    bc bcVar11 = bcVarI;
                    Function2<? super m, ? super Integer, Unit> function14 = function2E;
                    gf.d(z5, function0, u.f(eVarA10, false, (Function1) objN, 1, null), z7, x1Var2, jB10, jC10, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                    if (w.P()) {
                        w.X();
                    }
                    z7 = z7;
                    borderStroke2 = borderStroke3;
                    mVar3 = mVar4;
                    bcVarI = bcVar11;
                    function4 = function14;
                    s2Var2 = s2Var12;
                    eVar3 = eVar14;
                } else {
                    mVarA.n();
                    s2Var2 = s2Var;
                    function4 = function2;
                    borderStroke2 = borderStrokeH;
                    eVar3 = eVar2;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.jc
                        public final Object invoke(Object obj, Object obj2) {
                            return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            eVar2 = eVar;
            i13 = i8 & 16;
            if (i13 != 0) {
                i9 |= 196608;
                z7 = z6;
            } else {
                z7 = z6;
                if ((i6 & 196608) == 0) {
                    if (mVarA.t(z7)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i9 |= i14;
                }
            }
            if ((i6 & 1572864) == 0) {
                bcVarI = bcVar;
                if ((i8 & 32) == 0) {
                    i25 = 524288;
                } else {
                    i25 = 524288;
                }
                i9 |= i25;
            } else {
                bcVarI = bcVar;
            }
            if ((i6 & 12582912) == 0) {
                borderStrokeH = borderStroke;
                if ((i8 & 64) == 0) {
                    i24 = 4194304;
                } else {
                    i24 = 4194304;
                }
                i9 |= i24;
            } else {
                borderStrokeH = borderStroke;
            }
            i15 = i8 & 128;
            if (i15 != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.changed(s2Var)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i9 |= i16;
            }
            i17 = i8 & 256;
            if (i17 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.changed(mVar)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i9 |= i18;
                }
                i19 = i8 & 512;
                if (i19 != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function2)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 1024) != 0) {
                    i20 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (mVarA.P(function3)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i11 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            bcVarI = gc.f13467a.i(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if ((i8 & 64) != 0) {
                            borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                            i9 &= -29360129;
                        }
                        if (i15 != 0) {
                            s2VarL = gc.f13467a.l();
                        } else {
                            s2VarL = s2Var;
                        }
                        if (i17 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i19 != 0) {
                            eVar2 = eVar4;
                            function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                        } else {
                            eVar2 = eVar4;
                            function2E = function2;
                        }
                        borderStroke3 = borderStrokeH;
                    } else {
                        if (i11 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            bcVarI = gc.f13467a.i(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if ((i8 & 64) != 0) {
                            borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                            i9 &= -29360129;
                        }
                        if (i15 != 0) {
                            s2VarL = gc.f13467a.l();
                        } else {
                            s2VarL = s2Var;
                        }
                        if (i17 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i19 != 0) {
                            eVar2 = eVar4;
                            function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                        } else {
                            eVar2 = eVar4;
                            function2E = function2;
                        }
                        borderStroke3 = borderStrokeH;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                    }
                    if (mVar4 == null) {
                        mVarA.s(-1579561419);
                        objN2 = mVarA.N();
                        if (objN2 == m.INSTANCE.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        mVar5 = (f0.m) objN2;
                        mVarA.q();
                    } else {
                        mVarA.s(-882238238);
                        mVarA.q();
                        mVar5 = mVar4;
                    }
                    long jB11 = bcVarI.b(z7, z5);
                    long jC11 = bcVarI.c(z7, z5);
                    e eVar15 = eVar2;
                    e eVarQ11 = q(f3.d(jdVar, eVar15, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                    r0 r0Var11 = r0.f14685a;
                    e eVarA11 = i3.a(eVarQ11, r0Var11.n(), r0Var11.m());
                    objN = mVarA.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = new Function1() { // from class: i1.ic
                            public final Object invoke(Object obj) {
                                return nc.h((g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    s2 s2Var13 = s2VarL;
                    bc bcVar12 = bcVarI;
                    Function2<? super m, ? super Integer, Unit> function15 = function2E;
                    gf.d(z5, function0, u.f(eVarA11, false, (Function1) objN, 1, null), z7, x1Var2, jB11, jC11, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                    if (w.P()) {
                        w.X();
                    }
                    z7 = z7;
                    borderStroke2 = borderStroke3;
                    mVar3 = mVar4;
                    bcVarI = bcVar12;
                    function4 = function15;
                    s2Var2 = s2Var13;
                    eVar3 = eVar15;
                } else {
                    mVarA.n();
                    s2Var2 = s2Var;
                    function4 = function2;
                    borderStroke2 = borderStrokeH;
                    eVar3 = eVar2;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.jc
                        public final Object invoke(Object obj, Object obj2) {
                            return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            i19 = i8 & 512;
            if (i19 != 0) {
                i20 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function2)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i7 | i21;
            } else {
                i20 = i7;
            }
            if ((i8 & 1024) != 0) {
                i20 |= 48;
            } else if ((i7 & 48) == 0) {
                if (mVarA.P(function3)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i20 |= i22;
            }
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (mVarA.e(z8, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        bcVarI = gc.f13467a.i(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if ((i8 & 64) != 0) {
                        borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                        i9 &= -29360129;
                    }
                    if (i15 != 0) {
                        s2VarL = gc.f13467a.l();
                    } else {
                        s2VarL = s2Var;
                    }
                    if (i17 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (i19 != 0) {
                        eVar2 = eVar4;
                        function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                    } else {
                        eVar2 = eVar4;
                        function2E = function2;
                    }
                    borderStroke3 = borderStrokeH;
                } else {
                    if (i11 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        bcVarI = gc.f13467a.i(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if ((i8 & 64) != 0) {
                        borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                        i9 &= -29360129;
                    }
                    if (i15 != 0) {
                        s2VarL = gc.f13467a.l();
                    } else {
                        s2VarL = s2Var;
                    }
                    if (i17 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (i19 != 0) {
                        eVar2 = eVar4;
                        function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                    } else {
                        eVar2 = eVar4;
                        function2E = function2;
                    }
                    borderStroke3 = borderStrokeH;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                }
                if (mVar4 == null) {
                    mVarA.s(-1579561419);
                    objN2 = mVarA.N();
                    if (objN2 == m.INSTANCE.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    mVar5 = (f0.m) objN2;
                    mVarA.q();
                } else {
                    mVarA.s(-882238238);
                    mVarA.q();
                    mVar5 = mVar4;
                }
                long jB12 = bcVarI.b(z7, z5);
                long jC12 = bcVarI.c(z7, z5);
                e eVar16 = eVar2;
                e eVarQ12 = q(f3.d(jdVar, eVar16, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                r0 r0Var12 = r0.f14685a;
                e eVarA12 = i3.a(eVarQ12, r0Var12.n(), r0Var12.m());
                objN = mVarA.N();
                if (objN == m.INSTANCE.a()) {
                    objN = new Function1() { // from class: i1.ic
                        public final Object invoke(Object obj) {
                            return nc.h((g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                s2 s2Var14 = s2VarL;
                bc bcVar13 = bcVarI;
                Function2<? super m, ? super Integer, Unit> function16 = function2E;
                gf.d(z5, function0, u.f(eVarA12, false, (Function1) objN, 1, null), z7, x1Var2, jB12, jC12, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                if (w.P()) {
                    w.X();
                }
                z7 = z7;
                borderStroke2 = borderStroke3;
                mVar3 = mVar4;
                bcVarI = bcVar13;
                function4 = function16;
                s2Var2 = s2Var14;
                eVar3 = eVar16;
            } else {
                mVarA.n();
                s2Var2 = s2Var;
                function4 = function2;
                borderStroke2 = borderStrokeH;
                eVar3 = eVar2;
                mVar3 = mVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.jc
                    public final Object invoke(Object obj, Object obj2) {
                        return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        x1Var2 = x1Var;
        i11 = i8 & 8;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                eVar2 = eVar;
                if (mVarA.changed(eVar2)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i9 |= i12;
            }
            i13 = i8 & 16;
            if (i13 != 0) {
                i9 |= 196608;
                z7 = z6;
            } else {
                z7 = z6;
                if ((i6 & 196608) == 0) {
                    if (mVarA.t(z7)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i9 |= i14;
                }
            }
            if ((i6 & 1572864) == 0) {
                bcVarI = bcVar;
                if ((i8 & 32) == 0) {
                    i25 = 524288;
                } else {
                    i25 = 524288;
                }
                i9 |= i25;
            } else {
                bcVarI = bcVar;
            }
            if ((i6 & 12582912) == 0) {
                borderStrokeH = borderStroke;
                if ((i8 & 64) == 0) {
                    i24 = 4194304;
                } else {
                    i24 = 4194304;
                }
                i9 |= i24;
            } else {
                borderStrokeH = borderStroke;
            }
            i15 = i8 & 128;
            if (i15 != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.changed(s2Var)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i9 |= i16;
            }
            i17 = i8 & 256;
            if (i17 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.changed(mVar)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i9 |= i18;
                }
                i19 = i8 & 512;
                if (i19 != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function2)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 1024) != 0) {
                    i20 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (mVarA.P(function3)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i11 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            bcVarI = gc.f13467a.i(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if ((i8 & 64) != 0) {
                            borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                            i9 &= -29360129;
                        }
                        if (i15 != 0) {
                            s2VarL = gc.f13467a.l();
                        } else {
                            s2VarL = s2Var;
                        }
                        if (i17 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i19 != 0) {
                            eVar2 = eVar4;
                            function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                        } else {
                            eVar2 = eVar4;
                            function2E = function2;
                        }
                        borderStroke3 = borderStrokeH;
                    } else {
                        if (i11 != 0) {
                            eVar4 = e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            bcVarI = gc.f13467a.i(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if ((i8 & 64) != 0) {
                            borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                            i9 &= -29360129;
                        }
                        if (i15 != 0) {
                            s2VarL = gc.f13467a.l();
                        } else {
                            s2VarL = s2Var;
                        }
                        if (i17 != 0) {
                            mVar4 = null;
                        } else {
                            mVar4 = mVar;
                        }
                        if (i19 != 0) {
                            eVar2 = eVar4;
                            function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                        } else {
                            eVar2 = eVar4;
                            function2E = function2;
                        }
                        borderStroke3 = borderStrokeH;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                    }
                    if (mVar4 == null) {
                        mVarA.s(-1579561419);
                        objN2 = mVarA.N();
                        if (objN2 == m.INSTANCE.a()) {
                            objN2 = l.a();
                            mVarA.G(objN2);
                        }
                        mVar5 = (f0.m) objN2;
                        mVarA.q();
                    } else {
                        mVarA.s(-882238238);
                        mVarA.q();
                        mVar5 = mVar4;
                    }
                    long jB13 = bcVarI.b(z7, z5);
                    long jC13 = bcVarI.c(z7, z5);
                    e eVar17 = eVar2;
                    e eVarQ13 = q(f3.d(jdVar, eVar17, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                    r0 r0Var13 = r0.f14685a;
                    e eVarA13 = i3.a(eVarQ13, r0Var13.n(), r0Var13.m());
                    objN = mVarA.N();
                    if (objN == m.INSTANCE.a()) {
                        objN = new Function1() { // from class: i1.ic
                            public final Object invoke(Object obj) {
                                return nc.h((g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    s2 s2Var15 = s2VarL;
                    bc bcVar14 = bcVarI;
                    Function2<? super m, ? super Integer, Unit> function17 = function2E;
                    gf.d(z5, function0, u.f(eVarA13, false, (Function1) objN, 1, null), z7, x1Var2, jB13, jC13, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                    if (w.P()) {
                        w.X();
                    }
                    z7 = z7;
                    borderStroke2 = borderStroke3;
                    mVar3 = mVar4;
                    bcVarI = bcVar14;
                    function4 = function17;
                    s2Var2 = s2Var15;
                    eVar3 = eVar17;
                } else {
                    mVarA.n();
                    s2Var2 = s2Var;
                    function4 = function2;
                    borderStroke2 = borderStrokeH;
                    eVar3 = eVar2;
                    mVar3 = mVar;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.jc
                        public final Object invoke(Object obj, Object obj2) {
                            return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            i19 = i8 & 512;
            if (i19 != 0) {
                i20 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function2)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i7 | i21;
            } else {
                i20 = i7;
            }
            if ((i8 & 1024) != 0) {
                i20 |= 48;
            } else if ((i7 & 48) == 0) {
                if (mVarA.P(function3)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i20 |= i22;
            }
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (mVarA.e(z8, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        bcVarI = gc.f13467a.i(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if ((i8 & 64) != 0) {
                        borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                        i9 &= -29360129;
                    }
                    if (i15 != 0) {
                        s2VarL = gc.f13467a.l();
                    } else {
                        s2VarL = s2Var;
                    }
                    if (i17 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (i19 != 0) {
                        eVar2 = eVar4;
                        function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                    } else {
                        eVar2 = eVar4;
                        function2E = function2;
                    }
                    borderStroke3 = borderStrokeH;
                } else {
                    if (i11 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        bcVarI = gc.f13467a.i(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if ((i8 & 64) != 0) {
                        borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                        i9 &= -29360129;
                    }
                    if (i15 != 0) {
                        s2VarL = gc.f13467a.l();
                    } else {
                        s2VarL = s2Var;
                    }
                    if (i17 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (i19 != 0) {
                        eVar2 = eVar4;
                        function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                    } else {
                        eVar2 = eVar4;
                        function2E = function2;
                    }
                    borderStroke3 = borderStrokeH;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                }
                if (mVar4 == null) {
                    mVarA.s(-1579561419);
                    objN2 = mVarA.N();
                    if (objN2 == m.INSTANCE.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    mVar5 = (f0.m) objN2;
                    mVarA.q();
                } else {
                    mVarA.s(-882238238);
                    mVarA.q();
                    mVar5 = mVar4;
                }
                long jB14 = bcVarI.b(z7, z5);
                long jC14 = bcVarI.c(z7, z5);
                e eVar18 = eVar2;
                e eVarQ14 = q(f3.d(jdVar, eVar18, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                r0 r0Var14 = r0.f14685a;
                e eVarA14 = i3.a(eVarQ14, r0Var14.n(), r0Var14.m());
                objN = mVarA.N();
                if (objN == m.INSTANCE.a()) {
                    objN = new Function1() { // from class: i1.ic
                        public final Object invoke(Object obj) {
                            return nc.h((g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                s2 s2Var16 = s2VarL;
                bc bcVar15 = bcVarI;
                Function2<? super m, ? super Integer, Unit> function18 = function2E;
                gf.d(z5, function0, u.f(eVarA14, false, (Function1) objN, 1, null), z7, x1Var2, jB14, jC14, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                if (w.P()) {
                    w.X();
                }
                z7 = z7;
                borderStroke2 = borderStroke3;
                mVar3 = mVar4;
                bcVarI = bcVar15;
                function4 = function18;
                s2Var2 = s2Var16;
                eVar3 = eVar18;
            } else {
                mVarA.n();
                s2Var2 = s2Var;
                function4 = function2;
                borderStroke2 = borderStrokeH;
                eVar3 = eVar2;
                mVar3 = mVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.jc
                    public final Object invoke(Object obj, Object obj2) {
                        return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        eVar2 = eVar;
        i13 = i8 & 16;
        if (i13 != 0) {
            i9 |= 196608;
            z7 = z6;
        } else {
            z7 = z6;
            if ((i6 & 196608) == 0) {
                if (mVarA.t(z7)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i9 |= i14;
            }
        }
        if ((i6 & 1572864) == 0) {
            bcVarI = bcVar;
            if ((i8 & 32) == 0) {
                i25 = 524288;
            } else {
                i25 = 524288;
            }
            i9 |= i25;
        } else {
            bcVarI = bcVar;
        }
        if ((i6 & 12582912) == 0) {
            borderStrokeH = borderStroke;
            if ((i8 & 64) == 0) {
                i24 = 4194304;
            } else {
                i24 = 4194304;
            }
            i9 |= i24;
        } else {
            borderStrokeH = borderStroke;
        }
        i15 = i8 & 128;
        if (i15 != 0) {
            i9 |= 100663296;
        } else if ((i6 & 100663296) == 0) {
            if (mVarA.changed(s2Var)) {
                i16 = 67108864;
            } else {
                i16 = 33554432;
            }
            i9 |= i16;
        }
        i17 = i8 & 256;
        if (i17 != 0) {
            if ((i6 & 805306368) == 0) {
                if (mVarA.changed(mVar)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i9 |= i18;
            }
            i19 = i8 & 512;
            if (i19 != 0) {
                i20 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function2)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i7 | i21;
            } else {
                i20 = i7;
            }
            if ((i8 & 1024) != 0) {
                i20 |= 48;
            } else if ((i7 & 48) == 0) {
                if (mVarA.P(function3)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i20 |= i22;
            }
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (mVarA.e(z8, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        bcVarI = gc.f13467a.i(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if ((i8 & 64) != 0) {
                        borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                        i9 &= -29360129;
                    }
                    if (i15 != 0) {
                        s2VarL = gc.f13467a.l();
                    } else {
                        s2VarL = s2Var;
                    }
                    if (i17 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (i19 != 0) {
                        eVar2 = eVar4;
                        function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                    } else {
                        eVar2 = eVar4;
                        function2E = function2;
                    }
                    borderStroke3 = borderStrokeH;
                } else {
                    if (i11 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        bcVarI = gc.f13467a.i(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if ((i8 & 64) != 0) {
                        borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                        i9 &= -29360129;
                    }
                    if (i15 != 0) {
                        s2VarL = gc.f13467a.l();
                    } else {
                        s2VarL = s2Var;
                    }
                    if (i17 != 0) {
                        mVar4 = null;
                    } else {
                        mVar4 = mVar;
                    }
                    if (i19 != 0) {
                        eVar2 = eVar4;
                        function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                    } else {
                        eVar2 = eVar4;
                        function2E = function2;
                    }
                    borderStroke3 = borderStrokeH;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
                }
                if (mVar4 == null) {
                    mVarA.s(-1579561419);
                    objN2 = mVarA.N();
                    if (objN2 == m.INSTANCE.a()) {
                        objN2 = l.a();
                        mVarA.G(objN2);
                    }
                    mVar5 = (f0.m) objN2;
                    mVarA.q();
                } else {
                    mVarA.s(-882238238);
                    mVarA.q();
                    mVar5 = mVar4;
                }
                long jB15 = bcVarI.b(z7, z5);
                long jC15 = bcVarI.c(z7, z5);
                e eVar19 = eVar2;
                e eVarQ15 = q(f3.d(jdVar, eVar19, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
                r0 r0Var15 = r0.f14685a;
                e eVarA15 = i3.a(eVarQ15, r0Var15.n(), r0Var15.m());
                objN = mVarA.N();
                if (objN == m.INSTANCE.a()) {
                    objN = new Function1() { // from class: i1.ic
                        public final Object invoke(Object obj) {
                            return nc.h((g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                s2 s2Var17 = s2VarL;
                bc bcVar16 = bcVarI;
                Function2<? super m, ? super Integer, Unit> function19 = function2E;
                gf.d(z5, function0, u.f(eVarA15, false, (Function1) objN, 1, null), z7, x1Var2, jB15, jC15, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
                if (w.P()) {
                    w.X();
                }
                z7 = z7;
                borderStroke2 = borderStroke3;
                mVar3 = mVar4;
                bcVarI = bcVar16;
                function4 = function19;
                s2Var2 = s2Var17;
                eVar3 = eVar19;
            } else {
                mVarA.n();
                s2Var2 = s2Var;
                function4 = function2;
                borderStroke2 = borderStrokeH;
                eVar3 = eVar2;
                mVar3 = mVar;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.jc
                    public final Object invoke(Object obj, Object obj2) {
                        return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        i19 = i8 & 512;
        if (i19 != 0) {
            i20 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            if (mVarA.P(function2)) {
                i21 = 4;
            } else {
                i21 = 2;
            }
            i20 = i7 | i21;
        } else {
            i20 = i7;
        }
        if ((i8 & 1024) != 0) {
            i20 |= 48;
        } else if ((i7 & 48) == 0) {
            if (mVarA.P(function3)) {
                i22 = 32;
            } else {
                i22 = 16;
            }
            i20 |= i22;
        }
        i23 = i20;
        if ((i9 & 306783379) == 306783378) {
            z8 = true;
        } else {
            z8 = true;
        }
        if (mVarA.e(z8, i9 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i11 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i13 != 0) {
                    z7 = true;
                }
                if ((i8 & 32) != 0) {
                    bcVarI = gc.f13467a.i(mVarA, 6);
                    i9 &= -3670017;
                }
                if ((i8 & 64) != 0) {
                    borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                    i9 &= -29360129;
                }
                if (i15 != 0) {
                    s2VarL = gc.f13467a.l();
                } else {
                    s2VarL = s2Var;
                }
                if (i17 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar;
                }
                if (i19 != 0) {
                    eVar2 = eVar4;
                    function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                } else {
                    eVar2 = eVar4;
                    function2E = function2;
                }
                borderStroke3 = borderStrokeH;
            } else {
                if (i11 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i13 != 0) {
                    z7 = true;
                }
                if ((i8 & 32) != 0) {
                    bcVarI = gc.f13467a.i(mVarA, 6);
                    i9 &= -3670017;
                }
                if ((i8 & 64) != 0) {
                    borderStrokeH = gc.h(gc.f13467a, bcVarI.a(z7, z5), 0.0f, 2, null);
                    i9 &= -29360129;
                }
                if (i15 != 0) {
                    s2VarL = gc.f13467a.l();
                } else {
                    s2VarL = s2Var;
                }
                if (i17 != 0) {
                    mVar4 = null;
                } else {
                    mVar4 = mVar;
                }
                if (i19 != 0) {
                    eVar2 = eVar4;
                    function2E = v.e(-643804033, true, new a(z5), mVarA, 54);
                } else {
                    eVar2 = eVar4;
                    function2E = function2;
                }
                borderStroke3 = borderStrokeH;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(1532041126, i9, i23, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:222)");
            }
            if (mVar4 == null) {
                mVarA.s(-1579561419);
                objN2 = mVarA.N();
                if (objN2 == m.INSTANCE.a()) {
                    objN2 = l.a();
                    mVarA.G(objN2);
                }
                mVar5 = (f0.m) objN2;
                mVarA.q();
            } else {
                mVarA.s(-882238238);
                mVarA.q();
                mVar5 = mVar4;
            }
            long jB16 = bcVarI.b(z7, z5);
            long jC16 = bcVarI.c(z7, z5);
            e eVar110 = eVar2;
            e eVarQ16 = q(f3.d(jdVar, eVar110, 1.0f, false, 2, null), z5, p(mVar5, mVarA, 0));
            r0 r0Var16 = r0.f14685a;
            e eVarA16 = i3.a(eVarQ16, r0Var16.n(), r0Var16.m());
            objN = mVarA.N();
            if (objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.ic
                    public final Object invoke(Object obj) {
                        return nc.h((g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            s2 s2Var18 = s2VarL;
            bc bcVar17 = bcVarI;
            Function2<? super m, ? super Integer, Unit> function110 = function2E;
            gf.d(z5, function0, u.f(eVarA16, false, (Function1) objN, 1, null), z7, x1Var2, jB16, jC16, 0.0f, 0.0f, borderStroke3, mVar5, v.e(-1208080836, true, new b(function2E, function3, s2VarL), mVarA, 54), mVarA, ((i9 >> 3) & 126) | ((i9 >> 6) & 7168) | ((i9 << 3) & 57344) | ((i9 << 6) & 1879048192), 48, 384);
            if (w.P()) {
                w.X();
            }
            z7 = z7;
            borderStroke2 = borderStroke3;
            mVar3 = mVar4;
            bcVarI = bcVar17;
            function4 = function110;
            s2Var2 = s2Var18;
            eVar3 = eVar110;
        } else {
            mVarA.n();
            s2Var2 = s2Var;
            function4 = function2;
            borderStroke2 = borderStrokeH;
            eVar3 = eVar2;
            mVar3 = mVar;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.jc
                public final Object invoke(Object obj, Object obj2) {
                    return nc.i(jdVar, z5, function0, x1Var, eVar3, z7, bcVarI, borderStroke2, s2Var2, mVar3, function4, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(g0 g0Var) {
        p002g3.d0.q0(g0Var, p002g3.j.INSTANCE.f());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit i(jd jdVar, boolean z5, kotlin.jvm.functions.Function0 function0, x1 x1Var, e eVar, boolean z6, bc bcVar, BorderStroke borderStroke, s2 s2Var, f0.m mVar, Function2 function2, Function2 function3, int i6, int i7, int i8, m mVar2, int i9) throws NoWhenBranchMatchedException {
        g(jdVar, z5, function0, x1Var, eVar, z6, bcVar, borderStroke, s2Var, mVar, function2, function3, mVar2, b3.a(i6 | 1), b3.a(i7), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(final Function2<? super m, ? super Integer, Unit> function2, final Function2<? super m, ? super Integer, Unit> function3, final s2 s2Var, m mVar, final int i6) {
        int i7;
        m mVarA = mVar.A(-1069265073);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(function2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function3) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.changed(s2Var) ? 256 : 128;
        }
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (w.P()) {
                w.Y(-1069265073, i7, -1, "androidx.compose.material3.SegmentedButtonContent (SegmentedButton.kt:386)");
            }
            b2.e eVarE = b2.e.INSTANCE.e();
            e eVarL = p2.l(e.INSTANCE, s2Var);
            d0 d0VarI = q.i(eVarE, false);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarL);
            g.Companion companion = g.INSTANCE;
            kotlin.jvm.functions.Function0<g> function0A = companion.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, companion.e());
            z4.b(mVarA2, i0VarF, companion.g());
            Function2<g, Integer, Unit> function2B = companion.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE2, companion.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            jg.h(hj.e(e0.f18254a.f(), mVarA, 6), v.e(-1372614088, true, new c(function2, function3, s9.b(b0.FastSpatial, mVarA, 6)), mVarA, 54), mVarA, 48);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.lc
                public final Object invoke(Object obj, Object obj2) {
                    return nc.k(function2, function3, s2Var, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function2 function2, Function2 function3, s2 s2Var, int i6, m mVar, int i7) {
        j(function2, function3, s2Var, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void l(@Nullable e eVar, float f6, @NotNull final Function3<? super jd, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        m mVarA = mVar.A(2041406825);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i10 = i7 & 2;
        if (i10 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.u(f6) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.P(function3) ? 256 : 128;
        }
        if (mVarA.e((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                eVar = e.INSTANCE;
            }
            if (i10 != 0) {
                f6 = gc.f13467a.k();
            }
            if (w.P()) {
                w.Y(2041406825, i8, -1, "androidx.compose.material3.SingleChoiceSegmentedButtonRow (SegmentedButton.kt:331)");
            }
            e eVarB = u1.b(i3.b(n0.b.b(eVar), 0.0f, e0.f18254a.a(), 1, null), w1.Min);
            d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.f3637a.r(h.h(-f6)), b2.e.INSTANCE.i(), mVarA, 48);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            e eVarE = androidx.compose.ui.c.e(mVarA, eVarB);
            g.Companion companion = g.INSTANCE;
            kotlin.jvm.functions.Function0<g> function0A = companion.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, companion.e());
            z4.b(mVarA2, i0VarF, companion.g());
            Function2<g, Integer, Unit> function2B = companion.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion.f());
            g3 g3Var = g3.f3574a;
            Object objN = mVarA.N();
            if (objN == m.INSTANCE.a()) {
                objN = new kd(g3Var);
                mVarA.G(objN);
            }
            function3.invoke((kd) objN, mVarA, Integer.valueOf(((i8 >> 3) & 112) | 6));
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final e eVar2 = eVar;
        final float f7 = f6;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.hc
                public final Object invoke(Object obj, Object obj2) {
                    return nc.m(eVar2, f7, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(e eVar, float f6, Function3 function3, int i6, int i7, m mVar, int i8) {
        l(eVar, f6, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final v4<Integer> p(k kVar, m mVar, int i6) {
        if (w.P()) {
            w.Y(281890131, i6, -1, "androidx.compose.material3.interactionCountAsState (SegmentedButton.kt:459)");
        }
        Object objN = mVar.N();
        m.Companion companion = m.INSTANCE;
        if (objN == companion.a()) {
            objN = e4.a(0);
            mVar.G(objN);
        }
        z1 z1Var = (z1) objN;
        int i7 = i6 & 14;
        boolean z5 = ((i7 ^ 6) > 4 && mVar.changed(kVar)) || (i6 & 6) == 4;
        Object objN2 = mVar.N();
        if (z5 || objN2 == companion.a()) {
            objN2 = new d(kVar, z1Var, null);
            mVar.G(objN2);
        }
        Function0.g(kVar, (Function2) objN2, mVar, i7);
        if (w.P()) {
            w.X();
        }
        return z1Var;
    }

    private static final e q(e eVar, final boolean z5, final v4<Integer> v4Var) {
        return androidx.compose.ui.layout.j.a(eVar, new Function3() { // from class: i1.kc
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return nc.r(v4Var, z5, (androidx.compose.ui.layout.m) obj, (c0) obj2, (b) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x2.e0 r(final v4 v4Var, final boolean z5, androidx.compose.ui.layout.m mVar, c0 c0Var, x3.b bVar) {
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(bVar.getValue());
        return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new Function1() { // from class: i1.mc
            public final Object invoke(Object obj) {
                return nc.s(v4Var, z5, vVarU0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(v4 v4Var, boolean z5, androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        aVar.H(vVar, 0, 0, ((Number) v4Var.getValue()).floatValue() + (z5 ? 5.0f : 0.0f));
        return Unit.INSTANCE;
    }
}

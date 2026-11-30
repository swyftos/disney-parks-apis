package zu;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import com.google.android.gms.vision.barcode.Barcode;
import k1.d3;
import k1.k2;
import k1.q0;
import k1.q3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import z.u2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aM\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "steps", "currentStep", "durationInSeconds", "", "paused", "Landroidx/compose/ui/graphics/i0;", "progressBarColor", "progressBarBackgroundColor", "Lkotlin/Function0;", "", "callback", "b", "(IIIZJJLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationMediaStoryProgressBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationMediaStoryProgressBar.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryProgressBarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,108:1\n1282#2,6:109\n1282#2,6:115\n1282#2,6:248\n113#3:121\n113#3:122\n113#3:160\n113#3:243\n99#4:123\n96#4,9:124\n99#4:161\n96#4,9:162\n106#4:242\n106#4:247\n80#5,6:133\n87#5,3:148\n90#5,2:157\n80#5,6:171\n87#5,3:186\n90#5,2:195\n80#5,6:208\n87#5,3:223\n90#5,2:232\n94#5:237\n94#5:241\n94#5:246\n391#6,9:139\n400#6:159\n391#6,9:177\n400#6:197\n391#6,9:214\n400#6,3:234\n401#6,2:239\n401#6,2:244\n4360#7,6:151\n4360#7,6:189\n4360#7,6:226\n70#8:198\n67#8,9:199\n77#8:238\n*S KotlinDebug\n*F\n+ 1 LocationMediaStoryProgressBar.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryProgressBarKt\n*L\n48#1:109,6\n49#1:115,6\n106#1:248,6\n65#1:121\n66#1:122\n72#1:160\n90#1:243\n62#1:123\n62#1:124,9\n70#1:161\n70#1:162,9\n70#1:242\n62#1:247\n62#1:133,6\n62#1:148,3\n62#1:157,2\n70#1:171,6\n70#1:186,3\n70#1:195,2\n77#1:208,6\n77#1:223,3\n77#1:232,2\n77#1:237\n70#1:241\n62#1:246\n62#1:139,9\n62#1:159\n70#1:177,9\n70#1:197\n77#1:214,9\n77#1:234,3\n70#1:239,2\n62#1:244,2\n62#1:151,6\n70#1:189,6\n77#1:226,6\n77#1:198\n77#1:199,9\n77#1:238\n*E\n"})
public final class n0 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryProgressBarKt$LocationMediaStoryProgressBar$1$1", f = "LocationMediaStoryProgressBar.kt", i = {}, l = {50, 52}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $callback;
        final /* synthetic */ int $durationInSeconds;
        final /* synthetic */ boolean $paused;
        final /* synthetic */ z.b<Float, z.o> $percent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z, z.b<Float, z.o> bVar, int i, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$paused = z;
            this.$percent = bVar;
            this.$durationInSeconds = i;
            this.$callback = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$paused, this.$percent, this.$durationInSeconds, this.$callback, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
        
            if (r10.u(r9) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0063, code lost:
        
            if (z.b.f(r1, r2, r10, (java.lang.Object) null, (kotlin.jvm.functions.Function1) null, r6, 12, (java.lang.Object) null) == r0) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            a aVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$paused) {
                    z.b<Float, z.o> bVar = this.$percent;
                    this.label = 1;
                } else {
                    z.b<Float, z.o> bVar2 = this.$percent;
                    Float fBoxFloat = Boxing.boxFloat(1.0f);
                    u2 u2VarL = z.l.l((int) (this.$durationInSeconds * 1000 * (1.0f - ((Number) this.$percent.m()).floatValue())), 0, z.g0.e(), 2, (Object) null);
                    this.label = 2;
                    aVar = this;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                aVar = this;
                aVar.$callback.invoke();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    public static final void b(final int i, final int i2, final int i3, final boolean z, final long j, final long j2, final Function0<Unit> function0, Composer composer, final int i4) {
        int i5;
        int i6;
        int i7;
        z.b bVar;
        boolean z2;
        Intrinsics.checkNotNullParameter(function0, "callback");
        Composer composerD = composer.D(-556385819);
        if ((i4 & 6) == 0) {
            i5 = (composerD.z(i) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerD.z(i2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 = i3;
            i5 |= composerD.z(i6) ? 256 : Barcode.ITF;
        } else {
            i6 = i3;
        }
        if ((i4 & 3072) == 0) {
            i5 |= composerD.w(z) ? Barcode.PDF417 : Barcode.UPC_E;
        }
        if ((i4 & 24576) == 0) {
            i5 |= composerD.A(j) ? 16384 : 8192;
        }
        long j3 = j2;
        if ((196608 & i4) == 0) {
            i5 |= composerD.A(j3) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i5 |= composerD.R(function0) ? 1048576 : 524288;
        }
        if (composerD.g((i5 & 599187) != 599186, i5 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-556385819, i5, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryProgressBar (LocationMediaStoryProgressBar.kt:46)");
            }
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = z.c.b(0.0f, 0.0f, 2, (Object) null);
                composerD.I(objO);
            }
            z.b bVar2 = (z.b) objO;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zR = ((i5 & 7168) == 2048) | composerD.R(bVar2) | ((i5 & 896) == 256) | ((3670016 & i5) == 1048576);
            Object objO2 = composerD.O();
            if (zR || objO2 == aVar.a()) {
                i7 = i5;
                int i8 = i6;
                bVar = bVar2;
                z2 = false;
                a aVar2 = new a(z, bVar, i8, function0, null);
                composerD.I(aVar2);
                objO2 = aVar2;
            } else {
                bVar = bVar2;
                i7 = i5;
                z2 = false;
            }
            q0.g(boolValueOf, (Function2) objO2, composerD, (i7 >> 9) & 14);
            y1.e.c cVarI = y1.e.a.i();
            Modifier modifierO = o2.o(g3.i(Modifier.a, u3.h.h(48)), u3.h.h(24), u3.h.h(z2 ? 1.0f : 0.0f));
            u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.j(), cVarI, composerD, 48);
            int iHashCode = Long.hashCode(k1.g.b(composerD, z2 ? 1 : 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierO);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarB, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            e3 e3Var = f3.a;
            composerD.v(679896184);
            if (1 <= i) {
                int i9 = 1;
                ?? r0 = z2;
                while (true) {
                    Modifier.a aVar4 = Modifier.a;
                    float f = 4;
                    e3 e3Var2 = e3Var;
                    Modifier modifierD = androidx.compose.foundation.h.d(e3.c(e3Var, c2.e.a(g3.i(aVar4, u3.h.h(f)), n0.h.b(50, 50, 50, 50)), 1.0f, false, 2, (Object) null), j3, (x1) null, 2, (Object) null);
                    androidx.compose.foundation.layout.i.e eVarJ = androidx.compose.foundation.layout.i.a.j();
                    y1.e.a aVar5 = y1.e.a;
                    u2.d0 d0VarB2 = b3.b(eVarJ, aVar5.l(), composerD, (int) r0);
                    int iHashCode2 = Long.hashCode(k1.g.b(composerD, (int) r0));
                    k1.c0 c0VarI2 = composerD.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierD);
                    w2.g.a aVar6 = w2.g.y0;
                    Function0 function0A2 = aVar6.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    Composer composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarB2, aVar6.e());
                    q3.b(composerA2, c0VarI2, aVar6.g());
                    Function2 function2B2 = aVar6.b();
                    if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE2, aVar6.f());
                    f3 f3Var = f3.a;
                    Modifier modifierD2 = g3.d(androidx.compose.foundation.h.d(aVar4, j, (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
                    if (i9 == i2) {
                        modifierD2 = g3.g(modifierD2, ((Number) bVar.m()).floatValue());
                    } else if (i9 >= 0 && i9 <= i2) {
                        modifierD2 = g3.g(modifierD2, 1.0f);
                    }
                    u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar5.o(), (boolean) r0);
                    int iHashCode3 = Long.hashCode(k1.g.b(composerD, (int) r0));
                    k1.c0 c0VarI3 = composerD.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierD2);
                    Function0 function0A3 = aVar6.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A3);
                    } else {
                        composerD.j();
                    }
                    Composer composerA3 = q3.a(composerD);
                    q3.b(composerA3, d0VarI, aVar6.e());
                    q3.b(composerA3, c0VarI3, aVar6.g());
                    Function2 function2B3 = aVar6.b();
                    if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    }
                    q3.b(composerA3, modifierE3, aVar6.f());
                    androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                    composerD.l();
                    composerD.l();
                    if (i9 != i) {
                        composerD.v(-397280518);
                        j3.a(g3.w(aVar4, u3.h.h(f)), composerD, 6);
                    } else {
                        composerD.v(-400588063);
                    }
                    composerD.t();
                    if (i9 == i) {
                        break;
                    }
                    i9++;
                    j3 = j2;
                    e3Var = e3Var2;
                    r0 = 0;
                }
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zu.m0
                public final Object invoke(Object obj, Object obj2) {
                    return n0.c(i, i2, i3, z, j, j2, function0, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(int i, int i2, int i3, boolean z, long j, long j2, Function0 function0, int i4, Composer composer, int i5) {
        b(i, i2, i3, z, j, j2, function0, composer, k2.a(i4 | 1));
        return Unit.INSTANCE;
    }
}

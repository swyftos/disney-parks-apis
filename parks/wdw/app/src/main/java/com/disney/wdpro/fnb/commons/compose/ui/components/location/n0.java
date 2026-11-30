package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import a0.v2;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstantsForSection;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.util.Streams;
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
import n1.b3;
import n1.w3;
import n1.z0;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aM\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "steps", "currentStep", "durationInSeconds", "", "paused", "Landroidx/compose/ui/graphics/i0;", "progressBarColor", "progressBarBackgroundColor", "Lkotlin/Function0;", "", "callback", "b", "(IIIZJJLkotlin/jvm/functions/Function0;Ln1/m;I)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationMediaStoryProgressBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationMediaStoryProgressBar.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryProgressBarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,108:1\n1282#2,6:109\n1282#2,6:115\n1282#2,6:248\n113#3:121\n113#3:122\n113#3:160\n113#3:243\n99#4:123\n96#4,9:124\n99#4:161\n96#4,9:162\n106#4:242\n106#4:247\n80#5,6:133\n87#5,3:148\n90#5,2:157\n80#5,6:171\n87#5,3:186\n90#5,2:195\n80#5,6:208\n87#5,3:223\n90#5,2:232\n94#5:237\n94#5:241\n94#5:246\n391#6,9:139\n400#6:159\n391#6,9:177\n400#6:197\n391#6,9:214\n400#6,3:234\n401#6,2:239\n401#6,2:244\n4360#7,6:151\n4360#7,6:189\n4360#7,6:226\n70#8:198\n67#8,9:199\n77#8:238\n*S KotlinDebug\n*F\n+ 1 LocationMediaStoryProgressBar.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryProgressBarKt\n*L\n48#1:109,6\n49#1:115,6\n106#1:248,6\n65#1:121\n66#1:122\n72#1:160\n90#1:243\n62#1:123\n62#1:124,9\n70#1:161\n70#1:162,9\n70#1:242\n62#1:247\n62#1:133,6\n62#1:148,3\n62#1:157,2\n70#1:171,6\n70#1:186,3\n70#1:195,2\n77#1:208,6\n77#1:223,3\n77#1:232,2\n77#1:237\n70#1:241\n62#1:246\n62#1:139,9\n62#1:159\n70#1:177,9\n70#1:197\n77#1:214,9\n77#1:234,3\n70#1:239,2\n62#1:244,2\n62#1:151,6\n70#1:189,6\n77#1:226,6\n77#1:198\n77#1:199,9\n77#1:238\n*E\n"})
public final class n0 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryProgressBarKt$LocationMediaStoryProgressBar$1$1", f = "LocationMediaStoryProgressBar.kt", i = {}, l = {Defaults.STACK_TRACE_LIMIT, 52}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $callback;
        final /* synthetic */ int $durationInSeconds;
        final /* synthetic */ boolean $paused;
        final /* synthetic */ a0.b<Float, a0.o> $percent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z, a0.b<Float, a0.o> bVar, int i, Function0<Unit> function0, Continuation<? super a> continuation) {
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
        
            if (r10.v(r9) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0063, code lost:
        
            if (a0.b.g(r1, r2, r10, (java.lang.Object) null, (kotlin.jvm.functions.Function1) null, r6, 12, (java.lang.Object) null) == r0) goto L17;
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
                    a0.b<Float, a0.o> bVar = this.$percent;
                    this.label = 1;
                } else {
                    a0.b<Float, a0.o> bVar2 = this.$percent;
                    Float fBoxFloat = Boxing.boxFloat(1.0f);
                    v2 v2VarL = a0.l.l((int) (this.$durationInSeconds * RecyclerViewConstantsForSection.BASE_RECEIVED_INVITATIONS_SECTION * (1.0f - ((Number) this.$percent.n()).floatValue())), 0, a0.g0.e(), 2, (Object) null);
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
    public static final void b(final int i, final int i2, final int i3, final boolean z, final long j, final long j2, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i4) {
        int i5;
        int i6;
        int i7;
        a0.b bVar;
        boolean z2;
        Intrinsics.checkNotNullParameter(function0, "callback");
        n1.m mVarA = mVar.A(-556385819);
        if ((i4 & 6) == 0) {
            i5 = (mVarA.w(i) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= mVarA.w(i2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 = i3;
            i5 |= mVarA.w(i6) ? 256 : 128;
        } else {
            i6 = i3;
        }
        if ((i4 & 3072) == 0) {
            i5 |= mVarA.t(z) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if ((i4 & 24576) == 0) {
            i5 |= mVarA.x(j) ? 16384 : 8192;
        }
        long j3 = j2;
        if ((196608 & i4) == 0) {
            i5 |= mVarA.x(j3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i4 & 1572864) == 0) {
            i5 |= mVarA.P(function0) ? 1048576 : 524288;
        }
        if (mVarA.e((i5 & 599187) != 599186, i5 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-556385819, i5, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryProgressBar (LocationMediaStoryProgressBar.kt:46)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = a0.c.b(0.0f, 0.0f, 2, (Object) null);
                mVarA.G(objN);
            }
            a0.b bVar2 = (a0.b) objN;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zP = ((i5 & 7168) == 2048) | mVarA.P(bVar2) | ((i5 & 896) == 256) | ((3670016 & i5) == 1048576);
            Object objN2 = mVarA.N();
            if (zP || objN2 == aVar.a()) {
                i7 = i5;
                int i8 = i6;
                bVar = bVar2;
                z2 = false;
                a aVar2 = new a(z, bVar, i8, function0, null);
                mVarA.G(aVar2);
                objN2 = aVar2;
            } else {
                bVar = bVar2;
                i7 = i5;
                z2 = false;
            }
            z0.g(boolValueOf, (Function2) objN2, mVarA, (i7 >> 9) & 14);
            b2.e.c cVarI = b2.e.a.i();
            androidx.compose.ui.e eVarO = p2.o(i3.i(androidx.compose.ui.e.a, x3.h.h(48)), x3.h.h(24), x3.h.h(z2 ? 1.0f : 0.0f));
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI, mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, z2 ? 1 : 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarO);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            f3 f3Var = g3.a;
            mVarA.s(679896184);
            if (1 <= i) {
                int i9 = 1;
                ?? r0 = z2;
                while (true) {
                    androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
                    float f = 4;
                    f3 f3Var2 = f3Var;
                    androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(f3.d(f3Var, f2.e.a(i3.i(aVar4, x3.h.h(f)), o0.h.b(50, 50, 50, 50)), 1.0f, false, 2, (Object) null), j3, (x1) null, 2, (Object) null);
                    androidx.compose.foundation.layout.j.e eVarJ = androidx.compose.foundation.layout.j.a.j();
                    b2.e.a aVar5 = b2.e.a;
                    x2.d0 d0VarB2 = c3.b(eVarJ, aVar5.l(), mVarA, (int) r0);
                    int iHashCode2 = Long.hashCode(n1.h.b(mVarA, (int) r0));
                    n1.i0 i0VarF2 = mVarA.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarD);
                    z2.g.a aVar6 = z2.g.k0;
                    Function0 function0A2 = aVar6.a();
                    if (mVarA.B() == null) {
                        n1.h.d();
                    }
                    mVarA.k();
                    if (mVarA.z()) {
                        mVarA.T(function0A2);
                    } else {
                        mVarA.g();
                    }
                    n1.m mVarA3 = z4.a(mVarA);
                    z4.b(mVarA3, d0VarB2, aVar6.e());
                    z4.b(mVarA3, i0VarF2, aVar6.g());
                    Function2 function2B2 = aVar6.b();
                    if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                        mVarA3.G(Integer.valueOf(iHashCode2));
                        mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA3, eVarE2, aVar6.f());
                    g3 g3Var = g3.a;
                    androidx.compose.ui.e eVarD2 = i3.d(androidx.compose.foundation.h.d(aVar4, j, (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
                    if (i9 == i2) {
                        eVarD2 = i3.g(eVarD2, ((Number) bVar.n()).floatValue());
                    } else if (i9 >= 0 && i9 <= i2) {
                        eVarD2 = i3.g(eVarD2, 1.0f);
                    }
                    x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar5.o(), (boolean) r0);
                    int iHashCode3 = Long.hashCode(n1.h.b(mVarA, (int) r0));
                    n1.i0 i0VarF3 = mVarA.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarD2);
                    Function0 function0A3 = aVar6.a();
                    if (mVarA.B() == null) {
                        n1.h.d();
                    }
                    mVarA.k();
                    if (mVarA.z()) {
                        mVarA.T(function0A3);
                    } else {
                        mVarA.g();
                    }
                    n1.m mVarA4 = z4.a(mVarA);
                    z4.b(mVarA4, d0VarI, aVar6.e());
                    z4.b(mVarA4, i0VarF3, aVar6.g());
                    Function2 function2B3 = aVar6.b();
                    if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                        mVarA4.G(Integer.valueOf(iHashCode3));
                        mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA4, eVarE3, aVar6.f());
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                    mVarA.i();
                    mVarA.i();
                    if (i9 != i) {
                        mVarA.s(-397280518);
                        l3.a(i3.w(aVar4, x3.h.h(f)), mVarA, 6);
                    } else {
                        mVarA.s(-400588063);
                    }
                    mVarA.q();
                    if (i9 == i) {
                        break;
                    }
                    i9++;
                    j3 = j2;
                    f3Var = f3Var2;
                    r0 = 0;
                }
            }
            mVarA.q();
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.m0
                public final Object invoke(Object obj, Object obj2) {
                    return n0.c(i, i2, i3, z, j, j2, function0, i4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(int i, int i2, int i3, boolean z, long j, long j2, Function0 function0, int i4, n1.m mVar, int i5) {
        b(i, i2, i3, z, j, j2, function0, mVar, b3.a(i4 | 1));
        return Unit.INSTANCE;
    }
}

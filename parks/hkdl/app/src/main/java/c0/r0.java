package c0;

import androidx.compose.animation.f;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.navigation.m2;
import androidx.navigation.n0;
import androidx.navigation.y1;
import b1.y5;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStory;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import d3.u;
import e0.m;
import e2.e;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.l3;
import k1.o1;
import k1.q0;
import k1.q3;
import k3.l;
import k3.y;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import mv.n;
import q2.j0;
import q2.t0;
import r3.k;
import rx.j;
import u3.w;
import z.b;
import z.c;
import z.h0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a»\u0001\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00102\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00102\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"", "accessibilityMode", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;", "model", "", "durationInSeconds", "Landroidx/navigation/n0;", "navController", "steps", "currentStep", "Lkotlin/Function0;", "", "errorPlaceHolder", "", "errorText", "onFinished", "Lkotlin/Function2;", "onBackButtonPressed", "onPreviousStory", "onNextStory", "l", "(ZLcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;ILandroidx/navigation/n0;IILkotlin/jvm/functions/Function2;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMobileOrderMediaStoryScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMediaStoryScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MobileOrderMediaStoryScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,268:1\n1282#2,6:269\n1282#2,6:275\n1282#2,6:281\n1282#2,6:287\n1282#2,6:293\n1282#2,3:306\n1285#2,3:310\n1282#2,6:313\n1282#2,6:319\n1282#2,6:325\n1282#2,6:331\n1282#2,6:411\n1282#2,6:417\n1282#2,6:424\n1282#2,6:430\n1282#2,6:474\n1282#2,6:533\n607#3:299\n604#3,6:300\n605#4:309\n70#5:337\n67#5,9:338\n70#5:436\n66#5,10:437\n77#5:524\n77#5:532\n80#6,6:347\n87#6,3:362\n90#6,2:371\n80#6,6:384\n87#6,3:399\n90#6,2:408\n80#6,6:447\n87#6,3:462\n90#6,2:471\n80#6,6:490\n87#6,3:505\n90#6,2:514\n94#6:519\n94#6:523\n94#6:527\n94#6:531\n80#6,6:549\n87#6,3:564\n90#6,2:573\n94#6:578\n391#7,9:353\n400#7:373\n391#7,9:390\n400#7:410\n391#7,9:453\n400#7:473\n391#7,9:496\n400#7,3:516\n401#7,2:521\n401#7,2:525\n401#7,2:529\n391#7,9:555\n400#7,3:575\n4360#8,6:365\n4360#8,6:402\n4360#8,6:465\n4360#8,6:508\n4360#8,6:567\n87#9:374\n84#9,9:375\n87#9:480\n84#9,9:481\n94#9:520\n94#9:528\n87#9:539\n84#9,9:540\n94#9:579\n113#10:423\n*S KotlinDebug\n*F\n+ 1 MobileOrderMediaStoryScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MobileOrderMediaStoryScreenKt\n*L\n59#1:269,6\n60#1:275,6\n61#1:281,6\n63#1:287,6\n64#1:293,6\n65#1:306,3\n65#1:310,3\n66#1:313,6\n67#1:319,6\n71#1:325,6\n85#1:331,6\n140#1:411,6\n147#1:417,6\n160#1:424,6\n164#1:430,6\n170#1:474,6\n259#1:533,6\n65#1:299\n65#1:300,6\n65#1:309\n97#1:337\n97#1:338,9\n168#1:436\n168#1:437,10\n168#1:524\n97#1:532\n97#1:347,6\n97#1:362,3\n97#1:371,2\n102#1:384,6\n102#1:399,3\n102#1:408,2\n168#1:447,6\n168#1:462,3\n168#1:471,2\n169#1:490,6\n169#1:505,3\n169#1:514,2\n169#1:519\n168#1:523\n102#1:527\n97#1:531\n177#1:549,6\n177#1:564,3\n177#1:573,2\n177#1:578\n97#1:353,9\n97#1:373\n102#1:390,9\n102#1:410\n168#1:453,9\n168#1:473\n169#1:496,9\n169#1:516,3\n168#1:521,2\n102#1:525,2\n97#1:529,2\n177#1:555,9\n177#1:575,3\n97#1:365,6\n102#1:402,6\n168#1:465,6\n169#1:508,6\n177#1:567,6\n102#1:374\n102#1:375,9\n169#1:480\n169#1:481,9\n169#1:520\n102#1:528\n177#1:539\n177#1:540,9\n177#1:579\n158#1:423\n*E\n"})
public final class r0 {

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMobileOrderMediaStoryScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMediaStoryScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MobileOrderMediaStoryScreenKt$MobileOrderMediaStory$4$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,268:1\n54#2:269\n85#3:270\n*S KotlinDebug\n*F\n+ 1 MobileOrderMediaStoryScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MobileOrderMediaStoryScreenKt$MobileOrderMediaStory$4$1\n*L\n110#1:269\n110#1:270\n*E\n"})
    static final class a implements PointerInputEventHandler {
        final /* synthetic */ Ref.LongRef $dragTapTime;
        final /* synthetic */ Function0<Unit> $goToNextScreen;
        final /* synthetic */ Function0<Unit> $goToPreviousScreen;
        final /* synthetic */ o1<Boolean> $isProgressPaused;
        final /* synthetic */ o1<Boolean> $touchEvent;

        /* JADX INFO: renamed from: oz.r0$a$a, reason: from Kotlin metadata */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lc0/k1;", "Le2/e;", "it", "", "<anonymous>", "(Lc0/k1;Le2/e;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryScreenKt$MobileOrderMediaStory$4$1$1", f = "MobileOrderMediaStoryScreen.kt", i = {0, 0, 0}, l = {116}, m = "invokeSuspend", n = {"$this$detectTapGestures", "it", "pressStartTime"}, s = {"L$0", "J$0", "J$1"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        @SourceDebugExtension({"SMAP\nMobileOrderMediaStoryScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMediaStoryScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MobileOrderMediaStoryScreenKt$MobileOrderMediaStory$4$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,268:1\n65#2:269\n60#3:270\n22#4:271\n*S KotlinDebug\n*F\n+ 1 MobileOrderMediaStoryScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MobileOrderMediaStoryScreenKt$MobileOrderMediaStory$4$1$1\n*L\n121#1:269\n121#1:270\n121#1:271\n*E\n"})
        static final class k1 extends SuspendLambda implements Function3<c0.k1, e, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.LongRef $dragTapTime;
            final /* synthetic */ Function0<Unit> $goToNextScreen;
            final /* synthetic */ Function0<Unit> $goToPreviousScreen;
            final /* synthetic */ o1<Boolean> $isProgressPaused;
            final /* synthetic */ int $maxWidth;
            final /* synthetic */ o1<Boolean> $touchEvent;
            /* synthetic */ long J$0;
            long J$1;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            k1(o1<Boolean> o1Var, o1<Boolean> o1Var2, Ref.LongRef longRef, int i, Function0<Unit> function0, Function0<Unit> function1, Continuation<? super k1> continuation) {
                super(3, continuation);
                this.$isProgressPaused = o1Var;
                this.$touchEvent = o1Var2;
                this.$dragTapTime = longRef;
                this.$maxWidth = i;
                this.$goToNextScreen = function0;
                this.$goToPreviousScreen = function1;
            }

            public final Object a(c0.k1 k1Var, long j, Continuation<? super Unit> continuation) {
                k1 k1Var2 = new k1(this.$isProgressPaused, this.$touchEvent, this.$dragTapTime, this.$maxWidth, this.$goToNextScreen, this.$goToPreviousScreen, continuation);
                k1Var2.L$0 = k1Var;
                k1Var2.J$0 = j;
                return k1Var2.invokeSuspend(Unit.INSTANCE);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a((c0.k1) obj, ((e) obj2).t(), (Continuation) obj3);
            }

            public final Object invokeSuspend(Object obj) {
                long j;
                c0.k1 k1Var = (c0.k1) this.L$0;
                long j2 = this.J$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.$isProgressPaused.setValue(Boxing.boxBoolean(true));
                    this.$touchEvent.setValue(Boxing.boxBoolean(true));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(k1Var);
                    this.J$0 = j2;
                    this.J$1 = jCurrentTimeMillis;
                    this.label = 1;
                    if (k1Var.r1(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j = jCurrentTimeMillis;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = this.J$1;
                    ResultKt.throwOnFailure(obj);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                this.$dragTapTime.element = jCurrentTimeMillis2;
                if (jCurrentTimeMillis2 < 200) {
                    if (Float.intBitsToFloat((int) (j2 >> 32)) > this.$maxWidth / 4) {
                        this.$goToNextScreen.invoke();
                    } else {
                        this.$goToPreviousScreen.invoke();
                    }
                }
                this.$isProgressPaused.setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
        }

        a(o1<Boolean> o1Var, o1<Boolean> o1Var2, Ref.LongRef longRef, Function0<Unit> function0, Function0<Unit> function1) {
            this.$isProgressPaused = o1Var;
            this.$touchEvent = o1Var2;
            this.$dragTapTime = longRef;
            this.$goToNextScreen = function0;
            this.$goToPreviousScreen = function1;
        }

        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            Object objK = d2.k(j0Var, (Function1) null, (Function1) null, new k1(this.$isProgressPaused, this.$touchEvent, this.$dragTapTime, (int) (j0Var.a() >> 32), this.$goToNextScreen, this.$goToPreviousScreen, null), (Function1) null, continuation, 11, (Object) null);
            return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
        }
    }

    public static final void l(boolean z, final LocationMediaStory locationMediaStory, final int i, final n0 n0Var, final int i2, int i3, final Function2<? super Composer, ? super Integer, Unit> function2, final String str, final Function0<Unit> function0, Function2<? super LocationMediaStory, ? super Integer, Unit> function3, Function2<? super LocationMediaStory, ? super Integer, Unit> function4, Function2<? super LocationMediaStory, ? super Integer, Unit> function5, Composer composer, final int i4, final int i5, final int i6) {
        boolean z2;
        int i7;
        int i8;
        int i9;
        int i11;
        int i12;
        final Function2<? super LocationMediaStory, ? super Integer, Unit> function6;
        final Function2<? super LocationMediaStory, ? super Integer, Unit> function7;
        final Function2<? super LocationMediaStory, ? super Integer, Unit> function8;
        final boolean z3;
        final int i13;
        Function2<? super LocationMediaStory, ? super Integer, Unit> function9;
        Function2<? super LocationMediaStory, ? super Integer, Unit> function10;
        final Function2<? super LocationMediaStory, ? super Integer, Unit> function11;
        int i14;
        Object obj;
        final int i15;
        Function2<? super LocationMediaStory, ? super Integer, Unit> function12;
        Function0 function1;
        final Function2<? super LocationMediaStory, ? super Integer, Unit> function13;
        int i16;
        String strA;
        final LocationMediaStory locationMediaStory2 = locationMediaStory;
        final n0 n0Var2 = n0Var;
        Intrinsics.checkNotNullParameter(locationMediaStory2, "model");
        Intrinsics.checkNotNullParameter(n0Var2, "navController");
        Intrinsics.checkNotNullParameter(function2, "errorPlaceHolder");
        Intrinsics.checkNotNullParameter(str, "errorText");
        Intrinsics.checkNotNullParameter(function0, "onFinished");
        Composer composerD = composer.D(1518787261);
        int i17 = i6 & 1;
        if (i17 != 0) {
            i7 = i4 | 6;
            z2 = z;
        } else if ((i4 & 6) == 0) {
            z2 = z;
            i7 = (composerD.w(z2) ? 4 : 2) | i4;
        } else {
            z2 = z;
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= (i4 & 64) == 0 ? composerD.changed(locationMediaStory2) : composerD.R(locationMediaStory2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i8 = i;
            i7 |= composerD.z(i8) ? 256 : 128;
        } else {
            i8 = i;
        }
        if ((i4 & 3072) == 0) {
            i7 |= composerD.R(n0Var2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i7 |= composerD.z(i2) ? 16384 : 8192;
        }
        int i18 = i6 & 32;
        if (i18 != 0) {
            i7 |= 196608;
            i9 = i3;
        } else {
            i9 = i3;
            if ((i4 & 196608) == 0) {
                i7 |= composerD.z(i9) ? 131072 : 65536;
            }
        }
        if ((i4 & 1572864) == 0) {
            i7 |= composerD.R(function2) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i7 |= composerD.changed(str) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i7 |= composerD.R(function0) ? 67108864 : 33554432;
        }
        int i19 = i6 & 512;
        if (i19 != 0) {
            i7 |= 805306368;
        } else if ((i4 & 805306368) == 0) {
            i7 |= composerD.R(function3) ? 536870912 : 268435456;
        }
        int i21 = i6 & 1024;
        if (i21 != 0) {
            i11 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i11 = i5 | (composerD.R(function4) ? 4 : 2);
        } else {
            i11 = i5;
        }
        int i22 = i6 & 2048;
        if (i22 != 0) {
            i22 = i22;
            i12 = i11 | 48;
        } else {
            if ((i5 & 48) == 0) {
                i11 |= composerD.R(function5) ? 32 : 16;
            }
            i12 = i11;
        }
        if (composerD.g(((i7 & 306783379) == 306783378 && (i12 & 19) == 18) ? false : true, i7 & 1)) {
            boolean z4 = i17 != 0 ? false : z2;
            int i23 = i18 != 0 ? 1 : i9;
            if (i19 != 0) {
                Object objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function2() { // from class: oz.g0
                        public final Object invoke(Object obj2, Object obj3) {
                            return r0.m((LocationMediaStory) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    composerD.I(objO);
                }
                function9 = (Function2) objO;
            } else {
                function9 = function3;
            }
            if (i21 != 0) {
                Object objO2 = composerD.O();
                if (objO2 == Composer.a.a()) {
                    objO2 = new Function2() { // from class: oz.j0
                        public final Object invoke(Object obj2, Object obj3) {
                            return r0.n((LocationMediaStory) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    composerD.I(objO2);
                }
                function10 = (Function2) objO2;
            } else {
                function10 = function4;
            }
            if (i22 != 0) {
                Object objO3 = composerD.O();
                if (objO3 == Composer.a.a()) {
                    objO3 = new Function2() { // from class: oz.k0
                        public final Object invoke(Object obj2, Object obj3) {
                            return r0.p((LocationMediaStory) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    composerD.I(objO3);
                }
                function11 = (Function2) objO3;
            } else {
                function11 = function5;
            }
            if (d.P()) {
                d.Y(1518787261, i7, i12, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStory (MobileOrderMediaStoryScreen.kt:61)");
            }
            Object objO4 = composerD.O();
            Composer.a aVar = Composer.a;
            int i24 = i23;
            if (objO4 == aVar.a()) {
                objO4 = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(objO4);
            }
            final o1 o1Var = (o1) objO4;
            Object objO5 = composerD.O();
            if (objO5 == aVar.a()) {
                objO5 = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(objO5);
            }
            final o1 o1Var2 = (o1) objO5;
            Object objO6 = composerD.O();
            if (objO6 == aVar.a()) {
                objO6 = q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO6);
            }
            final p0 p0Var = (p0) objO6;
            Object objO7 = composerD.O();
            int i25 = i12;
            if (objO7 == aVar.a()) {
                i14 = 2;
                objO7 = c.b(0.0f, 0.0f, 2, (Object) null);
                composerD.I(objO7);
            } else {
                i14 = 2;
            }
            final b bVar = (b) objO7;
            Object objO8 = composerD.O();
            if (objO8 == aVar.a()) {
                objO8 = d0.i(Float.valueOf(0.0f), (l3) null, i14, (Object) null);
                composerD.I(objO8);
            }
            final o1 o1Var3 = (o1) objO8;
            final Ref.LongRef longRef = new Ref.LongRef();
            int i26 = i7 & 458752;
            int i27 = 57344 & i7;
            int i28 = i7 & 112;
            boolean zR = (i26 == 131072) | (i27 == 16384) | ((i25 & 112) == 32) | (i28 == 32 || ((i7 & 64) != 0 && composerD.R(locationMediaStory2))) | composerD.R(n0Var2) | ((i7 & 234881024) == 67108864);
            Object objO9 = composerD.O();
            if (zR || objO9 == aVar.a()) {
                i15 = i24;
                obj = new Function0() { // from class: oz.l0
                    public final Object invoke() {
                        return r0.q(i15, i2, function11, locationMediaStory2, n0Var2, function0);
                    }
                };
                locationMediaStory2 = locationMediaStory2;
                n0Var2 = n0Var2;
                composerD.I(obj);
            } else {
                obj = objO9;
                i15 = i24;
            }
            final Function0 function14 = (Function0) obj;
            boolean zR2 = (i26 == 131072) | ((i25 & 14) == 4) | (i28 == 32 || ((i7 & 64) != 0 && composerD.R(locationMediaStory2))) | composerD.R(n0Var2) | (i27 == 16384);
            Object objO10 = composerD.O();
            if (zR2 || objO10 == aVar.a()) {
                final LocationMediaStory locationMediaStory3 = locationMediaStory2;
                final Function2<? super LocationMediaStory, ? super Integer, Unit> function15 = function10;
                Function0 function16 = new Function0() { // from class: oz.m0
                    public final Object invoke() {
                        return r0.r(i15, function15, locationMediaStory3, n0Var2, i2);
                    }
                };
                function12 = function15;
                composerD.I(function16);
                objO10 = function16;
            } else {
                function12 = function10;
            }
            final Function0 function17 = (Function0) objO10;
            Modifier.a aVar2 = Modifier.a;
            Modifier modifierD = g3.d(g3.h(aVar2, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
            y1.e.a aVar3 = y1.e.a;
            u2.d0 d0VarI = p.i(aVar3.o(), false);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
            w2.g.a aVar4 = w2.g.y0;
            Function0 function0A = aVar4.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            final int i29 = i15;
            q3.b(composerA, d0VarI, aVar4.e());
            q3.b(composerA, c0VarI, aVar4.g());
            Function2 function2B = aVar4.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar4.f());
            v vVar = v.a;
            y1.e.b bVarG = aVar3.g();
            Modifier modifierC = t0.c(h.d(aVar2, kotlin.Function0.e(), (x1) null, 2, (Object) null), Unit.INSTANCE, new a(o1Var, o1Var2, longRef, function14, function17));
            i iVar = i.a;
            u2.d0 d0VarA = b0.a(iVar.k(), bVarG, composerD, 48);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierC);
            Function0 function0A2 = aVar4.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA, aVar4.e());
            q3.b(composerA2, c0VarI2, aVar4.g());
            Function2 function2B2 = aVar4.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar4.f());
            final f0 f0Var = f0.a;
            int i31 = z4 ? 0 : i8;
            boolean zBooleanValue = ((Boolean) o1Var.getValue()).booleanValue();
            if (z4) {
                composerD.v(-487773353);
                Object objO11 = composerD.O();
                if (objO11 == aVar.a()) {
                    objO11 = new Function0() { // from class: oz.n0
                        public final Object invoke() {
                            return r0.s();
                        }
                    };
                    composerD.I(objO11);
                }
                function1 = (Function0) objO11;
                composerD.t();
            } else {
                composerD.v(-487725365);
                composerD.t();
                function1 = function14;
            }
            i0.a aVar5 = i0.b;
            int i32 = i7 >> 12;
            Function2<? super LocationMediaStory, ? super Integer, Unit> function18 = function9;
            zu.n0.b(i2, i29, i31, zBooleanValue, aVar5.j(), k0.d(4286877090L), function1, composerD, (i32 & 112) | (i32 & 14) | 221184);
            Object objO12 = composerD.O();
            if (objO12 == aVar.a()) {
                objO12 = d0.i(Boolean.TRUE, (l3) null, 2, (Object) null);
                composerD.I(objO12);
            }
            final o1 o1Var4 = (o1) objO12;
            final String strA2 = b3.h.a(j.mobile_order_media_story_back_button, composerD, 0);
            k3.d0 d0VarB = k3.d0.b.b();
            String strValueOf = String.valueOf((char) (((Boolean) o1Var4.getValue()).booleanValue() ? 58162 : 58174));
            z2 z2VarA = cv.b.a();
            long jF = w.f(19);
            long j = aVar5.j();
            float f = 16;
            Modifier modifierB = f0Var.b(o2.r(aVar2, u3.h.h(f), 0.0f, 0.0f, u3.h.h(f), 6, (Object) null), aVar3.k());
            boolean z5 = ((i7 & 1879048192) == 536870912) | (i28 == 32 || ((i7 & 64) != 0 && composerD.R(locationMediaStory))) | (i26 == 131072);
            Object objO13 = composerD.O();
            if (z5 || objO13 == aVar.a()) {
                function13 = function18;
                objO13 = new Function0() { // from class: oz.o0
                    public final Object invoke() {
                        return r0.t(function13, locationMediaStory, i29);
                    }
                };
                composerD.I(objO13);
            } else {
                function13 = function18;
            }
            Modifier modifierA = androidx.compose.ui.focus.g.a(z.j(modifierB, false, (String) null, (d3.j) null, (m) null, (Function0) objO13, 15, (Object) null));
            boolean zChanged = composerD.changed(strA2);
            Object objO14 = composerD.O();
            if (zChanged || objO14 == aVar.a()) {
                objO14 = new Function1() { // from class: oz.p0
                    public final Object invoke(Object obj2) {
                        return r0.u(strA2, (d3.f0) obj2);
                    }
                };
                composerD.I(objO14);
            }
            Function2<? super LocationMediaStory, ? super Integer, Unit> function19 = function13;
            y5.l(strValueOf, u.f(modifierA, false, (Function1) objO14, 1, (Object) null), j, jF, (y) null, d0VarB, (l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2VarA, composerD, 200064, 0, 65488);
            u2.d0 d0VarI2 = p.i(aVar3.o(), false);
            int iHashCode3 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, aVar2);
            Function0 function0A3 = aVar4.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            Composer composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarI2, aVar4.e());
            q3.b(composerA3, c0VarI3, aVar4.g());
            Function2 function2B3 = aVar4.b();
            if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE3, aVar4.f());
            Object objO15 = composerD.O();
            if (objO15 == aVar.a()) {
                objO15 = new Function1() { // from class: oz.q0
                    public final Object invoke(Object obj2) {
                        return r0.v((d3.f0) obj2);
                    }
                };
                composerD.I(objO15);
            }
            Modifier modifierC2 = u.c(aVar2, (Function1) objO15);
            u2.d0 d0VarA2 = b0.a(iVar.k(), aVar3.k(), composerD, 0);
            int iHashCode4 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierC2);
            Function0 function0A4 = aVar4.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A4);
            } else {
                composerD.j();
            }
            Composer composerA4 = q3.a(composerD);
            q3.b(composerA4, d0VarA2, aVar4.e());
            q3.b(composerA4, c0VarI4, aVar4.g());
            Function2 function2B4 = aVar4.b();
            if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                composerA4.I(Integer.valueOf(iHashCode4));
                composerA4.e(Integer.valueOf(iHashCode4), function2B4);
            }
            q3.b(composerA4, modifierE4, aVar4.f());
            boolean z6 = true;
            y.d.d(f0Var, true, (Modifier) null, f.B((h0) null, (Function1) null, 3, (Object) null), f.G((h0) null, (Function1) null, 3, (Object) null), (String) null, s1.v.e(693971693, true, new Function3() { // from class: oz.h0
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return r0.w(f0Var, locationMediaStory, str, i29, i2, bVar, o1Var3, p0Var, longRef, o1Var, o1Var4, function2, o1Var2, function17, function14, (y.e) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerD, 54), composerD, 1600566, 18);
            composerD = composerD;
            composerD.l();
            if (z4) {
                composerD.v(1353295780);
                boolean z7 = i29 == i2;
                boolean z8 = i29 == 1;
                String str2 = locationMediaStory.d() + ", " + locationMediaStory.b();
                int i33 = j.mobile_order_media_story_count_images;
                String strA3 = locationMediaStory.a();
                if (strA3 != null && strA3.length() != 0) {
                    z6 = false;
                }
                if (z6) {
                    composerD.v(1353737251);
                    i16 = 0;
                    strA = b3.h.a(j.mobile_order_media_story_image_default, composerD, 0);
                    composerD.t();
                } else {
                    i16 = 0;
                    composerD.v(1353872628);
                    composerD.t();
                    strA = locationMediaStory.a();
                }
                if (strA == null) {
                    strA = "";
                }
                m.f(b3.h.b(i33, new Object[]{strA, Integer.valueOf(i29), Integer.valueOf(i2)}, composerD, i16), str2, z8, z7, function17, function14, composerD, 0);
            } else {
                composerD.v(1344003623);
            }
            composerD.t();
            composerD.l();
            composerD.l();
            composerD.l();
            if (d.P()) {
                d.X();
            }
            i13 = i29;
            z3 = z4;
            function6 = function19;
            function8 = function11;
            function7 = function12;
        } else {
            composerD.r();
            function6 = function3;
            function7 = function4;
            function8 = function5;
            z3 = z2;
            i13 = i9;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: oz.i0
                public final Object invoke(Object obj2, Object obj3) {
                    return r0.o(z3, locationMediaStory, i, n0Var, i2, i13, function2, str, function0, function6, function7, function8, i4, i5, i6, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(LocationMediaStory locationMediaStory, int i) {
        Intrinsics.checkNotNullParameter(locationMediaStory, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(LocationMediaStory locationMediaStory, int i) {
        Intrinsics.checkNotNullParameter(locationMediaStory, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(boolean z, LocationMediaStory locationMediaStory, int i, n0 n0Var, int i2, int i3, Function2 function2, String str, Function0 function0, Function2 function3, Function2 function4, Function2 function5, int i4, int i5, int i6, Composer composer, int i7) {
        l(z, locationMediaStory, i, n0Var, i2, i3, function2, str, function0, function3, function4, function5, composer, k2.a(i4 | 1), k2.a(i5), i6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(LocationMediaStory locationMediaStory, int i) {
        Intrinsics.checkNotNullParameter(locationMediaStory, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(int i, int i2, Function2 function2, LocationMediaStory locationMediaStory, n0 n0Var, Function0 function0) {
        int i3 = i + 1;
        if (i3 <= i2) {
            function2.invoke(locationMediaStory, Integer.valueOf(i));
            NavigationController.navigate$default(n0Var, f0.r(i2, i3), (y1) null, (m2.a) null, 6, (Object) null);
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(int i, Function2 function2, LocationMediaStory locationMediaStory, n0 n0Var, int i2) {
        int i3 = i - 1;
        if (i3 > 0) {
            function2.invoke(locationMediaStory, Integer.valueOf(i));
            NavigationController.navigate$default(n0Var, f0.r(i2, i3), (y1) null, (m2.a) null, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(Function2 function2, LocationMediaStory locationMediaStory, int i) {
        function2.invoke(locationMediaStory, Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(e0 e0Var, LocationMediaStory locationMediaStory, String str, int i, int i2, b bVar, o1 o1Var, p0 p0Var, Ref.LongRef longRef, o1 o1Var2, o1 o1Var3, Function2 function2, o1 o1Var4, Function0 function0, Function0 function1, y.e eVar, Composer composer, int i3) {
        String strA;
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (d.P()) {
            d.Y(693971693, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStory.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MobileOrderMediaStoryScreen.kt:176)");
        }
        Modifier.a aVar = Modifier.a;
        Modifier modifierC = e0.c(e0Var, aVar, 1.0f, false, 2, (Object) null);
        u2.d0 d0VarA = b0.a(i.a.k(), y1.e.a.k(), composer, 0);
        int iHashCode = Long.hashCode(g.b(composer, 0));
        c0 c0VarI = composer.i();
        Modifier modifierE = androidx.compose.ui.c.e(composer, modifierC);
        w2.g.a aVar2 = w2.g.y0;
        Function0 function0A = aVar2.a();
        if (composer.E() == null) {
            g.d();
        }
        composer.n();
        if (composer.C()) {
            composer.V(function0A);
        } else {
            composer.j();
        }
        Composer composerA = q3.a(composer);
        q3.b(composerA, d0VarA, aVar2.e());
        q3.b(composerA, c0VarI, aVar2.g());
        Function2 function2B = aVar2.b();
        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
            composerA.I(Integer.valueOf(iHashCode));
            composerA.e(Integer.valueOf(iHashCode), function2B);
        }
        q3.b(composerA, modifierE, aVar2.f());
        f0 f0Var = f0.a;
        Modifier modifierA = f0Var.a(aVar, 2.0f, true);
        String strE = locationMediaStory.e();
        String strA2 = locationMediaStory.a();
        if (strA2 == null || strA2.length() == 0) {
            composer.v(969526687);
            strA = b3.h.a(j.mobile_order_media_story_image_default, composer, 0);
            composer.t();
        } else {
            composer.v(969670000);
            composer.t();
            strA = locationMediaStory.a();
        }
        w.e(modifierA, strE, strA, str, i, i2, bVar, o1Var, p0Var, longRef.element, o1Var2, o1Var3, function2, ((Boolean) o1Var4.getValue()).booleanValue(), function0, function1, composer, (b.m << 18) | 12582912, 54, 0);
        Modifier modifierC2 = e0.c(f0Var, aVar, 0.5f, false, 2, (Object) null);
        String strD = locationMediaStory.d();
        String strB = locationMediaStory.b();
        boolean zBooleanValue = ((Boolean) o1Var3.getValue()).booleanValue();
        int iC = n.c(locationMediaStory.c(), "E46C");
        if (iC < 0 || iC > 65535) {
            throw new IllegalArgumentException("Invalid Char code: " + iC);
        }
        p.c(modifierC2, strD, strB, zBooleanValue, String.valueOf((char) iC), composer, 0, 0);
        composer.l();
        if (d.P()) {
            d.X();
        }
        return Unit.INSTANCE;
    }
}

package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import c1.oa;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStory;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.core.theme.ThemeKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderPeptasiaCodesKt;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import d0.e2;
import d0.k1;
import j3.g3;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z0;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t2.t0;
import u8.l2;
import u8.v1;
import u8.y1;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a»\u0001\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00102\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00102\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u000f\u0010\u0016\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "accessibilityMode", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "durationInSeconds", "Lu8/n0;", "navController", MobileOrderMediaStoryNavigationKt.MEDIA_STORY_STEPS, MobileOrderMediaStoryNavigationKt.MEDIA_STORY_CURRENT_STEPS, "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorPlaceHolder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorText", "onFinished", "Lkotlin/Function2;", "onBackButtonPressed", "onPreviousStory", "onNextStory", "MobileOrderMediaStory", "(ZLcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;ILu8/n0;IILkotlin/jvm/functions/Function2;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;III)V", "MediaStoryScreenPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMobileOrderMediaStoryScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMediaStoryScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MobileOrderMediaStoryScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,268:1\n1282#2,6:269\n1282#2,6:275\n1282#2,6:281\n1282#2,6:287\n1282#2,6:293\n1282#2,3:306\n1285#2,3:310\n1282#2,6:313\n1282#2,6:319\n1282#2,6:325\n1282#2,6:331\n1282#2,6:411\n1282#2,6:417\n1282#2,6:424\n1282#2,6:430\n1282#2,6:474\n1282#2,6:533\n607#3:299\n604#3,6:300\n605#4:309\n70#5:337\n67#5,9:338\n70#5:436\n66#5,10:437\n77#5:524\n77#5:532\n80#6,6:347\n87#6,3:362\n90#6,2:371\n80#6,6:384\n87#6,3:399\n90#6,2:408\n80#6,6:447\n87#6,3:462\n90#6,2:471\n80#6,6:490\n87#6,3:505\n90#6,2:514\n94#6:519\n94#6:523\n94#6:527\n94#6:531\n80#6,6:549\n87#6,3:564\n90#6,2:573\n94#6:578\n391#7,9:353\n400#7:373\n391#7,9:390\n400#7:410\n391#7,9:453\n400#7:473\n391#7,9:496\n400#7,3:516\n401#7,2:521\n401#7,2:525\n401#7,2:529\n391#7,9:555\n400#7,3:575\n4360#8,6:365\n4360#8,6:402\n4360#8,6:465\n4360#8,6:508\n4360#8,6:567\n87#9:374\n84#9,9:375\n87#9:480\n84#9,9:481\n94#9:520\n94#9:528\n87#9:539\n84#9,9:540\n94#9:579\n113#10:423\n*S KotlinDebug\n*F\n+ 1 MobileOrderMediaStoryScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MobileOrderMediaStoryScreenKt\n*L\n59#1:269,6\n60#1:275,6\n61#1:281,6\n63#1:287,6\n64#1:293,6\n65#1:306,3\n65#1:310,3\n66#1:313,6\n67#1:319,6\n71#1:325,6\n85#1:331,6\n140#1:411,6\n147#1:417,6\n160#1:424,6\n164#1:430,6\n170#1:474,6\n259#1:533,6\n65#1:299\n65#1:300,6\n65#1:309\n97#1:337\n97#1:338,9\n168#1:436\n168#1:437,10\n168#1:524\n97#1:532\n97#1:347,6\n97#1:362,3\n97#1:371,2\n102#1:384,6\n102#1:399,3\n102#1:408,2\n168#1:447,6\n168#1:462,3\n168#1:471,2\n169#1:490,6\n169#1:505,3\n169#1:514,2\n169#1:519\n168#1:523\n102#1:527\n97#1:531\n177#1:549,6\n177#1:564,3\n177#1:573,2\n177#1:578\n97#1:353,9\n97#1:373\n102#1:390,9\n102#1:410\n168#1:453,9\n168#1:473\n169#1:496,9\n169#1:516,3\n168#1:521,2\n102#1:525,2\n97#1:529,2\n177#1:555,9\n177#1:575,3\n97#1:365,6\n102#1:402,6\n168#1:465,6\n169#1:508,6\n177#1:567,6\n102#1:374\n102#1:375,9\n169#1:480\n169#1:481,9\n169#1:520\n102#1:528\n177#1:539\n177#1:540,9\n177#1:579\n158#1:423\n*E\n"})
public final class MobileOrderMediaStoryScreenKt {
    public static final void MediaStoryScreenPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(797159943);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(797159943, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryScreenPreview (MobileOrderMediaStoryScreen.kt:245)");
            }
            v1 v1VarA = w8.u.a(new l2[0], mVarA, 0);
            LocationMediaStory locationMediaStory = new LocationMediaStory("This is the title", (String) null, "https://cdn1.parksmedia.wdprapps.disney.com/resize/mwImage/1/720/405/75/dam/wdpro-assets/dlr/things-to-do/dining/disney-california-adventure/food-and-wine-festival-marketplaces/2018/festival-marketplaces-FW-the-brewhouse-hollywood-lounge-backlot-michelada-16x9.jpg?1661363571387", "Hollywood Lounge", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, 2, (DefaultConstructorMarker) null);
            Function2<n1.m, Integer, Unit> lambda$1545464179$opp_dine_ui_release = ComposableSingletons$MobileOrderMediaStoryScreenKt.INSTANCE.getLambda$1545464179$opp_dine_ui_release();
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.i0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            MobileOrderMediaStory(false, locationMediaStory, 5, v1VarA, 1, 1, lambda$1545464179$opp_dine_ui_release, "Error", (Function0) objN, null, null, null, mVarA, (LocationMediaStory.$stable << 3) | 115040640, 0, 3585);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.j0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderMediaStoryScreenKt.MediaStoryScreenPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaStoryScreenPreview$lambda$1(int i, n1.m mVar, int i2) {
        MediaStoryScreenPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MobileOrderMediaStory(boolean z, @NotNull final LocationMediaStory locationMediaStory, final int i, @NotNull final u8.n0 n0Var, final int i2, int i3, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function2, @NotNull final String str, @NotNull final Function0<Unit> function0, @Nullable Function2<? super LocationMediaStory, ? super Integer, Unit> function3, @Nullable Function2<? super LocationMediaStory, ? super Integer, Unit> function4, @Nullable Function2<? super LocationMediaStory, ? super Integer, Unit> function5, @Nullable n1.m mVar, final int i4, final int i5, final int i6) {
        boolean z2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        final Function2<? super LocationMediaStory, ? super Integer, Unit> function6;
        final Function2<? super LocationMediaStory, ? super Integer, Unit> function7;
        final Function2<? super LocationMediaStory, ? super Integer, Unit> function8;
        final boolean z3;
        final int i12;
        Function2<? super LocationMediaStory, ? super Integer, Unit> function9;
        Function2<? super LocationMediaStory, ? super Integer, Unit> function10;
        final Function2<? super LocationMediaStory, ? super Integer, Unit> function11;
        int i13;
        Object obj;
        final int i14;
        Function2<? super LocationMediaStory, ? super Integer, Unit> function12;
        Function0 function1;
        final Function2<? super LocationMediaStory, ? super Integer, Unit> function13;
        int i15;
        String strA;
        final LocationMediaStory locationMediaStory2 = locationMediaStory;
        final u8.n0 n0Var2 = n0Var;
        Intrinsics.checkNotNullParameter(locationMediaStory2, "model");
        Intrinsics.checkNotNullParameter(n0Var2, "navController");
        Intrinsics.checkNotNullParameter(function2, "errorPlaceHolder");
        Intrinsics.checkNotNullParameter(str, "errorText");
        Intrinsics.checkNotNullParameter(function0, "onFinished");
        n1.m mVarA = mVar.A(1518787261);
        int i16 = i6 & 1;
        if (i16 != 0) {
            i7 = i4 | 6;
            z2 = z;
        } else if ((i4 & 6) == 0) {
            z2 = z;
            i7 = (mVarA.t(z2) ? 4 : 2) | i4;
        } else {
            z2 = z;
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= (i4 & 64) == 0 ? mVarA.changed(locationMediaStory2) : mVarA.P(locationMediaStory2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i8 = i;
            i7 |= mVarA.w(i8) ? 256 : 128;
        } else {
            i8 = i;
        }
        if ((i4 & 3072) == 0) {
            i7 |= mVarA.P(n0Var2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i7 |= mVarA.w(i2) ? 16384 : 8192;
        }
        int i17 = i6 & 32;
        if (i17 != 0) {
            i7 |= 196608;
            i9 = i3;
        } else {
            i9 = i3;
            if ((i4 & 196608) == 0) {
                i7 |= mVarA.w(i9) ? 131072 : 65536;
            }
        }
        if ((i4 & 1572864) == 0) {
            i7 |= mVarA.P(function2) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i7 |= mVarA.changed(str) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i7 |= mVarA.P(function0) ? 67108864 : 33554432;
        }
        int i18 = i6 & 512;
        if (i18 != 0) {
            i7 |= 805306368;
        } else if ((i4 & 805306368) == 0) {
            i7 |= mVarA.P(function3) ? 536870912 : 268435456;
        }
        int i19 = i6 & 1024;
        if (i19 != 0) {
            i10 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i10 = i5 | (mVarA.P(function4) ? 4 : 2);
        } else {
            i10 = i5;
        }
        int i20 = i6 & 2048;
        if (i20 != 0) {
            i20 = i20;
            i11 = i10 | 48;
        } else {
            if ((i5 & 48) == 0) {
                i10 |= mVarA.P(function5) ? 32 : 16;
            }
            i11 = i10;
        }
        if (mVarA.e(((i7 & 306783379) == 306783378 && (i11 & 19) == 18) ? false : true, i7 & 1)) {
            boolean z4 = i16 != 0 ? false : z2;
            int i21 = i17 != 0 ? 1 : i9;
            if (i18 != 0) {
                Object objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.g0
                        public final Object invoke(Object obj2, Object obj3) {
                            return MobileOrderMediaStoryScreenKt.MobileOrderMediaStory$lambda$0$0((LocationMediaStory) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    mVarA.G(objN);
                }
                function9 = (Function2) objN;
            } else {
                function9 = function3;
            }
            if (i19 != 0) {
                Object objN2 = mVarA.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.l0
                        public final Object invoke(Object obj2, Object obj3) {
                            return MobileOrderMediaStoryScreenKt.MobileOrderMediaStory$lambda$1$0((LocationMediaStory) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    mVarA.G(objN2);
                }
                function10 = (Function2) objN2;
            } else {
                function10 = function4;
            }
            if (i20 != 0) {
                Object objN3 = mVarA.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.m0
                        public final Object invoke(Object obj2, Object obj3) {
                            return MobileOrderMediaStoryScreenKt.MobileOrderMediaStory$lambda$2$0((LocationMediaStory) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    mVarA.G(objN3);
                }
                function11 = (Function2) objN3;
            } else {
                function11 = function5;
            }
            if (n1.w.P()) {
                n1.w.Y(1518787261, i7, i11, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStory (MobileOrderMediaStoryScreen.kt:61)");
            }
            Object objN4 = mVarA.N();
            n1.m.a aVar = n1.m.a;
            int i22 = i21;
            if (objN4 == aVar.a()) {
                objN4 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(objN4);
            }
            final b2 b2Var = (b2) objN4;
            Object objN5 = mVarA.N();
            if (objN5 == aVar.a()) {
                objN5 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(objN5);
            }
            final b2 b2Var2 = (b2) objN5;
            Object objN6 = mVarA.N();
            if (objN6 == aVar.a()) {
                objN6 = z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN6);
            }
            final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN6;
            Object objN7 = mVarA.N();
            int i23 = i11;
            if (objN7 == aVar.a()) {
                i13 = 2;
                objN7 = a0.c.b(0.0f, 0.0f, 2, (Object) null);
                mVarA.G(objN7);
            } else {
                i13 = 2;
            }
            final a0.b bVar = (a0.b) objN7;
            Object objN8 = mVarA.N();
            if (objN8 == aVar.a()) {
                objN8 = j4.i(Float.valueOf(0.0f), (i4) null, i13, (Object) null);
                mVarA.G(objN8);
            }
            final b2 b2Var3 = (b2) objN8;
            final Ref.LongRef longRef = new Ref.LongRef();
            int i24 = i7 & 458752;
            int i25 = 57344 & i7;
            int i26 = i7 & 112;
            boolean zP = (i24 == 131072) | (i25 == 16384) | ((i23 & 112) == 32) | (i26 == 32 || ((i7 & 64) != 0 && mVarA.P(locationMediaStory2))) | mVarA.P(n0Var2) | ((i7 & 234881024) == 67108864);
            Object objN9 = mVarA.N();
            if (zP || objN9 == aVar.a()) {
                i14 = i22;
                obj = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.n0
                    public final Object invoke() {
                        return MobileOrderMediaStoryScreenKt.MobileOrderMediaStory$lambda$7$0(i14, i2, function11, locationMediaStory2, n0Var2, function0);
                    }
                };
                locationMediaStory2 = locationMediaStory2;
                n0Var2 = n0Var2;
                mVarA.G(obj);
            } else {
                obj = objN9;
                i14 = i22;
            }
            final Function0 function14 = (Function0) obj;
            boolean zP2 = (i24 == 131072) | ((i23 & 14) == 4) | (i26 == 32 || ((i7 & 64) != 0 && mVarA.P(locationMediaStory2))) | mVarA.P(n0Var2) | (i25 == 16384);
            Object objN10 = mVarA.N();
            if (zP2 || objN10 == aVar.a()) {
                final LocationMediaStory locationMediaStory3 = locationMediaStory2;
                final Function2<? super LocationMediaStory, ? super Integer, Unit> function15 = function10;
                Function0 function16 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.o0
                    public final Object invoke() {
                        return MobileOrderMediaStoryScreenKt.MobileOrderMediaStory$lambda$8$0(i14, function15, locationMediaStory3, n0Var2, i2);
                    }
                };
                function12 = function15;
                mVarA.G(function16);
                objN10 = function16;
            } else {
                function12 = function10;
            }
            final Function0 function17 = (Function0) objN10;
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarD = i3.d(i3.h(aVar2, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
            b2.e.a aVar3 = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar3.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarD);
            z2.g.a aVar4 = z2.g.k0;
            Function0 function0A = aVar4.a();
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
            final int i27 = i14;
            z4.b(mVarA2, d0VarI, aVar4.e());
            z4.b(mVarA2, i0VarF, aVar4.g());
            Function2 function2B = aVar4.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar4.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            b2.e.b bVarG = aVar3.g();
            androidx.compose.ui.e eVarC = t0.c(androidx.compose.foundation.h.d(aVar2, ThemeKt.getMediaStoryBackground(), (x1) null, 2, (Object) null), Unit.INSTANCE, new PointerInputEventHandler() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryScreenKt$MobileOrderMediaStory$4$1

                /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryScreenKt$MobileOrderMediaStory$4$1$1, reason: invalid class name */
                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ld0/k1;", "Lh2/e;", "it", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Ld0/k1;Lh2/e;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
                @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryScreenKt$MobileOrderMediaStory$4$1$1", f = "MobileOrderMediaStoryScreen.kt", i = {0, 0, 0}, l = {116}, m = "invokeSuspend", n = {"$this$detectTapGestures", "it", "pressStartTime"}, s = {"L$0", "J$0", "J$1"}, v = 1)
                @SourceDebugExtension({"SMAP\nMobileOrderMediaStoryScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMediaStoryScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MobileOrderMediaStoryScreenKt$MobileOrderMediaStory$4$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,268:1\n65#2:269\n60#3:270\n22#4:271\n*S KotlinDebug\n*F\n+ 1 MobileOrderMediaStoryScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MobileOrderMediaStoryScreenKt$MobileOrderMediaStory$4$1$1\n*L\n121#1:269\n121#1:270\n121#1:271\n*E\n"})
                static final class AnonymousClass1 extends SuspendLambda implements Function3<k1, h2.e, Continuation<? super Unit>, Object> {
                    final /* synthetic */ Ref.LongRef $dragTapTime;
                    final /* synthetic */ Function0<Unit> $goToNextScreen;
                    final /* synthetic */ Function0<Unit> $goToPreviousScreen;
                    final /* synthetic */ b2<Boolean> $isProgressPaused;
                    final /* synthetic */ int $maxWidth;
                    final /* synthetic */ b2<Boolean> $touchEvent;
                    /* synthetic */ long J$0;
                    long J$1;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(b2<Boolean> b2Var, b2<Boolean> b2Var2, Ref.LongRef longRef, int i, Function0<Unit> function0, Function0<Unit> function1, Continuation<? super AnonymousClass1> continuation) {
                        super(3, continuation);
                        this.$isProgressPaused = b2Var;
                        this.$touchEvent = b2Var2;
                        this.$dragTapTime = longRef;
                        this.$maxWidth = i;
                        this.$goToNextScreen = function0;
                        this.$goToPreviousScreen = function1;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m187invoked4ec7I((k1) obj, ((h2.e) obj2).t(), (Continuation) obj3);
                    }

                    /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
                    public final Object m187invoked4ec7I(k1 k1Var, long j, Continuation<? super Unit> continuation) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$isProgressPaused, this.$touchEvent, this.$dragTapTime, this.$maxWidth, this.$goToNextScreen, this.$goToPreviousScreen, continuation);
                        anonymousClass1.L$0 = k1Var;
                        anonymousClass1.J$0 = j;
                        return anonymousClass1.invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object obj) {
                        long j;
                        k1 k1Var = (k1) this.L$0;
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
                            if (k1Var.u1(this) == coroutine_suspended) {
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

                public final Object invoke(t2.j0 j0Var, Continuation<? super Unit> continuation) {
                    Object objK = e2.k(j0Var, (Function1) null, (Function1) null, new AnonymousClass1(b2Var, b2Var2, longRef, (int) (j0Var.a() >> 32), function14, function17, null), (Function1) null, continuation, 11, (Object) null);
                    return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
                }
            });
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), bVarG, mVarA, 48);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarC);
            Function0 function0A2 = aVar4.a();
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
            z4.b(mVarA3, d0VarA, aVar4.e());
            z4.b(mVarA3, i0VarF2, aVar4.g());
            Function2 function2B2 = aVar4.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar4.f());
            final androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            int i28 = z4 ? 0 : i8;
            boolean zBooleanValue = ((Boolean) b2Var.getValue()).booleanValue();
            if (z4) {
                mVarA.s(-487773353);
                Object objN11 = mVarA.N();
                if (objN11 == aVar.a()) {
                    objN11 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.p0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN11);
                }
                function1 = (Function0) objN11;
                mVarA.q();
            } else {
                mVarA.s(-487725365);
                mVarA.q();
                function1 = function14;
            }
            androidx.compose.ui.graphics.i0.a aVar5 = androidx.compose.ui.graphics.i0.b;
            int i29 = i7 >> 12;
            Function2<? super LocationMediaStory, ? super Integer, Unit> function18 = function9;
            com.disney.wdpro.fnb.commons.compose.ui.components.location.n0.b(i2, i27, i28, zBooleanValue, aVar5.k(), androidx.compose.ui.graphics.k0.d(4286877090L), function1, mVarA, (i29 & 112) | (i29 & 14) | 221184);
            Object objN12 = mVarA.N();
            if (objN12 == aVar.a()) {
                objN12 = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                mVarA.G(objN12);
            }
            final b2 b2Var4 = (b2) objN12;
            final String strA2 = e3.h.a(R.string.mobile_order_media_story_back_button, mVarA, 0);
            n3.e0 e0VarB = n3.e0.b.b();
            String strValueOf = String.valueOf((char) (((Boolean) b2Var4.getValue()).booleanValue() ? MobileOrderPeptasiaCodesKt.LEFT_ARROW : 58174));
            g3 g3VarA = xp.b.a();
            long jI = x3.w.i(19);
            long jK = aVar5.k();
            float f = 16;
            androidx.compose.ui.e eVarB = g0Var.b(p2.r(aVar2, x3.h.h(f), 0.0f, 0.0f, x3.h.h(f), 6, (Object) null), aVar3.k());
            boolean z5 = ((i7 & 1879048192) == 536870912) | (i26 == 32 || ((i7 & 64) != 0 && mVarA.P(locationMediaStory))) | (i24 == 131072);
            Object objN13 = mVarA.N();
            if (z5 || objN13 == aVar.a()) {
                function13 = function18;
                objN13 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.q0
                    public final Object invoke() {
                        return MobileOrderMediaStoryScreenKt.MobileOrderMediaStory$lambda$9$0$2$0(function13, locationMediaStory, i27);
                    }
                };
                mVarA.G(objN13);
            } else {
                function13 = function18;
            }
            androidx.compose.ui.e eVarA = androidx.compose.ui.focus.g.a(androidx.compose.foundation.z.j(eVarB, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN13, 15, (Object) null));
            boolean zChanged = mVarA.changed(strA2);
            Object objN14 = mVarA.N();
            if (zChanged || objN14 == aVar.a()) {
                objN14 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.r0
                    public final Object invoke(Object obj2) {
                        return MobileOrderMediaStoryScreenKt.MobileOrderMediaStory$lambda$9$0$3$0(strA2, (g3.g0) obj2);
                    }
                };
                mVarA.G(objN14);
            }
            Function2<? super LocationMediaStory, ? super Integer, Unit> function19 = function13;
            oa.l(strValueOf, g3.u.f(eVarA, false, (Function1) objN14, 1, (Object) null), jK, jI, (n3.z) null, e0VarB, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarA, mVarA, 200064, 0, 65488);
            x2.d0 d0VarI2 = androidx.compose.foundation.layout.q.i(aVar3.o(), false);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, aVar2);
            Function0 function0A3 = aVar4.a();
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
            z4.b(mVarA4, d0VarI2, aVar4.e());
            z4.b(mVarA4, i0VarF3, aVar4.g());
            Function2 function2B3 = aVar4.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar4.f());
            Object objN15 = mVarA.N();
            if (objN15 == aVar.a()) {
                objN15 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.s0
                    public final Object invoke(Object obj2) {
                        return MobileOrderMediaStoryScreenKt.MobileOrderMediaStory$lambda$9$0$4$0$0((g3.g0) obj2);
                    }
                };
                mVarA.G(objN15);
            }
            androidx.compose.ui.e eVarC2 = g3.u.c(aVar2, (Function1) objN15);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar3.k(), mVarA, 0);
            int iHashCode4 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF4 = mVarA.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA, eVarC2);
            Function0 function0A4 = aVar4.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A4);
            } else {
                mVarA.g();
            }
            n1.m mVarA5 = z4.a(mVarA);
            z4.b(mVarA5, d0VarA2, aVar4.e());
            z4.b(mVarA5, i0VarF4, aVar4.g());
            Function2 function2B4 = aVar4.b();
            if (mVarA5.z() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iHashCode4))) {
                mVarA5.G(Integer.valueOf(iHashCode4));
                mVarA5.c(Integer.valueOf(iHashCode4), function2B4);
            }
            z4.b(mVarA5, eVarE4, aVar4.f());
            boolean z6 = true;
            z.d.e(g0Var, true, (androidx.compose.ui.e) null, androidx.compose.animation.f.B((a0.h0) null, (Function1) null, 3, (Object) null), androidx.compose.animation.f.G((a0.h0) null, (Function1) null, 3, (Object) null), (String) null, v1.v.e(693971693, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.h0
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return MobileOrderMediaStoryScreenKt.MobileOrderMediaStory$lambda$9$0$4$1$0(g0Var, locationMediaStory, str, i27, i2, bVar, b2Var3, p0Var, longRef, b2Var, b2Var4, function2, b2Var2, function17, function14, (z.e) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }, mVarA, 54), mVarA, 1600566, 18);
            mVarA = mVarA;
            mVarA.i();
            if (z4) {
                mVarA.s(1353295780);
                boolean z7 = i27 == i2;
                boolean z8 = i27 == 1;
                String str2 = locationMediaStory.d() + ", " + locationMediaStory.b();
                int i31 = R.string.mobile_order_media_story_count_images;
                String strA3 = locationMediaStory.a();
                if (strA3 != null && strA3.length() != 0) {
                    z6 = false;
                }
                if (z6) {
                    mVarA.s(1353737251);
                    i15 = 0;
                    strA = e3.h.a(R.string.mobile_order_media_story_image_default, mVarA, 0);
                    mVarA.q();
                } else {
                    i15 = 0;
                    mVarA.s(1353872628);
                    mVarA.q();
                    strA = locationMediaStory.a();
                }
                if (strA == null) {
                    strA = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                MediaStoryAccessibilityNavigationKt.MediaStoryAccessibilityNavigation(e3.h.b(i31, new Object[]{strA, Integer.valueOf(i27), Integer.valueOf(i2)}, mVarA, i15), str2, z8, z7, function17, function14, mVarA, 0);
            } else {
                mVarA.s(1344003623);
            }
            mVarA.q();
            mVarA.i();
            mVarA.i();
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            i12 = i27;
            z3 = z4;
            function6 = function19;
            function8 = function11;
            function7 = function12;
        } else {
            mVarA.n();
            function6 = function3;
            function7 = function4;
            function8 = function5;
            z3 = z2;
            i12 = i9;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.k0
                public final Object invoke(Object obj2, Object obj3) {
                    return MobileOrderMediaStoryScreenKt.MobileOrderMediaStory$lambda$10(z3, locationMediaStory, i, n0Var, i2, i12, function2, str, function0, function6, function7, function8, i4, i5, i6, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStory$lambda$0$0(LocationMediaStory locationMediaStory, int i) {
        Intrinsics.checkNotNullParameter(locationMediaStory, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStory$lambda$1$0(LocationMediaStory locationMediaStory, int i) {
        Intrinsics.checkNotNullParameter(locationMediaStory, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStory$lambda$10(boolean z, LocationMediaStory locationMediaStory, int i, u8.n0 n0Var, int i2, int i3, Function2 function2, String str, Function0 function0, Function2 function3, Function2 function4, Function2 function5, int i4, int i5, int i6, n1.m mVar, int i7) {
        MobileOrderMediaStory(z, locationMediaStory, i, n0Var, i2, i3, function2, str, function0, function3, function4, function5, mVar, b3.a(i4 | 1), b3.a(i5), i6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStory$lambda$2$0(LocationMediaStory locationMediaStory, int i) {
        Intrinsics.checkNotNullParameter(locationMediaStory, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStory$lambda$7$0(int i, int i2, Function2 function2, LocationMediaStory locationMediaStory, u8.n0 n0Var, Function0 function0) {
        int i3 = i + 1;
        if (i3 <= i2) {
            function2.invoke(locationMediaStory, Integer.valueOf(i));
            NavigationController.navigate$default(n0Var, MobileOrderMediaStoryNavigationKt.buildMediaStoryNextDestination(i2, i3), (y1) null, (l2.a) null, 6, (Object) null);
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStory$lambda$8$0(int i, Function2 function2, LocationMediaStory locationMediaStory, u8.n0 n0Var, int i2) {
        int i3 = i - 1;
        if (i3 > 0) {
            function2.invoke(locationMediaStory, Integer.valueOf(i));
            NavigationController.navigate$default(n0Var, MobileOrderMediaStoryNavigationKt.buildMediaStoryNextDestination(i2, i3), (y1) null, (l2.a) null, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStory$lambda$9$0$2$0(Function2 function2, LocationMediaStory locationMediaStory, int i) {
        function2.invoke(locationMediaStory, Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStory$lambda$9$0$3$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStory$lambda$9$0$4$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStory$lambda$9$0$4$1$0(androidx.compose.foundation.layout.f0 f0Var, LocationMediaStory locationMediaStory, String str, int i, int i2, a0.b bVar, b2 b2Var, kotlinx.coroutines.p0 p0Var, Ref.LongRef longRef, b2 b2Var2, b2 b2Var3, Function2 function2, b2 b2Var4, Function0 function0, Function0 function1, z.e eVar, n1.m mVar, int i3) {
        String strA;
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (n1.w.P()) {
            n1.w.Y(693971693, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStory.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MobileOrderMediaStoryScreen.kt:176)");
        }
        androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
        androidx.compose.ui.e eVarC = androidx.compose.foundation.layout.f0.c(f0Var, aVar, 1.0f, false, 2, (Object) null);
        x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
        int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
        n1.i0 i0VarF = mVar.f();
        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarC);
        z2.g.a aVar2 = z2.g.k0;
        Function0 function0A = aVar2.a();
        if (mVar.B() == null) {
            n1.h.d();
        }
        mVar.k();
        if (mVar.z()) {
            mVar.T(function0A);
        } else {
            mVar.g();
        }
        n1.m mVarA = z4.a(mVar);
        z4.b(mVarA, d0VarA, aVar2.e());
        z4.b(mVarA, i0VarF, aVar2.g());
        Function2 function2B = aVar2.b();
        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
            mVarA.G(Integer.valueOf(iHashCode));
            mVarA.c(Integer.valueOf(iHashCode), function2B);
        }
        z4.b(mVarA, eVarE, aVar2.f());
        androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
        androidx.compose.ui.e eVarA = g0Var.a(aVar, 2.0f, true);
        String strE = locationMediaStory.e();
        String strA2 = locationMediaStory.a();
        if (strA2 == null || strA2.length() == 0) {
            mVar.s(969526687);
            strA = e3.h.a(R.string.mobile_order_media_story_image_default, mVar, 0);
            mVar.q();
        } else {
            mVar.s(969670000);
            mVar.q();
            strA = locationMediaStory.a();
        }
        MediaStoryImageKt.MediaStoryImage(eVarA, strE, strA, str, i, i2, bVar, b2Var, p0Var, longRef.element, b2Var2, b2Var3, function2, ((Boolean) b2Var4.getValue()).booleanValue(), function0, function1, mVar, (a0.b.o << 18) | 12582912, 54, 0);
        androidx.compose.ui.e eVarC2 = androidx.compose.foundation.layout.f0.c(g0Var, aVar, 0.5f, false, 2, (Object) null);
        String strD = locationMediaStory.d();
        String strB = locationMediaStory.b();
        boolean zBooleanValue = ((Boolean) b2Var3.getValue()).booleanValue();
        int iN = com.disney.wdpro.fnb.commons.util.y.n(locationMediaStory.c(), MobileOrderPeptasiaCodesKt.MAP_PIN);
        if (iN < 0 || iN > 65535) {
            throw new IllegalArgumentException("Invalid Char code: " + iN);
        }
        MediaStoryBottomDescriptionKt.MediaStoryBottomDescription(eVarC2, strD, strB, zBooleanValue, String.valueOf((char) iN), mVar, 0, 0);
        mVar.i();
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }
}

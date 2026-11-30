package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeDetailCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeRange;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButtonKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBannerKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextFieldKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBarKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.TimeSlotButtonKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.LocalViewModelFactoryKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.ArrivalTimeScreenState;
import com.disney.wdpro.eservices_ui.olci.ui.theme.OlciDimens;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import com.disney.wdpro.eservices_ui.olci.viewmodels.ArrivalTimeViewModel;
import i1.gf;
import i1.jb;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aG\u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a;\u0010\u0016\u001a\u00020\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\tH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ArrivalTimeViewModel;", "arrivalTimeViewModel", "Lkotlin/Function0;", "", "onBack", "CheckInArrivalTimeRoute", "(Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ArrivalTimeViewModel;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ArrivalTimeScreenState;", "state", "Lkotlin/Function1;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;", "onTimeSlotSelected", "onSaveClick", "CheckInArrivalTimeScreen", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ArrivalTimeScreenState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "", "informationalText", "HeaderSection", "(Ljava/lang/String;Ln1/m;I)V", "", "timeSlots", "selectedTimeSlot", "TimeSlotGrid", "(Ljava/util/List;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "CheckInArrivalTimeScreenPreview", "(Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInArrivalTimeScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInArrivalTimeScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInArrivalTimeScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 13 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 16 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n*L\n1#1,272:1\n75#2:273\n68#3:274\n57#3,10:275\n1282#4,6:285\n1282#4,6:291\n1282#4,6:422\n1282#4,3:449\n1285#4,3:453\n1282#4,6:456\n70#5:297\n68#5,8:298\n77#5:336\n80#6,6:306\n87#6,3:321\n90#6,2:330\n94#6:335\n80#6,6:356\n87#6,3:371\n90#6,2:380\n80#6,6:394\n87#6,3:409\n90#6,2:418\n94#6:431\n94#6:437\n80#6,6:472\n87#6,3:487\n90#6,2:496\n94#6:506\n391#7,9:312\n400#7,3:332\n391#7,9:362\n400#7:382\n391#7,9:400\n400#7:420\n401#7,2:429\n401#7,2:435\n391#7,9:478\n400#7:498\n401#7,2:504\n4360#8,6:324\n4360#8,6:374\n4360#8,6:412\n4360#8,6:490\n1574#9:337\n1394#9,6:338\n113#10:344\n113#10:345\n113#10:384\n113#10:433\n113#10:440\n113#10:441\n113#10:499\n113#10:500\n113#10:501\n113#10:502\n113#10:503\n87#11:346\n84#11,9:347\n94#11:438\n87#11:462\n84#11,9:463\n94#11:507\n1869#12:383\n1869#12:421\n1870#12:428\n1870#12:434\n99#13:385\n97#13,8:386\n106#13:432\n85#14:439\n607#15:442\n604#15,6:443\n605#16:452\n*S KotlinDebug\n*F\n+ 1 CheckInArrivalTimeScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInArrivalTimeScreenKt\n*L\n62#1:273\n62#1:274\n62#1:275,10\n70#1:285,6\n71#1:291,6\n208#1:422,6\n116#1:449,3\n116#1:453,3\n118#1:456,6\n84#1:297\n84#1:298,8\n84#1:336\n84#1:306,6\n84#1:321,3\n84#1:330,2\n84#1:335\n190#1:356,6\n190#1:371,3\n190#1:380,2\n200#1:394,6\n200#1:409,3\n200#1:418,2\n200#1:431\n190#1:437\n124#1:472,6\n124#1:487,3\n124#1:496,2\n124#1:506\n84#1:312,9\n84#1:332,3\n190#1:362,9\n190#1:382\n200#1:400,9\n200#1:420\n200#1:429,2\n190#1:435,2\n124#1:478,9\n124#1:498\n124#1:504,2\n84#1:324,6\n190#1:374,6\n200#1:412,6\n124#1:490,6\n167#1:337\n168#1:338,6\n180#1:344\n191#1:345\n202#1:384\n216#1:433\n109#1:440\n110#1:441\n135#1:499\n139#1:500\n142#1:501\n155#1:502\n158#1:503\n190#1:346\n190#1:347,9\n190#1:438\n124#1:462\n124#1:463,9\n124#1:507\n199#1:383\n204#1:421\n204#1:428\n199#1:434\n200#1:385\n200#1:386,8\n200#1:432\n65#1:439\n116#1:442\n116#1:443,6\n116#1:452\n*E\n"})
public final class CheckInArrivalTimeScreenKt {
    public static final void CheckInArrivalTimeRoute(@Nullable ArrivalTimeViewModel arrivalTimeViewModel, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        ArrivalTimeViewModel arrivalTimeViewModel2;
        int i3;
        final ArrivalTimeViewModel arrivalTimeViewModel3;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        n1.m mVarA = mVar.A(1223331054);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                arrivalTimeViewModel2 = arrivalTimeViewModel;
                int i4 = mVarA.P(arrivalTimeViewModel2) ? 4 : 2;
                i3 = i4 | i;
            } else {
                arrivalTimeViewModel2 = arrivalTimeViewModel;
            }
            i3 = i4 | i;
        } else {
            arrivalTimeViewModel2 = arrivalTimeViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            } else if ((i2 & 1) != 0) {
                androidx.lifecycle.u1.c cVar = (androidx.lifecycle.u1.c) mVarA.l(LocalViewModelFactoryKt.getLocalOlciViewModelFactory());
                androidx.lifecycle.s sVarC = a6.b.a.c(mVarA, 6);
                if (sVarC == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.r1 r1VarC = a6.d.c(Reflection.getOrCreateKotlinClass(ArrivalTimeViewModel.class), sVarC, (String) null, cVar, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 0, 0);
                mVarA = mVarA;
                arrivalTimeViewModel2 = (ArrivalTimeViewModel) r1VarC;
                i3 &= -15;
            }
            arrivalTimeViewModel3 = arrivalTimeViewModel2;
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(1223331054, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInArrivalTimeRoute (CheckInArrivalTimeScreen.kt:63)");
            }
            ArrivalTimeScreenState arrivalTimeScreenStateCheckInArrivalTimeRoute$lambda$0 = CheckInArrivalTimeRoute$lambda$0(w5.a.a(arrivalTimeViewModel3.getUiState(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7));
            boolean zP = mVarA.P(arrivalTimeViewModel3);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new CheckInArrivalTimeScreenKt$CheckInArrivalTimeRoute$1$1(arrivalTimeViewModel3);
                mVarA.G(objN);
            }
            Function1 function1 = (KFunction) objN;
            int i5 = i3 & 112;
            boolean zP2 = mVarA.P(arrivalTimeViewModel3) | (i5 == 32);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.x0
                    public final Object invoke() {
                        return CheckInArrivalTimeScreenKt.CheckInArrivalTimeRoute$lambda$2$0(arrivalTimeViewModel3, function0);
                    }
                };
                mVarA.G(objN2);
            }
            CheckInArrivalTimeScreen(arrivalTimeScreenStateCheckInArrivalTimeRoute$lambda$0, function0, function1, (Function0) objN2, mVarA, i5);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            arrivalTimeViewModel3 = arrivalTimeViewModel2;
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.y0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInArrivalTimeScreenKt.CheckInArrivalTimeRoute$lambda$3(arrivalTimeViewModel3, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ArrivalTimeScreenState CheckInArrivalTimeRoute$lambda$0(n1.v4<ArrivalTimeScreenState> v4Var) {
        return (ArrivalTimeScreenState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInArrivalTimeRoute$lambda$2$0(ArrivalTimeViewModel arrivalTimeViewModel, Function0 function0) {
        arrivalTimeViewModel.onSaveClick(function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInArrivalTimeRoute$lambda$3(ArrivalTimeViewModel arrivalTimeViewModel, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        CheckInArrivalTimeRoute(arrivalTimeViewModel, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void CheckInArrivalTimeScreen(@NotNull final ArrivalTimeScreenState arrivalTimeScreenState, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super ArrivalTimeRange, Unit> function1, @NotNull final Function0<Unit> function2, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(arrivalTimeScreenState, "state");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onTimeSlotSelected");
        Intrinsics.checkNotNullParameter(function2, "onSaveClick");
        n1.m mVarA = mVar.A(-215618345);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(arrivalTimeScreenState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-215618345, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInArrivalTimeScreen (CheckInArrivalTimeScreen.kt:81)");
            }
            if (arrivalTimeScreenState.isLoading()) {
                mVarA.s(1785159431);
                androidx.compose.ui.e eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
                x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.e(), false);
                int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF = mVarA.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
                z2.g.a aVar = z2.g.k0;
                Function0 function0A = aVar.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A);
                } else {
                    mVarA.g();
                }
                n1.m mVarA2 = n1.z4.a(mVarA);
                n1.z4.b(mVarA2, d0VarI, aVar.e());
                n1.z4.b(mVarA2, i0VarF, aVar.g());
                Function2 function2B = aVar.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                    mVarA2.G(Integer.valueOf(iHashCode));
                    mVarA2.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA2, eVarE, aVar.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                i1.va.k((androidx.compose.ui.e) null, 0L, ResortKeyFragment.ALPHA_INVISIBLE, 0L, 0, ResortKeyFragment.ALPHA_INVISIBLE, mVarA, 0, 63);
                mVarA.i();
                mVarA.q();
            } else {
                if (arrivalTimeScreenState.getStaticData() != null) {
                    mVarA.s(1785419893);
                    jb.f((androidx.compose.ui.e) null, v1.v.e(-1379719393, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.a1
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInArrivalTimeScreenKt.CheckInArrivalTimeScreen$lambda$1(arrivalTimeScreenState, function0, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), v1.v.e(-94656864, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.b1
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInArrivalTimeScreenKt.CheckInArrivalTimeScreen$lambda$2(function2, arrivalTimeScreenState, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), (Function2) null, (Function2) null, 0, e3.a.a(R.color.mb_white, mVarA, 0), 0L, androidx.compose.foundation.layout.c4.f(androidx.compose.foundation.layout.u3.a, mVarA, 6), v1.v.e(1153812074, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.c1
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInArrivalTimeScreenKt.CheckInArrivalTimeScreen$lambda$3(arrivalTimeScreenState, function1, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, 805306800, 185);
                    mVarA = mVarA;
                } else {
                    mVarA.s(1781355979);
                }
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.d1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInArrivalTimeScreenKt.CheckInArrivalTimeScreen$lambda$4(arrivalTimeScreenState, function0, function1, function2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInArrivalTimeScreen$lambda$1(ArrivalTimeScreenState arrivalTimeScreenState, Function0 function0, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1379719393, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInArrivalTimeScreen.<anonymous> (CheckInArrivalTimeScreen.kt:89)");
            }
            ArrivalTimeDetailCopies copies = arrivalTimeScreenState.getStaticData().getCopies();
            String title = copies != null ? copies.getTitle() : null;
            if (title == null) {
                title = "";
            }
            CheckInTopBarKt.CheckInDetailTopBar(title, function0, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInArrivalTimeScreen$lambda$2(final Function0 function0, final ArrivalTimeScreenState arrivalTimeScreenState, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-94656864, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInArrivalTimeScreen.<anonymous> (CheckInArrivalTimeScreen.kt:97)");
            }
            gf.c((androidx.compose.ui.e) null, (androidx.compose.ui.graphics.x1) null, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(1490567035, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInArrivalTimeScreenKt.CheckInArrivalTimeScreen$lambda$2$0(function0, arrivalTimeScreenState, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 12582912, 127);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInArrivalTimeScreen$lambda$2$0(Function0 function0, ArrivalTimeScreenState arrivalTimeScreenState, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1490567035, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInArrivalTimeScreen.<anonymous>.<anonymous> (CheckInArrivalTimeScreen.kt:98)");
            }
            long jA = e3.a.a(R.color.vista_divider_over_save_button, mVar, 0);
            OlciDimens olciDimens = OlciDimens.INSTANCE;
            float fM346getDividerThicknessD9Ej5fM = olciDimens.m346getDividerThicknessD9Ej5fM();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            i1.f6.c(androidx.compose.foundation.layout.p2.r(aVar, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, olciDimens.m352getSpacingXLargeD9Ej5fM(), 7, (Object) null), fM346getDividerThicknessD9Ej5fM, jA, mVar, 54, 0);
            ArrivalTimeDetailCopies copies = arrivalTimeScreenState.getStaticData().getCopies();
            String primaryButtonText = copies != null ? copies.getPrimaryButtonText() : null;
            if (primaryButtonText == null) {
                primaryButtonText = "";
            }
            CheckInButtonKt.CheckInButton(function0, primaryButtonText, androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(16), x3.h.h(26)), x3.h.h(56)), null, mVar, 0, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInArrivalTimeScreen$lambda$3(ArrivalTimeScreenState arrivalTimeScreenState, Function1 function1, androidx.compose.foundation.layout.s2 s2Var, n1.m mVar, int i) {
        int i2;
        androidx.compose.ui.e eVar;
        n1.m mVar2 = mVar;
        Intrinsics.checkNotNullParameter(s2Var, "paddingValues");
        if ((i & 6) == 0) {
            i2 = i | (mVar2.changed(s2Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar2.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1153812074, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInArrivalTimeScreen.<anonymous> (CheckInArrivalTimeScreen.kt:114)");
            }
            androidx.compose.foundation.w2 w2VarD = androidx.compose.foundation.l2.d(0, mVar2, 0, 1);
            Object objN = mVar2.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVar2);
                mVar2.G(objN);
            }
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN;
            Boolean boolValueOf = Boolean.valueOf(arrivalTimeScreenState.getShowError());
            boolean zP = mVar2.P(arrivalTimeScreenState) | mVar2.P(p0Var) | mVar2.changed(w2VarD);
            Object objN2 = mVar2.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new CheckInArrivalTimeScreenKt$CheckInArrivalTimeScreen$4$1$1(arrivalTimeScreenState, p0Var, w2VarD, null);
                mVar2.G(objN2);
            }
            n1.z0.g(boolValueOf, (Function2) objN2, mVar2, 0);
            androidx.compose.ui.e eVar2 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarI = androidx.compose.foundation.l2.i(androidx.compose.foundation.layout.p2.l(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(eVar2, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_primary, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), s2Var), w2VarD, false, (d0.w0) null, false, 14, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar2, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF = mVar2.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, eVarI);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A);
            } else {
                mVar2.g();
            }
            n1.m mVarA = n1.z4.a(mVar2);
            n1.z4.b(mVarA, d0VarA, aVar2.e());
            n1.z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            ArrivalTimeDetailCopies copies = arrivalTimeScreenState.getStaticData().getCopies();
            String headerText = copies != null ? copies.getHeaderText() : null;
            if (headerText == null) {
                headerText = "";
            }
            HeaderSection(headerText, mVar2, 0);
            i1.f6.c((androidx.compose.ui.e) null, x3.h.h(1), e3.a.a(R.color.vista_info_surface, mVar2, 0), mVar2, 48, 1);
            if (arrivalTimeScreenState.getShowError()) {
                mVar2.s(521753243);
                float f = 16;
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(eVar2, x3.h.h(f)), mVar2, 6);
                eVar = eVar2;
                CheckInErrorBannerKt.CheckInErrorBanner(arrivalTimeScreenState.getErrorMessage(), androidx.compose.foundation.layout.p2.p(eVar2, x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null), null, null, null, mVar, 3120, 20);
                mVar2 = mVar;
            } else {
                eVar = eVar2;
                mVar2.s(515776846);
            }
            mVar2.q();
            TimeSlotGrid(arrivalTimeScreenState.getStaticData().getTimeSlots(), arrivalTimeScreenState.getSelectedTimeSlot(), function1, mVar2, 0);
            ArrivalTimeDetailCopies copies2 = arrivalTimeScreenState.getStaticData().getCopies();
            String footerText = copies2 != null ? copies2.getFooterText() : null;
            String str = footerText != null ? footerText : "";
            float f2 = 16;
            CheckInTextFieldKt.SupportingInfo(str, androidx.compose.foundation.layout.p2.p(eVar, x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null), mVar2, 48, 0);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(eVar, x3.h.h(f2)), mVar2, 6);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInArrivalTimeScreen$lambda$4(ArrivalTimeScreenState arrivalTimeScreenState, Function0 function0, Function1 function1, Function0 function2, int i, n1.m mVar, int i2) {
        CheckInArrivalTimeScreen(arrivalTimeScreenState, function0, function1, function2, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInArrivalTimeScreenPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-702814351);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-702814351, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInArrivalTimeScreenPreview (CheckInArrivalTimeScreen.kt:222)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInArrivalTimeScreenKt.INSTANCE.getLambda$312338504$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.u0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInArrivalTimeScreenKt.CheckInArrivalTimeScreenPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInArrivalTimeScreenPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInArrivalTimeScreenPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void HeaderSection(@NotNull final String str, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(str, "informationalText");
        n1.m mVarA = mVar.A(-837622259);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-837622259, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.HeaderSection (CheckInArrivalTimeScreen.kt:164)");
            }
            mVarA.s(-1796103632);
            j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            int iW = bVar.w(new j3.p2(e3.a.a(R.color.vista_on_surface_variant, mVarA, 0), TypeKt.getVistaTypography().c().l(), n3.e0.b.l(), (n3.z) null, (n3.a0) null, TypeKt.getTwdc(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j3.m0) null, (j2.g) null, 65496, (DefaultConstructorMarker) null));
            try {
                bVar.l(j3.o.d(j3.e.e, str, (j3.c3) null, (j3.q) null, 6, (Object) null));
                Unit unit = Unit.INSTANCE;
                bVar.s(iW);
                mVar2 = mVarA;
                j3.e eVarX = bVar.x();
                mVar2.q();
                p0.i0.p(eVarX, androidx.compose.foundation.layout.p2.n(androidx.compose.ui.e.a, x3.h.h(24)), new j3.g3(0L, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, TypeKt.getVistaTypography().c().s(), (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16646143, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (Map) null, (androidx.compose.ui.graphics.l0) null, (p0.i3) null, mVar2, 48, 0, 2040);
                if (n1.w.P()) {
                    n1.w.X();
                }
            } catch (Throwable th) {
                bVar.s(iW);
                throw th;
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.z0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInArrivalTimeScreenKt.HeaderSection$lambda$1(str, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderSection$lambda$1(String str, int i, n1.m mVar, int i2) {
        HeaderSection(str, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TimeSlotGrid(@NotNull final List<ArrivalTimeRange> list, @Nullable final ArrivalTimeRange arrivalTimeRange, @NotNull final Function1<? super ArrivalTimeRange, Unit> function1, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(list, "timeSlots");
        Intrinsics.checkNotNullParameter(function1, "onTimeSlotSelected");
        n1.m mVarA = mVar.A(-1190488697);
        int i3 = (i & 6) == 0 ? (mVarA.P(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(arrivalTimeRange) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        int i4 = i3;
        int i5 = 0;
        if (mVarA.e((i4 & 147) != 146, i4 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1190488697, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.TimeSlotGrid (CheckInArrivalTimeScreen.kt:188)");
            }
            androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(androidx.compose.ui.e.a, x3.h.h(16));
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarN);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = n1.z4.a(mVarA);
            n1.z4.b(mVarA2, d0VarA, aVar.e());
            n1.z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            List<List> listPlus = list.size() % 2 == 1 ? CollectionsKt.plus(CollectionsKt.listOf(CollectionsKt.listOf(CollectionsKt.first(list))), CollectionsKt.chunked(CollectionsKt.drop(list, 1), 2)) : CollectionsKt.chunked(list, 2);
            mVarA.s(327652963);
            for (List<ArrivalTimeRange> list2 : listPlus) {
                androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
                float f = 12;
                x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.r(x3.h.h(f)), b2.e.a.l(), mVarA, 6);
                int iHashCode2 = Long.hashCode(n1.h.b(mVarA, i5));
                n1.i0 i0VarF2 = mVarA.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarH);
                z2.g.a aVar2 = z2.g.k0;
                Function0 function0A2 = aVar2.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A2);
                } else {
                    mVarA.g();
                }
                n1.m mVarA3 = n1.z4.a(mVarA);
                n1.z4.b(mVarA3, d0VarB, aVar2.e());
                n1.z4.b(mVarA3, i0VarF2, aVar2.g());
                Function2 function2B2 = aVar2.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                    mVarA3.G(Integer.valueOf(iHashCode2));
                    mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
                }
                n1.z4.b(mVarA3, eVarE2, aVar2.f());
                androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                mVarA.s(1771046141);
                for (final ArrivalTimeRange arrivalTimeRange2 : list2) {
                    String value = arrivalTimeRange2.getValue();
                    if (value == null) {
                        value = "";
                    }
                    boolean zAreEqual = Intrinsics.areEqual(arrivalTimeRange2.getKey(), arrivalTimeRange != null ? arrivalTimeRange.getKey() : null);
                    boolean zChanged = ((i4 & 896) == 256) | mVarA.changed(arrivalTimeRange2);
                    Object objN = mVarA.N();
                    if (zChanged || objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.v0
                            public final Object invoke() {
                                return CheckInArrivalTimeScreenKt.TimeSlotGrid$lambda$0$0$0$0$0$0(function1, arrivalTimeRange2);
                            }
                        };
                        mVarA.G(objN);
                    }
                    TimeSlotButtonKt.TimeSlotButton(value, zAreEqual, (Function0) objN, androidx.compose.foundation.layout.f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), mVarA, 0, 0);
                    f = f;
                }
                float f2 = f;
                mVarA.q();
                if (list2.size() == 1) {
                    mVarA.s(-931758308);
                    i2 = 0;
                    androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), mVarA, 0);
                } else {
                    i2 = 0;
                    mVarA.s(-940261174);
                }
                mVarA.q();
                mVarA.i();
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(androidx.compose.ui.e.a, x3.h.h(f2)), mVarA, 6);
                i5 = i2;
            }
            mVarA.q();
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.w0
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInArrivalTimeScreenKt.TimeSlotGrid$lambda$1(list, arrivalTimeRange, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeSlotGrid$lambda$0$0$0$0$0$0(Function1 function1, ArrivalTimeRange arrivalTimeRange) {
        function1.invoke(arrivalTimeRange);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeSlotGrid$lambda$1(List list, ArrivalTimeRange arrivalTimeRange, Function1 function1, int i, n1.m mVar, int i2) {
        TimeSlotGrid(list, arrivalTimeRange, function1, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}

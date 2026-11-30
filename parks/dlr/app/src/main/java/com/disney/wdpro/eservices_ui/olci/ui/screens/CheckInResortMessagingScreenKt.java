package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ResortMessagingData;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortMessagingDetailCopies;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButtonKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInSegmentButtonKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTermsKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextFieldKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBarKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.LocalViewModelFactoryKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.PhoneMaskTransformation;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.ResortMessagingScreenState;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import com.disney.wdpro.eservices_ui.olci.viewmodels.ResortMessagingViewModel;
import i1.gf;
import i1.jb;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import okhttp3.internal.http.HttpStatusCodesKt;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u008b\u0001\u0010\u0012\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aU\u0010\u0018\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\t2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aU\u0010\u001a\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\t2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u000f\u0010\u001b\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001f²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001d\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortMessagingViewModel;", "resortMessagingViewModel", "Lkotlin/Function0;", "", "onBack", "CheckInResortMessagingRoute", "(Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortMessagingViewModel;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ResortMessagingScreenState;", "state", "Lkotlin/Function1;", "", "onOptionSelected", "", "onNumberChange", "onEmailChange", "onRemoveEmailError", "onRemovePhoneNumberError", "onSaveClick", "CheckInResortMessagingScreen", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ResortMessagingScreenState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ResortMessagingData;", "data", "", "onFocusChanged", "ShowPhoneNumber", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ResortMessagingScreenState;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ResortMessagingData;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "ShowEmail", "CheckInResortMessagingScreenPreview", "(Ln1/m;I)V", "isFocused", "selectedOption", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInResortMessagingScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInResortMessagingScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInResortMessagingScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 13 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,354:1\n75#2:355\n75#2:409\n68#3:356\n57#3,10:357\n1282#4,6:367\n1282#4,6:373\n1282#4,6:379\n1282#4,6:385\n1282#4,6:391\n1282#4,6:397\n1282#4,6:403\n1282#4,6:410\n1282#4,6:456\n1282#4,6:462\n1282#4,6:468\n1282#4,6:474\n1282#4,6:480\n1282#4,6:615\n1282#4,6:622\n1282#4,6:628\n1282#4,6:634\n1282#4,6:641\n1282#4,6:662\n1282#4,6:668\n1282#4,6:674\n1282#4,6:680\n1282#4,6:686\n1282#4,6:692\n1282#4,6:698\n70#5:416\n68#5,8:417\n77#5:455\n80#6,6:425\n87#6,3:440\n90#6,2:449\n94#6:454\n80#6,6:498\n87#6,3:513\n90#6,2:522\n80#6,6:550\n87#6,3:565\n90#6,2:574\n80#6,6:588\n87#6,3:603\n90#6,2:612\n94#6:649\n94#6:653\n94#6:657\n391#7,9:431\n400#7,3:451\n391#7,9:504\n400#7:524\n391#7,9:556\n400#7:576\n391#7,9:594\n400#7:614\n401#7,2:647\n401#7,2:651\n401#7,2:655\n4360#8,6:443\n4360#8,6:516\n4360#8,6:568\n4360#8,6:606\n85#9:486\n85#9:487\n117#9,2:488\n85#9:659\n117#9,2:660\n113#10:490\n113#10:491\n113#10:532\n113#10:533\n113#10:534\n113#10:535\n113#10:536\n113#10:537\n113#10:538\n113#10:539\n113#10:621\n113#10:640\n87#11,6:492\n87#11:577\n83#11,10:578\n94#11:650\n94#11:658\n1574#12:525\n1394#12,6:526\n99#13:540\n96#13,9:541\n106#13:654\n*S KotlinDebug\n*F\n+ 1 CheckInResortMessagingScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInResortMessagingScreenKt\n*L\n71#1:355\n107#1:409\n71#1:356\n71#1:357,10\n79#1:367,6\n80#1:373,6\n81#1:379,6\n82#1:385,6\n83#1:391,6\n84#1:397,6\n106#1:403,6\n110#1:410,6\n262#1:456,6\n278#1:462,6\n293#1:468,6\n305#1:474,6\n314#1:480,6\n187#1:615,6\n204#1:622,6\n214#1:628,6\n225#1:634,6\n235#1:641,6\n342#1:662,6\n343#1:668,6\n346#1:674,6\n347#1:680,6\n349#1:686,6\n350#1:692,6\n348#1:698,6\n117#1:416\n117#1:417,8\n117#1:455\n117#1:425,6\n117#1:440,3\n117#1:449,2\n117#1:454\n146#1:498,6\n146#1:513,3\n146#1:522,2\n179#1:550,6\n179#1:565,3\n179#1:574,2\n185#1:588,6\n185#1:603,3\n185#1:612,2\n185#1:649\n179#1:653\n146#1:657\n117#1:431,9\n117#1:451,3\n146#1:504,9\n146#1:524\n179#1:556,9\n179#1:576\n185#1:594,9\n185#1:614\n185#1:647,2\n179#1:651,2\n146#1:655,2\n117#1:443,6\n146#1:516,6\n179#1:568,6\n185#1:606,6\n74#1:486\n106#1:487\n106#1:488,2\n314#1:659\n314#1:660,2\n139#1:490\n140#1:491\n169#1:532\n170#1:533\n171#1:534\n172#1:535\n177#1:536\n181#1:537\n182#1:538\n183#1:539\n197#1:621\n229#1:640\n146#1:492,6\n185#1:577\n185#1:578,10\n185#1:650\n146#1:658\n155#1:525\n156#1:526,6\n179#1:540\n179#1:541,9\n179#1:654\n*E\n"})
public final class CheckInResortMessagingScreenKt {
    /* JADX WARN: Code duplicated, block: B:49:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:59:0x0102  */
    /* JADX WARN: Code duplicated, block: B:64:0x0121  */
    /* JADX WARN: Code duplicated, block: B:69:0x013f  */
    /* JADX WARN: Code duplicated, block: B:74:0x015e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0179  */
    /* JADX WARN: Code duplicated, block: B:83:0x0189  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a3  */
    public static final void CheckInResortMessagingRoute(@Nullable ResortMessagingViewModel resortMessagingViewModel, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        ResortMessagingViewModel resortMessagingViewModel2;
        int i3;
        n1.m mVar2;
        final ResortMessagingViewModel resortMessagingViewModel3;
        n1.m mVar3;
        int i4;
        n1.m mVar4;
        final n1.v4 v4VarA;
        boolean zP;
        Object objN;
        boolean zP2;
        Object objN2;
        boolean zP3;
        Object objN3;
        boolean zP4;
        Object objN4;
        boolean zP5;
        Object objN5;
        boolean zP6;
        Object objN6;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        n1.m mVarA = mVar.A(-1576293343);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                resortMessagingViewModel2 = resortMessagingViewModel;
                int i5 = mVarA.P(resortMessagingViewModel2) ? 4 : 2;
                i3 = i5 | i;
            } else {
                resortMessagingViewModel2 = resortMessagingViewModel;
            }
            i3 = i5 | i;
        } else {
            resortMessagingViewModel2 = resortMessagingViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        int i6 = i3;
        if (mVarA.e((i6 & 19) != 18, i6 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if ((i2 & 1) != 0) {
                    androidx.lifecycle.u1.c cVar = (androidx.lifecycle.u1.c) mVarA.l(LocalViewModelFactoryKt.getLocalOlciViewModelFactory());
                    androidx.lifecycle.s sVarC = a6.b.a.c(mVarA, 6);
                    if (sVarC == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    mVar3 = mVarA;
                    resortMessagingViewModel2 = (ResortMessagingViewModel) a6.d.c(Reflection.getOrCreateKotlinClass(ResortMessagingViewModel.class), sVarC, (String) null, cVar, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVar3, 0, 0);
                    i6 &= -15;
                }
                i4 = i6;
                resortMessagingViewModel3 = resortMessagingViewModel2;
                mVar3.H();
                if (n1.w.P()) {
                    n1.w.Y(-1576293343, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInResortMessagingRoute (CheckInResortMessagingScreen.kt:72)");
                }
                mVar4 = mVar3;
                v4VarA = w5.a.a(resortMessagingViewModel3.getUiState(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVar4, 0, 7);
                ResortMessagingScreenState resortMessagingScreenStateCheckInResortMessagingRoute$lambda$0 = CheckInResortMessagingRoute$lambda$0(v4VarA);
                zP = mVar4.P(resortMessagingViewModel3);
                objN = mVar4.N();
                if (zP || objN == n1.m.a.a()) {
                    objN = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$1$1(resortMessagingViewModel3);
                    mVar4.G(objN);
                }
                Function1 function1 = (KFunction) objN;
                zP2 = mVar4.P(resortMessagingViewModel3);
                objN2 = mVar4.N();
                if (zP2 || objN2 == n1.m.a.a()) {
                    objN2 = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$2$1(resortMessagingViewModel3);
                    mVar4.G(objN2);
                }
                Function1 function2 = (KFunction) objN2;
                zP3 = mVar4.P(resortMessagingViewModel3);
                objN3 = mVar4.N();
                if (zP3 || objN3 == n1.m.a.a()) {
                    objN3 = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$3$1(resortMessagingViewModel3);
                    mVar4.G(objN3);
                }
                Function1 function3 = (KFunction) objN3;
                zP4 = mVar4.P(resortMessagingViewModel3);
                objN4 = mVar4.N();
                if (zP4 || objN4 == n1.m.a.a()) {
                    objN4 = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$4$1(resortMessagingViewModel3);
                    mVar4.G(objN4);
                }
                Function0 function4 = (KFunction) objN4;
                zP5 = mVar4.P(resortMessagingViewModel3);
                objN5 = mVar4.N();
                if (zP5 || objN5 == n1.m.a.a()) {
                    objN5 = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$5$1(resortMessagingViewModel3);
                    mVar4.G(objN5);
                }
                Function0 function5 = (KFunction) objN5;
                int i7 = i4 & 112;
                zP6 = mVar4.P(resortMessagingViewModel3) | mVar4.changed(v4VarA) | (i7 == 32);
                objN6 = mVar4.N();
                if (zP6 || objN6 == n1.m.a.a()) {
                    objN6 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.w3
                        public final Object invoke() {
                            return CheckInResortMessagingScreenKt.CheckInResortMessagingRoute$lambda$6$0(resortMessagingViewModel3, function0, v4VarA);
                        }
                    };
                    mVar4.G(objN6);
                }
                CheckInResortMessagingScreen(resortMessagingScreenStateCheckInResortMessagingRoute$lambda$0, function0, function1, function2, function3, function4, function5, (Function0) objN6, mVar4, i7);
                mVar2 = mVar4;
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA.n();
                if ((i2 & 1) != 0) {
                    i6 &= -15;
                }
            }
            mVar3 = mVarA;
            i4 = i6;
            resortMessagingViewModel3 = resortMessagingViewModel2;
            mVar3.H();
            if (n1.w.P()) {
                n1.w.Y(-1576293343, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInResortMessagingRoute (CheckInResortMessagingScreen.kt:72)");
            }
            mVar4 = mVar3;
            v4VarA = w5.a.a(resortMessagingViewModel3.getUiState(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVar4, 0, 7);
            ResortMessagingScreenState resortMessagingScreenStateCheckInResortMessagingRoute$lambda$1 = CheckInResortMessagingRoute$lambda$0(v4VarA);
            zP = mVar4.P(resortMessagingViewModel3);
            objN = mVar4.N();
            if (zP) {
                objN = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$1$1(resortMessagingViewModel3);
                mVar4.G(objN);
            } else {
                objN = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$1$1(resortMessagingViewModel3);
                mVar4.G(objN);
            }
            Function1 function6 = (KFunction) objN;
            zP2 = mVar4.P(resortMessagingViewModel3);
            objN2 = mVar4.N();
            if (zP2) {
                objN2 = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$2$1(resortMessagingViewModel3);
                mVar4.G(objN2);
            } else {
                objN2 = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$2$1(resortMessagingViewModel3);
                mVar4.G(objN2);
            }
            Function1 function7 = (KFunction) objN2;
            zP3 = mVar4.P(resortMessagingViewModel3);
            objN3 = mVar4.N();
            if (zP3) {
                objN3 = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$3$1(resortMessagingViewModel3);
                mVar4.G(objN3);
            } else {
                objN3 = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$3$1(resortMessagingViewModel3);
                mVar4.G(objN3);
            }
            Function1 function8 = (KFunction) objN3;
            zP4 = mVar4.P(resortMessagingViewModel3);
            objN4 = mVar4.N();
            if (zP4) {
                objN4 = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$4$1(resortMessagingViewModel3);
                mVar4.G(objN4);
            } else {
                objN4 = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$4$1(resortMessagingViewModel3);
                mVar4.G(objN4);
            }
            Function0 function9 = (KFunction) objN4;
            zP5 = mVar4.P(resortMessagingViewModel3);
            objN5 = mVar4.N();
            if (zP5) {
                objN5 = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$5$1(resortMessagingViewModel3);
                mVar4.G(objN5);
            } else {
                objN5 = new CheckInResortMessagingScreenKt$CheckInResortMessagingRoute$5$1(resortMessagingViewModel3);
                mVar4.G(objN5);
            }
            Function0 function10 = (KFunction) objN5;
            int i8 = i4 & 112;
            zP6 = mVar4.P(resortMessagingViewModel3) | mVar4.changed(v4VarA) | (i8 == 32);
            objN6 = mVar4.N();
            if (zP6) {
                objN6 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.w3
                    public final Object invoke() {
                        return CheckInResortMessagingScreenKt.CheckInResortMessagingRoute$lambda$6$0(resortMessagingViewModel3, function0, v4VarA);
                    }
                };
                mVar4.G(objN6);
            } else {
                objN6 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.w3
                    public final Object invoke() {
                        return CheckInResortMessagingScreenKt.CheckInResortMessagingRoute$lambda$6$0(resortMessagingViewModel3, function0, v4VarA);
                    }
                };
                mVar4.G(objN6);
            }
            CheckInResortMessagingScreen(resortMessagingScreenStateCheckInResortMessagingRoute$lambda$1, function0, function6, function7, function8, function9, function10, (Function0) objN6, mVar4, i8);
            mVar2 = mVar4;
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            resortMessagingViewModel3 = resortMessagingViewModel2;
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInResortMessagingScreenKt.CheckInResortMessagingRoute$lambda$7(resortMessagingViewModel3, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ResortMessagingScreenState CheckInResortMessagingRoute$lambda$0(n1.v4<ResortMessagingScreenState> v4Var) {
        return (ResortMessagingScreenState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingRoute$lambda$6$0(ResortMessagingViewModel resortMessagingViewModel, Function0 function0, n1.v4 v4Var) {
        resortMessagingViewModel.validateActiveFields(CheckInResortMessagingRoute$lambda$0(v4Var).getSelectedOption(), CheckInResortMessagingRoute$lambda$0(v4Var).getNumberInput(), CheckInResortMessagingRoute$lambda$0(v4Var).getEmailInput(), function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingRoute$lambda$7(ResortMessagingViewModel resortMessagingViewModel, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        CheckInResortMessagingRoute(resortMessagingViewModel, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void CheckInResortMessagingScreen(@NotNull final ResortMessagingScreenState resortMessagingScreenState, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super Integer, Unit> function1, @NotNull final Function1<? super String, Unit> function2, @NotNull final Function1<? super String, Unit> function3, @NotNull final Function0<Unit> function4, @NotNull final Function0<Unit> function5, @NotNull final Function0<Unit> function6, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(resortMessagingScreenState, "state");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onOptionSelected");
        Intrinsics.checkNotNullParameter(function2, "onNumberChange");
        Intrinsics.checkNotNullParameter(function3, "onEmailChange");
        Intrinsics.checkNotNullParameter(function4, "onRemoveEmailError");
        Intrinsics.checkNotNullParameter(function5, "onRemovePhoneNumberError");
        Intrinsics.checkNotNullParameter(function6, "onSaveClick");
        n1.m mVarA = mVar.A(822257154);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(resortMessagingScreenState) ? 4 : 2) | i;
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
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function3) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function4) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= mVarA.P(function5) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= mVarA.P(function6) ? 8388608 : 4194304;
        }
        if (mVarA.e((4793491 & i2) != 4793490, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(822257154, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInResortMessagingScreen (CheckInResortMessagingScreen.kt:104)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final n1.b2 b2Var = (n1.b2) objN;
            final g2.i iVar = (g2.i) mVarA.l(androidx.compose.ui.platform.g1.g());
            androidx.compose.foundation.layout.u3.a aVar2 = androidx.compose.foundation.layout.u3.a;
            final boolean zH = androidx.compose.foundation.layout.c4.h(aVar2, mVarA, 6);
            Boolean boolValueOf = Boolean.valueOf(zH);
            boolean zT = mVarA.t(zH) | mVarA.P(iVar);
            Object objN2 = mVarA.N();
            if (zT || objN2 == aVar.a()) {
                objN2 = new CheckInResortMessagingScreenKt$CheckInResortMessagingScreen$1$1(zH, iVar, null);
                mVarA.G(objN2);
            }
            n1.z0.g(boolValueOf, (Function2) objN2, mVarA, 0);
            if (resortMessagingScreenState.isLoading()) {
                mVarA.s(1665008828);
                androidx.compose.ui.e eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
                x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.e(), false);
                int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF = mVarA.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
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
                n1.m mVarA2 = n1.z4.a(mVarA);
                n1.z4.b(mVarA2, d0VarI, aVar3.e());
                n1.z4.b(mVarA2, i0VarF, aVar3.g());
                Function2 function2B = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                    mVarA2.G(Integer.valueOf(iHashCode));
                    mVarA2.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA2, eVarE, aVar3.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                i1.va.k((androidx.compose.ui.e) null, 0L, ResortKeyFragment.ALPHA_INVISIBLE, 0L, 0, ResortKeyFragment.ALPHA_INVISIBLE, mVarA, 0, 63);
                mVar2 = mVarA;
                mVar2.i();
                mVar2.q();
            } else {
                mVar2 = mVarA;
                if (resortMessagingScreenState.getStaticData() != null) {
                    mVar2.s(1665352370);
                    final ResortMessagingData staticData = resortMessagingScreenState.getStaticData();
                    jb.f((androidx.compose.ui.e) null, v1.v.e(-874984374, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.u4
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInResortMessagingScreenKt.CheckInResortMessagingScreen$lambda$5(staticData, function0, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVar2, 54), v1.v.e(-988594869, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.v4
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInResortMessagingScreenKt.CheckInResortMessagingScreen$lambda$6(zH, b2Var, function6, staticData, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVar2, 54), (Function2) null, (Function2) null, 0, 0L, 0L, androidx.compose.foundation.layout.c4.f(aVar2, mVar2, 6), v1.v.e(441183253, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.w4
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInResortMessagingScreenKt.CheckInResortMessagingScreen$lambda$7(resortMessagingScreenState, staticData, iVar, function1, function2, function5, function3, function4, b2Var, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVar2, 54), mVar2, 805306800, 249);
                    mVar2 = mVar2;
                } else {
                    mVar2.s(1659609248);
                }
                mVar2.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.x4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInResortMessagingScreenKt.CheckInResortMessagingScreen$lambda$8(resortMessagingScreenState, function0, function1, function2, function3, function4, function5, function6, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean CheckInResortMessagingScreen$lambda$1(n1.b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void CheckInResortMessagingScreen$lambda$2(n1.b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingScreen$lambda$5(ResortMessagingData resortMessagingData, Function0 function0, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-874984374, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInResortMessagingScreen.<anonymous> (CheckInResortMessagingScreen.kt:124)");
            }
            ResortMessagingDetailCopies copies = resortMessagingData.getCopies();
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
    public static final Unit CheckInResortMessagingScreen$lambda$6(boolean z, n1.b2 b2Var, final Function0 function0, final ResortMessagingData resortMessagingData, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-988594869, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInResortMessagingScreen.<anonymous> (CheckInResortMessagingScreen.kt:131)");
            }
            if (CheckInResortMessagingScreen$lambda$1(b2Var) || z) {
                mVar.s(-644881225);
            } else {
                mVar.s(-638926962);
                gf.c((androidx.compose.ui.e) null, (androidx.compose.ui.graphics.x1) null, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(-1544349695, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r4
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInResortMessagingScreenKt.CheckInResortMessagingScreen$lambda$6$0(function0, resortMessagingData, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar, 54), mVar, 12582912, 127);
            }
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingScreen$lambda$6$0(Function0 function0, ResortMessagingData resortMessagingData, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1544349695, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInResortMessagingScreen.<anonymous>.<anonymous> (CheckInResortMessagingScreen.kt:133)");
            }
            ResortMessagingDetailCopies copies = resortMessagingData.getCopies();
            String primaryButtonText = copies != null ? copies.getPrimaryButtonText() : null;
            if (primaryButtonText == null) {
                primaryButtonText = "";
            }
            CheckInButtonKt.CheckInButton(function0, primaryButtonText, androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(16)), x3.h.h(56)), null, mVar, 384, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingScreen$lambda$7(ResortMessagingScreenState resortMessagingScreenState, ResortMessagingData resortMessagingData, final g2.i iVar, final Function1 function1, Function1 function2, Function0 function0, Function1 function3, Function0 function4, final n1.b2 b2Var, androidx.compose.foundation.layout.s2 s2Var, n1.m mVar, int i) {
        int i2;
        final n1.b2 b2Var2;
        Intrinsics.checkNotNullParameter(s2Var, "paddingValues");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(s2Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(441183253, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInResortMessagingScreen.<anonymous> (CheckInResortMessagingScreen.kt:145)");
            }
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar = b2.e.a;
            b2.e.b bVarG = aVar.g();
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarL = androidx.compose.foundation.layout.p2.l(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(aVar2, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_primary, mVar, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), s2Var);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, bVarG, mVar, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarL);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarA, aVar3.e());
            n1.z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            mVar.s(-1415966849);
            j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            int iW = bVar.w(new j3.p2(e3.a.a(R.color.vista_on_surface_variant, mVar, 0), TypeKt.getVistaTypography().c().l(), n3.e0.b.l(), (n3.z) null, (n3.a0) null, TypeKt.getTwdc(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j3.m0) null, (j2.g) null, 65496, (DefaultConstructorMarker) null));
            try {
                j3.e.c cVar = j3.e.e;
                ResortMessagingDetailCopies copies = resortMessagingData.getCopies();
                String informationalText = copies != null ? copies.getInformationalText() : null;
                bVar.l(j3.o.d(cVar, informationalText == null ? "" : informationalText, (j3.c3) null, (j3.q) null, 6, (Object) null));
                Unit unit = Unit.INSTANCE;
                bVar.s(iW);
                j3.e eVarX = bVar.x();
                mVar.q();
                float f = 16;
                float f2 = 24;
                p0.i0.p(eVarX, androidx.compose.foundation.layout.p2.q(aVar2, x3.h.h(f), x3.h.h(f2), x3.h.h(f), x3.h.h(f2)), new j3.g3(0L, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, TypeKt.getVistaTypography().c().s(), (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16646143, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (Map) null, (androidx.compose.ui.graphics.l0) null, (p0.i3) null, mVar, 0, 0, 2040);
                i1.f6.c((androidx.compose.ui.e) null, x3.h.h(1), e3.a.a(R.color.vista_info_surface, mVar, 0), mVar, 48, 1);
                n1.m mVar2 = mVar;
                androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(aVar2, x3.h.h(f), x3.h.h(f2), x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, 8, (Object) null);
                x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(jVar.j(), aVar.l(), mVar2, 0);
                int iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
                n1.i0 i0VarF2 = mVar2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar2, eVarR);
                Function0 function0A2 = aVar3.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A2);
                } else {
                    mVar2.g();
                }
                n1.m mVarA2 = n1.z4.a(mVar2);
                n1.z4.b(mVarA2, d0VarB, aVar3.e());
                n1.z4.b(mVarA2, i0VarF2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                n1.z4.b(mVarA2, eVarE2, aVar3.f());
                androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar.k(), mVar2, 0);
                int iHashCode3 = Long.hashCode(n1.h.b(mVar2, 0));
                n1.i0 i0VarF3 = mVar2.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVar2, aVar2);
                Function0 function0A3 = aVar3.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A3);
                } else {
                    mVar2.g();
                }
                n1.m mVarA3 = n1.z4.a(mVar2);
                n1.z4.b(mVarA3, d0VarA2, aVar3.e());
                n1.z4.b(mVarA3, i0VarF3, aVar3.g());
                Function2 function2B3 = aVar3.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                n1.z4.b(mVarA3, eVarE3, aVar3.f());
                int selectedOption = resortMessagingScreenState.getSelectedOption();
                ResortMessagingDetailCopies copies2 = resortMessagingData.getCopies();
                String textMessageLabel = copies2 != null ? copies2.getTextMessageLabel() : null;
                if (textMessageLabel == null) {
                    textMessageLabel = "";
                }
                ResortMessagingDetailCopies copies3 = resortMessagingData.getCopies();
                String emailLabel = copies3 != null ? copies3.getEmailLabel() : null;
                if (emailLabel == null) {
                    emailLabel = "";
                }
                ResortMessagingDetailCopies copies4 = resortMessagingData.getCopies();
                String bothLabel = copies4 != null ? copies4.getBothLabel() : null;
                if (bothLabel == null) {
                    bothLabel = "";
                }
                List listListOf = CollectionsKt.listOf(new String[]{textMessageLabel, emailLabel, bothLabel});
                boolean zP = mVar2.P(iVar) | mVar2.changed(function1);
                Object objN = mVar2.N();
                if (zP || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i4
                        public final Object invoke(Object obj) {
                            return CheckInResortMessagingScreenKt.CheckInResortMessagingScreen$lambda$7$0$1$0$0$0(iVar, function1, ((Integer) obj).intValue());
                        }
                    };
                    mVar2.G(objN);
                }
                CheckInSegmentButtonKt.CheckInSegmentButton(listListOf, (Function1) objN, selectedOption, mVar2, 0);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.n(aVar2, x3.h.h(12)), mVar2, 6);
                int selectedOption2 = resortMessagingScreenState.getSelectedOption();
                if (selectedOption2 == 0) {
                    mVar2.s(78259843);
                    Object objN2 = mVar2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j4
                            public final Object invoke(Object obj) {
                                return CheckInResortMessagingScreenKt.CheckInResortMessagingScreen$lambda$7$0$1$0$1$0(b2Var, ((Boolean) obj).booleanValue());
                            }
                        };
                        mVar2.G(objN2);
                    }
                    ShowPhoneNumber(resortMessagingScreenState, resortMessagingData, function2, (Function1) objN2, function0, mVar2, 3072);
                    mVar2.q();
                } else if (selectedOption2 == 1) {
                    mVar2.s(78741335);
                    Object objN3 = mVar2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.k4
                            public final Object invoke(Object obj) {
                                return CheckInResortMessagingScreenKt.CheckInResortMessagingScreen$lambda$7$0$1$0$2$0(b2Var, ((Boolean) obj).booleanValue());
                            }
                        };
                        mVar2.G(objN3);
                    }
                    ShowEmail(resortMessagingScreenState, resortMessagingData, function3, (Function1) objN3, function4, mVar2, 3072);
                    mVar2.q();
                } else if (selectedOption2 != 2) {
                    mVar2.s(69298301);
                    mVar2.q();
                } else {
                    mVar2.s(79224594);
                    Object objN4 = mVar2.N();
                    n1.m.a aVar4 = n1.m.a;
                    if (objN4 == aVar4.a()) {
                        b2Var2 = b2Var;
                        objN4 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.l4
                            public final Object invoke(Object obj) {
                                return CheckInResortMessagingScreenKt.CheckInResortMessagingScreen$lambda$7$0$1$0$3$0(b2Var2, ((Boolean) obj).booleanValue());
                            }
                        };
                        mVar2.G(objN4);
                    } else {
                        b2Var2 = b2Var;
                    }
                    ShowEmail(resortMessagingScreenState, resortMessagingData, function3, (Function1) objN4, function4, mVar2, 3072);
                    mVar2 = mVar2;
                    androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.p2.n(aVar2, x3.h.h(5)), mVar2, 6);
                    Object objN5 = mVar2.N();
                    if (objN5 == aVar4.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.m4
                            public final Object invoke(Object obj) {
                                return CheckInResortMessagingScreenKt.CheckInResortMessagingScreen$lambda$7$0$1$0$4$0(b2Var2, ((Boolean) obj).booleanValue());
                            }
                        };
                        mVar2.G(objN5);
                    }
                    ShowPhoneNumber(resortMessagingScreenState, resortMessagingData, function2, (Function1) objN5, function0, mVar2, 3072);
                    mVar2.q();
                }
                mVar2.i();
                mVar2.i();
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.f0.c(g0Var, aVar2, 1.0f, false, 2, (Object) null), mVar2, 0);
                ResortMessagingDetailCopies copies5 = resortMessagingScreenState.getStaticData().getCopies();
                String messagingDetailsTitle = copies5 != null ? copies5.getMessagingDetailsTitle() : null;
                if (messagingDetailsTitle == null) {
                    messagingDetailsTitle = "";
                }
                String resortMessagingTermsAndConditions = resortMessagingScreenState.getStaticData().getResortMessagingTermsAndConditions();
                CheckInTermsKt.HtmlText(messagingDetailsTitle, resortMessagingTermsAndConditions != null ? resortMessagingTermsAndConditions : "", false, mVar2, 0, 4);
                mVar.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
            } catch (Throwable th) {
                bVar.s(iW);
                throw th;
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingScreen$lambda$7$0$1$0$0$0(g2.i iVar, Function1 function1, int i) {
        g2.i.k(iVar, false, 1, (Object) null);
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingScreen$lambda$7$0$1$0$1$0(n1.b2 b2Var, boolean z) {
        CheckInResortMessagingScreen$lambda$2(b2Var, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingScreen$lambda$7$0$1$0$2$0(n1.b2 b2Var, boolean z) {
        CheckInResortMessagingScreen$lambda$2(b2Var, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingScreen$lambda$7$0$1$0$3$0(n1.b2 b2Var, boolean z) {
        CheckInResortMessagingScreen$lambda$2(b2Var, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingScreen$lambda$7$0$1$0$4$0(n1.b2 b2Var, boolean z) {
        CheckInResortMessagingScreen$lambda$2(b2Var, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingScreen$lambda$8(ResortMessagingScreenState resortMessagingScreenState, Function0 function0, Function1 function1, Function1 function2, Function1 function3, Function0 function4, Function0 function5, Function0 function6, int i, n1.m mVar, int i2) {
        CheckInResortMessagingScreen(resortMessagingScreenState, function0, function1, function2, function3, function4, function5, function6, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void CheckInResortMessagingScreenPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(243349329);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(243349329, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInResortMessagingScreenPreview (CheckInResortMessagingScreen.kt:312)");
            }
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = n1.j4.i(0, (n1.i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final n1.b2 b2Var = (n1.b2) objN;
            ThemeKt.VistaTheme(v1.v.e(779907368, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInResortMessagingScreenKt.CheckInResortMessagingScreenPreview$lambda$3(b2Var, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInResortMessagingScreenKt.CheckInResortMessagingScreenPreview$lambda$4(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int CheckInResortMessagingScreenPreview$lambda$1(n1.b2<Integer> b2Var) {
        return ((Number) b2Var.getValue()).intValue();
    }

    private static final void CheckInResortMessagingScreenPreview$lambda$2(n1.b2<Integer> b2Var, int i) {
        b2Var.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingScreenPreview$lambda$3(final n1.b2 b2Var, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(779907368, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInResortMessagingScreenPreview.<anonymous> (CheckInResortMessagingScreen.kt:315)");
            }
            ResortMessagingScreenState resortMessagingScreenState = new ResortMessagingScreenState(false, null, new ResortMessagingData("user@example.com", null, null, "1234567890", new ResortMessagingDetailCopies("Resort Messaging", "Please provide your email address, phone number or booth, to receive notifications about your resort hotel stay --Including your room number and when your room is ready.", "Email", "Text Message", "Both", "Email Address", "Phone Number", "Save", "Standard messaging rates apply", null, "Email and Text Message Details"), false, null, HttpStatusCodesKt.HTTP_PROCESSING, null), false, CheckInResortMessagingScreenPreview$lambda$1(b2Var), "user@example.com", "1234567890", false, false, null, null, 1930, null);
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.y4
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.x3
                    public final Object invoke(Object obj) {
                        return CheckInResortMessagingScreenKt.CheckInResortMessagingScreenPreview$lambda$3$1$0(b2Var, ((Integer) obj).intValue());
                    }
                };
                mVar.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.y3
                    public final Object invoke(Object obj) {
                        return CheckInResortMessagingScreenKt.CheckInResortMessagingScreenPreview$lambda$3$2$0((String) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function2 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.z3
                    public final Object invoke(Object obj) {
                        return CheckInResortMessagingScreenKt.CheckInResortMessagingScreenPreview$lambda$3$3$0((String) obj);
                    }
                };
                mVar.G(objN4);
            }
            Function1 function3 = (Function1) objN4;
            Object objN5 = mVar.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.a4
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN5);
            }
            Function0 function4 = (Function0) objN5;
            Object objN6 = mVar.N();
            if (objN6 == aVar.a()) {
                objN6 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.b4
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN6);
            }
            Function0 function5 = (Function0) objN6;
            Object objN7 = mVar.N();
            if (objN7 == aVar.a()) {
                objN7 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.c4
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN7);
            }
            CheckInResortMessagingScreen(resortMessagingScreenState, function0, function1, function2, function3, function4, function5, (Function0) objN7, mVar, 14380464);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingScreenPreview$lambda$3$1$0(n1.b2 b2Var, int i) {
        CheckInResortMessagingScreenPreview$lambda$2(b2Var, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingScreenPreview$lambda$3$2$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingScreenPreview$lambda$3$3$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInResortMessagingScreenPreview$lambda$4(int i, n1.m mVar, int i2) {
        CheckInResortMessagingScreenPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ShowEmail(@NotNull final ResortMessagingScreenState resortMessagingScreenState, @NotNull final ResortMessagingData resortMessagingData, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function1<? super Boolean, Unit> function2, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(resortMessagingScreenState, "state");
        Intrinsics.checkNotNullParameter(resortMessagingData, "data");
        Intrinsics.checkNotNullParameter(function1, "onEmailChange");
        Intrinsics.checkNotNullParameter(function2, "onFocusChanged");
        Intrinsics.checkNotNullParameter(function0, "onRemoveEmailError");
        n1.m mVarA = mVar.A(1894797649);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(resortMessagingScreenState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(resortMessagingData) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function0) ? 16384 : 8192;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1894797649, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ShowEmail (CheckInResortMessagingScreen.kt:290)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            boolean z = (i2 & 7168) == 2048;
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.n4
                    public final Object invoke(Object obj) {
                        return CheckInResortMessagingScreenKt.ShowEmail$lambda$0$0(function2, (g2.q) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarA = androidx.compose.ui.focus.b.a(aVar, (Function1) objN);
            String emailInput = resortMessagingScreenState.getEmailInput();
            boolean emailError = resortMessagingScreenState.getEmailError();
            ResortMessagingDetailCopies copies = resortMessagingData.getCopies();
            String emailPlaceholder = copies != null ? copies.getEmailPlaceholder() : null;
            if (emailPlaceholder == null) {
                emailPlaceholder = "";
            }
            v1.b bVarE = v1.v.e(-48572706, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.o4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInResortMessagingScreenKt.ShowEmail$lambda$1(resortMessagingScreenState, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54);
            boolean z2 = (57344 & i2) == 16384;
            Object objN2 = mVarA.N();
            if (z2 || objN2 == n1.m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p4
                    public final Object invoke() {
                        return CheckInResortMessagingScreenKt.ShowEmail$lambda$2$0(function0);
                    }
                };
                mVarA.G(objN2);
            }
            mVar2 = mVarA;
            CheckInTextFieldKt.CheckInTextField(emailInput, function1, eVarA, emailPlaceholder, emailError, null, bVarE, false, null, null, false, null, (Function0) objN2, mVar2, ((i2 >> 3) & 112) | 1572864, 0, 4000);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInResortMessagingScreenKt.ShowEmail$lambda$3(resortMessagingScreenState, resortMessagingData, function1, function2, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowEmail$lambda$0$0(Function1 function1, g2.q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "focusState");
        function1.invoke(Boolean.valueOf(qVar.isFocused()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowEmail$lambda$1(ResortMessagingScreenState resortMessagingScreenState, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-48572706, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ShowEmail.<anonymous> (CheckInResortMessagingScreen.kt:299)");
            }
            if (resortMessagingScreenState.getEmailError()) {
                mVar.s(374532407);
                CheckInTextFieldKt.SupportingError(resortMessagingScreenState.getEmailErrorText(), mVar, 0, 0);
            } else {
                mVar.s(361631044);
            }
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowEmail$lambda$2$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowEmail$lambda$3(ResortMessagingScreenState resortMessagingScreenState, ResortMessagingData resortMessagingData, Function1 function1, Function1 function2, Function0 function0, int i, n1.m mVar, int i2) {
        ShowEmail(resortMessagingScreenState, resortMessagingData, function1, function2, function0, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ShowPhoneNumber(@NotNull final ResortMessagingScreenState resortMessagingScreenState, @NotNull final ResortMessagingData resortMessagingData, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function1<? super Boolean, Unit> function2, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(resortMessagingScreenState, "state");
        Intrinsics.checkNotNullParameter(resortMessagingData, "data");
        Intrinsics.checkNotNullParameter(function1, "onNumberChange");
        Intrinsics.checkNotNullParameter(function2, "onFocusChanged");
        Intrinsics.checkNotNullParameter(function0, "onRemovePhoneNumberError");
        n1.m mVarA = mVar.A(554437814);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(resortMessagingScreenState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(resortMessagingData) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(554437814, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ShowPhoneNumber (CheckInResortMessagingScreen.kt:259)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            boolean z = (i2 & 7168) == 2048;
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.d4
                    public final Object invoke(Object obj) {
                        return CheckInResortMessagingScreenKt.ShowPhoneNumber$lambda$0$0(function2, (g2.q) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarA = androidx.compose.ui.focus.b.a(aVar, (Function1) objN);
            String numberInput = resortMessagingScreenState.getNumberInput();
            boolean mobileNumberError = resortMessagingScreenState.getMobileNumberError();
            p0.n2 n2Var = new p0.n2(0, (Boolean) null, o3.a0.b.g(), 0, (o3.l0) null, (Boolean) null, (q3.e) null, 123, (DefaultConstructorMarker) null);
            ResortMessagingDetailCopies copies = resortMessagingData.getCopies();
            String textPlaceholder = copies != null ? copies.getTextPlaceholder() : null;
            if (textPlaceholder == null) {
                textPlaceholder = "";
            }
            int i3 = i2;
            PhoneMaskTransformation phoneMaskTransformation = PhoneMaskTransformation.INSTANCE;
            v1.b bVarE = v1.v.e(625833091, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.e4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInResortMessagingScreenKt.ShowPhoneNumber$lambda$1(resortMessagingScreenState, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54);
            boolean z2 = (57344 & i3) == 16384;
            Object objN2 = mVarA.N();
            if (z2 || objN2 == n1.m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.f4
                    public final Object invoke() {
                        return CheckInResortMessagingScreenKt.ShowPhoneNumber$lambda$2$0(function0);
                    }
                };
                mVarA.G(objN2);
            }
            mVar2 = mVarA;
            CheckInTextFieldKt.CheckInTextField(numberInput, function1, eVarA, textPlaceholder, mobileNumberError, phoneMaskTransformation, bVarE, false, null, n2Var, false, null, (Function0) objN2, mVar2, ((i3 >> 3) & 112) | 807075840, 0, 3456);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInResortMessagingScreenKt.ShowPhoneNumber$lambda$3(resortMessagingScreenState, resortMessagingData, function1, function2, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowPhoneNumber$lambda$0$0(Function1 function1, g2.q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "focusState");
        function1.invoke(Boolean.valueOf(qVar.isFocused()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowPhoneNumber$lambda$1(ResortMessagingScreenState resortMessagingScreenState, n1.m mVar, int i) {
        ResortMessagingDetailCopies copies;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(625833091, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ShowPhoneNumber.<anonymous> (CheckInResortMessagingScreen.kt:268)");
            }
            if (resortMessagingScreenState.getMobileNumberError()) {
                mVar.s(-259372693);
                CheckInTextFieldKt.SupportingError(resortMessagingScreenState.getMobileNumberErrorText(), mVar, 0, 0);
                mVar.q();
            } else {
                mVar.s(-259282700);
                ResortMessagingData staticData = resortMessagingScreenState.getStaticData();
                CheckInTextFieldKt.SupportingInfo((staticData == null || (copies = staticData.getCopies()) == null) ? null : copies.getMobileInfoTextAvailability(), null, mVar, 0, 2);
                mVar.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowPhoneNumber$lambda$2$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowPhoneNumber$lambda$3(ResortMessagingScreenState resortMessagingScreenState, ResortMessagingData resortMessagingData, Function1 function1, Function1 function2, Function0 function0, int i, n1.m mVar, int i2) {
        ShowPhoneNumber(resortMessagingScreenState, resortMessagingData, function1, function2, function0, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}

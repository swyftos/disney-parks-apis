package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomRequestContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ErrorScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestDetailView;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButtonKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBoxKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInDropDownMenuKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextFieldKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBarKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.LocalViewModelFactoryKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.RoomRequestState;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import com.disney.wdpro.eservices_ui.olci.viewmodels.RoomRequestViewModel;
import i1.jb;
import i1.jg;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0011\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aÅ\u0001\u0010\u0017\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aï\u0001\u0010*\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\t2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\t2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110 2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u000e2\u0006\u0010$\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110 2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u000e2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u000e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b*\u0010+\u001a\u000f\u0010,\u001a\u00020\u0003H\u0007¢\u0006\u0004\b,\u0010-¨\u00061²\u0006\f\u0010.\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010/\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00100\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\n\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/RoomRequestViewModel;", "viewModel", "Lkotlin/Function0;", "", "onBack", "CheckInRoomRequestRoute", "(Lcom/disney/wdpro/eservices_ui/olci/viewmodels/RoomRequestViewModel;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/RoomRequestState;", "state", "", "prioritizeChecked", "primaryOptionsExpanded", "secondaryOptionsExpanded", "onPrioritizeCheck", "Lkotlin/Function1;", "onPrimaryExpandChange", "onPrimaryDismiss", "", "onPrimaryOptionSelected", "onSecondaryExpandChange", "onSecondaryDismiss", "onSecondaryOptionSelected", "onSave", "CheckInRoomRequestScreen", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/RoomRequestState;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestDetailView;", "roomRequestStaticContent", "isChecked", "onCheck", "primaryValueSelected", "", "primaryOptions", "primaryOptionsExpandChange", "primaryOptionsOnDismissRequest", "secondaryValueSelected", "secondaryOptions", "secondaryOptionSelected", "secondaryOptionsExpandChange", "secondaryOptionsOnDismissRequest", "onClickSave", "RoomRequestForm", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestDetailView;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;ZLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;III)V", "CheckInRoomRequestScreenPreview", "(Ln1/m;I)V", "roomRequestState", "primaryOptionExpand", "secondaryOptionExpand", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInRoomRequestScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInRoomRequestScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInRoomRequestScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,278:1\n75#2:279\n68#3:280\n57#3,10:281\n1282#4,6:291\n1282#4,6:297\n1282#4,6:303\n1282#4,6:309\n1282#4,6:315\n1282#4,6:321\n1282#4,6:327\n1282#4,6:333\n1282#4,6:339\n1282#4,6:345\n1282#4,6:351\n1282#4,6:393\n113#5:357\n113#5:391\n113#5:392\n113#5:399\n113#5:400\n113#5:401\n113#5:402\n113#5:403\n113#5:404\n113#5:405\n113#5:406\n113#5:407\n113#5:408\n113#5:409\n87#6,6:358\n94#6:413\n80#7,6:364\n87#7,3:379\n90#7,2:388\n94#7:412\n80#7,6:434\n87#7,3:449\n90#7,2:458\n94#7:463\n391#8,9:370\n400#8:390\n401#8,2:410\n391#8,9:440\n400#8,3:460\n4360#9,6:382\n4360#9,6:452\n85#10:414\n85#10:415\n117#10,2:416\n85#10:418\n117#10,2:419\n85#10:421\n117#10,2:422\n70#11:424\n67#11,9:425\n77#11:464\n*S KotlinDebug\n*F\n+ 1 CheckInRoomRequestScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInRoomRequestScreenKt\n*L\n46#1:279\n46#1:280\n46#1:281,10\n50#1:291,6\n51#1:297,6\n52#1:303,6\n60#1:309,6\n64#1:315,6\n65#1:321,6\n66#1:327,6\n70#1:333,6\n71#1:339,6\n72#1:345,6\n76#1:351,6\n186#1:393,6\n105#1:357\n176#1:391\n181#1:392\n187#1:399\n189#1:400\n194#1:401\n196#1:402\n198#1:403\n207#1:404\n209#1:405\n218#1:406\n221#1:407\n226#1:408\n228#1:409\n169#1:358,6\n169#1:413\n169#1:364,6\n169#1:379,3\n169#1:388,2\n169#1:412\n107#1:434,6\n107#1:449,3\n107#1:458,2\n107#1:463\n169#1:370,9\n169#1:390\n169#1:410,2\n107#1:440,9\n107#1:460,3\n169#1:382,6\n107#1:452,6\n49#1:414\n50#1:415\n50#1:416,2\n51#1:418\n51#1:419,2\n52#1:421\n52#1:422,2\n107#1:424\n107#1:425,9\n107#1:464\n*E\n"})
public final class CheckInRoomRequestScreenKt {
    /* JADX WARN: Code duplicated, block: B:90:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:98:0x0216  */
    public static final void CheckInRoomRequestRoute(@Nullable RoomRequestViewModel roomRequestViewModel, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        final RoomRequestViewModel roomRequestViewModel2;
        int i3;
        boolean z;
        boolean zP;
        Object objN;
        int i4;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        n1.m mVarA = mVar.A(-1302061024);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                roomRequestViewModel2 = roomRequestViewModel;
                if (mVarA.P(roomRequestViewModel2)) {
                    i4 = 4;
                }
                i3 = i | i4;
            } else {
                roomRequestViewModel2 = roomRequestViewModel;
            }
            i4 = 2;
            i3 = i | i4;
        } else {
            roomRequestViewModel2 = roomRequestViewModel;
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
                roomRequestViewModel2 = (RoomRequestViewModel) a6.d.c(Reflection.getOrCreateKotlinClass(RoomRequestViewModel.class), sVarC, (String) null, cVar, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 0, 0);
                i3 &= -15;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1302061024, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInRoomRequestRoute (CheckInRoomRequestScreen.kt:47)");
            }
            n1.v4 v4VarA = w5.a.a(roomRequestViewModel2.getRoomRequestState(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            Object objN2 = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN2 == aVar.a()) {
                objN2 = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                mVarA.G(objN2);
            }
            final n1.b2 b2Var = (n1.b2) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = n1.j4.i(Boolean.FALSE, (n1.i4) null, 2, (Object) null);
                mVarA.G(objN3);
            }
            final n1.b2 b2Var2 = (n1.b2) objN3;
            Object objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = n1.j4.i(Boolean.valueOf(CheckInRoomRequestRoute$lambda$0(v4VarA).getRoomReadyOverLocationCheck()), (n1.i4) null, 2, (Object) null);
                mVarA.G(objN4);
            }
            final n1.b2 b2Var3 = (n1.b2) objN4;
            RoomRequestState roomRequestStateCheckInRoomRequestRoute$lambda$0 = CheckInRoomRequestRoute$lambda$0(v4VarA);
            boolean zCheckInRoomRequestRoute$lambda$8 = CheckInRoomRequestRoute$lambda$8(b2Var3);
            boolean zCheckInRoomRequestRoute$lambda$2 = CheckInRoomRequestRoute$lambda$2(b2Var);
            int i5 = i3;
            boolean zCheckInRoomRequestRoute$lambda$5 = CheckInRoomRequestRoute$lambda$5(b2Var2);
            boolean zP2 = mVarA.P(roomRequestViewModel2);
            Object objN5 = mVarA.N();
            if (zP2 || objN5 == aVar.a()) {
                objN5 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h5
                    public final Object invoke() {
                        return CheckInRoomRequestScreenKt.CheckInRoomRequestRoute$lambda$10$0(roomRequestViewModel2, b2Var3);
                    }
                };
                mVarA.G(objN5);
            }
            Function0 function1 = (Function0) objN5;
            Object objN6 = mVarA.N();
            if (objN6 == aVar.a()) {
                objN6 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i5
                    public final Object invoke(Object obj) {
                        return CheckInRoomRequestScreenKt.CheckInRoomRequestRoute$lambda$11$0(b2Var, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN6);
            }
            Function1 function2 = (Function1) objN6;
            Object objN7 = mVarA.N();
            if (objN7 == aVar.a()) {
                objN7 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j5
                    public final Object invoke() {
                        return CheckInRoomRequestScreenKt.CheckInRoomRequestRoute$lambda$12$0(b2Var);
                    }
                };
                mVarA.G(objN7);
            }
            Function0 function3 = (Function0) objN7;
            boolean zP3 = mVarA.P(roomRequestViewModel2);
            Object objN8 = mVarA.N();
            if (zP3 || objN8 == aVar.a()) {
                objN8 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.k5
                    public final Object invoke(Object obj) {
                        return CheckInRoomRequestScreenKt.CheckInRoomRequestRoute$lambda$13$0(roomRequestViewModel2, b2Var, (String) obj);
                    }
                };
                mVarA.G(objN8);
            }
            Function1 function4 = (Function1) objN8;
            Object objN9 = mVarA.N();
            if (objN9 == aVar.a()) {
                objN9 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.l5
                    public final Object invoke(Object obj) {
                        return CheckInRoomRequestScreenKt.CheckInRoomRequestRoute$lambda$14$0(b2Var2, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN9);
            }
            Function1 function5 = (Function1) objN9;
            Object objN10 = mVarA.N();
            if (objN10 == aVar.a()) {
                objN10 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.m5
                    public final Object invoke() {
                        return CheckInRoomRequestScreenKt.CheckInRoomRequestRoute$lambda$15$0(b2Var2);
                    }
                };
                mVarA.G(objN10);
            }
            Function0 function6 = (Function0) objN10;
            boolean zP4 = mVarA.P(roomRequestViewModel2);
            Object objN11 = mVarA.N();
            if (zP4) {
                z = zCheckInRoomRequestRoute$lambda$2;
            } else {
                z = zCheckInRoomRequestRoute$lambda$2;
                if (objN11 == aVar.a()) {
                }
                Function1 function7 = (Function1) objN11;
                zP = mVarA.P(roomRequestViewModel2) | ((i5 & 112) == 32);
                objN = mVarA.N();
                if (zP || objN == aVar.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.o5
                        public final Object invoke() {
                            return CheckInRoomRequestScreenKt.CheckInRoomRequestRoute$lambda$17$0(roomRequestViewModel2, function0);
                        }
                    };
                    mVarA.G(objN);
                }
                RoomRequestViewModel roomRequestViewModel3 = roomRequestViewModel2;
                CheckInRoomRequestScreen(roomRequestStateCheckInRoomRequestRoute$lambda$0, zCheckInRoomRequestRoute$lambda$8, z, zCheckInRoomRequestRoute$lambda$5, function0, function1, function2, function3, function4, function5, function6, function7, (Function0) objN, mVarA, ((i5 << 9) & 57344) | 819462144, 6);
                if (n1.w.P()) {
                    n1.w.X();
                }
                roomRequestViewModel2 = roomRequestViewModel3;
            }
            objN11 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.n5
                public final Object invoke(Object obj) {
                    return CheckInRoomRequestScreenKt.CheckInRoomRequestRoute$lambda$16$0(roomRequestViewModel2, b2Var2, (String) obj);
                }
            };
            mVarA.G(objN11);
            Function1 function8 = (Function1) objN11;
            zP = mVarA.P(roomRequestViewModel2) | ((i5 & 112) == 32);
            objN = mVarA.N();
            if (zP) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.o5
                    public final Object invoke() {
                        return CheckInRoomRequestScreenKt.CheckInRoomRequestRoute$lambda$17$0(roomRequestViewModel2, function0);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.o5
                    public final Object invoke() {
                        return CheckInRoomRequestScreenKt.CheckInRoomRequestRoute$lambda$17$0(roomRequestViewModel2, function0);
                    }
                };
                mVarA.G(objN);
            }
            RoomRequestViewModel roomRequestViewModel4 = roomRequestViewModel2;
            CheckInRoomRequestScreen(roomRequestStateCheckInRoomRequestRoute$lambda$0, zCheckInRoomRequestRoute$lambda$8, z, zCheckInRoomRequestRoute$lambda$5, function0, function1, function2, function3, function4, function5, function6, function8, (Function0) objN, mVarA, ((i5 << 9) & 57344) | 819462144, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
            roomRequestViewModel2 = roomRequestViewModel4;
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.a5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInRoomRequestScreenKt.CheckInRoomRequestRoute$lambda$18(roomRequestViewModel2, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final RoomRequestState CheckInRoomRequestRoute$lambda$0(n1.v4<RoomRequestState> v4Var) {
        return (RoomRequestState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInRoomRequestRoute$lambda$10$0(RoomRequestViewModel roomRequestViewModel, n1.b2 b2Var) {
        CheckInRoomRequestRoute$lambda$9(b2Var, !CheckInRoomRequestRoute$lambda$8(b2Var));
        roomRequestViewModel.updateRoomOverLocation(CheckInRoomRequestRoute$lambda$8(b2Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInRoomRequestRoute$lambda$11$0(n1.b2 b2Var, boolean z) {
        CheckInRoomRequestRoute$lambda$3(b2Var, !CheckInRoomRequestRoute$lambda$2(b2Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInRoomRequestRoute$lambda$12$0(n1.b2 b2Var) {
        CheckInRoomRequestRoute$lambda$3(b2Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInRoomRequestRoute$lambda$13$0(RoomRequestViewModel roomRequestViewModel, n1.b2 b2Var, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        roomRequestViewModel.updatePrimaryOption(str);
        CheckInRoomRequestRoute$lambda$3(b2Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInRoomRequestRoute$lambda$14$0(n1.b2 b2Var, boolean z) {
        CheckInRoomRequestRoute$lambda$6(b2Var, !CheckInRoomRequestRoute$lambda$5(b2Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInRoomRequestRoute$lambda$15$0(n1.b2 b2Var) {
        CheckInRoomRequestRoute$lambda$6(b2Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInRoomRequestRoute$lambda$16$0(RoomRequestViewModel roomRequestViewModel, n1.b2 b2Var, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        roomRequestViewModel.updateSecondaryOption(str);
        CheckInRoomRequestRoute$lambda$6(b2Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInRoomRequestRoute$lambda$17$0(RoomRequestViewModel roomRequestViewModel, Function0 function0) {
        roomRequestViewModel.onSaveRoomRequests(function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInRoomRequestRoute$lambda$18(RoomRequestViewModel roomRequestViewModel, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        CheckInRoomRequestRoute(roomRequestViewModel, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final boolean CheckInRoomRequestRoute$lambda$2(n1.b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void CheckInRoomRequestRoute$lambda$3(n1.b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    private static final boolean CheckInRoomRequestRoute$lambda$5(n1.b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void CheckInRoomRequestRoute$lambda$6(n1.b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    private static final boolean CheckInRoomRequestRoute$lambda$8(n1.b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void CheckInRoomRequestRoute$lambda$9(n1.b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    public static final void CheckInRoomRequestScreen(@NotNull final RoomRequestState roomRequestState, final boolean z, final boolean z2, final boolean z3, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @NotNull final Function1<? super Boolean, Unit> function2, @NotNull final Function0<Unit> function3, @NotNull final Function1<? super String, Unit> function4, @NotNull final Function1<? super Boolean, Unit> function5, @NotNull final Function0<Unit> function6, @NotNull final Function1<? super String, Unit> function7, @NotNull final Function0<Unit> function8, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(roomRequestState, "state");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onPrioritizeCheck");
        Intrinsics.checkNotNullParameter(function2, "onPrimaryExpandChange");
        Intrinsics.checkNotNullParameter(function3, "onPrimaryDismiss");
        Intrinsics.checkNotNullParameter(function4, "onPrimaryOptionSelected");
        Intrinsics.checkNotNullParameter(function5, "onSecondaryExpandChange");
        Intrinsics.checkNotNullParameter(function6, "onSecondaryDismiss");
        Intrinsics.checkNotNullParameter(function7, "onSecondaryOptionSelected");
        Intrinsics.checkNotNullParameter(function8, "onSave");
        n1.m mVarA = mVar.A(626752664);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(roomRequestState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.t(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.t(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= mVarA.P(function1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= mVarA.P(function2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= mVarA.P(function3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= mVarA.P(function4) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= mVarA.P(function5) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (mVarA.P(function6) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.P(function7) ? 32 : 16;
        }
        int i6 = i4;
        if ((i2 & 384) == 0) {
            i5 = i6 | (mVarA.P(function8) ? 256 : 128);
        } else {
            i5 = i6;
        }
        if (mVarA.e(((i3 & 306783379) == 306783378 && (i5 & 147) == 146) ? false : true, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(626752664, i3, i5, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInRoomRequestScreen (CheckInRoomRequestScreen.kt:94)");
            }
            mVar2 = mVarA;
            jb.f(androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), v1.v.e(-2032142756, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.b5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInRoomRequestScreenKt.CheckInRoomRequestScreen$lambda$0(roomRequestState, function0, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), (Function2) null, (Function2) null, (Function2) null, 0, e3.a.a(R.color.vista_tertiary_gradient_bottom, mVarA, 0), 0L, androidx.compose.foundation.layout.x3.d(x3.h.h(0), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), v1.v.e(-487713049, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.c5
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInRoomRequestScreenKt.CheckInRoomRequestScreen$lambda$1(roomRequestState, z, function1, z2, function2, function3, function4, z3, function7, function5, function6, function8, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVar2, 805306422, 188);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.d5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInRoomRequestScreenKt.CheckInRoomRequestScreen$lambda$2(roomRequestState, z, z2, z3, function0, function1, function2, function3, function4, function5, function6, function7, function8, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInRoomRequestScreen$lambda$0(RoomRequestState roomRequestState, Function0 function0, n1.m mVar, int i) {
        RoomRequestDetailView roomRequestSection;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2032142756, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInRoomRequestScreen.<anonymous> (CheckInRoomRequestScreen.kt:98)");
            }
            RoomRequestContent roomRequestContent = roomRequestState.getRoomRequestContent();
            String title = (roomRequestContent == null || (roomRequestSection = roomRequestContent.getRoomRequestSection()) == null) ? null : roomRequestSection.getTitle();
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
    public static final Unit CheckInRoomRequestScreen$lambda$1(final RoomRequestState roomRequestState, boolean z, Function0 function0, boolean z2, Function1 function1, Function0 function2, Function1 function3, boolean z3, Function1 function4, Function1 function5, Function0 function6, Function0 function7, androidx.compose.foundation.layout.s2 s2Var, n1.m mVar, int i) {
        int i2;
        ErrorScreen generalErrorScreen;
        ErrorScreen generalErrorScreen2;
        Intrinsics.checkNotNullParameter(s2Var, "paddingValues");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(s2Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-487713049, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInRoomRequestScreen.<anonymous> (CheckInRoomRequestScreen.kt:106)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            String description = null;
            androidx.compose.ui.e eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.foundation.layout.p2.l(aVar, s2Var), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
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
            n1.z4.b(mVarA, d0VarI, aVar3.e());
            n1.z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            if (roomRequestState.isLoading()) {
                mVar.s(474184379);
                i1.va.k(wVar.h(aVar, aVar2.e()), 0L, ResortKeyFragment.ALPHA_INVISIBLE, 0L, 0, ResortKeyFragment.ALPHA_INVISIBLE, mVar, 0, 62);
                mVar.q();
            } else {
                if (roomRequestState.getScreenError()) {
                    mVar.s(474327413);
                    RoomRequestContent roomRequestContent = roomRequestState.getRoomRequestContent();
                    String troubleLoadingTitle = (roomRequestContent == null || (generalErrorScreen2 = roomRequestContent.getGeneralErrorScreen()) == null) ? null : generalErrorScreen2.getTroubleLoadingTitle();
                    if (troubleLoadingTitle == null) {
                        troubleLoadingTitle = "";
                    }
                    RoomRequestContent roomRequestContent2 = roomRequestState.getRoomRequestContent();
                    if (roomRequestContent2 != null && (generalErrorScreen = roomRequestContent2.getGeneralErrorScreen()) != null) {
                        description = generalErrorScreen.getTroubleLoadingDescription();
                    }
                    CheckInErrorScreenKt.CheckInErrorScreen(troubleLoadingTitle, description != null ? description : "", v1.v.e(564199367, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g5
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInRoomRequestScreenKt.CheckInRoomRequestScreen$lambda$1$0$0(roomRequestState, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVar, 54), null, mVar, 384, 8);
                    mVar.q();
                } else {
                    mVar.s(474874811);
                    RoomRequestContent roomRequestContent3 = roomRequestState.getRoomRequestContent();
                    RoomRequestDetailView roomRequestSection = roomRequestContent3 != null ? roomRequestContent3.getRoomRequestSection() : null;
                    AccommodationProfile primaryOptionSelected = roomRequestState.getPrimaryOptionSelected();
                    String description2 = primaryOptionSelected != null ? primaryOptionSelected.getDescription() : null;
                    if (description2 == null) {
                        description2 = "";
                    }
                    List<String> accommodationPrimaryOptions = roomRequestState.getAccommodationPrimaryOptions();
                    AccommodationProfile secondaryOptionSelected = roomRequestState.getSecondaryOptionSelected();
                    description = secondaryOptionSelected != null ? secondaryOptionSelected.getDescription() : null;
                    RoomRequestForm(null, roomRequestSection, z, function0, description2, z2, accommodationPrimaryOptions, function1, function2, function3, description == null ? "" : description, z3, roomRequestState.getAccommodationSecondaryOptions(), function4, function5, function6, function7, mVar, 0, 0, 1);
                    mVar.q();
                }
            }
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInRoomRequestScreen$lambda$1$0$0(RoomRequestState roomRequestState, n1.m mVar, int i) {
        ErrorScreen generalErrorScreen;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(564199367, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInRoomRequestScreen.<anonymous>.<anonymous>.<anonymous> (CheckInRoomRequestScreen.kt:118)");
            }
            RoomRequestContent roomRequestContent = roomRequestState.getRoomRequestContent();
            String tryAgainButtonText = (roomRequestContent == null || (generalErrorScreen = roomRequestContent.getGeneralErrorScreen()) == null) ? null : generalErrorScreen.getTryAgainButtonText();
            if (tryAgainButtonText == null) {
                tryAgainButtonText = "";
            }
            CheckInErrorScreenKt.CheckInErrorPrimaryButton(tryAgainButtonText, null, mVar, 0, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInRoomRequestScreen$lambda$2(RoomRequestState roomRequestState, boolean z, boolean z2, boolean z3, Function0 function0, Function0 function1, Function1 function2, Function0 function3, Function1 function4, Function1 function5, Function0 function6, Function1 function7, Function0 function8, int i, int i2, n1.m mVar, int i3) {
        CheckInRoomRequestScreen(roomRequestState, z, z2, z3, function0, function1, function2, function3, function4, function5, function6, function7, function8, mVar, n1.b3.a(i | 1), n1.b3.a(i2));
        return Unit.INSTANCE;
    }

    public static final void CheckInRoomRequestScreenPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1210627249);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1210627249, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInRoomRequestScreenPreview (CheckInRoomRequestScreen.kt:236)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInRoomRequestScreenKt.INSTANCE.m339getLambda$2069187192$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.z4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInRoomRequestScreenKt.CheckInRoomRequestScreenPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInRoomRequestScreenPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInRoomRequestScreenPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void RoomRequestForm(androidx.compose.ui.e eVar, final RoomRequestDetailView roomRequestDetailView, final boolean z, final Function0<Unit> function0, final String str, final boolean z2, final List<String> list, final Function1<? super Boolean, Unit> function1, final Function0<Unit> function2, final Function1<? super String, Unit> function3, final String str2, final boolean z3, final List<String> list2, final Function1<? super String, Unit> function4, final Function1<? super Boolean, Unit> function5, final Function0<Unit> function6, final Function0<Unit> function7, n1.m mVar, final int i, final int i2, final int i3) {
        androidx.compose.ui.e eVar2;
        int i4;
        int i5;
        final androidx.compose.ui.e eVar3;
        n1.m mVarA = mVar.A(-1678585595);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i4 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= mVarA.changed(roomRequestDetailView) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= mVarA.t(z) ? 256 : 128;
        }
        int i7 = i4;
        if ((i & 3072) == 0) {
            i7 |= mVarA.P(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i7 |= mVarA.changed(str) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((i & 196608) == 0) {
            i7 |= mVarA.t(z2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i7 |= mVarA.P(list) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i7 |= mVarA.P(function1) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i7 |= mVarA.P(function2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i7 |= mVarA.P(function3) ? 536870912 : 268435456;
        }
        int i8 = i7;
        if ((i2 & 6) == 0) {
            i5 = i2 | (mVarA.changed(str2) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= mVarA.t(z3) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= mVarA.P(list2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= mVarA.P(function4) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= mVarA.P(function5) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((i2 & 196608) == 0) {
            i5 |= mVarA.P(function6) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= mVarA.P(function7) ? 1048576 : 524288;
        }
        int i9 = i5;
        if (mVarA.e(((i8 & 306783379) == 306783378 && (599187 & i9) == 599186) ? false : true, i8 & 1)) {
            androidx.compose.ui.e eVar4 = i6 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-1678585595, i8, i9, "com.disney.wdpro.eservices_ui.olci.ui.screens.RoomRequestForm (CheckInRoomRequestScreen.kt:167)");
            }
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_primary, mVarA, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarD);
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
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            float f = 12;
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar2, x3.h.h(f)), mVarA, 6);
            String prioritizeTitle = roomRequestDetailView != null ? roomRequestDetailView.getPrioritizeTitle() : null;
            if (prioritizeTitle == null) {
                prioritizeTitle = "";
            }
            float f2 = 16;
            androidx.compose.ui.e eVar5 = eVar4;
            jg.j(prioritizeTitle, androidx.compose.foundation.layout.p2.p(aVar2, x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null), e3.a.a(R.color.vista_on_surface, mVarA, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().w(), mVarA, 48, 0, 131064);
            String prioritizeDescription = roomRequestDetailView != null ? roomRequestDetailView.getPrioritizeDescription() : null;
            String str3 = prioritizeDescription == null ? "" : prioritizeDescription;
            boolean z4 = (i8 & 7168) == 2048;
            Object objN = mVarA.N();
            if (z4 || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.e5
                    public final Object invoke(Object obj) {
                        return CheckInRoomRequestScreenKt.RoomRequestForm$lambda$0$0$0(function0, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN);
            }
            int i10 = i8 >> 3;
            CheckInCheckBoxKt.m302CheckInCheckBoxIW66GUw(str3, z, (Function1) objN, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 0L, androidx.compose.foundation.layout.p2.n(aVar2, x3.h.h(f2)), mVarA, (i10 & 112) | 1572864, 56);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar2, x3.h.h(f)), mVarA, 6);
            String requestLabel = roomRequestDetailView != null ? roomRequestDetailView.getRequestLabel() : null;
            jg.j(requestLabel == null ? "" : requestLabel, androidx.compose.foundation.layout.p2.p(aVar2, x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null), e3.a.a(R.color.vista_on_surface, mVarA, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().w(), mVarA, 48, 0, 131064);
            mVarA = mVarA;
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar2, x3.h.h(f2)), mVarA, 6);
            androidx.compose.ui.e eVarP = androidx.compose.foundation.layout.p2.p(aVar2, x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
            String roomRequestPlaceholder1 = roomRequestDetailView != null ? roomRequestDetailView.getRoomRequestPlaceholder1() : null;
            if (roomRequestPlaceholder1 == null) {
                roomRequestPlaceholder1 = "";
            }
            int i11 = i8 >> 9;
            int i12 = i8 >> 6;
            CheckInDropDownMenuKt.DropdownMenu(eVarP, str, roomRequestPlaceholder1, list, z2, function1, function2, function3, mVarA, (i11 & 7168) | (i11 & 112) | 6 | (i10 & 57344) | (458752 & i12) | (3670016 & i12) | (i12 & 29360128), 0);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar2, x3.h.h(f)), mVarA, 6);
            androidx.compose.ui.e eVarP2 = androidx.compose.foundation.layout.p2.p(aVar2, x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
            String roomRequestPlaceholder2 = roomRequestDetailView != null ? roomRequestDetailView.getRoomRequestPlaceholder2() : null;
            if (roomRequestPlaceholder2 == null) {
                roomRequestPlaceholder2 = "";
            }
            int i13 = i9 << 3;
            CheckInDropDownMenuKt.DropdownMenu(eVarP2, str2, roomRequestPlaceholder2, list2, z3, function5, function6, function4, mVarA, (i13 & 3670016) | (i13 & 112) | 6 | (i13 & 7168) | ((i9 << 9) & 57344) | (458752 & i13) | ((i9 << 12) & 29360128), 0);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar2, x3.h.h(f2)), mVarA, 6);
            String informationalText = roomRequestDetailView != null ? roomRequestDetailView.getInformationalText() : null;
            if (informationalText == null) {
                informationalText = "";
            }
            CheckInTextFieldKt.SupportingInfo(informationalText, androidx.compose.foundation.layout.p2.p(aVar2, x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null), mVarA, 48, 0);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.f0.c(g0Var, aVar2, 1.0f, false, 2, (Object) null), mVarA, 0);
            androidx.compose.ui.e eVarI = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(androidx.compose.foundation.layout.p2.n(aVar2, x3.h.h(f2)), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(56));
            String primaryButtonText = roomRequestDetailView != null ? roomRequestDetailView.getPrimaryButtonText() : null;
            CheckInButtonKt.CheckInButton(function7, primaryButtonText == null ? "" : primaryButtonText, eVarI, null, mVarA, ((i9 >> 18) & 14) | 384, 8);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar5;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.f5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInRoomRequestScreenKt.RoomRequestForm$lambda$1(eVar3, roomRequestDetailView, z, function0, str, z2, list, function1, function2, function3, str2, z3, list2, function4, function5, function6, function7, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoomRequestForm$lambda$0$0$0(Function0 function0, boolean z) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoomRequestForm$lambda$1(androidx.compose.ui.e eVar, RoomRequestDetailView roomRequestDetailView, boolean z, Function0 function0, String str, boolean z2, List list, Function1 function1, Function0 function2, Function1 function3, String str2, boolean z3, List list2, Function1 function4, Function1 function5, Function0 function6, Function0 function7, int i, int i2, int i3, n1.m mVar, int i4) {
        RoomRequestForm(eVar, roomRequestDetailView, z, function0, str, z2, list, function1, function2, function3, str2, z3, list2, function4, function5, function6, function7, mVar, n1.b3.a(i | 1), n1.b3.a(i2), i3);
        return Unit.INSTANCE;
    }
}

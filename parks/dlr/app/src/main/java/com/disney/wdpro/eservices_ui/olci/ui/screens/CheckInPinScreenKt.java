package com.disney.wdpro.eservices_ui.olci.ui.screens;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import com.disney.wdpro.eservices_ui.key.actions.ActivationAction;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PinsContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsAlertModal;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsDetailViewCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsErrors;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButtonKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCheckBoxKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInConfirmationAlertViewKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorBannerKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCardKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextFieldKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBarKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.LocalViewModelFactoryKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.PinCardState;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.PinsStateUI;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.PinsValidationInput;
import com.disney.wdpro.eservices_ui.olci.ui.theme.OlciDimens;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import com.disney.wdpro.eservices_ui.olci.viewmodels.PinsViewModel;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import i1.gf;
import i1.jb;
import i1.jg;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0083\u0001\u0010\u0012\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001as\u0010\u001d\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\r2\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\tH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a0\u0010\"\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001b2\u0017\u0010!\u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00030\r¢\u0006\u0002\b H\u0003¢\u0006\u0004\b\"\u0010#\u001as\u0010$\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\r2\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\tH\u0007¢\u0006\u0004\b$\u0010\u001e\u001as\u0010%\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\r2\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\tH\u0007¢\u0006\u0004\b%\u0010\u001e\u001am\u0010&\u001a\u00020\u0003*\u00020\u001f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\r2\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b&\u0010'\u001aU\u0010-\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u00142\b\u0010+\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u000b2\u001e\u0010,\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\tH\u0007¢\u0006\u0004\b-\u0010.\u001a\u000f\u0010/\u001a\u00020\u0003H\u0007¢\u0006\u0004\b/\u00100\u001a\u000f\u00101\u001a\u00020\u0003H\u0007¢\u0006\u0004\b1\u00100¨\u00062²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/PinsViewModel;", "viewModel", "Lkotlin/Function0;", "", "onBack", "CheckInPinRoute", "(Lcom/disney/wdpro/eservices_ui/olci/viewmodels/PinsViewModel;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsStateUI;", "pinsState", "Lkotlin/Function3;", "", "", "onPinValueChange", "Lkotlin/Function1;", "onCheckedChange", "onConfirmDialog", "onDismissDialog", "onSavePins", "CheckInPinScreen", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsStateUI;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsDetailViewCopies;", "pinsScreenCopies", "", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinCardState;", "guestList", "isDataIncomplete", "isChecked", "Landroidx/compose/foundation/lazy/LazyListState;", "scrollState", "CheckInPinsContent", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsDetailViewCopies;Ljava/util/List;ZZLandroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "Landroidx/compose/foundation/lazy/LazyListScope;", "Lkotlin/ExtensionFunctionType;", ActivationAction.CONTENT, "CheckInPinsScrollableList", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "CheckInPinsLazyColumn", "CheckInPinsContentButtonBottom", "checkInPinsLazyColumnItems", "(Landroidx/compose/foundation/lazy/LazyListScope;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsDetailViewCopies;Ljava/util/List;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "Landroidx/compose/ui/e;", "modifier", "headerCopies", "mainGuest", "onPinsChanged", "CheckInPinsHeader", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsDetailViewCopies;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinCardState;ZLkotlin/jvm/functions/Function3;Ln1/m;II)V", "CheckInPinScreenPreview", "(Ln1/m;I)V", "CheckInPinScreenTwoItemsPreview", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInPinScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInPinScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInPinScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 13 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 14 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,596:1\n75#2:597\n68#3:598\n57#3,10:599\n1282#4,6:609\n1282#4,6:615\n1282#4,6:621\n1282#4,6:627\n1282#4,6:633\n1282#4,6:639\n1282#4,6:645\n1282#4,6:651\n1282#4,6:713\n1282#4,6:719\n1282#4,6:725\n1282#4,6:777\n295#5,2:657\n1761#5,3:659\n295#5,2:662\n774#5:664\n865#5,2:665\n204#6,13:667\n87#7,6:680\n94#7:734\n80#8,6:686\n87#8,3:701\n90#8,2:710\n94#8:733\n80#8,6:746\n87#8,3:761\n90#8,2:770\n94#8:775\n80#8,6:793\n87#8,3:808\n90#8,2:817\n94#8:822\n391#9,9:692\n400#9:712\n401#9,2:731\n391#9,9:752\n400#9,3:772\n391#9,9:799\n400#9,3:819\n4360#10,6:704\n4360#10,6:764\n4360#10,6:811\n85#11:735\n70#12:736\n67#12,9:737\n77#12:776\n99#13:783\n96#13,9:784\n106#13:823\n434#14:824\n507#14,5:825\n434#14:830\n507#14,5:831\n*S KotlinDebug\n*F\n+ 1 CheckInPinScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInPinScreenKt\n*L\n64#1:597\n64#1:598\n64#1:599,10\n72#1:609,6\n79#1:615,6\n85#1:621,6\n88#1:627,6\n82#1:633,6\n179#1:639,6\n234#1:645,6\n257#1:651,6\n413#1:713,6\n417#1:719,6\n425#1:725,6\n298#1:777,6\n278#1:657,2\n289#1:659,3\n292#1:662,2\n321#1:664\n321#1:665,2\n322#1:667,13\n371#1:680,6\n371#1:734\n371#1:686,6\n371#1:701,3\n371#1:710,2\n371#1:733\n139#1:746,6\n139#1:761,3\n139#1:770,2\n139#1:775\n307#1:793,6\n307#1:808,3\n307#1:817,2\n307#1:822\n371#1:692,9\n371#1:712\n371#1:731,2\n139#1:752,9\n139#1:772,3\n307#1:799,9\n307#1:819,3\n371#1:704,6\n139#1:764,6\n307#1:811,6\n67#1:735\n139#1:736\n139#1:737,9\n139#1:776\n307#1:783\n307#1:784,9\n307#1:823\n414#1:824\n414#1:825,5\n418#1:830\n418#1:831,5\n*E\n"})
public final class CheckInPinScreenKt {
    /* JADX WARN: Code duplicated, block: B:50:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:58:0x0106  */
    /* JADX WARN: Code duplicated, block: B:60:0x010e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0123  */
    /* JADX WARN: Code duplicated, block: B:65:0x012b  */
    /* JADX WARN: Code duplicated, block: B:68:0x013d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0147  */
    /* JADX WARN: Code duplicated, block: B:73:0x014f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0163  */
    /* JADX WARN: Code duplicated, block: B:78:0x016b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0185  */
    public static final void CheckInPinRoute(@Nullable PinsViewModel pinsViewModel, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        PinsViewModel pinsViewModel2;
        int i3;
        n1.m mVar2;
        final PinsViewModel pinsViewModel3;
        n1.m mVar3;
        int i4;
        n1.m mVar4;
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
        Intrinsics.checkNotNullParameter(function0, "onBack");
        n1.m mVarA = mVar.A(-1589973140);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                pinsViewModel2 = pinsViewModel;
                int i5 = mVarA.P(pinsViewModel2) ? 4 : 2;
                i3 = i5 | i;
            } else {
                pinsViewModel2 = pinsViewModel;
            }
            i3 = i5 | i;
        } else {
            pinsViewModel2 = pinsViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if ((i2 & 1) != 0) {
                    androidx.lifecycle.u1.c cVar = (androidx.lifecycle.u1.c) mVarA.l(LocalViewModelFactoryKt.getLocalOlciViewModelFactory());
                    androidx.lifecycle.s sVarC = a6.b.a.c(mVarA, 6);
                    if (sVarC == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    mVar3 = mVarA;
                    pinsViewModel2 = (PinsViewModel) a6.d.c(Reflection.getOrCreateKotlinClass(PinsViewModel.class), sVarC, (String) null, cVar, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVar3, 0, 0);
                    i3 &= -15;
                }
                pinsViewModel3 = pinsViewModel2;
                i4 = i3;
                mVar3.H();
                if (n1.w.P()) {
                    n1.w.Y(-1589973140, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinRoute (CheckInPinScreen.kt:65)");
                }
                mVar4 = mVar3;
                PinsStateUI pinsStateUICheckInPinRoute$lambda$0 = CheckInPinRoute$lambda$0(w5.a.a(pinsViewModel3.getPinsState(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVar4, 0, 7));
                zP = mVar4.P(pinsViewModel3);
                objN = mVar4.N();
                if (zP || objN == n1.m.a.a()) {
                    objN = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$1$0(pinsViewModel3, (String) obj, (String) obj2, ((Boolean) obj3).booleanValue());
                        }
                    };
                    mVar4.G(objN);
                }
                Function3 function3 = (Function3) objN;
                zP2 = mVar4.P(pinsViewModel3);
                objN2 = mVar4.N();
                if (zP2 || objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q3
                        public final Object invoke(Object obj) {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$2$0(pinsViewModel3, ((Boolean) obj).booleanValue());
                        }
                    };
                    mVar4.G(objN2);
                }
                Function1 function1 = (Function1) objN2;
                zP3 = mVar4.P(pinsViewModel3);
                objN3 = mVar4.N();
                if (zP3 || objN3 == n1.m.a.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r3
                        public final Object invoke() {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$3$0(pinsViewModel3);
                        }
                    };
                    mVar4.G(objN3);
                }
                Function0 function2 = (Function0) objN3;
                int i6 = i4 & 112;
                zP4 = mVar4.P(pinsViewModel3) | (i6 == 32);
                objN4 = mVar4.N();
                if (zP4 || objN4 == n1.m.a.a()) {
                    objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s3
                        public final Object invoke() {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$4$0(pinsViewModel3, function0);
                        }
                    };
                    mVar4.G(objN4);
                }
                Function0 function4 = (Function0) objN4;
                zP5 = mVar4.P(pinsViewModel3);
                objN5 = mVar4.N();
                if (zP5 || objN5 == n1.m.a.a()) {
                    objN5 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t3
                        public final Object invoke() {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$5$0(pinsViewModel3);
                        }
                    };
                    mVar4.G(objN5);
                }
                CheckInPinScreen(pinsStateUICheckInPinRoute$lambda$0, function0, function3, function1, function2, function4, (Function0) objN5, mVar4, i6);
                mVar2 = mVar4;
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA.n();
                if ((i2 & 1) != 0) {
                    pinsViewModel3 = pinsViewModel2;
                    i4 = i3 & (-15);
                    mVar3 = mVarA;
                }
                mVar3.H();
                if (n1.w.P()) {
                    n1.w.Y(-1589973140, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinRoute (CheckInPinScreen.kt:65)");
                }
                mVar4 = mVar3;
                PinsStateUI pinsStateUICheckInPinRoute$lambda$1 = CheckInPinRoute$lambda$0(w5.a.a(pinsViewModel3.getPinsState(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVar4, 0, 7));
                zP = mVar4.P(pinsViewModel3);
                objN = mVar4.N();
                if (zP) {
                    objN = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$1$0(pinsViewModel3, (String) obj, (String) obj2, ((Boolean) obj3).booleanValue());
                        }
                    };
                    mVar4.G(objN);
                } else {
                    objN = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$1$0(pinsViewModel3, (String) obj, (String) obj2, ((Boolean) obj3).booleanValue());
                        }
                    };
                    mVar4.G(objN);
                }
                Function3 function5 = (Function3) objN;
                zP2 = mVar4.P(pinsViewModel3);
                objN2 = mVar4.N();
                if (zP2) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q3
                        public final Object invoke(Object obj) {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$2$0(pinsViewModel3, ((Boolean) obj).booleanValue());
                        }
                    };
                    mVar4.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q3
                        public final Object invoke(Object obj) {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$2$0(pinsViewModel3, ((Boolean) obj).booleanValue());
                        }
                    };
                    mVar4.G(objN2);
                }
                Function1 function6 = (Function1) objN2;
                zP3 = mVar4.P(pinsViewModel3);
                objN3 = mVar4.N();
                if (zP3) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r3
                        public final Object invoke() {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$3$0(pinsViewModel3);
                        }
                    };
                    mVar4.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r3
                        public final Object invoke() {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$3$0(pinsViewModel3);
                        }
                    };
                    mVar4.G(objN3);
                }
                Function0 function7 = (Function0) objN3;
                int i7 = i4 & 112;
                zP4 = mVar4.P(pinsViewModel3) | (i7 == 32);
                objN4 = mVar4.N();
                if (zP4) {
                    objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s3
                        public final Object invoke() {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$4$0(pinsViewModel3, function0);
                        }
                    };
                    mVar4.G(objN4);
                } else {
                    objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s3
                        public final Object invoke() {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$4$0(pinsViewModel3, function0);
                        }
                    };
                    mVar4.G(objN4);
                }
                Function0 function8 = (Function0) objN4;
                zP5 = mVar4.P(pinsViewModel3);
                objN5 = mVar4.N();
                if (zP5) {
                    objN5 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t3
                        public final Object invoke() {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$5$0(pinsViewModel3);
                        }
                    };
                    mVar4.G(objN5);
                } else {
                    objN5 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t3
                        public final Object invoke() {
                            return CheckInPinScreenKt.CheckInPinRoute$lambda$5$0(pinsViewModel3);
                        }
                    };
                    mVar4.G(objN5);
                }
                CheckInPinScreen(pinsStateUICheckInPinRoute$lambda$1, function0, function5, function6, function7, function8, (Function0) objN5, mVar4, i7);
                mVar2 = mVar4;
                if (n1.w.P()) {
                    n1.w.X();
                }
            }
            mVar3 = mVarA;
            pinsViewModel3 = pinsViewModel2;
            i4 = i3;
            mVar3.H();
            if (n1.w.P()) {
                n1.w.Y(-1589973140, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinRoute (CheckInPinScreen.kt:65)");
            }
            mVar4 = mVar3;
            PinsStateUI pinsStateUICheckInPinRoute$lambda$2 = CheckInPinRoute$lambda$0(w5.a.a(pinsViewModel3.getPinsState(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVar4, 0, 7));
            zP = mVar4.P(pinsViewModel3);
            objN = mVar4.N();
            if (zP) {
                objN = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInPinScreenKt.CheckInPinRoute$lambda$1$0(pinsViewModel3, (String) obj, (String) obj2, ((Boolean) obj3).booleanValue());
                    }
                };
                mVar4.G(objN);
            } else {
                objN = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInPinScreenKt.CheckInPinRoute$lambda$1$0(pinsViewModel3, (String) obj, (String) obj2, ((Boolean) obj3).booleanValue());
                    }
                };
                mVar4.G(objN);
            }
            Function3 function9 = (Function3) objN;
            zP2 = mVar4.P(pinsViewModel3);
            objN2 = mVar4.N();
            if (zP2) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q3
                    public final Object invoke(Object obj) {
                        return CheckInPinScreenKt.CheckInPinRoute$lambda$2$0(pinsViewModel3, ((Boolean) obj).booleanValue());
                    }
                };
                mVar4.G(objN2);
            } else {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q3
                    public final Object invoke(Object obj) {
                        return CheckInPinScreenKt.CheckInPinRoute$lambda$2$0(pinsViewModel3, ((Boolean) obj).booleanValue());
                    }
                };
                mVar4.G(objN2);
            }
            Function1 function10 = (Function1) objN2;
            zP3 = mVar4.P(pinsViewModel3);
            objN3 = mVar4.N();
            if (zP3) {
                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r3
                    public final Object invoke() {
                        return CheckInPinScreenKt.CheckInPinRoute$lambda$3$0(pinsViewModel3);
                    }
                };
                mVar4.G(objN3);
            } else {
                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r3
                    public final Object invoke() {
                        return CheckInPinScreenKt.CheckInPinRoute$lambda$3$0(pinsViewModel3);
                    }
                };
                mVar4.G(objN3);
            }
            Function0 function11 = (Function0) objN3;
            int i8 = i4 & 112;
            zP4 = mVar4.P(pinsViewModel3) | (i8 == 32);
            objN4 = mVar4.N();
            if (zP4) {
                objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s3
                    public final Object invoke() {
                        return CheckInPinScreenKt.CheckInPinRoute$lambda$4$0(pinsViewModel3, function0);
                    }
                };
                mVar4.G(objN4);
            } else {
                objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s3
                    public final Object invoke() {
                        return CheckInPinScreenKt.CheckInPinRoute$lambda$4$0(pinsViewModel3, function0);
                    }
                };
                mVar4.G(objN4);
            }
            Function0 function12 = (Function0) objN4;
            zP5 = mVar4.P(pinsViewModel3);
            objN5 = mVar4.N();
            if (zP5) {
                objN5 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t3
                    public final Object invoke() {
                        return CheckInPinScreenKt.CheckInPinRoute$lambda$5$0(pinsViewModel3);
                    }
                };
                mVar4.G(objN5);
            } else {
                objN5 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t3
                    public final Object invoke() {
                        return CheckInPinScreenKt.CheckInPinRoute$lambda$5$0(pinsViewModel3);
                    }
                };
                mVar4.G(objN5);
            }
            CheckInPinScreen(pinsStateUICheckInPinRoute$lambda$2, function0, function9, function10, function11, function12, (Function0) objN5, mVar4, i8);
            mVar2 = mVar4;
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            pinsViewModel3 = pinsViewModel2;
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.u3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinScreenKt.CheckInPinRoute$lambda$6(pinsViewModel3, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final PinsStateUI CheckInPinRoute$lambda$0(n1.v4<PinsStateUI> v4Var) {
        return (PinsStateUI) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinRoute$lambda$1$0(PinsViewModel pinsViewModel, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(str2, "input");
        pinsViewModel.onPinChanged(str, str2, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinRoute$lambda$2$0(PinsViewModel pinsViewModel, boolean z) {
        pinsViewModel.onCheckBoxCheck(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinRoute$lambda$3$0(PinsViewModel pinsViewModel) {
        pinsViewModel.toogleDialogVisibility();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinRoute$lambda$4$0(PinsViewModel pinsViewModel, Function0 function0) {
        pinsViewModel.onSavePins(function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinRoute$lambda$5$0(PinsViewModel pinsViewModel) {
        pinsViewModel.validatePinData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinRoute$lambda$6(PinsViewModel pinsViewModel, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        CheckInPinRoute(pinsViewModel, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void CheckInPinScreen(@NotNull final PinsStateUI pinsStateUI, @NotNull final Function0<Unit> function0, @NotNull final Function3<? super String, ? super String, ? super Boolean, Unit> function3, @NotNull final Function1<? super Boolean, Unit> function1, @NotNull final Function0<Unit> function2, @NotNull final Function0<Unit> function4, @NotNull final Function0<Unit> function5, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(pinsStateUI, "pinsState");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function3, "onPinValueChange");
        Intrinsics.checkNotNullParameter(function1, "onCheckedChange");
        Intrinsics.checkNotNullParameter(function2, "onConfirmDialog");
        Intrinsics.checkNotNullParameter(function4, "onDismissDialog");
        Intrinsics.checkNotNullParameter(function5, "onSavePins");
        n1.m mVarA = mVar.A(830743260);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(pinsStateUI) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function4) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= mVarA.P(function5) ? 1048576 : 524288;
        }
        if (mVarA.e((599187 & i2) != 599186, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(830743260, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinScreen (CheckInPinScreen.kt:106)");
            }
            final LazyListState lazyListStateC = androidx.compose.foundation.lazy.b.c(0, 0, mVarA, 0, 3);
            mVar2 = mVarA;
            jb.f((androidx.compose.ui.e) null, v1.v.e(-340919400, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.c3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinScreenKt.CheckInPinScreen$lambda$0(pinsStateUI, function0, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), v1.v.e(-1378035977, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.d3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinScreenKt.CheckInPinScreen$lambda$1(pinsStateUI, function5, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), (Function2) null, (Function2) null, 0, e3.a.a(R.color.mb_white, mVarA, 0), 0L, androidx.compose.foundation.layout.c4.f(androidx.compose.foundation.layout.u3.a, mVarA, 6), v1.v.e(-910431251, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.e3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInPinScreenKt.CheckInPinScreen$lambda$2(pinsStateUI, function2, function4, lazyListStateC, function1, function3, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVar2, 805306800, 185);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinScreenKt.CheckInPinScreen$lambda$3(pinsStateUI, function0, function3, function1, function2, function4, function5, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinScreen$lambda$0(PinsStateUI pinsStateUI, Function0 function0, n1.m mVar, int i) {
        PinsDetailViewCopies copies;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-340919400, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinScreen.<anonymous> (CheckInPinScreen.kt:111)");
            }
            PinsContent data = pinsStateUI.getData();
            String title = (data == null || (copies = data.getCopies()) == null) ? null : copies.getTitle();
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
    public static final Unit CheckInPinScreen$lambda$1(final PinsStateUI pinsStateUI, final Function0 function0, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1378035977, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinScreen.<anonymous> (CheckInPinScreen.kt:119)");
            }
            if (androidx.compose.foundation.layout.c4.h(androidx.compose.foundation.layout.u3.a, mVar, 6)) {
                mVar.s(-1777391189);
            } else {
                mVar.s(-1772306476);
                gf.c((androidx.compose.ui.e) null, (androidx.compose.ui.graphics.x1) null, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(282773633, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.f3
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInPinScreenKt.CheckInPinScreen$lambda$1$0(pinsStateUI, function0, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final Unit CheckInPinScreen$lambda$1$0(PinsStateUI pinsStateUI, Function0 function0, n1.m mVar, int i) {
        PinsDetailViewCopies copies;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(282773633, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinScreen.<anonymous>.<anonymous> (CheckInPinScreen.kt:121)");
            }
            long jA = e3.a.a(R.color.vista_divider_over_save_button, mVar, 0);
            OlciDimens olciDimens = OlciDimens.INSTANCE;
            float fM346getDividerThicknessD9Ej5fM = olciDimens.m346getDividerThicknessD9Ej5fM();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            i1.f6.c(androidx.compose.foundation.layout.p2.r(aVar, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, olciDimens.m352getSpacingXLargeD9Ej5fM(), 7, (Object) null), fM346getDividerThicknessD9Ej5fM, jA, mVar, 54, 0);
            String primaryButtonText = null;
            androidx.compose.ui.e eVarI = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(androidx.compose.foundation.layout.p2.n(aVar, olciDimens.m349getSpacingMediumD9Ej5fM()), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), olciDimens.m345getButtonHeightD9Ej5fM());
            PinsContent data = pinsStateUI.getData();
            if (data != null && (copies = data.getCopies()) != null) {
                primaryButtonText = copies.getPrimaryButtonText();
            }
            if (primaryButtonText == null) {
                primaryButtonText = "";
            }
            CheckInButtonKt.CheckInButton(function0, primaryButtonText, eVarI, null, mVar, 384, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinScreen$lambda$2(PinsStateUI pinsStateUI, Function0 function0, Function0 function1, LazyListState lazyListState, Function1 function2, Function3 function3, androidx.compose.foundation.layout.s2 s2Var, n1.m mVar, int i) {
        int i2;
        PinsDetailViewCopies copies;
        PinsAlertModal alertModal;
        PinsDetailViewCopies copies2;
        PinsAlertModal alertModal2;
        PinsDetailViewCopies copies3;
        PinsAlertModal alertModal3;
        PinsDetailViewCopies copies4;
        PinsAlertModal alertModal4;
        n1.m mVar2 = mVar;
        Intrinsics.checkNotNullParameter(s2Var, "paddingValues");
        if ((i & 6) == 0) {
            i2 = i | (mVar2.changed(s2Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar2.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-910431251, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinScreen.<anonymous> (CheckInPinScreen.kt:138)");
            }
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(androidx.compose.foundation.layout.p2.l(androidx.compose.ui.e.a, s2Var), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.mb_white, mVar2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF = mVar2.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, eVarD);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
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
            n1.z4.b(mVarA, d0VarI, aVar.e());
            n1.z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            if (pinsStateUI.getShowConfirmDialog()) {
                mVar2.s(-1213815036);
                PinsContent data = pinsStateUI.getData();
                String title = (data == null || (copies4 = data.getCopies()) == null || (alertModal4 = copies4.getAlertModal()) == null) ? null : alertModal4.getTitle();
                if (title == null) {
                    title = "";
                }
                PinsContent data2 = pinsStateUI.getData();
                String message = (data2 == null || (copies3 = data2.getCopies()) == null || (alertModal3 = copies3.getAlertModal()) == null) ? null : alertModal3.getMessage();
                if (message == null) {
                    message = "";
                }
                PinsContent data3 = pinsStateUI.getData();
                String cancelButtonText = (data3 == null || (copies2 = data3.getCopies()) == null || (alertModal2 = copies2.getAlertModal()) == null) ? null : alertModal2.getCancelButtonText();
                if (cancelButtonText == null) {
                    cancelButtonText = "";
                }
                PinsContent data4 = pinsStateUI.getData();
                String confirmButtonText = (data4 == null || (copies = data4.getCopies()) == null || (alertModal = copies.getAlertModal()) == null) ? null : alertModal.getConfirmButtonText();
                if (confirmButtonText == null) {
                    confirmButtonText = "";
                }
                CheckInConfirmationAlertViewKt.CheckInConfirmationAlertView(title, message, cancelButtonText, function0, confirmButtonText, function1, mVar, 0);
                mVar2 = mVar;
            } else {
                mVar2.s(-1219915185);
            }
            mVar2.q();
            PinsContent data5 = pinsStateUI.getData();
            CheckInPinsContent(data5 != null ? data5.getCopies() : null, pinsStateUI.getGuestPinCard(), pinsStateUI.isIncompleteDataError(), pinsStateUI.isOnePinForAll(), lazyListState, function2, function3, mVar2, 0);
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
    public static final Unit CheckInPinScreen$lambda$3(PinsStateUI pinsStateUI, Function0 function0, Function3 function3, Function1 function1, Function0 function2, Function0 function4, Function0 function5, int i, n1.m mVar, int i2) {
        CheckInPinScreen(pinsStateUI, function0, function3, function1, function2, function4, function5, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInPinScreenPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1578882321);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1578882321, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinScreenPreview (CheckInPinScreen.kt:436)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInPinScreenKt.INSTANCE.m337getLambda$1966054424$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.u2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinScreenKt.CheckInPinScreenPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinScreenPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInPinScreenPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInPinScreenTwoItemsPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(874799109);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(874799109, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinScreenTwoItemsPreview (CheckInPinScreen.kt:523)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInPinScreenKt.INSTANCE.m338getLambda$404477988$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinScreenKt.CheckInPinScreenTwoItemsPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinScreenTwoItemsPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInPinScreenTwoItemsPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInPinsContent(@Nullable final PinsDetailViewCopies pinsDetailViewCopies, @NotNull final List<PinCardState> list, final boolean z, final boolean z2, @NotNull final LazyListState lazyListState, @NotNull final Function1<? super Boolean, Unit> function1, @NotNull final Function3<? super String, ? super String, ? super Boolean, Unit> function3, @Nullable n1.m mVar, final int i) {
        PinsDetailViewCopies pinsDetailViewCopies2;
        int i2;
        boolean z3;
        Intrinsics.checkNotNullParameter(list, "guestList");
        Intrinsics.checkNotNullParameter(lazyListState, "scrollState");
        Intrinsics.checkNotNullParameter(function1, "onCheckedChange");
        Intrinsics.checkNotNullParameter(function3, "onPinValueChange");
        n1.m mVarA = mVar.A(-1385896083);
        if ((i & 6) == 0) {
            pinsDetailViewCopies2 = pinsDetailViewCopies;
            i2 = (mVarA.changed(pinsDetailViewCopies2) ? 4 : 2) | i;
        } else {
            pinsDetailViewCopies2 = pinsDetailViewCopies;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.t(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            z3 = z2;
            i2 |= mVarA.t(z3) ? 2048 : 1024;
        } else {
            z3 = z2;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.changed(lazyListState) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= mVarA.P(function3) ? 1048576 : 524288;
        }
        if (mVarA.e((599187 & i2) != 599186, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1385896083, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinsContent (CheckInPinScreen.kt:176)");
            }
            if (z) {
                mVarA.s(290725826);
                boolean z4 = (57344 & i2) == 16384;
                Object objN = mVarA.N();
                if (z4 || objN == n1.m.a.a()) {
                    objN = new CheckInPinScreenKt$CheckInPinsContent$1$1(lazyListState, null);
                    mVarA.G(objN);
                }
                n1.z0.g(lazyListState, (Function2) objN, mVarA, (i2 >> 12) & 14);
            } else {
                mVarA.s(283320949);
            }
            mVarA.q();
            if (list.size() > 2) {
                mVarA.s(290876951);
                CheckInPinsLazyColumn(pinsDetailViewCopies2, list, z, z3, lazyListState, function1, function3, mVarA, i2 & 4194302);
                mVarA.q();
            } else {
                mVarA.s(291230382);
                CheckInPinsContentButtonBottom(pinsDetailViewCopies, list, z, z2, lazyListState, function1, function3, mVarA, i2 & 4194302);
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.o3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinScreenKt.CheckInPinsContent$lambda$1(pinsDetailViewCopies, list, z, z2, lazyListState, function1, function3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsContent$lambda$1(PinsDetailViewCopies pinsDetailViewCopies, List list, boolean z, boolean z2, LazyListState lazyListState, Function1 function1, Function3 function3, int i, n1.m mVar, int i2) {
        CheckInPinsContent(pinsDetailViewCopies, list, z, z2, lazyListState, function1, function3, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInPinsContentButtonBottom(@Nullable final PinsDetailViewCopies pinsDetailViewCopies, @NotNull final List<PinCardState> list, final boolean z, final boolean z2, @NotNull final LazyListState lazyListState, @NotNull final Function1<? super Boolean, Unit> function1, @NotNull final Function3<? super String, ? super String, ? super Boolean, Unit> function3, @Nullable n1.m mVar, final int i) {
        final PinsDetailViewCopies pinsDetailViewCopies2;
        int i2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(list, "guestList");
        Intrinsics.checkNotNullParameter(lazyListState, "scrollState");
        Intrinsics.checkNotNullParameter(function1, "onCheckedChange");
        Intrinsics.checkNotNullParameter(function3, "onPinValueChange");
        n1.m mVarA = mVar.A(1370854410);
        if ((i & 6) == 0) {
            pinsDetailViewCopies2 = pinsDetailViewCopies;
            i2 = (mVarA.changed(pinsDetailViewCopies2) ? 4 : 2) | i;
        } else {
            pinsDetailViewCopies2 = pinsDetailViewCopies;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z3 = z;
            i2 |= mVarA.t(z3) ? 256 : 128;
        } else {
            z3 = z;
        }
        if ((i & 3072) == 0) {
            z4 = z2;
            i2 |= mVarA.t(z4) ? 2048 : 1024;
        } else {
            z4 = z2;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.changed(lazyListState) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= mVarA.P(function3) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (mVarA.e((599187 & i3) != 599186, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1370854410, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinsContentButtonBottom (CheckInPinScreen.kt:255)");
            }
            boolean zP = ((i3 & 14) == 4) | mVarA.P(list) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | ((458752 & i3) == 131072) | ((3670016 & i3) == 1048576);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                final boolean z5 = z3;
                final boolean z6 = z4;
                Function1 function2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.v3
                    public final Object invoke(Object obj) {
                        return CheckInPinScreenKt.CheckInPinsContentButtonBottom$lambda$0$0(pinsDetailViewCopies2, list, z5, z6, function1, function3, (LazyListScope) obj);
                    }
                };
                mVarA.G(function2);
                objN = function2;
            }
            CheckInPinsScrollableList(lazyListState, (Function1) objN, mVarA, (i3 >> 12) & 14);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.v2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinScreenKt.CheckInPinsContentButtonBottom$lambda$1(pinsDetailViewCopies, list, z, z2, lazyListState, function1, function3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsContentButtonBottom$lambda$0$0(PinsDetailViewCopies pinsDetailViewCopies, List list, boolean z, boolean z2, Function1 function1, Function3 function3, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$CheckInPinsScrollableList");
        checkInPinsLazyColumnItems(lazyListScope, pinsDetailViewCopies, list, z, z2, function1, function3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsContentButtonBottom$lambda$1(PinsDetailViewCopies pinsDetailViewCopies, List list, boolean z, boolean z2, LazyListState lazyListState, Function1 function1, Function3 function3, int i, n1.m mVar, int i2) {
        CheckInPinsContentButtonBottom(pinsDetailViewCopies, list, z, z2, lazyListState, function1, function3, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInPinsHeader(@Nullable androidx.compose.ui.e eVar, @Nullable final PinsDetailViewCopies pinsDetailViewCopies, @Nullable final PinCardState pinCardState, final boolean z, @NotNull final Function3<? super String, ? super String, ? super Boolean, Unit> function3, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        PinsErrors errors;
        PinsErrors errors2;
        Intrinsics.checkNotNullParameter(function3, "onPinsChanged");
        n1.m mVarA = mVar.A(1061038964);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(pinsDetailViewCopies) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(pinCardState) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.t(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(function3) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(1061038964, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinsHeader (CheckInPinScreen.kt:369)");
            }
            androidx.compose.foundation.layout.j.m mVarK = androidx.compose.foundation.layout.j.a.k();
            b2.e.b bVarK = b2.e.a.k();
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_primary, mVarA, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, bVarK, mVarA, 54);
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
            String informationalText = pinsDetailViewCopies != null ? pinsDetailViewCopies.getInformationalText() : null;
            if (informationalText == null) {
                informationalText = "";
            }
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            OlciDimens olciDimens = OlciDimens.INSTANCE;
            CheckInTextFieldKt.SupportingInfo(informationalText, androidx.compose.foundation.layout.p2.n(aVar2, olciDimens.m349getSpacingMediumD9Ej5fM()), mVarA, 48, 0);
            int i5 = i3;
            i1.f6.c((androidx.compose.ui.e) null, olciDimens.m346getDividerThicknessD9Ej5fM(), e3.a.a(R.color.vista_info_surface, mVarA, 0), mVarA, 48, 1);
            if (z) {
                mVarA.s(-401165357);
                String pinGeneralTitleError = (pinsDetailViewCopies == null || (errors2 = pinsDetailViewCopies.getErrors()) == null) ? null : errors2.getPinGeneralTitleError();
                String str = pinGeneralTitleError == null ? "" : pinGeneralTitleError;
                String pinGeneralMessageError = (pinsDetailViewCopies == null || (errors = pinsDetailViewCopies.getErrors()) == null) ? null : errors.getPinGeneralMessageError();
                CheckInErrorBannerKt.CheckInErrorBanner(str, androidx.compose.foundation.layout.p2.n(aVar2, olciDimens.m349getSpacingMediumD9Ej5fM()), pinGeneralMessageError == null ? "" : pinGeneralMessageError, null, null, mVarA, 48, 24);
                mVarA = mVarA;
            } else {
                mVarA.s(-416046876);
            }
            mVarA.q();
            if (pinCardState == null) {
                mVarA.s(-400818809);
                mVarA.q();
            } else {
                mVarA.s(-400818808);
                String yourPinLabel = pinsDetailViewCopies != null ? pinsDetailViewCopies.getYourPinLabel() : null;
                n1.m mVar2 = mVarA;
                jg.j(yourPinLabel == null ? "" : yourPinLabel, androidx.compose.foundation.layout.p2.r(aVar2, olciDimens.m349getSpacingMediumD9Ej5fM(), olciDimens.m349getSpacingMediumD9Ej5fM(), olciDimens.m349getSpacingMediumD9Ej5fM(), ResortKeyFragment.ALPHA_INVISIBLE, 8, (Object) null), e3.a.a(R.color.vista_on_surface, mVarA, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().o(), mVar2, 0, 0, 131064);
                String guestAvatarUrl = pinCardState.getGuestAvatarUrl();
                String guestName = pinCardState.getGuestName();
                String pinPlaceholder = pinsDetailViewCopies != null ? pinsDetailViewCopies.getPinPlaceholder() : null;
                String str2 = pinPlaceholder == null ? "" : pinPlaceholder;
                String confirmPinPlaceholder = pinsDetailViewCopies != null ? pinsDetailViewCopies.getConfirmPinPlaceholder() : null;
                if (confirmPinPlaceholder == null) {
                    confirmPinPlaceholder = "";
                }
                String pinSetLabel = pinsDetailViewCopies != null ? pinsDetailViewCopies.getPinSetLabel() : null;
                String str3 = pinSetLabel == null ? "" : pinSetLabel;
                String resetPinLabel = pinsDetailViewCopies != null ? pinsDetailViewCopies.getResetPinLabel() : null;
                String str4 = resetPinLabel == null ? "" : resetPinLabel;
                String guestPin = pinCardState.getGuestPin();
                String guestPinConfirmation = pinCardState.getGuestPinConfirmation();
                boolean zIsPinAvailable = pinCardState.isPinAvailable();
                boolean z2 = !pinCardState.isPinMatch();
                PinsValidationInput pinsErrorLabel = pinCardState.getPinsErrorLabel();
                int i6 = i5 & 57344;
                int i7 = i5 & 896;
                boolean z3 = (i6 == 16384) | (i7 == 256);
                Object objN = mVar2.N();
                if (z3 || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.y2
                        public final Object invoke(Object obj) {
                            return CheckInPinScreenKt.CheckInPinsHeader$lambda$0$0$0$0(function3, pinCardState, (String) obj);
                        }
                    };
                    mVar2.G(objN);
                }
                Function1 function1 = (Function1) objN;
                boolean z4 = (i6 == 16384) | (i7 == 256);
                Object objN2 = mVar2.N();
                if (z4 || objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.z2
                        public final Object invoke(Object obj) {
                            return CheckInPinScreenKt.CheckInPinsHeader$lambda$0$0$1$0(function3, pinCardState, (String) obj);
                        }
                    };
                    mVar2.G(objN2);
                }
                Function1 function2 = (Function1) objN2;
                boolean z5 = (i6 == 16384) | (i7 == 256);
                Object objN3 = mVar2.N();
                if (z5 || objN3 == n1.m.a.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.a3
                        public final Object invoke() {
                            return CheckInPinScreenKt.CheckInPinsHeader$lambda$0$0$2$0(function3, pinCardState);
                        }
                    };
                    mVar2.G(objN3);
                }
                CheckInPinsCardKt.CheckInPinsCard(guestAvatarUrl, guestName, str2, confirmPinPlaceholder, pinsErrorLabel, guestPin, guestPinConfirmation, str3, str4, zIsPinAvailable, z2, false, function1, function2, (Function0) objN3, mVar2, 0, 0, 2048);
                mVarA = mVar2;
                Unit unit = Unit.INSTANCE;
                mVarA.q();
            }
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.b3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinScreenKt.CheckInPinsHeader$lambda$1(eVar3, pinsDetailViewCopies, pinCardState, z, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsHeader$lambda$0$0$0$0(Function3 function3, PinCardState pinCardState, String str) throws IOException {
        Intrinsics.checkNotNullParameter(str, "input");
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        function3.invoke(pinCardState.getGuestId(), StringsKt.take(sb.toString(), 4), Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsHeader$lambda$0$0$1$0(Function3 function3, PinCardState pinCardState, String str) throws IOException {
        Intrinsics.checkNotNullParameter(str, "input");
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        function3.invoke(pinCardState.getGuestId(), StringsKt.take(sb.toString(), 4), Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsHeader$lambda$0$0$2$0(Function3 function3, PinCardState pinCardState) {
        function3.invoke(pinCardState.getGuestId(), pinCardState.getGuestPin(), Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsHeader$lambda$1(androidx.compose.ui.e eVar, PinsDetailViewCopies pinsDetailViewCopies, PinCardState pinCardState, boolean z, Function3 function3, int i, int i2, n1.m mVar, int i3) {
        CheckInPinsHeader(eVar, pinsDetailViewCopies, pinCardState, z, function3, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void CheckInPinsLazyColumn(@Nullable final PinsDetailViewCopies pinsDetailViewCopies, @NotNull final List<PinCardState> list, final boolean z, final boolean z2, @NotNull final LazyListState lazyListState, @NotNull final Function1<? super Boolean, Unit> function1, @NotNull final Function3<? super String, ? super String, ? super Boolean, Unit> function3, @Nullable n1.m mVar, final int i) {
        final PinsDetailViewCopies pinsDetailViewCopies2;
        int i2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(list, "guestList");
        Intrinsics.checkNotNullParameter(lazyListState, "scrollState");
        Intrinsics.checkNotNullParameter(function1, "onCheckedChange");
        Intrinsics.checkNotNullParameter(function3, "onPinValueChange");
        n1.m mVarA = mVar.A(-720332040);
        if ((i & 6) == 0) {
            pinsDetailViewCopies2 = pinsDetailViewCopies;
            i2 = (mVarA.changed(pinsDetailViewCopies2) ? 4 : 2) | i;
        } else {
            pinsDetailViewCopies2 = pinsDetailViewCopies;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z3 = z;
            i2 |= mVarA.t(z3) ? 256 : 128;
        } else {
            z3 = z;
        }
        if ((i & 3072) == 0) {
            z4 = z2;
            i2 |= mVarA.t(z4) ? 2048 : 1024;
        } else {
            z4 = z2;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.changed(lazyListState) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= mVarA.P(function3) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (mVarA.e((599187 & i3) != 599186, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-720332040, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinsLazyColumn (CheckInPinScreen.kt:232)");
            }
            boolean zP = ((i3 & 14) == 4) | mVarA.P(list) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | ((458752 & i3) == 131072) | ((3670016 & i3) == 1048576);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                final boolean z5 = z3;
                final boolean z6 = z4;
                Function1 function2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.w2
                    public final Object invoke(Object obj) {
                        return CheckInPinScreenKt.CheckInPinsLazyColumn$lambda$0$0(pinsDetailViewCopies2, list, z5, z6, function1, function3, (LazyListScope) obj);
                    }
                };
                mVarA.G(function2);
                objN = function2;
            }
            CheckInPinsScrollableList(lazyListState, (Function1) objN, mVarA, (i3 >> 12) & 14);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.x2
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinScreenKt.CheckInPinsLazyColumn$lambda$1(pinsDetailViewCopies, list, z, z2, lazyListState, function1, function3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsLazyColumn$lambda$0$0(PinsDetailViewCopies pinsDetailViewCopies, List list, boolean z, boolean z2, Function1 function1, Function3 function3, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$CheckInPinsScrollableList");
        checkInPinsLazyColumnItems(lazyListScope, pinsDetailViewCopies, list, z, z2, function1, function3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsLazyColumn$lambda$1(PinsDetailViewCopies pinsDetailViewCopies, List list, boolean z, boolean z2, LazyListState lazyListState, Function1 function1, Function3 function3, int i, n1.m mVar, int i2) {
        CheckInPinsLazyColumn(pinsDetailViewCopies, list, z, z2, lazyListState, function1, function3, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void CheckInPinsScrollableList(final LazyListState lazyListState, final Function1<? super LazyListScope, Unit> function1, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(-2094018923);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(lazyListState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2094018923, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinsScrollableList (CheckInPinScreen.kt:211)");
            }
            androidx.compose.ui.e eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            androidx.compose.foundation.layout.u3.a aVar = androidx.compose.foundation.layout.u3.a;
            LazyDslKt.LazyColumn(androidx.compose.foundation.layout.z3.g(eVarF, androidx.compose.foundation.layout.x3.h(androidx.compose.foundation.layout.c4.c(aVar, mVarA, 6), androidx.compose.foundation.layout.c4.d(aVar, mVarA, 6))), lazyListState, (androidx.compose.foundation.layout.s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (d0.w0) null, false, (OverscrollEffect) null, function1, mVarA, ((i2 << 3) & 112) | ((i2 << 24) & 1879048192), 508);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInPinScreenKt.CheckInPinsScrollableList$lambda$0(lazyListState, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInPinsScrollableList$lambda$0(LazyListState lazyListState, Function1 function1, int i, n1.m mVar, int i2) {
        CheckInPinsScrollableList(lazyListState, function1, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
    public static final void checkInPinsLazyColumnItems(@NotNull LazyListScope lazyListScope, @Nullable final PinsDetailViewCopies pinsDetailViewCopies, @NotNull List<PinCardState> list, final boolean z, boolean z2, @NotNull final Function1<? super Boolean, Unit> function1, @NotNull Function3<? super String, ? super String, ? super Boolean, Unit> function3) {
        Object obj;
        Object next;
        final boolean z3;
        final Function3<? super String, ? super String, ? super Boolean, Unit> function4 = function3;
        Intrinsics.checkNotNullParameter(lazyListScope, "<this>");
        Intrinsics.checkNotNullParameter(list, "guestList");
        Intrinsics.checkNotNullParameter(function1, "onCheckedChange");
        Intrinsics.checkNotNullParameter(function4, "onPinValueChange");
        List<PinCardState> list2 = list;
        Iterator<T> it = list2.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((PinCardState) next).isLoggedInUser());
        final PinCardState pinCardState = (PinCardState) next;
        boolean z4 = pinCardState != null && pinCardState.isPinAvailable();
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(261669794, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.k3
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return CheckInPinScreenKt.checkInPinsLazyColumnItems$lambda$1(pinsDetailViewCopies, pinCardState, z, function4, (i0.h) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 3, (Object) null);
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (!((PinCardState) it2.next()).isLoggedInUser()) {
                if (list.size() <= 1 || z4) {
                    z3 = z2;
                } else {
                    for (Object obj2 : list) {
                        if (!((PinCardState) obj2).isLoggedInUser()) {
                            obj = obj2;
                            break;
                        }
                    }
                    PinCardState pinCardState2 = (PinCardState) obj;
                    if (pinCardState2 == null || pinCardState2.isPinAvailable()) {
                        z3 = z2;
                    } else {
                        z3 = z2;
                        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(1333673196, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.l3
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                return CheckInPinScreenKt.checkInPinsLazyColumnItems$lambda$4(pinsDetailViewCopies, z3, function1, (i0.h) obj3, (n1.m) obj4, ((Integer) obj5).intValue());
                            }
                        }), 3, (Object) null);
                    }
                }
                LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(496490855, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.m3
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        return CheckInPinScreenKt.checkInPinsLazyColumnItems$lambda$5(pinsDetailViewCopies, (i0.h) obj3, (n1.m) obj4, ((Integer) obj5).intValue());
                    }
                }), 3, (Object) null);
                final ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (!((PinCardState) obj3).isLoggedInUser()) {
                        arrayList.add(obj3);
                    }
                }
                final Function2 function2 = new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.n3
                    public final Object invoke(Object obj4, Object obj5) {
                        return CheckInPinScreenKt.checkInPinsLazyColumnItems$lambda$7(((Integer) obj4).intValue(), (PinCardState) obj5);
                    }
                };
                final Function3<? super String, ? super String, ? super Boolean, Unit> function5 = function4;
                final boolean z5 = z3;
                lazyListScope.items(arrayList.size(), new Function1<Integer, Object>() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinScreenKt$checkInPinsLazyColumnItems$$inlined$itemsIndexed$default$1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                        return invoke(((Number) obj4).intValue());
                    }

                    public final Object invoke(int i) {
                        return function2.invoke(Integer.valueOf(i), arrayList.get(i));
                    }
                }, new Function1<Integer, Object>() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinScreenKt$checkInPinsLazyColumnItems$$inlined$itemsIndexed$default$2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                        return invoke(((Number) obj4).intValue());
                    }

                    public final Object invoke(int i) {
                        arrayList.get(i);
                        return null;
                    }
                }, v1.v.c(2039820996, true, new Function4<i0.h, Integer, n1.m, Integer, Unit>() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinScreenKt$checkInPinsLazyColumnItems$$inlined$itemsIndexed$default$3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5, Object obj6, Object obj7) {
                        invoke((i0.h) obj4, ((Number) obj5).intValue(), (n1.m) obj6, ((Number) obj7).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:70:0x0159  */
                    /* JADX WARN: Code duplicated, block: B:72:0x0184  */
                    /* JADX WARN: Code duplicated, block: B:75:0x0194  */
                    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
                    public final void invoke(i0.h hVar, int i, n1.m mVar, int i2) {
                        int i3;
                        String str;
                        if ((i2 & 6) == 0) {
                            i3 = i2 | (mVar.changed(hVar) ? 4 : 2);
                        } else {
                            i3 = i2;
                        }
                        if ((i2 & 48) == 0) {
                            i3 |= mVar.w(i) ? 32 : 16;
                        }
                        if (!mVar.e((i3 & 147) != 146, i3 & 1)) {
                            mVar.n();
                            return;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                        }
                        final PinCardState pinCardState3 = (PinCardState) arrayList.get(i);
                        mVar.s(107773412);
                        String guestAvatarUrl = pinCardState3.getGuestAvatarUrl();
                        String guestName = pinCardState3.getGuestName();
                        PinsDetailViewCopies pinsDetailViewCopies2 = pinsDetailViewCopies;
                        String pinPlaceholder = pinsDetailViewCopies2 != null ? pinsDetailViewCopies2.getPinPlaceholder() : null;
                        if (pinPlaceholder == null) {
                            pinPlaceholder = "";
                        }
                        PinsDetailViewCopies pinsDetailViewCopies3 = pinsDetailViewCopies;
                        String confirmPinPlaceholder = pinsDetailViewCopies3 != null ? pinsDetailViewCopies3.getConfirmPinPlaceholder() : null;
                        if (confirmPinPlaceholder == null) {
                            confirmPinPlaceholder = "";
                        }
                        PinsDetailViewCopies pinsDetailViewCopies4 = pinsDetailViewCopies;
                        String pinSetLabel = pinsDetailViewCopies4 != null ? pinsDetailViewCopies4.getPinSetLabel() : null;
                        if (pinSetLabel == null) {
                            pinSetLabel = "";
                        }
                        PinsDetailViewCopies pinsDetailViewCopies5 = pinsDetailViewCopies;
                        String resetPinLabel = pinsDetailViewCopies5 != null ? pinsDetailViewCopies5.getResetPinLabel() : null;
                        String str2 = resetPinLabel != null ? resetPinLabel : "";
                        String str3 = confirmPinPlaceholder;
                        boolean zIsPinAvailable = pinCardState3.isPinAvailable();
                        String guestPin = pinCardState3.getGuestPin();
                        String str4 = pinPlaceholder;
                        String guestPinConfirmation = pinCardState3.getGuestPinConfirmation();
                        boolean zIsPinMatch = true ^ pinCardState3.isPinMatch();
                        PinsValidationInput pinsErrorLabel = pinCardState3.getPinsErrorLabel();
                        String str5 = pinSetLabel;
                        boolean z6 = z5;
                        boolean zChanged = mVar.changed(function5) | mVar.changed(pinCardState3);
                        Object objN = mVar.N();
                        if (zChanged || objN == n1.m.a.a()) {
                            final Function3 function6 = function5;
                            objN = new Function1<String, Unit>() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinScreenKt$checkInPinsLazyColumnItems$7$1$1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj4) throws IOException {
                                    invoke((String) obj4);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(String str6) throws IOException {
                                    Intrinsics.checkNotNullParameter(str6, "input");
                                    StringBuilder sb = new StringBuilder();
                                    int length = str6.length();
                                    for (int i4 = 0; i4 < length; i4++) {
                                        char cCharAt = str6.charAt(i4);
                                        if (Character.isDigit(cCharAt)) {
                                            sb.append(cCharAt);
                                        }
                                    }
                                    function6.invoke(pinCardState3.getGuestId(), StringsKt.take(sb.toString(), 4), Boolean.FALSE);
                                }
                            };
                            mVar.G(objN);
                        }
                        Function1 function7 = (Function1) objN;
                        boolean zChanged2 = mVar.changed(function5) | mVar.changed(pinCardState3);
                        Object objN2 = mVar.N();
                        if (zChanged2 || objN2 == n1.m.a.a()) {
                            final Function3 function8 = function5;
                            objN2 = new Function1<String, Unit>() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinScreenKt$checkInPinsLazyColumnItems$7$2$1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj4) throws IOException {
                                    invoke((String) obj4);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(String str6) throws IOException {
                                    Intrinsics.checkNotNullParameter(str6, "input");
                                    StringBuilder sb = new StringBuilder();
                                    int length = str6.length();
                                    for (int i4 = 0; i4 < length; i4++) {
                                        char cCharAt = str6.charAt(i4);
                                        if (Character.isDigit(cCharAt)) {
                                            sb.append(cCharAt);
                                        }
                                    }
                                    function8.invoke(pinCardState3.getGuestId(), StringsKt.take(sb.toString(), 4), Boolean.TRUE);
                                }
                            };
                            mVar.G(objN2);
                        }
                        Function1 function9 = (Function1) objN2;
                        boolean zChanged3 = mVar.changed(function5) | mVar.changed(pinCardState3);
                        Object objN3 = mVar.N();
                        if (!zChanged3) {
                            str = str3;
                            if (objN3 == n1.m.a.a()) {
                            }
                            CheckInPinsCardKt.CheckInPinsCard(guestAvatarUrl, guestName, str4, str, pinsErrorLabel, guestPin, guestPinConfirmation, str5, str2, zIsPinAvailable, zIsPinMatch, z6, function7, function9, (Function0) objN3, mVar, 0, 0, 0);
                            if (i < CollectionsKt.getLastIndex(arrayList)) {
                                mVar.s(109088586);
                                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                                OlciDimens olciDimens = OlciDimens.INSTANCE;
                                i1.f6.c(androidx.compose.foundation.layout.p2.o(aVar, olciDimens.m349getSpacingMediumD9Ej5fM(), olciDimens.m351getSpacingSmallD9Ej5fM()), olciDimens.m347getDividerThicknessThinD9Ej5fM(), e3.a.a(R.color.vista_info_surface, mVar, 0), mVar, 48, 0);
                            } else {
                                mVar.s(95384881);
                            }
                            mVar.q();
                            mVar.q();
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                        }
                        str = str3;
                        final Function3 function10 = function5;
                        objN3 = new Function0<Unit>() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInPinScreenKt$checkInPinsLazyColumnItems$7$3$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m328invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m328invoke() {
                                function10.invoke(pinCardState3.getGuestId(), pinCardState3.getGuestPin(), Boolean.FALSE);
                            }
                        };
                        mVar.G(objN3);
                        CheckInPinsCardKt.CheckInPinsCard(guestAvatarUrl, guestName, str4, str, pinsErrorLabel, guestPin, guestPinConfirmation, str5, str2, zIsPinAvailable, zIsPinMatch, z6, function7, function9, (Function0) objN3, mVar, 0, 0, 0);
                        if (i < CollectionsKt.getLastIndex(arrayList)) {
                            mVar.s(109088586);
                            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                            OlciDimens olciDimens2 = OlciDimens.INSTANCE;
                            i1.f6.c(androidx.compose.foundation.layout.p2.o(aVar2, olciDimens2.m349getSpacingMediumD9Ej5fM(), olciDimens2.m351getSpacingSmallD9Ej5fM()), olciDimens2.m347getDividerThicknessThinD9Ej5fM(), e3.a.a(R.color.vista_info_surface, mVar, 0), mVar, 48, 0);
                        } else {
                            mVar.s(95384881);
                        }
                        mVar.q();
                        mVar.q();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                    }
                }));
                return;
            }
            function4 = function3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkInPinsLazyColumnItems$lambda$1(PinsDetailViewCopies pinsDetailViewCopies, PinCardState pinCardState, boolean z, Function3 function3, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(261669794, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.checkInPinsLazyColumnItems.<anonymous> (CheckInPinScreen.kt:281)");
            }
            CheckInPinsHeader(null, pinsDetailViewCopies, pinCardState, z, function3, mVar, 0, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkInPinsLazyColumnItems$lambda$4(PinsDetailViewCopies pinsDetailViewCopies, boolean z, final Function1 function1, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1333673196, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.checkInPinsLazyColumnItems.<anonymous> (CheckInPinScreen.kt:294)");
            }
            String applyPinToAllLabel = pinsDetailViewCopies != null ? pinsDetailViewCopies.getApplyPinToAllLabel() : null;
            if (applyPinToAllLabel == null) {
                applyPinToAllLabel = "";
            }
            boolean zChanged = mVar.changed(function1);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i3
                    public final Object invoke(Object obj) {
                        return CheckInPinScreenKt.checkInPinsLazyColumnItems$lambda$4$0$0(function1, ((Boolean) obj).booleanValue());
                    }
                };
                mVar.G(objN);
            }
            OlciDimens olciDimens = OlciDimens.INSTANCE;
            float fM345getButtonHeightD9Ej5fM = olciDimens.m345getButtonHeightD9Ej5fM();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            CheckInCheckBoxKt.m302CheckInCheckBoxIW66GUw(applyPinToAllLabel, z, (Function1) objN, fM345getButtonHeightD9Ej5fM, ResortKeyFragment.ALPHA_INVISIBLE, 0L, androidx.compose.foundation.layout.p2.r(androidx.compose.foundation.layout.p2.p(aVar, olciDimens.m349getSpacingMediumD9Ej5fM(), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, olciDimens.m350getSpacingMediumLargeD9Ej5fM(), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), mVar, 1575936, 48);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, olciDimens.m348getSpacingLargeD9Ej5fM()), mVar, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkInPinsLazyColumnItems$lambda$4$0$0(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkInPinsLazyColumnItems$lambda$5(PinsDetailViewCopies pinsDetailViewCopies, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(496490855, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.checkInPinsLazyColumnItems.<anonymous> (CheckInPinScreen.kt:306)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), e3.a.a(R.color.vista_on_primary, mVar, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarD);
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
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarB, aVar2.e());
            n1.z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            String pinsManagedBy = pinsDetailViewCopies != null ? pinsDetailViewCopies.getPinsManagedBy() : null;
            if (pinsManagedBy == null) {
                pinsManagedBy = "";
            }
            long jA = e3.a.a(R.color.vista_on_surface, mVar, 0);
            j3.g3 g3VarO = TypeKt.getVistaTypography().o();
            OlciDimens olciDimens = OlciDimens.INSTANCE;
            jg.j(pinsManagedBy, androidx.compose.foundation.layout.p2.r(aVar, olciDimens.m349getSpacingMediumD9Ej5fM(), olciDimens.m349getSpacingMediumD9Ej5fM(), olciDimens.m349getSpacingMediumD9Ej5fM(), ResortKeyFragment.ALPHA_INVISIBLE, 8, (Object) null), jA, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarO, mVar, 0, 0, 131064);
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
    public static final Object checkInPinsLazyColumnItems$lambda$7(int i, PinCardState pinCardState) {
        Intrinsics.checkNotNullParameter(pinCardState, ParkReservationModuleDTO.GUEST_KEY);
        return pinCardState.getGuestId();
    }
}

package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.AlertModal;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInConfirmationAlertViewKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.LocalViewModelFactoryKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInConfirmationViewState;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInConfirmationViewModel;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInConfirmationViewModel;", "viewModel", "Lkotlin/Function0;", "", "onDismiss", "onConfirm", "CheckInConfirmationAlertViewHost", "(Lcom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInConfirmationViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInConfirmationViewState;", "uiState", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInConfirmationAlertViewHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInConfirmationAlertViewHost.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInConfirmationAlertViewHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,28:1\n75#2:29\n68#3:30\n57#3,10:31\n85#4:41\n*S KotlinDebug\n*F\n+ 1 CheckInConfirmationAlertViewHost.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInConfirmationAlertViewHostKt\n*L\n15#1:29\n15#1:30\n15#1:31,10\n19#1:41\n*E\n"})
public final class CheckInConfirmationAlertViewHostKt {
    /* JADX WARN: Code duplicated, block: B:57:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:68:0x0101  */
    /* JADX WARN: Code duplicated, block: B:70:0x0104  */
    /* JADX WARN: Code duplicated, block: B:73:0x010f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0114  */
    /* JADX WARN: Code duplicated, block: B:76:0x0117  */
    /* JADX WARN: Code duplicated, block: B:79:0x0122  */
    /* JADX WARN: Code duplicated, block: B:82:0x0129  */
    /* JADX WARN: Code duplicated, block: B:85:0x0144  */
    public static final void CheckInConfirmationAlertViewHost(@Nullable CheckInConfirmationViewModel checkInConfirmationViewModel, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @Nullable n1.m mVar, final int i, final int i2) {
        final CheckInConfirmationViewModel checkInConfirmationViewModel2;
        int i3;
        AlertModal mainScreenAlertModal;
        String title;
        AlertModal mainScreenAlertModal2;
        String message;
        AlertModal mainScreenAlertModal3;
        String confirmButtonText;
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onConfirm");
        n1.m mVarA = mVar.A(-1348218103);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                checkInConfirmationViewModel2 = checkInConfirmationViewModel;
                int i4 = mVarA.P(checkInConfirmationViewModel2) ? 4 : 2;
                i3 = i4 | i;
            } else {
                checkInConfirmationViewModel2 = checkInConfirmationViewModel;
            }
            i3 = i4 | i;
        } else {
            checkInConfirmationViewModel2 = checkInConfirmationViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if ((i2 & 1) != 0) {
                    androidx.lifecycle.u1.c cVar = (androidx.lifecycle.u1.c) mVarA.l(LocalViewModelFactoryKt.getLocalOlciViewModelFactory());
                    androidx.lifecycle.s sVarC = a6.b.a.c(mVarA, 6);
                    if (sVarC == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    checkInConfirmationViewModel2 = (CheckInConfirmationViewModel) a6.d.c(Reflection.getOrCreateKotlinClass(CheckInConfirmationViewModel.class), sVarC, (String) null, cVar, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 0, 0);
                    i3 &= -15;
                }
                CheckInConfirmationViewModel checkInConfirmationViewModel3 = checkInConfirmationViewModel2;
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1348218103, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInConfirmationAlertViewHost (CheckInConfirmationAlertViewHost.kt:17)");
                }
                n1.v4 v4VarA = n1.j4.a(checkInConfirmationViewModel3.getUiState(), (CoroutineContext) null, mVarA, 0, 1);
                mainScreenAlertModal = CheckInConfirmationAlertViewHost$lambda$0(v4VarA).getMainScreenAlertModal();
                if (mainScreenAlertModal != null) {
                    title = mainScreenAlertModal.getTitle();
                } else {
                    title = null;
                }
                if (title == null) {
                    title = "";
                }
                mainScreenAlertModal2 = CheckInConfirmationAlertViewHost$lambda$0(v4VarA).getMainScreenAlertModal();
                if (mainScreenAlertModal2 != null) {
                    message = mainScreenAlertModal2.getMessage();
                } else {
                    message = null;
                }
                if (message == null) {
                    message = "";
                }
                mainScreenAlertModal3 = CheckInConfirmationAlertViewHost$lambda$0(v4VarA).getMainScreenAlertModal();
                if (mainScreenAlertModal3 != null) {
                    confirmButtonText = mainScreenAlertModal3.getConfirmButtonText();
                } else {
                    confirmButtonText = null;
                }
                if (confirmButtonText == null) {
                    confirmButtonText = "";
                }
                AlertModal mainScreenAlertModal4 = CheckInConfirmationAlertViewHost$lambda$0(v4VarA).getMainScreenAlertModal();
                String cancelButtonText = mainScreenAlertModal4 != null ? mainScreenAlertModal4.getCancelButtonText() : null;
                CheckInConfirmationAlertViewKt.CheckInConfirmationAlertView(title, message, confirmButtonText, function1, cancelButtonText != null ? cancelButtonText : "", function0, mVarA, ((i3 << 3) & 7168) | ((i3 << 12) & 458752));
                if (n1.w.P()) {
                    n1.w.X();
                }
                checkInConfirmationViewModel2 = checkInConfirmationViewModel3;
            } else {
                mVarA.n();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            }
            CheckInConfirmationViewModel checkInConfirmationViewModel4 = checkInConfirmationViewModel2;
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1348218103, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInConfirmationAlertViewHost (CheckInConfirmationAlertViewHost.kt:17)");
            }
            n1.v4 v4VarA2 = n1.j4.a(checkInConfirmationViewModel4.getUiState(), (CoroutineContext) null, mVarA, 0, 1);
            mainScreenAlertModal = CheckInConfirmationAlertViewHost$lambda$0(v4VarA2).getMainScreenAlertModal();
            if (mainScreenAlertModal != null) {
                title = mainScreenAlertModal.getTitle();
            } else {
                title = null;
            }
            if (title == null) {
                title = "";
            }
            mainScreenAlertModal2 = CheckInConfirmationAlertViewHost$lambda$0(v4VarA2).getMainScreenAlertModal();
            if (mainScreenAlertModal2 != null) {
                message = mainScreenAlertModal2.getMessage();
            } else {
                message = null;
            }
            if (message == null) {
                message = "";
            }
            mainScreenAlertModal3 = CheckInConfirmationAlertViewHost$lambda$0(v4VarA2).getMainScreenAlertModal();
            if (mainScreenAlertModal3 != null) {
                confirmButtonText = mainScreenAlertModal3.getConfirmButtonText();
            } else {
                confirmButtonText = null;
            }
            if (confirmButtonText == null) {
                confirmButtonText = "";
            }
            AlertModal mainScreenAlertModal5 = CheckInConfirmationAlertViewHost$lambda$0(v4VarA2).getMainScreenAlertModal();
            if (mainScreenAlertModal5 != null) {
            }
            CheckInConfirmationAlertViewKt.CheckInConfirmationAlertView(title, message, confirmButtonText, function1, cancelButtonText != null ? cancelButtonText : "", function0, mVarA, ((i3 << 3) & 7168) | ((i3 << 12) & 458752));
            if (n1.w.P()) {
                n1.w.X();
            }
            checkInConfirmationViewModel2 = checkInConfirmationViewModel4;
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.e1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInConfirmationAlertViewHostKt.CheckInConfirmationAlertViewHost$lambda$1(checkInConfirmationViewModel2, function0, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final CheckInConfirmationViewState CheckInConfirmationAlertViewHost$lambda$0(n1.v4<CheckInConfirmationViewState> v4Var) {
        return (CheckInConfirmationViewState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInConfirmationAlertViewHost$lambda$1(CheckInConfirmationViewModel checkInConfirmationViewModel, Function0 function0, Function0 function1, int i, int i2, n1.m mVar, int i3) {
        CheckInConfirmationAlertViewHost(checkInConfirmationViewModel, function0, function1, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}

package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.AlreadyCheckedInScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ConfirmationScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ErrorScreen;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.LocalViewModelFactoryKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInErrorViewState;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInMainError;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInMainErrorType;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInMainState;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInErrorViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a`\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a^\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016²\u0006\f\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInErrorViewModel;", "checkInErrorViewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainState;", "checkInMainState", "Lkotlin/Function0;", "", "onSuccessCheckIn", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "ulr", "onAction", "onReload", "CheckInScreenManager", "(Lcom/disney/wdpro/eservices_ui/olci/viewmodels/CheckInErrorViewModel;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInErrorViewState;", "checkInErrorState", "CheckInScreenStateManager", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainState;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInErrorViewState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "CheckInScreenStateManagerPreview", "(Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInScreenManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInScreenManager.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInScreenManagerKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,161:1\n75#2:162\n68#3:163\n57#3,10:164\n85#4:174\n1282#5,6:175\n1282#5,6:181\n*S KotlinDebug\n*F\n+ 1 CheckInScreenManager.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInScreenManagerKt\n*L\n24#1:162\n24#1:163\n24#1:164,10\n30#1:174\n93#1:175,6\n109#1:181,6\n*E\n"})
public final class CheckInScreenManagerKt {
    public static final void CheckInScreenManager(@Nullable CheckInErrorViewModel checkInErrorViewModel, @NotNull final CheckInMainState checkInMainState, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function0<Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        CheckInErrorViewModel checkInErrorViewModel2;
        int i3;
        final CheckInErrorViewModel checkInErrorViewModel3;
        Intrinsics.checkNotNullParameter(checkInMainState, "checkInMainState");
        Intrinsics.checkNotNullParameter(function0, "onSuccessCheckIn");
        Intrinsics.checkNotNullParameter(function1, "onAction");
        Intrinsics.checkNotNullParameter(function2, "onReload");
        n1.m mVarA = mVar.A(1006216808);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                checkInErrorViewModel2 = checkInErrorViewModel;
                int i4 = mVarA.P(checkInErrorViewModel2) ? 4 : 2;
                i3 = i4 | i;
            } else {
                checkInErrorViewModel2 = checkInErrorViewModel;
            }
            i3 = i4 | i;
        } else {
            checkInErrorViewModel2 = checkInErrorViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(checkInMainState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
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
                androidx.lifecycle.r1 r1VarC = a6.d.c(Reflection.getOrCreateKotlinClass(CheckInErrorViewModel.class), sVarC, (String) null, cVar, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 0, 0);
                mVarA = mVarA;
                checkInErrorViewModel2 = (CheckInErrorViewModel) r1VarC;
                i3 &= -15;
            }
            CheckInErrorViewModel checkInErrorViewModel4 = checkInErrorViewModel2;
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(1006216808, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreenManager (CheckInScreenManager.kt:28)");
            }
            CheckInScreenStateManager(checkInMainState, CheckInScreenManager$lambda$0(w5.a.a(checkInErrorViewModel4.getUiState(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7)), function0, function1, function2, mVarA, (i3 & 57344) | ((i3 >> 3) & 14) | (i3 & 896) | (i3 & 7168));
            if (n1.w.P()) {
                n1.w.X();
            }
            checkInErrorViewModel3 = checkInErrorViewModel4;
        } else {
            mVarA.n();
            checkInErrorViewModel3 = checkInErrorViewModel2;
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r7
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenManagerKt.CheckInScreenManager$lambda$1(checkInErrorViewModel3, checkInMainState, function0, function1, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final CheckInErrorViewState CheckInScreenManager$lambda$0(n1.v4<CheckInErrorViewState> v4Var) {
        return (CheckInErrorViewState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreenManager$lambda$1(CheckInErrorViewModel checkInErrorViewModel, CheckInMainState checkInMainState, Function0 function0, Function1 function1, Function0 function2, int i, int i2, n1.m mVar, int i3) {
        CheckInScreenManager(checkInErrorViewModel, checkInMainState, function0, function1, function2, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void CheckInScreenStateManager(@NotNull final CheckInMainState checkInMainState, @NotNull final CheckInErrorViewState checkInErrorViewState, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function0<Unit> function2, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        int i3;
        String troubleLoadingDescription;
        Intrinsics.checkNotNullParameter(checkInMainState, "checkInMainState");
        Intrinsics.checkNotNullParameter(checkInErrorViewState, "checkInErrorState");
        Intrinsics.checkNotNullParameter(function0, "onSuccessCheckIn");
        Intrinsics.checkNotNullParameter(function1, "onAction");
        Intrinsics.checkNotNullParameter(function2, "onReload");
        n1.m mVarA = mVar.A(-1088972315);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(checkInMainState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(checkInErrorViewState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        int i4 = i2;
        if (mVarA.e((i4 & 9363) != 9362, i4 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1088972315, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreenStateManager (CheckInScreenManager.kt:48)");
            }
            if (checkInMainState.isAlreadyCheckedIn()) {
                mVarA.s(-1685979620);
                AlreadyCheckedInScreen alreadyCheckedInScreen = checkInErrorViewState.getAlreadyCheckedInScreen();
                String title = alreadyCheckedInScreen != null ? alreadyCheckedInScreen.getTitle() : null;
                if (title == null) {
                    title = "";
                }
                String loggedInUserName = checkInMainState.getLoggedInUserName();
                AlreadyCheckedInScreen alreadyCheckedInScreen2 = checkInErrorViewState.getAlreadyCheckedInScreen();
                String dismissButtonText = alreadyCheckedInScreen2 != null ? alreadyCheckedInScreen2.getDismissButtonText() : null;
                if (dismissButtonText == null) {
                    dismissButtonText = "";
                }
                i3 = -1687953731;
                CheckInSuccessScreenKt.CheckInSuccessScreen(title, loggedInUserName, dismissButtonText, null, null, function0, mVarA, (i4 << 9) & 458752, 24);
                mVar2 = mVarA;
            } else {
                i3 = -1687953731;
                mVar2 = mVarA;
                mVar2.s(-1687953731);
            }
            mVar2.q();
            if (checkInMainState.isCheckInSuccess()) {
                mVar2.s(-1685604489);
                ConfirmationScreen confirmationScreen = checkInErrorViewState.getConfirmationScreen();
                String title2 = confirmationScreen != null ? confirmationScreen.getTitle() : null;
                if (title2 == null) {
                    title2 = "";
                }
                String loggedInUserName2 = checkInMainState.getLoggedInUserName();
                ConfirmationScreen confirmationScreen2 = checkInErrorViewState.getConfirmationScreen();
                String description = confirmationScreen2 != null ? confirmationScreen2.getDescription() : null;
                String str = description == null ? "" : description;
                ConfirmationScreen confirmationScreen3 = checkInErrorViewState.getConfirmationScreen();
                String myReservationButtonText = confirmationScreen3 != null ? confirmationScreen3.getMyReservationButtonText() : null;
                if (myReservationButtonText == null) {
                    myReservationButtonText = "";
                }
                n1.m mVar3 = mVar2;
                CheckInSuccessScreenKt.CheckInSuccessScreen(title2, loggedInUserName2, myReservationButtonText, null, str, function0, mVar3, (i4 << 9) & 458752, 8);
                mVar2 = mVar3;
            } else {
                mVar2.s(i3);
            }
            mVar2.q();
            CheckInMainError checkInError = checkInMainState.getCheckInError();
            if (checkInError == null) {
                mVar2.s(-1685115744);
            } else {
                mVar2.s(-1685115743);
                CheckInMainErrorType type = checkInError.getType();
                if ((type instanceof CheckInMainErrorType.NetworkConnectionError) || (type instanceof CheckInMainErrorType.CheckInError)) {
                    mVar2.s(-13160266);
                    ErrorScreen errorsScreen = checkInErrorViewState.getErrorsScreen();
                    String troubleLoadingTitle = errorsScreen != null ? errorsScreen.getTroubleLoadingTitle() : null;
                    String str2 = troubleLoadingTitle == null ? "" : troubleLoadingTitle;
                    ErrorScreen errorsScreen2 = checkInErrorViewState.getErrorsScreen();
                    troubleLoadingDescription = errorsScreen2 != null ? errorsScreen2.getTroubleLoadingDescription() : null;
                    CheckInErrorScreenKt.CheckInErrorScreen(str2, troubleLoadingDescription != null ? troubleLoadingDescription : "", v1.v.e(145331488, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t7
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInScreenManagerKt.CheckInScreenStateManager$lambda$0$0(checkInErrorViewState, function2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVar2, 54), null, mVar2, 384, 8);
                    mVar2.q();
                } else if (type instanceof CheckInMainErrorType.WrongGuestError) {
                    mVar2.s(-12562555);
                    ErrorScreen errorsScreen3 = checkInErrorViewState.getErrorsScreen();
                    final String goToDisneyButtonLink = errorsScreen3 != null ? errorsScreen3.getGoToDisneyButtonLink() : null;
                    if (goToDisneyButtonLink == null) {
                        goToDisneyButtonLink = "";
                    }
                    ErrorScreen errorsScreen4 = checkInErrorViewState.getErrorsScreen();
                    String guestNotFoundTitle = errorsScreen4 != null ? errorsScreen4.getGuestNotFoundTitle() : null;
                    if (guestNotFoundTitle == null) {
                        guestNotFoundTitle = "";
                    }
                    ErrorScreen errorsScreen5 = checkInErrorViewState.getErrorsScreen();
                    troubleLoadingDescription = errorsScreen5 != null ? errorsScreen5.getGuestNotFoundDescription() : null;
                    CheckInErrorScreenKt.CheckInErrorScreen(guestNotFoundTitle, troubleLoadingDescription != null ? troubleLoadingDescription : "", v1.v.e(309480073, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.u7
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInScreenManagerKt.CheckInScreenStateManager$lambda$0$1(checkInErrorViewState, function1, goToDisneyButtonLink, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVar2, 54), null, mVar2, 384, 8);
                    mVar2.q();
                } else if (type instanceof CheckInMainErrorType.RoomCheckTravelPlanError) {
                    mVar2.s(-11728841);
                    ErrorScreen errorsScreen6 = checkInErrorViewState.getErrorsScreen();
                    final String goToDisneyButtonLink2 = errorsScreen6 != null ? errorsScreen6.getGoToDisneyButtonLink() : null;
                    if (goToDisneyButtonLink2 == null) {
                        goToDisneyButtonLink2 = "";
                    }
                    ErrorScreen errorsScreen7 = checkInErrorViewState.getErrorsScreen();
                    String guestNotFoundTitle2 = errorsScreen7 != null ? errorsScreen7.getGuestNotFoundTitle() : null;
                    if (guestNotFoundTitle2 == null) {
                        guestNotFoundTitle2 = "";
                    }
                    ErrorScreen errorsScreen8 = checkInErrorViewState.getErrorsScreen();
                    troubleLoadingDescription = errorsScreen8 != null ? errorsScreen8.getGuestNotFoundDescription() : null;
                    CheckInErrorScreenKt.CheckInErrorScreen(guestNotFoundTitle2, troubleLoadingDescription != null ? troubleLoadingDescription : "", v1.v.e(173452776, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.v7
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInScreenManagerKt.CheckInScreenStateManager$lambda$0$2(checkInErrorViewState, function1, goToDisneyButtonLink2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVar2, 54), null, mVar2, 384, 8);
                    mVar2.q();
                } else {
                    mVar2.s(-11098084);
                    mVar2.q();
                }
            }
            mVar2.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.w7
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenManagerKt.CheckInScreenStateManager$lambda$1(checkInMainState, checkInErrorViewState, function0, function1, function2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreenStateManager$lambda$0$0(CheckInErrorViewState checkInErrorViewState, Function0 function0, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(145331488, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreenStateManager.<anonymous>.<anonymous> (CheckInScreenManager.kt:76)");
            }
            ErrorScreen errorsScreen = checkInErrorViewState.getErrorsScreen();
            String tryAgainButtonText = errorsScreen != null ? errorsScreen.getTryAgainButtonText() : null;
            if (tryAgainButtonText == null) {
                tryAgainButtonText = "";
            }
            CheckInErrorScreenKt.CheckInErrorPrimaryButton(tryAgainButtonText, function0, mVar, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreenStateManager$lambda$0$1(final CheckInErrorViewState checkInErrorViewState, final Function1 function1, final String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(309480073, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreenStateManager.<anonymous>.<anonymous> (CheckInScreenManager.kt:90)");
            }
            ErrorScreen errorsScreen = checkInErrorViewState.getErrorsScreen();
            String goToDisneyButtonText = errorsScreen != null ? errorsScreen.getGoToDisneyButtonText() : null;
            if (goToDisneyButtonText == null) {
                goToDisneyButtonText = "";
            }
            boolean zChanged = mVar.changed(function1) | mVar.changed(checkInErrorViewState) | mVar.changed(str);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.y7
                    public final Object invoke() {
                        return CheckInScreenManagerKt.CheckInScreenStateManager$lambda$0$1$0$0(function1, checkInErrorViewState, str);
                    }
                };
                mVar.G(objN);
            }
            CheckInErrorScreenKt.CheckInErrorTextButton(goToDisneyButtonText, (Function0) objN, mVar, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreenStateManager$lambda$0$1$0$0(Function1 function1, CheckInErrorViewState checkInErrorViewState, String str) {
        String goToDisneyButtonLink;
        ErrorScreen errorsScreen = checkInErrorViewState.getErrorsScreen();
        if (errorsScreen != null && (goToDisneyButtonLink = errorsScreen.getGoToDisneyButtonLink()) != null) {
            str = goToDisneyButtonLink;
        }
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreenStateManager$lambda$0$2(CheckInErrorViewState checkInErrorViewState, final Function1 function1, final String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(173452776, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreenStateManager.<anonymous>.<anonymous> (CheckInScreenManager.kt:106)");
            }
            ErrorScreen errorsScreen = checkInErrorViewState.getErrorsScreen();
            String goToDisneyButtonText = errorsScreen != null ? errorsScreen.getGoToDisneyButtonText() : null;
            if (goToDisneyButtonText == null) {
                goToDisneyButtonText = "";
            }
            boolean zChanged = mVar.changed(function1) | mVar.changed(str);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s7
                    public final Object invoke() {
                        return CheckInScreenManagerKt.CheckInScreenStateManager$lambda$0$2$0$0(function1, str);
                    }
                };
                mVar.G(objN);
            }
            CheckInErrorScreenKt.CheckInErrorTextButton(goToDisneyButtonText, (Function0) objN, mVar, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreenStateManager$lambda$0$2$0$0(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreenStateManager$lambda$1(CheckInMainState checkInMainState, CheckInErrorViewState checkInErrorViewState, Function0 function0, Function1 function1, Function0 function2, int i, n1.m mVar, int i2) {
        CheckInScreenStateManager(checkInMainState, checkInErrorViewState, function0, function1, function2, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInScreenStateManagerPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-43645898);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-43645898, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreenStateManagerPreview (CheckInScreenManager.kt:121)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInScreenManagerKt.INSTANCE.m342getLambda$867398977$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.x7
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInScreenManagerKt.CheckInScreenStateManagerPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInScreenStateManagerPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInScreenStateManagerPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}

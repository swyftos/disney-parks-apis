package com.disney.wdpro.dinecheckin.checkin;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.monitor.KotlinExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.commons.monitor.ViewModelExtKt;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.model.CheckInActivityState;
import com.disney.wdpro.dinecheckin.checkin.model.ShowErrorBannerModelWrapper;
import com.disney.wdpro.dinecheckin.confirmation.CheckInConfirmationFragment;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInActivityLayoutBinding;
import com.disney.wdpro.dinecheckin.error.CheckInErrorFragment;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import com.disney.wdpro.dinecheckin.partymix.QuestionnaireFragment;
import com.disney.wdpro.dinecheckin.partymix.sections.PersistentBottomSheet;
import com.disney.wdpro.dinecheckin.walkup.NavigatorProvider;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigatorImpl;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.r;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001JB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u001c\u0010\u0019J\r\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u0004J\u0015\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010\u0004J\r\u0010#\u001a\u00020\u0007¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0004J\u001d\u0010'\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001e¢\u0006\u0004\b'\u0010(J\r\u0010*\u001a\u00020)¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R(\u00109\u001a\b\u0012\u0004\u0012\u000208078\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001b\u0010C\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006K"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/CheckInActivity;", "Lcom/disney/wdpro/dinecheckin/checkin/BaseCheckInStackActivity;", "Lcom/disney/wdpro/dinecheckin/walkup/NavigatorProvider;", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState;", "state", "", "onActivityStateChanged", "(Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState;)V", "disableScreenNavigationActions", "enableScreenNavigationActions", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "updateLastUserInteractionFromSession", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "Lcom/disney/wdpro/aligator/d;", "getType", "()Lcom/disney/wdpro/aligator/d;", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onRestoreInstanceState", "outState", "onSaveInstanceState", "submitCheckIn", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "viewMenu", "(Ljava/lang/String;)V", "dismissFlowFromConfirmation", "dismissFlowFromError", "onBackPressed", "onUserInteraction", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "cancelWalkUp", "(Ljava/lang/String;Ljava/lang/String;)V", "", "isWalkUp", "()Z", "Lcom/disney/wdpro/dinecheckin/partymix/sections/PersistentBottomSheet$Model;", "model", "openBottomSheet", "(Lcom/disney/wdpro/dinecheckin/partymix/sections/PersistentBottomSheet$Model;)V", "Lcom/disney/wdpro/dinecheckin/checkin/CheckInActionsActivity;", "actionsActivity", "Lcom/disney/wdpro/dinecheckin/checkin/CheckInActionsActivity;", "getActionsActivity", "()Lcom/disney/wdpro/dinecheckin/checkin/CheckInActionsActivity;", "setActionsActivity", "(Lcom/disney/wdpro/dinecheckin/checkin/CheckInActionsActivity;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/checkin/DineCheckInActivityViewModel;", "activityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getActivityViewModelFactory$dinecheckin_release", "()Lcom/disney/wdpro/fnb/commons/k;", "setActivityViewModelFactory$dinecheckin_release", "(Lcom/disney/wdpro/fnb/commons/k;)V", "activityViewModel$delegate", "Lkotlin/Lazy;", "getActivityViewModel", "()Lcom/disney/wdpro/dinecheckin/checkin/DineCheckInActivityViewModel;", "activityViewModel", "isBackButtonEnabled", "Z", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInActivityLayoutBinding;", "binding", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInActivityLayoutBinding;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInActivity.kt\ncom/disney/wdpro/dinecheckin/checkin/CheckInActivity\n+ 2 BundleExt.kt\ncom/disney/wdpro/fnb/commons/util/BundleExtKt\n+ 3 IntentExt.kt\ncom/disney/wdpro/fnb/commons/util/IntentExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 6 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,253:1\n16#2,4:254\n10#3,4:258\n1#4:262\n41#5,2:263\n29#5:265\n43#5:266\n19#5,3:267\n22#5:271\n19#6:270\n*S KotlinDebug\n*F\n+ 1 CheckInActivity.kt\ncom/disney/wdpro/dinecheckin/checkin/CheckInActivity\n*L\n60#1:254,4\n61#1:258,4\n81#1:263,2\n81#1:265\n81#1:266\n46#1:267,3\n46#1:271\n46#1:270\n*E\n"})
public final class CheckInActivity extends BaseCheckInStackActivity implements NavigatorProvider {

    @NotNull
    private static final String CHECK_IN_SESSION_KEY = "CHECK_IN_SESSION_KEY";

    @Inject
    public CheckInActionsActivity actionsActivity;

    @Inject
    public k<DineCheckInActivityViewModel> activityViewModelFactory;
    private DineCheckInActivityLayoutBinding binding;

    @Nullable
    private CheckInSession checkInSession;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dinecheckin.checkin.d
        public final Object invoke() {
            return CheckInActivity.activityViewModel_delegate$lambda$0(this.a);
        }
    });
    private boolean isBackButtonEnabled = true;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/CheckInActivity$Companion;", "", "<init>", "()V", "newNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "newIntent", "Landroid/content/Intent;", CheckInActivity.CHECK_IN_SESSION_KEY, "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Intent newIntent(Context context, CheckInSession checkInSession) {
            Intent intentPutExtra = new Intent(context, (Class<?>) CheckInActivity.class).putExtra(CheckInActivity.CHECK_IN_SESSION_KEY, checkInSession);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return BaseCheckInStackActivityKt.putExtraScreenTypeStack(intentPutExtra);
        }

        @NotNull
        public final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @NotNull CheckInSession checkInSession) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
            IntentNavigationEntry.b bVarWithAnimations = new IntentNavigationEntry.b(newIntent(context, checkInSession)).withAnimations(new com.disney.wdpro.support.anim.d());
            if (checkInSession.getQuestionnaireType() == QuestionnaireType.WALK_UP) {
                bVarWithAnimations.v(WalkUpListActivityNavigatorImpl.REQUEST_CODE_QUESTIONNAIRE_WALK_UP);
            }
            IntentNavigationEntry intentNavigationEntryM = bVarWithAnimations.m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuestionnaireType.values().length];
            try {
                iArr[QuestionnaireType.CHECK_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuestionnaireType.WALK_UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DineCheckInActivityViewModel activityViewModel_delegate$lambda$0(CheckInActivity checkInActivity) {
        return (DineCheckInActivityViewModel) v1.f(checkInActivity, checkInActivity.getActivityViewModelFactory$dinecheckin_release()).a(DineCheckInActivityViewModel.class);
    }

    private final void disableScreenNavigationActions() {
        DineCheckInActivityLayoutBinding dineCheckInActivityLayoutBinding = this.binding;
        if (dineCheckInActivityLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInActivityLayoutBinding = null;
        }
        LinearLayout linearLayout = dineCheckInActivityLayoutBinding.loadingView.loadingLinearLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "loadingLinearLayout");
        ViewExtKt.setAsVisible(linearLayout);
        this.isBackButtonEnabled = false;
    }

    private final void enableScreenNavigationActions() {
        DineCheckInActivityLayoutBinding dineCheckInActivityLayoutBinding = this.binding;
        if (dineCheckInActivityLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInActivityLayoutBinding = null;
        }
        LinearLayout linearLayout = dineCheckInActivityLayoutBinding.loadingView.loadingLinearLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "loadingLinearLayout");
        ViewExtKt.setAsGone(linearLayout);
        this.isBackButtonEnabled = true;
    }

    private final DineCheckInActivityViewModel getActivityViewModel() {
        return (DineCheckInActivityViewModel) this.activityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onActivityStateChanged(CheckInActivityState state) {
        CancelWalkUpEventNotifier cancelWalkUpEventNotifier;
        if (state instanceof CheckInActivityState.EnableBackButton) {
            this.isBackButtonEnabled = ((CheckInActivityState.EnableBackButton) state).getEnable();
            return;
        }
        if (state instanceof CheckInActivityState.ShowLoader) {
            if (((CheckInActivityState.ShowLoader) state).getShow()) {
                disableScreenNavigationActions();
                return;
            } else {
                enableScreenNavigationActions();
                return;
            }
        }
        if (state instanceof CheckInActivityState.ShowErrorBanner) {
            ShowErrorBannerModelWrapper model = ((CheckInActivityState.ShowErrorBanner) state).getModel();
            getActionsActivity().showErrorBanner(model.getMessage(), model.getTitle(), CheckInActivity.class.getSimpleName(), com.disney.wdpro.support.dialog.c.c.NETWORK_ERROR, model.getEnableRetry(), model.getListener());
            return;
        }
        if (state instanceof CheckInActivityState.UserIdleTimeout) {
            getActivityViewModel().dismissFlow();
            return;
        }
        if (state instanceof CheckInActivityState.CancelWalkUpSuccess) {
            Fragment fragmentA = r.a(getSupportFragmentManager());
            cancelWalkUpEventNotifier = fragmentA instanceof CancelWalkUpEventNotifier ? (CancelWalkUpEventNotifier) fragmentA : null;
            if (cancelWalkUpEventNotifier != null) {
                cancelWalkUpEventNotifier.cancelWalkUpSuccess();
            }
            getActivityViewModel().dismissFlow();
            return;
        }
        if (state instanceof CheckInActivityState.ShowCancelWalkUpErrorBanner) {
            Fragment fragmentA2 = r.a(getSupportFragmentManager());
            cancelWalkUpEventNotifier = fragmentA2 instanceof CancelWalkUpEventNotifier ? (CancelWalkUpEventNotifier) fragmentA2 : null;
            if (cancelWalkUpEventNotifier != null) {
                cancelWalkUpEventNotifier.cancelWalkUpError(((CheckInActivityState.ShowCancelWalkUpErrorBanner) state).getError());
            }
            ShowErrorBannerModelWrapper model2 = ((CheckInActivityState.ShowCancelWalkUpErrorBanner) state).getModel();
            getActionsActivity().showErrorBanner(model2.getMessage(), model2.getTitle(), CheckInActivity.class.getSimpleName(), com.disney.wdpro.support.dialog.c.c.NETWORK_ERROR, model2.getEnableRetry(), model2.getListener());
            return;
        }
        if (state instanceof CheckInActivityState.NavigateToCancelWalkUpError) {
            Fragment fragmentA3 = r.a(getSupportFragmentManager());
            cancelWalkUpEventNotifier = fragmentA3 instanceof CancelWalkUpEventNotifier ? (CancelWalkUpEventNotifier) fragmentA3 : null;
            if (cancelWalkUpEventNotifier != null) {
                cancelWalkUpEventNotifier.cancelWalkUpError(((CheckInActivityState.NavigateToCancelWalkUpError) state).getError());
            }
            getActivityViewModel().navigateToErrorFromConfirmation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$0$2(View view, MotionEvent motionEvent) {
        if (view != null) {
            return view.onTouchEvent(motionEvent);
        }
        return true;
    }

    private final void updateLastUserInteractionFromSession(CheckInSession checkInSession) {
        long lastUserInteractionMillis = checkInSession.getLastUserInteractionMillis();
        if (lastUserInteractionMillis != -1) {
            getActivityViewModel().setLastUserInteractionMillis$dinecheckin_release(lastUserInteractionMillis);
        }
    }

    public final void cancelWalkUp(@NotNull String facilityId, @NotNull String confirmationNumber) {
        Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        Intrinsics.checkNotNullParameter(confirmationNumber, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        getActivityViewModel().cancelWalkUp(facilityId, confirmationNumber);
    }

    public final void dismissFlowFromConfirmation() {
        getActivityViewModel().dismissFlowFromConfirmation();
    }

    public final void dismissFlowFromError() {
        getActivityViewModel().dismissFlow();
    }

    @NotNull
    public final CheckInActionsActivity getActionsActivity() {
        CheckInActionsActivity checkInActionsActivity = this.actionsActivity;
        if (checkInActionsActivity != null) {
            return checkInActionsActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("actionsActivity");
        return null;
    }

    @NotNull
    public final k<DineCheckInActivityViewModel> getActivityViewModelFactory$dinecheckin_release() {
        k<DineCheckInActivityViewModel> kVar = this.activityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activityViewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.NavigatorProvider
    @Nullable
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInStackActivity
    @NotNull
    public com.disney.wdpro.aligator.d getType() {
        return com.disney.wdpro.aligator.d.STACK;
    }

    public final boolean isWalkUp() {
        CheckInSession checkInSession = this.checkInSession;
        return (checkInSession != null ? checkInSession.getQuestionnaireType() : null) == QuestionnaireType.WALK_UP;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    public void onBackPressed() {
        FragmentManager childFragmentManager;
        List listE0;
        if (this.isBackButtonEnabled) {
            Fragment fragmentJ0 = getSupportFragmentManager().J0();
            Fragment fragment = (fragmentJ0 == null || (childFragmentManager = fragmentJ0.getChildFragmentManager()) == null || (listE0 = childFragmentManager.E0()) == null) ? null : (Fragment) listE0.get(0);
            if (fragment != null) {
                if (fragment instanceof QuestionnaireFragment) {
                    CheckInSession checkInSession = this.checkInSession;
                    if ((checkInSession != null ? checkInSession.getQuestionnaireType() : null) == QuestionnaireType.CHECK_IN) {
                        getActivityViewModel().trackCloseAction();
                    } else if (fragment instanceof CheckInConfirmationFragment) {
                        DineCheckInActivityViewModel activityViewModel = getActivityViewModel();
                        activityViewModel.trackBackAction();
                        activityViewModel.dismissFlowAndNavigateToCompletionDeepLink();
                    } else {
                        DineCheckInActivityViewModel activityViewModel2 = getActivityViewModel();
                        activityViewModel2.trackBackAction();
                        activityViewModel2.dismissFlowAndNavigateToCompletionDeepLink();
                    }
                } else if ((fragment instanceof CheckInConfirmationFragment) || (fragment instanceof CheckInErrorFragment)) {
                    DineCheckInActivityViewModel activityViewModel3 = getActivityViewModel();
                    activityViewModel3.trackBackAction();
                    activityViewModel3.dismissFlowAndNavigateToCompletionDeepLink();
                } else {
                    getActivityViewModel().trackBackAction();
                }
            }
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        CheckInSession checkInSession;
        Parcelable parcelable;
        CheckInSession checkInSession2;
        Parcelable parcelable2;
        DineCheckInActivityLayoutBinding dineCheckInActivityLayoutBinding = null;
        if (savedInstanceState != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable2 = (Parcelable) savedInstanceState.getParcelable(CHECK_IN_SESSION_KEY, CheckInSession.class);
            } else {
                Parcelable parcelable3 = savedInstanceState.getParcelable(CHECK_IN_SESSION_KEY);
                if (!(parcelable3 instanceof CheckInSession)) {
                    parcelable3 = null;
                }
                parcelable2 = (CheckInSession) parcelable3;
            }
            checkInSession = (CheckInSession) parcelable2;
        } else {
            checkInSession = null;
        }
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(CHECK_IN_SESSION_KEY, CheckInSession.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(CHECK_IN_SESSION_KEY);
            if (!(parcelableExtra instanceof CheckInSession)) {
                parcelableExtra = null;
            }
            parcelable = (CheckInSession) parcelableExtra;
        }
        CheckInSession checkInSession3 = (CheckInSession) parcelable;
        if (checkInSession != null) {
            checkInSession3 = checkInSession;
        }
        this.checkInSession = checkInSession3;
        if (checkInSession3 == null) {
            finish();
            return;
        }
        super.onCreate(savedInstanceState);
        if (checkInSession != null && (checkInSession2 = this.checkInSession) != null) {
            if (!checkInSession2.isInitialized()) {
                checkInSession2 = null;
            }
            if (checkInSession2 != null) {
                getActivityViewModel().restoreSession(checkInSession2);
            }
        }
        DineCheckInActivityLayoutBinding dineCheckInActivityLayoutBindingInflate = DineCheckInActivityLayoutBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(dineCheckInActivityLayoutBindingInflate, "inflate(...)");
        this.binding = dineCheckInActivityLayoutBindingInflate;
        if (dineCheckInActivityLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInActivityLayoutBindingInflate = null;
        }
        setContentView(dineCheckInActivityLayoutBindingInflate.getRoot());
        DineCheckInActivityLayoutBinding dineCheckInActivityLayoutBinding2 = this.binding;
        if (dineCheckInActivityLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInActivityLayoutBinding2 = null;
        }
        dineCheckInActivityLayoutBinding2.loadingView.loadingDescriptionTextView.setText(getActivityViewModel().submitLoadingDescription());
        DineCheckInActivityLayoutBinding dineCheckInActivityLayoutBinding3 = this.binding;
        if (dineCheckInActivityLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dineCheckInActivityLayoutBinding = dineCheckInActivityLayoutBinding3;
        }
        dineCheckInActivityLayoutBinding.loadingView.loadingLinearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.dinecheckin.checkin.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return CheckInActivity.onCreate$lambda$0$2(view, motionEvent);
            }
        });
        u8.b.a(this, R.id.check_in_nav_host_fragment).b0(R.navigation.check_in_navigation);
        m0<CheckInActivityState> activityStateLiveData$dinecheckin_release = getActivityViewModel().getActivityStateLiveData$dinecheckin_release();
        ViewModelExtKt.unObserve(this, activityStateLiveData$dinecheckin_release);
        activityStateLiveData$dinecheckin_release.observe(this, new s0() { // from class: com.disney.wdpro.dinecheckin.checkin.CheckInActivity$onCreate$lambda$0$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onActivityStateChanged((CheckInActivityState) t);
            }
        });
        updateLastUserInteractionFromSession(checkInSession3);
        getActivityViewModel().fetchMealPeriod();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(@NotNull Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super/*android.app.Activity*/.onRestoreInstanceState(savedInstanceState);
        getActivityViewModel().onRestoreInstanceState(savedInstanceState);
    }

    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(outState);
        outState.putParcelable(CHECK_IN_SESSION_KEY, this.checkInSession);
        getActivityViewModel().onSaveInstanceState(outState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onUserInteraction() {
        super/*android.app.Activity*/.onUserInteraction();
        getActivityViewModel().onUserInteraction();
    }

    public final void openBottomSheet(@NotNull PersistentBottomSheet.Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        PersistentBottomSheet persistentBottomSheet = new PersistentBottomSheet(model);
        persistentBottomSheet.show(getSupportFragmentManager(), persistentBottomSheet.getTag());
    }

    public final void setActionsActivity(@NotNull CheckInActionsActivity checkInActionsActivity) {
        Intrinsics.checkNotNullParameter(checkInActionsActivity, "<set-?>");
        this.actionsActivity = checkInActionsActivity;
    }

    public final void setActivityViewModelFactory$dinecheckin_release(@NotNull k<DineCheckInActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.activityViewModelFactory = kVar;
    }

    public final void submitCheckIn() {
        CheckInSession checkInSession = this.checkInSession;
        QuestionnaireType questionnaireType = checkInSession != null ? checkInSession.getQuestionnaireType() : null;
        int i = questionnaireType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[questionnaireType.ordinal()];
        if (i == 1) {
            getActivityViewModel().submitCheckIn();
        } else {
            if (i != 2) {
                return;
            }
            getActivityViewModel().submitWalkUp();
        }
    }

    public final void viewMenu(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        getActivityViewModel().viewMenu(facilityId);
    }
}

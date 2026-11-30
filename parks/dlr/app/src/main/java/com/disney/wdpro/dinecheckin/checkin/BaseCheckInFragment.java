package com.disney.wdpro.dinecheckin.checkin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.r;
import androidx.lifecycle.v1;
import com.disney.wdpro.commons.monitor.ContextExtKt;
import com.disney.wdpro.commons.monitor.KotlinExtKt;
import com.disney.wdpro.dinecheckin.checkin.model.CheckInFlowState;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import com.disney.wdpro.fnb.commons.k;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\tJ!\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001c\u001a\u00020\u00118@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u001e\u001a\u00020\u001d8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/BaseCheckInFragment;", "Lcom/disney/wdpro/dinecheckin/common/BaseDineCheckInFragment;", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInFlowState;", "checkInFlowState", "", "updateFlowState", "(Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInFlowState;)V", "()Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInFlowState;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/checkin/DineCheckInActivityViewModel;", "activityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getActivityViewModelFactory$dinecheckin_release", "()Lcom/disney/wdpro/fnb/commons/k;", "setActivityViewModelFactory$dinecheckin_release", "(Lcom/disney/wdpro/fnb/commons/k;)V", "activityViewModel$delegate", "Lkotlin/Lazy;", "getActivityViewModel$dinecheckin_release", "()Lcom/disney/wdpro/dinecheckin/checkin/DineCheckInActivityViewModel;", "activityViewModel", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions$dinecheckin_release", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions$dinecheckin_release", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseCheckInFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCheckInFragment.kt\ncom/disney/wdpro/dinecheckin/checkin/BaseCheckInFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,67:1\n19#2,3:68\n22#2:72\n19#3:71\n*S KotlinDebug\n*F\n+ 1 BaseCheckInFragment.kt\ncom/disney/wdpro/dinecheckin/checkin/BaseCheckInFragment\n*L\n25#1:68,3\n25#1:72\n25#1:71\n*E\n"})
public abstract class BaseCheckInFragment extends BaseDineCheckInFragment {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dinecheckin.checkin.b
        public final Object invoke() {
            return BaseCheckInFragment.activityViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<DineCheckInActivityViewModel> activityViewModelFactory;

    @Inject
    public HeaderActions headerActions;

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
    public static final DineCheckInActivityViewModel activityViewModel_delegate$lambda$0(BaseCheckInFragment baseCheckInFragment) {
        r rVarRequireActivity = baseCheckInFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (DineCheckInActivityViewModel) v1.f(rVarRequireActivity, baseCheckInFragment.getActivityViewModelFactory$dinecheckin_release()).a(DineCheckInActivityViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(BaseCheckInFragment baseCheckInFragment) {
        CheckInActivity activity = baseCheckInFragment.getActivity();
        CheckInActivity checkInActivity = activity instanceof CheckInActivity ? activity : null;
        if (checkInActivity != null) {
            checkInActivity.sendAccessibilityFocusToHeader();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateFlowState(CheckInFlowState checkInFlowState) throws NoWhenBranchMatchedException {
        String errorTitle = null;
        if (checkInFlowState instanceof CheckInFlowState.Questionnaire) {
            int i = WhenMappings.$EnumSwitchMapping$0[getActivityViewModel$dinecheckin_release().getQuestionnaireType().ordinal()];
            if (i == 1) {
                DineCheckInCopyProvider dineCheckInCopyProvider = this.copyProvider;
                if (dineCheckInCopyProvider != null) {
                    errorTitle = dineCheckInCopyProvider.getCheckInScreenTitle();
                }
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                DineCheckInCopyProvider dineCheckInCopyProvider2 = this.copyProvider;
                if (dineCheckInCopyProvider2 != null) {
                    errorTitle = dineCheckInCopyProvider2.getWalkUpListScreenTitle();
                }
            }
        } else if (checkInFlowState instanceof CheckInFlowState.Confirmation) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[getActivityViewModel$dinecheckin_release().getQuestionnaireType().ordinal()];
            if (i2 == 1) {
                DineCheckInCopyProvider dineCheckInCopyProvider3 = this.copyProvider;
                if (dineCheckInCopyProvider3 != null) {
                    errorTitle = dineCheckInCopyProvider3.getCheckInConfirmationScreenHeader();
                }
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                DineCheckInCopyProvider dineCheckInCopyProvider4 = this.copyProvider;
                if (dineCheckInCopyProvider4 != null) {
                    errorTitle = dineCheckInCopyProvider4.getWalkUpConfirmationScreenHeader();
                }
            }
        } else {
            if (!(checkInFlowState instanceof CheckInFlowState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = WhenMappings.$EnumSwitchMapping$0[getActivityViewModel$dinecheckin_release().getQuestionnaireType().ordinal()];
            if (i3 == 1) {
                DineCheckInCopyProvider dineCheckInCopyProvider5 = this.copyProvider;
                if (dineCheckInCopyProvider5 != null) {
                    errorTitle = dineCheckInCopyProvider5.getErrorTitle();
                }
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                errorTitle = getActivityViewModel$dinecheckin_release().getFacilityName();
            }
        }
        getActivityViewModel$dinecheckin_release().setCheckInStep(checkInFlowState);
        getHeaderActions$dinecheckin_release().updateTitle(errorTitle);
    }

    @NotNull
    public abstract CheckInFlowState checkInFlowState();

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void denied(@NotNull jm.f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull jm.f fVar) {
        super.deniedPermanently(fVar);
    }

    @NotNull
    public final DineCheckInActivityViewModel getActivityViewModel$dinecheckin_release() {
        return (DineCheckInActivityViewModel) this.activityViewModel.getValue();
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

    @NotNull
    public final HeaderActions getHeaderActions$dinecheckin_release() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        updateFlowState(checkInFlowState());
        Context context = getContext();
        if (context != null) {
            ContextExtKt.runIfScreenReaderOn(context, new Function0() { // from class: com.disney.wdpro.dinecheckin.checkin.a
                public final Object invoke() {
                    return BaseCheckInFragment.onViewCreated$lambda$0(this.a);
                }
            });
        }
    }

    public final void setActivityViewModelFactory$dinecheckin_release(@NotNull k<DineCheckInActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.activityViewModelFactory = kVar;
    }

    public final void setHeaderActions$dinecheckin_release(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }
}

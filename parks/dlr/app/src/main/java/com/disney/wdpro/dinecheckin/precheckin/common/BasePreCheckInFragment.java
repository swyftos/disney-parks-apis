package com.disney.wdpro.dinecheckin.precheckin.common;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.commons.monitor.ContextExtKt;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.precheckin.common.model.PreCheckInFlowState;
import javax.inject.Inject;
import jm.f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J&\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u000bH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/common/BasePreCheckInFragment;", "Lcom/disney/wdpro/dinecheckin/common/BaseDineCheckInFragment;", "<init>", "()V", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions$dinecheckin_release", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions$dinecheckin_release", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "preCheckInState", "Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState;", "layoutId", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "updateFlowState", "preCheckInFlowState", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BasePreCheckInFragment extends BaseDineCheckInFragment {
    public static final int $stable = 8;

    @Inject
    public HeaderActions headerActions;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(BasePreCheckInFragment basePreCheckInFragment) {
        DinePreCheckInActivity activity = basePreCheckInFragment.getActivity();
        DinePreCheckInActivity dinePreCheckInActivity = activity instanceof DinePreCheckInActivity ? activity : null;
        if (dinePreCheckInActivity != null) {
            dinePreCheckInActivity.sendAccessibilityFocusToHeader();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateFlowState(PreCheckInFlowState preCheckInFlowState) throws NoWhenBranchMatchedException {
        String errorTitle;
        if (preCheckInFlowState instanceof PreCheckInFlowState.Loading) {
            getHeaderActions$dinecheckin_release().showTitle(false);
            getHeaderActions$dinecheckin_release().updateTitle("");
            return;
        }
        if (preCheckInFlowState instanceof PreCheckInFlowState.LocationServices) {
            getHeaderActions$dinecheckin_release().showTitle(true);
            HeaderActions headerActions$dinecheckin_release = getHeaderActions$dinecheckin_release();
            DineCheckInCopyProvider dineCheckInCopyProvider = this.copyProvider;
            errorTitle = dineCheckInCopyProvider != null ? dineCheckInCopyProvider.getLocationPermissionDisabledHeader() : null;
            headerActions$dinecheckin_release.updateTitle(errorTitle != null ? errorTitle : "");
            return;
        }
        if (!(preCheckInFlowState instanceof PreCheckInFlowState.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        getHeaderActions$dinecheckin_release().showTitle(true);
        HeaderActions headerActions$dinecheckin_release2 = getHeaderActions$dinecheckin_release();
        DineCheckInCopyProvider dineCheckInCopyProvider2 = this.copyProvider;
        errorTitle = dineCheckInCopyProvider2 != null ? dineCheckInCopyProvider2.getErrorTitle() : null;
        headerActions$dinecheckin_release2.updateTitle(errorTitle != null ? errorTitle : "");
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void denied(@NotNull f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull f fVar) {
        super.deniedPermanently(fVar);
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

    public abstract int layoutId();

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(layoutId(), container, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        updateFlowState(preCheckInState());
        Context context = getContext();
        if (context != null) {
            ContextExtKt.runIfScreenReaderOn(context, new Function0() { // from class: com.disney.wdpro.dinecheckin.precheckin.common.a
                public final Object invoke() {
                    return BasePreCheckInFragment.onViewCreated$lambda$0(this.a);
                }
            });
        }
    }

    @NotNull
    public abstract PreCheckInFlowState preCheckInState();

    public final void setHeaderActions$dinecheckin_release(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }
}

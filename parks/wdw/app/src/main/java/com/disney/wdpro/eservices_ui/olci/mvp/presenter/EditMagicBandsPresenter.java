package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.olci.mvp.model.ReviewModel;
import com.disney.wdpro.eservices_ui.olci.mvp.view.EditMagicBandsView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u000fH\u0002J\u0006\u0010\u0011\u001a\u00020\u000bJ\u0006\u0010\u0012\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditMagicBandsPresenter;", "", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/ReviewModel;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/model/ReviewModel;)V", "getModel", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/model/ReviewModel;", "view", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/EditMagicBandsView;", "setView", "", "loadData", "onContinueButtonPressed", "magicBandsOptedOut", "", "isMagicBandsOptOut", "trackMagicBandsEditOrderBackButton", "trackMagicBandsEditOrderDismissButton", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EditMagicBandsPresenter {
    public static final int $stable = 8;

    @NotNull
    private final ReviewModel model;

    @Nullable
    private EditMagicBandsView view;

    @Inject
    public EditMagicBandsPresenter(@NotNull ReviewModel reviewModel) {
        Intrinsics.checkNotNullParameter(reviewModel, MMEConstants.ML_MODEL);
        this.model = reviewModel;
    }

    private final boolean isMagicBandsOptOut() {
        ReviewModel reviewModel = this.model;
        EditMagicBandsView editMagicBandsView = this.view;
        return reviewModel.isMagicBandsOptOut(editMagicBandsView != null ? editMagicBandsView.getActivity() : null);
    }

    @NotNull
    public final ReviewModel getModel() {
        return this.model;
    }

    public final void loadData() {
        EditMagicBandsView editMagicBandsView = this.view;
        if (editMagicBandsView != null) {
            editMagicBandsView.getActivity();
        }
    }

    public final void onContinueButtonPressed(boolean magicBandsOptedOut) {
        EditMagicBandsView editMagicBandsView = this.view;
        if (editMagicBandsView != null) {
            this.model.trackMagicBandsEditOrderContinueButton(editMagicBandsView.getActivity(), magicBandsOptedOut);
            this.model.setMagicBandsOptedOut(magicBandsOptedOut, editMagicBandsView.getActivity());
            editMagicBandsView.goBack();
        }
    }

    public final void setView(@Nullable EditMagicBandsView view) {
        this.view = view;
        if (view != null) {
            view.setMagicBandsChecked(isMagicBandsOptOut());
            this.model.trackMagicBandsEditOrderScreen(view.getActivity());
        }
    }

    public final void trackMagicBandsEditOrderBackButton() {
        ReviewModel reviewModel = this.model;
        EditMagicBandsView editMagicBandsView = this.view;
        reviewModel.trackMagicBandsEditOrderBackButton(editMagicBandsView != null ? editMagicBandsView.getActivity() : null);
    }

    public final void trackMagicBandsEditOrderDismissButton() {
        ReviewModel reviewModel = this.model;
        EditMagicBandsView editMagicBandsView = this.view;
        reviewModel.trackMagicBandsEditOrderDismissButton(editMagicBandsView != null ? editMagicBandsView.getActivity() : null);
    }
}

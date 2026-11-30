package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import android.app.Activity;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.TermsAndConditionsSection;
import com.disney.wdpro.eservices_ui.olci.mvp.model.TermsModel;
import com.disney.wdpro.eservices_ui.olci.mvp.view.TermsView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/TermsPresenter;", "", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/TermsModel;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/model/TermsModel;)V", "view", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/TermsView;", "setView", "", "loadData", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TermsPresenter {
    public static final int $stable = 8;

    @NotNull
    private final TermsModel model;

    @Nullable
    private TermsView view;

    @Inject
    public TermsPresenter(@NotNull TermsModel termsModel) {
        Intrinsics.checkNotNullParameter(termsModel, MMEConstants.ML_MODEL);
        this.model = termsModel;
    }

    public final void loadData() {
        TermsView termsView = this.view;
        Activity activity = termsView != null ? termsView.getActivity() : null;
        TermsAndConditionsSection termsAndConditionsSection = this.model.getTermsAndConditionsSection(activity);
        TermsView termsView2 = this.view;
        if (termsView2 != null) {
            termsView2.displayTermsAndConditions(this.model.getTermsAndConditions(activity));
        }
        TermsView termsView3 = this.view;
        if (termsView3 != null) {
            termsView3.setTitleAndContentDescription(termsAndConditionsSection.getTitle(), termsAndConditionsSection.getTitleAccessibility());
        }
    }

    public final void setView(@Nullable TermsView view) {
        this.view = view;
    }
}

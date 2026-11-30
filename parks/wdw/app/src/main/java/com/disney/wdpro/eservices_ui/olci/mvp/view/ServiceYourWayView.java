package com.disney.wdpro.eservices_ui.olci.mvp.view;

import android.app.Activity;
import android.net.Uri;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ServiceYourWayViewModel;
import com.disney.wdpro.facilityui.fragments.detail.n;
import gp.x;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H&¢\u0006\u0004\b\u0011\u0010\u000bJ\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/view/ServiceYourWayView;", "", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ServiceYourWayViewModel;", "viewModel", "", "setViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ServiceYourWayViewModel;)V", "setContent", "()V", "setServiceYourWayOptIn", "Landroid/net/Uri;", "learnMoreUri", "openWebPage", "(Landroid/net/Uri;)V", "goBack", "Lgp/x;", n.FACILITY_PARAM, "navigateToFinderDetailWithFacility", "(Lgp/x;)V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ServiceYourWayView {
    @Nullable
    Activity getActivity();

    void goBack();

    void navigateToFinderDetailWithFacility(@NotNull x facility);

    void openWebPage(@NotNull Uri learnMoreUri);

    void setContent();

    void setServiceYourWayOptIn();

    void setViewModel(@NotNull ServiceYourWayViewModel viewModel);
}

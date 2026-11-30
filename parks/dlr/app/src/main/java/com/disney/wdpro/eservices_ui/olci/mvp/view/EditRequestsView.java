package com.disney.wdpro.eservices_ui.olci.mvp.view;

import android.app.Activity;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.EditRequestsViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\b\u0010\u000f\u001a\u00020\u0005H&J\b\u0010\u0010\u001a\u00020\u0005H&J\b\u0010\u0011\u001a\u00020\u0005H&J\b\u0010\u0012\u001a\u00020\u0005H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/view/EditRequestsView;", "", "getActivity", "Landroid/app/Activity;", "setTitleAndContentDescription", "", "setContentInfo", "goBack", "setViewModel", "editRequestsViewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/EditRequestsViewModel;", "setFirstRequest", "accommodationProfile", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "setSecondRequest", "setRoomReadyOverLocation", "updatePickersContent", "clearFirstRequest", "clearSecondRequest", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface EditRequestsView {
    void clearFirstRequest();

    void clearSecondRequest();

    @Nullable
    Activity getActivity();

    void goBack();

    void setContentInfo();

    void setFirstRequest(@Nullable AccommodationProfile accommodationProfile);

    void setRoomReadyOverLocation();

    void setSecondRequest(@Nullable AccommodationProfile accommodationProfile);

    void setTitleAndContentDescription();

    void setViewModel(@NotNull EditRequestsViewModel editRequestsViewModel);

    void updatePickersContent();
}

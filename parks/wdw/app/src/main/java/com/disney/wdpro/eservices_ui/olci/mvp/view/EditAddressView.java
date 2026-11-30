package com.disney.wdpro.eservices_ui.olci.mvp.view;

import android.app.Activity;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationAddressModalSection;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.service.model.Address;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0005H&J\b\u0010\u000b\u001a\u00020\u0005H&J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000eH&J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u000eH&J\b\u0010\u0017\u001a\u00020\u0005H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/view/EditAddressView;", "", "getActivity", "Landroid/app/Activity;", "showErrorBanner", "", CallDialogFragment.MESSAGE_ARGS, "", "showInvalidAddressBanner", "showNetworkError", "enableSaveButton", "disableSaveButton", "disableSaveButtonWithAccessibilityError", ResortConfigurationModel.ERROR_KEY, "", "setStaticContent", "reservationAddressModalSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressModalSection;", "continueButtonText", "populateAddressInfo", "address", "Lcom/disney/wdpro/service/model/Address;", "countryCode", "goBack", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface EditAddressView {
    void disableSaveButton();

    void disableSaveButtonWithAccessibilityError(@NotNull String error);

    void enableSaveButton();

    @Nullable
    Activity getActivity();

    void goBack();

    void populateAddressInfo(@Nullable Address address, @NotNull String countryCode);

    void setStaticContent(@NotNull ReservationAddressModalSection reservationAddressModalSection, @NotNull String continueButtonText);

    void showErrorBanner(int message);

    void showInvalidAddressBanner();

    void showNetworkError();
}

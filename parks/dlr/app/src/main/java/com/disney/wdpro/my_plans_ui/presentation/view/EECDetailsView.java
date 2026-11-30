package com.disney.wdpro.my_plans_ui.presentation.view;

import com.disney.wdpro.my_plans_ui.model.UIEECItem;
import com.disney.wdpro.profile_ui.mvp.BaseView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u0012\u001a\u00020\u0003H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/presentation/view/EECDetailsView;", "Lcom/disney/wdpro/profile_ui/mvp/BaseView;", "populateView", "", "uiEECItem", "Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;", "displayCancelReservationView", "visibility", "", "displayPhoneNumber", "phoneNumber", "", "displayCreditCardGuaranteed", "show", "", "displayMissingInfoForDetailBanner", "displayCancelReservationBanner", "toggleCTAReservationCancel", "finishActivity", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface EECDetailsView extends BaseView {
    void displayCancelReservationBanner();

    void displayCancelReservationView(int visibility);

    void displayCreditCardGuaranteed(boolean show);

    void displayMissingInfoForDetailBanner();

    void displayPhoneNumber(int visibility, @NotNull String phoneNumber);

    void finishActivity();

    void populateView(@NotNull UIEECItem uiEECItem);

    void toggleCTAReservationCancel(boolean show);
}

package com.disney.wdpro.eservices_ui.olci.mvp.view;

import android.net.Uri;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.facilityui.fragments.detail.n;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import gp.x;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0004J\u001f\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0002H&¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0002H&¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0002H&¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010$\u001a\u00020#H&¢\u0006\u0004\b$\u0010%J\u001b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010'\u001a\u0004\u0018\u00010&H&¢\u0006\u0004\b)\u0010*¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/view/ReviewView;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/OlciView;", "", "navigateToEditArrivalTime", "()V", "navigateToTermsConditionsScreen", "navigateToAddressEditScreen", "navigateToEditNotificationsScreen", "navigateToEditMagicBandsScreen", "navigateToEditPetPolicyScreen", "navigateToPinsScreen", "", "agreeButtonIsEnabled", "()Z", "navigateToRoomLocationRequestScreen", "showContent", "hideContent", "", "title", CallDialogFragment.MESSAGE_ARGS, "showFatalErrorBanner", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/net/Uri;", "privacyUri", "openWebPage", "(Landroid/net/Uri;)V", "navigateToEditServiceYourWay", "Lgp/x;", n.FACILITY_PARAM, "navigateToFinderDetailWithFacility", "(Lgp/x;)V", "checkUpdateSection", "clearUpdateSection", "requestFocusOnCardView", "requestFocusOnPinView", "Landroidx/fragment/app/FragmentManager;", "retrieveFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;", "paymentSessionResponse", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "getPaymentFragment", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;)Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ReviewView extends OlciView {
    boolean agreeButtonIsEnabled();

    void checkUpdateSection();

    void clearUpdateSection();

    @Nullable
    PaymentFragment getPaymentFragment(@Nullable PaymentSessionResponse paymentSessionResponse);

    void hideContent();

    void navigateToAddressEditScreen();

    void navigateToEditArrivalTime();

    void navigateToEditMagicBandsScreen();

    void navigateToEditNotificationsScreen();

    void navigateToEditPetPolicyScreen();

    void navigateToEditServiceYourWay();

    void navigateToFinderDetailWithFacility(@NotNull x facility);

    void navigateToPinsScreen();

    void navigateToRoomLocationRequestScreen();

    void navigateToTermsConditionsScreen();

    void openWebPage(@NotNull Uri privacyUri);

    void requestFocusOnCardView();

    void requestFocusOnPinView();

    @NotNull
    FragmentManager retrieveFragmentManager();

    void showContent();

    void showFatalErrorBanner(@NotNull String title, @NotNull String message);
}

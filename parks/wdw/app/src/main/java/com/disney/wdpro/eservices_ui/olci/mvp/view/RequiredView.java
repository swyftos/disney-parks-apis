package com.disney.wdpro.eservices_ui.olci.mvp.view;

import android.net.Uri;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.facilityui.fragments.detail.n;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import gp.x;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00022\b\b\u0001\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\f\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0015H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0015H&¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#J\u001b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010%\u001a\u0004\u0018\u00010$H&¢\u0006\u0004\b'\u0010(¨\u0006)À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/view/RequiredView;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/OlciView;", "", "navigateToReviewScreen", "()V", "navigateToPinsScreen", "navigateToAddressScreen", "Lcom/disney/wdpro/eservices_ui/olci/ui/views/LabelTextFieldWithCheckbox;", "mobileTextField", "removeError", "(Lcom/disney/wdpro/eservices_ui/olci/ui/views/LabelTextFieldWithCheckbox;)V", "", CallDialogFragment.MESSAGE_ARGS, "showError", "(Lcom/disney/wdpro/eservices_ui/olci/ui/views/LabelTextFieldWithCheckbox;Ljava/lang/String;)V", "clearFocusAndHideKeyboard", "closeKeyboard", "Landroid/net/Uri;", "uri", "openWebPage", "(Landroid/net/Uri;)V", "", "title", "showCameraErrorBanner", "(II)V", "Lgp/x;", n.FACILITY_PARAM, "navigateToFinderDetailWithFacility", "(Lgp/x;)V", "position", "requestFocusOnCardView", "(I)V", "requestFocusOnPinView", "Landroidx/fragment/app/FragmentManager;", "retrieveFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;", "paymentSessionResponse", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "getPaymentFragment", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;)Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RequiredView extends OlciView {
    void clearFocusAndHideKeyboard();

    void closeKeyboard();

    @Nullable
    PaymentFragment getPaymentFragment(@Nullable PaymentSessionResponse paymentSessionResponse);

    void navigateToAddressScreen();

    void navigateToFinderDetailWithFacility(@NotNull x facility);

    void navigateToPinsScreen();

    void navigateToReviewScreen();

    void openWebPage(@NotNull Uri uri);

    void removeError(@Nullable LabelTextFieldWithCheckbox mobileTextField);

    void requestFocusOnCardView(int position);

    void requestFocusOnPinView(int position);

    @NotNull
    FragmentManager retrieveFragmentManager();

    void showCameraErrorBanner(int title, int message);

    void showError(@Nullable LabelTextFieldWithCheckbox mobileTextField, @NotNull String message);
}

package com.disney.wdpro.ticketsandpasses.linking.ui.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.e0;
import androidx.lifecycle.v1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConstants;
import com.disney.wdpro.ticketsandpasses.linking.LinkingResourceConstants;
import com.disney.wdpro.ticketsandpasses.linking.R;
import com.disney.wdpro.ticketsandpasses.linking.data.GuestData;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkEntitlementDataEvent;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingAnnualPass;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingEntitlement;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingTicket;
import com.disney.wdpro.ticketsandpasses.linking.databinding.FragmentTicketsAndPassesConfirmLinkingBinding;
import com.disney.wdpro.ticketsandpasses.linking.ui.activities.KEntitlementLinkingActivity;
import com.disney.wdpro.ticketsandpasses.linking.ui.listeners.OnTicketsAndPassesLinkingListener;
import com.disney.wdpro.ticketsandpasses.linking.ui.viewmodels.EntitlementLinkingConfirmViewModel;
import com.disney.wdpro.ticketsandpasses.linking.ui.views.HyperionFloatLabelTextField;
import com.disney.wdpro.ticketsandpasses.linking.utils.EntitlementLinkingAccessibilityUtil;
import com.disney.wdpro.ticketsandpasses.linking.utils.EntitlementLinkingAnalyticsUtils;
import com.disney.wdpro.ticketsandpasses.linking.utils.EntitlementLinkingStringUtils;
import com.disney.wdpro.ticketsandpasses.linking.utils.StringUtils;
import com.disney.wdpro.ticketsandpasses.service.FailureReason;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/fragments/KEntitlementLinkingConfirmFragment;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/fragments/KEntitlementLinkingBaseFragment;", "<init>", "()V", "", "updateLinkingSaveButtonStatus", "observableLinkingLiveData", "configureCardView", "", TicketsAndPassesConstants.KEY_ENTITLEMENT_ID, "getLastFourDigitEntitlementId", "(Ljava/lang/String;)Ljava/lang/String;", "showLoadingMode", "closeLoadingMode", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "onResume", "onDestroyView", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/ticketsandpasses/linking/databinding/FragmentTicketsAndPassesConfirmLinkingBinding;", "_binding", "Lcom/disney/wdpro/ticketsandpasses/linking/databinding/FragmentTicketsAndPassesConfirmLinkingBinding;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/viewmodels/EntitlementLinkingConfirmViewModel;", "entitlementLinkingConfirmViewModel", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/viewmodels/EntitlementLinkingConfirmViewModel;", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "entitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "Landroid/view/View$OnClickListener;", "confirmAndSaveButtonListener", "Landroid/view/View$OnClickListener;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "onErrorBannerListener", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "getBinding", "()Lcom/disney/wdpro/ticketsandpasses/linking/databinding/FragmentTicketsAndPassesConfirmLinkingBinding;", "binding", "Companion", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
@SourceDebugExtension({"SMAP\nKEntitlementLinkingConfirmFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KEntitlementLinkingConfirmFragment.kt\ncom/disney/wdpro/ticketsandpasses/linking/ui/fragments/KEntitlementLinkingConfirmFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,344:1\n1#2:345\n*E\n"})
public final class KEntitlementLinkingConfirmFragment extends KEntitlementLinkingBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String KEY_ENTITLEMENT = "Entitlement";

    @NotNull
    private static final String KEY_SCANNER_FLOW = "isFromScannerFlow";
    private static final int LAST_FOUR_DIGITS_OF_ENTITLEMENT_ID = 4;

    @Nullable
    private FragmentTicketsAndPassesConfirmLinkingBinding _binding;

    @Nullable
    private LinkingEntitlement entitlement;
    private EntitlementLinkingConfirmViewModel entitlementLinkingConfirmViewModel;

    @NotNull
    private final View.OnClickListener confirmAndSaveButtonListener = new View.OnClickListener() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.fragments.b
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            KEntitlementLinkingConfirmFragment.confirmAndSaveButtonListener$lambda$0(this.a, view);
        }
    };

    @NotNull
    private final ErrorBannerFragment.d onErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingConfirmFragment$onErrorBannerListener$1
        public void onErrorBannerDismiss(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
        }

        public void onErrorBannerRetry(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
        }
    };

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/fragments/KEntitlementLinkingConfirmFragment$Companion;", "", "<init>", "()V", "KEY_ENTITLEMENT", "", "KEY_SCANNER_FLOW", "LAST_FOUR_DIGITS_OF_ENTITLEMENT_ID", "", "newInstance", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/fragments/KEntitlementLinkingConfirmFragment;", "entitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "isFromScannerFlow", "", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final KEntitlementLinkingConfirmFragment newInstance(@Nullable LinkingEntitlement entitlement, boolean isFromScannerFlow) {
            KEntitlementLinkingConfirmFragment kEntitlementLinkingConfirmFragment = new KEntitlementLinkingConfirmFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(KEntitlementLinkingConfirmFragment.KEY_ENTITLEMENT, entitlement);
            bundle.putBoolean("isFromScannerFlow", isFromScannerFlow);
            kEntitlementLinkingConfirmFragment.setArguments(bundle);
            return kEntitlementLinkingConfirmFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FailureReason.values().length];
            try {
                iArr[FailureReason.DIRTY_NICKNAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void closeLoadingMode() {
        getBinding().ticketsAndPassesLinkingSaveButton.setVisibility(0);
        getBinding().tnpVistaRadialSpinner.setVisibility(8);
        getBinding().tnpVistaRadialSpinner.stop();
        if (this.entitlement instanceof LinkingAnnualPass) {
            getBinding().annualPassReviewConfirmCard.setAlpha(1.0f);
        } else {
            getBinding().ticketReviewConfirmCard.setAlpha(1.0f);
        }
    }

    private final void configureCardView() {
        LinkingEntitlement linkingEntitlement = this.entitlement;
        if (linkingEntitlement != null) {
            if (linkingEntitlement instanceof LinkingAnnualPass) {
                getBinding().annualPassReviewConfirmCard.setVisibility(0);
                LinkingAnnualPass linkingAnnualPass = (LinkingAnnualPass) linkingEntitlement;
                getBinding().txtLinkingConfirmGuestName.setText(linkingAnnualPass.getGuestFullName());
                TextView textView = getBinding().txtApLinkingConfirmId;
                String entitlementId = linkingAnnualPass.getEntitlementId();
                Intrinsics.checkNotNullExpressionValue(entitlementId, "getEntitlementId(...)");
                textView.setText(getLastFourDigitEntitlementId(entitlementId));
                if (EntitlementLinkingAccessibilityUtil.isAccessibilityEnabled((Activity) getActivity())) {
                    getBinding().txtApLinkingConfirmId.setContentDescription(EntitlementLinkingAccessibilityUtil.getTextWithIndividualDigits(getBinding().txtApLinkingConfirmId.getText().toString()));
                }
                getBinding().txtApLinkingConfirmEntitlementType.setText(linkingAnnualPass.getEntitlementName());
                EntitlementLinkingAccessibilityUtil.setContainerDescription(getActivity(), getBinding().containerApLinking);
                return;
            }
            getBinding().ticketReviewConfirmCard.setVisibility(0);
            TextView textView2 = getBinding().txtTicketLinkingConfirmId;
            String entitlementId2 = linkingEntitlement.getEntitlementId();
            Intrinsics.checkNotNullExpressionValue(entitlementId2, "getEntitlementId(...)");
            textView2.setText(getLastFourDigitEntitlementId(entitlementId2));
            if (EntitlementLinkingAccessibilityUtil.isAccessibilityEnabled((Activity) getActivity())) {
                getBinding().txtTicketLinkingConfirmId.setContentDescription(EntitlementLinkingAccessibilityUtil.getTextWithIndividualDigits(getBinding().txtTicketLinkingConfirmId.getText().toString()));
            }
            getBinding().txtTicketsAndPassesNotFound.setText(getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_DETAILS));
            getBinding().txtTicketLinkingConfirmEntitlementType.setText(linkingEntitlement.getEntitlementName());
            HyperionFloatLabelTextField hyperionFloatLabelTextField = getBinding().txtTicketLinkingFirstName;
            LinkingEntitlement linkingEntitlement2 = this.entitlement;
            Intrinsics.checkNotNull(linkingEntitlement2, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.linking.data.LinkingTicket");
            hyperionFloatLabelTextField.setText(((LinkingTicket) linkingEntitlement2).getGuestFirstName());
            HyperionFloatLabelTextField hyperionFloatLabelTextField2 = getBinding().txtTicketLinkingLastName;
            LinkingEntitlement linkingEntitlement3 = this.entitlement;
            Intrinsics.checkNotNull(linkingEntitlement3, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.linking.data.LinkingTicket");
            hyperionFloatLabelTextField2.setText(((LinkingTicket) linkingEntitlement3).getGuestLastName());
            if (linkingEntitlement.getEntitlementAddOns() != null) {
                List<String> entitlementAddOns = linkingEntitlement.getEntitlementAddOns();
                Intrinsics.checkNotNullExpressionValue(entitlementAddOns, "getEntitlementAddOns(...)");
                if (!entitlementAddOns.isEmpty()) {
                    getBinding().txtApLinkingConfirmEntitlementAddons.setVisibility(0);
                    String assignmentText = linkingEntitlement.getEntitlementAddOns().size() > 1 ? getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_ADD_ONS_PREFIX_MULTI) : getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_ADD_ONS_PREFIX);
                    List<String> entitlementAddOns2 = linkingEntitlement.getEntitlementAddOns();
                    Intrinsics.checkNotNullExpressionValue(entitlementAddOns2, "getEntitlementAddOns(...)");
                    SpannableString spannableString = new SpannableString(assignmentText + CollectionsKt.joinToString$default(entitlementAddOns2, StringUtils.LABEL_SEPARATOR, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                    spannableString.setSpan(new StyleSpan(1), 0, assignmentText.length(), 33);
                    getBinding().txtApLinkingConfirmEntitlementAddons.setText(spannableString);
                }
            }
            TextWatcher textWatcher = new TextWatcher() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingConfirmFragment$configureCardView$1$firstNameLastNameTextWatcher$1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    this.this$0.updateLinkingSaveButtonStatus();
                }
            };
            EntitlementLinkingStringUtils.setMultipleErrorMessagesForName(getBinding().txtTicketLinkingFirstName, getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_NAME_MIN_CHAR_VALIDATOR), getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_VALIDATION_FIRST_NAME_MIN_ERROR), getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_NAME_MAX_CHAR_VALIDATOR), getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_VALIDATION_NAME_MAX_ERROR));
            getBinding().txtTicketLinkingFirstName.addFilter(new InputFilter.LengthFilter(getResources().getInteger(R.integer.max_length_firstname)));
            getBinding().txtTicketLinkingFirstName.getEditText().addTextChangedListener(textWatcher);
            getBinding().txtTicketLinkingFirstName.setFloatingTextLabel(getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_FIRST_NAME_LABEL));
            getBinding().txtTicketLinkingFirstName.setType(getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_FIRST_NAME_LABEL));
            getBinding().txtTicketLinkingFirstName.setHintText(getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_FIRST_NAME_PROMPT));
            EntitlementLinkingStringUtils.setMultipleErrorMessagesForLastName(getBinding().txtTicketLinkingLastName, getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_NAME_MIN_CHAR_VALIDATOR), getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_VALIDATION_LAST_NAME_MIN_ERROR), getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_NAME_MAX_CHAR_VALIDATOR), getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_VALIDATION_NAME_MAX_ERROR));
            getBinding().txtTicketLinkingLastName.addFilter(new InputFilter.LengthFilter(getResources().getInteger(R.integer.max_length_firstname)));
            getBinding().txtTicketLinkingLastName.getEditText().addTextChangedListener(textWatcher);
            getBinding().txtTicketLinkingLastName.setFloatingTextLabel(getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_LAST_NAME_LABEL));
            getBinding().txtTicketLinkingLastName.setType(getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_LAST_NAME_LABEL));
            getBinding().txtTicketLinkingLastName.setHintText(getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_LAST_NAME_PROMPT));
            EntitlementLinkingAccessibilityUtil.setContainerDescription(getActivity(), getBinding().containerTicketLinking);
            updateLinkingSaveButtonStatus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void confirmAndSaveButtonListener$lambda$0(KEntitlementLinkingConfirmFragment kEntitlementLinkingConfirmFragment, View view) {
        GuestData guestDataBuilder;
        kEntitlementLinkingConfirmFragment.showLoadingMode();
        String userSwid = kEntitlementLinkingConfirmFragment.getUserSwid();
        if (userSwid != null) {
            boolean z = true;
            EntitlementLinkingConfirmViewModel entitlementLinkingConfirmViewModel = null;
            if (kEntitlementLinkingConfirmFragment.entitlement instanceof LinkingAnnualPass) {
                if (kEntitlementLinkingConfirmFragment.getIsFastPassEnabled() && !kEntitlementLinkingConfirmFragment.getBinding().txtLinkingConfirmCheckBox.isChecked()) {
                    z = false;
                }
                guestDataBuilder = GuestData.builder().setSwid(userSwid).isLinkAsPrimary(z).builder();
                Intrinsics.checkNotNullExpressionValue(guestDataBuilder, "builder(...)");
            } else {
                GuestData.Builder builderIsLinkAsPrimary = GuestData.builder().setSwid(userSwid).isLinkAsPrimary(true);
                String text = kEntitlementLinkingConfirmFragment.getBinding().txtTicketLinkingFirstName.getText();
                GuestData.Builder ticketFirstName = builderIsLinkAsPrimary.setTicketFirstName(text != null ? StringsKt.trim(text).toString() : null);
                String text2 = kEntitlementLinkingConfirmFragment.getBinding().txtTicketLinkingLastName.getText();
                guestDataBuilder = ticketFirstName.setTicketLastName(text2 != null ? StringsKt.trim(text2).toString() : null).builder();
                Intrinsics.checkNotNullExpressionValue(guestDataBuilder, "builder(...)");
            }
            EntitlementLinkingConfirmViewModel entitlementLinkingConfirmViewModel2 = kEntitlementLinkingConfirmFragment.entitlementLinkingConfirmViewModel;
            if (entitlementLinkingConfirmViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entitlementLinkingConfirmViewModel");
            } else {
                entitlementLinkingConfirmViewModel = entitlementLinkingConfirmViewModel2;
            }
            LinkingEntitlement linkingEntitlement = kEntitlementLinkingConfirmFragment.entitlement;
            Intrinsics.checkNotNull(linkingEntitlement);
            entitlementLinkingConfirmViewModel.linkEntitlement(linkingEntitlement, guestDataBuilder);
        }
    }

    private final FragmentTicketsAndPassesConfirmLinkingBinding getBinding() {
        FragmentTicketsAndPassesConfirmLinkingBinding fragmentTicketsAndPassesConfirmLinkingBinding = this._binding;
        Intrinsics.checkNotNull(fragmentTicketsAndPassesConfirmLinkingBinding);
        return fragmentTicketsAndPassesConfirmLinkingBinding;
    }

    private final String getLastFourDigitEntitlementId(String entitlementId) {
        return getLinkResourceManager().getFormattedCode(LinkingResourceConstants.KEY_ASSIGNMENT_TICKET_ENDING_IN, entitlementId);
    }

    @JvmStatic
    @NotNull
    public static final KEntitlementLinkingConfirmFragment newInstance(@Nullable LinkingEntitlement linkingEntitlement, boolean z) {
        return INSTANCE.newInstance(linkingEntitlement, z);
    }

    private final void observableLinkingLiveData() {
        EntitlementLinkingConfirmViewModel entitlementLinkingConfirmViewModel = this.entitlementLinkingConfirmViewModel;
        EntitlementLinkingConfirmViewModel entitlementLinkingConfirmViewModel2 = null;
        if (entitlementLinkingConfirmViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementLinkingConfirmViewModel");
            entitlementLinkingConfirmViewModel = null;
        }
        com.disney.wdpro.commons.livedata.b<LinkEntitlementDataEvent> successLiveData = entitlementLinkingConfirmViewModel.getSuccessLiveData();
        e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        successLiveData.observe(viewLifecycleOwner, new KEntitlementLinkingConfirmFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.fragments.c
            public final Object invoke(Object obj) {
                return KEntitlementLinkingConfirmFragment.observableLinkingLiveData$lambda$0(this.a, (LinkEntitlementDataEvent) obj);
            }
        }));
        EntitlementLinkingConfirmViewModel entitlementLinkingConfirmViewModel3 = this.entitlementLinkingConfirmViewModel;
        if (entitlementLinkingConfirmViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementLinkingConfirmViewModel");
        } else {
            entitlementLinkingConfirmViewModel2 = entitlementLinkingConfirmViewModel3;
        }
        com.disney.wdpro.commons.livedata.b<FailureReason> errorLiveData = entitlementLinkingConfirmViewModel2.getErrorLiveData();
        e0 viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        errorLiveData.observe(viewLifecycleOwner2, new KEntitlementLinkingConfirmFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.fragments.d
            public final Object invoke(Object obj) {
                return KEntitlementLinkingConfirmFragment.observableLinkingLiveData$lambda$1(this.a, (FailureReason) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observableLinkingLiveData$lambda$0(KEntitlementLinkingConfirmFragment kEntitlementLinkingConfirmFragment, LinkEntitlementDataEvent linkEntitlementDataEvent) {
        Intrinsics.checkNotNullParameter(linkEntitlementDataEvent, "linkEntitlementDataEvent");
        kEntitlementLinkingConfirmFragment.closeLoadingMode();
        OnTicketsAndPassesLinkingListener listener = kEntitlementLinkingConfirmFragment.getListener();
        if (listener != null) {
            listener.onLinkComplete(linkEntitlementDataEvent.getEntitlementResponse(), linkEntitlementDataEvent.isSuccess());
        }
        k kVar = ((com.disney.wdpro.commons.f) kEntitlementLinkingConfirmFragment).analyticsHelper;
        Bundle arguments = kEntitlementLinkingConfirmFragment.getArguments();
        boolean z = false;
        if (arguments != null && arguments.getBoolean("isFromScannerFlow")) {
            z = true;
        }
        Map<String, String> analyticsContextData = EntitlementLinkingAnalyticsUtils.getAnalyticsContextData(kVar, z);
        Intrinsics.checkNotNull(analyticsContextData);
        analyticsContextData.put("&&products", EntitlementLinkingAnalyticsUtils.getAnalyticsProductString(kEntitlementLinkingConfirmFragment.entitlement, kEntitlementLinkingConfirmFragment.getParkAppConfiguration()));
        LinkingEntitlement linkingEntitlement = kEntitlementLinkingConfirmFragment.entitlement;
        analyticsContextData.put(EntitlementLinkingConstants.ANALYTICS_CONTEXT_KEY_VISUAL_ID, linkingEntitlement != null ? linkingEntitlement.getEntitlementId() : null);
        ((com.disney.wdpro.commons.f) kEntitlementLinkingConfirmFragment).analyticsHelper.d("tools/tktsandpasses/claim/confirmation", KEntitlementLinkingConfirmFragment.class.getSimpleName(), analyticsContextData);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observableLinkingLiveData$lambda$1(KEntitlementLinkingConfirmFragment kEntitlementLinkingConfirmFragment, FailureReason failureReason) {
        Intrinsics.checkNotNullParameter(failureReason, "error");
        if (WhenMappings.$EnumSwitchMapping$0[failureReason.ordinal()] == 1) {
            String assignmentText = kEntitlementLinkingConfirmFragment.getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_DIRTY_WORD_ERROR);
            kEntitlementLinkingConfirmFragment.getBinding().txtTicketLinkingFirstName.showOneTimeError(assignmentText);
            EntitlementLinkingAccessibilityUtil.sendPostForFocusSettingDescription(kEntitlementLinkingConfirmFragment.getActivity(), kEntitlementLinkingConfirmFragment.getBinding().txtTicketLinkingFirstName, kEntitlementLinkingConfirmFragment.getString(R.string.tickets_and_passes_alert_prefix), assignmentText, kEntitlementLinkingConfirmFragment.getBinding().txtTicketLinkingFirstName.getEditText().getText().toString());
            kEntitlementLinkingConfirmFragment.getBinding().txtTicketLinkingLastName.showOneTimeError(assignmentText);
            EntitlementLinkingAccessibilityUtil.sendPostForFocusSettingDescription(kEntitlementLinkingConfirmFragment.getActivity(), kEntitlementLinkingConfirmFragment.getBinding().txtTicketLinkingLastName, kEntitlementLinkingConfirmFragment.getString(R.string.tickets_and_passes_alert_prefix), assignmentText, kEntitlementLinkingConfirmFragment.getBinding().txtTicketLinkingLastName.getEditText().getText().toString());
        } else {
            kEntitlementLinkingConfirmFragment.showErrorBanner(kEntitlementLinkingConfirmFragment.getLinkResourceManager().getErrorMessage(failureReason), kEntitlementLinkingConfirmFragment.onErrorBannerListener, null);
        }
        return Unit.INSTANCE;
    }

    private final void showLoadingMode() {
        getBinding().ticketsAndPassesLinkingSaveButton.setVisibility(8);
        getBinding().tnpVistaRadialSpinner.setVisibility(0);
        if (this.entitlement instanceof LinkingAnnualPass) {
            getBinding().annualPassReviewConfirmCard.setAlpha(0.3f);
            setupVistaRadialModel(getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_PASS_LOADING_MESSAGE), getBinding().tnpVistaRadialSpinner);
        } else {
            getBinding().ticketReviewConfirmCard.setAlpha(0.3f);
            setupVistaRadialModel(getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_TICKET_LOADING_MESSAGE), getBinding().tnpVistaRadialSpinner);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLinkingSaveButtonStatus() {
        getBinding().ticketsAndPassesLinkingSaveButton.setEnabled(getBinding().txtTicketLinkingFirstName.getIsValid() && getBinding().txtTicketLinkingLastName.getIsValid());
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingBaseFragment
    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingBaseFragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (getBinding().txtLinkingConfirmCheckBox != null) {
            getBinding().txtLinkingConfirmCheckBox.setVisibility(((this.entitlement instanceof LinkingAnnualPass) && getIsFastPassEnabled()) ? 0 : 8);
            getBinding().txtLinkingConfirmCheckBox.setText(getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_PRIMARY_GUEST_CHECK_BOX));
        }
        KEntitlementLinkingActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.linking.ui.activities.KEntitlementLinkingActivity");
        activity.getStackComponent().c(getLinkResourceManager().getAssignmentText("navigationTitle"));
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentTicketsAndPassesConfirmLinkingBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingBaseFragment
    public void onResume() {
        super.onResume();
        EntitlementLinkingAccessibilityUtil.setTitleAndAnnounceScreen(getActivity(), getLinkResourceManager().getAssignmentText("navigationTitle") + TicketsAndPassesConstants.SINGLE_SPACE + getString(R.string.tickets_and_passes_screen_suffix));
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.entitlement = (LinkingEntitlement) arguments.getParcelable(KEY_ENTITLEMENT);
        }
        getBinding().ticketsAndPassesLinkingSaveButton.setOnClickListener(this.confirmAndSaveButtonListener);
        configureCardView();
        this.entitlementLinkingConfirmViewModel = (EntitlementLinkingConfirmViewModel) v1.d(this, getViewModelFactory()).a(EntitlementLinkingConfirmViewModel.class);
        observableLinkingLiveData();
        Map mapR = ((com.disney.wdpro.commons.f) this).analyticsHelper.r();
        Bundle arguments2 = getArguments();
        String str = (arguments2 == null || !arguments2.getBoolean("isFromScannerFlow")) ? "Manual" : "Scan";
        Intrinsics.checkNotNull(mapR);
        mapR.put("view.type", str);
        mapR.put("&&products", EntitlementLinkingAnalyticsUtils.getAnalyticsProductString(this.entitlement, getParkAppConfiguration()));
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d("tools/ticketsandpasses/link/confirmandreview", KEntitlementLinkingConfirmFragment.class.getSimpleName(), mapR);
        getBinding().ticketsAndPassesLinkingSaveButton.setText(getLinkResourceManager().getAssignmentText("confirmButton"));
    }
}

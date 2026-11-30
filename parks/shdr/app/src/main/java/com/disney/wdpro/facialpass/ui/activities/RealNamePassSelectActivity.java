package com.disney.wdpro.facialpass.ui.activities;

import android.accounts.AuthenticatorException;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.PassUtils;
import com.disney.wdpro.facialpass.di.FacialPassConfiguration;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.service.models.AnnualPass;
import com.disney.wdpro.facialpass.service.models.FacialConfigsData;
import com.disney.wdpro.facialpass.service.models.FacialConfigsResponse;
import com.disney.wdpro.facialpass.service.models.UserInfoData;
import com.disney.wdpro.facialpass.service.models.guava.GuavaHelper;
import com.disney.wdpro.facialpass.service.models.tms.AnnualPassInfo;
import com.disney.wdpro.facialpass.service.models.tms.AssignedGuest;
import com.disney.wdpro.facialpass.service.models.tms.PassInfoResponse;
import com.disney.wdpro.facialpass.ui.fragments.RealNamePassSelectFragment;
import com.disney.wdpro.facialpass.ui.views.OrderSummaryView;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.sorter.SimplifiedChineseSorter;
import com.disney.wdpro.support.widget.Loader;
import com.fort.andjni.JniLib0;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.Ordering;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class RealNamePassSelectActivity extends FacialPassConfirmPanelActivity implements RealNamePassSelectFragment.ContinueActionCallback {
    private String activateCode;
    private String cardFootBgUrl;
    private String cardHeadBgUrl;
    private String confirmationId;
    private String contentColor;
    private boolean enableOptIn;
    private FacialConfigsData facialConfigs;

    @Inject
    protected FacialPassConfiguration facialPassConfiguration;
    private FacialPassManager facialPassManager;

    @Inject
    protected HybridNavigationEntriesProvider hybridNavigationEntriesProvider;
    private Loader loader;
    private boolean onePassForRegistration;
    private OrderSummaryView orderSummaryView;
    private int originalOrderSize;
    private AnnualPassInfo.CameFromType passCameFromType;
    private List<AnnualPass> passList;
    private Map<String, String> productTypeIdAndOrderNameMap;
    private FacialPassConstants.RedeemTarget redeemTarget = FacialPassConstants.RedeemTarget.INIT;
    private List<AnnualPass> registrationPassList;
    private FacialPassConstants.ReturnAction returnAction;
    private UserInfoData userInfoData;
    private String visiualId;

    /* JADX INFO: renamed from: com.disney.wdpro.facialpass.ui.activities.RealNamePassSelectActivity$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facialpass$FacialPassConstants$ReturnAction;

        static {
            int[] iArr = new int[FacialPassConstants.ReturnAction.values().length];
            $SwitchMap$com$disney$wdpro$facialpass$FacialPassConstants$ReturnAction = iArr;
            try {
                iArr[FacialPassConstants.ReturnAction.BACK_TO_MY_PLAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facialpass$FacialPassConstants$ReturnAction[FacialPassConstants.ReturnAction.BACK_TO_MY_PLAN_DETAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facialpass$FacialPassConstants$ReturnAction[FacialPassConstants.ReturnAction.BACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static void backToMyPlanAndDetail(Activity activity, String str, FacialPassConstants.ReturnAction returnAction) {
        Intent intent = new Intent(activity, (Class<?>) RealNamePassSelectActivity.class);
        intent.putExtra(FacialPassConstants.EXTRA_TICKETS_AND_PASS, true);
        if (str != null) {
            intent.putExtra(FacialPassConstants.EXTRA_DEEPLINK_CONFIRMID, str);
        }
        intent.putExtra(FacialPassConstants.EXTRA_RETURN_ACTION, returnAction);
        activity.startActivity(intent);
        activity.setResult(-1, new Intent());
        activity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private AnnualPass convertToFacialPassInfo(AnnualPassInfo annualPassInfo) {
        String optionalString = getOptionalString(annualPassInfo.getGuestAgeGroup());
        AnnualPass annualPass = new AnnualPass(optionalString, annualPassInfo.getName(), annualPassInfo.isPassActive(), this.confirmationId, annualPassInfo.getVisualId());
        annualPass.setAgeGroupName(PassUtils.getSpecialAgeGroupName(optionalString, this, true));
        AnnualPassInfo.CameFromType cameFrom = annualPassInfo.getCameFrom();
        this.passCameFromType = cameFrom;
        if (isMatch(AnnualPassInfo.CameFromType.UPGRADE, cameFrom) && annualPassInfo.getOriginalVisualId() != null) {
            annualPass.setOriginalVisualId(getOptionalString(annualPassInfo.getOriginalVisualId()));
        }
        if (annualPassInfo.getAssignedGuest().isPresent()) {
            AssignedGuest assignedGuest = annualPassInfo.getAssignedGuest().get();
            annualPass.setUserName(getOptionalString(assignedGuest.getFirstName()) + " " + getOptionalString(assignedGuest.getLastName()));
        }
        annualPass.setProductName(annualPassInfo.getAlternativeProductTypeId().isPresent() ? annualPassInfo.getAlternativeProductTypeId().get() : annualPassInfo.getProductTypeId());
        annualPass.setValidDate(getFormattedDate(getOptionalString(annualPassInfo.getStartDateTime())) + " - " + getFormattedDate(getOptionalString(annualPassInfo.getEndDateTime())));
        annualPass.setChecked(true ^ annualPassInfo.isPassActive());
        Map<String, String> map = this.productTypeIdAndOrderNameMap;
        if (map != null && !map.isEmpty()) {
            String productId = getProductId(annualPassInfo);
            for (Map.Entry<String, String> entry : this.productTypeIdAndOrderNameMap.entrySet()) {
                if (entry.getKey().equals(productId)) {
                    annualPass.setPassName(entry.getValue());
                }
            }
            if (productId != null) {
                annualPass.setProductId(productId);
            }
            if (annualPassInfo.getSku() != null) {
                annualPass.setSku(annualPassInfo.getSku());
            }
        }
        annualPass.setStatus(getOptionalString(annualPassInfo.getStatus()));
        return annualPass;
    }

    private List<AnnualPass> convertToFacialPassList(List<AnnualPassInfo> list) {
        ArrayList arrayList = new ArrayList();
        for (AnnualPassInfo annualPassInfo : list) {
            if (this.visiualId.equalsIgnoreCase(annualPassInfo.getVisualId())) {
                arrayList.add(convertToFacialPassInfo(annualPassInfo));
                break;
            }
        }
        return arrayList;
    }

    public static Intent createIntent(Context context, String str, String str2, FacialConfigsData facialConfigsData, Map<String, String> map, FacialPassConstants.RedeemTarget redeemTarget, boolean z, String str3, String str4, String str5, String str6, UserInfoData userInfoData) {
        Preconditions.checkNotNull(str, "confirmationId cannot be null.");
        Preconditions.checkNotNull(str2, "visiualId cannot be null.");
        Preconditions.checkNotNull(facialConfigsData, "facialConfigs cannot be null.");
        Intent intent = new Intent(context, (Class<?>) RealNamePassSelectActivity.class);
        intent.putExtra(FacialPassConstants.EXTRA_CONFIRMATION_ID, str);
        intent.putExtra(FacialPassConstants.EXTRA_VISIUAL_ID, str2);
        intent.putExtra(FacialPassConstants.EXTRA_ACTIVATE_CODE, str5);
        intent.putExtra(FacialPassConstants.EXTRA_CONTENT_COLOR, str6);
        intent.putExtra(FacialPassConstants.EXTRA_FACIAL_CONFIGS, facialConfigsData);
        intent.putExtra(FacialPassConstants.EXTRA_PRODUCT_TYPE_AND_ORDER_NAME_MAP, (Serializable) map);
        intent.putExtra(FacialPassConstants.EXTRA_REDEEM_TARGET, redeemTarget);
        intent.putExtra(FacialPassConstants.EXTRA_ENABLE_OPTIN, z);
        intent.putExtra(FacialPassConstants.EXTRA_CARD_HEAD_BACKGROUND_URL, str3);
        intent.putExtra(FacialPassConstants.EXTRA_CARD_FOOT_BACKGROUND_URL, str4);
        intent.putExtra(FacialPassConstants.EXTRA_USER_INFO_TYPE, userInfoData);
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String getFormattedDate(String str) {
        Date date;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getString(R.string.valid_date_format));
        try {
            date = new SimpleDateFormat("yyyy-MM-dd").parse(str);
        } catch (ParseException e) {
            ExceptionHandler.normal(e).handleException();
            date = null;
        }
        return date != null ? simpleDateFormat.format(date) : "";
    }

    private List<AnnualPass> getInactivePasses(List<AnnualPass> list) {
        return FluentIterable.from(list).filter(GuavaHelper.predicateByInactive).toList();
    }

    private String getOptionalString(Optional<String> optional) {
        return optional.isPresent() ? optional.get() : "";
    }

    private String getProductId(AnnualPassInfo annualPassInfo) {
        return annualPassInfo.getAlternativeProductTypeId().isPresent() ? annualPassInfo.getAlternativeProductTypeId().get() : annualPassInfo.getProductTypeId();
    }

    private void goToPassSelectionOrRegistrationPage() {
        List<AnnualPass> list = this.passList;
        if (list == null || list.size() <= 0) {
            return;
        }
        List<AnnualPass> inactivePasses = getInactivePasses(this.passList);
        this.registrationPassList = inactivePasses;
        if (inactivePasses != null) {
            this.originalOrderSize = inactivePasses.size();
        }
        if (this.registrationPassList.size() == 1) {
            this.onePassForRegistration = true;
            goToRegistrationPage(this.facialConfigs, this.registrationPassList, this.redeemTarget);
        } else {
            this.loader.setVisibility(8);
            this.orderSummaryView.setVisibility(8);
            this.onePassForRegistration = false;
            this.navigator.to(RealNamePassSelectFragment.newInstance(this.visiualId, sortAnnualPassList(this.passList), this.registrationPassList.size() == 0)).noPush().navigate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void goToRegistrationPage(FacialConfigsData facialConfigsData, List<AnnualPass> list, FacialPassConstants.RedeemTarget redeemTarget) {
        Intent intentCreateIntent;
        this.loader.setVisibility(8);
        if (isMatch(AnnualPassInfo.CameFromType.DEFAULT, this.passCameFromType) || isMatch(AnnualPassInfo.CameFromType.UPGRADE, this.passCameFromType)) {
            intentCreateIntent = RealNamePassRegistrationActivity.createIntent(this, this.confirmationId, this.activateCode, list, facialConfigsData, RealNamePassRegistrationActivity.class, this.registrationPassList != null ? this.originalOrderSize : 0, redeemTarget, this.enableOptIn, this.cardHeadBgUrl, this.cardFootBgUrl, this.contentColor, this.userInfoData);
        } else {
            intentCreateIntent = null;
        }
        if (intentCreateIntent != null) {
            this.navigator.to(intentCreateIntent).singleTop().navigate();
            if (this.onePassForRegistration) {
                finish();
            }
        }
    }

    private boolean isMatch(AnnualPassInfo.CameFromType cameFromType, AnnualPassInfo.CameFromType cameFromType2) {
        return cameFromType == cameFromType2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showErrorBanner() {
        MulanBanner.from(getString(R.string.activation_error_message), FacialPassConstants.ERROR_FETCH_PASS, this).withMessageMultiLine().withTitle(getString(R.string.activation_error_title)).cancelable().setBannerType(MulanBanner.BannerType.ERROR).withConfirmContent(getString(R.string.retry)).addConfirmListener(new MulanBannerFragment.ConfirmListener() { // from class: com.disney.wdpro.facialpass.ui.activities.RealNamePassSelectActivity$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ConfirmListener
            public final void onConfirm() {
                RealNamePassSelectActivity realNamePassSelectActivity = this.f$0;
                realNamePassSelectActivity.facialPassManager.fetchPassInfo(realNamePassSelectActivity.confirmationId);
            }
        }).show();
    }

    private List<AnnualPass> sortAnnualPassList(List<AnnualPass> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(FluentIterable.from(list).filter(GuavaHelper.predicateByInactive).toList());
        ArrayList arrayList3 = new ArrayList(FluentIterable.from(list).filter(GuavaHelper.predicateByActive).toList());
        Ordering.natural();
        Collections.sort(arrayList2, Ordering.from((Ordering) GuavaHelper.orderingByIndex).compound(GuavaHelper.orderingByVisualId));
        arrayList.addAll(arrayList2);
        arrayList.addAll(SimplifiedChineseSorter.sortByFieldName(arrayList3, "userName", true));
        return arrayList;
    }

    @Override // com.disney.wdpro.facialpass.ui.fragments.RealNamePassSelectFragment.ContinueActionCallback
    public void continueButtonClick(List<AnnualPass> list) {
        this.registrationPassList = list;
        this.loader.setVisibility(0);
        goToRegistrationPage(this.facialConfigs, this.registrationPassList, this.redeemTarget);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    protected void initViews() {
        LinearLayout linearLayout = (LinearLayout) getLayoutInflater().inflate(R.layout.real_name_pass_select_activity, (ViewGroup) null);
        OrderSummaryView orderSummaryView = (OrderSummaryView) linearLayout.findViewById(R.id.order_summary_view);
        this.orderSummaryView = orderSummaryView;
        orderSummaryView.setConfirmationId(this.visiualId);
        this.orderSummaryView.setPassInfoVisibility(false);
        Loader loader = (Loader) linearLayout.findViewById(R.id.pass_select_loader);
        this.loader = loader;
        loader.setVisibility(0);
        addViewToContainer(linearLayout);
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        JniLib0.cV(RealNamePassSelectActivity.class, this, bundle, 19);
    }

    @Subscribe
    public void onFetchPassInfo(FacialPassManager.PassDatesEvent passDatesEvent) {
        PassInfoResponse payload;
        if (passDatesEvent == null) {
            this.loader.setVisibility(8);
            showErrorBanner();
            return;
        }
        if (passDatesEvent.getThrowable() != null && (passDatesEvent.getThrowable().getCause() instanceof AuthenticatorException)) {
            this.navigator.navigateTo((NavigationEntry) this.hybridNavigationEntriesProvider.getHybridLoginNavigationEntry(null));
            return;
        }
        if (!passDatesEvent.isSuccess() || (payload = passDatesEvent.getPayload()) == null || payload.getTickets() == null) {
            return;
        }
        List<AnnualPassInfo> tickets = payload.getTickets();
        if (tickets.size() > 0) {
            this.passList = convertToFacialPassList(tickets);
            goToPassSelectionOrRegistrationPage();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMyPlanAndDetailIntent() {
        if (getIntent().getBooleanExtra(FacialPassConstants.EXTRA_TICKETS_AND_PASS, false)) {
            int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$facialpass$FacialPassConstants$ReturnAction[this.returnAction.ordinal()];
            if (i == 1) {
                this.navigator.navigateTo((NavigationEntry) this.facialPassConfiguration.getMyPlanListEntry());
            } else if (i == 2) {
                String stringExtra = getIntent().getStringExtra(FacialPassConstants.EXTRA_DEEPLINK_CONFIRMID);
                if (stringExtra != null) {
                    this.navigator.navigateTo((NavigationEntry) this.facialPassConfiguration.getMyPlanDetailEntry(stringExtra));
                }
            } else if (i == 3) {
                AnnualPassActivationCodeVerifyActivity.INSTANCE.setNeedFinish(true);
            }
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        onMyPlanAndDetailIntent();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onRemoteConfigsEventEvent(FacialPassManager.FacialConfigsEvent facialConfigsEvent) {
        FacialConfigsResponse payload = facialConfigsEvent.getPayload();
        if (payload != null && payload.isSuccess()) {
            goToRegistrationPage(payload.getData(), this.registrationPassList, this.redeemTarget);
        } else {
            this.loader.setVisibility(8);
            MulanBanner.from(getString(R.string.banner_service_error_right_now), FacialPassConstants.ERROR_FETCH_CONFIG, this).withMessageMultiLine().cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        FacialPassManager facialPassManager = this.facialPassManager;
        if (facialPassManager == null || this.passList != null) {
            return;
        }
        facialPassManager.fetchPassInfo(this.confirmationId);
    }
}

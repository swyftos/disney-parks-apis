package com.disney.wdpro.facialpass.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.Utils.RealNameFacialAnalyticsUtils;
import com.disney.wdpro.facialpass.service.models.AnnualPass;
import com.disney.wdpro.facialpass.service.models.FacialConfigsData;
import com.disney.wdpro.facialpass.service.models.UserInfoData;
import com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment;
import com.disney.wdpro.support.R;
import com.fort.andjni.JniLib0;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class RealNamePassRegistrationActivity extends FacialPassConfirmPanelActivity {
    protected String activateCode;
    protected List<AnnualPass> annualPassList;
    protected String cardFootBgUrl;
    protected String cardHeadBgUrl;
    protected String confirmationId;
    protected String contentColor;
    protected boolean enableOptIn;
    protected FacialConfigsData facialConfigs;
    private int originalOrderSize;
    protected FacialPassConstants.RedeemTarget redeemTarget = FacialPassConstants.RedeemTarget.INIT;
    protected RealNamePassRegistrationFragment registrationFragment;
    protected UserInfoData userInfoData;

    public static Intent createIntent(Context context, String str, String str2, List<AnnualPass> list, FacialConfigsData facialConfigsData, Class<?> cls, int i, FacialPassConstants.RedeemTarget redeemTarget, boolean z, String str3, String str4, String str5, UserInfoData userInfoData) {
        Preconditions.checkNotNull(str, "confirmationId cannot be null.");
        Preconditions.checkArgument(!list.isEmpty(), "passes cannot be empty.");
        Preconditions.checkNotNull(facialConfigsData, "remoteConfigs cannot be null.");
        Preconditions.checkNotNull(cls, "cls cannot be null.");
        Intent intent = new Intent(context, cls);
        intent.putExtras(getBundelWithExtras(str, str2, list, facialConfigsData, i, redeemTarget, z, str3, str4, str5, userInfoData));
        return intent;
    }

    public static Bundle getBundelWithExtras(String str, String str2, List<AnnualPass> list, FacialConfigsData facialConfigsData, int i, FacialPassConstants.RedeemTarget redeemTarget, boolean z, String str3, String str4, String str5, UserInfoData userInfoData) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(FacialPassConstants.EXTRA_PASS_LIST, arrayList);
        bundle.putString(FacialPassConstants.EXTRA_CONFIRMATION_ID, str);
        bundle.putString(FacialPassConstants.EXTRA_ACTIVATE_CODE, str2);
        bundle.putParcelable(FacialPassConstants.EXTRA_FACIAL_CONFIGS, facialConfigsData);
        bundle.putInt(FacialPassConstants.EXTRA_ORIGINAL_ORDER_SIZE, i);
        bundle.putSerializable(FacialPassConstants.EXTRA_REDEEM_TARGET, redeemTarget);
        bundle.putBoolean(FacialPassConstants.EXTRA_ENABLE_OPTIN, z);
        bundle.putString(FacialPassConstants.EXTRA_CARD_HEAD_BACKGROUND_URL, str3);
        bundle.putString(FacialPassConstants.EXTRA_CARD_FOOT_BACKGROUND_URL, str4);
        bundle.putString(FacialPassConstants.EXTRA_CONTENT_COLOR, str5);
        bundle.putSerializable(FacialPassConstants.EXTRA_USER_INFO_TYPE, userInfoData);
        return bundle;
    }

    protected void navigateToRegistrationFragment() {
        RealNamePassRegistrationFragment realNamePassRegistrationFragmentNewInstance = RealNamePassRegistrationFragment.newInstance(this.confirmationId, this.activateCode, this.annualPassList, this.facialConfigs, this.originalOrderSize, this.redeemTarget, this.enableOptIn, this.cardHeadBgUrl, this.cardFootBgUrl, this.contentColor, this.userInfoData);
        this.registrationFragment = realNamePassRegistrationFragmentNewInstance;
        this.navigator.to(realNamePassRegistrationFragmentNewInstance).noPush().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    public void onBackPressed() {
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        realNameFacialAnalyticsUtils.trackWithCTAClick(this.analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createVerifyIdMap(), FacialPassConstants.ANALYTICS_VALUE_PREVIOUS_STEP));
        finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.slide_out_to_right);
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        JniLib0.cV(RealNamePassRegistrationActivity.class, this, bundle, 18);
    }

    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.registrationFragment.saveInstanceState(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public void setContentView(int i) {
        super.setContentView(com.disney.wdpro.facialpass.R.layout.pass_base_activity);
    }
}

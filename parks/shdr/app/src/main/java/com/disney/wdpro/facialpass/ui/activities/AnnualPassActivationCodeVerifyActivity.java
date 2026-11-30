package com.disney.wdpro.facialpass.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.Utils.RealNameFacialAnalyticsUtils;
import com.disney.wdpro.facialpass.databinding.PassVerifyActivityBinding;
import com.disney.wdpro.facialpass.di.FacialPassComponentProvider;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.service.models.AnnualPassBGBottom;
import com.disney.wdpro.facialpass.service.models.AnnualPassBackGroundData;
import com.disney.wdpro.facialpass.service.models.AnnualPassBackGroundMedia;
import com.disney.wdpro.facialpass.service.models.AnnualPassMickeyAndBGImage;
import com.disney.wdpro.facialpass.service.models.ContentColorData;
import com.disney.wdpro.facialpass.service.models.DescriptionsData;
import com.disney.wdpro.facialpass.service.models.FacialConfigsData;
import com.disney.wdpro.facialpass.service.models.UserInfoData;
import com.disney.wdpro.facialpass.ui.fragments.AnnualPassActivationCodeResendFragment;
import com.disney.wdpro.facialpass.ui.fragments.AnnualPassActivationCodeVerifyFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FacialPassSetting;
import com.disney.wdpro.support.acp.model.FacialVerifyPageContent;
import com.disney.wdpro.support.acp.model.FacialVerifyStatusData;
import com.disney.wdpro.support.adapter.MyFragmentAdapter;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.support.views.NoScrollViewPager;
import com.google.common.base.Preconditions;
import com.mobile.auth.gatewayauth.Constant;
import com.sensorsdata.sf.ui.view.UIProperty;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 R2\u00020\u0001:\u0001RB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0014J\b\u0010)\u001a\u00020&H\u0002J\b\u0010*\u001a\u00020&H\u0002J\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-H\u0016J\u0010\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u000200H\u0007J\u0010\u00101\u001a\u00020&2\u0006\u0010/\u001a\u000202H\u0007J\u0006\u00103\u001a\u00020&J\u0006\u00104\u001a\u00020&J\b\u00105\u001a\u00020&H\u0016J\b\u00106\u001a\u0004\u0018\u00010\nJ\u0010\u00107\u001a\u00020&2\u0006\u0010/\u001a\u000202H\u0002J\u0012\u00108\u001a\u00020&2\b\u00109\u001a\u0004\u0018\u00010:H\u0002J\"\u0010;\u001a\u00020&2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020=2\b\u0010?\u001a\u0004\u0018\u00010@H\u0014J\u0016\u0010A\u001a\u00020&2\u0006\u0010B\u001a\u00020\n2\u0006\u0010C\u001a\u00020\nJ\u0006\u0010D\u001a\u00020&J\u0006\u0010E\u001a\u00020&J\u0010\u0010F\u001a\u00020&2\b\u0010G\u001a\u0004\u0018\u00010\nJ\"\u0010H\u001a\u0004\u0018\u00010\n2\u0006\u0010I\u001a\u00020=2\u0006\u0010J\u001a\u00020\u000f2\b\u0010K\u001a\u0004\u0018\u00010\nJ\b\u0010L\u001a\u0004\u0018\u00010MJ\u000e\u0010N\u001a\u00020&2\u0006\u0010B\u001a\u00020\nJ\u0018\u0010O\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020Q2\u0006\u0010/\u001a\u00020-H\u0002J\u0012\u0010D\u001a\u00020&2\b\u0010G\u001a\u0004\u0018\u00010\nH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006S"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/activities/AnnualPassActivationCodeVerifyActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "fragments", "", "Landroidx/fragment/app/Fragment;", "viewPagerAdapter", "Lcom/disney/wdpro/support/adapter/MyFragmentAdapter;", "confirmationId", "", "visiualId", "productTypeIdAndOrderNameMap", "", "enableOptIn", "", "facialConfigs", "Lcom/disney/wdpro/facialpass/service/models/FacialConfigsData;", "redeemTarget", "Lcom/disney/wdpro/facialpass/FacialPassConstants$RedeemTarget;", "annualPassActivationCodeVerifyFragment", "Lcom/disney/wdpro/facialpass/ui/fragments/AnnualPassActivationCodeVerifyFragment;", "dialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "facialPassManager", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager;", "cardHeadBgUrl", "cardFootBgUrl", "contentColor", "viewBinding", "Lcom/disney/wdpro/facialpass/databinding/PassVerifyActivityBinding;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initIntent", "initDialog", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "onAnnualPassBackGroundResponseEvent", "event", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager$AnnualPassBackGroundResponseEvent;", "onUserInfoResponseEvent", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager$UserInfoResponseEvent;", "goToResendPage", "onBackViewClick", "onBackPressed", "getVisiualId", "navigateToPassSelectActivity", "startActivityWithRealName", "userInfoData", "Lcom/disney/wdpro/facialpass/service/models/UserInfoData;", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, "", com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "fillOrderNumberMap", "productTypeId", UIProperty.action_value, "showDialog", "dismissDialog", "showToast", "message", "getErrorMsgFromAcp", "errorCode", "resendSuccess", "phoneNumber", "getVerifyPageContent", "Lcom/disney/wdpro/support/acp/model/FacialVerifyPageContent;", "fetchAnnualPassCardBgUrlFromRemote", "isClickSpaceWithoutEditText", "view", "Landroid/view/View;", "Companion", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnnualPassActivationCodeVerifyActivity extends BaseActivity {
    private static final int AUTO_CANCEL_TIME = 3000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int REQUEST_CODE_FINISH = 1001;
    private static final int RESEND_PAGE_INDEX = 1;
    private static final int VERIFY_PAGE_INDEX = 0;
    private static boolean needFinish;

    @Inject
    public ACPUtils acpUtils;
    private AnnualPassActivationCodeVerifyFragment annualPassActivationCodeVerifyFragment;
    private String cardFootBgUrl;
    private String cardHeadBgUrl;
    private String confirmationId;
    private String contentColor;
    private MulanLoadingDialog dialog;
    private boolean enableOptIn;
    private FacialConfigsData facialConfigs;
    private FacialPassManager facialPassManager;
    private List<Fragment> fragments = new ArrayList();
    private Map<String, String> productTypeIdAndOrderNameMap = new LinkedHashMap();
    private FacialPassConstants.RedeemTarget redeemTarget;
    private PassVerifyActivityBinding viewBinding;
    private MyFragmentAdapter viewPagerAdapter;
    private String visiualId;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/activities/AnnualPassActivationCodeVerifyActivity$Companion;", "", "<init>", "()V", "VERIFY_PAGE_INDEX", "", "RESEND_PAGE_INDEX", "REQUEST_CODE_FINISH", "AUTO_CANCEL_TIME", "needFinish", "", "getNeedFinish", "()Z", "setNeedFinish", "(Z)V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "confirmationId", "", "visiualId", "facialConfigs", "Lcom/disney/wdpro/facialpass/service/models/FacialConfigsData;", "redeemTarget", "Lcom/disney/wdpro/facialpass/FacialPassConstants$RedeemTarget;", "enableOptIn", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, String confirmationId, String visiualId, FacialConfigsData facialConfigs, FacialPassConstants.RedeemTarget redeemTarget, boolean enableOptIn) {
            Intrinsics.checkNotNullParameter(confirmationId, "confirmationId");
            Intrinsics.checkNotNullParameter(visiualId, "visiualId");
            Intrinsics.checkNotNullParameter(facialConfigs, "facialConfigs");
            Preconditions.checkNotNull(confirmationId, "confirmationId cannot be null.", new Object[0]);
            Preconditions.checkNotNull(visiualId, "visiualId cannot be null.", new Object[0]);
            Preconditions.checkNotNull(facialConfigs, "facialConfigs cannot be null.", new Object[0]);
            Intent intent = new Intent(context, (Class<?>) AnnualPassActivationCodeVerifyActivity.class);
            intent.putExtra(FacialPassConstants.EXTRA_CONFIRMATION_ID, confirmationId);
            intent.putExtra(FacialPassConstants.EXTRA_VISIUAL_ID, visiualId);
            intent.putExtra(FacialPassConstants.EXTRA_FACIAL_CONFIGS, facialConfigs);
            intent.putExtra(FacialPassConstants.EXTRA_REDEEM_TARGET, redeemTarget);
            intent.putExtra(FacialPassConstants.EXTRA_ENABLE_OPTIN, enableOptIn);
            return intent;
        }

        public final boolean getNeedFinish() {
            return AnnualPassActivationCodeVerifyActivity.needFinish;
        }

        public final void setNeedFinish(boolean z) {
            AnnualPassActivationCodeVerifyActivity.needFinish = z;
        }
    }

    public AnnualPassActivationCodeVerifyActivity() {
        AnnualPassActivationCodeVerifyFragment annualPassActivationCodeVerifyFragment = new AnnualPassActivationCodeVerifyFragment();
        this.annualPassActivationCodeVerifyFragment = annualPassActivationCodeVerifyFragment;
        this.fragments.add(annualPassActivationCodeVerifyFragment);
        this.fragments.add(new AnnualPassActivationCodeResendFragment());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initDialog() {
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(this, R.style.MulanLoadingDialog);
        this.dialog = mulanLoadingDialog;
        mulanLoadingDialog.setCancelable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initIntent() {
        this.confirmationId = getIntent().getStringExtra(FacialPassConstants.EXTRA_CONFIRMATION_ID);
        this.visiualId = getIntent().getStringExtra(FacialPassConstants.EXTRA_VISIUAL_ID);
        this.facialConfigs = (FacialConfigsData) getIntent().getParcelableExtra(FacialPassConstants.EXTRA_FACIAL_CONFIGS);
        this.redeemTarget = (FacialPassConstants.RedeemTarget) getIntent().getSerializableExtra(FacialPassConstants.EXTRA_REDEEM_TARGET);
        this.enableOptIn = getIntent().getBooleanExtra(FacialPassConstants.EXTRA_ENABLE_OPTIN, false);
    }

    private final boolean isClickSpaceWithoutEditText(View view, MotionEvent event) {
        if (!(view instanceof EditText)) {
            return false;
        }
        int[] iArr = {0, 0};
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        EditText editText = (EditText) view;
        return event.getX() <= ((float) i) || event.getX() >= ((float) (editText.getWidth() + i)) || event.getY() <= ((float) i2) || event.getY() >= ((float) (editText.getHeight() + i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToPassSelectActivity(FacialPassManager.UserInfoResponseEvent event) {
        dismissDialog();
        if (event.isSuccess() && event.getPayload().isSuccess()) {
            UserInfoData data = event.getPayload().getData();
            this.confirmationId = this.annualPassActivationCodeVerifyFragment.getConfirmationId();
            if ((data != null ? data.getProfile() : null) == null || TextUtils.isEmpty(data.getProfile().getGuestNumber()) || TextUtils.isEmpty(data.getProfile().getName())) {
                return;
            }
            startActivityWithRealName(data);
            return;
        }
        if (1008 == event.getPayload().getErrorCode()) {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
            AnalyticsHelper analyticsHelper = this.analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
            realNameFacialAnalyticsUtils.trackWithPopView(analyticsHelper, realNameFacialAnalyticsUtils.withPopUpName(realNameFacialAnalyticsUtils.createInputCodeMap(), FacialPassConstants.ANALYTICS_VALUE_CAN_NOT_REDEEM_ONLINE));
            showDialog(getString(com.disney.wdpro.facialpass.R.string.real_name_verrify_id_card_type_incorrect));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showDialog(String message) {
        new MulanStyleDialog.Builder(this).setMulanTitle(getString(com.disney.wdpro.facialpass.R.string.toast_title_reminder)).setMulanMessage(message).setPositiveButton(getString(com.disney.wdpro.facialpass.R.string.facial_low_quality_dialog_button_text)).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity.showDialog.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
            }
        }).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startActivityWithRealName(UserInfoData userInfoData) {
        String str = this.confirmationId;
        Intrinsics.checkNotNull(str);
        String annualPassCode = this.annualPassActivationCodeVerifyFragment.getAnnualPassCode();
        FacialConfigsData facialConfigsData = this.facialConfigs;
        Intrinsics.checkNotNull(facialConfigsData);
        startActivityForResult(RealNamePassSelectActivity.createIntent(this, str, annualPassCode, facialConfigsData, this.productTypeIdAndOrderNameMap, this.redeemTarget, this.enableOptIn, this.cardHeadBgUrl, this.cardFootBgUrl, this.annualPassActivationCodeVerifyFragment.getActivateCode(), this.contentColor, userInfoData), 1001);
    }

    public final void dismissDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.dialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            MulanLoadingDialog mulanLoadingDialog3 = this.dialog;
            if (mulanLoadingDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
            } else {
                mulanLoadingDialog2 = mulanLoadingDialog3;
            }
            mulanLoadingDialog2.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent ev) {
        View currentFocus;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0 && (currentFocus = getCurrentFocus()) != null && isClickSpaceWithoutEditText(currentFocus, ev)) {
            this.annualPassActivationCodeVerifyFragment.clearFocus();
            KeyboardUtil.hideKeyboard(currentFocus);
        }
        return super/*android.app.Activity*/.dispatchTouchEvent(ev);
    }

    public final void fetchAnnualPassCardBgUrlFromRemote(String productTypeId) {
        Intrinsics.checkNotNullParameter(productTypeId, "productTypeId");
        FacialPassManager facialPassManager = this.facialPassManager;
        if (facialPassManager != null) {
            facialPassManager.getAnnualPassBackGroundInfo(productTypeId);
        }
    }

    public final void fillOrderNumberMap(String productTypeId, String value) {
        Intrinsics.checkNotNullParameter(productTypeId, "productTypeId");
        Intrinsics.checkNotNullParameter(value, "value");
        this.productTypeIdAndOrderNameMap.clear();
        this.productTypeIdAndOrderNameMap.put(productTypeId, value);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final String getErrorMsgFromAcp(int errorCode, boolean resendSuccess, String phoneNumber) {
        String passNotExist;
        String resendSuccessContent;
        FacialPassSetting facialPassSetting = getAcpUtils().getFacialPassSetting();
        FacialVerifyStatusData verifyStatusContent = facialPassSetting != null ? facialPassSetting.getVerifyStatusContent() : null;
        if (resendSuccess) {
            if (phoneNumber == null || phoneNumber.length() == 0) {
                if (verifyStatusContent != null) {
                    return verifyStatusContent.getResendSuccessContentForGeneral();
                }
                return null;
            }
            if (verifyStatusContent == null || (resendSuccessContent = verifyStatusContent.getResendSuccessContent()) == null) {
                return null;
            }
            return StringsKt.replace$default(resendSuccessContent, "%@", phoneNumber, false, 4, (Object) null);
        }
        switch (errorCode) {
            case FacialPassConstants.ERROR_CODE_VERIFY_UNABLE_FIND_PASS /* 50011 */:
                passNotExist = verifyStatusContent != null ? verifyStatusContent.getPassNotExist() : null;
                Intrinsics.checkNotNull(passNotExist);
                return passNotExist;
            case FacialPassConstants.ERROR_CODE_VERIFY_ACTIVATION_CODE_INVALID /* 50012 */:
                passNotExist = verifyStatusContent != null ? verifyStatusContent.getActivationCodeInvalid() : null;
                Intrinsics.checkNotNull(passNotExist);
                return passNotExist;
            case FacialPassConstants.ERROR_CODE_VERIFY_PASS_ACTIVATED /* 50013 */:
                passNotExist = verifyStatusContent != null ? verifyStatusContent.getPassActivated() : null;
                Intrinsics.checkNotNull(passNotExist);
                return passNotExist;
            case FacialPassConstants.ERROR_CODE_VERIFY_PASS_STATUS_INVALID /* 50014 */:
                passNotExist = verifyStatusContent != null ? verifyStatusContent.getPassStatusInvalid() : null;
                Intrinsics.checkNotNull(passNotExist);
                return passNotExist;
            case FacialPassConstants.ERROR_CODE_VERIFY_TICKET_ID_NOT_PASS /* 50015 */:
                passNotExist = verifyStatusContent != null ? verifyStatusContent.getPassNotExist() : null;
                Intrinsics.checkNotNull(passNotExist);
                return passNotExist;
            case 50016:
            case FacialPassConstants.ERROR_CODE_ONE_ANNUAL_PASS_ONE_GID_RULE /* 50017 */:
            case 50018:
            case 50019:
            default:
                passNotExist = verifyStatusContent != null ? verifyStatusContent.getOtherErrorMsg() : null;
                Intrinsics.checkNotNull(passNotExist);
                return passNotExist;
            case FacialPassConstants.ERROR_CODE_RESEND_ORDER_UNABLE_FIND /* 50020 */:
                passNotExist = verifyStatusContent != null ? verifyStatusContent.getResendFailedOrderNotExist() : null;
                Intrinsics.checkNotNull(passNotExist);
                return passNotExist;
            case FacialPassConstants.ERROR_CODE_RESEND_INVALID_CONFIRMATION_ID /* 50021 */:
                passNotExist = verifyStatusContent != null ? verifyStatusContent.getResendFailedOrderIncorrect() : null;
                Intrinsics.checkNotNull(passNotExist);
                return passNotExist;
            case FacialPassConstants.ERROR_CODE_RESEND_PASS_ACTIVATED /* 50022 */:
                passNotExist = verifyStatusContent != null ? verifyStatusContent.getResendFailedOrderActivated() : null;
                Intrinsics.checkNotNull(passNotExist);
                return passNotExist;
            case FacialPassConstants.ERROR_CODE_RESEND_PASS_FREQUENTLY /* 50023 */:
                passNotExist = verifyStatusContent != null ? verifyStatusContent.getResendFailedFrequently() : null;
                Intrinsics.checkNotNull(passNotExist);
                return passNotExist;
        }
    }

    public final FacialVerifyPageContent getVerifyPageContent() {
        FacialPassSetting facialPassSetting = getAcpUtils().getFacialPassSetting();
        if (facialPassSetting != null) {
            return facialPassSetting.getVerifyPageContent();
        }
        return null;
    }

    public final String getVisiualId() {
        return this.visiualId;
    }

    public final void goToResendPage() {
        NoScrollViewPager noScrollViewPager;
        PassVerifyActivityBinding passVerifyActivityBinding = this.viewBinding;
        if (passVerifyActivityBinding != null && (noScrollViewPager = passVerifyActivityBinding.facialVerifyViewPager) != null) {
            noScrollViewPager.setCurrentItem(1, false);
        }
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        realNameFacialAnalyticsUtils.trackWithPageView(analyticsHelper, realNameFacialAnalyticsUtils.createResendCodeMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && needFinish) {
            needFinish = false;
            finish();
        }
    }

    @Subscribe
    public final void onAnnualPassBackGroundResponseEvent(FacialPassManager.AnnualPassBackGroundResponseEvent event) {
        DescriptionsData descriptions;
        ContentColorData contentColor;
        AnnualPassBackGroundMedia media;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess() && event.getPayload().isSuccess()) {
            AnnualPassBackGroundData data = event.getPayload().getData();
            String text = null;
            if (data != null && (media = data.getMedia()) != null) {
                AnnualPassMickeyAndBGImage annualPassMickeyAndBGImage = media.getAnnualPassMickeyAndBGImage();
                this.cardHeadBgUrl = annualPassMickeyAndBGImage != null ? annualPassMickeyAndBGImage.getUrl() : null;
                AnnualPassBGBottom annualPassBGBottom = media.getAnnualPassBGBottom();
                this.cardFootBgUrl = annualPassBGBottom != null ? annualPassBGBottom.getUrl() : null;
            }
            AnnualPassBackGroundData data2 = event.getPayload().getData();
            if (data2 != null && (descriptions = data2.getDescriptions()) != null && (contentColor = descriptions.getContentColor()) != null) {
                text = contentColor.getText();
            }
            this.contentColor = text;
        }
        this.confirmationId = this.annualPassActivationCodeVerifyFragment.getConfirmationId();
        String annualPassCode = this.annualPassActivationCodeVerifyFragment.getAnnualPassCode();
        this.visiualId = annualPassCode;
        FacialPassManager facialPassManager = this.facialPassManager;
        if (facialPassManager != null) {
            facialPassManager.getUserInfoByVisualId(annualPassCode, this.confirmationId);
        }
    }

    public void onBackPressed() {
        NoScrollViewPager noScrollViewPager;
        PassVerifyActivityBinding passVerifyActivityBinding = this.viewBinding;
        if (passVerifyActivityBinding != null && (noScrollViewPager = passVerifyActivityBinding.facialVerifyViewPager) != null && noScrollViewPager.getCurrentItem() == 0) {
            this.annualPassActivationCodeVerifyFragment.cancelCountDown();
        }
        onBackViewClick();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBackViewClick() {
        NoScrollViewPager noScrollViewPager;
        NoScrollViewPager noScrollViewPager2;
        PassVerifyActivityBinding passVerifyActivityBinding = this.viewBinding;
        if (passVerifyActivityBinding != null && (noScrollViewPager2 = passVerifyActivityBinding.facialVerifyViewPager) != null && noScrollViewPager2.getCurrentItem() == 0) {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
            AnalyticsHelper analyticsHelper = this.analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
            realNameFacialAnalyticsUtils.trackWithCTAClick(analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createInputCodeMap(), FacialPassConstants.ANALYTICS_VALUE_PREVIOUS_STEP));
            finish();
            overridePendingTransition(R.anim.do_nothing, R.anim.slide_out_to_right);
            return;
        }
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils2 = RealNameFacialAnalyticsUtils.INSTANCE;
        AnalyticsHelper analyticsHelper2 = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper2, "analyticsHelper");
        realNameFacialAnalyticsUtils2.trackWithCTAClick(analyticsHelper2, realNameFacialAnalyticsUtils2.withCTAName(realNameFacialAnalyticsUtils2.createResendCodeMap(), FacialPassConstants.ANALYTICS_VALUE_PREVIOUS_STEP));
        PassVerifyActivityBinding passVerifyActivityBinding2 = this.viewBinding;
        if (passVerifyActivityBinding2 == null || (noScrollViewPager = passVerifyActivityBinding2.facialVerifyViewPager) == null) {
            return;
        }
        noScrollViewPager.setCurrentItem(0, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        NoScrollViewPager noScrollViewPager;
        super.onCreate(savedInstanceState);
        overridePendingTransition(R.anim.slide_in_from_right, R.anim.do_nothing);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facialpass.di.FacialPassComponentProvider");
        ((FacialPassComponentProvider) application).getFacialPassComponent().inject(this);
        ComponentCallbacks2 application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.disney.wdpro.facialpass.di.FacialPassComponentProvider");
        this.facialPassManager = ((FacialPassComponentProvider) application2).getFacialPassComponent().getFacialPassManager();
        PassVerifyActivityBinding passVerifyActivityBindingInflate = PassVerifyActivityBinding.inflate(LayoutInflater.from(this));
        this.viewBinding = passVerifyActivityBindingInflate;
        setContentView(passVerifyActivityBindingInflate != null ? passVerifyActivityBindingInflate.getRoot() : null);
        initDialog();
        initIntent();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        MyFragmentAdapter myFragmentAdapter = new MyFragmentAdapter(supportFragmentManager, this.fragments);
        this.viewPagerAdapter = myFragmentAdapter;
        PassVerifyActivityBinding passVerifyActivityBinding = this.viewBinding;
        if (passVerifyActivityBinding == null || (noScrollViewPager = passVerifyActivityBinding.facialVerifyViewPager) == null) {
            return;
        }
        noScrollViewPager.setAdapter(myFragmentAdapter);
    }

    @Subscribe
    public final void onUserInfoResponseEvent(FacialPassManager.UserInfoResponseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        navigateToPassSelectActivity(event);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void showDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.dialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            return;
        }
        MulanLoadingDialog mulanLoadingDialog3 = this.dialog;
        if (mulanLoadingDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            mulanLoadingDialog2 = mulanLoadingDialog3;
        }
        mulanLoadingDialog2.show();
    }

    public final void showToast(String message) {
        if (message != null) {
            MulanBanner.from(message, this).withMessageMultiLine().withBannerPositionY(getResources().getDimensionPixelSize(R.dimen.margin_60)).withBannerAnimation(R.style.banner_animation_fade).setAutoCancelTimeWithCloseButton(3000).cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
        }
    }
}

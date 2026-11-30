package com.disney.wdpro.facialpass.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.Utils.ViewUtils;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.ui.views.FacialWebView;
import com.disney.wdpro.support.acp.model.FacialActivateInfo;
import com.disney.wdpro.support.acp.model.FacialPassSetting;
import com.google.common.base.Preconditions;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.Subscribe;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0017J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/activities/AnnualPassPrivacyPolicyActivity;", "Lcom/disney/wdpro/facialpass/ui/activities/PrivacyPolicyActivity;", "<init>", "()V", "privacyBackGroundImage", "Landroid/widget/ImageView;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initViews", "onFacialConfigsEventEvent", "event", "Lcom/disney/wdpro/facialpass/service/manager/FacialPassManager$FacialConfigsEvent;", "onBackPressed", "setTitleBarInfo", "title", "", "Companion", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnnualPassPrivacyPolicyActivity extends PrivacyPolicyActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ImageView privacyBackGroundImage;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/activities/AnnualPassPrivacyPolicyActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "confirmationId", "", "visiualId", "enableOptIn", "", "idEmptyPermitted", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, String confirmationId, String visiualId, boolean enableOptIn, boolean idEmptyPermitted) {
            Intrinsics.checkNotNullParameter(visiualId, "visiualId");
            Preconditions.checkArgument(confirmationId != null, "confirmationId cannot be empty.", new Object[0]);
            Preconditions.checkNotNull(visiualId, "visiualId cannot be null.", new Object[0]);
            Intent intent = new Intent(context, (Class<?>) AnnualPassPrivacyPolicyActivity.class);
            intent.putExtra(FacialPassConstants.EXTRA_CONFIRMATION_ID, confirmationId);
            intent.putExtra(FacialPassConstants.EXTRA_VISIUAL_ID, visiualId);
            intent.putExtra(FacialPassConstants.EXTRA_ENABLE_OPTIN, enableOptIn);
            intent.putExtra(FacialPassConstants.EXTRA_ID_IS_EMPTY, idEmptyPermitted);
            return intent;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setTitleBarInfo$lambda$1(AnnualPassPrivacyPolicyActivity annualPassPrivacyPolicyActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        annualPassPrivacyPolicyActivity.onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity, com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    public void initViews() {
        ImageView imageView = null;
        RelativeLayout relativeLayout = (RelativeLayout) getLayoutInflater().inflate(R.layout.facial_ap_redeem_webview_activity, (ViewGroup) null);
        this.layout = relativeLayout;
        View viewFindViewById = relativeLayout.findViewById(R.id.bg_privacy_imageview);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView2 = (ImageView) viewFindViewById;
        this.privacyBackGroundImage = imageView2;
        FacialWebView.BOTTOM_DEVIATION = 7;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("privacyBackGroundImage");
        } else {
            imageView = imageView2;
        }
        imageView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.facialpass.ui.activities.AnnualPassPrivacyPolicyActivity.initViews.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                ImageView imageView3 = AnnualPassPrivacyPolicyActivity.this.privacyBackGroundImage;
                ImageView imageView4 = null;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("privacyBackGroundImage");
                    imageView3 = null;
                }
                layoutParams.topMargin = -ViewUtils.getStatusBarHeight(imageView3.getContext());
                ImageView imageView5 = AnnualPassPrivacyPolicyActivity.this.privacyBackGroundImage;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("privacyBackGroundImage");
                    imageView5 = null;
                }
                imageView5.setAdjustViewBounds(true);
                ImageView imageView6 = AnnualPassPrivacyPolicyActivity.this.privacyBackGroundImage;
                if (imageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("privacyBackGroundImage");
                    imageView6 = null;
                }
                imageView6.setLayoutParams(layoutParams);
                ImageView imageView7 = AnnualPassPrivacyPolicyActivity.this.privacyBackGroundImage;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("privacyBackGroundImage");
                } else {
                    imageView4 = imageView7;
                }
                imageView4.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
        super.initViews();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.PrivacyPolicyActivity, com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(com.disney.wdpro.support.R.anim.do_nothing, com.disney.wdpro.support.R.anim.slide_out_to_right);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.PrivacyPolicyActivity, com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity, com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        overridePendingTransition(com.disney.wdpro.support.R.anim.slide_in_from_right, com.disney.wdpro.support.R.anim.do_nothing);
        FacialPassSetting facialPassSetting = this.acpUtils.getFacialPassSetting();
        if (facialPassSetting != null) {
            RequestManager requestManagerWith = Glide.with(this);
            FacialActivateInfo apRedeemInfo = facialPassSetting.getApRedeemInfo();
            ImageView imageView = null;
            RequestBuilder<Drawable> requestBuilderApply = requestManagerWith.load(apRedeemInfo != null ? apRedeemInfo.getRedeemBackground() : null).apply((BaseRequestOptions<?>) RequestOptions.placeholderOf(R.drawable.bg_opt_redeem)).apply((BaseRequestOptions<?>) RequestOptions.errorOf(R.drawable.bg_opt_redeem));
            ImageView imageView2 = this.privacyBackGroundImage;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("privacyBackGroundImage");
            } else {
                imageView = imageView2;
            }
            requestBuilderApply.into(imageView);
        }
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.PrivacyPolicyActivity
    @Subscribe
    public void onFacialConfigsEventEvent(FacialPassManager.FacialConfigsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onFacialConfigsEventEvent(event);
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.PrivacyPolicyActivity, com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity
    protected void setTitleBarInfo(String title) {
        super.setTitleBarInfo(title);
        this.titleBackImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.activities.AnnualPassPrivacyPolicyActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnualPassPrivacyPolicyActivity.setTitleBarInfo$lambda$1(this.f$0, view);
            }
        });
    }
}

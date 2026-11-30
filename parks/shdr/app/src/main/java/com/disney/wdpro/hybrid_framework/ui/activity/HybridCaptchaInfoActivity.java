package com.disney.wdpro.hybrid_framework.ui.activity;

import android.os.Bundle;
import android.text.TextUtils;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.disney.wdpro.hybrid_framework.model.CaptchaData;
import com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment;
import com.disney.wdpro.hybrid_framework.ui.listener.HybridCaptchaInfoAction;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.manager.OneKeyLoginManager;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\u000b\u001a\u00020\bH\u0002J\u0012\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/ui/activity/HybridCaptchaInfoActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "Lcom/disney/wdpro/hybrid_framework/ui/listener/HybridCaptchaInfoAction;", "<init>", "()V", "url", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initIntent", "handleCaptchaInfo", "captchaData", "Lcom/disney/wdpro/hybrid_framework/model/CaptchaData;", "finish", "closeActivity", "isTopHybridView", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HybridCaptchaInfoActivity extends BaseActivity implements HybridCaptchaInfoAction {
    private String url;

    /* JADX WARN: Multi-variable type inference failed */
    private final void initIntent() {
        Bundle extras = getIntent().getExtras();
        this.url = extras != null ? extras.getString(HybridConstant.HYBRID_URL_KEY) : null;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridBaseAction
    public void closeActivity(boolean isTopHybridView) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        int i = R.anim.do_nothing;
        overridePendingTransition(i, i);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCaptchaInfoAction
    public void handleCaptchaInfo(CaptchaData captchaData) {
        OneKeyLoginManager.INSTANCE.getInstance().captureCallback(captchaData != null ? captchaData.getCapParams() : null);
        finish();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(com.disney.wdpro.hybrid_framework.R.layout.activity_hybrid_captcha_info);
        initIntent();
        if (TextUtils.isEmpty(this.url)) {
            return;
        }
        this.navigator.to(HybridWebViewFragment.newInstance(this.url, "", Boolean.FALSE, null, null, "", null, false, "")).noPush().navigate();
    }
}

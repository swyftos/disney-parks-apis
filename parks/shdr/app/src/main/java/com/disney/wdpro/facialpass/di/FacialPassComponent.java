package com.disney.wdpro.facialpass.di;

import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity;
import com.disney.wdpro.facialpass.ui.activities.BaseCameraPreviewActivity;
import com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity;
import com.disney.wdpro.facialpass.ui.activities.OptFacialRecognitionBaseActivity;
import com.disney.wdpro.facialpass.ui.activities.PassActivationActivity;
import com.disney.wdpro.facialpass.ui.activities.PrivacyPolicyActivity;
import com.disney.wdpro.facialpass.ui.activities.RealNamePassSelectActivity;
import com.disney.wdpro.facialpass.ui.fragments.AnnualPassActivationCodeVerifyFragment;
import com.disney.wdpro.facialpass.ui.fragments.PassActivationFailureFragment;
import com.disney.wdpro.facialpass.ui.fragments.PassActivationSuccessFragment;
import com.disney.wdpro.facialpass.ui.fragments.RealNamePassActivationSuccessFragment;
import com.disney.wdpro.facialpass.ui.fragments.RealNamePassRegistrationFragment;
import com.disney.wdpro.facialpass.ui.views.FacialWebView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface FacialPassComponent {
    FacialPassManager getFacialPassManager();

    void inject(AnnualPassActivationCodeVerifyActivity annualPassActivationCodeVerifyActivity);

    void inject(BaseCameraPreviewActivity baseCameraPreviewActivity);

    void inject(FacialWebViewActivity facialWebViewActivity);

    void inject(OptFacialRecognitionBaseActivity optFacialRecognitionBaseActivity);

    void inject(PassActivationActivity passActivationActivity);

    void inject(PrivacyPolicyActivity privacyPolicyActivity);

    void inject(RealNamePassSelectActivity realNamePassSelectActivity);

    void inject(AnnualPassActivationCodeVerifyFragment annualPassActivationCodeVerifyFragment);

    void inject(PassActivationFailureFragment passActivationFailureFragment);

    void inject(PassActivationSuccessFragment passActivationSuccessFragment);

    void inject(RealNamePassActivationSuccessFragment realNamePassActivationSuccessFragment);

    void inject(RealNamePassRegistrationFragment realNamePassRegistrationFragment);

    void inject(FacialWebView facialWebView);
}

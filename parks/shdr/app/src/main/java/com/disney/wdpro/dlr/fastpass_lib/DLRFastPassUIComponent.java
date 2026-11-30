package com.disney.wdpro.dlr.fastpass_lib;

import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassFeatureToggle;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRCreatePartyFragment;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRExperienceDetailFragment;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRReviewAndConfirmFragment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface DLRFastPassUIComponent {
    DLRFastPassFeatureToggle getDLRFeatureToggle();

    LocationMonitor getLocationMonitor();

    ReachabilityMonitor getReachabilityMonitor();

    void inject(SHDRStandByPassLandingActivity sHDRStandByPassLandingActivity);

    void inject(SHDRChooseAnExperienceFragment sHDRChooseAnExperienceFragment);

    void inject(SHDRCreatePartyFragment sHDRCreatePartyFragment);

    void inject(SHDRExperienceDetailFragment sHDRExperienceDetailFragment);

    void inject(SHDRReviewAndConfirmFragment sHDRReviewAndConfirmFragment);
}

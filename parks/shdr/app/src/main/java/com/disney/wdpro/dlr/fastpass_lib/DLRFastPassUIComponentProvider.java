package com.disney.wdpro.dlr.fastpass_lib;

import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassFeatureToggle;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface DLRFastPassUIComponentProvider {
    DLRFastPassUIComponent getDLRFastPassUIComponent();

    DLRFastPassFeatureToggle getDLRFeatureToggle();

    ReachabilityMonitor getReachabilityMonitor();
}

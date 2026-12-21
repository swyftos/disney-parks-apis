package com.disney.wdpro.hawkeye.headless.ble;

import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: HawkeyeHeadlessPermissionsAndFeaturesChecker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyeHeadlessPermissionsAndFeaturesChecker;", "", "checkPermissionsAndFeaturesEnabled", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HawkeyeHeadlessPermissionsAndFeaturesChecker {
    HawkeyeResult<Unit> checkPermissionsAndFeaturesEnabled();
}

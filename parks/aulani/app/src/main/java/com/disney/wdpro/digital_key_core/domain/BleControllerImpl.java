package com.disney.wdpro.digital_key_core.domain;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.digital_key_core.utils.PreferencesUtils;
import com.disney.wdpro.digital_key_core.utils.SystemTime;
import java.util.Calendar;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BleControllerImpl.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/BleControllerImpl;", "Lcom/disney/wdpro/digital_key_core/domain/BleController;", "preferencesUtils", "Lcom/disney/wdpro/digital_key_core/utils/PreferencesUtils;", "systemTime", "Lcom/disney/wdpro/digital_key_core/utils/SystemTime;", "(Lcom/disney/wdpro/digital_key_core/utils/PreferencesUtils;Lcom/disney/wdpro/digital_key_core/utils/SystemTime;)V", "getTimeForScanRetry", "", "isScanningTooFrequently", "", "recordScan", "", "Companion", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class BleControllerImpl implements BleController {
    private static final long DELAY_SCANNING_OFFSET_MS = 1000;
    private static final long EXCESSIVE_SCANNING_PERIOD_MS = 30000;
    public static final int NUM_SCAN_DURATIONS_KEPT = 3;
    private final PreferencesUtils preferencesUtils;
    private final SystemTime systemTime;

    @Inject
    public BleControllerImpl(PreferencesUtils preferencesUtils, SystemTime systemTime) {
        Intrinsics.checkNotNullParameter(preferencesUtils, "preferencesUtils");
        Intrinsics.checkNotNullParameter(systemTime, "systemTime");
        this.preferencesUtils = preferencesUtils;
        this.systemTime = systemTime;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.BleController
    public boolean isScanningTooFrequently() {
        List<Long> recentScans = this.preferencesUtils.getRecentScans();
        Calendar.getInstance().getTimeInMillis();
        return !recentScans.isEmpty() && recentScans.size() >= 3 && this.systemTime.getCurrentTimeInMillis() - recentScans.get(0).longValue() < EXCESSIVE_SCANNING_PERIOD_MS;
    }

    @Override // com.disney.wdpro.digital_key_core.domain.BleController
    public long getTimeForScanRetry() {
        List<Long> recentScans = this.preferencesUtils.getRecentScans();
        if (recentScans.isEmpty()) {
            return 0L;
        }
        return (recentScans.get(0).longValue() + 31000) - this.systemTime.getCurrentTimeInMillis();
    }

    @Override // com.disney.wdpro.digital_key_core.domain.BleController
    public void recordScan() {
        List<Long> recentScans = this.preferencesUtils.getRecentScans();
        if (recentScans.size() >= 3) {
            recentScans.remove(0);
        }
        recentScans.add(Long.valueOf(this.systemTime.getCurrentTimeInMillis()));
        this.preferencesUtils.setRecentScans(recentScans);
    }
}

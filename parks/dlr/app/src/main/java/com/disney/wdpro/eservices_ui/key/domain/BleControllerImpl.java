package com.disney.wdpro.eservices_ui.key.domain;

import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/domain/BleControllerImpl;", "Lcom/disney/wdpro/eservices_ui/key/domain/BleController;", "preferencesUtils", "Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;)V", "isScanningTooFrequently", "", "()Z", "timeForScanRetry", "", "getTimeForScanRetry", "()J", "recordScan", "", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BleControllerImpl implements BleController {
    private static final long DELAY_SCANNING_OFFSET_MS = 1000;
    private static final long EXCESSIVE_SCANNING_PERIOD_MS = 30000;
    public static final int NUM_SCAN_DURATIONS_KEPT = 3;
    private static final int POSITION_ZERO = 0;
    private static final long TIME_INITIALIZATION = 0;

    @NotNull
    private final PreferencesUtils preferencesUtils;

    @Inject
    public BleControllerImpl(@NotNull PreferencesUtils preferencesUtils) {
        Intrinsics.checkNotNullParameter(preferencesUtils, "preferencesUtils");
        this.preferencesUtils = preferencesUtils;
    }

    @Override // com.disney.wdpro.eservices_ui.key.domain.BleController
    public long getTimeForScanRetry() {
        List<Long> recentScans = this.preferencesUtils.getRecentScans();
        List<Long> list = recentScans;
        if (list == null || list.isEmpty()) {
            return 0L;
        }
        return (recentScans.get(0).longValue() + 31000) - this.preferencesUtils.getSystemCurrentTimeInMillis();
    }

    @Override // com.disney.wdpro.eservices_ui.key.domain.BleController
    public boolean isScanningTooFrequently() {
        List<Long> recentScans = this.preferencesUtils.getRecentScans();
        List<Long> list = recentScans;
        return list != null && !list.isEmpty() && recentScans.size() >= 3 && this.preferencesUtils.getSystemCurrentTimeInMillis() - recentScans.get(0).longValue() < EXCESSIVE_SCANNING_PERIOD_MS;
    }

    @Override // com.disney.wdpro.eservices_ui.key.domain.BleController
    public void recordScan() {
        List<Long> recentScans = this.preferencesUtils.getRecentScans();
        Intrinsics.checkNotNull(recentScans, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Long>");
        List<Long> listAsMutableList = TypeIntrinsics.asMutableList(recentScans);
        if (listAsMutableList.size() >= 3) {
            listAsMutableList.remove(0);
        }
        listAsMutableList.add(Long.valueOf(this.preferencesUtils.getSystemCurrentTimeInMillis()));
        this.preferencesUtils.setRecentScans(listAsMutableList);
    }
}

package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.payments.models.AppConstant;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J \u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;", "", "sendDeviceLogs", "", "tag", "", AppConstant.SEVERITY, "", "message", "Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayLogMessage;", "sendDeviceErrorLogs", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DpayErrorLogger {
    void sendDeviceErrorLogs(@NotNull String tag, int severity, @NotNull String message);

    void sendDeviceLogs(@NotNull String tag, int severity, @NotNull DpayDeviceIdHelper.DpayLogMessage message);
}

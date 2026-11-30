package com.disney.wdpro.paymentsui.service;

import android.app.Service;
import android.os.Binder;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH&J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J(\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\n2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tH\u0016J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "Landroid/app/Service;", "<init>", "()V", "trackAction", "", "eventName", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "contextMap", "", "", "trackState", "", "DpayAnalyticsBinder", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DpayAnalyticsService extends Service {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService$DpayAnalyticsBinder;", "Landroid/os/Binder;", "<init>", "(Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;)V", "getService", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class DpayAnalyticsBinder extends Binder {
        public DpayAnalyticsBinder() {
        }

        @NotNull
        /* JADX INFO: renamed from: getService, reason: from getter */
        public final DpayAnalyticsService getThis$0() {
            return DpayAnalyticsService.this;
        }
    }

    public abstract void trackAction(@NotNull PaymentsAnalyticsEvent eventName, @NotNull Map<String, String> contextMap);

    public void trackAction(@Nullable String eventName, @Nullable Map<String, ? extends Object> contextMap) {
    }

    public abstract void trackState(@NotNull PaymentsAnalyticsEvent eventName);

    public void trackState(@Nullable String eventName) {
    }
}

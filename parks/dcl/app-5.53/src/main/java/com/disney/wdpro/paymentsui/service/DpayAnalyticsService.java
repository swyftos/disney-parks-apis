package com.disney.wdpro.paymentsui.service;

import android.app.Service;
import android.os.Binder;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: DpayAnalyticsService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH&J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "Landroid/app/Service;", "()V", "trackAction", "", "eventName", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "contextMap", "", "", "trackState", "DpayAnalyticsBinder", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class DpayAnalyticsService extends Service {
    public abstract void trackAction(PaymentsAnalyticsEvent eventName, Map<String, String> contextMap);

    public abstract void trackState(PaymentsAnalyticsEvent eventName);

    /* JADX INFO: compiled from: DpayAnalyticsService.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService$DpayAnalyticsBinder;", "Landroid/os/Binder;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "getService", "()Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class DpayAnalyticsBinder extends Binder {
        final /* synthetic */ DpayAnalyticsService this$0;

        /* JADX INFO: renamed from: getService, reason: from getter */
        public final DpayAnalyticsService getThis$0() {
            return this.this$0;
        }
    }
}

package com.disney.wdpro.sag.analytics.payments;

import android.content.Intent;
import android.os.IBinder;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.io.Serializable;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J$\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0012\u0010\u0005\u001a\u00060\u0006R\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/analytics/payments/DPayAnalyticsServiceImpl;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "Ljava/io/Serializable;", "<init>", "()V", "binder", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService$DpayAnalyticsBinder;", "dPayAnalyticsHelperManager", "Lcom/disney/wdpro/sag/analytics/payments/DPayAnalyticsHelperManager;", "onCreate", "", "onBind", "Landroid/os/IBinder;", "p0", "Landroid/content/Intent;", "trackAction", "eventName", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "contextMap", "", "", "trackState", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class DPayAnalyticsServiceImpl extends DpayAnalyticsService implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final DpayAnalyticsService.DpayAnalyticsBinder binder = new DpayAnalyticsService.DpayAnalyticsBinder(this);

    @Inject
    @JvmField
    @Nullable
    public DPayAnalyticsHelperManager dPayAnalyticsHelperManager;

    @Inject
    public DPayAnalyticsServiceImpl() {
    }

    @NotNull
    public IBinder onBind(@Nullable Intent p0) {
        return this.binder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super/*android.app.Service*/.onCreate();
    }

    public void trackAction(@NotNull PaymentsAnalyticsEvent eventName, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        DPayAnalyticsHelperManager dPayAnalyticsHelperManager = this.dPayAnalyticsHelperManager;
        if (dPayAnalyticsHelperManager != null) {
            dPayAnalyticsHelperManager.trackAction(eventName, contextMap);
        }
    }

    public void trackState(@NotNull PaymentsAnalyticsEvent eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        DPayAnalyticsHelperManager dPayAnalyticsHelperManager = this.dPayAnalyticsHelperManager;
        if (dPayAnalyticsHelperManager != null) {
            dPayAnalyticsHelperManager.trackState(eventName);
        }
    }
}

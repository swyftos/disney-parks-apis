package com.disney.wdpro.opp.dine.review;

import android.content.Intent;
import android.os.IBinder;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.squareup.otto.StickyEventBus;
import java.io.Serializable;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J$\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u0012\u0010\u0005\u001a\u00060\u0006R\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/OppDpayAnalyticsService;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "Ljava/io/Serializable;", "<init>", "()V", "binder", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService$DpayAnalyticsBinder;", "bus", "Lcom/squareup/otto/StickyEventBus;", "getBus", "()Lcom/squareup/otto/StickyEventBus;", "setBus", "(Lcom/squareup/otto/StickyEventBus;)V", "onCreate", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onUnbind", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackAction", "eventName", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "contextMap", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppDpayAnalyticsService extends DpayAnalyticsService implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final DpayAnalyticsService.DpayAnalyticsBinder binder = new DpayAnalyticsService.DpayAnalyticsBinder(this);

    @Inject
    public StickyEventBus bus;

    @Inject
    public OppDpayAnalyticsService() {
    }

    @NotNull
    public final StickyEventBus getBus() {
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            return stickyEventBus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bus");
        return null;
    }

    @NotNull
    public IBinder onBind(@Nullable Intent intent) {
        getBus().register(this);
        return this.binder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        dagger.android.a.b(this);
        super/*android.app.Service*/.onCreate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onUnbind(@Nullable Intent intent) {
        getBus().unregister(this);
        return super/*android.app.Service*/.onUnbind(intent);
    }

    public final void setBus(@NotNull StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "<set-?>");
        this.bus = stickyEventBus;
    }

    public void trackAction(@NotNull PaymentsAnalyticsEvent eventName, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        getBus().postSticky(new PaymentsAnalyticsUserEvent(eventName, contextMap), SetsKt.hashSetOf(new String[]{ReviewAndPurchasePresenterImpl.class.getName()}));
    }

    public void trackState(@NotNull PaymentsAnalyticsEvent eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        getBus().postSticky(new PaymentsAnalyticsUserEvent(eventName, MapsKt.emptyMap()), SetsKt.hashSetOf(new String[]{ReviewAndPurchasePresenterImpl.class.getName()}));
    }
}

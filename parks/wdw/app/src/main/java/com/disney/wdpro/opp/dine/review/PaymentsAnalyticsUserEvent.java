package com.disney.wdpro.opp.dine.review;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR%\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/PaymentsAnalyticsUserEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "paymentsEvent", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "context", "<init>", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "getPaymentsEvent", "()Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "Ljava/util/Map;", "getContext", "()Ljava/util/Map;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentsAnalyticsUserEvent extends t<PaymentsAnalyticsUserEvent> {
    public static final int $stable = 8;

    @Nullable
    private final Map<String, String> context;

    @NotNull
    private final PaymentsAnalyticsEvent paymentsEvent;

    public PaymentsAnalyticsUserEvent(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "paymentsEvent");
        this.paymentsEvent = paymentsAnalyticsEvent;
        this.context = map;
    }

    @Nullable
    public final Map<String, String> getContext() {
        return this.context;
    }

    @NotNull
    public final PaymentsAnalyticsEvent getPaymentsEvent() {
        return this.paymentsEvent;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaymentsAnalyticsUserEvent(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
        this(paymentsAnalyticsEvent, null);
        Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "paymentsEvent");
    }
}

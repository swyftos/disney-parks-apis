package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import android.os.SystemClock;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0007J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0007J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0005H\u0007J\b\u0010\u0013\u001a\u00020\fH\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0007J\u0012\u0010\u0016\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0007J\u0018\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0007J$\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0005H\u0007J\u0012\u0010\u001c\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0007J?\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00052\b\u0010!\u001a\u0004\u0018\u00010\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010#J\u0012\u0010$\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010&\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodDebugLog;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "TAG", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "STATUS_TRUNCATE", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cancelTraceOrderId", "cancelTraceStartedAtMs", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "d", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "message", "event", "name", "detail", "beginCancelTrace", WasabiAnalyticsHelper.KEY_ORDER_ID, "endCancelTrace", "isCancelTraceActive", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isCancelTraceForOrder", "cancelTrace", "phase", "order", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "extra", "orderSnapshot", "vnOrderSnapshot", "orderUuid", "vnState", "stateDescription", "stateInstructions", "dateUpdated", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;", "truncate", "value", "orderIdSuffix", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nWasabiFoodPodDebugLog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WasabiFoodPodDebugLog.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodDebugLog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1#2:130\n*E\n"})
public final class WasabiFoodPodDebugLog {
    private static final int STATUS_TRUNCATE = 60;

    @NotNull
    public static final String TAG = "WasabiFoodPodDbg";

    @Nullable
    private static volatile String cancelTraceOrderId;
    private static volatile long cancelTraceStartedAtMs;

    @NotNull
    public static final WasabiFoodPodDebugLog INSTANCE = new WasabiFoodPodDebugLog();
    public static final int $stable = 8;

    private WasabiFoodPodDebugLog() {
    }

    @JvmStatic
    public static final void beginCancelTrace(@NotNull String orderId) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        cancelTraceOrderId = orderId;
        cancelTraceStartedAtMs = SystemClock.elapsedRealtime();
        cancelTrace("cancel.begin", "orderId=" + INSTANCE.orderIdSuffix(orderId));
    }

    @JvmStatic
    @JvmOverloads
    public static final void cancelTrace(@NotNull String str, @Nullable OppOrder oppOrder) {
        Intrinsics.checkNotNullParameter(str, "phase");
        cancelTrace$default(str, oppOrder, null, 4, null);
    }

    public static /* synthetic */ void cancelTrace$default(String str, OppOrder oppOrder, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        cancelTrace(str, oppOrder, str2);
    }

    @JvmStatic
    public static final void d(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LogInstrumentation.d(TAG, message);
    }

    @JvmStatic
    public static final void endCancelTrace() {
        if (cancelTraceOrderId != null) {
            cancelTrace("cancel.end", FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
        }
        cancelTraceOrderId = null;
        cancelTraceStartedAtMs = 0L;
    }

    @JvmStatic
    public static final void event(@NotNull String name, @NotNull String detail) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(detail, "detail");
        LogInstrumentation.d(TAG, name + " | " + detail);
    }

    @JvmStatic
    public static final boolean isCancelTraceActive() {
        return cancelTraceOrderId != null;
    }

    @JvmStatic
    public static final boolean isCancelTraceForOrder(@Nullable String orderId) {
        String str = cancelTraceOrderId;
        return (str == null || orderId == null || orderId.length() == 0 || !Intrinsics.areEqual(str, orderId)) ? false : true;
    }

    private final String orderIdSuffix(String orderId) {
        if (orderId == null || orderId.length() == 0) {
            return "?";
        }
        String strSubstring = orderId.substring(Math.max(0, orderId.length() - 8));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @JvmStatic
    @NotNull
    public static final String orderSnapshot(@Nullable OppOrder order) {
        if (order == null) {
            return "order=null";
        }
        Date dateUpdated = order.getDateUpdated();
        String string = dateUpdated != null ? dateUpdated.toString() : null;
        if (string == null) {
            string = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        StringBuilder sb = new StringBuilder();
        WasabiFoodPodDebugLog wasabiFoodPodDebugLog = INSTANCE;
        sb.append("orderId=" + wasabiFoodPodDebugLog.orderIdSuffix(order.getId()));
        sb.append(" state=" + order.getOrderState());
        sb.append(" pri='" + wasabiFoodPodDebugLog.truncate(order.getPrimaryStatus()) + "'");
        sb.append(" sec='" + wasabiFoodPodDebugLog.truncate(order.getSecondaryStatus()) + "'");
        if (string.length() > 0) {
            sb.append(" updated=" + string);
        }
        return sb.toString();
    }

    private final String truncate(String value) {
        if (value == null || value.length() == 0) {
            return FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        if (value.length() <= 60) {
            return value;
        }
        String strSubstring = value.substring(0, 60);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring + "…";
    }

    @JvmStatic
    @NotNull
    public static final String vnOrderSnapshot(@Nullable String orderUuid, @Nullable Integer vnState, @Nullable String stateDescription, @Nullable String stateInstructions, @Nullable Object dateUpdated) {
        StringBuilder sb = new StringBuilder();
        WasabiFoodPodDebugLog wasabiFoodPodDebugLog = INSTANCE;
        sb.append("orderId=" + wasabiFoodPodDebugLog.orderIdSuffix(orderUuid));
        sb.append(" vnState=" + vnState);
        sb.append(" desc='" + wasabiFoodPodDebugLog.truncate(stateDescription) + "'");
        sb.append(" instr='" + wasabiFoodPodDebugLog.truncate(stateInstructions) + "'");
        if (dateUpdated != null) {
            sb.append(" updated=" + dateUpdated);
        }
        return sb.toString();
    }

    @JvmStatic
    public static final void cancelTrace(@NotNull String phase, @NotNull String detail) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(detail, "detail");
        if (cancelTraceOrderId == null) {
            return;
        }
        LogInstrumentation.d(TAG, "cancelTrace | +" + (SystemClock.elapsedRealtime() - cancelTraceStartedAtMs) + "ms phase=" + phase + " " + detail);
    }

    @JvmStatic
    @JvmOverloads
    public static final void cancelTrace(@NotNull String phase, @Nullable OppOrder order, @NotNull String extra) {
        String str;
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (cancelTraceOrderId == null) {
            return;
        }
        if (extra.length() == 0) {
            str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        } else {
            str = " " + extra;
        }
        cancelTrace(phase, orderSnapshot(order) + str);
    }
}

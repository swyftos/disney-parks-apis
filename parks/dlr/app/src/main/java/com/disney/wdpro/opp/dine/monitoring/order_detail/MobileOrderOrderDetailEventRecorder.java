package com.disney.wdpro.opp.dine.monitoring.order_detail;

import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import hq.c;
import hq.e;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pq.f;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001:\t\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001aJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0011H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder;", "", "initialization", "", "params", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Initialization;", "imHere", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ImHere;", "cancelOrder", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$CancelOrder;", "changeArrivalWindow", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ChangeArrivalWindow;", "pullToRefresh", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$PullToRefresh;", "orderNotification", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$OrderNotification;", "parsing", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Parsing;", "Initialization", "ImHere", "CancelOrder", "ChangeArrivalWindow", OrionExperienceAnalyticsConstants.ACTION_PULL_TO_REFRESH, "OrderNotification", "Parsing", "ErrorType", "EntryPoint", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderOrderDetailEventRecorder {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$CancelOrder;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$CancelOrder$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$CancelOrder$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$CancelOrder$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class CancelOrder {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$CancelOrder$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$CancelOrder;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends CancelOrder {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @NotNull
            private final e logType;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final c state;

            @JvmOverloads
            public Begin(@Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, oppOrder, 3, null);
            }

            @Nullable
            public final EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, oppOrder, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str = null;
                super(str, 1, str);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.oppOrder = oppOrder;
            }

            public /* synthetic */ Begin(c cVar, e eVar, EntryPoint entryPoint, OppOrder oppOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, oppOrder);
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$CancelOrder$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$CancelOrder;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "", "errorType", "", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/Throwable;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Ljava/lang/String;", "getErrorType", "()Ljava/lang/String;", "Ljava/lang/Throwable;", "getErrorDescription", "()Ljava/lang/Throwable;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends CancelOrder {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @Nullable
            private final Throwable errorDescription;

            @Nullable
            private final String errorType;

            @NotNull
            private final e logType;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final c state;

            @JvmOverloads
            public Failure(@Nullable EntryPoint entryPoint, @Nullable String str, @Nullable Throwable th, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, str, th, oppOrder, 3, null);
            }

            @Nullable
            public final EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Nullable
            public final Throwable getErrorDescription() {
                return this.errorDescription;
            }

            @Nullable
            public final String getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable Throwable th, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, str, th, oppOrder, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable Throwable th, @Nullable OppOrder oppOrder) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str2 = null;
                super(str2, 1, str2);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.errorType = str;
                this.errorDescription = th;
                this.oppOrder = oppOrder;
            }

            public /* synthetic */ Failure(c cVar, e eVar, EntryPoint entryPoint, String str, Throwable th, OppOrder oppOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, entryPoint, str, th, oppOrder);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$CancelOrder$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$CancelOrder;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends CancelOrder {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @NotNull
            private final e logType;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final c state;

            @JvmOverloads
            public Success(@Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, oppOrder, 3, null);
            }

            @Nullable
            public final EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, oppOrder, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str = null;
                super(str, 1, str);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.oppOrder = oppOrder;
            }

            public /* synthetic */ Success(c cVar, e eVar, EntryPoint entryPoint, OppOrder oppOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, oppOrder);
            }
        }

        public /* synthetic */ CancelOrder(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private CancelOrder(String str) {
            this.eventName = str;
        }

        public /* synthetic */ CancelOrder(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? f.Cancel.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ChangeArrivalWindow;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ChangeArrivalWindow$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ChangeArrivalWindow$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ChangeArrivalWindow$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ChangeArrivalWindow {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ChangeArrivalWindow$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ChangeArrivalWindow;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "newArrivalWindow", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "getNewArrivalWindow", "()Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends ChangeArrivalWindow {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @NotNull
            private final e logType;

            @Nullable
            private final MobileOrderArrivalWindowTimeBrickModel newArrivalWindow;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final c state;

            @JvmOverloads
            public Begin(@Nullable EntryPoint entryPoint, @Nullable MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, mobileOrderArrivalWindowTimeBrickModel, oppOrder, 3, null);
            }

            @Nullable
            public final EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final MobileOrderArrivalWindowTimeBrickModel getNewArrivalWindow() {
                return this.newArrivalWindow;
            }

            @Nullable
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, mobileOrderArrivalWindowTimeBrickModel, oppOrder, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, @Nullable OppOrder oppOrder) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str = null;
                super(str, 1, str);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.newArrivalWindow = mobileOrderArrivalWindowTimeBrickModel;
                this.oppOrder = oppOrder;
            }

            public /* synthetic */ Begin(c cVar, e eVar, EntryPoint entryPoint, MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, OppOrder oppOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, mobileOrderArrivalWindowTimeBrickModel, oppOrder);
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001BY\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b(\u0010\u001e¨\u0006)"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ChangeArrivalWindow$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ChangeArrivalWindow;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "", "errorType", "", "errorCode", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "newArrivalWindow", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "stackTrace", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Ljava/lang/String;", "getErrorType", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getErrorCode", "()Ljava/lang/Integer;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "getNewArrivalWindow", "()Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getStackTrace", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends ChangeArrivalWindow {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @Nullable
            private final Integer errorCode;

            @Nullable
            private final String errorType;

            @NotNull
            private final e logType;

            @Nullable
            private final MobileOrderArrivalWindowTimeBrickModel newArrivalWindow;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final String stackTrace;

            @NotNull
            private final c state;

            @JvmOverloads
            public Failure(@Nullable EntryPoint entryPoint, @Nullable String str, @Nullable Integer num, @Nullable MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, str, num, mobileOrderArrivalWindowTimeBrickModel, oppOrder, null, 131, null);
            }

            @Nullable
            public final EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Nullable
            public final Integer getErrorCode() {
                return this.errorCode;
            }

            @Nullable
            public final String getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final MobileOrderArrivalWindowTimeBrickModel getNewArrivalWindow() {
                return this.newArrivalWindow;
            }

            @Nullable
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @NotNull
            public final String getStackTrace() {
                return this.stackTrace;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable Integer num, @Nullable MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, str, num, mobileOrderArrivalWindowTimeBrickModel, oppOrder, null, 130, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable Integer num, @Nullable MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, @Nullable OppOrder oppOrder) {
                this(cVar, eVar, entryPoint, str, num, mobileOrderArrivalWindowTimeBrickModel, oppOrder, null, 128, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable Integer num, @Nullable MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, @Nullable OppOrder oppOrder, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str2, "stackTrace");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.errorType = str;
                this.errorCode = num;
                this.newArrivalWindow = mobileOrderArrivalWindowTimeBrickModel;
                this.oppOrder = oppOrder;
                this.stackTrace = str2;
            }

            public /* synthetic */ Failure(c cVar, e eVar, EntryPoint entryPoint, String str, Integer num, MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, OppOrder oppOrder, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, entryPoint, str, num, mobileOrderArrivalWindowTimeBrickModel, oppOrder, (i & 128) != 0 ? "" : str2);
            }
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ChangeArrivalWindow$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ChangeArrivalWindow;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "newArrivalWindow", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "getNewArrivalWindow", "()Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends ChangeArrivalWindow {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @NotNull
            private final e logType;

            @Nullable
            private final MobileOrderArrivalWindowTimeBrickModel newArrivalWindow;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final c state;

            @JvmOverloads
            public Success(@Nullable EntryPoint entryPoint, @Nullable MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, mobileOrderArrivalWindowTimeBrickModel, oppOrder, 3, null);
            }

            @Nullable
            public final EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final MobileOrderArrivalWindowTimeBrickModel getNewArrivalWindow() {
                return this.newArrivalWindow;
            }

            @Nullable
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, mobileOrderArrivalWindowTimeBrickModel, oppOrder, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, @Nullable OppOrder oppOrder) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str = null;
                super(str, 1, str);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.newArrivalWindow = mobileOrderArrivalWindowTimeBrickModel;
                this.oppOrder = oppOrder;
            }

            public /* synthetic */ Success(c cVar, e eVar, EntryPoint entryPoint, MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, OppOrder oppOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, mobileOrderArrivalWindowTimeBrickModel, oppOrder);
            }
        }

        public /* synthetic */ ChangeArrivalWindow(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private ChangeArrivalWindow(String str) {
            this.eventName = str;
        }

        public /* synthetic */ ChangeArrivalWindow(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? f.ChangeArrivalWindow.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "", "<init>", "(Ljava/lang/String;I)V", "OrderSummary", "MyOrders", "Deeplink", OrionExperienceAnalyticsConstants.VALUE_PAGE_VARIANT_UNKNOWN, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EntryPoint {
        OrderSummary,
        MyOrders,
        Deeplink,
        Unknown;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<EntryPoint> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "Invalid", "InvalidATW", "VnInit", "VnParsing", "PullToRefreshFailure", "CancelOrder", "ImHereFailure", "Profile", "Service", OrionExperienceAnalyticsConstants.VALUE_PAGE_VARIANT_UNKNOWN, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ErrorType {
        Invalid,
        InvalidATW,
        VnInit,
        VnParsing,
        PullToRefreshFailure,
        CancelOrder,
        ImHereFailure,
        Profile,
        Service,
        Unknown;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u001d\u001e\u001fB7\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\u0082\u0001\u0003 !\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ImHere;", "", "", "eventName", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "<init>", "(Ljava/lang/String;Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "Ljava/lang/String;", "getEventName", "()Ljava/lang/String;", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ImHere$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ImHere$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ImHere$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ImHere {
        public static final int $stable = 8;

        @Nullable
        private final EntryPoint entryPoint;

        @NotNull
        private final String eventName;

        @NotNull
        private final e logType;

        @Nullable
        private final OppOrder oppOrder;

        @NotNull
        private final c state;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ImHere$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ImHere;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends ImHere {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @NotNull
            private final e logType;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final c state;

            @JvmOverloads
            public Begin(@Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, oppOrder, 3, null);
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder.ImHere
            @Nullable
            public EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder.ImHere
            @NotNull
            public e getLogType() {
                return this.logType;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder.ImHere
            @Nullable
            public OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder.ImHere
            @NotNull
            public c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, oppOrder, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                super(null, cVar, eVar, entryPoint, oppOrder, 1, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.oppOrder = oppOrder;
            }

            public /* synthetic */ Begin(c cVar, e eVar, EntryPoint entryPoint, OppOrder oppOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, oppOrder);
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ImHere$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ImHere;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "", "errorType", "", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/Throwable;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Ljava/lang/String;", "getErrorType", "()Ljava/lang/String;", "Ljava/lang/Throwable;", "getErrorDescription", "()Ljava/lang/Throwable;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends ImHere {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @Nullable
            private final Throwable errorDescription;

            @Nullable
            private final String errorType;

            @NotNull
            private final e logType;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final c state;

            @JvmOverloads
            public Failure(@Nullable EntryPoint entryPoint, @Nullable String str, @Nullable Throwable th, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, str, th, oppOrder, 3, null);
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder.ImHere
            @Nullable
            public EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Nullable
            public final Throwable getErrorDescription() {
                return this.errorDescription;
            }

            @Nullable
            public final String getErrorType() {
                return this.errorType;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder.ImHere
            @NotNull
            public e getLogType() {
                return this.logType;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder.ImHere
            @Nullable
            public OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder.ImHere
            @NotNull
            public c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable Throwable th, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, str, th, oppOrder, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable Throwable th, @Nullable OppOrder oppOrder) {
                super(null, cVar, eVar, entryPoint, oppOrder, 1, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.errorType = str;
                this.errorDescription = th;
                this.oppOrder = oppOrder;
            }

            public /* synthetic */ Failure(c cVar, e eVar, EntryPoint entryPoint, String str, Throwable th, OppOrder oppOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, entryPoint, str, th, oppOrder);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ImHere$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ImHere;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends ImHere {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @NotNull
            private final e logType;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final c state;

            @JvmOverloads
            public Success(@Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, oppOrder, 3, null);
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder.ImHere
            @Nullable
            public EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder.ImHere
            @NotNull
            public e getLogType() {
                return this.logType;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder.ImHere
            @Nullable
            public OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder.ImHere
            @NotNull
            public c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, oppOrder, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                super(null, cVar, eVar, entryPoint, oppOrder, 1, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.oppOrder = oppOrder;
            }

            public /* synthetic */ Success(c cVar, e eVar, EntryPoint entryPoint, OppOrder oppOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, oppOrder);
            }
        }

        public /* synthetic */ ImHere(String str, c cVar, e eVar, EntryPoint entryPoint, OppOrder oppOrder, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, cVar, eVar, entryPoint, oppOrder);
        }

        @Nullable
        public EntryPoint getEntryPoint() {
            return this.entryPoint;
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        @NotNull
        public e getLogType() {
            return this.logType;
        }

        @Nullable
        public OppOrder getOppOrder() {
            return this.oppOrder;
        }

        @NotNull
        public c getState() {
            return this.state;
        }

        private ImHere(String str, c cVar, e eVar, EntryPoint entryPoint, OppOrder oppOrder) {
            this.eventName = str;
            this.state = cVar;
            this.logType = eVar;
            this.entryPoint = entryPoint;
            this.oppOrder = oppOrder;
        }

        public /* synthetic */ ImHere(String str, c cVar, e eVar, EntryPoint entryPoint, OppOrder oppOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? f.ImHere.getEvent() : str, cVar, eVar, entryPoint, oppOrder, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Initialization;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Initialization$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Initialization$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Initialization$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Initialization {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Initialization$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Initialization;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "", "facilityId", "orderUUID", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOrderUUID", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends Initialization {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final OppOrder oppOrder;

            @Nullable
            private final String orderUUID;

            @NotNull
            private final c state;

            @JvmOverloads
            public Begin(@Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder, @Nullable String str, @Nullable String str2) {
                this(null, null, entryPoint, oppOrder, str, str2, 3, null);
            }

            @Nullable
            public final EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @Nullable
            public final String getOrderUUID() {
                return this.orderUUID;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder, @Nullable String str, @Nullable String str2) {
                this(cVar, null, entryPoint, oppOrder, str, str2, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder, @Nullable String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.oppOrder = oppOrder;
                this.facilityId = str;
                this.orderUUID = str2;
            }

            public /* synthetic */ Begin(c cVar, e eVar, EntryPoint entryPoint, OppOrder oppOrder, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, oppOrder, str, str2);
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b#\u0010\u001c¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Initialization$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Initialization;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "", "errorCode", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "stackTrace", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Ljava/lang/String;", "getErrorDescription", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getErrorCode", "()Ljava/lang/Integer;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getStackTrace", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends Initialization {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @Nullable
            private final Integer errorCode;

            @Nullable
            private final String errorDescription;

            @NotNull
            private final e logType;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final String stackTrace;

            @NotNull
            private final c state;

            @JvmOverloads
            public Failure(@Nullable EntryPoint entryPoint, @Nullable String str, @Nullable Integer num, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, str, num, oppOrder, null, 67, null);
            }

            @Nullable
            public final EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Nullable
            public final Integer getErrorCode() {
                return this.errorCode;
            }

            @Nullable
            public final String getErrorDescription() {
                return this.errorDescription;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @NotNull
            public final String getStackTrace() {
                return this.stackTrace;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable Integer num, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, str, num, oppOrder, null, 66, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable Integer num, @Nullable OppOrder oppOrder) {
                this(cVar, eVar, entryPoint, str, num, oppOrder, null, 64, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable Integer num, @Nullable OppOrder oppOrder, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str2, "stackTrace");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.errorDescription = str;
                this.errorCode = num;
                this.oppOrder = oppOrder;
                this.stackTrace = str2;
            }

            public /* synthetic */ Failure(c cVar, e eVar, EntryPoint entryPoint, String str, Integer num, OppOrder oppOrder, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, entryPoint, str, num, oppOrder, (i & 64) != 0 ? "" : str2);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Initialization$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Initialization;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends Initialization {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @NotNull
            private final e logType;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final c state;

            @JvmOverloads
            public Success(@Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, oppOrder, 3, null);
            }

            @Nullable
            public final EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, oppOrder, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str = null;
                super(str, 1, str);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.oppOrder = oppOrder;
            }

            public /* synthetic */ Success(c cVar, e eVar, EntryPoint entryPoint, OppOrder oppOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, oppOrder);
            }
        }

        public /* synthetic */ Initialization(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private Initialization(String str) {
            this.eventName = str;
        }

        public /* synthetic */ Initialization(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? f.Initialization.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$OrderNotification;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$OrderNotification$Begin;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrderNotification {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$OrderNotification$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$OrderNotification;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends OrderNotification {
            public static final int $stable = 8;

            @NotNull
            private final EntryPoint entryPoint;

            @NotNull
            private final e logType;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, oppOrder, 3, null);
                Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
            }

            @NotNull
            public final EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, oppOrder, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @NotNull EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
                String str = null;
                super(str, 1, str);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.oppOrder = oppOrder;
            }

            public /* synthetic */ Begin(c cVar, e eVar, EntryPoint entryPoint, OppOrder oppOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, oppOrder);
            }
        }

        public /* synthetic */ OrderNotification(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private OrderNotification(String str) {
            this.eventName = str;
        }

        public /* synthetic */ OrderNotification(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? f.OrderNotification.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Parsing;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Parsing$Failure;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Parsing {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Parsing$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Parsing;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "", "errorType", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Ljava/lang/String;", "getErrorType", "()Ljava/lang/String;", "getErrorDescription", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends Parsing {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @Nullable
            private final String errorDescription;

            @Nullable
            private final String errorType;

            @NotNull
            private final e logType;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final c state;

            @JvmOverloads
            public Failure(@Nullable EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, str, str2, oppOrder, 3, null);
            }

            @Nullable
            public final EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Nullable
            public final String getErrorDescription() {
                return this.errorDescription;
            }

            @Nullable
            public final String getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, str, str2, oppOrder, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable OppOrder oppOrder) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.errorType = str;
                this.errorDescription = str2;
                this.oppOrder = oppOrder;
            }

            public /* synthetic */ Failure(c cVar, e eVar, EntryPoint entryPoint, String str, String str2, OppOrder oppOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, entryPoint, str, str2, oppOrder);
            }
        }

        public /* synthetic */ Parsing(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private Parsing(String str) {
            this.eventName = str;
        }

        public /* synthetic */ Parsing(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? f.Parsing.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$PullToRefresh;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$PullToRefresh$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$PullToRefresh$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$PullToRefresh$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PullToRefresh {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$PullToRefresh$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$PullToRefresh;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends PullToRefresh {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @NotNull
            private final e logType;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final c state;

            @JvmOverloads
            public Begin(@Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, oppOrder, 3, null);
            }

            @Nullable
            public final EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, oppOrder, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str = null;
                super(str, 1, str);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.oppOrder = oppOrder;
            }

            public /* synthetic */ Begin(c cVar, e eVar, EntryPoint entryPoint, OppOrder oppOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, oppOrder);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b \u0010\u001b¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$PullToRefresh$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$PullToRefresh;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "", "errorType", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "stackTrace", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Ljava/lang/String;", "getErrorType", "()Ljava/lang/String;", "getErrorDescription", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getStackTrace", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends PullToRefresh {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @Nullable
            private final String errorDescription;

            @Nullable
            private final String errorType;

            @NotNull
            private final e logType;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final String stackTrace;

            @NotNull
            private final c state;

            @JvmOverloads
            public Failure(@Nullable EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, str, str2, oppOrder, null, 67, null);
            }

            @Nullable
            public final EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @Nullable
            public final String getErrorDescription() {
                return this.errorDescription;
            }

            @Nullable
            public final String getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @NotNull
            public final String getStackTrace() {
                return this.stackTrace;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, str, str2, oppOrder, null, 66, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable OppOrder oppOrder) {
                this(cVar, eVar, entryPoint, str, str2, oppOrder, null, 64, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable String str, @Nullable String str2, @Nullable OppOrder oppOrder, @NotNull String str3) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str3, "stackTrace");
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.errorType = str;
                this.errorDescription = str2;
                this.oppOrder = oppOrder;
                this.stackTrace = str3;
            }

            public /* synthetic */ Failure(c cVar, e eVar, EntryPoint entryPoint, String str, String str2, OppOrder oppOrder, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, entryPoint, str, str2, oppOrder, (i & 64) != 0 ? "" : str3);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$PullToRefresh$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$PullToRefresh;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "entryPoint", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "getEntryPoint", "()Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "getOppOrder", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends PullToRefresh {
            public static final int $stable = 8;

            @Nullable
            private final EntryPoint entryPoint;

            @NotNull
            private final e logType;

            @Nullable
            private final OppOrder oppOrder;

            @NotNull
            private final c state;

            @JvmOverloads
            public Success(@Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(null, null, entryPoint, oppOrder, 3, null);
            }

            @Nullable
            public final EntryPoint getEntryPoint() {
                return this.entryPoint;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final OppOrder getOppOrder() {
                return this.oppOrder;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                this(cVar, null, entryPoint, oppOrder, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable EntryPoint entryPoint, @Nullable OppOrder oppOrder) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str = null;
                super(str, 1, str);
                this.state = cVar;
                this.logType = eVar;
                this.entryPoint = entryPoint;
                this.oppOrder = oppOrder;
            }

            public /* synthetic */ Success(c cVar, e eVar, EntryPoint entryPoint, OppOrder oppOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, entryPoint, oppOrder);
            }
        }

        public /* synthetic */ PullToRefresh(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private PullToRefresh(String str) {
            this.eventName = str;
        }

        public /* synthetic */ PullToRefresh(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? f.PullToRefresh.getEvent() : str, null);
        }
    }

    void cancelOrder(@NotNull CancelOrder params);

    void changeArrivalWindow(@NotNull ChangeArrivalWindow params);

    void imHere(@NotNull ImHere params);

    void initialization(@NotNull Initialization params);

    void orderNotification(@NotNull OrderNotification params);

    void parsing(@NotNull Parsing params);

    void pullToRefresh(@NotNull PullToRefresh params);
}

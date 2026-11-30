package com.disney.wdpro.opp.dine.monitoring.vn_parsing;

import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import hq.c;
import hq.e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pq.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0004\f\r\u000e\u000fJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder;", "", "parseOrderList", "", "params", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$ParseOrderList;", "parseOrder", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$ParseOrder;", "webSocket", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$WebSocket;", "vnInitialization", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$VnInitialization;", "ParseOrderList", "ParseOrder", "WebSocket", "VnInitialization", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderVnEventRecorder {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$ParseOrder;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$ParseOrder$Failure;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ParseOrder {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$ParseOrder$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$ParseOrder;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "orderUUID", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOrderUUID", "getErrorDescription", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends ParseOrder {
            public static final int $stable = 0;

            @Nullable
            private final String errorDescription;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final String orderUUID;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable String str, @Nullable String str2, @Nullable String str3) {
                this(cVar, null, str, str2, str3, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @Nullable
            public final String getErrorDescription() {
                return this.errorDescription;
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
            public final String getOrderUUID() {
                return this.orderUUID;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @JvmOverloads
            public Failure(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                this(null, null, str, str2, str3, 3, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable String str3) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.orderUUID = str2;
                this.errorDescription = str3;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, str, str2, str3);
            }
        }

        public /* synthetic */ ParseOrder(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private ParseOrder(String str) {
            this.eventName = str;
        }

        public /* synthetic */ ParseOrder(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? i.ParseVnOrder.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$ParseOrderList;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$ParseOrderList$Failure;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ParseOrderList {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R)\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$ParseOrderList$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$ParseOrderList;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "", "ordersMissingData", "", "error", "<init>", "(Lhq/c;Lhq/e;Ljava/util/Map;Ljava/lang/Throwable;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/util/Map;", "getOrdersMissingData", "()Ljava/util/Map;", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends ParseOrderList {
            public static final int $stable = 8;

            @Nullable
            private final Throwable error;

            @NotNull
            private final e logType;

            @Nullable
            private final Map<String, String> ordersMissingData;

            @NotNull
            private final c state;

            @JvmOverloads
            public Failure() {
                this(null, null, null, null, 15, null);
            }

            @Nullable
            public final Throwable getError() {
                return this.error;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final Map<String, String> getOrdersMissingData() {
                return this.ordersMissingData;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar) {
                this(cVar, null, null, null, 14, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar) {
                this(cVar, eVar, null, null, 12, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable Map<String, String> map) {
                this(cVar, eVar, map, null, 8, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable Map<String, String> map, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str = null;
                super(str, 1, str);
                this.state = cVar;
                this.logType = eVar;
                this.ordersMissingData = map;
                this.error = th;
            }

            public /* synthetic */ Failure(c cVar, e eVar, Map map, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : th);
            }
        }

        public /* synthetic */ ParseOrderList(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private ParseOrderList(String str) {
            this.eventName = str;
        }

        public /* synthetic */ ParseOrderList(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? i.ParseVnOrderList.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$VnInitialization;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$VnInitialization$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$VnInitialization$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$VnInitialization$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class VnInitialization {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$VnInitialization$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$VnInitialization;", "Lhq/c;", "state", "Lhq/e;", "logType", "<init>", "(Lhq/c;Lhq/e;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends VnInitialization {
            public static final int $stable = 0;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin() {
                c cVar = null;
                this(cVar, cVar, 3, cVar);
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                e eVar = null;
                this(cVar, eVar, 2, eVar);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str = null;
                super(str, 1, str);
                this.state = cVar;
                this.logType = eVar;
            }

            public /* synthetic */ Begin(c cVar, e eVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$VnInitialization$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$VnInitialization;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "errorType", "", "error", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/Integer;Ljava/lang/Throwable;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/Integer;", "getErrorType", "()Ljava/lang/Integer;", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends VnInitialization {
            public static final int $stable = 8;

            @Nullable
            private final Throwable error;

            @Nullable
            private final Integer errorType;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable Integer num) {
                this(cVar, eVar, num, null, 8, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            @Nullable
            public final Throwable getError() {
                return this.error;
            }

            @Nullable
            public final Integer getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable Integer num) {
                this(cVar, null, num, null, 10, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @JvmOverloads
            public Failure(@Nullable Integer num) {
                this(null, null, num, null, 11, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable Integer num, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str = null;
                super(str, 1, str);
                this.state = cVar;
                this.logType = eVar;
                this.errorType = num;
                this.error = th;
            }

            public /* synthetic */ Failure(c cVar, e eVar, Integer num, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, num, (i & 8) != 0 ? null : th);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$VnInitialization$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$VnInitialization;", "Lhq/c;", "state", "Lhq/e;", "logType", "<init>", "(Lhq/c;Lhq/e;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends VnInitialization {
            public static final int $stable = 0;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success() {
                c cVar = null;
                this(cVar, cVar, 3, cVar);
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                e eVar = null;
                this(cVar, eVar, 2, eVar);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str = null;
                super(str, 1, str);
                this.state = cVar;
                this.logType = eVar;
            }

            public /* synthetic */ Success(c cVar, e eVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar);
            }
        }

        public /* synthetic */ VnInitialization(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private VnInitialization(String str) {
            this.eventName = str;
        }

        public /* synthetic */ VnInitialization(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? i.VnInitialization.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$WebSocket;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$WebSocket$Failure;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class WebSocket {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$WebSocket$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$WebSocket;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "initialized", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/Boolean;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/Boolean;", "getInitialized", "()Ljava/lang/Boolean;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends WebSocket {
            public static final int $stable = 0;

            @Nullable
            private final Boolean initialized;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable Boolean bool) {
                this(cVar, null, bool, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @Nullable
            public final Boolean getInitialized() {
                return this.initialized;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @JvmOverloads
            public Failure(@Nullable Boolean bool) {
                this(null, null, bool, 3, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable Boolean bool) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str = null;
                super(str, 1, str);
                this.state = cVar;
                this.logType = eVar;
                this.initialized = bool;
            }

            public /* synthetic */ Failure(c cVar, e eVar, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, bool);
            }
        }

        public /* synthetic */ WebSocket(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private WebSocket(String str) {
            this.eventName = str;
        }

        public /* synthetic */ WebSocket(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? i.Websocket.getEvent() : str, null);
        }
    }

    void parseOrder(@NotNull ParseOrder params);

    void parseOrderList(@NotNull ParseOrderList params);

    void vnInitialization(@NotNull VnInitialization params);

    void webSocket(@NotNull WebSocket params);
}

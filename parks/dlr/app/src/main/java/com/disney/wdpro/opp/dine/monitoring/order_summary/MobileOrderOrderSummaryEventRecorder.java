package com.disney.wdpro.opp.dine.monitoring.order_summary;

import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import hq.c;
import hq.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pq.g;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\bf\u0018\u0000 \u001d2\u00020\u0001:\n\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001dJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000fH&J\u001c\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder;", "", "paymentSheet", "", "params", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheet;", "login", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$Login;", "newAppSessionId", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$NewAppSessionId;", "reloadOrderTotal", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotal;", "authorizePayment", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$AuthorizePayment;", "submitOrder", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrder;", "inventorCheckHalfStack", "action", "", "facilityId", "PaymentSheet", "Login", "NewAppSessionId", "ReloadOrderTotal", "AuthorizePayment", "SubmitOrder", "PaymentSheetError", "ReloadOrderTotalReason", "SubmitOrderError", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderOrderSummaryEventRecorder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String ORDER_TOTAL_NULL_ERROR = "Order total null";

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$AuthorizePayment;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$AuthorizePayment$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$AuthorizePayment$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$AuthorizePayment$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class AuthorizePayment {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BI\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$AuthorizePayment$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$AuthorizePayment;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "", ServicesConstants.PAYMENT_TYPES, "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "Ljava/util/List;", "getPaymentTypes", "()Ljava/util/List;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends AuthorizePayment {
            public static final int $stable = 8;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final List<String> paymentTypes;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @Nullable List<String> list) {
                this(cVar, null, str, str2, bool, list, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final List<String> getPaymentTypes() {
                return this.paymentTypes;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull String str, @Nullable String str2, @Nullable Boolean bool, @Nullable List<String> list) {
                this(null, null, str, str2, bool, list, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @Nullable List<String> list) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
                this.paymentTypes = list;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, String str2, Boolean bool, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, bool, list);
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001B_\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001f\u0010\u001aR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b#\u0010\u001aR\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b$\u0010\u001a¨\u0006%"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$AuthorizePayment$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$AuthorizePayment;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", ServicesConstants.PAYMENT_TYPES, "", "error", "appErrorMessage", "stackTrace", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "getPaymentTypes", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "getAppErrorMessage", "getStackTrace", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends AuthorizePayment {
            public static final int $stable = 8;

            @Nullable
            private final String appErrorMessage;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;

            @Nullable
            private final Throwable error;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final String paymentTypes;

            @NotNull
            private final String stackTrace;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull String str3, @Nullable Throwable th, @Nullable String str4) {
                this(cVar, eVar, str, str2, bool, str3, th, str4, null, 256, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str3, ServicesConstants.PAYMENT_TYPES);
            }

            @Nullable
            public final String getAppErrorMessage() {
                return this.appErrorMessage;
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            @Nullable
            public final Throwable getError() {
                return this.error;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final String getPaymentTypes() {
                return this.paymentTypes;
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
            public Failure(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull String str3, @Nullable Throwable th, @Nullable String str4) {
                this(cVar, null, str, str2, bool, str3, th, str4, null, 258, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str3, ServicesConstants.PAYMENT_TYPES);
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull String str3, @Nullable Throwable th, @Nullable String str4) {
                this(null, null, str, str2, bool, str3, th, str4, null, 259, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str3, ServicesConstants.PAYMENT_TYPES);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull String str3, @Nullable Throwable th, @Nullable String str4, @NotNull String str5) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str3, ServicesConstants.PAYMENT_TYPES);
                Intrinsics.checkNotNullParameter(str5, "stackTrace");
                String str6 = null;
                super(str6, 1, str6);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
                this.paymentTypes = str3;
                this.error = th;
                this.appErrorMessage = str4;
                this.stackTrace = str5;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, String str2, Boolean bool, String str3, Throwable th, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, str, str2, bool, str3, th, str4, (i & 256) != 0 ? "" : str5);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$AuthorizePayment$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$AuthorizePayment;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", ServicesConstants.PAYMENT_TYPES, "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "getPaymentTypes", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends AuthorizePayment {
            public static final int $stable = 0;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final String paymentTypes;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull String str3) {
                this(cVar, null, str, str2, bool, str3, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str3, ServicesConstants.PAYMENT_TYPES);
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final String getPaymentTypes() {
                return this.paymentTypes;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull String str3) {
                this(null, null, str, str2, bool, str3, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str3, ServicesConstants.PAYMENT_TYPES);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull String str3) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str3, ServicesConstants.PAYMENT_TYPES);
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
                this.paymentTypes = str3;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, String str2, Boolean bool, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, bool, str3);
            }
        }

        public /* synthetic */ AuthorizePayment(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private AuthorizePayment(String str) {
            this.eventName = str;
        }

        public /* synthetic */ AuthorizePayment(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? g.AuthorizePayment.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$Companion;", "", "<init>", "()V", "ORDER_TOTAL_NULL_ERROR", "", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ORDER_TOTAL_NULL_ERROR = "Order total null";

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$Login;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$Login$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$Login$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$Login$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Login {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$Login$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$Login;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends Login {
            public static final int $stable = 0;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                this(cVar, null, str, str2, bool, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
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
            public Begin(@NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                this(null, null, str, str2, bool, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, bool);
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001BM\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$Login$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$Login;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "errorType", "", "error", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Throwable;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "getErrorType", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends Login {
            public static final int $stable = 8;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;

            @Nullable
            private final Throwable error;

            @NotNull
            private final String errorType;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @Nullable Throwable th) {
                this(cVar, eVar, str, str2, bool, null, th, 32, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            @Nullable
            public final Throwable getError() {
                return this.error;
            }

            @NotNull
            public final String getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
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
            public Failure(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @Nullable Throwable th) {
                this(cVar, null, str, str2, bool, null, th, 34, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @Nullable String str2, @Nullable Boolean bool, @Nullable Throwable th) {
                this(null, null, str, str2, bool, null, th, 35, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull String str3, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str3, "errorType");
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
                this.errorType = str3;
                this.error = th;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, String str2, Boolean bool, String str3, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, str, str2, bool, (i & 32) != 0 ? "Login" : str3, th);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$Login$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$Login;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends Login {
            public static final int $stable = 0;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                this(cVar, null, str, str2, bool, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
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
            public Success(@NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                this(null, null, str, str2, bool, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, bool);
            }
        }

        public /* synthetic */ Login(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private Login(String str) {
            this.eventName = str;
        }

        public /* synthetic */ Login(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? g.SecondaryLoginScreen.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$NewAppSessionId;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$NewAppSessionId$Begin;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class NewAppSessionId {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$NewAppSessionId$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$NewAppSessionId;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends NewAppSessionId {
            public static final int $stable = 0;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                this(cVar, null, str, str2, bool, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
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
            public Begin(@NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                this(null, null, str, str2, bool, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, bool);
            }
        }

        public /* synthetic */ NewAppSessionId(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private NewAppSessionId(String str) {
            this.eventName = str;
        }

        public /* synthetic */ NewAppSessionId(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? g.NewAPPSession.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheet;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheet$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheet$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheet$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PaymentSheet {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheet$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheet;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends PaymentSheet {
            public static final int $stable = 0;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                this(cVar, null, str, str2, bool, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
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
            public Begin(@NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                this(null, null, str, str2, bool, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, bool);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001BU\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b!\u0010\u0019R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0017\u001a\u0004\b\"\u0010\u0019¨\u0006#"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheet$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheet;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheetError;", "errorType", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "stackTrace", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheetError;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheetError;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheetError;", "getErrorDescription", "getStackTrace", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends PaymentSheet {
            public static final int $stable = 0;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;

            @Nullable
            private final String errorDescription;

            @NotNull
            private final PaymentSheetError errorType;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final String stackTrace;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull PaymentSheetError paymentSheetError, @Nullable String str3) {
                this(cVar, eVar, str, str2, bool, paymentSheetError, str3, null, 128, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(paymentSheetError, "errorType");
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            @Nullable
            public final String getErrorDescription() {
                return this.errorDescription;
            }

            @NotNull
            public final PaymentSheetError getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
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
            public Failure(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull PaymentSheetError paymentSheetError, @Nullable String str3) {
                this(cVar, null, str, str2, bool, paymentSheetError, str3, null, 130, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(paymentSheetError, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull PaymentSheetError paymentSheetError, @Nullable String str3) {
                this(null, null, str, str2, bool, paymentSheetError, str3, null, 131, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(paymentSheetError, "errorType");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull PaymentSheetError paymentSheetError, @Nullable String str3, @NotNull String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(paymentSheetError, "errorType");
                Intrinsics.checkNotNullParameter(str4, "stackTrace");
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
                this.errorType = paymentSheetError;
                this.errorDescription = str3;
                this.stackTrace = str4;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, String str2, Boolean bool, PaymentSheetError paymentSheetError, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, str, str2, bool, paymentSheetError, str3, (i & 128) != 0 ? "" : str4);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheet$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheet;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "disneyVisaDiscountApplied", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "Z", "getDisneyVisaDiscountApplied", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends PaymentSheet {
            public static final int $stable = 0;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;
            private final boolean disneyVisaDiscountApplied;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, boolean z) {
                this(cVar, null, str, str2, bool, z, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            public final boolean getDisneyVisaDiscountApplied() {
                return this.disneyVisaDiscountApplied;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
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
            public Success(@NotNull String str, @Nullable String str2, @Nullable Boolean bool, boolean z) {
                this(null, null, str, str2, bool, z, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, boolean z) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
                this.disneyVisaDiscountApplied = z;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, String str2, Boolean bool, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, bool, z);
            }
        }

        public /* synthetic */ PaymentSheet(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private PaymentSheet(String str) {
            this.eventName = str;
        }

        public /* synthetic */ PaymentSheet(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? g.PaymentSheet.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheetError;", "", "<init>", "(Ljava/lang/String;I)V", "Forbidden", "Generic", "MissingHighTrust", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PaymentSheetError {
        Forbidden,
        Generic,
        MissingHighTrust;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<PaymentSheetError> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotal;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotal$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotal$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotal$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ReloadOrderTotal {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotal$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotal;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotalReason;", "reason", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotalReason;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotalReason;", "getReason", "()Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotalReason;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends ReloadOrderTotal {
            public static final int $stable = 0;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final ReloadOrderTotalReason reason;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull ReloadOrderTotalReason reloadOrderTotalReason) {
                this(cVar, null, str, str2, bool, reloadOrderTotalReason, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(reloadOrderTotalReason, "reason");
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final ReloadOrderTotalReason getReason() {
                return this.reason;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull ReloadOrderTotalReason reloadOrderTotalReason) {
                this(null, null, str, str2, bool, reloadOrderTotalReason, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(reloadOrderTotalReason, "reason");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull ReloadOrderTotalReason reloadOrderTotalReason) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(reloadOrderTotalReason, "reason");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
                this.reason = reloadOrderTotalReason;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, String str2, Boolean bool, ReloadOrderTotalReason reloadOrderTotalReason, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, bool, reloadOrderTotalReason);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001B]\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b&\u0010\u001bR\u0017\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b'\u0010\u001b¨\u0006("}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotal$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotal;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotalReason;", "reason", "", "errorCode", "errorMessage", "stackTrace", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotalReason;ILjava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotalReason;", "getReason", "()Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotalReason;", "I", "getErrorCode", "()I", "getErrorMessage", "getStackTrace", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends ReloadOrderTotal {
            public static final int $stable = 0;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;
            private final int errorCode;

            @Nullable
            private final String errorMessage;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final ReloadOrderTotalReason reason;

            @NotNull
            private final String stackTrace;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull ReloadOrderTotalReason reloadOrderTotalReason, int i, @Nullable String str3) {
                this(cVar, eVar, str, str2, bool, reloadOrderTotalReason, i, str3, null, 256, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(reloadOrderTotalReason, "reason");
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            public final int getErrorCode() {
                return this.errorCode;
            }

            @Nullable
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final ReloadOrderTotalReason getReason() {
                return this.reason;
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
            public Failure(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull ReloadOrderTotalReason reloadOrderTotalReason, int i, @Nullable String str3) {
                this(cVar, null, str, str2, bool, reloadOrderTotalReason, i, str3, null, 258, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(reloadOrderTotalReason, "reason");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull ReloadOrderTotalReason reloadOrderTotalReason, int i, @Nullable String str3) {
                this(null, null, str, str2, bool, reloadOrderTotalReason, i, str3, null, 259, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(reloadOrderTotalReason, "reason");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull ReloadOrderTotalReason reloadOrderTotalReason, int i, @Nullable String str3, @NotNull String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(reloadOrderTotalReason, "reason");
                Intrinsics.checkNotNullParameter(str4, "stackTrace");
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
                this.reason = reloadOrderTotalReason;
                this.errorCode = i;
                this.errorMessage = str3;
                this.stackTrace = str4;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, String str2, Boolean bool, ReloadOrderTotalReason reloadOrderTotalReason, int i, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? c.Failure : cVar, (i2 & 2) != 0 ? e.ERROR : eVar, str, str2, bool, reloadOrderTotalReason, i, str3, (i2 & 256) != 0 ? "" : str4);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotal$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotal;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotalReason;", "reason", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotalReason;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotalReason;", "getReason", "()Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotalReason;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends ReloadOrderTotal {
            public static final int $stable = 0;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final ReloadOrderTotalReason reason;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull ReloadOrderTotalReason reloadOrderTotalReason) {
                this(cVar, null, str, str2, bool, reloadOrderTotalReason, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(reloadOrderTotalReason, "reason");
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final ReloadOrderTotalReason getReason() {
                return this.reason;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull ReloadOrderTotalReason reloadOrderTotalReason) {
                this(null, null, str, str2, bool, reloadOrderTotalReason, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(reloadOrderTotalReason, "reason");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull ReloadOrderTotalReason reloadOrderTotalReason) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(reloadOrderTotalReason, "reason");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
                this.reason = reloadOrderTotalReason;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, String str2, Boolean bool, ReloadOrderTotalReason reloadOrderTotalReason, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, bool, reloadOrderTotalReason);
            }
        }

        public /* synthetic */ ReloadOrderTotal(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private ReloadOrderTotal(String str) {
            this.eventName = str;
        }

        public /* synthetic */ ReloadOrderTotal(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? g.ReloadOrderTotal.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotalReason;", "", "<init>", "(Ljava/lang/String;I)V", "EnterPromoCode", "SelectedPromotion", "ApplyPromoCode", "PaymentTypeChanged", "RetryPaymentSheetInitialization", OrionExperienceAnalyticsConstants.VALUE_PAGE_VARIANT_UNKNOWN, "RestoreProcess", "InventoryCheck", "PostSubmitInventoryRecovery", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ReloadOrderTotalReason {
        EnterPromoCode,
        SelectedPromotion,
        ApplyPromoCode,
        PaymentTypeChanged,
        RetryPaymentSheetInitialization,
        Unknown,
        RestoreProcess,
        InventoryCheck,
        PostSubmitInventoryRecovery;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ReloadOrderTotalReason> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrder;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrder$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrder$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrder$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class SubmitOrder {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrder$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrder;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends SubmitOrder {
            public static final int $stable = 0;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                this(cVar, null, str, str2, bool, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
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
            public Begin(@NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                this(null, null, str, str2, bool, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, bool);
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B_\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b#\u0010\u001bR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b'\u0010\u001b¨\u0006("}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrder$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrder;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrderError;", "errorType", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "", "errorCode", "stackTrace", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrderError;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrderError;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrderError;", "getErrorDescription", "Ljava/lang/Integer;", "getErrorCode", "()Ljava/lang/Integer;", "getStackTrace", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends SubmitOrder {
            public static final int $stable = 0;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;

            @Nullable
            private final Integer errorCode;

            @Nullable
            private final String errorDescription;

            @NotNull
            private final SubmitOrderError errorType;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final String stackTrace;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull SubmitOrderError submitOrderError, @Nullable String str3, @Nullable Integer num) {
                this(cVar, eVar, str, str2, bool, submitOrderError, str3, num, null, 256, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(submitOrderError, "errorType");
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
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
            public final SubmitOrderError getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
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
            public Failure(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull SubmitOrderError submitOrderError, @Nullable String str3, @Nullable Integer num) {
                this(cVar, null, str, str2, bool, submitOrderError, str3, num, null, 258, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(submitOrderError, "errorType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull SubmitOrderError submitOrderError, @Nullable String str3, @Nullable Integer num) {
                this(null, null, str, str2, bool, submitOrderError, str3, num, null, 259, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(submitOrderError, "errorType");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull SubmitOrderError submitOrderError, @Nullable String str3, @Nullable Integer num, @NotNull String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(submitOrderError, "errorType");
                Intrinsics.checkNotNullParameter(str4, "stackTrace");
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
                this.errorType = submitOrderError;
                this.errorDescription = str3;
                this.errorCode = num;
                this.stackTrace = str4;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, String str2, Boolean bool, SubmitOrderError submitOrderError, String str3, Integer num, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, str, str2, bool, submitOrderError, str3, num, (i & 256) != 0 ? "" : str4);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrder$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrder;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "orderUUID", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getAppSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "getOrderUUID", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends SubmitOrder {
            public static final int $stable = 0;

            @Nullable
            private final String appSessionId;

            @Nullable
            private final Boolean dinePlanOnly;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final String orderUUID;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull String str3) {
                this(cVar, null, str, str2, bool, str3, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str3, "orderUUID");
            }

            @Nullable
            public final String getAppSessionId() {
                return this.appSessionId;
            }

            @Nullable
            public final Boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final String getOrderUUID() {
                return this.orderUUID;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull String str3) {
                this(null, null, str, str2, bool, str3, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str3, "orderUUID");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull String str3) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str3, "orderUUID");
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.appSessionId = str2;
                this.dinePlanOnly = bool;
                this.orderUUID = str3;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, String str2, Boolean bool, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, bool, str3);
            }
        }

        public /* synthetic */ SubmitOrder(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private SubmitOrder(String str) {
            this.eventName = str;
        }

        public /* synthetic */ SubmitOrder(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? g.SubmitOrder.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrderError;", "", "<init>", "(Ljava/lang/String;I)V", "Timeout", "ServerDown", "MaxOrdersReached", "InsufficientCoupons", "CouponReversal", "DuplicateOrderAndCouponReversal", "DuplicatedOrder", "RecentOrder", "RestaurantClosed", "PaymentNotAuthorized", "ArrivalWindowConsumedWithError", "InventoryRecovery", "SubmitOrderError", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum SubmitOrderError {
        Timeout,
        ServerDown,
        MaxOrdersReached,
        InsufficientCoupons,
        CouponReversal,
        DuplicateOrderAndCouponReversal,
        DuplicatedOrder,
        RecentOrder,
        RestaurantClosed,
        PaymentNotAuthorized,
        ArrivalWindowConsumedWithError,
        InventoryRecovery,
        SubmitOrderError;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<SubmitOrderError> getEntries() {
            return $ENTRIES;
        }
    }

    void authorizePayment(@NotNull AuthorizePayment params);

    void inventorCheckHalfStack(@Nullable String action, @Nullable String facilityId);

    void login(@NotNull Login params);

    void newAppSessionId(@NotNull NewAppSessionId params);

    void paymentSheet(@NotNull PaymentSheet params);

    void reloadOrderTotal(@NotNull ReloadOrderTotal params);

    void submitOrder(@NotNull SubmitOrder params);
}

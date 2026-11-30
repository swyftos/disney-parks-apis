package com.disney.wdpro.opp.dine.monitoring.cart;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.common.DinePlanStatus;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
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

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bf\u0018\u00002\u00020\u0001:\b\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001dJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0011H&J\u001c\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder;", "", "orderTotal", "", "params", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$OrderTotalParams;", "fetchProfile", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$FetchProfileParams;", "upsell", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Upsell;", "login", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Login;", "applicability", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Applicability;", "DDPBalance", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$DDPBalanceParams;", "cloneAndAddProduct", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$CloneAndAddProductToCartParams;", "inventorCheckHalfStack", "action", "", "facilityId", "OrderTotalParams", "FetchProfileParams", "Upsell", "Login", "Applicability", "DDPBalanceParams", "CloneAndAddProductToCartParams", "ErrorType", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderCartEventRecorder {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Applicability;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Applicability$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Applicability$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Applicability$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Applicability {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\t\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Applicability$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Applicability;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "", "isCustomEvent", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Z)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "Z", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends Applicability {
            public static final int $stable = 0;

            @Nullable
            private final String facilityId;
            private final boolean isCustomEvent;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @Nullable String str, boolean z) {
                this(cVar, null, str, z, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @Nullable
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

            /* JADX INFO: renamed from: isCustomEvent, reason: from getter */
            public final boolean getIsCustomEvent() {
                return this.isCustomEvent;
            }

            @JvmOverloads
            public Begin(@Nullable String str, boolean z) {
                this(null, null, str, z, 3, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str, boolean z) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str2 = null;
                super(str2, 1, str2);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.isCustomEvent = z;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, z);
            }
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Applicability$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Applicability;", "facilityId", "", "error", "", "isCustomEvent", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;Z)V", "getFacilityId", "()Ljava/lang/String;", "getError", "()Ljava/lang/Throwable;", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends Applicability {
            public static final int $stable = 8;

            @Nullable
            private final Throwable error;

            @Nullable
            private final String facilityId;
            private final boolean isCustomEvent;

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@Nullable String str, @Nullable Throwable th, boolean z) {
                String str2 = null;
                super(str2, 1, str2);
                this.facilityId = str;
                this.error = th;
                this.isCustomEvent = z;
            }

            @Nullable
            public final Throwable getError() {
                return this.error;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            /* JADX INFO: renamed from: isCustomEvent, reason: from getter */
            public final boolean getIsCustomEvent() {
                return this.isCustomEvent;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Applicability$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Applicability;", "facilityId", "", "isCustomEvent", "", "<init>", "(Ljava/lang/String;Z)V", "getFacilityId", "()Ljava/lang/String;", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends Applicability {
            public static final int $stable = 0;

            @Nullable
            private final String facilityId;
            private final boolean isCustomEvent;

            /* JADX WARN: Illegal instructions before constructor call */
            public Success(@Nullable String str, boolean z) {
                String str2 = null;
                super(str2, 1, str2);
                this.facilityId = str;
                this.isCustomEvent = z;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            /* JADX INFO: renamed from: isCustomEvent, reason: from getter */
            public final boolean getIsCustomEvent() {
                return this.isCustomEvent;
            }
        }

        public /* synthetic */ Applicability(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private Applicability(String str) {
            this.eventName = str;
        }

        public /* synthetic */ Applicability(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? pq.a.Applicability.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$CloneAndAddProductToCartParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$CloneAndAddProductToCartParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$CloneAndAddProductToCartParams$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class CloneAndAddProductToCartParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001BY\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b!\u0010\u001aR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$CloneAndAddProductToCartParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$CloneAndAddProductToCartParams;", "Lhq/e;", "logType", "Lhq/c;", "state", "", "facilityId", "facilityName", "productId", OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME, "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "errorType", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "", "throwable", "<init>", "(Lhq/e;Lhq/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;Ljava/lang/String;Ljava/lang/Throwable;)V", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getFacilityName", "getProductId", "getProductName", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "getErrorDescription", "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends CloneAndAddProductToCartParams {
            public static final int $stable = 8;

            @NotNull
            private final String errorDescription;

            @NotNull
            private final ErrorType errorType;

            @NotNull
            private final String facilityId;

            @NotNull
            private final String facilityName;

            @NotNull
            private final e logType;

            @NotNull
            private final String productId;

            @NotNull
            private final String productName;

            @NotNull
            private final c state;

            @Nullable
            private final Throwable throwable;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull e eVar, @NotNull c cVar, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable Throwable th) {
                this(eVar, cVar, str, str2, str3, str4, null, str5, th, 64, null);
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, "facilityName");
                Intrinsics.checkNotNullParameter(str3, "productId");
                Intrinsics.checkNotNullParameter(str4, OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME);
                Intrinsics.checkNotNullParameter(str5, OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION);
            }

            @NotNull
            public final String getErrorDescription() {
                return this.errorDescription;
            }

            @NotNull
            public final ErrorType getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final String getFacilityName() {
                return this.facilityName;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final String getProductId() {
                return this.productId;
            }

            @NotNull
            public final String getProductName() {
                return this.productName;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @Nullable
            public final Throwable getThrowable() {
                return this.throwable;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull e eVar, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable Throwable th) {
                this(eVar, null, str, str2, str3, str4, null, str5, th, 66, null);
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, "facilityName");
                Intrinsics.checkNotNullParameter(str3, "productId");
                Intrinsics.checkNotNullParameter(str4, OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME);
                Intrinsics.checkNotNullParameter(str5, OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION);
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable Throwable th) {
                this(null, null, str, str2, str3, str4, null, str5, th, 67, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, "facilityName");
                Intrinsics.checkNotNullParameter(str3, "productId");
                Intrinsics.checkNotNullParameter(str4, OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME);
                Intrinsics.checkNotNullParameter(str5, OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull e eVar, @NotNull c cVar, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ErrorType errorType, @NotNull String str5, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, "facilityName");
                Intrinsics.checkNotNullParameter(str3, "productId");
                Intrinsics.checkNotNullParameter(str4, OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME);
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Intrinsics.checkNotNullParameter(str5, OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION);
                String str6 = null;
                super(str6, 1, str6);
                this.logType = eVar;
                this.state = cVar;
                this.facilityId = str;
                this.facilityName = str2;
                this.productId = str3;
                this.productName = str4;
                this.errorType = errorType;
                this.errorDescription = str5;
                this.throwable = th;
            }

            public /* synthetic */ Failure(e eVar, c cVar, String str, String str2, String str3, String str4, ErrorType errorType, String str5, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? e.ERROR : eVar, (i & 2) != 0 ? c.Failure : cVar, str, str2, str3, str4, (i & 64) != 0 ? ErrorType.CloneAndAddProduct : errorType, str5, th);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$CloneAndAddProductToCartParams$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$CloneAndAddProductToCartParams;", "Lhq/e;", "logType", "Lhq/c;", "state", "", "facilityId", "<init>", "(Lhq/e;Lhq/c;Ljava/lang/String;)V", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends CloneAndAddProductToCartParams {
            public static final int $stable = 0;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull e eVar, @NotNull String str) {
                this(eVar, null, str, 2, null);
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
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
            public Success(@NotNull String str) {
                this(null, null, str, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull e eVar, @NotNull c cVar, @NotNull String str) {
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                String str2 = null;
                super(str2, 1, str2);
                this.logType = eVar;
                this.state = cVar;
                this.facilityId = str;
            }

            public /* synthetic */ Success(e eVar, c cVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? e.INFO : eVar, (i & 2) != 0 ? c.Success : cVar, str);
            }
        }

        public /* synthetic */ CloneAndAddProductToCartParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private CloneAndAddProductToCartParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ CloneAndAddProductToCartParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? pq.a.CloneAndAddProduct.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$DDPBalanceParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$DDPBalanceParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$DDPBalanceParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$DDPBalanceParams$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class DDPBalanceParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$DDPBalanceParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$DDPBalanceParams;", "Lhq/e;", "logType", "Lhq/c;", "state", "", ServicesConstants.OFFER_ID, "facilityId", "<init>", "(Lhq/e;Lhq/c;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Ljava/lang/String;", "getOfferId", "()Ljava/lang/String;", "getFacilityId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends DDPBalanceParams {
            public static final int $stable = 0;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final String offerId;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull e eVar, @Nullable String str, @Nullable String str2) {
                this(eVar, null, str, str2, 2, null);
                Intrinsics.checkNotNullParameter(eVar, "logType");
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
            public final String getOfferId() {
                return this.offerId;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @JvmOverloads
            public Begin(@Nullable String str, @Nullable String str2) {
                this(null, null, str, str2, 3, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull e eVar, @NotNull c cVar, @Nullable String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str3 = null;
                super(str3, 1, str3);
                this.logType = eVar;
                this.state = cVar;
                this.offerId = str;
                this.facilityId = str2;
            }

            public /* synthetic */ Begin(e eVar, c cVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? e.INFO : eVar, (i & 2) != 0 ? c.Begin : cVar, str, str2);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001BM\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$DDPBalanceParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$DDPBalanceParams;", "Lhq/e;", "logType", "Lhq/c;", "state", "", ServicesConstants.OFFER_ID, "facilityId", "Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "dinePlanStatus", "", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "errorType", "<init>", "(Lhq/e;Lhq/c;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;Ljava/lang/Throwable;Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;)V", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Ljava/lang/String;", "getOfferId", "()Ljava/lang/String;", "getFacilityId", "Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "getDinePlanStatus", "()Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "Ljava/lang/Throwable;", "getErrorDescription", "()Ljava/lang/Throwable;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends DDPBalanceParams {
            public static final int $stable = 8;

            @Nullable
            private final DinePlanStatus dinePlanStatus;

            @Nullable
            private final Throwable errorDescription;

            @NotNull
            private final ErrorType errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final String offerId;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable DinePlanStatus dinePlanStatus, @Nullable Throwable th, @NotNull ErrorType errorType) {
                this(eVar, null, str, str2, dinePlanStatus, th, errorType, 2, null);
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
            }

            @Nullable
            public final DinePlanStatus getDinePlanStatus() {
                return this.dinePlanStatus;
            }

            @Nullable
            public final Throwable getErrorDescription() {
                return this.errorDescription;
            }

            @NotNull
            public final ErrorType getErrorType() {
                return this.errorType;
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
            public final String getOfferId() {
                return this.offerId;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@Nullable String str, @Nullable String str2, @Nullable DinePlanStatus dinePlanStatus, @Nullable Throwable th, @NotNull ErrorType errorType) {
                this(null, null, str, str2, dinePlanStatus, th, errorType, 3, null);
                Intrinsics.checkNotNullParameter(errorType, "errorType");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull e eVar, @NotNull c cVar, @Nullable String str, @Nullable String str2, @Nullable DinePlanStatus dinePlanStatus, @Nullable Throwable th, @NotNull ErrorType errorType) {
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                String str3 = null;
                super(str3, 1, str3);
                this.logType = eVar;
                this.state = cVar;
                this.offerId = str;
                this.facilityId = str2;
                this.dinePlanStatus = dinePlanStatus;
                this.errorDescription = th;
                this.errorType = errorType;
            }

            public /* synthetic */ Failure(e eVar, c cVar, String str, String str2, DinePlanStatus dinePlanStatus, Throwable th, ErrorType errorType, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? e.ERROR : eVar, (i & 2) != 0 ? c.Failure : cVar, str, str2, dinePlanStatus, th, errorType);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$DDPBalanceParams$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$DDPBalanceParams;", "Lhq/e;", "logType", "Lhq/c;", "state", "", ServicesConstants.OFFER_ID, "facilityId", "Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "dinePlanStatus", "<init>", "(Lhq/e;Lhq/c;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;)V", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Ljava/lang/String;", "getOfferId", "()Ljava/lang/String;", "getFacilityId", "Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "getDinePlanStatus", "()Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends DDPBalanceParams {
            public static final int $stable = 8;

            @Nullable
            private final DinePlanStatus dinePlanStatus;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final String offerId;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable DinePlanStatus dinePlanStatus) {
                this(eVar, null, str, str2, dinePlanStatus, 2, null);
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            @Nullable
            public final DinePlanStatus getDinePlanStatus() {
                return this.dinePlanStatus;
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
            public final String getOfferId() {
                return this.offerId;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @JvmOverloads
            public Success(@Nullable String str, @Nullable String str2, @Nullable DinePlanStatus dinePlanStatus) {
                this(null, null, str, str2, dinePlanStatus, 3, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull e eVar, @NotNull c cVar, @Nullable String str, @Nullable String str2, @Nullable DinePlanStatus dinePlanStatus) {
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str3 = null;
                super(str3, 1, str3);
                this.logType = eVar;
                this.state = cVar;
                this.offerId = str;
                this.facilityId = str2;
                this.dinePlanStatus = dinePlanStatus;
            }

            public /* synthetic */ Success(e eVar, c cVar, String str, String str2, DinePlanStatus dinePlanStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? e.INFO : eVar, (i & 2) != 0 ? c.Success : cVar, str, str2, dinePlanStatus);
            }
        }

        public /* synthetic */ DDPBalanceParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private DDPBalanceParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ DDPBalanceParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? pq.a.DDPBalance.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Services", "Profile", "Login", "DDPBalance", "CloneAndAddProduct", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ErrorType {
        Services("Services"),
        Profile("Profile"),
        Login("Login"),
        DDPBalance("DDPBalance"),
        CloneAndAddProduct("CloneAndAddProduct");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        ErrorType(String str) {
        }

        @NotNull
        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$FetchProfileParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$FetchProfileParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$FetchProfileParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$FetchProfileParams$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class FetchProfileParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$FetchProfileParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$FetchProfileParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends FetchProfileParams {
            public static final int $stable = 0;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull String str) {
                this(cVar, null, str, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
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
            public Begin(@NotNull String str) {
                this(null, null, str, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @NotNull String str) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                String str2 = null;
                super(str2, 1, str2);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str);
            }
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$FetchProfileParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$FetchProfileParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "errorType", "", "error", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;Ljava/lang/Throwable;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends FetchProfileParams {
            public static final int $stable = 8;

            @Nullable
            private final Throwable error;

            @NotNull
            private final ErrorType errorType;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable Throwable th) {
                this(cVar, eVar, str, null, th, 8, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            @Nullable
            public final Throwable getError() {
                return this.error;
            }

            @NotNull
            public final ErrorType getErrorType() {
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
            public Failure(@NotNull c cVar, @NotNull String str, @Nullable Throwable th) {
                this(cVar, null, str, null, th, 10, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @Nullable Throwable th) {
                this(null, null, str, null, th, 11, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @NotNull ErrorType errorType, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                String str2 = null;
                super(str2, 1, str2);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.errorType = errorType;
                this.error = th;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, ErrorType errorType, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, str, (i & 8) != 0 ? ErrorType.Profile : errorType, th);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$FetchProfileParams$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$FetchProfileParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends FetchProfileParams {
            public static final int $stable = 0;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull String str) {
                this(cVar, null, str, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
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
            public Success(@NotNull String str) {
                this(null, null, str, 3, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @NotNull String str) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                String str2 = null;
                super(str2, 1, str2);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str);
            }
        }

        public /* synthetic */ FetchProfileParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private FetchProfileParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ FetchProfileParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? pq.a.FetchProfile.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Login;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Login$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Login$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Login {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Login$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Login;", "errorType", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "facilityId", "", "error", "", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;Ljava/lang/String;Ljava/lang/Throwable;)V", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "getFacilityId", "()Ljava/lang/String;", "getError", "()Ljava/lang/Throwable;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends Login {
            public static final int $stable = 8;

            @Nullable
            private final Throwable error;

            @NotNull
            private final ErrorType errorType;

            @NotNull
            private final String facilityId;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @Nullable Throwable th) {
                this(null, str, th, 1, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            @Nullable
            public final Throwable getError() {
                return this.error;
            }

            @NotNull
            public final ErrorType getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull ErrorType errorType, @NotNull String str, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                String str2 = null;
                super(str2, 1, str2);
                this.errorType = errorType;
                this.facilityId = str;
                this.error = th;
            }

            public /* synthetic */ Failure(ErrorType errorType, String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? ErrorType.Login : errorType, str, th);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Login$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Login;", "facilityId", "", "<init>", "(Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends Login {
            public static final int $stable = 0;

            @NotNull
            private final String facilityId;

            /* JADX WARN: Illegal instructions before constructor call */
            public Success(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "facilityId");
                String str2 = null;
                super(str2, 1, str2);
                this.facilityId = str;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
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
            this((i & 1) != 0 ? pq.a.Login.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$OrderTotalParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$OrderTotalParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$OrderTotalParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$OrderTotalParams$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrderTotalParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$OrderTotalParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$OrderTotalParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "products", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getProducts", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends OrderTotalParams {
            public static final int $stable = 0;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final String products;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @NotNull String str) {
                this(cVar, eVar, str, null, 8, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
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
            public final String getProducts() {
                return this.products;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull String str) {
                this(cVar, null, str, null, 10, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull String str) {
                this(null, null, str, null, 11, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.products = str2;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, (i & 8) != 0 ? null : str2);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b \u0010\u0018¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$OrderTotalParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$OrderTotalParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "errorType", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "", "throwable", "errorCode", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$ErrorType;", "getErrorDescription", "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;", "getErrorCode", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends OrderTotalParams {
            public static final int $stable = 8;

            @Nullable
            private final String errorCode;

            @Nullable
            private final String errorDescription;

            @NotNull
            private final ErrorType errorType;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            @Nullable
            private final Throwable throwable;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @NotNull ErrorType errorType, @Nullable String str2, @Nullable Throwable th) {
                this(cVar, eVar, str, errorType, str2, th, null, 64, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
            }

            @Nullable
            public final String getErrorCode() {
                return this.errorCode;
            }

            @Nullable
            public final String getErrorDescription() {
                return this.errorDescription;
            }

            @NotNull
            public final ErrorType getErrorType() {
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

            @Nullable
            public final Throwable getThrowable() {
                return this.throwable;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @Nullable String str2, @Nullable Throwable th) {
                this(cVar, eVar, str, null, str2, th, null, 72, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull String str, @Nullable String str2, @Nullable Throwable th) {
                this(cVar, null, str, null, str2, th, null, 74, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @Nullable String str2, @Nullable Throwable th) {
                this(null, null, str, null, str2, th, null, 75, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull String str, @NotNull ErrorType errorType, @Nullable String str2, @Nullable Throwable th, @Nullable String str3) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.errorType = errorType;
                this.errorDescription = str2;
                this.throwable = th;
                this.errorCode = str3;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, ErrorType errorType, String str2, Throwable th, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, str, (i & 8) != 0 ? ErrorType.Services : errorType, str2, th, (i & 64) != 0 ? null : str3);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$OrderTotalParams$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$OrderTotalParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", "sessionId", "", "dinePlanOnly", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getSessionId", "Ljava/lang/Boolean;", "getDinePlanOnly", "()Ljava/lang/Boolean;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends OrderTotalParams {
            public static final int $stable = 0;

            @Nullable
            private final Boolean dinePlanOnly;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final String sessionId;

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
            public final String getSessionId() {
                return this.sessionId;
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
                this.sessionId = str2;
                this.dinePlanOnly = bool;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, bool);
            }
        }

        public /* synthetic */ OrderTotalParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private OrderTotalParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ OrderTotalParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? pq.a.OrderTotal.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0013\b\u0005\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Upsell;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Failure", "Success", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Upsell$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Upsell$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Upsell {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Upsell$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Upsell;", "facilityId", "", "error", "", "dinePlanOnly", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;Z)V", "getFacilityId", "()Ljava/lang/String;", "getError", "()Ljava/lang/Throwable;", "getDinePlanOnly", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends Upsell {
            public static final int $stable = 8;
            private final boolean dinePlanOnly;

            @Nullable
            private final Throwable error;

            @NotNull
            private final String facilityId;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @Nullable Throwable th) {
                this(str, th, false, 4, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            public final boolean getDinePlanOnly() {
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

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull String str, @Nullable Throwable th, boolean z) {
                Intrinsics.checkNotNullParameter(str, "facilityId");
                String str2 = null;
                super(str2, 1, str2);
                this.facilityId = str;
                this.error = th;
                this.dinePlanOnly = z;
            }

            public /* synthetic */ Failure(String str, Throwable th, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, th, (i & 4) != 0 ? false : z);
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Upsell$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Upsell;", "facilityId", "", OrionDeepLinkConstants.ID_KEY, "dinePlanOnly", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getFacilityId", "()Ljava/lang/String;", "getId", "getDinePlanOnly", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends Upsell {
            public static final int $stable = 0;
            private final boolean dinePlanOnly;

            @NotNull
            private final String facilityId;

            @NotNull
            private final String id;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull String str, @NotNull String str2) {
                this(str, str2, false, 4, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, OrionDeepLinkConstants.ID_KEY);
            }

            public final boolean getDinePlanOnly() {
                return this.dinePlanOnly;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final String getId() {
                return this.id;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull String str, @NotNull String str2, boolean z) {
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, OrionDeepLinkConstants.ID_KEY);
                String str3 = null;
                super(str3, 1, str3);
                this.facilityId = str;
                this.id = str2;
                this.dinePlanOnly = z;
            }

            public /* synthetic */ Success(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? false : z);
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        private Upsell() {
            String str = null;
            this(str, 1, str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        public /* synthetic */ Upsell(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        public /* synthetic */ Upsell(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmOverloads
        private Upsell(String str) {
            this.eventName = str;
        }

        public /* synthetic */ Upsell(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? pq.a.Upsell.getEvent() : str, null);
        }
    }

    void DDPBalance(@NotNull DDPBalanceParams params);

    void applicability(@NotNull Applicability params);

    void cloneAndAddProduct(@NotNull CloneAndAddProductToCartParams params);

    void fetchProfile(@NotNull FetchProfileParams params);

    void inventorCheckHalfStack(@Nullable String action, @Nullable String facilityId);

    void login(@NotNull Login params);

    void orderTotal(@NotNull OrderTotalParams params);

    void upsell(@NotNull Upsell params);
}

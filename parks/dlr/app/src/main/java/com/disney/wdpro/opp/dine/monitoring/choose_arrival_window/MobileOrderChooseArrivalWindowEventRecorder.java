package com.disney.wdpro.opp.dine.monitoring.choose_arrival_window;

import com.disney.wdpro.opp.dine.common.DinePlanStatus;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.monitoring.utils.LoadMenuErrorType;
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
import pq.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0005\f\r\u000e\u000f\u0010J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder;", "", "initialization", "", "params", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$InitializationParams;", "geolocationValidation", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$GeolocationValidationParams;", "freezeOffer", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferParams;", "loadMenu", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$LoadMenuParams;", "InitializationParams", "GeolocationValidationParams", "FreezeOfferParams", "LoadMenuParams", "FreezeOfferError", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderChooseArrivalWindowEventRecorder {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferError;", "", "error", "", "description", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getDescription", "MaxOrders", "Services", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum FreezeOfferError {
        MaxOrders("maxOrders", "Max orders limit reached"),
        Services("service", null, 2, null);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @Nullable
        private final String description;

        @NotNull
        private final String error;

        FreezeOfferError(String str, String str2) {
            this.error = str;
            this.description = str2;
        }

        @NotNull
        public static EnumEntries<FreezeOfferError> getEntries() {
            return $ENTRIES;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getError() {
            return this.error;
        }

        /* synthetic */ FreezeOfferError(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferParams$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class FreezeOfferParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferParams;", "Lhq/e;", "logType", "Lhq/c;", "state", "", "facilityId", ServicesConstants.OFFER_ID, "<init>", "(Lhq/e;Lhq/c;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOfferId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends FreezeOfferParams {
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
                this.facilityId = str;
                this.offerId = str2;
            }

            public /* synthetic */ Begin(e eVar, c cVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? e.INFO : eVar, (i & 2) != 0 ? c.Begin : cVar, str, str2);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferParams;", "Lhq/e;", "logType", "Lhq/c;", "state", "", "facilityId", ServicesConstants.OFFER_ID, "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferError;", "errorType", "", "throwable", "<init>", "(Lhq/e;Lhq/c;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferError;Ljava/lang/Throwable;)V", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOfferId", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferError;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferError;", "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends FreezeOfferParams {
            public static final int $stable = 8;

            @Nullable
            private final FreezeOfferError errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final String offerId;

            @NotNull
            private final c state;

            @Nullable
            private final Throwable throwable;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable FreezeOfferError freezeOfferError, @Nullable Throwable th) {
                this(eVar, null, str, str2, freezeOfferError, th, 2, null);
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            @Nullable
            public final FreezeOfferError getErrorType() {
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

            @Nullable
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @JvmOverloads
            public Failure(@Nullable String str, @Nullable String str2, @Nullable FreezeOfferError freezeOfferError, @Nullable Throwable th) {
                this(null, null, str, str2, freezeOfferError, th, 3, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull e eVar, @NotNull c cVar, @Nullable String str, @Nullable String str2, @Nullable FreezeOfferError freezeOfferError, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str3 = null;
                super(str3, 1, str3);
                this.logType = eVar;
                this.state = cVar;
                this.facilityId = str;
                this.offerId = str2;
                this.errorType = freezeOfferError;
                this.throwable = th;
            }

            public /* synthetic */ Failure(e eVar, c cVar, String str, String str2, FreezeOfferError freezeOfferError, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? e.ERROR : eVar, (i & 2) != 0 ? c.Failure : cVar, str, str2, freezeOfferError, th);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferParams$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferParams;", "Lhq/e;", "logType", "Lhq/c;", "state", "", "facilityId", ServicesConstants.OFFER_ID, "<init>", "(Lhq/e;Lhq/c;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOfferId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends FreezeOfferParams {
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
            public Success(@NotNull e eVar, @Nullable String str, @Nullable String str2) {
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
            public Success(@Nullable String str, @Nullable String str2) {
                this(null, null, str, str2, 3, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull e eVar, @NotNull c cVar, @Nullable String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str3 = null;
                super(str3, 1, str3);
                this.logType = eVar;
                this.state = cVar;
                this.facilityId = str;
                this.offerId = str2;
            }

            public /* synthetic */ Success(e eVar, c cVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? e.INFO : eVar, (i & 2) != 0 ? c.Success : cVar, str, str2);
            }
        }

        public /* synthetic */ FreezeOfferParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private FreezeOfferParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ FreezeOfferParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? b.FreezeOffer.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$GeolocationValidationParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$GeolocationValidationParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$GeolocationValidationParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$GeolocationValidationParams$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class GeolocationValidationParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$GeolocationValidationParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$GeolocationValidationParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", ServicesConstants.OFFER_ID, "facilityId", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getOfferId", "()Ljava/lang/String;", "getFacilityId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends GeolocationValidationParams {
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
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str) {
                this(cVar, eVar, null, str, 4, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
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

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @Nullable String str) {
                this(cVar, null, null, str, 6, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @JvmOverloads
            public Begin(@Nullable String str) {
                this(null, null, null, str, 7, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.offerId = str;
                this.facilityId = str2;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, (i & 4) != 0 ? null : str, str2);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B=\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$GeolocationValidationParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$GeolocationValidationParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", ServicesConstants.OFFER_ID, "facilityId", "Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "errorType", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getOfferId", "()Ljava/lang/String;", "getFacilityId", "Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends GeolocationValidationParams {
            public static final int $stable = 0;

            @Nullable
            private final LoadMenuErrorType errorType;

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
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable LoadMenuErrorType loadMenuErrorType) {
                this(cVar, eVar, null, str, loadMenuErrorType, 4, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            @Nullable
            public final LoadMenuErrorType getErrorType() {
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
            public Failure(@NotNull c cVar, @Nullable String str, @Nullable LoadMenuErrorType loadMenuErrorType) {
                this(cVar, null, null, str, loadMenuErrorType, 6, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @JvmOverloads
            public Failure(@Nullable String str, @Nullable LoadMenuErrorType loadMenuErrorType) {
                this(null, null, null, str, loadMenuErrorType, 7, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable LoadMenuErrorType loadMenuErrorType) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.offerId = str;
                this.facilityId = str2;
                this.errorType = loadMenuErrorType;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, String str2, LoadMenuErrorType loadMenuErrorType, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, (i & 4) != 0 ? null : str, str2, loadMenuErrorType);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$GeolocationValidationParams$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$GeolocationValidationParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", ServicesConstants.OFFER_ID, "facilityId", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getOfferId", "()Ljava/lang/String;", "getFacilityId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends GeolocationValidationParams {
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
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable String str) {
                this(cVar, eVar, null, str, 4, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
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

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @Nullable String str) {
                this(cVar, null, null, str, 6, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @JvmOverloads
            public Success(@Nullable String str) {
                this(null, null, null, str, 7, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.offerId = str;
                this.facilityId = str2;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, (i & 4) != 0 ? null : str, str2);
            }
        }

        public /* synthetic */ GeolocationValidationParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private GeolocationValidationParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ GeolocationValidationParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? b.GeolocationValidation.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$InitializationParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$InitializationParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$InitializationParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$InitializationParams$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class InitializationParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$InitializationParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$InitializationParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.OFFER_ID, "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOfferId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends InitializationParams {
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
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str) {
                this(cVar, eVar, str, null, 8, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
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

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull c cVar, @Nullable String str) {
                this(cVar, null, str, null, 10, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @JvmOverloads
            public Begin(@Nullable String str) {
                this(null, null, str, null, 11, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.offerId = str2;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, (i & 8) != 0 ? null : str2);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$InitializationParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$InitializationParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "facilityId", ServicesConstants.OFFER_ID, "Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "errorType", "", "throwable", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;Ljava/lang/Throwable;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOfferId", "Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends InitializationParams {
            public static final int $stable = 8;

            @Nullable
            private final LoadMenuErrorType errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final String offerId;

            @NotNull
            private final c state;

            @Nullable
            private final Throwable throwable;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable String str, @Nullable String str2, @Nullable LoadMenuErrorType loadMenuErrorType, @Nullable Throwable th) {
                this(cVar, null, str, str2, loadMenuErrorType, th, 2, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @Nullable
            public final LoadMenuErrorType getErrorType() {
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

            @Nullable
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @JvmOverloads
            public Failure(@Nullable String str, @Nullable String str2, @Nullable LoadMenuErrorType loadMenuErrorType, @Nullable Throwable th) {
                this(null, null, str, str2, loadMenuErrorType, th, 3, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable LoadMenuErrorType loadMenuErrorType, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.offerId = str2;
                this.errorType = loadMenuErrorType;
                this.throwable = th;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, String str2, LoadMenuErrorType loadMenuErrorType, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, str, str2, loadMenuErrorType, th);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$InitializationParams$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$InitializationParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "geolocationEnabled", "", "facilityId", ServicesConstants.OFFER_ID, "<init>", "(Lhq/c;Lhq/e;ZLjava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Z", "getGeolocationEnabled", "()Z", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOfferId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends InitializationParams {
            public static final int $stable = 0;

            @Nullable
            private final String facilityId;
            private final boolean geolocationEnabled;

            @NotNull
            private final e logType;

            @Nullable
            private final String offerId;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, boolean z, @Nullable String str) {
                this(cVar, eVar, z, str, null, 16, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            public final boolean getGeolocationEnabled() {
                return this.geolocationEnabled;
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
            public Success(@NotNull c cVar, boolean z, @Nullable String str) {
                this(cVar, null, z, str, null, 18, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @JvmOverloads
            public Success(boolean z, @Nullable String str) {
                this(null, null, z, str, null, 19, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull c cVar, @NotNull e eVar, boolean z, @Nullable String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.geolocationEnabled = z;
                this.facilityId = str;
                this.offerId = str2;
            }

            public /* synthetic */ Success(c cVar, e eVar, boolean z, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, z, str, (i & 16) != 0 ? null : str2);
            }
        }

        public /* synthetic */ InitializationParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private InitializationParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ InitializationParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? b.Initialization.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$LoadMenuParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$LoadMenuParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$LoadMenuParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$LoadMenuParams$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class LoadMenuParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\n\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u000b\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$LoadMenuParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$LoadMenuParams;", "Lhq/e;", "logType", "Lhq/c;", "state", "", ServicesConstants.OFFER_ID, "facilityId", "", "isQrCode", "isDeepLink", "<init>", "(Lhq/e;Lhq/c;Ljava/lang/String;Ljava/lang/String;ZZ)V", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Ljava/lang/String;", "getOfferId", "()Ljava/lang/String;", "getFacilityId", "Z", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends LoadMenuParams {
            public static final int $stable = 0;

            @Nullable
            private final String facilityId;
            private final boolean isDeepLink;
            private final boolean isQrCode;

            @NotNull
            private final e logType;

            @Nullable
            private final String offerId;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull e eVar, @Nullable String str, @Nullable String str2, boolean z, boolean z2) {
                this(eVar, null, str, str2, z, z2, 2, null);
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

            /* JADX INFO: renamed from: isDeepLink, reason: from getter */
            public final boolean getIsDeepLink() {
                return this.isDeepLink;
            }

            /* JADX INFO: renamed from: isQrCode, reason: from getter */
            public final boolean getIsQrCode() {
                return this.isQrCode;
            }

            @JvmOverloads
            public Begin(@Nullable String str, @Nullable String str2, boolean z, boolean z2) {
                this(null, null, str, str2, z, z2, 3, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull e eVar, @NotNull c cVar, @Nullable String str, @Nullable String str2, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str3 = null;
                super(str3, 1, str3);
                this.logType = eVar;
                this.state = cVar;
                this.offerId = str;
                this.facilityId = str2;
                this.isQrCode = z;
                this.isDeepLink = z2;
            }

            public /* synthetic */ Begin(e eVar, c cVar, String str, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? e.INFO : eVar, (i & 2) != 0 ? c.Begin : cVar, str, str2, z, z2);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001BW\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b\u000e\u0010#R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b\u000f\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$LoadMenuParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$LoadMenuParams;", "Lhq/e;", "logType", "Lhq/c;", "state", "Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "errorType", "", "facilityId", ServicesConstants.OFFER_ID, "", "throwable", "", "isQrCode", "isDeepLink", "<init>", "(Lhq/e;Lhq/c;Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;ZZ)V", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOfferId", "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;", "Z", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends LoadMenuParams {
            public static final int $stable = 8;

            @Nullable
            private final LoadMenuErrorType errorType;

            @Nullable
            private final String facilityId;
            private final boolean isDeepLink;
            private final boolean isQrCode;

            @NotNull
            private final e logType;

            @Nullable
            private final String offerId;

            @NotNull
            private final c state;

            @Nullable
            private final Throwable throwable;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull e eVar, @NotNull c cVar, @Nullable String str, @Nullable String str2, @Nullable Throwable th, boolean z, boolean z2) {
                this(eVar, cVar, null, str, str2, th, z, z2, 4, null);
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @Nullable
            public final LoadMenuErrorType getErrorType() {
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

            @Nullable
            public final Throwable getThrowable() {
                return this.throwable;
            }

            /* JADX INFO: renamed from: isDeepLink, reason: from getter */
            public final boolean getIsDeepLink() {
                return this.isDeepLink;
            }

            /* JADX INFO: renamed from: isQrCode, reason: from getter */
            public final boolean getIsQrCode() {
                return this.isQrCode;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable Throwable th, boolean z, boolean z2) {
                this(eVar, null, null, str, str2, th, z, z2, 6, null);
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            @JvmOverloads
            public Failure(@Nullable String str, @Nullable String str2, @Nullable Throwable th, boolean z, boolean z2) {
                this(null, null, null, str, str2, th, z, z2, 7, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull e eVar, @NotNull c cVar, @Nullable LoadMenuErrorType loadMenuErrorType, @Nullable String str, @Nullable String str2, @Nullable Throwable th, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str3 = null;
                super(str3, 1, str3);
                this.logType = eVar;
                this.state = cVar;
                this.errorType = loadMenuErrorType;
                this.facilityId = str;
                this.offerId = str2;
                this.throwable = th;
                this.isQrCode = z;
                this.isDeepLink = z2;
            }

            public /* synthetic */ Failure(e eVar, c cVar, LoadMenuErrorType loadMenuErrorType, String str, String str2, Throwable th, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? e.ERROR : eVar, (i & 2) != 0 ? c.Failure : cVar, (i & 4) != 0 ? LoadMenuErrorType.Services : loadMenuErrorType, str, str2, th, z, z2);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BS\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\f\u0010\u001fR\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\r\u0010\u001fR\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$LoadMenuParams$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$LoadMenuParams;", "Lhq/e;", "logType", "Lhq/c;", "state", "", "facilityId", "Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "dinePlan", ServicesConstants.OFFER_ID, "", "isQrCode", "isDeepLink", "inventoryCheckEnabled", "<init>", "(Lhq/e;Lhq/c;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;Ljava/lang/String;ZZZ)V", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "getDinePlan", "()Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "getOfferId", "Z", "()Z", "getInventoryCheckEnabled", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends LoadMenuParams {
            public static final int $stable = 8;

            @Nullable
            private final DinePlanStatus dinePlan;

            @Nullable
            private final String facilityId;
            private final boolean inventoryCheckEnabled;
            private final boolean isDeepLink;
            private final boolean isQrCode;

            @NotNull
            private final e logType;

            @Nullable
            private final String offerId;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull e eVar, @Nullable String str, @Nullable DinePlanStatus dinePlanStatus, @Nullable String str2, boolean z, boolean z2, boolean z3) {
                this(eVar, null, str, dinePlanStatus, str2, z, z2, z3, 2, null);
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            @Nullable
            public final DinePlanStatus getDinePlan() {
                return this.dinePlan;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            public final boolean getInventoryCheckEnabled() {
                return this.inventoryCheckEnabled;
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

            /* JADX INFO: renamed from: isDeepLink, reason: from getter */
            public final boolean getIsDeepLink() {
                return this.isDeepLink;
            }

            /* JADX INFO: renamed from: isQrCode, reason: from getter */
            public final boolean getIsQrCode() {
                return this.isQrCode;
            }

            @JvmOverloads
            public Success(@Nullable String str, @Nullable DinePlanStatus dinePlanStatus, @Nullable String str2, boolean z, boolean z2, boolean z3) {
                this(null, null, str, dinePlanStatus, str2, z, z2, z3, 3, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull e eVar, @NotNull c cVar, @Nullable String str, @Nullable DinePlanStatus dinePlanStatus, @Nullable String str2, boolean z, boolean z2, boolean z3) {
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str3 = null;
                super(str3, 1, str3);
                this.logType = eVar;
                this.state = cVar;
                this.facilityId = str;
                this.dinePlan = dinePlanStatus;
                this.offerId = str2;
                this.isQrCode = z;
                this.isDeepLink = z2;
                this.inventoryCheckEnabled = z3;
            }

            public /* synthetic */ Success(e eVar, c cVar, String str, DinePlanStatus dinePlanStatus, String str2, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? e.INFO : eVar, (i & 2) != 0 ? c.Success : cVar, str, dinePlanStatus, str2, z, z2, z3);
            }
        }

        public /* synthetic */ LoadMenuParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private LoadMenuParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ LoadMenuParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? b.LoadMenu.getEvent() : str, null);
        }
    }

    void freezeOffer(@NotNull FreezeOfferParams params);

    void geolocationValidation(@NotNull GeolocationValidationParams params);

    void initialization(@NotNull InitializationParams params);

    void loadMenu(@NotNull LoadMenuParams params);
}

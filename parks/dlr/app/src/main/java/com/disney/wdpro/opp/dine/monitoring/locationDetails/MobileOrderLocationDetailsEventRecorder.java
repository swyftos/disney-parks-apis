package com.disney.wdpro.opp.dine.monitoring.locationDetails;

import com.disney.wdpro.opp.dine.common.DinePlanStatus;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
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
import pq.h;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0004\n\u000b\f\rJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder;", "", "arrivalWindow", "", "params", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams;", "freezeOffer", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams;", "loadMenu", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams;", "ArrivalWindowsParams", "FreezeOfferParams", "LoadMenuParams", "FreezeOfferError", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderLocationDetailsEventRecorder {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ArrivalWindowsParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams;", "", "facilityId", "Lhq/e;", "logType", "Lhq/c;", "state", "<init>", "(Ljava/lang/String;Lhq/e;Lhq/c;)V", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends ArrivalWindowsParams {
            public static final int $stable = 0;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull String str) {
                this(str, null, null, 6, null);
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
            public Begin(@NotNull String str, @NotNull e eVar) {
                this(str, eVar, null, 4, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull String str, @NotNull e eVar, @NotNull c cVar) {
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str2 = null;
                super(str2, 1, str2);
                this.facilityId = str;
                this.logType = eVar;
                this.state = cVar;
            }

            public /* synthetic */ Begin(String str, e eVar, c cVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? e.INFO : eVar, (i & 4) != 0 ? c.Begin : cVar);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u001b\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams;", "", "facilityId", "Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "errorType", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "Lhq/e;", "logType", "Lhq/c;", "state", "stackTrace", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;Ljava/lang/String;Lhq/e;Lhq/c;Ljava/lang/String;)V", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "getErrorDescription", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "getStackTrace", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends ArrivalWindowsParams {
            public static final int $stable = 0;

            @Nullable
            private final String errorDescription;

            @Nullable
            private final LoadMenuErrorType errorType;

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
            public Failure(@NotNull String str, @Nullable LoadMenuErrorType loadMenuErrorType) {
                this(str, loadMenuErrorType, null, null, null, null, 60, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            @Nullable
            public final String getErrorDescription() {
                return this.errorDescription;
            }

            @Nullable
            public final LoadMenuErrorType getErrorType() {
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
            public Failure(@NotNull String str, @Nullable LoadMenuErrorType loadMenuErrorType, @Nullable String str2) {
                this(str, loadMenuErrorType, str2, null, null, null, 56, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @Nullable LoadMenuErrorType loadMenuErrorType, @Nullable String str2, @NotNull e eVar) {
                this(str, loadMenuErrorType, str2, eVar, null, null, 48, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @Nullable LoadMenuErrorType loadMenuErrorType, @Nullable String str2, @NotNull e eVar, @NotNull c cVar) {
                this(str, loadMenuErrorType, str2, eVar, cVar, null, 32, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull String str, @Nullable LoadMenuErrorType loadMenuErrorType, @Nullable String str2, @NotNull e eVar, @NotNull c cVar, @NotNull String str3) {
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str3, "stackTrace");
                String str4 = null;
                super(str4, 1, str4);
                this.facilityId = str;
                this.errorType = loadMenuErrorType;
                this.errorDescription = str2;
                this.logType = eVar;
                this.state = cVar;
                this.stackTrace = str3;
            }

            public /* synthetic */ Failure(String str, LoadMenuErrorType loadMenuErrorType, String str2, e eVar, c cVar, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, loadMenuErrorType, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? e.ERROR : eVar, (i & 16) != 0 ? c.Failure : cVar, (i & 32) != 0 ? "" : str3);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams;", "", "facilityId", "", "offers", "Lhq/e;", "logType", "Lhq/c;", "state", "<init>", "(Ljava/lang/String;ILhq/e;Lhq/c;)V", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "I", "getOffers", "()I", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends ArrivalWindowsParams {
            public static final int $stable = 0;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;
            private final int offers;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull String str, int i) {
                this(str, i, null, null, 12, null);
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

            public final int getOffers() {
                return this.offers;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull String str, int i, @NotNull e eVar) {
                this(str, i, eVar, null, 8, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull String str, int i, @NotNull e eVar, @NotNull c cVar) {
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str2 = null;
                super(str2, 1, str2);
                this.facilityId = str;
                this.offers = i;
                this.logType = eVar;
                this.state = cVar;
            }

            public /* synthetic */ Success(String str, int i, e eVar, c cVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, i, (i2 & 4) != 0 ? e.INFO : eVar, (i2 & 8) != 0 ? c.Success : cVar);
            }
        }

        public /* synthetic */ ArrivalWindowsParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private ArrivalWindowsParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ ArrivalWindowsParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? h.ArrivalWindows.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferError;", "", "error", "", "description", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getDescription", "MaxOrders", "Services", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class FreezeOfferParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams;", "", "facilityId", ServicesConstants.OFFER_ID, "Lhq/e;", "logType", "Lhq/c;", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lhq/e;Lhq/c;)V", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOfferId", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends FreezeOfferParams {
            public static final int $stable = 0;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final String offerId;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull String str, @NotNull String str2) {
                this(str, str2, null, null, 12, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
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
            public final String getOfferId() {
                return this.offerId;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull String str, @NotNull String str2, @NotNull e eVar) {
                this(str, str2, eVar, null, 8, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull String str, @NotNull String str2, @NotNull e eVar, @NotNull c cVar) {
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str3 = null;
                super(str3, 1, str3);
                this.facilityId = str;
                this.offerId = str2;
                this.logType = eVar;
                this.state = cVar;
            }

            public /* synthetic */ Begin(String str, String str2, e eVar, c cVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? e.INFO : eVar, (i & 8) != 0 ? c.Begin : cVar);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BM\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u001d\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams;", "", "facilityId", ServicesConstants.OFFER_ID, "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferError;", "errorType", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "Lhq/e;", "logType", "Lhq/c;", "state", "stackTrace", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferError;Ljava/lang/String;Lhq/e;Lhq/c;Ljava/lang/String;)V", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOfferId", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferError;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferError;", "getErrorDescription", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "getStackTrace", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends FreezeOfferParams {
            public static final int $stable = 0;

            @Nullable
            private final String errorDescription;

            @Nullable
            private final FreezeOfferError errorType;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final String offerId;

            @NotNull
            private final String stackTrace;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @NotNull String str2, @Nullable FreezeOfferError freezeOfferError) {
                this(str, str2, freezeOfferError, null, null, null, null, 120, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
            }

            @Nullable
            public final String getErrorDescription() {
                return this.errorDescription;
            }

            @Nullable
            public final FreezeOfferError getErrorType() {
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
            public final String getOfferId() {
                return this.offerId;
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
            public Failure(@NotNull String str, @NotNull String str2, @Nullable FreezeOfferError freezeOfferError, @Nullable String str3) {
                this(str, str2, freezeOfferError, str3, null, null, null, 112, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @NotNull String str2, @Nullable FreezeOfferError freezeOfferError, @Nullable String str3, @NotNull e eVar) {
                this(str, str2, freezeOfferError, str3, eVar, null, null, 96, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull String str, @NotNull String str2, @Nullable FreezeOfferError freezeOfferError, @Nullable String str3, @NotNull e eVar, @NotNull c cVar) {
                this(str, str2, freezeOfferError, str3, eVar, cVar, null, 64, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull String str, @NotNull String str2, @Nullable FreezeOfferError freezeOfferError, @Nullable String str3, @NotNull e eVar, @NotNull c cVar, @NotNull String str4) {
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(str4, "stackTrace");
                String str5 = null;
                super(str5, 1, str5);
                this.facilityId = str;
                this.offerId = str2;
                this.errorType = freezeOfferError;
                this.errorDescription = str3;
                this.logType = eVar;
                this.state = cVar;
                this.stackTrace = str4;
            }

            public /* synthetic */ Failure(String str, String str2, FreezeOfferError freezeOfferError, String str3, e eVar, c cVar, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, freezeOfferError, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? e.ERROR : eVar, (i & 32) != 0 ? c.Failure : cVar, (i & 64) != 0 ? "" : str4);
            }
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams;", "", "facilityId", ServicesConstants.OFFER_ID, "Lhq/e;", "logType", "Lhq/c;", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lhq/e;Lhq/c;)V", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOfferId", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends FreezeOfferParams {
            public static final int $stable = 0;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final String offerId;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull String str, @NotNull String str2) {
                this(str, str2, null, null, 12, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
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
            public final String getOfferId() {
                return this.offerId;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull String str, @NotNull String str2, @NotNull e eVar) {
                this(str, str2, eVar, null, 8, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull String str, @NotNull String str2, @NotNull e eVar, @NotNull c cVar) {
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str3 = null;
                super(str3, 1, str3);
                this.facilityId = str;
                this.offerId = str2;
                this.logType = eVar;
                this.state = cVar;
            }

            public /* synthetic */ Success(String str, String str2, e eVar, c cVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? e.INFO : eVar, (i & 8) != 0 ? c.Success : cVar);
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
            this((i & 1) != 0 ? h.FreezeOffer.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class LoadMenuParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\n\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u000b\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams;", "", ServicesConstants.OFFER_ID, "facilityId", "Lhq/e;", "logType", "Lhq/c;", "state", "", "isQrCode", "isDeepLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lhq/e;Lhq/c;ZZ)V", "Ljava/lang/String;", "getOfferId", "()Ljava/lang/String;", "getFacilityId", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Z", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends LoadMenuParams {
            public static final int $stable = 0;

            @NotNull
            private final String facilityId;
            private final boolean isDeepLink;
            private final boolean isQrCode;

            @NotNull
            private final e logType;

            @NotNull
            private final String offerId;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull String str, @NotNull String str2, @NotNull e eVar, boolean z, boolean z2) {
                this(str, str2, eVar, null, z, z2, 8, null);
                Intrinsics.checkNotNullParameter(str, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(str2, "facilityId");
                Intrinsics.checkNotNullParameter(eVar, "logType");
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

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull String str, @NotNull String str2, boolean z, boolean z2) {
                this(str, str2, null, null, z, z2, 12, null);
                Intrinsics.checkNotNullParameter(str, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(str2, "facilityId");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull String str, @NotNull String str2, @NotNull e eVar, @NotNull c cVar, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(str, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(str2, "facilityId");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str3 = null;
                super(str3, 1, str3);
                this.offerId = str;
                this.facilityId = str2;
                this.logType = eVar;
                this.state = cVar;
                this.isQrCode = z;
                this.isDeepLink = z2;
            }

            public /* synthetic */ Begin(String str, String str2, e eVar, c cVar, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? e.INFO : eVar, (i & 8) != 0 ? c.Begin : cVar, z, z2);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001BS\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b\u000e\u0010#R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b\u000f\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams;", "Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "errorType", "", "facilityId", ServicesConstants.OFFER_ID, "Lhq/e;", "logType", "Lhq/c;", "state", "", "stackTrace", "", "isQrCode", "isDeepLink", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;Ljava/lang/String;Ljava/lang/String;Lhq/e;Lhq/c;Ljava/lang/Throwable;ZZ)V", "Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/utils/LoadMenuErrorType;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getOfferId", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Ljava/lang/Throwable;", "getStackTrace", "()Ljava/lang/Throwable;", "Z", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends LoadMenuParams {
            public static final int $stable = 8;

            @Nullable
            private final LoadMenuErrorType errorType;

            @NotNull
            private final String facilityId;
            private final boolean isDeepLink;
            private final boolean isQrCode;

            @NotNull
            private final e logType;

            @NotNull
            private final String offerId;

            @Nullable
            private final Throwable stackTrace;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@Nullable LoadMenuErrorType loadMenuErrorType, @NotNull String str, @NotNull String str2, @NotNull e eVar, @NotNull c cVar, boolean z, boolean z2) {
                this(loadMenuErrorType, str, str2, eVar, cVar, null, z, z2, 32, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @Nullable
            public final LoadMenuErrorType getErrorType() {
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
            public final String getOfferId() {
                return this.offerId;
            }

            @Nullable
            public final Throwable getStackTrace() {
                return this.stackTrace;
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

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@Nullable LoadMenuErrorType loadMenuErrorType, @NotNull String str, @NotNull String str2, @NotNull e eVar, boolean z, boolean z2) {
                this(loadMenuErrorType, str, str2, eVar, null, null, z, z2, 48, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@Nullable LoadMenuErrorType loadMenuErrorType, @NotNull String str, @NotNull String str2, boolean z, boolean z2) {
                this(loadMenuErrorType, str, str2, null, null, null, z, z2, 56, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@Nullable LoadMenuErrorType loadMenuErrorType, @NotNull String str, @NotNull String str2, @NotNull e eVar, @NotNull c cVar, @Nullable Throwable th, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str3 = null;
                super(str3, 1, str3);
                this.errorType = loadMenuErrorType;
                this.facilityId = str;
                this.offerId = str2;
                this.logType = eVar;
                this.state = cVar;
                this.stackTrace = th;
                this.isQrCode = z;
                this.isDeepLink = z2;
            }

            public /* synthetic */ Failure(LoadMenuErrorType loadMenuErrorType, String str, String str2, e eVar, c cVar, Throwable th, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(loadMenuErrorType, str, str2, (i & 8) != 0 ? e.ERROR : eVar, (i & 16) != 0 ? c.Failure : cVar, (i & 32) != 0 ? null : th, z, z2);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\f\u0010\u001fR\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\r\u0010\u001fR\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams;", "", "facilityId", "Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "dinePlan", ServicesConstants.OFFER_ID, "Lhq/e;", "logType", "Lhq/c;", "state", "", "isQrCode", "isDeepLink", "inventoryCheckEnabled", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;Ljava/lang/String;Lhq/e;Lhq/c;ZZZ)V", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "getDinePlan", "()Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "getOfferId", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Z", "()Z", "getInventoryCheckEnabled", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends LoadMenuParams {
            public static final int $stable = 8;

            @Nullable
            private final DinePlanStatus dinePlan;

            @NotNull
            private final String facilityId;
            private final boolean inventoryCheckEnabled;
            private final boolean isDeepLink;
            private final boolean isQrCode;

            @NotNull
            private final e logType;

            @NotNull
            private final String offerId;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull String str, @Nullable DinePlanStatus dinePlanStatus, @NotNull String str2, @NotNull e eVar, boolean z, boolean z2, boolean z3) {
                this(str, dinePlanStatus, str2, eVar, null, z, z2, z3, 16, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            @Nullable
            public final DinePlanStatus getDinePlan() {
                return this.dinePlan;
            }

            @NotNull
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

            @NotNull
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

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull String str, @Nullable DinePlanStatus dinePlanStatus, @NotNull String str2, boolean z, boolean z2, boolean z3) {
                this(str, dinePlanStatus, str2, null, null, z, z2, z3, 24, null);
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull String str, @Nullable DinePlanStatus dinePlanStatus, @NotNull String str2, @NotNull e eVar, @NotNull c cVar, boolean z, boolean z2, boolean z3) {
                Intrinsics.checkNotNullParameter(str, "facilityId");
                Intrinsics.checkNotNullParameter(str2, ServicesConstants.OFFER_ID);
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str3 = null;
                super(str3, 1, str3);
                this.facilityId = str;
                this.dinePlan = dinePlanStatus;
                this.offerId = str2;
                this.logType = eVar;
                this.state = cVar;
                this.isQrCode = z;
                this.isDeepLink = z2;
                this.inventoryCheckEnabled = z3;
            }

            public /* synthetic */ Success(String str, DinePlanStatus dinePlanStatus, String str2, e eVar, c cVar, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, dinePlanStatus, str2, (i & 8) != 0 ? e.INFO : eVar, (i & 16) != 0 ? c.Success : cVar, z, z2, z3);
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
            this((i & 1) != 0 ? h.LoadMenu.getEvent() : str, null);
        }
    }

    void arrivalWindow(@NotNull ArrivalWindowsParams params);

    void freezeOffer(@NotNull FreezeOfferParams params);

    void loadMenu(@NotNull LoadMenuParams params);
}

package com.disney.wdpro.dinecheckin.monitoring.reservation_details;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAnalyticsUtils;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xq.c;
import xq.e;
import zq.f;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0004\n\u000b\f\rJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder;", "", "getCheckInStatus", "", "params", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetCheckInStatus;", "getReservationDetails", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetReservationDetails;", "startCheckIn", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$StartCheckIn;", "GetCheckInStatus", "GetReservationDetails", CommonAnalyticsUtils.START_CHECK_IN_ACTION, "ErrorType", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DineCheckInReservationDetailsEventRecorder {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "FetchCheckInStatus", "TimeOutOfRange", "CheckInDisabled", "FetchReservationDetails", "FetchLocationSettings", "FinderItemNull", "LocationPermission", "DinningItemNull", "DynamicContentNull", "LocationNotInRange", "QuestionnaireModulesEmpty", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ErrorType {
        FetchCheckInStatus,
        TimeOutOfRange,
        CheckInDisabled,
        FetchReservationDetails,
        FetchLocationSettings,
        FinderItemNull,
        LocationPermission,
        DinningItemNull,
        DynamicContentNull,
        LocationNotInRange,
        QuestionnaireModulesEmpty;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetCheckInStatus;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetCheckInStatus$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetCheckInStatus$Failure;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetCheckInStatus$Success;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class GetCheckInStatus {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ GetCheckInStatus(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private GetCheckInStatus(String str) {
            this.eventName = str;
        }

        public /* synthetic */ GetCheckInStatus(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? f.GetCheckInStatus.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetCheckInStatus$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetCheckInStatus;", "Lxq/c;", "state", "Lxq/e;", "logType", "", "facilityId", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Lxq/c;Lxq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lxq/c;", "getState", "()Lxq/c;", "Lxq/e;", "getLogType", "()Lxq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getConfirmationNumber", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends GetCheckInStatus {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationNumber;

            @Nullable
            private final String description;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable String str3) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.confirmationNumber = str2;
                this.description = str3;
            }

            @Nullable
            public final String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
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

            public /* synthetic */ Begin(c cVar, e eVar, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, str3);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetCheckInStatus$Success;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetCheckInStatus;", "Lxq/c;", "state", "Lxq/e;", "logType", "", "facilityId", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, EventConstantsKt.CHECK_IN_STATUS, ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Lxq/c;Lxq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lxq/c;", "getState", "()Lxq/c;", "Lxq/e;", "getLogType", "()Lxq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getConfirmationNumber", "getStatus", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends GetCheckInStatus {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationNumber;

            @Nullable
            private final String description;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            @Nullable
            private final String status;

            /* JADX WARN: Illegal instructions before constructor call */
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.confirmationNumber = str2;
                this.status = str3;
                this.description = str4;
            }

            @Nullable
            public final String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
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

            @Nullable
            public final String getStatus() {
                return this.status;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, str3, str4);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetCheckInStatus$Failure;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetCheckInStatus;", "Lxq/c;", "state", "Lxq/e;", "logType", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;", CommonNewRelicUtils.TYPE_KEY, "", "errorDescription", "facilityId", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Lxq/c;Lxq/e;Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lxq/c;", "getState", "()Lxq/c;", "Lxq/e;", "getLogType", "()Lxq/e;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;", "Ljava/lang/String;", "getErrorDescription", "()Ljava/lang/String;", "getFacilityId", "getConfirmationNumber", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends GetCheckInStatus {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationNumber;

            @Nullable
            private final String description;

            @Nullable
            private final String errorDescription;

            @NotNull
            private final ErrorType errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull ErrorType errorType, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(errorType, CommonNewRelicUtils.TYPE_KEY);
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.errorType = errorType;
                this.errorDescription = str;
                this.facilityId = str2;
                this.confirmationNumber = str3;
                this.description = str4;
            }

            @Nullable
            public final String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final String getErrorDescription() {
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

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Failure(c cVar, e eVar, ErrorType errorType, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, errorType, (i & 8) != 0 ? null : str, str2, str3, str4);
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetReservationDetails;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetReservationDetails$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetReservationDetails$Failure;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetReservationDetails$Success;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class GetReservationDetails {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ GetReservationDetails(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private GetReservationDetails(String str) {
            this.eventName = str;
        }

        public /* synthetic */ GetReservationDetails(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? f.GetReservationDetails.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetReservationDetails$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetReservationDetails;", "Lxq/c;", "state", "Lxq/e;", "logType", "", "facilityId", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Lxq/c;Lxq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lxq/c;", "getState", "()Lxq/c;", "Lxq/e;", "getLogType", "()Lxq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getConfirmationNumber", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends GetReservationDetails {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationNumber;

            @Nullable
            private final String description;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable String str3) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.confirmationNumber = str2;
                this.description = str3;
            }

            @Nullable
            public final String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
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

            public /* synthetic */ Begin(c cVar, e eVar, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, str3);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetReservationDetails$Success;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetReservationDetails;", "Lxq/c;", "state", "Lxq/e;", "logType", "", "facilityId", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, EventConstantsKt.CHECK_IN_STATUS, ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Lxq/c;Lxq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lxq/c;", "getState", "()Lxq/c;", "Lxq/e;", "getLogType", "()Lxq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getConfirmationNumber", "getStatus", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends GetReservationDetails {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationNumber;

            @Nullable
            private final String description;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            @Nullable
            private final String status;

            /* JADX WARN: Illegal instructions before constructor call */
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.confirmationNumber = str2;
                this.status = str3;
                this.description = str4;
            }

            @Nullable
            public final String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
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

            @Nullable
            public final String getStatus() {
                return this.status;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, str3, str4);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetReservationDetails$Failure;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetReservationDetails;", "Lxq/c;", "state", "Lxq/e;", "logType", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;", CommonNewRelicUtils.TYPE_KEY, "", "errorDescription", "facilityId", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Lxq/c;Lxq/e;Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lxq/c;", "getState", "()Lxq/c;", "Lxq/e;", "getLogType", "()Lxq/e;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;", "Ljava/lang/String;", "getErrorDescription", "()Ljava/lang/String;", "getFacilityId", "getConfirmationNumber", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends GetReservationDetails {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationNumber;

            @Nullable
            private final String description;

            @Nullable
            private final String errorDescription;

            @NotNull
            private final ErrorType errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull ErrorType errorType, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(errorType, CommonNewRelicUtils.TYPE_KEY);
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.errorType = errorType;
                this.errorDescription = str;
                this.facilityId = str2;
                this.confirmationNumber = str3;
                this.description = str4;
            }

            @Nullable
            public final String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final String getErrorDescription() {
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

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Failure(c cVar, e eVar, ErrorType errorType, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, errorType, str, str2, str3, str4);
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$StartCheckIn;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$StartCheckIn$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$StartCheckIn$Failure;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$StartCheckIn$Success;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class StartCheckIn {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ StartCheckIn(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private StartCheckIn(String str) {
            this.eventName = str;
        }

        public /* synthetic */ StartCheckIn(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? f.StartCheckIn.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$StartCheckIn$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$StartCheckIn;", "Lxq/c;", "state", "Lxq/e;", "logType", "", "facilityId", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Lxq/c;Lxq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lxq/c;", "getState", "()Lxq/c;", "Lxq/e;", "getLogType", "()Lxq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getConfirmationNumber", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends StartCheckIn {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationNumber;

            @Nullable
            private final String description;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable String str3) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.confirmationNumber = str2;
                this.description = str3;
            }

            @Nullable
            public final String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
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

            public /* synthetic */ Begin(c cVar, e eVar, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, str3);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$StartCheckIn$Success;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$StartCheckIn;", "Lxq/c;", "state", "Lxq/e;", "logType", "", "facilityId", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Lxq/c;Lxq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lxq/c;", "getState", "()Lxq/c;", "Lxq/e;", "getLogType", "()Lxq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getConfirmationNumber", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends StartCheckIn {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationNumber;

            @Nullable
            private final String description;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable String str3) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.confirmationNumber = str2;
                this.description = str3;
            }

            @Nullable
            public final String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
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

            public /* synthetic */ Success(c cVar, e eVar, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, str3);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$StartCheckIn$Failure;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$StartCheckIn;", "Lxq/c;", "state", "Lxq/e;", "logType", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;", CommonNewRelicUtils.TYPE_KEY, "", "errorDescription", "facilityId", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Lxq/c;Lxq/e;Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lxq/c;", "getState", "()Lxq/c;", "Lxq/e;", "getLogType", "()Lxq/e;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;", "Ljava/lang/String;", "getErrorDescription", "()Ljava/lang/String;", "getFacilityId", "getConfirmationNumber", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends StartCheckIn {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationNumber;

            @Nullable
            private final String description;

            @Nullable
            private final String errorDescription;

            @NotNull
            private final ErrorType errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull ErrorType errorType, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(errorType, CommonNewRelicUtils.TYPE_KEY);
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.errorType = errorType;
                this.errorDescription = str;
                this.facilityId = str2;
                this.confirmationNumber = str3;
                this.description = str4;
            }

            @Nullable
            public final String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final String getErrorDescription() {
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

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Failure(c cVar, e eVar, ErrorType errorType, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, errorType, str, str2, str3, str4);
            }
        }
    }

    void getCheckInStatus(@NotNull GetCheckInStatus params);

    void getReservationDetails(@NotNull GetReservationDetails params);

    void startCheckIn(@NotNull StartCheckIn params);
}

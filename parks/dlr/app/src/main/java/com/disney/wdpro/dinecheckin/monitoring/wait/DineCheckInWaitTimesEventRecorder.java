package com.disney.wdpro.dinecheckin.monitoring.wait;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import hq.c;
import hq.e;
import jq.g;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0004\n\u000b\f\rJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder;", "", "initialization", "", "params", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$InitializationParams;", "continueAction", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ContinueActionParams;", "changePartySize", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ChangePartySizeParams;", "InitializationParams", "ContinueActionParams", "ChangePartySizeParams", "ErrorType", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DineCheckInWaitTimesEventRecorder {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ChangePartySizeParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ChangePartySizeParams$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ChangePartySizeParams$Failure;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ChangePartySizeParams$Success;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ChangePartySizeParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ ChangePartySizeParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private ChangePartySizeParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ ChangePartySizeParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? g.ChangePartySize.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ChangePartySizeParams$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ChangePartySizeParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "description", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;ILjava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "I", "getPartySize", "()I", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends ChangePartySizeParams {
            public static final int $stable = 0;

            @NotNull
            private final String description;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;
            private final int partySize;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull e eVar, @NotNull String str, int i, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
                Intrinsics.checkNotNullParameter(str2, "description");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.partySize = i;
                this.description = str2;
            }

            @NotNull
            public final String getDescription() {
                return this.description;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            public final int getPartySize() {
                return this.partySize;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? c.Begin : cVar, (i2 & 2) != 0 ? e.INFO : eVar, str, i, str2);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ChangePartySizeParams$Success;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ChangePartySizeParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "description", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;ILjava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "I", "getPartySize", "()I", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends ChangePartySizeParams {
            public static final int $stable = 0;

            @NotNull
            private final String description;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;
            private final int partySize;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Success(@NotNull c cVar, @NotNull e eVar, @NotNull String str, int i, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
                Intrinsics.checkNotNullParameter(str2, "description");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.partySize = i;
                this.description = str2;
            }

            @NotNull
            public final String getDescription() {
                return this.description;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            public final int getPartySize() {
                return this.partySize;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? c.Success : cVar, (i2 & 2) != 0 ? e.INFO : eVar, str, i, str2);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b \u0010\u001b¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ChangePartySizeParams$Failure;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ChangePartySizeParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;", "errorType", "", "errorDescription", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "description", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;", "Ljava/lang/String;", "getErrorDescription", "()Ljava/lang/String;", "getFacilityId", "I", "getPartySize", "()I", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends ChangePartySizeParams {
            public static final int $stable = 0;

            @NotNull
            private final String description;

            @Nullable
            private final String errorDescription;

            @NotNull
            private final ErrorType errorType;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;
            private final int partySize;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull ErrorType errorType, @Nullable String str, @NotNull String str2, int i, @NotNull String str3) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Intrinsics.checkNotNullParameter(str2, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
                Intrinsics.checkNotNullParameter(str3, "description");
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.errorType = errorType;
                this.errorDescription = str;
                this.facilityId = str2;
                this.partySize = i;
                this.description = str3;
            }

            @NotNull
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

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            public final int getPartySize() {
                return this.partySize;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Failure(c cVar, e eVar, ErrorType errorType, String str, String str2, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? c.Failure : cVar, (i2 & 2) != 0 ? e.ERROR : eVar, errorType, str, str2, i, str3);
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ContinueActionParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ContinueActionParams$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ContinueActionParams$Failure;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ContinueActionParams$Success;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ContinueActionParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ ContinueActionParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private ContinueActionParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ ContinueActionParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? g.ContinueAction.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ContinueActionParams$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ContinueActionParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "description", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;ILjava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "I", "getPartySize", "()I", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends ContinueActionParams {
            public static final int $stable = 0;

            @NotNull
            private final String description;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;
            private final int partySize;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull e eVar, @NotNull String str, int i, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
                Intrinsics.checkNotNullParameter(str2, "description");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.partySize = i;
                this.description = str2;
            }

            @NotNull
            public final String getDescription() {
                return this.description;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            public final int getPartySize() {
                return this.partySize;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? c.Begin : cVar, (i2 & 2) != 0 ? e.INFO : eVar, str, i, str2);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ContinueActionParams$Success;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ContinueActionParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "description", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;ILjava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "I", "getPartySize", "()I", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends ContinueActionParams {
            public static final int $stable = 0;

            @NotNull
            private final String description;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;
            private final int partySize;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Success(@NotNull c cVar, @NotNull e eVar, @NotNull String str, int i, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
                Intrinsics.checkNotNullParameter(str2, "description");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.partySize = i;
                this.description = str2;
            }

            @NotNull
            public final String getDescription() {
                return this.description;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            public final int getPartySize() {
                return this.partySize;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? c.Success : cVar, (i2 & 2) != 0 ? e.INFO : eVar, str, i, str2);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b \u0010\u001b¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ContinueActionParams$Failure;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ContinueActionParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;", "errorType", "", "errorDescription", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "description", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;", "Ljava/lang/String;", "getErrorDescription", "()Ljava/lang/String;", "getFacilityId", "I", "getPartySize", "()I", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends ContinueActionParams {
            public static final int $stable = 0;

            @NotNull
            private final String description;

            @Nullable
            private final String errorDescription;

            @NotNull
            private final ErrorType errorType;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;
            private final int partySize;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull ErrorType errorType, @Nullable String str, @NotNull String str2, int i, @NotNull String str3) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Intrinsics.checkNotNullParameter(str2, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
                Intrinsics.checkNotNullParameter(str3, "description");
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.errorType = errorType;
                this.errorDescription = str;
                this.facilityId = str2;
                this.partySize = i;
                this.description = str3;
            }

            @NotNull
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

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            public final int getPartySize() {
                return this.partySize;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Failure(c cVar, e eVar, ErrorType errorType, String str, String str2, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? c.Failure : cVar, (i2 & 2) != 0 ? e.ERROR : eVar, errorType, str, str2, i, str3);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "FetchProfileOrAffiliations", "FetchLocationSettings", "LocationServicesDisabled", "LocationNotInRange", "FetchWaitTimesConfiguration", "CapacityError", "WalkUpDisabledError", "FetchWalkUpReservations", "AlreadyOnTheList", "ConflictReservations", "FacilityNotFound", "CreateSessionError", "QuestionnaireModulesEmpty", "WaitTimeModifiedByPartySize", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ErrorType {
        FetchProfileOrAffiliations,
        FetchLocationSettings,
        LocationServicesDisabled,
        LocationNotInRange,
        FetchWaitTimesConfiguration,
        CapacityError,
        WalkUpDisabledError,
        FetchWalkUpReservations,
        AlreadyOnTheList,
        ConflictReservations,
        FacilityNotFound,
        CreateSessionError,
        QuestionnaireModulesEmpty,
        WaitTimeModifiedByPartySize;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$InitializationParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$InitializationParams$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$InitializationParams$Failure;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$InitializationParams$Success;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class InitializationParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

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
            this((i & 1) != 0 ? g.Initialization.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$InitializationParams$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$InitializationParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "description", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;ILjava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "I", "getPartySize", "()I", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends InitializationParams {
            public static final int $stable = 0;

            @NotNull
            private final String description;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;
            private final int partySize;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull e eVar, @NotNull String str, int i, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
                Intrinsics.checkNotNullParameter(str2, "description");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.partySize = i;
                this.description = str2;
            }

            @NotNull
            public final String getDescription() {
                return this.description;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            public final int getPartySize() {
                return this.partySize;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? c.Begin : cVar, (i2 & 2) != 0 ? e.INFO : eVar, str, i, str2);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b \u0010\u001b¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$InitializationParams$Failure;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$InitializationParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;", "errorType", "", "errorDescription", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "description", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ErrorType;", "Ljava/lang/String;", "getErrorDescription", "()Ljava/lang/String;", "getFacilityId", "I", "getPartySize", "()I", "getDescription", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends InitializationParams {
            public static final int $stable = 0;

            @NotNull
            private final String description;

            @Nullable
            private final String errorDescription;

            @NotNull
            private final ErrorType errorType;

            @NotNull
            private final String facilityId;

            @NotNull
            private final e logType;
            private final int partySize;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull ErrorType errorType, @Nullable String str, @NotNull String str2, int i, @NotNull String str3) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Intrinsics.checkNotNullParameter(str2, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
                Intrinsics.checkNotNullParameter(str3, "description");
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.errorType = errorType;
                this.errorDescription = str;
                this.facilityId = str2;
                this.partySize = i;
                this.description = str3;
            }

            @NotNull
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

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            public final int getPartySize() {
                return this.partySize;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Failure(c cVar, e eVar, ErrorType errorType, String str, String str2, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? c.Failure : cVar, (i2 & 2) != 0 ? e.ERROR : eVar, errorType, (i2 & 8) != 0 ? null : str, str2, i, str3);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\f\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\r\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$InitializationParams$Success;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$InitializationParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "description", "", "isWaitTimeSuppressed", "isNewPartyConfirmation", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "I", "getPartySize", "()I", "getDescription", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends InitializationParams {
            public static final int $stable = 0;

            @NotNull
            private final String description;

            @NotNull
            private final String facilityId;

            @Nullable
            private final Boolean isNewPartyConfirmation;

            @Nullable
            private final Boolean isWaitTimeSuppressed;

            @NotNull
            private final e logType;
            private final int partySize;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Success(@NotNull c cVar, @NotNull e eVar, @NotNull String str, int i, @NotNull String str2, @Nullable Boolean bool, @Nullable Boolean bool2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
                Intrinsics.checkNotNullParameter(str2, "description");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.partySize = i;
                this.description = str2;
                this.isWaitTimeSuppressed = bool;
                this.isNewPartyConfirmation = bool2;
            }

            @NotNull
            public final String getDescription() {
                return this.description;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            public final int getPartySize() {
                return this.partySize;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @Nullable
            /* JADX INFO: renamed from: isNewPartyConfirmation, reason: from getter */
            public final Boolean getIsNewPartyConfirmation() {
                return this.isNewPartyConfirmation;
            }

            @Nullable
            /* JADX INFO: renamed from: isWaitTimeSuppressed, reason: from getter */
            public final Boolean getIsWaitTimeSuppressed() {
                return this.isWaitTimeSuppressed;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, int i, String str2, Boolean bool, Boolean bool2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? c.Success : cVar, (i2 & 2) != 0 ? e.INFO : eVar, str, i, str2, bool, bool2);
            }
        }
    }

    void changePartySize(@NotNull ChangePartySizeParams params);

    void continueAction(@NotNull ContinueActionParams params);

    void initialization(@NotNull InitializationParams params);
}

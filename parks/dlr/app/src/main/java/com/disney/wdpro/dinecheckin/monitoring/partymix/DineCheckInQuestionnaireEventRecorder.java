package com.disney.wdpro.dinecheckin.monitoring.partymix;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import hq.c;
import jq.e;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\b\t\nJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder;", "", "showQuestionnaire", "", "params", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$ShowQuestionnaire;", "submitForm", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$SubmitForm;", "ShowQuestionnaire", "SubmitForm", "ErrorType", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DineCheckInQuestionnaireEventRecorder {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "SubmitWalkUp", "SubmitCheckIn", "Unknown", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ErrorType {
        SubmitWalkUp,
        SubmitCheckIn,
        Unknown;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$ShowQuestionnaire;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$ShowQuestionnaire$Begin;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ShowQuestionnaire {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ ShowQuestionnaire(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private ShowQuestionnaire(String str) {
            this.eventName = str;
        }

        public /* synthetic */ ShowQuestionnaire(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? e.ShowScreen.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$ShowQuestionnaire$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$ShowQuestionnaire;", "Lhq/c;", "state", "Lhq/e;", "logType", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "questionnaireType", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getPartySize", "()Ljava/lang/Integer;", "getQuestionnaireType", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends ShowQuestionnaire {
            public static final int $stable = 0;

            @Nullable
            private final String facilityId;

            @NotNull
            private final hq.e logType;

            @Nullable
            private final Integer partySize;

            @Nullable
            private final String questionnaireType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull hq.e eVar, @Nullable String str, @Nullable Integer num, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.partySize = num;
                this.questionnaireType = str2;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final hq.e getLogType() {
                return this.logType;
            }

            @Nullable
            public final Integer getPartySize() {
                return this.partySize;
            }

            @Nullable
            public final String getQuestionnaireType() {
                return this.questionnaireType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Begin(c cVar, hq.e eVar, String str, Integer num, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? hq.e.INFO : eVar, str, num, str2);
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$SubmitForm;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$SubmitForm$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$SubmitForm$Failure;", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$SubmitForm$Success;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class SubmitForm {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ SubmitForm(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private SubmitForm(String str) {
            this.eventName = str;
        }

        public /* synthetic */ SubmitForm(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? e.Submit.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$SubmitForm$Begin;", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$SubmitForm;", "Lhq/c;", "state", "Lhq/e;", "logType", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "questionnaireType", "", "acceptedNotificationsByPhone", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getPartySize", "()Ljava/lang/Integer;", "getQuestionnaireType", "Ljava/lang/Boolean;", "getAcceptedNotificationsByPhone", "()Ljava/lang/Boolean;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends SubmitForm {
            public static final int $stable = 0;

            @Nullable
            private final Boolean acceptedNotificationsByPhone;

            @Nullable
            private final String facilityId;

            @NotNull
            private final hq.e logType;

            @Nullable
            private final Integer partySize;

            @Nullable
            private final String questionnaireType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull hq.e eVar, @Nullable String str, @Nullable Integer num, @Nullable String str2, @Nullable Boolean bool) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.partySize = num;
                this.questionnaireType = str2;
                this.acceptedNotificationsByPhone = bool;
            }

            @Nullable
            public final Boolean getAcceptedNotificationsByPhone() {
                return this.acceptedNotificationsByPhone;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final hq.e getLogType() {
                return this.logType;
            }

            @Nullable
            public final Integer getPartySize() {
                return this.partySize;
            }

            @Nullable
            public final String getQuestionnaireType() {
                return this.questionnaireType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Begin(c cVar, hq.e eVar, String str, Integer num, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? hq.e.INFO : eVar, str, num, str2, bool);
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b'\u0010\u001e¨\u0006("}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$SubmitForm$Failure;", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$SubmitForm;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$ErrorType;", "errorType", "", "errorDescription", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "questionnaireType", "", "acceptedNotificationsByPhone", "typeId", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$ErrorType;", "Ljava/lang/String;", "getErrorDescription", "()Ljava/lang/String;", "getFacilityId", "Ljava/lang/Integer;", "getPartySize", "()Ljava/lang/Integer;", "getQuestionnaireType", "Z", "getAcceptedNotificationsByPhone", "()Z", "getTypeId", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends SubmitForm {
            public static final int $stable = 0;
            private final boolean acceptedNotificationsByPhone;

            @Nullable
            private final String errorDescription;

            @NotNull
            private final ErrorType errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final hq.e logType;

            @Nullable
            private final Integer partySize;

            @Nullable
            private final String questionnaireType;

            @NotNull
            private final c state;

            @Nullable
            private final String typeId;

            /* JADX WARN: Illegal instructions before constructor call */
            public Failure(@NotNull c cVar, @NotNull hq.e eVar, @NotNull ErrorType errorType, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, boolean z, @Nullable String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.errorType = errorType;
                this.errorDescription = str;
                this.facilityId = str2;
                this.partySize = num;
                this.questionnaireType = str3;
                this.acceptedNotificationsByPhone = z;
                this.typeId = str4;
            }

            public final boolean getAcceptedNotificationsByPhone() {
                return this.acceptedNotificationsByPhone;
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
            public final hq.e getLogType() {
                return this.logType;
            }

            @Nullable
            public final Integer getPartySize() {
                return this.partySize;
            }

            @Nullable
            public final String getQuestionnaireType() {
                return this.questionnaireType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @Nullable
            public final String getTypeId() {
                return this.typeId;
            }

            public /* synthetic */ Failure(c cVar, hq.e eVar, ErrorType errorType, String str, String str2, Integer num, String str3, boolean z, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? hq.e.ERROR : eVar, errorType, (i & 8) != 0 ? null : str, str2, num, str3, z, str4);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b#\u0010\u001aR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b$\u0010\u001a¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$SubmitForm$Success;", "Lcom/disney/wdpro/dinecheckin/monitoring/partymix/DineCheckInQuestionnaireEventRecorder$SubmitForm;", "Lhq/c;", "state", "Lhq/e;", "logType", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "questionnaireType", "", "acceptedNotificationsByPhone", EventConstantsKt.CHECK_IN_STATUS, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, CheckInServiceConstantsKt.BODY_RESERVATION_ID, "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getPartySize", "()Ljava/lang/Integer;", "getQuestionnaireType", "Z", "getAcceptedNotificationsByPhone", "()Z", "getStatus", "getConfirmationNumber", "getReservationId", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends SubmitForm {
            public static final int $stable = 0;
            private final boolean acceptedNotificationsByPhone;

            @Nullable
            private final String confirmationNumber;

            @Nullable
            private final String facilityId;

            @NotNull
            private final hq.e logType;

            @Nullable
            private final Integer partySize;

            @Nullable
            private final String questionnaireType;

            @Nullable
            private final String reservationId;

            @NotNull
            private final c state;

            @Nullable
            private final String status;

            /* JADX WARN: Illegal instructions before constructor call */
            public Success(@NotNull c cVar, @NotNull hq.e eVar, @Nullable String str, @Nullable Integer num, @Nullable String str2, boolean z, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str6 = null;
                super(str6, 1, str6);
                this.state = cVar;
                this.logType = eVar;
                this.facilityId = str;
                this.partySize = num;
                this.questionnaireType = str2;
                this.acceptedNotificationsByPhone = z;
                this.status = str3;
                this.confirmationNumber = str4;
                this.reservationId = str5;
            }

            public final boolean getAcceptedNotificationsByPhone() {
                return this.acceptedNotificationsByPhone;
            }

            @Nullable
            public final String getConfirmationNumber() {
                return this.confirmationNumber;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final hq.e getLogType() {
                return this.logType;
            }

            @Nullable
            public final Integer getPartySize() {
                return this.partySize;
            }

            @Nullable
            public final String getQuestionnaireType() {
                return this.questionnaireType;
            }

            @Nullable
            public final String getReservationId() {
                return this.reservationId;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @Nullable
            public final String getStatus() {
                return this.status;
            }

            public /* synthetic */ Success(c cVar, hq.e eVar, String str, Integer num, String str2, boolean z, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? hq.e.INFO : eVar, str, num, str2, z, str3, str4, str5);
            }
        }
    }

    void showQuestionnaire(@NotNull ShowQuestionnaire params);

    void submitForm(@NotNull SubmitForm params);
}

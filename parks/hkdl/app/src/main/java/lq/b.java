package lq;

import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import jv.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Llq/b;", "", "", "eventName", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getEventName", "()Ljava/lang/String;", "a", "b", "Llq/b$a;", "Llq/b$b;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class b {
    private final String eventName;

    public /* synthetic */ b(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private b(String str) {
        this.eventName = str;
    }

    public /* synthetic */ b(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? d.Submit.getEvent() : str, null);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Llq/b$a;", "Llq/b;", "Liv/a;", "state", "Liv/b;", "logType", "", "facilityId", "", "partySize", "questionnaireType", "", "acceptedNotificationsByPhone", "<init>", "(Liv/a;Liv/b;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)V", "Liv/a;", "getState", "()Liv/a;", "Liv/b;", "getLogType", "()Liv/b;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getPartySize", "()Ljava/lang/Integer;", "getQuestionnaireType", "Ljava/lang/Boolean;", "getAcceptedNotificationsByPhone", "()Ljava/lang/Boolean;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends b {
        private final Boolean acceptedNotificationsByPhone;
        private final String facilityId;
        private final iv.b logType;
        private final Integer partySize;
        private final String questionnaireType;
        private final iv.a state;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(iv.a aVar, iv.b bVar, String str, Integer num, String str2, Boolean bool) {
            Intrinsics.checkNotNullParameter(aVar, "state");
            Intrinsics.checkNotNullParameter(bVar, "logType");
            String str3 = null;
            super(str3, 1, str3);
            this.state = aVar;
            this.logType = bVar;
            this.facilityId = str;
            this.partySize = num;
            this.questionnaireType = str2;
            this.acceptedNotificationsByPhone = bool;
        }

        public /* synthetic */ a(iv.a aVar, iv.b bVar, String str, Integer num, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? iv.a.Begin : aVar, (i & 2) != 0 ? iv.b.INFO : bVar, str, num, str2, bool);
        }
    }

    /* JADX INFO: renamed from: lq.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b'\u0010\u001e¨\u0006("}, d2 = {"Llq/b$b;", "Llq/b;", "Liv/a;", "state", "Liv/b;", "logType", "Llq/a;", "errorType", "", HKDLProfileWebServices.WEB_MESSAGE_PARAM_ERROR_DESCRIPTION, "facilityId", "", "partySize", "questionnaireType", "", "acceptedNotificationsByPhone", "typeId", "<init>", "(Liv/a;Liv/b;Llq/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;)V", "Liv/a;", "getState", "()Liv/a;", "Liv/b;", "getLogType", "()Liv/b;", "Llq/a;", "getErrorType", "()Llq/a;", "Ljava/lang/String;", "getErrorDescription", "()Ljava/lang/String;", "getFacilityId", "Ljava/lang/Integer;", "getPartySize", "()Ljava/lang/Integer;", "getQuestionnaireType", "Z", "getAcceptedNotificationsByPhone", "()Z", "getTypeId", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0097b extends b {
        private final boolean acceptedNotificationsByPhone;
        private final String errorDescription;
        private final lq.a errorType;
        private final String facilityId;
        private final iv.b logType;
        private final Integer partySize;
        private final String questionnaireType;
        private final iv.a state;
        private final String typeId;

        /* JADX WARN: Illegal instructions before constructor call */
        public C0097b(iv.a aVar, iv.b bVar, lq.a aVar2, String str, String str2, Integer num, String str3, boolean z, String str4) {
            Intrinsics.checkNotNullParameter(aVar, "state");
            Intrinsics.checkNotNullParameter(bVar, "logType");
            Intrinsics.checkNotNullParameter(aVar2, "errorType");
            String str5 = null;
            super(str5, 1, str5);
            this.state = aVar;
            this.logType = bVar;
            this.errorType = aVar2;
            this.errorDescription = str;
            this.facilityId = str2;
            this.partySize = num;
            this.questionnaireType = str3;
            this.acceptedNotificationsByPhone = z;
            this.typeId = str4;
        }

        public /* synthetic */ C0097b(iv.a aVar, iv.b bVar, lq.a aVar2, String str, String str2, Integer num, String str3, boolean z, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? iv.a.Failure : aVar, (i & 2) != 0 ? iv.b.ERROR : bVar, aVar2, (i & 8) != 0 ? null : str, str2, num, str3, z, str4);
        }
    }
}

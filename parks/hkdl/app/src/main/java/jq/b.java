package jq;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\tB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0001\n¨\u0006\u000b"}, d2 = {"Ljq/b;", "", "", "eventName", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getEventName", "()Ljava/lang/String;", "a", "Ljq/b$a;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class b {
    private final String eventName;

    public /* synthetic */ b(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private b(String str) {
        this.eventName = str;
    }

    public /* synthetic */ b(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? jv.b.Initialization.getEvent() : str, null);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Ljq/b$a;", "Ljq/b;", "Liv/a;", "state", "Liv/b;", "logType", "", "facilityId", "confirmationNumber", "questionnaireType", "<init>", "(Liv/a;Liv/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Liv/a;", "getState", "()Liv/a;", "Liv/b;", "getLogType", "()Liv/b;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getConfirmationNumber", "getQuestionnaireType", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends b {
        private final String confirmationNumber;
        private final String facilityId;
        private final iv.b logType;
        private final String questionnaireType;
        private final iv.a state;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(iv.a aVar, iv.b bVar, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(aVar, "state");
            Intrinsics.checkNotNullParameter(bVar, "logType");
            String str4 = null;
            super(str4, 1, str4);
            this.state = aVar;
            this.logType = bVar;
            this.facilityId = str;
            this.confirmationNumber = str2;
            this.questionnaireType = str3;
        }

        public /* synthetic */ a(iv.a aVar, iv.b bVar, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? iv.a.Begin : aVar, (i & 2) != 0 ? iv.b.INFO : bVar, str, str2, str3);
        }
    }
}

package jq;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, d2 = {"Ljq/a;", "", "", "eventName", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getEventName", "()Ljava/lang/String;", "a", "c", "b", "Ljq/a$a;", "Ljq/a$b;", "Ljq/a$c;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class a {
    private final String eventName;

    public /* synthetic */ a(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private a(String str) {
        this.eventName = str;
    }

    public /* synthetic */ a(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? jv.b.CancelWalkUp.getEvent() : str, null);
    }

    /* JADX INFO: renamed from: jq.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Ljq/a$a;", "Ljq/a;", "Liv/a;", "state", "Liv/b;", "logType", "", "facilityId", "confirmationNumber", "<init>", "(Liv/a;Liv/b;Ljava/lang/String;Ljava/lang/String;)V", "Liv/a;", "getState", "()Liv/a;", "Liv/b;", "getLogType", "()Liv/b;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getConfirmationNumber", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0092a extends a {
        private final String confirmationNumber;
        private final String facilityId;
        private final iv.b logType;
        private final iv.a state;

        /* JADX WARN: Illegal instructions before constructor call */
        public C0092a(iv.a aVar, iv.b bVar, String str, String str2) {
            Intrinsics.checkNotNullParameter(aVar, "state");
            Intrinsics.checkNotNullParameter(bVar, "logType");
            String str3 = null;
            super(str3, 1, str3);
            this.state = aVar;
            this.logType = bVar;
            this.facilityId = str;
            this.confirmationNumber = str2;
        }

        public /* synthetic */ C0092a(iv.a aVar, iv.b bVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? iv.a.Begin : aVar, (i & 2) != 0 ? iv.b.INFO : bVar, str, str2);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Ljq/a$c;", "Ljq/a;", "Liv/a;", "state", "Liv/b;", "logType", "", "facilityId", "confirmationNumber", "<init>", "(Liv/a;Liv/b;Ljava/lang/String;Ljava/lang/String;)V", "Liv/a;", "getState", "()Liv/a;", "Liv/b;", "getLogType", "()Liv/b;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getConfirmationNumber", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends a {
        private final String confirmationNumber;
        private final String facilityId;
        private final iv.b logType;
        private final iv.a state;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(iv.a aVar, iv.b bVar, String str, String str2) {
            Intrinsics.checkNotNullParameter(aVar, "state");
            Intrinsics.checkNotNullParameter(bVar, "logType");
            String str3 = null;
            super(str3, 1, str3);
            this.state = aVar;
            this.logType = bVar;
            this.facilityId = str;
            this.confirmationNumber = str2;
        }

        public /* synthetic */ c(iv.a aVar, iv.b bVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? iv.a.Success : aVar, (i & 2) != 0 ? iv.b.INFO : bVar, str, str2);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Ljq/a$b;", "Ljq/a;", "Liv/a;", "state", "Liv/b;", "logType", "", "facilityId", "confirmationNumber", "", "throwable", "<init>", "(Liv/a;Liv/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "Liv/a;", "getState", "()Liv/a;", "Liv/b;", "getLogType", "()Liv/b;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getConfirmationNumber", "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends a {
        private final String confirmationNumber;
        private final String facilityId;
        private final iv.b logType;
        private final iv.a state;
        private final Throwable throwable;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(iv.a aVar, iv.b bVar, String str, String str2, Throwable th) {
            Intrinsics.checkNotNullParameter(aVar, "state");
            Intrinsics.checkNotNullParameter(bVar, "logType");
            String str3 = null;
            super(str3, 1, str3);
            this.state = aVar;
            this.logType = bVar;
            this.facilityId = str;
            this.confirmationNumber = str2;
            this.throwable = th;
        }

        public /* synthetic */ b(iv.a aVar, iv.b bVar, String str, String str2, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? iv.a.Failure : aVar, (i & 2) != 0 ? iv.b.ERROR : bVar, str, str2, th);
        }
    }
}

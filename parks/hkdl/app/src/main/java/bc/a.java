package bc;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \t2\u00020\u0001:\u0006\u0006\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lbc/a;", "", "Lbc/c;", "route", "<init>", "(Lbc/c;)V", "a", "Lbc/c;", "()Lbc/c;", "b", "c", "d", "e", "f", "Lbc/a$b;", "Lbc/a$c;", "Lbc/a$d;", "Lbc/a$e;", "Lbc/a$f;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final c route;

    /* JADX INFO: renamed from: bc.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lbc/a$a;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/assurance/internal/a$b$a;", "authorizing", "Lbc/a;", "b", "(Lcom/adobe/marketing/mobile/assurance/internal/a$b$a;)Lbc/a;", "Lcom/adobe/marketing/mobile/assurance/internal/a$b$c;", "disconnected", "c", "(Lcom/adobe/marketing/mobile/assurance/internal/a$b$c;)Lbc/a;", "Lcom/adobe/marketing/mobile/assurance/internal/a$b;", "sessionPhase", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/a$b;)Lbc/a;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final a b(com.adobe.marketing.mobile.assurance.internal.a.b.Authorizing authorizing) throws NoWhenBranchMatchedException {
            com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a assuranceAuthorization = authorizing.getAssuranceAuthorization();
            if (assuranceAuthorization instanceof com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.PinConnect) {
                return new PinDestination(new com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.PinConnect(((com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.PinConnect) authorizing.getAssuranceAuthorization()).getSessionId(), ((com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.PinConnect) authorizing.getAssuranceAuthorization()).getEnvironment()));
            }
            if (assuranceAuthorization instanceof com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.QuickConnect) {
                return new QuickConnectDestination(new com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.QuickConnect(((com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.QuickConnect) authorizing.getAssuranceAuthorization()).getEnvironment()));
            }
            throw new NoWhenBranchMatchedException();
        }

        private final a c(com.adobe.marketing.mobile.assurance.internal.a.b.Disconnected disconnected) {
            if (disconnected.getReconnecting()) {
                return e.c;
            }
            return disconnected.getError() != null ? new ErrorDestination(disconnected) : f.c;
        }

        public final a a(com.adobe.marketing.mobile.assurance.internal.a.b sessionPhase) {
            Intrinsics.checkNotNullParameter(sessionPhase, "sessionPhase");
            if (sessionPhase instanceof com.adobe.marketing.mobile.assurance.internal.a.b.Disconnected) {
                return c((com.adobe.marketing.mobile.assurance.internal.a.b.Disconnected) sessionPhase);
            }
            if (sessionPhase instanceof com.adobe.marketing.mobile.assurance.internal.a.b.Authorizing) {
                return b((com.adobe.marketing.mobile.assurance.internal.a.b.Authorizing) sessionPhase);
            }
            if (Intrinsics.areEqual(sessionPhase, com.adobe.marketing.mobile.assurance.internal.a.b.C0029b.a)) {
                return e.c;
            }
            throw new NoWhenBranchMatchedException();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: bc.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lbc/a$b;", "Lbc/a;", "Lcom/adobe/marketing/mobile/assurance/internal/a$b$c;", "disconnected", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/a$b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Lcom/adobe/marketing/mobile/assurance/internal/a$b$c;", "b", "()Lcom/adobe/marketing/mobile/assurance/internal/a$b$c;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class ErrorDestination extends a {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final com.adobe.marketing.mobile.assurance.internal.a.b.Disconnected disconnected;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorDestination(com.adobe.marketing.mobile.assurance.internal.a.b.Disconnected disconnected) {
            super(c.a.b, null);
            Intrinsics.checkNotNullParameter(disconnected, "disconnected");
            this.disconnected = disconnected;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final com.adobe.marketing.mobile.assurance.internal.a.b.Disconnected getDisconnected() {
            return this.disconnected;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorDestination) && Intrinsics.areEqual(this.disconnected, ((ErrorDestination) other).disconnected);
        }

        public int hashCode() {
            return this.disconnected.hashCode();
        }

        public String toString() {
            return "ErrorDestination(disconnected=" + this.disconnected + ')';
        }
    }

    /* JADX INFO: renamed from: bc.a$c, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lbc/a$c;", "Lbc/a;", "Lcom/adobe/marketing/mobile/assurance/internal/a$a$a;", "pinConnect", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/a$a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Lcom/adobe/marketing/mobile/assurance/internal/a$a$a;", "b", "()Lcom/adobe/marketing/mobile/assurance/internal/a$a$a;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class PinDestination extends a {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.PinConnect pinConnect;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PinDestination(com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.PinConnect pinConnect) {
            super(c.b.b, null);
            Intrinsics.checkNotNullParameter(pinConnect, "pinConnect");
            this.pinConnect = pinConnect;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.PinConnect getPinConnect() {
            return this.pinConnect;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PinDestination) && Intrinsics.areEqual(this.pinConnect, ((PinDestination) other).pinConnect);
        }

        public int hashCode() {
            return this.pinConnect.hashCode();
        }

        public String toString() {
            return "PinDestination(pinConnect=" + this.pinConnect + ')';
        }
    }

    /* JADX INFO: renamed from: bc.a$d, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lbc/a$d;", "Lbc/a;", "Lcom/adobe/marketing/mobile/assurance/internal/a$a$b;", "quickConnect", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/a$a$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Lcom/adobe/marketing/mobile/assurance/internal/a$a$b;", "b", "()Lcom/adobe/marketing/mobile/assurance/internal/a$a$b;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class QuickConnectDestination extends a {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.QuickConnect quickConnect;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QuickConnectDestination(com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.QuickConnect quickConnect) {
            super(c.C0017c.b, null);
            Intrinsics.checkNotNullParameter(quickConnect, "quickConnect");
            this.quickConnect = quickConnect;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final com.adobe.marketing.mobile.assurance.internal.a.AbstractC0026a.QuickConnect getQuickConnect() {
            return this.quickConnect;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof QuickConnectDestination) && Intrinsics.areEqual(this.quickConnect, ((QuickConnectDestination) other).quickConnect);
        }

        public int hashCode() {
            return this.quickConnect.hashCode();
        }

        public String toString() {
            return "QuickConnectDestination(quickConnect=" + this.quickConnect + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lbc/a$e;", "Lbc/a;", "<init>", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class e extends a {
        public static final e c = new e();

        private e() {
            super(c.d.b, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lbc/a$f;", "Lbc/a;", "<init>", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class f extends a {
        public static final f c = new f();

        private f() {
            super(c.e.b, null);
        }
    }

    public /* synthetic */ a(c cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getRoute() {
        return this.route;
    }

    private a(c cVar) {
        this.route = cVar;
    }
}

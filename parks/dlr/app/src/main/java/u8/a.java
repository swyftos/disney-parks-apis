package u8;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \t2\u00020\u0001:\u0006\u0006\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lic/a;", "", "Lic/c;", "route", "<init>", "(Lic/c;)V", "a", "Lic/c;", "()Lic/c;", "b", "c", "d", "e", "f", "Lic/a$b;", "Lic/a$c;", "Lic/a$d;", "Lic/a$e;", "Lic/a$f;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final c route;

    /* JADX INFO: renamed from: ic.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lic/a$a;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/assurance/internal/a$b$a;", "authorizing", "Lic/a;", "b", "(Lcom/adobe/marketing/mobile/assurance/internal/a$b$a;)Lic/a;", "Lcom/adobe/marketing/mobile/assurance/internal/a$b$c;", "disconnected", "c", "(Lcom/adobe/marketing/mobile/assurance/internal/a$b$c;)Lic/a;", "Lcom/adobe/marketing/mobile/assurance/internal/a$b;", "sessionPhase", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/a$b;)Lic/a;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final a b(com.adobe.marketing.mobile.assurance.internal.a.b.Authorizing authorizing) throws NoWhenBranchMatchedException {
            com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a assuranceAuthorization = authorizing.getAssuranceAuthorization();
            if (assuranceAuthorization instanceof com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.PinConnect) {
                return new PinDestination(new com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.PinConnect(((com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.PinConnect) authorizing.getAssuranceAuthorization()).getSessionId(), ((com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.PinConnect) authorizing.getAssuranceAuthorization()).getEnvironment()));
            }
            if (assuranceAuthorization instanceof com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.QuickConnect) {
                return new QuickConnectDestination(new com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.QuickConnect(((com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.QuickConnect) authorizing.getAssuranceAuthorization()).getEnvironment()));
            }
            throw new NoWhenBranchMatchedException();
        }

        private final a c(com.adobe.marketing.mobile.assurance.internal.a.b.Disconnected disconnected) {
            if (disconnected.getReconnecting()) {
                return e.c;
            }
            return disconnected.getError() != null ? new ErrorDestination(disconnected) : f.c;
        }

        @NotNull
        public final a a(@NotNull com.adobe.marketing.mobile.assurance.internal.a.b sessionPhase) {
            Intrinsics.checkNotNullParameter(sessionPhase, "sessionPhase");
            if (sessionPhase instanceof com.adobe.marketing.mobile.assurance.internal.a.b.Disconnected) {
                return c((com.adobe.marketing.mobile.assurance.internal.a.b.Disconnected) sessionPhase);
            }
            if (sessionPhase instanceof com.adobe.marketing.mobile.assurance.internal.a.b.Authorizing) {
                return b((com.adobe.marketing.mobile.assurance.internal.a.b.Authorizing) sessionPhase);
            }
            if (Intrinsics.areEqual(sessionPhase, com.adobe.marketing.mobile.assurance.internal.a.b.C0022b.a)) {
                return e.c;
            }
            throw new NoWhenBranchMatchedException();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: ic.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lic/a$b;", "Lic/a;", "Lcom/adobe/marketing/mobile/assurance/internal/a$b$c;", "disconnected", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/a$b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Lcom/adobe/marketing/mobile/assurance/internal/a$b$c;", "b", "()Lcom/adobe/marketing/mobile/assurance/internal/a$b$c;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class ErrorDestination extends a {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        private final com.adobe.marketing.mobile.assurance.internal.a.b.Disconnected disconnected;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorDestination(@NotNull com.adobe.marketing.mobile.assurance.internal.a.b.Disconnected disconnected) {
            super(c.a.b, null);
            Intrinsics.checkNotNullParameter(disconnected, "disconnected");
            this.disconnected = disconnected;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final com.adobe.marketing.mobile.assurance.internal.a.b.Disconnected getDisconnected() {
            return this.disconnected;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorDestination) && Intrinsics.areEqual(this.disconnected, ((ErrorDestination) other).disconnected);
        }

        public int hashCode() {
            return this.disconnected.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorDestination(disconnected=" + this.disconnected + ')';
        }
    }

    /* JADX INFO: renamed from: ic.a$c, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lic/a$c;", "Lic/a;", "Lcom/adobe/marketing/mobile/assurance/internal/a$a$a;", "pinConnect", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/a$a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Lcom/adobe/marketing/mobile/assurance/internal/a$a$a;", "b", "()Lcom/adobe/marketing/mobile/assurance/internal/a$a$a;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class PinDestination extends a {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        private final com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.PinConnect pinConnect;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PinDestination(@NotNull com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.PinConnect pinConnect) {
            super(c.b.b, null);
            Intrinsics.checkNotNullParameter(pinConnect, "pinConnect");
            this.pinConnect = pinConnect;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.PinConnect getPinConnect() {
            return this.pinConnect;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PinDestination) && Intrinsics.areEqual(this.pinConnect, ((PinDestination) other).pinConnect);
        }

        public int hashCode() {
            return this.pinConnect.hashCode();
        }

        @NotNull
        public String toString() {
            return "PinDestination(pinConnect=" + this.pinConnect + ')';
        }
    }

    /* JADX INFO: renamed from: ic.a$d, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lic/a$d;", "Lic/a;", "Lcom/adobe/marketing/mobile/assurance/internal/a$a$b;", "quickConnect", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/a$a$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Lcom/adobe/marketing/mobile/assurance/internal/a$a$b;", "b", "()Lcom/adobe/marketing/mobile/assurance/internal/a$a$b;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class QuickConnectDestination extends a {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        private final com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.QuickConnect quickConnect;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QuickConnectDestination(@NotNull com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.QuickConnect quickConnect) {
            super(c.C0050c.b, null);
            Intrinsics.checkNotNullParameter(quickConnect, "quickConnect");
            this.quickConnect = quickConnect;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.QuickConnect getQuickConnect() {
            return this.quickConnect;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof QuickConnectDestination) && Intrinsics.areEqual(this.quickConnect, ((QuickConnectDestination) other).quickConnect);
        }

        public int hashCode() {
            return this.quickConnect.hashCode();
        }

        @NotNull
        public String toString() {
            return "QuickConnectDestination(quickConnect=" + this.quickConnect + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lic/a$e;", "Lic/a;", "<init>", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class e extends a {

        @NotNull
        public static final e c = new e();

        private e() {
            super(c.d.b, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lic/a$f;", "Lic/a;", "<init>", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class f extends a {

        @NotNull
        public static final f c = new f();

        private f() {
            super(c.e.b, null);
        }
    }

    public /* synthetic */ a(c cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getRoute() {
        return this.route;
    }

    private a(c cVar) {
        this.route = cVar;
    }
}

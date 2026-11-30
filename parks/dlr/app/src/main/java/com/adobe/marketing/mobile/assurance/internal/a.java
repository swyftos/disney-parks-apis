package com.adobe.marketing.mobile.assurance.internal;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.v4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0003\u000f\u0014\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\u0003R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R&\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/a;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/assurance/internal/a$b;", "sessionPhase", "", "e", "(Lcom/adobe/marketing/mobile/assurance/internal/a$b;)V", "Lcom/adobe/marketing/mobile/assurance/internal/j;", "level", "", "status", "d", "(Lcom/adobe/marketing/mobile/assurance/internal/j;Ljava/lang/String;)V", "a", "Ln1/b2;", "Ln1/b2;", "_sessionPhase", "Ln1/v4;", "b", "Ln1/v4;", "()Ln1/v4;", "", "Lcom/adobe/marketing/mobile/assurance/internal/a$c;", "c", "_statusLogs", "statusLogs", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final b2<b> _sessionPhase;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final v4<b> sessionPhase;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final b2<List<StatusLog>> _statusLogs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final v4<List<StatusLog>> statusLogs;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/a$a;", "", "<init>", "()V", "a", "b", "Lcom/adobe/marketing/mobile/assurance/internal/a$a$a;", "Lcom/adobe/marketing/mobile/assurance/internal/a$a$b;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class AbstractC0019a {

        /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.a$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/a$a$a;", "Lcom/adobe/marketing/mobile/assurance/internal/a$a;", "", "sessionId", "Lcom/adobe/marketing/mobile/assurance/internal/g;", "environment", "<init>", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/assurance/internal/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lcom/adobe/marketing/mobile/assurance/internal/g;", "()Lcom/adobe/marketing/mobile/assurance/internal/g;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class PinConnect extends AbstractC0019a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            private final String sessionId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            private final g environment;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PinConnect(@NotNull String str, @NotNull g gVar) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "sessionId");
                Intrinsics.checkNotNullParameter(gVar, "environment");
                this.sessionId = str;
                this.environment = gVar;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final g getEnvironment() {
                return this.environment;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PinConnect)) {
                    return false;
                }
                PinConnect pinConnect = (PinConnect) other;
                return Intrinsics.areEqual(this.sessionId, pinConnect.sessionId) && this.environment == pinConnect.environment;
            }

            public int hashCode() {
                return (this.sessionId.hashCode() * 31) + this.environment.hashCode();
            }

            @NotNull
            public String toString() {
                return "PinConnect(sessionId=" + this.sessionId + ", environment=" + this.environment + ')';
            }
        }

        /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.a$a$b, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/a$a$b;", "Lcom/adobe/marketing/mobile/assurance/internal/a$a;", "Lcom/adobe/marketing/mobile/assurance/internal/g;", "environment", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adobe/marketing/mobile/assurance/internal/g;", "()Lcom/adobe/marketing/mobile/assurance/internal/g;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class QuickConnect extends AbstractC0019a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            private final g environment;

            /* JADX WARN: Illegal instructions before constructor call */
            public QuickConnect() {
                g gVar = null;
                this(gVar, 1, gVar);
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final g getEnvironment() {
                return this.environment;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof QuickConnect) && this.environment == ((QuickConnect) other).environment;
            }

            public int hashCode() {
                return this.environment.hashCode();
            }

            @NotNull
            public String toString() {
                return "QuickConnect(environment=" + this.environment + ')';
            }

            public /* synthetic */ QuickConnect(g gVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? g.PROD : gVar);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public QuickConnect(@NotNull g gVar) {
                super(null);
                Intrinsics.checkNotNullParameter(gVar, "environment");
                this.environment = gVar;
            }
        }

        public /* synthetic */ AbstractC0019a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private AbstractC0019a() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/a$b;", "", "<init>", "()V", "a", "b", "c", "Lcom/adobe/marketing/mobile/assurance/internal/a$b$a;", "Lcom/adobe/marketing/mobile/assurance/internal/a$b$b;", "Lcom/adobe/marketing/mobile/assurance/internal/a$b$c;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.a$b$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/a$b$a;", "Lcom/adobe/marketing/mobile/assurance/internal/a$b;", "Lcom/adobe/marketing/mobile/assurance/internal/a$a;", "assuranceAuthorization", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adobe/marketing/mobile/assurance/internal/a$a;", "()Lcom/adobe/marketing/mobile/assurance/internal/a$a;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Authorizing extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            private final AbstractC0019a assuranceAuthorization;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Authorizing(@NotNull AbstractC0019a abstractC0019a) {
                super(null);
                Intrinsics.checkNotNullParameter(abstractC0019a, "assuranceAuthorization");
                this.assuranceAuthorization = abstractC0019a;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final AbstractC0019a getAssuranceAuthorization() {
                return this.assuranceAuthorization;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Authorizing) && Intrinsics.areEqual(this.assuranceAuthorization, ((Authorizing) other).assuranceAuthorization);
            }

            public int hashCode() {
                return this.assuranceAuthorization.hashCode();
            }

            @NotNull
            public String toString() {
                return "Authorizing(assuranceAuthorization=" + this.assuranceAuthorization + ')';
            }
        }

        /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.a$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/a$b$b;", "Lcom/adobe/marketing/mobile/assurance/internal/a$b;", "<init>", "()V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class C0022b extends b {

            @NotNull
            public static final C0022b a = new C0022b();

            private C0022b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.a$b$c, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/a$b$c;", "Lcom/adobe/marketing/mobile/assurance/internal/a$b;", "Lcom/adobe/marketing/mobile/assurance/internal/f;", "error", "", "reconnecting", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/f;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adobe/marketing/mobile/assurance/internal/f;", "()Lcom/adobe/marketing/mobile/assurance/internal/f;", "b", "Z", "()Z", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Disconnected extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            private final f error;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final boolean reconnecting;

            public /* synthetic */ Disconnected(f fVar, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : fVar, (i & 2) != 0 ? false : z);
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final f getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getReconnecting() {
                return this.reconnecting;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Disconnected)) {
                    return false;
                }
                Disconnected disconnected = (Disconnected) other;
                return this.error == disconnected.error && this.reconnecting == disconnected.reconnecting;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [int] */
            /* JADX WARN: Type inference failed for: r1v2, types: [int] */
            /* JADX WARN: Type inference failed for: r1v3 */
            /* JADX WARN: Type inference failed for: r1v4 */
            public int hashCode() {
                f fVar = this.error;
                int iHashCode = (fVar == null ? 0 : fVar.hashCode()) * 31;
                boolean z = this.reconnecting;
                ?? r1 = z;
                if (z) {
                    r1 = 1;
                }
                return iHashCode + r1;
            }

            @NotNull
            public String toString() {
                return "Disconnected(error=" + this.error + ", reconnecting=" + this.reconnecting + ')';
            }

            public Disconnected(@Nullable f fVar, boolean z) {
                super(null);
                this.error = fVar;
                this.reconnecting = z;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.a$c, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/a$c;", "", "Lcom/adobe/marketing/mobile/assurance/internal/j;", "level", "", "message", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/j;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adobe/marketing/mobile/assurance/internal/j;", "()Lcom/adobe/marketing/mobile/assurance/internal/j;", "b", "Ljava/lang/String;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class StatusLog {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final j level;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final String message;

        public StatusLog(@NotNull j jVar, @NotNull String str) {
            Intrinsics.checkNotNullParameter(jVar, "level");
            Intrinsics.checkNotNullParameter(str, "message");
            this.level = jVar;
            this.message = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final j getLevel() {
            return this.level;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StatusLog)) {
                return false;
            }
            StatusLog statusLog = (StatusLog) other;
            return this.level == statusLog.level && Intrinsics.areEqual(this.message, statusLog.message);
        }

        public int hashCode() {
            return (this.level.hashCode() * 31) + this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "StatusLog(level=" + this.level + ", message=" + this.message + ')';
        }
    }

    public a() {
        f fVar = null;
        b2<b> b2VarI = j4.i(new b.Disconnected(fVar, false, 3, fVar), (i4) null, 2, (Object) null);
        this._sessionPhase = b2VarI;
        this.sessionPhase = b2VarI;
        b2<List<StatusLog>> b2VarI2 = j4.i(CollectionsKt.emptyList(), (i4) null, 2, (Object) null);
        this._statusLogs = b2VarI2;
        this.statusLogs = b2VarI2;
    }

    public final void a() {
        this._statusLogs.setValue(CollectionsKt.emptyList());
    }

    @NotNull
    public final v4<b> b() {
        return this.sessionPhase;
    }

    @NotNull
    public final v4<List<StatusLog>> c() {
        return this.statusLogs;
    }

    @JvmName(name = "logStatus")
    public final void d(@NotNull j level, @NotNull String status) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(status, "status");
        b2<List<StatusLog>> b2Var = this._statusLogs;
        b2Var.setValue(CollectionsKt.plus((Collection) b2Var.getValue(), new StatusLog(level, status)));
    }

    @JvmName(name = "onSessionPhaseChange")
    public final void e(@NotNull b sessionPhase) {
        Intrinsics.checkNotNullParameter(sessionPhase, "sessionPhase");
        this._sessionPhase.setValue(sessionPhase);
    }
}

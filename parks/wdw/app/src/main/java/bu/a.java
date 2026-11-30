package bu;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lbu/a;", "", "<init>", "()V", "a", "b", "Lbu/a$a;", "Lbu/a$b;", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: bu.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lbu/a$a;", "Lbu/a;", "<init>", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0002a extends a {

        @NotNull
        public static final C0002a INSTANCE = new C0002a();

        private C0002a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: bu.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lbu/a$b;", "Lbu/a;", "Lbu/a$b$a;", "status", "<init>", "(Lbu/a$b$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lbu/a$b$a;", "a", "()Lbu/a$b$a;", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Disconnected extends a {

        @Nullable
        private final AbstractC0003a status;

        /* JADX INFO: renamed from: bu.a$b$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lbu/a$b$a;", "", "<init>", "()V", "c", "b", "d", "a", "e", "Lbu/a$b$a$a;", "Lbu/a$b$a$b;", "Lbu/a$b$a$c;", "Lbu/a$b$a$d;", "Lbu/a$b$a$e;", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class AbstractC0003a {

            /* JADX INFO: renamed from: bu.a$b$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lbu/a$b$a$a;", "Lbu/a$b$a;", "<init>", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class C0004a extends AbstractC0003a {

                @NotNull
                public static final C0004a INSTANCE = new C0004a();

                private C0004a() {
                    super(null);
                }
            }

            /* JADX INFO: renamed from: bu.a$b$a$b, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lbu/a$b$a$b;", "Lbu/a$b$a;", "<init>", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class C0005b extends AbstractC0003a {

                @NotNull
                public static final C0005b INSTANCE = new C0005b();

                private C0005b() {
                    super(null);
                }
            }

            /* JADX INFO: renamed from: bu.a$b$a$c */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lbu/a$b$a$c;", "Lbu/a$b$a;", "<init>", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class c extends AbstractC0003a {

                @NotNull
                public static final c INSTANCE = new c();

                private c() {
                    super(null);
                }
            }

            /* JADX INFO: renamed from: bu.a$b$a$d */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lbu/a$b$a$d;", "Lbu/a$b$a;", "<init>", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class d extends AbstractC0003a {

                @NotNull
                public static final d INSTANCE = new d();

                private d() {
                    super(null);
                }
            }

            /* JADX INFO: renamed from: bu.a$b$a$e, reason: from toString */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\n¨\u0006\u0012"}, d2 = {"Lbu/a$b$a$e;", "Lbu/a$b$a;", "", "status", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getStatus", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Unknown extends AbstractC0003a {
                private final int status;

                public Unknown(int i) {
                    super(null);
                    this.status = i;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Unknown) && this.status == ((Unknown) other).status;
                }

                public int hashCode() {
                    return Integer.hashCode(this.status);
                }

                @NotNull
                public String toString() {
                    return "Unknown(status=" + this.status + ")";
                }
            }

            public /* synthetic */ AbstractC0003a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private AbstractC0003a() {
            }
        }

        public Disconnected(@Nullable AbstractC0003a abstractC0003a) {
            super(null);
            this.status = abstractC0003a;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final AbstractC0003a getStatus() {
            return this.status;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Disconnected) && Intrinsics.areEqual(this.status, ((Disconnected) other).status);
        }

        public int hashCode() {
            AbstractC0003a abstractC0003a = this.status;
            if (abstractC0003a == null) {
                return 0;
            }
            return abstractC0003a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Disconnected(status=" + this.status + ")";
        }

        public /* synthetic */ Disconnected(AbstractC0003a abstractC0003a, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : abstractC0003a);
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private a() {
    }
}

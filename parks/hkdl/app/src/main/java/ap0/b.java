package ap0;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import yo0.g;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0016\u0012\tJ\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lap0/b;", "", "Lyo0/c$a;", "Lyo0/c;", "pos", "", "d", "(Lyo0/c$a;)I", "", "c", "(Lyo0/c$a;)Z", "f", "()Z", "Lzo0/b;", "currentConstraints", "Lap0/b$c;", "e", "(Lyo0/c$a;Lzo0/b;)Lap0/b$c;", "b", "()Lzo0/b;", "Lap0/b$a;", "action", "a", "(Lap0/b$a;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public interface b {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lap0/b$a;", "", "<init>", "(Ljava/lang/String;I)V", "Lyo0/g$a;", "Lyo0/g;", "marker", "Lno0/a;", "type", "", "doAction", "(Lyo0/g$a;Lno0/a;)V", "DONE", "DROP", Constants.DEFAULT, "NOTHING", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class a {
        public static final a DONE = new C0006b("DONE", 0);
        public static final a DROP = new c("DROP", 1);
        public static final a DEFAULT = new C0005a(Constants.DEFAULT, 2);
        public static final a NOTHING = new d("NOTHING", 3);
        private static final /* synthetic */ a[] $VALUES = $values();

        /* JADX INFO: renamed from: ap0.b$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0001\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lap0/b$a$a;", "Lap0/b$a;", "Lyo0/g$a;", "Lyo0/g;", "marker", "Lno0/a;", "type", "", "doAction", "(Lyo0/g$a;Lno0/a;)V", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
        static final class C0005a extends a {
            C0005a(String str, int i) {
                super(str, i, null);
            }

            @Override // ap0.b.a
            public void doAction(g.a marker, no0.a type) {
                Intrinsics.checkNotNullParameter(marker, "marker");
                Intrinsics.checkNotNullParameter(type, "type");
                throw new UnsupportedOperationException("Should not be invoked");
            }
        }

        /* JADX INFO: renamed from: ap0.b$a$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0001\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lap0/b$a$b;", "Lap0/b$a;", "Lyo0/g$a;", "Lyo0/g;", "marker", "Lno0/a;", "type", "", "doAction", "(Lyo0/g$a;Lno0/a;)V", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
        static final class C0006b extends a {
            C0006b(String str, int i) {
                super(str, i, null);
            }

            @Override // ap0.b.a
            public void doAction(g.a marker, no0.a type) {
                Intrinsics.checkNotNullParameter(marker, "marker");
                Intrinsics.checkNotNullParameter(type, "type");
                marker.a(type);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0001\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lap0/b$a$c;", "Lap0/b$a;", "Lyo0/g$a;", "Lyo0/g;", "marker", "Lno0/a;", "type", "", "doAction", "(Lyo0/g$a;Lno0/a;)V", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
        static final class c extends a {
            c(String str, int i) {
                super(str, i, null);
            }

            @Override // ap0.b.a
            public void doAction(g.a marker, no0.a type) {
                Intrinsics.checkNotNullParameter(marker, "marker");
                Intrinsics.checkNotNullParameter(type, "type");
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0001\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lap0/b$a$d;", "Lap0/b$a;", "Lyo0/g$a;", "Lyo0/g;", "marker", "Lno0/a;", "type", "", "doAction", "(Lyo0/g$a;Lno0/a;)V", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
        static final class d extends a {
            d(String str, int i) {
                super(str, i, null);
            }

            @Override // ap0.b.a
            public void doAction(g.a marker, no0.a type) {
                Intrinsics.checkNotNullParameter(marker, "marker");
                Intrinsics.checkNotNullParameter(type, "type");
            }
        }

        private static final /* synthetic */ a[] $values() {
            return new a[]{DONE, DROP, DEFAULT, NOTHING};
        }

        public /* synthetic */ a(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i);
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public abstract void doAction(g.a marker, no0.a type);

        private a(String str, int i) {
            super(str, i);
        }
    }

    /* JADX INFO: renamed from: ap0.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lap0/b$b;", "", "<init>", "(Ljava/lang/String;I)V", "PROPAGATE", "CANCEL", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public enum EnumC0007b {
        PROPAGATE,
        CANCEL
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u000b2\u00020\u0001:\u0001\tB!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lap0/b$c;", "", "Lap0/b$a;", "childrenAction", "selfAction", "Lap0/b$b;", "eventAction", "<init>", "(Lap0/b$a;Lap0/b$a;Lap0/b$b;)V", "a", "Lap0/b$a;", "d", "()Lap0/b$a;", "b", "f", "c", "Lap0/b$b;", "e", "()Lap0/b$b;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final c e;
        private static final c f;
        private static final c g;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final a childrenAction;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final a selfAction;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final EnumC0007b eventAction;

        /* JADX INFO: renamed from: ap0.b$c$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lap0/b$c$a;", "", "<init>", "()V", "Lap0/b$c;", "PASS", "Lap0/b$c;", "c", "()Lap0/b$c;", "CANCEL", "a", Constants.DEFAULT, "b", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final c a() {
                return c.f;
            }

            public final c b() {
                return c.g;
            }

            public final c c() {
                return c.e;
            }

            private Companion() {
            }
        }

        static {
            a aVar = a.NOTHING;
            EnumC0007b enumC0007b = EnumC0007b.PROPAGATE;
            e = new c(aVar, aVar, enumC0007b);
            f = new c(aVar, aVar, EnumC0007b.CANCEL);
            g = new c(a.DEFAULT, a.DONE, enumC0007b);
        }

        public c(a childrenAction, a selfAction, EnumC0007b eventAction) {
            Intrinsics.checkNotNullParameter(childrenAction, "childrenAction");
            Intrinsics.checkNotNullParameter(selfAction, "selfAction");
            Intrinsics.checkNotNullParameter(eventAction, "eventAction");
            this.childrenAction = childrenAction;
            this.selfAction = selfAction;
            this.eventAction = eventAction;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final a getChildrenAction() {
            return this.childrenAction;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final EnumC0007b getEventAction() {
            return this.eventAction;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final a getSelfAction() {
            return this.selfAction;
        }
    }

    boolean a(a action);

    zo0.b b();

    boolean c(yo0.c.a pos);

    int d(yo0.c.a pos);

    c e(yo0.c.a pos, zo0.b currentConstraints);

    boolean f();
}

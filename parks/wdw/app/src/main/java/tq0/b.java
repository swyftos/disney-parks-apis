package tq0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rq0.g;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0012\t\u0006J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ltq0/b;", "", "Lrq0/c$a;", "Lrq0/c;", "pos", "", "c", "(Lrq0/c$a;)I", "", "b", "(Lrq0/c$a;)Z", "f", "()Z", "Lsq0/b;", "currentConstraints", "Ltq0/b$c;", "e", "(Lrq0/c$a;Lsq0/b;)Ltq0/b$c;", "a", "()Lsq0/b;", "Ltq0/b$a;", "action", "d", "(Ltq0/b$a;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public interface b {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Ltq0/b$a;", "", "<init>", "(Ljava/lang/String;I)V", "Lrq0/g$a;", "Lrq0/g;", "marker", "Lgq0/a;", EADetailsManagerImpl.TYPE, "", "doAction", "(Lrq0/g$a;Lgq0/a;)V", "DONE", "DROP", "DEFAULT", "NOTHING", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class a {
        public static final a DONE = new C0105b("DONE", 0);
        public static final a DROP = new c("DROP", 1);
        public static final a DEFAULT = new C0104a("DEFAULT", 2);
        public static final a NOTHING = new d("NOTHING", 3);
        private static final /* synthetic */ a[] $VALUES = $values();

        /* JADX INFO: renamed from: tq0.b$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0001\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ltq0/b$a$a;", "Ltq0/b$a;", "Lrq0/g$a;", "Lrq0/g;", "marker", "Lgq0/a;", EADetailsManagerImpl.TYPE, "", "doAction", "(Lrq0/g$a;Lgq0/a;)V", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
        static final class C0104a extends a {
            C0104a(String str, int i) {
                super(str, i, null);
            }

            @Override // tq0.b.a
            public void doAction(@NotNull g.a marker, @NotNull gq0.a type) {
                Intrinsics.checkNotNullParameter(marker, "marker");
                Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
                throw new UnsupportedOperationException("Should not be invoked");
            }
        }

        /* JADX INFO: renamed from: tq0.b$a$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0001\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ltq0/b$a$b;", "Ltq0/b$a;", "Lrq0/g$a;", "Lrq0/g;", "marker", "Lgq0/a;", EADetailsManagerImpl.TYPE, "", "doAction", "(Lrq0/g$a;Lgq0/a;)V", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
        static final class C0105b extends a {
            C0105b(String str, int i) {
                super(str, i, null);
            }

            @Override // tq0.b.a
            public void doAction(@NotNull g.a marker, @NotNull gq0.a type) {
                Intrinsics.checkNotNullParameter(marker, "marker");
                Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
                marker.a(type);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0001\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ltq0/b$a$c;", "Ltq0/b$a;", "Lrq0/g$a;", "Lrq0/g;", "marker", "Lgq0/a;", EADetailsManagerImpl.TYPE, "", "doAction", "(Lrq0/g$a;Lgq0/a;)V", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
        static final class c extends a {
            c(String str, int i) {
                super(str, i, null);
            }

            @Override // tq0.b.a
            public void doAction(@NotNull g.a marker, @NotNull gq0.a type) {
                Intrinsics.checkNotNullParameter(marker, "marker");
                Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0001\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ltq0/b$a$d;", "Ltq0/b$a;", "Lrq0/g$a;", "Lrq0/g;", "marker", "Lgq0/a;", EADetailsManagerImpl.TYPE, "", "doAction", "(Lrq0/g$a;Lgq0/a;)V", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
        static final class d extends a {
            d(String str, int i) {
                super(str, i, null);
            }

            @Override // tq0.b.a
            public void doAction(@NotNull g.a marker, @NotNull gq0.a type) {
                Intrinsics.checkNotNullParameter(marker, "marker");
                Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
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

        public abstract void doAction(@NotNull g.a marker, @NotNull gq0.a type);

        private a(String str, int i) {
            super(str, i);
        }
    }

    /* JADX INFO: renamed from: tq0.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Ltq0/b$b;", "", "<init>", "(Ljava/lang/String;I)V", "PROPAGATE", "CANCEL", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public enum EnumC0106b {
        PROPAGATE,
        CANCEL
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u000b2\u00020\u0001:\u0001\tB!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ltq0/b$c;", "", "Ltq0/b$a;", "childrenAction", "selfAction", "Ltq0/b$b;", "eventAction", "<init>", "(Ltq0/b$a;Ltq0/b$a;Ltq0/b$b;)V", "a", "Ltq0/b$a;", "d", "()Ltq0/b$a;", "b", "f", "c", "Ltq0/b$b;", "e", "()Ltq0/b$b;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private static final c e;

        @NotNull
        private static final c f;

        @NotNull
        private static final c g;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final a childrenAction;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final a selfAction;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final EnumC0106b eventAction;

        /* JADX INFO: renamed from: tq0.b$c$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Ltq0/b$c$a;", "", "<init>", "()V", "Ltq0/b$c;", "PASS", "Ltq0/b$c;", "c", "()Ltq0/b$c;", "CANCEL", "a", "DEFAULT", "b", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final c a() {
                return c.f;
            }

            @NotNull
            public final c b() {
                return c.g;
            }

            @NotNull
            public final c c() {
                return c.e;
            }

            private Companion() {
            }
        }

        static {
            a aVar = a.NOTHING;
            EnumC0106b enumC0106b = EnumC0106b.PROPAGATE;
            e = new c(aVar, aVar, enumC0106b);
            f = new c(aVar, aVar, EnumC0106b.CANCEL);
            g = new c(a.DEFAULT, a.DONE, enumC0106b);
        }

        public c(@NotNull a aVar, @NotNull a aVar2, @NotNull EnumC0106b enumC0106b) {
            Intrinsics.checkNotNullParameter(aVar, "childrenAction");
            Intrinsics.checkNotNullParameter(aVar2, "selfAction");
            Intrinsics.checkNotNullParameter(enumC0106b, "eventAction");
            this.childrenAction = aVar;
            this.selfAction = aVar2;
            this.eventAction = enumC0106b;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final a getChildrenAction() {
            return this.childrenAction;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final EnumC0106b getEventAction() {
            return this.eventAction;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final a getSelfAction() {
            return this.selfAction;
        }
    }

    @NotNull
    sq0.b a();

    boolean b(@NotNull rq0.c.a pos);

    int c(@NotNull rq0.c.a pos);

    boolean d(@NotNull a action);

    @NotNull
    c e(@NotNull rq0.c.a pos, @NotNull sq0.b currentConstraints);

    boolean f();
}

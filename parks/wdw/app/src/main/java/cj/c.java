package cj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\r\u0018\u0000 \u00162\u00020\u0001:\u0001\u0014B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\tJ#\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\tJ#\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcj/c;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "tag", "<init>", "(Ljava/lang/String;)V", "message", ResidentOffersDataFactory.EMPTY_STRING, "f", "(Ljava/lang/String;)Lkotlin/Unit;", ResidentOffersDataFactory.EMPTY_STRING, "t", "g", "(Ljava/lang/Throwable;Ljava/lang/String;)Lkotlin/Unit;", "j", "l", "m", "h", "i", "k", "a", "Ljava/lang/String;", "b", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final b c;

    @NotNull
    private static b.f d;

    @Nullable
    private static a e;

    @NotNull
    private static gj.b f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String tag;

    /* JADX INFO: renamed from: cj.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\fR(\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b#\u0010\u0003\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcj/c$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "tag", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Lcj/b$d;", "logLevel", ResidentOffersDataFactory.EMPTY_STRING, "f", "(Lcj/b$d;)V", "Lcj/b$f;", "printer", "Lcj/b$f;", "getPrinter", "()Lcj/b$f;", "g", "(Lcj/b$f;)V", "getPrinter$annotations", "Lcj/a;", "debugLogWriter", "Lcj/a;", "d", "()Lcj/a;", "e", "(Lcj/a;)V", "Lgj/b;", "buildConfigInstantiable", "Lgj/b;", "c", "()Lgj/b;", "setBuildConfigInstantiable", "(Lgj/b;)V", "getBuildConfigInstantiable$annotations", "TAG_CS_LIB", "Ljava/lang/String;", "Lcj/b;", "logPrinter", "Lcj/b;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String tag) {
            return "CSLIB|" + tag;
        }

        @NotNull
        public final gj.b c() {
            return c.f;
        }

        @Nullable
        public final a d() {
            return c.e;
        }

        public final void e(a aVar) {
            c.e = aVar;
        }

        @JvmStatic
        public final void f(b.d logLevel) {
            Intrinsics.checkNotNullParameter(logLevel, "logLevel");
            g((c().c() || logLevel == b.d.DEBUG) ? c.c.b(b.d.DEBUG) : c.c.b(logLevel));
        }

        public final void g(b.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "<set-?>");
            c.d = fVar;
        }

        private Companion() {
        }
    }

    static {
        b bVar = new b();
        c = bVar;
        d = bVar.b(b.d.PUBLIC);
        f = new gj.b();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c() {
        String str = null;
        this(str, 1, str);
    }

    @Nullable
    public final Unit f(String message) {
        if (message == null) {
            return null;
        }
        d.d(this.tag, message);
        a aVar = e;
        if (aVar == null) {
            return null;
        }
        a.c(aVar, "DEBUG", this.tag, message, null, 8, null);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit g(Throwable t, String message) {
        if (t == null || message == null) {
            return null;
        }
        d.d(this.tag, message, t);
        a aVar = e;
        if (aVar == null) {
            return null;
        }
        aVar.b("DEBUG", this.tag, message, t);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit h(String message) {
        if (message == null) {
            return null;
        }
        d.a(this.tag, message);
        a aVar = e;
        if (aVar == null) {
            return null;
        }
        a.c(aVar, "ERROR", this.tag, message, null, 8, null);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit i(Throwable t, String message) {
        if (t == null || message == null) {
            return null;
        }
        d.e(this.tag, message, t);
        a aVar = e;
        if (aVar == null) {
            return null;
        }
        aVar.b("ERROR", this.tag, message, t);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit j(String message) {
        if (message == null) {
            return null;
        }
        d.c(this.tag, message);
        a aVar = e;
        if (aVar == null) {
            return null;
        }
        a.c(aVar, "INFO", this.tag, message, null, 8, null);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit k(String message) {
        if (message == null) {
            return null;
        }
        d.b("CSLIB", message);
        a aVar = e;
        if (aVar == null) {
            return null;
        }
        a.c(aVar, "PUBLIC", this.tag, message, null, 8, null);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit l(String message) {
        if (message == null) {
            return null;
        }
        d.w(this.tag, message);
        a aVar = e;
        if (aVar == null) {
            return null;
        }
        a.c(aVar, "WARN", this.tag, message, null, 8, null);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit m(Throwable t, String message) {
        if (t == null || message == null) {
            return null;
        }
        d.w(this.tag, message, t);
        a aVar = e;
        if (aVar == null) {
            return null;
        }
        aVar.b("WARN", this.tag, message, t);
        return Unit.INSTANCE;
    }

    public c(String str) {
        this.tag = str == null ? "CSLIB" : INSTANCE.b(str);
    }

    public /* synthetic */ c(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}

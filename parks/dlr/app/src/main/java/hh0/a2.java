package hh0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001)B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J'\u0010\u0019\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u0015J'\u0010\u001c\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u001c\u0010(\u001a\n &*\u0004\u0018\u00010%0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010'¨\u0006*"}, d2 = {"Lhh0/a2;", "Lr9/d$a;", "", "name", "", "minDestructiveVersion", "callback", "<init>", "(Ljava/lang/String;ILr9/d$a;)V", "Lr9/c;", "db", "Lkotlin/Function0;", "", "l", "(Lr9/c;Lkotlin/jvm/functions/Function0;)V", "Ljava/util/logging/Level;", MyPlansAnalytics.ACTION_STACK_LEVEL, "message", "m", "(Ljava/util/logging/Level;Ljava/lang/String;)V", "b", "(Lr9/c;)V", "d", "oldVersion", "newVersion", "g", "(Lr9/c;II)V", "f", "e", "c", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "I", "getMinDestructiveVersion", "()I", "Lr9/d$a;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "Ljava/util/logging/Logger;", "logger", "a", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a2 extends r9.d.a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final String name;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int minDestructiveVersion;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final r9.d.a callback;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(@Nullable String str, int i, @NotNull r9.d.a aVar) {
        super(aVar.a);
        Intrinsics.checkNotNullParameter(aVar, "callback");
        this.name = str;
        this.minDestructiveVersion = i;
        this.callback = aVar;
        this.logger = Logger.getLogger("DestructiveCallback");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void l(r9.c db, Function0<Unit> callback) throws Exception {
        try {
            callback.invoke();
        } catch (Exception e) {
            boolean z = db.getVersion() >= this.minDestructiveVersion;
            if (z) {
                Level level = Level.WARNING;
                Intrinsics.checkNotNullExpressionValue(level, "WARNING");
                m(level, "Falling back to onCorruption callback: " + e);
                c(db);
                throw e;
            }
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            Level level2 = Level.WARNING;
            Intrinsics.checkNotNullExpressionValue(level2, "WARNING");
            m(level2, "Throwing exception: " + e);
            throw e;
        }
    }

    private final void m(Level level, String message) {
        this.logger.log(level, EADetailsManagerImpl.OPENING_TOKEN + this.name + "] " + message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(a2 a2Var, r9.c cVar) {
        Level level = Level.INFO;
        Intrinsics.checkNotNullExpressionValue(level, "INFO");
        a2Var.m(level, "onCreate");
        a2Var.callback.d(cVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(a2 a2Var, r9.c cVar, int i, int i2) {
        Level level = Level.INFO;
        Intrinsics.checkNotNullExpressionValue(level, "INFO");
        a2Var.m(level, "onDowngrade");
        a2Var.callback.e(cVar, i, i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(a2 a2Var, r9.c cVar) {
        Level level = Level.INFO;
        Intrinsics.checkNotNullExpressionValue(level, "INFO");
        a2Var.m(level, "onOpen");
        a2Var.callback.f(cVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(a2 a2Var, r9.c cVar, int i, int i2) {
        Level level = Level.INFO;
        Intrinsics.checkNotNullExpressionValue(level, "INFO");
        a2Var.m(level, "onUpgrade");
        a2Var.callback.g(cVar, i, i2);
        return Unit.INSTANCE;
    }

    public void b(@NotNull r9.c db) {
        Intrinsics.checkNotNullParameter(db, "db");
        Level level = Level.INFO;
        Intrinsics.checkNotNullExpressionValue(level, "INFO");
        m(level, "onConfigure");
        this.callback.b(db);
    }

    public void c(@NotNull r9.c db) {
        Intrinsics.checkNotNullParameter(db, "db");
        Level level = Level.WARNING;
        Intrinsics.checkNotNullExpressionValue(level, "WARNING");
        m(level, "onCorruption");
        this.callback.c(db);
    }

    public void d(@NotNull final r9.c db) throws Exception {
        Intrinsics.checkNotNullParameter(db, "db");
        l(db, new Function0() { // from class: hh0.w1
            public final Object invoke() {
                return a2.n(this.a, db);
            }
        });
    }

    public void e(@NotNull final r9.c db, final int oldVersion, final int newVersion) throws Exception {
        Intrinsics.checkNotNullParameter(db, "db");
        l(db, new Function0() { // from class: hh0.y1
            public final Object invoke() {
                return a2.o(this.a, db, oldVersion, newVersion);
            }
        });
    }

    public void f(@NotNull final r9.c db) throws Exception {
        Intrinsics.checkNotNullParameter(db, "db");
        l(db, new Function0() { // from class: hh0.x1
            public final Object invoke() {
                return a2.p(this.a, db);
            }
        });
    }

    public void g(@NotNull final r9.c db, final int oldVersion, final int newVersion) throws Exception {
        Intrinsics.checkNotNullParameter(db, "db");
        l(db, new Function0() { // from class: hh0.z1
            public final Object invoke() {
                return a2.q(this.a, db, oldVersion, newVersion);
            }
        });
    }
}

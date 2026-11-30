package jh0;

import com.salesforce.android.smi.network.data.domain.auth.Auth;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh0.DatabaseNotificationToken;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001)B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0016\u0010\u0011J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0019\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'¨\u0006,"}, d2 = {"Ljh0/t5;", "Ljh0/l5;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lki0/e;", "_value", "", "u", "(Lki0/e;)Ljava/lang/String;", "v", "(Ljava/lang/String;)Lki0/e;", "Lrh0/n;", "obj", "", "y", "(Lrh0/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "C", "k", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "status", "m", "(Lki0/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", Auth.CAPABILITIES_KEY, "l", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseNotificationToken", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseNotificationToken", "d", "__updateAdapterOfDatabaseNotificationToken", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t5 extends l5 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<DatabaseNotificationToken> __insertAdapterOfDatabaseNotificationToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseNotificationToken> __deleteAdapterOfDatabaseNotificationToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseNotificationToken> __updateAdapterOfDatabaseNotificationToken;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/t5$a", "Landroidx/room/j;", "Lrh0/n;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lrh0/n;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<DatabaseNotificationToken> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseNotificationToken entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getDeviceId());
            statement.U0(2, entity.getDeviceToken());
            String appVersion = entity.getAppVersion();
            if (appVersion == null) {
                statement.h(3);
            } else {
                statement.U0(3, appVersion);
            }
            statement.U0(4, t5.this.u(entity.getStatus()));
            statement.U0(5, entity.getCapabilitiesVersion());
            statement.f(6, entity.getId());
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseNotificationToken` (`deviceId`,`deviceToken`,`appVersion`,`status`,`capabilitiesVersion`,`id`) VALUES (?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/t5$b", "Landroidx/room/h;", "Lrh0/n;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lrh0/n;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<DatabaseNotificationToken> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseNotificationToken entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.f(1, entity.getId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseNotificationToken` WHERE `id` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/t5$c", "Landroidx/room/h;", "Lrh0/n;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lrh0/n;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<DatabaseNotificationToken> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseNotificationToken entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getDeviceId());
            statement.U0(2, entity.getDeviceToken());
            String appVersion = entity.getAppVersion();
            if (appVersion == null) {
                statement.h(3);
            } else {
                statement.U0(3, appVersion);
            }
            statement.U0(4, t5.this.u(entity.getStatus()));
            statement.U0(5, entity.getCapabilitiesVersion());
            statement.f(6, entity.getId());
            statement.f(7, entity.getId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseNotificationToken` SET `deviceId` = ?,`deviceToken` = ?,`appVersion` = ?,`status` = ?,`capabilitiesVersion` = ?,`id` = ? WHERE `id` = ?";
        }
    }

    /* JADX INFO: renamed from: jh0.t5$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljh0/t5$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ki0.e.values().length];
            try {
                iArr[ki0.e.Unregistered.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ki0.e.Registered.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public t5(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseNotificationToken = new a();
        this.__deleteAdapterOfDatabaseNotificationToken = new b();
        this.__updateAdapterOfDatabaseNotificationToken = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List A(t5 t5Var, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return t5Var.__insertAdapterOfDatabaseNotificationToken.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DatabaseNotificationToken B(String str, t5 t5Var, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            int iD = m9.o.d(dVarD0, "deviceId");
            int iD2 = m9.o.d(dVarD0, "deviceToken");
            int iD3 = m9.o.d(dVarD0, "appVersion");
            int iD4 = m9.o.d(dVarD0, "status");
            int iD5 = m9.o.d(dVarD0, Auth.CAPABILITIES_KEY);
            int iD6 = m9.o.d(dVarD0, "id");
            DatabaseNotificationToken databaseNotificationToken = null;
            if (dVarD0.B0()) {
                databaseNotificationToken = new DatabaseNotificationToken(dVarD0.R1(iD), dVarD0.R1(iD2), dVarD0.isNull(iD3) ? null : dVarD0.R1(iD3), t5Var.v(dVarD0.R1(iD4)), dVarD0.R1(iD5), dVarD0.getLong(iD6));
            }
            return databaseNotificationToken;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int D(t5 t5Var, DatabaseNotificationToken databaseNotificationToken, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return t5Var.__updateAdapterOfDatabaseNotificationToken.handle(bVar, databaseNotificationToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int E(String str, String str2, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.U0(1, str2);
            dVarD0.B0();
            return m9.n.b(bVar);
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int F(String str, t5 t5Var, ki0.e eVar, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.U0(1, t5Var.u(eVar));
            dVarD0.B0();
            return m9.n.b(bVar);
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String u(ki0.e _value) throws NoWhenBranchMatchedException {
        int i = e.a[_value.ordinal()];
        if (i == 1) {
            return "Unregistered";
        }
        if (i == 2) {
            return "Registered";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final ki0.e v(String _value) {
        if (Intrinsics.areEqual(_value, "Unregistered")) {
            return ki0.e.Unregistered;
        }
        if (Intrinsics.areEqual(_value, "Registered")) {
            return ki0.e.Registered;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int x(String str, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.B0();
            return m9.n.b(bVar);
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long z(t5 t5Var, DatabaseNotificationToken databaseNotificationToken, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return t5Var.__insertAdapterOfDatabaseNotificationToken.insertAndReturnId(bVar, databaseNotificationToken);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public Object c(@NotNull final DatabaseNotificationToken databaseNotificationToken, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.n5
            public final Object invoke(Object obj) {
                return Integer.valueOf(t5.D(this.a, databaseNotificationToken, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    public Object a(@NotNull final List<DatabaseNotificationToken> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.s5
            public final Object invoke(Object obj) {
                return t5.A(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // jh0.l5
    @Nullable
    public Object j(@NotNull Continuation<? super Integer> continuation) {
        final String str = "DELETE FROM DatabaseNotificationToken WHERE id=1";
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.r5
            public final Object invoke(Object obj) {
                return Integer.valueOf(t5.x(str, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.l5
    @Nullable
    public Object k(@NotNull Continuation<? super DatabaseNotificationToken> continuation) {
        final String str = "SELECT * FROM DatabaseNotificationToken WHERE id=1 LIMIT 1";
        return m9.c.g(this.__db, true, false, new Function1() { // from class: jh0.o5
            public final Object invoke(Object obj) {
                return t5.B(str, this, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // jh0.l5
    @Nullable
    public Object l(@NotNull final String str, @NotNull Continuation<? super Integer> continuation) {
        final String str2 = "UPDATE DatabaseNotificationToken SET capabilitiesVersion=? WHERE id=1";
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.p5
            public final Object invoke(Object obj) {
                return Integer.valueOf(t5.E(str2, str, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.l5
    @Nullable
    public Object m(@NotNull final ki0.e eVar, @NotNull Continuation<? super Integer> continuation) {
        final String str = "UPDATE DatabaseNotificationToken SET status=? WHERE id=1";
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.q5
            public final Object invoke(Object obj) {
                return Integer.valueOf(t5.F(str, this, eVar, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Object b(@NotNull final DatabaseNotificationToken databaseNotificationToken, @NotNull Continuation<? super Long> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.m5
            public final Object invoke(Object obj) {
                return Long.valueOf(t5.z(this.a, databaseNotificationToken, (q9.b) obj));
            }
        }, continuation);
    }
}

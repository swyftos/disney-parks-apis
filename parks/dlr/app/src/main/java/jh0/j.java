package jh0;

import di0.AuthorizationLastEventIdUpdate;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh0.DatabaseAuthorizationToken;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000f\u0010\nJ\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"¨\u0006)"}, d2 = {"Ljh0/j;", "Ljh0/c;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lrh0/a;", "obj", "", "t", "(Lrh0/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "x", "Ldi0/a;", "update", "l", "(Ldi0/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isAuthenticated", "k", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseAuthorizationToken", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseAuthorizationToken", "d", "__updateAdapterOfDatabaseAuthorizationToken", "e", "__updateAdapterOfAuthorizationLastEventIdUpdateAsDatabaseAuthorizationToken", "f", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j extends jh0.c {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<DatabaseAuthorizationToken> __insertAdapterOfDatabaseAuthorizationToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseAuthorizationToken> __deleteAdapterOfDatabaseAuthorizationToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseAuthorizationToken> __updateAdapterOfDatabaseAuthorizationToken;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<AuthorizationLastEventIdUpdate> __updateAdapterOfAuthorizationLastEventIdUpdateAsDatabaseAuthorizationToken;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/j$a", "Landroidx/room/j;", "Lrh0/a;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lrh0/a;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<DatabaseAuthorizationToken> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseAuthorizationToken entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getJwt());
            statement.U0(2, entity.getRefreshToken());
            statement.U0(3, entity.getLastEventId());
            statement.f(4, entity.getIsAuthenticated() ? 1L : 0L);
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseAuthorizationToken` (`jwt`,`refreshToken`,`lastEventId`,`isAuthenticated`) VALUES (?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/j$b", "Landroidx/room/h;", "Lrh0/a;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lrh0/a;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<DatabaseAuthorizationToken> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseAuthorizationToken entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.f(1, entity.getIsAuthenticated() ? 1L : 0L);
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseAuthorizationToken` WHERE `isAuthenticated` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/j$c", "Landroidx/room/h;", "Lrh0/a;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lrh0/a;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<DatabaseAuthorizationToken> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseAuthorizationToken entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getJwt());
            statement.U0(2, entity.getRefreshToken());
            statement.U0(3, entity.getLastEventId());
            statement.f(4, entity.getIsAuthenticated() ? 1L : 0L);
            statement.f(5, entity.getIsAuthenticated() ? 1L : 0L);
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseAuthorizationToken` SET `jwt` = ?,`refreshToken` = ?,`lastEventId` = ?,`isAuthenticated` = ? WHERE `isAuthenticated` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/j$d", "Landroidx/room/h;", "Ldi0/a;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Ldi0/a;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends androidx.room.h<AuthorizationLastEventIdUpdate> {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, AuthorizationLastEventIdUpdate entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.f(1, entity.getIsAuthenticated() ? 1L : 0L);
            statement.U0(2, entity.getLastEventId());
            statement.f(3, entity.getIsAuthenticated() ? 1L : 0L);
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseAuthorizationToken` SET `isAuthenticated` = ?,`lastEventId` = ? WHERE `isAuthenticated` = ?";
        }
    }

    /* JADX INFO: renamed from: jh0.j$e, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljh0/j$e;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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

    public j(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseAuthorizationToken = new a();
        this.__deleteAdapterOfDatabaseAuthorizationToken = new b();
        this.__updateAdapterOfDatabaseAuthorizationToken = new c();
        this.__updateAdapterOfAuthorizationLastEventIdUpdateAsDatabaseAuthorizationToken = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(String str, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long u(j jVar, DatabaseAuthorizationToken databaseAuthorizationToken, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return jVar.__insertAdapterOfDatabaseAuthorizationToken.insertAndReturnId(bVar, databaseAuthorizationToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List v(j jVar, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return jVar.__insertAdapterOfDatabaseAuthorizationToken.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DatabaseAuthorizationToken w(String str, boolean z, q9.b bVar) {
        DatabaseAuthorizationToken databaseAuthorizationToken;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarD0 = bVar.D0(str);
        boolean z2 = true;
        try {
            dVarD0.f(1, z ? 1L : 0L);
            int iD = m9.o.d(dVarD0, "jwt");
            int iD2 = m9.o.d(dVarD0, "refreshToken");
            int iD3 = m9.o.d(dVarD0, "lastEventId");
            int iD4 = m9.o.d(dVarD0, "isAuthenticated");
            if (dVarD0.B0()) {
                String strR1 = dVarD0.R1(iD);
                String strR2 = dVarD0.R1(iD2);
                String strR3 = dVarD0.R1(iD3);
                if (((int) dVarD0.getLong(iD4)) == 0) {
                    z2 = false;
                }
                databaseAuthorizationToken = new DatabaseAuthorizationToken(strR1, strR2, strR3, z2);
            } else {
                databaseAuthorizationToken = null;
            }
            return databaseAuthorizationToken;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int y(j jVar, DatabaseAuthorizationToken databaseAuthorizationToken, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return jVar.__updateAdapterOfDatabaseAuthorizationToken.handle(bVar, databaseAuthorizationToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int z(j jVar, AuthorizationLastEventIdUpdate authorizationLastEventIdUpdate, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return jVar.__updateAdapterOfAuthorizationLastEventIdUpdateAsDatabaseAuthorizationToken.handle(bVar, authorizationLastEventIdUpdate);
    }

    @Override // jh0.k
    @Nullable
    public Object a(@NotNull final List<DatabaseAuthorizationToken> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.h
            public final Object invoke(Object obj) {
                return j.v(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // jh0.c
    @Nullable
    public Object j(@NotNull Continuation<? super Unit> continuation) {
        final String str = "DELETE FROM DatabaseAuthorizationToken WHERE isAuthenticated=1";
        Object objG = m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.g
            public final Object invoke(Object obj) {
                return j.s(str, (q9.b) obj);
            }
        }, continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @Override // jh0.c
    @Nullable
    public Object k(final boolean z, @NotNull Continuation<? super DatabaseAuthorizationToken> continuation) {
        final String str = "SELECT * FROM DatabaseAuthorizationToken WHERE isAuthenticated=? LIMIT 1";
        return m9.c.g(this.__db, true, false, new Function1() { // from class: jh0.f
            public final Object invoke(Object obj) {
                return j.w(str, z, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // jh0.c
    @Nullable
    public Object l(@NotNull final AuthorizationLastEventIdUpdate authorizationLastEventIdUpdate, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.i
            public final Object invoke(Object obj) {
                return Integer.valueOf(j.z(this.a, authorizationLastEventIdUpdate, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Object b(@NotNull final DatabaseAuthorizationToken databaseAuthorizationToken, @NotNull Continuation<? super Long> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.e
            public final Object invoke(Object obj) {
                return Long.valueOf(j.u(this.a, databaseAuthorizationToken, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Object c(@NotNull final DatabaseAuthorizationToken databaseAuthorizationToken, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.d
            public final Object invoke(Object obj) {
                return Integer.valueOf(j.y(this.a, databaseAuthorizationToken, (q9.b) obj));
            }
        }, continuation);
    }
}

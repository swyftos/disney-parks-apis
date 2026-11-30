package ai0;

import ii0.DatabaseAuthorizationToken;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import ui0.AuthorizationLastEventIdUpdate;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000f\u0010\nJ\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001f¨\u0006&"}, d2 = {"Lai0/i;", "Lai0/c;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lii0/a;", "obj", "", "q", "(Lii0/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "u", "Lui0/a;", "update", "k", "(Lui0/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isAuthenticated", "j", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseAuthorizationToken", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseAuthorizationToken", "d", "__updateAdapterOfDatabaseAuthorizationToken", "e", "__updateAdapterOfAuthorizationLastEventIdUpdateAsDatabaseAuthorizationToken", "f", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i extends ai0.c {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final androidx.room.j<DatabaseAuthorizationToken> __insertAdapterOfDatabaseAuthorizationToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final androidx.room.h<DatabaseAuthorizationToken> __deleteAdapterOfDatabaseAuthorizationToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final androidx.room.h<DatabaseAuthorizationToken> __updateAdapterOfDatabaseAuthorizationToken;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final androidx.room.h<AuthorizationLastEventIdUpdate> __updateAdapterOfAuthorizationLastEventIdUpdateAsDatabaseAuthorizationToken;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"ai0/i$a", "Landroidx/room/j;", "Lii0/a;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lii0/a;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<DatabaseAuthorizationToken> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, DatabaseAuthorizationToken entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getJwt());
            statement.S0(2, entity.getRefreshToken());
            statement.S0(3, entity.getLastEventId());
            statement.d(4, entity.getIsAuthenticated() ? 1L : 0L);
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseAuthorizationToken` (`jwt`,`refreshToken`,`lastEventId`,`isAuthenticated`) VALUES (?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"ai0/i$b", "Landroidx/room/h;", "Lii0/a;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lii0/a;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<DatabaseAuthorizationToken> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, DatabaseAuthorizationToken entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.d(1, entity.getIsAuthenticated() ? 1L : 0L);
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseAuthorizationToken` WHERE `isAuthenticated` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"ai0/i$c", "Landroidx/room/h;", "Lii0/a;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lii0/a;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<DatabaseAuthorizationToken> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, DatabaseAuthorizationToken entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getJwt());
            statement.S0(2, entity.getRefreshToken());
            statement.S0(3, entity.getLastEventId());
            statement.d(4, entity.getIsAuthenticated() ? 1L : 0L);
            statement.d(5, entity.getIsAuthenticated() ? 1L : 0L);
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseAuthorizationToken` SET `jwt` = ?,`refreshToken` = ?,`lastEventId` = ?,`isAuthenticated` = ? WHERE `isAuthenticated` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"ai0/i$d", "Landroidx/room/h;", "Lui0/a;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lui0/a;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends androidx.room.h<AuthorizationLastEventIdUpdate> {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, AuthorizationLastEventIdUpdate entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.d(1, entity.getIsAuthenticated() ? 1L : 0L);
            statement.S0(2, entity.getLastEventId());
            statement.d(3, entity.getIsAuthenticated() ? 1L : 0L);
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseAuthorizationToken` SET `isAuthenticated` = ?,`lastEventId` = ? WHERE `isAuthenticated` = ?";
        }
    }

    /* JADX INFO: renamed from: ai0.i$e, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lai0/i$e;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    public i(androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseAuthorizationToken = new a();
        this.__deleteAdapterOfDatabaseAuthorizationToken = new b();
        this.__updateAdapterOfDatabaseAuthorizationToken = new c();
        this.__updateAdapterOfAuthorizationLastEventIdUpdateAsDatabaseAuthorizationToken = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long r(i iVar, DatabaseAuthorizationToken databaseAuthorizationToken, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return iVar.__insertAdapterOfDatabaseAuthorizationToken.insertAndReturnId(bVar, databaseAuthorizationToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s(i iVar, List list, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return iVar.__insertAdapterOfDatabaseAuthorizationToken.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DatabaseAuthorizationToken t(String str, boolean z, j9.b bVar) {
        DatabaseAuthorizationToken databaseAuthorizationToken;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        boolean z2 = true;
        try {
            dVarD0.d(1, z ? 1L : 0L);
            int iD = f9.o.d(dVarD0, "jwt");
            int iD2 = f9.o.d(dVarD0, "refreshToken");
            int iD3 = f9.o.d(dVarD0, "lastEventId");
            int iD4 = f9.o.d(dVarD0, "isAuthenticated");
            if (dVarD0.B0()) {
                String strV1 = dVarD0.V1(iD);
                String strV2 = dVarD0.V1(iD2);
                String strV3 = dVarD0.V1(iD3);
                if (((int) dVarD0.getLong(iD4)) == 0) {
                    z2 = false;
                }
                databaseAuthorizationToken = new DatabaseAuthorizationToken(strV1, strV2, strV3, z2);
            } else {
                databaseAuthorizationToken = null;
            }
            return databaseAuthorizationToken;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int v(i iVar, DatabaseAuthorizationToken databaseAuthorizationToken, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return iVar.__updateAdapterOfDatabaseAuthorizationToken.handle(bVar, databaseAuthorizationToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int w(i iVar, AuthorizationLastEventIdUpdate authorizationLastEventIdUpdate, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return iVar.__updateAdapterOfAuthorizationLastEventIdUpdateAsDatabaseAuthorizationToken.handle(bVar, authorizationLastEventIdUpdate);
    }

    @Override // ai0.j
    public Object a(final List<DatabaseAuthorizationToken> list, Continuation<? super List<Long>> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: ai0.h
            public final Object invoke(Object obj) {
                return i.s(this.a, list, (j9.b) obj);
            }
        }, continuation);
    }

    @Override // ai0.c
    public Object j(final boolean z, Continuation<? super DatabaseAuthorizationToken> continuation) {
        final String str = "SELECT * FROM DatabaseAuthorizationToken WHERE isAuthenticated=? LIMIT 1";
        return f9.c.f(this.__db, true, false, new Function1() { // from class: ai0.g
            public final Object invoke(Object obj) {
                return i.t(str, z, (j9.b) obj);
            }
        }, continuation);
    }

    @Override // ai0.c
    public Object k(final AuthorizationLastEventIdUpdate authorizationLastEventIdUpdate, Continuation<? super Integer> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: ai0.d
            public final Object invoke(Object obj) {
                return Integer.valueOf(i.w(this.a, authorizationLastEventIdUpdate, (j9.b) obj));
            }
        }, continuation);
    }

    @Override // ai0.j
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Object b(final DatabaseAuthorizationToken databaseAuthorizationToken, Continuation<? super Long> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: ai0.f
            public final Object invoke(Object obj) {
                return Long.valueOf(i.r(this.a, databaseAuthorizationToken, (j9.b) obj));
            }
        }, continuation);
    }

    @Override // ai0.j
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Object c(final DatabaseAuthorizationToken databaseAuthorizationToken, Continuation<? super Integer> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: ai0.e
            public final Object invoke(Object obj) {
                return Integer.valueOf(i.v(this.a, databaseAuthorizationToken, (j9.b) obj));
            }
        }, continuation);
    }
}

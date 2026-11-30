package androidx.coroutines;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import h9.i;
import h9.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r9.c;
import r9.d;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001:\u0002DEBW\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012<\u0010\u000b\u001a8\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006j\u0006\u0012\u0002\b\u0003`\n¢\u0006\u0004\b\f\u0010\rBc\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\u0007\u0012<\u0010\u000b\u001a8\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006j\u0006\u0012\u0002\b\u0003`\n¢\u0006\u0004\b\f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u0002*\u00020\u00022\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JB\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u001a\u001a\u00020\u00192\"\u0010\u001c\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0010¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0011¢\u0006\u0004\b#\u0010\u0013J\r\u0010$\u001a\u00020\u0019¢\u0006\u0004\b$\u0010%R\u001a\u0010*\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u0005\u001a\u00020\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R \u00105\u001a\b\u0012\u0004\u0012\u0002000/8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u0010;\u001a\u0002068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010@\u001a\u0004\u0018\u00010\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, d2 = {"Landroidx/room/a0;", "Landroidx/room/a;", "Landroidx/room/f;", "config", "Landroidx/room/m0;", "openDelegate", "Lkotlin/Function2;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", ResidentOffersDataFactory.EMPTY_STRING, "Landroidx/room/coroutines/TransactionWrapper;", "transactionWrapper", "<init>", "(Landroidx/room/f;Landroidx/room/m0;Lkotlin/jvm/functions/Function2;)V", "Lr9/d;", "supportOpenHelperFactory", "(Landroidx/room/f;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", ResidentOffersDataFactory.EMPTY_STRING, "H", "()V", "Lr9/c;", "onOpen", "I", "(Landroidx/room/f;Lkotlin/jvm/functions/Function1;)Landroidx/room/f;", "R", ResidentOffersDataFactory.EMPTY_STRING, "isReadOnly", "Landroidx/room/a1;", "block", "K", "(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ResidentOffersDataFactory.EMPTY_STRING, "fileName", "A", "(Ljava/lang/String;)Ljava/lang/String;", "F", "J", "()Z", "d", "Landroidx/room/f;", "o", "()Landroidx/room/f;", "configuration", "e", "Landroidx/room/m0;", "r", "()Landroidx/room/m0;", ResidentOffersDataFactory.EMPTY_STRING, "Landroidx/room/f0$b;", "f", "Ljava/util/List;", "n", "()Ljava/util/List;", "callbacks", "Lh9/c;", "g", "Lh9/c;", "getConnectionPool$room_runtime", "()Lh9/c;", "connectionPool", "h", "Lr9/d;", "G", "()Lr9/d;", "supportOpenHelper", "i", "Lr9/c;", "supportDatabase", "b", "a", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a0 extends androidx.coroutines.a {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final f configuration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final m0 openDelegate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final List<f0.b> callbacks;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final h9.c connectionPool;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private final d supportOpenHelper;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private r9.c supportDatabase;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Landroidx/room/a0$a;", "Landroidx/room/m0;", "<init>", "()V", "Lq9/b;", "connection", ResidentOffersDataFactory.EMPTY_STRING, "onCreate", "(Lq9/b;)V", "onPreMigrate", "Landroidx/room/m0$a;", "onValidateSchema", "(Lq9/b;)Landroidx/room/m0$a;", "onPostMigrate", "onOpen", "createAllTables", "dropAllTables", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a extends m0 {
        public a() {
            super(-1, ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
        }

        @Override // androidx.coroutines.m0
        public void createAllTables(@NotNull q9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.coroutines.m0
        public void dropAllTables(@NotNull q9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.coroutines.m0
        public void onCreate(@NotNull q9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.coroutines.m0
        public void onOpen(@NotNull q9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.coroutines.m0
        public void onPostMigrate(@NotNull q9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.coroutines.m0
        public void onPreMigrate(@NotNull q9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.coroutines.m0
        @NotNull
        public m0.a onValidateSchema(@NotNull q9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Landroidx/room/a0$b;", "Lr9/d$a;", ResidentOffersDataFactory.EMPTY_STRING, "version", "<init>", "(Landroidx/room/a0;I)V", "Lr9/c;", "db", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Lr9/c;)V", "oldVersion", "newVersion", "g", "(Lr9/c;II)V", "e", "f", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b extends d.a {
        public b(int i) {
            super(i);
        }

        @Override // r9.d.a
        public void d(@NotNull r9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            a0.this.x(new t9.a(db));
        }

        @Override // r9.d.a
        public void e(@NotNull r9.c db, int oldVersion, int newVersion) {
            Intrinsics.checkNotNullParameter(db, "db");
            g(db, oldVersion, newVersion);
        }

        @Override // r9.d.a
        public void f(@NotNull r9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            a0.this.z(new t9.a(db));
            a0.this.supportDatabase = db;
        }

        @Override // r9.d.a
        public void g(@NotNull r9.c db, int oldVersion, int newVersion) {
            Intrinsics.checkNotNullParameter(db, "db");
            a0.this.y(new t9.a(db), oldVersion, newVersion);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/room/a0$c", "Landroidx/room/f0$b;", "Lr9/c;", "db", ResidentOffersDataFactory.EMPTY_STRING, "f", "(Lr9/c;)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends f0.b {
        final /* synthetic */ Function1<r9.c, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super r9.c, Unit> function1) {
            this.a = function1;
        }

        @Override // androidx.room.f0.b
        public void f(r9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            this.a.invoke(db);
        }
    }

    public a0(@NotNull f fVar, @NotNull m0 m0Var, @NotNull Function2<? super Function1<? super Continuation<Object>, ? extends Object>, ? super Continuation<Object>, ? extends Object> function2) {
        h9.c cVarB;
        Intrinsics.checkNotNullParameter(fVar, "config");
        Intrinsics.checkNotNullParameter(m0Var, "openDelegate");
        Intrinsics.checkNotNullParameter(function2, "transactionWrapper");
        this.configuration = fVar;
        this.openDelegate = m0Var;
        List<f0.b> list = fVar.callbacks;
        this.callbacks = list == null ? CollectionsKt.emptyList() : list;
        q9.c cVar = fVar.sqliteDriver;
        if (cVar != null) {
            this.supportOpenHelper = null;
            if (cVar.a()) {
                androidx.room.a.b bVar = new androidx.room.a.b(this, fVar.sqliteDriver);
                String str = fVar.name;
                cVarB = new n(bVar, str != null ? str : ":memory:", function2);
            } else {
                cVarB = fVar.name == null ? i.b(new androidx.room.a.b(this, fVar.sqliteDriver), ":memory:") : i.a(new androidx.room.a.b(this, fVar.sqliteDriver), fVar.name, p(fVar.journalMode), q(fVar.journalMode));
            }
            this.connectionPool = cVarB;
        } else {
            if (fVar.sqliteOpenHelperFactory == null) {
                throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
            }
            d dVarA = fVar.sqliteOpenHelperFactory.a(d.b.INSTANCE.a(fVar.context).d(fVar.name).c(new b(m0Var.getVersion())).b());
            this.supportOpenHelper = dVarA;
            t9.b bVar2 = new t9.b(dVarA);
            String str2 = fVar.name;
            this.connectionPool = new n(bVar2, str2 != null ? str2 : ":memory:", function2);
        }
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(a0 a0Var, r9.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "db");
        a0Var.supportDatabase = cVar;
        return Unit.INSTANCE;
    }

    private final void H() {
        boolean z = getConfiguration().journalMode == f0.d.WRITE_AHEAD_LOGGING;
        d dVar = this.supportOpenHelper;
        if (dVar != null) {
            dVar.setWriteAheadLoggingEnabled(z);
        }
    }

    private final f I(f fVar, Function1<? super r9.c, Unit> function1) {
        List<f0.b> listEmptyList = fVar.callbacks;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return f.b(fVar, null, null, null, null, CollectionsKt.plus(listEmptyList, new c(function1)), false, null, null, null, null, false, false, null, null, null, null, null, null, null, false, null, null, 4194287, null);
    }

    @Override // androidx.coroutines.a
    @NotNull
    public String A(@NotNull String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (Intrinsics.areEqual(fileName, ":memory:")) {
            return fileName;
        }
        String absolutePath = getConfiguration().context.getDatabasePath(fileName).getAbsolutePath();
        Intrinsics.checkNotNull(absolutePath);
        return absolutePath;
    }

    public final void F() {
        this.connectionPool.close();
        d dVar = this.supportOpenHelper;
        if (dVar != null) {
            dVar.close();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: G, reason: from getter */
    public final d getSupportOpenHelper() {
        return this.supportOpenHelper;
    }

    public final boolean J() {
        r9.c cVar = this.supportDatabase;
        if (cVar != null) {
            return cVar.isOpen();
        }
        return false;
    }

    @Nullable
    public <R> Object K(boolean z, @NotNull Function2<? super a1, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        return this.connectionPool.M0(z, function2, continuation);
    }

    @Override // androidx.coroutines.a
    @NotNull
    protected List<f0.b> n() {
        return this.callbacks;
    }

    @Override // androidx.coroutines.a
    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    protected f getConfiguration() {
        return this.configuration;
    }

    @Override // androidx.coroutines.a
    @NotNull
    /* JADX INFO: renamed from: r, reason: from getter */
    protected m0 getOpenDelegate() {
        return this.openDelegate;
    }

    public a0(@NotNull f fVar, @NotNull Function1<? super f, ? extends d> function1, @NotNull Function2<? super Function1<? super Continuation<Object>, ? extends Object>, ? super Continuation<Object>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(fVar, "config");
        Intrinsics.checkNotNullParameter(function1, "supportOpenHelperFactory");
        Intrinsics.checkNotNullParameter(function2, "transactionWrapper");
        this.configuration = fVar;
        this.openDelegate = new a();
        List<f0.b> list = fVar.callbacks;
        this.callbacks = list == null ? CollectionsKt.emptyList() : list;
        d dVar = (d) function1.invoke(I(fVar, new Function1() { // from class: androidx.room.z
            public final Object invoke(Object obj) {
                return a0.D(this.a, (c) obj);
            }
        }));
        this.supportOpenHelper = dVar;
        t9.b bVar = new t9.b(dVar);
        String str = fVar.name;
        this.connectionPool = new n(bVar, str == null ? ":memory:" : str, function2);
        H();
    }
}

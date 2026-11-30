package androidx.coroutines;

import a9.i;
import a9.n;
import com.baidu.mapsdkplatform.comapi.d;
import java.util.List;
import k9.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001:\u0002DEBW\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012<\u0010\u000b\u001a8\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006j\u0006\u0012\u0002\b\u0003`\n¢\u0006\u0004\b\f\u0010\rBc\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\u0007\u0012<\u0010\u000b\u001a8\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006j\u0006\u0012\u0002\b\u0003`\n¢\u0006\u0004\b\f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u0002*\u00020\u00022\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JB\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u001a\u001a\u00020\u00192\"\u0010\u001c\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0010¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0011¢\u0006\u0004\b#\u0010\u0013J\r\u0010$\u001a\u00020\u0019¢\u0006\u0004\b$\u0010%R\u001a\u0010*\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u0005\u001a\u00020\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R \u00105\u001a\b\u0012\u0004\u0012\u0002000/8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u0010;\u001a\u0002068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010@\u001a\u0004\u0018\u00010\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, d2 = {"Landroidx/room/a0;", "Landroidx/room/a;", "Landroidx/room/f;", "config", "Landroidx/room/m0;", "openDelegate", "Lkotlin/Function2;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "Landroidx/room/coroutines/TransactionWrapper;", "transactionWrapper", "<init>", "(Landroidx/room/f;Landroidx/room/m0;Lkotlin/jvm/functions/Function2;)V", "Lk9/d;", "supportOpenHelperFactory", "(Landroidx/room/f;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "", "H", "()V", "Lk9/c;", "onOpen", "I", "(Landroidx/room/f;Lkotlin/jvm/functions/Function1;)Landroidx/room/f;", "R", "", "isReadOnly", "Landroidx/room/a1;", "block", "K", "(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fileName", "A", "(Ljava/lang/String;)Ljava/lang/String;", "F", "J", "()Z", d.a, "Landroidx/room/f;", "o", "()Landroidx/room/f;", "configuration", "e", "Landroidx/room/m0;", "r", "()Landroidx/room/m0;", "", "Landroidx/room/f0$b;", "f", "Ljava/util/List;", "n", "()Ljava/util/List;", "callbacks", "La9/c;", "g", "La9/c;", "getConnectionPool$room_runtime", "()La9/c;", "connectionPool", "h", "Lk9/d;", "G", "()Lk9/d;", "supportOpenHelper", "i", "Lk9/c;", "supportDatabase", "b", "a", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a0 extends androidx.coroutines.a {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final f configuration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final m0 openDelegate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List<f0.b> callbacks;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final a9.c connectionPool;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final k9.d supportOpenHelper;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private k9.c supportDatabase;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Landroidx/room/a0$a;", "Landroidx/room/m0;", "<init>", "()V", "Lj9/b;", "connection", "", "onCreate", "(Lj9/b;)V", "onPreMigrate", "Landroidx/room/m0$a;", "onValidateSchema", "(Lj9/b;)Landroidx/room/m0$a;", "onPostMigrate", "onOpen", "createAllTables", "dropAllTables", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a extends m0 {
        public a() {
            super(-1, "", "");
        }

        @Override // androidx.coroutines.m0
        public void createAllTables(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.coroutines.m0
        public void dropAllTables(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.coroutines.m0
        public void onCreate(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.coroutines.m0
        public void onOpen(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.coroutines.m0
        public void onPostMigrate(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.coroutines.m0
        public void onPreMigrate(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.coroutines.m0
        public m0.a onValidateSchema(j9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Landroidx/room/a0$b;", "Lk9/d$a;", "", "version", "<init>", "(Landroidx/room/a0;I)V", "Lk9/c;", "db", "", d.a, "(Lk9/c;)V", "oldVersion", "newVersion", "g", "(Lk9/c;II)V", "e", "f", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b extends k9.d.a {
        public b(int i) {
            super(i);
        }

        @Override // k9.d.a
        public void d(k9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            a0.this.x(new m9.a(db));
        }

        @Override // k9.d.a
        public void e(k9.c db, int oldVersion, int newVersion) {
            Intrinsics.checkNotNullParameter(db, "db");
            g(db, oldVersion, newVersion);
        }

        @Override // k9.d.a
        public void f(k9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            a0.this.z(new m9.a(db));
            a0.this.supportDatabase = db;
        }

        @Override // k9.d.a
        public void g(k9.c db, int oldVersion, int newVersion) {
            Intrinsics.checkNotNullParameter(db, "db");
            a0.this.y(new m9.a(db), oldVersion, newVersion);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/room/a0$c", "Landroidx/room/f0$b;", "Lk9/c;", "db", "", "f", "(Lk9/c;)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends f0.b {
        final /* synthetic */ Function1<k9.c, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super k9.c, Unit> function1) {
            this.a = function1;
        }

        @Override // androidx.room.f0.b
        public void f(k9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            this.a.invoke(db);
        }
    }

    public a0(f fVar, m0 m0Var, Function2<? super Function1<? super Continuation<Object>, ? extends Object>, ? super Continuation<Object>, ? extends Object> function2) {
        a9.c cVarB;
        Intrinsics.checkNotNullParameter(fVar, "config");
        Intrinsics.checkNotNullParameter(m0Var, "openDelegate");
        Intrinsics.checkNotNullParameter(function2, "transactionWrapper");
        this.configuration = fVar;
        this.openDelegate = m0Var;
        List<f0.b> list = fVar.callbacks;
        this.callbacks = list == null ? CollectionsKt.emptyList() : list;
        j9.c cVar = fVar.sqliteDriver;
        if (cVar != null) {
            this.supportOpenHelper = null;
            if (cVar.b()) {
                androidx.room.a.b bVar = new androidx.room.a.b(this, fVar.sqliteDriver);
                String str = fVar.com.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String;
                cVarB = new n(bVar, str != null ? str : ":memory:", function2);
            } else {
                cVarB = fVar.com.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String == null ? i.b(new androidx.room.a.b(this, fVar.sqliteDriver), ":memory:") : i.a(new androidx.room.a.b(this, fVar.sqliteDriver), fVar.com.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String, p(fVar.journalMode), q(fVar.journalMode));
            }
            this.connectionPool = cVarB;
        } else {
            if (fVar.sqliteOpenHelperFactory == null) {
                throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
            }
            k9.d dVarA = fVar.sqliteOpenHelperFactory.a(k9.d.b.INSTANCE.a(fVar.context).d(fVar.com.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String).c(new b(m0Var.getVersion())).b());
            this.supportOpenHelper = dVarA;
            m9.b bVar2 = new m9.b(dVarA);
            String str2 = fVar.com.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String;
            this.connectionPool = new n(bVar2, str2 != null ? str2 : ":memory:", function2);
        }
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(a0 a0Var, k9.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "db");
        a0Var.supportDatabase = cVar;
        return Unit.INSTANCE;
    }

    private final void H() {
        boolean z = getConfiguration().journalMode == f0.d.WRITE_AHEAD_LOGGING;
        k9.d dVar = this.supportOpenHelper;
        if (dVar != null) {
            dVar.setWriteAheadLoggingEnabled(z);
        }
    }

    private final f I(f fVar, Function1<? super k9.c, Unit> function1) {
        List<f0.b> listEmptyList = fVar.callbacks;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return f.b(fVar, null, null, null, null, CollectionsKt.plus(listEmptyList, new c(function1)), false, null, null, null, null, false, false, null, null, null, null, null, null, null, false, null, null, 4194287, null);
    }

    @Override // androidx.coroutines.a
    public String A(String fileName) {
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
        k9.d dVar = this.supportOpenHelper;
        if (dVar != null) {
            dVar.close();
        }
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final k9.d getSupportOpenHelper() {
        return this.supportOpenHelper;
    }

    public final boolean J() {
        k9.c cVar = this.supportDatabase;
        if (cVar != null) {
            return cVar.isOpen();
        }
        return false;
    }

    public <R> Object K(boolean z, Function2<? super a1, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
        return this.connectionPool.O0(z, function2, continuation);
    }

    @Override // androidx.coroutines.a
    protected List<f0.b> n() {
        return this.callbacks;
    }

    @Override // androidx.coroutines.a
    /* JADX INFO: renamed from: o, reason: from getter */
    protected f getConfiguration() {
        return this.configuration;
    }

    @Override // androidx.coroutines.a
    /* JADX INFO: renamed from: r, reason: from getter */
    protected m0 getOpenDelegate() {
        return this.openDelegate;
    }

    public a0(f fVar, Function1<? super f, ? extends k9.d> function1, Function2<? super Function1<? super Continuation<Object>, ? extends Object>, ? super Continuation<Object>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(fVar, "config");
        Intrinsics.checkNotNullParameter(function1, "supportOpenHelperFactory");
        Intrinsics.checkNotNullParameter(function2, "transactionWrapper");
        this.configuration = fVar;
        this.openDelegate = new a();
        List<f0.b> list = fVar.callbacks;
        this.callbacks = list == null ? CollectionsKt.emptyList() : list;
        k9.d dVar = (k9.d) function1.invoke(I(fVar, new Function1() { // from class: androidx.room.z
            public final Object invoke(Object obj) {
                return a0.D(this.a, (c) obj);
            }
        }));
        this.supportOpenHelper = dVar;
        m9.b bVar = new m9.b(dVar);
        String str = fVar.com.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String;
        this.connectionPool = new n(bVar, str == null ? ":memory:" : str, function2);
        H();
    }
}

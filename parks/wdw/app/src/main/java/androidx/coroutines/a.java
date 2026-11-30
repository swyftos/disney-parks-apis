package androidx.coroutines;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import m9.j;
import org.jetbrains.annotations.NotNull;
import q9.d;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 92\u00020\u0001:\u0002*'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u001c\u0010\bJ'\u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0004¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\"\u0010\bJ\u0013\u0010$\u001a\u00020\u001d*\u00020#H\u0004¢\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\u00020\u001d*\u00020#H\u0004¢\u0006\u0004\b&\u0010%R\u0016\u0010)\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010/\u001a\u00020,8$X¤\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008$X¤\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000205048$X¤\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006:"}, d2 = {"Landroidx/room/a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lq9/b;", "connection", ResidentOffersDataFactory.EMPTY_STRING, "i", "(Lq9/b;)V", "g", "j", "k", "h", ResidentOffersDataFactory.EMPTY_STRING, "s", "(Lq9/b;)Z", "B", "l", "m", "f", "t", "u", "v", "w", ResidentOffersDataFactory.EMPTY_STRING, "fileName", "A", "(Ljava/lang/String;)Ljava/lang/String;", "x", ResidentOffersDataFactory.EMPTY_STRING, "oldVersion", "newVersion", "y", "(Lq9/b;II)V", "z", "Landroidx/room/f0$d;", "p", "(Landroidx/room/f0$d;)I", "q", "a", "Z", "isConfigured", "b", "isInitializing", "Landroidx/room/f;", "o", "()Landroidx/room/f;", "configuration", "Landroidx/room/m0;", "r", "()Landroidx/room/m0;", "openDelegate", ResidentOffersDataFactory.EMPTY_STRING, "Landroidx/room/f0$b;", "n", "()Ljava/util/List;", "callbacks", "c", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoomConnectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomConnectionManager.kt\nandroidx/room/BaseRoomConnectionManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,365:1\n1#2:366\n1869#3,2:367\n1869#3,2:369\n1869#3,2:371\n1869#3,2:373\n1869#3,2:375\n*S KotlinDebug\n*F\n+ 1 RoomConnectionManager.kt\nandroidx/room/BaseRoomConnectionManager\n*L\n212#1:367,2\n256#1:369,2\n345#1:371,2\n349#1:373,2\n353#1:375,2\n*E\n"})
public abstract class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean isConfigured;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isInitializing;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0084\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/room/a$b;", "Lq9/c;", "actual", "<init>", "(Landroidx/room/a;Lq9/c;)V", ResidentOffersDataFactory.EMPTY_STRING, "filename", "Lq9/b;", "c", "(Ljava/lang/String;)Lq9/b;", "fileName", "open", "a", "Lq9/c;", ResidentOffersDataFactory.EMPTY_STRING, "()Z", "hasConnectionPool", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    protected final class b implements q9.c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final q9.c actual;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: androidx.room.a$b$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0043a implements Function1 {
            final /* synthetic */ String a;

            C0043a(String str) {
                this.a = str;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Void invoke(Throwable th2) {
                Intrinsics.checkNotNullParameter(th2, "error");
                throw new IllegalStateException("Unable to open database '" + this.a + "'. Was a proper path / name used in Room's database builder?", th2);
            }
        }

        public b(@NotNull a aVar, q9.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "actual");
            this.b = aVar;
            this.actual = cVar;
        }

        private final q9.b c(final String filename) {
            g9.b bVar = new g9.b(filename, (this.b.isConfigured || this.b.isInitializing || Intrinsics.areEqual(filename, ":memory:")) ? false : true);
            final a aVar = this.b;
            return (q9.b) bVar.b(new Function0() { // from class: androidx.room.b
                public final Object invoke() {
                    return a.b.d(aVar, this, filename);
                }
            }, new C0043a(filename));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final q9.b d(a aVar, b bVar, String str) {
            if (aVar.isInitializing) {
                throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
            }
            q9.b bVarOpen = bVar.actual.open(str);
            if (aVar.isConfigured) {
                aVar.g(bVarOpen);
                return bVarOpen;
            }
            try {
                aVar.isInitializing = true;
                aVar.i(bVarOpen);
                return bVarOpen;
            } finally {
                aVar.isInitializing = false;
            }
        }

        @Override // q9.c
        @JvmName(name = "hasConnectionPool")
        public boolean a() {
            return this.actual.a();
        }

        @Override // q9.c
        @NotNull
        public q9.b open(@NotNull String fileName) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            return c(this.b.A(fileName));
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[f0.d.values().length];
            try {
                iArr[f0.d.TRUNCATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f0.d.WRITE_AHEAD_LOGGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    private final void B(q9.b connection) {
        l(connection);
        q9.a.a(connection, l0.a(getOpenDelegate().getIdentityHash()));
    }

    private final void f(q9.b connection) throws Throwable {
        Object obj;
        if (t(connection)) {
            d dVarC0 = connection.C0("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
            try {
                String strL1 = dVarC0.A0() ? dVarC0.L1(0) : null;
                AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
                if (Intrinsics.areEqual(getOpenDelegate().getIdentityHash(), strL1) || Intrinsics.areEqual(getOpenDelegate().getLegacyIdentityHash(), strL1)) {
                    return;
                }
                throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + getOpenDelegate().getIdentityHash() + ", found: " + strL1).toString());
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AutoCloseableKt.closeFinally(dVarC0, th2);
                    throw th3;
                }
            }
        }
        q9.a.a(connection, "BEGIN EXCLUSIVE TRANSACTION");
        try {
            Result.Companion companion = Result.Companion;
            m0.a aVarOnValidateSchema = getOpenDelegate().onValidateSchema(connection);
            if (!aVarOnValidateSchema.isValid) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarOnValidateSchema.expectedFoundMsg).toString());
            }
            getOpenDelegate().onPostMigrate(connection);
            B(connection);
            obj = Result.constructor-impl(Unit.INSTANCE);
            if (Result.isSuccess-impl(obj)) {
                q9.a.a(connection, "END TRANSACTION");
            }
            Throwable th4 = Result.exceptionOrNull-impl(obj);
            if (th4 == null) {
                Result.box-impl(obj);
            } else {
                q9.a.a(connection, "ROLLBACK TRANSACTION");
                throw th4;
            }
        } catch (Throwable th5) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(q9.b connection) {
        k(connection);
        h(connection);
        getOpenDelegate().onOpen(connection);
    }

    private final void h(q9.b connection) {
        d dVarC0 = connection.C0("PRAGMA busy_timeout");
        try {
            dVarC0.A0();
            long j = dVarC0.getLong(0);
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            if (j < 3000) {
                q9.a.a(connection, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(q9.b connection) throws Throwable {
        Object obj;
        j(connection);
        k(connection);
        h(connection);
        d dVarC0 = connection.C0("PRAGMA user_version");
        try {
            dVarC0.A0();
            int i = (int) dVarC0.getLong(0);
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            if (i != getOpenDelegate().getVersion()) {
                q9.a.a(connection, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    Result.Companion companion = Result.Companion;
                    if (i == 0) {
                        x(connection);
                    } else {
                        y(connection, i, getOpenDelegate().getVersion());
                    }
                    q9.a.a(connection, "PRAGMA user_version = " + getOpenDelegate().getVersion());
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                if (Result.isSuccess-impl(obj)) {
                    q9.a.a(connection, "END TRANSACTION");
                }
                Throwable th3 = Result.exceptionOrNull-impl(obj);
                if (th3 != null) {
                    q9.a.a(connection, "ROLLBACK TRANSACTION");
                    throw th3;
                }
            }
            z(connection);
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AutoCloseableKt.closeFinally(dVarC0, th4);
                throw th5;
            }
        }
    }

    private final void j(q9.b connection) {
        if (getConfiguration().journalMode == f0.d.WRITE_AHEAD_LOGGING) {
            q9.a.a(connection, "PRAGMA journal_mode = WAL");
        } else {
            q9.a.a(connection, "PRAGMA journal_mode = TRUNCATE");
        }
    }

    private final void k(q9.b connection) {
        if (getConfiguration().journalMode == f0.d.WRITE_AHEAD_LOGGING) {
            q9.a.a(connection, "PRAGMA synchronous = NORMAL");
        } else {
            q9.a.a(connection, "PRAGMA synchronous = FULL");
        }
    }

    private final void l(q9.b connection) {
        q9.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private final void m(q9.b connection) {
        if (!getConfiguration().allowDestructiveMigrationForAllTables) {
            getOpenDelegate().dropAllTables(connection);
            return;
        }
        d dVarC0 = connection.C0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
        try {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            while (dVarC0.A0()) {
                String strL1 = dVarC0.L1(0);
                if (!StringsKt.startsWith$default(strL1, "sqlite_", false, 2, (Object) null) && !Intrinsics.areEqual(strL1, "android_metadata")) {
                    listCreateListBuilder.add(TuplesKt.to(strL1, Boolean.valueOf(Intrinsics.areEqual(dVarC0.L1(1), "view"))));
                }
            }
            List<Pair> listBuild = CollectionsKt.build(listCreateListBuilder);
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            for (Pair pair : listBuild) {
                String str = (String) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    q9.a.a(connection, "DROP VIEW IF EXISTS `" + str + '`');
                } else {
                    q9.a.a(connection, "DROP TABLE IF EXISTS `" + str + '`');
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    private final boolean s(q9.b connection) {
        d dVarC0 = connection.C0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (dVarC0.A0() && dVarC0.getLong(0) == 0) {
                z = true;
            }
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return z;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    private final boolean t(q9.b connection) {
        d dVarC0 = connection.C0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z = false;
            if (dVarC0.A0() && dVarC0.getLong(0) != 0) {
                z = true;
            }
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return z;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    private final void u(q9.b connection) {
        Iterator<T> it = n().iterator();
        while (it.hasNext()) {
            ((f0.b) it.next()).a(connection);
        }
    }

    private final void v(q9.b connection) {
        Iterator<T> it = n().iterator();
        while (it.hasNext()) {
            ((f0.b) it.next()).c(connection);
        }
    }

    private final void w(q9.b connection) {
        Iterator<T> it = n().iterator();
        while (it.hasNext()) {
            ((f0.b) it.next()).e(connection);
        }
    }

    @NotNull
    public abstract String A(@NotNull String fileName);

    @NotNull
    protected abstract List<f0.b> n();

    @NotNull
    /* JADX INFO: renamed from: o */
    protected abstract f getConfiguration();

    protected final int p(@NotNull f0.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        int i = c.a[dVar.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 4;
        }
        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + dVar + '\'').toString());
    }

    protected final int q(@NotNull f0.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        int i = c.a[dVar.ordinal()];
        if (i == 1 || i == 2) {
            return 1;
        }
        throw new IllegalStateException(("Can't get max number of writers for journal mode '" + dVar + '\'').toString());
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    protected abstract m0 getOpenDelegate();

    protected final void x(@NotNull q9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        boolean zS = s(connection);
        getOpenDelegate().createAllTables(connection);
        if (!zS) {
            m0.a aVarOnValidateSchema = getOpenDelegate().onValidateSchema(connection);
            if (!aVarOnValidateSchema.isValid) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarOnValidateSchema.expectedFoundMsg).toString());
            }
        }
        B(connection);
        getOpenDelegate().onCreate(connection);
        u(connection);
    }

    protected final void y(@NotNull q9.b connection, int oldVersion, int newVersion) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        List<i9.b> listB = j.b(getConfiguration().migrationContainer, oldVersion, newVersion);
        if (listB == null) {
            if (!j.d(getConfiguration(), oldVersion, newVersion)) {
                m(connection);
                v(connection);
                getOpenDelegate().createAllTables(connection);
                return;
            } else {
                throw new IllegalStateException(("A migration from " + oldVersion + " to " + newVersion + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
            }
        }
        getOpenDelegate().onPreMigrate(connection);
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            ((i9.b) it.next()).migrate(connection);
        }
        m0.a aVarOnValidateSchema = getOpenDelegate().onValidateSchema(connection);
        if (aVarOnValidateSchema.isValid) {
            getOpenDelegate().onPostMigrate(connection);
            B(connection);
        } else {
            throw new IllegalStateException(("Migration didn't properly handle: " + aVarOnValidateSchema.expectedFoundMsg).toString());
        }
    }

    protected final void z(@NotNull q9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        f(connection);
        getOpenDelegate().onOpen(connection);
        w(connection);
        this.isConfigured = true;
    }
}

package jh0;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import th0.DatabaseUnknownEntry;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001c"}, d2 = {"Ljh0/d7;", "Ljh0/z6;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lth0/r;", "obj", "", "m", "(Lth0/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "p", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseUnknownEntry", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseUnknownEntry", "d", "__updateAdapterOfDatabaseUnknownEntry", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d7 extends z6 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<DatabaseUnknownEntry> __insertAdapterOfDatabaseUnknownEntry;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseUnknownEntry> __deleteAdapterOfDatabaseUnknownEntry;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseUnknownEntry> __updateAdapterOfDatabaseUnknownEntry;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/d7$a", "Landroidx/room/j;", "Lth0/r;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lth0/r;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<DatabaseUnknownEntry> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseUnknownEntry entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
            statement.U0(2, entity.getParentEntryId());
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseUnknownEntry` (`id`,`parentEntryId`) VALUES (?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/d7$b", "Landroidx/room/h;", "Lth0/r;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lth0/r;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<DatabaseUnknownEntry> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseUnknownEntry entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseUnknownEntry` WHERE `id` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/d7$c", "Landroidx/room/h;", "Lth0/r;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lth0/r;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<DatabaseUnknownEntry> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseUnknownEntry entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
            statement.U0(2, entity.getParentEntryId());
            statement.U0(3, entity.getId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseUnknownEntry` SET `id` = ?,`parentEntryId` = ? WHERE `id` = ?";
        }
    }

    /* JADX INFO: renamed from: jh0.d7$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljh0/d7$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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

    public d7(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseUnknownEntry = new a();
        this.__deleteAdapterOfDatabaseUnknownEntry = new b();
        this.__updateAdapterOfDatabaseUnknownEntry = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(d7 d7Var, DatabaseUnknownEntry databaseUnknownEntry, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return d7Var.__insertAdapterOfDatabaseUnknownEntry.insertAndReturnId(bVar, databaseUnknownEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List o(d7 d7Var, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return d7Var.__insertAdapterOfDatabaseUnknownEntry.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(d7 d7Var, DatabaseUnknownEntry databaseUnknownEntry, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return d7Var.__updateAdapterOfDatabaseUnknownEntry.handle(bVar, databaseUnknownEntry);
    }

    @Override // jh0.k
    @Nullable
    public Object a(@NotNull final List<DatabaseUnknownEntry> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.c7
            public final Object invoke(Object obj) {
                return d7.o(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Object b(@NotNull final DatabaseUnknownEntry databaseUnknownEntry, @NotNull Continuation<? super Long> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.a7
            public final Object invoke(Object obj) {
                return Long.valueOf(d7.n(this.a, databaseUnknownEntry, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Object c(@NotNull final DatabaseUnknownEntry databaseUnknownEntry, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.b7
            public final Object invoke(Object obj) {
                return Integer.valueOf(d7.q(this.a, databaseUnknownEntry, (q9.b) obj));
            }
        }, continuation);
    }
}

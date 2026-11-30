package gi0;

import java.util.List;
import ji0.DatabaseEntriesParticipantCrossRef;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001c"}, d2 = {"Lgi0/t;", "Lgi0/p;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lji0/d;", "obj", "", "m", "(Lji0/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "p", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseEntriesParticipantCrossRef", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseEntriesParticipantCrossRef", "d", "__updateAdapterOfDatabaseEntriesParticipantCrossRef", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t extends p {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final androidx.room.j<DatabaseEntriesParticipantCrossRef> __insertAdapterOfDatabaseEntriesParticipantCrossRef;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final androidx.room.h<DatabaseEntriesParticipantCrossRef> __deleteAdapterOfDatabaseEntriesParticipantCrossRef;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final androidx.room.h<DatabaseEntriesParticipantCrossRef> __updateAdapterOfDatabaseEntriesParticipantCrossRef;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"gi0/t$a", "Landroidx/room/j;", "Lji0/d;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lji0/d;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<DatabaseEntriesParticipantCrossRef> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, DatabaseEntriesParticipantCrossRef entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.d(1, entity.getUnitId());
            statement.S0(2, entity.getSubject());
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseEntriesParticipantCrossRef` (`unitId`,`subject`) VALUES (?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"gi0/t$b", "Landroidx/room/h;", "Lji0/d;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lji0/d;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<DatabaseEntriesParticipantCrossRef> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, DatabaseEntriesParticipantCrossRef entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.d(1, entity.getUnitId());
            statement.S0(2, entity.getSubject());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseEntriesParticipantCrossRef` WHERE `unitId` = ? AND `subject` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"gi0/t$c", "Landroidx/room/h;", "Lji0/d;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lji0/d;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<DatabaseEntriesParticipantCrossRef> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, DatabaseEntriesParticipantCrossRef entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.d(1, entity.getUnitId());
            statement.S0(2, entity.getSubject());
            statement.d(3, entity.getUnitId());
            statement.S0(4, entity.getSubject());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseEntriesParticipantCrossRef` SET `unitId` = ?,`subject` = ? WHERE `unitId` = ? AND `subject` = ?";
        }
    }

    /* JADX INFO: renamed from: gi0.t$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lgi0/t$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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

    public t(androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseEntriesParticipantCrossRef = new a();
        this.__deleteAdapterOfDatabaseEntriesParticipantCrossRef = new b();
        this.__updateAdapterOfDatabaseEntriesParticipantCrossRef = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(t tVar, DatabaseEntriesParticipantCrossRef databaseEntriesParticipantCrossRef, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return tVar.__insertAdapterOfDatabaseEntriesParticipantCrossRef.insertAndReturnId(bVar, databaseEntriesParticipantCrossRef);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List o(t tVar, List list, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return tVar.__insertAdapterOfDatabaseEntriesParticipantCrossRef.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(t tVar, DatabaseEntriesParticipantCrossRef databaseEntriesParticipantCrossRef, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return tVar.__updateAdapterOfDatabaseEntriesParticipantCrossRef.handle(bVar, databaseEntriesParticipantCrossRef);
    }

    @Override // ai0.j
    public Object a(final List<DatabaseEntriesParticipantCrossRef> list, Continuation<? super List<Long>> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: gi0.s
            public final Object invoke(Object obj) {
                return t.o(this.a, list, (j9.b) obj);
            }
        }, continuation);
    }

    @Override // ai0.j
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Object b(final DatabaseEntriesParticipantCrossRef databaseEntriesParticipantCrossRef, Continuation<? super Long> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: gi0.q
            public final Object invoke(Object obj) {
                return Long.valueOf(t.n(this.a, databaseEntriesParticipantCrossRef, (j9.b) obj));
            }
        }, continuation);
    }

    @Override // ai0.j
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Object c(final DatabaseEntriesParticipantCrossRef databaseEntriesParticipantCrossRef, Continuation<? super Integer> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: gi0.r
            public final Object invoke(Object obj) {
                return Integer.valueOf(t.q(this.a, databaseEntriesParticipantCrossRef, (j9.b) obj));
            }
        }, continuation);
    }
}

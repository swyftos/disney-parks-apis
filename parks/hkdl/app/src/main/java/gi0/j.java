package gi0;

import java.util.List;
import ji0.DatabaseConversationEntryParticipantCrossRef;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001c"}, d2 = {"Lgi0/j;", "Lgi0/f;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lji0/b;", "obj", "", "m", "(Lji0/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "p", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseConversationEntryParticipantCrossRef", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseConversationEntryParticipantCrossRef", "d", "__updateAdapterOfDatabaseConversationEntryParticipantCrossRef", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j extends f {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final androidx.room.j<DatabaseConversationEntryParticipantCrossRef> __insertAdapterOfDatabaseConversationEntryParticipantCrossRef;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final androidx.room.h<DatabaseConversationEntryParticipantCrossRef> __deleteAdapterOfDatabaseConversationEntryParticipantCrossRef;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final androidx.room.h<DatabaseConversationEntryParticipantCrossRef> __updateAdapterOfDatabaseConversationEntryParticipantCrossRef;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"gi0/j$a", "Landroidx/room/j;", "Lji0/b;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lji0/b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<DatabaseConversationEntryParticipantCrossRef> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, DatabaseConversationEntryParticipantCrossRef entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getEntryId());
            statement.S0(2, entity.getSubject());
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseConversationEntryParticipantCrossRef` (`entryId`,`subject`) VALUES (?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"gi0/j$b", "Landroidx/room/h;", "Lji0/b;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lji0/b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<DatabaseConversationEntryParticipantCrossRef> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, DatabaseConversationEntryParticipantCrossRef entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getEntryId());
            statement.S0(2, entity.getSubject());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseConversationEntryParticipantCrossRef` WHERE `entryId` = ? AND `subject` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"gi0/j$c", "Landroidx/room/h;", "Lji0/b;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lji0/b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<DatabaseConversationEntryParticipantCrossRef> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, DatabaseConversationEntryParticipantCrossRef entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getEntryId());
            statement.S0(2, entity.getSubject());
            statement.S0(3, entity.getEntryId());
            statement.S0(4, entity.getSubject());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseConversationEntryParticipantCrossRef` SET `entryId` = ?,`subject` = ? WHERE `entryId` = ? AND `subject` = ?";
        }
    }

    /* JADX INFO: renamed from: gi0.j$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lgi0/j$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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

    public j(androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseConversationEntryParticipantCrossRef = new a();
        this.__deleteAdapterOfDatabaseConversationEntryParticipantCrossRef = new b();
        this.__updateAdapterOfDatabaseConversationEntryParticipantCrossRef = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(j jVar, DatabaseConversationEntryParticipantCrossRef databaseConversationEntryParticipantCrossRef, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return jVar.__insertAdapterOfDatabaseConversationEntryParticipantCrossRef.insertAndReturnId(bVar, databaseConversationEntryParticipantCrossRef);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List o(j jVar, List list, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return jVar.__insertAdapterOfDatabaseConversationEntryParticipantCrossRef.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(j jVar, DatabaseConversationEntryParticipantCrossRef databaseConversationEntryParticipantCrossRef, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return jVar.__updateAdapterOfDatabaseConversationEntryParticipantCrossRef.handle(bVar, databaseConversationEntryParticipantCrossRef);
    }

    @Override // ai0.j
    public Object a(final List<DatabaseConversationEntryParticipantCrossRef> list, Continuation<? super List<Long>> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: gi0.i
            public final Object invoke(Object obj) {
                return j.o(this.a, list, (j9.b) obj);
            }
        }, continuation);
    }

    @Override // ai0.j
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Object b(final DatabaseConversationEntryParticipantCrossRef databaseConversationEntryParticipantCrossRef, Continuation<? super Long> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: gi0.h
            public final Object invoke(Object obj) {
                return Long.valueOf(j.n(this.a, databaseConversationEntryParticipantCrossRef, (j9.b) obj));
            }
        }, continuation);
    }

    @Override // ai0.j
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Object c(final DatabaseConversationEntryParticipantCrossRef databaseConversationEntryParticipantCrossRef, Continuation<? super Integer> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: gi0.g
            public final Object invoke(Object obj) {
                return Integer.valueOf(j.q(this.a, databaseConversationEntryParticipantCrossRef, (j9.b) obj));
            }
        }, continuation);
    }
}

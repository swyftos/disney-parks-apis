package ph0;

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
import sh0.DatabaseFormOptionItemCrossRef;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001c"}, d2 = {"Lph0/y;", "Lph0/u;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lsh0/e;", "obj", "", "m", "(Lsh0/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "p", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseFormOptionItemCrossRef", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseFormOptionItemCrossRef", "d", "__updateAdapterOfDatabaseFormOptionItemCrossRef", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class y extends u {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<DatabaseFormOptionItemCrossRef> __insertAdapterOfDatabaseFormOptionItemCrossRef;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseFormOptionItemCrossRef> __deleteAdapterOfDatabaseFormOptionItemCrossRef;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseFormOptionItemCrossRef> __updateAdapterOfDatabaseFormOptionItemCrossRef;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"ph0/y$a", "Landroidx/room/j;", "Lsh0/e;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lsh0/e;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<DatabaseFormOptionItemCrossRef> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseFormOptionItemCrossRef entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.f(1, entity.getParentSectionId());
            statement.U0(2, entity.getParentId());
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseFormOptionItemCrossRef` (`parentSectionId`,`parentId`) VALUES (?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"ph0/y$b", "Landroidx/room/h;", "Lsh0/e;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lsh0/e;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<DatabaseFormOptionItemCrossRef> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseFormOptionItemCrossRef entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.f(1, entity.getParentSectionId());
            statement.U0(2, entity.getParentId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseFormOptionItemCrossRef` WHERE `parentSectionId` = ? AND `parentId` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"ph0/y$c", "Landroidx/room/h;", "Lsh0/e;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lsh0/e;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<DatabaseFormOptionItemCrossRef> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseFormOptionItemCrossRef entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.f(1, entity.getParentSectionId());
            statement.U0(2, entity.getParentId());
            statement.f(3, entity.getParentSectionId());
            statement.U0(4, entity.getParentId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseFormOptionItemCrossRef` SET `parentSectionId` = ?,`parentId` = ? WHERE `parentSectionId` = ? AND `parentId` = ?";
        }
    }

    /* JADX INFO: renamed from: ph0.y$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lph0/y$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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

    public y(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseFormOptionItemCrossRef = new a();
        this.__deleteAdapterOfDatabaseFormOptionItemCrossRef = new b();
        this.__updateAdapterOfDatabaseFormOptionItemCrossRef = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(y yVar, DatabaseFormOptionItemCrossRef databaseFormOptionItemCrossRef, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return yVar.__insertAdapterOfDatabaseFormOptionItemCrossRef.insertAndReturnId(bVar, databaseFormOptionItemCrossRef);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List o(y yVar, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return yVar.__insertAdapterOfDatabaseFormOptionItemCrossRef.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(y yVar, DatabaseFormOptionItemCrossRef databaseFormOptionItemCrossRef, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return yVar.__updateAdapterOfDatabaseFormOptionItemCrossRef.handle(bVar, databaseFormOptionItemCrossRef);
    }

    @Override // jh0.k
    @Nullable
    public Object a(@NotNull final List<DatabaseFormOptionItemCrossRef> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: ph0.x
            public final Object invoke(Object obj) {
                return y.o(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Object b(@NotNull final DatabaseFormOptionItemCrossRef databaseFormOptionItemCrossRef, @NotNull Continuation<? super Long> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: ph0.v
            public final Object invoke(Object obj) {
                return Long.valueOf(y.n(this.a, databaseFormOptionItemCrossRef, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Object c(@NotNull final DatabaseFormOptionItemCrossRef databaseFormOptionItemCrossRef, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: ph0.w
            public final Object invoke(Object obj) {
                return Integer.valueOf(y.q(this.a, databaseFormOptionItemCrossRef, (q9.b) obj));
            }
        }, continuation);
    }
}

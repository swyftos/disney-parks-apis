package nh0;

import androidx.room.f0;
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
import yh0.DatabaseExperienceTypeChoices;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001c"}, d2 = {"Lnh0/e;", "Lnh0/a;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lyh0/b;", "obj", "", "m", "(Lyh0/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "p", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseExperienceTypeChoices", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseExperienceTypeChoices", "d", "__updateAdapterOfDatabaseExperienceTypeChoices", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e extends nh0.a {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<DatabaseExperienceTypeChoices> __insertAdapterOfDatabaseExperienceTypeChoices;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseExperienceTypeChoices> __deleteAdapterOfDatabaseExperienceTypeChoices;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseExperienceTypeChoices> __updateAdapterOfDatabaseExperienceTypeChoices;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"nh0/e$a", "Landroidx/room/j;", "Lyh0/b;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lyh0/b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<DatabaseExperienceTypeChoices> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseExperienceTypeChoices entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
            statement.U0(2, entity.getParentEntryId());
            String message = entity.getMessage();
            if (message == null) {
                statement.h(3);
            } else {
                statement.U0(3, message);
            }
            statement.U0(4, entity.getTargetType());
            String targetProperty = entity.getTargetProperty();
            if (targetProperty == null) {
                statement.h(5);
            } else {
                statement.U0(5, targetProperty);
            }
            statement.U0(6, entity.getSourceType());
            String sourceProperty = entity.getSourceProperty();
            if (sourceProperty == null) {
                statement.h(7);
            } else {
                statement.U0(7, sourceProperty);
            }
            String optionType = entity.getOptionType();
            if (optionType == null) {
                statement.h(8);
            } else {
                statement.U0(8, optionType);
            }
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseExperienceTypeChoices` (`id`,`parentEntryId`,`message`,`targetType`,`targetProperty`,`sourceType`,`sourceProperty`,`optionType`) VALUES (?,?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"nh0/e$b", "Landroidx/room/h;", "Lyh0/b;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lyh0/b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<DatabaseExperienceTypeChoices> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseExperienceTypeChoices entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseExperienceTypeChoices` WHERE `id` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"nh0/e$c", "Landroidx/room/h;", "Lyh0/b;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lyh0/b;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<DatabaseExperienceTypeChoices> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseExperienceTypeChoices entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
            statement.U0(2, entity.getParentEntryId());
            String message = entity.getMessage();
            if (message == null) {
                statement.h(3);
            } else {
                statement.U0(3, message);
            }
            statement.U0(4, entity.getTargetType());
            String targetProperty = entity.getTargetProperty();
            if (targetProperty == null) {
                statement.h(5);
            } else {
                statement.U0(5, targetProperty);
            }
            statement.U0(6, entity.getSourceType());
            String sourceProperty = entity.getSourceProperty();
            if (sourceProperty == null) {
                statement.h(7);
            } else {
                statement.U0(7, sourceProperty);
            }
            String optionType = entity.getOptionType();
            if (optionType == null) {
                statement.h(8);
            } else {
                statement.U0(8, optionType);
            }
            statement.U0(9, entity.getId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseExperienceTypeChoices` SET `id` = ?,`parentEntryId` = ?,`message` = ?,`targetType` = ?,`targetProperty` = ?,`sourceType` = ?,`sourceProperty` = ?,`optionType` = ? WHERE `id` = ?";
        }
    }

    /* JADX INFO: renamed from: nh0.e$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnh0/e$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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

    public e(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseExperienceTypeChoices = new a();
        this.__deleteAdapterOfDatabaseExperienceTypeChoices = new b();
        this.__updateAdapterOfDatabaseExperienceTypeChoices = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(e eVar, DatabaseExperienceTypeChoices databaseExperienceTypeChoices, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return eVar.__insertAdapterOfDatabaseExperienceTypeChoices.insertAndReturnId(bVar, databaseExperienceTypeChoices);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List o(e eVar, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return eVar.__insertAdapterOfDatabaseExperienceTypeChoices.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(e eVar, DatabaseExperienceTypeChoices databaseExperienceTypeChoices, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return eVar.__updateAdapterOfDatabaseExperienceTypeChoices.handle(bVar, databaseExperienceTypeChoices);
    }

    @Override // jh0.k
    @Nullable
    public Object a(@NotNull final List<DatabaseExperienceTypeChoices> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: nh0.d
            public final Object invoke(Object obj) {
                return e.o(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Object b(@NotNull final DatabaseExperienceTypeChoices databaseExperienceTypeChoices, @NotNull Continuation<? super Long> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: nh0.b
            public final Object invoke(Object obj) {
                return Long.valueOf(e.n(this.a, databaseExperienceTypeChoices, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Object c(@NotNull final DatabaseExperienceTypeChoices databaseExperienceTypeChoices, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: nh0.c
            public final Object invoke(Object obj) {
                return Integer.valueOf(e.q(this.a, databaseExperienceTypeChoices, (q9.b) obj));
            }
        }, continuation);
    }
}

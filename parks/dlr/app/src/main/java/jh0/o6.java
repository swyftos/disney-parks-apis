package jh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingWorkType;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import th0.DatabaseRoutingWorkResult;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000  2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006!"}, d2 = {"Ljh0/o6;", "Ljh0/k6;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingWorkType;", "_value", "", "m", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingWorkType;)Ljava/lang/String;", "Lth0/n;", "obj", "", "o", "(Lth0/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "r", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseRoutingWorkResult", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseRoutingWorkResult", "d", "__updateAdapterOfDatabaseRoutingWorkResult", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o6 extends k6 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<DatabaseRoutingWorkResult> __insertAdapterOfDatabaseRoutingWorkResult;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseRoutingWorkResult> __deleteAdapterOfDatabaseRoutingWorkResult;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseRoutingWorkResult> __updateAdapterOfDatabaseRoutingWorkResult;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/o6$a", "Landroidx/room/j;", "Lth0/n;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lth0/n;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<DatabaseRoutingWorkResult> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseRoutingWorkResult entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
            statement.U0(2, o6.this.m(entity.getWorkType()));
            statement.U0(3, entity.getParentEntryId());
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseRoutingWorkResult` (`id`,`workType`,`parentEntryId`) VALUES (?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/o6$b", "Landroidx/room/h;", "Lth0/n;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lth0/n;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<DatabaseRoutingWorkResult> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseRoutingWorkResult entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseRoutingWorkResult` WHERE `id` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/o6$c", "Landroidx/room/h;", "Lth0/n;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lth0/n;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<DatabaseRoutingWorkResult> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseRoutingWorkResult entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
            statement.U0(2, o6.this.m(entity.getWorkType()));
            statement.U0(3, entity.getParentEntryId());
            statement.U0(4, entity.getId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseRoutingWorkResult` SET `id` = ?,`workType` = ?,`parentEntryId` = ? WHERE `id` = ?";
        }
    }

    /* JADX INFO: renamed from: jh0.o6$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljh0/o6$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RoutingWorkType.values().length];
            try {
                iArr[RoutingWorkType.Assigned.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoutingWorkType.Accepted.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RoutingWorkType.Closed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RoutingWorkType.Declined.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RoutingWorkType.Cancelled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RoutingWorkType.TransferError.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RoutingWorkType.Transferred.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RoutingWorkType.Unknown.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            a = iArr;
        }
    }

    public o6(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseRoutingWorkResult = new a();
        this.__deleteAdapterOfDatabaseRoutingWorkResult = new b();
        this.__updateAdapterOfDatabaseRoutingWorkResult = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String m(RoutingWorkType _value) throws NoWhenBranchMatchedException {
        switch (e.a[_value.ordinal()]) {
            case 1:
                return "Assigned";
            case 2:
                return "Accepted";
            case 3:
                return "Closed";
            case 4:
                return "Declined";
            case 5:
                return "Cancelled";
            case 6:
                return "TransferError";
            case 7:
                return "Transferred";
            case 8:
                return "Unknown";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(o6 o6Var, DatabaseRoutingWorkResult databaseRoutingWorkResult, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return o6Var.__insertAdapterOfDatabaseRoutingWorkResult.insertAndReturnId(bVar, databaseRoutingWorkResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List q(o6 o6Var, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return o6Var.__insertAdapterOfDatabaseRoutingWorkResult.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(o6 o6Var, DatabaseRoutingWorkResult databaseRoutingWorkResult, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return o6Var.__updateAdapterOfDatabaseRoutingWorkResult.handle(bVar, databaseRoutingWorkResult);
    }

    @Override // jh0.k
    @Nullable
    public Object a(@NotNull final List<DatabaseRoutingWorkResult> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.n6
            public final Object invoke(Object obj) {
                return o6.q(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Object b(@NotNull final DatabaseRoutingWorkResult databaseRoutingWorkResult, @NotNull Continuation<? super Long> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.l6
            public final Object invoke(Object obj) {
                return Long.valueOf(o6.p(this.a, databaseRoutingWorkResult, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Object c(@NotNull final DatabaseRoutingWorkResult databaseRoutingWorkResult, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.m6
            public final Object invoke(Object obj) {
                return Integer.valueOf(o6.s(this.a, databaseRoutingWorkResult, (q9.b) obj));
            }
        }, continuation);
    }
}

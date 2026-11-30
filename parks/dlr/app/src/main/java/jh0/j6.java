package jh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.RoutingType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.EstimatedWaitTime;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingFailureType;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import th0.DatabaseRoutingResult;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0017\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006$"}, d2 = {"Ljh0/j6;", "Ljh0/f6;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;", "_value", "", "m", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;)Ljava/lang/String;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/RoutingType;", "n", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/RoutingType;)Ljava/lang/String;", "Lth0/l;", "obj", "", "q", "(Lth0/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "t", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseRoutingResult", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseRoutingResult", "d", "__updateAdapterOfDatabaseRoutingResult", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoutingResultDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoutingResultDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/RoutingResultDao_Impl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,230:1\n1#2:231\n*E\n"})
public final class j6 extends f6 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<DatabaseRoutingResult> __insertAdapterOfDatabaseRoutingResult;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseRoutingResult> __deleteAdapterOfDatabaseRoutingResult;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseRoutingResult> __updateAdapterOfDatabaseRoutingResult;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/j6$a", "Landroidx/room/j;", "Lth0/l;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lth0/l;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRoutingResultDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoutingResultDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/RoutingResultDao_Impl$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,230:1\n1#2:231\n*E\n"})
    public static final class a extends androidx.room.j<DatabaseRoutingResult> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseRoutingResult entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
            statement.U0(2, entity.getRecordId());
            statement.U0(3, j6.this.m(entity.getFailureType()));
            statement.U0(4, j6.this.n(entity.getRoutingType()));
            statement.U0(5, entity.getFailureReason());
            statement.U0(6, entity.getParentEntryId());
            EstimatedWaitTime estimatedWaitTime = entity.getEstimatedWaitTime();
            if (estimatedWaitTime == null) {
                statement.h(7);
                statement.h(8);
                return;
            }
            Boolean boolIsEWTRequested = estimatedWaitTime.isEWTRequested();
            Integer numValueOf = boolIsEWTRequested != null ? Integer.valueOf(boolIsEWTRequested.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.h(7);
            } else {
                statement.f(7, numValueOf.intValue());
            }
            Integer estimatedWaitTimeInSeconds = estimatedWaitTime.getEstimatedWaitTimeInSeconds();
            if (estimatedWaitTimeInSeconds == null) {
                statement.h(8);
            } else {
                statement.f(8, estimatedWaitTimeInSeconds.intValue());
            }
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseRoutingResult` (`id`,`recordId`,`failureType`,`routingType`,`failureReason`,`parentEntryId`,`isEWTRequested`,`estimatedWaitTimeInSeconds`) VALUES (?,?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/j6$b", "Landroidx/room/h;", "Lth0/l;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lth0/l;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<DatabaseRoutingResult> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseRoutingResult entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseRoutingResult` WHERE `id` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/j6$c", "Landroidx/room/h;", "Lth0/l;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lth0/l;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRoutingResultDao_Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoutingResultDao_Impl.kt\ncom/salesforce/android/smi/database/room/dao/RoutingResultDao_Impl$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,230:1\n1#2:231\n*E\n"})
    public static final class c extends androidx.room.h<DatabaseRoutingResult> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseRoutingResult entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
            statement.U0(2, entity.getRecordId());
            statement.U0(3, j6.this.m(entity.getFailureType()));
            statement.U0(4, j6.this.n(entity.getRoutingType()));
            statement.U0(5, entity.getFailureReason());
            statement.U0(6, entity.getParentEntryId());
            EstimatedWaitTime estimatedWaitTime = entity.getEstimatedWaitTime();
            if (estimatedWaitTime != null) {
                Boolean boolIsEWTRequested = estimatedWaitTime.isEWTRequested();
                Integer numValueOf = boolIsEWTRequested != null ? Integer.valueOf(boolIsEWTRequested.booleanValue() ? 1 : 0) : null;
                if (numValueOf == null) {
                    statement.h(7);
                } else {
                    statement.f(7, numValueOf.intValue());
                }
                Integer estimatedWaitTimeInSeconds = estimatedWaitTime.getEstimatedWaitTimeInSeconds();
                if (estimatedWaitTimeInSeconds == null) {
                    statement.h(8);
                } else {
                    statement.f(8, estimatedWaitTimeInSeconds.intValue());
                }
            } else {
                statement.h(7);
                statement.h(8);
            }
            statement.U0(9, entity.getId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseRoutingResult` SET `id` = ?,`recordId` = ?,`failureType` = ?,`routingType` = ?,`failureReason` = ?,`parentEntryId` = ?,`isEWTRequested` = ?,`estimatedWaitTimeInSeconds` = ? WHERE `id` = ?";
        }
    }

    /* JADX INFO: renamed from: jh0.j6$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljh0/j6$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[RoutingFailureType.values().length];
            try {
                iArr[RoutingFailureType.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoutingFailureType.Unknown.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RoutingFailureType.SubmissionError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RoutingFailureType.RoutingError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RoutingFailureType.Cancelled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
            int[] iArr2 = new int[RoutingType.values().length];
            try {
                iArr2[RoutingType.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RoutingType.Transfer.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[RoutingType.Conference.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[RoutingType.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            b = iArr2;
        }
    }

    public j6(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseRoutingResult = new a();
        this.__deleteAdapterOfDatabaseRoutingResult = new b();
        this.__updateAdapterOfDatabaseRoutingResult = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String m(RoutingFailureType _value) throws NoWhenBranchMatchedException {
        int i = e.a[_value.ordinal()];
        if (i == 1) {
            return "None";
        }
        if (i == 2) {
            return "Unknown";
        }
        if (i == 3) {
            return "SubmissionError";
        }
        if (i == 4) {
            return "RoutingError";
        }
        if (i == 5) {
            return "Cancelled";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String n(RoutingType _value) throws NoWhenBranchMatchedException {
        int i = e.b[_value.ordinal()];
        if (i == 1) {
            return "Initial";
        }
        if (i == 2) {
            return "Transfer";
        }
        if (i == 3) {
            return "Conference";
        }
        if (i == 4) {
            return "Unknown";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long r(j6 j6Var, DatabaseRoutingResult databaseRoutingResult, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return j6Var.__insertAdapterOfDatabaseRoutingResult.insertAndReturnId(bVar, databaseRoutingResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s(j6 j6Var, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return j6Var.__insertAdapterOfDatabaseRoutingResult.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int u(j6 j6Var, DatabaseRoutingResult databaseRoutingResult, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return j6Var.__updateAdapterOfDatabaseRoutingResult.handle(bVar, databaseRoutingResult);
    }

    @Override // jh0.k
    @Nullable
    public Object a(@NotNull final List<DatabaseRoutingResult> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.i6
            public final Object invoke(Object obj) {
                return j6.s(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Object b(@NotNull final DatabaseRoutingResult databaseRoutingResult, @NotNull Continuation<? super Long> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.h6
            public final Object invoke(Object obj) {
                return Long.valueOf(j6.r(this.a, databaseRoutingResult, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Object c(@NotNull final DatabaseRoutingResult databaseRoutingResult, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.g6
            public final Object invoke(Object obj) {
                return Integer.valueOf(j6.u(this.a, databaseRoutingResult, (q9.b) obj));
            }
        }, continuation);
    }
}

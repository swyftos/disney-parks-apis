package jh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.SessionStatus;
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
import th0.DatabaseSessionStatusChanged;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000  2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006!"}, d2 = {"Ljh0/t6;", "Ljh0/p6;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;", "_value", "", "m", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/SessionStatus;)Ljava/lang/String;", "Lth0/p;", "obj", "", "o", "(Lth0/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "r", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseSessionStatusChanged", "Landroidx/room/h;", "c", "Landroidx/room/h;", "__deleteAdapterOfDatabaseSessionStatusChanged", "d", "__updateAdapterOfDatabaseSessionStatusChanged", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t6 extends p6 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.j<DatabaseSessionStatusChanged> __insertAdapterOfDatabaseSessionStatusChanged;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseSessionStatusChanged> __deleteAdapterOfDatabaseSessionStatusChanged;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final androidx.room.h<DatabaseSessionStatusChanged> __updateAdapterOfDatabaseSessionStatusChanged;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/t6$a", "Landroidx/room/j;", "Lth0/p;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lth0/p;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<DatabaseSessionStatusChanged> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseSessionStatusChanged entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
            statement.U0(2, entity.getSessionId());
            statement.U0(3, entity.getChannelAddressIdentifier());
            statement.g(4, m9.v.b(entity.getConversationId()));
            statement.U0(5, t6.this.m(entity.getSessionStatus()));
            statement.f(6, entity.getSessionStartTime());
            SessionStatus sessionStatusPrev = entity.getSessionStatusPrev();
            if (sessionStatusPrev == null) {
                statement.h(7);
            } else {
                statement.U0(7, t6.this.m(sessionStatusPrev));
            }
            Long sessionEndTime = entity.getSessionEndTime();
            if (sessionEndTime == null) {
                statement.h(8);
            } else {
                statement.f(8, sessionEndTime.longValue());
            }
            String sessionEndedByRole = entity.getSessionEndedByRole();
            if (sessionEndedByRole == null) {
                statement.h(9);
            } else {
                statement.U0(9, sessionEndedByRole);
            }
            statement.U0(10, entity.getParentEntryId());
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseSessionStatusChanged` (`id`,`sessionId`,`channelAddressIdentifier`,`conversationId`,`sessionStatus`,`sessionStartTime`,`sessionStatusPrev`,`sessionEndTime`,`sessionEndedByRole`,`parentEntryId`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/t6$b", "Landroidx/room/h;", "Lth0/p;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lth0/p;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<DatabaseSessionStatusChanged> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseSessionStatusChanged entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseSessionStatusChanged` WHERE `id` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"jh0/t6$c", "Landroidx/room/h;", "Lth0/p;", "", "createQuery", "()Ljava/lang/String;", "Lq9/d;", "statement", "entity", "", "a", "(Lq9/d;Lth0/p;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<DatabaseSessionStatusChanged> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(q9.d statement, DatabaseSessionStatusChanged entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.U0(1, entity.getId());
            statement.U0(2, entity.getSessionId());
            statement.U0(3, entity.getChannelAddressIdentifier());
            statement.g(4, m9.v.b(entity.getConversationId()));
            statement.U0(5, t6.this.m(entity.getSessionStatus()));
            statement.f(6, entity.getSessionStartTime());
            SessionStatus sessionStatusPrev = entity.getSessionStatusPrev();
            if (sessionStatusPrev == null) {
                statement.h(7);
            } else {
                statement.U0(7, t6.this.m(sessionStatusPrev));
            }
            Long sessionEndTime = entity.getSessionEndTime();
            if (sessionEndTime == null) {
                statement.h(8);
            } else {
                statement.f(8, sessionEndTime.longValue());
            }
            String sessionEndedByRole = entity.getSessionEndedByRole();
            if (sessionEndedByRole == null) {
                statement.h(9);
            } else {
                statement.U0(9, sessionEndedByRole);
            }
            statement.U0(10, entity.getParentEntryId());
            statement.U0(11, entity.getId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseSessionStatusChanged` SET `id` = ?,`sessionId` = ?,`channelAddressIdentifier` = ?,`conversationId` = ?,`sessionStatus` = ?,`sessionStartTime` = ?,`sessionStatusPrev` = ?,`sessionEndTime` = ?,`sessionEndedByRole` = ?,`parentEntryId` = ? WHERE `id` = ?";
        }
    }

    /* JADX INFO: renamed from: jh0.t6$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljh0/t6$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
            int[] iArr = new int[SessionStatus.values().length];
            try {
                iArr[SessionStatus.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SessionStatus.Ended.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SessionStatus.Waiting.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SessionStatus.New.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SessionStatus.Consent.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SessionStatus.Inactive.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SessionStatus.Error.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SessionStatus.Paused.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            a = iArr;
        }
    }

    public t6(@NotNull androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseSessionStatusChanged = new a();
        this.__deleteAdapterOfDatabaseSessionStatusChanged = new b();
        this.__updateAdapterOfDatabaseSessionStatusChanged = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String m(SessionStatus _value) throws NoWhenBranchMatchedException {
        switch (e.a[_value.ordinal()]) {
            case 1:
                return "Active";
            case 2:
                return "Ended";
            case 3:
                return "Waiting";
            case 4:
                return "New";
            case 5:
                return "Consent";
            case 6:
                return "Inactive";
            case 7:
                return "Error";
            case 8:
                return "Paused";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(t6 t6Var, DatabaseSessionStatusChanged databaseSessionStatusChanged, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return t6Var.__insertAdapterOfDatabaseSessionStatusChanged.insertAndReturnId(bVar, databaseSessionStatusChanged);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List q(t6 t6Var, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return t6Var.__insertAdapterOfDatabaseSessionStatusChanged.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(t6 t6Var, DatabaseSessionStatusChanged databaseSessionStatusChanged, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return t6Var.__updateAdapterOfDatabaseSessionStatusChanged.handle(bVar, databaseSessionStatusChanged);
    }

    @Override // jh0.k
    @Nullable
    public Object a(@NotNull final List<DatabaseSessionStatusChanged> list, @NotNull Continuation<? super List<Long>> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.s6
            public final Object invoke(Object obj) {
                return t6.q(this.a, list, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Object b(@NotNull final DatabaseSessionStatusChanged databaseSessionStatusChanged, @NotNull Continuation<? super Long> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.r6
            public final Object invoke(Object obj) {
                return Long.valueOf(t6.p(this.a, databaseSessionStatusChanged, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // jh0.k
    @Nullable
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Object c(@NotNull final DatabaseSessionStatusChanged databaseSessionStatusChanged, @NotNull Continuation<? super Integer> continuation) {
        return m9.c.g(this.__db, false, true, new Function1() { // from class: jh0.q6
            public final Object invoke(Object obj) {
                return Integer.valueOf(t6.s(this.a, databaseSessionStatusChanged, (q9.b) obj));
            }
        }, continuation);
    }
}

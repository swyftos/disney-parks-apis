package androidx.coroutines;

import androidx.security.crypto.MasterKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import g9.a;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q9.d;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001;Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0004\u0012\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u001b\u0010\u001aJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J9\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070'2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u000bH\u0000¢\u0006\u0004\b(\u0010)J1\u0010+\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020$0*2\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\tH\u0000¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b/\u0010.J\u0010\u00100\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b0\u0010\u001dJ@\u00105\u001a\u00020\u000b2\u000e\u00101\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t2\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f022\u000e\b\u0002\u00104\u001a\b\u0012\u0004\u0012\u00020\u000f02H\u0080@¢\u0006\u0004\b5\u00106J/\u00107\u001a\u00020\u000f2\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f022\u000e\b\u0002\u00104\u001a\b\u0012\u0004\u0012\u00020\u000f02H\u0000¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000fH\u0000¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010>R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR&\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\u0004\u0012\u00020\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR \u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010>R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010T\u001a\u00060Qj\u0002`R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010SR(\u0010[\u001a\b\u0012\u0004\u0012\u00020\u000b028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010Z¨\u0006\\"}, d2 = {"Landroidx/room/f1;", ResidentOffersDataFactory.EMPTY_STRING, "Landroidx/room/f0;", "database", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "shadowTablesMap", ResidentOffersDataFactory.EMPTY_STRING, "viewTables", ResidentOffersDataFactory.EMPTY_STRING, "tableNames", ResidentOffersDataFactory.EMPTY_STRING, "useTempTable", "Lkotlin/Function1;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "onInvalidatedTablesIds", "<init>", "(Landroidx/room/f0;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "names", "u", "([Ljava/lang/String;)[Ljava/lang/String;", "Landroidx/room/w;", "connection", "tableId", "w", "(Landroidx/room/w;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "n", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Landroidx/room/w;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lq9/b;", "l", "(Lq9/b;)V", "resolvedTableNames", ResidentOffersDataFactory.EMPTY_STRING, "tableIds", "emitInitialState", "Lpo0/i;", "m", "([Ljava/lang/String;[IZ)Lpo0/i;", "Lkotlin/Pair;", "z", "([Ljava/lang/String;)Lkotlin/Pair;", "p", "([I)Z", "q", "y", "tables", "Lkotlin/Function0;", "onRefreshScheduled", "onRefreshCompleted", "r", "([Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "t", "()V", "a", "Landroidx/room/f0;", "b", "Ljava/util/Map;", "c", "d", "Z", "e", "Lkotlin/jvm/functions/Function1;", "f", "tableIdLookup", "g", "[Ljava/lang/String;", "tablesNames", "Landroidx/room/t;", "h", "Landroidx/room/t;", "observedTableStates", "Landroidx/room/u;", "i", "Landroidx/room/u;", "observedTableVersions", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/room/concurrent/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pendingRefresh", "k", "Lkotlin/jvm/functions/Function0;", "getOnAllowRefresh$room_runtime", "()Lkotlin/jvm/functions/Function0;", "v", "(Lkotlin/jvm/functions/Function0;)V", "onAllowRefresh", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 CloseBarrier.kt\nandroidx/room/concurrent/CloseBarrierKt\n*L\n1#1,640:1\n216#2,2:641\n13472#3:643\n13473#3:645\n12667#3,2:657\n1#4:644\n37#5:646\n36#5,3:647\n99#6,7:650\n99#6,5:659\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker\n*L\n191#1:641,2\n289#1:643\n289#1:645\n374#1:657,2\n293#1:646\n293#1:647,3\n305#1:650,7\n407#1:659,5\n*E\n"})
public final class f1 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String[] m = {"INSERT", "UPDATE", "DELETE"};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final f0 database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Map<String, String> shadowTablesMap;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Map<String, Set<String>> viewTables;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean useTempTable;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Function1<Set<Integer>, Unit> onInvalidatedTablesIds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final Map<String, Integer> tableIdLookup;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final String[] tablesNames;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final t observedTableStates;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final u observedTableVersions;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final AtomicBoolean pendingRefresh;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private Function0<Boolean> onAllowRefresh;

    /* JADX INFO: renamed from: androidx.room.f1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Landroidx/room/f1$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "tableName", "triggerType", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "TRIGGERS", "[Ljava/lang/String;", "UPDATE_TABLE_NAME", "Ljava/lang/String;", "TABLE_ID_COLUMN_NAME", "INVALIDATED_COLUMN_NAME", "CREATE_TRACKING_TABLE_SQL", "DROP_TRACKING_TABLE_SQL", "SELECT_UPDATED_TABLES_SQL", "RESET_UPDATED_TABLES_SQL", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String tableName, String triggerType) {
            return "room_table_modification_trigger_" + tableName + '_' + triggerType;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0, 1}, l = {445, 453}, m = "checkInvalidatedTables", n = {"connection", "invalidatedTableIds"}, s = {"L$0", "L$0"})
    static final class b extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return f1.this.j(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lpo0/j;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1", f = "InvalidationTracker.kt", i = {0, 1}, l = {239, 239, 243}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    static final class c extends SuspendLambda implements Function2<po0.j<? super Set<? extends String>>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ int[] r;
        final /* synthetic */ boolean s;
        final /* synthetic */ String[] t;

        /* JADX INFO: renamed from: androidx.room.f1$c$a, reason: from Kotlin metadata */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1", f = "InvalidationTracker.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
        static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int o;
            final /* synthetic */ f1 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            p0(f1 f1Var, Continuation<? super p0> continuation) {
                super(2, continuation);
                this.p = f1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new p0(this.p, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    f1 f1Var = this.p;
                    this.o = 1;
                    if (f1Var.y(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$createFlow$1$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,640:1\n3912#2:641\n4011#2:642\n13537#2,2:643\n4012#2,2:645\n13539#2:647\n4014#2:648\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$createFlow$1$2\n*L\n251#1:641\n251#1:642\n251#1:643,2\n251#1:645,2\n251#1:647\n251#1:648\n*E\n"})
        static final class b<T> implements po0.j {
            final /* synthetic */ Ref.ObjectRef<int[]> a;
            final /* synthetic */ boolean b;
            final /* synthetic */ po0.j<Set<String>> c;
            final /* synthetic */ String[] d;
            final /* synthetic */ int[] e;

            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2", f = "InvalidationTracker.kt", i = {0, 1}, l = {247, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE}, m = "emit", n = {"newVersions", "newVersions"}, s = {"L$0", "L$0"})
            static final class a extends ContinuationImpl {
                Object o;
                /* synthetic */ Object p;
                final /* synthetic */ b<T> q;
                int r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                a(b<? super T> bVar, Continuation<? super a> continuation) {
                    super(continuation);
                    this.q = bVar;
                }

                public final Object invokeSuspend(Object obj) {
                    this.p = obj;
                    this.r |= Integer.MIN_VALUE;
                    return this.q.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            b(Ref.ObjectRef<int[]> objectRef, boolean z, po0.j<? super Set<String>> jVar, String[] strArr, int[] iArr) {
                this.a = objectRef;
                this.b = z;
                this.c = jVar;
                this.d = strArr;
                this.e = iArr;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
            
                if (r14.emit(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x009c, code lost:
            
                if (r14.emit(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x009e, code lost:
            
                return r1;
             */
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(int[] r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
                /*
                    r12 = this;
                    boolean r0 = r14 instanceof androidx.room.f1.c.b.a
                    if (r0 == 0) goto L13
                    r0 = r14
                    androidx.room.f1$c$b$a r0 = (androidx.room.f1.c.b.a) r0
                    int r1 = r0.r
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.r = r1
                    goto L18
                L13:
                    androidx.room.f1$c$b$a r0 = new androidx.room.f1$c$b$a
                    r0.<init>(r12, r14)
                L18:
                    java.lang.Object r14 = r0.p
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.r
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L39
                    if (r2 == r4) goto L31
                    if (r2 != r3) goto L29
                    goto L31
                L29:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r13)
                    throw r12
                L31:
                    java.lang.Object r13 = r0.o
                    int[] r13 = (int[]) r13
                    kotlin.ResultKt.throwOnFailure(r14)
                    goto L9f
                L39:
                    kotlin.ResultKt.throwOnFailure(r14)
                    kotlin.jvm.internal.Ref$ObjectRef<int[]> r14 = r12.a
                    java.lang.Object r2 = r14.element
                    if (r2 != 0) goto L59
                    boolean r14 = r12.b
                    if (r14 == 0) goto L9f
                    po0.j<java.util.Set<java.lang.String>> r14 = r12.c
                    java.lang.String[] r2 = r12.d
                    java.util.Set r2 = kotlin.collections.ArraysKt.toSet(r2)
                    r0.o = r13
                    r0.r = r4
                    java.lang.Object r14 = r14.emit(r2, r0)
                    if (r14 != r1) goto L9f
                    goto L9e
                L59:
                    java.lang.String[] r2 = r12.d
                    int[] r4 = r12.e
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r5.<init>()
                    int r6 = r2.length
                    r7 = 0
                    r8 = r7
                L65:
                    if (r7 >= r6) goto L88
                    r9 = r2[r7]
                    int r10 = r8 + 1
                    java.lang.Object r11 = r14.element
                    if (r11 == 0) goto L80
                    int[] r11 = (int[]) r11
                    r8 = r4[r8]
                    r11 = r11[r8]
                    r8 = r13[r8]
                    if (r11 == r8) goto L7c
                    r5.add(r9)
                L7c:
                    int r7 = r7 + 1
                    r8 = r10
                    goto L65
                L80:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r13 = "Required value was null."
                    r12.<init>(r13)
                    throw r12
                L88:
                    boolean r14 = r5.isEmpty()
                    if (r14 != 0) goto L9f
                    po0.j<java.util.Set<java.lang.String>> r14 = r12.c
                    java.util.Set r2 = kotlin.collections.CollectionsKt.toSet(r5)
                    r0.o = r13
                    r0.r = r3
                    java.lang.Object r14 = r14.emit(r2, r0)
                    if (r14 != r1) goto L9f
                L9e:
                    return r1
                L9f:
                    kotlin.jvm.internal.Ref$ObjectRef<int[]> r12 = r12.a
                    r12.element = r13
                    kotlin.Unit r12 = kotlin.Unit.INSTANCE
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.room.f1.c.b.emit(int[], kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int[] iArr, boolean z, String[] strArr, Continuation<? super c> continuation) {
            super(2, continuation);
            this.r = iArr;
            this.s = z;
            this.t = strArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = f1.this.new c(this.r, this.s, this.t, continuation);
            cVar.p = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
        
            if (kotlinx.coroutines.i.g((kotlin.coroutines.CoroutineContext) r12, r5, r11) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
        
            if (r12.a(r4, r11) == r0) goto L28;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.o
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L33
                if (r1 == r5) goto L2b
                if (r1 == r4) goto L23
                if (r1 == r3) goto L1a
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L1f
                goto L95
            L1f:
                r0 = move-exception
                r12 = r0
                goto L9b
            L23:
                java.lang.Object r1 = r11.p
                po0.j r1 = (po0.j) r1
                kotlin.ResultKt.throwOnFailure(r12)
                goto L71
            L2b:
                java.lang.Object r1 = r11.p
                po0.j r1 = (po0.j) r1
                kotlin.ResultKt.throwOnFailure(r12)
                goto L5d
            L33:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.p
                po0.j r12 = (po0.j) r12
                androidx.room.f1 r1 = androidx.coroutines.f1.this
                androidx.room.t r1 = androidx.coroutines.f1.e(r1)
                int[] r6 = r11.r
                boolean r1 = r1.i(r6)
                if (r1 == 0) goto L73
                androidx.room.f1 r1 = androidx.coroutines.f1.this
                androidx.room.f0 r1 = androidx.coroutines.f1.d(r1)
                r11.p = r12
                r11.o = r5
                r5 = 0
                java.lang.Object r1 = m9.c.e(r1, r5, r11)
                if (r1 != r0) goto L5a
                goto L94
            L5a:
                r10 = r1
                r1 = r12
                r12 = r10
            L5d:
                kotlin.coroutines.CoroutineContext r12 = (kotlin.coroutines.CoroutineContext) r12
                androidx.room.f1$c$a r5 = new androidx.room.f1$c$a
                androidx.room.f1 r6 = androidx.coroutines.f1.this
                r5.<init>(r6, r2)
                r11.p = r1
                r11.o = r4
                java.lang.Object r12 = kotlinx.coroutines.i.g(r12, r5, r11)
                if (r12 != r0) goto L71
                goto L94
            L71:
                r7 = r1
                goto L74
            L73:
                r7 = r12
            L74:
                kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> L1f
                r5.<init>()     // Catch: java.lang.Throwable -> L1f
                androidx.room.f1 r12 = androidx.coroutines.f1.this     // Catch: java.lang.Throwable -> L1f
                androidx.room.u r12 = androidx.coroutines.f1.f(r12)     // Catch: java.lang.Throwable -> L1f
                androidx.room.f1$c$b r4 = new androidx.room.f1$c$b     // Catch: java.lang.Throwable -> L1f
                boolean r6 = r11.s     // Catch: java.lang.Throwable -> L1f
                java.lang.String[] r8 = r11.t     // Catch: java.lang.Throwable -> L1f
                int[] r9 = r11.r     // Catch: java.lang.Throwable -> L1f
                r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L1f
                r11.p = r2     // Catch: java.lang.Throwable -> L1f
                r11.o = r3     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r12 = r12.a(r4, r11)     // Catch: java.lang.Throwable -> L1f
                if (r12 != r0) goto L95
            L94:
                return r0
            L95:
                kotlin.KotlinNothingValueException r12 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L1f
                r12.<init>()     // Catch: java.lang.Throwable -> L1f
                throw r12     // Catch: java.lang.Throwable -> L1f
            L9b:
                androidx.room.f1 r0 = androidx.coroutines.f1.this
                androidx.room.t r0 = androidx.coroutines.f1.e(r0)
                int[] r11 = r11.r
                r0.j(r11)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.f1.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(po0.j<? super Set<String>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0}, l = {417}, m = "notifyInvalidation", n = {"$this$ifNotClosed$iv"}, s = {"L$0"})
    static final class d extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return f1.this.n(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/room/a1;", "connection", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Landroidx/room/a1;)Ljava/util/Set;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1", f = "InvalidationTracker.kt", i = {0}, l = {418, 425}, m = "invokeSuspend", n = {"connection"}, s = {"L$0"})
    static final class e extends SuspendLambda implements Function2<a1, Continuation<? super Set<? extends Integer>>, Object> {
        int o;
        /* synthetic */ Object p;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/room/z0;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Landroidx/room/z0;)Ljava/util/Set;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1", f = "InvalidationTracker.kt", i = {}, l = {426}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<z0<Set<? extends Integer>>, Continuation<? super Set<? extends Integer>>, Object> {
            int o;
            private /* synthetic */ Object p;
            final /* synthetic */ f1 q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f1 f1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.q = f1Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(z0<Set<Integer>> z0Var, Continuation<? super Set<Integer>> continuation) {
                return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.q, continuation);
                aVar.p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                z0 z0Var = (z0) this.p;
                f1 f1Var = this.q;
                this.o = 1;
                Object objJ = f1Var.j(z0Var, this);
                return objJ == coroutine_suspended ? coroutine_suspended : objJ;
            }
        }

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(a1 a1Var, Continuation<? super Set<Integer>> continuation) {
            return create(a1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = f1.this.new e(continuation);
            eVar.p = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
        
            if (r7 == r0) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: android.database.SQLException -> L5a
                goto L57
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                java.lang.Object r1 = r6.p
                androidx.room.a1 r1 = (androidx.coroutines.a1) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L35
            L22:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.p
                r1 = r7
                androidx.room.a1 r1 = (androidx.coroutines.a1) r1
                r6.p = r1
                r6.o = r3
                java.lang.Object r7 = r1.d(r6)
                if (r7 != r0) goto L35
                goto L56
            L35:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L42
                java.util.Set r6 = kotlin.collections.SetsKt.emptySet()
                return r6
            L42:
                androidx.room.a1$a r7 = androidx.room.a1.a.IMMEDIATE     // Catch: android.database.SQLException -> L5a
                androidx.room.f1$e$a r3 = new androidx.room.f1$e$a     // Catch: android.database.SQLException -> L5a
                androidx.room.f1 r4 = androidx.coroutines.f1.this     // Catch: android.database.SQLException -> L5a
                r5 = 0
                r3.<init>(r4, r5)     // Catch: android.database.SQLException -> L5a
                r6.p = r5     // Catch: android.database.SQLException -> L5a
                r6.o = r2     // Catch: android.database.SQLException -> L5a
                java.lang.Object r7 = r1.c(r7, r3, r6)     // Catch: android.database.SQLException -> L5a
                if (r7 != r0) goto L57
            L56:
                return r0
            L57:
                java.util.Set r7 = (java.util.Set) r7     // Catch: android.database.SQLException -> L5a
                return r7
            L5a:
                java.util.Set r6 = kotlin.collections.SetsKt.emptySet()
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.f1.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0, 0}, l = {372}, m = "refreshInvalidation$room_runtime", n = {"onRefreshCompleted", "tableIds"}, s = {"L$0", "L$1"})
    static final class f extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return f1.this.r(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.room.f1$g, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$refreshInvalidationAsync$3", f = "InvalidationTracker.kt", i = {}, l = {394}, m = "invokeSuspend", n = {}, s = {})
    static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ Function0<Unit> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p0(Function0<Unit> function0, Continuation<? super p0> continuation) {
            super(2, continuation);
            this.q = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f1.this.new p0(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    f1 f1Var = f1.this;
                    this.o = 1;
                    obj = f1Var.n(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.q.invoke();
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                this.q.invoke();
                throw th2;
            }
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0, 0, 1, 1, 1}, l = {328, 333}, m = "startTrackingTable", n = {"connection", "tableId", "connection", "tableName", "tableId"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0"})
    static final class h extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        int r;
        int s;
        int t;
        /* synthetic */ Object u;
        int w;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.u = obj;
            this.w |= Integer.MIN_VALUE;
            return f1.this.w(null, 0, this);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0, 0}, l = {347}, m = "stopTrackingTable", n = {"connection", "tableName"}, s = {"L$0", "L$1"})
    static final class i extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        int r;
        int s;
        /* synthetic */ Object t;
        int v;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            return f1.this.x(null, 0, this);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0}, l = {306}, m = "syncTriggers$room_runtime", n = {"$this$ifNotClosed$iv"}, s = {"L$0"})
    static final class j extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return f1.this.y(this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/room/a1;", "connection", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Landroidx/room/a1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1", f = "InvalidationTracker.kt", i = {0, 1, 1}, l = {307, 314}, m = "invokeSuspend", n = {"connection", "this_$iv", "$this$withLock$iv$iv"}, s = {"L$0", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$syncTriggers$2$1\n+ 2 InvalidationTracker.kt\nandroidx/room/ObservedTableStates\n+ 3 ReentrantLock.kt\nandroidx/room/concurrent/ReentrantLockKt\n*L\n1#1,640:1\n526#2:641\n527#2,21:645\n549#2,8:667\n28#3,3:642\n32#3:666\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$syncTriggers$2$1\n*L\n313#1:641\n313#1:645,21\n313#1:667,8\n313#1:642,3\n313#1:666\n*E\n"})
    static final class k extends SuspendLambda implements Function2<a1, Continuation<? super Unit>, Object> {
        Object o;
        int p;
        /* synthetic */ Object q;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/room/z0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Landroidx/room/z0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1", f = "InvalidationTracker.kt", i = {0, 0, 1, 1}, l = {318, 319}, m = "invokeSuspend", n = {"$this$forEachIndexed$iv", "index$iv", "$this$forEachIndexed$iv", "index$iv"}, s = {"L$0", "I$0", "L$0", "I$0"})
        @SourceDebugExtension({"SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,640:1\n13537#2,3:641\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1\n*L\n315#1:641,3\n*E\n"})
        static final class a extends SuspendLambda implements Function2<z0<Unit>, Continuation<? super Unit>, Object> {
            Object o;
            Object p;
            Object q;
            int r;
            int s;
            int t;
            int u;
            final /* synthetic */ t.a[] v;
            final /* synthetic */ f1 w;
            final /* synthetic */ a1 x;

            /* JADX INFO: renamed from: androidx.room.f1$k$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final /* synthetic */ class C0046a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[t.a.values().length];
                    try {
                        iArr[t.a.NO_OP.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[t.a.ADD.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[t.a.REMOVE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(t.a[] aVarArr, f1 f1Var, a1 a1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.v = aVarArr;
                this.w = f1Var;
                this.x = a1Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(z0<Unit> z0Var, Continuation<? super Unit> continuation) {
                return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.v, this.w, this.x, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x003e  */
            /* JADX WARN: Code duplicated, block: B:26:0x0086  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0086 -> B:27:0x0087). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r11.u
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L2c
                    if (r1 == r3) goto Le
                    if (r1 != r2) goto L24
                Le:
                    int r1 = r11.t
                    int r4 = r11.s
                    int r5 = r11.r
                    java.lang.Object r6 = r11.q
                    androidx.room.a1 r6 = (androidx.coroutines.a1) r6
                    java.lang.Object r7 = r11.p
                    androidx.room.f1 r7 = (androidx.coroutines.f1) r7
                    java.lang.Object r8 = r11.o
                    androidx.room.t$a[] r8 = (androidx.room.t.a[]) r8
                    kotlin.ResultKt.throwOnFailure(r12)
                    goto L68
                L24:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L2c:
                    kotlin.ResultKt.throwOnFailure(r12)
                    androidx.room.t$a[] r12 = r11.v
                    androidx.room.f1 r1 = r11.w
                    androidx.room.a1 r4 = r11.x
                    int r5 = r12.length
                    r6 = 0
                    r8 = r12
                    r7 = r1
                    r12 = r4
                    r1 = r5
                    r4 = r6
                L3c:
                    if (r4 >= r1) goto L89
                    r5 = r8[r4]
                    int r9 = r6 + 1
                    int[] r10 = androidx.room.f1.k.a.C0046a.a
                    int r5 = r5.ordinal()
                    r5 = r10[r5]
                    if (r5 == r3) goto L86
                    if (r5 == r2) goto L71
                    r10 = 3
                    if (r5 != r10) goto L6b
                    r11.o = r8
                    r11.p = r7
                    r11.q = r12
                    r11.r = r9
                    r11.s = r4
                    r11.t = r1
                    r11.u = r2
                    java.lang.Object r5 = androidx.coroutines.f1.i(r7, r12, r6, r11)
                    if (r5 != r0) goto L66
                    goto L85
                L66:
                    r6 = r12
                    r5 = r9
                L68:
                    r12 = r6
                    r6 = r5
                    goto L87
                L6b:
                    kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
                    r11.<init>()
                    throw r11
                L71:
                    r11.o = r8
                    r11.p = r7
                    r11.q = r12
                    r11.r = r9
                    r11.s = r4
                    r11.t = r1
                    r11.u = r3
                    java.lang.Object r5 = androidx.coroutines.f1.h(r7, r12, r6, r11)
                    if (r5 != r0) goto L66
                L85:
                    return r0
                L86:
                    r6 = r9
                L87:
                    int r4 = r4 + r3
                    goto L3c
                L89:
                    kotlin.Unit r11 = kotlin.Unit.INSTANCE
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.room.f1.k.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(a1 a1Var, Continuation<? super Unit> continuation) {
            return create(a1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = f1.this.new k(continuation);
            kVar.q = obj;
            return kVar;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0072  */
        public final Object invokeSuspend(Object obj) throws Throwable {
            a1 a1Var;
            Object objD;
            t tVar;
            ReentrantLock reentrantLock;
            t.a[] aVarArr;
            t.a aVar;
            t tVar2;
            ReentrantLock reentrantLock2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            boolean z = true;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a1Var = (a1) this.q;
                this.q = a1Var;
                this.p = 1;
                objD = a1Var.d(this);
                if (objD != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                reentrantLock2 = (ReentrantLock) this.o;
                tVar2 = (t) this.q;
                try {
                    ResultKt.throwOnFailure(obj);
                    reentrantLock = reentrantLock2;
                    tVar = tVar2;
                    tVar.inProgressSync = false;
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        tVar2.inProgressSync = false;
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                        reentrantLock = reentrantLock2;
                        reentrantLock.unlock();
                        throw th;
                    }
                }
            }
            a1Var = (a1) this.q;
            ResultKt.throwOnFailure(obj);
            objD = obj;
            if (((Boolean) objD).booleanValue()) {
                return Unit.INSTANCE;
            }
            tVar = f1.this.observedTableStates;
            f1 f1Var = f1.this;
            reentrantLock = tVar.onSyncLock;
            reentrantLock.lock();
            try {
                tVar.inProgressSync = true;
                ReentrantLock reentrantLock3 = tVar.lock;
                reentrantLock3.lock();
                try {
                    if (tVar.needsSync) {
                        tVar.needsSync = false;
                        int length = tVar.tableObserversCount.length;
                        aVarArr = new t.a[length];
                        int i2 = 0;
                        boolean z2 = false;
                        while (i2 < length) {
                            boolean z3 = tVar.tableObserversCount[i2] > 0 ? z : false;
                            if (z3 != tVar.tableObservedState[i2]) {
                                tVar.tableObservedState[i2] = z3;
                                aVar = z3 ? t.a.ADD : t.a.REMOVE;
                                z2 = true;
                            } else {
                                aVar = t.a.NO_OP;
                            }
                            aVarArr[i2] = aVar;
                            i2++;
                            z = true;
                        }
                        if (!z2) {
                            aVarArr = null;
                        }
                    } else {
                        aVarArr = null;
                    }
                    reentrantLock3.unlock();
                    if (aVarArr != null) {
                        try {
                            if (aVarArr.length != 0) {
                                a1.a aVar2 = a1.a.IMMEDIATE;
                                a aVar3 = new a(aVarArr, f1Var, a1Var, null);
                                this.q = tVar;
                                this.o = reentrantLock;
                                this.p = 2;
                                if (a1Var.c(aVar2, aVar3, this) != coroutine_suspended) {
                                    tVar2 = tVar;
                                    reentrantLock2 = reentrantLock;
                                    reentrantLock = reentrantLock2;
                                    tVar = tVar2;
                                }
                                return coroutine_suspended;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            tVar2 = tVar;
                            reentrantLock2 = reentrantLock;
                            tVar2.inProgressSync = false;
                            throw th;
                        }
                    }
                    tVar.inProgressSync = false;
                    Unit unit2 = Unit.INSTANCE;
                    reentrantLock.unlock();
                    return Unit.INSTANCE;
                } catch (Throwable th5) {
                    reentrantLock3.unlock();
                    throw th5;
                }
            } catch (Throwable th6) {
                th = th6;
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f1(@NotNull f0 f0Var, @NotNull Map<String, String> map, @NotNull Map<String, ? extends Set<String>> map2, @NotNull String[] strArr, boolean z, @NotNull Function1<? super Set<Integer>, Unit> function1) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(f0Var, "database");
        Intrinsics.checkNotNullParameter(map, "shadowTablesMap");
        Intrinsics.checkNotNullParameter(map2, "viewTables");
        Intrinsics.checkNotNullParameter(strArr, "tableNames");
        Intrinsics.checkNotNullParameter(function1, "onInvalidatedTablesIds");
        this.database = f0Var;
        this.shadowTablesMap = map;
        this.viewTables = map2;
        this.useTempTable = z;
        this.onInvalidatedTablesIds = function1;
        this.pendingRefresh = new AtomicBoolean(false);
        this.onAllowRefresh = new Function0() { // from class: androidx.room.e1
            public final Object invoke() {
                return Boolean.valueOf(f1.o());
            }
        };
        this.tableIdLookup = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr[i2];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            this.tableIdLookup.put(lowerCase2, Integer.valueOf(i2));
            String str2 = this.shadowTablesMap.get(strArr[i2]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i2] = lowerCase2;
        }
        this.tablesNames = strArr2;
        for (Map.Entry<String, String> entry : this.shadowTablesMap.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = value.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            if (this.tableIdLookup.containsKey(lowerCase3)) {
                String lowerCase4 = entry.getKey().toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                Map<String, Integer> map3 = this.tableIdLookup;
                map3.put(lowerCase4, (Integer) MapsKt.getValue(map3, lowerCase3));
            }
        }
        this.observedTableStates = new t(this.tablesNames.length);
        this.observedTableVersions = new u(this.tablesNames.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(w wVar, Continuation<? super Set<Integer>> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.r = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objB = bVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar.r;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objB);
            Function1 function1 = new Function1() { // from class: androidx.room.d1
                public final Object invoke(Object obj) {
                    return f1.k((d) obj);
                }
            };
            bVar.o = wVar;
            bVar.r = 1;
            objB = wVar.b("SELECT * FROM room_table_modification_log WHERE invalidated = 1", function1, bVar);
            if (objB != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Set set = (Set) bVar.o;
            ResultKt.throwOnFailure(objB);
            return set;
        }
        wVar = (w) bVar.o;
        ResultKt.throwOnFailure(objB);
        Set set2 = (Set) objB;
        if (!set2.isEmpty()) {
            bVar.o = set2;
            bVar.r = 2;
            if (c1.b(wVar, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", bVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return set2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set k(q9.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "statement");
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        while (dVar.A0()) {
            setCreateSetBuilder.add(Integer.valueOf((int) dVar.getLong(0)));
        }
        return SetsKt.build(setCreateSetBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(Continuation<? super Set<Integer>> continuation) throws Throwable {
        d dVar;
        a aVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.r = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.r;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            a closeBarrier = this.database.getCloseBarrier();
            if (!closeBarrier.a()) {
                return SetsKt.emptySet();
            }
            try {
                if (!this.pendingRefresh.compareAndSet(true, false)) {
                    Set setEmptySet = SetsKt.emptySet();
                    closeBarrier.d();
                    return setEmptySet;
                }
                if (!((Boolean) this.onAllowRefresh.invoke()).booleanValue()) {
                    Set setEmptySet2 = SetsKt.emptySet();
                    closeBarrier.d();
                    return setEmptySet2;
                }
                f0 f0Var = this.database;
                e eVar = new e(null);
                dVar.o = closeBarrier;
                dVar.r = 1;
                Object objUseConnection = f0Var.useConnection(false, eVar, dVar);
                if (objUseConnection == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = closeBarrier;
                obj = objUseConnection;
            } catch (Throwable th2) {
                th = th2;
                aVar = closeBarrier;
                aVar.d();
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) dVar.o;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th3) {
                th = th3;
                aVar.d();
                throw th;
            }
        }
        Set<Integer> set = (Set) obj;
        if (!set.isEmpty()) {
            this.observedTableVersions.b(set);
            this.onInvalidatedTablesIds.invoke(set);
        }
        aVar.d();
        return set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o() {
        return true;
    }

    private final String[] u(String[] names) {
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        for (String str : names) {
            Map<String, Set<String>> map = this.viewTables;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Set<String> set = map.get(lowerCase);
            if (set != null) {
                setCreateSetBuilder.addAll(set);
            } else {
                setCreateSetBuilder.add(str);
            }
        }
        return (String[]) SetsKt.build(setCreateSetBuilder).toArray(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (androidx.coroutines.c1.b(r13, r15, r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e0, code lost:
    
        if (androidx.coroutines.c1.b(r7, r15, r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e2, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00e0 -> B:28:0x00e3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object w(androidx.coroutines.w r13, int r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coroutines.f1.w(androidx.room.w, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0056  */
    /* JADX WARN: Code duplicated, block: B:18:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0084 -> B:19:0x0087). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object x(androidx.coroutines.w r9, int r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof androidx.room.f1.i
            if (r0 == 0) goto L13
            r0 = r11
            androidx.room.f1$i r0 = (androidx.room.f1.i) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            androidx.room.f1$i r0 = new androidx.room.f1$i
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.t
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.v
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            int r8 = r0.s
            int r9 = r0.r
            java.lang.Object r10 = r0.q
            java.lang.String[] r10 = (java.lang.String[]) r10
            java.lang.Object r2 = r0.p
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r0.o
            androidx.room.w r4 = (androidx.coroutines.w) r4
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r10
            r10 = r4
            goto L87
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.String[] r8 = r8.tablesNames
            r8 = r8[r10]
            java.lang.String[] r10 = androidx.coroutines.f1.m
            int r11 = r10.length
            r2 = 0
            r7 = r2
            r2 = r8
            r8 = r11
            r11 = r10
            r10 = r9
            r9 = r7
        L54:
            if (r9 >= r8) goto L89
            r4 = r11[r9]
            androidx.room.f1$a r5 = androidx.coroutines.f1.INSTANCE
            java.lang.String r4 = androidx.coroutines.f1.Companion.a(r5, r2, r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "DROP TRIGGER IF EXISTS `"
            r5.append(r6)
            r5.append(r4)
            r4 = 96
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r0.o = r10
            r0.p = r2
            r0.q = r11
            r0.r = r9
            r0.s = r8
            r0.v = r3
            java.lang.Object r4 = androidx.coroutines.c1.b(r10, r4, r0)
            if (r4 != r1) goto L87
            return r1
        L87:
            int r9 = r9 + r3
            goto L54
        L89:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coroutines.f1.x(androidx.room.w, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void l(@NotNull q9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        q9.d dVarC0 = connection.C0("PRAGMA query_only");
        try {
            dVarC0.A0();
            boolean z = dVarC0.getBoolean(0);
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            if (z) {
                return;
            }
            q9.a.a(connection, "PRAGMA temp_store = MEMORY");
            q9.a.a(connection, "PRAGMA recursive_triggers = 1");
            q9.a.a(connection, "DROP TABLE IF EXISTS room_table_modification_log");
            if (this.useTempTable) {
                q9.a.a(connection, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            } else {
                q9.a.a(connection, StringsKt.replace$default("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ResidentOffersDataFactory.EMPTY_STRING, false, 4, (Object) null));
            }
            this.observedTableStates.h();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    @NotNull
    public final po0.i<Set<String>> m(@NotNull String[] resolvedTableNames, @NotNull int[] tableIds, boolean emitInitialState) {
        Intrinsics.checkNotNullParameter(resolvedTableNames, "resolvedTableNames");
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        return po0.k.K(new c(tableIds, emitInitialState, resolvedTableNames, null));
    }

    public final boolean p(@NotNull int[] tableIds) {
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        return this.observedTableStates.i(tableIds);
    }

    public final boolean q(@NotNull int[] tableIds) {
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        return this.observedTableStates.j(tableIds);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object r(@NotNull String[] strArr, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Continuation<? super Boolean> continuation) {
        f fVar;
        int[] iArr;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.s = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objN = fVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.s;
        boolean z = true;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objN);
                int[] iArr2 = (int[]) z(strArr).component2();
                function0.invoke();
                fVar.o = function1;
                fVar.p = iArr2;
                fVar.s = 1;
                objN = n(fVar);
                if (objN == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iArr = iArr2;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iArr = (int[]) fVar.p;
                function1 = (Function0) fVar.o;
                ResultKt.throwOnFailure(objN);
            }
            Set set = (Set) objN;
            if (!(iArr.length == 0)) {
                int length = iArr.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        z = false;
                        break;
                    }
                    if (set.contains(Boxing.boxInt(iArr[i4]))) {
                        break;
                    }
                    i4++;
                }
            } else if (set.isEmpty()) {
                z = false;
                break;
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(z);
            function1.invoke();
            return boolBoxBoolean;
        } catch (Throwable th2) {
            function1.invoke();
            throw th2;
        }
    }

    public final void s(@NotNull Function0<Unit> onRefreshScheduled, @NotNull Function0<Unit> onRefreshCompleted) {
        Intrinsics.checkNotNullParameter(onRefreshScheduled, "onRefreshScheduled");
        Intrinsics.checkNotNullParameter(onRefreshCompleted, "onRefreshCompleted");
        if (this.pendingRefresh.compareAndSet(false, true)) {
            onRefreshScheduled.invoke();
            kotlinx.coroutines.i.d(this.database.getCoroutineScope(), new o0("Room Invalidation Tracker Refresh"), (r0) null, new p0(onRefreshCompleted, null), 2, (Object) null);
        }
    }

    public final void t() {
        this.observedTableStates.k();
    }

    public final void v(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onAllowRefresh = function0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object y(@NotNull Continuation<? super Unit> continuation) throws Throwable {
        j jVar;
        Throwable th2;
        a aVar;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i2 = jVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.r = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object obj = jVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar.r;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            a closeBarrier = this.database.getCloseBarrier();
            if (closeBarrier.a()) {
                try {
                    f0 f0Var = this.database;
                    k kVar = new k(null);
                    jVar.o = closeBarrier;
                    jVar.r = 1;
                    if (f0Var.useConnection(false, kVar, jVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    aVar = closeBarrier;
                    aVar.d();
                } catch (Throwable th3) {
                    th2 = th3;
                    aVar = closeBarrier;
                    aVar.d();
                    throw th2;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) jVar.o;
            try {
                ResultKt.throwOnFailure(obj);
                aVar.d();
            } catch (Throwable th4) {
                th2 = th4;
                aVar.d();
                throw th2;
            }
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Pair<String[], int[]> z(@NotNull String[] names) {
        Intrinsics.checkNotNullParameter(names, "names");
        String[] strArrU = u(names);
        int length = strArrU.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArrU[i2];
            Map<String, Integer> map = this.tableIdLookup;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Integer num = map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            iArr[i2] = num.intValue();
        }
        return TuplesKt.to(strArrU, iArr);
    }
}

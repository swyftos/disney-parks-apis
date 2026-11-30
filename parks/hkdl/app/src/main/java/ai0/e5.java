package ai0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.ParticipantChangedOperation;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 ¨\u0006%"}, d2 = {"Lai0/e5;", "Lai0/a5;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;", "_value", "", "m", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;)Ljava/lang/String;", "Lki0/f;", "obj", "", "p", "(Lki0/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "s", "Landroidx/room/f0;", "Landroidx/room/j;", "b", "Landroidx/room/j;", "__insertAdapterOfDatabaseEntries", "Lzh0/f$a$a;", "c", "Lzh0/f$a$a;", "__modalityTypeConverter", "Landroidx/room/h;", "d", "Landroidx/room/h;", "__deleteAdapterOfDatabaseEntries", "e", "__updateAdapterOfDatabaseEntries", "f", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e5 extends a5 {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final androidx.room.f0 __db;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final androidx.room.j<ki0.f> __insertAdapterOfDatabaseEntries;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final zh0.f.Companion.C0061a __modalityTypeConverter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final androidx.room.h<ki0.f> __deleteAdapterOfDatabaseEntries;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final androidx.room.h<ki0.f> __updateAdapterOfDatabaseEntries;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"ai0/e5$a", "Landroidx/room/j;", "Lki0/f;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lki0/f;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.room.j<ki0.f> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, ki0.f entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getEntryId());
            statement.S0(2, e5.this.m(entity.getOperation()));
            statement.S0(3, entity.getDisplayName());
            String strB = e5.this.__modalityTypeConverter.b(entity.d());
            if (strB == null) {
                statement.p(4);
            } else {
                statement.S0(4, strB);
            }
            statement.d(5, entity.getUnitId());
        }

        protected String createQuery() {
            return "INSERT OR IGNORE INTO `DatabaseEntries` (`entryId`,`operation`,`displayName`,`supportedModalities`,`unitId`) VALUES (?,?,?,?,nullif(?, 0))";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"ai0/e5$b", "Landroidx/room/h;", "Lki0/f;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lki0/f;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends androidx.room.h<ki0.f> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, ki0.f entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.d(1, entity.getUnitId());
        }

        protected String createQuery() {
            return "DELETE FROM `DatabaseEntries` WHERE `unitId` = ?";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"ai0/e5$c", "Landroidx/room/h;", "Lki0/f;", "", "createQuery", "()Ljava/lang/String;", "Lj9/d;", "statement", "entity", "", "a", "(Lj9/d;Lki0/f;)V", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends androidx.room.h<ki0.f> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(j9.d statement, ki0.f entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.S0(1, entity.getEntryId());
            statement.S0(2, e5.this.m(entity.getOperation()));
            statement.S0(3, entity.getDisplayName());
            String strB = e5.this.__modalityTypeConverter.b(entity.d());
            if (strB == null) {
                statement.p(4);
            } else {
                statement.S0(4, strB);
            }
            statement.d(5, entity.getUnitId());
            statement.d(6, entity.getUnitId());
        }

        protected String createQuery() {
            return "UPDATE OR ABORT `DatabaseEntries` SET `entryId` = ?,`operation` = ?,`displayName` = ?,`supportedModalities` = ?,`unitId` = ? WHERE `unitId` = ?";
        }
    }

    /* JADX INFO: renamed from: ai0.e5$d, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lai0/e5$d;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", "a", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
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

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ParticipantChangedOperation.values().length];
            try {
                iArr[ParticipantChangedOperation.Add.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ParticipantChangedOperation.Remove.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ParticipantChangedOperation.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public e5(androidx.room.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__modalityTypeConverter = new zh0.f.Companion.C0061a();
        this.__db = f0Var;
        this.__insertAdapterOfDatabaseEntries = new a();
        this.__deleteAdapterOfDatabaseEntries = new b();
        this.__updateAdapterOfDatabaseEntries = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String m(ParticipantChangedOperation _value) throws NoWhenBranchMatchedException {
        int i = e.a[_value.ordinal()];
        if (i == 1) {
            return "Add";
        }
        if (i == 2) {
            return "Remove";
        }
        if (i == 3) {
            return "Unknown";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long q(e5 e5Var, ki0.f fVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return e5Var.__insertAdapterOfDatabaseEntries.insertAndReturnId(bVar, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(e5 e5Var, List list, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return e5Var.__insertAdapterOfDatabaseEntries.insertAndReturnIdsList(bVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int t(e5 e5Var, ki0.f fVar, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        return e5Var.__updateAdapterOfDatabaseEntries.handle(bVar, fVar);
    }

    @Override // ai0.j
    public Object a(final List<ki0.f> list, Continuation<? super List<Long>> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: ai0.d5
            public final Object invoke(Object obj) {
                return e5.r(this.a, list, (j9.b) obj);
            }
        }, continuation);
    }

    @Override // ai0.j
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Object b(final ki0.f fVar, Continuation<? super Long> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: ai0.c5
            public final Object invoke(Object obj) {
                return Long.valueOf(e5.q(this.a, fVar, (j9.b) obj));
            }
        }, continuation);
    }

    @Override // ai0.j
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Object c(final ki0.f fVar, Continuation<? super Integer> continuation) {
        return f9.c.f(this.__db, false, true, new Function1() { // from class: ai0.b5
            public final Object invoke(Object obj) {
                return Integer.valueOf(e5.t(this.a, fVar, (j9.b) obj));
            }
        }, continuation);
    }
}

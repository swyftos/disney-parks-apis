package j9;

import android.database.Cursor;
import androidx.coroutines.f0;
import androidx.coroutines.q0;
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import d9.PagingState;
import d9.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003B+\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\n¢\u0006\u0004\b\f\u0010\rJ*\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ&\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0004H\u0094@¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010-¨\u0006/"}, d2 = {"Lj9/d;", ResidentOffersDataFactory.EMPTY_STRING, "Value", "Ld9/o0;", ResidentOffersDataFactory.EMPTY_STRING, "Landroidx/room/q0;", "sourceQuery", "Landroidx/room/f0;", "db", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "tables", "<init>", "(Landroidx/room/q0;Landroidx/room/f0;[Ljava/lang/String;)V", "Ld9/o0$a;", "params", "Ld9/o0$b;", "f", "(Ld9/o0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld9/p0;", f.KEY_TRACK_STATE, "o", "(Ld9/p0;)Ljava/lang/Integer;", "Landroid/database/Cursor;", "cursor", ResidentOffersDataFactory.EMPTY_STRING, "k", "(Landroid/database/Cursor;)Ljava/util/List;", "limitOffsetQuery", "itemCount", "j", "(Landroidx/room/q0;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Landroidx/room/q0;", "p", "()Landroidx/room/q0;", "c", "Landroidx/room/f0;", "n", "()Landroidx/room/f0;", "Lj9/b;", "d", "Lj9/b;", "implementation", ResidentOffersDataFactory.EMPTY_STRING, "()Z", "jumpingSupported", "room-paging"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class d<Value> extends o0<Integer, Value> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final q0 sourceQuery;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final f0 db;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final b<Value> implementation;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function3<q0, Integer, Continuation<? super List<? extends Value>>, Object>, SuspendFunction {
        a(Object obj) {
            super(3, obj, d.class, "convertRows", "convertRows(Landroidx/room/RoomRawQuery;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object a(q0 q0Var, int i, Continuation<? super List<? extends Value>> continuation) {
            return ((d) ((CallableReference) this).receiver).j(q0Var, i, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((q0) obj, ((Number) obj2).intValue(), (Continuation) obj3);
        }
    }

    public d(@NotNull q0 q0Var, @NotNull f0 f0Var, @NotNull String... strArr) {
        Intrinsics.checkNotNullParameter(q0Var, "sourceQuery");
        Intrinsics.checkNotNullParameter(f0Var, "db");
        Intrinsics.checkNotNullParameter(strArr, "tables");
        this.sourceQuery = q0Var;
        this.db = f0Var;
        this.implementation = new b<>(strArr, this, new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List l(q0 q0Var, d dVar, int i, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "connection");
        q9.d dVarC0 = bVar.C0(q0Var.getSql());
        try {
            q0Var.c().invoke(dVarC0);
            List<Value> listK = dVar.k(new e(dVarC0, i));
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return listK;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    static /* synthetic */ <Value> Object m(final d<Value> dVar, final q0 q0Var, final int i, Continuation<? super List<? extends Value>> continuation) {
        return m9.c.h(((d) dVar).db, true, false, new Function1() { // from class: j9.c
            public final Object invoke(Object obj) {
                return d.l(q0Var, dVar, i, (q9.b) obj);
            }
        }, continuation);
    }

    static /* synthetic */ <Value> Object q(d<Value> dVar, o0.a<Integer> aVar, Continuation<? super o0.b<Integer, Value>> continuation) {
        return ((d) dVar).implementation.l(aVar, continuation);
    }

    @Override // d9.o0
    public boolean b() {
        return true;
    }

    @Override // d9.o0
    @Nullable
    public Object f(@NotNull o0.a<Integer> aVar, @NotNull Continuation<? super o0.b<Integer, Value>> continuation) {
        return q(this, aVar, continuation);
    }

    @Nullable
    protected Object j(@NotNull q0 q0Var, int i, @NotNull Continuation<? super List<? extends Value>> continuation) {
        return m(this, q0Var, i, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    protected List<Value> k(@NotNull Cursor cursor) throws NotImplementedError {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        throw new NotImplementedError("Unexpected call to a function with no implementation that Room is suppose to generate. Please file a bug at: https://issuetracker.google.com/issues/new?component=413107&template=1096568.");
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final f0 getDb() {
        return this.db;
    }

    @Override // d9.o0
    @Nullable
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Integer d(@NotNull PagingState<Integer, Value> state) {
        Intrinsics.checkNotNullParameter(state, f.KEY_TRACK_STATE);
        return k9.a.a(state);
    }

    @NotNull
    /* JADX INFO: renamed from: p, reason: from getter */
    public final q0 getSourceQuery() {
        return this.sourceQuery;
    }
}

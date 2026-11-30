package h9;

import android.database.SQLException;
import androidx.coroutines.a1;
import androidx.coroutines.z0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ExceptionsKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\" 'B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJO\u0010\u0014\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f2-\u0010\u0013\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000e¢\u0006\u0002\b\u0012H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ2\u0010 \u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00028\u00000\u001eH\u0096@¢\u0006\u0004\b \u0010!JM\u0010\"\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\r\u001a\u00020\f2-\u0010\u0013\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000e¢\u0006\u0002\b\u0012H\u0096@¢\u0006\u0004\b\"\u0010\u0015J\u0010\u0010#\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0016¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010.\u001a\u0004\b/\u00100R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00103R\u0018\u00109\u001a\u000605j\u0002`68\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u00100R\u0014\u0010>\u001a\u00020<8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010=¨\u0006?"}, d2 = {"Lh9/p;", "Landroidx/room/a1;", "Lh9/q;", "Lh9/b;", "connectionElementKey", "Lh9/j;", "delegate", ResidentOffersDataFactory.EMPTY_STRING, "isReadOnly", "<init>", "(Lh9/b;Lh9/j;Z)V", "R", "Landroidx/room/a1$a;", "type", "Lkotlin/Function2;", "Landroidx/room/z0;", "Lkotlin/coroutines/Continuation;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/ExtensionFunctionType;", "block", "p", "(Landroidx/room/a1$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ResidentOffersDataFactory.EMPTY_STRING, "i", "(Landroidx/room/a1$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "success", "j", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ResidentOffersDataFactory.EMPTY_STRING, "sql", "Lkotlin/Function1;", "Lq9/d;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o", "()V", "a", "Lh9/b;", "k", "()Lh9/b;", "Lh9/j;", "l", "()Lh9/j;", "Z", "m", "()Z", "Lkotlin/collections/ArrayDeque;", "Lh9/p$c;", "Lkotlin/collections/ArrayDeque;", "transactionStack", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/room/concurrent/AtomicBoolean;", "e", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isRecycled", "n", "isRecycled", "Lq9/b;", "()Lq9/b;", "rawConnection", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,552:1\n479#1,11:553\n479#1,11:574\n479#1,11:585\n116#2,7:564\n124#2,2:572\n116#2,10:596\n116#2,10:606\n1#3:571\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl\n*L\n363#1:553,11\n372#1:574,11\n374#1:585,11\n364#1:564,7\n364#1:572,2\n418#1:596,10\n435#1:606,10\n*E\n"})
final class p implements a1, q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final h9.b connectionElementKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final j delegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean isReadOnly;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final ArrayDeque<c> transactionStack;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final AtomicBoolean _isRecycled;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u001eJ\u000f\u0010%\u001a\u00020\u001fH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010(R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lh9/p$a;", "Lq9/d;", "delegate", "<init>", "(Lh9/p;Lq9/d;)V", ResidentOffersDataFactory.EMPTY_STRING, "index", ResidentOffersDataFactory.EMPTY_STRING, "value", ResidentOffersDataFactory.EMPTY_STRING, "g", "(I[B)V", ResidentOffersDataFactory.EMPTY_STRING, "i", "(ID)V", ResidentOffersDataFactory.EMPTY_STRING, "f", "(IJ)V", ResidentOffersDataFactory.EMPTY_STRING, "R0", "(ILjava/lang/String;)V", "h", "(I)V", "getBlob", "(I)[B", "getDouble", "(I)D", "getLong", "(I)J", "L1", "(I)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "A0", "()Z", "reset", "()V", "close", "a", "Lq9/d;", "b", "J", "threadId", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$StatementWrapper\n*L\n1#1,552:1\n539#1,10:553\n539#1,10:563\n539#1,10:573\n539#1,10:583\n539#1,10:593\n539#1,10:603\n539#1,10:613\n539#1,10:623\n539#1,10:633\n539#1,10:643\n539#1,10:653\n539#1,10:663\n539#1,10:673\n539#1,10:683\n539#1,10:693\n539#1,10:703\n539#1,10:713\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$StatementWrapper\n*L\n496#1:553,10\n500#1:563,10\n504#1:573,10\n508#1:583,10\n512#1:593,10\n514#1:603,10\n516#1:613,10\n518#1:623,10\n520#1:633,10\n522#1:643,10\n524#1:653,10\n526#1:663,10\n528#1:673,10\n530#1:683,10\n532#1:693,10\n534#1:703,10\n536#1:713,10\n*E\n"})
    private final class a implements q9.d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final q9.d delegate;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final long threadId;
        final /* synthetic */ p c;

        public a(@NotNull p pVar, q9.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "delegate");
            this.c = pVar;
            this.delegate = dVar;
            this.threadId = g9.d.b();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public boolean A0() throws KotlinNothingValueException {
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                return this.delegate.A0();
            }
            q9.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        @NotNull
        public String L1(int index) throws KotlinNothingValueException {
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                return this.delegate.L1(index);
            }
            q9.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void R0(int index, @NotNull String value) throws KotlinNothingValueException {
            Intrinsics.checkNotNullParameter(value, "value");
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                this.delegate.R0(index, value);
            } else {
                q9.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d, java.lang.AutoCloseable
        public void close() throws KotlinNothingValueException {
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                this.delegate.close();
            } else {
                q9.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void f(int index, long value) throws KotlinNothingValueException {
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                this.delegate.f(index, value);
            } else {
                q9.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void g(int index, @NotNull byte[] value) throws KotlinNothingValueException {
            Intrinsics.checkNotNullParameter(value, "value");
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                this.delegate.g(index, value);
            } else {
                q9.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        @NotNull
        public byte[] getBlob(int index) throws KotlinNothingValueException {
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                return this.delegate.getBlob(index);
            }
            q9.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public int getColumnCount() throws KotlinNothingValueException {
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                return this.delegate.getColumnCount();
            }
            q9.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        @NotNull
        public String getColumnName(int index) throws KotlinNothingValueException {
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                return this.delegate.getColumnName(index);
            }
            q9.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public double getDouble(int index) throws KotlinNothingValueException {
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                return this.delegate.getDouble(index);
            }
            q9.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public long getLong(int index) throws KotlinNothingValueException {
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                return this.delegate.getLong(index);
            }
            q9.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void h(int index) throws KotlinNothingValueException {
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                this.delegate.h(index);
            } else {
                q9.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void i(int index, double value) throws KotlinNothingValueException {
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                this.delegate.i(index, value);
            } else {
                q9.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public boolean isNull(int index) throws KotlinNothingValueException {
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                return this.delegate.isNull(index);
            }
            q9.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // q9.d
        public void reset() throws KotlinNothingValueException {
            if (this.c.n()) {
                q9.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.threadId == g9.d.b()) {
                this.delegate.reset();
            } else {
                q9.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\f\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\tH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lh9/p$b;", "T", "Landroidx/room/z0;", "Lh9/q;", "<init>", "(Lh9/p;)V", "R", ResidentOffersDataFactory.EMPTY_STRING, "sql", "Lkotlin/Function1;", "Lq9/d;", "block", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lq9/b;", "a", "()Lq9/b;", "rawConnection", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$TransactionImpl\n+ 2 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,552:1\n479#2,11:553\n479#2,11:564\n116#3,10:575\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$TransactionImpl\n*L\n467#1:553,11\n469#1:564,11\n473#1:575,10\n*E\n"})
    private final class b<T> implements z0<T>, q {
        public b() {
        }

        @Override // h9.q
        @NotNull
        /* JADX INFO: renamed from: a */
        public q9.b getDelegate() {
            return p.this.getDelegate();
        }

        @Override // androidx.coroutines.w
        @Nullable
        public <R> Object b(@NotNull String str, @NotNull Function1<? super q9.d, ? extends R> function1, @NotNull Continuation<? super R> continuation) {
            return p.this.b(str, function1, continuation);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lh9/p$c;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "id", ResidentOffersDataFactory.EMPTY_STRING, "shouldRollback", "<init>", "(IZ)V", "a", "I", "()I", "b", "Z", "()Z", "setShouldRollback", "(Z)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean shouldRollback;

        public c(int i, boolean z) {
            this.id = i;
            this.shouldRollback = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getShouldRollback() {
            return this.shouldRollback;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a1.a.values().length];
            try {
                iArr[a1.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a1.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a1.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", i = {0, 0}, l = {557}, m = "beginTransaction", n = {"type", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class e extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return p.this.i(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", i = {0, 0}, l = {557}, m = "endTransaction", n = {"$this$withLock_u24default$iv", "success"}, s = {"L$0", "Z$0"})
    static final class f extends ContinuationImpl {
        boolean o;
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
            return p.this.j(false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", i = {0, 1, 4}, l = {392, 396, 410, 410, 410}, m = "transaction", n = {"block", "success", "exception"}, s = {"L$0", "I$0", "L$0"})
    static final class g<R> extends ContinuationImpl {
        Object o;
        Object p;
        int q;
        /* synthetic */ Object r;
        int t;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return p.this.p(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", i = {0, 0, 0}, l = {568}, m = "usePrepared", n = {"sql", "block", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    static final class h<R> extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        /* synthetic */ Object r;
        int t;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return p.this.b(null, null, this);
        }
    }

    public p(@NotNull h9.b bVar, @NotNull j jVar, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "connectionElementKey");
        Intrinsics.checkNotNullParameter(jVar, "delegate");
        this.connectionElementKey = bVar;
        this.delegate = jVar;
        this.isReadOnly = z;
        this.transactionStack = new ArrayDeque<>();
        this._isRecycled = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(a1.a aVar, Continuation<? super Unit> continuation) {
        e eVar;
        wo0.a aVar2;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.s = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object obj = eVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.s;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar2 = this.delegate;
            eVar.o = aVar;
            eVar.p = aVar2;
            eVar.s = 1;
            if (aVar2.q((Object) null, eVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wo0.a aVar3 = (wo0.a) eVar.p;
            a1.a aVar4 = (a1.a) eVar.o;
            ResultKt.throwOnFailure(obj);
            aVar2 = aVar3;
            aVar = aVar4;
        }
        try {
            int size = this.transactionStack.size();
            if (this.transactionStack.isEmpty()) {
                int i3 = d.a[aVar.ordinal()];
                if (i3 == 1) {
                    q9.a.a(this.delegate, "BEGIN DEFERRED TRANSACTION");
                } else if (i3 == 2) {
                    q9.a.a(this.delegate, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i3 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    q9.a.a(this.delegate, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                q9.a.a(this.delegate, "SAVEPOINT '" + size + '\'');
            }
            this.transactionStack.addLast(new c(size, false));
            Unit unit = Unit.INSTANCE;
            aVar2.E((Object) null);
            return unit;
        } catch (Throwable th2) {
            aVar2.E((Object) null);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(boolean z, Continuation<? super Unit> continuation) {
        f fVar;
        wo0.a aVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i = fVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                fVar.s = i - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object obj = fVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fVar.s;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            j jVar = this.delegate;
            fVar.p = jVar;
            fVar.o = z;
            fVar.s = 1;
            if (jVar.q((Object) null, fVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = jVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = fVar.o;
            aVar = (wo0.a) fVar.p;
            ResultKt.throwOnFailure(obj);
        }
        try {
            if (this.transactionStack.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            c cVar = (c) CollectionsKt.removeLast(this.transactionStack);
            if (!z || cVar.getShouldRollback()) {
                if (this.transactionStack.isEmpty()) {
                    q9.a.a(this.delegate, "ROLLBACK TRANSACTION");
                } else {
                    q9.a.a(this.delegate, "ROLLBACK TRANSACTION TO SAVEPOINT '" + cVar.getId() + '\'');
                }
            } else if (this.transactionStack.isEmpty()) {
                q9.a.a(this.delegate, "END TRANSACTION");
            } else {
                q9.a.a(this.delegate, "RELEASE SAVEPOINT '" + cVar.getId() + '\'');
            }
            Unit unit = Unit.INSTANCE;
            aVar.E((Object) null);
            return unit;
        } catch (Throwable th2) {
            aVar.E((Object) null);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean n() {
        return this._isRecycled.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:45:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x00be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <R> Object p(a1.a aVar, Function2<? super z0<R>, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) throws Throwable {
        g gVar;
        Throwable th2;
        Throwable th3;
        int i;
        boolean z;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.t;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.t = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objInvoke = gVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.t;
        h9.c.a aVar2 = null;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                if (aVar == null) {
                    aVar = a1.a.DEFERRED;
                }
                gVar.o = function2;
                gVar.t = 1;
                if (i(aVar, gVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                function2 = (Function2) gVar.o;
                ResultKt.throwOnFailure(objInvoke);
            } else {
                if (i3 != 2) {
                    if (i3 == 3 || i3 == 4) {
                        Object obj = gVar.o;
                        ResultKt.throwOnFailure(objInvoke);
                        return obj;
                    }
                    if (i3 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = (Throwable) gVar.p;
                    th3 = (Throwable) gVar.o;
                    try {
                        ResultKt.throwOnFailure(objInvoke);
                        throw th2;
                    } catch (SQLException e2) {
                        e = e2;
                        if (th3 != null) {
                            throw e;
                        }
                        ExceptionsKt.addSuppressed(th3, e);
                        throw th2;
                    }
                }
                i = gVar.q;
                ResultKt.throwOnFailure(objInvoke);
            }
            z = i != 0;
            gVar.o = objInvoke;
            gVar.t = 3;
            if (j(z, gVar) != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objInvoke;
            b bVar = new b();
            gVar.o = null;
            gVar.q = 1;
            gVar.t = 2;
            objInvoke = function2.invoke(bVar, gVar);
            if (objInvoke != coroutine_suspended) {
                i = 1;
                if (i != 0) {
                }
                gVar.o = objInvoke;
                gVar.t = 3;
                if (j(z, gVar) != coroutine_suspended) {
                    return objInvoke;
                }
            }
        } catch (Throwable th4) {
            try {
                if (th4 instanceof h9.c.a) {
                    Object objA = th4.a();
                    gVar.o = objA;
                    gVar.t = 4;
                    if (j(false, gVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objA;
                }
                try {
                    throw th4;
                } catch (Throwable th5) {
                    aVar2 = th4;
                    th = th5;
                    gVar.o = aVar2;
                    gVar.p = th;
                    gVar.t = 5;
                    if (j(false, gVar) != coroutine_suspended) {
                        throw th;
                    }
                    return coroutine_suspended;
                }
                gVar.o = aVar2;
                gVar.p = th;
                gVar.t = 5;
                if (j(false, gVar) != coroutine_suspended) {
                    throw th;
                }
                return coroutine_suspended;
            } catch (SQLException e3) {
                e = e3;
                th2 = th;
                th3 = aVar2;
                if (th3 != null) {
                    throw e;
                }
                ExceptionsKt.addSuppressed(th3, e);
                throw th2;
            }
        }
        return coroutine_suspended;
    }

    @Override // h9.q
    @NotNull
    /* JADX INFO: renamed from: a */
    public q9.b getDelegate() {
        return this.delegate;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.coroutines.w
    @Nullable
    public <R> Object b(@NotNull String str, @NotNull Function1<? super q9.d, ? extends R> function1, @NotNull Continuation<? super R> continuation) throws KotlinNothingValueException {
        h hVar;
        wo0.a aVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i = hVar.t;
            if ((i & Integer.MIN_VALUE) != 0) {
                hVar.t = i - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object obj = hVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = hVar.t;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (n()) {
                q9.a.b(21, "Connection is recycled");
                throw new KotlinNothingValueException();
            }
            h9.a aVar2 = (h9.a) hVar.getContext().get(getConnectionElementKey());
            if (aVar2 == null || aVar2.getConnectionWrapper() != this) {
                q9.a.b(21, "Attempted to use connection on a different coroutine");
                throw new KotlinNothingValueException();
            }
            aVar = this.delegate;
            hVar.o = str;
            hVar.p = function1;
            hVar.q = aVar;
            hVar.t = 1;
            if (aVar.q((Object) null, hVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wo0.a aVar3 = (wo0.a) hVar.q;
            function1 = (Function1) hVar.p;
            String str2 = (String) hVar.o;
            ResultKt.throwOnFailure(obj);
            aVar = aVar3;
            str = str2;
        }
        try {
            a aVar4 = new a(this, this.delegate.C0(str));
            try {
                Object objInvoke = function1.invoke(aVar4);
                AutoCloseableKt.closeFinally(aVar4, (Throwable) null);
                aVar.E((Object) null);
                return objInvoke;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AutoCloseableKt.closeFinally(aVar4, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            aVar.E((Object) null);
            throw th4;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // androidx.coroutines.a1
    @Nullable
    public <R> Object c(@NotNull a1.a aVar, @NotNull Function2<? super z0<R>, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) throws KotlinNothingValueException {
        if (n()) {
            q9.a.b(21, "Connection is recycled");
            throw new KotlinNothingValueException();
        }
        h9.a aVar2 = (h9.a) continuation.getContext().get(getConnectionElementKey());
        if (aVar2 != null && aVar2.getConnectionWrapper() == this) {
            return p(aVar, function2, continuation);
        }
        q9.a.b(21, "Attempted to use connection on a different coroutine");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // androidx.coroutines.a1
    @Nullable
    public Object d(@NotNull Continuation<? super Boolean> continuation) throws KotlinNothingValueException {
        if (n()) {
            q9.a.b(21, "Connection is recycled");
            throw new KotlinNothingValueException();
        }
        h9.a aVar = (h9.a) continuation.getContext().get(getConnectionElementKey());
        if (aVar != null && aVar.getConnectionWrapper() == this) {
            return Boxing.boxBoolean(!this.transactionStack.isEmpty() || this.delegate.p());
        }
        q9.a.b(21, "Attempted to use connection on a different coroutine");
        throw new KotlinNothingValueException();
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final h9.b getConnectionElementKey() {
        return this.connectionElementKey;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final j getDelegate() {
        return this.delegate;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    public final void o() {
        if (this._isRecycled.compareAndSet(false, true) && this.delegate.p()) {
            q9.a.a(this.delegate, "ROLLBACK TRANSACTION");
        }
    }
}

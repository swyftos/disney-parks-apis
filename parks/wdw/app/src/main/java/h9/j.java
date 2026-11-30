package h9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0010H\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096A¢\u0006\u0004\b!\u0010\"J\u001a\u0010#\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010%\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096\u0001¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010'R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u00168\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b/\u0010\u0018¨\u00061"}, d2 = {"Lh9/j;", "Lq9/b;", "Lwo0/a;", "delegate", "lock", "<init>", "(Lq9/b;Lwo0/a;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "c", "(Lkotlin/coroutines/CoroutineContext;)Lh9/j;", "F", "()Lh9/j;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/StringBuilder;)V", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "p", "()Z", "sql", "Lq9/d;", "C0", "(Ljava/lang/String;)Lq9/d;", "close", "()V", ResidentOffersDataFactory.EMPTY_STRING, "owner", "q", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Ljava/lang/Object;)Z", "E", "(Ljava/lang/Object;)V", "Lq9/b;", "Lwo0/a;", "Lkotlin/coroutines/CoroutineContext;", "acquireCoroutineContext", ResidentOffersDataFactory.EMPTY_STRING, "d", "Ljava/lang/Throwable;", "acquireThrowable", "n", "isLocked", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/ConnectionWithLock\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,552:1\n1#2:553\n1869#3,2:554\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/ConnectionWithLock\n*L\n320#1:554,2\n*E\n"})
final class j implements q9.b, wo0.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final q9.b delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final wo0.a lock;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private CoroutineContext acquireCoroutineContext;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private Throwable acquireThrowable;

    public j(@NotNull q9.b bVar, @NotNull wo0.a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "delegate");
        Intrinsics.checkNotNullParameter(aVar, "lock");
        this.delegate = bVar;
        this.lock = aVar;
    }

    @Override // q9.b
    @NotNull
    public q9.d C0(@NotNull String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        return this.delegate.C0(sql);
    }

    public void E(@Nullable Object owner) {
        this.lock.E(owner);
    }

    @NotNull
    public final j F() {
        this.acquireCoroutineContext = null;
        this.acquireThrowable = null;
        return this;
    }

    public final void a(@NotNull StringBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (this.acquireCoroutineContext == null && this.acquireThrowable == null) {
            builder.append("\t\tStatus: Free connection");
            builder.append('\n');
            return;
        }
        builder.append("\t\tStatus: Acquired connection");
        builder.append('\n');
        CoroutineContext coroutineContext = this.acquireCoroutineContext;
        if (coroutineContext != null) {
            builder.append("\t\tCoroutine: " + coroutineContext);
            builder.append('\n');
        }
        Throwable th2 = this.acquireThrowable;
        if (th2 != null) {
            builder.append("\t\tAcquired:");
            builder.append('\n');
            Iterator it = CollectionsKt.drop(StringsKt.lines(ExceptionsKt.stackTraceToString(th2)), 1).iterator();
            while (it.hasNext()) {
                builder.append("\t\t" + ((String) it.next()));
                builder.append('\n');
            }
        }
    }

    public boolean b(@Nullable Object owner) {
        return this.lock.b(owner);
    }

    @NotNull
    public final j c(@NotNull CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.acquireCoroutineContext = context;
        this.acquireThrowable = new Throwable();
        return this;
    }

    @Override // q9.b, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public boolean n() {
        return this.lock.n();
    }

    @Override // q9.b
    public boolean p() {
        return this.delegate.p();
    }

    @Nullable
    public Object q(@Nullable Object obj, @NotNull Continuation<? super Unit> continuation) {
        return this.lock.q(obj, continuation);
    }

    @NotNull
    public String toString() {
        return this.delegate.toString();
    }

    public /* synthetic */ j(q9.b bVar, wo0.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i & 2) != 0 ? wo0.g.b(false, 1, (Object) null) : aVar);
    }
}

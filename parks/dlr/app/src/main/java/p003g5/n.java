package p003g5;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lg5/n;", "T", "Lg5/y;", "Ljava/io/File;", "file", "Lg5/a0;", "serializer", "<init>", "(Ljava/io/File;Lg5/a0;)V", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "close", "()V", "f", "a", "Ljava/io/File;", "g", "()Ljava/io/File;", "b", "Lg5/a0;", "h", "()Lg5/a0;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileStorage.kt\nandroidx/datastore/core/FileReadScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1#2:209\n*E\n"})
public class n<T> implements y<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final File file;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a0<T> serializer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final AtomicBoolean closed;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.FileReadScope", f = "FileStorage.kt", i = {0}, l = {169, 178}, m = "readData$suspendImpl", n = {"$this"}, s = {"L$0"})
    static final class a<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11956o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11957p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f11958q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ n<T> f11959r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f11960s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(n<T> nVar, Continuation<? super a> continuation) {
            super(continuation);
            this.f11959r = nVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11958q = obj;
            this.f11960s |= androidx.customview.widget.a.INVALID_ID;
            return n.i(this.f11959r, this);
        }
    }

    public n(@NotNull File file, @NotNull a0<T> a0Var) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(a0Var, "serializer");
        this.file = file;
        this.serializer = a0Var;
        this.closed = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [g5.n] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v21 */
    static /* synthetic */ <T> Object i(n<T> nVar, Continuation<? super T> continuation) {
        a aVar;
        Throwable th;
        Closeable closeable;
        Closeable closeable2;
        Throwable th2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f11960s;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f11960s = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(nVar, continuation);
            }
        } else {
            aVar = new a(nVar, continuation);
        }
        Object obj = aVar.f11958q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r6 = aVar.f11960s;
        try {
            if (r6 != 0) {
                if (r6 == 1) {
                    closeable2 = (Closeable) aVar.f11957p;
                    r6 = (n) aVar.f11956o;
                    try {
                        ResultKt.throwOnFailure(obj);
                        CloseableKt.closeFinally(closeable2, (Throwable) null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(closeable2, th2);
                            throw th4;
                        }
                    }
                }
                if (r6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) aVar.f11956o;
                try {
                    ResultKt.throwOnFailure(obj);
                    CloseableKt.closeFinally(closeable, (Throwable) null);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        CloseableKt.closeFinally(closeable, th);
                        throw th6;
                    }
                }
            }
            ResultKt.throwOnFailure(obj);
            nVar.f();
            try {
                FileInputStream fileInputStream = new FileInputStream(((n) nVar).file);
                try {
                    a0<T> a0Var = ((n) nVar).serializer;
                    aVar.f11956o = nVar;
                    aVar.f11957p = fileInputStream;
                    aVar.f11960s = 1;
                    Object objC = a0Var.c(fileInputStream, aVar);
                    if (objC != coroutine_suspended) {
                        closeable2 = fileInputStream;
                        obj = objC;
                        CloseableKt.closeFinally(closeable2, (Throwable) null);
                        return obj;
                    }
                } catch (Throwable th7) {
                    r6 = nVar;
                    closeable2 = fileInputStream;
                    th2 = th7;
                    throw th2;
                }
            } catch (FileNotFoundException unused) {
                if (!((n) nVar).file.exists()) {
                    return ((n) nVar).serializer.a();
                }
                FileInputStream fileInputStream2 = new FileInputStream(((n) nVar).file);
                try {
                    a0<T> a0Var2 = ((n) nVar).serializer;
                    aVar.f11956o = fileInputStream2;
                    aVar.f11957p = null;
                    aVar.f11960s = 2;
                    Object objC2 = a0Var2.c(fileInputStream2, aVar);
                    if (objC2 != coroutine_suspended) {
                        obj = objC2;
                        closeable = fileInputStream2;
                        CloseableKt.closeFinally(closeable, (Throwable) null);
                        return obj;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    closeable = fileInputStream2;
                    throw th;
                }
            }
            return coroutine_suspended;
        } catch (FileNotFoundException unused2) {
            nVar = (n<T>) r6;
        }
    }

    @Override // p003g5.c
    public void close() {
        this.closed.set(true);
    }

    @Override // p003g5.y
    @Nullable
    public Object d(@NotNull Continuation<? super T> continuation) {
        return i(this, continuation);
    }

    protected final void f() {
        if (this.closed.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    protected final File getFile() {
        return this.file;
    }

    @NotNull
    protected final a0<T> h() {
        return this.serializer;
    }
}

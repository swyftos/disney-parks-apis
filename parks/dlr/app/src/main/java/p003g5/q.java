package p003g5;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lg5/q;", "T", "Lg5/n;", "Lg5/k0;", "Ljava/io/File;", "file", "Lg5/a0;", "serializer", "<init>", "(Ljava/io/File;Lg5/a0;)V", "value", "", "a", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class q<T> extends n<T> implements k0<T> {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.FileWriteScope", f = "FileStorage.kt", i = {0}, l = {201}, m = "writeData", n = {"stream"}, s = {"L$1"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11988o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11989p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f11990q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ q<T> f11991r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f11992s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(q<T> qVar, Continuation<? super a> continuation) {
            super(continuation);
            this.f11991r = qVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11990q = obj;
            this.f11992s |= androidx.customview.widget.a.INVALID_ID;
            return this.f11991r.a(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(@NotNull File file, @NotNull a0<T> a0Var) {
        super(file, a0Var);
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(a0Var, "serializer");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p003g5.k0
    @Nullable
    public Object a(T t5, @NotNull Continuation<? super Unit> continuation) {
        a aVar;
        Closeable closeable;
        FileOutputStream fileOutputStream;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f11992s;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f11992s = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f11990q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f11992s;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            f();
            FileOutputStream fileOutputStream2 = new FileOutputStream(getFile());
            try {
                a0<T> a0VarH = h();
                i0 i0Var = new i0(fileOutputStream2);
                aVar.f11988o = fileOutputStream2;
                aVar.f11989p = fileOutputStream2;
                aVar.f11992s = 1;
                if (a0VarH.b(t5, i0Var, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fileOutputStream = fileOutputStream2;
                closeable = fileOutputStream;
            } catch (Throwable th) {
                th = th;
                closeable = fileOutputStream2;
                throw th;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream = (FileOutputStream) aVar.f11989p;
            closeable = (Closeable) aVar.f11988o;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(closeable, th);
                    throw th3;
                }
            }
        }
        fileOutputStream.getFD().sync();
        Unit unit = Unit.INSTANCE;
        CloseableKt.closeFinally(closeable, (Throwable) null);
        return Unit.INSTANCE;
    }
}

package ln0;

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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lc5/q;", "T", "Lc5/n;", "Lc5/k0;", "Ljava/io/File;", "file", "Lc5/a0;", "serializer", "<init>", "(Ljava/io/File;Lc5/a0;)V", "value", "", "a", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class q<T> extends n<T> implements k0<T> {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.FileWriteScope", f = "FileStorage.kt", i = {0}, l = {201}, m = "writeData", n = {"stream"}, s = {"L$1"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10829j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f10830k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f10831l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ q<T> f10832m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f10833n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(q<T> qVar, Continuation<? super a> continuation) {
            super(continuation);
            this.f10832m = qVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f10831l = obj;
            this.f10833n |= Integer.MIN_VALUE;
            return this.f10832m.a(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(File file, a0<T> a0Var) {
        super(file, a0Var);
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(a0Var, "serializer");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ln0.k0
    public Object a(T t6, Continuation<? super Unit> continuation) {
        a aVar;
        Closeable closeable;
        FileOutputStream fileOutputStream;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f10833n;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f10833n = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f10831l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f10833n;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            f();
            FileOutputStream fileOutputStream2 = new FileOutputStream(getFile());
            try {
                a0<T> a0VarH = h();
                i0 i0Var = new i0(fileOutputStream2);
                aVar.f10829j = fileOutputStream2;
                aVar.f10830k = fileOutputStream2;
                aVar.f10833n = 1;
                if (a0VarH.b(t6, i0Var, aVar) == coroutine_suspended) {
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
            fileOutputStream = (FileOutputStream) aVar.f10830k;
            closeable = (Closeable) aVar.f10829j;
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

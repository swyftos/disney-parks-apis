package p003g5;

import gn0.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H¤@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000f"}, d2 = {"Lg5/z;", "", "<init>", "()V", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "c", "Lgn0/a;", "Lgn0/a;", "runMutex", "Lkotlinx/coroutines/x;", "Lkotlinx/coroutines/x;", "didRun", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/RunOnce\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,538:1\n120#2,10:539\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/RunOnce\n*L\n495#1:539,10\n*E\n"})
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final gn0.a runMutex = g.b(false, 1, (Object) null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x<Unit> didRun = kotlinx.coroutines.z.c((f2) null, 1, (Object) null);

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.RunOnce", f = "DataStoreImpl.kt", i = {0, 0, 1, 1}, l = {544, 497}, m = "runIfNeeded", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f12001o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f12002p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f12003q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f12005s;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12003q = obj;
            this.f12005s |= androidx.customview.widget.a.INVALID_ID;
            return z.this.c(this);
        }
    }

    @Nullable
    public final Object a(@NotNull Continuation<? super Unit> continuation) {
        Object objAwait = this.didRun.await(continuation);
        return objAwait == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    @Nullable
    protected abstract Object b(@NotNull Continuation<? super Unit> continuation);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object c(@NotNull Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        gn0.a aVar2;
        Throwable th;
        gn0.a aVar3;
        z zVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f12005s;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f12005s = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f12003q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f12005s;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.didRun.isCompleted()) {
                    return Unit.INSTANCE;
                }
                aVar2 = this.runMutex;
                aVar.f12001o = this;
                aVar.f12002p = aVar2;
                aVar.f12005s = 1;
                if (aVar2.q((Object) null, aVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i7 != 1) {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar3 = (gn0.a) aVar.f12002p;
                zVar = (z) aVar.f12001o;
                try {
                    ResultKt.throwOnFailure(obj);
                    x<Unit> xVar = zVar.didRun;
                    Unit unit = Unit.INSTANCE;
                    xVar.D(unit);
                    aVar3.u((Object) null);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    aVar3.u((Object) null);
                    throw th;
                }
            }
            gn0.a aVar4 = (gn0.a) aVar.f12002p;
            z zVar2 = (z) aVar.f12001o;
            ResultKt.throwOnFailure(obj);
            aVar2 = aVar4;
            this = zVar2;
            if (this.didRun.isCompleted()) {
                Unit unit2 = Unit.INSTANCE;
                aVar2.u((Object) null);
                return unit2;
            }
            aVar.f12001o = this;
            aVar.f12002p = aVar2;
            aVar.f12005s = 2;
            if (this.b(aVar) != coroutine_suspended) {
                zVar = this;
                aVar3 = aVar2;
                x<Unit> xVar2 = zVar.didRun;
                Unit unit3 = Unit.INSTANCE;
                xVar2.D(unit3);
                aVar3.u((Object) null);
                return unit3;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            gn0.a aVar5 = aVar2;
            th = th3;
            aVar3 = aVar5;
            aVar3.u((Object) null);
            throw th;
        }
    }
}

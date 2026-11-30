package l2;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursInfo;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import po0.i;
import po0.k;
import rk0.e;

/* JADX INFO: renamed from: sk0.i, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\"(\u0010\u0011\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\rj\u0002`\u000e0\f0\u0003*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lti0/f;", "Lkotlinx/coroutines/p0;", "scope", "Lpo0/i;", "Lrk0/e$a;", "c", "(Lti0/f;Lkotlinx/coroutines/p0;)Lpo0/i;", "", "openedTimestamp", "", "b", "(Lti0/f;J)Lpo0/i;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "a", "(Lti0/f;)Lpo0/i;", "remoteConfiguration", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: sk0.i$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lpo0/j;", "", "", "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.CoreClientExtKt$isWithinBusinessHours$1", f = "CoreClientExt.kt", i = {}, l = {17, 17}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<po0.j<? super Boolean>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ ti0.f q;
        final /* synthetic */ long r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(ti0.f fVar, long j, Continuation<? super j> continuation) {
            super(2, continuation);
            this.q = fVar;
            this.r = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.q, this.r, continuation);
            jVar.p = obj;
            return jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
        
            if (r1.emit(r6, r5) == r0) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            po0.j jVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i == 1) {
                    jVar = (po0.j) this.p;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            jVar = (po0.j) this.p;
            ti0.f fVar = this.q;
            this.p = jVar;
            this.o = 1;
            obj = fVar.d(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            BusinessHoursInfo businessHoursInfo = (BusinessHoursInfo) com.salesforce.android.smi.common.api.ResultKt.getData((Result) obj);
            Boolean boolBoxBoolean = Boxing.boxBoolean(businessHoursInfo != null ? businessHoursInfo.isWithinBusinessHours(this.r) : true);
            this.p = null;
            this.o = 2;
        }

        public final Object invoke(po0.j<? super Boolean> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: sk0.i$b, reason: from Kotlin metadata and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lpo0/j;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "", "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.CoreClientExtKt$remoteConfiguration$1", f = "CoreClientExt.kt", i = {0}, l = {23, 24, 24}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"}, v = 1)
    static final class C0076b extends SuspendLambda implements Function2<po0.j<? super Result<? extends RemoteConfiguration>>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ ti0.f q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0076b(ti0.f fVar, Continuation<? super C0076b> continuation) {
            super(2, continuation);
            this.q = fVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0076b c0076b = new C0076b(this.q, continuation);
            c0076b.p = obj;
            return c0076b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
        
            if (r1.emit(r6, r5) == r0) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            po0.j jVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.j jVar2 = (po0.j) this.p;
                Result.Loading loading = Result.Loading.INSTANCE;
                this.p = jVar2;
                this.o = 1;
                if (jVar2.emit(loading, this) != coroutine_suspended) {
                    jVar = jVar2;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                jVar = (po0.j) this.p;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                jVar = (po0.j) this.p;
                ResultKt.throwOnFailure(obj);
                this.p = null;
                this.o = 3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            ti0.f fVar = this.q;
            this.p = jVar;
            this.o = 2;
            obj = fVar.b(this);
            if (obj != coroutine_suspended) {
                this.p = null;
                this.o = 3;
            }
            return coroutine_suspended;
        }

        public final Object invoke(po0.j<? super Result<RemoteConfiguration>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final i<Result<RemoteConfiguration>> a(@NotNull ti0.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return k.K(new C0076b(fVar, null));
    }

    @NotNull
    public static final i<Boolean> b(@NotNull ti0.f fVar, long j2) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return k.K(new j(fVar, j2, null));
    }

    @NotNull
    public static final i<e.a> c(@NotNull ti0.f fVar, @NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        return new e(p0Var, fVar.g()).e();
    }
}

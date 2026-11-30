package i2;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursInfo;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import com.venuenext.vnfmdata.data.Order;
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
import ln0.i;
import ln0.k;
import rh0.e;

/* JADX INFO: renamed from: pj0.i, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\"(\u0010\u0011\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\rj\u0002`\u000e0\f0\u0003*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lrh0/e;", "Lkotlinx/coroutines/p0;", "scope", "Lln0/i;", "Loj0/e$a;", "c", "(Lrh0/e;Lkotlinx/coroutines/p0;)Lln0/i;", "", "openedTimestamp", "", "b", "(Lrh0/e;J)Lln0/i;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "a", "(Lrh0/e;)Lln0/i;", "remoteConfiguration", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C0106i {

    /* JADX INFO: renamed from: pj0.i$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lln0/j;", "", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.CoreClientExtKt$isWithinBusinessHours$1", f = "CoreClientExt.kt", i = {}, l = {Order.State.REFUNDED, Order.State.REFUNDED}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<ln0.j<? super Boolean>, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ e l;
        final /* synthetic */ long m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(e eVar, long j, Continuation<? super j> continuation) {
            super(2, continuation);
            this.l = eVar;
            this.m = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.l, this.m, continuation);
            jVar.k = obj;
            return jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
        
            if (r1.emit(r6, r5) == r0) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ln0.j jVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i == 1) {
                    jVar = (ln0.j) this.k;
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
            jVar = (ln0.j) this.k;
            e eVar = this.l;
            this.k = jVar;
            this.j = 1;
            obj = eVar.b(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            BusinessHoursInfo businessHoursInfo = (BusinessHoursInfo) com.salesforce.android.smi.common.api.ResultKt.getData((Result) obj);
            Boolean boolBoxBoolean = Boxing.boxBoolean(businessHoursInfo != null ? businessHoursInfo.isWithinBusinessHours(this.m) : true);
            this.k = null;
            this.j = 2;
        }

        public final Object invoke(ln0.j<? super Boolean> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: pj0.i$b, reason: from Kotlin metadata and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lln0/j;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.CoreClientExtKt$remoteConfiguration$1", f = "CoreClientExt.kt", i = {0}, l = {23, 24, 24}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"}, v = 1)
    static final class C0107b extends SuspendLambda implements Function2<ln0.j<? super Result<? extends RemoteConfiguration>>, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ e l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0107b(e eVar, Continuation<? super C0107b> continuation) {
            super(2, continuation);
            this.l = eVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0107b c0107b = new C0107b(this.l, continuation);
            c0107b.k = obj;
            return c0107b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
        
            if (r1.emit(r6, r5) == r0) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ln0.j jVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.j jVar2 = (ln0.j) this.k;
                Result.Loading loading = Result.Loading.INSTANCE;
                this.k = jVar2;
                this.j = 1;
                if (jVar2.emit(loading, this) != coroutine_suspended) {
                    jVar = jVar2;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                jVar = (ln0.j) this.k;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                jVar = (ln0.j) this.k;
                ResultKt.throwOnFailure(obj);
                this.k = null;
                this.j = 3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            e eVar = this.l;
            this.k = jVar;
            this.j = 2;
            obj = eVar.a(this);
            if (obj != coroutine_suspended) {
                this.k = null;
                this.j = 3;
            }
            return coroutine_suspended;
        }

        public final Object invoke(ln0.j<? super Result<RemoteConfiguration>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final i<Result<RemoteConfiguration>> a(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return k.J(new C0107b(eVar, null));
    }

    public static final i<Boolean> b(e eVar, long j2) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return k.J(new j(eVar, j2, null));
    }

    public static final i<oj0.e.a> c(e eVar, p0 p0Var) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        return new oj0.e(p0Var, eVar.c()).e();
    }
}

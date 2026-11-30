package l2;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.bouncycastle.iana.AEADAlgorithm;
import org.jetbrains.annotations.NotNull;
import yi0.e;
import zm0.i;
import zm0.k;

/* JADX INFO: renamed from: zi0.i, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\"(\u0010\u0011\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\rj\u0002`\u000e0\f0\u0003*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lah0/f;", "Lkotlinx/coroutines/p0;", "scope", "Lzm0/i;", "Lyi0/e$a;", "c", "(Lah0/f;Lkotlinx/coroutines/p0;)Lzm0/i;", "", "openedTimestamp", "", "b", "(Lah0/f;J)Lzm0/i;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "a", "(Lah0/f;)Lzm0/i;", "remoteConfiguration", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: zi0.i$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lzm0/j;", "", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.CoreClientExtKt$isWithinBusinessHours$1", f = "CoreClientExt.kt", i = {}, l = {AEADAlgorithm.AEAD_AES_SIV_CMAC_512, AEADAlgorithm.AEAD_AES_SIV_CMAC_512}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<zm0.j<? super Boolean>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ ah0.f q;
        final /* synthetic */ long r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(ah0.f fVar, long j, Continuation<? super j> continuation) {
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
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L57
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                java.lang.Object r1 = r5.p
                zm0.j r1 = (zm0.j) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L37
            L22:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.p
                r1 = r6
                zm0.j r1 = (zm0.j) r1
                ah0.f r6 = r5.q
                r5.p = r1
                r5.o = r3
                java.lang.Object r6 = r6.d(r5)
                if (r6 != r0) goto L37
                goto L56
            L37:
                com.salesforce.android.smi.common.api.Result r6 = (com.salesforce.android.smi.common.api.Result) r6
                java.lang.Object r6 = com.salesforce.android.smi.common.api.ResultKt.getData(r6)
                com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursInfo r6 = (com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursInfo) r6
                if (r6 == 0) goto L47
                long r3 = r5.r
                boolean r3 = r6.isWithinBusinessHours(r3)
            L47:
                java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
                r3 = 0
                r5.p = r3
                r5.o = r2
                java.lang.Object r5 = r1.emit(r6, r5)
                if (r5 != r0) goto L57
            L56:
                return r0
            L57:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: l2.f.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(zm0.j<? super Boolean> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: zi0.i$b, reason: from Kotlin metadata and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzm0/j;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.CoreClientExtKt$remoteConfiguration$1", f = "CoreClientExt.kt", i = {0}, l = {AEADAlgorithm.AEAD_AES_192_OCB_TAGLEN128, 24, 24}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"}, v = 1)
    static final class C0119b extends SuspendLambda implements Function2<zm0.j<? super Result<? extends RemoteConfiguration>>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ ah0.f q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0119b(ah0.f fVar, Continuation<? super C0119b> continuation) {
            super(2, continuation);
            this.q = fVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0119b c0119b = new C0119b(this.q, continuation);
            c0119b.p = obj;
            return c0119b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
        
            if (r1.emit(r6, r5) == r0) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.o
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2d
                if (r1 == r4) goto L25
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.throwOnFailure(r6)
                goto L5b
            L15:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1d:
                java.lang.Object r1 = r5.p
                zm0.j r1 = (zm0.j) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4f
            L25:
                java.lang.Object r1 = r5.p
                zm0.j r1 = (zm0.j) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L42
            L2d:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.p
                zm0.j r6 = (zm0.j) r6
                com.salesforce.android.smi.common.api.Result$Loading r1 = com.salesforce.android.smi.common.api.Result.Loading.INSTANCE
                r5.p = r6
                r5.o = r4
                java.lang.Object r1 = r6.emit(r1, r5)
                if (r1 != r0) goto L41
                goto L5a
            L41:
                r1 = r6
            L42:
                ah0.f r6 = r5.q
                r5.p = r1
                r5.o = r3
                java.lang.Object r6 = r6.b(r5)
                if (r6 != r0) goto L4f
                goto L5a
            L4f:
                r3 = 0
                r5.p = r3
                r5.o = r2
                java.lang.Object r5 = r1.emit(r6, r5)
                if (r5 != r0) goto L5b
            L5a:
                return r0
            L5b:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: l2.f.C0119b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(zm0.j<? super Result<RemoteConfiguration>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final i<Result<RemoteConfiguration>> a(@NotNull ah0.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return k.K(new C0119b(fVar, null));
    }

    @NotNull
    public static final i<Boolean> b(@NotNull ah0.f fVar, long j2) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return k.K(new j(fVar, j2, null));
    }

    @NotNull
    public static final i<e.a> c(@NotNull ah0.f fVar, @NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        return new e(p0Var, fVar.g()).e();
    }
}

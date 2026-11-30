package com.disney.wdpro.hawkeye.domain.mbp.update.repository;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/mbp/update/repository/a;", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/repository/c;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "maDispatchers", "Lgs/c;", "networkDatasource", "Lgs/a;", "fileSystemDatasource", "<init>", "(Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lgs/c;Lgs/a;)V", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/repository/b;", "query", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lcom/disney/wdpro/hawkeye/domain/mbp/update/repository/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "Lgs/c;", "Lgs/a;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements c {

    @NotNull
    private final gs.a fileSystemDatasource;

    @NotNull
    private final MADispatchers maDispatchers;

    @NotNull
    private final gs.c networkDatasource;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.mbp.update.repository.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.mbp.update.repository.HawkeyeCachedMbpFirmwareRepository$get$2", f = "HawkeyeMbpFirmwareRepository.kt", i = {1, 2, 2}, l = {29, 33, 35}, m = "invokeSuspend", n = {"fileSystemFwImage", "fileSystemFwImage", "networkFwImage"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class C0022a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends byte[]>>, Object> {
        final /* synthetic */ HawkeyeMbpFirmwareQuery $query;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0022a(HawkeyeMbpFirmwareQuery hawkeyeMbpFirmwareQuery, Continuation<? super C0022a> continuation) {
            super(2, continuation);
            this.$query = hawkeyeMbpFirmwareQuery;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0022a(this.$query, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:24:0x007c  */
        /* JADX WARN: Code duplicated, block: B:27:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:30:0x00af  */
        /* JADX WARN: Code duplicated, block: B:32:0x00b3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            byte[] bArr;
            Result result;
            gs.a aVar;
            String version;
            byte[] bArr2;
            Result result2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                gs.a aVar2 = a.this.fileSystemDatasource;
                String version2 = this.$query.getVersion();
                this.label = 1;
                obj = aVar2.get(version2, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    bArr = (byte[]) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    result = (Result) obj;
                    if (result instanceof Result.Success) {
                        if (result instanceof Result.Failure) {
                            return result;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    aVar = a.this.fileSystemDatasource;
                    version = this.$query.getVersion();
                    bArr2 = (byte[]) ((Result.Success) result).getData();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
                    this.L$1 = result;
                    this.label = 3;
                    if (aVar.a(version, bArr2, this) != coroutine_suspended) {
                        result2 = result;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                result2 = (Result) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            return new Result.Success(((Result.Success) result2).getData());
            bArr = (byte[]) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) obj);
            if (bArr != null) {
                return new Result.Success(bArr);
            }
            gs.c cVar = a.this.networkDatasource;
            String downloadPath = this.$query.getDownloadPath();
            this.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
            this.label = 2;
            obj = cVar.a(downloadPath, this);
            if (obj != coroutine_suspended) {
                result = (Result) obj;
                if (result instanceof Result.Success) {
                    if (result instanceof Result.Failure) {
                        return result;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                aVar = a.this.fileSystemDatasource;
                version = this.$query.getVersion();
                bArr2 = (byte[]) ((Result.Success) result).getData();
                this.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
                this.L$1 = result;
                this.label = 3;
                if (aVar.a(version, bArr2, this) != coroutine_suspended) {
                    result2 = result;
                    return new Result.Success(((Result.Success) result2).getData());
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<byte[]>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(@NotNull MADispatchers mADispatchers, @NotNull gs.c cVar, @NotNull gs.a aVar) {
        Intrinsics.checkNotNullParameter(mADispatchers, "maDispatchers");
        Intrinsics.checkNotNullParameter(cVar, "networkDatasource");
        Intrinsics.checkNotNullParameter(aVar, "fileSystemDatasource");
        this.maDispatchers = mADispatchers;
        this.networkDatasource = cVar;
        this.fileSystemDatasource = aVar;
    }

    @Override // com.disney.wdpro.hawkeye.domain.mbp.update.repository.c
    @Nullable
    public Object a(@NotNull HawkeyeMbpFirmwareQuery hawkeyeMbpFirmwareQuery, @NotNull Continuation<? super Result<byte[]>> continuation) {
        return i.g(this.maDispatchers.getIoDispatcher(), new C0022a(hawkeyeMbpFirmwareQuery, null), continuation);
    }
}

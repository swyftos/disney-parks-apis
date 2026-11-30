package com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.support.core.result.NetworkStatusException;
import com.disney.wdpro.ma.support.core.result.Result;
import cu.DeleteAssignProductPayload;
import cu.m;
import fu.DeleteAssignProductResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/d;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/c;", "Lcu/m;", "productsResource", "<init>", "(Lcu/m;)V", StringUtils.EMPTY, "externalNumber", StringUtils.EMPTY, "transferPhotosWithBand", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcu/m;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements c {

    @NotNull
    private final m productsResource;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.HawkeyeMbpUnlinkProductRepositoryImpl$unlinkProduct$2", f = "HawkeyeMbpUnlinkProductRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ String $externalNumber;
        final /* synthetic */ Boolean $transferPhotosWithBand;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Boolean bool, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$externalNumber = str;
            this.$transferPhotosWithBand = bool;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new a(this.$externalNumber, this.$transferPhotosWithBand, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                f0<DeleteAssignProductResponse> f0VarD = d.this.productsResource.d(new DeleteAssignProductPayload(new DeleteAssignProductPayload.PathParameters(this.$externalNumber), new DeleteAssignProductPayload.QueryParameters(this.$transferPhotosWithBand)));
                return com.disney.wdpro.ma.support.core.result.ResultKt.isSuccess2XX(f0VarD.d()) ? new Result.Success(Unit.INSTANCE) : new Result.Failure(new NetworkStatusException(f0VarD.d(), (String) null, 2, (DefaultConstructorMarker) null));
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public d(@NotNull m mVar) {
        Intrinsics.checkNotNullParameter(mVar, "productsResource");
        this.productsResource = mVar;
    }

    @Override // com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c
    @Nullable
    public Object a(@NotNull String str, @Nullable Boolean bool, @NotNull Continuation<? super Result<Unit>> continuation) {
        return i.g(g1.b(), new a(str, bool, null), continuation);
    }
}

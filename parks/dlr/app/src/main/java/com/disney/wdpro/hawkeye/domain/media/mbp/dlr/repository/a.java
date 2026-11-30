package com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.NetworkStatusException;
import com.disney.wdpro.ma.support.core.result.Result;
import cu.GetMagicBandPlusProductDetailsPayload;
import cu.m;
import fu.GuestProductDetails;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00060\fj\b\u0012\u0004\u0012\u00020\u0006`\r2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/a;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/b;", "Lcu/m;", "productsResource", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/o;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "mapper", "<init>", "(Lcu/m;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", StringUtils.EMPTY, "externalNumber", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "get", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcu/m;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements b {

    @NotNull
    private final ModelMapper<GuestProductDetails, HawkeyeMagicBandPlusDetails> mapper;

    @NotNull
    private final m productsResource;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.HawkeyeDLRNoCacheMbpDetailsRepository$get$2", f = "HawkeyeMbpDetailsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeMbpDetailsRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMbpDetailsRepository.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/HawkeyeDLRNoCacheMbpDetailsRepository$get$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
    static final class C0023a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends HawkeyeMagicBandPlusDetails>>, Object> {
        final /* synthetic */ String $externalNumber;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0023a(String str, a aVar, Continuation<? super C0023a> continuation) {
            super(2, continuation);
            this.$externalNumber = str;
            this.this$0 = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0023a(this.$externalNumber, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                f0<GuestProductDetails> f0VarB = this.this$0.productsResource.b(new GetMagicBandPlusProductDetailsPayload(new GetMagicBandPlusProductDetailsPayload.PathParameters(this.$externalNumber), new GetMagicBandPlusProductDetailsPayload.QueryParameters(Boxing.boxBoolean(false))));
                if (!com.disney.wdpro.ma.support.core.result.ResultKt.isSuccess2XX(f0VarB.d())) {
                    return new Result.Failure(new NetworkStatusException(f0VarB.d(), (String) null, 2, (DefaultConstructorMarker) null));
                }
                GuestProductDetails guestProductDetails = (GuestProductDetails) f0VarB.c();
                HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails = guestProductDetails != null ? (HawkeyeMagicBandPlusDetails) this.this$0.mapper.map(guestProductDetails) : null;
                return hawkeyeMagicBandPlusDetails == null ? new Result.Failure(new Exception("Couldn't map the details response")) : new Result.Success(hawkeyeMagicBandPlusDetails);
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<HawkeyeMagicBandPlusDetails>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(@NotNull m mVar, @NotNull ModelMapper<GuestProductDetails, HawkeyeMagicBandPlusDetails> modelMapper) {
        Intrinsics.checkNotNullParameter(mVar, "productsResource");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.productsResource = mVar;
        this.mapper = modelMapper;
    }

    @Override // com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b
    @Nullable
    public Object get(@NotNull String str, @NotNull Continuation<? super Result<HawkeyeMagicBandPlusDetails>> continuation) {
        return i.g(g1.b(), new C0023a(str, this, null), continuation);
    }
}

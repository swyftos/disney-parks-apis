package com.disney.wdpro.mmdp.data.repositories.passes;

import com.disney.wdpro.ma.support.connectivity.ConnectivityStatusNotifier;
import com.disney.wdpro.ma.support.connectivity.repository.ConnectivityAwareRepository;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.endpoints.MmdpGuestDigitalPassInformationService;
import com.disney.wdpro.mmdp.data.model.passes.MmdpGuestPassesDetail;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0096@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestPassesDetailRepositoryImpl;", "Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestPassesDetailRepository;", "Lcom/disney/wdpro/ma/support/connectivity/repository/ConnectivityAwareRepository;", "digitalPassInformationService", "Lcom/disney/wdpro/mmdp/data/endpoints/MmdpGuestDigitalPassInformationService;", "connectivityStatusNotifier", "Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier;", "<init>", "(Lcom/disney/wdpro/mmdp/data/endpoints/MmdpGuestDigitalPassInformationService;Lcom/disney/wdpro/ma/support/connectivity/ConnectivityStatusNotifier;)V", "getGuestPassesDetail", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;", "guestIds", "", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpGuestPassesDetailRepositoryImpl extends ConnectivityAwareRepository implements MmdpGuestPassesDetailRepository {

    @NotNull
    private final MmdpGuestDigitalPassInformationService digitalPassInformationService;

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestPassesDetailRepositoryImpl$getGuestPassesDetail$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestPassesDetailRepositoryImpl$getGuestPassesDetail$2", f = "MmdpGuestPassesDetailRepository.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends MmdpGuestPassesDetail>>, Object> {
        final /* synthetic */ List<String> $guestIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<String> list, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$guestIds = list;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MmdpGuestPassesDetailRepositoryImpl.this.new AnonymousClass2(this.$guestIds, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            MmdpGuestDigitalPassInformationService mmdpGuestDigitalPassInformationService = MmdpGuestPassesDetailRepositoryImpl.this.digitalPassInformationService;
            List<String> list = this.$guestIds;
            this.label = 1;
            Object guestPassesDetails = mmdpGuestDigitalPassInformationService.getGuestPassesDetails(list, this);
            return guestPassesDetails == coroutine_suspended ? coroutine_suspended : guestPassesDetails;
        }

        public final Object invoke(Continuation<? super Result<MmdpGuestPassesDetail>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MmdpGuestPassesDetailRepositoryImpl(@NotNull MmdpGuestDigitalPassInformationService mmdpGuestDigitalPassInformationService, @NotNull ConnectivityStatusNotifier connectivityStatusNotifier) {
        super(connectivityStatusNotifier);
        Intrinsics.checkNotNullParameter(mmdpGuestDigitalPassInformationService, "digitalPassInformationService");
        Intrinsics.checkNotNullParameter(connectivityStatusNotifier, "connectivityStatusNotifier");
        this.digitalPassInformationService = mmdpGuestDigitalPassInformationService;
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestPassesDetailRepository
    @Nullable
    public Object getGuestPassesDetail(@NotNull List<String> list, @NotNull Continuation<? super Result<MmdpGuestPassesDetail>> continuation) {
        return executeServiceCall(new AnonymousClass2(list, null), continuation);
    }
}

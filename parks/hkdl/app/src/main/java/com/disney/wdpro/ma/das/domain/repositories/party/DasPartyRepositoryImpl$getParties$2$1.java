package com.disney.wdpro.ma.das.domain.repositories.party;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.das.domain.model.DasParties;
import com.disney.wdpro.ma.das.services.client.party.GetPartiesPayload;
import com.disney.wdpro.ma.das.services.models.response.PartyResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/das/domain/model/DasParties;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/das/domain/model/DasParties;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.party.DasPartyRepositoryImpl$getParties$2$1", f = "DasPartyRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class DasPartyRepositoryImpl$getParties$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super DasParties>, Object> {
    int label;
    final /* synthetic */ DasPartyRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DasPartyRepositoryImpl$getParties$2$1(DasPartyRepositoryImpl dasPartyRepositoryImpl, Continuation<? super DasPartyRepositoryImpl$getParties$2$1> continuation) {
        super(2, continuation);
        this.this$0 = dasPartyRepositoryImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DasParties invokeSuspend$lambda$0(DasPartyRepositoryImpl dasPartyRepositoryImpl, PartyResponse partyResponse) {
        return dasPartyRepositoryImpl.responseMapper.invoke(partyResponse);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DasPartyRepositoryImpl$getParties$2$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String guestSwid = this.this$0.guestSwidProvider.getGuestSwid();
        if (guestSwid == null) {
            throw new IllegalStateException("User is not logged-in");
        }
        f0<PartyResponse> parties = this.this$0.apiClient.getPartyResource().getParties(new GetPartiesPayload(new GetPartiesPayload.PathParameters(guestSwid)));
        final DasPartyRepositoryImpl dasPartyRepositoryImpl = this.this$0;
        return com.disney.wdpro.ma.support.core.result.ResultKt.map(parties, new Function1() { // from class: com.disney.wdpro.ma.das.domain.repositories.party.a
            public final Object invoke(Object obj2) {
                return DasPartyRepositoryImpl$getParties$2$1.invokeSuspend$lambda$0(dasPartyRepositoryImpl, (PartyResponse) obj2);
            }
        });
    }

    public final Object invoke(p0 p0Var, Continuation<? super DasParties> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}

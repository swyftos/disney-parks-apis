package com.disney.wdpro.ma.das.domain.repositories.party;

import com.disney.wdpro.ma.das.domain.model.DasParties;
import com.disney.wdpro.ma.das.domain.repositories.party.mapper.PartyResponseToDasPrimaryPartyListMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma.das.services.di.DasGuestAuth;
import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import nx.b;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/party/DasPartyRepositoryImpl;", "Lcom/disney/wdpro/ma/das/domain/repositories/party/DasPartyRepository;", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "apiClient", "Lnx/b;", "guestSwidProvider", "Lcom/disney/wdpro/ma/das/domain/repositories/party/mapper/PartyResponseToDasPrimaryPartyListMapper;", "responseMapper", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;Lnx/b;Lcom/disney/wdpro/ma/das/domain/repositories/party/mapper/PartyResponseToDasPrimaryPartyListMapper;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/das/domain/model/DasParties;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getParties", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "Lnx/b;", "Lcom/disney/wdpro/ma/das/domain/repositories/party/mapper/PartyResponseToDasPrimaryPartyListMapper;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasPartyRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasPartyRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/party/DasPartyRepositoryImpl\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,36:1\n138#2,4:37\n*S KotlinDebug\n*F\n+ 1 DasPartyRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/party/DasPartyRepositoryImpl\n*L\n28#1:37,4\n*E\n"})
public final class DasPartyRepositoryImpl implements DasPartyRepository {
    private final DasVasApiClient apiClient;
    private final b guestSwidProvider;
    private final PartyResponseToDasPrimaryPartyListMapper responseMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.party.DasPartyRepositoryImpl$getParties$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.party.DasPartyRepositoryImpl", f = "DasPartyRepository.kt", i = {0, 0, 0}, l = {29}, m = "getParties", n = {"$this$runCatching$iv", "$i$f$runCatching", "$i$a$-runCatching-DasPartyRepositoryImpl$getParties$2"}, s = {"L$0", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DasPartyRepositoryImpl.this.getParties(this);
        }
    }

    @Inject
    public DasPartyRepositoryImpl(DasVasApiClient dasVasApiClient, @DasGuestAuth b bVar, PartyResponseToDasPrimaryPartyListMapper partyResponseToDasPrimaryPartyListMapper) {
        Intrinsics.checkNotNullParameter(dasVasApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(bVar, "guestSwidProvider");
        Intrinsics.checkNotNullParameter(partyResponseToDasPrimaryPartyListMapper, "responseMapper");
        this.apiClient = dasVasApiClient;
        this.guestSwidProvider = bVar;
        this.responseMapper = partyResponseToDasPrimaryPartyListMapper;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.das.domain.repositories.party.DasPartyRepository
    public Object getParties(Continuation<? super Result<DasParties>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objG = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                l0 l0VarB = g1.b();
                DasPartyRepositoryImpl$getParties$2$1 dasPartyRepositoryImpl$getParties$2$1 = new DasPartyRepositoryImpl$getParties$2$1(this, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(this);
                anonymousClass1.I$0 = 0;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 1;
                objG = i.g(l0VarB, dasPartyRepositoryImpl$getParties$2$1, anonymousClass1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            return new Result.Success((DasParties) objG);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}

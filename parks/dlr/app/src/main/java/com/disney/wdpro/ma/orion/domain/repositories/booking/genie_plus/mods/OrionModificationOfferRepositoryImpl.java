package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OrionModificationOffer;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.flex.CreateModificationFlexOfferPayload;
import com.disney.wdpro.ma.orion.services.ea.client.flex.FlexResource;
import com.disney.wdpro.ma.orion.services.ea.models.CreateFlexModificationOfferRequestBody;
import com.disney.wdpro.ma.orion.services.ea.models.IneligibleGuest;
import com.disney.wdpro.ma.orion.services.ea.models.response.ModificationOfferResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJn\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionModificationOfferRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsOfferRepository;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "apiClient", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsOfferMapper;", "offerMapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsOfferMapper;Lcom/disney/wdpro/analytics/o;)V", "", "experienceId", "parkId", "primaryGuestId", "", EADetailsManagerImpl.GUEST_IDS, "Lcom/disney/wdpro/ma/orion/services/ea/models/IneligibleGuest;", "ineligibleGuests", "Ljava/time/LocalTime;", "selectedTime", "Ljava/time/LocalDate;", "date", "Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexModificationOfferRequestBody$ModificationType;", "modificationType", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionModificationOffer;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "createModificationOffer", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/time/LocalTime;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexModificationOfferRequestBody$ModificationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsOfferMapper;", "Lcom/disney/wdpro/analytics/o;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionModificationOfferRepositoryImpl implements OrionFlexModsOfferRepository {

    @NotNull
    private final OrionVASEaApiClient apiClient;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionFlexModsOfferMapper offerMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionModificationOfferRepositoryImpl$createModificationOffer$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OrionModificationOffer;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionModificationOfferRepositoryImpl$createModificationOffer$2", f = "OrionFlexModsOfferRepository.kt", i = {0, 0, 0, 0}, l = {67}, m = "invokeSuspend", n = {"$this$map$iv", "it", "$i$f$map", "$i$a$-map-OrionModificationOfferRepositoryImpl$createModificationOffer$2$1"}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionFlexModsOfferRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsOfferRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionModificationOfferRepositoryImpl$createModificationOffer$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,81:1\n92#2,3:82\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsOfferRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionModificationOfferRepositoryImpl$createModificationOffer$2\n*L\n67#1:82,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionModificationOffer>>, Object> {
        final /* synthetic */ String $experienceId;
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ List<IneligibleGuest> $ineligibleGuests;
        final /* synthetic */ CreateFlexModificationOfferRequestBody.ModificationType $modificationType;
        final /* synthetic */ String $parkId;
        final /* synthetic */ String $primaryGuestId;
        final /* synthetic */ LocalTime $selectedTime;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, List<String> list, String str2, String str3, List<IneligibleGuest> list2, CreateFlexModificationOfferRequestBody.ModificationType modificationType, LocalTime localTime, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$primaryGuestId = str;
            this.$guestIds = list;
            this.$experienceId = str2;
            this.$parkId = str3;
            this.$ineligibleGuests = list2;
            this.$modificationType = modificationType;
            this.$selectedTime = localTime;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionModificationOfferRepositoryImpl.this.new AnonymousClass2(this.$primaryGuestId, this.$guestIds, this.$experienceId, this.$parkId, this.$ineligibleGuests, this.$modificationType, this.$selectedTime, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FlexResource flexResource = OrionModificationOfferRepositoryImpl.this.apiClient.flexResource();
                    String str = this.$primaryGuestId;
                    if (str == null && (str = (String) CollectionsKt.firstOrNull(this.$guestIds)) == null) {
                        str = "";
                    }
                    Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(flexResource.createModificationFlexOffer(new CreateModificationFlexOfferPayload(new CreateFlexModificationOfferRequestBody(this.$experienceId, this.$parkId, str, this.$guestIds, this.$ineligibleGuests, this.$modificationType, this.$selectedTime, (LocalDate) null))));
                    OrionModificationOfferRepositoryImpl orionModificationOfferRepositoryImpl = OrionModificationOfferRepositoryImpl.this;
                    if (!(result instanceof Result.Success)) {
                        if (result instanceof Result.Failure) {
                            return new Result.Failure(((Result.Failure) result).getException());
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    ModificationOfferResponse modificationOfferResponse = (ModificationOfferResponse) result.getData();
                    OrionFlexModsOfferMapper orionFlexModsOfferMapper = orionModificationOfferRepositoryImpl.offerMapper;
                    OrionProductType orionProductType = OrionProductType.FLEX;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(modificationOfferResponse);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    obj = orionFlexModsOfferMapper.invoke(modificationOfferResponse, orionProductType, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new Result.Success((OrionModificationOffer) obj);
            } catch (j0 e) {
                return e.getStatusCode() == 410 ? new Result.Failure(new OfferNotFoundException("Offer for this product not found")) : new Result.Failure(e);
            } catch (Exception e2) {
                return new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends OrionModificationOffer>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionModificationOfferRepositoryImpl(@NotNull OrionVASEaApiClient orionVASEaApiClient, @NotNull OrionFlexModsOfferMapper orionFlexModsOfferMapper, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(orionFlexModsOfferMapper, "offerMapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.apiClient = orionVASEaApiClient;
        this.offerMapper = orionFlexModsOfferMapper;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsOfferRepository
    @Nullable
    public Object createModificationOffer(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull List<String> list, @NotNull List<IneligibleGuest> list2, @NotNull LocalTime localTime, @NotNull LocalDate localDate, @NotNull CreateFlexModificationOfferRequestBody.ModificationType modificationType, @NotNull Continuation<? super Result<? extends OrionModificationOffer>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str3, list, str, str2, list2, modificationType, localTime, null), continuation);
    }
}

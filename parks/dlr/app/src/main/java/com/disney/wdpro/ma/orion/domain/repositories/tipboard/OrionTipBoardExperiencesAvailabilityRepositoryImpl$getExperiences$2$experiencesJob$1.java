package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.tipboard.client.planningavailability.PlanningAvailabilityResource;
import com.disney.wdpro.ma.orion.services.tipboard.client.planningavailability.PlanningGetExperiencesPayload;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.TipboardExperiencesResponse;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/httpclient/f0;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2$experiencesJob$1", f = "OrionTipBoardExperiencesAvailabilityRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
@SourceDebugExtension({"SMAP\nOrionTipBoardExperiencesAvailabilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardExperiencesAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2$experiencesJob$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n1#2:217\n*E\n"})
final class OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2$experiencesJob$1 extends SuspendLambda implements Function2<p0, Continuation<? super f0<TipboardExperiencesResponse>>, Object> {
    final /* synthetic */ List<String> $additionalEligibilityGuestIds;
    final /* synthetic */ List<String> $eligibilityGuestIds;
    final /* synthetic */ List<String> $guestIds;
    final /* synthetic */ String $parkId;
    final /* synthetic */ String $userSwid;
    int label;
    final /* synthetic */ OrionTipBoardExperiencesAvailabilityRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2$experiencesJob$1(OrionTipBoardExperiencesAvailabilityRepositoryImpl orionTipBoardExperiencesAvailabilityRepositoryImpl, String str, String str2, List<String> list, List<String> list2, List<String> list3, Continuation<? super OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2$experiencesJob$1> continuation) {
        super(2, continuation);
        this.this$0 = orionTipBoardExperiencesAvailabilityRepositoryImpl;
        this.$parkId = str;
        this.$userSwid = str2;
        this.$guestIds = list;
        this.$eligibilityGuestIds = list2;
        this.$additionalEligibilityGuestIds = list3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2$experiencesJob$1(this.this$0, this.$parkId, this.$userSwid, this.$guestIds, this.$eligibilityGuestIds, this.$additionalEligibilityGuestIds, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PlanningAvailabilityResource planningAvailabilityResource = this.this$0.apiClient.planningAvailabilityResource();
        PlanningGetExperiencesPayload.PathParameters pathParameters = new PlanningGetExperiencesPayload.PathParameters(this.$parkId);
        String str = this.$userSwid;
        List<String> list = this.$guestIds;
        if (list.isEmpty()) {
            list = null;
        }
        return planningAvailabilityResource.getExperiences(new PlanningGetExperiencesPayload(pathParameters, new PlanningGetExperiencesPayload.QueryParameters(str, list, this.$eligibilityGuestIds, Boxing.boxBoolean(false), (LocalDate) null, this.$additionalEligibilityGuestIds)));
    }

    public final Object invoke(p0 p0Var, Continuation<? super f0<TipboardExperiencesResponse>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}

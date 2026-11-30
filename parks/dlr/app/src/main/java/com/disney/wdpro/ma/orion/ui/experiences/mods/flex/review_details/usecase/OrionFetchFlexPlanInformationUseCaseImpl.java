package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import com.google.common.base.t;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0096B¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/usecase/OrionFetchFlexPlanInformationUseCaseImpl;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/usecase/OrionFetchFlexPlanInformationUseCase;", "maItinerary", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary;", "<init>", "(Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MALineEntitlementPlan;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "facilityDbId", "", OrionDeepLinkConstants.PLAN_ID_KEY, "forceRefresh", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFetchFlexPlanInformationUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFetchFlexPlanInformationUseCase.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/usecase/OrionFetchFlexPlanInformationUseCaseImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n295#2,2:50\n*S KotlinDebug\n*F\n+ 1 OrionFetchFlexPlanInformationUseCase.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/usecase/OrionFetchFlexPlanInformationUseCaseImpl\n*L\n37#1:50,2\n*E\n"})
public final class OrionFetchFlexPlanInformationUseCaseImpl implements OrionFetchFlexPlanInformationUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MAItinerary maItinerary;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase.OrionFetchFlexPlanInformationUseCaseImpl$invoke$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase.OrionFetchFlexPlanInformationUseCaseImpl", f = "OrionFetchFlexPlanInformationUseCase.kt", i = {0, 0, 0}, l = {31}, m = "invoke", n = {"facilityDbId", OrionDeepLinkConstants.PLAN_ID_KEY, "forceRefresh"}, s = {"L$0", "L$1", "Z$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionFetchFlexPlanInformationUseCaseImpl.this.invoke(null, null, false, this);
        }
    }

    @Inject
    public OrionFetchFlexPlanInformationUseCaseImpl(@NotNull MAItinerary mAItinerary) {
        Intrinsics.checkNotNullParameter(mAItinerary, "maItinerary");
        this.maItinerary = mAItinerary;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase.OrionFetchFlexPlanInformationUseCase
    @Nullable
    public Object invoke(@NotNull String str, @NotNull String str2, boolean z, @NotNull Continuation<? super Result<MAItinerary.MAEntitlementPlan.MALineEntitlementPlan>> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        Object next;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object plansByFacilityIds$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(plansByFacilityIds$default);
            MAItinerary mAItinerary = this.maItinerary;
            Set of = SetsKt.setOf(MAItinerary.MAItinerarySupportedTypes.FLEX);
            anonymousClass2.L$0 = str;
            anonymousClass2.L$1 = str2;
            anonymousClass2.Z$0 = z;
            anonymousClass2.label = 1;
            plansByFacilityIds$default = MAItinerary.getPlansByFacilityIds$default(mAItinerary, z, of, (t) null, anonymousClass2, 4, (Object) null);
            if (plansByFacilityIds$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass2.L$1;
            str = (String) anonymousClass2.L$0;
            ResultKt.throwOnFailure(plansByFacilityIds$default);
        }
        Result.Success success = (Result) plansByFacilityIds$default;
        if (!(success instanceof Result.Success)) {
            if (success instanceof Result.Failure) {
                return success;
            }
            throw new NoWhenBranchMatchedException();
        }
        MAItinerary.MAPlans mAPlans = (MAItinerary.MAPlans) ((MAItinerary.MAItineraryResponse) success.getData()).getFacilityIdToPlans().get(str);
        if (mAPlans == null) {
            return new Result.Failure(new OrionFlexFacilityIdNotFoundException(str));
        }
        Iterator it = mAPlans.getFlexPlans().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) next).getId(), str2));
        MAItinerary.MAEntitlementPlan.MALineEntitlementPlan mALineEntitlementPlan = (MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) next;
        return mALineEntitlementPlan != null ? new Result.Success(mALineEntitlementPlan) : new Result.Failure(new OrionFlexPlanIdNotFoundException(str2));
    }
}

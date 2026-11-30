package com.disney.wdpro.ma.orion.domain.repositories.guest.usecase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepository;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionDiffPricingSegmentExtensions;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionSegment;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDeciderImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionDiffPricingSegmentExtensions;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;", "guestsRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteRequest;", "request", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteDecision;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getRouteDecision", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/OrionGuestsRepository;", "Lcom/disney/wdpro/analytics/o;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusPurchaseRouteDeciderImpl implements OrionGeniePlusPurchaseRouteDecider, OrionDiffPricingSegmentExtensions {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionGuestsRepository guestsRepository;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.guest.usecase.OrionGeniePlusPurchaseRouteDeciderImpl$getRouteDecision$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDecider$OrionGeniePlusRouteDecision;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.guest.usecase.OrionGeniePlusPurchaseRouteDeciderImpl$getRouteDecision$2", f = "OrionGeniePlusPurchaseRouteDeciderImpl.kt", i = {0, 0, 0}, l = {24}, m = "invokeSuspend", n = {"crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionGeniePlusPurchaseRouteDeciderImpl$getRouteDecision$2$1"}, s = {"L$0", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionGeniePlusPurchaseRouteDeciderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusPurchaseRouteDeciderImpl.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDeciderImpl$getRouteDecision$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,69:1\n27#2,2:70\n29#2,3:83\n774#3:72\n865#3,2:73\n1563#3:75\n1634#3,3:76\n1563#3:79\n1634#3,3:80\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusPurchaseRouteDeciderImpl.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/usecase/OrionGeniePlusPurchaseRouteDeciderImpl$getRouteDecision$2\n*L\n23#1:70,2\n23#1:83,3\n36#1:72\n36#1:73,2\n49#1:75\n49#1:76,3\n58#1:79\n58#1:80,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionGeniePlusPurchaseRouteDecider.OrionGeniePlusRouteDecision>>, Object> {
        final /* synthetic */ OrionGeniePlusPurchaseRouteDecider.OrionGeniePlusRouteRequest $request;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(OrionGeniePlusPurchaseRouteDecider.OrionGeniePlusRouteRequest orionGeniePlusRouteRequest, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = orionGeniePlusRouteRequest;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusPurchaseRouteDeciderImpl.this.new AnonymousClass2(this.$request, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:19:0x0064 A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:6:0x0017, B:17:0x005e, B:19:0x0064, B:20:0x009c, B:22:0x00a2, B:24:0x00b7, B:25:0x00bb, B:27:0x00d1, B:29:0x00ef, B:30:0x00ff, B:32:0x0105, B:33:0x0113, B:34:0x011b, B:43:0x0163, B:35:0x0123, B:37:0x0131, B:38:0x0141, B:40:0x0147, B:41:0x0155, B:42:0x015d, B:45:0x0169, B:47:0x016d, B:48:0x0173, B:49:0x0174, B:50:0x0179), top: B:55:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x00a2 A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:6:0x0017, B:17:0x005e, B:19:0x0064, B:20:0x009c, B:22:0x00a2, B:24:0x00b7, B:25:0x00bb, B:27:0x00d1, B:29:0x00ef, B:30:0x00ff, B:32:0x0105, B:33:0x0113, B:34:0x011b, B:43:0x0163, B:35:0x0123, B:37:0x0131, B:38:0x0141, B:40:0x0147, B:41:0x0155, B:42:0x015d, B:45:0x0169, B:47:0x016d, B:48:0x0173, B:49:0x0174, B:50:0x0179), top: B:55:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x00d1 A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:6:0x0017, B:17:0x005e, B:19:0x0064, B:20:0x009c, B:22:0x00a2, B:24:0x00b7, B:25:0x00bb, B:27:0x00d1, B:29:0x00ef, B:30:0x00ff, B:32:0x0105, B:33:0x0113, B:34:0x011b, B:43:0x0163, B:35:0x0123, B:37:0x0131, B:38:0x0141, B:40:0x0147, B:41:0x0155, B:42:0x015d, B:45:0x0169, B:47:0x016d, B:48:0x0173, B:49:0x0174, B:50:0x0179), top: B:55:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x00ef A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:6:0x0017, B:17:0x005e, B:19:0x0064, B:20:0x009c, B:22:0x00a2, B:24:0x00b7, B:25:0x00bb, B:27:0x00d1, B:29:0x00ef, B:30:0x00ff, B:32:0x0105, B:33:0x0113, B:34:0x011b, B:43:0x0163, B:35:0x0123, B:37:0x0131, B:38:0x0141, B:40:0x0147, B:41:0x0155, B:42:0x015d, B:45:0x0169, B:47:0x016d, B:48:0x0173, B:49:0x0174, B:50:0x0179), top: B:55:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x0105 A[Catch: Exception -> 0x001e, LOOP:1: B:30:0x00ff->B:32:0x0105, LOOP_END, TryCatch #0 {Exception -> 0x001e, blocks: (B:6:0x0017, B:17:0x005e, B:19:0x0064, B:20:0x009c, B:22:0x00a2, B:24:0x00b7, B:25:0x00bb, B:27:0x00d1, B:29:0x00ef, B:30:0x00ff, B:32:0x0105, B:33:0x0113, B:34:0x011b, B:43:0x0163, B:35:0x0123, B:37:0x0131, B:38:0x0141, B:40:0x0147, B:41:0x0155, B:42:0x015d, B:45:0x0169, B:47:0x016d, B:48:0x0173, B:49:0x0174, B:50:0x0179), top: B:55:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x0123 A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:6:0x0017, B:17:0x005e, B:19:0x0064, B:20:0x009c, B:22:0x00a2, B:24:0x00b7, B:25:0x00bb, B:27:0x00d1, B:29:0x00ef, B:30:0x00ff, B:32:0x0105, B:33:0x0113, B:34:0x011b, B:43:0x0163, B:35:0x0123, B:37:0x0131, B:38:0x0141, B:40:0x0147, B:41:0x0155, B:42:0x015d, B:45:0x0169, B:47:0x016d, B:48:0x0173, B:49:0x0174, B:50:0x0179), top: B:55:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x0131 A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:6:0x0017, B:17:0x005e, B:19:0x0064, B:20:0x009c, B:22:0x00a2, B:24:0x00b7, B:25:0x00bb, B:27:0x00d1, B:29:0x00ef, B:30:0x00ff, B:32:0x0105, B:33:0x0113, B:34:0x011b, B:43:0x0163, B:35:0x0123, B:37:0x0131, B:38:0x0141, B:40:0x0147, B:41:0x0155, B:42:0x015d, B:45:0x0169, B:47:0x016d, B:48:0x0173, B:49:0x0174, B:50:0x0179), top: B:55:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x0147 A[Catch: Exception -> 0x001e, LOOP:2: B:38:0x0141->B:40:0x0147, LOOP_END, TryCatch #0 {Exception -> 0x001e, blocks: (B:6:0x0017, B:17:0x005e, B:19:0x0064, B:20:0x009c, B:22:0x00a2, B:24:0x00b7, B:25:0x00bb, B:27:0x00d1, B:29:0x00ef, B:30:0x00ff, B:32:0x0105, B:33:0x0113, B:34:0x011b, B:43:0x0163, B:35:0x0123, B:37:0x0131, B:38:0x0141, B:40:0x0147, B:41:0x0155, B:42:0x015d, B:45:0x0169, B:47:0x016d, B:48:0x0173, B:49:0x0174, B:50:0x0179), top: B:55:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:45:0x0169 A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:6:0x0017, B:17:0x005e, B:19:0x0064, B:20:0x009c, B:22:0x00a2, B:24:0x00b7, B:25:0x00bb, B:27:0x00d1, B:29:0x00ef, B:30:0x00ff, B:32:0x0105, B:33:0x0113, B:34:0x011b, B:43:0x0163, B:35:0x0123, B:37:0x0131, B:38:0x0141, B:40:0x0147, B:41:0x0155, B:42:0x015d, B:45:0x0169, B:47:0x016d, B:48:0x0173, B:49:0x0174, B:50:0x0179), top: B:55:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x016d A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:6:0x0017, B:17:0x005e, B:19:0x0064, B:20:0x009c, B:22:0x00a2, B:24:0x00b7, B:25:0x00bb, B:27:0x00d1, B:29:0x00ef, B:30:0x00ff, B:32:0x0105, B:33:0x0113, B:34:0x011b, B:43:0x0163, B:35:0x0123, B:37:0x0131, B:38:0x0141, B:40:0x0147, B:41:0x0155, B:42:0x015d, B:45:0x0169, B:47:0x016d, B:48:0x0173, B:49:0x0174, B:50:0x0179), top: B:55:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0174 A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:6:0x0017, B:17:0x005e, B:19:0x0064, B:20:0x009c, B:22:0x00a2, B:24:0x00b7, B:25:0x00bb, B:27:0x00d1, B:29:0x00ef, B:30:0x00ff, B:32:0x0105, B:33:0x0113, B:34:0x011b, B:43:0x0163, B:35:0x0123, B:37:0x0131, B:38:0x0141, B:40:0x0147, B:41:0x0155, B:42:0x015d, B:45:0x0169, B:47:0x016d, B:48:0x0173, B:49:0x0174, B:50:0x0179), top: B:55:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x00b7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:61:0x009c A[SYNTHETIC] */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            OrionGeniePlusPurchaseRouteDecider.OrionGeniePlusRouteRequest orionGeniePlusRouteRequest;
            o oVar;
            Object guests$default;
            OrionGeniePlusPurchaseRouteDeciderImpl orionGeniePlusPurchaseRouteDeciderImpl;
            Result.Success success;
            Set set;
            Set set2;
            ArrayList arrayList;
            String primaryGuestId;
            List<OrionSegment> listFilterBy;
            List<OrionSegment> segments;
            Object noOnboardedGuestsDecision;
            ArrayList arrayList2;
            Iterator it;
            Set setIntersect;
            List<OrionSegment> segments2;
            ArrayList arrayList3;
            Iterator it2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                OrionGeniePlusPurchaseRouteDecider.OrionGeniePlusRouteRequest orionGeniePlusRouteRequest2 = (OrionGeniePlusPurchaseRouteDecider.OrionGeniePlusRouteRequest) this.L$2;
                orionGeniePlusPurchaseRouteDeciderImpl = (OrionGeniePlusPurchaseRouteDeciderImpl) this.L$1;
                oVar = (o) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    orionGeniePlusRouteRequest = orionGeniePlusRouteRequest2;
                    guests$default = obj;
                    success = (Result) guests$default;
                    if (success instanceof Result.Success) {
                        if (success instanceof Result.Failure) {
                            throw ((Result.Failure) success).getException();
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    set = CollectionsKt.toSet(((OrionGuests) success.getData()).getEligibleGuests());
                    set2 = CollectionsKt.toSet(((OrionGuests) success.getData()).getIneligibleGuests());
                    Set setPlus = SetsKt.plus(set, set2);
                    arrayList = new ArrayList();
                    for (Object obj2 : setPlus) {
                        if (orionGeniePlusRouteRequest.getOnboardedIds().contains(((OrionGuestModel) obj2).getGuestId())) {
                            arrayList.add(obj2);
                        }
                    }
                    primaryGuestId = ((OrionGuests) success.getData()).getPrimaryGuestId();
                    listFilterBy = null;
                    if (arrayList.isEmpty()) {
                        segments = ((OrionGuests) success.getData()).getSegments();
                        if (segments != null) {
                            Set set3 = set;
                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set3, 10));
                            it = set3.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(((OrionGuestModel) it.next()).getGuestId());
                            }
                            listFilterBy = orionGeniePlusPurchaseRouteDeciderImpl.filterBy(segments, CollectionsKt.toSet(arrayList2));
                        }
                        noOnboardedGuestsDecision = new OrionGeniePlusPurchaseRouteDecider.OrionGeniePlusRouteDecision.NoOnboardedGuestsDecision(primaryGuestId, set, set2, listFilterBy);
                    } else {
                        setIntersect = CollectionsKt.intersect(arrayList, set);
                        Set setIntersect2 = CollectionsKt.intersect(arrayList, set2);
                        List<String> needsGeniePlusIds = orionGeniePlusRouteRequest.getNeedsGeniePlusIds();
                        segments2 = ((OrionGuests) success.getData()).getSegments();
                        if (segments2 != null) {
                            Set set4 = setIntersect;
                            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set4, 10));
                            it2 = set4.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(((OrionGuestModel) it2.next()).getGuestId());
                            }
                            listFilterBy = orionGeniePlusPurchaseRouteDeciderImpl.filterBy(segments2, CollectionsKt.toSet(arrayList3));
                        }
                        noOnboardedGuestsDecision = new OrionGeniePlusPurchaseRouteDecider.OrionGeniePlusRouteDecision.OnboardedGuestsDecision(primaryGuestId, setIntersect, setIntersect2, needsGeniePlusIds, listFilterBy);
                    }
                    return new Result.Success(noOnboardedGuestsDecision);
                } catch (Exception e) {
                    e = e;
                    oVar.recordHandledException(e);
                    return new Result.Failure(e);
                }
            }
            ResultKt.throwOnFailure(obj);
            o oVar2 = OrionGeniePlusPurchaseRouteDeciderImpl.this.crashHelper;
            OrionGeniePlusPurchaseRouteDeciderImpl orionGeniePlusPurchaseRouteDeciderImpl2 = OrionGeniePlusPurchaseRouteDeciderImpl.this;
            orionGeniePlusRouteRequest = this.$request;
            try {
                OrionGuestsRepository orionGuestsRepository = orionGeniePlusPurchaseRouteDeciderImpl2.guestsRepository;
                OrionProductType productType = orionGeniePlusRouteRequest.getProductType();
                this.L$0 = oVar2;
                this.L$1 = orionGeniePlusPurchaseRouteDeciderImpl2;
                this.L$2 = orionGeniePlusRouteRequest;
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 1;
                guests$default = OrionGuestsRepository.getGuests$default(orionGuestsRepository, null, null, productType, null, false, false, null, this, 112, null);
                if (guests$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                orionGeniePlusPurchaseRouteDeciderImpl = orionGeniePlusPurchaseRouteDeciderImpl2;
                success = (Result) guests$default;
                if (success instanceof Result.Success) {
                    if (success instanceof Result.Failure) {
                        throw ((Result.Failure) success).getException();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                set = CollectionsKt.toSet(((OrionGuests) success.getData()).getEligibleGuests());
                set2 = CollectionsKt.toSet(((OrionGuests) success.getData()).getIneligibleGuests());
                Set setPlus2 = SetsKt.plus(set, set2);
                arrayList = new ArrayList();
                while (r5.hasNext()) {
                    if (orionGeniePlusRouteRequest.getOnboardedIds().contains(((OrionGuestModel) obj2).getGuestId())) {
                        arrayList.add(obj2);
                    }
                }
                primaryGuestId = ((OrionGuests) success.getData()).getPrimaryGuestId();
                listFilterBy = null;
                if (arrayList.isEmpty()) {
                    setIntersect = CollectionsKt.intersect(arrayList, set);
                    Set setIntersect3 = CollectionsKt.intersect(arrayList, set2);
                    List<String> needsGeniePlusIds2 = orionGeniePlusRouteRequest.getNeedsGeniePlusIds();
                    segments2 = ((OrionGuests) success.getData()).getSegments();
                    if (segments2 != null) {
                        Set set5 = setIntersect;
                        arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set5, 10));
                        it2 = set5.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(((OrionGuestModel) it2.next()).getGuestId());
                        }
                        listFilterBy = orionGeniePlusPurchaseRouteDeciderImpl.filterBy(segments2, CollectionsKt.toSet(arrayList3));
                    }
                    noOnboardedGuestsDecision = new OrionGeniePlusPurchaseRouteDecider.OrionGeniePlusRouteDecision.OnboardedGuestsDecision(primaryGuestId, setIntersect, setIntersect3, needsGeniePlusIds2, listFilterBy);
                } else {
                    segments = ((OrionGuests) success.getData()).getSegments();
                    if (segments != null) {
                        Set set6 = set;
                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set6, 10));
                        it = set6.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((OrionGuestModel) it.next()).getGuestId());
                        }
                        listFilterBy = orionGeniePlusPurchaseRouteDeciderImpl.filterBy(segments, CollectionsKt.toSet(arrayList2));
                    }
                    noOnboardedGuestsDecision = new OrionGeniePlusPurchaseRouteDecider.OrionGeniePlusRouteDecision.NoOnboardedGuestsDecision(primaryGuestId, set, set2, listFilterBy);
                }
                return new Result.Success(noOnboardedGuestsDecision);
            } catch (Exception e2) {
                e = e2;
                oVar = oVar2;
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends OrionGeniePlusPurchaseRouteDecider.OrionGeniePlusRouteDecision>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionGeniePlusPurchaseRouteDeciderImpl(@NotNull OrionGuestsRepository orionGuestsRepository, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(orionGuestsRepository, "guestsRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.guestsRepository = orionGuestsRepository;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionDiffPricingSegmentExtensions
    @NotNull
    public /* bridge */ List<OrionSegment> filterBy(@NotNull List<OrionSegment> list, @NotNull Set<String> set) {
        return super.filterBy(list, set);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.guest.usecase.OrionGeniePlusPurchaseRouteDecider
    @Nullable
    public Object getRouteDecision(@NotNull OrionGeniePlusPurchaseRouteDecider.OrionGeniePlusRouteRequest orionGeniePlusRouteRequest, @NotNull Continuation<? super Result<? extends OrionGeniePlusPurchaseRouteDecider.OrionGeniePlusRouteDecision>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(orionGeniePlusRouteRequest, null), continuation);
    }
}

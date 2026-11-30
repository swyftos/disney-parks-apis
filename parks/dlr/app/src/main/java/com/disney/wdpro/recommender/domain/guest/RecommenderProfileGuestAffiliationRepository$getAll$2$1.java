package com.disney.wdpro.recommender.domain.guest;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.service.model.Affiliations;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.guest.RecommenderProfileGuestAffiliationRepository$getAll$2$1", f = "RecommenderGuestAffiliationRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
@SourceDebugExtension({"SMAP\nRecommenderGuestAffiliationRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGuestAffiliationRepository.kt\ncom/disney/wdpro/recommender/domain/guest/RecommenderProfileGuestAffiliationRepository$getAll$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,45:1\n1563#2:46\n1634#2,3:47\n774#2:50\n865#2,2:51\n*S KotlinDebug\n*F\n+ 1 RecommenderGuestAffiliationRepository.kt\ncom/disney/wdpro/recommender/domain/guest/RecommenderProfileGuestAffiliationRepository$getAll$2$1\n*L\n27#1:46\n27#1:47,3\n27#1:50\n27#1:51,2\n*E\n"})
final class RecommenderProfileGuestAffiliationRepository$getAll$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends String>>, Object> {
    final /* synthetic */ String $swid;
    int label;
    final /* synthetic */ RecommenderProfileGuestAffiliationRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderProfileGuestAffiliationRepository$getAll$2$1(String str, RecommenderProfileGuestAffiliationRepository recommenderProfileGuestAffiliationRepository, Continuation<? super RecommenderProfileGuestAffiliationRepository$getAll$2$1> continuation) {
        super(2, continuation);
        this.$swid = str;
        this.this$0 = recommenderProfileGuestAffiliationRepository;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderProfileGuestAffiliationRepository$getAll$2$1(this.$swid, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$swid == null) {
            return CollectionsKt.mutableListOf(new String[]{RecommenderConstants.DEFAULT_AFFILIATION_ID});
        }
        EnumSet affiliations = this.this$0.profileManager.getAffiliations(this.$swid);
        if (affiliations.isEmpty()) {
            return CollectionsKt.listOf(RecommenderConstants.DEFAULT_AFFILIATION_ID);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(affiliations, 10));
        Iterator it = affiliations.iterator();
        while (it.hasNext()) {
            arrayList.add(((Affiliations.Affiliation.AffiliationType) it.next()).name());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (RecommenderProfileGuestAffiliationRepository.allowedAffiliations.contains((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        List mutableList = CollectionsKt.toMutableList(arrayList2);
        if (!mutableList.contains(RecommenderConstants.DEFAULT_AFFILIATION_ID)) {
            mutableList.add(0, RecommenderConstants.DEFAULT_AFFILIATION_ID);
        }
        return mutableList;
    }

    public final Object invoke(p0 p0Var, Continuation<? super List<String>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}

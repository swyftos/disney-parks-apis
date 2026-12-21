package com.go.disney.disneycruise.athome.utils;

import com.disney.messaging.mobile.android.lib.model.list.BuList;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.messaging.model.SubscriptionList;
import com.google.common.base.Throwables;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: UMUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0014\u0010\r\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0016\u0010\u000e\u001a\u0004\u0018\u00010\f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u001f\u0010\u000f\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0012¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016J\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018J\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/UMUtils;", "", "<init>", "()V", UMUtils.RECOMMENDATIONS_AND_OFFERS_LIST, "", "UM_DEFAULT_LIMIT", "", "isRecommendationsAndOffersEnabled", "", "subscriptionLists", "", "Lcom/go/disney/disneycruise/athome/messaging/model/SubscriptionList;", "isRecommendationsAndOffersSubscribed", "getRecommendationsAndOffersList", "unwrapResult", "T", "future", "Ljava/util/concurrent/Future;", "(Ljava/util/concurrent/Future;)Ljava/lang/Object;", "buListToSubscriptionList", "buList", "Lcom/disney/messaging/mobile/android/lib/model/list/BuList;", "buListsToSubscriptionLists", "", "buLists", "buListsToExternalIdLists", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nUMUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UMUtils.kt\ncom/go/disney/disneycruise/athome/utils/UMUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1557#2:101\n1628#2,3:102\n1611#2,9:105\n1863#2:114\n1864#2:116\n1620#2:117\n1#3:115\n*S KotlinDebug\n*F\n+ 1 UMUtils.kt\ncom/go/disney/disneycruise/athome/utils/UMUtils\n*L\n93#1:101\n93#1:102,3\n97#1:105,9\n97#1:114\n97#1:116\n97#1:117\n97#1:115\n*E\n"})
public final class UMUtils {
    public static final int $stable = 0;
    public static final UMUtils INSTANCE = new UMUtils();
    public static final String RECOMMENDATIONS_AND_OFFERS_LIST = "RECOMMENDATIONS_AND_OFFERS_LIST";
    public static final int UM_DEFAULT_LIMIT = 1000;

    private UMUtils() {
    }

    public final boolean isRecommendationsAndOffersEnabled(Collection<SubscriptionList> subscriptionLists) {
        Intrinsics.checkNotNullParameter(subscriptionLists, "subscriptionLists");
        boolean isEnabled = false;
        for (SubscriptionList subscriptionList : subscriptionLists) {
            if (Intrinsics.areEqual(subscriptionList.getId(), RECOMMENDATIONS_AND_OFFERS_LIST)) {
                isEnabled = subscriptionList.getIsEnabled();
            }
        }
        return isEnabled;
    }

    public final boolean isRecommendationsAndOffersSubscribed(Collection<SubscriptionList> subscriptionLists) {
        Intrinsics.checkNotNullParameter(subscriptionLists, "subscriptionLists");
        Iterator<SubscriptionList> it = subscriptionLists.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getId(), RECOMMENDATIONS_AND_OFFERS_LIST)) {
                z = true;
            }
        }
        return z;
    }

    public final SubscriptionList getRecommendationsAndOffersList(Collection<SubscriptionList> subscriptionLists) {
        Intrinsics.checkNotNullParameter(subscriptionLists, "subscriptionLists");
        SubscriptionList subscriptionList = null;
        for (SubscriptionList subscriptionList2 : subscriptionLists) {
            if (Intrinsics.areEqual(subscriptionList2.getId(), RECOMMENDATIONS_AND_OFFERS_LIST)) {
                subscriptionList = subscriptionList2;
            }
        }
        return subscriptionList;
    }

    public final <T> T unwrapResult(Future<T> future) throws Exception {
        Intrinsics.checkNotNullParameter(future, "future");
        try {
            return future.get();
        } catch (Exception e) {
            if ((e instanceof InterruptedException) || (e instanceof ExecutionException)) {
                Throwable cause = e.getCause();
                Throwables.propagateIfPossible(cause, Exception.class);
                throw new RuntimeException(cause);
            }
            throw e;
        }
    }

    public final SubscriptionList buListToSubscriptionList(BuList buList) {
        Intrinsics.checkNotNullParameter(buList, "buList");
        Map buProperties = buList.getBuProperties();
        SubscriptionList.Builder builder = new SubscriptionList.Builder(buList.getExternalId(), buList.getName(), buList.getType(), buList.getDescription());
        if (buProperties != null) {
            for (Map.Entry entry : buProperties.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(str2);
                builder.withProperty(str, str2);
            }
        }
        builder.enabled(buList.isEnabled());
        return builder.build();
    }

    public final List<SubscriptionList> buListsToSubscriptionLists(List<? extends BuList> buLists) {
        Intrinsics.checkNotNullParameter(buLists, "buLists");
        List<? extends BuList> list = buLists;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.buListToSubscriptionList((BuList) it.next()));
        }
        return arrayList;
    }

    public final List<String> buListsToExternalIdLists(List<? extends BuList> buLists) {
        Intrinsics.checkNotNullParameter(buLists, "buLists");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = buLists.iterator();
        while (it.hasNext()) {
            String externalId = ((BuList) it.next()).getExternalId();
            if (externalId != null) {
                arrayList.add(externalId);
            }
        }
        return arrayList;
    }
}

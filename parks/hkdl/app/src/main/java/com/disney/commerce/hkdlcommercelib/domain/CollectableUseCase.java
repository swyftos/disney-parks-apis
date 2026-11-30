package com.disney.commerce.hkdlcommercelib.domain;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.data.repository.CollectableRepository;
import com.disney.commerce.hkdlcommercelib.domain.entity.CollectableConfig;
import com.disney.commerce.hkdlcommercelib.domain.entity.CollectableSection;
import com.disney.commerce.hkdlcommercelib.features.collectable.model.CollectableItem;
import com.disney.commerce.hkdlcommercelib.features.collectable.model.CollectableListItem;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.hkdlprofile.apiHelper.HKDLCollectableAPIInterface;
import com.disney.hkdlprofile.model.Collectable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010\u0011J(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000eJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000eH\u0086@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase;", C4Constants.LogDomain.DEFAULT, "applicationContext", "Landroid/content/Context;", "collectableRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/CollectableRepository;", "hkdlProfileConfiguration", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "<init>", "(Landroid/content/Context;Lcom/disney/commerce/hkdlcommercelib/data/repository/CollectableRepository;Lcom/disney/hkdlprofile/HKDLProfileConfiguration;)V", "getCollectableConfig", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/CollectableConfig;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCollectableList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "context", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapListWithUserCollectables", "list", "collectables", "Lcom/disney/hkdlprofile/model/Collectable;", "fetchUserCollectables", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCollectableUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectableUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1563#2:124\n1634#2,2:125\n1563#2:127\n1634#2,3:128\n774#2:131\n865#2,2:132\n1056#2:134\n1636#2:135\n774#2:136\n865#2,2:137\n1056#2:139\n1878#2,3:140\n1563#2:143\n1634#2,2:144\n1563#2:146\n1634#2,2:147\n1636#2:150\n1636#2:151\n1#3:149\n*S KotlinDebug\n*F\n+ 1 CollectableUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase\n*L\n35#1:124\n35#1:125,2\n48#1:127\n48#1:128,3\n59#1:131\n59#1:132,2\n60#1:134\n35#1:135\n64#1:136\n64#1:137,2\n65#1:139\n67#1:140,3\n77#1:143\n77#1:144,2\n79#1:146\n79#1:147,2\n79#1:150\n77#1:151\n*E\n"})
public final class CollectableUseCase {
    private static final String publicScope = "public";
    private final Context applicationContext;
    private final CollectableRepository collectableRepository;
    private final HKDLProfileConfiguration hkdlProfileConfiguration;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.CollectableUseCase$getCollectableList$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.CollectableUseCase", f = "CollectableUseCase.kt", i = {0}, l = {C4Constants.LiteCoreError.UNUSED}, m = "getCollectableList", n = {"context"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CollectableUseCase.this.getCollectableList(null, this);
        }
    }

    @Inject
    public CollectableUseCase(Context context, CollectableRepository collectableRepository, HKDLProfileConfiguration hKDLProfileConfiguration) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(collectableRepository, "collectableRepository");
        Intrinsics.checkNotNullParameter(hKDLProfileConfiguration, "hkdlProfileConfiguration");
        this.applicationContext = context;
        this.collectableRepository = collectableRepository;
        this.hkdlProfileConfiguration = hKDLProfileConfiguration;
    }

    public final Object fetchUserCollectables(Continuation<? super List<Collectable>> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        this.hkdlProfileConfiguration.getHkdllProfileServiceProvider().getCollectables(this.applicationContext, new HKDLCollectableAPIInterface() { // from class: com.disney.commerce.hkdlcommercelib.domain.CollectableUseCase$fetchUserCollectables$2$1
            public void onFailure(String message) {
                Continuation<List<Collectable>> continuation2 = safeContinuation;
                Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(new GenericError(null, null, null, null, 15, null))));
            }

            public void onSuccess(List<Collectable> collectables) {
                Intrinsics.checkNotNullParameter(collectables, "collectables");
                safeContinuation.resumeWith(Result.constructor-impl(collectables));
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final Object getCollectableConfig(Continuation<? super CollectableConfig> continuation) {
        return this.collectableRepository.getCollectableConfig(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object getCollectableList(Context context, Continuation<? super List<CollectableListItem>> continuation) {
        AnonymousClass1 anonymousClass1;
        Context context2;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = context;
            anonymousClass1.label = 1;
            Object collectableConfig = getCollectableConfig(anonymousClass1);
            if (collectableConfig == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = collectableConfig;
            context2 = context;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context2 = (Context) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        List<CollectableSection> sections = ((CollectableConfig) obj).getSections();
        int i3 = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sections, 10));
        for (CollectableSection collectableSection : sections) {
            String strLocalize = ViewKt.localize(context2, collectableSection.getTitle());
            String cardImageUrl = collectableSection.getCardImageUrl();
            String detailImageUrl = collectableSection.getDetailImageUrl();
            String strLocalize2 = ViewKt.localize(context2, collectableSection.getDescription());
            int displayOrder = collectableSection.getDisplayOrder();
            boolean zIsVisible = collectableSection.isVisible();
            boolean zIsAvailable = collectableSection.isAvailable();
            String scope = collectableSection.getScope();
            String actionLink = collectableSection.getActionLink();
            boolean requestLogin = collectableSection.getRequestLogin();
            List<com.disney.commerce.hkdlcommercelib.domain.entity.Collectable> collectables = collectableSection.getCollectables();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectables, i3));
            for (com.disney.commerce.hkdlcommercelib.domain.entity.Collectable collectable : collectables) {
                arrayList2.add(new CollectableItem(collectable.getCollectableId(), collectable.getImageUrl(), collectable.getDisplayOrder(), collectable.isVisible(), collectable.isAvailable(), collectable.getScope(), null, false, 128, null));
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                CollectableItem collectableItem = (CollectableItem) obj2;
                if (collectableItem.isVisible() && collectableItem.isAvailable() && Intrinsics.areEqual(collectableItem.getScope(), publicScope)) {
                    arrayList3.add(obj2);
                }
            }
            arrayList.add(new CollectableListItem(strLocalize, cardImageUrl, detailImageUrl, strLocalize2, displayOrder, zIsVisible, zIsAvailable, scope, actionLink, requestLogin, 3, CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.CollectableUseCase$getCollectableList$lambda$0$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((CollectableItem) t).getDisplayOrder()), Integer.valueOf(((CollectableItem) t2).getDisplayOrder()));
                }
            }), 0, null, false, ViewKt.localize(context2, "collectible_detail.action_button.text"), 0, 94208, null));
            i3 = 10;
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            CollectableListItem collectableListItem = (CollectableListItem) obj3;
            if (collectableListItem.isVisible() && collectableListItem.isAvailable() && Intrinsics.areEqual(collectableListItem.getScope(), publicScope)) {
                arrayList4.add(obj3);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.CollectableUseCase$getCollectableList$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((CollectableListItem) t).getDisplayOrder()), Integer.valueOf(((CollectableListItem) t2).getDisplayOrder()));
            }
        });
        int i4 = 0;
        for (Object obj4 : listSortedWith) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((CollectableListItem) obj4).setIndex(i4);
            i4 = i5;
        }
        return listSortedWith;
    }

    public final List<CollectableListItem> mapListWithUserCollectables(List<CollectableListItem> list, List<Collectable> collectables) {
        boolean z;
        Object next;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(collectables, "collectables");
        List<CollectableListItem> list2 = list;
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (CollectableListItem collectableListItem : list2) {
            List<CollectableItem> collectables2 = collectableListItem.getCollectables();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectables2, i));
            Iterator<T> it = collectables2.iterator();
            double d = 0.0d;
            while (true) {
                z = false;
                if (!it.hasNext()) {
                    break;
                }
                CollectableItem collectableItem = (CollectableItem) it.next();
                Iterator<T> it2 = collectables.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((Collectable) next).getCollectableId(), collectableItem.getCollectableId()));
                Collectable collectable = (Collectable) next;
                if (collectable != null) {
                    d += (double) 1;
                }
                arrayList2.add(new CollectableItem(collectableItem.getCollectableId(), collectableItem.getImageUrl(), collectableItem.getDisplayOrder(), collectableItem.isVisible(), collectableItem.isAvailable(), collectableItem.getScope(), collectable != null ? collectable.getCreatedDateTime() : null, collectable != null));
            }
            final Comparator comparator = new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.CollectableUseCase$mapListWithUserCollectables$lambda$0$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Boolean.valueOf(((CollectableItem) t2).isAchieved()), Boolean.valueOf(((CollectableItem) t).isAchieved()));
                }
            };
            collectableListItem.setCollectables(CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.CollectableUseCase$mapListWithUserCollectables$lambda$0$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((CollectableItem) t).getDisplayOrder()), Integer.valueOf(((CollectableItem) t2).getDisplayOrder()));
                }
            }));
            double size = d / ((double) collectableListItem.getCollectables().size());
            int iFloor = (int) Math.floor(((double) 100) * size);
            collectableListItem.setAchieved((int) d);
            collectableListItem.setPercentage(iFloor + "%");
            if (size == 1.0d) {
                z = true;
            }
            collectableListItem.setFinished(z);
            arrayList.add(collectableListItem);
            i = 10;
        }
        return arrayList;
    }
}

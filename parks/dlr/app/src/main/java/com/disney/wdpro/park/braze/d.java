package com.disney.wdpro.park.braze;

import android.location.Location;
import com.braze.BrazeUser;
import com.braze.IBraze;
import com.braze.models.cards.Card;
import com.braze.models.outgoing.BrazeProperties;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceConstants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 <2\u00020\u0001:\u0001-B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0016¢\u0006\u0004\b#\u0010\"J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000fH\u0016¢\u0006\u0004\b(\u0010)J!\u0010-\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105R2\u00108\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000406j\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004`78\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/disney/wdpro/park/braze/d;", "Lcom/disney/wdpro/park/braze/c;", "Lcom/braze/IBraze;", "iBraze", "", "shouldGetContentCardIds", "<init>", "(Lcom/braze/IBraze;Z)V", "", "", "feedTypes", "", "i", "([Ljava/lang/String;)Ljava/util/List;", ExperienceConstants.SWID, "", "changeUser", "(Ljava/lang/String;)V", "Landroid/location/Location;", "location", "isRequestImmediateDataFlush", "h", "(Landroid/location/Location;Z)V", "key", "value", "e", "(Ljava/lang/String;Z)V", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/ref_unify_messaging/model/c;", "subscriptionLists", "d", "(Ljava/util/List;)V", "c", "()Ljava/util/List;", "f", "data", "Lcom/braze/models/cards/Card;", "deserializeContentCard", "(Ljava/lang/String;)Lcom/braze/models/cards/Card;", "g", "()V", "customEventName", "Lcom/braze/models/outgoing/BrazeProperties;", "properties", "a", "(Ljava/lang/String;Lcom/braze/models/outgoing/BrazeProperties;)V", "", "getContentCardUnviewedCount", "()I", "Lcom/braze/IBraze;", "getIBraze", "()Lcom/braze/IBraze;", "Z", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "previousSubscriptionList", "Ljava/util/HashMap;", "previousSwid", "Ljava/lang/String;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBrazeHelperImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrazeHelperImpl.kt\ncom/disney/wdpro/park/braze/BrazeHelperImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,105:1\n1869#2,2:106\n774#2:108\n865#2,2:109\n*S KotlinDebug\n*F\n+ 1 BrazeHelperImpl.kt\ncom/disney/wdpro/park/braze/BrazeHelperImpl\n*L\n54#1:106,2\n84#1:108\n84#1:109,2\n*E\n"})
public class d implements c {

    @NotNull
    public static final String DASHBOARD_MEDIA_CONTENT_ID = "dashboardMediaContentId";

    @NotNull
    public static final String SEGMENTATION_ID = "segmentationId";

    @NotNull
    private final IBraze iBraze;

    @NotNull
    private HashMap<String, Boolean> previousSubscriptionList;

    @NotNull
    private String previousSwid;
    private final boolean shouldGetContentCardIds;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 BrazeHelperImpl.kt\ncom/disney/wdpro/park/braze/BrazeHelperImpl\n*L\n1#1,328:1\n86#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((Card) t2).getCreated()), Long.valueOf(((Card) t).getCreated()));
        }
    }

    public d(@NotNull IBraze iBraze, boolean z) {
        Intrinsics.checkNotNullParameter(iBraze, "iBraze");
        this.iBraze = iBraze;
        this.shouldGetContentCardIds = z;
        this.previousSubscriptionList = new HashMap<>();
        this.previousSwid = "";
    }

    private final List<String> i(String... feedTypes) {
        if (!this.shouldGetContentCardIds) {
            return CollectionsKt.emptyList();
        }
        HashSet hashSet = new HashSet();
        List cachedContentCards = this.iBraze.getCachedContentCards();
        if (cachedContentCards != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : cachedContentCards) {
                Card card = (Card) obj;
                String str = (String) card.getExtras().get("feed-type");
                boolean z = false;
                if ((str != null ? new Regex(ArraysKt.joinToString$default(feedTypes, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).matches(str) : false) && !card.isExpired()) {
                    z = true;
                }
                if (z) {
                    arrayList.add(obj);
                }
            }
            List<Card> listSortedWith = CollectionsKt.sortedWith(arrayList, new b());
            if (listSortedWith != null) {
                for (Card card2 : listSortedWith) {
                    String str2 = (String) card2.getExtras().get(SEGMENTATION_ID);
                    if (str2 != null) {
                        hashSet.add(str2);
                    } else {
                        String str3 = (String) card2.getExtras().get(DASHBOARD_MEDIA_CONTENT_ID);
                        if (str3 != null) {
                            hashSet.add(str3);
                        }
                    }
                }
                List<String> list = CollectionsKt.toList(hashSet);
                if (list != null) {
                    return list;
                }
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.disney.wdpro.park.braze.c
    public void a(@NotNull String customEventName, @Nullable BrazeProperties properties) {
        Intrinsics.checkNotNullParameter(customEventName, "customEventName");
        this.iBraze.logCustomEvent(customEventName, properties);
    }

    @Override // com.disney.wdpro.park.braze.c
    public void b(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        BrazeUser currentUser = this.iBraze.getCurrentUser();
        if (currentUser != null) {
            currentUser.setCustomUserAttribute(key, value);
        }
    }

    @Override // com.disney.wdpro.park.braze.c
    @NotNull
    public List<String> c() {
        return i("video", "doubleCard", "dashboard");
    }

    @Override // com.disney.wdpro.park.braze.c
    public void changeUser(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, ExperienceConstants.SWID);
        this.iBraze.changeUser(swid);
    }

    public void d(@NotNull List<com.disney.wdpro.ref_unify_messaging.model.c> subscriptionLists) {
        String userId;
        Intrinsics.checkNotNullParameter(subscriptionLists, "subscriptionLists");
        String str = this.previousSwid;
        BrazeUser currentUser = this.iBraze.getCurrentUser();
        boolean zAreEqual = Intrinsics.areEqual(str, currentUser != null ? currentUser.getUserId() : null);
        BrazeUser currentUser2 = this.iBraze.getCurrentUser();
        if (currentUser2 == null || (userId = currentUser2.getUserId()) == null) {
            userId = "";
        }
        this.previousSwid = userId;
        for (com.disney.wdpro.ref_unify_messaging.model.c cVar : subscriptionLists) {
            if (!zAreEqual || !Intrinsics.areEqual(Boolean.valueOf(cVar.b()), this.previousSubscriptionList.get(cVar.a()))) {
                this.previousSubscriptionList.put(cVar.a(), Boolean.valueOf(cVar.b()));
                e(cVar.a(), cVar.b());
                cVar.a();
                cVar.b();
            }
        }
    }

    @Override // com.disney.wdpro.park.braze.c
    @Nullable
    public Card deserializeContentCard(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.iBraze.deserializeContentCard(data);
    }

    @Override // com.disney.wdpro.park.braze.c
    public void e(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        BrazeUser currentUser = this.iBraze.getCurrentUser();
        if (currentUser != null) {
            currentUser.setCustomUserAttribute(key, value);
        }
    }

    @Override // com.disney.wdpro.park.braze.c
    @NotNull
    public List<String> f() {
        return i("hub");
    }

    @Override // com.disney.wdpro.park.braze.c
    public void g() {
        this.iBraze.requestContentCardsRefresh();
    }

    @Override // com.disney.wdpro.park.braze.c
    public int getContentCardUnviewedCount() {
        return this.iBraze.getContentCardUnviewedCount();
    }

    @Override // com.disney.wdpro.park.braze.c
    public void h(@NotNull Location location, boolean isRequestImmediateDataFlush) {
        Intrinsics.checkNotNullParameter(location, "location");
        BrazeUser currentUser = this.iBraze.getCurrentUser();
        if (currentUser != null) {
            BrazeUser.setLastKnownLocation$default(currentUser, location.getLatitude(), location.getLongitude(), Double.valueOf(location.getAltitude()), Double.valueOf(location.getAccuracy()), (Double) null, 16, (Object) null);
        }
        if (isRequestImmediateDataFlush) {
            this.iBraze.requestImmediateDataFlush();
        }
    }
}

package com.disney.wdpro.ma.detail.ui.cancel.choose_party.itinerary;

import androidx.lifecycle.d0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import com.disney.wdpro.itinerary_cache.domain.interactor.InsertItineraryItemsInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.SoftDeleteItineraryItemInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.InsertItineraryItemsTransaction;
import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.SoftDeleteItineraryItemTransaction;
import com.disney.wdpro.itinerary_cache.domain.model.InsertItineraryItemsEvent;
import com.disney.wdpro.itinerary_cache.domain.model.SoftDeleteItineraryItemEvent;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u00012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\n \f*\u0004\u0018\u00010\u00110\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\n \f*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\"\u0010!J#\u0010%\u001a\u00020\u001d2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u000bH\u0007¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u0011H\u0007¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010/R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00100R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00101¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/itinerary/ItineraryCacheHelper;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/SoftDeleteItineraryItemInteractor;", "softDeleteItineraryItemInteractor", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/InsertItineraryItemsInteractor;", "insertItineraryItemsInteractor", "<init>", "(Lcom/disney/wdpro/itinerary_cache/domain/interactor/SoftDeleteItineraryItemInteractor;Lcom/disney/wdpro/itinerary_cache/domain/interactor/InsertItineraryItemsInteractor;)V", "", "", "entitlementIds", "Lcom/disney/wdpro/itinerary_cache/domain/model/SoftDeleteItineraryItemEvent;", "kotlin.jvm.PlatformType", "deleteItineraryItems", "(Ljava/util/List;)Lcom/disney/wdpro/itinerary_cache/domain/model/SoftDeleteItineraryItemEvent;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "itineraryItems", "Lcom/disney/wdpro/itinerary_cache/domain/model/InsertItineraryItemsEvent;", "insertItineraryItems", "(Ljava/util/List;)Lcom/disney/wdpro/itinerary_cache/domain/model/InsertItineraryItemsEvent;", "entitlementId", "getItineraryItem", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "Landroidx/lifecycle/u;", "lifecycle", "Lcom/squareup/otto/Bus;", "bus", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/itinerary/ItineraryCacheHelper$Callback;", "callback", "", "init", "(Landroidx/lifecycle/u;Lcom/squareup/otto/Bus;Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/itinerary/ItineraryCacheHelper$Callback;)V", "onResume", "()V", "onPause", "", "isInsertingItineraryItems", "removeItineraryItemsForSelectedParty", "(Ljava/util/List;Z)V", "event", "onSoftDeleteItineraryItems", "(Lcom/disney/wdpro/itinerary_cache/domain/model/SoftDeleteItineraryItemEvent;)V", "onInsertItineraryItems", "(Lcom/disney/wdpro/itinerary_cache/domain/model/InsertItineraryItemsEvent;)V", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/SoftDeleteItineraryItemInteractor;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/InsertItineraryItemsInteractor;", "Lcom/squareup/otto/Bus;", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/itinerary/ItineraryCacheHelper$Callback;", "Z", "Ljava/util/List;", "Callback", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nItineraryCacheHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryCacheHelper.kt\ncom/disney/wdpro/ma/detail/ui/cancel/choose_party/itinerary/ItineraryCacheHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1586#2:97\n1661#2,3:98\n1#3:101\n*S KotlinDebug\n*F\n+ 1 ItineraryCacheHelper.kt\ncom/disney/wdpro/ma/detail/ui/cancel/choose_party/itinerary/ItineraryCacheHelper\n*L\n56#1:97\n56#1:98,3\n*E\n"})
public final class ItineraryCacheHelper implements d0 {
    private Bus bus;

    @Nullable
    private Callback callback;

    @NotNull
    private final InsertItineraryItemsInteractor insertItineraryItemsInteractor;
    private boolean isInsertingItineraryItems;

    @NotNull
    private List<? extends ItineraryItem> itineraryItems;

    @NotNull
    private final SoftDeleteItineraryItemInteractor softDeleteItineraryItemInteractor;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/itinerary/ItineraryCacheHelper$Callback;", "", "onDeleteItineraryItemsResult", "", "isSuccess", "", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public interface Callback {
        void onDeleteItineraryItemsResult(boolean isSuccess);
    }

    @Inject
    public ItineraryCacheHelper(@NotNull SoftDeleteItineraryItemInteractor softDeleteItineraryItemInteractor, @NotNull InsertItineraryItemsInteractor insertItineraryItemsInteractor) {
        Intrinsics.checkNotNullParameter(softDeleteItineraryItemInteractor, "softDeleteItineraryItemInteractor");
        Intrinsics.checkNotNullParameter(insertItineraryItemsInteractor, "insertItineraryItemsInteractor");
        this.softDeleteItineraryItemInteractor = softDeleteItineraryItemInteractor;
        this.insertItineraryItemsInteractor = insertItineraryItemsInteractor;
        this.itineraryItems = CollectionsKt.emptyList();
    }

    private final SoftDeleteItineraryItemEvent deleteItineraryItems(List<String> entitlementIds) {
        return this.softDeleteItineraryItemInteractor.execute(new SoftDeleteItineraryItemTransaction.Builder(entitlementIds).build());
    }

    private final ItineraryItem getItineraryItem(String entitlementId) {
        return new ItineraryItem.ItineraryBuilder().id(entitlementId).type(ItineraryType.FASTPASS_ITINERARY_TYPE.getItemType()).build();
    }

    public static /* synthetic */ void init$default(ItineraryCacheHelper itineraryCacheHelper, u uVar, Bus bus, Callback callback, int i, Object obj) {
        if ((i & 4) != 0) {
            callback = null;
        }
        itineraryCacheHelper.init(uVar, bus, callback);
    }

    private final InsertItineraryItemsEvent insertItineraryItems(List<? extends ItineraryItem> itineraryItems) {
        return this.insertItineraryItemsInteractor.execute(new InsertItineraryItemsTransaction.Builder(itineraryItems).build());
    }

    public final void init(@NotNull u lifecycle, @NotNull Bus bus, @Nullable Callback callback) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(bus, "bus");
        lifecycle.a(this);
        this.bus = bus;
        this.callback = callback;
    }

    @Subscribe
    public final void onInsertItineraryItems(@NotNull InsertItineraryItemsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Callback callback = this.callback;
        if (callback != null) {
            callback.onDeleteItineraryItemsResult(event.isSuccess());
        }
    }

    @t0(u.a.ON_PAUSE)
    public final void onPause() {
        Bus bus = this.bus;
        if (bus == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bus");
            bus = null;
        }
        bus.unregister(this);
    }

    @t0(u.a.ON_RESUME)
    public final void onResume() {
        Bus bus = this.bus;
        if (bus == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bus");
            bus = null;
        }
        bus.register(this);
    }

    @Subscribe
    public final void onSoftDeleteItineraryItems(@NotNull SoftDeleteItineraryItemEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess() && this.isInsertingItineraryItems) {
            this.isInsertingItineraryItems = false;
            InsertItineraryItemsEvent insertItineraryItemsEvent = new InsertItineraryItemsEvent();
            insertItineraryItemsEvent.setResult(true);
            onInsertItineraryItems(insertItineraryItemsEvent);
            return;
        }
        Callback callback = this.callback;
        if (callback != null) {
            callback.onDeleteItineraryItemsResult(event.isSuccess());
        }
    }

    public final void removeItineraryItemsForSelectedParty(@NotNull List<String> entitlementIds, boolean isInsertingItineraryItems) {
        Intrinsics.checkNotNullParameter(entitlementIds, "entitlementIds");
        List<String> list = entitlementIds;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(getItineraryItem((String) it.next()));
        }
        this.itineraryItems = arrayList;
        this.isInsertingItineraryItems = isInsertingItineraryItems;
        deleteItineraryItems(entitlementIds);
    }
}

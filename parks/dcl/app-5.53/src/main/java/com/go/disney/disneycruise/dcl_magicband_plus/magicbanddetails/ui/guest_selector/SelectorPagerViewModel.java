package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector.HawkeyeHubGuest;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector.HawkeyeSimpleGuest;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector.SelectorPagerItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SelectorPagerViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 (2\u00020\u0001:\u0002)(B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00188\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$¨\u0006*"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "defaultSelectedGuestId", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;", "guestList", "", "initialize", "(Ljava/lang/String;Ljava/util/List;)V", "", "guestPosition", "newGuestSelected", "(I)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/SelectorPagerItem;", "mapUiItems$dcl_magicband_plus_release", "(Ljava/util/List;)Ljava/util/List;", "mapUiItems", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel$GuestSelectorState;", "_guestSelectorState", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "guestSelectorState", "Landroidx/lifecycle/LiveData;", "getGuestSelectorState", "()Landroidx/lifecycle/LiveData;", "_guestSelectionsLiveData", "guestSelectionsLiveData", "getGuestSelectionsLiveData", "Ljava/util/List;", "getGuestList$dcl_magicband_plus_release", "()Ljava/util/List;", "setGuestList$dcl_magicband_plus_release", "(Ljava/util/List;)V", "uiPagerItems", "getUiPagerItems$dcl_magicband_plus_release", "setUiPagerItems$dcl_magicband_plus_release", "Companion", "GuestSelectorState", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nSelectorPagerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectorPagerViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,79:1\n295#2,2:80\n360#2,7:82\n295#2,2:89\n1567#2:91\n1598#2,4:92\n*S KotlinDebug\n*F\n+ 1 SelectorPagerViewModel.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel\n*L\n36#1:80,2\n42#1:82,7\n51#1:89,2\n61#1:91\n61#1:92,4\n*E\n"})
public final class SelectorPagerViewModel extends ViewModel {
    private final MutableLiveData<HawkeyeHubGuest> _guestSelectionsLiveData;
    private final MutableLiveData<GuestSelectorState> _guestSelectorState;
    private List<HawkeyeHubGuest> guestList;
    private final LiveData<HawkeyeHubGuest> guestSelectionsLiveData;
    private final LiveData<GuestSelectorState> guestSelectorState;
    private List<SelectorPagerItem> uiPagerItems;

    @Inject
    public SelectorPagerViewModel() {
        MutableLiveData<GuestSelectorState> mutableLiveData = new MutableLiveData<>();
        this._guestSelectorState = mutableLiveData;
        this.guestSelectorState = mutableLiveData;
        MutableLiveData<HawkeyeHubGuest> mutableLiveData2 = new MutableLiveData<>();
        this._guestSelectionsLiveData = mutableLiveData2;
        this.guestSelectionsLiveData = mutableLiveData2;
        this.guestList = CollectionsKt.emptyList();
        this.uiPagerItems = CollectionsKt.emptyList();
    }

    /* JADX INFO: compiled from: SelectorPagerViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel$GuestSelectorState;", "", "<init>", "()V", "Initialized", AnalyticsConstants.RESERVATION_LIST_ERROR_PAGE_VARIANT, "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel$GuestSelectorState$Error;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel$GuestSelectorState$Initialized;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static abstract class GuestSelectorState {
        public /* synthetic */ GuestSelectorState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private GuestSelectorState() {
        }

        /* JADX INFO: compiled from: SelectorPagerViewModel.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel$GuestSelectorState$Initialized;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel$GuestSelectorState;", "", "startingGuestPosition", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/SelectorPagerItem;", "guestPagerItems", "<init>", "(ILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getStartingGuestPosition", "Ljava/util/List;", "getGuestPagerItems", "()Ljava/util/List;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class Initialized extends GuestSelectorState {
            private final List<SelectorPagerItem> guestPagerItems;
            private final int startingGuestPosition;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Initialized)) {
                    return false;
                }
                Initialized initialized = (Initialized) other;
                return this.startingGuestPosition == initialized.startingGuestPosition && Intrinsics.areEqual(this.guestPagerItems, initialized.guestPagerItems);
            }

            public int hashCode() {
                return (Integer.hashCode(this.startingGuestPosition) * 31) + this.guestPagerItems.hashCode();
            }

            public String toString() {
                return "Initialized(startingGuestPosition=" + this.startingGuestPosition + ", guestPagerItems=" + this.guestPagerItems + ")";
            }

            public final int getStartingGuestPosition() {
                return this.startingGuestPosition;
            }

            public final List<SelectorPagerItem> getGuestPagerItems() {
                return this.guestPagerItems;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Initialized(int i, List<SelectorPagerItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "guestPagerItems");
                this.startingGuestPosition = i;
                this.guestPagerItems = list;
            }
        }

        /* JADX INFO: compiled from: SelectorPagerViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel$GuestSelectorState$Error;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel$GuestSelectorState;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class Error extends GuestSelectorState {
            public static final Error INSTANCE = new Error();

            private Error() {
                super(null);
            }
        }
    }

    public final LiveData<GuestSelectorState> getGuestSelectorState() {
        return this.guestSelectorState;
    }

    public final LiveData<HawkeyeHubGuest> getGuestSelectionsLiveData() {
        return this.guestSelectionsLiveData;
    }

    public final void initialize(String defaultSelectedGuestId, List<HawkeyeHubGuest> guestList) {
        Object initialized;
        Object next;
        Intrinsics.checkNotNullParameter(defaultSelectedGuestId, "defaultSelectedGuestId");
        Intrinsics.checkNotNullParameter(guestList, "guestList");
        MutableLiveData<GuestSelectorState> mutableLiveData = this._guestSelectorState;
        if (!guestList.isEmpty()) {
            this.guestList = guestList;
            Iterator<T> it = guestList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((HawkeyeHubGuest) next).getSimpleGuest().getId(), defaultSelectedGuestId));
            HawkeyeHubGuest hawkeyeHubGuest = (HawkeyeHubGuest) next;
            if (hawkeyeHubGuest == null) {
                hawkeyeHubGuest = (HawkeyeHubGuest) CollectionsKt.first(guestList);
            }
            this._guestSelectionsLiveData.setValue(hawkeyeHubGuest);
            List<SelectorPagerItem> listMapUiItems$dcl_magicband_plus_release = mapUiItems$dcl_magicband_plus_release(guestList);
            this.uiPagerItems = listMapUiItems$dcl_magicband_plus_release;
            Iterator<SelectorPagerItem> it2 = listMapUiItems$dcl_magicband_plus_release.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(it2.next().getId(), hawkeyeHubGuest.getSimpleGuest().getId())) {
                    break;
                } else {
                    i++;
                }
            }
            initialized = new GuestSelectorState.Initialized(i, this.uiPagerItems);
        } else {
            initialized = GuestSelectorState.Error.INSTANCE;
        }
        mutableLiveData.setValue(initialized);
    }

    public final void newGuestSelected(int guestPosition) {
        Object next;
        Iterator<T> it = this.guestList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(this.uiPagerItems.get(guestPosition).getId(), ((HawkeyeHubGuest) next).getSimpleGuest().getId()));
        HawkeyeHubGuest hawkeyeHubGuest = (HawkeyeHubGuest) next;
        if (hawkeyeHubGuest == null || Intrinsics.areEqual(this._guestSelectionsLiveData.getValue(), hawkeyeHubGuest)) {
            return;
        }
        this._guestSelectionsLiveData.setValue(hawkeyeHubGuest);
    }

    public final List<SelectorPagerItem> mapUiItems$dcl_magicband_plus_release(List<HawkeyeHubGuest> guestList) {
        Intrinsics.checkNotNullParameter(guestList, "guestList");
        List<HawkeyeHubGuest> list = guestList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HawkeyeSimpleGuest simpleGuest = ((HawkeyeHubGuest) obj).getSimpleGuest();
            arrayList.add(new SelectorPagerItem(simpleGuest.getId(), new TextWithAccessibility(simpleGuest.getName(), StringsKt.replace$default("{displayName}", "{displayName}", guestList.get(i).getSimpleGuest().getName(), false, 4, (Object) null))));
            i = i2;
        }
        return arrayList;
    }
}

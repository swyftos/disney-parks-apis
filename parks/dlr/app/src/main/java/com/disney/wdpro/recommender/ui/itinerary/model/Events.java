package com.disney.wdpro.recommender.ui.itinerary.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/Events;", "", "<init>", "()V", "NavigateTo", "Lcom/disney/wdpro/recommender/ui/itinerary/model/Events$NavigateTo;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public abstract class Events {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/Events$NavigateTo;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/Events;", "destination", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "<init>", "(Lcom/disney/wdpro/support/dashboard/Action$DeepLink;)V", "getDestination", "()Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class NavigateTo extends Events {
        public static final int $stable = Action.DeepLink.$stable;

        @NotNull
        private final Action.DeepLink destination;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateTo(@NotNull Action.DeepLink deepLink) {
            super(null);
            Intrinsics.checkNotNullParameter(deepLink, "destination");
            this.destination = deepLink;
        }

        public static /* synthetic */ NavigateTo copy$default(NavigateTo navigateTo, Action.DeepLink deepLink, int i, Object obj) {
            if ((i & 1) != 0) {
                deepLink = navigateTo.destination;
            }
            return navigateTo.copy(deepLink);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Action.DeepLink getDestination() {
            return this.destination;
        }

        @NotNull
        public final NavigateTo copy(@NotNull Action.DeepLink destination) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            return new NavigateTo(destination);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateTo) && Intrinsics.areEqual(this.destination, ((NavigateTo) other).destination);
        }

        @NotNull
        public final Action.DeepLink getDestination() {
            return this.destination;
        }

        public int hashCode() {
            return this.destination.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateTo(destination=" + this.destination + ")";
        }
    }

    public /* synthetic */ Events(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private Events() {
    }
}

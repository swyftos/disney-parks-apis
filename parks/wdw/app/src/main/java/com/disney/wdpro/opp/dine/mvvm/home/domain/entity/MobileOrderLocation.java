package com.disney.wdpro.opp.dine.mvvm.home.domain.entity;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.util.q;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiArrivalWindow;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiArrivalWindowExtKt;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiMedia;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import gp.x;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u000fJJ\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b/\u0010\u000fR\u0011\u00101\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b0\u0010 R\u0011\u00103\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b2\u0010 R\u0011\u00105\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b4\u0010 R\u0011\u00107\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b6\u0010 R\u0011\u00109\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b8\u0010 R\u0011\u0010;\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b:\u0010 ¨\u0006<"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lgp/x;", "finderItem", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiArrivalWindow;", "arrivalWindows", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiMedia;", "media", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "closed", "closedForRefurbishment", "<init>", "(Lgp/x;Ljava/util/List;Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiMedia;ZZ)V", "hasAvailability", "()Z", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "hasAvailableNowArrivalWindow", "(Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;)Z", "component1", "()Lgp/x;", "component2", "()Ljava/util/List;", "component3", "()Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiMedia;", "component4", "component5", "copy", "(Lgp/x;Ljava/util/List;Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiMedia;ZZ)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "()Ljava/lang/String;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lgp/x;", "getFinderItem", "Ljava/util/List;", "getArrivalWindows", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiMedia;", "getMedia", "Z", "getClosed", "getClosedForRefurbishment", "getLocationId", "locationId", "getLocationName", "locationName", "getAncestorName", "ancestorName", "getAncestorId", "ancestorId", "getAncestorLandOrResortName", "ancestorLandOrResortName", "getImageUrl", "imageUrl", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderLocation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderLocation.kt\ncom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,47:1\n1761#2,3:48\n*S KotlinDebug\n*F\n+ 1 MobileOrderLocation.kt\ncom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation\n*L\n44#1:48,3\n*E\n"})
public final /* data */ class MobileOrderLocation {
    public static final int $stable = 8;

    @NotNull
    private final List<AvailabilityApiArrivalWindow> arrivalWindows;
    private final boolean closed;
    private final boolean closedForRefurbishment;

    @NotNull
    private final x finderItem;

    @Nullable
    private final AvailabilityApiMedia media;

    public MobileOrderLocation(@NotNull x xVar, @NotNull List<AvailabilityApiArrivalWindow> list, @Nullable AvailabilityApiMedia availabilityApiMedia, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(xVar, "finderItem");
        Intrinsics.checkNotNullParameter(list, "arrivalWindows");
        this.finderItem = xVar;
        this.arrivalWindows = list;
        this.media = availabilityApiMedia;
        this.closed = z;
        this.closedForRefurbishment = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileOrderLocation copy$default(MobileOrderLocation mobileOrderLocation, x xVar, List list, AvailabilityApiMedia availabilityApiMedia, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            xVar = mobileOrderLocation.finderItem;
        }
        if ((i & 2) != 0) {
            list = mobileOrderLocation.arrivalWindows;
        }
        if ((i & 4) != 0) {
            availabilityApiMedia = mobileOrderLocation.media;
        }
        if ((i & 8) != 0) {
            z = mobileOrderLocation.closed;
        }
        if ((i & 16) != 0) {
            z2 = mobileOrderLocation.closedForRefurbishment;
        }
        boolean z3 = z2;
        AvailabilityApiMedia availabilityApiMedia2 = availabilityApiMedia;
        return mobileOrderLocation.copy(xVar, list, availabilityApiMedia2, z, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final x getFinderItem() {
        return this.finderItem;
    }

    @NotNull
    public final List<AvailabilityApiArrivalWindow> component2() {
        return this.arrivalWindows;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AvailabilityApiMedia getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getClosedForRefurbishment() {
        return this.closedForRefurbishment;
    }

    @NotNull
    public final MobileOrderLocation copy(@NotNull x finderItem, @NotNull List<AvailabilityApiArrivalWindow> arrivalWindows, @Nullable AvailabilityApiMedia media, boolean closed, boolean closedForRefurbishment) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(arrivalWindows, "arrivalWindows");
        return new MobileOrderLocation(finderItem, arrivalWindows, media, closed, closedForRefurbishment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderLocation)) {
            return false;
        }
        MobileOrderLocation mobileOrderLocation = (MobileOrderLocation) other;
        return Intrinsics.areEqual(this.finderItem, mobileOrderLocation.finderItem) && Intrinsics.areEqual(this.arrivalWindows, mobileOrderLocation.arrivalWindows) && Intrinsics.areEqual(this.media, mobileOrderLocation.media) && this.closed == mobileOrderLocation.closed && this.closedForRefurbishment == mobileOrderLocation.closedForRefurbishment;
    }

    @NotNull
    public final String getAncestorId() {
        return q.a(this.finderItem);
    }

    @NotNull
    public final String getAncestorLandOrResortName() {
        return q.b(this.finderItem);
    }

    @NotNull
    public final String getAncestorName() {
        return q.c(this.finderItem);
    }

    @NotNull
    public final List<AvailabilityApiArrivalWindow> getArrivalWindows() {
        return this.arrivalWindows;
    }

    public final boolean getClosed() {
        return this.closed;
    }

    public final boolean getClosedForRefurbishment() {
        return this.closedForRefurbishment;
    }

    @NotNull
    public final x getFinderItem() {
        return this.finderItem;
    }

    @NotNull
    public final String getImageUrl() {
        String smallImageUrl = this.finderItem.getSmallImageUrl();
        return smallImageUrl == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : smallImageUrl;
    }

    @NotNull
    public final String getLocationId() {
        String id = this.finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return id;
    }

    @NotNull
    public final String getLocationName() {
        String name = this.finderItem.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Nullable
    public final AvailabilityApiMedia getMedia() {
        return this.media;
    }

    public final boolean hasAvailability() {
        return !this.arrivalWindows.isEmpty();
    }

    public final boolean hasAvailableNowArrivalWindow(@NotNull OppTimeFormatter oppTimeFormatter) {
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        List<AvailabilityApiArrivalWindow> list = this.arrivalWindows;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (AvailabilityApiArrivalWindowExtKt.isAvailableNow((AvailabilityApiArrivalWindow) it.next(), oppTimeFormatter)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((this.finderItem.hashCode() * 31) + this.arrivalWindows.hashCode()) * 31;
        AvailabilityApiMedia availabilityApiMedia = this.media;
        return ((((iHashCode + (availabilityApiMedia == null ? 0 : availabilityApiMedia.hashCode())) * 31) + Boolean.hashCode(this.closed)) * 31) + Boolean.hashCode(this.closedForRefurbishment);
    }

    @NotNull
    public String toString() {
        return "MobileOrderLocation(finderItem=" + this.finderItem + ", arrivalWindows=" + this.arrivalWindows + ", media=" + this.media + ", closed=" + this.closed + ", closedForRefurbishment=" + this.closedForRefurbishment + ")";
    }

    public /* synthetic */ MobileOrderLocation(x xVar, List list, AvailabilityApiMedia availabilityApiMedia, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(xVar, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : availabilityApiMedia, z, z2);
    }
}

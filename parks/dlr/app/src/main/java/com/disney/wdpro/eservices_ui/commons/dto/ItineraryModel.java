package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.service.model.itinerary.ItineraryFriend;
import com.disney.wdpro.service.model.itinerary.ItineraryProfile;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\nHÆ\u0003Ji\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00062\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\nHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006&"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/ItineraryModel;", "", "loggedInGuestId", "", "destinationId", "itemsForGuests", "", "items", "Lcom/disney/wdpro/eservices_ui/commons/dto/Item;", "profiles", "", "Lcom/disney/wdpro/service/model/itinerary/ItineraryProfile;", "friends", "Lcom/disney/wdpro/service/model/itinerary/ItineraryFriend;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "getLoggedInGuestId", "()Ljava/lang/String;", "getDestinationId", "getItemsForGuests", "()Ljava/util/List;", "getItems", "getProfiles", "()Ljava/util/Map;", "getFriends", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ItineraryModel {

    @NotNull
    private final String destinationId;

    @NotNull
    private final Map<String, ItineraryFriend> friends;

    @NotNull
    private final List<Item> items;

    @NotNull
    private final List<String> itemsForGuests;

    @NotNull
    private final String loggedInGuestId;

    @NotNull
    private final Map<String, ItineraryProfile> profiles;

    public ItineraryModel(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull List<Item> list2, @NotNull Map<String, ? extends ItineraryProfile> map, @NotNull Map<String, ? extends ItineraryFriend> map2) {
        Intrinsics.checkNotNullParameter(str, "loggedInGuestId");
        Intrinsics.checkNotNullParameter(str2, "destinationId");
        Intrinsics.checkNotNullParameter(list, "itemsForGuests");
        Intrinsics.checkNotNullParameter(list2, "items");
        Intrinsics.checkNotNullParameter(map, "profiles");
        Intrinsics.checkNotNullParameter(map2, "friends");
        this.loggedInGuestId = str;
        this.destinationId = str2;
        this.itemsForGuests = list;
        this.items = list2;
        this.profiles = map;
        this.friends = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItineraryModel copy$default(ItineraryModel itineraryModel, String str, String str2, List list, List list2, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = itineraryModel.loggedInGuestId;
        }
        if ((i & 2) != 0) {
            str2 = itineraryModel.destinationId;
        }
        if ((i & 4) != 0) {
            list = itineraryModel.itemsForGuests;
        }
        if ((i & 8) != 0) {
            list2 = itineraryModel.items;
        }
        if ((i & 16) != 0) {
            map = itineraryModel.profiles;
        }
        if ((i & 32) != 0) {
            map2 = itineraryModel.friends;
        }
        Map map3 = map;
        Map map4 = map2;
        return itineraryModel.copy(str, str2, list, list2, map3, map4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLoggedInGuestId() {
        return this.loggedInGuestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    public final List<String> component3() {
        return this.itemsForGuests;
    }

    @NotNull
    public final List<Item> component4() {
        return this.items;
    }

    @NotNull
    public final Map<String, ItineraryProfile> component5() {
        return this.profiles;
    }

    @NotNull
    public final Map<String, ItineraryFriend> component6() {
        return this.friends;
    }

    @NotNull
    public final ItineraryModel copy(@NotNull String loggedInGuestId, @NotNull String destinationId, @NotNull List<String> itemsForGuests, @NotNull List<Item> items, @NotNull Map<String, ? extends ItineraryProfile> profiles, @NotNull Map<String, ? extends ItineraryFriend> friends) {
        Intrinsics.checkNotNullParameter(loggedInGuestId, "loggedInGuestId");
        Intrinsics.checkNotNullParameter(destinationId, "destinationId");
        Intrinsics.checkNotNullParameter(itemsForGuests, "itemsForGuests");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        Intrinsics.checkNotNullParameter(friends, "friends");
        return new ItineraryModel(loggedInGuestId, destinationId, itemsForGuests, items, profiles, friends);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItineraryModel)) {
            return false;
        }
        ItineraryModel itineraryModel = (ItineraryModel) other;
        return Intrinsics.areEqual(this.loggedInGuestId, itineraryModel.loggedInGuestId) && Intrinsics.areEqual(this.destinationId, itineraryModel.destinationId) && Intrinsics.areEqual(this.itemsForGuests, itineraryModel.itemsForGuests) && Intrinsics.areEqual(this.items, itineraryModel.items) && Intrinsics.areEqual(this.profiles, itineraryModel.profiles) && Intrinsics.areEqual(this.friends, itineraryModel.friends);
    }

    @NotNull
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    public final Map<String, ItineraryFriend> getFriends() {
        return this.friends;
    }

    @NotNull
    public final List<Item> getItems() {
        return this.items;
    }

    @NotNull
    public final List<String> getItemsForGuests() {
        return this.itemsForGuests;
    }

    @NotNull
    public final String getLoggedInGuestId() {
        return this.loggedInGuestId;
    }

    @NotNull
    public final Map<String, ItineraryProfile> getProfiles() {
        return this.profiles;
    }

    public int hashCode() {
        return (((((((((this.loggedInGuestId.hashCode() * 31) + this.destinationId.hashCode()) * 31) + this.itemsForGuests.hashCode()) * 31) + this.items.hashCode()) * 31) + this.profiles.hashCode()) * 31) + this.friends.hashCode();
    }

    @NotNull
    public String toString() {
        return "ItineraryModel(loggedInGuestId=" + this.loggedInGuestId + ", destinationId=" + this.destinationId + ", itemsForGuests=" + this.itemsForGuests + ", items=" + this.items + ", profiles=" + this.profiles + ", friends=" + this.friends + ")";
    }
}

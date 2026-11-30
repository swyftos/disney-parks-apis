package com.disney.wdpro.dine.mvvm.common.model;

import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.addons.DiningItemAddOns;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\u0001\"\u000e\u0010\b\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"copyWithNewLastName", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "contactName", "", "owner", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "isTableServiceRestaurant", "", "TABLE_SERVICES", "RESTAURANT", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDiningItemExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiningItemExt.kt\ncom/disney/wdpro/dine/mvvm/common/ext/DiningItemExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1915#2,2:95\n*S KotlinDebug\n*F\n+ 1 DiningItemExt.kt\ncom/disney/wdpro/dine/mvvm/common/ext/DiningItemExtKt\n*L\n44#1:95,2\n*E\n"})
public final class DiningItemExtKt {

    @NotNull
    private static final String RESTAURANT = "restaurant";

    @NotNull
    public static final String TABLE_SERVICES = "table-service";

    @NotNull
    public static final DiningItem copyWithNewLastName(@NotNull DiningItem diningItem, @NotNull String str, @NotNull Guest guest) {
        Intrinsics.checkNotNullParameter(diningItem, "<this>");
        Intrinsics.checkNotNullParameter(str, "contactName");
        Intrinsics.checkNotNullParameter(guest, "owner");
        List listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
        String lastName = listSplit$default.size() >= 2 ? (String) listSplit$default.get(1) : guest.getLastName();
        DiningItem.Builder builder = new DiningItem.Builder();
        String diningAsset = diningItem.getDiningAsset();
        if (diningAsset != null) {
            builder.setDiningAsset(diningAsset);
        }
        DiningItemAddOns addOns = diningItem.getAddOns();
        if (addOns != null) {
            builder.addOns(addOns);
        }
        builder.confirmationNumber(diningItem.getConfirmationNumber()).isPreOrderEligible(diningItem.isPreOrderEligible()).hasSpecialRequests(diningItem.isHasSpecialRequests()).hasAllergies(diningItem.isHasAllergies()).allergies(diningItem.getAllergies()).specialRequests(diningItem.getSpecialRequests()).setPrepaid(diningItem.getPrepaid()).mealPeriod(diningItem.getMealPeriod()).dineEvent(diningItem.getDineEvent()).id(diningItem.getId()).type(diningItem.getType()).startDateTime(diningItem.getStartDateTime()).manageable(diningItem.isManageable()).ownerId(diningItem.getOwnerId());
        if (diningItem.getDiningAsset() != null) {
            builder.setDiningAsset(diningItem.getDiningAsset());
        } else {
            builder.setDiningAsset("restaurant");
        }
        ArrayList arrayList = new ArrayList();
        List<Guest> guests = diningItem.getGuests();
        Intrinsics.checkNotNullExpressionValue(guests, "getGuests(...)");
        for (Guest guest2 : guests) {
            if (Intrinsics.areEqual(guest2.getXid(), guest.getXid())) {
                Guest guestBuild = new Guest.Builder().roles(guest.getRoles()).ageGroup(guest.getAgeGroup()).redemptionsAllowed(guest2.getRedemptionsAllowed()).redemptionsRemaining(guest2.getRedemptionsRemaining()).profileHref(guest.getProfileHref()).xid(guest.getXid()).swid(guest.getSwid()).guid(guest.getGuid()).firstName(guest.getFirstName()).lastName(lastName).avatarId(guest.getAvatarId()).relationships(guest2.getRelationships()).guestId(guest2.getGuestId()).orderId(guest2.getOrderId()).groupId(guest2.getGroupId()).accessClassification(guest2.getAccessClassification()).groupClassification(guest2.getGroupClassification()).groupClassificationDescription(guest2.getGroupClassificationDescription()).age(guest.getAge()).guestIdentifiers(guest2.getGuestIdentifiers()).guestEmails(guest.getEmails()).guestPhones(guest.getPhones()).guestType(guest.getGuestType()).avatar(guest.getAvatar()).build();
                Intrinsics.checkNotNullExpressionValue(guestBuild, "build(...)");
                arrayList.add(guestBuild);
            } else {
                Intrinsics.checkNotNull(guest2);
                arrayList.add(guest2);
            }
        }
        builder.guests(arrayList);
        builder.facilityName(diningItem.getFacilityName()).facilityId(diningItem.getFacilityId()).resortArea(diningItem.getResortArea()).setFacilityAvatarUrl(diningItem.getFacilityAvatarUrl()).land(diningItem.getLand()).location(diningItem.getLocation()).linkModels(diningItem.getLinkModels()).partyMix(diningItem.getPartyMix());
        builder.creditCardGuaranteed(diningItem.isCreditCardGuaranteed());
        DiningItem diningItemBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(diningItemBuild, "build(...)");
        return diningItemBuild;
    }

    public static final boolean isTableServiceRestaurant(@NotNull DiningItem diningItem) {
        String diningAsset;
        Intrinsics.checkNotNullParameter(diningItem, "<this>");
        String diningAsset2 = diningItem.getDiningAsset();
        return (diningAsset2 != null && StringsKt.contains$default((CharSequence) diningAsset2, (CharSequence) TABLE_SERVICES, false, 2, (Object) null)) || ((diningAsset = diningItem.getDiningAsset()) != null && StringsKt.contains$default((CharSequence) diningAsset, (CharSequence) "restaurant", false, 2, (Object) null));
    }
}

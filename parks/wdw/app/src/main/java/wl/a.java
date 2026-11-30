package wl;

import com.disney.wdpro.android.mdx.models.my_plan.GuestEnteredItem;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.Link;
import com.disney.wdpro.service.model.non_bookable.NonBookableItem;
import com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem;
import com.google.common.base.k;
import com.google.common.base.u;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public class a {
    private static final String SELF_LINK = "self";

    /* JADX INFO: renamed from: wl.a$a, reason: collision with other inner class name */
    class C0116a implements k<Guest, Friend> {
        C0116a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Friend apply(Guest guest) {
            Friend friend = new Friend();
            friend.setXid(guest.getXid());
            friend.setSwid(guest.getSwid());
            friend.setFirstName(guest.getFirstName());
            friend.setLastName(guest.getLastName());
            friend.setAge(guest.getAge());
            if (guest.getAvatar() != null) {
                friend.setAvatarLink(guest.getAvatar().getImageAvatar());
            }
            return friend;
        }
    }

    class b implements k<NonBookableItem, com.disney.wdpro.android.mdx.models.my_plan.NonBookableItem> {
        b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.disney.wdpro.android.mdx.models.my_plan.NonBookableItem apply(NonBookableItem nonBookableItem) {
            com.disney.wdpro.android.mdx.models.my_plan.NonBookableItem nonBookableItem2 = new com.disney.wdpro.android.mdx.models.my_plan.NonBookableItem();
            nonBookableItem2.setId(nonBookableItem.getId());
            nonBookableItem2.setOwnerId(nonBookableItem.getOwnerId());
            nonBookableItem2.setName(nonBookableItem.getEntitlementName());
            nonBookableItem2.setFacilityId(nonBookableItem.getFacilityId());
            nonBookableItem2.setStartDateTime(nonBookableItem.getStartDateTime());
            nonBookableItem2.setEndDateTime(nonBookableItem.getEndDateTime());
            nonBookableItem2.setManageable(nonBookableItem.isManageable());
            nonBookableItem2.setLand(nonBookableItem.getLand());
            nonBookableItem2.setLocation(nonBookableItem.getLocation());
            nonBookableItem2.setGuests(q1.j(g0.q(nonBookableItem.getGuests()).y(a.b()).k(u.j()).u()));
            nonBookableItem2.setSelfLink(a.e(nonBookableItem.getLinkModels()));
            return nonBookableItem2;
        }
    }

    class c implements k<PersonalScheduleItem, GuestEnteredItem> {
        c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GuestEnteredItem apply(PersonalScheduleItem personalScheduleItem) {
            GuestEnteredItem guestEnteredItem = new GuestEnteredItem();
            guestEnteredItem.setId(personalScheduleItem.getId());
            guestEnteredItem.setOwnerId(personalScheduleItem.getOwnerId());
            guestEnteredItem.setName(personalScheduleItem.getEntitlementName());
            guestEnteredItem.setFacilityId(personalScheduleItem.getId());
            guestEnteredItem.setFacilityName(personalScheduleItem.getFacilityName());
            guestEnteredItem.setStartDateTime(personalScheduleItem.getStartDateTime());
            guestEnteredItem.setEndDateTime(personalScheduleItem.getEndDateTime());
            guestEnteredItem.setManageable(personalScheduleItem.isManageable());
            guestEnteredItem.setDescription(personalScheduleItem.getDescription());
            guestEnteredItem.setGuests(q1.j(g0.q(personalScheduleItem.getGuests()).y(a.b()).k(u.j()).u()));
            guestEnteredItem.setSelfLink(a.e(personalScheduleItem.getLinkModels()));
            return guestEnteredItem;
        }
    }

    public static k<Guest, Friend> b() {
        return new C0116a();
    }

    public static k<NonBookableItem, com.disney.wdpro.android.mdx.models.my_plan.NonBookableItem> c() {
        return new b();
    }

    public static k<PersonalScheduleItem, GuestEnteredItem> d() {
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String e(Map<String, Link> map) {
        return (map == null || map.get("self") == null) ? "" : map.get("self").getHref();
    }
}

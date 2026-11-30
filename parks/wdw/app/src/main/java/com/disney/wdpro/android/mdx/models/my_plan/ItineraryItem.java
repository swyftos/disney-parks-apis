package com.disney.wdpro.android.mdx.models.my_plan;

import android.text.TextUtils;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.Profile;
import com.google.common.base.k;
import com.google.common.base.s;
import com.google.common.base.t;
import com.google.common.collect.b0;
import com.google.common.collect.g0;
import com.google.common.collect.g2;
import com.google.common.collect.k1;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public abstract class ItineraryItem implements Serializable, Comparable<ItineraryItem> {
    private static final long serialVersionUID = 1;
    private Date endDateTime;
    private String facilityId;
    private List<Friend> guests;
    private String id;
    private String land;
    private String landId;
    private String location;
    private String locationId;
    private boolean manageable;
    private String name;
    private String ownerId;
    private String selfLink;
    private Date startDateTime;

    @Inject
    x time;

    public static /* synthetic */ boolean c(List list, Friend friend) {
        if (!friend.isParticipant() || TextUtils.isEmpty(friend.getXid())) {
            return false;
        }
        return list.contains(friend.getXid()) || list.contains(friend.getFormattedXid());
    }

    public static /* synthetic */ boolean d(List list, ItineraryItem itineraryItem) {
        return itineraryItem != null && itineraryItem.getItineraryType() == jl.a.a.FASTPASS_ITINERARY_TYPE && list.contains(itineraryItem.getId());
    }

    public static Comparator<? super ItineraryItem> getComparator() {
        return new Comparator() { // from class: com.disney.wdpro.android.mdx.models.my_plan.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((ItineraryItem) obj).getStartDateTime().compareTo(((ItineraryItem) obj2).getStartDateTime());
            }
        };
    }

    public static k<ItineraryItem, String> getFunctionItineraryItemToFacilityIds() {
        return new k<ItineraryItem, String>() { // from class: com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem.1
            public String apply(ItineraryItem itineraryItem) {
                if (itineraryItem != null) {
                    return itineraryItem.getFacilityId();
                }
                return null;
            }
        };
    }

    public static t<ItineraryItem> getItineraryItemByIdsPredicate(final List<String> list) {
        return new t() { // from class: com.disney.wdpro.android.mdx.models.my_plan.a
            public final boolean apply(Object obj) {
                return ItineraryItem.d(list, (ItineraryItem) obj);
            }
        };
    }

    public static k<? super ItineraryItem, String> getMultimapByStartDateFunction(final x xVar) {
        return new k() { // from class: com.disney.wdpro.android.mdx.models.my_plan.d
            public final Object apply(Object obj) {
                return xVar.y().format(((ItineraryItem) obj).getStartDateTime());
            }
        };
    }

    public boolean belongsTo(String str) {
        return !TextUtils.isEmpty(str) && TextUtils.equals(str, this.ownerId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ItineraryItem itineraryItem = (ItineraryItem) obj;
            if (!this.id.equals(itineraryItem.id)) {
                return false;
            }
            String str = this.ownerId;
            if (str == null ? itineraryItem.ownerId != null : !str.equals(itineraryItem.ownerId)) {
                return false;
            }
            String str2 = this.facilityId;
            if (str2 == null ? itineraryItem.facilityId != null : !str2.equals(itineraryItem.facilityId)) {
                return false;
            }
            Date date = this.endDateTime;
            if (date == null ? itineraryItem.endDateTime != null : !date.equals(itineraryItem.endDateTime)) {
                return false;
            }
            Date date2 = this.startDateTime;
            if (date2 == null ? itineraryItem.startDateTime != null : !date2.equals(itineraryItem.startDateTime)) {
                return false;
            }
            List<Friend> list = this.guests;
            if (list != null) {
                return list.equals(itineraryItem.guests);
            }
            if (itineraryItem.guests == null) {
                return true;
            }
        }
        return false;
    }

    public Date getEndDateTime() {
        return this.endDateTime;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public final List<String> getGuestIds() {
        ArrayList arrayListI = q1.i();
        if (getGuests() != null) {
            for (Profile profile : getGuests()) {
                if (!TextUtils.isEmpty(profile.getXid())) {
                    arrayListI.add(profile.getXid());
                }
            }
        }
        return arrayListI;
    }

    public List<Friend> getGuests() {
        return this.guests;
    }

    public String getId() {
        return this.id;
    }

    public abstract jl.a.a getItineraryType();

    public String getLand() {
        return this.land;
    }

    public String getLandId() {
        return this.landId;
    }

    public String getLocation() {
        return this.location;
    }

    public String getLocationId() {
        return this.locationId;
    }

    public String getName() {
        return this.name;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getSelfLink() {
        return this.selfLink;
    }

    public Date getStartDateTime() {
        return this.startDateTime;
    }

    public boolean guestsParticipatesOn(final List<String> list) {
        s.s(list);
        List<Friend> guests = getGuests();
        return (guests == null || ((Profile) k1.g(guests, new t() { // from class: com.disney.wdpro.android.mdx.models.my_plan.e
            public final boolean apply(Object obj) {
                return ItineraryItem.c(list, (Friend) obj);
            }
        }, (Object) null)) == null) ? false : true;
    }

    public boolean hasGuestPasses() {
        return g0.q(getGuests()).d(new t() { // from class: com.disney.wdpro.android.mdx.models.my_plan.b
            public final boolean apply(Object obj) {
                return ((Friend) obj).isTertiary();
            }
        });
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.ownerId;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.facilityId;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Date date = this.endDateTime;
        int iHashCode4 = (iHashCode3 + (date != null ? date.hashCode() : 0)) * 31;
        Date date2 = this.startDateTime;
        int iHashCode5 = (iHashCode4 + (date2 != null ? date2.hashCode() : 0)) * 31;
        List<Friend> list = this.guests;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public boolean isBeforeToday() {
        Date date = new Date();
        return (getStartDateTime() == null || !date.after(getStartDateTime()) || this.time.K(date, getStartDateTime())) ? false : true;
    }

    public boolean isManageable() {
        return this.manageable;
    }

    public void setEndDateTime(Date date) {
        this.endDateTime = date;
    }

    public void setFacilityId(String str) {
        this.facilityId = str;
    }

    public void setGuests(List<Friend> list) {
        this.guests = list;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setLand(String str) {
        this.land = str;
    }

    public void setLandId(String str) {
        this.landId = str;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setLocationId(String str) {
        this.locationId = str;
    }

    public void setManageable(boolean z) {
        this.manageable = z;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setSelfLink(String str) {
        this.selfLink = str;
    }

    public void setStartDateTime(Date date) {
        this.startDateTime = date;
    }

    @Override // java.lang.Comparable
    public int compareTo(ItineraryItem itineraryItem) {
        s.s(this.startDateTime);
        s.s(itineraryItem);
        s.s(itineraryItem.startDateTime);
        return b0.k().f(this.startDateTime, itineraryItem.getStartDateTime()).g(this.name, itineraryItem.getName(), g2.usingToString().nullsLast()).g(this.id, itineraryItem.id, g2.usingToString().nullsLast()).g(this.guests, itineraryItem.getGuests(), g2.usingToString().nullsLast()).j();
    }
}

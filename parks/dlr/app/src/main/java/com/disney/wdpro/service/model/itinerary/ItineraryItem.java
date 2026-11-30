package com.disney.wdpro.service.model.itinerary;

import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.dto.FriendDTO;
import com.disney.wdpro.service.dto.GuestDTO;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.dto.PartyMixDTO;
import com.disney.wdpro.service.dto.ProfileDTO;
import com.disney.wdpro.service.model.fnf.AccessClassificationType;
import com.disney.wdpro.service.utils.Utility;
import com.google.common.base.o;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ItineraryItem implements Serializable {
    protected Date endDateTime;
    protected List<Guest> guests;
    protected String id;
    protected Map<String, Link> linkModels;
    protected boolean manageable;
    protected String ownerId;
    protected List<Guest> participantGuests;
    protected PartyMix partyMix;
    protected Date startDateTime;
    protected String type;

    public static class ItineraryBuilder {
        public Date endDateTime;
        public List<Guest> guests;
        public String id;
        protected Map<String, Link> linkModels;
        public boolean manageable;
        public String ownerId;
        public PartyMix partyMix;
        public Date startDateTime;
        public String type;

        public ItineraryBuilder() {
        }

        public static List<Guest> matchGuests(List<GuestDTO> list, Map<String, ProfileDTO> map, Map<String, FriendDTO> map2) {
            if (list == null || list.isEmpty()) {
                return n1.i();
            }
            ArrayList arrayListI = n1.i();
            for (GuestDTO guestDTO : list) {
                String id = guestDTO.getId();
                FriendDTO friendDTO = null;
                ProfileDTO profileDTO = (map == null || !map.containsKey(id)) ? null : map.get(id);
                if (map2 != null && map2.containsKey(id)) {
                    friendDTO = map2.get(id);
                }
                arrayListI.add(new Guest.Builder(guestDTO, profileDTO, friendDTO).build());
            }
            return arrayListI;
        }

        public ItineraryItem build() {
            return new ItineraryItem(this);
        }

        public ItineraryBuilder endDateTime(Date date) {
            this.endDateTime = date;
            return this;
        }

        public ItineraryBuilder guests(List<Guest> list) {
            this.guests = list;
            return this;
        }

        public ItineraryBuilder id(String str) {
            this.id = str;
            return this;
        }

        public ItineraryBuilder linkModels(Map<String, Link> map) {
            this.linkModels = map;
            return this;
        }

        public ItineraryBuilder manageable(boolean z) {
            this.manageable = z;
            return this;
        }

        public ItineraryBuilder ownerId(String str) {
            this.ownerId = str;
            return this;
        }

        public ItineraryBuilder partyMix(PartyMixDTO partyMixDTO) {
            this.partyMix = new PartyMix.Builder(partyMixDTO).build();
            return this;
        }

        public ItineraryBuilder startDateTime(Date date) {
            this.startDateTime = date;
            return this;
        }

        public ItineraryBuilder type(String str) {
            this.type = str;
            return this;
        }

        public ItineraryBuilder(String str, String str2, String str3) {
            this.id = str;
            this.ownerId = str2;
            this.type = str3;
        }

        public ItineraryBuilder partyMix(PartyMix partyMix) {
            this.partyMix = partyMix;
            return this;
        }

        public ItineraryBuilder(ItineraryDTO.ItemDTO itemDTO, Map<String, ProfileDTO> map, Map<String, FriendDTO> map2) {
            this.id = itemDTO.getId();
            if (itemDTO.getOwnerId().d()) {
                this.ownerId = Utility.cleanXid((String) itemDTO.getOwnerId().c());
            }
            this.manageable = itemDTO.isManageable();
            this.type = itemDTO.getType();
            if (itemDTO.getStartDateTime().d()) {
                this.startDateTime = (Date) itemDTO.getStartDateTime().c();
            }
            if (itemDTO.getEndDateTime().d()) {
                this.endDateTime = (Date) itemDTO.getEndDateTime().c();
            }
            if (itemDTO.getPartyMixDTO().d()) {
                this.partyMix = new PartyMix.Builder((PartyMixDTO) itemDTO.getPartyMixDTO().c()).build();
            }
            if (itemDTO.getGuests().d()) {
                this.guests = matchGuests((List) itemDTO.getGuests().c(), map, map2);
            }
            if (itemDTO.getLinks().d()) {
                this.linkModels = Link.setLinks((Map) itemDTO.getLinks().c());
            }
        }
    }

    protected ItineraryItem(ItineraryBuilder itineraryBuilder) {
        this.id = itineraryBuilder.id;
        this.ownerId = itineraryBuilder.ownerId;
        this.type = itineraryBuilder.type;
        this.manageable = itineraryBuilder.manageable;
        this.startDateTime = itineraryBuilder.startDateTime;
        this.endDateTime = itineraryBuilder.endDateTime;
        this.partyMix = itineraryBuilder.partyMix;
        List<Guest> list = itineraryBuilder.guests;
        this.guests = list;
        this.linkModels = itineraryBuilder.linkModels;
        this.participantGuests = list == null ? n1.i() : e0.p(list).k(Guest.getParticipantsPredicate()).t();
    }

    public static t<ItineraryItem> getFilterByItineraryTypes(final List<ItineraryType> list) {
        return new t<ItineraryItem>() { // from class: com.disney.wdpro.service.model.itinerary.ItineraryItem.3
            public boolean apply(ItineraryItem itineraryItem) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((ItineraryType) it.next()).getItemType().equals(itineraryItem.getType())) {
                        return true;
                    }
                }
                return false;
            }
        };
    }

    public static t<ItineraryItem> getFilterByPermissionPredicate(final String str) {
        return new t<ItineraryItem>() { // from class: com.disney.wdpro.service.model.itinerary.ItineraryItem.1
            public boolean apply(ItineraryItem itineraryItem) {
                return itineraryItem.itineraryFulfillsPermissions(str);
            }
        };
    }

    public static t<ItineraryItem> getFilterWithStartDateTime() {
        return new t<ItineraryItem>() { // from class: com.disney.wdpro.service.model.itinerary.ItineraryItem.4
            public boolean apply(ItineraryItem itineraryItem) {
                return itineraryItem.getStartDateTime() != null;
            }
        };
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        ItineraryItem itineraryItem = (ItineraryItem) obj;
        return o.a(getId(), itineraryItem.getId()) && o.a(getOwnerId(), itineraryItem.getOwnerId()) && o.a(getType(), itineraryItem.getType()) && o.a(Boolean.valueOf(isManageable()), Boolean.valueOf(itineraryItem.isManageable())) && o.a(getStartDateTime(), itineraryItem.getStartDateTime()) && o.a(getEndDateTime(), itineraryItem.getEndDateTime());
    }

    public Date getEndDateTime() {
        return this.endDateTime;
    }

    public List<Guest> getGuests() {
        return this.guests;
    }

    public String getId() {
        return this.id;
    }

    public Map<String, Link> getLinkModels() {
        return this.linkModels;
    }

    public Guest getOwnerFromGuests() {
        List<Guest> list = this.guests;
        if (list == null) {
            return null;
        }
        for (Guest guest : list) {
            if (guest.getRoles() != null && guest.getRoles().contains(Guest.Role.OWNER.toString())) {
                return guest;
            }
        }
        return null;
    }

    public String getOwnerId() {
        String str = this.ownerId;
        if (str != null) {
            return str;
        }
        Guest ownerFromGuests = getOwnerFromGuests();
        if (ownerFromGuests != null) {
            return ownerFromGuests.getXid();
        }
        return null;
    }

    public List<Guest> getParticipantGuests() {
        return this.participantGuests;
    }

    public PartyMix getPartyMix() {
        return this.partyMix;
    }

    public Date getStartDateTime() {
        return this.startDateTime;
    }

    public String getType() {
        return this.type;
    }

    public Guest getUser(String str, String str2) {
        List<Guest> list = this.guests;
        if (list == null) {
            return null;
        }
        for (Guest guest : list) {
            if (guest.isUser(str, str2)) {
                return guest;
            }
        }
        return null;
    }

    public int hashCode() {
        return o.b(new Object[]{getId(), getOwnerId(), getType(), Boolean.valueOf(isManageable()), getStartDateTime(), getEndDateTime()});
    }

    public boolean isManageable() {
        return this.manageable;
    }

    public boolean itineraryFulfillsPermissions(String str, AccessClassificationType accessClassificationType) {
        if (getUser(str, null) != null || AccessClassificationType.PLAN_MANAGE_VIEW_ALL == accessClassificationType || AccessClassificationType.PLAN_VIEW_ALL == accessClassificationType) {
            return true;
        }
        AccessClassificationType.Companion companion = AccessClassificationType.INSTANCE;
        return false;
    }

    public static t<ItineraryItem> getFilterByPermissionPredicate(final String str, final HashMap<String, String> map) {
        return new t<ItineraryItem>() { // from class: com.disney.wdpro.service.model.itinerary.ItineraryItem.2
            public boolean apply(ItineraryItem itineraryItem) {
                return itineraryItem.itineraryFulfillsPermissions(str, map);
            }
        };
    }

    public boolean itineraryFulfillsPermissions(String str, HashMap<String, String> map) {
        AccessClassificationType accessClassificationType;
        String strA = y.a(map.get(getOwnerId()));
        if (strA == null) {
            accessClassificationType = AccessClassificationType.PLAN_VIEW_ALL;
        } else {
            accessClassificationType = AccessClassificationType.getAccessClassificationType(strA);
        }
        return itineraryFulfillsPermissions(str, accessClassificationType);
    }

    public boolean itineraryFulfillsPermissions(String str) {
        Guest ownerFromGuests = getOwnerFromGuests();
        if (ownerFromGuests == null) {
            return itineraryFulfillsPermissions(str, AccessClassificationType.PLAN_VIEW_ALL);
        }
        return itineraryFulfillsPermissions(str, ownerFromGuests.getAccessClassification());
    }
}

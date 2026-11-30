package com.disney.wdpro.android.mdx.models;

import com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.Profile;
import com.google.common.base.k;
import com.google.common.base.l;
import com.google.common.base.t;
import com.google.common.collect.a1;
import com.google.common.collect.g0;
import com.google.common.collect.g2;
import com.google.common.collect.q1;
import com.google.common.collect.u;
import com.google.common.collect.y0;
import gp.x;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public class DetailViewModel implements Serializable {
    private static final String SEPARATOR = ", ";
    private static final long serialVersionUID = 1;
    private final a1<String, List<gp.a>> accessibilityDetailList;
    private final y0<ExtraDetailItem> cardExtraDetailItems;
    private final String description;
    private final y0<ExtraDetailItem> extraDetailItems;
    private final x facility;
    private final y0<Profile> friendsAndFamilyList;
    private final boolean healthConcerns;
    private final String landName;
    private final String location;
    private final String name;
    private final ItineraryItem nonBookableItem;
    private final y0<Profile> partyMembers;
    private final int physicalConsiderationDescription;
    private final String smallThumbUrl;
    private final Date startDateTime;

    public static class Builder {
        private a1<String, List<gp.a>> accessibilityDetailList;
        private List<ExtraDetailItem> cardExtraDetailItems;
        private String description;
        private List<ExtraDetailItem> extraDetailItems;
        private x facility;
        private boolean healthConcerns;
        private String landName;
        private String location;
        private String name;
        private ItineraryItem nonBookableItem;
        private int physicalConsiderationDescription;
        private String smallThumbUrl;
        private Date startDateTime;
        private y0<Profile> partyMembers = y0.x();
        private y0<Profile> friendsAndFamilyList = y0.x();

        public Builder addCardExtraDetailItems(ExtraDetailItem extraDetailItem) {
            if (this.cardExtraDetailItems == null) {
                this.cardExtraDetailItems = q1.i();
            }
            this.cardExtraDetailItems.add(extraDetailItem);
            return this;
        }

        public Builder addExtraDetailItems(ExtraDetailItem extraDetailItem) {
            if (this.extraDetailItems == null) {
                this.extraDetailItems = q1.i();
            }
            this.extraDetailItems.add(extraDetailItem);
            return this;
        }

        public Builder addLineSeparator() {
            return addCardExtraDetailItems(new ExtraDetailItem());
        }

        public DetailViewModel build() {
            return new DetailViewModel(this);
        }

        public Builder setAccessibilityDetailList(Map<String, List<gp.a>> map) {
            if (!d.b(map)) {
                this.accessibilityDetailList = a1.e(map);
            }
            return this;
        }

        public Builder setDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder setFacility(x xVar) {
            this.facility = xVar;
            return this;
        }

        public Builder setFriendAndFamilyList(List<Profile> list) {
            if (!d.a(list)) {
                this.friendsAndFamilyList = y0.s(list);
            }
            return this;
        }

        public Builder setHealthConcerns(boolean z) {
            this.healthConcerns = z;
            return this;
        }

        public Builder setLandName(String str) {
            this.landName = str;
            return this;
        }

        public Builder setLocation(String str) {
            this.location = str;
            return this;
        }

        public Builder setName(String str) {
            this.name = str;
            return this;
        }

        public Builder setNonBookableItem(ItineraryItem itineraryItem) {
            this.nonBookableItem = itineraryItem;
            return this;
        }

        public Builder setPartyMembers(List<Profile> list) {
            if (!d.a(list)) {
                this.partyMembers = y0.s(list);
            }
            return this;
        }

        public Builder setPhysicalConsiderationDescription(int i) {
            this.physicalConsiderationDescription = i;
            return this;
        }

        public Builder setSmallThumbUrl(String str) {
            this.smallThumbUrl = str;
            return this;
        }

        public Builder setStartDateTime(Date date) {
            this.startDateTime = date;
            return this;
        }
    }

    public DetailViewModel(Builder builder) {
        this.partyMembers = builder.partyMembers;
        this.friendsAndFamilyList = builder.friendsAndFamilyList;
        this.accessibilityDetailList = builder.accessibilityDetailList;
        this.smallThumbUrl = builder.smallThumbUrl;
        this.healthConcerns = builder.healthConcerns;
        this.physicalConsiderationDescription = builder.physicalConsiderationDescription;
        this.nonBookableItem = builder.nonBookableItem;
        this.facility = builder.facility;
        this.location = builder.location;
        this.name = builder.name;
        this.landName = builder.landName;
        this.description = builder.description;
        this.startDateTime = builder.startDateTime;
        this.extraDetailItems = builder.extraDetailItems != null ? y0.s(builder.extraDetailItems) : null;
        this.cardExtraDetailItems = builder.cardExtraDetailItems != null ? y0.s(builder.cardExtraDetailItems) : null;
    }

    public static /* synthetic */ boolean a(Profile profile) {
        if (profile instanceof Friend) {
            return !((Friend) profile).isTertiary();
        }
        return false;
    }

    public static String facetsToString(List<FacilityFacet> list, boolean z) {
        g0 g0VarY = g0.q(list).y(new k<FacilityFacet, String>() { // from class: com.disney.wdpro.android.mdx.models.DetailViewModel.1
            public String apply(FacilityFacet facilityFacet) {
                return facilityFacet.getValue();
            }
        });
        return l.k(SEPARATOR).f(z ? g0VarY.x(g2.from(String.CASE_INSENSITIVE_ORDER)) : g0VarY.u());
    }

    private List<Profile> filter(t<Profile> tVar) {
        y0<Profile> y0Var = this.friendsAndFamilyList;
        return y0Var == null ? q1.i() : q1.j(u.b(y0Var, tVar));
    }

    public List<Profile> filterFamilyAndFriends() {
        return filter(new t() { // from class: com.disney.wdpro.android.mdx.models.a
            public final boolean apply(Object obj) {
                return DetailViewModel.a((Profile) obj);
            }
        });
    }

    public a1<String, List<gp.a>> getAccessibilityDetailList() {
        return this.accessibilityDetailList;
    }

    public y0<ExtraDetailItem> getCardExtraDetailItems() {
        return this.cardExtraDetailItems;
    }

    public String getDescription() {
        return this.description;
    }

    public y0<ExtraDetailItem> getExtraDetailItems() {
        return this.extraDetailItems;
    }

    public x getFacility() {
        return this.facility;
    }

    public String getFacilityDbId() {
        return this.nonBookableItem.getFacilityId();
    }

    public y0<Profile> getFriendsAndFamilyList() {
        return this.friendsAndFamilyList;
    }

    public String getLandName() {
        return this.landName;
    }

    public String getLocation() {
        return this.location;
    }

    public String getName() {
        return this.name;
    }

    public ItineraryItem getNonBookableItem() {
        return this.nonBookableItem;
    }

    public List<Profile> getPartyMembers() {
        return this.partyMembers;
    }

    public int getPhysicalConsiderationDescriptionId() {
        return this.physicalConsiderationDescription;
    }

    public String getSmallThumbUrl() {
        return this.smallThumbUrl;
    }

    public Date getStartDateTime() {
        return this.startDateTime;
    }

    public boolean hasHealthConcerns() {
        return this.healthConcerns;
    }

    public static class ExtraDetailItem implements Serializable {
        private final boolean isSeparator;
        private final int title;
        private final String value;

        public ExtraDetailItem() {
            this.title = 0;
            this.value = "";
            this.isSeparator = true;
        }

        public boolean getIsSeparator() {
            return this.isSeparator;
        }

        public int getTitle() {
            return this.title;
        }

        public String getValue() {
            return this.value;
        }

        public ExtraDetailItem(int i, String str) {
            this.title = i;
            this.value = str;
            this.isSeparator = false;
        }
    }
}

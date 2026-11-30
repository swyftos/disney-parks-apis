package com.disney.wdpro.android.mdx.business.my_plan;

import com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;
import gp.v;
import java.util.List;

/* JADX INFO: loaded from: classes32.dex */
public interface e extends CacheContextModifier<e> {

    public static class a {
        private List<FacilityFacet> facilityFacets;
        private v facilityFinderItem;
        private List<Profile> friendsAndFamilyList;
        private ItineraryItem itineraryItem;
        private List<Profile> partyMembers;

        public List<FacilityFacet> a() {
            return this.facilityFacets;
        }

        public v b() {
            return this.facilityFinderItem;
        }

        public List<Profile> c() {
            return this.friendsAndFamilyList;
        }

        public List<Profile> d() {
            return this.partyMembers;
        }

        public void e(List<FacilityFacet> list) {
            this.facilityFacets = list;
        }

        public void f(v vVar) {
            this.facilityFinderItem = vVar;
        }

        public void g(List<Profile> list) {
            this.friendsAndFamilyList = list;
        }

        public void h(List<Profile> list) {
            this.partyMembers = list;
        }
    }

    public static class b extends ResponseEvent<a> {
    }

    public static class c extends ResponseEvent<Void> {
    }

    public static class d extends ResponseEvent<Void> {
    }

    @UIEvent
    b k(ItineraryItem itineraryItem, boolean z);

    @UIEvent
    d l(ItineraryItem itineraryItem, List<String> list);

    @UIEvent
    c o(ItineraryItem itineraryItem);
}

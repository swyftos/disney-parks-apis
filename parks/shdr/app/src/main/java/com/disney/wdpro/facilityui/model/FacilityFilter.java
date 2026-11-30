package com.disney.wdpro.facilityui.model;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFacetItem;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Predicate;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Multimap;
import com.google.common.collect.Sets;
import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityFilter implements Serializable {
    private static final String Coupon = "coupon";
    private static final String DisneyStandByPass = "dsp";
    private static final String FastPass = "dpa";
    private static final long serialVersionUID = -1;
    private Context context;
    private Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> facets;
    private final Set<String> locationIds;
    private final Set<String> locationNames;

    public static final class Builder {
        private Context context;
        private Set<String> locations = Sets.newHashSet();
        private Set<String> locationsWithName = Sets.newHashSet();
        private Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> facets = ArrayListMultimap.create();

        public Builder(Context context) {
            this.context = context;
        }

        public FacilityFilter build() {
            return new FacilityFilter(this);
        }

        public Builder inLocations(Iterable<String> iterable) {
            if (iterable != null) {
                this.locations.addAll(Lists.newArrayList(Iterables.filter(iterable, new Predicate<String>() { // from class: com.disney.wdpro.facilityui.model.FacilityFilter.Builder.1
                    @Override // com.google.common.base.Predicate
                    public boolean apply(String str) {
                        return !TextUtils.isEmpty(str);
                    }
                })));
            }
            return this;
        }

        public Builder withFacets(Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> multimap) {
            this.facets = multimap;
            return this;
        }

        public Builder withLocationNames(Iterable<String> iterable) {
            if (iterable != null) {
                this.locationsWithName.addAll(Lists.newArrayList(Iterables.filter(iterable, new Predicate<String>() { // from class: com.disney.wdpro.facilityui.model.FacilityFilter.Builder.2
                    @Override // com.google.common.base.Predicate
                    public boolean apply(String str) {
                        return !TextUtils.isEmpty(str);
                    }
                })));
            }
            return this;
        }
    }

    private FacilityFilter(Builder builder) {
        this.locationIds = builder.locations;
        this.facets = builder.facets;
        this.locationNames = builder.locationsWithName;
        this.context = builder.context;
    }

    private Iterable<FinderItem> filterFacets(Iterable<FinderItem> iterable, final FacilityDAO facilityDAO) {
        Iterable<FinderItem> iterableNewArrayList = Lists.newArrayList(iterable);
        if (!this.facets.isEmpty()) {
            for (final FacetCategory.FacetCategoryTypes facetCategoryTypes : this.facets.keySet()) {
                iterableNewArrayList = Iterables.filter(iterableNewArrayList, new Predicate<FinderItem>() { // from class: com.disney.wdpro.facilityui.model.FacilityFilter.3
                    @Override // com.google.common.base.Predicate
                    public boolean apply(FinderItem finderItem) {
                        List listTransform = Lists.transform(facilityDAO.findFacetsByFacilityId(finderItem.getType() == Facility.FacilityDataType.POINT_OF_INTEREST ? finderItem.getAncestorFacilityId() : finderItem.getId()), new Function<FacilityFacet, String>() { // from class: com.disney.wdpro.facilityui.model.FacilityFilter.3.1
                            @Override // com.google.common.base.Function
                            public String apply(FacilityFacet facilityFacet) {
                                return facilityFacet.getUrlFriendlyId();
                            }
                        });
                        boolean zIsDPAFacility = false;
                        boolean z = false;
                        boolean zIsCouponFacility = false;
                        for (FinderFacetItem finderFacetItem : FacilityFilter.this.facets.get(facetCategoryTypes)) {
                            if (finderFacetItem.getId().equalsIgnoreCase(FacilityFilter.FastPass)) {
                                zIsDPAFacility = PropertyUtil.isDPAFacility(PropertyUtil.totalTickets, finderItem.getId());
                            }
                            if (finderFacetItem.getId().equalsIgnoreCase(FacilityFilter.DisneyStandByPass)) {
                                z = !TextUtils.isEmpty(PropertyUtil.getDSPTimeSlot(finderItem.getId(), FacilityFilter.this.context));
                            }
                            if (finderFacetItem.getId().equalsIgnoreCase(FacilityFilter.Coupon)) {
                                zIsCouponFacility = PropertyUtil.isCouponFacility(PropertyUtil.totalCoupons, finderItem.getId());
                            }
                            if (listTransform.contains(finderFacetItem.getId()) || finderItem.getId().contains(finderFacetItem.getId()) || zIsDPAFacility || z || zIsCouponFacility) {
                                return true;
                            }
                        }
                        return false;
                    }
                });
            }
        }
        return iterableNewArrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            FacilityFilter facilityFilter = (FacilityFilter) obj;
            if (Objects.equal(this.locationIds, facilityFilter.locationIds) && Objects.equal(this.facets, facilityFilter.facets)) {
                return true;
            }
        }
        return false;
    }

    public Iterable<FinderItem> filter(Iterable<FinderItem> iterable, FacilityDAO facilityDAO) {
        HashSet hashSetNewHashSet = Sets.newHashSet(this.locationIds);
        hashSetNewHashSet.addAll(FluentIterable.from(facilityDAO.findResortsInSameGroup(Lists.newArrayList(this.locationIds))).transform(new Function<Facility, String>() { // from class: com.disney.wdpro.facilityui.model.FacilityFilter.1
            @Override // com.google.common.base.Function
            public String apply(Facility facility) {
                return facility.getId();
            }
        }).toSet());
        return filterFacets(filterLocations(iterable, hashSetNewHashSet), facilityDAO);
    }

    protected Iterable<FinderItem> filterLocations(Iterable<FinderItem> iterable, final Set<String> set) {
        return (set == null || set.isEmpty()) ? iterable : Iterables.filter(iterable, new Predicate<FinderItem>() { // from class: com.disney.wdpro.facilityui.model.FacilityFilter.2
            @Override // com.google.common.base.Predicate
            public boolean apply(FinderItem finderItem) {
                return set.contains(finderItem.getAncestorThemeParkId()) || set.contains(finderItem.getAncestorWaterParkId()) || set.contains(finderItem.getAncestorEntertainmentVenueId()) || set.contains(finderItem.getAncestorResortId()) || set.contains(finderItem.getAncestorDestinationId()) || set.contains(finderItem.getAncestorLandId()) || set.contains(finderItem.getId());
            }
        });
    }

    public Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> getFacets() {
        return this.facets;
    }

    public Set<String> getLocationIds() {
        return this.locationIds;
    }

    public Set<String> getLocationNames() {
        return this.locationNames;
    }

    public int hashCode() {
        return Objects.hashCode(this.locationIds, this.facets);
    }

    public boolean isEmpty() {
        Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> multimap = this.facets;
        if (multimap != null && !multimap.isEmpty()) {
            return false;
        }
        Set<String> set = this.locationIds;
        return set == null || set.isEmpty();
    }
}

package com.disney.wdpro.facilityui.fragments.finders;

import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFacetItem;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FilterFacets {
    private List<FinderFilterFragment.FilterGroup> filterGroupList;
    private Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> filterSets;
    private List<String> locationIds = new ArrayList();
    private List<String> locationNames = new ArrayList();

    public FilterFacets(Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> multimap, List<FinderFilterFragment.FilterGroup> list) {
        Preconditions.checkNotNull(multimap);
        Preconditions.checkNotNull(list);
        this.filterSets = ArrayListMultimap.create(multimap);
        this.filterGroupList = list;
        if (containsFacetCategory(FacetCategory.FacetCategoryTypes.LOCATION)) {
            processLocationIds();
        }
        if (containsFacetCategory(FacetCategory.FacetCategoryTypes.HEIGHT)) {
            processHeightFilters();
        }
    }

    private boolean containsFacetCategory(FacetCategory.FacetCategoryTypes facetCategoryTypes) {
        return this.filterSets.containsKey(facetCategoryTypes);
    }

    private List<FinderFacetItem> getAllFacetsForCategory(final FacetCategory.FacetCategoryTypes facetCategoryTypes) {
        Iterable iterableFilter = Iterables.filter(this.filterGroupList, new Predicate<FinderFilterFragment.FilterGroup>() { // from class: com.disney.wdpro.facilityui.fragments.finders.FilterFacets.1
            @Override // com.google.common.base.Predicate
            public boolean apply(FinderFilterFragment.FilterGroup filterGroup) {
                return filterGroup.getCategoryWrapper().getFacetCategoryType() == facetCategoryTypes;
            }
        });
        if (iterableFilter.iterator().hasNext()) {
            return ((FinderFilterFragment.FilterGroup) iterableFilter.iterator().next()).getFilterValues();
        }
        return null;
    }

    private List<FinderFacetItem> getSelectedFilterFacets(FacetCategory.FacetCategoryTypes facetCategoryTypes) {
        return Lists.newArrayList(this.filterSets.get(facetCategoryTypes));
    }

    private void processHeightFilters() {
        FacetCategory.FacetCategoryTypes facetCategoryTypes = FacetCategory.FacetCategoryTypes.HEIGHT;
        List<FinderFacetItem> allFacetsForCategory = getAllFacetsForCategory(facetCategoryTypes);
        if (allFacetsForCategory != null) {
            List<FinderFacetItem> selectedFilterFacets = getSelectedFilterFacets(facetCategoryTypes);
            this.filterSets.removeAll(facetCategoryTypes);
            FinderFacetItem finderFacetItem = allFacetsForCategory.get(allFacetsForCategory.size() - 1);
            if (selectedFilterFacets.size() == 1 && selectedFilterFacets.contains(finderFacetItem)) {
                this.filterSets.putAll(facetCategoryTypes, selectedFilterFacets);
                return;
            }
            boolean z = false;
            for (int size = allFacetsForCategory.size() - 1; size >= 0; size--) {
                FinderFacetItem finderFacetItem2 = allFacetsForCategory.get(size);
                if (selectedFilterFacets.contains(finderFacetItem2)) {
                    z = true;
                }
                if (!selectedFilterFacets.contains(finderFacetItem2) && z) {
                    selectedFilterFacets.add(finderFacetItem2);
                }
            }
            if (!selectedFilterFacets.contains(finderFacetItem)) {
                selectedFilterFacets.add(finderFacetItem);
            }
            this.filterSets.putAll(FacetCategory.FacetCategoryTypes.HEIGHT, selectedFilterFacets);
        }
    }

    private void processLocationIds() {
        for (FinderFacetItem finderFacetItem : getSelectedFilterFacets(FacetCategory.FacetCategoryTypes.LOCATION)) {
            this.locationIds.add(finderFacetItem.getId());
            this.locationNames.add(finderFacetItem.getValue());
        }
        this.filterSets.removeAll(FacetCategory.FacetCategoryTypes.LOCATION);
    }

    public Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem> getFilterFacets() {
        return this.filterSets;
    }

    public Iterable<String> getLocationIds() {
        return this.locationIds;
    }

    public Iterable<String> getLocationNames() {
        return this.locationNames;
    }
}

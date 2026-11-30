package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.DiningAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.DlrResortAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.EECAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.FDSAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.FastPassAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.FlexEntitlementAccessibilityAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.HotelBenefitAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.LineEntitlementAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.NonBookableAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.NonBookableAttractionAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.NonBookableQSRAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.NonStandardAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.ParkPassAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.PersonalScheduleAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.ResortAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.TruncatedDlrResortAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.adapter.accessibility.TruncatedResortAccessibilityDelegateAdapter;
import com.disney.wdpro.my_plans_ui.model.MyPlansSection;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.UIResortItem;
import com.disney.wdpro.my_plans_ui.model.UITodayPlansItem;
import com.disney.wdpro.my_plans_ui.model.UITruncatedResortItem;
import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;
import com.disney.wdpro.my_plans_ui.util.Section;
import com.google.common.base.p;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class MyPlansLandingAdapter extends com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> implements com.disney.wdpro.support.sticky_header.l, Section.SectionUpdateListener<com.disney.wdpro.commons.adapter.g>, com.disney.wdpro.support.accessibility.e {
    private final com.disney.wdpro.commons.adapter.d avoidStickyHeaderOnFirstPosition;
    private Context context;
    protected MyPlansConfiguration myPlansConfiguration;
    private List<com.disney.wdpro.commons.adapter.g> myPlansItems;
    private MyPlansLinkAccountDelegateAdapter myPlansLinkAccountDelegateAdapter;
    private MyPlansLinkAccountDelegateAdapter.LinkToAccountConfiguration myPlansLinkToAccountConfiguration;
    private MyPlansRepository myPlansRepository;
    private int nextHeaderOffset;
    protected x time;
    private TodayPlansDelegateAdapter todayPlansDelegateAdapter;
    private final int NO_STICKY_HEADER = -1;
    private final int NO_POSITION = -1;
    private final List<Section> myPlansSections = n1.i();
    private UITodayPlansItem todayPlansItem = new UITodayPlansItem();

    public MyPlansLandingAdapter(Context context, x xVar, MyPlansConfiguration myPlansConfiguration, com.disney.wdpro.aligator.c cVar, com.disney.wdpro.analytics.k kVar, MyPlansRepository myPlansRepository) {
        com.disney.wdpro.commons.adapter.d dVar = new com.disney.wdpro.commons.adapter.d(RecyclerViewConstants.AVOID_STICKY_HEADER_FIRST_POSITION);
        this.avoidStickyHeaderOnFirstPosition = dVar;
        this.myPlansItems = getItems();
        this.context = context;
        this.time = xVar;
        this.myPlansConfiguration = myPlansConfiguration;
        this.myPlansRepository = myPlansRepository;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1();
        addCardAndAccessibilityAdapters(myPlansConfiguration, xVar);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(dVar.getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.row_avoid_sticky_header_first_position));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.ITINERARY_VIEW_TYPE, new ItinerarySectionDelegateAdapter());
        MyPlansLinkAccountDelegateAdapter.LinkToAccountConfiguration linkToAccountConfiguration = new MyPlansLinkAccountDelegateAdapter.LinkToAccountConfiguration(myPlansConfiguration.getLinkToAccountNavigationEntry(), cVar, kVar, myPlansConfiguration, myPlansRepository);
        this.myPlansLinkToAccountConfiguration = linkToAccountConfiguration;
        MyPlansLinkAccountDelegateAdapter myPlansLinkAccountDelegateAdapter = new MyPlansLinkAccountDelegateAdapter(linkToAccountConfiguration);
        this.myPlansLinkAccountDelegateAdapter = myPlansLinkAccountDelegateAdapter;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(myPlansLinkAccountDelegateAdapter.getViewType(), this.myPlansLinkAccountDelegateAdapter);
        TodayPlansDelegateAdapter todayPlansDelegateAdapter = new TodayPlansDelegateAdapter(new TodayPlansDelegateAdapter.TodayPlansAdapterConfiguration(myPlansConfiguration.getPartyOnBoardedNavigationEntry(), myPlansConfiguration.getPartyNotOnBoardedNavigationEntry(), cVar, kVar), myPlansRepository);
        this.todayPlansDelegateAdapter = todayPlansDelegateAdapter;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.TODAY_PLANS, todayPlansDelegateAdapter);
        this.nextHeaderOffset = context.getResources().getDimensionPixelOffset(R.dimen.sticky_shadow_height);
    }

    private void addCardAndAccessibilityAdapters(MyPlansConfiguration myPlansConfiguration, x xVar) {
        com.disney.wdpro.support.recyclerview.a aVar;
        for (Map.Entry<Integer, com.disney.wdpro.commons.adapter.c> entry : myPlansConfiguration.getSectionAdapters().entrySet()) {
            switch (entry.getKey().intValue()) {
                case RecyclerViewConstants.RESORT_VIEW_TYPE /* 5001 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new ResortAccessibilityDelegateAdapter(xVar, this, this.myPlansRepository));
                    break;
                case RecyclerViewConstants.TRUNCATED_RESORT_VIEW_TYPE /* 5002 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new TruncatedResortAccessibilityDelegateAdapter(this, this.myPlansRepository));
                    break;
                case RecyclerViewConstants.DINING_VIEW_TYPE /* 5003 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new DiningAccessibilityDelegateAdapter(xVar, this, this.myPlansRepository));
                    break;
                case RecyclerViewConstants.FAST_PASS_VIEW_TYPE /* 5004 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new FastPassAccessibilityDelegateAdapter(xVar, this, this.myPlansRepository, myPlansConfiguration.getDestinationCode()));
                    break;
                case RecyclerViewConstants.NON_BOOKABLE_VIEW_TYPE /* 5005 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new NonBookableAccessibilityDelegateAdapter(xVar, this, this.myPlansRepository));
                    break;
                case RecyclerViewConstants.NON_BOOKABLE_QSR_VIEW_TYPE /* 5006 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new NonBookableQSRAccessibilityDelegateAdapter(xVar, this, this.myPlansRepository));
                    break;
                case RecyclerViewConstants.NON_BOOKABLE_ATTRACTION_VIEW_TYPE /* 5007 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new NonBookableAttractionAccessibilityDelegateAdapter(xVar, this, this.myPlansRepository));
                    break;
                case RecyclerViewConstants.PERSONAL_SCHEDULE_VIEW_TYPE /* 5008 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new PersonalScheduleAccessibilityDelegateAdapter(xVar, this, this.myPlansRepository));
                    break;
                case RecyclerViewConstants.EEC_VIEW_TYPE /* 5009 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new EECAccessibilityDelegateAdapter(xVar, this, this.myPlansRepository));
                    break;
                case RecyclerViewConstants.NON_STANDARD_FAST_PASS_VIEW_TYPE /* 5010 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new NonStandardAccessibilityDelegateAdapter(xVar, this, this.myPlansRepository, myPlansConfiguration.getDestinationCode()));
                    break;
                case RecyclerViewConstants.PARK_PASS_VIEW_TYPE /* 5011 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new ParkPassAccessibilityDelegateAdapter(xVar, this, this.myPlansRepository));
                    break;
                case RecyclerViewConstants.FDS_VIEW_TYPE /* 5012 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new FDSAccessibilityDelegateAdapter(xVar, this, this.myPlansRepository, myPlansConfiguration.getDestinationCode()));
                    break;
                case RecyclerViewConstants.LINE_ENTITLEMENT_VIEW_TYPE /* 5013 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new LineEntitlementAccessibilityDelegateAdapter(xVar, this, this.myPlansRepository, myPlansConfiguration.getDestinationCode()));
                    break;
                case RecyclerViewConstants.FLEX_ENTITLEMENT_VIEW_TYPE /* 5014 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new FlexEntitlementAccessibilityAdapter(xVar, this, this.myPlansRepository, myPlansConfiguration.getDestinationCode()));
                    break;
                case RecyclerViewConstants.RESORT_DLR_VIEW_TYPE /* 5015 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new DlrResortAccessibilityDelegateAdapter(xVar, this, this.myPlansRepository));
                    break;
                case RecyclerViewConstants.TRUNCATED_RESORT_DLR_VIEW_TYPE /* 5016 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new TruncatedDlrResortAccessibilityDelegateAdapter(this, this.myPlansRepository));
                    break;
                case RecyclerViewConstants.HOTEL_BENEFIT_VIEW_TYPE /* 5017 */:
                    aVar = new com.disney.wdpro.support.recyclerview.a(entry.getValue(), new HotelBenefitAccessibilityDelegateAdapter(xVar, this, this.myPlansRepository));
                    break;
                default:
                    aVar = null;
                    break;
            }
            if (aVar != null) {
                ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(entry.getKey().intValue(), aVar);
            }
        }
    }

    private void addSectionAndItems(Section section) {
        if (section.isEmpty()) {
            return;
        }
        this.myPlansItems.add(section);
        this.myPlansItems.addAll(section.getItems());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean areSameElements(com.disney.wdpro.commons.adapter.g gVar, com.disney.wdpro.commons.adapter.g gVar2) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        if (!(gVar instanceof UIResortItem) || !(gVar2 instanceof UIResortItem) || (gVar instanceof UITruncatedResortItem) || (gVar2 instanceof UITruncatedResortItem)) {
            return gVar2.equals(gVar);
        }
        UIResortItem uIResortItem = (UIResortItem) gVar;
        String id = uIResortItem.getItineraryItem().getId();
        UIResortItem uIResortItem2 = (UIResortItem) gVar2;
        String id2 = uIResortItem2.getItineraryItem().getId();
        String olciStatusDescription = uIResortItem.getOlciStatusDescription();
        String olciStatusDescription2 = uIResortItem2.getOlciStatusDescription();
        String status = uIResortItem.getItineraryItem().getStatus();
        String status2 = uIResortItem2.getItineraryItem().getStatus();
        if (id == null) {
            zEquals = id2 == null;
        } else {
            zEquals = id.equals(id2);
        }
        if (olciStatusDescription == null) {
            zEquals2 = olciStatusDescription2 == null;
        } else {
            zEquals2 = olciStatusDescription.equals(olciStatusDescription2);
        }
        if (status == null) {
            zEquals3 = status2 == null;
        } else {
            zEquals3 = status.equals(status2);
        }
        return zEquals && zEquals3 && zEquals2;
    }

    private int getMyPlansSectionOffset() {
        Iterator<Section> it = this.myPlansSections.iterator();
        int iSizeIncludingSection = 0;
        while (it.hasNext()) {
            iSizeIncludingSection += it.next().sizeIncludingSection();
        }
        return iSizeIncludingSection;
    }

    private com.disney.wdpro.commons.adapter.g getSectionByViewType(int i) {
        p pVarFindSectionByViewType = Section.findSectionByViewType(this.myPlansSections, i);
        if (pVarFindSectionByViewType.d()) {
            return (com.disney.wdpro.commons.adapter.g) pVarFindSectionByViewType.c();
        }
        return null;
    }

    private int getSectionPosition(Section section) {
        return this.myPlansItems.indexOf(section) == -1 ? getMyPlansSectionOffset() : this.myPlansItems.indexOf(section) + 1;
    }

    private void updateAddPlansViews(int i, boolean z) {
        this.myPlansLinkToAccountConfiguration.setFilterApplied(z);
        this.myPlansLinkToAccountConfiguration.setPlanCount(i);
        addViewTypeOnceAndNotify(this.myPlansLinkAccountDelegateAdapter);
    }

    public void addViewTypeOnceAndNotify(int i, com.disney.wdpro.commons.adapter.g gVar) {
        if (this.myPlansItems.indexOf(gVar) == -1) {
            this.myPlansItems.add(i, gVar);
            notifyItemInserted(i);
        }
    }

    protected void checkSections() {
        int iSizeIncludingSection = 0;
        for (Section section : this.myPlansSections) {
            if (section.isEmpty()) {
                removeViewTypeAndNotify(section);
            } else {
                addViewTypeOnceAndNotify(iSizeIncludingSection, section);
                iSizeIncludingSection += section.sizeIncludingSection();
            }
        }
    }

    public int getHeaderType(int i) {
        List<com.disney.wdpro.commons.adapter.g> list = this.myPlansItems;
        if (list != null && list.size() > i) {
            try {
                com.disney.wdpro.commons.adapter.g gVar = this.myPlansItems.get(i);
                if (gVar instanceof UIItineraryItem) {
                    p pVarFindSectionContaining = Section.findSectionContaining(this.myPlansSections, gVar);
                    if (pVarFindSectionContaining.d()) {
                        return ((Section) pVarFindSectionContaining.c()).getViewType();
                    }
                } else if (gVar instanceof Section) {
                    return gVar.getViewType();
                }
            } catch (IndexOutOfBoundsException unused) {
            }
        }
        return -1;
    }

    public int getNextHeaderOffset() {
        return this.nextHeaderOffset;
    }

    public boolean isHeader(int i) {
        return this.myPlansItems.get(i) instanceof Section;
    }

    @Override // com.disney.wdpro.my_plans_ui.util.Section.SectionUpdateListener
    public void notifyItemAndHeaderInserted(Section section, com.disney.wdpro.commons.adapter.g gVar) {
        checkSections();
        notifyItemInserted(section, gVar);
    }

    @Override // com.disney.wdpro.my_plans_ui.util.Section.SectionUpdateListener
    public void notifyItemAndHeaderRemoved(Section section, com.disney.wdpro.commons.adapter.g gVar) {
        removeViewTypeAndNotify(section);
        removeViewTypeAndNotify(gVar);
        checkSections();
    }

    @Override // com.disney.wdpro.my_plans_ui.util.Section.SectionUpdateListener
    public void notifyItemInserted(Section section, com.disney.wdpro.commons.adapter.g gVar) {
        addViewTypeOnceAndNotify(getSectionPosition(section) + section.indexOf(gVar), gVar);
    }

    @Override // com.disney.wdpro.my_plans_ui.util.Section.SectionUpdateListener
    public void notifyItemRemoved(Section section, com.disney.wdpro.commons.adapter.g gVar) {
        removeViewTypeAndNotify(gVar);
    }

    @Override // com.disney.wdpro.my_plans_ui.util.Section.SectionUpdateListener
    public void notifyItemsAndHeaderInserted(Section section, List<com.disney.wdpro.commons.adapter.g> list) {
        checkSections();
        int sectionPosition = getSectionPosition(section);
        this.myPlansItems.addAll(sectionPosition, list);
        notifyItemRangeInserted(sectionPosition, list.size());
    }

    @Override // com.disney.wdpro.my_plans_ui.util.Section.SectionUpdateListener
    public void notifyItemsInserted(Section section, List<com.disney.wdpro.commons.adapter.g> list) {
        int sectionPosition = getSectionPosition(section);
        for (com.disney.wdpro.commons.adapter.g gVar : list) {
            addViewTypeOnceAndNotify(section.indexOf(gVar) + sectionPosition, gVar);
        }
    }

    public void onBindHeaderViewHolder(RecyclerView.g0 g0Var, int i) {
        com.disney.wdpro.commons.adapter.g sectionByViewType = getSectionByViewType(i);
        if (sectionByViewType != null) {
            ((com.disney.wdpro.commons.adapter.c) ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(sectionByViewType.getViewType())).onBindViewHolder(g0Var, sectionByViewType);
        }
    }

    public void onBindStickyHeaderViewHolder(RecyclerView.g0 g0Var, int i) {
        com.disney.wdpro.commons.adapter.g sectionByViewType = getSectionByViewType(i);
        if (sectionByViewType != null) {
            ((com.disney.wdpro.support.sticky_header.f) ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(sectionByViewType.getViewType())).onBindStickyHeaderViewHolder(g0Var, sectionByViewType);
        }
    }

    public int positionInGroup(com.disney.wdpro.commons.adapter.g gVar) {
        for (Section section : this.myPlansSections) {
            if (section.contains(gVar)) {
                return section.indexOf(gVar) + 1;
            }
        }
        return -1;
    }

    public void showEmptyScreen() {
        showEmptyScreen(this.myPlansLinkToAccountConfiguration.getFilterApplied());
    }

    public void showItineraryItems(Map<String, List<UIItineraryItem>> map, boolean z) {
        if (map == null || map.isEmpty()) {
            showEmptyScreen(z);
            return;
        }
        final ArrayList arrayListJ = n1.j(this.myPlansItems);
        this.myPlansItems.clear();
        this.myPlansItems.add(this.avoidStickyHeaderOnFirstPosition);
        ItinerarySectionDelegateAdapter itinerarySectionDelegateAdapter = new ItinerarySectionDelegateAdapter();
        this.myPlansSections.clear();
        int i = RecyclerViewConstants.BASE_DATE_VIEW_TYPE;
        for (Map.Entry<String, List<UIItineraryItem>> entry : map.entrySet()) {
            int i2 = i + 1;
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
            dVar.m(entry.getKey());
            dVar.m(this.context.getResources().getQuantityString(R.plurals.number_of_items, entry.getValue().size(), Integer.valueOf(entry.getValue().size())));
            MyPlansSection myPlansSection = new MyPlansSection(i2, entry.getKey(), dVar.toString(), false, false, this, null);
            ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(myPlansSection.getViewType(), itinerarySectionDelegateAdapter);
            this.myPlansSections.add(myPlansSection);
            myPlansSection.init(entry.getValue());
            addSectionAndItems(myPlansSection);
            i = i2;
        }
        updateAddPlansViews(map.size(), z);
        androidx.recyclerview.widget.h.c(new androidx.recyclerview.widget.h.b() { // from class: com.disney.wdpro.my_plans_ui.adapter.MyPlansLandingAdapter.1
            private boolean areIdsSame(UIItineraryItem uIItineraryItem, UIItineraryItem uIItineraryItem2) {
                if (uIItineraryItem.getItineraryItem().getId() == null) {
                    return uIItineraryItem2.getItineraryItem().getId() == null;
                }
                return uIItineraryItem.getItineraryItem().getId().equals(uIItineraryItem2.getItineraryItem().getId());
            }

            private boolean areSelectionTextSame(Section section, Section section2) {
                if (section.getSectionText() == null) {
                    return section2.getSectionText() == null;
                }
                return section.getSectionText().equals(section2.getSectionText());
            }

            public boolean areContentsTheSame(int i3, int i4) {
                return MyPlansLandingAdapter.this.areSameElements((com.disney.wdpro.commons.adapter.g) arrayListJ.get(i3), (com.disney.wdpro.commons.adapter.g) MyPlansLandingAdapter.this.myPlansItems.get(i4));
            }

            public boolean areItemsTheSame(int i3, int i4) {
                com.disney.wdpro.commons.adapter.g gVar = (com.disney.wdpro.commons.adapter.g) arrayListJ.get(i3);
                com.disney.wdpro.commons.adapter.g gVar2 = (com.disney.wdpro.commons.adapter.g) MyPlansLandingAdapter.this.myPlansItems.get(i4);
                if (gVar == gVar2) {
                    return true;
                }
                if (gVar.getViewType() != gVar2.getViewType()) {
                    return false;
                }
                if ((gVar instanceof UIItineraryItem) && areIdsSame((UIItineraryItem) gVar, (UIItineraryItem) gVar2)) {
                    return true;
                }
                return (gVar instanceof Section) && areSelectionTextSame((Section) gVar, (Section) gVar2);
            }

            public int getNewListSize() {
                return MyPlansLandingAdapter.this.myPlansItems.size();
            }

            public int getOldListSize() {
                return arrayListJ.size();
            }
        }, true).c(this);
    }

    public int size(com.disney.wdpro.commons.adapter.g gVar) {
        for (Section section : this.myPlansSections) {
            if (section.contains(gVar)) {
                return section.size();
            }
        }
        return -1;
    }

    public void updateTodayPlansCTA(boolean z) {
        this.todayPlansItem.setPartyOnBoarded(z);
        notifyDataSetChanged();
    }

    public void showEmptyScreen(boolean z) {
        clearItemsAndNotify();
        updateAddPlansViews(0, z);
    }
}

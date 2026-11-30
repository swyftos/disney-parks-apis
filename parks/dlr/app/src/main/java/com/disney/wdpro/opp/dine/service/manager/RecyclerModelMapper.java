package com.disney.wdpro.opp.dine.service.manager;

import com.disney.wdpro.opp.dine.common.ArrivalWindow;
import com.disney.wdpro.opp.dine.common.data.config.MobileOrderMenuDisclaimers;
import com.disney.wdpro.opp.dine.common.ext.MenuProductUtils;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowOffer;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityMenu;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuCategory;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.wrapper.VNVenueWrapper;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuFooterDisclaimer;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuProductCopyModel;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityDetailRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityPickUpTimeCopyModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityPickUpTimeRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FeaturedCategoryRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuCategoryGridCopyModel;
import com.disney.wdpro.opp.dine.ui.model.MenuCategoryMessageRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuCategoryRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuFeaturedProductRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuGridCategoryRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.MenuSubCategoryRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.RestaurantRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.VenueRecyclerModel;
import com.disney.wdpro.opp.dine.util.MenuFooterDisclaimerMapper;
import com.disney.wdpro.opp.dine.util.OppDineArrivalWindowOrderUtils;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.google.common.base.k;
import com.google.common.base.y;
import com.google.common.collect.g2;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class RecyclerModelMapper {
    private static final String FACILITY_LOCATION_FORMATTER_SEPARATOR = ", ";

    public static String buildFacilityLocationFormattedString(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        boolean zB = y.b(str);
        boolean zB2 = y.b(str2);
        if (!zB) {
            sb.append(str);
        }
        if (!zB2) {
            if (!zB) {
                sb.append(FACILITY_LOCATION_FORMATTER_SEPARATOR);
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    protected static MenuCategoryMessageRecyclerModel createMenuCategoryMessageRecyclerModel(MenuCategory menuCategory) {
        Collection productList = menuCategory.getProductList();
        Collection subCategoryList = menuCategory.getSubCategoryList();
        String messageTitle = menuCategory.getMessageTitle();
        String messageBody = menuCategory.getMessageBody();
        if (y.b(messageTitle)) {
            return null;
        }
        return new MenuCategoryMessageRecyclerModel(messageTitle, messageBody, CollectionUtils.isNullOrEmpty(productList) && CollectionUtils.isNullOrEmpty(subCategoryList));
    }

    private static boolean mapDomainCategoryToRecyclerModel(MenuRecyclerModelWrapper.Builder builder, int i, MenuCategory menuCategory, MenuProductCopyModel menuProductCopyModel) {
        Collection productList = menuCategory.getProductList();
        Collection<MenuCategory> subCategoryList = menuCategory.getSubCategoryList();
        String name = menuCategory.getName();
        MenuCategoryMessageRecyclerModel menuCategoryMessageRecyclerModelCreateMenuCategoryMessageRecyclerModel = createMenuCategoryMessageRecyclerModel(menuCategory);
        if (!CollectionUtils.isNullOrEmpty(productList)) {
            int size = productList.size();
            ArrayList arrayList = new ArrayList(size);
            Iterator it = productList.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                MenuProductCopyModel menuProductCopyModel2 = menuProductCopyModel;
                arrayList.add(mapDomainProductToRecyclerModel((MenuProduct) it.next(), menuCategory.getId(), null, name, i2, size, menuCategory.isFeatured(), menuProductCopyModel2));
                i2++;
                menuProductCopyModel = menuProductCopyModel2;
            }
            builder.addCategoryAndItems(new MenuCategoryRecyclerModel(i, name, size), arrayList, menuCategoryMessageRecyclerModelCreateMenuCategoryMessageRecyclerModel);
            return true;
        }
        if (CollectionUtils.isNullOrEmpty(subCategoryList)) {
            if (menuCategoryMessageRecyclerModelCreateMenuCategoryMessageRecyclerModel == null) {
                return false;
            }
            builder.addCategoryWithMessageRecyclerModel(new MenuCategoryRecyclerModel(i, name, 0), menuCategoryMessageRecyclerModelCreateMenuCategoryMessageRecyclerModel);
            return true;
        }
        int size2 = subCategoryList.size();
        ArrayList arrayList2 = new ArrayList(size2);
        for (MenuCategory menuCategory2 : subCategoryList) {
            arrayList2.add(new MenuSubCategoryRecyclerModel(menuCategory2.getId(), menuCategory2.getName(), menuCategory2.getProductList().size(), name));
        }
        builder.addCategoryWithSubCategoryRecyclerModel(new MenuCategoryRecyclerModel(i, name, size2), arrayList2, menuCategoryMessageRecyclerModelCreateMenuCategoryMessageRecyclerModel);
        return true;
    }

    public static FacilityDetailRecyclerModel mapDomainFacilityToDetailRecyclerModel(Facility facility) {
        boolean z = facility == null;
        String strBuildFacilityLocationFormattedString = !z ? buildFacilityLocationFormattedString(facility.getLocationParkResort(), facility.getLocationLandArea()) : null;
        String name = z ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : facility.getName();
        if (z) {
            strBuildFacilityLocationFormattedString = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        return new FacilityDetailRecyclerModel(name, strBuildFacilityLocationFormattedString, false, OppDineUtils.getMealPeriodName(facility));
    }

    public static FacilityPickUpTimeRecyclerModel mapDomainFacilityToRecyclerModel(Facility facility, OppTimeFormatter oppTimeFormatter, ArrivalWindow arrivalWindow, FacilityPickUpTimeCopyModel facilityPickUpTimeCopyModel) {
        FacilityPickUpTimeRecyclerModel.Builder builder = new FacilityPickUpTimeRecyclerModel.Builder();
        if (arrivalWindow == null || !arrivalWindow.hasArrivalWindowOffer()) {
            builder.setPickUpEndTime(OppDineUtils.getMealPeriodEndTime(facility, oppTimeFormatter));
        } else {
            ArrivalWindowOffer arrivalWindowOffer = arrivalWindow.getFrozenArrivalWindow().getArrivalWindowOffer();
            Date arrivalWindowTimestampToDate = OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(arrivalWindowOffer.getStartDateTime(), oppTimeFormatter);
            Date arrivalWindowTimestampToDate2 = OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(arrivalWindowOffer.getEndDateTime(), oppTimeFormatter);
            g2 arrivalWindowTimeRange = OppDineArrivalWindowOrderUtils.getArrivalWindowTimeRange(arrivalWindowTimestampToDate, arrivalWindowTimestampToDate2, arrivalWindowOffer.getEarlyGracePeriod(), arrivalWindowOffer.getLateGracePeriod());
            if (arrivalWindowTimeRange == null || !arrivalWindowTimeRange.e(Long.valueOf(oppTimeFormatter.getDestinationTimeInMillis()))) {
                builder.setPickUpStartTime(arrivalWindowTimestampToDate);
            }
            builder.setPickUpEndTime(arrivalWindowTimestampToDate2).setArrivalWindowEnabled(true);
        }
        builder.setCopyModel(facilityPickUpTimeCopyModel);
        return builder.build();
    }

    private static FeaturedCategoryRecyclerModel mapDomainFeaturedCategory(MenuCategory menuCategory, int i) {
        int i2;
        if (menuCategory == null || !menuCategory.isFeatured()) {
            return null;
        }
        FeaturedCategoryRecyclerModel featuredCategoryRecyclerModel = new FeaturedCategoryRecyclerModel(menuCategory.getName());
        Collection<MenuProduct> productList = menuCategory.getProductList();
        int size = productList.size();
        int i3 = 1;
        for (MenuProduct menuProduct : productList) {
            if (menuProduct.isAvailable()) {
                i2 = i;
                featuredCategoryRecyclerModel.addProduct(mapDomainFeaturedProductToRecyclerModel(menuProduct, menuCategory.getId(), menuCategory.getName(), i3, size, i2));
                i3++;
            } else {
                i2 = i;
            }
            i = i2;
        }
        return featuredCategoryRecyclerModel;
    }

    private static MenuFeaturedProductRecyclerModel mapDomainFeaturedProductToRecyclerModel(MenuProduct menuProduct, String str, String str2, int i, int i2, int i3) {
        return new MenuFeaturedProductRecyclerModel.Builder().setId(menuProduct.getId()).setTitle(menuProduct.getName()).setPrice(menuProduct.getPrice()).setItemPositionAccessibility(i).setTotalItemsAccessibility(i2).setImageUrl(menuProduct.getDetailImageUrl()).setShowDefaultImageIfEmpty(true).setCategoryName(str2).setCategoryId(str).setFeatured(true).setIconDisclaimers(MenuProductUtils.filterIconDisclaimers(menuProduct)).setGifLoopCount(i3).setAvailable(menuProduct.isAvailable()).build();
    }

    public static MenuRecyclerModelWrapper mapDomainMenuToRecyclerModel(FacilityMenu facilityMenu, Facility facility, OppTimeFormatter oppTimeFormatter, ArrivalWindow arrivalWindow, boolean z, MenuFooterDisclaimer menuFooterDisclaimer, MenuFooterDisclaimerMapper menuFooterDisclaimerMapper, MobileOrderMenuDisclaimers mobileOrderMenuDisclaimers, FacilityPickUpTimeCopyModel facilityPickUpTimeCopyModel, MenuProductCopyModel menuProductCopyModel, MenuCategoryGridCopyModel menuCategoryGridCopyModel, int i) {
        MenuRecyclerModelWrapper.Builder builder = new MenuRecyclerModelWrapper.Builder();
        ArrayList arrayListI = n1.i();
        ArrayList arrayListI2 = n1.i();
        FeaturedCategoryRecyclerModel featuredCategoryRecyclerModelMapDomainFeaturedCategory = null;
        int i2 = 0;
        for (MenuCategory menuCategory : facilityMenu.getMenuCategories()) {
            if (menuCategory.isFeatured()) {
                featuredCategoryRecyclerModelMapDomainFeaturedCategory = mapDomainFeaturedCategory(menuCategory, i);
            } else if (mapDomainCategoryToRecyclerModel(builder, i2, menuCategory, menuProductCopyModel)) {
                String name = menuCategory.getName();
                String lottieUrl = menuCategory.getLottieUrl();
                String id = menuCategory.getId();
                arrayListI.add(new MenuGridCategoryRecyclerModel(name, i2, lottieUrl, id));
                arrayListI2.add(new MenuTabModel(name, lottieUrl, id));
                i2++;
            }
        }
        List arrayList = new ArrayList();
        if (mobileOrderMenuDisclaimers != null && mobileOrderMenuDisclaimers.getDisabledDisclaimers() != null) {
            arrayList = mobileOrderMenuDisclaimers.getDisabledDisclaimers();
        }
        MenuRecyclerModelWrapper.Builder featuredCategoryRecyclerModel = builder.setFeaturedCategoryRecyclerModel(featuredCategoryRecyclerModelMapDomainFeaturedCategory);
        if (arrayListI.size() <= 1) {
            arrayListI = new ArrayList();
        }
        MenuRecyclerModelWrapper.Builder gridCategories = featuredCategoryRecyclerModel.setGridCategories(arrayListI);
        if (arrayListI2.size() <= 1) {
            arrayListI2 = new ArrayList();
        }
        return gridCategories.setTabCategories(arrayListI2).setFacilityDetailRecyclerModel(mapDomainFacilityToDetailRecyclerModel(facility)).setFacilityPickUpTimeRecyclerModel(mapDomainFacilityToRecyclerModel(facility, oppTimeFormatter, arrivalWindow, facilityPickUpTimeCopyModel)).setShowAllCategoriesEnabled(z).setMenuDisclaimers(menuFooterDisclaimerMapper.mapDisclaimerToRecyclerModel(facilityMenu.getDisclaimers(), menuFooterDisclaimer, arrayList)).setMenuCategoryGridCopyModel(menuCategoryGridCopyModel).build();
    }

    public static MenuProductRecyclerModel mapDomainProductToRecyclerModel(MenuProduct menuProduct, String str, String str2, String str3, int i, int i2, boolean z, MenuProductCopyModel menuProductCopyModel) {
        return new MenuProductRecyclerModel.Builder().setId(menuProduct.getId()).setTitle(menuProduct.getName()).setDescription(menuProduct.getShortDescription()).setPrice(menuProduct.getPrice()).setDinePlanSnack(menuProduct.isDinePlanSnack()).setItemPositionAccessibility(i).setTotalItemsAccessibility(i2).setImageUrl(menuProduct.getUpsellImageUrl()).setCategoryName(str2).setCategoryId(str).setParentCategoryName(str3).setFeatured(z).setIconDisclaimers(MenuProductUtils.filterIconDisclaimers(menuProduct)).setMenuProductCopyModel(menuProductCopyModel).setAvailable(menuProduct.isAvailable()).build();
    }

    public static List<VenueRecyclerModel> mapVNVenueWrapperToRecyclerModel(List<VNVenueWrapper> list) {
        return n1.o(list, new k<VNVenueWrapper, VenueRecyclerModel>() { // from class: com.disney.wdpro.opp.dine.service.manager.RecyclerModelMapper.2
            public VenueRecyclerModel apply(VNVenueWrapper vNVenueWrapper) {
                if (vNVenueWrapper == null) {
                    return null;
                }
                return new VenueRecyclerModel(vNVenueWrapper, vNVenueWrapper.getVenueName(), vNVenueWrapper.getVenueImageUrl());
            }
        });
    }

    public static List<RestaurantRecyclerModel> mapDomainFacilityToRecyclerModel(List<Facility> list) {
        return n1.o(list, new k<Facility, RestaurantRecyclerModel>() { // from class: com.disney.wdpro.opp.dine.service.manager.RecyclerModelMapper.1
            public RestaurantRecyclerModel apply(Facility facility) {
                if (facility == null) {
                    return null;
                }
                return new RestaurantRecyclerModel(facility.getId(), facility.getName(), facility.getLocationLandArea(), facility.getImageUrl());
            }
        });
    }
}

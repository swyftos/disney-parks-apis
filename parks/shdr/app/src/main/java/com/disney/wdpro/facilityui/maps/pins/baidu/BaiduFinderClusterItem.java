package com.disney.wdpro.facilityui.maps.pins.baidu;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.model.LatLng;
import com.bumptech.glide.Glide;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.facilityui.FacilityUIComponent;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.util.FacilityConstantsKt;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.POICloseStatusIcon;
import com.disney.wdpro.support.acp.model.ZootopiaLandEntryExitEntity;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.views.FontTextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BaiduFinderClusterItem implements FinderClusterItem, ClusterItem {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private ACPUtils acpUtils;
    private AuthenticationManager authenticationManager;
    private ArrayList<FinderItem> facilities;
    private FinderItem facility;
    private String facilityId;
    private FacilityStatusRule facilityStatusRule;
    private FacilityType facilityType;
    private FacilityTypeContainer facilityTypeContainer;
    private boolean isShowStandbyTag;
    public String mapDisableIcon;
    public String mapIcon;
    private View markerView;
    private SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;
    private boolean select;
    private String subType;
    private boolean useFacilityPin;
    private WaitTimesEvent waitTimesEvent;
    private String zootopiaLandWaitTimeCheckValue = "0";
    private String zootopiaLandEntryFacilityID = "attWestZootopiaLandEntry;";
    private String zootopiaLandExitFacilityID = "attEastZootopiaLandExit;";
    private String zootopiaLandNameCopy = HttpClient.ENDFLAG;
    private String zootopiaLandEntryCopy = "Entry";
    private String zootopiaLandExitCopy = "Exit";
    private final String club33Id = "tourClub33";

    public BaiduFinderClusterItem(List<FinderItem> list, View view, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityStatusRule facilityStatusRule, ACPUtils aCPUtils, AuthenticationManager authenticationManager, FacilityUIComponent facilityUIComponent) {
        this.facilities = new ArrayList<>(list);
        this.markerView = view;
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
        this.facilityStatusRule = facilityStatusRule;
        this.acpUtils = aCPUtils;
        this.authenticationManager = authenticationManager;
        this.facilityTypeContainer = facilityUIComponent.getFacilityTypeContainer();
        redrawView(view);
    }

    public BaiduFinderClusterItem(List<FinderItem> list, View view, boolean z, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityStatusRule facilityStatusRule, ACPUtils aCPUtils, AuthenticationManager authenticationManager, FacilityUIComponent facilityUIComponent) {
        this.facilities = new ArrayList<>(list);
        this.markerView = view;
        this.select = z;
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
        this.facilityStatusRule = facilityStatusRule;
        this.acpUtils = aCPUtils;
        this.authenticationManager = authenticationManager;
        this.facilityTypeContainer = facilityUIComponent.getFacilityTypeContainer();
        redrawView(view);
    }

    private String getCloseStatus(FinderItem finderItem) {
        return this.facilityStatusRule.getDetailStatus(finderItem, this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), this.schedulesAndWaitTimesWrapper.getSchedulesEvent()).toString();
    }

    private boolean getPoiCloseToggleOn() {
        POICloseStatusIcon poiCloseStatusIcon = this.acpUtils.getPoiCloseStatusIcon();
        return poiCloseStatusIcon != null && poiCloseStatusIcon.getToggleOn();
    }

    private void initData(Context context) {
        this.useFacilityPin = true;
        if (isPinStack()) {
            this.facility = getFacilities().get(0);
        } else {
            this.facility = getFacility();
        }
        this.facilityId = this.facility.getId();
        this.facilityType = this.facility.getFacilityType();
        this.subType = this.facility.getSubType();
        this.mapIcon = this.facility.getMapIcon();
        this.mapDisableIcon = this.facility.getMapDisableIcon();
        this.isShowStandbyTag = this.facilityType.getType() != null && PropertyUtil.getDSPStatus(this.facility, context);
    }

    private void initEntranceExitPinView(Context context, FinderItem finderItem, boolean z, String str, String str2, FrameLayout frameLayout) {
        boolean zIsEntryFacility = isEntryFacility(finderItem.getId());
        WaitTimesEvent waitTimesEvent = this.waitTimesEvent;
        String waitTimeStringForFacility = "";
        if (waitTimesEvent != null && !this.zootopiaLandWaitTimeCheckValue.equals(waitTimesEvent.getWaitTimeStringForFacility(finderItem.getId()))) {
            waitTimeStringForFacility = this.waitTimesEvent.getWaitTimeStringForFacility(finderItem.getId());
        }
        showWaitTimeExitEntranceMarker(context, finderItem, z, !zIsEntryFacility, str, str2, waitTimeStringForFacility, frameLayout);
        ((FrameLayout) frameLayout.findViewById(R.id.pinEntranceExitCL)).setBackgroundResource(z ? R.drawable.map_pin_bg_select : R.drawable.map_pin_bg_unselect);
    }

    private void initLeftTopImageView(ImageView imageView, FinderItem finderItem) {
        List<String> toDayPlanFacilityIds = FinderUtils.INSTANCE.getToDayPlanFacilityIds();
        if (!this.authenticationManager.isUserAuthenticated() || CollectionsUtils.isNullOrEmpty(toDayPlanFacilityIds) || (!toDayPlanFacilityIds.contains(finderItem.getId()) && !toDayPlanFacilityIds.contains(finderItem.getAncestorFacilityId()))) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        String myPlanPinIcon = this.acpUtils.getFinderConfiguration().getMyPlanPinIcon();
        if (TextUtils.isEmpty(myPlanPinIcon)) {
            return;
        }
        Glide.with(imageView.getContext()).load(myPlanPinIcon).into(imageView);
    }

    private void initMarkerIcon(int i, ImageView imageView, FontTextView fontTextView, FrameLayout frameLayout, boolean z) {
        imageView.setVisibility(8);
        fontTextView.setVisibility(0);
        frameLayout.setBackgroundResource(z ? R.drawable.ic_pin_select : R.drawable.ic_pin_unselect);
        fontTextView.setTextColor(z ? -1 : ContextCompat.getColor(fontTextView.getContext(), com.disney.wdpro.support.R.color.shdr_mulan_gray));
        fontTextView.setTextFont(i);
        fontTextView.setPadding(i == com.disney.wdpro.support.R.string.icon_standby_pass ? 5 : 0, 0, 0, 0);
    }

    private void initMarkerResource(FrameLayout frameLayout, ImageView imageView, boolean z, int i, int i2) {
        frameLayout.setBackgroundResource(z ? R.drawable.ic_pin_select : R.drawable.ic_pin_unselect);
        if (!z) {
            i = i2;
        }
        imageView.setImageResource(i);
    }

    private void initRightTopImageView(ImageView imageView, FinderItem finderItem) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        if (!isShowCloseIcon(finderItem)) {
            if (!isShowDspIcon(finderItem, imageView.getContext())) {
                imageView.setVisibility(8);
                return;
            }
            int dimensionPixelSize = imageView.getContext().getResources().getDimensionPixelSize(com.disney.wdpro.support.R.dimen.margin_xxlarge);
            int dimensionPixelSize2 = imageView.getContext().getResources().getDimensionPixelSize(com.disney.wdpro.support.R.dimen.margin_20);
            layoutParams.height = dimensionPixelSize;
            layoutParams.width = dimensionPixelSize;
            layoutParams.setMargins(dimensionPixelSize2, 0, 0, 0);
            imageView.setVisibility(0);
            imageView.setLayoutParams(layoutParams);
            imageView.setImageResource(R.drawable.icon_map_poi_dsp);
            return;
        }
        int dimensionPixelSize3 = imageView.getContext().getResources().getDimensionPixelSize(com.disney.wdpro.support.R.dimen.margin_16);
        int dimensionPixelSize4 = imageView.getContext().getResources().getDimensionPixelSize(com.disney.wdpro.support.R.dimen.margin_6);
        int dimensionPixelSize5 = imageView.getContext().getResources().getDimensionPixelSize(com.disney.wdpro.support.R.dimen.margin_32);
        layoutParams.height = dimensionPixelSize3;
        layoutParams.width = dimensionPixelSize3;
        layoutParams.topMargin = dimensionPixelSize4;
        layoutParams.setMargins(dimensionPixelSize5, dimensionPixelSize4, 0, 0);
        imageView.setVisibility(0);
        imageView.setLayoutParams(layoutParams);
        String icon = this.acpUtils.getPoiCloseStatusIcon().getIcon();
        if (TextUtils.isEmpty(icon)) {
            imageView.setImageDrawable(ContextCompat.getDrawable(imageView.getContext(), R.drawable.icon_map_poi_close));
        } else {
            Glide.with(imageView.getContext()).load(icon).into(imageView);
        }
    }

    private void initZootopiaLandEntryExitFacilitySetting(ZootopiaLandEntryExitEntity zootopiaLandEntryExitEntity) {
        if (zootopiaLandEntryExitEntity == null) {
            return;
        }
        if (!TextUtils.isEmpty(zootopiaLandEntryExitEntity.getEntryWaittimeCheckValue())) {
            this.zootopiaLandWaitTimeCheckValue = zootopiaLandEntryExitEntity.getEntryWaittimeCheckValue();
        }
        if (!TextUtils.isEmpty(zootopiaLandEntryExitEntity.getLandEntryFacilityID())) {
            this.zootopiaLandEntryFacilityID = zootopiaLandEntryExitEntity.getLandEntryFacilityID();
        }
        if (!TextUtils.isEmpty(zootopiaLandEntryExitEntity.getLandEntryFacilityID())) {
            this.zootopiaLandExitFacilityID = zootopiaLandEntryExitEntity.getLandExitFacilityID();
        }
        if (!TextUtils.isEmpty(zootopiaLandEntryExitEntity.getLandNameCopy())) {
            this.zootopiaLandNameCopy = zootopiaLandEntryExitEntity.getLandNameCopy();
        }
        if (!TextUtils.isEmpty(zootopiaLandEntryExitEntity.getEntryCopy())) {
            this.zootopiaLandEntryCopy = zootopiaLandEntryExitEntity.getEntryCopy();
        }
        if (TextUtils.isEmpty(zootopiaLandEntryExitEntity.getExitCopy())) {
            return;
        }
        this.zootopiaLandExitCopy = zootopiaLandEntryExitEntity.getExitCopy();
    }

    private boolean isEntryFacility(String str) {
        return str.equals(this.zootopiaLandEntryFacilityID) || str.contains(this.zootopiaLandEntryFacilityID);
    }

    private boolean isExitEntryFacility(FinderItem finderItem) {
        return isExitFacility(finderItem.getId()) || isEntryFacility(finderItem.getId());
    }

    private boolean isExitFacility(String str) {
        return str.equals(this.zootopiaLandExitFacilityID) || str.contains(this.zootopiaLandExitFacilityID);
    }

    private boolean isShowCloseIcon(FinderItem finderItem) {
        return (isExitFacility(finderItem.getId()) || !getPoiCloseToggleOn() || TextUtils.isEmpty(getCloseStatus(finderItem))) ? false : true;
    }

    private boolean isShowDspIcon(FinderItem finderItem, Context context) {
        return PropertyUtil.getDSPHiddenType(finderItem, context) == 1;
    }

    private void loadMarkerIcon(Context context, int i, ImageView imageView, String str) {
        Glide.with(context).load(str).placeholder(i).error(i).into(imageView);
    }

    private void loadMarkerIconWithGlide(Context context, ImageView imageView, String str) {
        Glide.with(context).load(str).into(imageView);
    }

    private View redrawView(View view) {
        int pinStackDefaultIcon;
        WaitTimesEvent waitTimesEvent;
        initData(view.getContext());
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.defaultMarkerView);
        ImageView imageView = (ImageView) frameLayout.findViewById(R.id.right_top_img);
        ImageView imageView2 = (ImageView) frameLayout.findViewById(R.id.left_top_img);
        ImageView imageView3 = (ImageView) frameLayout.findViewById(R.id.img_facility_type);
        ImageView imageView4 = (ImageView) frameLayout.findViewById(R.id.selected_img_facility_type);
        FontTextView fontTextView = (FontTextView) frameLayout.findViewById(R.id.font_facility_type);
        FrameLayout frameLayout2 = (FrameLayout) frameLayout.findViewById(R.id.layout_facility_type);
        FrameLayout frameLayout3 = (FrameLayout) view.findViewById(R.id.waitTimeMarkerView);
        TextView textView = (TextView) frameLayout3.findViewById(R.id.txt_number);
        TextView textView2 = (TextView) frameLayout3.findViewById(R.id.txt_label);
        TextView textView3 = (TextView) frameLayout3.findViewById(R.id.txt_header);
        FrameLayout frameLayout4 = (FrameLayout) frameLayout3.findViewById(R.id.wait_time_root);
        AppCompatImageView appCompatImageView = (AppCompatImageView) frameLayout3.findViewById(R.id.wait_time_dsp_img);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) frameLayout3.findViewById(R.id.left_top_img);
        textView.setTypeface(DisneyFonts.getAvenirHeavyTypeface(view.getContext()), 1);
        textView2.setTypeface(DisneyFonts.getAvenirBlackTypeface(view.getContext()));
        FrameLayout frameLayout5 = (FrameLayout) view.findViewById(R.id.desMarkerView);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.des_marker_ll);
        TextView textView4 = (TextView) frameLayout5.findViewById(R.id.pin_img_facility_type);
        ImageView imageView5 = (ImageView) frameLayout5.findViewById(R.id.left_top_img);
        FrameLayout frameLayout6 = (FrameLayout) view.findViewById(R.id.entryExitView);
        frameLayout.setVisibility(8);
        frameLayout3.setVisibility(8);
        frameLayout5.setVisibility(8);
        frameLayout6.setVisibility(8);
        this.waitTimesEvent = this.schedulesAndWaitTimesWrapper.getWaitTimesEvent();
        if (!this.isShowStandbyTag && TextUtils.isEmpty(getCloseStatus(this.facility)) && (waitTimesEvent = this.waitTimesEvent) != null && waitTimesEvent.isWaitTimesSuccess()) {
            this.useFacilityPin = !this.facilityStatusRule.waitTimeDisplayable(this.facility, this.waitTimesEvent, this.schedulesAndWaitTimesWrapper.getSchedulesEvent());
        }
        if (isExitEntryFacility(this.facility)) {
            frameLayout.setVisibility(8);
            frameLayout3.setVisibility(8);
            frameLayout5.setVisibility(8);
            frameLayout6.setVisibility(0);
            initZootopiaLandEntryExitFacilitySetting(this.acpUtils.getZootopiaLandEntryExit());
            initEntranceExitPinView(view.getContext(), this.facility, this.select, this.mapIcon, this.mapDisableIcon, frameLayout6);
        } else if (this.isShowStandbyTag && TextUtils.isEmpty(this.facilityStatusRule.getDetailStatus(this.facility, this.waitTimesEvent, this.schedulesAndWaitTimesWrapper.getSchedulesEvent()))) {
            frameLayout.setVisibility(8);
            frameLayout5.setVisibility(0);
            frameLayout3.setVisibility(8);
            frameLayout6.setVisibility(8);
            initLeftTopImageView(imageView5, this.facility);
            showDesTypePinView(view.getContext(), this.select, textView4, linearLayout);
        } else if (this.useFacilityPin) {
            frameLayout.setVisibility(0);
            frameLayout5.setVisibility(8);
            frameLayout3.setVisibility(8);
            frameLayout6.setVisibility(8);
            if (this.facilityType.getType() != null) {
                int finderIcon = (this.facilityType.isGuestService() && isPinStack() && (pinStackDefaultIcon = this.facilityTypeContainer.getPinStackDefaultIcon(this.facilityType.getTitle())) != -1) ? pinStackDefaultIcon : this.facilityType.getFinderIcon();
                initRightTopImageView(imageView, this.facility);
                initLeftTopImageView(imageView2, this.facility);
                showDefaultPinView(view.getContext(), this.facilityType, this.subType, this.facilityId, finderIcon, this.select, this.mapIcon, this.mapDisableIcon, imageView3, imageView4, fontTextView, frameLayout2);
            }
        } else {
            frameLayout.setVisibility(8);
            frameLayout5.setVisibility(8);
            frameLayout3.setVisibility(0);
            frameLayout6.setVisibility(8);
            showWaitTimeTypePinView(view.getContext(), this.select, this.facility, this.waitTimesEvent.getWaitTimeStringForFacility(this.facilityId), textView, textView2, textView3, frameLayout4, appCompatImageView, appCompatImageView2);
        }
        view.invalidate();
        return view;
    }

    private void showDefaultPinView(Context context, FacilityType facilityType, String str, String str2, int i, boolean z, String str3, String str4, ImageView imageView, ImageView imageView2, FontTextView fontTextView, FrameLayout frameLayout) {
        fontTextView.setVisibility(8);
        boolean z2 = false;
        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            imageView2.setVisibility(z ? 0 : 8);
            imageView.setVisibility(z ? 8 : 0);
            if (facilityType.getType().equals(FacilityType.FacilityTypes.TOURS) && str2.contains("tourClub33")) {
                loadMarkerIcon(context, R.drawable.club33, imageView2, str3);
                loadMarkerIcon(context, R.drawable.club33_dark, imageView, str4);
            } else if (TextUtils.isEmpty(str) || !str.equalsIgnoreCase(FacilityConstantsKt.DESIGNATED_SMOKING_AREA)) {
                loadMarkerIconWithGlide(context, imageView2, str3);
                loadMarkerIconWithGlide(context, imageView, str4);
            } else {
                loadMarkerIcon(context, R.drawable.ic_smoking_select, imageView2, str3);
                loadMarkerIcon(context, R.drawable.ic_smoking, imageView, str4);
            }
            frameLayout.setBackgroundResource(z ? R.drawable.ic_pin_select : R.drawable.ic_pin_unselect);
            return;
        }
        imageView2.setVisibility(0);
        imageView.setVisibility(8);
        if (!TextUtils.isEmpty(str) && (str.equals(FacilityConstantsKt.DISABILITY_ACCESS) || str.equals(FacilityConstantsKt.HOTEL_DISABILITIES_SERVICES) || str.equals(FacilityConstantsKt.SERVICES_FOR_DISABILITIES))) {
            z2 = true;
        }
        if (facilityType.getType().equals(FacilityType.FacilityTypes.SHOPPING)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.ic_shop_select, R.drawable.shop);
            return;
        }
        if (facilityType.getType().equals(FacilityType.FacilityTypes.DINING)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.ic_restaurant_select, R.drawable.restaurant);
            return;
        }
        if (facilityType.getType().equals(FacilityType.FacilityTypes.TOURS)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.ic_disney_tours_select, R.drawable.ic_disney_tours_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equals(FacilityConstantsKt.CHARACTRES)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.ic_characters_select, R.drawable.ic_characters_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equals(FacilityConstantsKt.FACIAL_SCAN)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.ic_facial_scan_select, R.drawable.ic_facial_scan_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equals(FacilityConstantsKt.ACCESSIBILITY_RIDES)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.rides_entertainment_select, R.drawable.rides_entertainment_unselect);
            return;
        }
        if (z2) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.disability_access_service_select, R.drawable.disability_access_service_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equals(FacilityConstantsKt.GUIDE_DOG)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.guide_dog_select, R.drawable.guide_dog_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equals(FacilityConstantsKt.DIETARY_REQUESTS)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.dietary_requests_select, R.drawable.dietary_requests_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equals(FacilityConstantsKt.HOTEL_SHUTTLE)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.hotel_shuttle_select, R.drawable.hotel_shuttle_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equals(FacilityConstantsKt.SIGN_LANGUAGE)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.sign_language_select, R.drawable.sign_language_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equals(FacilityConstantsKt.STROLLER_PARKING)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.stroller_parking_select, R.drawable.stroller_parking_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equals(FacilityConstantsKt.TACTILE_MAPS)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.tactile_maps_select, R.drawable.tactile_maps_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equals(FacilityConstantsKt.ASSISTED_LISTENING)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.assisted_listening_select, R.drawable.assisted_listening_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equals(FacilityConstantsKt.PRE_ARRIVAL_NOTICE)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.pre_arrival_notice_select, R.drawable.pre_arrival_notice_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equals(FacilityConstantsKt.DRINKING_FOUNTAINS)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.drinking_fountains_select, R.drawable.drinking_fountains_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str2) && str2.equals(FacilityConstantsKt.DISNEY_HOTEL)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.hotel_select, R.drawable.hotel_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str2) && str2.equals(FacilityConstantsKt.TOY_STORY_HOTEL)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.hotel_select, R.drawable.hotel_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equals(FacilityConstantsKt.PARKING)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.parking_select, R.drawable.parking_unselect);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase(FacilityConstantsKt.DESIGNATED_SMOKING_AREA)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.ic_smoking_select, R.drawable.ic_smoking);
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equals(FacilityConstantsKt.STANDBY_PASS)) {
            initMarkerIcon(i, imageView2, fontTextView, frameLayout, z);
        } else if (facilityType.getType().equals(FacilityType.FacilityTypes.GUEST_SERVICES)) {
            initMarkerResource(frameLayout, imageView2, z, R.drawable.ic_guest_service_select, R.drawable.ic_guest_service_unselect);
        } else {
            initMarkerIcon(i, imageView2, fontTextView, frameLayout, z);
        }
    }

    private void showDesTypePinView(Context context, boolean z, TextView textView, LinearLayout linearLayout) {
        textView.setTextColor(context.getResources().getColor(z ? com.disney.wdpro.support.R.color.white : com.disney.wdpro.support.R.color.shdr_mulan_gray));
        linearLayout.setBackgroundResource(z ? R.drawable.map_pin_bg_select : R.drawable.map_pin_bg_unselect);
        textView.setTypeface(ResourcesCompat.getFont(context, com.disney.wdpro.support.R.font.icomoon));
    }

    private void showWaitTimeExitEntranceMarker(Context context, FinderItem finderItem, boolean z, boolean z2, String str, String str2, String str3, FrameLayout frameLayout) {
        boolean zIsEmpty = TextUtils.isEmpty(str3);
        AppCompatImageView appCompatImageView = (AppCompatImageView) frameLayout.findViewById(R.id.pinEntranceExitIcon);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) frameLayout.findViewById(R.id.selectedPinEntranceExitIcon);
        TextView textView = (TextView) frameLayout.findViewById(R.id.pinEntranceTitleTv);
        TextView textView2 = (TextView) frameLayout.findViewById(R.id.pinEntranceLabelTv);
        TextView textView3 = (TextView) frameLayout.findViewById(R.id.waitTimeTv);
        TextView textView4 = (TextView) frameLayout.findViewById(R.id.waitTimeLabelTv);
        ImageView imageView = (ImageView) frameLayout.findViewById(R.id.left_top_img);
        ImageView imageView2 = (ImageView) frameLayout.findViewById(R.id.labelIv);
        textView3.setTypeface(DisneyFonts.getAvenirHeavyTypeface(frameLayout.getContext()), 1);
        textView4.setTypeface(DisneyFonts.getAvenirBlackTypeface(frameLayout.getContext()));
        int i = 8;
        if (z) {
            appCompatImageView.setVisibility(8);
            appCompatImageView2.setVisibility((zIsEmpty || z2) ? 0 : 8);
        } else {
            appCompatImageView.setVisibility((zIsEmpty || z2) ? 0 : 8);
            appCompatImageView2.setVisibility(8);
        }
        textView.setVisibility(0);
        textView3.setVisibility((zIsEmpty || z2) ? 8 : 0);
        if (!zIsEmpty && !z2) {
            i = 0;
        }
        textView4.setVisibility(i);
        textView.setTextColor(context.getColor(z ? com.disney.wdpro.support.R.color.white : com.disney.wdpro.support.R.color.shdr_mulan_gray));
        textView2.setTextColor(context.getColor(z ? com.disney.wdpro.support.R.color.white : com.disney.wdpro.support.R.color.shdr_mulan_gray));
        textView3.setTextColor(context.getColor(z ? com.disney.wdpro.support.R.color.white : com.disney.wdpro.support.R.color.shdr_mulan_gray));
        textView4.setTextColor(context.getColor(z ? com.disney.wdpro.support.R.color.white : com.disney.wdpro.support.R.color.shdr_mulan_gray));
        textView.setText(this.zootopiaLandNameCopy);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(z2 ? this.zootopiaLandExitCopy : this.zootopiaLandEntryCopy);
        if (!zIsEmpty && !z2) {
            stringBuffer.append(context.getString(R.string.marker_entry_exit_common_min_header));
        }
        textView2.setText(stringBuffer);
        textView2.setVisibility(0);
        textView3.setText(TextUtils.isEmpty(str3) ? HttpClient.ENDFLAG : str3);
        loadMarkerIconWithGlide(context, appCompatImageView, str2);
        loadMarkerIconWithGlide(context, appCompatImageView2, str);
        initRightTopImageView(imageView2, finderItem);
        initLeftTopImageView(imageView, finderItem);
    }

    private void showWaitTimeTypePinView(Context context, boolean z, FinderItem finderItem, String str, TextView textView, TextView textView2, TextView textView3, FrameLayout frameLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2) {
        textView.setText(str);
        textView.setTextColor(context.getResources().getColor(z ? com.disney.wdpro.support.R.color.white : com.disney.wdpro.support.R.color.shdr_mulan_gray));
        textView3.setTextColor(context.getResources().getColor(z ? com.disney.wdpro.support.R.color.white : com.disney.wdpro.support.R.color.shdr_mulan_gray));
        textView2.setTextColor(context.getResources().getColor(z ? com.disney.wdpro.support.R.color.white : com.disney.wdpro.support.R.color.shdr_mulan_gray));
        frameLayout.setBackgroundResource(z ? R.drawable.map_pin_bg_select : R.drawable.map_pin_bg_unselect);
        appCompatImageView.setVisibility(isShowDspIcon(finderItem, context) ? 0 : 8);
        initLeftTopImageView(appCompatImageView2, this.facility);
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem
    public BitmapDescriptor getBitmapDescriptor() {
        return BitmapDescriptorFactory.fromView(this.markerView);
    }

    @Override // com.disney.wdpro.facilityui.maps.pins.FinderClusterItem
    public List<FinderItem> getFacilities() {
        return this.facilities;
    }

    @Override // com.disney.wdpro.facilityui.maps.pins.FinderClusterItem
    public FinderItem getFacility() {
        ArrayList<FinderItem> arrayList = this.facilities;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        return this.facilities.get(0);
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem
    public LatLng getPosition() {
        ArrayList<FinderItem> arrayList = this.facilities;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        return new LatLng(this.facilities.get(0).getLatitude(), this.facilities.get(0).getLongitude());
    }

    public String getTitle() {
        return isPinStack() ? "" : getFacility().getName();
    }

    public View getView() {
        return redrawView(this.markerView);
    }

    @Override // com.disney.wdpro.facilityui.maps.pins.FinderClusterItem
    public boolean isPinStack() {
        ArrayList<FinderItem> arrayList = this.facilities;
        return arrayList != null && arrayList.size() > 1;
    }

    @Override // com.disney.wdpro.facilityui.maps.pins.FinderClusterItem
    public boolean isSelect() {
        return this.select;
    }

    public void setSelect(boolean z) {
        this.select = z;
        if (z) {
            redrawView(this.markerView);
        }
    }
}

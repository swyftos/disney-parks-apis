package com.disney.wdpro.dlr.model.facetcategories;

import com.disney.wdpro.dlr.t;
import ro.a;
import ro.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public enum AccessibilityCategoryItem implements a {
    VIDEO_CAPTIONING(t.icon_reflective_captioning, t.video_captioning),
    REFLECTIVE_CAPTIONING(t.icon_reflective_captioning, t.reflective_captioning),
    HANDHELD_CAPTIONING(t.icon_handheld_captioning, t.handheld_captioning),
    AUDIO_DESCRIPTION(t.icon_audio_description, t.audio_description),
    SIGN_LANGUAGE(t.icon_sign_language, t.sign_language),
    ASSISTIVE_LISTENING(t.icon_hearing_impairment, t.assistive_listening),
    WHEELCHAIR_MAY_REMAIN(t.icon_wheelchair_accessibility, t.may_remain_wheelchair_access),
    AMBULATORY(t.icon_ambulatory, t.ambulatory),
    WHEELCHAIR_TRANSFER_FROM(t.icon_transfer_from_wheelchair, t.transfer_from_wheelchair_ecv),
    WHEELCHAIR_TRANSFER_TO(t.icon_transfer_to_wheelchair, t.transfer_to_wheelchair),
    MAY_REQUIRE_TRANSFER(t.icon_transfer_from_wheelchair, t.may_require_transfer),
    WHEELCHAIR_ACCESS_VEHICLE(t.icon_information, t.wheelchair_access_vehicle),
    TRANSFER_DEVICE_AVAILABLE(t.icon_information, t.transfer_device_available),
    DESIGNATED_TRANSFER_LOAD_AREAS(t.icon_information, t.designated_transfer_load_areas),
    TRANSFER_ACCESS_VEHICLE_AVAILABLE(t.icon_information, t.transfer_access_vehicle_available);

    private String displayString;
    private int iconResourceId;
    private int valueResourceId;

    AccessibilityCategoryItem(int i, int i2) {
        this.iconResourceId = i;
        this.valueResourceId = i2;
    }

    public String getDisplayString() {
        return this.displayString;
    }

    public j.a getFacetCategoryType() {
        return j.a.UNTYPED;
    }

    public int getIconResourceId() {
        return this.iconResourceId;
    }

    public int getValueResourceId() {
        return this.valueResourceId;
    }

    public void setDisplayString(String str) {
        this.displayString = str;
    }
}

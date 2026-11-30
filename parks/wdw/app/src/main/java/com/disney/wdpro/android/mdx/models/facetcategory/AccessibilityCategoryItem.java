package com.disney.wdpro.android.mdx.models.facetcategory;

import gp.a;
import gp.j;
import vk.k;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'VIDEO_CAPTIONING' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes33.dex */
public final class AccessibilityCategoryItem implements a {
    private static final /* synthetic */ AccessibilityCategoryItem[] $VALUES;
    public static final AccessibilityCategoryItem ACTION_ADVENTURE;
    public static final AccessibilityCategoryItem AMBULATORY;
    public static final AccessibilityCategoryItem ASSISTIVE_LISTENING;
    public static final AccessibilityCategoryItem AUDIO_DESCRIPTION;
    public static final AccessibilityCategoryItem CLASSIC_CHARACTERS_ENTERTAINMENTS;
    public static final AccessibilityCategoryItem DESIGNATED_TRANSFER_LOAD_AREAS;
    public static final AccessibilityCategoryItem DISNEY_CHANNEL;
    public static final AccessibilityCategoryItem DISNEY_PRINCESSES_ENTERTAINMENT;
    public static final AccessibilityCategoryItem FROZEN_ENTERTAINMENTS;
    public static final AccessibilityCategoryItem HANDHELD_CAPTIONING;
    public static final AccessibilityCategoryItem HOLIDAY_ENTERTAINMENT;
    public static final AccessibilityCategoryItem INDOOR;
    public static final AccessibilityCategoryItem MICKEY_AND_FRIENDS;
    public static final AccessibilityCategoryItem PIXAR_PALS_ENTERTAINMENTS;
    public static final AccessibilityCategoryItem REFLECTIVE_CAPTIONING;
    public static final AccessibilityCategoryItem SIGN_LANGUAGE;
    public static final AccessibilityCategoryItem STAR_WARS_ENTERTAINMENTS;
    public static final AccessibilityCategoryItem TRANSFER_ACCESS_VEHICLE_AVAILABLE;
    public static final AccessibilityCategoryItem TRANSFER_DEVICE_AVAILABLE;
    public static final AccessibilityCategoryItem TRANSLATION_DEVICES;
    public static final AccessibilityCategoryItem VIDEO_CAPTIONING;
    public static final AccessibilityCategoryItem WHEELCHAIR_ACCESS_VEHICLE;
    public static final AccessibilityCategoryItem WHEELCHAIR_MAY_REMAIN;
    public static final AccessibilityCategoryItem WHEELCHAIR_TRANSFER_FROM;
    public static final AccessibilityCategoryItem WHEELCHAIR_TRANSFER_THEN_VEHICLE;
    public static final AccessibilityCategoryItem WHEELCHAIR_TRANSFER_TO;
    private j.a categoryType;
    private String displayString;
    private int iconResourceId;
    private int valueResourceId;

    private static /* synthetic */ AccessibilityCategoryItem[] $values() {
        return new AccessibilityCategoryItem[]{VIDEO_CAPTIONING, REFLECTIVE_CAPTIONING, HANDHELD_CAPTIONING, AUDIO_DESCRIPTION, SIGN_LANGUAGE, ASSISTIVE_LISTENING, AMBULATORY, WHEELCHAIR_TRANSFER_TO, WHEELCHAIR_TRANSFER_FROM, WHEELCHAIR_TRANSFER_THEN_VEHICLE, WHEELCHAIR_ACCESS_VEHICLE, TRANSFER_DEVICE_AVAILABLE, DESIGNATED_TRANSFER_LOAD_AREAS, TRANSFER_ACCESS_VEHICLE_AVAILABLE, WHEELCHAIR_MAY_REMAIN, TRANSLATION_DEVICES, ACTION_ADVENTURE, CLASSIC_CHARACTERS_ENTERTAINMENTS, DISNEY_CHANNEL, DISNEY_PRINCESSES_ENTERTAINMENT, HOLIDAY_ENTERTAINMENT, INDOOR, MICKEY_AND_FRIENDS, PIXAR_PALS_ENTERTAINMENTS, STAR_WARS_ENTERTAINMENTS, FROZEN_ENTERTAINMENTS};
    }

    static {
        j.a aVar = j.a.UNTYPED;
        VIDEO_CAPTIONING = new AccessibilityCategoryItem("VIDEO_CAPTIONING", 0, aVar, k.icon_reflective_captioning, k.video_captioning);
        REFLECTIVE_CAPTIONING = new AccessibilityCategoryItem("REFLECTIVE_CAPTIONING", 1, aVar, k.icon_reflective_captioning, k.reflective_captioning);
        HANDHELD_CAPTIONING = new AccessibilityCategoryItem("HANDHELD_CAPTIONING", 2, aVar, k.icon_handheld_captioning, k.handheld_captioning);
        AUDIO_DESCRIPTION = new AccessibilityCategoryItem("AUDIO_DESCRIPTION", 3, aVar, k.icon_audio_description, k.audio_description);
        SIGN_LANGUAGE = new AccessibilityCategoryItem("SIGN_LANGUAGE", 4, aVar, k.icon_sign_language, k.sign_language);
        ASSISTIVE_LISTENING = new AccessibilityCategoryItem("ASSISTIVE_LISTENING", 5, aVar, k.icon_hearing_impairment, k.assistive_listening);
        AMBULATORY = new AccessibilityCategoryItem("AMBULATORY", 6, aVar, k.icon_ambulatory, k.ambulatory);
        WHEELCHAIR_TRANSFER_TO = new AccessibilityCategoryItem("WHEELCHAIR_TRANSFER_TO", 7, aVar, k.icon_transfer_to_wheelchair, k.transfer_to_wheelchair);
        WHEELCHAIR_TRANSFER_FROM = new AccessibilityCategoryItem("WHEELCHAIR_TRANSFER_FROM", 8, aVar, k.icon_transfer_from_wheelchair, k.transfer_from_wheelchair_ecv);
        WHEELCHAIR_TRANSFER_THEN_VEHICLE = new AccessibilityCategoryItem("WHEELCHAIR_TRANSFER_THEN_VEHICLE", 9, aVar, k.icon_transfer_to_wheelchair, k.transfer_from_wheelchair_then_vehicle);
        WHEELCHAIR_ACCESS_VEHICLE = new AccessibilityCategoryItem("WHEELCHAIR_ACCESS_VEHICLE", 10, aVar, k.icon_information, k.wheelchair_access_vehicle);
        TRANSFER_DEVICE_AVAILABLE = new AccessibilityCategoryItem("TRANSFER_DEVICE_AVAILABLE", 11, aVar, k.icon_information, k.transfer_device_available);
        DESIGNATED_TRANSFER_LOAD_AREAS = new AccessibilityCategoryItem("DESIGNATED_TRANSFER_LOAD_AREAS", 12, aVar, k.icon_information, k.designated_transfer_load_areas);
        TRANSFER_ACCESS_VEHICLE_AVAILABLE = new AccessibilityCategoryItem("TRANSFER_ACCESS_VEHICLE_AVAILABLE", 13, aVar, k.icon_information, k.transfer_access_vehicle_available);
        WHEELCHAIR_MAY_REMAIN = new AccessibilityCategoryItem("WHEELCHAIR_MAY_REMAIN", 14, aVar, k.icon_wheelchair_accessibility, k.wheelchair_access);
        TRANSLATION_DEVICES = new AccessibilityCategoryItem("TRANSLATION_DEVICES", 15, aVar, k.icon_translation_devices, k.translation_devices);
        ACTION_ADVENTURE = new AccessibilityCategoryItem("ACTION_ADVENTURE", 16, aVar, k.icon_reflective_captioning, k.action_adventure);
        CLASSIC_CHARACTERS_ENTERTAINMENTS = new AccessibilityCategoryItem("CLASSIC_CHARACTERS_ENTERTAINMENTS", 17, aVar, k.icon_reflective_captioning, k.classic_characters_entertainments);
        DISNEY_CHANNEL = new AccessibilityCategoryItem("DISNEY_CHANNEL", 18, aVar, k.icon_reflective_captioning, k.dinsey_channel);
        DISNEY_PRINCESSES_ENTERTAINMENT = new AccessibilityCategoryItem("DISNEY_PRINCESSES_ENTERTAINMENT", 19, aVar, k.icon_reflective_captioning, k.disney_princesses_entertainment);
        HOLIDAY_ENTERTAINMENT = new AccessibilityCategoryItem("HOLIDAY_ENTERTAINMENT", 20, aVar, k.icon_reflective_captioning, k.holiday_entertainment);
        INDOOR = new AccessibilityCategoryItem("INDOOR", 21, aVar, k.icon_reflective_captioning, k.indoor);
        MICKEY_AND_FRIENDS = new AccessibilityCategoryItem("MICKEY_AND_FRIENDS", 22, aVar, k.icon_reflective_captioning, k.mickey_and_friends);
        PIXAR_PALS_ENTERTAINMENTS = new AccessibilityCategoryItem("PIXAR_PALS_ENTERTAINMENTS", 23, aVar, k.icon_reflective_captioning, k.pixar_pals_entertainments);
        STAR_WARS_ENTERTAINMENTS = new AccessibilityCategoryItem("STAR_WARS_ENTERTAINMENTS", 24, aVar, k.icon_reflective_captioning, k.star_wars_entertainment);
        FROZEN_ENTERTAINMENTS = new AccessibilityCategoryItem("FROZEN_ENTERTAINMENTS", 25, aVar, k.icon_reflective_captioning, k.frozen_entertainment);
        $VALUES = $values();
    }

    private AccessibilityCategoryItem(String str, int i, j.a aVar, int i2, int i3) {
        super(str, i);
        this.categoryType = aVar;
        this.iconResourceId = i2;
        this.valueResourceId = i3;
    }

    public static AccessibilityCategoryItem valueOf(String str) {
        return (AccessibilityCategoryItem) Enum.valueOf(AccessibilityCategoryItem.class, str);
    }

    public static AccessibilityCategoryItem[] values() {
        return (AccessibilityCategoryItem[]) $VALUES.clone();
    }

    public String getDisplayString() {
        return this.displayString;
    }

    public j.a getFacetCategoryType() {
        return this.categoryType;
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

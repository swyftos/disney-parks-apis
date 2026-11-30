package com.disney.wdpro.android.mdx.models.facetcategory;

import gp.j;
import vk.k;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'THEMED' uses external variables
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
public final class DiningExperienceCategory implements j {
    private static final /* synthetic */ DiningExperienceCategory[] $VALUES;
    public static final DiningExperienceCategory BUFFET;
    public static final DiningExperienceCategory CASUAL;
    public static final DiningExperienceCategory CHARACTER_DINING;
    public static final DiningExperienceCategory DINE_REMOVE_CANCEL;
    public static final DiningExperienceCategory DINE_REMOVE_MODIFY;
    public static final DiningExperienceCategory DINE_REMOVE_UPDATE_PARTY;
    public static final DiningExperienceCategory EVENT;
    public static final DiningExperienceCategory FINE;
    public static final DiningExperienceCategory MOBILE_ORDER;
    public static final DiningExperienceCategory QUICK;
    public static final DiningExperienceCategory RESERVATIONS;
    public static final DiningExperienceCategory TABLE;
    public static final DiningExperienceCategory THEMED;
    public static final DiningExperienceCategory WALK_UP;
    private j.a categoryType;
    private int valueResourceId;

    private static /* synthetic */ DiningExperienceCategory[] $values() {
        return new DiningExperienceCategory[]{THEMED, RESERVATIONS, CHARACTER_DINING, CASUAL, TABLE, QUICK, FINE, BUFFET, EVENT, MOBILE_ORDER, WALK_UP, DINE_REMOVE_MODIFY, DINE_REMOVE_CANCEL, DINE_REMOVE_UPDATE_PARTY};
    }

    static {
        j.a aVar = j.a.UNTYPED;
        THEMED = new DiningExperienceCategory("THEMED", 0, aVar, k.special_unique_dining);
        RESERVATIONS = new DiningExperienceCategory("RESERVATIONS", 1, j.a.RESERVATIONS_ACCEPTED, k.reservations_accepted);
        CHARACTER_DINING = new DiningExperienceCategory("CHARACTER_DINING", 2, aVar, k.character_dining);
        CASUAL = new DiningExperienceCategory("CASUAL", 3, aVar, k.casual_dining);
        TABLE = new DiningExperienceCategory("TABLE", 4, aVar, k.table_service);
        QUICK = new DiningExperienceCategory("QUICK", 5, j.a.QUICK, k.quick_service);
        FINE = new DiningExperienceCategory("FINE", 6, aVar, k.signature_dining);
        BUFFET = new DiningExperienceCategory("BUFFET", 7, aVar, k.buffet_family_style);
        EVENT = new DiningExperienceCategory("EVENT", 8, aVar, k.dining_event);
        MOBILE_ORDER = new DiningExperienceCategory("MOBILE_ORDER", 9, j.a.MOBILE_ORDER, k.mobile_order);
        WALK_UP = new DiningExperienceCategory("WALK_UP", 10, j.a.WALK_UP, k.walk_up);
        DINE_REMOVE_MODIFY = new DiningExperienceCategory("DINE_REMOVE_MODIFY", 11, j.a.DINE_REMOVE_MODIFY, k.dine_remove_modify);
        DINE_REMOVE_CANCEL = new DiningExperienceCategory("DINE_REMOVE_CANCEL", 12, j.a.DINE_REMOVE_CANCEL, k.dine_remove_cancel);
        DINE_REMOVE_UPDATE_PARTY = new DiningExperienceCategory("DINE_REMOVE_UPDATE_PARTY", 13, j.a.DINE_REMOVE_UPDATE_PARTY, k.dine_remove_update_party);
        $VALUES = $values();
    }

    private DiningExperienceCategory(String str, int i, j.a aVar, int i2) {
        super(str, i);
        this.categoryType = aVar;
        this.valueResourceId = i2;
    }

    public static DiningExperienceCategory valueOf(String str) {
        return (DiningExperienceCategory) Enum.valueOf(DiningExperienceCategory.class, str);
    }

    public static DiningExperienceCategory[] values() {
        return (DiningExperienceCategory[]) $VALUES.clone();
    }

    public j.a getFacetCategoryType() {
        return this.categoryType;
    }

    public int getValueResourceId() {
        return this.valueResourceId;
    }
}

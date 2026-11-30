package com.disney.wdpro.android.mdx.models.facetcategory;

import gp.j;
import vk.k;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'CAMERA' uses external variables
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
public final class MerchandiseCategory implements j {
    private static final /* synthetic */ MerchandiseCategory[] $VALUES;
    public static final MerchandiseCategory APPAREL;
    public static final MerchandiseCategory ART;
    public static final MerchandiseCategory CAMERA;
    public static final MerchandiseCategory FOOD;
    public static final MerchandiseCategory GIFTS;
    public static final MerchandiseCategory MICKEY_EARS;
    public static final MerchandiseCategory PINS;
    public static final MerchandiseCategory TOYS;
    private j.a categoryType;
    private int valueResourceId;

    private static /* synthetic */ MerchandiseCategory[] $values() {
        return new MerchandiseCategory[]{CAMERA, FOOD, ART, MICKEY_EARS, TOYS, GIFTS, PINS, APPAREL};
    }

    static {
        j.a aVar = j.a.UNTYPED;
        CAMERA = new MerchandiseCategory("CAMERA", 0, aVar, k.camera_media);
        FOOD = new MerchandiseCategory("FOOD", 1, aVar, k.food_spirits);
        ART = new MerchandiseCategory("ART", 2, aVar, k.art_collectibles);
        MICKEY_EARS = new MerchandiseCategory("MICKEY_EARS", 3, aVar, k.mickey_ears);
        TOYS = new MerchandiseCategory("TOYS", 4, aVar, k.toys_plush);
        GIFTS = new MerchandiseCategory("GIFTS", 5, aVar, k.gifts_housewares);
        PINS = new MerchandiseCategory("PINS", 6, aVar, k.pins_vinylmation);
        APPAREL = new MerchandiseCategory("APPAREL", 7, aVar, k.apparel_accessories);
        $VALUES = $values();
    }

    private MerchandiseCategory(String str, int i, j.a aVar, int i2) {
        super(str, i);
        this.categoryType = aVar;
        this.valueResourceId = i2;
    }

    public static MerchandiseCategory valueOf(String str) {
        return (MerchandiseCategory) Enum.valueOf(MerchandiseCategory.class, str);
    }

    public static MerchandiseCategory[] values() {
        return (MerchandiseCategory[]) $VALUES.clone();
    }

    public j.a getFacetCategoryType() {
        return this.categoryType;
    }

    public int getValueResourceId() {
        return this.valueResourceId;
    }
}

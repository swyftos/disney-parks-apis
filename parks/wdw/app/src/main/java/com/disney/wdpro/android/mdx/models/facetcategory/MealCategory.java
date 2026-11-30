package com.disney.wdpro.android.mdx.models.facetcategory;

import gp.j;
import vk.k;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'FINE' uses external variables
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
public final class MealCategory implements j {
    private static final /* synthetic */ MealCategory[] $VALUES;
    public static final MealCategory BARS;
    public static final MealCategory BUFFET;
    public static final MealCategory EVENT;
    public static final MealCategory FINE;
    private j.a categoryType;
    private int valueResourceId;

    private static /* synthetic */ MealCategory[] $values() {
        return new MealCategory[]{FINE, BARS, BUFFET, EVENT};
    }

    static {
        j.a aVar = j.a.UNTYPED;
        FINE = new MealCategory("FINE", 0, aVar, k.breakfast);
        BARS = new MealCategory("BARS", 1, aVar, k.brunch);
        BUFFET = new MealCategory("BUFFET", 2, aVar, k.lunch);
        EVENT = new MealCategory("EVENT", 3, aVar, k.dinner);
        $VALUES = $values();
    }

    private MealCategory(String str, int i, j.a aVar, int i2) {
        super(str, i);
        this.categoryType = aVar;
        this.valueResourceId = i2;
    }

    public static MealCategory valueOf(String str) {
        return (MealCategory) Enum.valueOf(MealCategory.class, str);
    }

    public static MealCategory[] values() {
        return (MealCategory[]) $VALUES.clone();
    }

    public j.a getFacetCategoryType() {
        return this.categoryType;
    }

    public int getValueResourceId() {
        return this.valueResourceId;
    }
}

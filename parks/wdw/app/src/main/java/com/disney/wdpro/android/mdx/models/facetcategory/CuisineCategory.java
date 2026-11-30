package com.disney.wdpro.android.mdx.models.facetcategory;

import gp.j;
import vk.k;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'AFRICAN' uses external variables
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
public final class CuisineCategory implements j {
    private static final /* synthetic */ CuisineCategory[] $VALUES;
    public static final CuisineCategory AFRICAN;
    public static final CuisineCategory AMERICAN;
    public static final CuisineCategory ASIAN;
    public static final CuisineCategory BAKERY;
    public static final CuisineCategory BRITISH;
    public static final CuisineCategory CAJUN;
    public static final CuisineCategory CHINESE;
    public static final CuisineCategory CUBAN;
    public static final CuisineCategory FRENCH;
    public static final CuisineCategory GERMAN;
    public static final CuisineCategory INDIAN;
    public static final CuisineCategory IRISH;
    public static final CuisineCategory ITALIAN;
    public static final CuisineCategory JAPANESE;
    public static final CuisineCategory LATIN;
    public static final CuisineCategory MEDITERRANEAN;
    public static final CuisineCategory MEXICAN;
    public static final CuisineCategory MOROCCAN;
    public static final CuisineCategory NORWEGIAN;
    public static final CuisineCategory POLYNESIAN;
    public static final CuisineCategory SEAFOOD;
    public static final CuisineCategory STEAKHOUSE;
    public static final CuisineCategory SUSHI;
    private j.a categoryType;
    private int valueResourceId;

    private static /* synthetic */ CuisineCategory[] $values() {
        return new CuisineCategory[]{AFRICAN, AMERICAN, ASIAN, BAKERY, BRITISH, CAJUN, CHINESE, CUBAN, FRENCH, GERMAN, INDIAN, IRISH, ITALIAN, JAPANESE, LATIN, MEDITERRANEAN, MEXICAN, MOROCCAN, NORWEGIAN, POLYNESIAN, SEAFOOD, STEAKHOUSE, SUSHI};
    }

    static {
        j.a aVar = j.a.UNTYPED;
        AFRICAN = new CuisineCategory("AFRICAN", 0, aVar, k.african_cuisine);
        AMERICAN = new CuisineCategory("AMERICAN", 1, aVar, k.american_cuisine);
        ASIAN = new CuisineCategory("ASIAN", 2, aVar, k.asian_cuisine);
        BAKERY = new CuisineCategory("BAKERY", 3, aVar, k.bakery_cuisine);
        BRITISH = new CuisineCategory("BRITISH", 4, aVar, k.british_cuisine);
        CAJUN = new CuisineCategory("CAJUN", 5, aVar, k.cajun_creole_cuisine);
        CHINESE = new CuisineCategory("CHINESE", 6, aVar, k.chinese_cuisine);
        CUBAN = new CuisineCategory("CUBAN", 7, aVar, k.cuban_cuisine);
        FRENCH = new CuisineCategory("FRENCH", 8, aVar, k.french_cuisine);
        GERMAN = new CuisineCategory("GERMAN", 9, aVar, k.german_cuisine);
        INDIAN = new CuisineCategory("INDIAN", 10, aVar, k.indian_cuisine);
        IRISH = new CuisineCategory("IRISH", 11, aVar, k.irish_cuisine);
        ITALIAN = new CuisineCategory("ITALIAN", 12, aVar, k.italian_cuisine);
        JAPANESE = new CuisineCategory("JAPANESE", 13, aVar, k.japanese_cuisine);
        LATIN = new CuisineCategory("LATIN", 14, aVar, k.latin_cuisine);
        MEDITERRANEAN = new CuisineCategory("MEDITERRANEAN", 15, aVar, k.mediterranean_cuisine);
        MEXICAN = new CuisineCategory("MEXICAN", 16, aVar, k.mexican_cuisine);
        MOROCCAN = new CuisineCategory("MOROCCAN", 17, aVar, k.moroccan_cuisine);
        NORWEGIAN = new CuisineCategory("NORWEGIAN", 18, aVar, k.norwegian_cuisine);
        POLYNESIAN = new CuisineCategory("POLYNESIAN", 19, aVar, k.polynesian_cuisine);
        SEAFOOD = new CuisineCategory("SEAFOOD", 20, aVar, k.seafood_cuisine);
        STEAKHOUSE = new CuisineCategory("STEAKHOUSE", 21, aVar, k.steakhouse_cuisine);
        SUSHI = new CuisineCategory("SUSHI", 22, aVar, k.sushi_cuisine);
        $VALUES = $values();
    }

    private CuisineCategory(String str, int i, j.a aVar, int i2) {
        super(str, i);
        this.categoryType = aVar;
        this.valueResourceId = i2;
    }

    public static CuisineCategory valueOf(String str) {
        return (CuisineCategory) Enum.valueOf(CuisineCategory.class, str);
    }

    public static CuisineCategory[] values() {
        return (CuisineCategory[]) $VALUES.clone();
    }

    public j.a getFacetCategoryType() {
        return this.categoryType;
    }

    public int getValueResourceId() {
        return this.valueResourceId;
    }
}

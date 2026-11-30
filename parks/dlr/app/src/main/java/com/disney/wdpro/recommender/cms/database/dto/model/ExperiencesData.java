package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0003\b\u0090\u0001\b\u0007\u0018\u0000 ¹\u00012\u00020\u0001:\u0002¹\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R \u0010&\u001a\b\u0012\u0004\u0012\u00020!0 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R \u0010)\u001a\b\u0012\u0004\u0012\u00020*0 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010#\"\u0004\b,\u0010%R\u001a\u0010-\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0007\"\u0004\b/\u0010\tR\u001a\u00100\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0007\"\u0004\b2\u0010\tR\u001a\u00103\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0007\"\u0004\b5\u0010\tR\u001a\u00106\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0007\"\u0004\b8\u0010\tR\u0014\u00109\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0007R\u001a\u0010;\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0007\"\u0004\b=\u0010\tR\u001a\u0010>\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0007\"\u0004\b@\u0010\tR\u001a\u0010A\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0007\"\u0004\bC\u0010\tR\u001a\u0010D\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0007\"\u0004\bF\u0010\tR\u001a\u0010G\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0007\"\u0004\bI\u0010\tR\u001a\u0010J\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u0007\"\u0004\bL\u0010\tR\u001a\u0010M\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0007\"\u0004\bO\u0010\tR\u001a\u0010P\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0007\"\u0004\bR\u0010\tR\u001a\u0010S\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u0007\"\u0004\bU\u0010\tR\u001a\u0010V\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\u0007\"\u0004\bX\u0010\tR\u001a\u0010Y\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010\u0007\"\u0004\b[\u0010\tR\u001a\u0010\\\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u0007\"\u0004\b^\u0010\tR\u001a\u0010_\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u0007\"\u0004\ba\u0010\tR\u001a\u0010b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\u0007\"\u0004\bd\u0010\tR\u001a\u0010e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u0007\"\u0004\bg\u0010\tR\u001a\u0010h\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0007\"\u0004\bj\u0010\tR\u001a\u0010k\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u0007\"\u0004\bm\u0010\tR\u001a\u0010n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010\u0007\"\u0004\bp\u0010\tR\u001a\u0010q\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010\u0007\"\u0004\bs\u0010\tR\u001a\u0010t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010\u0007\"\u0004\bv\u0010\tR\u001a\u0010w\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010\u0007\"\u0004\by\u0010\tR\u001a\u0010z\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010\u0007\"\u0004\b|\u0010\tR\u001a\u0010}\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010\u0007\"\u0004\b\u007f\u0010\tR\u001d\u0010\u0080\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u0007\"\u0005\b\u0082\u0001\u0010\tR\u001d\u0010\u0083\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010\u0007\"\u0005\b\u0085\u0001\u0010\tR\u001d\u0010\u0086\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0007\"\u0005\b\u0088\u0001\u0010\tR\u0016\u0010\u0089\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010\u0007R\u001d\u0010\u008b\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010\u0007\"\u0005\b\u008d\u0001\u0010\tR\u001d\u0010\u008e\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010\u0007\"\u0005\b\u0090\u0001\u0010\tR\u001d\u0010\u0091\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0001\u0010\u0007\"\u0005\b\u0093\u0001\u0010\tR\u001d\u0010\u0094\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0095\u0001\u0010\u0007\"\u0005\b\u0096\u0001\u0010\tR\u0016\u0010\u0097\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b\u0098\u0001\u0010\u0007R\u0016\u0010\u0099\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b\u009a\u0001\u0010\u0007R\u0016\u0010\u009b\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b\u009c\u0001\u0010\u0007R\u0016\u0010\u009d\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b\u009e\u0001\u0010\u0007R\u0016\u0010\u009f\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b \u0001\u0010\u0007R\u0016\u0010¡\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b¢\u0001\u0010\u0007R\u0016\u0010£\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b¤\u0001\u0010\u0007R\u0016\u0010¥\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b¦\u0001\u0010\u0007R\u0016\u0010§\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b¨\u0001\u0010\u0007R\u0016\u0010©\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\bª\u0001\u0010\u0007R\u0016\u0010«\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b¬\u0001\u0010\u0007R\u0016\u0010\u00ad\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b®\u0001\u0010\u0007R\u0016\u0010¯\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b°\u0001\u0010\u0007R\u0016\u0010±\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b²\u0001\u0010\u0007R\u0016\u0010³\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b´\u0001\u0010\u0007R\u0016\u0010µ\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b¶\u0001\u0010\u0007R\u0016\u0010·\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b¸\u0001\u0010\u0007¨\u0006º\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ExperiencesData;", "", "<init>", "()V", "accessibilityCheckbox", "", "getAccessibilityCheckbox", "()Ljava/lang/String;", "setAccessibilityCheckbox", "(Ljava/lang/String;)V", "accessibilityHeader", "getAccessibilityHeader", "setAccessibilityHeader", "accessibilityHint", "getAccessibilityHint", "setAccessibilityHint", "accessibilityHintSkip", "getAccessibilityHintSkip", "setAccessibilityHintSkip", "accessibilitySkipDurationMilliseconds", "", "getAccessibilitySkipDurationMilliseconds", "()I", "setAccessibilitySkipDurationMilliseconds", "(I)V", "accessibilityTab", "getAccessibilityTab", "setAccessibilityTab", "attractionHeader", "getAttractionHeader", "setAttractionHeader", ExperienceCategoryData.KEY, "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ExperienceCategoryData;", "getCategories", "()Ljava/util/List;", "setCategories", "(Ljava/util/List;)V", "categoriesV2", "getCategoriesV2", "setCategoriesV2", DisplayableFacetData.KEY, "Lcom/disney/wdpro/recommender/cms/database/dto/model/DisplayableFacetData;", "getDisplayableFacets", "setDisplayableFacets", "closedDescription", "getClosedDescription", "setClosedDescription", "diningHeader", "getDiningHeader", "setDiningHeader", "entertainmentHeader", "getEntertainmentHeader", "setEntertainmentHeader", "experiencesHeader", "getExperiencesHeader", "setExperiencesHeader", "experiencesHeaderCategoryLimitDescription", "getExperiencesHeaderCategoryLimitDescription", "loadingDescription", "getLoadingDescription", "setLoadingDescription", "maxLimitErrorDescription", "getMaxLimitErrorDescription", "setMaxLimitErrorDescription", "maxTypeLimitErrorHeader", "getMaxTypeLimitErrorHeader", "setMaxTypeLimitErrorHeader", "maxLimitErrorHeader", "getMaxLimitErrorHeader", "setMaxLimitErrorHeader", "refurbishmentDescription", "getRefurbishmentDescription", "setRefurbishmentDescription", "saveCta", "getSaveCta", "setSaveCta", "saveDescription", "getSaveDescription", "setSaveDescription", "saveErrorMessage", "getSaveErrorMessage", "setSaveErrorMessage", "saveErrorTitle", "getSaveErrorTitle", "setSaveErrorTitle", "screenTitle", "getScreenTitle", "setScreenTitle", "selectDescription", "getSelectDescription", "setSelectDescription", "selectDescriptionV2", "getSelectDescriptionV2", "setSelectDescriptionV2", "selectDescriptionFromTipboard", "getSelectDescriptionFromTipboard", "setSelectDescriptionFromTipboard", "selectionsDescription", "getSelectionsDescription", "setSelectionsDescription", "selectionsDescriptionSelected", "getSelectionsDescriptionSelected", "setSelectionsDescriptionSelected", "selectionsHeader", "getSelectionsHeader", "setSelectionsHeader", "transitionDescription", "getTransitionDescription", "setTransitionDescription", "unavailableExperiencesHeader", "getUnavailableExperiencesHeader", "setUnavailableExperiencesHeader", "unavailableExperiencesIcon", "getUnavailableExperiencesIcon", "setUnavailableExperiencesIcon", "unavailableClose", "getUnavailableClose", "setUnavailableClose", "unavailableDescription", "getUnavailableDescription", "setUnavailableDescription", "unavailableHeader", "getUnavailableHeader", "setUnavailableHeader", "unavailableTryAgain", "getUnavailableTryAgain", "setUnavailableTryAgain", "vqAccessibility", "getVqAccessibility", "setVqAccessibility", "vqDescription", "getVqDescription", "setVqDescription", "vqIcon", "getVqIcon", "setVqIcon", "skipCta", "getSkipCta", "vqText", "getVqText", "setVqText", "eaIcon", "getEaIcon", "setEaIcon", "eaText", "getEaText", "setEaText", "eaFlexIcon", "getEaFlexIcon", "setEaFlexIcon", "eaFlexText", "getEaFlexText", "fineDiningText", "getFineDiningText", "fineDiningIcon", "getFineDiningIcon", "diningIcon", "getDiningIcon", "characterDiningIcon", "getCharacterDiningIcon", "characterDiningText", "getCharacterDiningText", "specialAndUniqueDiningIcon", "getSpecialAndUniqueDiningIcon", "specialAndUniqueDiningText", "getSpecialAndUniqueDiningText", "casualDiningIcon", "getCasualDiningIcon", "casualDiningText", "getCasualDiningText", "mobileOrderIcon", "getMobileOrderIcon", "mobileOrderText", "getMobileOrderText", "quickServiceRestaurantIcon", "getQuickServiceRestaurantIcon", "quickServiceRestaurantText", "getQuickServiceRestaurantText", "heightIcon", "getHeightIcon", "errorTitle", "getErrorTitle", "errorDescription", "getErrorDescription", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ExperiencesData {

    @NotNull
    public static final String KEY = "experiencesScreen";
    private int accessibilitySkipDurationMilliseconds;

    @NotNull
    private String accessibilityCheckbox = "";

    @NotNull
    private String accessibilityHeader = "";

    @NotNull
    private String accessibilityHint = "";

    @NotNull
    private String accessibilityHintSkip = "";

    @NotNull
    private String accessibilityTab = "";

    @NotNull
    private String attractionHeader = "";

    @NotNull
    private List<ExperienceCategoryData> categories = CollectionsKt.emptyList();

    @NotNull
    private List<ExperienceCategoryData> categoriesV2 = CollectionsKt.emptyList();

    @NotNull
    private List<DisplayableFacetData> displayableFacets = CollectionsKt.emptyList();

    @NotNull
    private String closedDescription = "";

    @NotNull
    private String diningHeader = "";

    @NotNull
    private String entertainmentHeader = "";

    @NotNull
    private String experiencesHeader = "";

    @NotNull
    private final String experiencesHeaderCategoryLimitDescription = "";

    @NotNull
    private String loadingDescription = "";

    @NotNull
    private String maxLimitErrorDescription = "";

    @NotNull
    private String maxTypeLimitErrorHeader = "";

    @NotNull
    private String maxLimitErrorHeader = "";

    @NotNull
    private String refurbishmentDescription = "";

    @NotNull
    private String saveCta = "";

    @NotNull
    private String saveDescription = "";

    @NotNull
    private String saveErrorMessage = "";

    @NotNull
    private String saveErrorTitle = "";

    @NotNull
    private String screenTitle = "";

    @NotNull
    private String selectDescription = "";

    @NotNull
    private String selectDescriptionV2 = "";

    @NotNull
    private String selectDescriptionFromTipboard = "";

    @NotNull
    private String selectionsDescription = "";

    @NotNull
    private String selectionsDescriptionSelected = "";

    @NotNull
    private String selectionsHeader = "";

    @NotNull
    private String transitionDescription = "";

    @NotNull
    private String unavailableExperiencesHeader = "";

    @NotNull
    private String unavailableExperiencesIcon = "";

    @NotNull
    private String unavailableClose = "";

    @NotNull
    private String unavailableDescription = "";

    @NotNull
    private String unavailableHeader = "";

    @NotNull
    private String unavailableTryAgain = "";

    @NotNull
    private String vqAccessibility = "";

    @NotNull
    private String vqDescription = "";

    @NotNull
    private String vqIcon = "";

    @NotNull
    private final String skipCta = "";

    @NotNull
    private String vqText = "";

    @NotNull
    private String eaIcon = "";

    @NotNull
    private String eaText = "";

    @NotNull
    private String eaFlexIcon = "";

    @NotNull
    private final String eaFlexText = "";

    @NotNull
    private final String fineDiningText = "";

    @NotNull
    private final String fineDiningIcon = "";

    @NotNull
    private final String diningIcon = "";

    @NotNull
    private final String characterDiningIcon = "";

    @NotNull
    private final String characterDiningText = "";

    @NotNull
    private final String specialAndUniqueDiningIcon = "";

    @NotNull
    private final String specialAndUniqueDiningText = "";

    @NotNull
    private final String casualDiningIcon = "";

    @NotNull
    private final String casualDiningText = "";

    @NotNull
    private final String mobileOrderIcon = "";

    @NotNull
    private final String mobileOrderText = "";

    @NotNull
    private final String quickServiceRestaurantIcon = "";

    @NotNull
    private final String quickServiceRestaurantText = "";

    @NotNull
    private final String heightIcon = "";

    @NotNull
    private final String errorTitle = "";

    @NotNull
    private final String errorDescription = "";

    @NotNull
    public final String getAccessibilityCheckbox() {
        return this.accessibilityCheckbox;
    }

    @NotNull
    public final String getAccessibilityHeader() {
        return this.accessibilityHeader;
    }

    @NotNull
    public final String getAccessibilityHint() {
        return this.accessibilityHint;
    }

    @NotNull
    public final String getAccessibilityHintSkip() {
        return this.accessibilityHintSkip;
    }

    public final int getAccessibilitySkipDurationMilliseconds() {
        return this.accessibilitySkipDurationMilliseconds;
    }

    @NotNull
    public final String getAccessibilityTab() {
        return this.accessibilityTab;
    }

    @NotNull
    public final String getAttractionHeader() {
        return this.attractionHeader;
    }

    @NotNull
    public final String getCasualDiningIcon() {
        return this.casualDiningIcon;
    }

    @NotNull
    public final String getCasualDiningText() {
        return this.casualDiningText;
    }

    @NotNull
    public final List<ExperienceCategoryData> getCategories() {
        return this.categories;
    }

    @NotNull
    public final List<ExperienceCategoryData> getCategoriesV2() {
        return this.categoriesV2;
    }

    @NotNull
    public final String getCharacterDiningIcon() {
        return this.characterDiningIcon;
    }

    @NotNull
    public final String getCharacterDiningText() {
        return this.characterDiningText;
    }

    @NotNull
    public final String getClosedDescription() {
        return this.closedDescription;
    }

    @NotNull
    public final String getDiningHeader() {
        return this.diningHeader;
    }

    @NotNull
    public final String getDiningIcon() {
        return this.diningIcon;
    }

    @NotNull
    public final List<DisplayableFacetData> getDisplayableFacets() {
        return this.displayableFacets;
    }

    @NotNull
    public final String getEaFlexIcon() {
        return this.eaFlexIcon;
    }

    @NotNull
    public final String getEaFlexText() {
        return this.eaFlexText;
    }

    @NotNull
    public final String getEaIcon() {
        return this.eaIcon;
    }

    @NotNull
    public final String getEaText() {
        return this.eaText;
    }

    @NotNull
    public final String getEntertainmentHeader() {
        return this.entertainmentHeader;
    }

    @NotNull
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    @NotNull
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    @NotNull
    public final String getExperiencesHeader() {
        return this.experiencesHeader;
    }

    @NotNull
    public final String getExperiencesHeaderCategoryLimitDescription() {
        return this.experiencesHeaderCategoryLimitDescription;
    }

    @NotNull
    public final String getFineDiningIcon() {
        return this.fineDiningIcon;
    }

    @NotNull
    public final String getFineDiningText() {
        return this.fineDiningText;
    }

    @NotNull
    public final String getHeightIcon() {
        return this.heightIcon;
    }

    @NotNull
    public final String getLoadingDescription() {
        return this.loadingDescription;
    }

    @NotNull
    public final String getMaxLimitErrorDescription() {
        return this.maxLimitErrorDescription;
    }

    @NotNull
    public final String getMaxLimitErrorHeader() {
        return this.maxLimitErrorHeader;
    }

    @NotNull
    public final String getMaxTypeLimitErrorHeader() {
        return this.maxTypeLimitErrorHeader;
    }

    @NotNull
    public final String getMobileOrderIcon() {
        return this.mobileOrderIcon;
    }

    @NotNull
    public final String getMobileOrderText() {
        return this.mobileOrderText;
    }

    @NotNull
    public final String getQuickServiceRestaurantIcon() {
        return this.quickServiceRestaurantIcon;
    }

    @NotNull
    public final String getQuickServiceRestaurantText() {
        return this.quickServiceRestaurantText;
    }

    @NotNull
    public final String getRefurbishmentDescription() {
        return this.refurbishmentDescription;
    }

    @NotNull
    public final String getSaveCta() {
        return this.saveCta;
    }

    @NotNull
    public final String getSaveDescription() {
        return this.saveDescription;
    }

    @NotNull
    public final String getSaveErrorMessage() {
        return this.saveErrorMessage;
    }

    @NotNull
    public final String getSaveErrorTitle() {
        return this.saveErrorTitle;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String getSelectDescription() {
        return this.selectDescription;
    }

    @NotNull
    public final String getSelectDescriptionFromTipboard() {
        return this.selectDescriptionFromTipboard;
    }

    @NotNull
    public final String getSelectDescriptionV2() {
        return this.selectDescriptionV2;
    }

    @NotNull
    public final String getSelectionsDescription() {
        return this.selectionsDescription;
    }

    @NotNull
    public final String getSelectionsDescriptionSelected() {
        return this.selectionsDescriptionSelected;
    }

    @NotNull
    public final String getSelectionsHeader() {
        return this.selectionsHeader;
    }

    @NotNull
    public final String getSkipCta() {
        return this.skipCta;
    }

    @NotNull
    public final String getSpecialAndUniqueDiningIcon() {
        return this.specialAndUniqueDiningIcon;
    }

    @NotNull
    public final String getSpecialAndUniqueDiningText() {
        return this.specialAndUniqueDiningText;
    }

    @NotNull
    public final String getTransitionDescription() {
        return this.transitionDescription;
    }

    @NotNull
    public final String getUnavailableClose() {
        return this.unavailableClose;
    }

    @NotNull
    public final String getUnavailableDescription() {
        return this.unavailableDescription;
    }

    @NotNull
    public final String getUnavailableExperiencesHeader() {
        return this.unavailableExperiencesHeader;
    }

    @NotNull
    public final String getUnavailableExperiencesIcon() {
        return this.unavailableExperiencesIcon;
    }

    @NotNull
    public final String getUnavailableHeader() {
        return this.unavailableHeader;
    }

    @NotNull
    public final String getUnavailableTryAgain() {
        return this.unavailableTryAgain;
    }

    @NotNull
    public final String getVqAccessibility() {
        return this.vqAccessibility;
    }

    @NotNull
    public final String getVqDescription() {
        return this.vqDescription;
    }

    @NotNull
    public final String getVqIcon() {
        return this.vqIcon;
    }

    @NotNull
    public final String getVqText() {
        return this.vqText;
    }

    public final void setAccessibilityCheckbox(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityCheckbox = str;
    }

    public final void setAccessibilityHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityHeader = str;
    }

    public final void setAccessibilityHint(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityHint = str;
    }

    public final void setAccessibilityHintSkip(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityHintSkip = str;
    }

    public final void setAccessibilitySkipDurationMilliseconds(int i) {
        this.accessibilitySkipDurationMilliseconds = i;
    }

    public final void setAccessibilityTab(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityTab = str;
    }

    public final void setAttractionHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.attractionHeader = str;
    }

    public final void setCategories(@NotNull List<ExperienceCategoryData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.categories = list;
    }

    public final void setCategoriesV2(@NotNull List<ExperienceCategoryData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.categoriesV2 = list;
    }

    public final void setClosedDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.closedDescription = str;
    }

    public final void setDiningHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.diningHeader = str;
    }

    public final void setDisplayableFacets(@NotNull List<DisplayableFacetData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.displayableFacets = list;
    }

    public final void setEaFlexIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eaFlexIcon = str;
    }

    public final void setEaIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eaIcon = str;
    }

    public final void setEaText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eaText = str;
    }

    public final void setEntertainmentHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entertainmentHeader = str;
    }

    public final void setExperiencesHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.experiencesHeader = str;
    }

    public final void setLoadingDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loadingDescription = str;
    }

    public final void setMaxLimitErrorDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maxLimitErrorDescription = str;
    }

    public final void setMaxLimitErrorHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maxLimitErrorHeader = str;
    }

    public final void setMaxTypeLimitErrorHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maxTypeLimitErrorHeader = str;
    }

    public final void setRefurbishmentDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.refurbishmentDescription = str;
    }

    public final void setSaveCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.saveCta = str;
    }

    public final void setSaveDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.saveDescription = str;
    }

    public final void setSaveErrorMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.saveErrorMessage = str;
    }

    public final void setSaveErrorTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.saveErrorTitle = str;
    }

    public final void setScreenTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenTitle = str;
    }

    public final void setSelectDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectDescription = str;
    }

    public final void setSelectDescriptionFromTipboard(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectDescriptionFromTipboard = str;
    }

    public final void setSelectDescriptionV2(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectDescriptionV2 = str;
    }

    public final void setSelectionsDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectionsDescription = str;
    }

    public final void setSelectionsDescriptionSelected(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectionsDescriptionSelected = str;
    }

    public final void setSelectionsHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectionsHeader = str;
    }

    public final void setTransitionDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transitionDescription = str;
    }

    public final void setUnavailableClose(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableClose = str;
    }

    public final void setUnavailableDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableDescription = str;
    }

    public final void setUnavailableExperiencesHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableExperiencesHeader = str;
    }

    public final void setUnavailableExperiencesIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableExperiencesIcon = str;
    }

    public final void setUnavailableHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableHeader = str;
    }

    public final void setUnavailableTryAgain(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableTryAgain = str;
    }

    public final void setVqAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vqAccessibility = str;
    }

    public final void setVqDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vqDescription = str;
    }

    public final void setVqIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vqIcon = str;
    }

    public final void setVqText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vqText = str;
    }
}

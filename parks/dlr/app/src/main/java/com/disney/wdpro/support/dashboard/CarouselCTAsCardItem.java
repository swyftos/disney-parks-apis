package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0001\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0099\u0001\u0010;\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\b\u0003\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0016\u0010\n\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0014\u0010'\u001a\u00020(X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020,X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006C"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CarouselCTAsCardItem;", "Lcom/disney/wdpro/support/dashboard/MultiCardItemBase;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "analyticsListValue", CBSpecialEventsConstants.TITLE, "subtitle", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "items", "", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "backgroundColorHex", "itemShadowColorHex", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getSourceGroupId", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getAnalyticsListValue", "getTitle", "getSubtitle", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getItems", "()Ljava/util/List;", "getBackgroundColorHex", "getItemShadowColorHex", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CarouselCTAsCardItem extends MultiCardItemBase {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final String backgroundColorHex;

    @NotNull
    private final String dynamicModuleId;

    @NotNull
    private final CardItem.Feature feature;

    @Nullable
    private final String itemShadowColorHex;

    @NotNull
    private final List<ShowcaseItem> items;

    @NotNull
    private final CardItem.Module moduleId;

    @Nullable
    private final Text moduleName;

    @Nullable
    private final CTA primaryCta;

    @Nullable
    private final CTA secondaryCta;

    @Nullable
    private final String sourceGroupId;

    @Nullable
    private final Text subtitle;

    @NotNull
    private final CardItem.Template templateType;

    @Nullable
    private final Text title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselCTAsCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module module, @JsonProperty("dynamicModuleId") @NotNull String str, @JsonProperty("sourceGroupId") @Nullable String str2, @JsonProperty("moduleName") @Nullable Text text, @JsonProperty("analyticsListValue") @Nullable String str3, @JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable Text text2, @JsonProperty("subtitle") @Nullable Text text3, @JsonProperty("primaryCta") @Nullable CTA cta, @JsonProperty("secondaryCta") @Nullable CTA cta2, @JsonProperty("items") @NotNull List<ShowcaseItem> list, @JsonProperty("backgroundColorHex") @Nullable String str4, @JsonProperty("itemShadowColorHex") @Nullable String str5) {
        super(module, null, null, null, null, null, null, 126, null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(list, "items");
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.analyticsListValue = str3;
        this.title = text2;
        this.subtitle = text3;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.items = list;
        this.backgroundColorHex = str4;
        this.itemShadowColorHex = str5;
        this.templateType = CardItem.Template.CAROUSEL_CTAS;
        this.feature = CardItem.Feature.DASHBOARD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CarouselCTAsCardItem copy$default(CarouselCTAsCardItem carouselCTAsCardItem, CardItem.Module module, String str, String str2, Text text, String str3, Text text2, Text text3, CTA cta, CTA cta2, List list, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            module = carouselCTAsCardItem.moduleId;
        }
        if ((i & 2) != 0) {
            str = carouselCTAsCardItem.dynamicModuleId;
        }
        if ((i & 4) != 0) {
            str2 = carouselCTAsCardItem.sourceGroupId;
        }
        if ((i & 8) != 0) {
            text = carouselCTAsCardItem.moduleName;
        }
        if ((i & 16) != 0) {
            str3 = carouselCTAsCardItem.analyticsListValue;
        }
        if ((i & 32) != 0) {
            text2 = carouselCTAsCardItem.title;
        }
        if ((i & 64) != 0) {
            text3 = carouselCTAsCardItem.subtitle;
        }
        if ((i & 128) != 0) {
            cta = carouselCTAsCardItem.primaryCta;
        }
        if ((i & 256) != 0) {
            cta2 = carouselCTAsCardItem.secondaryCta;
        }
        if ((i & 512) != 0) {
            list = carouselCTAsCardItem.items;
        }
        if ((i & 1024) != 0) {
            str4 = carouselCTAsCardItem.backgroundColorHex;
        }
        if ((i & 2048) != 0) {
            str5 = carouselCTAsCardItem.itemShadowColorHex;
        }
        String str6 = str4;
        String str7 = str5;
        CTA cta3 = cta2;
        List list2 = list;
        Text text4 = text3;
        CTA cta4 = cta;
        String str8 = str3;
        Text text5 = text2;
        return carouselCTAsCardItem.copy(module, str, str2, text, str8, text5, text4, cta4, cta3, list2, str6, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @NotNull
    public final List<ShowcaseItem> component10() {
        return this.items;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getItemShadowColorHex() {
        return this.itemShadowColorHex;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Text getModuleName() {
        return this.moduleName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @NotNull
    public final CarouselCTAsCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module moduleId, @JsonProperty("dynamicModuleId") @NotNull String dynamicModuleId, @JsonProperty("sourceGroupId") @Nullable String sourceGroupId, @JsonProperty("moduleName") @Nullable Text moduleName, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue, @JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable Text title, @JsonProperty("subtitle") @Nullable Text subtitle, @JsonProperty("primaryCta") @Nullable CTA primaryCta, @JsonProperty("secondaryCta") @Nullable CTA secondaryCta, @JsonProperty("items") @NotNull List<ShowcaseItem> items, @JsonProperty("backgroundColorHex") @Nullable String backgroundColorHex, @JsonProperty("itemShadowColorHex") @Nullable String itemShadowColorHex) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(items, "items");
        return new CarouselCTAsCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, analyticsListValue, title, subtitle, primaryCta, secondaryCta, items, backgroundColorHex, itemShadowColorHex);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarouselCTAsCardItem)) {
            return false;
        }
        CarouselCTAsCardItem carouselCTAsCardItem = (CarouselCTAsCardItem) other;
        return this.moduleId == carouselCTAsCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, carouselCTAsCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, carouselCTAsCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, carouselCTAsCardItem.moduleName) && Intrinsics.areEqual(this.analyticsListValue, carouselCTAsCardItem.analyticsListValue) && Intrinsics.areEqual(this.title, carouselCTAsCardItem.title) && Intrinsics.areEqual(this.subtitle, carouselCTAsCardItem.subtitle) && Intrinsics.areEqual(this.primaryCta, carouselCTAsCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, carouselCTAsCardItem.secondaryCta) && Intrinsics.areEqual(this.items, carouselCTAsCardItem.items) && Intrinsics.areEqual(this.backgroundColorHex, carouselCTAsCardItem.backgroundColorHex) && Intrinsics.areEqual(this.itemShadowColorHex, carouselCTAsCardItem.itemShadowColorHex);
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase
    @Nullable
    public String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase
    @Nullable
    public String getItemShadowColorHex() {
        return this.itemShadowColorHex;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase
    @NotNull
    public List<ShowcaseItem> getItems() {
        return this.items;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase
    @Nullable
    public CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase
    @Nullable
    public CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase
    @Nullable
    public Text getSubtitle() {
        return this.subtitle;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase
    @Nullable
    public Text getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (iHashCode2 + (text == null ? 0 : text.hashCode())) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Text text2 = this.title;
        int iHashCode5 = (iHashCode4 + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.subtitle;
        int iHashCode6 = (iHashCode5 + (text3 == null ? 0 : text3.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode7 = (iHashCode6 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode8 = (((iHashCode7 + (cta2 == null ? 0 : cta2.hashCode())) * 31) + this.items.hashCode()) * 31;
        String str3 = this.backgroundColorHex;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.itemShadowColorHex;
        return iHashCode9 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarouselCTAsCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", analyticsListValue=" + this.analyticsListValue + ", title=" + this.title + ", subtitle=" + this.subtitle + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", items=" + this.items + ", backgroundColorHex=" + this.backgroundColorHex + ", itemShadowColorHex=" + this.itemShadowColorHex + ")";
    }

    public /* synthetic */ CarouselCTAsCardItem(CardItem.Module module, String str, String str2, Text text, String str3, Text text2, Text text3, CTA cta, CTA cta2, List list, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : text2, (i & 64) != 0 ? null : text3, (i & 128) != 0 ? null : cta, (i & 256) != 0 ? null : cta2, list, (i & 1024) != 0 ? null : str4, (i & 2048) != 0 ? null : str5);
    }
}

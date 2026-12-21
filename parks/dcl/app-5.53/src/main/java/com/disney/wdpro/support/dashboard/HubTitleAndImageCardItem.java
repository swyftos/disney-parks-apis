package com.disney.wdpro.support.dashboard;

import com.couchbase.lite.internal.core.C4Constants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\b\u0007\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0003\u0010\n\u001a\u00020\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b'\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b.\u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b/\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b0\u0010\u0019R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\b2\u00103R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b7\u0010\u0019R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b8\u0010\u0019R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u00109\u001a\u0004\b:\u0010;R\u001a\u0010=\u001a\u00020<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubTitleAndImageCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "moduleId", "", "dynamicModuleId", "sourceGroupId", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "", "updatedAt", "analyticsListValue", "title", "titleBackgroundColorHex", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "image", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "designElement", "designElementColorHex", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "Ljava/lang/String;", "getDynamicModuleId", "getSourceGroupId", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "J", "getUpdatedAt", "()J", "getAnalyticsListValue", "getTitle", "getTitleBackgroundColorHex", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Lcom/disney/wdpro/support/dashboard/CTA;", "getCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getDesignElement", "getDesignElementColorHex", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class HubTitleAndImageCardItem extends CardItem {
    private final String analyticsListValue;
    private final CTA cta;
    private final String designElement;
    private final String designElementColorHex;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final ImageDefinition image;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final String sourceGroupId;
    private final CardItem.Template templateType;
    private final Text title;
    private final String titleBackgroundColorHex;
    private final long updatedAt;

    @JsonCreator
    public HubTitleAndImageCardItem() {
        this(null, null, null, null, 0L, null, null, null, null, null, null, null, null, 8191, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubTitleAndImageCardItem)) {
            return false;
        }
        HubTitleAndImageCardItem hubTitleAndImageCardItem = (HubTitleAndImageCardItem) other;
        return this.moduleId == hubTitleAndImageCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, hubTitleAndImageCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, hubTitleAndImageCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, hubTitleAndImageCardItem.moduleName) && this.updatedAt == hubTitleAndImageCardItem.updatedAt && Intrinsics.areEqual(this.analyticsListValue, hubTitleAndImageCardItem.analyticsListValue) && Intrinsics.areEqual(this.title, hubTitleAndImageCardItem.title) && Intrinsics.areEqual(this.titleBackgroundColorHex, hubTitleAndImageCardItem.titleBackgroundColorHex) && Intrinsics.areEqual(this.image, hubTitleAndImageCardItem.image) && Intrinsics.areEqual(this.cta, hubTitleAndImageCardItem.cta) && Intrinsics.areEqual(this.designElement, hubTitleAndImageCardItem.designElement) && Intrinsics.areEqual(this.designElementColorHex, hubTitleAndImageCardItem.designElementColorHex) && this.feature == hubTitleAndImageCardItem.feature;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (((iHashCode2 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Text text2 = this.title;
        int iHashCode5 = (iHashCode4 + (text2 == null ? 0 : text2.hashCode())) * 31;
        String str3 = this.titleBackgroundColorHex;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ImageDefinition imageDefinition = this.image;
        int iHashCode7 = (iHashCode6 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode8 = (iHashCode7 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str4 = this.designElement;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.designElementColorHex;
        return ((iHashCode9 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.feature.hashCode();
    }

    public String toString() {
        return "HubTitleAndImageCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", analyticsListValue=" + this.analyticsListValue + ", title=" + this.title + ", titleBackgroundColorHex=" + this.titleBackgroundColorHex + ", image=" + this.image + ", cta=" + this.cta + ", designElement=" + this.designElement + ", designElementColorHex=" + this.designElementColorHex + ", feature=" + this.feature + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HubTitleAndImageCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, String str4, ImageDefinition imageDefinition, CTA cta, String str5, String str6, CardItem.Feature feature, int i, DefaultConstructorMarker defaultConstructorMarker) {
        CardItem.Module module2 = (i & 1) != 0 ? CardItem.Module.HUB_TITLE_AND_IMAGE : module;
        this(module2, (i & 2) != 0 ? module2.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : text2, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : imageDefinition, (i & 512) != 0 ? null : cta, (i & 1024) != 0 ? null : str5, (i & 2048) == 0 ? str6 : null, (i & C4Constants.DocumentFlags.EXISTS) != 0 ? CardItem.Feature.HUB : feature);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public HubTitleAndImageCardItem(@JsonProperty("moduleId") CardItem.Module module, @JsonProperty("dynamicModuleId") String str, @JsonProperty("sourceGroupId") String str2, @JsonProperty("moduleName") Text text, @JsonProperty("updatedAt") long j, @JsonProperty("analyticsListValue") String str3, @JsonProperty("title") Text text2, @JsonProperty("titleBackgroundColorHex") String str4, @JsonProperty("image") ImageDefinition imageDefinition, @JsonProperty("cta") CTA cta, @JsonProperty("designElement") String str5, @JsonProperty("designElementColorHex") String str6, @JsonProperty("feature") CardItem.Feature feature) {
        super(null);
        Intrinsics.checkNotNullParameter(module, "moduleId");
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, "feature");
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.updatedAt = j;
        this.analyticsListValue = str3;
        this.title = text2;
        this.titleBackgroundColorHex = str4;
        this.image = imageDefinition;
        this.cta = cta;
        this.designElement = str5;
        this.designElementColorHex = str6;
        this.feature = feature;
        this.templateType = CardItem.Template.HUB_TITLE_AND_IMAGE;
    }
}

package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\t\u001a\u00020\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0003\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0003\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010,\u001a\u00020\u0010HÆ\u0003Je\u0010-\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\t\u001a\u00020\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u000e\b\u0003\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0003\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00065"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "analyticsListValue", "items", "", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;Ljava/util/List;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getSourceGroupId", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getUpdatedAt", "()J", "getAnalyticsListValue", "getItems", "()Ljava/util/List;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ShowcaseLargeNCardItem extends CardItem {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @NotNull
    private final String dynamicModuleId;

    @NotNull
    private final CardItem.Feature feature;

    @NotNull
    private final List<ShowcaseItem> items;

    @NotNull
    private final CardItem.Module moduleId;

    @Nullable
    private final Text moduleName;

    @Nullable
    private final String sourceGroupId;

    @NotNull
    private final CardItem.Template templateType;
    private final long updatedAt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public ShowcaseLargeNCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module module, @JsonProperty("dynamicModuleId") @NotNull String str, @JsonProperty("sourceGroupId") @Nullable String str2, @JsonProperty("moduleName") @Nullable Text text, @JsonProperty("updatedAt") long j, @JsonProperty("analyticsListValue") @Nullable String str3, @JsonProperty("items") @NotNull List<ShowcaseItem> list, @JsonProperty(FtueActivity.EXTRA_LOB_ID) @NotNull CardItem.Feature feature) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.updatedAt = j;
        this.analyticsListValue = str3;
        this.items = list;
        this.feature = feature;
        this.templateType = CardItem.Template.SHOWCASE_N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShowcaseLargeNCardItem copy$default(ShowcaseLargeNCardItem showcaseLargeNCardItem, CardItem.Module module, String str, String str2, Text text, long j, String str3, List list, CardItem.Feature feature, int i, Object obj) {
        if ((i & 1) != 0) {
            module = showcaseLargeNCardItem.moduleId;
        }
        if ((i & 2) != 0) {
            str = showcaseLargeNCardItem.dynamicModuleId;
        }
        if ((i & 4) != 0) {
            str2 = showcaseLargeNCardItem.sourceGroupId;
        }
        if ((i & 8) != 0) {
            text = showcaseLargeNCardItem.moduleName;
        }
        if ((i & 16) != 0) {
            j = showcaseLargeNCardItem.updatedAt;
        }
        if ((i & 32) != 0) {
            str3 = showcaseLargeNCardItem.analyticsListValue;
        }
        if ((i & 64) != 0) {
            list = showcaseLargeNCardItem.items;
        }
        if ((i & 128) != 0) {
            feature = showcaseLargeNCardItem.feature;
        }
        CardItem.Feature feature2 = feature;
        String str4 = str3;
        long j2 = j;
        String str5 = str2;
        Text text2 = text;
        return showcaseLargeNCardItem.copy(module, str, str5, text2, j2, str4, list, feature2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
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

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @NotNull
    public final List<ShowcaseItem> component7() {
        return this.items;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CardItem.Feature getFeature() {
        return this.feature;
    }

    @NotNull
    public final ShowcaseLargeNCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module moduleId, @JsonProperty("dynamicModuleId") @NotNull String dynamicModuleId, @JsonProperty("sourceGroupId") @Nullable String sourceGroupId, @JsonProperty("moduleName") @Nullable Text moduleName, @JsonProperty("updatedAt") long updatedAt, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue, @JsonProperty("items") @NotNull List<ShowcaseItem> items, @JsonProperty(FtueActivity.EXTRA_LOB_ID) @NotNull CardItem.Feature feature) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new ShowcaseLargeNCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, analyticsListValue, items, feature);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowcaseLargeNCardItem)) {
            return false;
        }
        ShowcaseLargeNCardItem showcaseLargeNCardItem = (ShowcaseLargeNCardItem) other;
        return this.moduleId == showcaseLargeNCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, showcaseLargeNCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, showcaseLargeNCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, showcaseLargeNCardItem.moduleName) && this.updatedAt == showcaseLargeNCardItem.updatedAt && Intrinsics.areEqual(this.analyticsListValue, showcaseLargeNCardItem.analyticsListValue) && Intrinsics.areEqual(this.items, showcaseLargeNCardItem.items) && this.feature == showcaseLargeNCardItem.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @NotNull
    public final List<ShowcaseItem> getItems() {
        return this.items;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (((iHashCode2 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31;
        String str2 = this.analyticsListValue;
        return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.items.hashCode()) * 31) + this.feature.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShowcaseLargeNCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", analyticsListValue=" + this.analyticsListValue + ", items=" + this.items + ", feature=" + this.feature + ")";
    }

    public /* synthetic */ ShowcaseLargeNCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, List list, CardItem.Feature feature, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) == 0 ? str3 : null, (i & 64) != 0 ? CollectionsKt.emptyList() : list, (i & 128) != 0 ? CardItem.Feature.DASHBOARD : feature);
    }
}

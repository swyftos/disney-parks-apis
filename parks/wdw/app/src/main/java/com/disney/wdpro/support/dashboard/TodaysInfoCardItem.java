package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B{\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\t\u001a\u00020\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0003\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0003\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010/\u001a\u00020\nHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u00103\u001a\u00020\u0011HÆ\u0003J\t\u00104\u001a\u00020\u0013HÆ\u0003J{\u00105\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\t\u001a\u00020\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\b2\u000e\b\u0003\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0003\u0010\u0010\u001a\u00020\u00112\b\b\u0003\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020\u0011HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020(X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006<"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TodaysInfoCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "analyticsListValue", "headerTitle", "items", "", "Lcom/disney/wdpro/support/dashboard/TodaysInfoItem;", "selectedTabIdx", "", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/util/List;ILcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getSourceGroupId", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getUpdatedAt", "()J", "getAnalyticsListValue", "getHeaderTitle", "getItems", "()Ljava/util/List;", "getSelectedTabIdx", "()I", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TodaysInfoCardItem extends CardItem {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @NotNull
    private final String dynamicModuleId;

    @NotNull
    private final CardItem.Feature feature;

    @Nullable
    private final Text headerTitle;

    @NotNull
    private final List<TodaysInfoItem> items;

    @NotNull
    private final CardItem.Module moduleId;

    @Nullable
    private final Text moduleName;
    private final int selectedTabIdx;

    @Nullable
    private final String sourceGroupId;

    @NotNull
    private final CardItem.Template templateType;
    private final long updatedAt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public TodaysInfoCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module module, @JsonProperty("dynamicModuleId") @NotNull String str, @JsonProperty("sourceGroupId") @Nullable String str2, @JsonProperty("moduleName") @Nullable Text text, @JsonProperty("updatedAt") long j, @JsonProperty("analyticsListValue") @Nullable String str3, @JsonProperty("headerTitle") @Nullable Text text2, @JsonProperty("items") @NotNull List<TodaysInfoItem> list, @JsonProperty("selectedTabIdx") int i, @JsonProperty(FtueActivity.EXTRA_LOB_ID) @NotNull CardItem.Feature feature) {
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
        this.headerTitle = text2;
        this.items = list;
        this.selectedTabIdx = i;
        this.feature = feature;
        this.templateType = CardItem.Template.TODAYS_INFO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TodaysInfoCardItem copy$default(TodaysInfoCardItem todaysInfoCardItem, CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, List list, int i, CardItem.Feature feature, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            module = todaysInfoCardItem.moduleId;
        }
        if ((i2 & 2) != 0) {
            str = todaysInfoCardItem.dynamicModuleId;
        }
        if ((i2 & 4) != 0) {
            str2 = todaysInfoCardItem.sourceGroupId;
        }
        if ((i2 & 8) != 0) {
            text = todaysInfoCardItem.moduleName;
        }
        if ((i2 & 16) != 0) {
            j = todaysInfoCardItem.updatedAt;
        }
        if ((i2 & 32) != 0) {
            str3 = todaysInfoCardItem.analyticsListValue;
        }
        if ((i2 & 64) != 0) {
            text2 = todaysInfoCardItem.headerTitle;
        }
        if ((i2 & 128) != 0) {
            list = todaysInfoCardItem.items;
        }
        if ((i2 & 256) != 0) {
            i = todaysInfoCardItem.selectedTabIdx;
        }
        if ((i2 & 512) != 0) {
            feature = todaysInfoCardItem.feature;
        }
        CardItem.Feature feature2 = feature;
        List list2 = list;
        String str4 = str3;
        long j2 = j;
        String str5 = str2;
        Text text3 = text;
        return todaysInfoCardItem.copy(module, str, str5, text3, j2, str4, text2, list2, i, feature2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CardItem.Feature getFeature() {
        return this.feature;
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

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Text getHeaderTitle() {
        return this.headerTitle;
    }

    @NotNull
    public final List<TodaysInfoItem> component8() {
        return this.items;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getSelectedTabIdx() {
        return this.selectedTabIdx;
    }

    @NotNull
    public final TodaysInfoCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module moduleId, @JsonProperty("dynamicModuleId") @NotNull String dynamicModuleId, @JsonProperty("sourceGroupId") @Nullable String sourceGroupId, @JsonProperty("moduleName") @Nullable Text moduleName, @JsonProperty("updatedAt") long updatedAt, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue, @JsonProperty("headerTitle") @Nullable Text headerTitle, @JsonProperty("items") @NotNull List<TodaysInfoItem> items, @JsonProperty("selectedTabIdx") int selectedTabIdx, @JsonProperty(FtueActivity.EXTRA_LOB_ID) @NotNull CardItem.Feature feature) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new TodaysInfoCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, analyticsListValue, headerTitle, items, selectedTabIdx, feature);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TodaysInfoCardItem)) {
            return false;
        }
        TodaysInfoCardItem todaysInfoCardItem = (TodaysInfoCardItem) other;
        return this.moduleId == todaysInfoCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, todaysInfoCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, todaysInfoCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, todaysInfoCardItem.moduleName) && this.updatedAt == todaysInfoCardItem.updatedAt && Intrinsics.areEqual(this.analyticsListValue, todaysInfoCardItem.analyticsListValue) && Intrinsics.areEqual(this.headerTitle, todaysInfoCardItem.headerTitle) && Intrinsics.areEqual(this.items, todaysInfoCardItem.items) && this.selectedTabIdx == todaysInfoCardItem.selectedTabIdx && this.feature == todaysInfoCardItem.feature;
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

    @Nullable
    public final Text getHeaderTitle() {
        return this.headerTitle;
    }

    @NotNull
    public final List<TodaysInfoItem> getItems() {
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

    public final int getSelectedTabIdx() {
        return this.selectedTabIdx;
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
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Text text2 = this.headerTitle;
        return ((((((iHashCode4 + (text2 != null ? text2.hashCode() : 0)) * 31) + this.items.hashCode()) * 31) + Integer.hashCode(this.selectedTabIdx)) * 31) + this.feature.hashCode();
    }

    @NotNull
    public String toString() {
        return "TodaysInfoCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", analyticsListValue=" + this.analyticsListValue + ", headerTitle=" + this.headerTitle + ", items=" + this.items + ", selectedTabIdx=" + this.selectedTabIdx + ", feature=" + this.feature + ")";
    }

    public /* synthetic */ TodaysInfoCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, List list, int i, CardItem.Feature feature, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i2 & 2) != 0 ? module.getId() : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : text, (i2 & 16) != 0 ? System.currentTimeMillis() : j, (i2 & 32) != 0 ? null : str3, text2, list, (i2 & 256) != 0 ? 0 : i, (i2 & 512) != 0 ? CardItem.Feature.DASHBOARD : feature);
    }
}

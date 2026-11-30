package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003JY\u0010/\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u000e\b\u0003\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\"\u001a\u0004\u0018\u00010#8\u0017@\u0017X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u00067"}, d2 = {"Lcom/disney/wdpro/support/dashboard/OrderingItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "updatedAt", "", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "analyticsListValue", "order", "", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;JLcom/disney/wdpro/support/dashboard/CardItem$Feature;Ljava/lang/String;Ljava/util/List;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getSourceGroupId", "getUpdatedAt", "()J", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getAnalyticsListValue", "getOrder", "()Ljava/util/List;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "setTemplateType", "(Lcom/disney/wdpro/support/dashboard/CardItem$Template;)V", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "setModuleName", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderingItem extends CardItem {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @NotNull
    private final String dynamicModuleId;

    @NotNull
    private final CardItem.Feature feature;

    @NotNull
    private final CardItem.Module moduleId;

    @Nullable
    private Text moduleName;

    @NotNull
    private final List<String> order;

    @Nullable
    private final String sourceGroupId;

    @NotNull
    private CardItem.Template templateType;
    private final long updatedAt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public OrderingItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module module, @JsonProperty("dynamicModuleId") @NotNull String str, @JsonProperty("sourceGroupId") @Nullable String str2, @JsonProperty("updatedAt") long j, @JsonProperty(FtueActivity.EXTRA_LOB_ID) @NotNull CardItem.Feature feature, @JsonProperty("analyticsListValue") @Nullable String str3, @JsonProperty("order") @NotNull List<String> list) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        Intrinsics.checkNotNullParameter(list, "order");
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.updatedAt = j;
        this.feature = feature;
        this.analyticsListValue = str3;
        this.order = list;
        this.templateType = CardItem.Template.ORDERING;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderingItem copy$default(OrderingItem orderingItem, CardItem.Module module, String str, String str2, long j, CardItem.Feature feature, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            module = orderingItem.moduleId;
        }
        if ((i & 2) != 0) {
            str = orderingItem.dynamicModuleId;
        }
        if ((i & 4) != 0) {
            str2 = orderingItem.sourceGroupId;
        }
        if ((i & 8) != 0) {
            j = orderingItem.updatedAt;
        }
        if ((i & 16) != 0) {
            feature = orderingItem.feature;
        }
        if ((i & 32) != 0) {
            str3 = orderingItem.analyticsListValue;
        }
        if ((i & 64) != 0) {
            list = orderingItem.order;
        }
        List list2 = list;
        CardItem.Feature feature2 = feature;
        long j2 = j;
        String str4 = str2;
        return orderingItem.copy(module, str, str4, j2, feature2, str3, list2);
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

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CardItem.Feature getFeature() {
        return this.feature;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @NotNull
    public final List<String> component7() {
        return this.order;
    }

    @NotNull
    public final OrderingItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module moduleId, @JsonProperty("dynamicModuleId") @NotNull String dynamicModuleId, @JsonProperty("sourceGroupId") @Nullable String sourceGroupId, @JsonProperty("updatedAt") long updatedAt, @JsonProperty(FtueActivity.EXTRA_LOB_ID) @NotNull CardItem.Feature feature, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue, @JsonProperty("order") @NotNull List<String> order) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        Intrinsics.checkNotNullParameter(order, "order");
        return new OrderingItem(moduleId, dynamicModuleId, sourceGroupId, updatedAt, feature, analyticsListValue, order);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderingItem)) {
            return false;
        }
        OrderingItem orderingItem = (OrderingItem) other;
        return this.moduleId == orderingItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, orderingItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, orderingItem.sourceGroupId) && this.updatedAt == orderingItem.updatedAt && this.feature == orderingItem.feature && Intrinsics.areEqual(this.analyticsListValue, orderingItem.analyticsListValue) && Intrinsics.areEqual(this.order, orderingItem.order);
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

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @JsonIgnore
    @Nullable
    public Text getModuleName() {
        return this.moduleName;
    }

    @NotNull
    public final List<String> getOrder() {
        return this.order;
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
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31) + this.feature.hashCode()) * 31;
        String str2 = this.analyticsListValue;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.order.hashCode();
    }

    @JsonIgnore
    public void setModuleName(@Nullable Text text) {
        this.moduleName = text;
    }

    public void setTemplateType(@NotNull CardItem.Template template) {
        Intrinsics.checkNotNullParameter(template, "<set-?>");
        this.templateType = template;
    }

    @NotNull
    public String toString() {
        return "OrderingItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", updatedAt=" + this.updatedAt + ", feature=" + this.feature + ", analyticsListValue=" + this.analyticsListValue + ", order=" + this.order + ")";
    }

    public /* synthetic */ OrderingItem(CardItem.Module module, String str, String str2, long j, CardItem.Feature feature, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? System.currentTimeMillis() : j, feature, (i & 32) != 0 ? null : str3, list);
    }
}

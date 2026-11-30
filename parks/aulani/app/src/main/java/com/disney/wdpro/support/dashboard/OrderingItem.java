package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0002\u0010\u000eJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003JY\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00178W@WX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0010R\u001a\u0010 \u001a\u00020!X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u00067"}, d2 = {"Lcom/disney/wdpro/support/dashboard/OrderingItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "updatedAt", "", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "analyticsListValue", "order", "", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;JLcom/disney/wdpro/support/dashboard/CardItem$Feature;Ljava/lang/String;Ljava/util/List;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getDynamicModuleId", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "<set-?>", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "setModuleName", "(Lcom/disney/wdpro/support/dashboard/Text;)V", "getOrder", "()Ljava/util/List;", "getSourceGroupId", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "setTemplateType", "(Lcom/disney/wdpro/support/dashboard/CardItem$Template;)V", "getUpdatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OrderingItem extends CardItem {
    private final String analyticsListValue;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final CardItem.Module moduleId;
    private Text moduleName;
    private final List<String> order;
    private final String sourceGroupId;
    private CardItem.Template templateType;
    private final long updatedAt;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderingItem copy$default(OrderingItem orderingItem, CardItem.Module module, String str, String str2, long j, CardItem.Feature feature, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            module = orderingItem.getModuleId();
        }
        if ((i & 2) != 0) {
            str = orderingItem.getDynamicModuleId();
        }
        if ((i & 4) != 0) {
            str2 = orderingItem.getSourceGroupId();
        }
        if ((i & 8) != 0) {
            j = orderingItem.getUpdatedAt();
        }
        if ((i & 16) != 0) {
            feature = orderingItem.getFeature();
        }
        if ((i & 32) != 0) {
            str3 = orderingItem.getAnalyticsListValue();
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

    public final CardItem.Module component1() {
        return getModuleId();
    }

    public final String component2() {
        return getDynamicModuleId();
    }

    public final String component3() {
        return getSourceGroupId();
    }

    public final long component4() {
        return getUpdatedAt();
    }

    public final CardItem.Feature component5() {
        return getFeature();
    }

    public final String component6() {
        return getAnalyticsListValue();
    }

    public final List<String> component7() {
        return this.order;
    }

    public final OrderingItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, long updatedAt, CardItem.Feature feature, String analyticsListValue, List<String> order) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        Intrinsics.checkNotNullParameter(order, "order");
        return new OrderingItem(moduleId, dynamicModuleId, sourceGroupId, updatedAt, feature, analyticsListValue, order);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderingItem)) {
            return false;
        }
        OrderingItem orderingItem = (OrderingItem) other;
        return getModuleId() == orderingItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), orderingItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), orderingItem.getSourceGroupId()) && getUpdatedAt() == orderingItem.getUpdatedAt() && getFeature() == orderingItem.getFeature() && Intrinsics.areEqual(getAnalyticsListValue(), orderingItem.getAnalyticsListValue()) && Intrinsics.areEqual(this.order, orderingItem.order);
    }

    public int hashCode() {
        return (((((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + Long.hashCode(getUpdatedAt())) * 31) + getFeature().hashCode()) * 31) + (getAnalyticsListValue() != null ? getAnalyticsListValue().hashCode() : 0)) * 31) + this.order.hashCode();
    }

    public String toString() {
        return "OrderingItem(moduleId=" + getModuleId() + ", dynamicModuleId=" + getDynamicModuleId() + ", sourceGroupId=" + getSourceGroupId() + ", updatedAt=" + getUpdatedAt() + ", feature=" + getFeature() + ", analyticsListValue=" + getAnalyticsListValue() + ", order=" + this.order + ')';
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    public /* synthetic */ OrderingItem(CardItem.Module module, String str, String str2, long j, CardItem.Feature feature, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? System.currentTimeMillis() : j, feature, (i & 32) != 0 ? null : str3, list);
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderingItem(CardItem.Module module, String str, String str2, long j, CardItem.Feature feature, String str3, List<String> list) {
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

    public final List<String> getOrder() {
        return this.order;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    public void setTemplateType(CardItem.Template template) {
        Intrinsics.checkNotNullParameter(template, "<set-?>");
        this.templateType = template;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @JsonIgnore
    public Text getModuleName() {
        return this.moduleName;
    }

    @JsonIgnore
    public void setModuleName(Text text) {
        this.moduleName = text;
    }
}

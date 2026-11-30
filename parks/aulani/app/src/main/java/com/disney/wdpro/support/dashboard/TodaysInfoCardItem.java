package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0013HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010/\u001a\u00020\nHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u00103\u001a\u00020\u0011HÆ\u0003J{\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020\u0011HÖ\u0001J\t\u0010:\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0014\u0010$\u001a\u00020%X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006;"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TodaysInfoCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "analyticsListValue", "headerTitle", "items", "", "Lcom/disney/wdpro/support/dashboard/TodaysInfoItem;", "selectedTabIdx", "", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/util/List;ILcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getDynamicModuleId", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getHeaderTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "getItems", "()Ljava/util/List;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "getSelectedTabIdx", "()I", "getSourceGroupId", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getUpdatedAt", "()J", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TodaysInfoCardItem extends CardItem {
    private final String analyticsListValue;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final Text headerTitle;
    private final List<TodaysInfoItem> items;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final int selectedTabIdx;
    private final String sourceGroupId;
    private final CardItem.Template templateType;
    private final long updatedAt;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TodaysInfoCardItem copy$default(TodaysInfoCardItem todaysInfoCardItem, CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, List list, int i, CardItem.Feature feature, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            module = todaysInfoCardItem.getModuleId();
        }
        if ((i2 & 2) != 0) {
            str = todaysInfoCardItem.getDynamicModuleId();
        }
        if ((i2 & 4) != 0) {
            str2 = todaysInfoCardItem.getSourceGroupId();
        }
        if ((i2 & 8) != 0) {
            text = todaysInfoCardItem.getModuleName();
        }
        if ((i2 & 16) != 0) {
            j = todaysInfoCardItem.getUpdatedAt();
        }
        if ((i2 & 32) != 0) {
            str3 = todaysInfoCardItem.getAnalyticsListValue();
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
            feature = todaysInfoCardItem.getFeature();
        }
        CardItem.Feature feature2 = feature;
        List list2 = list;
        String str4 = str3;
        long j2 = j;
        String str5 = str2;
        Text text3 = text;
        return todaysInfoCardItem.copy(module, str, str5, text3, j2, str4, text2, list2, i, feature2);
    }

    public final CardItem.Module component1() {
        return getModuleId();
    }

    public final CardItem.Feature component10() {
        return getFeature();
    }

    public final String component2() {
        return getDynamicModuleId();
    }

    public final String component3() {
        return getSourceGroupId();
    }

    public final Text component4() {
        return getModuleName();
    }

    public final long component5() {
        return getUpdatedAt();
    }

    public final String component6() {
        return getAnalyticsListValue();
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Text getHeaderTitle() {
        return this.headerTitle;
    }

    public final List<TodaysInfoItem> component8() {
        return this.items;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getSelectedTabIdx() {
        return this.selectedTabIdx;
    }

    public final TodaysInfoCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, Text moduleName, long updatedAt, String analyticsListValue, Text headerTitle, List<TodaysInfoItem> items, int selectedTabIdx, CardItem.Feature feature) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new TodaysInfoCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, analyticsListValue, headerTitle, items, selectedTabIdx, feature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TodaysInfoCardItem)) {
            return false;
        }
        TodaysInfoCardItem todaysInfoCardItem = (TodaysInfoCardItem) other;
        return getModuleId() == todaysInfoCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), todaysInfoCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), todaysInfoCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), todaysInfoCardItem.getModuleName()) && getUpdatedAt() == todaysInfoCardItem.getUpdatedAt() && Intrinsics.areEqual(getAnalyticsListValue(), todaysInfoCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(this.headerTitle, todaysInfoCardItem.headerTitle) && Intrinsics.areEqual(this.items, todaysInfoCardItem.items) && this.selectedTabIdx == todaysInfoCardItem.selectedTabIdx && getFeature() == todaysInfoCardItem.getFeature();
    }

    public int hashCode() {
        int iHashCode = ((((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + Long.hashCode(getUpdatedAt())) * 31) + (getAnalyticsListValue() == null ? 0 : getAnalyticsListValue().hashCode())) * 31;
        Text text = this.headerTitle;
        return ((((((iHashCode + (text != null ? text.hashCode() : 0)) * 31) + this.items.hashCode()) * 31) + Integer.hashCode(this.selectedTabIdx)) * 31) + getFeature().hashCode();
    }

    public String toString() {
        return "TodaysInfoCardItem(moduleId=" + getModuleId() + ", dynamicModuleId=" + getDynamicModuleId() + ", sourceGroupId=" + getSourceGroupId() + ", moduleName=" + getModuleName() + ", updatedAt=" + getUpdatedAt() + ", analyticsListValue=" + getAnalyticsListValue() + ", headerTitle=" + this.headerTitle + ", items=" + this.items + ", selectedTabIdx=" + this.selectedTabIdx + ", feature=" + getFeature() + ')';
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    public /* synthetic */ TodaysInfoCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, List list, int i, CardItem.Feature feature, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i2 & 2) != 0 ? module.getId() : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : text, (i2 & 16) != 0 ? System.currentTimeMillis() : j, (i2 & 32) != 0 ? null : str3, text2, list, (i2 & 256) != 0 ? 0 : i, (i2 & 512) != 0 ? CardItem.Feature.DASHBOARD : feature);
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
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final Text getHeaderTitle() {
        return this.headerTitle;
    }

    public final List<TodaysInfoItem> getItems() {
        return this.items;
    }

    public final int getSelectedTabIdx() {
        return this.selectedTabIdx;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TodaysInfoCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, List<TodaysInfoItem> list, int i, CardItem.Feature feature) {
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

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }
}

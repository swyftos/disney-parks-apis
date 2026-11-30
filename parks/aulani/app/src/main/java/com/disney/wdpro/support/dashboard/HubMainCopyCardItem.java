package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0011J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003Jy\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0014\u0010\u001f\u001a\u00020 X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00066"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubMainCopyCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "analyticsListValue", "header", "copy", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLcom/disney/wdpro/support/dashboard/CardItem$Feature;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getBackgroundColor", "getCopy", "()Lcom/disney/wdpro/support/dashboard/Text;", "getDynamicModuleId", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getHeader", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "getSourceGroupId", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getUpdatedAt", "()J", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HubMainCopyCardItem extends CardItem {
    private final String analyticsListValue;
    private final String backgroundColor;
    private final Text copy;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final Text header;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final String sourceGroupId;
    private final CardItem.Template templateType;
    private final long updatedAt;

    public HubMainCopyCardItem() {
        this(null, null, null, null, 0L, null, null, null, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    public static /* synthetic */ HubMainCopyCardItem copy$default(HubMainCopyCardItem hubMainCopyCardItem, CardItem.Module module, String str, String str2, Text text, long j, CardItem.Feature feature, String str3, Text text2, Text text3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            module = hubMainCopyCardItem.getModuleId();
        }
        if ((i & 2) != 0) {
            str = hubMainCopyCardItem.getDynamicModuleId();
        }
        if ((i & 4) != 0) {
            str2 = hubMainCopyCardItem.getSourceGroupId();
        }
        if ((i & 8) != 0) {
            text = hubMainCopyCardItem.getModuleName();
        }
        if ((i & 16) != 0) {
            j = hubMainCopyCardItem.getUpdatedAt();
        }
        if ((i & 32) != 0) {
            feature = hubMainCopyCardItem.getFeature();
        }
        if ((i & 64) != 0) {
            str3 = hubMainCopyCardItem.getAnalyticsListValue();
        }
        if ((i & 128) != 0) {
            text2 = hubMainCopyCardItem.header;
        }
        if ((i & 256) != 0) {
            text3 = hubMainCopyCardItem.copy;
        }
        if ((i & 512) != 0) {
            str4 = hubMainCopyCardItem.backgroundColor;
        }
        String str5 = str4;
        Text text4 = text2;
        CardItem.Feature feature2 = feature;
        long j2 = j;
        String str6 = str2;
        Text text5 = text;
        return hubMainCopyCardItem.copy(module, str, str6, text5, j2, feature2, str3, text4, text3, str5);
    }

    public final CardItem.Module component1() {
        return getModuleId();
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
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

    public final CardItem.Feature component6() {
        return getFeature();
    }

    public final String component7() {
        return getAnalyticsListValue();
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Text getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Text getCopy() {
        return this.copy;
    }

    public final HubMainCopyCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, Text moduleName, long updatedAt, CardItem.Feature feature, String analyticsListValue, Text header, Text copy, String backgroundColor) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new HubMainCopyCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, feature, analyticsListValue, header, copy, backgroundColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubMainCopyCardItem)) {
            return false;
        }
        HubMainCopyCardItem hubMainCopyCardItem = (HubMainCopyCardItem) other;
        return getModuleId() == hubMainCopyCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), hubMainCopyCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), hubMainCopyCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), hubMainCopyCardItem.getModuleName()) && getUpdatedAt() == hubMainCopyCardItem.getUpdatedAt() && getFeature() == hubMainCopyCardItem.getFeature() && Intrinsics.areEqual(getAnalyticsListValue(), hubMainCopyCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(this.header, hubMainCopyCardItem.header) && Intrinsics.areEqual(this.copy, hubMainCopyCardItem.copy) && Intrinsics.areEqual(this.backgroundColor, hubMainCopyCardItem.backgroundColor);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + Long.hashCode(getUpdatedAt())) * 31) + getFeature().hashCode()) * 31) + (getAnalyticsListValue() == null ? 0 : getAnalyticsListValue().hashCode())) * 31;
        Text text = this.header;
        int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
        Text text2 = this.copy;
        int iHashCode3 = (iHashCode2 + (text2 == null ? 0 : text2.hashCode())) * 31;
        String str = this.backgroundColor;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "HubMainCopyCardItem(moduleId=" + getModuleId() + ", dynamicModuleId=" + getDynamicModuleId() + ", sourceGroupId=" + getSourceGroupId() + ", moduleName=" + getModuleName() + ", updatedAt=" + getUpdatedAt() + ", feature=" + getFeature() + ", analyticsListValue=" + getAnalyticsListValue() + ", header=" + this.header + ", copy=" + this.copy + ", backgroundColor=" + this.backgroundColor + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HubMainCopyCardItem(CardItem.Module module, String str, String str2, Text text, long j, CardItem.Feature feature, String str3, Text text2, Text text3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        module = (i & 1) != 0 ? CardItem.Module.HUB_COPY : module;
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) != 0 ? CardItem.Feature.HUB : feature, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : text2, (i & 256) != 0 ? null : text3, (i & 512) != 0 ? null : str4);
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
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
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final Text getHeader() {
        return this.header;
    }

    public final Text getCopy() {
        return this.copy;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HubMainCopyCardItem(CardItem.Module module, String str, String str2, Text text, long j, CardItem.Feature feature, String str3, Text text2, Text text3, String str4) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.updatedAt = j;
        this.feature = feature;
        this.analyticsListValue = str3;
        this.header = text2;
        this.copy = text3;
        this.backgroundColor = str4;
        this.templateType = CardItem.Template.HUB_COPY;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }
}

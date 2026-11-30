package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÕ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a¢\u0006\u0002\u0010\u001bJ\t\u00109\u001a\u00020\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\t\u0010B\u001a\u00020\u001aHÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010F\u001a\u00020\nHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003JÙ\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aHÆ\u0001J\u0013\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010OHÖ\u0003J\t\u0010P\u001a\u00020QHÖ\u0001J\t\u0010R\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0014\u0010\u0019\u001a\u00020\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010'R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010'R\u0014\u00102\u001a\u000203X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b6\u0010'R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108¨\u0006S"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubFeaturedCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "analyticsListValue", "title", "subtitle", "backgroundColorHex", "backgroundGradientColor1Hex", "backgroundGradientColor2Hex", "backgroundImage", "description", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "note", "noteBackgroundColorHex", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/disney/wdpro/support/flex/ColorUI;", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getBackgroundColor", "()Lcom/disney/wdpro/support/flex/ColorUI;", "getBackgroundColorHex", "getBackgroundGradientColor1Hex", "getBackgroundGradientColor2Hex", "getBackgroundImage", "getCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getDescription", "()Lcom/disney/wdpro/support/dashboard/Text;", "getDynamicModuleId", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "getNote", "getNoteBackgroundColorHex", "getSourceGroupId", "getSubtitle", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTitle", "getUpdatedAt", "()J", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HubFeaturedCardItem extends CardItem {
    private final String analyticsListValue;
    private final ColorUI backgroundColor;
    private final String backgroundColorHex;
    private final String backgroundGradientColor1Hex;
    private final String backgroundGradientColor2Hex;
    private final String backgroundImage;
    private final CTA cta;
    private final Text description;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final Text note;
    private final String noteBackgroundColorHex;
    private final String sourceGroupId;
    private final Text subtitle;
    private final CardItem.Template templateType;
    private final Text title;
    private final long updatedAt;

    public HubFeaturedCardItem() {
        this(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public static /* synthetic */ HubFeaturedCardItem copy$default(HubFeaturedCardItem hubFeaturedCardItem, CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, Text text3, String str4, String str5, String str6, String str7, Text text4, CTA cta, Text text5, String str8, ColorUI colorUI, CardItem.Feature feature, int i, Object obj) {
        CardItem.Module moduleId = (i & 1) != 0 ? hubFeaturedCardItem.getModuleId() : module;
        return hubFeaturedCardItem.copy(moduleId, (i & 2) != 0 ? hubFeaturedCardItem.getDynamicModuleId() : str, (i & 4) != 0 ? hubFeaturedCardItem.getSourceGroupId() : str2, (i & 8) != 0 ? hubFeaturedCardItem.getModuleName() : text, (i & 16) != 0 ? hubFeaturedCardItem.getUpdatedAt() : j, (i & 32) != 0 ? hubFeaturedCardItem.getAnalyticsListValue() : str3, (i & 64) != 0 ? hubFeaturedCardItem.title : text2, (i & 128) != 0 ? hubFeaturedCardItem.subtitle : text3, (i & 256) != 0 ? hubFeaturedCardItem.backgroundColorHex : str4, (i & 512) != 0 ? hubFeaturedCardItem.backgroundGradientColor1Hex : str5, (i & 1024) != 0 ? hubFeaturedCardItem.backgroundGradientColor2Hex : str6, (i & 2048) != 0 ? hubFeaturedCardItem.backgroundImage : str7, (i & 4096) != 0 ? hubFeaturedCardItem.description : text4, (i & 8192) != 0 ? hubFeaturedCardItem.cta : cta, (i & 16384) != 0 ? hubFeaturedCardItem.note : text5, (i & DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE) != 0 ? hubFeaturedCardItem.noteBackgroundColorHex : str8, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? hubFeaturedCardItem.backgroundColor : colorUI, (i & 131072) != 0 ? hubFeaturedCardItem.getFeature() : feature);
    }

    public final CardItem.Module component1() {
        return getModuleId();
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBackgroundGradientColor1Hex() {
        return this.backgroundGradientColor1Hex;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getBackgroundGradientColor2Hex() {
        return this.backgroundGradientColor2Hex;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Text getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Text getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getNoteBackgroundColorHex() {
        return this.noteBackgroundColorHex;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final ColorUI getBackgroundColor() {
        return this.backgroundColor;
    }

    public final CardItem.Feature component18() {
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
    public final Text getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    public final HubFeaturedCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, Text moduleName, long updatedAt, String analyticsListValue, Text title, Text subtitle, String backgroundColorHex, String backgroundGradientColor1Hex, String backgroundGradientColor2Hex, String backgroundImage, Text description, CTA cta, Text note, String noteBackgroundColorHex, ColorUI backgroundColor, CardItem.Feature feature) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new HubFeaturedCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, analyticsListValue, title, subtitle, backgroundColorHex, backgroundGradientColor1Hex, backgroundGradientColor2Hex, backgroundImage, description, cta, note, noteBackgroundColorHex, backgroundColor, feature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubFeaturedCardItem)) {
            return false;
        }
        HubFeaturedCardItem hubFeaturedCardItem = (HubFeaturedCardItem) other;
        return getModuleId() == hubFeaturedCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), hubFeaturedCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), hubFeaturedCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), hubFeaturedCardItem.getModuleName()) && getUpdatedAt() == hubFeaturedCardItem.getUpdatedAt() && Intrinsics.areEqual(getAnalyticsListValue(), hubFeaturedCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(this.title, hubFeaturedCardItem.title) && Intrinsics.areEqual(this.subtitle, hubFeaturedCardItem.subtitle) && Intrinsics.areEqual(this.backgroundColorHex, hubFeaturedCardItem.backgroundColorHex) && Intrinsics.areEqual(this.backgroundGradientColor1Hex, hubFeaturedCardItem.backgroundGradientColor1Hex) && Intrinsics.areEqual(this.backgroundGradientColor2Hex, hubFeaturedCardItem.backgroundGradientColor2Hex) && Intrinsics.areEqual(this.backgroundImage, hubFeaturedCardItem.backgroundImage) && Intrinsics.areEqual(this.description, hubFeaturedCardItem.description) && Intrinsics.areEqual(this.cta, hubFeaturedCardItem.cta) && Intrinsics.areEqual(this.note, hubFeaturedCardItem.note) && Intrinsics.areEqual(this.noteBackgroundColorHex, hubFeaturedCardItem.noteBackgroundColorHex) && Intrinsics.areEqual(this.backgroundColor, hubFeaturedCardItem.backgroundColor) && getFeature() == hubFeaturedCardItem.getFeature();
    }

    public int hashCode() {
        int iHashCode = ((((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + Long.hashCode(getUpdatedAt())) * 31) + (getAnalyticsListValue() == null ? 0 : getAnalyticsListValue().hashCode())) * 31;
        Text text = this.title;
        int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
        Text text2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (text2 == null ? 0 : text2.hashCode())) * 31;
        String str = this.backgroundColorHex;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backgroundGradientColor1Hex;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundGradientColor2Hex;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backgroundImage;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Text text3 = this.description;
        int iHashCode8 = (iHashCode7 + (text3 == null ? 0 : text3.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode9 = (iHashCode8 + (cta == null ? 0 : cta.hashCode())) * 31;
        Text text4 = this.note;
        int iHashCode10 = (iHashCode9 + (text4 == null ? 0 : text4.hashCode())) * 31;
        String str5 = this.noteBackgroundColorHex;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ColorUI colorUI = this.backgroundColor;
        return ((iHashCode11 + (colorUI != null ? colorUI.hashCode() : 0)) * 31) + getFeature().hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HubFeaturedCardItem(moduleId=");
        sb.append(getModuleId()).append(", dynamicModuleId=").append(getDynamicModuleId()).append(", sourceGroupId=").append(getSourceGroupId()).append(", moduleName=").append(getModuleName()).append(", updatedAt=").append(getUpdatedAt()).append(", analyticsListValue=").append(getAnalyticsListValue()).append(", title=").append(this.title).append(", subtitle=").append(this.subtitle).append(", backgroundColorHex=").append(this.backgroundColorHex).append(", backgroundGradientColor1Hex=").append(this.backgroundGradientColor1Hex).append(", backgroundGradientColor2Hex=").append(this.backgroundGradientColor2Hex).append(", backgroundImage=");
        sb.append(this.backgroundImage).append(", description=").append(this.description).append(", cta=").append(this.cta).append(", note=").append(this.note).append(", noteBackgroundColorHex=").append(this.noteBackgroundColorHex).append(", backgroundColor=").append(this.backgroundColor).append(", feature=").append(getFeature()).append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HubFeaturedCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, Text text3, String str4, String str5, String str6, String str7, Text text4, CTA cta, Text text5, String str8, ColorUI colorUI, CardItem.Feature feature, int i, DefaultConstructorMarker defaultConstructorMarker) {
        CardItem.Module module2 = (i & 1) != 0 ? CardItem.Module.HUB_FEATURED : module;
        String id = (i & 2) != 0 ? module2.getId() : str;
        String str9 = (i & 4) != 0 ? null : str2;
        Text text6 = (i & 8) != 0 ? null : text;
        long jCurrentTimeMillis = (i & 16) != 0 ? System.currentTimeMillis() : j;
        String str10 = (i & 32) != 0 ? null : str3;
        Text text7 = (i & 64) != 0 ? null : text2;
        Text text8 = (i & 128) != 0 ? null : text3;
        String str11 = (i & 256) != 0 ? null : str4;
        String str12 = (i & 512) != 0 ? null : str5;
        String str13 = (i & 1024) != 0 ? null : str6;
        String str14 = (i & 2048) != 0 ? null : str7;
        Text text9 = (i & 4096) != 0 ? null : text4;
        CTA cta2 = (i & 8192) != 0 ? null : cta;
        this(module2, id, str9, text6, jCurrentTimeMillis, str10, text7, text8, str11, str12, str13, str14, text9, cta2, (i & 16384) != 0 ? null : text5, (i & DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE) != 0 ? null : str8, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : colorUI, (i & 131072) != 0 ? CardItem.Feature.HUB : feature);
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
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final Text getTitle() {
        return this.title;
    }

    public final Text getSubtitle() {
        return this.subtitle;
    }

    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    public final String getBackgroundGradientColor1Hex() {
        return this.backgroundGradientColor1Hex;
    }

    public final String getBackgroundGradientColor2Hex() {
        return this.backgroundGradientColor2Hex;
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final Text getDescription() {
        return this.description;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final Text getNote() {
        return this.note;
    }

    public final String getNoteBackgroundColorHex() {
        return this.noteBackgroundColorHex;
    }

    public final ColorUI getBackgroundColor() {
        return this.backgroundColor;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HubFeaturedCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, Text text3, String str4, String str5, String str6, String str7, Text text4, CTA cta, Text text5, String str8, ColorUI colorUI, CardItem.Feature feature) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.updatedAt = j;
        this.analyticsListValue = str3;
        this.title = text2;
        this.subtitle = text3;
        this.backgroundColorHex = str4;
        this.backgroundGradientColor1Hex = str5;
        this.backgroundGradientColor2Hex = str6;
        this.backgroundImage = str7;
        this.description = text4;
        this.cta = cta;
        this.note = text5;
        this.noteBackgroundColorHex = str8;
        this.backgroundColor = colorUI;
        this.feature = feature;
        this.templateType = CardItem.Template.HUB_FEATURED;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }
}

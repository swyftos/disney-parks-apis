package com.disney.wdpro.facility.model.extended_categories;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.facility.flex.ImageDTO;
import com.disney.wdpro.facility.flex.ItemDTO;
import com.disney.wdpro.facility.flex.TextDTO;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Context.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u0016\b\u0001\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u000fJ\u0017\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003Ju\u0010%\u001a\u00020\u00002\u0016\b\u0003\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015¨\u0006,"}, d2 = {"Lcom/disney/wdpro/facility/model/extended_categories/Context;", "", "analytics", "", "", "headerImage", "Lcom/disney/wdpro/facility/flex/ImageDTO;", "listCountHeader", "Lcom/disney/wdpro/facility/flex/TextDTO;", "minAppVersion", "maxAppVersion", "pin", "Lcom/disney/wdpro/facility/flex/ItemDTO;", "subtitle", "title", "(Ljava/util/Map;Lcom/disney/wdpro/facility/flex/ImageDTO;Lcom/disney/wdpro/facility/flex/TextDTO;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ItemDTO;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/TextDTO;)V", "getAnalytics", "()Ljava/util/Map;", "getHeaderImage", "()Lcom/disney/wdpro/facility/flex/ImageDTO;", "getListCountHeader", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "getMaxAppVersion", "()Ljava/lang/String;", "getMinAppVersion", "getPin", "()Lcom/disney/wdpro/facility/flex/ItemDTO;", "getSubtitle", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class Context {
    private final Map<String, String> analytics;
    private final ImageDTO headerImage;
    private final TextDTO listCountHeader;
    private final String maxAppVersion;
    private final String minAppVersion;
    private final ItemDTO pin;
    private final TextDTO subtitle;
    private final TextDTO title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Context copy$default(Context context, Map map, ImageDTO imageDTO, TextDTO textDTO, String str, String str2, ItemDTO itemDTO, TextDTO textDTO2, TextDTO textDTO3, int i, Object obj) {
        if ((i & 1) != 0) {
            map = context.analytics;
        }
        if ((i & 2) != 0) {
            imageDTO = context.headerImage;
        }
        if ((i & 4) != 0) {
            textDTO = context.listCountHeader;
        }
        if ((i & 8) != 0) {
            str = context.minAppVersion;
        }
        if ((i & 16) != 0) {
            str2 = context.maxAppVersion;
        }
        if ((i & 32) != 0) {
            itemDTO = context.pin;
        }
        if ((i & 64) != 0) {
            textDTO2 = context.subtitle;
        }
        if ((i & 128) != 0) {
            textDTO3 = context.title;
        }
        TextDTO textDTO4 = textDTO2;
        TextDTO textDTO5 = textDTO3;
        String str3 = str2;
        ItemDTO itemDTO2 = itemDTO;
        return context.copy(map, imageDTO, textDTO, str, str3, itemDTO2, textDTO4, textDTO5);
    }

    public final Map<String, String> component1() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageDTO getHeaderImage() {
        return this.headerImage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextDTO getListCountHeader() {
        return this.listCountHeader;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ItemDTO getPin() {
        return this.pin;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextDTO getTitle() {
        return this.title;
    }

    public final Context copy(@JsonProperty("analytics") Map<String, String> analytics, @JsonProperty("headerImage") ImageDTO headerImage, @JsonProperty("listCountHeader") TextDTO listCountHeader, @JsonProperty("minAppVersion") String minAppVersion, @JsonProperty("maxAppVersion") String maxAppVersion, @JsonProperty("pin") ItemDTO pin, @JsonProperty("subtitle") TextDTO subtitle, @JsonProperty("title") TextDTO title) {
        return new Context(analytics, headerImage, listCountHeader, minAppVersion, maxAppVersion, pin, subtitle, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Context)) {
            return false;
        }
        Context context = (Context) other;
        return Intrinsics.areEqual(this.analytics, context.analytics) && Intrinsics.areEqual(this.headerImage, context.headerImage) && Intrinsics.areEqual(this.listCountHeader, context.listCountHeader) && Intrinsics.areEqual(this.minAppVersion, context.minAppVersion) && Intrinsics.areEqual(this.maxAppVersion, context.maxAppVersion) && Intrinsics.areEqual(this.pin, context.pin) && Intrinsics.areEqual(this.subtitle, context.subtitle) && Intrinsics.areEqual(this.title, context.title);
    }

    public int hashCode() {
        Map<String, String> map = this.analytics;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        ImageDTO imageDTO = this.headerImage;
        int iHashCode2 = (iHashCode + (imageDTO == null ? 0 : imageDTO.hashCode())) * 31;
        TextDTO textDTO = this.listCountHeader;
        int iHashCode3 = (iHashCode2 + (textDTO == null ? 0 : textDTO.hashCode())) * 31;
        String str = this.minAppVersion;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.maxAppVersion;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ItemDTO itemDTO = this.pin;
        int iHashCode6 = (iHashCode5 + (itemDTO == null ? 0 : itemDTO.hashCode())) * 31;
        TextDTO textDTO2 = this.subtitle;
        int iHashCode7 = (iHashCode6 + (textDTO2 == null ? 0 : textDTO2.hashCode())) * 31;
        TextDTO textDTO3 = this.title;
        return iHashCode7 + (textDTO3 != null ? textDTO3.hashCode() : 0);
    }

    public String toString() {
        return "Context(analytics=" + this.analytics + ", headerImage=" + this.headerImage + ", listCountHeader=" + this.listCountHeader + ", minAppVersion=" + this.minAppVersion + ", maxAppVersion=" + this.maxAppVersion + ", pin=" + this.pin + ", subtitle=" + this.subtitle + ", title=" + this.title + ')';
    }

    public Context(@JsonProperty("analytics") Map<String, String> map, @JsonProperty("headerImage") ImageDTO imageDTO, @JsonProperty("listCountHeader") TextDTO textDTO, @JsonProperty("minAppVersion") String str, @JsonProperty("maxAppVersion") String str2, @JsonProperty("pin") ItemDTO itemDTO, @JsonProperty("subtitle") TextDTO textDTO2, @JsonProperty("title") TextDTO textDTO3) {
        this.analytics = map;
        this.headerImage = imageDTO;
        this.listCountHeader = textDTO;
        this.minAppVersion = str;
        this.maxAppVersion = str2;
        this.pin = itemDTO;
        this.subtitle = textDTO2;
        this.title = textDTO3;
    }

    public final Map<String, String> getAnalytics() {
        return this.analytics;
    }

    public final ImageDTO getHeaderImage() {
        return this.headerImage;
    }

    public final TextDTO getListCountHeader() {
        return this.listCountHeader;
    }

    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    public final ItemDTO getPin() {
        return this.pin;
    }

    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    public final TextDTO getTitle() {
        return this.title;
    }
}

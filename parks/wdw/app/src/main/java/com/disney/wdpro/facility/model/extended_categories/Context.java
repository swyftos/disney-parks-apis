package com.disney.wdpro.facility.model.extended_categories;

import com.disney.wdpro.facility.flex.ImageDTO;
import com.disney.wdpro.facility.flex.ItemDTO;
import com.disney.wdpro.facility.flex.TextDTO;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.looksery.sdk.touch.Gestures;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0016\b\u0001\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003Ju\u0010&\u001a\u00020\u00002\u0016\b\u0003\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016¨\u0006-"}, d2 = {"Lcom/disney/wdpro/facility/model/extended_categories/Context;", "", "analytics", "", "", "headerImage", "Lcom/disney/wdpro/facility/flex/ImageDTO;", "listCountHeader", "Lcom/disney/wdpro/facility/flex/TextDTO;", "minAppVersion", "maxAppVersion", "pin", "Lcom/disney/wdpro/facility/flex/ItemDTO;", "subtitle", "title", "<init>", "(Ljava/util/Map;Lcom/disney/wdpro/facility/flex/ImageDTO;Lcom/disney/wdpro/facility/flex/TextDTO;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ItemDTO;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/TextDTO;)V", "getAnalytics", "()Ljava/util/Map;", "getHeaderImage", "()Lcom/disney/wdpro/facility/flex/ImageDTO;", "getListCountHeader", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "getMinAppVersion", "()Ljava/lang/String;", "getMaxAppVersion", "getPin", "()Lcom/disney/wdpro/facility/flex/ItemDTO;", "getSubtitle", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Context {

    @Nullable
    private final Map<String, String> analytics;

    @Nullable
    private final ImageDTO headerImage;

    @Nullable
    private final TextDTO listCountHeader;

    @Nullable
    private final String maxAppVersion;

    @Nullable
    private final String minAppVersion;

    @Nullable
    private final ItemDTO pin;

    @Nullable
    private final TextDTO subtitle;

    @Nullable
    private final TextDTO title;

    public Context(@JsonProperty("analytics") @Nullable Map<String, String> map, @JsonProperty("headerImage") @Nullable ImageDTO imageDTO, @JsonProperty("listCountHeader") @Nullable TextDTO textDTO, @JsonProperty("minAppVersion") @Nullable String str, @JsonProperty("maxAppVersion") @Nullable String str2, @JsonProperty("pin") @Nullable ItemDTO itemDTO, @JsonProperty("subtitle") @Nullable TextDTO textDTO2, @JsonProperty("title") @Nullable TextDTO textDTO3) {
        this.analytics = map;
        this.headerImage = imageDTO;
        this.listCountHeader = textDTO;
        this.minAppVersion = str;
        this.maxAppVersion = str2;
        this.pin = itemDTO;
        this.subtitle = textDTO2;
        this.title = textDTO3;
    }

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
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            textDTO3 = context.title;
        }
        TextDTO textDTO4 = textDTO2;
        TextDTO textDTO5 = textDTO3;
        String str3 = str2;
        ItemDTO itemDTO2 = itemDTO;
        return context.copy(map, imageDTO, textDTO, str, str3, itemDTO2, textDTO4, textDTO5);
    }

    @Nullable
    public final Map<String, String> component1() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageDTO getHeaderImage() {
        return this.headerImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextDTO getListCountHeader() {
        return this.listCountHeader;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ItemDTO getPin() {
        return this.pin;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextDTO getTitle() {
        return this.title;
    }

    @NotNull
    public final Context copy(@JsonProperty("analytics") @Nullable Map<String, String> analytics, @JsonProperty("headerImage") @Nullable ImageDTO headerImage, @JsonProperty("listCountHeader") @Nullable TextDTO listCountHeader, @JsonProperty("minAppVersion") @Nullable String minAppVersion, @JsonProperty("maxAppVersion") @Nullable String maxAppVersion, @JsonProperty("pin") @Nullable ItemDTO pin, @JsonProperty("subtitle") @Nullable TextDTO subtitle, @JsonProperty("title") @Nullable TextDTO title) {
        return new Context(analytics, headerImage, listCountHeader, minAppVersion, maxAppVersion, pin, subtitle, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Context)) {
            return false;
        }
        Context context = (Context) other;
        return Intrinsics.areEqual(this.analytics, context.analytics) && Intrinsics.areEqual(this.headerImage, context.headerImage) && Intrinsics.areEqual(this.listCountHeader, context.listCountHeader) && Intrinsics.areEqual(this.minAppVersion, context.minAppVersion) && Intrinsics.areEqual(this.maxAppVersion, context.maxAppVersion) && Intrinsics.areEqual(this.pin, context.pin) && Intrinsics.areEqual(this.subtitle, context.subtitle) && Intrinsics.areEqual(this.title, context.title);
    }

    @Nullable
    public final Map<String, String> getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final ImageDTO getHeaderImage() {
        return this.headerImage;
    }

    @Nullable
    public final TextDTO getListCountHeader() {
        return this.listCountHeader;
    }

    @Nullable
    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    @Nullable
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    public final ItemDTO getPin() {
        return this.pin;
    }

    @Nullable
    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final TextDTO getTitle() {
        return this.title;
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

    @NotNull
    public String toString() {
        return "Context(analytics=" + this.analytics + ", headerImage=" + this.headerImage + ", listCountHeader=" + this.listCountHeader + ", minAppVersion=" + this.minAppVersion + ", maxAppVersion=" + this.maxAppVersion + ", pin=" + this.pin + ", subtitle=" + this.subtitle + ", title=" + this.title + ")";
    }
}

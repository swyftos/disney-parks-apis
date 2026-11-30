package com.disney.wdpro.sag.data.service.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Jk\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006("}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/BannerElement;", "", "type", "", "values", "", "Lcom/disney/wdpro/sag/data/service/model/BannerElementValue;", "color", "width", "height", "alpha", "src", "alt", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getValues", "()Ljava/util/List;", "getColor", "getWidth", "getHeight", "getAlpha", "getSrc", "getAlt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class BannerElement {
    public static final int $stable = 8;

    @Nullable
    private final String alpha;

    @Nullable
    private final String alt;

    @Nullable
    private final String color;

    @NotNull
    private final String height;

    @Nullable
    private final String src;

    @Nullable
    private final String type;

    @NotNull
    private final List<BannerElementValue> values;

    @Nullable
    private final String width;

    public BannerElement(@Nullable String str, @NotNull List<BannerElementValue> list, @Nullable String str2, @Nullable String str3, @NotNull String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        Intrinsics.checkNotNullParameter(list, "values");
        Intrinsics.checkNotNullParameter(str4, "height");
        this.type = str;
        this.values = list;
        this.color = str2;
        this.width = str3;
        this.height = str4;
        this.alpha = str5;
        this.src = str6;
        this.alt = str7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BannerElement copy$default(BannerElement bannerElement, String str, List list, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bannerElement.type;
        }
        if ((i & 2) != 0) {
            list = bannerElement.values;
        }
        if ((i & 4) != 0) {
            str2 = bannerElement.color;
        }
        if ((i & 8) != 0) {
            str3 = bannerElement.width;
        }
        if ((i & 16) != 0) {
            str4 = bannerElement.height;
        }
        if ((i & 32) != 0) {
            str5 = bannerElement.alpha;
        }
        if ((i & 64) != 0) {
            str6 = bannerElement.src;
        }
        if ((i & 128) != 0) {
            str7 = bannerElement.alt;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        return bannerElement.copy(str, list, str2, str3, str10, str11, str8, str9);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final List<BannerElementValue> component2() {
        return this.values;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWidth() {
        return this.width;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHeight() {
        return this.height;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAlpha() {
        return this.alpha;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAlt() {
        return this.alt;
    }

    @NotNull
    public final BannerElement copy(@Nullable String type, @NotNull List<BannerElementValue> values, @Nullable String color, @Nullable String width, @NotNull String height, @Nullable String alpha, @Nullable String src, @Nullable String alt) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(height, "height");
        return new BannerElement(type, values, color, width, height, alpha, src, alt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BannerElement)) {
            return false;
        }
        BannerElement bannerElement = (BannerElement) other;
        return Intrinsics.areEqual(this.type, bannerElement.type) && Intrinsics.areEqual(this.values, bannerElement.values) && Intrinsics.areEqual(this.color, bannerElement.color) && Intrinsics.areEqual(this.width, bannerElement.width) && Intrinsics.areEqual(this.height, bannerElement.height) && Intrinsics.areEqual(this.alpha, bannerElement.alpha) && Intrinsics.areEqual(this.src, bannerElement.src) && Intrinsics.areEqual(this.alt, bannerElement.alt);
    }

    @Nullable
    public final String getAlpha() {
        return this.alpha;
    }

    @Nullable
    public final String getAlt() {
        return this.alt;
    }

    @Nullable
    public final String getColor() {
        return this.color;
    }

    @NotNull
    public final String getHeight() {
        return this.height;
    }

    @Nullable
    public final String getSrc() {
        return this.src;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final List<BannerElementValue> getValues() {
        return this.values;
    }

    @Nullable
    public final String getWidth() {
        return this.width;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.values.hashCode()) * 31;
        String str2 = this.color;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.width;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.height.hashCode()) * 31;
        String str4 = this.alpha;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.src;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.alt;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BannerElement(type=" + this.type + ", values=" + this.values + ", color=" + this.color + ", width=" + this.width + ", height=" + this.height + ", alpha=" + this.alpha + ", src=" + this.src + ", alt=" + this.alt + ")";
    }
}

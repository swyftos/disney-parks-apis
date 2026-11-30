package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.ReaderJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b/\u0018\u00002\u00020\u0001Bç\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001d\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b)\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b*\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b+\u0010%R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001d\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010(R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001d\u001a\u0004\b.\u0010\u001f\"\u0004\b/\u0010(R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010(R$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010 \u001a\u0004\b2\u0010\"\"\u0004\b3\u00104R$\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010 \u001a\u0004\b5\u0010\"\"\u0004\b6\u00104R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b7\u0010\u001f\"\u0004\b8\u0010(R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b9\u0010\u001f\"\u0004\b:\u0010(R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010 \u001a\u0004\b>\u0010\"R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010 \u001a\u0004\b?\u0010\"R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010 \u001a\u0004\b@\u0010\"R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\bA\u0010\"¨\u0006B"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/SpecialRequestTypeRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "headingText", "", "headingTextColor", "", "headingTextSize", "headingTextAccessibility", "subHeadingText", "subHeadingTextColor", "subHeadingTextSize", "subHeadingTextAccessibility", "imageUrl", "loadRoundedImageFromUrl", "imageDrawableResource", "loadRoundedImageFromDrawable", CBDineDetailConstants.IMAGE_ACCESSIBILITY, "contentDescription", "", "splitViewForAccessibility", "marginTop", "marginBottom", "marginRight", "marginLeft", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getViewType", "()I", "Ljava/lang/String;", "getHeadingText", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getHeadingTextColor", "()Ljava/lang/Integer;", "Ljava/lang/Float;", "getHeadingTextSize", "()Ljava/lang/Float;", "getHeadingTextAccessibility", "setHeadingTextAccessibility", "(Ljava/lang/String;)V", "getSubHeadingText", "getSubHeadingTextColor", "getSubHeadingTextSize", "getSubHeadingTextAccessibility", "setSubHeadingTextAccessibility", "getImageUrl", "setImageUrl", "getLoadRoundedImageFromUrl", "setLoadRoundedImageFromUrl", "getImageDrawableResource", "setImageDrawableResource", "(Ljava/lang/Integer;)V", "getLoadRoundedImageFromDrawable", "setLoadRoundedImageFromDrawable", "getImageAccessibility", "setImageAccessibility", "getContentDescription", "setContentDescription", "Ljava/lang/Boolean;", "getSplitViewForAccessibility", "()Ljava/lang/Boolean;", "getMarginTop", "getMarginBottom", "getMarginRight", "getMarginLeft", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpecialRequestTypeRecyclerModel implements com.disney.wdpro.commons.adapter.g {

    @Nullable
    private String contentDescription;

    @NotNull
    private final String headingText;

    @Nullable
    private String headingTextAccessibility;

    @Nullable
    private final Integer headingTextColor;

    @Nullable
    private final Float headingTextSize;

    @Nullable
    private String imageAccessibility;

    @Nullable
    private Integer imageDrawableResource;

    @Nullable
    private String imageUrl;

    @Nullable
    private Integer loadRoundedImageFromDrawable;

    @Nullable
    private String loadRoundedImageFromUrl;

    @Nullable
    private final Integer marginBottom;

    @Nullable
    private final Integer marginLeft;

    @Nullable
    private final Integer marginRight;

    @Nullable
    private final Integer marginTop;

    @Nullable
    private final Boolean splitViewForAccessibility;

    @Nullable
    private final String subHeadingText;

    @Nullable
    private String subHeadingTextAccessibility;

    @Nullable
    private final Integer subHeadingTextColor;

    @Nullable
    private final Float subHeadingTextSize;

    public SpecialRequestTypeRecyclerModel(@NotNull String str, @Nullable Integer num, @Nullable Float f, @Nullable String str2, @Nullable String str3, @Nullable Integer num2, @Nullable Float f2, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Integer num3, @Nullable Integer num4, @Nullable String str7, @Nullable String str8, @Nullable Boolean bool, @Nullable Integer num5, @Nullable Integer num6, @Nullable Integer num7, @Nullable Integer num8) {
        Intrinsics.checkNotNullParameter(str, "headingText");
        this.headingText = str;
        this.headingTextColor = num;
        this.headingTextSize = f;
        this.headingTextAccessibility = str2;
        this.subHeadingText = str3;
        this.subHeadingTextColor = num2;
        this.subHeadingTextSize = f2;
        this.subHeadingTextAccessibility = str4;
        this.imageUrl = str5;
        this.loadRoundedImageFromUrl = str6;
        this.imageDrawableResource = num3;
        this.loadRoundedImageFromDrawable = num4;
        this.imageAccessibility = str7;
        this.contentDescription = str8;
        this.splitViewForAccessibility = bool;
        this.marginTop = num5;
        this.marginBottom = num6;
        this.marginRight = num7;
        this.marginLeft = num8;
    }

    @Nullable
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final String getHeadingText() {
        return this.headingText;
    }

    @Nullable
    public final String getHeadingTextAccessibility() {
        return this.headingTextAccessibility;
    }

    @Nullable
    public final Integer getHeadingTextColor() {
        return this.headingTextColor;
    }

    @Nullable
    public final Float getHeadingTextSize() {
        return this.headingTextSize;
    }

    @Nullable
    public final String getImageAccessibility() {
        return this.imageAccessibility;
    }

    @Nullable
    public final Integer getImageDrawableResource() {
        return this.imageDrawableResource;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final Integer getLoadRoundedImageFromDrawable() {
        return this.loadRoundedImageFromDrawable;
    }

    @Nullable
    public final String getLoadRoundedImageFromUrl() {
        return this.loadRoundedImageFromUrl;
    }

    @Nullable
    public final Integer getMarginBottom() {
        return this.marginBottom;
    }

    @Nullable
    public final Integer getMarginLeft() {
        return this.marginLeft;
    }

    @Nullable
    public final Integer getMarginRight() {
        return this.marginRight;
    }

    @Nullable
    public final Integer getMarginTop() {
        return this.marginTop;
    }

    @Nullable
    public final Boolean getSplitViewForAccessibility() {
        return this.splitViewForAccessibility;
    }

    @Nullable
    public final String getSubHeadingText() {
        return this.subHeadingText;
    }

    @Nullable
    public final String getSubHeadingTextAccessibility() {
        return this.subHeadingTextAccessibility;
    }

    @Nullable
    public final Integer getSubHeadingTextColor() {
        return this.subHeadingTextColor;
    }

    @Nullable
    public final Float getSubHeadingTextSize() {
        return this.subHeadingTextSize;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 402;
    }

    public final void setContentDescription(@Nullable String str) {
        this.contentDescription = str;
    }

    public final void setHeadingTextAccessibility(@Nullable String str) {
        this.headingTextAccessibility = str;
    }

    public final void setImageAccessibility(@Nullable String str) {
        this.imageAccessibility = str;
    }

    public final void setImageDrawableResource(@Nullable Integer num) {
        this.imageDrawableResource = num;
    }

    public final void setImageUrl(@Nullable String str) {
        this.imageUrl = str;
    }

    public final void setLoadRoundedImageFromDrawable(@Nullable Integer num) {
        this.loadRoundedImageFromDrawable = num;
    }

    public final void setLoadRoundedImageFromUrl(@Nullable String str) {
        this.loadRoundedImageFromUrl = str;
    }

    public final void setSubHeadingTextAccessibility(@Nullable String str) {
        this.subHeadingTextAccessibility = str;
    }

    public /* synthetic */ SpecialRequestTypeRecyclerModel(String str, Integer num, Float f, String str2, String str3, Integer num2, Float f2, String str4, String str5, String str6, Integer num3, Integer num4, String str7, String str8, Boolean bool, Integer num5, Integer num6, Integer num7, Integer num8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : f, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? null : f2, (i & Uuid.SIZE_BITS) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? null : num3, (i & 2048) != 0 ? null : num4, (i & 4096) != 0 ? null : str7, (i & 8192) != 0 ? null : str8, (i & ReaderJsonLexerKt.BATCH_SIZE) != 0 ? null : bool, (i & 32768) != 0 ? null : num5, (i & 65536) != 0 ? null : num6, (i & 131072) != 0 ? null : num7, (i & 262144) != 0 ? null : num8);
    }
}

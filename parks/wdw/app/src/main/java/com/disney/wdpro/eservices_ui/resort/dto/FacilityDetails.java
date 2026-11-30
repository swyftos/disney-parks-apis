package com.disney.wdpro.eservices_ui.resort.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.looksery.sdk.touch.Gestures;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001Bu\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/dto/FacilityDetails;", "Ljava/io/Serializable;", "id", "", "lottie", "Lcom/disney/wdpro/eservices_ui/resort/dto/Lottie;", "backgroundImage", "Lcom/disney/wdpro/eservices_ui/resort/dto/BackgroundImage;", "backgroundColor", "flippersColors", "Lcom/disney/wdpro/eservices_ui/resort/dto/FlippersColors;", "flipperAlignment", "hinge", "Lcom/disney/wdpro/eservices_ui/resort/dto/Color;", "flipperBoxBackgroundImage", "flipperBoxPadding", "Lcom/disney/wdpro/eservices_ui/resort/dto/BoxPadding;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/dto/Lottie;Lcom/disney/wdpro/eservices_ui/resort/dto/BackgroundImage;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/dto/FlippersColors;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/dto/Color;Lcom/disney/wdpro/eservices_ui/resort/dto/BackgroundImage;Lcom/disney/wdpro/eservices_ui/resort/dto/BoxPadding;)V", "getId", "()Ljava/lang/String;", "getLottie", "()Lcom/disney/wdpro/eservices_ui/resort/dto/Lottie;", "getBackgroundImage", "()Lcom/disney/wdpro/eservices_ui/resort/dto/BackgroundImage;", "getBackgroundColor", "getFlippersColors", "()Lcom/disney/wdpro/eservices_ui/resort/dto/FlippersColors;", "getFlipperAlignment", "getHinge", "()Lcom/disney/wdpro/eservices_ui/resort/dto/Color;", "getFlipperBoxBackgroundImage", "getFlipperBoxPadding", "()Lcom/disney/wdpro/eservices_ui/resort/dto/BoxPadding;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FacilityDetails implements Serializable {

    @Nullable
    private final String backgroundColor;

    @Nullable
    private final BackgroundImage backgroundImage;

    @Nullable
    private final String flipperAlignment;

    @Nullable
    private final BackgroundImage flipperBoxBackgroundImage;

    @Nullable
    private final BoxPadding flipperBoxPadding;

    @Nullable
    private final FlippersColors flippersColors;

    @Nullable
    private final Color hinge;

    @Nullable
    private final String id;

    @Nullable
    private final Lottie lottie;

    @JsonCreator
    public FacilityDetails() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    @Nullable
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final BackgroundImage getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    public final String getFlipperAlignment() {
        return this.flipperAlignment;
    }

    @Nullable
    public final BackgroundImage getFlipperBoxBackgroundImage() {
        return this.flipperBoxBackgroundImage;
    }

    @Nullable
    public final BoxPadding getFlipperBoxPadding() {
        return this.flipperBoxPadding;
    }

    @Nullable
    public final FlippersColors getFlippersColors() {
        return this.flippersColors;
    }

    @Nullable
    public final Color getHinge() {
        return this.hinge;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Lottie getLottie() {
        return this.lottie;
    }

    @JsonCreator
    public FacilityDetails(@JsonProperty("id") @Nullable String str, @JsonProperty("lottie") @Nullable Lottie lottie, @JsonProperty("backgroundImage") @Nullable BackgroundImage backgroundImage, @JsonProperty("backgroundColor") @Nullable String str2, @JsonProperty("flippersColors") @Nullable FlippersColors flippersColors, @JsonProperty("flipperAlignment") @Nullable String str3, @JsonProperty("hinge") @Nullable Color color, @JsonProperty("flipperBoxBackgroundImage") @Nullable BackgroundImage backgroundImage2, @JsonProperty("flipperBoxPadding") @Nullable BoxPadding boxPadding) {
        this.id = str;
        this.lottie = lottie;
        this.backgroundImage = backgroundImage;
        this.backgroundColor = str2;
        this.flippersColors = flippersColors;
        this.flipperAlignment = str3;
        this.hinge = color;
        this.flipperBoxBackgroundImage = backgroundImage2;
        this.flipperBoxPadding = boxPadding;
    }

    public /* synthetic */ FacilityDetails(String str, Lottie lottie, BackgroundImage backgroundImage, String str2, FlippersColors flippersColors, String str3, Color color, BackgroundImage backgroundImage2, BoxPadding boxPadding, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : lottie, (i & 4) != 0 ? null : backgroundImage, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : flippersColors, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : color, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : backgroundImage2, (i & 256) != 0 ? null : boxPadding);
    }
}

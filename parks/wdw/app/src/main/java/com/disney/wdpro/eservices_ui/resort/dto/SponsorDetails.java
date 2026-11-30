package com.disney.wdpro.eservices_ui.resort.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/dto/SponsorDetails;", "Ljava/io/Serializable;", "text", "", "backgroundColor", "textColor", "urlLogo", "Lcom/disney/wdpro/eservices_ui/resort/dto/BackgroundImage;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/dto/BackgroundImage;)V", "getText", "()Ljava/lang/String;", "getBackgroundColor", "getTextColor", "getUrlLogo", "()Lcom/disney/wdpro/eservices_ui/resort/dto/BackgroundImage;", "toMap", "", "", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SponsorDetails implements Serializable {

    @Nullable
    private final String backgroundColor;

    @Nullable
    private final String text;

    @Nullable
    private final String textColor;

    @Nullable
    private final BackgroundImage urlLogo;

    @JsonCreator
    public SponsorDetails() {
        this(null, null, null, null, 15, null);
    }

    @Nullable
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getTextColor() {
        return this.textColor;
    }

    @Nullable
    public final BackgroundImage getUrlLogo() {
        return this.urlLogo;
    }

    @NotNull
    public final Map<String, Object> toMap() {
        Pair pair = TuplesKt.to("text", this.text);
        Pair pair2 = TuplesKt.to("backgroundColor", this.backgroundColor);
        Pair pair3 = TuplesKt.to("textColor", this.textColor);
        BackgroundImage backgroundImage = this.urlLogo;
        return MapsKt.mapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("urlLogo", backgroundImage != null ? backgroundImage.getSrc() : null)});
    }

    @JsonCreator
    public SponsorDetails(@JsonProperty("text") @Nullable String str, @JsonProperty("backgroundColor") @Nullable String str2, @JsonProperty("textColor") @Nullable String str3, @JsonProperty("urlLogo") @Nullable BackgroundImage backgroundImage) {
        this.text = str;
        this.backgroundColor = str2;
        this.textColor = str3;
        this.urlLogo = backgroundImage;
    }

    public /* synthetic */ SponsorDetails(String str, String str2, String str3, BackgroundImage backgroundImage, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : backgroundImage);
    }
}

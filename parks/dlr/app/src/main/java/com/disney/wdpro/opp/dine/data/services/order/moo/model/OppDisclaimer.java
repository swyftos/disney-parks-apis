package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JY\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OppDisclaimer;", "Ljava/io/Serializable;", OrionDeepLinkConstants.ID_KEY, "", ServicesConstants.TYPE, "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/TypeDisclaimer;", "title", "text", "code", "link", "mediaUrl", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/TypeDisclaimer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/TypeDisclaimer;", "getTitle", "getText", "getCode", "getLink", "getMediaUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OppDisclaimer implements Serializable {
    public static final int $stable = 0;

    @Nullable
    private final String code;

    @NotNull
    private final String id;

    @Nullable
    private final String link;

    @SerializedName("media-url")
    @Nullable
    private final String mediaUrl;

    @Nullable
    private final String text;

    @Nullable
    private final String title;

    @NotNull
    private final TypeDisclaimer type;

    public OppDisclaimer(@NotNull String str, @NotNull TypeDisclaimer typeDisclaimer, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ID_KEY);
        Intrinsics.checkNotNullParameter(typeDisclaimer, ServicesConstants.TYPE);
        this.id = str;
        this.type = typeDisclaimer;
        this.title = str2;
        this.text = str3;
        this.code = str4;
        this.link = str5;
        this.mediaUrl = str6;
    }

    public static /* synthetic */ OppDisclaimer copy$default(OppDisclaimer oppDisclaimer, String str, TypeDisclaimer typeDisclaimer, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oppDisclaimer.id;
        }
        if ((i & 2) != 0) {
            typeDisclaimer = oppDisclaimer.type;
        }
        if ((i & 4) != 0) {
            str2 = oppDisclaimer.title;
        }
        if ((i & 8) != 0) {
            str3 = oppDisclaimer.text;
        }
        if ((i & 16) != 0) {
            str4 = oppDisclaimer.code;
        }
        if ((i & 32) != 0) {
            str5 = oppDisclaimer.link;
        }
        if ((i & 64) != 0) {
            str6 = oppDisclaimer.mediaUrl;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return oppDisclaimer.copy(str, typeDisclaimer, str10, str3, str9, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TypeDisclaimer getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    @NotNull
    public final OppDisclaimer copy(@NotNull String id, @NotNull TypeDisclaimer type, @Nullable String title, @Nullable String text, @Nullable String code, @Nullable String link, @Nullable String mediaUrl) {
        Intrinsics.checkNotNullParameter(id, OrionDeepLinkConstants.ID_KEY);
        Intrinsics.checkNotNullParameter(type, ServicesConstants.TYPE);
        return new OppDisclaimer(id, type, title, text, code, link, mediaUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OppDisclaimer)) {
            return false;
        }
        OppDisclaimer oppDisclaimer = (OppDisclaimer) other;
        return Intrinsics.areEqual(this.id, oppDisclaimer.id) && this.type == oppDisclaimer.type && Intrinsics.areEqual(this.title, oppDisclaimer.title) && Intrinsics.areEqual(this.text, oppDisclaimer.text) && Intrinsics.areEqual(this.code, oppDisclaimer.code) && Intrinsics.areEqual(this.link, oppDisclaimer.link) && Intrinsics.areEqual(this.mediaUrl, oppDisclaimer.mediaUrl);
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getLink() {
        return this.link;
    }

    @Nullable
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final TypeDisclaimer getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.type.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.text;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.code;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.link;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mediaUrl;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OppDisclaimer(id=" + this.id + ", type=" + this.type + ", title=" + this.title + ", text=" + this.text + ", code=" + this.code + ", link=" + this.link + ", mediaUrl=" + this.mediaUrl + ")";
    }
}

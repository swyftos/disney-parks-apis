package com.disney.wdpro.tangram_ui.cold_knowledge.data;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JS\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\nHÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/CardData;", "", "type", "Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/ShowType;", "uri", "", "backgroundColor", "title", "subTitle", "roundingRadius", "", "blurred", "", "<init>", "(Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/ShowType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "getType", "()Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/ShowType;", "getUri", "()Ljava/lang/String;", "getBackgroundColor", "getTitle", "getSubTitle", "getRoundingRadius", "()I", "getBlurred", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardData {
    private final String backgroundColor;
    private final boolean blurred;
    private final int roundingRadius;
    private final String subTitle;
    private final String title;
    private final ShowType type;
    private final String uri;

    public CardData(ShowType type, String str, String str2, String title, String subTitle, int i, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        this.type = type;
        this.uri = str;
        this.backgroundColor = str2;
        this.title = title;
        this.subTitle = subTitle;
        this.roundingRadius = i;
        this.blurred = z;
    }

    public /* synthetic */ CardData(ShowType showType, String str, String str2, String str3, String str4, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(showType, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? 12 : i, (i2 & 64) != 0 ? false : z);
    }

    public static /* synthetic */ CardData copy$default(CardData cardData, ShowType showType, String str, String str2, String str3, String str4, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            showType = cardData.type;
        }
        if ((i2 & 2) != 0) {
            str = cardData.uri;
        }
        if ((i2 & 4) != 0) {
            str2 = cardData.backgroundColor;
        }
        if ((i2 & 8) != 0) {
            str3 = cardData.title;
        }
        if ((i2 & 16) != 0) {
            str4 = cardData.subTitle;
        }
        if ((i2 & 32) != 0) {
            i = cardData.roundingRadius;
        }
        if ((i2 & 64) != 0) {
            z = cardData.blurred;
        }
        int i3 = i;
        boolean z2 = z;
        String str5 = str4;
        String str6 = str2;
        return cardData.copy(showType, str, str6, str3, str5, i3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ShowType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRoundingRadius() {
        return this.roundingRadius;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getBlurred() {
        return this.blurred;
    }

    public final CardData copy(ShowType type, String uri, String backgroundColor, String title, String subTitle, int roundingRadius, boolean blurred) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return new CardData(type, uri, backgroundColor, title, subTitle, roundingRadius, blurred);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardData)) {
            return false;
        }
        CardData cardData = (CardData) other;
        return this.type == cardData.type && Intrinsics.areEqual(this.uri, cardData.uri) && Intrinsics.areEqual(this.backgroundColor, cardData.backgroundColor) && Intrinsics.areEqual(this.title, cardData.title) && Intrinsics.areEqual(this.subTitle, cardData.subTitle) && this.roundingRadius == cardData.roundingRadius && this.blurred == cardData.blurred;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final boolean getBlurred() {
        return this.blurred;
    }

    public final int getRoundingRadius() {
        return this.roundingRadius;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ShowType getType() {
        return this.type;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.uri;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backgroundColor;
        return ((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.title.hashCode()) * 31) + this.subTitle.hashCode()) * 31) + Integer.hashCode(this.roundingRadius)) * 31) + Boolean.hashCode(this.blurred);
    }

    public String toString() {
        return "CardData(type=" + this.type + ", uri=" + this.uri + ", backgroundColor=" + this.backgroundColor + ", title=" + this.title + ", subTitle=" + this.subTitle + ", roundingRadius=" + this.roundingRadius + ", blurred=" + this.blurred + ")";
    }
}

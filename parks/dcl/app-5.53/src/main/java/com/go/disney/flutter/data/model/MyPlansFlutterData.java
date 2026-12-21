package com.go.disney.flutter.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyPlansFlutterData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u001fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001c\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u001fR$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001c\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010\u001fR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010/\u001a\u0004\b4\u00101\"\u0004\b5\u00103R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b6\u0010\u0014\"\u0004\b7\u0010\u001f¨\u00068"}, d2 = {"Lcom/go/disney/flutter/data/model/MyPlansFlutterData;", "", "", AnalyticsConstants.EVENT_ID, "headerText", "headerTextStyle", "Lcom/go/disney/flutter/data/model/FavoriteFlutterData;", "favorite", "timeText", "timeMarkerText", "titleText", "", "Lcom/go/disney/flutter/data/model/FacetsFlutterData;", "facets", "Lcom/go/disney/flutter/data/model/CtaFlutterData;", "ctas", "scheduleId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/flutter/data/model/FavoriteFlutterData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "getHeaderText", "setHeaderText", "getHeaderTextStyle", "setHeaderTextStyle", "Lcom/go/disney/flutter/data/model/FavoriteFlutterData;", "getFavorite", "()Lcom/go/disney/flutter/data/model/FavoriteFlutterData;", "setFavorite", "(Lcom/go/disney/flutter/data/model/FavoriteFlutterData;)V", "getTimeText", "setTimeText", "getTimeMarkerText", "setTimeMarkerText", "getTitleText", "setTitleText", "Ljava/util/List;", "getFacets", "()Ljava/util/List;", "setFacets", "(Ljava/util/List;)V", "getCtas", "setCtas", "getScheduleId", "setScheduleId", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MyPlansFlutterData {
    private List<CtaFlutterData> ctas;
    private List<FacetsFlutterData> facets;
    private FavoriteFlutterData favorite;
    private String headerText;
    private String headerTextStyle;
    private String id;
    private String scheduleId;
    private String timeMarkerText;
    private String timeText;
    private String titleText;

    public MyPlansFlutterData() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlansFlutterData)) {
            return false;
        }
        MyPlansFlutterData myPlansFlutterData = (MyPlansFlutterData) other;
        return Intrinsics.areEqual(this.id, myPlansFlutterData.id) && Intrinsics.areEqual(this.headerText, myPlansFlutterData.headerText) && Intrinsics.areEqual(this.headerTextStyle, myPlansFlutterData.headerTextStyle) && Intrinsics.areEqual(this.favorite, myPlansFlutterData.favorite) && Intrinsics.areEqual(this.timeText, myPlansFlutterData.timeText) && Intrinsics.areEqual(this.timeMarkerText, myPlansFlutterData.timeMarkerText) && Intrinsics.areEqual(this.titleText, myPlansFlutterData.titleText) && Intrinsics.areEqual(this.facets, myPlansFlutterData.facets) && Intrinsics.areEqual(this.ctas, myPlansFlutterData.ctas) && Intrinsics.areEqual(this.scheduleId, myPlansFlutterData.scheduleId);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headerText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.headerTextStyle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FavoriteFlutterData favoriteFlutterData = this.favorite;
        int iHashCode4 = (iHashCode3 + (favoriteFlutterData == null ? 0 : favoriteFlutterData.hashCode())) * 31;
        String str4 = this.timeText;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.timeMarkerText;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.titleText;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<FacetsFlutterData> list = this.facets;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        List<CtaFlutterData> list2 = this.ctas;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str7 = this.scheduleId;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "MyPlansFlutterData(id=" + this.id + ", headerText=" + this.headerText + ", headerTextStyle=" + this.headerTextStyle + ", favorite=" + this.favorite + ", timeText=" + this.timeText + ", timeMarkerText=" + this.timeMarkerText + ", titleText=" + this.titleText + ", facets=" + this.facets + ", ctas=" + this.ctas + ", scheduleId=" + this.scheduleId + ")";
    }

    public MyPlansFlutterData(String str, String str2, String str3, FavoriteFlutterData favoriteFlutterData, String str4, String str5, String str6, List<FacetsFlutterData> list, List<CtaFlutterData> list2, String str7) {
        this.id = str;
        this.headerText = str2;
        this.headerTextStyle = str3;
        this.favorite = favoriteFlutterData;
        this.timeText = str4;
        this.timeMarkerText = str5;
        this.titleText = str6;
        this.facets = list;
        this.ctas = list2;
        this.scheduleId = str7;
    }

    public /* synthetic */ MyPlansFlutterData(String str, String str2, String str3, FavoriteFlutterData favoriteFlutterData, String str4, String str5, String str6, List list, List list2, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : favoriteFlutterData, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6, (i & 128) != 0 ? null : list, (i & 256) != 0 ? null : list2, (i & 512) != 0 ? null : str7);
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setHeaderText(String str) {
        this.headerText = str;
    }

    public final void setHeaderTextStyle(String str) {
        this.headerTextStyle = str;
    }

    public final FavoriteFlutterData getFavorite() {
        return this.favorite;
    }

    public final void setFavorite(FavoriteFlutterData favoriteFlutterData) {
        this.favorite = favoriteFlutterData;
    }

    public final void setTimeText(String str) {
        this.timeText = str;
    }

    public final void setTimeMarkerText(String str) {
        this.timeMarkerText = str;
    }

    public final void setTitleText(String str) {
        this.titleText = str;
    }

    public final void setFacets(List<FacetsFlutterData> list) {
        this.facets = list;
    }

    public final void setCtas(List<CtaFlutterData> list) {
        this.ctas = list;
    }

    public final String getScheduleId() {
        return this.scheduleId;
    }

    public final void setScheduleId(String str) {
        this.scheduleId = str;
    }
}

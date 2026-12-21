package com.go.disney.flutter.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FavoriteFlutterData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u001bR*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/go/disney/flutter/data/model/FavoriteFlutterData;", "", "", "liked", "", "analyticsValue", "", "Lcom/go/disney/flutter/data/model/MyPlansAnalyticsRecordPayload;", "analyticsFlutterData", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getLiked", "()Ljava/lang/Boolean;", "setLiked", "(Ljava/lang/Boolean;)V", "Ljava/lang/String;", "getAnalyticsValue", "setAnalyticsValue", "(Ljava/lang/String;)V", "Ljava/util/List;", "getAnalyticsFlutterData", "()Ljava/util/List;", "setAnalyticsFlutterData", "(Ljava/util/List;)V", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class FavoriteFlutterData {

    @SerializedName("analyticsData")
    private List<MyPlansAnalyticsRecordPayload> analyticsFlutterData;
    private String analyticsValue;
    private Boolean liked;

    public FavoriteFlutterData() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FavoriteFlutterData)) {
            return false;
        }
        FavoriteFlutterData favoriteFlutterData = (FavoriteFlutterData) other;
        return Intrinsics.areEqual(this.liked, favoriteFlutterData.liked) && Intrinsics.areEqual(this.analyticsValue, favoriteFlutterData.analyticsValue) && Intrinsics.areEqual(this.analyticsFlutterData, favoriteFlutterData.analyticsFlutterData);
    }

    public int hashCode() {
        Boolean bool = this.liked;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.analyticsValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<MyPlansAnalyticsRecordPayload> list = this.analyticsFlutterData;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "FavoriteFlutterData(liked=" + this.liked + ", analyticsValue=" + this.analyticsValue + ", analyticsFlutterData=" + this.analyticsFlutterData + ")";
    }

    public FavoriteFlutterData(Boolean bool, String str, List<MyPlansAnalyticsRecordPayload> list) {
        this.liked = bool;
        this.analyticsValue = str;
        this.analyticsFlutterData = list;
    }

    public /* synthetic */ FavoriteFlutterData(Boolean bool, String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : list);
    }

    public final Boolean getLiked() {
        return this.liked;
    }
}

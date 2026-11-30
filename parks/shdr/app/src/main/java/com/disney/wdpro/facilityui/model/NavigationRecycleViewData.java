package com.disney.wdpro.facilityui.model;

import com.baidu.mapapi.model.LatLng;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.support.acp.model.navigation.NavigationLocationItem;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "viewTypeWrapper", "Lcom/disney/wdpro/facilityui/model/ViewTypeWrapper;", "getViewTypeWrapper", "()Lcom/disney/wdpro/facilityui/model/ViewTypeWrapper;", "MyLocationData", "FacilityData", "SuggestionData", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData$FacilityData;", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData$MyLocationData;", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData$SuggestionData;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class NavigationRecycleViewData {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData$FacilityData;", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData;", "id", "", "keyword", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "isInPark", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facilityui/model/FinderItem;Z)V", "getId", "()Ljava/lang/String;", "getKeyword", "getFinderItem", "()Lcom/disney/wdpro/facilityui/model/FinderItem;", "()Z", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FacilityData extends NavigationRecycleViewData {
        private final FinderItem finderItem;
        private final String id;
        private final boolean isInPark;
        private final String keyword;

        public FacilityData(String str, String str2, FinderItem finderItem, boolean z) {
            super(null);
            this.id = str;
            this.keyword = str2;
            this.finderItem = finderItem;
            this.isInPark = z;
        }

        public static /* synthetic */ FacilityData copy$default(FacilityData facilityData, String str, String str2, FinderItem finderItem, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = facilityData.id;
            }
            if ((i & 2) != 0) {
                str2 = facilityData.keyword;
            }
            if ((i & 4) != 0) {
                finderItem = facilityData.finderItem;
            }
            if ((i & 8) != 0) {
                z = facilityData.isInPark;
            }
            return facilityData.copy(str, str2, finderItem, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKeyword() {
            return this.keyword;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final FinderItem getFinderItem() {
            return this.finderItem;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsInPark() {
            return this.isInPark;
        }

        public final FacilityData copy(String id, String keyword, FinderItem finderItem, boolean isInPark) {
            return new FacilityData(id, keyword, finderItem, isInPark);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FacilityData)) {
                return false;
            }
            FacilityData facilityData = (FacilityData) other;
            return Intrinsics.areEqual(this.id, facilityData.id) && Intrinsics.areEqual(this.keyword, facilityData.keyword) && Intrinsics.areEqual(this.finderItem, facilityData.finderItem) && this.isInPark == facilityData.isInPark;
        }

        public final FinderItem getFinderItem() {
            return this.finderItem;
        }

        @Override // com.disney.wdpro.facilityui.model.NavigationRecycleViewData
        public String getId() {
            return this.id;
        }

        public final String getKeyword() {
            return this.keyword;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.keyword;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            FinderItem finderItem = this.finderItem;
            return ((iHashCode2 + (finderItem != null ? finderItem.hashCode() : 0)) * 31) + Boolean.hashCode(this.isInPark);
        }

        public final boolean isInPark() {
            return this.isInPark;
        }

        public String toString() {
            return "FacilityData(id=" + this.id + ", keyword=" + this.keyword + ", finderItem=" + this.finderItem + ", isInPark=" + this.isInPark + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData$MyLocationData;", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData;", "id", "", "isInPark", "", "latLng", "Lcom/baidu/mapapi/model/LatLng;", "<init>", "(Ljava/lang/String;ZLcom/baidu/mapapi/model/LatLng;)V", "getId", "()Ljava/lang/String;", "()Z", "getLatLng", "()Lcom/baidu/mapapi/model/LatLng;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class MyLocationData extends NavigationRecycleViewData {
        private final String id;
        private final boolean isInPark;
        private final LatLng latLng;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyLocationData(String id, boolean z, LatLng latLng) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.isInPark = z;
            this.latLng = latLng;
        }

        public /* synthetic */ MyLocationData(String str, boolean z, LatLng latLng, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "MY_LOCATION" : str, z, latLng);
        }

        public static /* synthetic */ MyLocationData copy$default(MyLocationData myLocationData, String str, boolean z, LatLng latLng, int i, Object obj) {
            if ((i & 1) != 0) {
                str = myLocationData.id;
            }
            if ((i & 2) != 0) {
                z = myLocationData.isInPark;
            }
            if ((i & 4) != 0) {
                latLng = myLocationData.latLng;
            }
            return myLocationData.copy(str, z, latLng);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsInPark() {
            return this.isInPark;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LatLng getLatLng() {
            return this.latLng;
        }

        public final MyLocationData copy(String id, boolean isInPark, LatLng latLng) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new MyLocationData(id, isInPark, latLng);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MyLocationData)) {
                return false;
            }
            MyLocationData myLocationData = (MyLocationData) other;
            return Intrinsics.areEqual(this.id, myLocationData.id) && this.isInPark == myLocationData.isInPark && Intrinsics.areEqual(this.latLng, myLocationData.latLng);
        }

        @Override // com.disney.wdpro.facilityui.model.NavigationRecycleViewData
        public String getId() {
            return this.id;
        }

        public final LatLng getLatLng() {
            return this.latLng;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + Boolean.hashCode(this.isInPark)) * 31;
            LatLng latLng = this.latLng;
            return iHashCode + (latLng == null ? 0 : latLng.hashCode());
        }

        public final boolean isInPark() {
            return this.isInPark;
        }

        public String toString() {
            return "MyLocationData(id=" + this.id + ", isInPark=" + this.isInPark + ", latLng=" + this.latLng + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData$SuggestionData;", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData;", "id", "", "keyword", "suggestionItem", "Lcom/disney/wdpro/support/acp/model/navigation/NavigationLocationItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/navigation/NavigationLocationItem;)V", "getId", "()Ljava/lang/String;", "getKeyword", "getSuggestionItem", "()Lcom/disney/wdpro/support/acp/model/navigation/NavigationLocationItem;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SuggestionData extends NavigationRecycleViewData {
        private final String id;
        private final String keyword;
        private final NavigationLocationItem suggestionItem;

        public SuggestionData(String str, String str2, NavigationLocationItem navigationLocationItem) {
            super(null);
            this.id = str;
            this.keyword = str2;
            this.suggestionItem = navigationLocationItem;
        }

        public static /* synthetic */ SuggestionData copy$default(SuggestionData suggestionData, String str, String str2, NavigationLocationItem navigationLocationItem, int i, Object obj) {
            if ((i & 1) != 0) {
                str = suggestionData.id;
            }
            if ((i & 2) != 0) {
                str2 = suggestionData.keyword;
            }
            if ((i & 4) != 0) {
                navigationLocationItem = suggestionData.suggestionItem;
            }
            return suggestionData.copy(str, str2, navigationLocationItem);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKeyword() {
            return this.keyword;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final NavigationLocationItem getSuggestionItem() {
            return this.suggestionItem;
        }

        public final SuggestionData copy(String id, String keyword, NavigationLocationItem suggestionItem) {
            return new SuggestionData(id, keyword, suggestionItem);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SuggestionData)) {
                return false;
            }
            SuggestionData suggestionData = (SuggestionData) other;
            return Intrinsics.areEqual(this.id, suggestionData.id) && Intrinsics.areEqual(this.keyword, suggestionData.keyword) && Intrinsics.areEqual(this.suggestionItem, suggestionData.suggestionItem);
        }

        @Override // com.disney.wdpro.facilityui.model.NavigationRecycleViewData
        public String getId() {
            return this.id;
        }

        public final String getKeyword() {
            return this.keyword;
        }

        public final NavigationLocationItem getSuggestionItem() {
            return this.suggestionItem;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.keyword;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            NavigationLocationItem navigationLocationItem = this.suggestionItem;
            return iHashCode2 + (navigationLocationItem != null ? navigationLocationItem.hashCode() : 0);
        }

        public String toString() {
            return "SuggestionData(id=" + this.id + ", keyword=" + this.keyword + ", suggestionItem=" + this.suggestionItem + ")";
        }
    }

    private NavigationRecycleViewData() {
    }

    public /* synthetic */ NavigationRecycleViewData(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getId();

    public final ViewTypeWrapper getViewTypeWrapper() {
        if (this instanceof MyLocationData) {
            return ViewTypeWrapper.MyLocationViewType;
        }
        if (this instanceof FacilityData) {
            return ViewTypeWrapper.FacilityViewType;
        }
        if (this instanceof SuggestionData) {
            return ViewTypeWrapper.SuggestionDataViewType;
        }
        throw new NoWhenBranchMatchedException();
    }
}

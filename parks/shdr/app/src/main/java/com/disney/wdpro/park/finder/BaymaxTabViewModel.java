package com.disney.wdpro.park.finder;

import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FinderMapType;
import com.disney.wdpro.myplanrevamp.model.MyPlanDeepLinkEvent;
import com.disney.wdpro.myplanrevamp.model.MyPlanType;
import com.disney.wdpro.myplanrevamp.model.TicketAndPassEntryType;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.RemoteStructureBean;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 (2\u00020\u0001:\u0003()*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\fJ\u000e\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u000eJ\u001a\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005J\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020#J\u0006\u0010&\u001a\u00020\u0010J\u0006\u0010'\u001a\u00020\u0010R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015¨\u0006+"}, d2 = {"Lcom/disney/wdpro/park/finder/BaymaxTabViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "tabSelected", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$TabSelectionEvent;", "_remoteBean", "Lcom/disney/wdpro/tangram/config/model/RemoteStructureBean;", "showStated", "", "_currentSelectTabIndex", "", "_currentSelectTabBean", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "setRemoteData", "", "data", "remoteData", "Landroidx/lifecycle/LiveData;", "getRemoteData", "()Landroidx/lifecycle/LiveData;", "setCurrentSelectTabIndex", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "currentSelectTabIndex", "getCurrentSelectTabIndex", "setCurrentSelectTabBean", "bean", "currentSelectTabBean", "getCurrentSelectTabBean", "select", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "arguments", "Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments;", "save", "Landroid/os/Bundle;", "restore", "inState", "hide", "show", "Companion", "TabSelectionEvent", "Arguments", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BaymaxTabViewModel extends ViewModel {
    public static final String STATE_CURRENT_TAB = "current";
    private MutableLiveData _currentSelectTabBean;
    private MutableLiveData _currentSelectTabIndex;
    private final MutableLiveData _remoteBean;
    private final LiveData currentSelectTabBean;
    private final LiveData currentSelectTabIndex;
    private final LiveData remoteData;
    private final MutableLiveData showStated;
    private final MutableLiveData tabSelected = new MutableLiveData();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments;", "", "<init>", "()V", "FinderCategoryDeepLink", "CommonCategory", "MyPlanCategory", "Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments$CommonCategory;", "Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments$FinderCategoryDeepLink;", "Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments$MyPlanCategory;", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class Arguments {

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments$CommonCategory;", "Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments;", "deepLinkUri", "Landroid/net/Uri;", BaymaxDeepLinkHandler.MAIN_DEEP_PARAMETER, "", "<init>", "(Landroid/net/Uri;Ljava/lang/String;)V", "getDeepLinkUri", "()Landroid/net/Uri;", "getParameter", "()Ljava/lang/String;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class CommonCategory extends Arguments {
            private final Uri deepLinkUri;
            private final String parameter;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CommonCategory(Uri deepLinkUri, String str) {
                super(null);
                Intrinsics.checkNotNullParameter(deepLinkUri, "deepLinkUri");
                this.deepLinkUri = deepLinkUri;
                this.parameter = str;
            }

            public /* synthetic */ CommonCategory(Uri uri, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(uri, (i & 2) != 0 ? null : str);
            }

            public static /* synthetic */ CommonCategory copy$default(CommonCategory commonCategory, Uri uri, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    uri = commonCategory.deepLinkUri;
                }
                if ((i & 2) != 0) {
                    str = commonCategory.parameter;
                }
                return commonCategory.copy(uri, str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Uri getDeepLinkUri() {
                return this.deepLinkUri;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getParameter() {
                return this.parameter;
            }

            public final CommonCategory copy(Uri deepLinkUri, String parameter) {
                Intrinsics.checkNotNullParameter(deepLinkUri, "deepLinkUri");
                return new CommonCategory(deepLinkUri, parameter);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CommonCategory)) {
                    return false;
                }
                CommonCategory commonCategory = (CommonCategory) other;
                return Intrinsics.areEqual(this.deepLinkUri, commonCategory.deepLinkUri) && Intrinsics.areEqual(this.parameter, commonCategory.parameter);
            }

            public final Uri getDeepLinkUri() {
                return this.deepLinkUri;
            }

            public final String getParameter() {
                return this.parameter;
            }

            public int hashCode() {
                int iHashCode = this.deepLinkUri.hashCode() * 31;
                String str = this.parameter;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "CommonCategory(deepLinkUri=" + this.deepLinkUri + ", parameter=" + this.parameter + ")";
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments$FinderCategoryDeepLink;", "Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments;", "locationId", "", "mapType", "Lcom/disney/wdpro/facilityui/model/FinderMapType;", "category", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facilityui/model/FinderMapType;Ljava/lang/String;)V", "getLocationId", "()Ljava/lang/String;", "getMapType", "()Lcom/disney/wdpro/facilityui/model/FinderMapType;", "getCategory", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class FinderCategoryDeepLink extends Arguments {
            private final String category;
            private final String locationId;
            private final FinderMapType mapType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FinderCategoryDeepLink(String str, FinderMapType mapType, String category) {
                super(null);
                Intrinsics.checkNotNullParameter(mapType, "mapType");
                Intrinsics.checkNotNullParameter(category, "category");
                this.locationId = str;
                this.mapType = mapType;
                this.category = category;
            }

            public /* synthetic */ FinderCategoryDeepLink(String str, FinderMapType finderMapType, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? FinderMapType.PREVIEW : finderMapType, str2);
            }

            public static /* synthetic */ FinderCategoryDeepLink copy$default(FinderCategoryDeepLink finderCategoryDeepLink, String str, FinderMapType finderMapType, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = finderCategoryDeepLink.locationId;
                }
                if ((i & 2) != 0) {
                    finderMapType = finderCategoryDeepLink.mapType;
                }
                if ((i & 4) != 0) {
                    str2 = finderCategoryDeepLink.category;
                }
                return finderCategoryDeepLink.copy(str, finderMapType, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLocationId() {
                return this.locationId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final FinderMapType getMapType() {
                return this.mapType;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getCategory() {
                return this.category;
            }

            public final FinderCategoryDeepLink copy(String locationId, FinderMapType mapType, String category) {
                Intrinsics.checkNotNullParameter(mapType, "mapType");
                Intrinsics.checkNotNullParameter(category, "category");
                return new FinderCategoryDeepLink(locationId, mapType, category);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FinderCategoryDeepLink)) {
                    return false;
                }
                FinderCategoryDeepLink finderCategoryDeepLink = (FinderCategoryDeepLink) other;
                return Intrinsics.areEqual(this.locationId, finderCategoryDeepLink.locationId) && this.mapType == finderCategoryDeepLink.mapType && Intrinsics.areEqual(this.category, finderCategoryDeepLink.category);
            }

            public final String getCategory() {
                return this.category;
            }

            public final String getLocationId() {
                return this.locationId;
            }

            public final FinderMapType getMapType() {
                return this.mapType;
            }

            public int hashCode() {
                String str = this.locationId;
                return ((((str == null ? 0 : str.hashCode()) * 31) + this.mapType.hashCode()) * 31) + this.category.hashCode();
            }

            public String toString() {
                return "FinderCategoryDeepLink(locationId=" + this.locationId + ", mapType=" + this.mapType + ", category=" + this.category + ")";
            }
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JR\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\t\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments$MyPlanCategory;", "Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments;", "myPlanType", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanType;", "ticketAndPassEntry", "Lcom/disney/wdpro/myplanrevamp/model/TicketAndPassEntryType;", "ticketAndPassVid", "", "deepLink", "isShowFacialPassEntry", "", "deepLinkEvent", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/model/MyPlanType;Lcom/disney/wdpro/myplanrevamp/model/TicketAndPassEntryType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent;)V", "getMyPlanType", "()Lcom/disney/wdpro/myplanrevamp/model/MyPlanType;", "getTicketAndPassEntry", "()Lcom/disney/wdpro/myplanrevamp/model/TicketAndPassEntryType;", "getTicketAndPassVid", "()Ljava/lang/String;", "getDeepLink", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDeepLinkEvent", "()Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent;", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "(Lcom/disney/wdpro/myplanrevamp/model/MyPlanType;Lcom/disney/wdpro/myplanrevamp/model/TicketAndPassEntryType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent;)Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments$MyPlanCategory;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class MyPlanCategory extends Arguments {
            private final String deepLink;
            private final MyPlanDeepLinkEvent deepLinkEvent;
            private final Boolean isShowFacialPassEntry;
            private final MyPlanType myPlanType;
            private final TicketAndPassEntryType ticketAndPassEntry;
            private final String ticketAndPassVid;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MyPlanCategory(MyPlanType myPlanType, TicketAndPassEntryType ticketAndPassEntryType, String str, String str2, Boolean bool, MyPlanDeepLinkEvent deepLinkEvent) {
                super(null);
                Intrinsics.checkNotNullParameter(myPlanType, "myPlanType");
                Intrinsics.checkNotNullParameter(deepLinkEvent, "deepLinkEvent");
                this.myPlanType = myPlanType;
                this.ticketAndPassEntry = ticketAndPassEntryType;
                this.ticketAndPassVid = str;
                this.deepLink = str2;
                this.isShowFacialPassEntry = bool;
                this.deepLinkEvent = deepLinkEvent;
            }

            public static /* synthetic */ MyPlanCategory copy$default(MyPlanCategory myPlanCategory, MyPlanType myPlanType, TicketAndPassEntryType ticketAndPassEntryType, String str, String str2, Boolean bool, MyPlanDeepLinkEvent myPlanDeepLinkEvent, int i, Object obj) {
                if ((i & 1) != 0) {
                    myPlanType = myPlanCategory.myPlanType;
                }
                if ((i & 2) != 0) {
                    ticketAndPassEntryType = myPlanCategory.ticketAndPassEntry;
                }
                if ((i & 4) != 0) {
                    str = myPlanCategory.ticketAndPassVid;
                }
                if ((i & 8) != 0) {
                    str2 = myPlanCategory.deepLink;
                }
                if ((i & 16) != 0) {
                    bool = myPlanCategory.isShowFacialPassEntry;
                }
                if ((i & 32) != 0) {
                    myPlanDeepLinkEvent = myPlanCategory.deepLinkEvent;
                }
                Boolean bool2 = bool;
                MyPlanDeepLinkEvent myPlanDeepLinkEvent2 = myPlanDeepLinkEvent;
                return myPlanCategory.copy(myPlanType, ticketAndPassEntryType, str, str2, bool2, myPlanDeepLinkEvent2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MyPlanType getMyPlanType() {
                return this.myPlanType;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TicketAndPassEntryType getTicketAndPassEntry() {
                return this.ticketAndPassEntry;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getTicketAndPassVid() {
                return this.ticketAndPassVid;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getDeepLink() {
                return this.deepLink;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final Boolean getIsShowFacialPassEntry() {
                return this.isShowFacialPassEntry;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final MyPlanDeepLinkEvent getDeepLinkEvent() {
                return this.deepLinkEvent;
            }

            public final MyPlanCategory copy(MyPlanType myPlanType, TicketAndPassEntryType ticketAndPassEntry, String ticketAndPassVid, String deepLink, Boolean isShowFacialPassEntry, MyPlanDeepLinkEvent deepLinkEvent) {
                Intrinsics.checkNotNullParameter(myPlanType, "myPlanType");
                Intrinsics.checkNotNullParameter(deepLinkEvent, "deepLinkEvent");
                return new MyPlanCategory(myPlanType, ticketAndPassEntry, ticketAndPassVid, deepLink, isShowFacialPassEntry, deepLinkEvent);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MyPlanCategory)) {
                    return false;
                }
                MyPlanCategory myPlanCategory = (MyPlanCategory) other;
                return this.myPlanType == myPlanCategory.myPlanType && this.ticketAndPassEntry == myPlanCategory.ticketAndPassEntry && Intrinsics.areEqual(this.ticketAndPassVid, myPlanCategory.ticketAndPassVid) && Intrinsics.areEqual(this.deepLink, myPlanCategory.deepLink) && Intrinsics.areEqual(this.isShowFacialPassEntry, myPlanCategory.isShowFacialPassEntry) && Intrinsics.areEqual(this.deepLinkEvent, myPlanCategory.deepLinkEvent);
            }

            public final String getDeepLink() {
                return this.deepLink;
            }

            public final MyPlanDeepLinkEvent getDeepLinkEvent() {
                return this.deepLinkEvent;
            }

            public final MyPlanType getMyPlanType() {
                return this.myPlanType;
            }

            public final TicketAndPassEntryType getTicketAndPassEntry() {
                return this.ticketAndPassEntry;
            }

            public final String getTicketAndPassVid() {
                return this.ticketAndPassVid;
            }

            public int hashCode() {
                int iHashCode = this.myPlanType.hashCode() * 31;
                TicketAndPassEntryType ticketAndPassEntryType = this.ticketAndPassEntry;
                int iHashCode2 = (iHashCode + (ticketAndPassEntryType == null ? 0 : ticketAndPassEntryType.hashCode())) * 31;
                String str = this.ticketAndPassVid;
                int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.deepLink;
                int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Boolean bool = this.isShowFacialPassEntry;
                return ((iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31) + this.deepLinkEvent.hashCode();
            }

            public final Boolean isShowFacialPassEntry() {
                return this.isShowFacialPassEntry;
            }

            public String toString() {
                return "MyPlanCategory(myPlanType=" + this.myPlanType + ", ticketAndPassEntry=" + this.ticketAndPassEntry + ", ticketAndPassVid=" + this.ticketAndPassVid + ", deepLink=" + this.deepLink + ", isShowFacialPassEntry=" + this.isShowFacialPassEntry + ", deepLinkEvent=" + this.deepLinkEvent + ")";
            }
        }

        private Arguments() {
        }

        public /* synthetic */ Arguments(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J0\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$TabSelectionEvent;", "", "currentPosition", "", "newPosition", "arguments", "Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments;", "<init>", "(Ljava/lang/Integer;ILcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments;)V", "getCurrentPosition", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNewPosition", "()I", "getArguments", "()Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments;", "component1", "component2", "component3", UIProperty.action_type_copy, "(Ljava/lang/Integer;ILcom/disney/wdpro/park/finder/BaymaxTabViewModel$Arguments;)Lcom/disney/wdpro/park/finder/BaymaxTabViewModel$TabSelectionEvent;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TabSelectionEvent {
        private final Arguments arguments;
        private final Integer currentPosition;
        private final int newPosition;

        public TabSelectionEvent(Integer num, int i, Arguments arguments) {
            this.currentPosition = num;
            this.newPosition = i;
            this.arguments = arguments;
        }

        public /* synthetic */ TabSelectionEvent(Integer num, int i, Arguments arguments, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(num, i, (i2 & 4) != 0 ? null : arguments);
        }

        public static /* synthetic */ TabSelectionEvent copy$default(TabSelectionEvent tabSelectionEvent, Integer num, int i, Arguments arguments, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = tabSelectionEvent.currentPosition;
            }
            if ((i2 & 2) != 0) {
                i = tabSelectionEvent.newPosition;
            }
            if ((i2 & 4) != 0) {
                arguments = tabSelectionEvent.arguments;
            }
            return tabSelectionEvent.copy(num, i, arguments);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getCurrentPosition() {
            return this.currentPosition;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getNewPosition() {
            return this.newPosition;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Arguments getArguments() {
            return this.arguments;
        }

        public final TabSelectionEvent copy(Integer currentPosition, int newPosition, Arguments arguments) {
            return new TabSelectionEvent(currentPosition, newPosition, arguments);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TabSelectionEvent)) {
                return false;
            }
            TabSelectionEvent tabSelectionEvent = (TabSelectionEvent) other;
            return Intrinsics.areEqual(this.currentPosition, tabSelectionEvent.currentPosition) && this.newPosition == tabSelectionEvent.newPosition && Intrinsics.areEqual(this.arguments, tabSelectionEvent.arguments);
        }

        public final Arguments getArguments() {
            return this.arguments;
        }

        public final Integer getCurrentPosition() {
            return this.currentPosition;
        }

        public final int getNewPosition() {
            return this.newPosition;
        }

        public int hashCode() {
            Integer num = this.currentPosition;
            int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + Integer.hashCode(this.newPosition)) * 31;
            Arguments arguments = this.arguments;
            return iHashCode + (arguments != null ? arguments.hashCode() : 0);
        }

        public String toString() {
            return "TabSelectionEvent(currentPosition=" + this.currentPosition + ", newPosition=" + this.newPosition + ", arguments=" + this.arguments + ")";
        }
    }

    public BaymaxTabViewModel() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._remoteBean = mutableLiveData;
        this.showStated = new MutableLiveData();
        this._currentSelectTabIndex = new MutableLiveData();
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._currentSelectTabBean = mutableLiveData2;
        this.remoteData = mutableLiveData;
        this.currentSelectTabIndex = this._currentSelectTabIndex;
        this.currentSelectTabBean = mutableLiveData2;
    }

    public static /* synthetic */ void select$default(BaymaxTabViewModel baymaxTabViewModel, int i, Arguments arguments, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            arguments = null;
        }
        baymaxTabViewModel.select(i, arguments);
    }

    public final LiveData getCurrentSelectTabBean() {
        return this.currentSelectTabBean;
    }

    public final LiveData getCurrentSelectTabIndex() {
        return this.currentSelectTabIndex;
    }

    public final LiveData getRemoteData() {
        return this.remoteData;
    }

    public final void hide() {
        this.showStated.setValue(Boolean.FALSE);
    }

    public final void restore(Bundle inState) {
        Intrinsics.checkNotNullParameter(inState, "inState");
        select$default(this, inState.getInt(STATE_CURRENT_TAB), null, 2, null);
    }

    public final Bundle save() {
        Bundle bundle = new Bundle();
        TabSelectionEvent tabSelectionEvent = (TabSelectionEvent) this.tabSelected.getValue();
        bundle.putInt(STATE_CURRENT_TAB, tabSelectionEvent != null ? tabSelectionEvent.getNewPosition() : 0);
        return bundle;
    }

    public final void select(int position, Arguments arguments) {
        if (position >= 0) {
            MutableLiveData mutableLiveData = this.tabSelected;
            TabSelectionEvent tabSelectionEvent = (TabSelectionEvent) mutableLiveData.getValue();
            mutableLiveData.setValue(new TabSelectionEvent(tabSelectionEvent != null ? Integer.valueOf(tabSelectionEvent.getNewPosition()) : null, position, arguments));
        }
    }

    public final void setCurrentSelectTabBean(BaseData bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        this._currentSelectTabBean.setValue(bean);
    }

    public final void setCurrentSelectTabIndex(int index) {
        this._currentSelectTabIndex.setValue(Integer.valueOf(index));
    }

    public final void setRemoteData(RemoteStructureBean data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this._remoteBean.setValue(data);
    }

    public final void show() {
        this.showStated.setValue(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: showStated, reason: from getter */
    public final MutableLiveData getShowStated() {
        return this.showStated;
    }

    /* JADX INFO: renamed from: tabSelected, reason: from getter */
    public final MutableLiveData getTabSelected() {
        return this.tabSelected;
    }
}

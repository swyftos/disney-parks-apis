package com.disney.wdpro.tangram.config.model;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0004'()*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006+"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/PageBean;", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "<init>", "()V", "_pageCategory", "", "get_pageCategory$tangram_release", "()Ljava/lang/String;", "set_pageCategory$tangram_release", "(Ljava/lang/String;)V", "pageCategory", "getPageCategory", "version", "getVersion", "path", "getPath", "remark", "getRemark", "createTime", "getCreateTime", "updateTime", "getUpdateTime", "shareSetting", "Lcom/disney/wdpro/tangram/config/model/PageBean$ShareSetting;", "getShareSetting", "()Lcom/disney/wdpro/tangram/config/model/PageBean$ShareSetting;", NotificationCompat.CATEGORY_NAVIGATION, "Lcom/disney/wdpro/tangram/config/model/PageBean$NavigationBean;", "getNavigation", "()Lcom/disney/wdpro/tangram/config/model/PageBean$NavigationBean;", "setNavigation", "(Lcom/disney/wdpro/tangram/config/model/PageBean$NavigationBean;)V", "segmentsList", "", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "getSegmentsList", "()Ljava/util/List;", "setSegmentsList", "(Ljava/util/List;)V", "NavigationBean", "NavigationBarBean", "ShareSetting", "ShareThumbImageDefault", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PageBean extends BaseData {

    @SerializedName("pageCategory")
    private String _pageCategory;
    private final String createTime;
    private NavigationBean navigation;
    private final String path;
    private final String remark;
    private List<SegmentBean> segmentsList;
    private final ShareSetting shareSetting;
    private final String updateTime;
    private final String version;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/PageBean$NavigationBarBean;", "", "status", "", "<init>", "(Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigationBarBean {
        private final String status;

        /* JADX WARN: Multi-variable type inference failed */
        public NavigationBarBean() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public NavigationBarBean(String str) {
            this.status = str;
        }

        public /* synthetic */ NavigationBarBean(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public static /* synthetic */ NavigationBarBean copy$default(NavigationBarBean navigationBarBean, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = navigationBarBean.status;
            }
            return navigationBarBean.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        public final NavigationBarBean copy(String status) {
            return new NavigationBarBean(status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigationBarBean) && Intrinsics.areEqual(this.status, ((NavigationBarBean) other).status);
        }

        public final String getStatus() {
            return this.status;
        }

        public int hashCode() {
            String str = this.status;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "NavigationBarBean(status=" + this.status + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/PageBean$NavigationBean;", "", "navigationBar", "Lcom/disney/wdpro/tangram/config/model/PageBean$NavigationBarBean;", "<init>", "(Lcom/disney/wdpro/tangram/config/model/PageBean$NavigationBarBean;)V", "getNavigationBar", "()Lcom/disney/wdpro/tangram/config/model/PageBean$NavigationBarBean;", "setNavigationBar", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigationBean {
        private NavigationBarBean navigationBar;

        /* JADX WARN: Multi-variable type inference failed */
        public NavigationBean() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public NavigationBean(NavigationBarBean navigationBarBean) {
            this.navigationBar = navigationBarBean;
        }

        public /* synthetic */ NavigationBean(NavigationBarBean navigationBarBean, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : navigationBarBean);
        }

        public static /* synthetic */ NavigationBean copy$default(NavigationBean navigationBean, NavigationBarBean navigationBarBean, int i, Object obj) {
            if ((i & 1) != 0) {
                navigationBarBean = navigationBean.navigationBar;
            }
            return navigationBean.copy(navigationBarBean);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NavigationBarBean getNavigationBar() {
            return this.navigationBar;
        }

        public final NavigationBean copy(NavigationBarBean navigationBar) {
            return new NavigationBean(navigationBar);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigationBean) && Intrinsics.areEqual(this.navigationBar, ((NavigationBean) other).navigationBar);
        }

        public final NavigationBarBean getNavigationBar() {
            return this.navigationBar;
        }

        public int hashCode() {
            NavigationBarBean navigationBarBean = this.navigationBar;
            if (navigationBarBean == null) {
                return 0;
            }
            return navigationBarBean.hashCode();
        }

        public final void setNavigationBar(NavigationBarBean navigationBarBean) {
            this.navigationBar = navigationBarBean;
        }

        public String toString() {
            return "NavigationBean(navigationBar=" + this.navigationBar + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/PageBean$ShareSetting;", "", "shareCategory", "", "shareDescription", "shareThumbImageDefault", "", "Lcom/disney/wdpro/tangram/config/model/PageBean$ShareThumbImageDefault;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getShareCategory", "()Ljava/lang/String;", "getShareDescription", "getShareThumbImageDefault", "()Ljava/util/List;", "iconUrl", "getIconUrl", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShareSetting {
        private final String shareCategory;
        private final String shareDescription;
        private final List<ShareThumbImageDefault> shareThumbImageDefault;

        public ShareSetting() {
            this(null, null, null, 7, null);
        }

        public ShareSetting(String str, String str2, List<ShareThumbImageDefault> list) {
            this.shareCategory = str;
            this.shareDescription = str2;
            this.shareThumbImageDefault = list;
        }

        public /* synthetic */ ShareSetting(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ShareSetting copy$default(ShareSetting shareSetting, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = shareSetting.shareCategory;
            }
            if ((i & 2) != 0) {
                str2 = shareSetting.shareDescription;
            }
            if ((i & 4) != 0) {
                list = shareSetting.shareThumbImageDefault;
            }
            return shareSetting.copy(str, str2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getShareCategory() {
            return this.shareCategory;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getShareDescription() {
            return this.shareDescription;
        }

        public final List<ShareThumbImageDefault> component3() {
            return this.shareThumbImageDefault;
        }

        public final ShareSetting copy(String shareCategory, String shareDescription, List<ShareThumbImageDefault> shareThumbImageDefault) {
            return new ShareSetting(shareCategory, shareDescription, shareThumbImageDefault);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShareSetting)) {
                return false;
            }
            ShareSetting shareSetting = (ShareSetting) other;
            return Intrinsics.areEqual(this.shareCategory, shareSetting.shareCategory) && Intrinsics.areEqual(this.shareDescription, shareSetting.shareDescription) && Intrinsics.areEqual(this.shareThumbImageDefault, shareSetting.shareThumbImageDefault);
        }

        public final String getIconUrl() {
            List<ShareThumbImageDefault> list = this.shareThumbImageDefault;
            if (list == null) {
                return "";
            }
            Intrinsics.checkNotNull(list);
            if (list.isEmpty()) {
                return "";
            }
            List<ShareThumbImageDefault> list2 = this.shareThumbImageDefault;
            Intrinsics.checkNotNull(list2);
            return list2.get(0).getUrl();
        }

        public final String getShareCategory() {
            return this.shareCategory;
        }

        public final String getShareDescription() {
            return this.shareDescription;
        }

        public final List<ShareThumbImageDefault> getShareThumbImageDefault() {
            return this.shareThumbImageDefault;
        }

        public int hashCode() {
            String str = this.shareCategory;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.shareDescription;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<ShareThumbImageDefault> list = this.shareThumbImageDefault;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "ShareSetting(shareCategory=" + this.shareCategory + ", shareDescription=" + this.shareDescription + ", shareThumbImageDefault=" + this.shareThumbImageDefault + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/PageBean$ShareThumbImageDefault;", "", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShareThumbImageDefault {
        private final String url;

        /* JADX WARN: Multi-variable type inference failed */
        public ShareThumbImageDefault() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public ShareThumbImageDefault(String str) {
            this.url = str;
        }

        public /* synthetic */ ShareThumbImageDefault(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public static /* synthetic */ ShareThumbImageDefault copy$default(ShareThumbImageDefault shareThumbImageDefault, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = shareThumbImageDefault.url;
            }
            return shareThumbImageDefault.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final ShareThumbImageDefault copy(String url) {
            return new ShareThumbImageDefault(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShareThumbImageDefault) && Intrinsics.areEqual(this.url, ((ShareThumbImageDefault) other).url);
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.url;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "ShareThumbImageDefault(url=" + this.url + ")";
        }
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final NavigationBean getNavigation() {
        return this.navigation;
    }

    public final String getPageCategory() throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(this._pageCategory)) {
            return "";
        }
        String str = this._pageCategory;
        if (str != null && StringsKt.isBlank(str)) {
            return "";
        }
        String strDecode = URLDecoder.decode(this._pageCategory, StandardCharsets.UTF_8.name());
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
        return strDecode;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getRemark() {
        return this.remark;
    }

    public final List<SegmentBean> getSegmentsList() {
        return this.segmentsList;
    }

    public final ShareSetting getShareSetting() {
        return this.shareSetting;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: get_pageCategory$tangram_release, reason: from getter */
    public final String get_pageCategory() {
        return this._pageCategory;
    }

    public final void setNavigation(NavigationBean navigationBean) {
        this.navigation = navigationBean;
    }

    public final void setSegmentsList(List<SegmentBean> list) {
        this.segmentsList = list;
    }

    public final void set_pageCategory$tangram_release(String str) {
        this._pageCategory = str;
    }
}

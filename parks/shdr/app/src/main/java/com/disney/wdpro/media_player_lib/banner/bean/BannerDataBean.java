package com.disney.wdpro.media_player_lib.banner.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BannerDataBean extends TrackBannerDataBean implements TypeData {
    private String accessibilityBackground;
    private Object coverMinUri;
    private Object coverOut;
    private Object coverUri;
    private boolean isMute;
    private String preloadVideoUrl;
    private String subTitle;
    private String title;
    private String url;
    private BannerMediaType viewType;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BannerMediaType.values().length];
            try {
                iArr[BannerMediaType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BannerDataBean() {
        this(null, null, null, null, null, null, null, null, false, null, 1023, null);
    }

    public BannerDataBean(String url, String str, Object obj, Object obj2, Object obj3, String title, String subTitle, BannerMediaType viewType, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        this.url = url;
        this.preloadVideoUrl = str;
        this.coverUri = obj;
        this.coverMinUri = obj2;
        this.coverOut = obj3;
        this.title = title;
        this.subTitle = subTitle;
        this.viewType = viewType;
        this.isMute = z;
        this.accessibilityBackground = str2;
    }

    public /* synthetic */ BannerDataBean(String str, String str2, Object obj, Object obj2, Object obj3, String str3, String str4, BannerMediaType bannerMediaType, boolean z, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : obj, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : obj3, (i & 32) != 0 ? "" : str3, (i & 64) != 0 ? "" : str4, (i & 128) != 0 ? BannerMediaType.IMAGE : bannerMediaType, (i & 256) != 0 ? false : z, (i & 512) != 0 ? null : str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerDataBean)) {
            return false;
        }
        BannerDataBean bannerDataBean = (BannerDataBean) obj;
        return Intrinsics.areEqual(this.url, bannerDataBean.url) && Intrinsics.areEqual(this.preloadVideoUrl, bannerDataBean.preloadVideoUrl) && Intrinsics.areEqual(this.coverUri, bannerDataBean.coverUri) && Intrinsics.areEqual(this.coverMinUri, bannerDataBean.coverMinUri) && Intrinsics.areEqual(this.coverOut, bannerDataBean.coverOut) && Intrinsics.areEqual(this.title, bannerDataBean.title) && Intrinsics.areEqual(this.subTitle, bannerDataBean.subTitle) && this.viewType == bannerDataBean.viewType && this.isMute == bannerDataBean.isMute && Intrinsics.areEqual(this.accessibilityBackground, bannerDataBean.accessibilityBackground);
    }

    public final String getAccessibilityBackground() {
        return this.accessibilityBackground;
    }

    public final Object getCoverMinUri() {
        return this.coverMinUri;
    }

    public final Object getCoverOut() {
        return this.coverOut;
    }

    public final Object getCoverUri() {
        return this.coverUri;
    }

    public final long getId() {
        return this.url.hashCode();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.bean.TypeData
    public int getItemViewType() {
        return this.viewType.getCode();
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getValidUrl() {
        String str;
        return (WhenMappings.$EnumSwitchMapping$0[this.viewType.ordinal()] != 1 || (str = this.preloadVideoUrl) == null) ? this.url : str;
    }

    public final BannerMediaType getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        int iHashCode = this.url.hashCode() * 31;
        String str = this.preloadVideoUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Object obj = this.coverUri;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.coverMinUri;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.coverOut;
        int iHashCode5 = (((((((((iHashCode4 + (obj3 == null ? 0 : obj3.hashCode())) * 31) + this.title.hashCode()) * 31) + this.subTitle.hashCode()) * 31) + this.viewType.hashCode()) * 31) + Boolean.hashCode(this.isMute)) * 31;
        String str2 = this.accessibilityBackground;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isMute() {
        return this.isMute;
    }

    public final void setCoverMinUri(Object obj) {
        this.coverMinUri = obj;
    }

    public final void setCoverUri(Object obj) {
        this.coverUri = obj;
    }

    public final void setMute(boolean z) {
        this.isMute = z;
    }

    public final void setPreloadVideoUrl(String str) {
        this.preloadVideoUrl = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final void setViewType(BannerMediaType bannerMediaType) {
        Intrinsics.checkNotNullParameter(bannerMediaType, "<set-?>");
        this.viewType = bannerMediaType;
    }

    public String toString() {
        return "BannerDataBean(url=" + this.url + ", preloadVideoUrl=" + this.preloadVideoUrl + ", coverUri=" + this.coverUri + ", coverMinUri=" + this.coverMinUri + ", coverOut=" + this.coverOut + ", title=" + this.title + ", subTitle=" + this.subTitle + ", viewType=" + this.viewType + ", isMute=" + this.isMute + ", accessibilityBackground=" + this.accessibilityBackground + ")";
    }
}

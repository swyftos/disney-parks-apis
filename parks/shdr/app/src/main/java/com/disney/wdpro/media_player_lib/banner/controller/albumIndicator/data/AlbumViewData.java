package com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.data;

import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.media_player_lib.banner.bean.TypeData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AlbumViewData implements TypeData {
    public static final Companion Companion = new Companion(null);
    private final Object cover;
    private boolean isPlaying;
    private boolean selected;
    private final String title;
    private final BannerMediaType type;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AlbumViewData convert(BannerDataBean bannerDataBean) {
            Intrinsics.checkNotNullParameter(bannerDataBean, "bannerDataBean");
            Object coverMinUri = bannerDataBean.getCoverMinUri();
            if (coverMinUri == null && (coverMinUri = bannerDataBean.getCoverUri()) == null) {
                coverMinUri = bannerDataBean.getUrl();
            }
            return new AlbumViewData(coverMinUri, false, false, bannerDataBean.getTitle(), bannerDataBean.getViewType(), 6, null);
        }
    }

    public AlbumViewData(Object cover, boolean z, boolean z2, String title, BannerMediaType type) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        this.cover = cover;
        this.isPlaying = z;
        this.selected = z2;
        this.title = title;
        this.type = type;
    }

    public /* synthetic */ AlbumViewData(Object obj, boolean z, boolean z2, String str, BannerMediaType bannerMediaType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? "" : str, (i & 16) != 0 ? BannerMediaType.IMAGE : bannerMediaType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumViewData)) {
            return false;
        }
        AlbumViewData albumViewData = (AlbumViewData) obj;
        return Intrinsics.areEqual(this.cover, albumViewData.cover) && this.isPlaying == albumViewData.isPlaying && this.selected == albumViewData.selected && Intrinsics.areEqual(this.title, albumViewData.title) && this.type == albumViewData.type;
    }

    public final Object getCover() {
        return this.cover;
    }

    public final int getIconLevel() {
        return this.isPlaying ? 2 : 1;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.bean.TypeData
    public int getItemViewType() {
        return this.type.getCode();
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final BannerMediaType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((this.cover.hashCode() * 31) + Boolean.hashCode(this.isPlaying)) * 31) + Boolean.hashCode(this.selected)) * 31) + this.title.hashCode()) * 31) + this.type.hashCode();
    }

    public final boolean isPlaying() {
        return this.isPlaying;
    }

    public final void setPlaying(boolean z) {
        this.isPlaying = z;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public String toString() {
        return "AlbumViewData(cover=" + this.cover + ", isPlaying=" + this.isPlaying + ", selected=" + this.selected + ", title=" + this.title + ", type=" + this.type + ")";
    }
}

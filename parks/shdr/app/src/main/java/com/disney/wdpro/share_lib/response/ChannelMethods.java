package com.disney.wdpro.share_lib.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J}\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001J\u0013\u00109\u001a\u00020\n2\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R&\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)R\u0011\u0010,\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b-\u0010\u0013¨\u0006?"}, d2 = {"Lcom/disney/wdpro/share_lib/response/ChannelMethods;", "Ljava/io/Serializable;", "id", "", "channel", "method", "code", "title", "description", "enabled", "", "updateTime", "imageSmall", "", "Lcom/disney/wdpro/share_lib/response/ImageSmall;", "imageBig", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getChannel", "setChannel", "getMethod", "setMethod", "getCode", "setCode", "getTitle", "setTitle", "getDescription", "setDescription", "getEnabled", "()Z", "setEnabled", "(Z)V", "getUpdateTime", "setUpdateTime", "getImageSmall", "()Ljava/util/List;", "setImageSmall", "(Ljava/util/List;)V", "getImageBig", "setImageBig", "iconUrl", "getIconUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChannelMethods implements Serializable {
    private String channel;
    private String code;
    private String description;
    private boolean enabled;
    private String id;

    @SerializedName("thumbImage_5_4")
    private List<ImageSmall> imageBig;

    @SerializedName("channelIcon")
    private List<ImageSmall> imageSmall;
    private String method;
    private String title;
    private String updateTime;

    public ChannelMethods(String id, String channel, String method, String code, String str, String description, boolean z, String updateTime, List<ImageSmall> list, List<ImageSmall> imageBig) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        Intrinsics.checkNotNullParameter(imageBig, "imageBig");
        this.id = id;
        this.channel = channel;
        this.method = method;
        this.code = code;
        this.title = str;
        this.description = description;
        this.enabled = z;
        this.updateTime = updateTime;
        this.imageSmall = list;
        this.imageBig = imageBig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChannelMethods copy$default(ChannelMethods channelMethods, String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = channelMethods.id;
        }
        if ((i & 2) != 0) {
            str2 = channelMethods.channel;
        }
        if ((i & 4) != 0) {
            str3 = channelMethods.method;
        }
        if ((i & 8) != 0) {
            str4 = channelMethods.code;
        }
        if ((i & 16) != 0) {
            str5 = channelMethods.title;
        }
        if ((i & 32) != 0) {
            str6 = channelMethods.description;
        }
        if ((i & 64) != 0) {
            z = channelMethods.enabled;
        }
        if ((i & 128) != 0) {
            str7 = channelMethods.updateTime;
        }
        if ((i & 256) != 0) {
            list = channelMethods.imageSmall;
        }
        if ((i & 512) != 0) {
            list2 = channelMethods.imageBig;
        }
        List list3 = list;
        List list4 = list2;
        boolean z2 = z;
        String str8 = str7;
        String str9 = str5;
        String str10 = str6;
        return channelMethods.copy(str, str2, str3, str4, str9, str10, z2, str8, list3, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<ImageSmall> component10() {
        return this.imageBig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUpdateTime() {
        return this.updateTime;
    }

    public final List<ImageSmall> component9() {
        return this.imageSmall;
    }

    public final ChannelMethods copy(String id, String channel, String method, String code, String title, String description, boolean enabled, String updateTime, List<ImageSmall> imageSmall, List<ImageSmall> imageBig) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        Intrinsics.checkNotNullParameter(imageBig, "imageBig");
        return new ChannelMethods(id, channel, method, code, title, description, enabled, updateTime, imageSmall, imageBig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelMethods)) {
            return false;
        }
        ChannelMethods channelMethods = (ChannelMethods) other;
        return Intrinsics.areEqual(this.id, channelMethods.id) && Intrinsics.areEqual(this.channel, channelMethods.channel) && Intrinsics.areEqual(this.method, channelMethods.method) && Intrinsics.areEqual(this.code, channelMethods.code) && Intrinsics.areEqual(this.title, channelMethods.title) && Intrinsics.areEqual(this.description, channelMethods.description) && this.enabled == channelMethods.enabled && Intrinsics.areEqual(this.updateTime, channelMethods.updateTime) && Intrinsics.areEqual(this.imageSmall, channelMethods.imageSmall) && Intrinsics.areEqual(this.imageBig, channelMethods.imageBig);
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getIconUrl() {
        List<ImageSmall> list = this.imageSmall;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty()) {
                List<ImageSmall> list2 = this.imageSmall;
                Intrinsics.checkNotNull(list2);
                String url = list2.get(0).getUrl();
                return url == null ? "" : url;
            }
        }
        return "";
    }

    public final String getId() {
        return this.id;
    }

    public final List<ImageSmall> getImageBig() {
        return this.imageBig;
    }

    public final List<ImageSmall> getImageSmall() {
        return this.imageSmall;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.channel.hashCode()) * 31) + this.method.hashCode()) * 31) + this.code.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.description.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.updateTime.hashCode()) * 31;
        List<ImageSmall> list = this.imageSmall;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.imageBig.hashCode();
    }

    public final void setChannel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channel = str;
    }

    public final void setCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.code = str;
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setImageBig(List<ImageSmall> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.imageBig = list;
    }

    public final void setImageSmall(List<ImageSmall> list) {
        this.imageSmall = list;
    }

    public final void setMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.method = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUpdateTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.updateTime = str;
    }

    public String toString() {
        return "ChannelMethods(id=" + this.id + ", channel=" + this.channel + ", method=" + this.method + ", code=" + this.code + ", title=" + this.title + ", description=" + this.description + ", enabled=" + this.enabled + ", updateTime=" + this.updateTime + ", imageSmall=" + this.imageSmall + ", imageBig=" + this.imageBig + ")";
    }
}

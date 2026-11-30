package com.disney.wdpro.share_lib.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/share_lib/response/ShareConfigs;", "Ljava/io/Serializable;", "categories", "", "Lcom/disney/wdpro/share_lib/response/Category;", "channelMethods", "Lcom/disney/wdpro/share_lib/response/ChannelMethods;", "generalSettings", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/share_lib/response/Category;)V", "getCategories", "()Ljava/util/List;", "setCategories", "(Ljava/util/List;)V", "getChannelMethods", "setChannelMethods", "getGeneralSettings", "()Lcom/disney/wdpro/share_lib/response/Category;", "setGeneralSettings", "(Lcom/disney/wdpro/share_lib/response/Category;)V", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShareConfigs implements Serializable {
    private List<Category> categories;
    private List<ChannelMethods> channelMethods;
    private Category generalSettings;

    public ShareConfigs(List<Category> categories, List<ChannelMethods> channelMethods, Category generalSettings) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(channelMethods, "channelMethods");
        Intrinsics.checkNotNullParameter(generalSettings, "generalSettings");
        this.categories = categories;
        this.channelMethods = channelMethods;
        this.generalSettings = generalSettings;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShareConfigs copy$default(ShareConfigs shareConfigs, List list, List list2, Category category, int i, Object obj) {
        if ((i & 1) != 0) {
            list = shareConfigs.categories;
        }
        if ((i & 2) != 0) {
            list2 = shareConfigs.channelMethods;
        }
        if ((i & 4) != 0) {
            category = shareConfigs.generalSettings;
        }
        return shareConfigs.copy(list, list2, category);
    }

    public final List<Category> component1() {
        return this.categories;
    }

    public final List<ChannelMethods> component2() {
        return this.channelMethods;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Category getGeneralSettings() {
        return this.generalSettings;
    }

    public final ShareConfigs copy(List<Category> categories, List<ChannelMethods> channelMethods, Category generalSettings) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(channelMethods, "channelMethods");
        Intrinsics.checkNotNullParameter(generalSettings, "generalSettings");
        return new ShareConfigs(categories, channelMethods, generalSettings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareConfigs)) {
            return false;
        }
        ShareConfigs shareConfigs = (ShareConfigs) other;
        return Intrinsics.areEqual(this.categories, shareConfigs.categories) && Intrinsics.areEqual(this.channelMethods, shareConfigs.channelMethods) && Intrinsics.areEqual(this.generalSettings, shareConfigs.generalSettings);
    }

    public final List<Category> getCategories() {
        return this.categories;
    }

    public final List<ChannelMethods> getChannelMethods() {
        return this.channelMethods;
    }

    public final Category getGeneralSettings() {
        return this.generalSettings;
    }

    public int hashCode() {
        return (((this.categories.hashCode() * 31) + this.channelMethods.hashCode()) * 31) + this.generalSettings.hashCode();
    }

    public final void setCategories(List<Category> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.categories = list;
    }

    public final void setChannelMethods(List<ChannelMethods> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.channelMethods = list;
    }

    public final void setGeneralSettings(Category category) {
        Intrinsics.checkNotNullParameter(category, "<set-?>");
        this.generalSettings = category;
    }

    public String toString() {
        return "ShareConfigs(categories=" + this.categories + ", channelMethods=" + this.channelMethods + ", generalSettings=" + this.generalSettings + ")";
    }
}

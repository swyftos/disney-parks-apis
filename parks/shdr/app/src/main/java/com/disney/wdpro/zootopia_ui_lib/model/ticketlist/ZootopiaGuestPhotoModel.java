package com.disney.wdpro.zootopia_ui_lib.model.ticketlist;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaGuestPhotoModel;", "", "photoUrl", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPhotoUrl", "()Ljava/lang/String;", "getName", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaGuestPhotoModel {
    private final String name;
    private final String photoUrl;

    public ZootopiaGuestPhotoModel(String photoUrl, String name) {
        Intrinsics.checkNotNullParameter(photoUrl, "photoUrl");
        Intrinsics.checkNotNullParameter(name, "name");
        this.photoUrl = photoUrl;
        this.name = name;
    }

    public static /* synthetic */ ZootopiaGuestPhotoModel copy$default(ZootopiaGuestPhotoModel zootopiaGuestPhotoModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zootopiaGuestPhotoModel.photoUrl;
        }
        if ((i & 2) != 0) {
            str2 = zootopiaGuestPhotoModel.name;
        }
        return zootopiaGuestPhotoModel.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final ZootopiaGuestPhotoModel copy(String photoUrl, String name) {
        Intrinsics.checkNotNullParameter(photoUrl, "photoUrl");
        Intrinsics.checkNotNullParameter(name, "name");
        return new ZootopiaGuestPhotoModel(photoUrl, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaGuestPhotoModel)) {
            return false;
        }
        ZootopiaGuestPhotoModel zootopiaGuestPhotoModel = (ZootopiaGuestPhotoModel) other;
        return Intrinsics.areEqual(this.photoUrl, zootopiaGuestPhotoModel.photoUrl) && Intrinsics.areEqual(this.name, zootopiaGuestPhotoModel.name);
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    public int hashCode() {
        return (this.photoUrl.hashCode() * 31) + this.name.hashCode();
    }

    public String toString() {
        return "ZootopiaGuestPhotoModel(photoUrl=" + this.photoUrl + ", name=" + this.name + ")";
    }
}

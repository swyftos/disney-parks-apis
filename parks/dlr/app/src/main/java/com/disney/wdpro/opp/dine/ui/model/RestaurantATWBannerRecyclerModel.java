package com.disney.wdpro.opp.dine.ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001'B/\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J@\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0015J\u0010\u0010\u001c\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001c\u0010\fJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b$\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b%\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b&\u0010\u0015¨\u0006("}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/RestaurantATWBannerRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/os/Parcelable;", OppStringUtils.EMPTY_STRING, "title", "body", "iconType", "iconValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "describeContents", "Landroid/os/Parcel;", "dest", "flags", OppStringUtils.EMPTY_STRING, "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/ui/model/RestaurantATWBannerRecyclerModel;", "toString", "hashCode", OppStringUtils.EMPTY_STRING, "other", OppStringUtils.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getBody", "getIconType", "getIconValue", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RestaurantATWBannerRecyclerModel implements com.disney.wdpro.commons.adapter.g, Parcelable {
    public static final int VIEW_TYPE = 7002;

    @Nullable
    private final String body;

    @Nullable
    private final String iconType;

    @Nullable
    private final String iconValue;

    @Nullable
    private final String title;

    @NotNull
    public static final Parcelable.Creator<RestaurantATWBannerRecyclerModel> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RestaurantATWBannerRecyclerModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RestaurantATWBannerRecyclerModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RestaurantATWBannerRecyclerModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RestaurantATWBannerRecyclerModel[] newArray(int i) {
            return new RestaurantATWBannerRecyclerModel[i];
        }
    }

    public RestaurantATWBannerRecyclerModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.title = str;
        this.body = str2;
        this.iconType = str3;
        this.iconValue = str4;
    }

    public static /* synthetic */ RestaurantATWBannerRecyclerModel copy$default(RestaurantATWBannerRecyclerModel restaurantATWBannerRecyclerModel, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = restaurantATWBannerRecyclerModel.title;
        }
        if ((i & 2) != 0) {
            str2 = restaurantATWBannerRecyclerModel.body;
        }
        if ((i & 4) != 0) {
            str3 = restaurantATWBannerRecyclerModel.iconType;
        }
        if ((i & 8) != 0) {
            str4 = restaurantATWBannerRecyclerModel.iconValue;
        }
        return restaurantATWBannerRecyclerModel.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconType() {
        return this.iconType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIconValue() {
        return this.iconValue;
    }

    @NotNull
    public final RestaurantATWBannerRecyclerModel copy(@Nullable String title, @Nullable String body, @Nullable String iconType, @Nullable String iconValue) {
        return new RestaurantATWBannerRecyclerModel(title, body, iconType, iconValue);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestaurantATWBannerRecyclerModel)) {
            return false;
        }
        RestaurantATWBannerRecyclerModel restaurantATWBannerRecyclerModel = (RestaurantATWBannerRecyclerModel) other;
        return Intrinsics.areEqual(this.title, restaurantATWBannerRecyclerModel.title) && Intrinsics.areEqual(this.body, restaurantATWBannerRecyclerModel.body) && Intrinsics.areEqual(this.iconType, restaurantATWBannerRecyclerModel.iconType) && Intrinsics.areEqual(this.iconValue, restaurantATWBannerRecyclerModel.iconValue);
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    @Nullable
    public final String getIconType() {
        return this.iconType;
    }

    @Nullable
    public final String getIconValue() {
        return this.iconValue;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return 7002;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.body;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.iconValue;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RestaurantATWBannerRecyclerModel(title=" + this.title + ", body=" + this.body + ", iconType=" + this.iconType + ", iconValue=" + this.iconValue + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.body);
        dest.writeString(this.iconType);
        dest.writeString(this.iconValue);
    }
}

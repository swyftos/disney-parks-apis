package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b \u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "title", "accessibility", "url", "locationName", "peptasiaIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "a", "e", "b", "c", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LocationMediaStory implements Parcelable {

    @Nullable
    private final String accessibility;

    @NotNull
    private final String locationName;

    @NotNull
    private final String peptasiaIcon;

    @NotNull
    private final String title;

    @NotNull
    private final String url;

    @NotNull
    public static final Parcelable.Creator<LocationMediaStory> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<LocationMediaStory> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LocationMediaStory createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LocationMediaStory(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LocationMediaStory[] newArray(int i) {
            return new LocationMediaStory[i];
        }
    }

    public LocationMediaStory(@NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str3, "url");
        Intrinsics.checkNotNullParameter(str4, "locationName");
        Intrinsics.checkNotNullParameter(str5, "peptasiaIcon");
        this.title = str;
        this.accessibility = str2;
        this.url = str3;
        this.locationName = str4;
        this.peptasiaIcon = str5;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLocationName() {
        return this.locationName;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPeptasiaIcon() {
        return this.peptasiaIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationMediaStory)) {
            return false;
        }
        LocationMediaStory locationMediaStory = (LocationMediaStory) other;
        return Intrinsics.areEqual(this.title, locationMediaStory.title) && Intrinsics.areEqual(this.accessibility, locationMediaStory.accessibility) && Intrinsics.areEqual(this.url, locationMediaStory.url) && Intrinsics.areEqual(this.locationName, locationMediaStory.locationName) && Intrinsics.areEqual(this.peptasiaIcon, locationMediaStory.peptasiaIcon);
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.accessibility;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.url.hashCode()) * 31) + this.locationName.hashCode()) * 31) + this.peptasiaIcon.hashCode();
    }

    @NotNull
    public String toString() {
        return "LocationMediaStory(title=" + this.title + ", accessibility=" + this.accessibility + ", url=" + this.url + ", locationName=" + this.locationName + ", peptasiaIcon=" + this.peptasiaIcon + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.accessibility);
        dest.writeString(this.url);
        dest.writeString(this.locationName);
        dest.writeString(this.peptasiaIcon);
    }

    public /* synthetic */ LocationMediaStory(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, str3, str4, str5);
    }
}

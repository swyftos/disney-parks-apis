package com.disney.media.ar.plus.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.media.ar.plus.model.common.ARPlusText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001b\u0010&R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b(\u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b!\u0010)\u001a\u0004\b$\u0010*R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001c\u001a\u0004\b,\u0010\u001eR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b'\u0010/¨\u00060"}, d2 = {"Lcom/disney/media/ar/plus/model/DisneyLens;", "Landroid/os/Parcelable;", C4Constants.LogDomain.DEFAULT, "lensId", "Lcom/disney/media/ar/plus/model/common/ARPlusText;", "text", "deeplink", C4Constants.LogDomain.DEFAULT, "frontCameraEnabled", "iconUri", "shouldBeHidden", C4Constants.LogDomain.DEFAULT, "lensUnlockedSeconds", "lensPreview", "Lcom/disney/media/ar/plus/model/DisneyLensLocation;", "location", "<init>", "(Ljava/lang/String;Lcom/disney/media/ar/plus/model/common/ARPlusText;Ljava/lang/String;ZLjava/lang/String;ZJLjava/lang/String;Lcom/disney/media/ar/plus/model/DisneyLensLocation;)V", C4Constants.LogDomain.DEFAULT, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", C4Constants.LogDomain.DEFAULT, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "b", "Lcom/disney/media/ar/plus/model/common/ARPlusText;", "g", "()Lcom/disney/media/ar/plus/model/common/ARPlusText;", "getDeeplink", "d", "Z", "()Z", "e", "f", "J", "()J", "h", "getLensPreview", "i", "Lcom/disney/media/ar/plus/model/DisneyLensLocation;", "()Lcom/disney/media/ar/plus/model/DisneyLensLocation;", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DisneyLens implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DisneyLens> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String lensId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ARPlusText text;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String deeplink;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean frontCameraEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final String iconUri;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean shouldBeHidden;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long lensUnlockedSeconds;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final String lensPreview;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final DisneyLensLocation location;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements Parcelable.Creator<DisneyLens> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DisneyLens createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            ARPlusText aRPlusTextCreateFromParcel = ARPlusText.CREATOR.createFromParcel(parcel);
            String string2 = parcel.readString();
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z2 = true;
                z = true;
            } else {
                z = true;
            }
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                z = false;
            }
            return new DisneyLens(string, aRPlusTextCreateFromParcel, string2, z2, string3, z, parcel.readLong(), parcel.readString(), DisneyLensLocation.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DisneyLens[] newArray(int i) {
            return new DisneyLens[i];
        }
    }

    public DisneyLens() {
        this(null, null, null, false, null, false, 0L, null, null, 511, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getFrontCameraEnabled() {
        return this.frontCameraEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getIconUri() {
        return this.iconUri;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLensId() {
        return this.lensId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getLensUnlockedSeconds() {
        return this.lensUnlockedSeconds;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final DisneyLensLocation getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getShouldBeHidden() {
        return this.shouldBeHidden;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final ARPlusText getText() {
        return this.text;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.lensId);
        this.text.writeToParcel(dest, flags);
        dest.writeString(this.deeplink);
        dest.writeInt(this.frontCameraEnabled ? 1 : 0);
        dest.writeString(this.iconUri);
        dest.writeInt(this.shouldBeHidden ? 1 : 0);
        dest.writeLong(this.lensUnlockedSeconds);
        dest.writeString(this.lensPreview);
        this.location.writeToParcel(dest, flags);
    }

    public DisneyLens(@NotNull String str, @NotNull ARPlusText aRPlusText, @NotNull String str2, boolean z, @NotNull String str3, boolean z2, long j, @NotNull String str4, @NotNull DisneyLensLocation disneyLensLocation) {
        Intrinsics.checkNotNullParameter(str, "lensId");
        Intrinsics.checkNotNullParameter(aRPlusText, "text");
        Intrinsics.checkNotNullParameter(str2, "deeplink");
        Intrinsics.checkNotNullParameter(str3, "iconUri");
        Intrinsics.checkNotNullParameter(str4, "lensPreview");
        Intrinsics.checkNotNullParameter(disneyLensLocation, "location");
        this.lensId = str;
        this.text = aRPlusText;
        this.deeplink = str2;
        this.frontCameraEnabled = z;
        this.iconUri = str3;
        this.shouldBeHidden = z2;
        this.lensUnlockedSeconds = j;
        this.lensPreview = str4;
        this.location = disneyLensLocation;
    }

    public /* synthetic */ DisneyLens(String str, ARPlusText aRPlusText, String str2, boolean z, String str3, boolean z2, long j, String str4, DisneyLensLocation disneyLensLocation, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C4Constants.LogDomain.DEFAULT : str, (i & 2) != 0 ? new ARPlusText(null, null, 3, null) : aRPlusText, (i & 4) != 0 ? C4Constants.LogDomain.DEFAULT : str2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? C4Constants.LogDomain.DEFAULT : str3, (i & 32) == 0 ? z2 : false, (i & 64) != 0 ? 0L : j, (i & 128) == 0 ? str4 : C4Constants.LogDomain.DEFAULT, (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? new DisneyLensLocation(null, null, null, false, null, 31, null) : disneyLensLocation);
    }
}

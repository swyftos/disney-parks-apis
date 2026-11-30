package com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0011\u001a\u00020\u0003J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/models/RequestImage;", "Landroid/os/Parcelable;", PhotoPassNewRelic.DownloadMetrics.REQUEST_ID, "", "imageUrl", "", "<init>", "(ILjava/lang/String;)V", "getRequestId", "()I", "setRequestId", "(I)V", "getImageUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RequestImage implements Parcelable {

    @Nullable
    private final String imageUrl;
    private int requestId;

    @NotNull
    public static final Parcelable.Creator<RequestImage> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RequestImage> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RequestImage createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RequestImage(parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RequestImage[] newArray(int i) {
            return new RequestImage[i];
        }
    }

    public RequestImage(int i, @Nullable String str) {
        this.requestId = i;
        this.imageUrl = str;
    }

    public static /* synthetic */ RequestImage copy$default(RequestImage requestImage, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = requestImage.requestId;
        }
        if ((i2 & 2) != 0) {
            str = requestImage.imageUrl;
        }
        return requestImage.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRequestId() {
        return this.requestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final RequestImage copy(int requestId, @Nullable String imageUrl) {
        return new RequestImage(requestId, imageUrl);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestImage)) {
            return false;
        }
        RequestImage requestImage = (RequestImage) other;
        return this.requestId == requestImage.requestId && Intrinsics.areEqual(this.imageUrl, requestImage.imageUrl);
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final int getRequestId() {
        return this.requestId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.requestId) * 31;
        String str = this.imageUrl;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setRequestId(int i) {
        this.requestId = i;
    }

    @NotNull
    public String toString() {
        return "RequestImage(requestId=" + this.requestId + ", imageUrl=" + this.imageUrl + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.requestId);
        dest.writeString(this.imageUrl);
    }
}

package com.disney.wdpro.photopasslib;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/photopasslib/ActivationParams;", "Landroid/os/Parcelable;", PhotoPassDetailViewActivity.KEY_ENTITLEMENTS, "", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "mediaItem", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;)V", "getEntitlements", "()Ljava/util/List;", "getMediaItem", "()Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ActivationParams implements Parcelable {

    @NotNull
    private final List<EntitlementUI> entitlements;

    @NotNull
    private final MediaItemUI mediaItem;

    @NotNull
    public static final Parcelable.Creator<ActivationParams> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ActivationParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ActivationParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(EntitlementUI.CREATOR.createFromParcel(parcel));
            }
            return new ActivationParams(arrayList, MediaItemUI.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ActivationParams[] newArray(int i) {
            return new ActivationParams[i];
        }
    }

    public ActivationParams(@NotNull List<EntitlementUI> list, @NotNull MediaItemUI mediaItemUI) {
        Intrinsics.checkNotNullParameter(list, PhotoPassDetailViewActivity.KEY_ENTITLEMENTS);
        Intrinsics.checkNotNullParameter(mediaItemUI, "mediaItem");
        this.entitlements = list;
        this.mediaItem = mediaItemUI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActivationParams copy$default(ActivationParams activationParams, List list, MediaItemUI mediaItemUI, int i, Object obj) {
        if ((i & 1) != 0) {
            list = activationParams.entitlements;
        }
        if ((i & 2) != 0) {
            mediaItemUI = activationParams.mediaItem;
        }
        return activationParams.copy(list, mediaItemUI);
    }

    @NotNull
    public final List<EntitlementUI> component1() {
        return this.entitlements;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MediaItemUI getMediaItem() {
        return this.mediaItem;
    }

    @NotNull
    public final ActivationParams copy(@NotNull List<EntitlementUI> entitlements, @NotNull MediaItemUI mediaItem) {
        Intrinsics.checkNotNullParameter(entitlements, PhotoPassDetailViewActivity.KEY_ENTITLEMENTS);
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        return new ActivationParams(entitlements, mediaItem);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivationParams)) {
            return false;
        }
        ActivationParams activationParams = (ActivationParams) other;
        return Intrinsics.areEqual(this.entitlements, activationParams.entitlements) && Intrinsics.areEqual(this.mediaItem, activationParams.mediaItem);
    }

    @NotNull
    public final List<EntitlementUI> getEntitlements() {
        return this.entitlements;
    }

    @NotNull
    public final MediaItemUI getMediaItem() {
        return this.mediaItem;
    }

    public int hashCode() {
        return (this.entitlements.hashCode() * 31) + this.mediaItem.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivationParams(entitlements=" + this.entitlements + ", mediaItem=" + this.mediaItem + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<EntitlementUI> list = this.entitlements;
        dest.writeInt(list.size());
        Iterator<EntitlementUI> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        this.mediaItem.writeToParcel(dest, flags);
    }
}

package com.disney.wdpro.family_and_friends_ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001bB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriendDuplicated;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "managedFriend", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "getViewType", "()I", "describeContents", "i", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "getManagedFriend", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "", "isAddingGuestOnProgress", "Z", "()Z", "setAddingGuestOnProgress", "(Z)V", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UIManagedFriendDuplicated implements Parcelable, g {
    private boolean isAddingGuestOnProgress;

    @NotNull
    private final UIManagedFriend managedFriend;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<UIManagedFriendDuplicated> CREATOR = new Parcelable.Creator<UIManagedFriendDuplicated>() { // from class: com.disney.wdpro.family_and_friends_ui.model.UIManagedFriendDuplicated$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIManagedFriendDuplicated createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UIManagedFriendDuplicated(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIManagedFriendDuplicated[] newArray(int size) {
            return new UIManagedFriendDuplicated[size];
        }
    };

    public UIManagedFriendDuplicated(@NotNull UIManagedFriend uIManagedFriend) {
        Intrinsics.checkNotNullParameter(uIManagedFriend, "managedFriend");
        this.managedFriend = uIManagedFriend;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    public final UIManagedFriend getManagedFriend() {
        return this.managedFriend;
    }

    public int getViewType() {
        return RecyclerViewConstants.DUPLICATED_FRIEND;
    }

    /* JADX INFO: renamed from: isAddingGuestOnProgress, reason: from getter */
    public final boolean getIsAddingGuestOnProgress() {
        return this.isAddingGuestOnProgress;
    }

    public final void setAddingGuestOnProgress(boolean z) {
        this.isAddingGuestOnProgress = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.managedFriend, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UIManagedFriendDuplicated(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(UIManagedFriend.class.getClassLoader());
        Intrinsics.checkNotNull(parcelable);
        this((UIManagedFriend) parcelable);
    }
}

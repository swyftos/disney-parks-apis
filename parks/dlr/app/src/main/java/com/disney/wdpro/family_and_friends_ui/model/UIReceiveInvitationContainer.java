package com.disney.wdpro.family_and_friends_ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0012\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIReceiveInvitationContainer;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIBaseModel;", "isLoggedUserInvitations", "", "invitationFor", "", "receivedInvitations", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "<init>", "(ZLjava/lang/String;Ljava/util/List;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()Z", "getInvitationFor", "()Ljava/lang/String;", "getReceivedInvitations", "()Ljava/util/List;", "writeToParcel", "", "dest", "flags", "", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UIReceiveInvitationContainer implements UIBaseModel {

    @Nullable
    private final String invitationFor;
    private final boolean isLoggedUserInvitations;

    @Nullable
    private final List<UIReceivedInvitation> receivedInvitations;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<UIReceiveInvitationContainer> CREATOR = new Parcelable.Creator<UIReceiveInvitationContainer>() { // from class: com.disney.wdpro.family_and_friends_ui.model.UIReceiveInvitationContainer$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIReceiveInvitationContainer createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UIReceiveInvitationContainer(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIReceiveInvitationContainer[] newArray(int size) {
            return new UIReceiveInvitationContainer[size];
        }
    };

    public /* synthetic */ UIReceiveInvitationContainer(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.UIBaseModel, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    @Nullable
    public final String getInvitationFor() {
        return this.invitationFor;
    }

    @Nullable
    public final List<UIReceivedInvitation> getReceivedInvitations() {
        return this.receivedInvitations;
    }

    /* JADX INFO: renamed from: isLoggedUserInvitations, reason: from getter */
    public final boolean getIsLoggedUserInvitations() {
        return this.isLoggedUserInvitations;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeByte(UIBaseModel.INSTANCE.toByte(this.isLoggedUserInvitations));
        dest.writeString(this.invitationFor);
        dest.writeTypedList(this.receivedInvitations);
    }

    public UIReceiveInvitationContainer(boolean z, @Nullable String str, @Nullable List<UIReceivedInvitation> list) {
        this.isLoggedUserInvitations = z;
        this.invitationFor = str;
        this.receivedInvitations = list;
    }

    private UIReceiveInvitationContainer(Parcel parcel) {
        this(UIBaseModel.INSTANCE.toBoolean(parcel.readByte()), parcel.readString(), parcel.createTypedArrayList(UIReceivedInvitation.CREATOR));
    }
}

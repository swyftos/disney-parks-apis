package com.disney.wdpro.family_and_friends_ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeRecyclerViewType;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstants;
import com.google.common.base.o;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0012\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u000fJ\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0013\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010!H\u0096\u0002J\b\u0010\"\u001a\u00020\u001eH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0016\"\u0004\b\u0018\u0010\u0019¨\u0006$"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeRecyclerViewType;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIBaseModel;", "invitationId", "", "registerFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "managedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "isForLoggedUser", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;Z)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getInvitationId", "()Ljava/lang/String;", "getRegisterFriend", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "getManagedFriend", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "()Z", "isOnProgress", "setOnProgress", "(Z)V", "writeToParcel", "", "dest", "flags", "", "equals", "other", "", "hashCode", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UIReceivedInvitation extends FadeRecyclerViewType implements UIBaseModel {

    @NotNull
    public static final String RECEIVE_INVITATIONS_KEY = "RECEIVE_INVITATIONS_KEY";

    @NotNull
    private final String invitationId;
    private final boolean isForLoggedUser;
    private boolean isOnProgress;

    @Nullable
    private final UIPerson managedFriend;

    @NotNull
    private final UIRegisterFriend registerFriend;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<UIReceivedInvitation> CREATOR = new Parcelable.Creator<UIReceivedInvitation>() { // from class: com.disney.wdpro.family_and_friends_ui.model.UIReceivedInvitation$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIReceivedInvitation createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UIReceivedInvitation(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIReceivedInvitation[] newArray(int size) {
            return new UIReceivedInvitation[size];
        }
    };

    public /* synthetic */ UIReceivedInvitation(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.UIBaseModel, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    public boolean equals(@Nullable Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof UIReceivedInvitation) {
            return Intrinsics.areEqual(this.invitationId, ((UIReceivedInvitation) other).invitationId);
        }
        return false;
    }

    @NotNull
    public final String getInvitationId() {
        return this.invitationId;
    }

    @Nullable
    public final UIPerson getManagedFriend() {
        return this.managedFriend;
    }

    @NotNull
    public final UIRegisterFriend getRegisterFriend() {
        return this.registerFriend;
    }

    public int hashCode() {
        return o.b(new Object[]{this.invitationId});
    }

    /* JADX INFO: renamed from: isForLoggedUser, reason: from getter */
    public final boolean getIsForLoggedUser() {
        return this.isForLoggedUser;
    }

    /* JADX INFO: renamed from: isOnProgress, reason: from getter */
    public final boolean getIsOnProgress() {
        return this.isOnProgress;
    }

    public final void setOnProgress(boolean z) {
        this.isOnProgress = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.invitationId);
        dest.writeParcelable(this.registerFriend, flags);
        dest.writeParcelable(this.managedFriend, flags);
        UIBaseModel.Companion companion = UIBaseModel.INSTANCE;
        dest.writeByte(companion.toByte(this.isForLoggedUser));
        dest.writeByte(companion.toByte(this.isOnProgress));
        dest.writeByte(companion.toByte(getFade()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIReceivedInvitation(@NotNull String str, @NotNull UIRegisterFriend uIRegisterFriend, @Nullable UIPerson uIPerson, boolean z) {
        super(RecyclerViewConstants.RECEIVED_INVITATION_TYPE);
        Intrinsics.checkNotNullParameter(str, "invitationId");
        Intrinsics.checkNotNullParameter(uIRegisterFriend, "registerFriend");
        this.invitationId = str;
        this.registerFriend = uIRegisterFriend;
        this.managedFriend = uIPerson;
        this.isForLoggedUser = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private UIReceivedInvitation(Parcel parcel) {
        String string = parcel.readString();
        Intrinsics.checkNotNull(string);
        Parcelable parcelable = parcel.readParcelable(UIRegisterFriend.class.getClassLoader());
        Intrinsics.checkNotNull(parcelable);
        UIPerson uIPerson = (UIPerson) parcel.readParcelable(UIPerson.class.getClassLoader());
        UIBaseModel.Companion companion = UIBaseModel.INSTANCE;
        this(string, (UIRegisterFriend) parcelable, uIPerson, companion.toBoolean(parcel.readByte()));
        this.isOnProgress = companion.toBoolean(parcel.readByte());
        setFade(companion.toBoolean(parcel.readByte()));
    }
}

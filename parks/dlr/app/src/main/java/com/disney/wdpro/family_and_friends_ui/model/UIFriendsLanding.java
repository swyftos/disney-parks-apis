package com.disney.wdpro.family_and_friends_ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0012\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u000eJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIFriendsLanding;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIBaseModel;", "withPlans", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "withoutPlans", "receivedInvites", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceiveInvitationContainer;", "isSharingFriends", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getWithPlans", "()Ljava/util/List;", "getWithoutPlans", "getReceivedInvites", "()Z", "writeToParcel", "", "dest", "flags", "", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UIFriendsLanding implements UIBaseModel {
    private final boolean isSharingFriends;

    @NotNull
    private final List<UIReceiveInvitationContainer> receivedInvites;

    @NotNull
    private final List<UIPerson> withPlans;

    @NotNull
    private final List<UIPerson> withoutPlans;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<UIFriendsLanding> CREATOR = new Parcelable.Creator<UIFriendsLanding>() { // from class: com.disney.wdpro.family_and_friends_ui.model.UIFriendsLanding$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIFriendsLanding createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UIFriendsLanding(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIFriendsLanding[] newArray(int size) {
            return new UIFriendsLanding[size];
        }
    };

    public /* synthetic */ UIFriendsLanding(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.UIBaseModel, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    @NotNull
    public final List<UIReceiveInvitationContainer> getReceivedInvites() {
        return this.receivedInvites;
    }

    @NotNull
    public final List<UIPerson> getWithPlans() {
        return this.withPlans;
    }

    @NotNull
    public final List<UIPerson> getWithoutPlans() {
        return this.withoutPlans;
    }

    /* JADX INFO: renamed from: isSharingFriends, reason: from getter */
    public final boolean getIsSharingFriends() {
        return this.isSharingFriends;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeList(this.withPlans);
        dest.writeList(this.withoutPlans);
        dest.writeList(this.receivedInvites);
        dest.writeByte(UIBaseModel.INSTANCE.toByte(this.isSharingFriends));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UIFriendsLanding(@NotNull List<? extends UIPerson> list, @NotNull List<? extends UIPerson> list2, @NotNull List<UIReceiveInvitationContainer> list3, boolean z) {
        Intrinsics.checkNotNullParameter(list, "withPlans");
        Intrinsics.checkNotNullParameter(list2, "withoutPlans");
        Intrinsics.checkNotNullParameter(list3, "receivedInvites");
        this.withPlans = list;
        this.withoutPlans = list2;
        this.receivedInvites = list3;
        this.isSharingFriends = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private UIFriendsLanding(Parcel parcel) {
        ArrayList arrayListI = n1.i();
        parcel.readList(arrayListI, UIPerson.class.getClassLoader());
        Intrinsics.checkNotNullExpressionValue(arrayListI, "apply(...)");
        ArrayList arrayListI2 = n1.i();
        parcel.readList(arrayListI2, UIPerson.class.getClassLoader());
        Unit unit = Unit.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(arrayListI2, "apply(...)");
        ArrayList arrayListI3 = n1.i();
        parcel.readList(arrayListI3, UIReceivedInvitation.class.getClassLoader());
        Intrinsics.checkNotNullExpressionValue(arrayListI3, "apply(...)");
        this(arrayListI, arrayListI2, arrayListI3, UIBaseModel.INSTANCE.toBoolean(parcel.readByte()));
    }
}

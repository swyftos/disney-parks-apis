package com.disney.wdpro.family_and_friends_ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstants;
import com.disney.wdpro.friendsservices.model.FriendConnectionStatus;
import com.disney.wdpro.friendsservices.model.GuestIdentifier;
import com.google.common.base.o;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u0000 <2\u00020\u0001:\u0002;<B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0014\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\nJ\u0006\u00102\u001a\u00020(J\u0018\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\u0005H\u0016J\u0013\u00107\u001a\u00020(2\b\u00108\u001a\u0004\u0018\u000109H\u0096\u0002J\b\u0010:\u001a\u00020\u0005H\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010\u0017R\u001c\u0010!\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010\u0017R\u001c\u0010$\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u000e\"\u0004\b&\u0010\u0017R\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u000e\"\u0004\b.\u0010\u0017R\u001a\u0010/\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010)\"\u0004\b0\u0010+R\u0011\u00101\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b1\u0010)¨\u0006="}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "builder", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend$Builder;", "viewType", "", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend$Builder;I)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;I)V", GuestIdentifier.ID_TYPE_XID, "", "getXid", "()Ljava/lang/String;", "age", "getAge", "()I", "setAge", "(I)V", "dateOfBirth", "getDateOfBirth", "setDateOfBirth", "(Ljava/lang/String;)V", "status", "Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "getStatus", "()Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "setStatus", "(Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;)V", "invitationId", "getInvitationId", "setInvitationId", "invitationType", "getInvitationType", "setInvitationType", "invitationDate", "getInvitationDate", "setInvitationDate", "isQrCodeEligible", "", "()Z", "setQrCodeEligible", "(Z)V", "childSwid", "getChildSwid", "setChildSwid", "isSelected", "setSelected", "isInvitationPending", "hasChildSwid", "writeToParcel", "", "dest", "flags", "equals", "other", "", "hashCode", "Builder", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class UIFriend extends UIPerson {
    private int age;

    @Nullable
    private String childSwid;

    @Nullable
    private String dateOfBirth;

    @Nullable
    private String invitationDate;

    @Nullable
    private String invitationId;

    @Nullable
    private String invitationType;
    private boolean isQrCodeEligible;
    private boolean isSelected;

    @NotNull
    private FriendConnectionStatus status;

    @Nullable
    private final String xid;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<UIFriend> CREATOR = new Parcelable.Creator<UIFriend>() { // from class: com.disney.wdpro.family_and_friends_ui.model.UIFriend$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIFriend createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UIFriend(parcel, 0, 2, (DefaultConstructorMarker) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIFriend[] newArray(int size) {
            return new UIFriend[size];
        }
    };

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\rJ\u0010\u00100\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0013J\u0010\u00101\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u0010\u00102\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u0010\u00103\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u0010\u00104\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u000e\u00105\u001a\u00020\u00002\u0006\u0010/\u001a\u00020&J\u0010\u00106\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u0006\u00107\u001a\u000208R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u001bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\u001bR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u000b\"\u0004\b$\u0010\u001bR\u001a\u0010%\u001a\u00020&X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u000b\"\u0004\b-\u0010\u001b¨\u00069"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend$Builder;", "", "personBuilder", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson$Builder;", GuestIdentifier.ID_TYPE_XID, "", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson$Builder;Ljava/lang/String;)V", "getPersonBuilder", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson$Builder;", "getXid", "()Ljava/lang/String;", "age", "", "getAge$family_and_friends_ui_release", "()I", "setAge$family_and_friends_ui_release", "(I)V", "status", "Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "getStatus$family_and_friends_ui_release", "()Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "setStatus$family_and_friends_ui_release", "(Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;)V", "dateOfBirth", "getDateOfBirth$family_and_friends_ui_release", "setDateOfBirth$family_and_friends_ui_release", "(Ljava/lang/String;)V", "invitationId", "getInvitationId$family_and_friends_ui_release", "setInvitationId$family_and_friends_ui_release", "invitationType", "getInvitationType$family_and_friends_ui_release", "setInvitationType$family_and_friends_ui_release", "invitationDate", "getInvitationDate$family_and_friends_ui_release", "setInvitationDate$family_and_friends_ui_release", "qrCodeEligible", "", "getQrCodeEligible$family_and_friends_ui_release", "()Z", "setQrCodeEligible$family_and_friends_ui_release", "(Z)V", "childSwid", "getChildSwid$family_and_friends_ui_release", "setChildSwid$family_and_friends_ui_release", "withAge", "value", "withStatus", "withDateOfBirth", "withInvitationId", "withInvitationType", "withInvitationDate", "withQrCodeEligible", "withChildSwid", "build", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nUIFriend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UIFriend.kt\ncom/disney/wdpro/family_and_friends_ui/model/UIFriend$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
    public static final class Builder {
        private int age;

        @Nullable
        private String childSwid;

        @Nullable
        private String dateOfBirth;

        @Nullable
        private String invitationDate;

        @Nullable
        private String invitationId;

        @Nullable
        private String invitationType;

        @NotNull
        private final UIPerson.Builder personBuilder;
        private boolean qrCodeEligible;

        @Nullable
        private FriendConnectionStatus status;

        @Nullable
        private final String xid;

        public Builder(@NotNull UIPerson.Builder builder, @Nullable String str) {
            Intrinsics.checkNotNullParameter(builder, "personBuilder");
            this.personBuilder = builder;
            this.xid = str;
            this.status = FriendConnectionStatus.NONE;
        }

        @NotNull
        public final UIFriend build() {
            return new UIFriend(this, 0, 2, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: renamed from: getAge$family_and_friends_ui_release, reason: from getter */
        public final int getAge() {
            return this.age;
        }

        @Nullable
        /* JADX INFO: renamed from: getChildSwid$family_and_friends_ui_release, reason: from getter */
        public final String getChildSwid() {
            return this.childSwid;
        }

        @Nullable
        /* JADX INFO: renamed from: getDateOfBirth$family_and_friends_ui_release, reason: from getter */
        public final String getDateOfBirth() {
            return this.dateOfBirth;
        }

        @Nullable
        /* JADX INFO: renamed from: getInvitationDate$family_and_friends_ui_release, reason: from getter */
        public final String getInvitationDate() {
            return this.invitationDate;
        }

        @Nullable
        /* JADX INFO: renamed from: getInvitationId$family_and_friends_ui_release, reason: from getter */
        public final String getInvitationId() {
            return this.invitationId;
        }

        @Nullable
        /* JADX INFO: renamed from: getInvitationType$family_and_friends_ui_release, reason: from getter */
        public final String getInvitationType() {
            return this.invitationType;
        }

        @NotNull
        public final UIPerson.Builder getPersonBuilder() {
            return this.personBuilder;
        }

        /* JADX INFO: renamed from: getQrCodeEligible$family_and_friends_ui_release, reason: from getter */
        public final boolean getQrCodeEligible() {
            return this.qrCodeEligible;
        }

        @Nullable
        /* JADX INFO: renamed from: getStatus$family_and_friends_ui_release, reason: from getter */
        public final FriendConnectionStatus getStatus() {
            return this.status;
        }

        @Nullable
        public final String getXid() {
            return this.xid;
        }

        public final void setAge$family_and_friends_ui_release(int i) {
            this.age = i;
        }

        public final void setChildSwid$family_and_friends_ui_release(@Nullable String str) {
            this.childSwid = str;
        }

        public final void setDateOfBirth$family_and_friends_ui_release(@Nullable String str) {
            this.dateOfBirth = str;
        }

        public final void setInvitationDate$family_and_friends_ui_release(@Nullable String str) {
            this.invitationDate = str;
        }

        public final void setInvitationId$family_and_friends_ui_release(@Nullable String str) {
            this.invitationId = str;
        }

        public final void setInvitationType$family_and_friends_ui_release(@Nullable String str) {
            this.invitationType = str;
        }

        public final void setQrCodeEligible$family_and_friends_ui_release(boolean z) {
            this.qrCodeEligible = z;
        }

        public final void setStatus$family_and_friends_ui_release(@Nullable FriendConnectionStatus friendConnectionStatus) {
            this.status = friendConnectionStatus;
        }

        @NotNull
        public final Builder withAge(int value) {
            this.age = value;
            return this;
        }

        @NotNull
        public final Builder withChildSwid(@Nullable String value) {
            this.childSwid = value;
            return this;
        }

        @NotNull
        public final Builder withDateOfBirth(@Nullable String value) {
            this.dateOfBirth = value;
            return this;
        }

        @NotNull
        public final Builder withInvitationDate(@Nullable String value) {
            this.invitationDate = value;
            return this;
        }

        @NotNull
        public final Builder withInvitationId(@Nullable String value) {
            this.invitationId = value;
            return this;
        }

        @NotNull
        public final Builder withInvitationType(@Nullable String value) {
            this.invitationType = value;
            return this;
        }

        @NotNull
        public final Builder withQrCodeEligible(boolean value) {
            this.qrCodeEligible = value;
            return this;
        }

        @NotNull
        public final Builder withStatus(@Nullable FriendConnectionStatus value) {
            this.status = value;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIFriend(@NotNull Builder builder, int i) {
        super(builder.getPersonBuilder(), i);
        Intrinsics.checkNotNullParameter(builder, "builder");
        FriendConnectionStatus friendConnectionStatus = FriendConnectionStatus.NONE;
        this.status = friendConnectionStatus;
        this.xid = builder.getXid();
        this.age = builder.getAge();
        this.dateOfBirth = builder.getDateOfBirth();
        FriendConnectionStatus status = builder.getStatus();
        this.status = status != null ? status : friendConnectionStatus;
        this.invitationId = builder.getInvitationId();
        this.invitationType = builder.getInvitationType();
        this.invitationDate = builder.getInvitationDate();
        this.isQrCodeEligible = builder.getQrCodeEligible();
        this.childSwid = builder.getChildSwid();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.UIPerson
    public boolean equals(@Nullable Object other) {
        if (this != other) {
            return (other instanceof UIFriend) && Intrinsics.areEqual(this.xid, ((UIFriend) other).xid);
        }
        return true;
    }

    public final int getAge() {
        return this.age;
    }

    @Nullable
    public final String getChildSwid() {
        return this.childSwid;
    }

    @Nullable
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    @Nullable
    public final String getInvitationDate() {
        return this.invitationDate;
    }

    @Nullable
    public final String getInvitationId() {
        return this.invitationId;
    }

    @Nullable
    public final String getInvitationType() {
        return this.invitationType;
    }

    @NotNull
    public final FriendConnectionStatus getStatus() {
        return this.status;
    }

    @Nullable
    public final String getXid() {
        return this.xid;
    }

    public final boolean hasChildSwid() {
        return this.childSwid != null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.UIPerson
    public int hashCode() {
        return o.b(new Object[]{this.xid});
    }

    public final boolean isInvitationPending() {
        return FriendConnectionStatus.INVITATION_PENDING == this.status;
    }

    /* JADX INFO: renamed from: isQrCodeEligible, reason: from getter */
    public final boolean getIsQrCodeEligible() {
        return this.isQrCodeEligible;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setAge(int i) {
        this.age = i;
    }

    public final void setChildSwid(@Nullable String str) {
        this.childSwid = str;
    }

    public final void setDateOfBirth(@Nullable String str) {
        this.dateOfBirth = str;
    }

    public final void setInvitationDate(@Nullable String str) {
        this.invitationDate = str;
    }

    public final void setInvitationId(@Nullable String str) {
        this.invitationId = str;
    }

    public final void setInvitationType(@Nullable String str) {
        this.invitationType = str;
    }

    public final void setQrCodeEligible(boolean z) {
        this.isQrCodeEligible = z;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setStatus(@NotNull FriendConnectionStatus friendConnectionStatus) {
        Intrinsics.checkNotNullParameter(friendConnectionStatus, "<set-?>");
        this.status = friendConnectionStatus;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.UIPerson, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, flags);
        dest.writeString(this.xid);
        dest.writeInt(this.age);
        dest.writeString(this.dateOfBirth);
        dest.writeSerializable(this.status);
        dest.writeString(this.invitationId);
        dest.writeString(this.invitationType);
        dest.writeString(this.invitationDate);
        UIBaseModel.Companion companion = UIBaseModel.INSTANCE;
        dest.writeByte(companion.toByte(this.isQrCodeEligible));
        dest.writeString(this.childSwid);
        dest.writeByte(companion.toByte(this.isSelected));
    }

    public /* synthetic */ UIFriend(Builder builder, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder, (i2 & 2) != 0 ? RecyclerViewConstants.FRIEND : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected UIFriend(@NotNull Parcel parcel, int i) {
        super(parcel, i);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.status = FriendConnectionStatus.NONE;
        this.xid = parcel.readString();
        this.age = parcel.readInt();
        this.dateOfBirth = parcel.readString();
        Serializable serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.friendsservices.model.FriendConnectionStatus");
        this.status = (FriendConnectionStatus) serializable;
        this.invitationId = parcel.readString();
        this.invitationType = parcel.readString();
        this.invitationDate = parcel.readString();
        UIBaseModel.Companion companion = UIBaseModel.INSTANCE;
        this.isQrCodeEligible = companion.toBoolean(parcel.readByte());
        this.childSwid = parcel.readString();
        this.isSelected = companion.toBoolean(parcel.readByte());
    }

    public /* synthetic */ UIFriend(Parcel parcel, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel, (i2 & 2) != 0 ? RecyclerViewConstants.FRIEND : i);
    }
}

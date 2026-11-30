package com.disney.wdpro.family_and_friends_ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstants;
import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0012\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\nJ\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0005H\u0016J\u0006\u0010!\u001a\u00020\u0000R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000e\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0012R\u001a\u0010\u001b\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0015\"\u0004\b\u001c\u0010\u0017¨\u0006$"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "builder", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend$Builder;", "viewType", "", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend$Builder;I)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;I)V", DeepLinkFamilyAndFriends.GUID, "", "getGuid", "()Ljava/lang/String;", "managedBy", "getManagedBy", "setManagedBy", "(Ljava/lang/String;)V", "isManagedByMe", "", "()Z", "setManagedByMe", "(Z)V", Scopes.EMAIL, "getEmail", "setEmail", "isAdult", "setAdult", "writeToParcel", "", "dest", "flags", "clone", "Builder", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UIManagedFriend extends UIFriend {

    @NotNull
    public static final String MANAGED_BY_YOU_FRIEND_STATE = "YOU";

    @Nullable
    private String email;

    @Nullable
    private final String guid;
    private boolean isAdult;
    private boolean isManagedByMe;

    @Nullable
    private String managedBy;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<UIManagedFriend> CREATOR = new Parcelable.Creator<UIManagedFriend>() { // from class: com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIManagedFriend createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UIManagedFriend(parcel, 0, 2, (DefaultConstructorMarker) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIManagedFriend[] newArray(int size) {
            return new UIManagedFriend[size];
        }
    };

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\rJ\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J\u000e\u0010 \u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\rJ\u0006\u0010!\u001a\u00020\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000b\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011¨\u0006#"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend$Builder;", "", "friendBuilder", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend$Builder;", DeepLinkFamilyAndFriends.GUID, "", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend$Builder;Ljava/lang/String;)V", "getFriendBuilder", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend$Builder;", "getGuid", "()Ljava/lang/String;", "managedByMe", "", "getManagedByMe$family_and_friends_ui_release", "()Z", "setManagedByMe$family_and_friends_ui_release", "(Z)V", "managedBy", "getManagedBy$family_and_friends_ui_release", "setManagedBy$family_and_friends_ui_release", "(Ljava/lang/String;)V", Scopes.EMAIL, "getEmail$family_and_friends_ui_release", "setEmail$family_and_friends_ui_release", AnalyticsConstants.SCREEN_VARIANT_ADULT, "getAdult$family_and_friends_ui_release", "setAdult$family_and_friends_ui_release", "withManagedByMe", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "withManagedBy", "withEmail", "withAdult", "build", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nUIManagedFriend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UIManagedFriend.kt\ncom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
    public static final class Builder {
        private boolean adult;

        @Nullable
        private String email;

        @NotNull
        private final UIFriend.Builder friendBuilder;

        @Nullable
        private final String guid;

        @Nullable
        private String managedBy;
        private boolean managedByMe;

        public Builder(@NotNull UIFriend.Builder builder, @Nullable String str) {
            Intrinsics.checkNotNullParameter(builder, "friendBuilder");
            this.friendBuilder = builder;
            this.guid = str;
        }

        @NotNull
        public final UIManagedFriend build() {
            return new UIManagedFriend(this, 0, 2, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: renamed from: getAdult$family_and_friends_ui_release, reason: from getter */
        public final boolean getAdult() {
            return this.adult;
        }

        @Nullable
        /* JADX INFO: renamed from: getEmail$family_and_friends_ui_release, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        @NotNull
        public final UIFriend.Builder getFriendBuilder() {
            return this.friendBuilder;
        }

        @Nullable
        public final String getGuid() {
            return this.guid;
        }

        @Nullable
        /* JADX INFO: renamed from: getManagedBy$family_and_friends_ui_release, reason: from getter */
        public final String getManagedBy() {
            return this.managedBy;
        }

        /* JADX INFO: renamed from: getManagedByMe$family_and_friends_ui_release, reason: from getter */
        public final boolean getManagedByMe() {
            return this.managedByMe;
        }

        public final void setAdult$family_and_friends_ui_release(boolean z) {
            this.adult = z;
        }

        public final void setEmail$family_and_friends_ui_release(@Nullable String str) {
            this.email = str;
        }

        public final void setManagedBy$family_and_friends_ui_release(@Nullable String str) {
            this.managedBy = str;
        }

        public final void setManagedByMe$family_and_friends_ui_release(boolean z) {
            this.managedByMe = z;
        }

        @NotNull
        public final Builder withAdult(boolean value) {
            this.adult = value;
            return this;
        }

        @NotNull
        public final Builder withEmail(@Nullable String value) {
            this.email = value;
            return this;
        }

        @NotNull
        public final Builder withManagedBy(@Nullable String value) {
            this.managedBy = value;
            return this;
        }

        @NotNull
        public final Builder withManagedByMe(boolean value) {
            this.managedByMe = value;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIManagedFriend(@NotNull Builder builder, int i) {
        super(builder.getFriendBuilder(), i);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.guid = builder.getGuid();
        this.managedBy = builder.getManagedBy();
        this.isManagedByMe = builder.getManagedByMe();
        this.email = builder.getEmail();
        this.isAdult = builder.getAdult();
    }

    @NotNull
    public final UIManagedFriend clone() {
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        try {
            writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            UIManagedFriend uIManagedFriendCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
            Intrinsics.checkNotNullExpressionValue(uIManagedFriendCreateFromParcel, "createFromParcel(...)");
            return uIManagedFriendCreateFromParcel;
        } finally {
            parcelObtain.recycle();
        }
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getGuid() {
        return this.guid;
    }

    @Nullable
    public final String getManagedBy() {
        return this.managedBy;
    }

    /* JADX INFO: renamed from: isAdult, reason: from getter */
    public final boolean getIsAdult() {
        return this.isAdult;
    }

    /* JADX INFO: renamed from: isManagedByMe, reason: from getter */
    public final boolean getIsManagedByMe() {
        return this.isManagedByMe;
    }

    public final void setAdult(boolean z) {
        this.isAdult = z;
    }

    public final void setEmail(@Nullable String str) {
        this.email = str;
    }

    public final void setManagedBy(@Nullable String str) {
        this.managedBy = str;
    }

    public final void setManagedByMe(boolean z) {
        this.isManagedByMe = z;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.UIFriend, com.disney.wdpro.family_and_friends_ui.model.UIPerson, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, flags);
        dest.writeString(this.guid);
        dest.writeString(this.managedBy);
        UIBaseModel.Companion companion = UIBaseModel.INSTANCE;
        dest.writeByte(companion.toByte(this.isManagedByMe));
        dest.writeString(this.email);
        dest.writeByte(companion.toByte(this.isAdult));
    }

    public /* synthetic */ UIManagedFriend(Builder builder, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder, (i2 & 2) != 0 ? RecyclerViewConstants.MANAGE_FRIEND : i);
    }

    private UIManagedFriend(Parcel parcel, int i) {
        super(parcel, i);
        this.guid = parcel.readString();
        this.managedBy = parcel.readString();
        UIBaseModel.Companion companion = UIBaseModel.INSTANCE;
        this.isManagedByMe = companion.toBoolean(parcel.readByte());
        this.email = parcel.readString();
        this.isAdult = companion.toBoolean(parcel.readByte());
    }

    /* synthetic */ UIManagedFriend(Parcel parcel, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel, (i2 & 2) != 0 ? RecyclerViewConstants.MANAGE_FRIEND : i);
    }
}

package com.disney.wdpro.family_and_friends_ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeRecyclerViewType;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstants;
import com.google.common.base.o;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u0000 42\u00020\u00012\u00020\u0002:\u000234B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0014\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\u000bJ\u0018\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u0006H\u0016J\u0013\u0010/\u001a\u00020%2\b\u00100\u001a\u0004\u0018\u000101H\u0096\u0002J\b\u00102\u001a\u00020\u0006H\u0016R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001c\u0010!\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011R\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010&\"\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b*\u0010\u000f¨\u00065"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeRecyclerViewType;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIBaseModel;", "builder", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson$Builder;", "viewType", "", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson$Builder;I)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;I)V", "firstName", "", "getFirstName", "()Ljava/lang/String;", "setFirstName", "(Ljava/lang/String;)V", "lastName", "getLastName", "setLastName", AlertDialogFragment.TITLE, "getTitle", "setTitle", "middleName", "getMiddleName", "setMiddleName", "suffix", "getSuffix", "setSuffix", "avatarURL", "getAvatarURL", "setAvatarURL", "avatarId", "getAvatarId", "setAvatarId", "isLoggedUser", "", "()Z", "setLoggedUser", "(Z)V", "fullName", "getFullName", "writeToParcel", "", "dest", "flags", "equals", "other", "", "hashCode", "Builder", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class UIPerson extends FadeRecyclerViewType implements UIBaseModel {

    @NotNull
    public static final String FRIENDS_WITHOUT_PLANS_KEY = "FRIENDS_WITHOUT_PLANS_KEY";

    @NotNull
    public static final String FRIENDS_WITH_PLANS_KEY = "FRIENDS_WITH_PLANS_KEY";

    @Nullable
    private String avatarId;

    @Nullable
    private String avatarURL;

    @NotNull
    private String firstName;
    private boolean isLoggedUser;

    @NotNull
    private String lastName;

    @Nullable
    private String middleName;

    @Nullable
    private String suffix;

    @Nullable
    private String title;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<UIPerson> CREATOR = new Parcelable.Creator<UIPerson>() { // from class: com.disney.wdpro.family_and_friends_ui.model.UIPerson$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIPerson createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UIPerson(parcel, 0, 2, (DefaultConstructorMarker) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UIPerson[] newArray(int size) {
            return new UIPerson[size];
        }
    };

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003J\u0010\u0010 \u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003J\u0010\u0010!\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\"\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003J\u0010\u0010#\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003J\u0006\u0010$\u001a\u00020%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u0017\u0010\u0011R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u0011R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u0011¨\u0006&"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson$Builder;", "", "firstName", "", "lastName", "loggedUser", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getFirstName", "()Ljava/lang/String;", "getLastName", "getLoggedUser", "()Z", AlertDialogFragment.TITLE, "getTitle$family_and_friends_ui_release", "setTitle$family_and_friends_ui_release", "(Ljava/lang/String;)V", "middleName", "getMiddleName$family_and_friends_ui_release", "setMiddleName$family_and_friends_ui_release", "suffix", "getSuffix$family_and_friends_ui_release", "setSuffix$family_and_friends_ui_release", "avatarURL", "getAvatarURL$family_and_friends_ui_release", "setAvatarURL$family_and_friends_ui_release", "avatarId", "getAvatarId$family_and_friends_ui_release", "setAvatarId$family_and_friends_ui_release", "withTitle", "value", "withMiddleName", "withSuffix", "withAvatarURL", "withAvatarId", "build", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nUIPerson.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UIPerson.kt\ncom/disney/wdpro/family_and_friends_ui/model/UIPerson$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
    public static final class Builder {

        @Nullable
        private String avatarId;

        @Nullable
        private String avatarURL;

        @NotNull
        private final String firstName;

        @NotNull
        private final String lastName;
        private final boolean loggedUser;

        @Nullable
        private String middleName;

        @Nullable
        private String suffix;

        @Nullable
        private String title;

        public Builder(@NotNull String str, @NotNull String str2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "firstName");
            Intrinsics.checkNotNullParameter(str2, "lastName");
            this.firstName = str;
            this.lastName = str2;
            this.loggedUser = z;
        }

        @NotNull
        public final UIPerson build() {
            return new UIPerson(this, 0, 2, (DefaultConstructorMarker) null);
        }

        @Nullable
        /* JADX INFO: renamed from: getAvatarId$family_and_friends_ui_release, reason: from getter */
        public final String getAvatarId() {
            return this.avatarId;
        }

        @Nullable
        /* JADX INFO: renamed from: getAvatarURL$family_and_friends_ui_release, reason: from getter */
        public final String getAvatarURL() {
            return this.avatarURL;
        }

        @NotNull
        public final String getFirstName() {
            return this.firstName;
        }

        @NotNull
        public final String getLastName() {
            return this.lastName;
        }

        public final boolean getLoggedUser() {
            return this.loggedUser;
        }

        @Nullable
        /* JADX INFO: renamed from: getMiddleName$family_and_friends_ui_release, reason: from getter */
        public final String getMiddleName() {
            return this.middleName;
        }

        @Nullable
        /* JADX INFO: renamed from: getSuffix$family_and_friends_ui_release, reason: from getter */
        public final String getSuffix() {
            return this.suffix;
        }

        @Nullable
        /* JADX INFO: renamed from: getTitle$family_and_friends_ui_release, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final void setAvatarId$family_and_friends_ui_release(@Nullable String str) {
            this.avatarId = str;
        }

        public final void setAvatarURL$family_and_friends_ui_release(@Nullable String str) {
            this.avatarURL = str;
        }

        public final void setMiddleName$family_and_friends_ui_release(@Nullable String str) {
            this.middleName = str;
        }

        public final void setSuffix$family_and_friends_ui_release(@Nullable String str) {
            this.suffix = str;
        }

        public final void setTitle$family_and_friends_ui_release(@Nullable String str) {
            this.title = str;
        }

        @NotNull
        public final Builder withAvatarId(@Nullable String value) {
            this.avatarId = value;
            return this;
        }

        @NotNull
        public final Builder withAvatarURL(@Nullable String value) {
            this.avatarURL = value;
            return this;
        }

        @NotNull
        public final Builder withMiddleName(@Nullable String value) {
            this.middleName = value;
            return this;
        }

        @NotNull
        public final Builder withSuffix(@Nullable String value) {
            this.suffix = value;
            return this;
        }

        @NotNull
        public final Builder withTitle(@Nullable String value) {
            this.title = value;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIPerson(@NotNull Builder builder, int i) {
        super(i);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.firstName = builder.getFirstName();
        this.lastName = builder.getLastName();
        this.title = builder.getTitle();
        this.middleName = builder.getMiddleName();
        this.suffix = builder.getSuffix();
        this.avatarURL = builder.getAvatarURL();
        this.avatarId = builder.getAvatarId();
        this.isLoggedUser = builder.getLoggedUser();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.UIBaseModel, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof UIPerson))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIPerson");
            UIPerson uIPerson = (UIPerson) other;
            if (this.isLoggedUser == uIPerson.isLoggedUser && Intrinsics.areEqual(this.firstName, uIPerson.firstName) && Intrinsics.areEqual(this.lastName, uIPerson.lastName) && Intrinsics.areEqual(this.title, uIPerson.title) && Intrinsics.areEqual(this.middleName, uIPerson.middleName) && Intrinsics.areEqual(this.suffix, uIPerson.suffix)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final String getAvatarId() {
        return this.avatarId;
    }

    @Nullable
    public final String getAvatarURL() {
        return this.avatarURL;
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getFullName() {
        return FriendUtils.getUserFullName(this.title, this.firstName, this.middleName, this.lastName, this.suffix);
    }

    @NotNull
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getMiddleName() {
        return this.middleName;
    }

    @Nullable
    public final String getSuffix() {
        return this.suffix;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return o.b(new Object[]{this.firstName, this.lastName, this.title, this.middleName, this.suffix, this.avatarURL, this.avatarId, Boolean.valueOf(this.isLoggedUser)});
    }

    /* JADX INFO: renamed from: isLoggedUser, reason: from getter */
    public final boolean getIsLoggedUser() {
        return this.isLoggedUser;
    }

    public final void setAvatarId(@Nullable String str) {
        this.avatarId = str;
    }

    public final void setAvatarURL(@Nullable String str) {
        this.avatarURL = str;
    }

    public final void setFirstName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstName = str;
    }

    public final void setLastName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastName = str;
    }

    public final void setLoggedUser(boolean z) {
        this.isLoggedUser = z;
    }

    public final void setMiddleName(@Nullable String str) {
        this.middleName = str;
    }

    public final void setSuffix(@Nullable String str) {
        this.suffix = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.firstName);
        dest.writeString(this.lastName);
        dest.writeString(this.title);
        dest.writeString(this.middleName);
        dest.writeString(this.suffix);
        dest.writeString(this.avatarURL);
        dest.writeString(this.avatarId);
        UIBaseModel.Companion companion = UIBaseModel.INSTANCE;
        dest.writeByte(companion.toByte(this.isLoggedUser));
        dest.writeByte(companion.toByte(getFade()));
    }

    public /* synthetic */ UIPerson(Builder builder, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder, (i2 & 2) != 0 ? RecyclerViewConstants.PERSON : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected UIPerson(@NotNull Parcel parcel, int i) {
        super(i);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        Intrinsics.checkNotNull(string);
        this.firstName = string;
        String string2 = parcel.readString();
        Intrinsics.checkNotNull(string2);
        this.lastName = string2;
        this.title = parcel.readString();
        this.middleName = parcel.readString();
        this.suffix = parcel.readString();
        this.avatarURL = parcel.readString();
        this.avatarId = parcel.readString();
        UIBaseModel.Companion companion = UIBaseModel.INSTANCE;
        this.isLoggedUser = companion.toBoolean(parcel.readByte());
        setFade(companion.toBoolean(parcel.readByte()));
    }

    public /* synthetic */ UIPerson(Parcel parcel, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel, (i2 & 2) != 0 ? RecyclerViewConstants.PERSON : i);
    }
}

package com.disney.wdpro.service.model.fnf;

import com.disney.wdpro.service.business.APIConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0005\f\r\u000e\u000f\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/FriendCreationReqBody;", "Ljava/io/Serializable;", "friend", "Lcom/disney/wdpro/service/model/fnf/Friend;", "<init>", "(Lcom/disney/wdpro/service/model/fnf/Friend;)V", "profile", "Lcom/disney/wdpro/service/model/fnf/FriendCreationReqBody$LocalProfile;", "preferences", "Lcom/disney/wdpro/service/model/fnf/FriendCreationReqBody$Preferences;", "friendsAndFamily", "Lcom/disney/wdpro/service/model/fnf/FriendCreationReqBody$FriendsAndFamily;", "FriendsAndFamily", "LocalProfile", "GroupClassification", "AccessClassification", "Preferences", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FriendCreationReqBody implements Serializable {

    @NotNull
    private final FriendsAndFamily friendsAndFamily;

    @Nullable
    private final Preferences preferences;

    @NotNull
    private final LocalProfile profile;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/FriendCreationReqBody$AccessClassification;", "Ljava/io/Serializable;", APIConstants.JsonKeys.NAME, "Lcom/disney/wdpro/service/model/fnf/AccessClassificationType;", "<init>", "(Lcom/disney/wdpro/service/model/fnf/AccessClassificationType;)V", "getName", "()Lcom/disney/wdpro/service/model/fnf/AccessClassificationType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class AccessClassification implements Serializable {

        @Nullable
        private final AccessClassificationType name;

        public AccessClassification(@Nullable AccessClassificationType accessClassificationType) {
            this.name = accessClassificationType;
        }

        public static /* synthetic */ AccessClassification copy$default(AccessClassification accessClassification, AccessClassificationType accessClassificationType, int i, Object obj) {
            if ((i & 1) != 0) {
                accessClassificationType = accessClassification.name;
            }
            return accessClassification.copy(accessClassificationType);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AccessClassificationType getName() {
            return this.name;
        }

        @NotNull
        public final AccessClassification copy(@Nullable AccessClassificationType name) {
            return new AccessClassification(name);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AccessClassification) && this.name == ((AccessClassification) other).name;
        }

        @Nullable
        public final AccessClassificationType getName() {
            return this.name;
        }

        public int hashCode() {
            AccessClassificationType accessClassificationType = this.name;
            if (accessClassificationType == null) {
                return 0;
            }
            return accessClassificationType.hashCode();
        }

        @NotNull
        public String toString() {
            return "AccessClassification(name=" + this.name + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/FriendCreationReqBody$FriendsAndFamily;", "Ljava/io/Serializable;", "groupClassificationType", "Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;", "accessClassificationType", "Lcom/disney/wdpro/service/model/fnf/AccessClassificationType;", "<init>", "(Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;Lcom/disney/wdpro/service/model/fnf/AccessClassificationType;)V", "groupClassification", "Lcom/disney/wdpro/service/model/fnf/FriendCreationReqBody$GroupClassification;", "getGroupClassification", "()Lcom/disney/wdpro/service/model/fnf/FriendCreationReqBody$GroupClassification;", "accessClassification", "Lcom/disney/wdpro/service/model/fnf/FriendCreationReqBody$AccessClassification;", "getAccessClassification", "()Lcom/disney/wdpro/service/model/fnf/FriendCreationReqBody$AccessClassification;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class FriendsAndFamily implements Serializable {

        @NotNull
        private final AccessClassification accessClassification;

        @NotNull
        private final GroupClassification groupClassification;

        public FriendsAndFamily(@Nullable GroupClassificationType groupClassificationType, @Nullable AccessClassificationType accessClassificationType) {
            this.groupClassification = new GroupClassification(groupClassificationType);
            this.accessClassification = new AccessClassification(accessClassificationType);
        }

        @NotNull
        public final AccessClassification getAccessClassification() {
            return this.accessClassification;
        }

        @NotNull
        public final GroupClassification getGroupClassification() {
            return this.groupClassification;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/FriendCreationReqBody$GroupClassification;", "Ljava/io/Serializable;", APIConstants.JsonKeys.NAME, "Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;", "<init>", "(Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;)V", "getName", "()Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class GroupClassification implements Serializable {

        @Nullable
        private final GroupClassificationType name;

        public GroupClassification(@Nullable GroupClassificationType groupClassificationType) {
            this.name = groupClassificationType;
        }

        public static /* synthetic */ GroupClassification copy$default(GroupClassification groupClassification, GroupClassificationType groupClassificationType, int i, Object obj) {
            if ((i & 1) != 0) {
                groupClassificationType = groupClassification.name;
            }
            return groupClassification.copy(groupClassificationType);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GroupClassificationType getName() {
            return this.name;
        }

        @NotNull
        public final GroupClassification copy(@Nullable GroupClassificationType name) {
            return new GroupClassification(name);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GroupClassification) && this.name == ((GroupClassification) other).name;
        }

        @Nullable
        public final GroupClassificationType getName() {
            return this.name;
        }

        public int hashCode() {
            GroupClassificationType groupClassificationType = this.name;
            if (groupClassificationType == null) {
                return 0;
            }
            return groupClassificationType.hashCode();
        }

        @NotNull
        public String toString() {
            return "GroupClassification(name=" + this.name + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/FriendCreationReqBody$LocalProfile;", "Ljava/io/Serializable;", APIConstants.JsonKeys.NAME, "Lcom/disney/wdpro/service/model/fnf/PersonName;", "dateOfBirth", "", "<init>", "(Lcom/disney/wdpro/service/model/fnf/PersonName;Ljava/lang/String;)V", "getName", "()Lcom/disney/wdpro/service/model/fnf/PersonName;", "getDateOfBirth", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class LocalProfile implements Serializable {

        @Nullable
        private final String dateOfBirth;

        @NotNull
        private final PersonName name;

        public LocalProfile(@NotNull PersonName personName, @Nullable String str) {
            Intrinsics.checkNotNullParameter(personName, APIConstants.JsonKeys.NAME);
            this.name = personName;
            this.dateOfBirth = str;
        }

        public static /* synthetic */ LocalProfile copy$default(LocalProfile localProfile, PersonName personName, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                personName = localProfile.name;
            }
            if ((i & 2) != 0) {
                str = localProfile.dateOfBirth;
            }
            return localProfile.copy(personName, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PersonName getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDateOfBirth() {
            return this.dateOfBirth;
        }

        @NotNull
        public final LocalProfile copy(@NotNull PersonName name, @Nullable String dateOfBirth) {
            Intrinsics.checkNotNullParameter(name, APIConstants.JsonKeys.NAME);
            return new LocalProfile(name, dateOfBirth);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocalProfile)) {
                return false;
            }
            LocalProfile localProfile = (LocalProfile) other;
            return Intrinsics.areEqual(this.name, localProfile.name) && Intrinsics.areEqual(this.dateOfBirth, localProfile.dateOfBirth);
        }

        @Nullable
        public final String getDateOfBirth() {
            return this.dateOfBirth;
        }

        @NotNull
        public final PersonName getName() {
            return this.name;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            String str = this.dateOfBirth;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "LocalProfile(name=" + this.name + ", dateOfBirth=" + this.dateOfBirth + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/FriendCreationReqBody$Preferences;", "Ljava/io/Serializable;", "avatarIdentifier", "", "favoriteCharacterIdentifier", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAvatarIdentifier", "()Ljava/lang/String;", "getFavoriteCharacterIdentifier", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Preferences implements Serializable {

        @NotNull
        private final String avatarIdentifier;

        @Nullable
        private final String favoriteCharacterIdentifier;

        public Preferences(@NotNull String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(str, "avatarIdentifier");
            this.avatarIdentifier = str;
            this.favoriteCharacterIdentifier = str2;
        }

        public static /* synthetic */ Preferences copy$default(Preferences preferences, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = preferences.avatarIdentifier;
            }
            if ((i & 2) != 0) {
                str2 = preferences.favoriteCharacterIdentifier;
            }
            return preferences.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAvatarIdentifier() {
            return this.avatarIdentifier;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFavoriteCharacterIdentifier() {
            return this.favoriteCharacterIdentifier;
        }

        @NotNull
        public final Preferences copy(@NotNull String avatarIdentifier, @Nullable String favoriteCharacterIdentifier) {
            Intrinsics.checkNotNullParameter(avatarIdentifier, "avatarIdentifier");
            return new Preferences(avatarIdentifier, favoriteCharacterIdentifier);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Preferences)) {
                return false;
            }
            Preferences preferences = (Preferences) other;
            return Intrinsics.areEqual(this.avatarIdentifier, preferences.avatarIdentifier) && Intrinsics.areEqual(this.favoriteCharacterIdentifier, preferences.favoriteCharacterIdentifier);
        }

        @NotNull
        public final String getAvatarIdentifier() {
            return this.avatarIdentifier;
        }

        @Nullable
        public final String getFavoriteCharacterIdentifier() {
            return this.favoriteCharacterIdentifier;
        }

        public int hashCode() {
            int iHashCode = this.avatarIdentifier.hashCode() * 31;
            String str = this.favoriteCharacterIdentifier;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Preferences(avatarIdentifier=" + this.avatarIdentifier + ", favoriteCharacterIdentifier=" + this.favoriteCharacterIdentifier + ")";
        }
    }

    public FriendCreationReqBody(@NotNull Friend friend) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        this.profile = new LocalProfile(new PersonName(friend), friend.getDateOfBirth());
        Friend.WdproAvatar wdproAvatar = friend.getWdproAvatar();
        this.preferences = wdproAvatar != null ? new Preferences(wdproAvatar.getId(), null) : null;
        this.friendsAndFamily = new FriendsAndFamily(friend.getGroupClassification(), friend.getAccessClassification());
    }
}

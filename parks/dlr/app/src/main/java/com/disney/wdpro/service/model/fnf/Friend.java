package com.disney.wdpro.service.model.fnf;

import com.disney.wdpro.service.model.Gender;
import com.disney.wdpro.service.model.GuestIdentifier;
import com.disney.wdpro.service.model.GuestType;
import com.disney.wdpro.service.utils.Constants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\b\u0018\u0000 62\u00020\u00012\u00020\u0002:\u0003456B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u00128F¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010&\u001a\u0004\u0018\u00010'¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010*\u001a\u0004\u0018\u00010+¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001d\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0/8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u0013\u00102\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b3\u0010\u000e¨\u00067"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/Friend;", "Lcom/disney/wdpro/service/model/fnf/PersonName;", "Ljava/io/Serializable;", "builder", "Lcom/disney/wdpro/service/model/fnf/Friend$Builder;", "<init>", "(Lcom/disney/wdpro/service/model/fnf/Friend$Builder;)V", "gender", "Lcom/disney/wdpro/service/model/Gender;", "getGender", "()Lcom/disney/wdpro/service/model/Gender;", Constants.AGE, "", "getAge", "()Ljava/lang/String;", "dateOfBirth", "getDateOfBirth", "guestType", "Lcom/disney/wdpro/service/model/GuestType;", "getGuestType", "()Lcom/disney/wdpro/service/model/GuestType;", "guestIdentifiers", "", "Lcom/disney/wdpro/service/model/GuestIdentifier;", "getGuestIdentifiers", "()Ljava/util/List;", "accessClassification", "Lcom/disney/wdpro/service/model/fnf/AccessClassificationType;", "getAccessClassification", "()Lcom/disney/wdpro/service/model/fnf/AccessClassificationType;", "groupClassification", "Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;", "getGroupClassification", "()Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;", "parentGuestProfile", "Lcom/disney/wdpro/service/model/fnf/FnFProfile;", "getParentGuestProfile", "()Lcom/disney/wdpro/service/model/fnf/FnFProfile;", Friend.AVATAR, "Lcom/disney/wdpro/service/model/fnf/Friend$WdproAvatar;", "getWdproAvatar", "()Lcom/disney/wdpro/service/model/fnf/Friend$WdproAvatar;", "links", "Lcom/disney/wdpro/service/model/fnf/Links;", "getLinks", "()Lcom/disney/wdpro/service/model/fnf/Links;", "allAvatarLinks", "", "getAllAvatarLinks", "()Ljava/util/Map;", "friendAvatarLink", "getFriendAvatarLink", "Builder", "WdproAvatar", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Friend extends PersonName implements Serializable {

    @NotNull
    private static final String AVATAR = "wdproAvatar";

    @NotNull
    private static final String HREF = "href";
    private static final long serialVersionUID = 1;

    @SerializedName("accessClassificationCode")
    @Nullable
    private final AccessClassificationType accessClassification;

    @Nullable
    private final String age;

    @Nullable
    private final String dateOfBirth;

    @Nullable
    private final Gender gender;

    @SerializedName("groupClassificationCode")
    @Nullable
    private final GroupClassificationType groupClassification;

    @Nullable
    private final List<GuestIdentifier> guestIdentifiers;

    @Nullable
    private final GuestType guestType;

    @Nullable
    private final Links links;

    @Nullable
    private final FnFProfile parentGuestProfile;

    @Nullable
    private final WdproAvatar wdproAvatar;

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010>\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010?\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010@\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010A\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0016\u0010B\u001a\u00020\u00002\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aJ\u0010\u0010C\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010!J\u0010\u0010D\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010'J\u0010\u0010E\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010-J\u0010\u0010F\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u000103J\u000e\u0010G\u001a\u00020\u00002\u0006\u0010H\u001a\u00020\u0005J\u0010\u0010I\u001a\u00020\u00002\b\u00108\u001a\u0004\u0018\u000109R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00102\u001a\u0004\u0018\u000103X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u00108\u001a\u0004\u0018\u000109X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006J"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/Friend$Builder;", "Lcom/disney/wdpro/service/model/fnf/PersonName$Builder;", "<init>", "()V", Constants.AGE, "", "getAge$profile_services_release", "()Ljava/lang/String;", "setAge$profile_services_release", "(Ljava/lang/String;)V", "dateOfBirth", "getDateOfBirth$profile_services_release", "setDateOfBirth$profile_services_release", "gender", "Lcom/disney/wdpro/service/model/Gender;", "getGender$profile_services_release", "()Lcom/disney/wdpro/service/model/Gender;", "setGender$profile_services_release", "(Lcom/disney/wdpro/service/model/Gender;)V", "guestType", "Lcom/disney/wdpro/service/model/GuestType;", "getGuestType$profile_services_release", "()Lcom/disney/wdpro/service/model/GuestType;", "setGuestType$profile_services_release", "(Lcom/disney/wdpro/service/model/GuestType;)V", "guestIdentifiers", "", "Lcom/disney/wdpro/service/model/GuestIdentifier;", "getGuestIdentifiers$profile_services_release", "()Ljava/util/List;", "setGuestIdentifiers$profile_services_release", "(Ljava/util/List;)V", "accessClassification", "Lcom/disney/wdpro/service/model/fnf/AccessClassificationType;", "getAccessClassification$profile_services_release", "()Lcom/disney/wdpro/service/model/fnf/AccessClassificationType;", "setAccessClassification$profile_services_release", "(Lcom/disney/wdpro/service/model/fnf/AccessClassificationType;)V", "groupClassification", "Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;", "getGroupClassification$profile_services_release", "()Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;", "setGroupClassification$profile_services_release", "(Lcom/disney/wdpro/service/model/fnf/GroupClassificationType;)V", "parentGuestProfile", "Lcom/disney/wdpro/service/model/fnf/FnFProfile;", "getParentGuestProfile$profile_services_release", "()Lcom/disney/wdpro/service/model/fnf/FnFProfile;", "setParentGuestProfile$profile_services_release", "(Lcom/disney/wdpro/service/model/fnf/FnFProfile;)V", "links", "Lcom/disney/wdpro/service/model/fnf/Links;", "getLinks$profile_services_release", "()Lcom/disney/wdpro/service/model/fnf/Links;", "setLinks$profile_services_release", "(Lcom/disney/wdpro/service/model/fnf/Links;)V", Friend.AVATAR, "Lcom/disney/wdpro/service/model/fnf/Friend$WdproAvatar;", "getWdproAvatar$profile_services_release", "()Lcom/disney/wdpro/service/model/fnf/Friend$WdproAvatar;", "setWdproAvatar$profile_services_release", "(Lcom/disney/wdpro/service/model/fnf/Friend$WdproAvatar;)V", "setAge", "setDateOfBirth", "setGender", "setGuestType", "setGuestIdentifiers", "setAccessClassification", "setGroupClassification", "setParentGuestProfile", "setLinks", "addOrReplaceAvatarLink", "avatarUrl", "setWdProAvatar", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder extends PersonName.Builder {

        @Nullable
        private AccessClassificationType accessClassification;

        @Nullable
        private String age;

        @Nullable
        private String dateOfBirth;

        @Nullable
        private Gender gender;

        @Nullable
        private GroupClassificationType groupClassification;

        @Nullable
        private List<GuestIdentifier> guestIdentifiers;

        @Nullable
        private GuestType guestType;

        @Nullable
        private Links links;

        @Nullable
        private FnFProfile parentGuestProfile;

        @Nullable
        private WdproAvatar wdproAvatar;

        @NotNull
        public final Builder addOrReplaceAvatarLink(@NotNull String avatarUrl) {
            Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
            if (this.links == null) {
                this.links = new Links();
            }
            Links links = this.links;
            Intrinsics.checkNotNull(links);
            Map<String, String> keyLinks = links.getKeyLinks(Friend.AVATAR);
            if (keyLinks == null) {
                keyLinks = new HashMap<>();
            }
            keyLinks.put("href", avatarUrl);
            Links links2 = this.links;
            Intrinsics.checkNotNull(links2);
            links2.put(Friend.AVATAR, keyLinks);
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: getAccessClassification$profile_services_release, reason: from getter */
        public final AccessClassificationType getAccessClassification() {
            return this.accessClassification;
        }

        @Nullable
        /* JADX INFO: renamed from: getAge$profile_services_release, reason: from getter */
        public final String getAge() {
            return this.age;
        }

        @Nullable
        /* JADX INFO: renamed from: getDateOfBirth$profile_services_release, reason: from getter */
        public final String getDateOfBirth() {
            return this.dateOfBirth;
        }

        @Nullable
        /* JADX INFO: renamed from: getGender$profile_services_release, reason: from getter */
        public final Gender getGender() {
            return this.gender;
        }

        @Nullable
        /* JADX INFO: renamed from: getGroupClassification$profile_services_release, reason: from getter */
        public final GroupClassificationType getGroupClassification() {
            return this.groupClassification;
        }

        @Nullable
        public final List<GuestIdentifier> getGuestIdentifiers$profile_services_release() {
            return this.guestIdentifiers;
        }

        @Nullable
        /* JADX INFO: renamed from: getGuestType$profile_services_release, reason: from getter */
        public final GuestType getGuestType() {
            return this.guestType;
        }

        @Nullable
        /* JADX INFO: renamed from: getLinks$profile_services_release, reason: from getter */
        public final Links getLinks() {
            return this.links;
        }

        @Nullable
        /* JADX INFO: renamed from: getParentGuestProfile$profile_services_release, reason: from getter */
        public final FnFProfile getParentGuestProfile() {
            return this.parentGuestProfile;
        }

        @Nullable
        /* JADX INFO: renamed from: getWdproAvatar$profile_services_release, reason: from getter */
        public final WdproAvatar getWdproAvatar() {
            return this.wdproAvatar;
        }

        @NotNull
        public final Builder setAccessClassification(@Nullable AccessClassificationType accessClassification) {
            this.accessClassification = accessClassification;
            return this;
        }

        public final void setAccessClassification$profile_services_release(@Nullable AccessClassificationType accessClassificationType) {
            this.accessClassification = accessClassificationType;
        }

        @NotNull
        public final Builder setAge(@Nullable String age) {
            this.age = age;
            return this;
        }

        public final void setAge$profile_services_release(@Nullable String str) {
            this.age = str;
        }

        @NotNull
        public final Builder setDateOfBirth(@Nullable String dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
            return this;
        }

        public final void setDateOfBirth$profile_services_release(@Nullable String str) {
            this.dateOfBirth = str;
        }

        @NotNull
        public final Builder setGender(@Nullable Gender gender) {
            this.gender = gender;
            return this;
        }

        public final void setGender$profile_services_release(@Nullable Gender gender) {
            this.gender = gender;
        }

        @NotNull
        public final Builder setGroupClassification(@Nullable GroupClassificationType groupClassification) {
            this.groupClassification = groupClassification;
            return this;
        }

        public final void setGroupClassification$profile_services_release(@Nullable GroupClassificationType groupClassificationType) {
            this.groupClassification = groupClassificationType;
        }

        @NotNull
        public final Builder setGuestIdentifiers(@Nullable List<GuestIdentifier> guestIdentifiers) {
            this.guestIdentifiers = guestIdentifiers;
            return this;
        }

        public final void setGuestIdentifiers$profile_services_release(@Nullable List<GuestIdentifier> list) {
            this.guestIdentifiers = list;
        }

        @NotNull
        public final Builder setGuestType(@Nullable GuestType guestType) {
            this.guestType = guestType;
            return this;
        }

        public final void setGuestType$profile_services_release(@Nullable GuestType guestType) {
            this.guestType = guestType;
        }

        @NotNull
        public final Builder setLinks(@Nullable Links links) {
            this.links = links;
            return this;
        }

        public final void setLinks$profile_services_release(@Nullable Links links) {
            this.links = links;
        }

        @NotNull
        public final Builder setParentGuestProfile(@Nullable FnFProfile parentGuestProfile) {
            this.parentGuestProfile = parentGuestProfile;
            return this;
        }

        public final void setParentGuestProfile$profile_services_release(@Nullable FnFProfile fnFProfile) {
            this.parentGuestProfile = fnFProfile;
        }

        @NotNull
        public final Builder setWdProAvatar(@Nullable WdproAvatar wdproAvatar) {
            this.wdproAvatar = wdproAvatar;
            return this;
        }

        public final void setWdproAvatar$profile_services_release(@Nullable WdproAvatar wdproAvatar) {
            this.wdproAvatar = wdproAvatar;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/Friend$WdproAvatar;", "Ljava/io/Serializable;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class WdproAvatar implements Serializable {

        @NotNull
        private final String id;

        public WdproAvatar(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "id");
            this.id = str;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Friend(@NotNull Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.gender = builder.getGender();
        this.age = builder.getAge();
        this.dateOfBirth = builder.getDateOfBirth();
        this.guestType = builder.getGuestType();
        this.guestIdentifiers = builder.getGuestIdentifiers$profile_services_release();
        this.accessClassification = builder.getAccessClassification();
        this.groupClassification = builder.getGroupClassification();
        this.parentGuestProfile = builder.getParentGuestProfile();
        this.wdproAvatar = builder.getWdproAvatar();
        this.links = builder.getLinks();
    }

    @Nullable
    public final AccessClassificationType getAccessClassification() {
        return this.accessClassification;
    }

    @Nullable
    public final String getAge() {
        return this.age;
    }

    @NotNull
    public final Map<String, String> getAllAvatarLinks() {
        Links links = this.links;
        Intrinsics.checkNotNull(links);
        return links.getKeyLinks(AVATAR);
    }

    @Nullable
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    @Nullable
    public final String getFriendAvatarLink() {
        return (String) CollectionsKt.firstOrNull(getAllAvatarLinks().values());
    }

    @Nullable
    public final Gender getGender() {
        return this.gender;
    }

    @Nullable
    public final GroupClassificationType getGroupClassification() {
        return this.groupClassification;
    }

    @Nullable
    public final List<GuestIdentifier> getGuestIdentifiers() {
        return this.guestIdentifiers;
    }

    @Nullable
    public final GuestType getGuestType() {
        GuestType guestType = this.guestType;
        return guestType == null ? GuestType.UNKNOWN : guestType;
    }

    @Nullable
    public final Links getLinks() {
        return this.links;
    }

    @Nullable
    public final FnFProfile getParentGuestProfile() {
        return this.parentGuestProfile;
    }

    @Nullable
    public final WdproAvatar getWdproAvatar() {
        return this.wdproAvatar;
    }
}

package com.disney.wdpro.family_and_friends_ui.model.util;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.model.UIReceivedInvitation;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.disney.wdpro.family_and_friends_ui.util.DateUtils;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.friendsservices.model.AccessClassificationType;
import com.disney.wdpro.friendsservices.model.ConnectedFriend;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.GroupClassificationType;
import com.disney.wdpro.friendsservices.model.Invite;
import com.disney.wdpro.friendsservices.model.PersonName;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.friendsservices.model.ProfileType;
import com.disney.wdpro.friendsservices.model.SharePhotoPassClassificationType;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.disney.wdpro.friendsservices.model.dto.FriendDTO;
import com.disney.wdpro.friendsservices.model.dto.LinksDTO;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.google.android.gms.common.Scopes;
import com.google.common.collect.q1;
import java.text.SimpleDateFormat;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u001aJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b%\u0010&J'\u0010,\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020'2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u00020.2\u0006\u0010\u0011\u001a\u00020\u0006H\u0000¢\u0006\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/util/UIFriendTransformer;", "", "<init>", "()V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "uiPerson", "Lcom/disney/wdpro/friendsservices/model/Friend;", "getFriendFromUIPerson", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;)Lcom/disney/wdpro/friendsservices/model/Friend;", "Lcom/disney/wdpro/friendsservices/model/SuggestedFriend;", "suggestedFriend", "getUIPersonFromSuggestedFriend", "(Lcom/disney/wdpro/friendsservices/model/SuggestedFriend;)Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "Lcom/disney/wdpro/service/model/UserMinimumProfile;", Scopes.PROFILE, "getMeFriendItemFromProfile", "(Lcom/disney/wdpro/service/model/UserMinimumProfile;)Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "friend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "getUIFriendFromFriend", "(Lcom/disney/wdpro/friendsservices/model/Friend;)Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson$Builder;", "getUIPersonBuilder", "(Lcom/disney/wdpro/friendsservices/model/Friend;)Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson$Builder;", "getUIFriendFromProfile", "(Lcom/disney/wdpro/service/model/UserMinimumProfile;)Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "(Lcom/disney/wdpro/service/model/UserMinimumProfile;)Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson$Builder;", "Lcom/disney/wdpro/friendsservices/model/Invite;", "invite", "", "toLoggedUser", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "getUIReceivedInvitationFromInvite", "(Lcom/disney/wdpro/friendsservices/model/Invite;Z)Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "getFriendFromFriendDTO", "(Lcom/disney/wdpro/friendsservices/model/Invite;)Lcom/disney/wdpro/family_and_friends_ui/model/UIRegisterFriend;", "getPersonFromFriendDTO", "(Lcom/disney/wdpro/friendsservices/model/Invite;)Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "Lcom/disney/wdpro/friendsservices/model/ConnectedFriend;", "Lcom/disney/wdpro/commons/x;", "time", "", "loggedUserSwid", "getUIPersonFromConnectedFriend", "(Lcom/disney/wdpro/friendsservices/model/ConnectedFriend;Lcom/disney/wdpro/commons/x;Ljava/lang/String;)Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend$Builder;", "getUIFriendBuilder$family_and_friends_ui_release", "(Lcom/disney/wdpro/friendsservices/model/Friend;)Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend$Builder;", "getUIFriendBuilder", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUIFriendTransformer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UIFriendTransformer.kt\ncom/disney/wdpro/family_and_friends_ui/model/util/UIFriendTransformer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,229:1\n1#2:230\n*E\n"})
public final class UIFriendTransformer {

    @NotNull
    public static final UIFriendTransformer INSTANCE = new UIFriendTransformer();

    private UIFriendTransformer() {
    }

    private final UIRegisterFriend getFriendFromFriendDTO(Invite invite) {
        FriendDTO issuedBy = invite.getIssuedBy();
        if (issuedBy == null) {
            return null;
        }
        String firstName = issuedBy.getFirstName();
        Intrinsics.checkNotNull(firstName);
        String lastName = issuedBy.getLastName();
        Intrinsics.checkNotNull(lastName);
        UIPerson.Builder builderWithAvatarURL = new UIPerson.Builder(firstName, lastName, false).withSuffix(issuedBy.getSuffix()).withTitle(issuedBy.getTitle()).withAvatarURL(issuedBy.getAvatarURL());
        String xid = issuedBy.getXid();
        if (xid == null) {
            LinksDTO links = issuedBy.getLinks();
            xid = FriendUtils.getXidFromSelfLink(links != null ? links.getSelfLinkHref() : null);
        }
        UIFriend.Builder builder = new UIFriend.Builder(builderWithAvatarURL, xid);
        String age = issuedBy.getAge();
        Intrinsics.checkNotNull(age);
        Integer numValueOf = Integer.valueOf(age);
        Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
        UIFriend.Builder builderWithAge = builder.withAge(numValueOf.intValue());
        String swid = issuedBy.getSwid();
        if (swid == null) {
            swid = "";
        }
        return new UIRegisterFriend.Builder(builderWithAge, swid).withAccessClassificationCode(invite.getAccessClassificationCode()).withGroupClassificationCode(invite.getGroupClassificationCode()).withSharePhotoPassClassificationCodes(invite.getShareClassificationCode()).build();
    }

    @JvmStatic
    @NotNull
    public static final Friend getFriendFromUIPerson(@NotNull UIPerson uiPerson) {
        Intrinsics.checkNotNullParameter(uiPerson, "uiPerson");
        Friend friend = new Friend((AccessClassificationType) null, (AccessClassificationType) null, (GroupClassificationType) null, (String) null, (SharePhotoPassClassificationType) null, 0, (Profile) null, (Friend.InviteState) null, (String) null, 511, (DefaultConstructorMarker) null);
        friend.setTitle(uiPerson.getTitle());
        friend.setFirstName(uiPerson.getFirstName());
        friend.setMiddleName(uiPerson.getMiddleName());
        friend.setLastName(uiPerson.getLastName());
        friend.setSuffix(uiPerson.getSuffix());
        friend.setAvatarLink(uiPerson.getAvatarURL());
        String avatarId = uiPerson.getAvatarId();
        if (avatarId != null) {
            friend.setAvatar(new Avatar(avatarId, "", q1.t()));
        }
        if (uiPerson instanceof UIFriend) {
            UIFriend uIFriend = (UIFriend) uiPerson;
            friend.setAge(uIFriend.getAge());
            friend.setXid(uIFriend.getXid());
            String dateOfBirth = uIFriend.getDateOfBirth();
            if (dateOfBirth != null) {
                Locale locale = Locale.US;
                friend.setDateOfBirth(x.g(dateOfBirth, new SimpleDateFormat("MMMM dd, yyyy", locale), new SimpleDateFormat(Constants.FRIEND_SERVICE_DATE_FORMAT, locale)));
            }
        }
        friend.setGuestType(ProfileType.UNKNOWN.getType());
        if (!(uiPerson instanceof UIManagedFriend)) {
            if (uiPerson instanceof UIRegisterFriend) {
                friend.setSwid(((UIRegisterFriend) uiPerson).getSwid());
                friend.setGuestType(ProfileType.REGISTERED.getType());
            }
            return friend;
        }
        UIManagedFriend uIManagedFriend = (UIManagedFriend) uiPerson;
        friend.setEmail(uIManagedFriend.getEmail());
        friend.setGuid(uIManagedFriend.getGuid());
        friend.setGuestType(ProfileType.MANAGED.getType());
        friend.setChildSwid(uIManagedFriend.getChildSwid());
        return friend;
    }

    @JvmStatic
    @NotNull
    public static final UIPerson getMeFriendItemFromProfile(@NotNull UserMinimumProfile profile) {
        Intrinsics.checkNotNullParameter(profile, Scopes.PROFILE);
        return INSTANCE.getUIPersonBuilder(profile).build();
    }

    private final UIPerson getPersonFromFriendDTO(Invite invite) {
        FriendDTO fromManagedGuest = invite.getFromManagedGuest();
        if (fromManagedGuest == null) {
            return null;
        }
        String firstName = fromManagedGuest.getFirstName();
        Intrinsics.checkNotNull(firstName);
        String lastName = fromManagedGuest.getLastName();
        Intrinsics.checkNotNull(lastName);
        return new UIPerson.Builder(firstName, lastName, false).withSuffix(fromManagedGuest.getSuffix()).withTitle(fromManagedGuest.getTitle()).withAvatarId(fromManagedGuest.getAvatarId()).build();
    }

    @JvmStatic
    @NotNull
    public static final UIFriend getUIFriendFromFriend(@NotNull Friend friend) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        UIFriend.Builder uIFriendBuilder$family_and_friends_ui_release = INSTANCE.getUIFriendBuilder$family_and_friends_ui_release(friend);
        String swid = friend.getSwid();
        if (swid == null || swid.length() == 0) {
            return new UIManagedFriend.Builder(uIFriendBuilder$family_and_friends_ui_release, friend.getGuid()).withAdult(friend.isAdult()).build();
        }
        String swid2 = friend.getSwid();
        Intrinsics.checkNotNull(swid2);
        return new UIRegisterFriend.Builder(uIFriendBuilder$family_and_friends_ui_release, swid2).build();
    }

    @JvmStatic
    @NotNull
    public static final UIFriend getUIFriendFromProfile(@NotNull UserMinimumProfile profile) {
        Intrinsics.checkNotNullParameter(profile, Scopes.PROFILE);
        return new UIFriend.Builder(INSTANCE.getUIPersonBuilder(profile), profile.getXid()).withAge(13).build();
    }

    private final UIPerson.Builder getUIPersonBuilder(Friend friend) {
        String avatarLink;
        UIPerson.Builder builderWithSuffix = new UIPerson.Builder(friend.getFirstName(), friend.getLastName(), false).withTitle(friend.getTitle()).withMiddleName(friend.getMiddleName()).withSuffix(friend.getSuffix());
        Avatar avatar = friend.getAvatar();
        if (avatar == null || (avatarLink = avatar.getImageAvatar()) == null) {
            avatarLink = friend.getAvatarLink();
        }
        UIPerson.Builder builderWithAvatarURL = builderWithSuffix.withAvatarURL(avatarLink);
        Avatar avatar2 = friend.getAvatar();
        return builderWithAvatarURL.withAvatarId(avatar2 != null ? avatar2.getId() : null);
    }

    @JvmStatic
    @NotNull
    public static final UIPerson getUIPersonFromConnectedFriend(@NotNull ConnectedFriend friend, @NotNull x time, @NotNull String loggedUserSwid) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(friend, "friend");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(loggedUserSwid, "loggedUserSwid");
        PersonName personName = friend.getPersonName();
        Intrinsics.checkNotNull(personName);
        String firstName = personName.getFirstName();
        PersonName personName2 = friend.getPersonName();
        Intrinsics.checkNotNull(personName2);
        UIPerson.Builder builder = new UIPerson.Builder(firstName, personName2.getLastName(), false);
        PersonName personName3 = friend.getPersonName();
        if (personName3 != null) {
            builder.withMiddleName(personName3.getMiddleName());
            builder.withSuffix(personName3.getSuffix());
            builder.withTitle(personName3.getTitle());
        }
        builder.withAvatarId(friend.getAvatarId());
        builder.withAvatarURL(friend.getAvatarUrl());
        UIFriend.Builder builder2 = new UIFriend.Builder(builder, friend.getXid());
        String age = friend.getAge();
        builder2.withAge((age == null || (numValueOf = Integer.valueOf(age)) == null) ? 18 : numValueOf.intValue());
        builder2.withStatus(friend.getStatus());
        builder2.withDateOfBirth(friend.getDateOfBirth());
        builder2.withInvitationId(friend.getInvitationId());
        builder2.withQrCodeEligible(friend.isQrCodeEligible());
        builder2.withChildSwid(friend.getChildSwid());
        String issuedDateTime = friend.getIssuedDateTime();
        if (issuedDateTime != null) {
            builder2.withInvitationDate(time.h(Date.from(ZonedDateTime.parse(issuedDateTime).toInstant()), DateUtils.PENDING_INVITATION_DATE_PATTERN));
        }
        String swid = friend.getSwid();
        if (swid == null || swid.length() == 0) {
            String managedByName = friend.getManagedByName();
            return new UIManagedFriend.Builder(builder2, friend.getGuid()).withManagedBy(managedByName).withManagedByMe(StringsKt.equals$default(friend.getManagedBySwid(), loggedUserSwid, false, 2, (Object) null) || managedByName == null || managedByName.length() == 0 || StringsKt.equals(managedByName, UIManagedFriend.MANAGED_BY_YOU_FRIEND_STATE, true)).build();
        }
        String swid2 = friend.getSwid();
        Intrinsics.checkNotNull(swid2);
        return new UIRegisterFriend.Builder(builder2, swid2).withAccessClassification(friend.getAccessClassification()).withGroupClassification(friend.getGroupClassification()).withSharePhotoPassClassificationType(friend.getPhotoPassClassificationType()).build();
    }

    @JvmStatic
    @NotNull
    public static final UIPerson getUIPersonFromSuggestedFriend(@NotNull SuggestedFriend suggestedFriend) {
        Intrinsics.checkNotNullParameter(suggestedFriend, "suggestedFriend");
        PersonName personName = suggestedFriend.getPersonName();
        Intrinsics.checkNotNull(personName);
        UIPerson.Builder builder = new UIPerson.Builder(personName.getFirstName(), personName.getLastName(), false);
        PersonName personName2 = suggestedFriend.getPersonName();
        if (personName2 != null) {
            builder.withMiddleName(personName2.getMiddleName());
            builder.withSuffix(personName2.getSuffix());
            builder.withTitle(personName2.getTitle());
        }
        builder.withAvatarURL(suggestedFriend.getAvatarUrl());
        builder.withAvatarId(suggestedFriend.getAvatarId());
        UIFriend.Builder builder2 = new UIFriend.Builder(builder, suggestedFriend.getXid());
        Integer numValueOf = Integer.valueOf(suggestedFriend.getAge());
        Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
        builder2.withAge(numValueOf.intValue());
        builder2.withStatus(suggestedFriend.getStatus());
        String swid = suggestedFriend.getSwid();
        if (swid != null && swid.length() != 0) {
            String swid2 = suggestedFriend.getSwid();
            Intrinsics.checkNotNull(swid2);
            return new UIRegisterFriend.Builder(builder2, swid2).build();
        }
        UIManagedFriend.Builder builder3 = new UIManagedFriend.Builder(builder2, suggestedFriend.getGuid());
        String managedByName = suggestedFriend.getManagedByName();
        if (managedByName != null) {
            builder3.withManagedBy(managedByName);
            builder3.withManagedByMe(StringsKt.equals(managedByName, UIManagedFriend.MANAGED_BY_YOU_FRIEND_STATE, true));
        }
        return builder3.build();
    }

    @JvmStatic
    @NotNull
    public static final UIReceivedInvitation getUIReceivedInvitationFromInvite(@NotNull Invite invite, boolean toLoggedUser) {
        Intrinsics.checkNotNullParameter(invite, "invite");
        String invitationId = invite.getInvitationId();
        Intrinsics.checkNotNull(invitationId);
        UIFriendTransformer uIFriendTransformer = INSTANCE;
        UIRegisterFriend friendFromFriendDTO = uIFriendTransformer.getFriendFromFriendDTO(invite);
        Intrinsics.checkNotNull(friendFromFriendDTO);
        return new UIReceivedInvitation(invitationId, friendFromFriendDTO, uIFriendTransformer.getPersonFromFriendDTO(invite), toLoggedUser);
    }

    @NotNull
    public final UIFriend.Builder getUIFriendBuilder$family_and_friends_ui_release(@NotNull Friend friend) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        return new UIFriend.Builder(getUIPersonBuilder(friend), friend.getXid()).withAge(friend.getAge()).withDateOfBirth(friend.getDateOfBirth()).withChildSwid(friend.getChildSwid());
    }

    private final UIPerson.Builder getUIPersonBuilder(UserMinimumProfile profile) {
        String id;
        String imageAvatar;
        UIPerson.Builder builder = new UIPerson.Builder(profile.getFirstName(), profile.getLastName(), true);
        com.disney.wdpro.service.model.Avatar avatar = profile.getAvatar();
        String str = null;
        if (avatar == null || (id = avatar.getId()) == null || id.length() == 0) {
            id = null;
        }
        builder.withAvatarId(id);
        com.disney.wdpro.service.model.Avatar avatar2 = profile.getAvatar();
        if (avatar2 != null && (imageAvatar = avatar2.getImageAvatar()) != null && imageAvatar.length() != 0) {
            str = imageAvatar;
        }
        builder.withAvatarURL(str);
        builder.withMiddleName(profile.getMiddleName());
        builder.withSuffix(profile.getSuffix());
        builder.withTitle(profile.getTitle());
        return builder;
    }
}

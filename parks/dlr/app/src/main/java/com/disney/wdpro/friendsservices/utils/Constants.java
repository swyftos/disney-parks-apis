package com.disney.wdpro.friendsservices.utils;

import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b:\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/disney/wdpro/friendsservices/utils/Constants;", StringUtils.EMPTY, "<init>", "()V", "DEFAULT_AVATAR_ID", StringUtils.EMPTY, "DEFAULT_AVATAR_GRAY_ID", "REGEX_NUMBERS", "START_ITEM_VALUE", "LIMIT_ITEM_VALUE", "CONVERT", "SEMICOLON_STRING", "PENDING_STATUS_PARAM", "RECEIVE_INVITATIONS", "RECEIVE_INVITATIONS_PENDING", "SENT_INVITATIONS", "RESEND_INVITATIONS", "SENT_INVITATIONS_PENDING", "RESEND_INVITATIONS_PENDING", "FRIENDS_EXPAND_PARAM", "FRIENDS_FIELDS_PARAM", "RETRIEVE_FRIENDS", "RETRIEVE_FRIENDS_WITHOUT_GROUP", "GUEST_ID_TYPE_PARAM", "GUEST_ID_VALUE_PARAM", "START_ITEM_PARAM", "LIMIT_ITEM_PARAM", "FRIEND_FAMILY", "AVATAR_PROFILE_FIELD", "AVATARS_FIELD_PARAM", "GUEST", "ID_GUID", "ID_SWID", "ID_XID", "FRIEND", "FRIENDS", "FRIENDS_BY_PLANS", "QR_CODE_LIVE_PARAM", "GUEST_TRIP_IDS_PARAM", "MANAGED_GUEST", "RECEIVED_INVITATION", "SWID", "EXPAND_ALLOW_PARTIAL_SUCCESS", "RESEND_INVITATION", "REVOKE_INVITATION", "INDICATOR_SET", "KEYS", Constants.SHARE_FNF_LIST, "ACCEPT_INVITE_REQUEST_BODY", "INVITE_MANAGED_GUEST_BODY", "INVITE_REGISTERED_GUEST_BY_SWID_BODY", "INVITE_REGISTERED_GUEST_BY_EMAIL_BODY", "UPDATE_UNMANAGED_FRIEND_BODY", "DECLINE_INVITE_REQUEST_BODY", "RESEND_INVITATION_REQUEST_BODY", "REVOKE_INVITATION_REQUEST_BODY", "KEY_CACHE_CONTROL", "USER_AGENT", "SENSOR_DATA", "VALUE_NO_CACHE", "MESSAGE_NULL_ISSUED_BY", "MESSAGE_USER_NOT_LOGGED_IN", "INVITATION_TYPE_LINK", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Constants {

    @NotNull
    public static final String ACCEPT_INVITE_REQUEST_BODY = "{\"invitation-id\": \"%s\",\"access-classification\": \"%s\",\"group-classification\": \"%s\"}";

    @NotNull
    public static final String AVATARS_FIELD_PARAM = "entries(.(id,name,media(avatarMobileSquare(url),characterTransparent(url))))";

    @NotNull
    public static final String AVATAR_PROFILE_FIELD = "avatar(id,name,media(avatarMobileSquare(url),characterTransparent(url)))";

    @NotNull
    public static final String CONVERT = "convert";

    @NotNull
    public static final String DECLINE_INVITE_REQUEST_BODY = "{\"status\": \"decline\"}";

    @NotNull
    public static final String DEFAULT_AVATAR_GRAY_ID = "16818308";

    @NotNull
    public static final String DEFAULT_AVATAR_ID = "15655408";

    @NotNull
    public static final String EXPAND_ALLOW_PARTIAL_SUCCESS = "expandAllowPartialSuccess";

    @NotNull
    public static final String FRIEND = "friend";

    @NotNull
    public static final String FRIENDS = "friends";

    @NotNull
    public static final String FRIENDS_BY_PLANS = "friends-by-plans";

    @NotNull
    public static final String FRIENDS_EXPAND_PARAM = "friends(.invite),friends(.(self,parentGuestProfile,wdproAvatar))";

    @NotNull
    public static final String FRIENDS_FIELDS_PARAM = "friends(.(wdproAvatar(id,media(characterTransparent,characterLarge,characterSmall,avatarMobileSquare)),errors,relationshipClassification,accessClassificationCode,accessClassificationDescription,groupClassificationCode,groupClassificationDescription,shareClassificationCode,shareClassificationDescription,classificationTo,title,firstName,middleName,lastName,MEPSerialNumber,suffix,dateOfBirth,age,ageGroup,gender,guestType,guestIdentifiers,links(wdproAvatar,self),parentGuestProfile(title,firstName,middleName,lastName,suffix,dateOfBirth,age,ageGroup,gender,guestType,guestIdentifiers),invite(status)))";

    @NotNull
    public static final String FRIEND_FAMILY = "friend-family";

    @NotNull
    public static final String GUEST = "guest";

    @NotNull
    public static final String GUEST_ID_TYPE_PARAM = "guest-id-type";

    @NotNull
    public static final String GUEST_ID_VALUE_PARAM = "guest-id-value";

    @NotNull
    public static final String GUEST_TRIP_IDS_PARAM = "trip-ids";

    @NotNull
    public static final String ID_GUID = "id;guid=";

    @NotNull
    public static final String ID_SWID = "id;swid=";

    @NotNull
    public static final String ID_XID = "id;xid=";

    @NotNull
    public static final String INDICATOR_SET = "indicator-set";

    @NotNull
    public static final Constants INSTANCE = new Constants();

    @NotNull
    public static final String INVITATION_TYPE_LINK = "link";

    @NotNull
    public static final String INVITE_MANAGED_GUEST_BODY = "{\"group-classification\":\"%s\",\"access-classification\":\"%s\",\"invitation-type\":\"convert\",\"managed-guest-id-type\":\"guid\",\"managed-guest-id-value\":\"%s\",\"guest-id-type\":\"guid\",\"guest-id-value\":\"%s\",\"first-name\":\"%s\",\"last-name\":\"%s\"}";

    @NotNull
    public static final String INVITE_REGISTERED_GUEST_BY_EMAIL_BODY = "{\"group-classification\":\"%s\",\"access-classification\":\"%s\",\"invitation-type\":\"convert\",\"managed-guest-id-type\":\"guid\",\"managed-guest-id-value\":\"%s\",\"guest-id-type\":\"email\",\"guest-id-value\":\"%s\",\"first-name\":\"%s\",\"last-name\":\"%s\"}";

    @NotNull
    public static final String INVITE_REGISTERED_GUEST_BY_SWID_BODY = "{\"group-classification\":\"%s\",\"access-classification\":\"%s\",\"invitation-type\":\"convert\",\"managed-guest-id-type\":\"guid\",\"managed-guest-id-value\":\"%s\",\"guest-id-type\": \"swid\",\"guest-id-value\":\"%s\"}";

    @NotNull
    public static final String KEYS = "keys";

    @NotNull
    public static final String KEY_CACHE_CONTROL = "Cache-Control";

    @NotNull
    public static final String LIMIT_ITEM_PARAM = "item-limit";

    @NotNull
    public static final String LIMIT_ITEM_VALUE = "99999";

    @NotNull
    public static final String MANAGED_GUEST = "managed-guest";

    @NotNull
    public static final String MESSAGE_NULL_ISSUED_BY = "Unable to accept invite";

    @NotNull
    public static final String MESSAGE_USER_NOT_LOGGED_IN = "User not logged in";

    @NotNull
    public static final String PENDING_STATUS_PARAM = "&status=pending";

    @NotNull
    public static final String QR_CODE_LIVE_PARAM = "qrCodeLive";

    @NotNull
    public static final String RECEIVED_INVITATION = "received-invitation";

    @NotNull
    public static final String RECEIVE_INVITATIONS = "%s/received-invitations?guest-id-type=swid&guest-id-value=%s&start-item=%s&item-limit=%s";

    @NotNull
    public static final String RECEIVE_INVITATIONS_PENDING = "%s/received-invitations?guest-id-type=swid&guest-id-value=%s&start-item=%s&item-limit=%s&status=pending";

    @NotNull
    public static final String REGEX_NUMBERS = "\\d+";

    @NotNull
    public static final String RESEND_INVITATION = "sent-invitations";

    @NotNull
    public static final String RESEND_INVITATIONS = "%s/sent-invitations?guest-id-type=swid&guest-id-value=%s";

    @NotNull
    public static final String RESEND_INVITATIONS_PENDING = "%s/sent-invitations?guest-id-type=swid&guest-id-value=%s&status=pending";

    @NotNull
    public static final String RESEND_INVITATION_REQUEST_BODY = "{\"invitation-id\":\"%s\"}";

    @NotNull
    public static final String RETRIEVE_FRIENDS = "%s/friends?guest-id-type=swid&guest-id-value=%s&group-classification-code=%s&guest-locators=xid&ignoreMissingLinks=true&item-limit=99999";

    @NotNull
    public static final String RETRIEVE_FRIENDS_WITHOUT_GROUP = "%s/friends?guest-id-type=swid&guest-id-value=%s&guest-locators=xid&ignoreMissingLinks=true&item-limit=99999";

    @NotNull
    public static final String REVOKE_INVITATION = "sent-invitation";

    @NotNull
    public static final String REVOKE_INVITATION_REQUEST_BODY = "{\"status\":\"revoke\"}";

    @NotNull
    public static final String SEMICOLON_STRING = ";";

    @NotNull
    public static final String SENSOR_DATA = "X-acf-sensor-data";

    @NotNull
    public static final String SENT_INVITATIONS = "%s/sent-invitations?guest-id-type=swid&guest-id-value=%s&start-item=%s&item-limit=%s";

    @NotNull
    public static final String SENT_INVITATIONS_PENDING = "%s/sent-invitations?guest-id-type=swid&guest-id-value=%s&start-item=%s&item-limit=%s&status=pending";

    @NotNull
    public static final String SHARE_FNF_LIST = "SHARE_FNF_LIST";

    @NotNull
    public static final String START_ITEM_PARAM = "start-item";

    @NotNull
    public static final String START_ITEM_VALUE = "0";

    @NotNull
    public static final String SWID = "swid";

    @NotNull
    public static final String UPDATE_UNMANAGED_FRIEND_BODY = "{\"access-classification\":\"%s\",\"group-classification\":\"%s\",\"share-classification\":%s}";

    @NotNull
    public static final String USER_AGENT = "User-Agent";

    @NotNull
    public static final String VALUE_NO_CACHE = "no-cache, max-age=0";

    private Constants() {
    }
}

package com.disney.wdpro.family_and_friends_ui.util;

import com.google.common.collect.q1;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bC\n\u0002\u0010&\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050I8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001c\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050I8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001c\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050I8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001c\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050I8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/AnalyticsConstants;", "", "<init>", "()V", "BOOLEAN_TRUE_TO_STRING", "", "BOOLEAN_FALSE_TO_STRING", "FINDER_VIEW_TYPE_LIST", "FINDER_VIEW_TYPE_MAP", "LINK_CATEGORY", "CAMPAIGN", "DEEP_LINKING_CAMPAIGN", "DEEP_LINKING_CAMPAIGN_PREFIX", "FAMILY_AND_FRIENDS_OWNED", "FAMILY_AND_FRIENDS_UNOWNED", "FAMILY_AND_FRIENDS_MANAGED", "FAMILY_AND_FRIENDS_FRIEND", "FAMILY_AND_FRIENDS_UNMANAGED", "SHARING_PLANS_VALUE", "NOT_SHARING_PLANS_VALUE", "ADD_GUEST_FNF_ENTRY", "ADD_GUEST_PARTY_SIZE", "ADD_GUEST_CONNECTED", "ADD_GUEST_MANUAL", "ADD_GUEST_SCAN", "ADD_GUEST_BOTH", "SCREEN_VARIANT_CHILD", "SCREEN_VARIANT_ADULT", "ACTION_EDIT_MY_PROFILE_TAB", "ACTION_EDIT_FAMILY_AND_FRIENDS_TAB", "STATE_FRIEND_LANDING", "STATE_PENDING_INVITE", "STATE_REGISTERED_FRIEND", "STATE_MANAGED_GUEST", "STATE_MANAGED_GUEST_EDIT", "STATE_ADD_GUEST", "STATE_ADD_GUEST_DUPLICATE", "STATE_QR_LINK", "ACTION_DISCONNECT", "ACTION_CHANGE_CHARACTER_FRIEND", "ACTION_EDIT_GUEST_INFO", "ACTION_DELETE_GUEST", "ACTION_DELETE_GUEST_BACK", "ACTION_DELETE_GUEST_CONFIRM", "ACTION_SAVE_GUEST_INFO", "ACTION_FAMILY_AND_FRIENDS_DETAIL", "ACTION_FAMILY_AND_FRIENDS_ADD_GUEST", "ACTION_RESEND_INVITE", "ACTION_DELETE_INVITE", "ACTION_DELETE_INVITE_CONFIRM", "ACTION_DELETE_INVITE_BACK", "ACTION_SHARE_PLANS_SETTINGS_CHANGE", "ACTION_ADD_GUEST_CONFIRM", "ACTION_ADD_GUEST_CONNECTION_METHOD", "ACTION_LANDING_ACCEPT_INVITATION", "ACTION_LANDING_DECLINE_INVITATION", "ACTION_INVITE_TO_CONNECT", "ACTION_ADD_FRIEND_BY_QR", "ACTION_ADD_FRIEND_BY_QR_MANUAL_ENTRY", "ACTION_ADD_FRIEND_BY_QR_ENTER_QR", "FAMILY_AND_FRIENDS_TYPE", "FAMILY_AND_FRIENDS_OWNER", "FNF_TOTAL_FRIENDS", "FNF_SHARED", "FNF_MANAGED_FRIENDS", "FNF_PENDING_INVITATION", "FNF_RECEIVED_INVITATION", "FNF_SCREEN_VARIANT", "ERROR_DIALOG_TRACK_ACTION", "ERROR_DIALOG_ALERT_TITLE", "ERROR_DIALOG_ALERT_MESSAGE", "USER_ALERT_MESSAGE_TYPE", "FAMILY_AND_FRIEND_UNMANAGED_TYPE_ENTRY", "", "FAMILY_AND_FRIEND_MANAGED_TYPE_ENTRY", "FAMILY_AND_FRIENDS_UNOWNED_MANAGED_GUEST", "FAMILY_AND_FRIENDS_OWNED_MANAGED_GUEST", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnalyticsConstants {

    @NotNull
    public static final String ACTION_ADD_FRIEND_BY_QR = "AddFriendByQR";

    @NotNull
    public static final String ACTION_ADD_FRIEND_BY_QR_ENTER_QR = "AddFriendByQR_EnterQRCode";

    @NotNull
    public static final String ACTION_ADD_FRIEND_BY_QR_MANUAL_ENTRY = "AddFriendByQR_ManuallyEnterCode";

    @NotNull
    public static final String ACTION_ADD_GUEST_CONFIRM = "AddGuestConfirm";

    @NotNull
    public static final String ACTION_ADD_GUEST_CONNECTION_METHOD = "ConnectionMethod";

    @NotNull
    public static final String ACTION_CHANGE_CHARACTER_FRIEND = "ChangeCharacterFriend";

    @NotNull
    public static final String ACTION_DELETE_GUEST = "DeleteGuest";

    @NotNull
    public static final String ACTION_DELETE_GUEST_BACK = "DeleteGuestBack";

    @NotNull
    public static final String ACTION_DELETE_GUEST_CONFIRM = "DeleteGuestConfirm";

    @NotNull
    public static final String ACTION_DELETE_INVITE = "DeleteMyInvite";

    @NotNull
    public static final String ACTION_DELETE_INVITE_BACK = "DeleteMyInviteBack";

    @NotNull
    public static final String ACTION_DELETE_INVITE_CONFIRM = "DeleteMyInviteConfirm";

    @NotNull
    public static final String ACTION_DISCONNECT = "Disconnect";

    @NotNull
    public static final String ACTION_EDIT_FAMILY_AND_FRIENDS_TAB = "FamilyAndFriends";

    @NotNull
    public static final String ACTION_EDIT_GUEST_INFO = "EditGuestInfo";

    @NotNull
    public static final String ACTION_EDIT_MY_PROFILE_TAB = "MyProfile";

    @NotNull
    public static final String ACTION_FAMILY_AND_FRIENDS_ADD_GUEST = "AddGuest";

    @NotNull
    public static final String ACTION_FAMILY_AND_FRIENDS_DETAIL = "FnfDetail";

    @NotNull
    public static final String ACTION_INVITE_TO_CONNECT = "InviteToConnect";

    @NotNull
    public static final String ACTION_LANDING_ACCEPT_INVITATION = "AcceptInvitation";

    @NotNull
    public static final String ACTION_LANDING_DECLINE_INVITATION = "DeclineInvitation";

    @NotNull
    public static final String ACTION_RESEND_INVITE = "ResendInvite";

    @NotNull
    public static final String ACTION_SAVE_GUEST_INFO = "SaveGuestInfo";

    @NotNull
    public static final String ACTION_SHARE_PLANS_SETTINGS_CHANGE = "SharePlansSettingChange";

    @NotNull
    public static final String ADD_GUEST_BOTH = "both";

    @NotNull
    public static final String ADD_GUEST_CONNECTED = "connected";

    @NotNull
    public static final String ADD_GUEST_FNF_ENTRY = "fnf.entry";

    @NotNull
    public static final String ADD_GUEST_MANUAL = "manual";

    @NotNull
    public static final String ADD_GUEST_PARTY_SIZE = "party.size";

    @NotNull
    public static final String ADD_GUEST_SCAN = "scan";

    @NotNull
    public static final String BOOLEAN_FALSE_TO_STRING = "0";

    @NotNull
    public static final String BOOLEAN_TRUE_TO_STRING = "1";

    @NotNull
    public static final String CAMPAIGN = "Campaign";

    @NotNull
    public static final String DEEP_LINKING_CAMPAIGN = "CMP";

    @NotNull
    public static final String DEEP_LINKING_CAMPAIGN_PREFIX = "ILC-DLR_";

    @NotNull
    public static final String ERROR_DIALOG_ALERT_MESSAGE = "alert.message";

    @NotNull
    public static final String ERROR_DIALOG_ALERT_TITLE = "alert.title";

    @NotNull
    public static final String ERROR_DIALOG_TRACK_ACTION = "User Alert";

    @NotNull
    public static final String FAMILY_AND_FRIENDS_FRIEND = "friend";

    @NotNull
    public static final String FAMILY_AND_FRIENDS_MANAGED = "managed";

    @NotNull
    public static final String FAMILY_AND_FRIENDS_OWNED = "owned";

    @JvmField
    @NotNull
    public static final Map.Entry<String, String> FAMILY_AND_FRIENDS_OWNED_MANAGED_GUEST;

    @NotNull
    public static final String FAMILY_AND_FRIENDS_OWNER = "fnf.owned";

    @NotNull
    public static final String FAMILY_AND_FRIENDS_TYPE = "fnf.type";

    @NotNull
    public static final String FAMILY_AND_FRIENDS_UNMANAGED = "unmanaged";

    @NotNull
    public static final String FAMILY_AND_FRIENDS_UNOWNED = "unowned";

    @JvmField
    @NotNull
    public static final Map.Entry<String, String> FAMILY_AND_FRIENDS_UNOWNED_MANAGED_GUEST;

    @JvmField
    @NotNull
    public static final Map.Entry<String, String> FAMILY_AND_FRIEND_MANAGED_TYPE_ENTRY;

    @JvmField
    @NotNull
    public static final Map.Entry<String, String> FAMILY_AND_FRIEND_UNMANAGED_TYPE_ENTRY;

    @NotNull
    public static final String FINDER_VIEW_TYPE_LIST = "list";

    @NotNull
    public static final String FINDER_VIEW_TYPE_MAP = "Map";

    @NotNull
    public static final String FNF_MANAGED_FRIENDS = "Fnf.managed";

    @NotNull
    public static final String FNF_PENDING_INVITATION = "Fnf.pending";

    @NotNull
    public static final String FNF_RECEIVED_INVITATION = "Fnf.received";

    @NotNull
    public static final String FNF_SCREEN_VARIANT = "screen.variant";

    @NotNull
    public static final String FNF_SHARED = "Fnf.shared";

    @NotNull
    public static final String FNF_TOTAL_FRIENDS = "Fnf.total";

    @NotNull
    public static final AnalyticsConstants INSTANCE = new AnalyticsConstants();

    @NotNull
    public static final String LINK_CATEGORY = "link.category";

    @NotNull
    public static final String NOT_SHARING_PLANS_VALUE = "0";

    @NotNull
    public static final String SCREEN_VARIANT_ADULT = "adult";

    @NotNull
    public static final String SCREEN_VARIANT_CHILD = "child";

    @NotNull
    public static final String SHARING_PLANS_VALUE = "1";

    @NotNull
    public static final String STATE_ADD_GUEST = "tools/account/profile/familyandfriends/addguest";

    @NotNull
    public static final String STATE_ADD_GUEST_DUPLICATE = "tools/account/profile/familyandfriends/addguest/duplicate";

    @NotNull
    public static final String STATE_FRIEND_LANDING = "tools/account/profile/familyandfriends";

    @NotNull
    public static final String STATE_MANAGED_GUEST = "tools/account/profile/familyandfriends/detail/managedguest";

    @NotNull
    public static final String STATE_MANAGED_GUEST_EDIT = "tools/account/profile/familyandfriends/detail/managedguest/edit";

    @NotNull
    public static final String STATE_PENDING_INVITE = "tools/account/profile/familyandfriends/pendinginvite";

    @NotNull
    public static final String STATE_QR_LINK = "tools/account/profile/familyandfriends/qrlink/scan";

    @NotNull
    public static final String STATE_REGISTERED_FRIEND = "tools/account/profile/familyandfriends/detail/registeredfriend";

    @NotNull
    public static final String USER_ALERT_MESSAGE_TYPE = "message.type";

    static {
        Map.Entry<String, String> entryM = q1.m(FAMILY_AND_FRIENDS_TYPE, FAMILY_AND_FRIENDS_UNMANAGED);
        Intrinsics.checkNotNullExpressionValue(entryM, "immutableEntry(...)");
        FAMILY_AND_FRIEND_UNMANAGED_TYPE_ENTRY = entryM;
        Map.Entry<String, String> entryM2 = q1.m(FAMILY_AND_FRIENDS_TYPE, FAMILY_AND_FRIENDS_MANAGED);
        Intrinsics.checkNotNullExpressionValue(entryM2, "immutableEntry(...)");
        FAMILY_AND_FRIEND_MANAGED_TYPE_ENTRY = entryM2;
        Map.Entry<String, String> entryM3 = q1.m(FAMILY_AND_FRIENDS_OWNER, FAMILY_AND_FRIENDS_UNOWNED);
        Intrinsics.checkNotNullExpressionValue(entryM3, "immutableEntry(...)");
        FAMILY_AND_FRIENDS_UNOWNED_MANAGED_GUEST = entryM3;
        Map.Entry<String, String> entryM4 = q1.m(FAMILY_AND_FRIENDS_OWNER, FAMILY_AND_FRIENDS_OWNED);
        Intrinsics.checkNotNullExpressionValue(entryM4, "immutableEntry(...)");
        FAMILY_AND_FRIENDS_OWNED_MANAGED_GUEST = entryM4;
    }

    private AnalyticsConstants() {
    }
}

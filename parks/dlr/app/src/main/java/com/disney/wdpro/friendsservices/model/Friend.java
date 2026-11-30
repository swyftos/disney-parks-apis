package com.disney.wdpro.friendsservices.model;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.model.dto.FriendDTO;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.google.common.base.t;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0016\u0018\u0000 a2\u00020\u00012\u00020\u00022\u00020\u0003:\u0004^_`aBu\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0001\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0018\u00010\u0011R\u00020\u0000\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014B\u0011\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0016B-\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\n\u0012\u0006\u0010\u0018\u001a\u00020\n\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0013\u0010\u001bJ\u0006\u0010;\u001a\u00020<J\b\u0010=\u001a\u00020<H\u0002J\u0006\u0010X\u001a\u00020EJ\u0006\u0010Y\u001a\u00020EJ\u0006\u0010Z\u001a\u00020EJ\u0006\u0010[\u001a\u00020EJ\b\u0010\\\u001a\u00020\u000eH\u0016J\u0006\u0010]\u001a\u00020\u0000R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u0010\u0016R \u0010\u0010\u001a\b\u0018\u00010\u0011R\u00020\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010'\"\u0004\b:\u0010)R\u0013\u0010>\u001a\u0004\u0018\u00010?8F¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0013\u0010B\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\bC\u0010'R\u0011\u0010D\u001a\u00020E8F¢\u0006\u0006\u001a\u0004\bD\u0010FR$\u0010H\u001a\u00020E2\u0006\u0010G\u001a\u00020E8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010F\"\u0004\bI\u0010JR\u0011\u0010K\u001a\u00020E8F¢\u0006\u0006\u001a\u0004\bK\u0010FR\u0011\u0010L\u001a\u00020E8F¢\u0006\u0006\u001a\u0004\bL\u0010FR\u0011\u0010M\u001a\u00020E8F¢\u0006\u0006\u001a\u0004\bM\u0010FR\u0011\u0010N\u001a\u00020E8F¢\u0006\u0006\u001a\u0004\bN\u0010FR\u0011\u0010O\u001a\u00020E8F¢\u0006\u0006\u001a\u0004\bO\u0010FR\u0011\u0010P\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\bQ\u0010'R\u0013\u0010R\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\bS\u0010'R\u0013\u0010T\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\bU\u0010'R\u0013\u0010V\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\bW\u0010'¨\u0006b"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/Friend;", "Lcom/disney/wdpro/friendsservices/model/Profile;", "Ljava/io/Serializable;", StringUtils.EMPTY, "accessClassification", "Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "accessClassificationTo", "groupClassification", "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "groupClassificationDescription", StringUtils.EMPTY, "photoPassClassificationType", "Lcom/disney/wdpro/friendsservices/model/SharePhotoPassClassificationType;", "age", StringUtils.EMPTY, "parentGuestProfile", "inviteState", "Lcom/disney/wdpro/friendsservices/model/Friend$InviteState;", "avatarLink", "<init>", "(Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;Ljava/lang/String;Lcom/disney/wdpro/friendsservices/model/SharePhotoPassClassificationType;ILcom/disney/wdpro/friendsservices/model/Profile;Lcom/disney/wdpro/friendsservices/model/Friend$InviteState;Ljava/lang/String;)V", "profile", "(Lcom/disney/wdpro/friendsservices/model/Profile;)V", "firstName", "lastName", GuestIdentifier.ID_TYPE_XID, "groupType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;)V", "getAccessClassification", "()Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "setAccessClassification", "(Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;)V", "getAccessClassificationTo", "setAccessClassificationTo", "getGroupClassification", "()Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "setGroupClassification", "(Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;)V", "getGroupClassificationDescription", "()Ljava/lang/String;", "setGroupClassificationDescription", "(Ljava/lang/String;)V", "getPhotoPassClassificationType", "()Lcom/disney/wdpro/friendsservices/model/SharePhotoPassClassificationType;", "setPhotoPassClassificationType", "(Lcom/disney/wdpro/friendsservices/model/SharePhotoPassClassificationType;)V", "getAge", "()I", "setAge", "(I)V", "getParentGuestProfile", "()Lcom/disney/wdpro/friendsservices/model/Profile;", "setParentGuestProfile", "getInviteState", "()Lcom/disney/wdpro/friendsservices/model/Friend$InviteState;", "setInviteState", "(Lcom/disney/wdpro/friendsservices/model/Friend$InviteState;)V", "getAvatarLink", "setAvatarLink", "toJSONObject", "Lorg/json/JSONObject;", "getProfileJSONObject", "dateOfBirthCalendar", "Ljava/util/Calendar;", "getDateOfBirthCalendar", "()Ljava/util/Calendar;", "dateOfBirthPrettyFormat", "getDateOfBirthPrettyFormat", "isPhotoPassPhotosShared", StringUtils.EMPTY, "()Z", "isFamilyMember", "isFamily", "setFamily", "(Z)V", "isFriend", "isTertiary", "isArchived", "isManaged", "isRegistered", "name", "getName", "parentSwid", "getParentSwid", "parentFirstName", "getParentFirstName", "parentLastName", "getParentLastName", "hasViewAll", "hasViewShared", "hasNoAccess", "hasManageViewAll", "calculateAge", "copy", "Links", "InviteState", "SortFriends", "Companion", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class Friend extends Profile implements Serializable, Cloneable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private AccessClassificationType accessClassification;

    @Nullable
    private AccessClassificationType accessClassificationTo;
    private int age;

    @Nullable
    private String avatarLink;

    @Nullable
    private GroupClassificationType groupClassification;

    @Nullable
    private String groupClassificationDescription;

    @Nullable
    private InviteState inviteState;

    @Nullable
    private Profile parentGuestProfile;

    @Nullable
    private SharePhotoPassClassificationType photoPassClassificationType;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u000eJ#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/Friend$Companion;", StringUtils.EMPTY, "<init>", "()V", "Lcom/disney/wdpro/friendsservices/model/Friend;", Constants.FRIEND, StringUtils.EMPTY, "Lcom/disney/wdpro/friendsservices/model/Invite;", "inviteList", StringUtils.EMPTY, "isPendingInvite", "(Lcom/disney/wdpro/friendsservices/model/Friend;Ljava/util/List;)Z", "invite", "isPendingInviteManagedFriend", "(Lcom/disney/wdpro/friendsservices/model/Friend;Lcom/disney/wdpro/friendsservices/model/Invite;)Z", "isPendingInviteRegisteredFriend", StringUtils.EMPTY, "xids", "Lcom/google/common/base/t;", "getFilterByIdPredicate", "(Ljava/util/List;)Lcom/google/common/base/t;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFriend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Friend.kt\ncom/disney/wdpro/friendsservices/model/Friend$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,333:1\n774#2:334\n865#2,2:335\n*S KotlinDebug\n*F\n+ 1 Friend.kt\ncom/disney/wdpro/friendsservices/model/Friend$Companion\n*L\n264#1:334\n264#1:335,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final t<Friend> getFilterByIdPredicate(@NotNull final List<String> xids) {
            Intrinsics.checkNotNullParameter(xids, "xids");
            return new t<Friend>() { // from class: com.disney.wdpro.friendsservices.model.Friend$Companion$getFilterByIdPredicate$1
                public boolean apply(Friend friend) {
                    String xid;
                    if (friend == null || (xid = friend.getXid()) == null) {
                        return false;
                    }
                    return xids.contains(xid);
                }
            };
        }

        @JvmStatic
        public final boolean isPendingInvite(@NotNull Friend friend, @NotNull List<? extends Invite> inviteList) {
            Intrinsics.checkNotNullParameter(friend, Constants.FRIEND);
            Intrinsics.checkNotNullParameter(inviteList, "inviteList");
            ArrayList arrayList = new ArrayList();
            for (Invite invite : inviteList) {
                if (Intrinsics.areEqual(invite.getStatus(), Invite.STATUS_PENDING)) {
                    if (friend.isManaged()) {
                        return Friend.INSTANCE.isPendingInviteManagedFriend(friend, invite);
                    }
                    if (friend.isRegistered()) {
                        return Friend.INSTANCE.isPendingInviteRegisteredFriend(friend, invite);
                    }
                }
            }
            return !arrayList.isEmpty();
        }

        @JvmStatic
        public final boolean isPendingInviteManagedFriend(@NotNull Friend friend, @NotNull Invite invite) {
            Intrinsics.checkNotNullParameter(friend, Constants.FRIEND);
            Intrinsics.checkNotNullParameter(invite, "invite");
            InviteState inviteState = friend.getInviteState();
            String invitationId = inviteState != null ? inviteState.getInvitationId() : null;
            if (invitationId != null && invitationId.length() != 0) {
                String invitationId2 = invite.getInvitationId();
                InviteState inviteState2 = friend.getInviteState();
                return Intrinsics.areEqual(invitationId2, inviteState2 != null ? inviteState2.getInvitationId() : null);
            }
            FriendDTO issuedTo = invite.getIssuedTo();
            if (Intrinsics.areEqual(issuedTo != null ? issuedTo.getGuestIdValue() : null, friend.getGuid())) {
                return true;
            }
            FriendDTO issuedTo2 = invite.getIssuedTo();
            return Intrinsics.areEqual(issuedTo2 != null ? issuedTo2.getGuid() : null, friend.getGuid());
        }

        @JvmStatic
        public final boolean isPendingInviteRegisteredFriend(@NotNull Friend friend, @NotNull Invite invite) {
            Intrinsics.checkNotNullParameter(friend, Constants.FRIEND);
            Intrinsics.checkNotNullParameter(invite, "invite");
            InviteState inviteState = friend.getInviteState();
            String invitationId = inviteState != null ? inviteState.getInvitationId() : null;
            if (invitationId != null && invitationId.length() != 0) {
                String invitationId2 = invite.getInvitationId();
                InviteState inviteState2 = friend.getInviteState();
                return Intrinsics.areEqual(invitationId2, inviteState2 != null ? inviteState2.getInvitationId() : null);
            }
            FriendDTO issuedTo = invite.getIssuedTo();
            if (Intrinsics.areEqual(issuedTo != null ? issuedTo.getGuestIdValue() : null, friend.getSwid())) {
                return true;
            }
            FriendDTO issuedTo2 = invite.getIssuedTo();
            return Intrinsics.areEqual(issuedTo2 != null ? issuedTo2.getSwid() : null, friend.getSwid());
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/Friend$SortFriends;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/friendsservices/model/Friend;", "Lkotlin/Comparator;", "profileXID", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;)V", GuestIdentifier.ID_TYPE_XID, "compare", StringUtils.EMPTY, "f1", "f2", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SortFriends implements Comparator<Friend> {

        @NotNull
        private String xid;

        public SortFriends(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "profileXID");
            this.xid = str;
        }

        @Override // java.util.Comparator
        public int compare(@NotNull Friend f1, @NotNull Friend f2) {
            String mepSerialNumber;
            Intrinsics.checkNotNullParameter(f1, "f1");
            Intrinsics.checkNotNullParameter(f2, "f2");
            if (Intrinsics.areEqual(this.xid, f1.getXid())) {
                return -1;
            }
            if (Intrinsics.areEqual(this.xid, f2.getXid())) {
                return 1;
            }
            String mepSerialNumber2 = f1.getMepSerialNumber();
            if (mepSerialNumber2 == null || mepSerialNumber2.length() == 0 || (mepSerialNumber = f2.getMepSerialNumber()) == null || mepSerialNumber.length() == 0) {
                String mepSerialNumber3 = f1.getMepSerialNumber();
                if (mepSerialNumber3 == null || mepSerialNumber3.length() == 0) {
                    return 1;
                }
                String mepSerialNumber4 = f2.getMepSerialNumber();
                if (mepSerialNumber4 == null || mepSerialNumber4.length() == 0) {
                    return -1;
                }
                return f1.getFirstName().compareTo(f2.getFirstName());
            }
            try {
                String mepSerialNumber5 = f1.getMepSerialNumber();
                Intrinsics.checkNotNull(mepSerialNumber5);
                int i = Integer.parseInt(mepSerialNumber5);
                String mepSerialNumber6 = f2.getMepSerialNumber();
                Intrinsics.checkNotNull(mepSerialNumber6);
                return Intrinsics.compare(i, Integer.parseInt(mepSerialNumber6));
            } catch (NumberFormatException e) {
                e.getMessage();
                return 0;
            }
        }
    }

    public Friend() {
        this(null, null, null, null, null, 0, null, null, null, 511, null);
    }

    @JvmStatic
    @NotNull
    public static final t<Friend> getFilterByIdPredicate(@NotNull List<String> list) {
        return INSTANCE.getFilterByIdPredicate(list);
    }

    private final JSONObject getProfileJSONObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("title", getTitle());
        jSONObject2.putOpt("firstName", getFirstName());
        jSONObject2.putOpt("middleName", getMiddleName());
        jSONObject2.putOpt("lastName", getLastName());
        jSONObject2.putOpt("suffix", getSuffix());
        Unit unit = Unit.INSTANCE;
        jSONObject.putOpt("name", jSONObject2);
        String dateOfBirth = getDateOfBirth();
        if (dateOfBirth == null || dateOfBirth.length() == 0) {
            jSONObject.putOpt("age", Integer.valueOf(this.age));
        } else {
            jSONObject.putOpt("dateOfBirth", getDateOfBirth());
        }
        String email = getEmail();
        if (email != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("[{\"type\":\"email\",\"details\":[{\"email\":\"%s\"}]}]", Arrays.copyOf(new Object[]{email}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            jSONObject.putOpt("contactInformations", new JSONArray(str));
        }
        return jSONObject;
    }

    @JvmStatic
    public static final boolean isPendingInvite(@NotNull Friend friend, @NotNull List<? extends Invite> list) {
        return INSTANCE.isPendingInvite(friend, list);
    }

    @JvmStatic
    public static final boolean isPendingInviteManagedFriend(@NotNull Friend friend, @NotNull Invite invite) {
        return INSTANCE.isPendingInviteManagedFriend(friend, invite);
    }

    @JvmStatic
    public static final boolean isPendingInviteRegisteredFriend(@NotNull Friend friend, @NotNull Invite invite) {
        return INSTANCE.isPendingInviteRegisteredFriend(friend, invite);
    }

    @Override // com.disney.wdpro.friendsservices.model.Profile
    public int calculateAge() {
        String dateOfBirth;
        return (this.age == -1 || !((dateOfBirth = getDateOfBirth()) == null || dateOfBirth.length() == 0)) ? super.calculateAge() : this.age;
    }

    @NotNull
    public /* bridge */ Object clone() {
        return super.clone();
    }

    @NotNull
    public final Friend copy() {
        Friend friend = new Friend(null, null, null, null, null, 0, null, null, null, 511, null);
        friend.setTitle(getTitle());
        friend.setFirstName(getFirstName());
        friend.setMiddleName(getMiddleName());
        friend.setLastName(getLastName());
        friend.setSuffix(getSuffix());
        friend.setDateOfBirth(getDateOfBirth());
        friend.age = this.age;
        friend.setGuestIdentifiers(getGuestIdentifiers());
        GroupClassificationType groupClassificationType = this.groupClassification;
        if (groupClassificationType != GroupClassificationType.UNKNOWN) {
            friend.groupClassification = groupClassificationType;
            friend.groupClassificationDescription = this.groupClassificationDescription;
        }
        if (getAvatar() != null) {
            friend.setAvatar(getAvatar());
        }
        friend.accessClassification = this.accessClassification;
        friend.parentGuestProfile = this.parentGuestProfile;
        return friend;
    }

    @Nullable
    public final AccessClassificationType getAccessClassification() {
        return this.accessClassification;
    }

    @Nullable
    public final AccessClassificationType getAccessClassificationTo() {
        return this.accessClassificationTo;
    }

    public final int getAge() {
        return this.age;
    }

    @Nullable
    public final String getAvatarLink() {
        return this.avatarLink;
    }

    @Nullable
    public final Calendar getDateOfBirthCalendar() {
        String dateOfBirth = getDateOfBirth();
        if (dateOfBirth != null && dateOfBirth.length() != 0) {
            try {
                Date date = Profile.INSTANCE.getSERVICE_DATE_FORMATTER().parse(getDateOfBirth());
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date);
                return calendar;
            } catch (ParseException unused) {
            }
        }
        return null;
    }

    @Nullable
    public final String getDateOfBirthPrettyFormat() {
        Calendar dateOfBirthCalendar = getDateOfBirthCalendar();
        if (dateOfBirthCalendar != null) {
            return Profile.INSTANCE.getDEFAULT_FORMATTER().format(dateOfBirthCalendar.getTime());
        }
        return null;
    }

    @Nullable
    public final GroupClassificationType getGroupClassification() {
        return this.groupClassification;
    }

    @Nullable
    public final String getGroupClassificationDescription() {
        return this.groupClassificationDescription;
    }

    @Nullable
    public final InviteState getInviteState() {
        return this.inviteState;
    }

    @NotNull
    public final String getName() {
        if (getFirstName().length() <= 0 || getLastName().length() <= 0) {
            if (getFirstName().length() > 0) {
                return getFirstName();
            }
            return getLastName().length() > 0 ? getLastName() : StringUtils.EMPTY;
        }
        return getFirstName() + StringUtils.SPACE + getLastName();
    }

    @Nullable
    public final String getParentFirstName() {
        Profile profile = this.parentGuestProfile;
        if (profile != null) {
            return profile.getFirstName();
        }
        return null;
    }

    @Nullable
    public final Profile getParentGuestProfile() {
        return this.parentGuestProfile;
    }

    @Nullable
    public final String getParentLastName() {
        Profile profile = this.parentGuestProfile;
        if (profile != null) {
            return profile.getLastName();
        }
        return null;
    }

    @Nullable
    public final String getParentSwid() {
        Profile profile = this.parentGuestProfile;
        if (profile != null) {
            return profile.getSwid();
        }
        return null;
    }

    @Nullable
    public final SharePhotoPassClassificationType getPhotoPassClassificationType() {
        return this.photoPassClassificationType;
    }

    public final boolean hasManageViewAll() {
        return this.accessClassification == AccessClassificationType.PLAN_MANAGE_VIEW_ALL;
    }

    public final boolean hasNoAccess() {
        return this.accessClassification == AccessClassificationType.NO_ACCESS;
    }

    public final boolean hasViewAll() {
        return this.accessClassification == AccessClassificationType.PLAN_VIEW_ALL;
    }

    public final boolean hasViewShared() {
        return this.accessClassification == AccessClassificationType.PLAN_VIEW_SHARED;
    }

    public final boolean isArchived() {
        return this.groupClassification == GroupClassificationType.ARCHIVE;
    }

    public final boolean isFamily() {
        return this.groupClassification == GroupClassificationType.TRAVELLING_PARTY;
    }

    public final boolean isFriend() {
        return this.groupClassification == GroupClassificationType.FRIENDS;
    }

    public final boolean isManaged() {
        return Intrinsics.areEqual(getGuestType(), ProfileType.MANAGED.getType());
    }

    public final boolean isPhotoPassPhotosShared() {
        return SharePhotoPassClassificationType.SHARE_MEDIA_DOWNLOAD == this.photoPassClassificationType && !isTertiary();
    }

    public final boolean isRegistered() {
        return Intrinsics.areEqual(getGuestType(), ProfileType.REGISTERED.getType());
    }

    public final boolean isTertiary() {
        return this.groupClassification == GroupClassificationType.TERTIARY;
    }

    public final void setAccessClassification(@Nullable AccessClassificationType accessClassificationType) {
        this.accessClassification = accessClassificationType;
    }

    public final void setAccessClassificationTo(@Nullable AccessClassificationType accessClassificationType) {
        this.accessClassificationTo = accessClassificationType;
    }

    public final void setAge(int i) {
        this.age = i;
    }

    public final void setAvatarLink(@Nullable String str) {
        this.avatarLink = str;
    }

    public final void setFamily(boolean z) {
        this.groupClassification = z ? GroupClassificationType.TRAVELLING_PARTY : GroupClassificationType.FRIENDS;
        this.groupClassificationDescription = null;
    }

    public final void setGroupClassification(@Nullable GroupClassificationType groupClassificationType) {
        this.groupClassification = groupClassificationType;
    }

    public final void setGroupClassificationDescription(@Nullable String str) {
        this.groupClassificationDescription = str;
    }

    public final void setInviteState(@Nullable InviteState inviteState) {
        this.inviteState = inviteState;
    }

    public final void setParentGuestProfile(@Nullable Profile profile) {
        this.parentGuestProfile = profile;
    }

    public final void setPhotoPassClassificationType(@Nullable SharePhotoPassClassificationType sharePhotoPassClassificationType) {
        this.photoPassClassificationType = sharePhotoPassClassificationType;
    }

    @NotNull
    public final JSONObject toJSONObject() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("profile", getProfileJSONObject());
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            GroupClassificationType groupClassificationType = this.groupClassification;
            jSONObject3.putOpt("name", groupClassificationType != null ? groupClassificationType.name() : null);
            Unit unit = Unit.INSTANCE;
            jSONObject2.putOpt("groupClassification", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            AccessClassificationType accessClassificationType = this.accessClassification;
            jSONObject4.putOpt("name", accessClassificationType != null ? accessClassificationType.name() : null);
            jSONObject2.putOpt("accessClassification", jSONObject4);
            jSONObject.putOpt("friendsAndFamily", jSONObject2);
            Avatar avatar = getAvatar();
            if (avatar != null) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.putOpt("avatarIdentifier", avatar.getId());
                jSONObject5.putOpt("favoriteCharacterIdentifier", avatar.getId());
                jSONObject.putOpt("preferences", jSONObject5);
            }
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/Friend$Links;", "Ljava/io/Serializable;", "avatarLink", "Ljava/util/TreeMap;", StringUtils.EMPTY, "<init>", "(Lcom/disney/wdpro/friendsservices/model/Friend;Ljava/util/TreeMap;)V", "getAvatarLink", "()Ljava/util/TreeMap;", "friendAvatarLink", "getFriendAvatarLink", "()Ljava/lang/String;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class Links implements Serializable {

        @SerializedName("wdproAvatar")
        @Nullable
        private final TreeMap<String, String> avatarLink;

        public Links(TreeMap<String, String> treeMap) {
            this.avatarLink = treeMap;
        }

        @Nullable
        public final TreeMap<String, String> getAvatarLink() {
            return this.avatarLink;
        }

        @Nullable
        public final String getFriendAvatarLink() {
            Map.Entry<String, String> entryFirstEntry;
            TreeMap<String, String> treeMap = this.avatarLink;
            if (treeMap == null || (entryFirstEntry = treeMap.firstEntry()) == null) {
                return null;
            }
            return entryFirstEntry.getValue();
        }

        public /* synthetic */ Links(Friend friend, TreeMap treeMap, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : treeMap);
        }
    }

    public Friend(@Nullable AccessClassificationType accessClassificationType, @Nullable AccessClassificationType accessClassificationType2, @Nullable GroupClassificationType groupClassificationType, @Nullable String str, @Nullable SharePhotoPassClassificationType sharePhotoPassClassificationType, int i, @Nullable Profile profile, @Nullable InviteState inviteState, @Nullable String str2) {
        super(null, null, null, null, null, null, null, 0, 0, false, null, false, false, null, 16383, null);
        this.accessClassification = accessClassificationType;
        this.accessClassificationTo = accessClassificationType2;
        this.groupClassification = groupClassificationType;
        this.groupClassificationDescription = str;
        this.photoPassClassificationType = sharePhotoPassClassificationType;
        this.age = i;
        this.parentGuestProfile = profile;
        this.inviteState = inviteState;
        this.avatarLink = str2;
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/Friend$InviteState;", "Ljava/io/Serializable;", "status", StringUtils.EMPTY, "invitationId", "<init>", "(Lcom/disney/wdpro/friendsservices/model/Friend;Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "getInvitationId", "setInvitationId", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class InviteState implements Serializable {

        @Nullable
        private String invitationId;

        @Nullable
        private String status;

        public InviteState(@Nullable String str, String str2) {
            this.status = str;
            this.invitationId = str2;
        }

        @Nullable
        public final String getInvitationId() {
            return this.invitationId;
        }

        @Nullable
        public final String getStatus() {
            return this.status;
        }

        public final void setInvitationId(@Nullable String str) {
            this.invitationId = str;
        }

        public final void setStatus(@Nullable String str) {
            this.status = str;
        }

        public /* synthetic */ InviteState(Friend friend, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    public /* synthetic */ Friend(AccessClassificationType accessClassificationType, AccessClassificationType accessClassificationType2, GroupClassificationType groupClassificationType, String str, SharePhotoPassClassificationType sharePhotoPassClassificationType, int i, Profile profile, InviteState inviteState, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? AccessClassificationType.PLAN_VIEW_ALL : accessClassificationType, (i2 & 2) != 0 ? null : accessClassificationType2, (i2 & 4) != 0 ? GroupClassificationType.TRAVELLING_PARTY : groupClassificationType, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? SharePhotoPassClassificationType.SHARE_MEDIA_NONE : sharePhotoPassClassificationType, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? null : profile, (i2 & 128) != 0 ? null : inviteState, (i2 & 256) != 0 ? null : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Friend(@NotNull Profile profile) {
        this(null, null, null, null, null, 0, null, null, null, 511, null);
        Intrinsics.checkNotNullParameter(profile, "profile");
        setTitle(profile.getTitle());
        setFirstName(profile.getFirstName());
        setMiddleName(profile.getMiddleName());
        setLastName(profile.getLastName());
        setSuffix(profile.getSuffix());
        setGuestType(profile.getGuestType());
        setGuid(profile.getGuid());
        setXid(profile.getXid());
        setSwid(profile.getSwid());
        setDateOfBirth(profile.getDateOfBirth());
        this.age = calculateAge();
        setAvatar(profile.getAvatar());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Friend(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable GroupClassificationType groupClassificationType) {
        this(null, null, null, null, null, 0, null, null, null, 511, null);
        Intrinsics.checkNotNullParameter(str, "firstName");
        Intrinsics.checkNotNullParameter(str2, "lastName");
        setFirstName(str);
        setLastName(str2);
        setXid(str3);
        this.groupClassification = groupClassificationType;
    }
}

package com.disney.wdpro.friendsservices.model;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.business.NotificationInviteOrMessage;
import com.disney.wdpro.friendsservices.model.dto.FriendDTO;
import com.disney.wdpro.httpclient.OptionalTypeAdapterFactory;
import com.google.common.base.t;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.logging.MessageValidator;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b3\b\u0016\u0018\u0000 P2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0002QPBÏ\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018B\u001b\b\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u0017\u0010\u001dJ\u0018\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\"\u0010#R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010$\u001a\u0004\b)\u0010&\"\u0004\b*\u0010(R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010$\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010$\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b/\u0010&\"\u0004\b0\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010$\u001a\u0004\b1\u0010&\"\u0004\b2\u0010(R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010$\u001a\u0004\b3\u0010&\"\u0004\b4\u0010(R$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010$\u001a\u0004\b5\u0010&\"\u0004\b6\u0010(R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00107\u001a\u0004\b<\u00109\"\u0004\b=\u0010;R$\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u00107\u001a\u0004\b>\u00109\"\u0004\b?\u0010;R$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010$\u001a\u0004\b@\u0010&\"\u0004\bA\u0010(R$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010$\u001a\u0004\bB\u0010&\"\u0004\bC\u0010(R(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010D\u001a\u0004\bI\u0010F\"\u0004\bJ\u0010HR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006R"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/Invite;", "Lcom/disney/wdpro/friendsservices/business/NotificationInviteOrMessage;", "", "", "invitationId", "acceptedDateTime", "accessClassificationCode", "accessClassificationDescription", "groupClassificationCode", "groupClassificationDescription", "invitationType", "issuedDateTime", "Lcom/disney/wdpro/friendsservices/model/dto/FriendDTO;", "issuedTo", "issuedBy", "fromManagedGuest", "relationshipClassification", "status", "", "shareClassificationCode", "shareClassificationDescription", "Ljava/util/Date;", "issuedTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/friendsservices/model/dto/FriendDTO;Lcom/disney/wdpro/friendsservices/model/dto/FriendDTO;Lcom/disney/wdpro/friendsservices/model/dto/FriendDTO;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Date;)V", "Lorg/json/JSONObject;", "json", "Lcom/disney/wdpro/commons/x;", "time", "(Lorg/json/JSONObject;Lcom/disney/wdpro/commons/x;)V", "other", "", "compareTo", "(Lcom/disney/wdpro/friendsservices/model/Invite;)I", "parseInvitationId", "(Lorg/json/JSONObject;)Ljava/lang/String;", "Ljava/lang/String;", "getInvitationId", "()Ljava/lang/String;", "setInvitationId", "(Ljava/lang/String;)V", "getAcceptedDateTime", "setAcceptedDateTime", "getAccessClassificationCode", "setAccessClassificationCode", "getAccessClassificationDescription", "setAccessClassificationDescription", "getGroupClassificationCode", "setGroupClassificationCode", "getGroupClassificationDescription", "setGroupClassificationDescription", "getInvitationType", "setInvitationType", "getIssuedDateTime", "setIssuedDateTime", "Lcom/disney/wdpro/friendsservices/model/dto/FriendDTO;", "getIssuedTo", "()Lcom/disney/wdpro/friendsservices/model/dto/FriendDTO;", "setIssuedTo", "(Lcom/disney/wdpro/friendsservices/model/dto/FriendDTO;)V", "getIssuedBy", "setIssuedBy", "getFromManagedGuest", "setFromManagedGuest", "getRelationshipClassification", "setRelationshipClassification", "getStatus", "setStatus", "Ljava/util/List;", "getShareClassificationCode", "()Ljava/util/List;", "setShareClassificationCode", "(Ljava/util/List;)V", "getShareClassificationDescription", "setShareClassificationDescription", "Ljava/util/Date;", "getIssuedTimestamp", "()Ljava/util/Date;", "setIssuedTimestamp", "(Ljava/util/Date;)V", "Companion", "InviteStatusPredicate", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public class Invite extends NotificationInviteOrMessage implements Comparable<Invite> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String STATUS_ACCEPTED = "Accepted";

    @NotNull
    public static final String STATUS_DECLINED = "Declined";

    @NotNull
    public static final String STATUS_PENDING = "Pending";

    @Nullable
    private String acceptedDateTime;

    @Nullable
    private String accessClassificationCode;

    @Nullable
    private String accessClassificationDescription;

    @Nullable
    private FriendDTO fromManagedGuest;

    @Nullable
    private String groupClassificationCode;

    @Nullable
    private String groupClassificationDescription;

    @Nullable
    private String invitationId;

    @Nullable
    private String invitationType;

    @Nullable
    private FriendDTO issuedBy;

    @Nullable
    private String issuedDateTime;

    @Nullable
    private Date issuedTimestamp;

    @Nullable
    private FriendDTO issuedTo;

    @Nullable
    private String relationshipClassification;

    @NotNull
    private List<String> shareClassificationCode;

    @NotNull
    private List<String> shareClassificationDescription;

    @Nullable
    private String status;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0003\u001a\u0004\b\u0006\u0010\u0007R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\n\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/Invite$Companion;", "", "<init>", "()V", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/friendsservices/model/Invite;", "getNewInvitePendingStatusPredicate", "()Lcom/google/common/base/t;", "getNewInvitePendingStatusPredicate$annotations", "newInvitePendingStatusPredicate", "getPendingInviteFilterPredicate", "getPendingInviteFilterPredicate$annotations", "pendingInviteFilterPredicate", "", "STATUS_PENDING", "Ljava/lang/String;", "STATUS_ACCEPTED", "STATUS_DECLINED", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getNewInvitePendingStatusPredicate$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getPendingInviteFilterPredicate$annotations() {
        }

        @NotNull
        public final t<Invite> getNewInvitePendingStatusPredicate() {
            return new InviteStatusPredicate(Invite.STATUS_PENDING);
        }

        @NotNull
        public final t<Invite> getPendingInviteFilterPredicate() {
            return new InviteStatusPredicate(Invite.STATUS_PENDING);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/Invite$InviteStatusPredicate;", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/friendsservices/model/Invite;", "", "status", "<init>", "(Ljava/lang/String;)V", "invite", "", "apply", "(Lcom/disney/wdpro/friendsservices/model/Invite;)Z", "Ljava/lang/String;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class InviteStatusPredicate implements t<Invite> {

        @NotNull
        private final String status;

        public InviteStatusPredicate(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "status");
            this.status = str;
        }

        public boolean apply(@Nullable Invite invite) {
            return Intrinsics.areEqual(this.status, invite != null ? invite.getStatus() : null);
        }
    }

    public Invite() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    @NotNull
    public static final t<Invite> getNewInvitePendingStatusPredicate() {
        return INSTANCE.getNewInvitePendingStatusPredicate();
    }

    @NotNull
    public static final t<Invite> getPendingInviteFilterPredicate() {
        return INSTANCE.getPendingInviteFilterPredicate();
    }

    @Nullable
    public final String getAcceptedDateTime() {
        return this.acceptedDateTime;
    }

    @Nullable
    public final String getAccessClassificationCode() {
        return this.accessClassificationCode;
    }

    @Nullable
    public final String getAccessClassificationDescription() {
        return this.accessClassificationDescription;
    }

    @Nullable
    public final FriendDTO getFromManagedGuest() {
        return this.fromManagedGuest;
    }

    @Nullable
    public final String getGroupClassificationCode() {
        return this.groupClassificationCode;
    }

    @Nullable
    public final String getGroupClassificationDescription() {
        return this.groupClassificationDescription;
    }

    @Nullable
    public final String getInvitationId() {
        return this.invitationId;
    }

    @Nullable
    public final String getInvitationType() {
        return this.invitationType;
    }

    @Nullable
    public final FriendDTO getIssuedBy() {
        return this.issuedBy;
    }

    @Nullable
    public final String getIssuedDateTime() {
        return this.issuedDateTime;
    }

    @Nullable
    public final Date getIssuedTimestamp() {
        return this.issuedTimestamp;
    }

    @Nullable
    public final FriendDTO getIssuedTo() {
        return this.issuedTo;
    }

    @Nullable
    public final String getRelationshipClassification() {
        return this.relationshipClassification;
    }

    @NotNull
    public final List<String> getShareClassificationCode() {
        return this.shareClassificationCode;
    }

    @NotNull
    public final List<String> getShareClassificationDescription() {
        return this.shareClassificationDescription;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String parseInvitationId(@Nullable JSONObject json) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString;
        List listSplit$default;
        if (json == null || (jSONObjectOptJSONObject = json.optJSONObject("links")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("self")) == null || (strOptString = jSONObjectOptJSONObject2.optString("href")) == null || (listSplit$default = StringsKt.split$default((CharSequence) strOptString, new String[]{"/"}, false, 0, 6, (Object) null)) == null) {
            return null;
        }
        return (String) CollectionsKt.last(listSplit$default);
    }

    public final void setAcceptedDateTime(@Nullable String str) {
        this.acceptedDateTime = str;
    }

    public final void setAccessClassificationCode(@Nullable String str) {
        this.accessClassificationCode = str;
    }

    public final void setAccessClassificationDescription(@Nullable String str) {
        this.accessClassificationDescription = str;
    }

    public final void setFromManagedGuest(@Nullable FriendDTO friendDTO) {
        this.fromManagedGuest = friendDTO;
    }

    public final void setGroupClassificationCode(@Nullable String str) {
        this.groupClassificationCode = str;
    }

    public final void setGroupClassificationDescription(@Nullable String str) {
        this.groupClassificationDescription = str;
    }

    public final void setInvitationId(@Nullable String str) {
        this.invitationId = str;
    }

    public final void setInvitationType(@Nullable String str) {
        this.invitationType = str;
    }

    public final void setIssuedBy(@Nullable FriendDTO friendDTO) {
        this.issuedBy = friendDTO;
    }

    public final void setIssuedDateTime(@Nullable String str) {
        this.issuedDateTime = str;
    }

    public final void setIssuedTimestamp(@Nullable Date date) {
        this.issuedTimestamp = date;
    }

    public final void setIssuedTo(@Nullable FriendDTO friendDTO) {
        this.issuedTo = friendDTO;
    }

    public final void setRelationshipClassification(@Nullable String str) {
        this.relationshipClassification = str;
    }

    public final void setShareClassificationCode(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.shareClassificationCode = list;
    }

    public final void setShareClassificationDescription(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.shareClassificationDescription = list;
    }

    public final void setStatus(@Nullable String str) {
        this.status = str;
    }

    public Invite(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable FriendDTO friendDTO, @Nullable FriendDTO friendDTO2, @Nullable FriendDTO friendDTO3, @Nullable String str9, @Nullable String str10, @NotNull List<String> list, @NotNull List<String> list2, @Nullable Date date) {
        Intrinsics.checkNotNullParameter(list, "shareClassificationCode");
        Intrinsics.checkNotNullParameter(list2, "shareClassificationDescription");
        this.invitationId = str;
        this.acceptedDateTime = str2;
        this.accessClassificationCode = str3;
        this.accessClassificationDescription = str4;
        this.groupClassificationCode = str5;
        this.groupClassificationDescription = str6;
        this.invitationType = str7;
        this.issuedDateTime = str8;
        this.issuedTo = friendDTO;
        this.issuedBy = friendDTO2;
        this.fromManagedGuest = friendDTO3;
        this.relationshipClassification = str9;
        this.status = str10;
        this.shareClassificationCode = list;
        this.shareClassificationDescription = list2;
        this.issuedTimestamp = date;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Invite other) {
        Intrinsics.checkNotNullParameter(other, "other");
        Date date = this.issuedTimestamp;
        Intrinsics.checkNotNull(date);
        return date.compareTo(other.issuedTimestamp);
    }

    public /* synthetic */ Invite(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, FriendDTO friendDTO, FriendDTO friendDTO2, FriendDTO friendDTO3, String str9, String str10, List list, List list2, Date date, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : friendDTO, (i & 512) != 0 ? null : friendDTO2, (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? null : friendDTO3, (i & 2048) != 0 ? null : str9, (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? null : str10, (i & 8192) != 0 ? new ArrayList() : list, (i & 16384) != 0 ? new ArrayList() : list2, (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : date);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:44:0x00a7  */
    public Invite(@Nullable JSONObject jSONObject, @NotNull x xVar) {
        Date date;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        JSONObject jSONObjectOptJSONObject6;
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.invitationId = parseInvitationId(jSONObject);
        FriendDTO friendDTO = null;
        this.acceptedDateTime = jSONObject != null ? jSONObject.optString("acceptedDateTime") : null;
        this.accessClassificationCode = jSONObject != null ? jSONObject.optString("accessClassificationCode") : null;
        this.accessClassificationDescription = jSONObject != null ? jSONObject.optString("accessClassificationDescription") : null;
        this.groupClassificationCode = jSONObject != null ? jSONObject.optString("groupClassificationCode") : null;
        this.groupClassificationDescription = jSONObject != null ? jSONObject.optString("groupClassificationDescription") : null;
        this.invitationType = jSONObject != null ? jSONObject.optString("invitationType") : null;
        this.issuedDateTime = jSONObject != null ? jSONObject.optString("issuedDateTime") : null;
        this.relationshipClassification = jSONObject != null ? jSONObject.optString("relationshipClassification") : null;
        this.status = jSONObject != null ? jSONObject.optString("status") : null;
        String str = this.issuedDateTime;
        if (str != null) {
            try {
                date = xVar.G().parse(str);
            } catch (ParseException unused) {
                date = null;
            }
            date = date == null ? new Date() : date;
        }
        this.issuedTimestamp = date;
        Gson gsonCreate = new GsonBuilder().registerTypeAdapterFactory(new OptionalTypeAdapterFactory()).create();
        if (jSONObject != null && (jSONObjectOptJSONObject4 = jSONObject.optJSONObject("issuedBy")) != null) {
            String string = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject4);
            FriendDTO friendDTO2 = (FriendDTO) (gsonCreate == null ? gsonCreate.fromJson(string, FriendDTO.class) : GsonInstrumentation.fromJson(gsonCreate, string, FriendDTO.class));
            if (friendDTO2 != null) {
                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject4.optJSONObject("links");
                friendDTO2.setLinks((jSONObjectOptJSONObject7 == null || (jSONObjectOptJSONObject5 = jSONObjectOptJSONObject7.optJSONObject("wdproAvatar")) == null) ? null : jSONObjectOptJSONObject5.optString("href"), (jSONObjectOptJSONObject7 == null || (jSONObjectOptJSONObject6 = jSONObjectOptJSONObject7.optJSONObject("self")) == null) ? null : jSONObjectOptJSONObject6.optString("href"));
            } else {
                friendDTO2 = null;
            }
            this.issuedBy = friendDTO2;
        }
        if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("issuedTo")) != null) {
            String string2 = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject2);
            FriendDTO friendDTO3 = (FriendDTO) (gsonCreate == null ? gsonCreate.fromJson(string2, FriendDTO.class) : GsonInstrumentation.fromJson(gsonCreate, string2, FriendDTO.class));
            if (friendDTO3 != null) {
                JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject2.optJSONObject("links");
                friendDTO3.setLinks(null, (jSONObjectOptJSONObject8 == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject8.optJSONObject("self")) == null) ? null : jSONObjectOptJSONObject3.optString("href"));
                friendDTO = friendDTO3;
            }
            this.issuedTo = friendDTO;
        }
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("fromManagedGuest")) != null) {
            String string3 = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject);
            this.fromManagedGuest = (FriendDTO) (gsonCreate == null ? gsonCreate.fromJson(string3, FriendDTO.class) : GsonInstrumentation.fromJson(gsonCreate, string3, FriendDTO.class));
        }
        if (jSONObject != null && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("shareClassificationCode")) != null) {
            int length = jSONArrayOptJSONArray2.length();
            for (int i = 0; i < length; i++) {
                List<String> list = this.shareClassificationCode;
                String strOptString = jSONArrayOptJSONArray2.optString(i);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                list.add(strOptString);
            }
        }
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("shareClassificationDescription")) == null) {
            return;
        }
        int length2 = jSONArrayOptJSONArray.length();
        for (int i2 = 0; i2 < length2; i2++) {
            List<String> list2 = this.shareClassificationDescription;
            String strOptString2 = jSONArrayOptJSONArray.optString(i2);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            list2.add(strOptString2);
        }
    }
}

package com.disney.wdpro.friendsservices.model;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b;\u0018\u00002\u00020\u0001:\u0001WBé\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010U\u001a\u0004\u0018\u00010\u00052\u0006\u0010V\u001a\u00020\u0005H\u0002R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010%\"\u0004\b)\u0010'R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010%\"\u0004\b+\u0010'R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010%\"\u0004\b/\u0010'R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010%\"\u0004\b1\u0010'R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010%\"\u0004\b3\u0010'R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010%\"\u0004\b5\u0010'R \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010%\"\u0004\b7\u0010'R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010%\"\u0004\b=\u0010'R \u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR \u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER&\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010J\"\u0004\bK\u0010LR\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010M\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\bN\u0010%R\u0011\u0010O\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bP\u0010%R\u0013\u0010Q\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\bR\u0010%R\u0013\u0010S\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\bT\u0010%¨\u0006X"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/ConnectedFriend;", "Ljava/io/Serializable;", "personName", "Lcom/disney/wdpro/friendsservices/model/PersonName;", "fullName", "", "age", "avatarId", "dateOfBirth", "managedByName", "managedBySwid", "avatarUrl", "favoriteCharacter", "invitationId", "status", "Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "issuedDateTime", "accessClassification", "Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "groupClassification", "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "photoPassClassificationType", "", "Lcom/disney/wdpro/friendsservices/model/SharePhotoPassClassificationType;", "guestIdentifiers", "Lcom/disney/wdpro/friendsservices/model/ConnectedFriend$GuestIdentifiers;", "isQrCodeEligible", "", "requestedGuestIdentifiers", "Lcom/disney/wdpro/friendsservices/model/GuestIdentifier;", "<init>", "(Lcom/disney/wdpro/friendsservices/model/PersonName;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;Ljava/lang/String;Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;Ljava/util/List;Lcom/disney/wdpro/friendsservices/model/ConnectedFriend$GuestIdentifiers;ZLjava/util/List;)V", "getPersonName", "()Lcom/disney/wdpro/friendsservices/model/PersonName;", "setPersonName", "(Lcom/disney/wdpro/friendsservices/model/PersonName;)V", "getFullName", "()Ljava/lang/String;", "setFullName", "(Ljava/lang/String;)V", "getAge", "setAge", "getAvatarId", "setAvatarId", "getDateOfBirth", "setDateOfBirth", "getManagedByName", "setManagedByName", "getManagedBySwid", "setManagedBySwid", "getAvatarUrl", "setAvatarUrl", "getFavoriteCharacter", "setFavoriteCharacter", "getInvitationId", "setInvitationId", "getStatus", "()Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "setStatus", "(Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;)V", "getIssuedDateTime", "setIssuedDateTime", "getAccessClassification", "()Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", "setAccessClassification", "(Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;)V", "getGroupClassification", "()Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "setGroupClassification", "(Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;)V", "getPhotoPassClassificationType", "()Ljava/util/List;", "setPhotoPassClassificationType", "(Ljava/util/List;)V", "()Z", "setQrCodeEligible", "(Z)V", "childSwid", "getChildSwid", GuestIdentifier.ID_TYPE_XID, "getXid", "swid", "getSwid", "guid", "getGuid", "getRequestGuestIdentifier", AnalyticsAttribute.TYPE_ATTRIBUTE, "GuestIdentifiers", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectedFriend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectedFriend.kt\ncom/disney/wdpro/friendsservices/model/ConnectedFriend\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
public final class ConnectedFriend implements Serializable {

    @SerializedName("accessClassificationCode")
    @Nullable
    private AccessClassificationType accessClassification;

    @Nullable
    private String age;

    @Nullable
    private String avatarId;

    @Nullable
    private String avatarUrl;

    @Nullable
    private String dateOfBirth;

    @Nullable
    private String favoriteCharacter;

    @Nullable
    private String fullName;

    @SerializedName("groupClassificationCode")
    @Nullable
    private GroupClassificationType groupClassification;

    @Nullable
    private GuestIdentifiers guestIdentifiers;

    @SerializedName("invitation-id")
    @Nullable
    private String invitationId;

    @SerializedName("qrCodeEligible")
    private boolean isQrCodeEligible;

    @Nullable
    private String issuedDateTime;

    @Nullable
    private String managedByName;

    @Nullable
    private String managedBySwid;

    @SerializedName("name")
    @Nullable
    private PersonName personName;

    @SerializedName("shareClassificationCode")
    @Nullable
    private List<? extends SharePhotoPassClassificationType> photoPassClassificationType;

    @Nullable
    private final List<GuestIdentifier> requestedGuestIdentifiers;

    @Nullable
    private FriendConnectionStatus status;

    public ConnectedFriend() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 262143, null);
    }

    private final String getRequestGuestIdentifier(String type) {
        Object next;
        List<GuestIdentifier> list = this.requestedGuestIdentifiers;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((GuestIdentifier) next).getType(), GuestIdentifier.ID_TYPE_CHILD_SWID));
            GuestIdentifier guestIdentifier = (GuestIdentifier) next;
            if (guestIdentifier != null) {
                return guestIdentifier.getValue();
            }
        }
        return null;
    }

    @Nullable
    public final AccessClassificationType getAccessClassification() {
        return this.accessClassification;
    }

    @Nullable
    public final String getAge() {
        return this.age;
    }

    @Nullable
    public final String getAvatarId() {
        return this.avatarId;
    }

    @Nullable
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    @Nullable
    public final String getChildSwid() {
        return getRequestGuestIdentifier(GuestIdentifier.ID_TYPE_CHILD_SWID);
    }

    @Nullable
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    @Nullable
    public final String getFavoriteCharacter() {
        return this.favoriteCharacter;
    }

    @Nullable
    public final String getFullName() {
        return this.fullName;
    }

    @Nullable
    public final GroupClassificationType getGroupClassification() {
        return this.groupClassification;
    }

    @Nullable
    public final String getGuid() {
        GuestIdentifiers guestIdentifiers = this.guestIdentifiers;
        if (guestIdentifiers != null) {
            return guestIdentifiers.getGuid();
        }
        return null;
    }

    @Nullable
    public final String getInvitationId() {
        return this.invitationId;
    }

    @Nullable
    public final String getIssuedDateTime() {
        return this.issuedDateTime;
    }

    @Nullable
    public final String getManagedByName() {
        return this.managedByName;
    }

    @Nullable
    public final String getManagedBySwid() {
        return this.managedBySwid;
    }

    @Nullable
    public final PersonName getPersonName() {
        return this.personName;
    }

    @Nullable
    public final List<SharePhotoPassClassificationType> getPhotoPassClassificationType() {
        return this.photoPassClassificationType;
    }

    @Nullable
    public final FriendConnectionStatus getStatus() {
        return this.status;
    }

    @Nullable
    public final String getSwid() {
        GuestIdentifiers guestIdentifiers = this.guestIdentifiers;
        if (guestIdentifiers != null) {
            return guestIdentifiers.getSwid();
        }
        return null;
    }

    @NotNull
    public final String getXid() {
        GuestIdentifiers guestIdentifiers = this.guestIdentifiers;
        Intrinsics.checkNotNull(guestIdentifiers);
        return guestIdentifiers.getXid();
    }

    /* JADX INFO: renamed from: isQrCodeEligible, reason: from getter */
    public final boolean getIsQrCodeEligible() {
        return this.isQrCodeEligible;
    }

    public final void setAccessClassification(@Nullable AccessClassificationType accessClassificationType) {
        this.accessClassification = accessClassificationType;
    }

    public final void setAge(@Nullable String str) {
        this.age = str;
    }

    public final void setAvatarId(@Nullable String str) {
        this.avatarId = str;
    }

    public final void setAvatarUrl(@Nullable String str) {
        this.avatarUrl = str;
    }

    public final void setDateOfBirth(@Nullable String str) {
        this.dateOfBirth = str;
    }

    public final void setFavoriteCharacter(@Nullable String str) {
        this.favoriteCharacter = str;
    }

    public final void setFullName(@Nullable String str) {
        this.fullName = str;
    }

    public final void setGroupClassification(@Nullable GroupClassificationType groupClassificationType) {
        this.groupClassification = groupClassificationType;
    }

    public final void setInvitationId(@Nullable String str) {
        this.invitationId = str;
    }

    public final void setIssuedDateTime(@Nullable String str) {
        this.issuedDateTime = str;
    }

    public final void setManagedByName(@Nullable String str) {
        this.managedByName = str;
    }

    public final void setManagedBySwid(@Nullable String str) {
        this.managedBySwid = str;
    }

    public final void setPersonName(@Nullable PersonName personName) {
        this.personName = personName;
    }

    public final void setPhotoPassClassificationType(@Nullable List<? extends SharePhotoPassClassificationType> list) {
        this.photoPassClassificationType = list;
    }

    public final void setQrCodeEligible(boolean z) {
        this.isQrCodeEligible = z;
    }

    public final void setStatus(@Nullable FriendConnectionStatus friendConnectionStatus) {
        this.status = friendConnectionStatus;
    }

    public ConnectedFriend(@Nullable PersonName personName, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable FriendConnectionStatus friendConnectionStatus, @Nullable String str10, @Nullable AccessClassificationType accessClassificationType, @Nullable GroupClassificationType groupClassificationType, @Nullable List<? extends SharePhotoPassClassificationType> list, @Nullable GuestIdentifiers guestIdentifiers, boolean z, @Nullable List<GuestIdentifier> list2) {
        this.personName = personName;
        this.fullName = str;
        this.age = str2;
        this.avatarId = str3;
        this.dateOfBirth = str4;
        this.managedByName = str5;
        this.managedBySwid = str6;
        this.avatarUrl = str7;
        this.favoriteCharacter = str8;
        this.invitationId = str9;
        this.status = friendConnectionStatus;
        this.issuedDateTime = str10;
        this.accessClassification = accessClassificationType;
        this.groupClassification = groupClassificationType;
        this.photoPassClassificationType = list;
        this.guestIdentifiers = guestIdentifiers;
        this.isQrCodeEligible = z;
        this.requestedGuestIdentifiers = list2;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\t\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/ConnectedFriend$GuestIdentifiers;", "", GuestIdentifier.ID_TYPE_XID, "", "guid", "swid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getXid", "()Ljava/lang/String;", "getGuid", "setGuid", "(Ljava/lang/String;)V", "getSwid", "setSwid", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GuestIdentifiers {

        @Nullable
        private String guid;

        @Nullable
        private String swid;

        @NotNull
        private final String xid;

        public GuestIdentifiers(@NotNull String str, @Nullable String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(str, GuestIdentifier.ID_TYPE_XID);
            this.xid = str;
            this.guid = str2;
            this.swid = str3;
        }

        public static /* synthetic */ GuestIdentifiers copy$default(GuestIdentifiers guestIdentifiers, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = guestIdentifiers.xid;
            }
            if ((i & 2) != 0) {
                str2 = guestIdentifiers.guid;
            }
            if ((i & 4) != 0) {
                str3 = guestIdentifiers.swid;
            }
            return guestIdentifiers.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getXid() {
            return this.xid;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGuid() {
            return this.guid;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSwid() {
            return this.swid;
        }

        @NotNull
        public final GuestIdentifiers copy(@NotNull String xid, @Nullable String guid, @Nullable String swid) {
            Intrinsics.checkNotNullParameter(xid, GuestIdentifier.ID_TYPE_XID);
            return new GuestIdentifiers(xid, guid, swid);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuestIdentifiers)) {
                return false;
            }
            GuestIdentifiers guestIdentifiers = (GuestIdentifiers) other;
            return Intrinsics.areEqual(this.xid, guestIdentifiers.xid) && Intrinsics.areEqual(this.guid, guestIdentifiers.guid) && Intrinsics.areEqual(this.swid, guestIdentifiers.swid);
        }

        @Nullable
        public final String getGuid() {
            return this.guid;
        }

        @Nullable
        public final String getSwid() {
            return this.swid;
        }

        @NotNull
        public final String getXid() {
            return this.xid;
        }

        public int hashCode() {
            int iHashCode = this.xid.hashCode() * 31;
            String str = this.guid;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.swid;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final void setGuid(@Nullable String str) {
            this.guid = str;
        }

        public final void setSwid(@Nullable String str) {
            this.swid = str;
        }

        @NotNull
        public String toString() {
            return "GuestIdentifiers(xid=" + this.xid + ", guid=" + this.guid + ", swid=" + this.swid + ")";
        }

        public /* synthetic */ GuestIdentifiers(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }
    }

    public /* synthetic */ ConnectedFriend(PersonName personName, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, FriendConnectionStatus friendConnectionStatus, String str10, AccessClassificationType accessClassificationType, GroupClassificationType groupClassificationType, List list, GuestIdentifiers guestIdentifiers, boolean z, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : personName, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? null : str9, (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? null : friendConnectionStatus, (i & 2048) != 0 ? null : str10, (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? null : accessClassificationType, (i & 8192) != 0 ? null : groupClassificationType, (i & 16384) != 0 ? null : list, (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : guestIdentifiers, (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? false : z, (i & 131072) != 0 ? null : list2);
    }
}

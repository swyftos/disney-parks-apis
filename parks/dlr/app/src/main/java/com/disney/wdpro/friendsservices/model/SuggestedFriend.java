package com.disney.wdpro.friendsservices.model;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÂ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÂ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÂ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÂ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÂ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001aJ¨\u0001\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001aJ\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b+\u0010,R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u001a\"\u0004\b/\u00100R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0005\u00101R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0006\u00101R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u00102\u001a\u0004\b3\u0010\u001c\"\u0004\b4\u00105R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010-\u001a\u0004\b6\u0010\u001a\"\u0004\b7\u00100R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010-\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u00100R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010:\u001a\u0004\b;\u0010 \"\u0004\b<\u0010=R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010-\u001a\u0004\b>\u0010\u001a\"\u0004\b?\u00100R\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u00101R\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u00101R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00101R(\u0010C\u001a\u0004\u0018\u00010\u00022\b\u0010@\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010\u001a\"\u0004\bB\u00100R(\u0010F\u001a\u0004\u0018\u00010\u00022\b\u0010@\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bD\u0010\u001a\"\u0004\bE\u00100R(\u0010I\u001a\u0004\u0018\u00010\u00022\b\u0010@\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bG\u0010\u001a\"\u0004\bH\u00100R(\u0010L\u001a\u0004\u0018\u00010\u00022\b\u0010@\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010\u001a\"\u0004\bK\u00100R(\u0010O\u001a\u0004\u0018\u00010\u00022\b\u0010@\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010\u001a\"\u0004\bN\u00100¨\u0006P"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/SuggestedFriend;", "Ljava/io/Serializable;", StringUtils.EMPTY, GuestIdentifier.ID_TYPE_XID, "Lcom/google/common/base/p;", "swidOptional", "guidOptional", "Lcom/disney/wdpro/friendsservices/model/PersonName;", "personName", "fullName", "age", "Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "status", "avatarId", "managedByNameOptional", "managedBySwidOptional", "avatarUrlOptional", "<init>", "(Ljava/lang/String;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/disney/wdpro/friendsservices/model/PersonName;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;Ljava/lang/String;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;)V", "component2", "()Lcom/google/common/base/p;", "component3", "component9", "component10", "component11", "component1", "()Ljava/lang/String;", "component4", "()Lcom/disney/wdpro/friendsservices/model/PersonName;", "component5", "component6", "component7", "()Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "component8", "copy", "(Ljava/lang/String;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/disney/wdpro/friendsservices/model/PersonName;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;Ljava/lang/String;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;)Lcom/disney/wdpro/friendsservices/model/SuggestedFriend;", "toString", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getXid", "setXid", "(Ljava/lang/String;)V", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/friendsservices/model/PersonName;", "getPersonName", "setPersonName", "(Lcom/disney/wdpro/friendsservices/model/PersonName;)V", "getFullName", "setFullName", "getAge", "setAge", "Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;", "getStatus", "setStatus", "(Lcom/disney/wdpro/friendsservices/model/FriendConnectionStatus;)V", "getAvatarId", "setAvatarId", "value", "getSwid", "setSwid", "swid", "getGuid", "setGuid", GuestIdentifier.ID_TYPE_GUID, "getManagedByName", "setManagedByName", "managedByName", "getManagedBySwid", "setManagedBySwid", "managedBySwid", "getAvatarUrl", "setAvatarUrl", "avatarUrl", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SuggestedFriend implements Serializable {

    @Nullable
    private String age;

    @Nullable
    private String avatarId;

    @NotNull
    private p<String> avatarUrlOptional;

    @Nullable
    private String fullName;

    @SerializedName(GuestIdentifier.ID_TYPE_GUID)
    @NotNull
    private p<String> guidOptional;

    @SerializedName("managedByName")
    @NotNull
    private p<String> managedByNameOptional;

    @SerializedName("managedBySwid")
    @NotNull
    private p<String> managedBySwidOptional;

    @SerializedName("name")
    @Nullable
    private PersonName personName;

    @Nullable
    private FriendConnectionStatus status;

    @SerializedName("swid")
    @NotNull
    private p<String> swidOptional;

    @Nullable
    private String xid;

    public SuggestedFriend() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    private final p<String> component10() {
        return this.managedBySwidOptional;
    }

    private final p<String> component11() {
        return this.avatarUrlOptional;
    }

    private final p<String> component2() {
        return this.swidOptional;
    }

    private final p<String> component3() {
        return this.guidOptional;
    }

    private final p<String> component9() {
        return this.managedByNameOptional;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SuggestedFriend copy$default(SuggestedFriend suggestedFriend, String str, p pVar, p pVar2, PersonName personName, String str2, String str3, FriendConnectionStatus friendConnectionStatus, String str4, p pVar3, p pVar4, p pVar5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = suggestedFriend.xid;
        }
        if ((i & 2) != 0) {
            pVar = suggestedFriend.swidOptional;
        }
        if ((i & 4) != 0) {
            pVar2 = suggestedFriend.guidOptional;
        }
        if ((i & 8) != 0) {
            personName = suggestedFriend.personName;
        }
        if ((i & 16) != 0) {
            str2 = suggestedFriend.fullName;
        }
        if ((i & 32) != 0) {
            str3 = suggestedFriend.age;
        }
        if ((i & 64) != 0) {
            friendConnectionStatus = suggestedFriend.status;
        }
        if ((i & 128) != 0) {
            str4 = suggestedFriend.avatarId;
        }
        if ((i & 256) != 0) {
            pVar3 = suggestedFriend.managedByNameOptional;
        }
        if ((i & 512) != 0) {
            pVar4 = suggestedFriend.managedBySwidOptional;
        }
        if ((i & 1024) != 0) {
            pVar5 = suggestedFriend.avatarUrlOptional;
        }
        p pVar6 = pVar4;
        p pVar7 = pVar5;
        String str5 = str4;
        p pVar8 = pVar3;
        String str6 = str3;
        FriendConnectionStatus friendConnectionStatus2 = friendConnectionStatus;
        String str7 = str2;
        p pVar9 = pVar2;
        return suggestedFriend.copy(str, pVar, pVar9, personName, str7, str6, friendConnectionStatus2, str5, pVar8, pVar6, pVar7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getXid() {
        return this.xid;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PersonName getPersonName() {
        return this.personName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFullName() {
        return this.fullName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAge() {
        return this.age;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FriendConnectionStatus getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAvatarId() {
        return this.avatarId;
    }

    @NotNull
    public final SuggestedFriend copy(@Nullable String xid, @NotNull p<String> swidOptional, @NotNull p<String> guidOptional, @Nullable PersonName personName, @Nullable String fullName, @Nullable String age, @Nullable FriendConnectionStatus status, @Nullable String avatarId, @NotNull p<String> managedByNameOptional, @NotNull p<String> managedBySwidOptional, @NotNull p<String> avatarUrlOptional) {
        Intrinsics.checkNotNullParameter(swidOptional, "swidOptional");
        Intrinsics.checkNotNullParameter(guidOptional, "guidOptional");
        Intrinsics.checkNotNullParameter(managedByNameOptional, "managedByNameOptional");
        Intrinsics.checkNotNullParameter(managedBySwidOptional, "managedBySwidOptional");
        Intrinsics.checkNotNullParameter(avatarUrlOptional, "avatarUrlOptional");
        return new SuggestedFriend(xid, swidOptional, guidOptional, personName, fullName, age, status, avatarId, managedByNameOptional, managedBySwidOptional, avatarUrlOptional);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestedFriend)) {
            return false;
        }
        SuggestedFriend suggestedFriend = (SuggestedFriend) other;
        return Intrinsics.areEqual(this.xid, suggestedFriend.xid) && Intrinsics.areEqual(this.swidOptional, suggestedFriend.swidOptional) && Intrinsics.areEqual(this.guidOptional, suggestedFriend.guidOptional) && Intrinsics.areEqual(this.personName, suggestedFriend.personName) && Intrinsics.areEqual(this.fullName, suggestedFriend.fullName) && Intrinsics.areEqual(this.age, suggestedFriend.age) && this.status == suggestedFriend.status && Intrinsics.areEqual(this.avatarId, suggestedFriend.avatarId) && Intrinsics.areEqual(this.managedByNameOptional, suggestedFriend.managedByNameOptional) && Intrinsics.areEqual(this.managedBySwidOptional, suggestedFriend.managedBySwidOptional) && Intrinsics.areEqual(this.avatarUrlOptional, suggestedFriend.avatarUrlOptional);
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
        return (String) this.avatarUrlOptional.h();
    }

    @Nullable
    public final String getFullName() {
        return this.fullName;
    }

    @Nullable
    public final String getGuid() {
        return (String) this.guidOptional.h();
    }

    @Nullable
    public final String getManagedByName() {
        return (String) this.managedByNameOptional.h();
    }

    @Nullable
    public final String getManagedBySwid() {
        return (String) this.managedBySwidOptional.h();
    }

    @Nullable
    public final PersonName getPersonName() {
        return this.personName;
    }

    @Nullable
    public final FriendConnectionStatus getStatus() {
        return this.status;
    }

    @Nullable
    public final String getSwid() {
        return (String) this.swidOptional.h();
    }

    @Nullable
    public final String getXid() {
        return this.xid;
    }

    public int hashCode() {
        String str = this.xid;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.swidOptional.hashCode()) * 31) + this.guidOptional.hashCode()) * 31;
        PersonName personName = this.personName;
        int iHashCode2 = (iHashCode + (personName == null ? 0 : personName.hashCode())) * 31;
        String str2 = this.fullName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.age;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FriendConnectionStatus friendConnectionStatus = this.status;
        int iHashCode5 = (iHashCode4 + (friendConnectionStatus == null ? 0 : friendConnectionStatus.hashCode())) * 31;
        String str4 = this.avatarId;
        return ((((((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.managedByNameOptional.hashCode()) * 31) + this.managedBySwidOptional.hashCode()) * 31) + this.avatarUrlOptional.hashCode();
    }

    public final void setAge(@Nullable String str) {
        this.age = str;
    }

    public final void setAvatarId(@Nullable String str) {
        this.avatarId = str;
    }

    public final void setAvatarUrl(@Nullable String str) {
        p<String> pVarB = p.b(str);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        this.avatarUrlOptional = pVarB;
    }

    public final void setFullName(@Nullable String str) {
        this.fullName = str;
    }

    public final void setGuid(@Nullable String str) {
        p<String> pVarB = p.b(str);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        this.guidOptional = pVarB;
    }

    public final void setManagedByName(@Nullable String str) {
        p<String> pVarB = p.b(str);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        this.managedByNameOptional = pVarB;
    }

    public final void setManagedBySwid(@Nullable String str) {
        p<String> pVarB = p.b(str);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        this.managedBySwidOptional = pVarB;
    }

    public final void setPersonName(@Nullable PersonName personName) {
        this.personName = personName;
    }

    public final void setStatus(@Nullable FriendConnectionStatus friendConnectionStatus) {
        this.status = friendConnectionStatus;
    }

    public final void setSwid(@Nullable String str) {
        p<String> pVarB = p.b(str);
        Intrinsics.checkNotNullExpressionValue(pVarB, "fromNullable(...)");
        this.swidOptional = pVarB;
    }

    public final void setXid(@Nullable String str) {
        this.xid = str;
    }

    @NotNull
    public String toString() {
        return "SuggestedFriend(xid=" + this.xid + ", swidOptional=" + this.swidOptional + ", guidOptional=" + this.guidOptional + ", personName=" + this.personName + ", fullName=" + this.fullName + ", age=" + this.age + ", status=" + this.status + ", avatarId=" + this.avatarId + ", managedByNameOptional=" + this.managedByNameOptional + ", managedBySwidOptional=" + this.managedBySwidOptional + ", avatarUrlOptional=" + this.avatarUrlOptional + ")";
    }

    public SuggestedFriend(@Nullable String str, @NotNull p<String> pVar, @NotNull p<String> pVar2, @Nullable PersonName personName, @Nullable String str2, @Nullable String str3, @Nullable FriendConnectionStatus friendConnectionStatus, @Nullable String str4, @NotNull p<String> pVar3, @NotNull p<String> pVar4, @NotNull p<String> pVar5) {
        Intrinsics.checkNotNullParameter(pVar, "swidOptional");
        Intrinsics.checkNotNullParameter(pVar2, "guidOptional");
        Intrinsics.checkNotNullParameter(pVar3, "managedByNameOptional");
        Intrinsics.checkNotNullParameter(pVar4, "managedBySwidOptional");
        Intrinsics.checkNotNullParameter(pVar5, "avatarUrlOptional");
        this.xid = str;
        this.swidOptional = pVar;
        this.guidOptional = pVar2;
        this.personName = personName;
        this.fullName = str2;
        this.age = str3;
        this.status = friendConnectionStatus;
        this.avatarId = str4;
        this.managedByNameOptional = pVar3;
        this.managedBySwidOptional = pVar4;
        this.avatarUrlOptional = pVar5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SuggestedFriend(String str, p pVar, p pVar2, PersonName personName, String str2, String str3, FriendConnectionStatus friendConnectionStatus, String str4, p pVar3, p pVar4, p pVar5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            pVar = p.a();
            Intrinsics.checkNotNullExpressionValue(pVar, "absent(...)");
        }
        if ((i & 4) != 0) {
            pVar2 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVar2, "absent(...)");
        }
        personName = (i & 8) != 0 ? null : personName;
        str2 = (i & 16) != 0 ? null : str2;
        str3 = (i & 32) != 0 ? null : str3;
        friendConnectionStatus = (i & 64) != 0 ? null : friendConnectionStatus;
        str4 = (i & 128) != 0 ? null : str4;
        if ((i & 256) != 0) {
            pVar3 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVar3, "absent(...)");
        }
        if ((i & 512) != 0) {
            pVar4 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVar4, "absent(...)");
        }
        if ((i & 1024) != 0) {
            pVar5 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVar5, "absent(...)");
        }
        this(str, pVar, pVar2, personName, str2, str3, friendConnectionStatus, str4, pVar3, pVar4, pVar5);
    }
}

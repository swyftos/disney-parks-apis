package com.disney.wdpro.friendsservices.model;

import com.disney.wdpro.friendsservices.model.dto.AccessClassificationTypeToDTO;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\r\u001a\u00020\u000eJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÂ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÂ\u0003J3\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0010HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/FriendIdentifier;", StringUtils.EMPTY, "groupClassification", "Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "accessClassificationTo", "Lcom/disney/wdpro/friendsservices/model/dto/AccessClassificationTypeToDTO;", "guestIdentifiers", StringUtils.EMPTY, "Lcom/disney/wdpro/friendsservices/model/GuestIdentifier;", "<init>", "(Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;Lcom/disney/wdpro/friendsservices/model/dto/AccessClassificationTypeToDTO;Ljava/util/List;)V", "getGroupClassification", "()Lcom/disney/wdpro/friendsservices/model/GroupClassificationType;", "getAccessClassificationTo", "Lcom/disney/wdpro/friendsservices/model/AccessClassificationType;", GuestIdentifier.ID_TYPE_XID, StringUtils.EMPTY, "getXid", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", StringUtils.EMPTY, "other", "hashCode", StringUtils.EMPTY, "toString", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FriendIdentifier {

    @SerializedName("classificationTo")
    @Nullable
    private final AccessClassificationTypeToDTO accessClassificationTo;

    @SerializedName("groupClassificationCode")
    @Nullable
    private final GroupClassificationType groupClassification;

    @Nullable
    private final List<GuestIdentifier> guestIdentifiers;

    public FriendIdentifier() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final AccessClassificationTypeToDTO getAccessClassificationTo() {
        return this.accessClassificationTo;
    }

    private final List<GuestIdentifier> component3() {
        return this.guestIdentifiers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FriendIdentifier copy$default(FriendIdentifier friendIdentifier, GroupClassificationType groupClassificationType, AccessClassificationTypeToDTO accessClassificationTypeToDTO, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            groupClassificationType = friendIdentifier.groupClassification;
        }
        if ((i & 2) != 0) {
            accessClassificationTypeToDTO = friendIdentifier.accessClassificationTo;
        }
        if ((i & 4) != 0) {
            list = friendIdentifier.guestIdentifiers;
        }
        return friendIdentifier.copy(groupClassificationType, accessClassificationTypeToDTO, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GroupClassificationType getGroupClassification() {
        return this.groupClassification;
    }

    @NotNull
    public final FriendIdentifier copy(@Nullable GroupClassificationType groupClassification, @Nullable AccessClassificationTypeToDTO accessClassificationTo, @Nullable List<GuestIdentifier> guestIdentifiers) {
        return new FriendIdentifier(groupClassification, accessClassificationTo, guestIdentifiers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FriendIdentifier)) {
            return false;
        }
        FriendIdentifier friendIdentifier = (FriendIdentifier) other;
        return this.groupClassification == friendIdentifier.groupClassification && Intrinsics.areEqual(this.accessClassificationTo, friendIdentifier.accessClassificationTo) && Intrinsics.areEqual(this.guestIdentifiers, friendIdentifier.guestIdentifiers);
    }

    @NotNull
    public final AccessClassificationType getAccessClassificationTo() {
        AccessClassificationType accessClassification;
        AccessClassificationTypeToDTO accessClassificationTypeToDTO = this.accessClassificationTo;
        return (accessClassificationTypeToDTO == null || (accessClassification = accessClassificationTypeToDTO.getAccessClassification()) == null) ? AccessClassificationType.UNKNOWN : accessClassification;
    }

    @Nullable
    public final GroupClassificationType getGroupClassification() {
        return this.groupClassification;
    }

    @Nullable
    public final String getXid() {
        Object next;
        List<GuestIdentifier> list = this.guestIdentifiers;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!StringsKt.equals(((GuestIdentifier) next).getType(), GuestIdentifier.ID_TYPE_XID, true));
            GuestIdentifier guestIdentifier = (GuestIdentifier) next;
            if (guestIdentifier != null) {
                return guestIdentifier.getValue();
            }
        }
        return null;
    }

    public int hashCode() {
        GroupClassificationType groupClassificationType = this.groupClassification;
        int iHashCode = (groupClassificationType == null ? 0 : groupClassificationType.hashCode()) * 31;
        AccessClassificationTypeToDTO accessClassificationTypeToDTO = this.accessClassificationTo;
        int iHashCode2 = (iHashCode + (accessClassificationTypeToDTO == null ? 0 : accessClassificationTypeToDTO.hashCode())) * 31;
        List<GuestIdentifier> list = this.guestIdentifiers;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FriendIdentifier(groupClassification=" + this.groupClassification + ", accessClassificationTo=" + this.accessClassificationTo + ", guestIdentifiers=" + this.guestIdentifiers + ")";
    }

    public FriendIdentifier(@Nullable GroupClassificationType groupClassificationType, @Nullable AccessClassificationTypeToDTO accessClassificationTypeToDTO, @Nullable List<GuestIdentifier> list) {
        this.groupClassification = groupClassificationType;
        this.accessClassificationTo = accessClassificationTypeToDTO;
        this.guestIdentifiers = list;
    }

    public /* synthetic */ FriendIdentifier(GroupClassificationType groupClassificationType, AccessClassificationTypeToDTO accessClassificationTypeToDTO, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : groupClassificationType, (i & 2) != 0 ? null : accessClassificationTypeToDTO, (i & 4) != 0 ? null : list);
    }
}

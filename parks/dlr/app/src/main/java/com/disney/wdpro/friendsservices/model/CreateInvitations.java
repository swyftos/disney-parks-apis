package com.disney.wdpro.friendsservices.model;

import com.disney.wdpro.friendsservices.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/CreateInvitations;", StringUtils.EMPTY, "invitations", StringUtils.EMPTY, "Lcom/disney/wdpro/friendsservices/model/Invitation;", "<init>", "(Ljava/util/List;)V", "getInvitations", "()Ljava/util/List;", "setInvitations", "component1", "copy", "equals", StringUtils.EMPTY, "other", "hashCode", StringUtils.EMPTY, "toString", StringUtils.EMPTY, "InvitationType", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateInvitations {

    @Nullable
    private List<Invitation> invitations;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/CreateInvitations$InvitationType;", StringUtils.EMPTY, "value", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Convert", "FRIEND_FAMILY", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum InvitationType {
        Convert(Constants.CONVERT),
        FRIEND_FAMILY(Constants.FRIEND_FAMILY);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        InvitationType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<InvitationType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CreateInvitations() {
        List list = null;
        this(list, 1, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateInvitations copy$default(CreateInvitations createInvitations, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = createInvitations.invitations;
        }
        return createInvitations.copy(list);
    }

    @Nullable
    public final List<Invitation> component1() {
        return this.invitations;
    }

    @NotNull
    public final CreateInvitations copy(@Nullable List<Invitation> invitations) {
        return new CreateInvitations(invitations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CreateInvitations) && Intrinsics.areEqual(this.invitations, ((CreateInvitations) other).invitations);
    }

    @Nullable
    public final List<Invitation> getInvitations() {
        return this.invitations;
    }

    public int hashCode() {
        List<Invitation> list = this.invitations;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setInvitations(@Nullable List<Invitation> list) {
        this.invitations = list;
    }

    @NotNull
    public String toString() {
        return "CreateInvitations(invitations=" + this.invitations + ")";
    }

    public CreateInvitations(@Nullable List<Invitation> list) {
        this.invitations = list;
    }

    public /* synthetic */ CreateInvitations(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }
}

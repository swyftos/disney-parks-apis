package com.disney.wdpro.friendsservices.model.dto;

import com.disney.wdpro.friendsservices.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/dto/FriendEntriesDTO;", StringUtils.EMPTY, Constants.FRIENDS, StringUtils.EMPTY, "Lcom/disney/wdpro/friendsservices/model/dto/FriendDTO;", "<init>", "(Ljava/util/List;)V", "getFriends", "()Ljava/util/List;", "setFriends", "component1", "copy", "equals", StringUtils.EMPTY, "other", "hashCode", StringUtils.EMPTY, "toString", StringUtils.EMPTY, "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FriendEntriesDTO {

    @Nullable
    private List<FriendDTO> friends;

    /* JADX WARN: Illegal instructions before constructor call */
    public FriendEntriesDTO() {
        List list = null;
        this(list, 1, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FriendEntriesDTO copy$default(FriendEntriesDTO friendEntriesDTO, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = friendEntriesDTO.friends;
        }
        return friendEntriesDTO.copy(list);
    }

    @Nullable
    public final List<FriendDTO> component1() {
        return this.friends;
    }

    @NotNull
    public final FriendEntriesDTO copy(@Nullable List<FriendDTO> friends) {
        return new FriendEntriesDTO(friends);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FriendEntriesDTO) && Intrinsics.areEqual(this.friends, ((FriendEntriesDTO) other).friends);
    }

    @Nullable
    public final List<FriendDTO> getFriends() {
        return this.friends;
    }

    public int hashCode() {
        List<FriendDTO> list = this.friends;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setFriends(@Nullable List<FriendDTO> list) {
        this.friends = list;
    }

    @NotNull
    public String toString() {
        return "FriendEntriesDTO(friends=" + this.friends + ")";
    }

    public FriendEntriesDTO(@Nullable List<FriendDTO> list) {
        this.friends = list;
    }

    public /* synthetic */ FriendEntriesDTO(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }
}

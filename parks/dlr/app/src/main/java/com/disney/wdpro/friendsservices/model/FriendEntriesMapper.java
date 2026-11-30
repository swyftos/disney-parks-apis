package com.disney.wdpro.friendsservices.model;

import com.disney.wdpro.friendsservices.model.dto.FriendDTO;
import com.disney.wdpro.friendsservices.model.dto.FriendEntriesDTO;
import com.disney.wdpro.friendsservices.utils.BaseMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/FriendEntriesMapper;", "Lcom/disney/wdpro/friendsservices/utils/BaseMapper;", "Lcom/disney/wdpro/friendsservices/model/dto/FriendEntriesDTO;", "Lcom/disney/wdpro/friendsservices/model/FriendEntries;", "friendMapper", "Lcom/disney/wdpro/friendsservices/model/FriendMapper;", "<init>", "(Lcom/disney/wdpro/friendsservices/model/FriendMapper;)V", "map", "friendEntriesDTO", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendEntriesMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendEntriesMapper.kt\ncom/disney/wdpro/friendsservices/model/FriendEntriesMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,21:1\n1869#2,2:22\n*S KotlinDebug\n*F\n+ 1 FriendEntriesMapper.kt\ncom/disney/wdpro/friendsservices/model/FriendEntriesMapper\n*L\n15#1:22,2\n*E\n"})
public final class FriendEntriesMapper implements BaseMapper<FriendEntriesDTO, FriendEntries> {

    @NotNull
    private final FriendMapper friendMapper;

    /* JADX WARN: Illegal instructions before constructor call */
    public FriendEntriesMapper() {
        FriendMapper friendMapper = null;
        this(friendMapper, 1, friendMapper);
    }

    public FriendEntriesMapper(@NotNull FriendMapper friendMapper) {
        Intrinsics.checkNotNullParameter(friendMapper, "friendMapper");
        this.friendMapper = friendMapper;
    }

    @Override // com.disney.wdpro.friendsservices.utils.BaseMapper
    @NotNull
    public FriendEntries map(@NotNull FriendEntriesDTO friendEntriesDTO) {
        Intrinsics.checkNotNullParameter(friendEntriesDTO, "friendEntriesDTO");
        ArrayList arrayList = new ArrayList();
        List<FriendDTO> friends = friendEntriesDTO.getFriends();
        if (friends != null) {
            Iterator<T> it = friends.iterator();
            while (it.hasNext()) {
                arrayList.add(this.friendMapper.map((FriendDTO) it.next()));
            }
        }
        return new FriendEntries(arrayList);
    }

    public /* synthetic */ FriendEntriesMapper(FriendMapper friendMapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new FriendMapper() : friendMapper);
    }
}

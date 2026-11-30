package com.disney.wdpro.service.model.fnf;

import com.disney.wdpro.service.business.FriendsAndFamilyApiClientImpl;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/service/model/fnf/Friends;", "Ljava/io/Serializable;", "friendsList", "", "Lcom/disney/wdpro/service/model/fnf/Friend;", "<init>", "(Ljava/util/List;)V", FriendsAndFamilyApiClientImpl.SEG_FRIENDS, "getFriends", "()Ljava/util/List;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Friends implements Serializable {

    @SerializedName(FriendsAndFamilyApiClientImpl.SEG_FRIENDS)
    @Nullable
    private final List<Friend> friendsList;

    public Friends(@Nullable List<Friend> list) {
        this.friendsList = list;
    }

    @NotNull
    public final List<Friend> getFriends() {
        List<Friend> list = this.friendsList;
        return list == null ? CollectionsKt.emptyList() : list;
    }
}

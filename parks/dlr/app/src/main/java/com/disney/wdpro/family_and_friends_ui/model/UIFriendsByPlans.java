package com.disney.wdpro.family_and_friends_ui.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIFriendsByPlans;", "", "friendsWithPlans", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "friendsWithoutPlans", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getFriendsWithPlans", "()Ljava/util/List;", "getFriendsWithoutPlans", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UIFriendsByPlans {

    @NotNull
    private final List<UIFriend> friendsWithPlans;

    @NotNull
    private final List<UIFriend> friendsWithoutPlans;

    /* JADX WARN: Multi-variable type inference failed */
    public UIFriendsByPlans(@NotNull List<? extends UIFriend> list, @NotNull List<? extends UIFriend> list2) {
        Intrinsics.checkNotNullParameter(list, "friendsWithPlans");
        Intrinsics.checkNotNullParameter(list2, "friendsWithoutPlans");
        this.friendsWithPlans = list;
        this.friendsWithoutPlans = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UIFriendsByPlans copy$default(UIFriendsByPlans uIFriendsByPlans, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = uIFriendsByPlans.friendsWithPlans;
        }
        if ((i & 2) != 0) {
            list2 = uIFriendsByPlans.friendsWithoutPlans;
        }
        return uIFriendsByPlans.copy(list, list2);
    }

    @NotNull
    public final List<UIFriend> component1() {
        return this.friendsWithPlans;
    }

    @NotNull
    public final List<UIFriend> component2() {
        return this.friendsWithoutPlans;
    }

    @NotNull
    public final UIFriendsByPlans copy(@NotNull List<? extends UIFriend> friendsWithPlans, @NotNull List<? extends UIFriend> friendsWithoutPlans) {
        Intrinsics.checkNotNullParameter(friendsWithPlans, "friendsWithPlans");
        Intrinsics.checkNotNullParameter(friendsWithoutPlans, "friendsWithoutPlans");
        return new UIFriendsByPlans(friendsWithPlans, friendsWithoutPlans);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UIFriendsByPlans)) {
            return false;
        }
        UIFriendsByPlans uIFriendsByPlans = (UIFriendsByPlans) other;
        return Intrinsics.areEqual(this.friendsWithPlans, uIFriendsByPlans.friendsWithPlans) && Intrinsics.areEqual(this.friendsWithoutPlans, uIFriendsByPlans.friendsWithoutPlans);
    }

    @NotNull
    public final List<UIFriend> getFriendsWithPlans() {
        return this.friendsWithPlans;
    }

    @NotNull
    public final List<UIFriend> getFriendsWithoutPlans() {
        return this.friendsWithoutPlans;
    }

    public int hashCode() {
        return (this.friendsWithPlans.hashCode() * 31) + this.friendsWithoutPlans.hashCode();
    }

    @NotNull
    public String toString() {
        return "UIFriendsByPlans(friendsWithPlans=" + this.friendsWithPlans + ", friendsWithoutPlans=" + this.friendsWithoutPlans + ")";
    }
}

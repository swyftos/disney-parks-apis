package tl;

import com.disney.wdpro.dine.mvvm.common.util.AvatarUtil;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes32.dex */
public final class b implements e<a> {
    private final j<AvatarUtil> avatarUtilProvider;
    private final j<FriendManager> friendManagerProvider;

    private b(j<FriendManager> jVar, j<AvatarUtil> jVar2) {
        this.friendManagerProvider = jVar;
        this.avatarUtilProvider = jVar2;
    }

    public static b a(j<FriendManager> jVar, j<AvatarUtil> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(FriendManager friendManager, AvatarUtil avatarUtil) {
        return new a(friendManager, avatarUtil);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((FriendManager) this.friendManagerProvider.get(), (AvatarUtil) this.avatarUtilProvider.get());
    }
}

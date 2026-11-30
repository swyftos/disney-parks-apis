package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManagerImpl;

/* JADX INFO: loaded from: classes32.dex */
public final class e3 implements jm0.e<FriendManager> {
    private final jm0.j<FriendManagerImpl> implProvider;
    private final w2 module;

    private e3(w2 w2Var, jm0.j<FriendManagerImpl> jVar) {
        this.module = w2Var;
        this.implProvider = jVar;
    }

    public static e3 a(w2 w2Var, jm0.j<FriendManagerImpl> jVar) {
        return new e3(w2Var, jVar);
    }

    public static FriendManager c(w2 w2Var, FriendManagerImpl friendManagerImpl) {
        return (FriendManager) jm0.i.e(w2Var.h(friendManagerImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FriendManager get() {
        return c(this.module, (FriendManagerImpl) this.implProvider.get());
    }
}

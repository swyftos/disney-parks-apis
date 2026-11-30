package com.disney.wdpro.reservations_linking_ui.fragment;

import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.Profile;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.g0;
import com.squareup.otto.Subscribe;

/* JADX INFO: loaded from: classes26.dex */
public class c extends b {

    class a implements t<Friend> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(Friend friend) {
            return c.this.friend.c().equals(friend.getGuid());
        }
    }

    private void W0(boolean z) {
        if (z) {
            L0();
        } else {
            R0();
        }
    }

    public static c X0() {
        return new c();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.b
    protected CharSequence D0() {
        return com.disney.wdpro.commons.utils.m.a(getString(s60.h.add_guest));
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.b
    @Subscribe
    public void G0(com.disney.wdpro.reservations_linking_ui.manager.a.C0012a c0012a) {
        super.G0(c0012a);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.b
    @Subscribe
    public void K0(com.disney.wdpro.reservations_linking_ui.manager.a.e eVar) {
        super.K0(eVar);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.b
    protected void L0() {
        super.L0();
        ((com.disney.wdpro.reservations_linking_ui.manager.a) this.friendManager.noCache()).retrieveFriends();
    }

    @Subscribe
    public void Y0(com.disney.wdpro.reservations_linking_ui.manager.a.b bVar) {
        W0(bVar.isSuccess());
    }

    @Subscribe
    public void Z0(com.disney.wdpro.reservations_linking_ui.manager.a.c cVar) {
        W0(cVar.isSuccess());
    }

    @Subscribe
    public void a1(com.disney.wdpro.reservations_linking_ui.manager.a.d dVar) {
        p pVarA = p.a();
        if (dVar.isSuccess()) {
            pVarA = g0.q(((FriendEntries) dVar.getPayload()).getEntries()).p(new a());
        }
        if (pVarA.d()) {
            this.addAGuestActions.m((Profile) pVarA.c());
        } else {
            R0();
        }
    }
}

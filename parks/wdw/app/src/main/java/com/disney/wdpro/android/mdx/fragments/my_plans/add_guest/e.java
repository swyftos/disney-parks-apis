package com.disney.wdpro.android.mdx.fragments.my_plans.add_guest;

import com.disney.wdpro.android.mdx.fragments.add_guest.l;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.Profile;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.g0;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public class e extends l {

    @Inject
    com.disney.wdpro.android.mdx.business.e friendManager;

    private void e1(boolean z) {
        if (z) {
            S0();
        } else {
            Y0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean f1(Friend friend) {
        return this.friend.c().equals(friend.getGuid());
    }

    public static e g1() {
        return new e();
    }

    @Override // com.disney.wdpro.android.mdx.fragments.add_guest.l
    protected CharSequence A0() {
        return m.a(getString(k.add_a_guest_title));
    }

    @Override // com.disney.wdpro.android.mdx.fragments.add_guest.l
    @Subscribe
    public void Q0(com.disney.wdpro.android.mdx.business.e.b bVar) {
        super.Q0(bVar);
    }

    @Override // com.disney.wdpro.android.mdx.fragments.add_guest.l
    @Subscribe
    public void R0(com.disney.wdpro.android.mdx.business.e.f fVar) {
        super.R0(fVar);
    }

    @Override // com.disney.wdpro.android.mdx.fragments.add_guest.l
    protected void S0() {
        super.S0();
        ((com.disney.wdpro.android.mdx.business.e) this.friendManager.noCache()).retrieveFriends();
    }

    @Override // com.disney.wdpro.android.mdx.fragments.add_guest.l
    protected void T0() {
    }

    @Subscribe
    public void i1(com.disney.wdpro.android.mdx.business.e.c cVar) {
        e1(cVar.isSuccess());
    }

    @Subscribe
    public void j1(com.disney.wdpro.android.mdx.business.e.d dVar) {
        e1(dVar.isSuccess());
    }

    @Subscribe
    public void l1(com.disney.wdpro.android.mdx.business.e.e eVar) {
        p pVarA = p.a();
        if (eVar.isSuccess()) {
            pVarA = g0.q(((FriendEntries) eVar.getPayload()).getEntries()).p(new t() { // from class: com.disney.wdpro.android.mdx.fragments.my_plans.add_guest.d
                public final boolean apply(Object obj) {
                    return this.a.f1((Friend) obj);
                }
            });
        }
        if (pVarA.d()) {
            this.addAGuestActions.m((Profile) pVarA.c());
        } else {
            Y0();
        }
    }
}

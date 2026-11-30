package com.disney.wdpro.android.mdx.fragments.my_plans.add_guest;

import android.os.Bundle;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.disney.wdpro.reservations_linking_ui.model.AddedFriendModel;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import com.squareup.otto.Subscribe;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public class b extends com.disney.wdpro.android.mdx.fragments.add_guest.a {

    @Inject
    com.disney.wdpro.android.mdx.business.e friendManager;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean m0(Friend friend) {
        return this.friendModel.c().equals(friend.getGuid());
    }

    public static com.disney.wdpro.android.mdx.fragments.add_guest.a o0(AddedFriendModel addedFriendModel, List<SuggestedFriend> list) {
        b bVar = new b();
        Bundle bundle = new Bundle();
        bundle.putParcelable("newGuestDuplicated", addedFriendModel);
        bundle.putSerializable("existingGuestDuplicated", q1.j(list));
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // com.disney.wdpro.android.mdx.fragments.add_guest.a
    @Subscribe
    public void h0(com.disney.wdpro.android.mdx.business.e.b bVar) {
        super.h0(bVar);
    }

    @Override // com.disney.wdpro.android.mdx.fragments.add_guest.a
    protected void j0() {
        ((com.disney.wdpro.android.mdx.business.e) this.friendManager.noCache()).retrieveFriends();
    }

    @Subscribe
    public void p0(com.disney.wdpro.android.mdx.business.e.e eVar) {
        p pVarA = p.a();
        if (eVar.isSuccess()) {
            pVarA = g0.q(((FriendEntries) eVar.getPayload()).getEntries()).p(new t() { // from class: com.disney.wdpro.android.mdx.fragments.my_plans.add_guest.a
                public final boolean apply(Object obj) {
                    return this.a.m0((Friend) obj);
                }
            });
        }
        if (pVarA.d()) {
            this.addAGuestActionsListener.m((Profile) pVarA.c());
        } else {
            k0();
        }
    }
}

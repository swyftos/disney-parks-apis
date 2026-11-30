package com.disney.wdpro.reservations_linking_ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.reservations_linking_ui.fragment.g;
import com.disney.wdpro.reservations_linking_ui.fragment.h;
import com.disney.wdpro.reservations_linking_ui.fragment.i;
import com.disney.wdpro.reservations_linking_ui.model.c;
import com.disney.wdpro.reservations_linking_ui.model.d;
import com.disney.wdpro.reservations_linking_ui.model.f;
import com.google.common.collect.y0;
import com.squareup.otto.Subscribe;
import java.util.List;
import t60.a;
import u60.p;

/* JADX INFO: loaded from: classes26.dex */
public class LinkDineReservationActivity extends a implements i.c, h.c, g.b {
    public static final String DINING_RESERVATION_DETAILS_CODE = "LinkDineReservationActivity.onDineReservationChecked";
    public static final int MODIFY_RESERVATION_CODE = 2;
    private f diningReservationDetails;
    private com.disney.wdpro.reservations_linking_ui.manager.a friendManager;

    public static Intent j1(Context context) {
        return new Intent(context, (Class<?>) LinkDineReservationActivity.class);
    }

    public static Intent k1(Context context, d dVar) {
        Intent intent = new Intent(context, (Class<?>) LinkDineReservationActivity.class);
        intent.putExtra(DINING_RESERVATION_DETAILS_CODE, dVar);
        return intent;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.h.c
    public void M(c cVar) {
        ((com.disney.wdpro.commons.d) this).navigator.v(g.p0(cVar, this.diningReservationDetails.j() != null ? this.diningReservationDetails.j().a() : 0)).withAnimations(new com.disney.wdpro.support.anim.g()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.reservations_linking_ui.fragment.g.b
    public void h(Fragment fragment) {
        ((com.disney.wdpro.commons.d) this).navigator.w(AddAGuestActivity.createIntent(this)).r(fragment).v(AddAGuestActivity.ADD_A_GUEST_REQUEST_CODE).withAnimations(new com.disney.wdpro.support.anim.f()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.reservations_linking_ui.fragment.m.a
    public void j0(String str) {
        setResult(2);
        onDismiss();
    }

    @Subscribe
    public void l1(com.disney.wdpro.reservations_linking_ui.manager.a.d dVar) {
        if (dVar.isSuccess() && !com.disney.wdpro.commons.utils.d.a(((FriendEntries) dVar.getPayload()).getEntries())) {
            this.diningReservationDetails.r(y0.s(com.disney.wdpro.reservations_linking_ui.util.f.m(((FriendEntries) dVar.getPayload()).getEntries())));
        }
        ((com.disney.wdpro.commons.d) this).navigator.d();
        ((com.disney.wdpro.commons.d) this).navigator.v(h.t0(this.diningReservationDetails, true)).m().navigate();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.g.b
    public void n(List<String> list, boolean z) {
        this.diningReservationDetails.y(list);
        if (z) {
            ((com.disney.wdpro.reservations_linking_ui.manager.a) this.friendManager.noCache()).retrieveFriends();
        } else {
            ((com.disney.wdpro.commons.d) this).navigator.d();
            ((com.disney.wdpro.commons.d) this).navigator.v(h.t0(this.diningReservationDetails, true)).m().navigate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.friendManager = ((p) getApplication()).f().getFriendManager();
        if (!getIntent().hasExtra(DINING_RESERVATION_DETAILS_CODE)) {
            ((com.disney.wdpro.commons.d) this).navigator.v(i.m0()).m().navigate();
            return;
        }
        f fVarA = ((d) getIntent().getSerializableExtra(DINING_RESERVATION_DETAILS_CODE)).a();
        this.diningReservationDetails = fVarA;
        ((com.disney.wdpro.commons.d) this).navigator.v(h.s0(fVarA)).m().withAnimations(new com.disney.wdpro.support.anim.g()).navigate();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.i.c
    public void w(d dVar) {
        f fVarA = dVar.a();
        this.diningReservationDetails = fVarA;
        ((com.disney.wdpro.commons.d) this).navigator.v(h.s0(fVarA)).withAnimations(new com.disney.wdpro.support.anim.g()).navigate();
    }
}

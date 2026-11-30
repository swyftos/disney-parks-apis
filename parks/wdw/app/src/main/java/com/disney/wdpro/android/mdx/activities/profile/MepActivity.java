package com.disney.wdpro.android.mdx.activities.profile;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.android.mdx.business.a;
import com.disney.wdpro.android.mdx.fragments.cag_mep.a0;
import com.disney.wdpro.android.mdx.fragments.cag_mep.b;
import com.disney.wdpro.android.mdx.fragments.cag_mep.f;
import com.disney.wdpro.android.mdx.fragments.cag_mep.r;
import com.disney.wdpro.android.mdx.fragments.cag_mep.w;
import com.disney.wdpro.android.mdx.fragments.cag_mep.y;
import com.disney.wdpro.android.mdx.fragments.family_and_friends.e;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.utils.c;
import com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabViewActivity;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.support.activities.k;
import vk.i;

/* JADX INFO: loaded from: classes32.dex */
public class MepActivity extends k implements r.b, a0.a, b.c, w.a, f.a, e.b {
    private static final String EXTRA_AFFILIATION_SESSION = "EXTRA_AFFILIATION_SESSION";
    private a affiliationSession;

    public static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) MepActivity.class);
    }

    public void C() {
        ((d) this).navigator.v(f.q0()).navigate();
    }

    public void C0(Friend friend) {
        e eVar = new e();
        Bundle bundle = new Bundle();
        bundle.putSerializable("friend", friend);
        eVar.setArguments(bundle);
        ((d) this).navigator.v(eVar).navigate();
    }

    public void L(boolean z) {
        ((d) this).navigator.v(r.W0(z)).navigate();
    }

    public void T(a aVar) {
        this.affiliationSession = aVar;
    }

    public void W() {
        ((d) this).navigator.v(a0.l0()).m().navigate();
    }

    public a a() {
        return this.affiliationSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b() {
        ((d) this).navigator.w(ProfileTabViewActivity.createTabIntent(this)).o().q().navigate();
    }

    public void f() {
        ((d) this).navigator.v(y.h0()).navigate();
    }

    public void navigateBack() {
        ((d) this).navigator.j();
    }

    public void navigateToFriendInviteFaq() {
        ((d) this).navigator.v(new com.disney.wdpro.android.mdx.fragments.family_and_friends.a()).navigate();
    }

    public void onBackPressed() {
        if (c.a(this)) {
            return;
        }
        super.onBackPressed();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(i.activity_base);
        if (bundle == null) {
            ((d) this).navigator.v(b.m0()).m().navigate();
        } else {
            this.affiliationSession = (a) bundle.getSerializable(EXTRA_AFFILIATION_SESSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestoreInstanceState(Bundle bundle) {
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        this.affiliationSession = (a) bundle.getSerializable(EXTRA_AFFILIATION_SESSION);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(EXTRA_AFFILIATION_SESSION, this.affiliationSession);
    }

    public void q0(Friend friend) {
        ((d) this).navigator.v(w.q0(friend)).navigate();
    }
}

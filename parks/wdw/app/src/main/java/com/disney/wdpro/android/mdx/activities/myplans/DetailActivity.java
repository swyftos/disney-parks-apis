package com.disney.wdpro.android.mdx.activities.myplans;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s0;
import com.disney.wdpro.android.mdx.fragments.g;
import com.disney.wdpro.android.mdx.fragments.my_plans.e;
import com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail.f;
import com.disney.wdpro.android.mdx.models.DetailViewModel;
import com.disney.wdpro.android.mdx.models.my_plan.GuestEnteredItem;
import com.disney.wdpro.android.mdx.models.my_plan.NonBookableItem;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.facilityui.fragments.v0;
import com.disney.wdpro.support.activities.d;
import com.google.common.base.p;
import gp.x;
import java.io.Serializable;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes32.dex */
public class DetailActivity extends d implements g.b {
    private static final String DETAIL_ITEM = "detail_item";
    public static final int NON_BOOKABLE_CANCEL_RESULT_CODE = 601;
    private static final String NON_BOOKABLE_ID = "DetailActivity.nonBookableId";
    public static final int NON_BOOKABLE_MODIFY_RESULT_CODE = 600;
    public static final int NON_BOOKABLE_REQUEST_CODE = 500;
    private static final String NOTE_PLAN_ID = "planId";
    public static final int PERSONAL_SCHEDULE_CANCEL_RESULT_CODE = 603;
    public static final int PERSONAL_SCHEDULE_MODIFY_RESULT_CODE = 602;

    @Inject
    com.disney.wdpro.android.mdx.dashboard.commands.a myPlansIDCManager;
    private NonBookableItem noonBookableItem;

    public static Intent createIntent(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) DetailActivity.class);
        intent.putExtra(NON_BOOKABLE_ID, str);
        return intent;
    }

    public static Intent g1(Context context, GuestEnteredItem guestEnteredItem) {
        Intent intent = new Intent(context, (Class<?>) DetailActivity.class);
        intent.putExtra(DETAIL_ITEM, (Serializable) guestEnteredItem);
        return intent;
    }

    public static Intent h1(Context context, NonBookableItem nonBookableItem) {
        Intent intent = new Intent(context, (Class<?>) DetailActivity.class);
        intent.putExtra(DETAIL_ITEM, (Serializable) nonBookableItem);
        return intent;
    }

    public static Intent i1(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) DetailActivity.class);
        intent.putExtra(NOTE_PLAN_ID, str);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void j1(t tVar) {
        if (tVar == null || !tVar.isSuccess() || !((p) tVar.getPayload()).d()) {
            finish();
            return;
        }
        NonBookableItem nonBookableItem = (NonBookableItem) ((p) tVar.getPayload()).c();
        this.noonBookableItem = nonBookableItem;
        k1(f.w1(nonBookableItem));
    }

    private void k1(Fragment fragment) {
        ((com.disney.wdpro.commons.d) this).navigator.v(fragment).m().navigate();
    }

    public void E(x xVar) {
        ((com.disney.wdpro.commons.d) this).navigator.v(v0.newInstance(xVar, true)).withAnimations(new com.disney.wdpro.support.anim.g()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void k0(DetailViewModel detailViewModel) {
        ((com.disney.wdpro.commons.d) this).navigator.w(ChangePartyActivity.q1(this, detailViewModel)).withAnimations(new com.disney.wdpro.support.anim.f()).v(ChangePartyActivity.CHANGE_PARTY_REQUEST_CODE).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void m0(int i, String str) {
        setResult(i);
        supportFinishAfterTransition();
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        if (ChangePartyActivity.CHANGE_PARTY_REQUEST_CODE == i && -1 == i2) {
            ((com.disney.wdpro.commons.d) this).navigator.d();
            k1(f.x1(this.noonBookableItem, intent.getStringArrayListExtra(ChangePartyActivity.SELECTED_MEMBERS_EXTRA)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().hasExtra(DETAIL_ITEM)) {
            NonBookableItem serializableExtra = getIntent().getSerializableExtra(DETAIL_ITEM);
            if (serializableExtra instanceof NonBookableItem) {
                NonBookableItem nonBookableItem = serializableExtra;
                this.noonBookableItem = nonBookableItem;
                k1(f.w1(nonBookableItem));
                return;
            } else {
                if (serializableExtra instanceof GuestEnteredItem) {
                    k1(e.n1(((GuestEnteredItem) serializableExtra).getId()));
                    return;
                }
                return;
            }
        }
        if (getIntent().hasExtra(NON_BOOKABLE_ID)) {
            new com.disney.wdpro.commons.livedata.a(this.myPlansIDCManager.b(getIntent().getStringExtra(NON_BOOKABLE_ID))).observe(this, new s0() { // from class: com.disney.wdpro.android.mdx.activities.myplans.a
                public final void onChanged(Object obj) {
                    this.a.j1((t) obj);
                }
            });
            return;
        }
        if (getIntent().hasExtra(NOTE_PLAN_ID) && getIntent().hasExtra(NOTE_PLAN_ID)) {
            String stringExtra = getIntent().getStringExtra(NOTE_PLAN_ID);
            if (TextUtils.isEmpty(stringExtra)) {
                finish();
            } else {
                k1(e.n1(stringExtra));
            }
        }
    }
}

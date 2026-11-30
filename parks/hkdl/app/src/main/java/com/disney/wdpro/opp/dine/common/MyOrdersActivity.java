package com.disney.wdpro.opp.dine.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.g0;
import com.disney.wdpro.opp.dine.data.services.order.model.g;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import h00.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class MyOrdersActivity extends c implements uz.c.b, uy.d.b, e.d, ux.e, b.f {
    private String arrivalWindowSelected;
    private String completionDeepLinkForOrderFlow;

    public enum a {
        DEEP_LINK
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean B2() {
        a aVar;
        Bundle extras = getIntent().getExtras();
        return extras != null && extras.containsKey("extra_order_details_deep_link") && (aVar = (a) getIntent().getSerializableExtra("extra_order_details_deep_link")) != null && aVar == a.DEEP_LINK;
    }

    private static Intent C2(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) MyOrdersActivity.class);
        intent.putExtra("extra_args_launch_type", i);
        return intent;
    }

    public static IntentNavigationEntry D2(Context context) {
        return E2(context, null, null);
    }

    public static IntentNavigationEntry E2(Context context, NavigationEntry.b bVar, Class cls) {
        return new IntentNavigationEntry.b(J2(context, cls)).withLoginCheck().withAnimations(bVar).m();
    }

    public static IntentNavigationEntry F2(Context context, String str, NavigationEntry.b bVar, a aVar, String str2) {
        Intent intentC2 = C2(context, 2);
        intentC2.putExtra("extra_args_opp_order_id", str);
        intentC2.putExtra("extra_order_details_deep_link", aVar);
        Q2(intentC2, str2);
        return new IntentNavigationEntry.b(intentC2).withLoginCheck().withAnimations(bVar).m();
    }

    public static IntentNavigationEntry G2(Context context, String str, a aVar) {
        return F2(context, str, null, aVar, null);
    }

    public static IntentNavigationEntry H2(Context context, String str, a aVar) {
        return I2(context, str, aVar, null);
    }

    public static IntentNavigationEntry I2(Context context, String str, a aVar, String str2) {
        Intent intentK2 = K2(context, str, str2);
        if (aVar != null) {
            intentK2.putExtra("extra_order_details_deep_link", aVar);
        }
        return new IntentNavigationEntry.b(intentK2).withLoginCheck().m();
    }

    public static Intent J2(Context context, Class cls) {
        Intent intentC2 = C2(context, 1);
        intentC2.putExtra("parent_class", cls);
        return intentC2;
    }

    public static Intent K2(Context context, String str, String str2) {
        Intent intentC2 = C2(context, 2);
        intentC2.putExtra("extra_args_opp_order_id", str);
        intentC2.putExtra("extra_args_transition_to_prepare_order", true);
        Q2(intentC2, str2);
        return intentC2;
    }

    private void M2(g gVar, boolean z, boolean z2, boolean z3) {
        N2(gVar, z, z2, false, z3);
    }

    private void N2(g gVar, boolean z, boolean z2, boolean z3, boolean z4) {
        ((com.disney.wdpro.commons.d) this).navigator.o(e.I2(gVar, z, z2, z3, false, false, z4));
    }

    private void O2(String str, boolean z, boolean z2, boolean z3, boolean z4, Bundle bundle) {
        String string = bundle != null ? bundle.getString("extraCompletionDeepLink") : null;
        if (TextUtils.isEmpty(string)) {
            string = this.completionDeepLinkForOrderFlow;
        }
        ((com.disney.wdpro.commons.d) this).navigator.o(e.J2(str, z, z2, z3 || !TextUtils.isEmpty(string), z4, string));
    }

    private void P2(Bundle bundle) {
        int i = bundle.getInt("extra_args_launch_type");
        if (i == 1) {
            L2();
            return;
        }
        if (i != 2) {
            finish();
            return;
        }
        String string = bundle.getString("extra_args_opp_order_id", null);
        if (TextUtils.isEmpty(string)) {
            finish();
        } else {
            O2(string, bundle.getBoolean("extra_args_transition_to_prepare_order", false), false, true, B2(), bundle);
        }
    }

    private static void Q2(Intent intent, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        intent.putExtra("extraCompletionDeepLink", str);
    }

    @Override // uz.c.b
    public void A(g gVar) {
        M2(gVar, false, true, true);
    }

    public void L2() {
        ((com.disney.wdpro.commons.d) this).navigator.o(uz.c.INSTANCE.a(true));
    }

    @Override // uz.c.b
    public tz.b P() {
        new tz.a();
        throw null;
    }

    @Override // uz.c.b
    public void Z0(g gVar) {
        ((com.disney.wdpro.commons.d) this).navigator.o(e.K2(gVar));
    }

    @Override // uy.d.b
    public com.disney.wdpro.aligator.c getNavigator() {
        return ((com.disney.wdpro.commons.d) this).navigator;
    }

    @Override // com.disney.wdpro.opp.dine.common.c, com.disney.wdpro.opp.dine.common.b.InterfaceC0012b
    public void m() {
        this.arrivalWindowSelected = null;
    }

    @Override // h00.e.d
    public d00.b m0() {
        new d00.a();
        throw null;
    }

    @Override // h00.e.d
    public void navigateOneStepBack() {
        ((com.disney.wdpro.commons.d) this).navigator.j();
    }

    public void onBackPressed() {
        if (!bp.c.a(this)) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.c
    protected void onCreate(Bundle bundle) {
        ((jy.b) getApplication()).a();
        throw null;
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        setIntent(intent);
        if (intent != null) {
            this.completionDeepLinkForOrderFlow = intent.getStringExtra("extraCompletionDeepLink");
        }
        if (intent == null || intent.getExtras() == null) {
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras.containsKey("extra_args_launch_type")) {
            P2(extras);
        }
    }

    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        throw null;
    }

    protected void onResume() {
        super/*com.disney.wdpro.support.activities.p*/.onResume();
        throw null;
    }

    public void onSaveInstanceState(Bundle bundle) {
        super/*com.disney.wdpro.support.activities.r*/.onSaveInstanceState(bundle);
        if (!TextUtils.isEmpty(this.completionDeepLinkForOrderFlow)) {
            bundle.putString("state_saved_completion_deep_link", this.completionDeepLinkForOrderFlow);
        }
        throw null;
    }

    @Override // h00.e.d
    public k00.b r0() {
        new k00.a();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.b.f
    public void s() {
        String str = this.completionDeepLinkForOrderFlow;
        this.completionDeepLinkForOrderFlow = null;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ((com.disney.wdpro.commons.d) this).navigator.o(g0.b(getApplicationContext(), str));
    }

    @Override // com.disney.wdpro.opp.dine.common.c, com.disney.wdpro.opp.dine.common.b.InterfaceC0012b
    public String w() {
        String str = this.arrivalWindowSelected;
        return str != null ? str : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uz.c.b
    public void z() {
        Intent intent = new Intent((Context) this, (Class<?>) MobileOrderHomeActivity.class);
        intent.addFlags(603979776);
        ((com.disney.wdpro.commons.d) this).navigator.w(intent).withAnimations(new p70.d()).navigate();
    }

    @Override // com.disney.wdpro.opp.dine.common.c
    protected b.f z2() {
        return this;
    }
}

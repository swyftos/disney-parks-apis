package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Helper.C0152b;
import com.onetrust.otpublishers.headless.Internal.Helper.C0155e;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.fragments.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ViewOnKeyListenerC0169a extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public TextView A;
    public OTConfiguration B;
    public NestedScrollView C;
    public boolean E;
    public View F;
    public View G;
    public View H;
    public com.onetrust.otpublishers.headless.accessibility.a K;
    public TextView L;
    public Trace _nr_trace;
    public TextView a;
    public TextView b;
    public Button c;
    public Button d;
    public Button e;
    public FragmentActivity f;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.a g;
    public A h;
    public RelativeLayout i;
    public LinearLayout j;
    public LinearLayout k;
    public LinearLayout l;
    public TextView m;
    public TextView n;
    public ImageButton o;
    public ImageView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public Button u;
    public Button v;
    public int w;
    public boolean x;
    public ImageView y;
    public LinearLayout z;
    public boolean D = true;
    public int I = 0;
    public final ArrayList<View> J = new ArrayList<>();
    public boolean M = false;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.fragments.a$a, reason: collision with other inner class name */
    public class C0024a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            accessibilityEvent.getText().clear();
            return true;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setContentDescription(null);
            accessibilityNodeInfo.setText(null);
        }
    }

    public final void a(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.C c) {
        textView.setVisibility(c.f);
        textView.setTextColor(Color.parseColor(c.c));
        com.onetrust.otpublishers.headless.UI.Helper.n.b(this.f, textView, c.e);
    }

    public final boolean b() {
        return this.z.getVisibility() == 0;
    }

    public final void c(View view, boolean z) {
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Moving focus from outside the button view");
            if (this.E) {
                g();
                return;
            }
            if (this.M) {
                this.M = false;
                this.C.requestFocus();
            } else if (this.L != null) {
                this.C.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.a$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.c();
                    }
                });
            } else {
                this.C.requestFocus();
            }
        }
    }

    public final /* synthetic */ void d(View view, boolean z) {
        if (z) {
            this.L = (TextView) view;
        }
    }

    public final /* synthetic */ void e() {
        this.L.requestFocus();
        this.L.sendAccessibilityEvent(8);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0152  */
    /* JADX WARN: Code duplicated, block: B:32:0x0156  */
    /* JADX WARN: Code duplicated, block: B:33:0x015c  */
    /* JADX WARN: Code duplicated, block: B:36:0x016d  */
    /* JADX WARN: Code duplicated, block: B:38:0x017a  */
    /* JADX WARN: Code duplicated, block: B:54:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:55:0x01db  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:61:0x0204  */
    /* JADX WARN: Code duplicated, block: B:91:0x0287  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    public final void f() {
        ?? r4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        boolean zH;
        String proxyDomainURLString;
        int i = 0;
        if (com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b().q.equalsIgnoreCase("bottom")) {
            this.E = true;
            this.j.setVisibility(0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.weight = 1.0f;
            layoutParams.setMargins(0, 0, 12, 0);
            layoutParams.gravity = 16;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.weight = 1.0f;
            layoutParams2.setMargins(0, 0, 0, 0);
            layoutParams2.gravity = 16;
            this.k.removeView(this.c);
            this.k.removeView(this.d);
            this.k.removeView(this.e);
            this.k.removeView(this.u);
            this.j.addView(this.c, layoutParams);
            this.j.addView(this.d, layoutParams);
            this.j.addView(this.e, layoutParams);
            this.j.addView(this.u, layoutParams2);
        } else {
            this.j.setVisibility(8);
            this.k.setVisibility(0);
        }
        a(this.a, this.g.f.c);
        a(this.b, this.g.f.e);
        a(this.m, this.g.f.d);
        a(this.n, this.g.f.f);
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.a aVar2 = this.g;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c = aVar2.f.g;
        String str = c.e;
        String str2 = aVar2.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str) && String.valueOf(true).equalsIgnoreCase(c.d)) {
            str2.getClass();
            if (str2.equals("AfterTitle")) {
                b(this.q, c);
            } else if (str2.equals("AfterDPD")) {
                b(this.s, c);
            } else {
                b(this.r, c);
            }
        }
        if (this.g.f.n.d()) {
            FragmentActivity fragmentActivity = this.f;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                zH = com.onetrust.otpublishers.headless.cmp.g.h(fragmentActivity);
            } else {
                SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z2) {
                    if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string);
                        hVar = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
                            z = false;
                            aVar = null;
                            hVar = null;
                        }
                    }
                    z = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        z = false;
                        aVar = null;
                        hVar = null;
                    }
                }
                SharedPreferences sharedPreferences2 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z3) {
                    if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sbA = C0152b.a("activeprofileId = ", string2, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                        String strD2 = dVar2.d(string2);
                        if (strD2 == null) {
                            strD2 = dVar2.d();
                        }
                        SharedPreferences sharedPreferences3 = fragmentActivity.getSharedPreferences(sbA.append(strD2).toString(), 0);
                        sharedPreferences2.edit();
                        sharedPreferences3.edit();
                    } else {
                        i = 0;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", i);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", i);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                            strD = dVar.d(string3);
                            if (strD == null) {
                                strD = dVar.d();
                            }
                            SharedPreferences sharedPreferences4 = fragmentActivity.getSharedPreferences(sb.append(strD).toString(), 0);
                            sharedPreferences2.edit();
                            sharedPreferences4.edit();
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", i);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", i);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(fragmentActivity);
                        strD = dVar.d(string4);
                        if (strD == null) {
                            strD = dVar.d();
                        }
                        SharedPreferences sharedPreferences5 = fragmentActivity.getSharedPreferences(sb2.append(strD).toString(), 0);
                        sharedPreferences2.edit();
                        sharedPreferences5.edit();
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                zH = sharedPreferences.getBoolean("OTT_LOAD_OFFLINE_DATA", false);
            }
            if (zH) {
                OTConfiguration oTConfiguration = this.B;
                if (oTConfiguration != null && oTConfiguration.getPcLogo() != null) {
                    this.p.setImageDrawable(this.B.getPcLogo());
                }
            } else if (com.onetrust.otpublishers.headless.Internal.Network.g.b(this.f)) {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f.getSystemService("connectivity")).getActiveNetworkInfo();
                boolean z4 = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
                C0155e.a("isConnected = ", z4, 4, "NWUtils");
                if (z4) {
                    String strB = this.g.f.n.b();
                    proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.BannerLogo(new URL(strB)));
                    com.onetrust.otpublishers.headless.UI.extensions.f.a(R.drawable.ic_ot, 10000, this.p, proxyDomainURLString, strB, "Banner");
                } else {
                    OTConfiguration oTConfiguration2 = this.B;
                    if (oTConfiguration2 != null && oTConfiguration2.getPcLogo() != null) {
                        this.p.setImageDrawable(this.B.getPcLogo());
                    }
                }
            } else {
                String strB2 = this.g.f.n.b();
                try {
                    proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.BannerLogo(new URL(strB2)));
                } catch (MalformedURLException e) {
                    OTLogger.a("TV_BANNER", 6, "Error while fetching Banner Logo using proxy" + e.getMessage());
                    proxyDomainURLString = null;
                }
                com.onetrust.otpublishers.headless.UI.extensions.f.a(R.drawable.ic_ot, 10000, this.p, proxyDomainURLString, strB2, "Banner");
            }
        }
        String str3 = this.g.f.a;
        if (str3 == null) {
            str3 = "#FFFFFF";
        }
        this.i.setBackgroundColor(Color.parseColor(str3));
        this.j.setBackgroundColor(Color.parseColor(str3));
        com.onetrust.otpublishers.headless.UI.Helper.i.a(this.g.f.i, this.c);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(this.g.f.j, this.d);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(this.g.f.k, this.e);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(this.g.g, this.u);
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.a aVar3 = this.g;
        com.onetrust.otpublishers.headless.UI.Helper.c cVar = aVar3.e;
        a(false, aVar3.f.i);
        C0202c c0202c = cVar.r;
        if ((c0202c == null || c0202c.f() != 0) && cVar.o != 0) {
            this.l.setVisibility(8);
        } else {
            this.l.setVisibility(0);
        }
        this.t.setText(cVar.d());
        this.o.setVisibility(cVar.o);
        this.t.setVisibility(cVar.o);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(cVar.d())) {
            this.v.setText(cVar.d());
            this.o.setContentDescription(cVar.d());
            if (com.onetrust.otpublishers.headless.Internal.b.b(cVar.r.h)) {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(cVar.r, this.v);
            } else {
                String strE = cVar.e();
                Button button = this.v;
                String str4 = this.g.f.a;
                if (str4 == null) {
                    str4 = "#FFFFFF";
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(button, strE, str4);
            }
        }
        this.v.setVisibility(cVar.s);
        LinearLayout linearLayout = this.z;
        com.onetrust.otpublishers.headless.accessibility.a aVar4 = this.K;
        FragmentActivity fragmentActivity2 = this.f;
        aVar4.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) != null) {
            linearLayout.setFocusable(true);
            linearLayout.setFocusableInTouchMode(true);
            linearLayout.setImportantForAccessibility(1);
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVar = this.g.f.l;
        String str5 = lVar.b;
        try {
            if (com.onetrust.otpublishers.headless.Internal.b.b(lVar.d) && !com.onetrust.otpublishers.headless.Internal.d.d(str5) && com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) getActivity(), OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
                this.z.setVisibility(0);
                this.k.setVisibility(0);
                FragmentActivity activity = getActivity();
                com.onetrust.otpublishers.headless.UI.UIProperty.r rVar = this.g.f;
                String str6 = rVar.a;
                OTQRCodeUtils.a(str5, activity, str6 != null ? str6 : "#FFFFFF", rVar.e.c, this.y);
                String str7 = lVar.a.e;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(str7)) {
                    this.A.setText(str7);
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.d(this.g.f.e.c)) {
                    this.A.setTextColor(Color.parseColor(this.g.f.e.c));
                }
                this.z.setContentDescription(this.g.f.t.replace("<X>", this.A.getText()));
            } else {
                this.z.setVisibility(8);
            }
        } catch (Exception e2) {
            OTLogger.a("TV_BANNER", 6, "setQRCodeIfConfigured() : " + e2);
        }
        int i2 = this.w;
        if (i2 == 0) {
            a(cVar);
        } else if (i2 == 1) {
            this.M = true;
            this.e.requestFocus();
        } else if (i2 == 2) {
            this.u.requestFocus();
        }
        this.C.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.a$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d();
            }
        });
        com.onetrust.otpublishers.headless.accessibility.a aVar5 = this.K;
        FragmentActivity fragmentActivity3 = this.f;
        aVar5.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity3) != null) {
            int i3 = this.w;
            if (i3 == 0) {
                a(this.g.e);
                r4 = 1;
            } else {
                r4 = 1;
                r4 = 1;
                r4 = 1;
                if (i3 == 1) {
                    this.M = true;
                    this.e.requestFocus();
                } else if (i3 == 2) {
                    this.u.requestFocus();
                }
            }
            ViewCompat.setAccessibilityHeading(this.m, (boolean) r4);
            ViewCompat.setAccessibilityHeading(this.a, (boolean) r4);
            if (this.a.getVisibility() == 0) {
                this.a.setFocusableInTouchMode(r4);
                this.a.setImportantForAccessibility(r4);
            }
        }
        this.e.setAccessibilityDelegate(new C0174b(this));
        this.c.setAccessibilityDelegate(new C0175c(this));
        this.d.setAccessibilityDelegate(new C0176d(this));
        this.u.setAccessibilityDelegate(new C0177e(this));
        this.v.setAccessibilityDelegate(new C0178f(this));
        this.o.setAccessibilityDelegate(new C0179g(this));
    }

    public final void g() {
        if (!this.D && !this.g.f.e.e.contains("href")) {
            com.onetrust.otpublishers.headless.accessibility.a aVar = this.K;
            FragmentActivity fragmentActivity = this.f;
            aVar.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity) == null) {
                if (this.o.getVisibility() == 0) {
                    this.o.requestFocus();
                    return;
                } else {
                    if (this.v.getVisibility() == 0) {
                        this.v.requestFocus();
                        return;
                    }
                    return;
                }
            }
        }
        if (this.M) {
            this.M = false;
            this.C.requestFocus();
        } else if (this.L != null) {
            this.C.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.a$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.e();
                }
            });
        } else {
            this.C.requestFocus();
        }
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("a");
        try {
            TraceMachine.enterMethod(this._nr_trace, "a#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "a#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        setRetainInstance(true);
        this.f = getActivity();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "a#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "a#onCreateView", (ArrayList) null);
        }
        FragmentActivity fragmentActivity = this.f;
        int i = R.layout.ot_banner_tvfragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(fragmentActivity) ? layoutInflater.cloneInContext(new ContextThemeWrapper(fragmentActivity, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        View view = (NestedScrollView) viewInflate.findViewById(R.id.banner_detail_pane_tv);
        this.C = view;
        this.J.add(view);
        TextView textView = (TextView) viewInflate.findViewById(R.id.banner_ad_after_title_tv);
        this.q = textView;
        this.J.add(textView);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.banner_desc_tv);
        this.b = textView2;
        this.J.add(textView2);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.banner_ad_after_desc_tv);
        this.r = textView3;
        this.J.add(textView3);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.banner_iab_title_tv);
        this.m = textView4;
        this.J.add(textView4);
        TextView textView5 = (TextView) viewInflate.findViewById(R.id.banner_iab_desc_tv);
        this.n = textView5;
        this.J.add(textView5);
        TextView textView6 = (TextView) viewInflate.findViewById(R.id.banner_ad_after_dpd_tv);
        this.s = textView6;
        this.J.add(textView6);
        this.c = (Button) viewInflate.findViewById(R.id.btn_accept_TV);
        this.d = (Button) viewInflate.findViewById(R.id.btn_reject_TV);
        this.e = (Button) viewInflate.findViewById(R.id.btn_mp_TV);
        this.a = (TextView) viewInflate.findViewById(R.id.banner_title_tv);
        this.i = (RelativeLayout) viewInflate.findViewById(R.id.banner_tv_layout);
        this.o = (ImageButton) viewInflate.findViewById(R.id.tv_close_banner);
        this.p = (ImageView) viewInflate.findViewById(R.id.ot_tv_banner_logo);
        this.u = (Button) viewInflate.findViewById(R.id.btn_VL_link_TV);
        this.v = (Button) viewInflate.findViewById(R.id.tv_close_banner_text);
        this.j = (LinearLayout) viewInflate.findViewById(R.id.button_layout_bottom);
        this.k = (LinearLayout) viewInflate.findViewById(R.id.button_layout);
        this.z = (LinearLayout) viewInflate.findViewById(R.id.tv_qr_code_banner);
        this.y = (ImageView) viewInflate.findViewById(R.id.qrcode_img_tv_banner);
        this.A = (TextView) viewInflate.findViewById(R.id.tv_qr_code_text_banner);
        this.l = (LinearLayout) viewInflate.findViewById(R.id.tv_close_frame);
        this.t = (TextView) viewInflate.findViewById(R.id.ot_tv_close_icon_text);
        this.F = viewInflate.findViewById(R.id.banner_detail_down_focus_redirector);
        this.G = viewInflate.findViewById(R.id.banner_accessibility_focus_bridge_right);
        this.H = viewInflate.findViewById(R.id.banner_accessibility_out_of_button);
        a();
        if (getArguments() != null && getArguments().containsKey("OT_TV_FOCUSED_BTN")) {
            this.w = getArguments().getInt("OT_TV_FOCUSED_BTN");
        }
        this.g = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b();
        this.K = new com.onetrust.otpublishers.headless.accessibility.a();
        f();
        TextView textView7 = this.a;
        textView7.setNextFocusLeftId(textView7.getId());
        if (this.v.getVisibility() != 0 && this.o.getVisibility() != 0) {
            TextView textView8 = this.a;
            textView8.setNextFocusRightId(textView8.getId());
        }
        for (View view2 : this.J) {
            if (!this.E) {
                view2.setNextFocusRightId(R.id.banner_accessibility_focus_bridge_right);
            } else if (this.v.getVisibility() == 0 || this.o.getVisibility() == 0) {
                view2.setNextFocusRightId(R.id.banner_accessibility_focus_bridge_right);
            } else {
                com.onetrust.otpublishers.headless.accessibility.a aVar = this.K;
                FragmentActivity fragmentActivity2 = this.f;
                aVar.getClass();
                if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) == null || !b()) {
                    view2.setNextFocusRightId(view2.getId());
                } else {
                    view2.setNextFocusRightId(R.id.banner_accessibility_focus_bridge_right);
                }
            }
        }
        for (View view3 : this.J) {
            view3.setNextFocusLeftId(view3.getId());
        }
        viewInflate.setAccessibilityDelegate(new C0024a());
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == R.id.btn_accept_TV) {
            if (z) {
                this.I = 1;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.c, this.g.f.i);
        }
        if (view.getId() == R.id.btn_reject_TV) {
            if (z) {
                this.I = 2;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.d, this.g.f.j);
        }
        if (view.getId() == R.id.btn_mp_TV) {
            if (z) {
                this.I = 3;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.e, this.g.f.k);
        }
        if (view.getId() == R.id.btn_VL_link_TV) {
            if (z) {
                this.I = 4;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.u, this.g.g);
        }
        if (view.getId() == R.id.tv_close_banner_text) {
            C0202c c0202c = this.g.e.r;
            if (com.onetrust.otpublishers.headless.Internal.b.b(c0202c.h)) {
                com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.v, c0202c);
            } else {
                Button button = this.v;
                String strE = this.g.e.e();
                String str = this.g.f.a;
                if (str == null) {
                    str = "#FFFFFF";
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(z, button, c0202c, strE, str);
            }
        }
        if (view.getId() == R.id.tv_close_banner) {
            a(z, this.g.f.i);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (view.getId() == R.id.btn_accept_TV && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            this.h.a(11);
        }
        if (view.getId() == R.id.btn_reject_TV && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            this.h.a(12);
        }
        if (view.getId() == R.id.btn_mp_TV && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            A a = this.h;
            a.getClass();
            OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(5);
            bVar.f = oTUIDisplayReason;
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = a.h;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = a.f;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
            a.a();
            a.b(1);
        }
        if (view.getId() == R.id.tv_close_banner && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            this.h.a(13);
        }
        if (view.getId() == R.id.tv_close_banner_text && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            this.h.a(16);
        }
        if (view.getId() != R.id.btn_VL_link_TV || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        this.h.a(15);
        return true;
    }

    public final void onPause() {
        super.onPause();
        com.onetrust.otpublishers.headless.accessibility.a aVar = this.K;
        FragmentActivity fragmentActivity = this.f;
        aVar.getClass();
        com.onetrust.otpublishers.headless.accessibility.a.a(fragmentActivity);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        for (int size = this.J.size(); size > 0; size--) {
            View view2 = this.J.get(size - 1);
            if (view2.getVisibility() == 0) {
                OTLogger.a("pcTvDownFocusLockedView", 3, "OTBannerTVFragmentLocking the Focus to the last visible item " + size);
                OTLogger.a("pcTvDownFocusLockedView", 3, "OTBannerTVFragmentLocking the Focus to the last visible item ".concat(view2.getClass().getName()));
                if (view2 instanceof RecyclerView) {
                    break;
                }
                ViewParent parent = view2.getParent();
                if (!(parent instanceof ViewGroup) || ((ViewGroup) parent).getVisibility() == 0) {
                    OTLogger.a("pcTvDownFocusLockedView", 3, "OTBannerTVFragmentLocked the Focus to the last visible item confirmed , view : ".concat(view2.getClass().getName()));
                    if (this.E) {
                        view2.setNextFocusDownId(R.id.banner_detail_down_focus_redirector);
                        view2.setNextFocusForwardId(R.id.banner_detail_down_focus_redirector);
                        break;
                    } else {
                        view2.setNextFocusDownId(view2.getId());
                        view2.setNextFocusForwardId(view2.getId());
                        break;
                    }
                }
            }
        }
        for (int i = 0; i < this.J.size(); i++) {
            View view3 = this.J.get(i);
            if (view3.getVisibility() == 0) {
                OTLogger.a("pcTvDownFocusLockedView", 3, "OTBannerTVFragmentChecking the first visible item " + i);
                OTLogger.a("pcTvDownFocusLockedView", 3, "OTBannerTVFragmentChecking the first visible item ".concat(view3.getClass().getName()));
                if (view3 instanceof TextView) {
                    TextView textView = (TextView) view3;
                    ViewParent parent2 = textView.getParent();
                    if (!(parent2 instanceof ViewGroup) || ((ViewGroup) parent2).getVisibility() == 0) {
                        OTLogger.a("pcTvDownFocusLockedView", 3, "OTBannerTVFragmentFirst visible view , view : ".concat(textView.getClass().getName()));
                        this.L = textView;
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if (this.w == 0) {
            com.onetrust.otpublishers.headless.accessibility.a.b((Context) this.f, ((Object) this.a.getText()) + ". " + com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b().f.u);
        }
    }

    public final void b(View view, boolean z) {
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Forwarding focus to right side of banner view.");
            if (this.E) {
                com.onetrust.otpublishers.headless.accessibility.a aVar = this.K;
                FragmentActivity fragmentActivity = this.f;
                aVar.getClass();
                if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity) != null && b()) {
                    this.z.requestFocus();
                    return;
                }
            }
            if (!this.E || (this.v.getVisibility() != 0 && this.o.getVisibility() != 0)) {
                a(this.I);
            } else if (this.v.getVisibility() == 0) {
                this.v.requestFocus();
            } else if (this.o.getVisibility() == 0) {
                this.o.requestFocus();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    /* JADX WARN: Code duplicated, block: B:80:0x028a  */
    public final void d() {
        boolean z;
        boolean z2 = ((((((((double) this.b.getMeasuredHeight()) + ((double) this.a.getMeasuredHeight())) + ((double) this.n.getMeasuredHeight())) + ((double) this.m.getMeasuredHeight())) + ((double) this.r.getMeasuredHeight())) + ((double) this.s.getMeasuredHeight())) + ((double) this.q.getMeasuredHeight())) * ((double) getResources().getConfiguration().fontScale) > ((double) this.C.getHeight());
        this.D = z2;
        if (z2 || this.g.f.e.e.contains("href")) {
            z = true;
        } else {
            com.onetrust.otpublishers.headless.accessibility.a aVar = this.K;
            FragmentActivity fragmentActivity = this.f;
            aVar.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity) != null) {
                z = true;
            } else {
                z = false;
            }
        }
        com.onetrust.otpublishers.headless.accessibility.a aVar2 = this.K;
        FragmentActivity fragmentActivity2 = this.f;
        aVar2.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) == null && (this.D || this.g.f.e.e.contains("href"))) {
            this.v.setNextFocusLeftId(R.id.banner_accessibility_out_of_button);
            this.o.setNextFocusLeftId(R.id.banner_accessibility_out_of_button);
        }
        com.onetrust.otpublishers.headless.accessibility.a aVar3 = this.K;
        FragmentActivity fragmentActivity3 = this.f;
        aVar3.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity3) == null && !this.D && !this.g.f.e.e.contains("href")) {
            Button button = this.v;
            button.setNextFocusLeftId(button.getId());
            ImageButton imageButton = this.o;
            imageButton.setNextFocusLeftId(imageButton.getId());
        }
        com.onetrust.otpublishers.headless.accessibility.a aVar4 = this.K;
        FragmentActivity fragmentActivity4 = this.f;
        aVar4.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity4) != null) {
            this.v.setNextFocusLeftId(R.id.banner_title_tv);
            this.o.setNextFocusLeftId(R.id.banner_title_tv);
            Button button2 = this.v;
            button2.setNextFocusUpId(button2.getId());
            ImageButton imageButton2 = this.o;
            imageButton2.setNextFocusUpId(imageButton2.getId());
        }
        com.onetrust.otpublishers.headless.accessibility.a aVar5 = this.K;
        FragmentActivity fragmentActivity5 = this.f;
        aVar5.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity5) != null && b()) {
            if (z) {
                this.z.setNextFocusLeftId(R.id.banner_accessibility_out_of_button);
            }
            LinearLayout linearLayout = this.z;
            linearLayout.setNextFocusRightId(linearLayout.getId());
        }
        com.onetrust.otpublishers.headless.accessibility.a aVar6 = this.K;
        FragmentActivity fragmentActivity6 = this.f;
        aVar6.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity6) != null && z) {
            this.a.setNextFocusForwardId(R.id.banner_accessibility_out_of_button);
            this.a.setNextFocusDownId(R.id.banner_accessibility_out_of_button);
        }
        if (this.E) {
            a(this.u, a(this.e, a(this.d, a(this.c, false))));
            Button button3 = this.u;
            Button button4 = this.e;
            Button button5 = this.d;
            Button button6 = this.c;
            if (button3.getVisibility() == 0) {
                button3.setNextFocusRightId(button3.getId());
            } else if (button4.getVisibility() == 0) {
                button4.setNextFocusRightId(button4.getId());
            } else if (button5.getVisibility() == 0) {
                button5.setNextFocusRightId(button5.getId());
            } else if (button6.getVisibility() == 0) {
                button6.setNextFocusRightId(button6.getId());
            }
            if (!z || b()) {
                com.onetrust.otpublishers.headless.accessibility.a aVar7 = this.K;
                FragmentActivity fragmentActivity7 = this.f;
                aVar7.getClass();
                if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity7) == null) {
                    this.v.setNextFocusDownId(R.id.banner_detail_down_focus_redirector);
                    this.o.setNextFocusDownId(R.id.banner_detail_down_focus_redirector);
                    this.v.setNextFocusForwardId(R.id.banner_detail_down_focus_redirector);
                    this.o.setNextFocusForwardId(R.id.banner_detail_down_focus_redirector);
                } else {
                    com.onetrust.otpublishers.headless.accessibility.a aVar8 = this.K;
                    FragmentActivity fragmentActivity8 = this.f;
                    aVar8.getClass();
                    if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity8) != null && !b()) {
                        this.t.setNextFocusDownId(R.id.banner_detail_down_focus_redirector);
                        this.v.setNextFocusDownId(R.id.banner_detail_down_focus_redirector);
                        this.o.setNextFocusDownId(R.id.banner_detail_down_focus_redirector);
                        this.v.setNextFocusForwardId(R.id.banner_detail_down_focus_redirector);
                        this.o.setNextFocusForwardId(R.id.banner_detail_down_focus_redirector);
                        this.t.setNextFocusForwardId(R.id.banner_detail_down_focus_redirector);
                    }
                }
            } else {
                this.t.setNextFocusDownId(R.id.banner_accessibility_out_of_button);
                this.v.setNextFocusDownId(R.id.banner_accessibility_out_of_button);
                this.o.setNextFocusDownId(R.id.banner_accessibility_out_of_button);
                this.v.setNextFocusForwardId(R.id.banner_accessibility_out_of_button);
                this.o.setNextFocusForwardId(R.id.banner_accessibility_out_of_button);
                this.t.setNextFocusForwardId(R.id.banner_accessibility_out_of_button);
            }
            com.onetrust.otpublishers.headless.accessibility.a aVar9 = this.K;
            FragmentActivity fragmentActivity9 = this.f;
            aVar9.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity9) != null && b()) {
                this.z.setNextFocusDownId(R.id.banner_detail_down_focus_redirector);
            }
        } else {
            Button button7 = this.c;
            Button buttonA = a(this.u, a(this.e, a(this.d, a(button7, button7, z), z), z), z);
            if (b()) {
                com.onetrust.otpublishers.headless.accessibility.a aVar10 = this.K;
                FragmentActivity fragmentActivity10 = this.f;
                aVar10.getClass();
                if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity10) == null) {
                    buttonA.setNextFocusForwardId(buttonA.getId());
                    buttonA.setNextFocusDownId(buttonA.getId());
                } else {
                    LinearLayout linearLayout2 = this.z;
                    linearLayout2.setNextFocusDownId(linearLayout2.getId());
                }
            } else {
                buttonA.setNextFocusForwardId(buttonA.getId());
                buttonA.setNextFocusDownId(buttonA.getId());
            }
        }
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.a aVar11 = this.g;
        com.onetrust.otpublishers.headless.UI.Helper.c cVar = aVar11.e;
        boolean z3 = cVar.o == 0 || cVar.s == 0 || cVar.t == 0;
        this.x = z3;
        if (!z3 && !this.D && !aVar11.f.e.e.contains("href")) {
            OTLogger.a("OTTVBanner", 3, "Banner content is not scrollable, setting focus to button layout" + this.x);
            this.C.setFocusable(false);
            this.C.setFocusableInTouchMode(false);
            return;
        }
        if (!this.D && !this.g.f.e.e.contains("href")) {
            com.onetrust.otpublishers.headless.accessibility.a aVar12 = this.K;
            FragmentActivity fragmentActivity11 = this.f;
            aVar12.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity11) == null) {
                return;
            }
        }
        this.C.setFocusable(true);
        this.C.setFocusableInTouchMode(true);
        a(this.J);
    }

    public final void a(boolean z, C0202c c0202c) {
        if (z) {
            if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.i) || com.onetrust.otpublishers.headless.Internal.d.d(c0202c.j)) {
                return;
            }
            ImageButton imageButton = this.o;
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.a aVar = this.g;
            boolean z2 = com.onetrust.otpublishers.headless.UI.Helper.i.a;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(true, c0202c, (ImageView) imageButton, aVar.f.e.c);
            return;
        }
        ImageButton imageButton2 = this.o;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.a aVar2 = this.g;
        boolean z3 = com.onetrust.otpublishers.headless.UI.Helper.i.a;
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c, (ImageView) imageButton2, aVar2.f.e.c);
        this.t.setTextColor(Color.parseColor(this.g.f.e.c));
    }

    public final /* synthetic */ void c() {
        this.L.requestFocus();
        this.L.sendAccessibilityEvent(8);
    }

    public final void b(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.C c) {
        textView.setVisibility(0);
        textView.setTextColor(Color.parseColor(c.c));
        String str = c.e;
        if (str != null) {
            com.onetrust.otpublishers.headless.UI.Helper.n.b(this.f, textView, str);
        }
    }

    public static Button a(Button button, Button button2, boolean z) {
        if (button.getVisibility() != 0) {
            return button2;
        }
        if (z) {
            button.setNextFocusLeftId(R.id.banner_accessibility_out_of_button);
        } else {
            button.setNextFocusLeftId(button.getId());
        }
        button.setNextFocusRightId(button.getId());
        return button;
    }

    public static boolean a(Button button, boolean z) {
        if (button.getVisibility() == 0) {
            button.setNextFocusUpId(R.id.banner_accessibility_out_of_button);
            button.setNextFocusDownId(button.getId());
            button.setNextFocusForwardId(button.getId());
            if (!z) {
                button.setNextFocusLeftId(button.getId());
                return true;
            }
        }
        return z;
    }

    public final void a() {
        this.c.setOnKeyListener(this);
        this.d.setOnKeyListener(this);
        this.e.setOnKeyListener(this);
        this.o.setOnKeyListener(this);
        this.u.setOnKeyListener(this);
        this.v.setOnKeyListener(this);
        this.y.setOnKeyListener(this);
        this.A.setOnKeyListener(this);
        this.C.setOnKeyListener(this);
        this.l.setOnKeyListener(this);
        this.l.setOnFocusChangeListener(this);
        this.c.setOnFocusChangeListener(this);
        this.d.setOnFocusChangeListener(this);
        this.e.setOnFocusChangeListener(this);
        this.u.setOnFocusChangeListener(this);
        this.v.setOnFocusChangeListener(this);
        this.o.setOnFocusChangeListener(this);
        this.F.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.a$$ExternalSyntheticLambda2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.a(view, z);
            }
        });
        this.G.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.a$$ExternalSyntheticLambda3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.b(view, z);
            }
        });
        this.H.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.a$$ExternalSyntheticLambda4
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.c(view, z);
            }
        });
    }

    public final void a(View view, boolean z) {
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Forwarding focus from Banner detail page.");
            a(this.I);
        }
    }

    public final void a(ArrayList<View> arrayList) {
        for (int size = arrayList.size(); size > 0; size--) {
            View view = arrayList.get(size - 1);
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    this.f$0.d(view2, z);
                }
            });
        }
    }

    public final void a(com.onetrust.otpublishers.headless.UI.Helper.c cVar) {
        if (this.g.f.i.f() == 0) {
            this.c.requestFocus();
            return;
        }
        if (this.g.f.j.f() == 0) {
            this.d.requestFocus();
            return;
        }
        if (this.g.f.k.f() == 0) {
            this.e.requestFocus();
            return;
        }
        int i = cVar.o;
        int i2 = cVar.s;
        if (i == 0) {
            this.x = true;
            this.o.requestFocus();
        } else if (i2 == 0) {
            this.x = true;
            this.v.requestFocus();
        } else {
            this.x = false;
        }
    }

    public final void a(int i) {
        if (1 == i) {
            this.c.requestFocus();
            return;
        }
        if (2 == i) {
            this.d.requestFocus();
            return;
        }
        if (3 == i) {
            this.e.requestFocus();
        } else if (4 == i) {
            this.u.requestFocus();
        } else if (i == 0) {
            a(this.g.e);
        }
    }
}

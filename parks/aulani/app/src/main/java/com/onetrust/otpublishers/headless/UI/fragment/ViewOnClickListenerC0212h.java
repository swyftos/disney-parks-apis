package com.onetrust.otpublishers.headless.UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.os.BundleKt;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0155e;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ViewOnClickListenerC0212h extends BottomSheetDialogFragment implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a, com.onetrust.otpublishers.headless.UI.adapter.h {
    public TextView A;
    public BottomSheetDialog B;
    public com.onetrust.otpublishers.headless.UI.adapter.c C;
    public Context D;
    public OTPublishersHeadlessSDK E;
    public com.onetrust.otpublishers.headless.UI.adapter.d F;
    public SwitchCompat G;
    public SwitchCompat H;
    public SwitchCompat I;
    public SwitchCompat J;
    public SwitchCompat K;
    public SwitchCompat L;
    public RecyclerView M;
    public RelativeLayout N;
    public RelativeLayout O;
    public String P;
    public String Q;
    public String R;
    public FrameLayout S;
    public int T;
    public ImageView U;
    public TextView V;
    public u W;
    public C0215k X;
    public boolean Z;
    public boolean a;
    public boolean a0;
    public TextView b;
    public boolean b0;
    public TextView c;
    public boolean c0;
    public TextView d;
    public JSONObject d0;
    public TextView e;
    public JSONObject e0;
    public TextView f;
    public String f0;
    public TextView g;
    public com.onetrust.otpublishers.headless.UI.Helper.n g0;
    public TextView h;
    public TextView i;
    public String i0;
    public TextView j;
    public com.onetrust.otpublishers.headless.UI.UIProperty.t j0;
    public TextView k;
    public OTConfiguration k0;
    public TextView l;
    public com.onetrust.otpublishers.headless.UI.UIProperty.s l0;
    public TextView m;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.e m0;
    public TextView n;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.f n0;
    public TextView o;
    public String o0;
    public TextView p;
    public JSONObject p0;
    public TextView q;
    public TextView q0;
    public TextView r;
    public TextView s;
    public TextView t;
    public TextView u;
    public TextView v;
    public TextView w;
    public TextView x;
    public TextView y;
    public TextView z;
    public com.onetrust.otpublishers.headless.Internal.Event.a Y = new com.onetrust.otpublishers.headless.Internal.Event.a();
    public final HashMap h0 = new HashMap();

    public final void a(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.C c) {
        Typeface otTypeFaceMap;
        textView.setText(c.e);
        textView.setTextColor(Color.parseColor(c.c));
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = c.a;
        OTConfiguration oTConfiguration = this.k0;
        String str = iVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
            } else {
                textView.setTypeface(Typeface.create(iVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
            textView.setTextSize(Float.parseFloat(iVar.b));
        }
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, c.b);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005b  */
    /* JADX WARN: Code duplicated, block: B:12:0x005f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0065  */
    /* JADX WARN: Code duplicated, block: B:16:0x0076  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084  */
    public final void b() throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        int i;
        String str;
        String str2;
        this.e0 = this.E.getLegacyPreferenceCenterData();
        Context context = this.D;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
        String str3 = com.onetrust.otpublishers.headless.Internal.d.d(string2) ? "" : string2;
        this.a = "IAB2".equalsIgnoreCase(str3) || "IAB2V2".equalsIgnoreCase(str3);
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.t tVar = this.j0;
            if (tVar != null) {
                this.N.setBackgroundColor(Color.parseColor(tVar.a));
                a(this.b, this.j0.k);
                a(this.f, this.j0.l);
                a(this.d, this.j0.n);
                a(this.c, this.j0.n);
                a(this.e, this.j0.o);
                a(this.j, this.j0.o);
                a(this.g, this.j0.m);
                a(this.h, this.j0.m);
                com.onetrust.otpublishers.headless.UI.UIProperty.C c = this.j0.p;
                a(this.l, c);
                a(this.m, c);
                a(this.z, c);
                a(this.A, c);
                com.onetrust.otpublishers.headless.UI.UIProperty.C c2 = this.j0.r.a;
                a(this.i, c2);
                a(this.n, c2);
                a(this.q, c2);
                a(this.v, c2);
                com.onetrust.otpublishers.headless.UI.UIProperty.C c3 = this.j0.q.a;
                a(this.u, c3);
                a(this.t, c3);
                a(this.y, c3);
                a(this.x, c3);
                com.onetrust.otpublishers.headless.UI.UIProperty.C c4 = this.j0.s.a;
                a(this.s, c4);
                a(this.r, c4);
                a(this.k, c4);
                a(this.o, c4);
                a(this.p, c4);
                a(this.q0, c4);
                a(this.w, c4);
                com.onetrust.otpublishers.headless.UI.UIProperty.l lVar = this.j0.s;
                ViewCompat.setAccessibilityDelegate(this.s, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(lVar.a()));
                ViewCompat.setAccessibilityDelegate(this.r, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(lVar.a()));
                ViewCompat.setAccessibilityDelegate(this.k, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(lVar.a()));
                ViewCompat.setAccessibilityDelegate(this.o, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(lVar.a()));
                ViewCompat.setAccessibilityDelegate(this.p, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(lVar.a()));
                ViewCompat.setAccessibilityDelegate(this.q0, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(lVar.a()));
                ViewCompat.setAccessibilityDelegate(this.w, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(lVar.a()));
                g();
                this.U.setColorFilter(Color.parseColor(this.j0.f));
                this.U.setContentDescription(this.j0.t.b());
                com.onetrust.otpublishers.headless.UI.UIProperty.s sVar = this.l0;
                if (sVar == null || sVar.a) {
                    f();
                }
            }
        } catch (IllegalArgumentException e) {
            OTLogger.a("OneTrust", 6, "Error while applying Styles to PC Details view, err : " + e.getMessage());
        }
        JSONObject jSONObject = this.e0;
        if (jSONObject != null) {
            this.i0 = this.n0.k;
            this.c0 = jSONObject.getBoolean("ShowCookieList");
            this.P = this.d0.optString("GroupDescription");
            if (this.d0.has("DescriptionLegal")) {
                this.f0 = this.d0.getString("DescriptionLegal");
            }
            if (this.e0.has("PCGrpDescLinkPosition")) {
                String string3 = this.e0.getString("PCGrpDescLinkPosition");
                this.R = string3;
                if (com.onetrust.otpublishers.headless.Internal.d.d(string3) || NewRelicUtils.NULL_STRING.equals(this.R)) {
                    this.R = "bottom";
                }
            }
            com.onetrust.otpublishers.headless.Internal.Helper.y yVarA = new com.onetrust.otpublishers.headless.Internal.Helper.y(this.D).a();
            com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.D);
            if (this.d0.has("SubGroups")) {
                if (com.onetrust.otpublishers.headless.UI.mobiledatautils.f.b(this.d0) && this.c0 && (str2 = this.R) != null) {
                    if (str2.equals("bottom")) {
                        this.x.setVisibility(0);
                    } else if (this.R.equals("top")) {
                        this.x.setVisibility(8);
                        this.t.setVisibility(0);
                    }
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.f.a(this.d0, this.v, this.q, this.R, yVarA, gVar);
            } else if (!this.d0.getBoolean("IsIabPurpose")) {
                h();
                com.onetrust.otpublishers.headless.UI.mobiledatautils.f.a(this.d0, this.n, this.i, this.R, yVarA, gVar);
            }
            this.N.setPadding(0, 0, 0, 80);
            if (!this.e0.optBoolean("IsIabEnabled", false) || !this.d0.optBoolean("IsIabPurpose", false) || (str = this.R) == null) {
                this.i.setVisibility(8);
                this.e.setVisibility(8);
                this.j.setVisibility(8);
                this.k.setVisibility(8);
                if (!this.d0.getBoolean("IsIabPurpose")) {
                    h();
                }
            } else if (str.equals("bottom")) {
                this.n.setVisibility(0);
                this.e.setVisibility(0);
                this.j.setVisibility(0);
                this.i.setVisibility(8);
                a(this.o);
                this.k.setVisibility(8);
            } else if (this.R.equals("top")) {
                this.i.setVisibility(0);
                this.e.setVisibility(0);
                this.j.setVisibility(0);
                a(this.k);
                this.n.setVisibility(8);
                this.o.setVisibility(8);
            }
            if (this.d0.has("SubGroups")) {
                this.M.setVisibility(0);
                this.S.setVisibility(8);
                this.b.setVisibility(0);
                TextView textView = this.g;
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.P)) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                }
                this.G.setVisibility(0);
                this.H.setVisibility(0);
                this.c.setVisibility(0);
                this.j.setVisibility(0);
                this.O.setPadding(0, 0, 0, 60);
                if (this.e0.optBoolean("IsIabEnabled", false) && this.d0.getString("Type").contains("IAB")) {
                    String str4 = this.R;
                    if (str4 != null) {
                        if (str4.equals("bottom")) {
                            this.v.setVisibility(0);
                            this.w.setVisibility(0);
                            this.q.setVisibility(8);
                            this.r.setVisibility(8);
                            this.N.setPadding(0, 0, 0, 80);
                        } else if (this.R.equals("top")) {
                            this.q.setVisibility(0);
                            this.r.setVisibility(0);
                            this.v.setVisibility(8);
                            this.w.setVisibility(8);
                        }
                    }
                } else {
                    JSONArray jSONArray = new JSONArray();
                    if (this.d0.has("SubGroups")) {
                        jSONArray = this.d0.getJSONArray("SubGroups");
                    }
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        if (jSONArray.getJSONObject(i2).getString("Type").contains("IAB")) {
                            if (this.R.equals("bottom")) {
                                this.v.setVisibility(0);
                                this.q.setVisibility(8);
                                if (this.i0.equalsIgnoreCase("user_friendly")) {
                                    this.w.setVisibility(0);
                                    this.r.setVisibility(8);
                                } else if (this.i0.equalsIgnoreCase("legal")) {
                                    this.w.setVisibility(8);
                                    this.r.setVisibility(8);
                                }
                                this.N.setPadding(0, 0, 0, 80);
                            } else if (this.R.equals("top")) {
                                this.q.setVisibility(0);
                                this.v.setVisibility(8);
                                if (this.i0.equalsIgnoreCase("user_friendly")) {
                                    this.w.setVisibility(8);
                                    this.r.setVisibility(0);
                                } else if (this.i0.equalsIgnoreCase("legal")) {
                                    this.w.setVisibility(8);
                                    this.r.setVisibility(8);
                                }
                            }
                        }
                    }
                }
                if (com.onetrust.otpublishers.headless.Internal.d.e(this.m0.M)) {
                    this.w.setVisibility(8);
                    this.r.setVisibility(8);
                }
                if (this.d0.getString("Status").contains("always")) {
                    this.M.setPadding(0, 60, 0, 100);
                }
                if (this.i0.equalsIgnoreCase("user_friendly")) {
                    com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.g0;
                    Context context2 = this.D;
                    TextView textView2 = this.g;
                    String str5 = this.P;
                    nVar.getClass();
                    com.onetrust.otpublishers.headless.UI.Helper.n.b(context2, textView2, str5);
                } else if (this.i0.equalsIgnoreCase("legal")) {
                    if (this.d0.getString("Type").equals("COOKIE")) {
                        this.o.setVisibility(8);
                        this.r.setVisibility(8);
                        this.k.setVisibility(8);
                        this.s.setVisibility(8);
                        String str6 = this.P;
                        if (str6 == null || com.onetrust.otpublishers.headless.Internal.d.d(str6)) {
                            this.g.setVisibility(8);
                        } else {
                            com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.g0;
                            Context context3 = this.D;
                            TextView textView3 = this.g;
                            nVar2.getClass();
                            com.onetrust.otpublishers.headless.UI.Helper.n.b(context3, textView3, str6);
                            this.g.setVisibility(0);
                        }
                    } else {
                        this.o.setVisibility(8);
                        this.r.setVisibility(8);
                        this.k.setVisibility(8);
                        this.s.setVisibility(8);
                        this.w.setVisibility(8);
                        String str7 = this.f0;
                        if (str7 == null || com.onetrust.otpublishers.headless.Internal.d.d(str7)) {
                            this.g.setVisibility(8);
                        } else {
                            com.onetrust.otpublishers.headless.UI.Helper.n nVar3 = this.g0;
                            Context context4 = this.D;
                            TextView textView4 = this.g;
                            nVar3.getClass();
                            com.onetrust.otpublishers.headless.UI.Helper.n.b(context4, textView4, str7);
                            this.g.setVisibility(0);
                        }
                    }
                } else if (this.e0.isNull(this.i0) || com.onetrust.otpublishers.headless.Internal.d.d(this.i0)) {
                    com.onetrust.otpublishers.headless.UI.Helper.n nVar4 = this.g0;
                    Context context5 = this.D;
                    TextView textView5 = this.g;
                    String str8 = this.P;
                    nVar4.getClass();
                    com.onetrust.otpublishers.headless.UI.Helper.n.b(context5, textView5, str8);
                }
                i = 8;
                com.onetrust.otpublishers.headless.UI.adapter.c cVar = new com.onetrust.otpublishers.headless.UI.adapter.c(this, this.D, this.T, this.m0.o, this.k0, this.n0, this.E, this.p0);
                this.C = cVar;
                this.M.setAdapter(cVar);
                this.a0 = this.d0.optBoolean("HasLegIntOptOut", false);
                this.b0 = this.d0.optBoolean("HasConsentOptOut", false);
                this.Q = this.n0.b;
                String strOptString = this.d0.optString("Type");
                if (this.d0.optString("Status").contains("always") || com.onetrust.otpublishers.headless.Internal.d.g(strOptString) || com.onetrust.otpublishers.headless.Internal.d.f(strOptString)) {
                    this.I.setVisibility(8);
                    this.K.setVisibility(8);
                    this.G.setVisibility(8);
                    this.L.setVisibility(8);
                    this.J.setVisibility(8);
                    this.H.setVisibility(8);
                    this.j.setVisibility(8);
                    this.e.setVisibility(8);
                    this.d.setVisibility(8);
                    if (this.a) {
                        this.c.setVisibility(0);
                        this.m.setVisibility(0);
                        this.A.setVisibility(8);
                    } else {
                        this.c.setVisibility(8);
                        this.m.setVisibility(8);
                        this.A.setVisibility(0);
                    }
                } else {
                    this.b.setPadding(0, 0, 0, 25);
                    String str9 = this.n0.b;
                    if (!this.a0 || ((!str9.equals("IAB2_PURPOSE") && !str9.equals("IAB2V2_PURPOSE")) || !this.Z)) {
                        this.J.setVisibility(8);
                        this.e.setVisibility(8);
                        this.H.setVisibility(8);
                        this.j.setVisibility(8);
                    } else if (this.a) {
                        this.J.setVisibility(0);
                        this.e.setVisibility(0);
                    } else {
                        this.J.setVisibility(8);
                        this.e.setVisibility(8);
                    }
                    if (!this.b0) {
                        this.I.setVisibility(8);
                        this.d.setVisibility(8);
                        this.G.setVisibility(8);
                        this.c.setVisibility(8);
                    } else if (this.a) {
                        this.I.setVisibility(0);
                        this.d.setVisibility(0);
                        this.N.setPadding(0, 0, 0, 100);
                    } else {
                        this.I.setVisibility(8);
                        this.d.setVisibility(8);
                        this.G.setVisibility(8);
                        this.c.setVisibility(8);
                        this.K.setVisibility(0);
                        this.L.setVisibility(0);
                        if (com.onetrust.otpublishers.headless.Internal.d.d(this.P)) {
                            this.g.setVisibility(8);
                            this.N.setPadding(0, 0, 0, 0);
                        } else {
                            this.g.setVisibility(0);
                            this.N.setPadding(0, 0, 0, 80);
                        }
                    }
                }
            } else {
                i = 8;
                this.O.setPadding(0, 0, 0, 0);
                this.t.setVisibility(8);
                this.S.setVisibility(0);
                this.M.setVisibility(8);
                this.b.setVisibility(8);
                TextView textView6 = this.h;
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.P)) {
                    textView6.setVisibility(8);
                } else {
                    textView6.setVisibility(0);
                }
                this.g.setVisibility(8);
                this.G.setVisibility(8);
                this.H.setVisibility(8);
                this.c.setVisibility(8);
                this.j.setVisibility(8);
                com.onetrust.otpublishers.headless.UI.Helper.n nVar5 = this.g0;
                JSONObject jSONObject2 = this.d0;
                nVar5.getClass();
                this.f.setText(com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObject2));
                ViewCompat.setAccessibilityHeading(this.f, true);
                ViewCompat.setAccessibilityHeading(this.b, true);
                if (this.e0 != null) {
                    if (this.i0.equalsIgnoreCase("user_friendly")) {
                        com.onetrust.otpublishers.headless.UI.Helper.n nVar6 = this.g0;
                        Context context6 = this.D;
                        TextView textView7 = this.h;
                        String str10 = this.P;
                        nVar6.getClass();
                        com.onetrust.otpublishers.headless.UI.Helper.n.b(context6, textView7, str10);
                    } else if (this.i0.equalsIgnoreCase("legal")) {
                        if (this.d0.getString("Type").equals("COOKIE")) {
                            com.onetrust.otpublishers.headless.UI.Helper.n nVar7 = this.g0;
                            Context context7 = this.D;
                            TextView textView8 = this.h;
                            String str11 = this.P;
                            nVar7.getClass();
                            com.onetrust.otpublishers.headless.UI.Helper.n.b(context7, textView8, str11);
                        } else {
                            com.onetrust.otpublishers.headless.UI.Helper.n nVar8 = this.g0;
                            Context context8 = this.D;
                            TextView textView9 = this.h;
                            String str12 = this.f0;
                            nVar8.getClass();
                            com.onetrust.otpublishers.headless.UI.Helper.n.b(context8, textView9, str12);
                            this.o.setVisibility(8);
                            this.r.setVisibility(8);
                            this.k.setVisibility(8);
                            this.s.setVisibility(8);
                        }
                    } else if (this.e0.isNull(this.i0) || com.onetrust.otpublishers.headless.Internal.d.d(this.i0)) {
                        com.onetrust.otpublishers.headless.UI.Helper.n nVar9 = this.g0;
                        Context context9 = this.D;
                        TextView textView10 = this.h;
                        String str13 = this.P;
                        nVar9.getClass();
                        com.onetrust.otpublishers.headless.UI.Helper.n.b(context9, textView10, str13);
                    }
                }
                this.a0 = this.d0.optBoolean("HasLegIntOptOut", false);
                this.b0 = this.d0.optBoolean("HasConsentOptOut", false);
                this.Q = this.n0.b;
                String strOptString2 = this.d0.optString("Type");
                if (this.d0.optString("Status").contains("always") || com.onetrust.otpublishers.headless.Internal.d.g(strOptString2) || com.onetrust.otpublishers.headless.Internal.d.f(strOptString2)) {
                    this.I.setVisibility(8);
                    this.G.setVisibility(8);
                    this.J.setVisibility(8);
                    this.H.setVisibility(8);
                    this.j.setVisibility(8);
                    this.e.setVisibility(8);
                    if (this.a) {
                        this.c.setVisibility(8);
                        this.m.setVisibility(8);
                        this.z.setVisibility(8);
                        this.d.setVisibility(0);
                        this.l.setVisibility(0);
                    } else {
                        this.d.setVisibility(8);
                        this.l.setVisibility(8);
                        this.z.setVisibility(0);
                    }
                } else {
                    if (this.a0 && ((this.Q.equals("IAB2_PURPOSE") || this.Q.equals("IAB2V2_PURPOSE")) && this.Z)) {
                        this.J.setVisibility(0);
                        this.e.setVisibility(0);
                    } else {
                        this.J.setVisibility(4);
                        this.e.setVisibility(8);
                        this.H.setVisibility(8);
                        this.j.setVisibility(8);
                    }
                    if (!this.b0) {
                        this.I.setVisibility(8);
                        this.d.setVisibility(8);
                        this.G.setVisibility(8);
                        this.c.setVisibility(8);
                    } else if (this.a) {
                        this.I.setVisibility(0);
                        this.d.setVisibility(0);
                    } else {
                        this.I.setVisibility(8);
                        this.d.setVisibility(8);
                        this.K.setVisibility(0);
                        this.L.setVisibility(8);
                    }
                }
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.C c5 = this.j0.p;
            if (this.d0.optString("Status").contains("always") && com.onetrust.otpublishers.headless.Internal.d.d(c5.e)) {
                this.c.setVisibility(i);
                this.m.setVisibility(i);
                this.l.setVisibility(i);
                this.d.setVisibility(i);
            }
        }
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.D)) {
            com.onetrust.otpublishers.headless.UI.Helper.n nVar10 = this.g0;
            JSONObject jSONObject3 = this.d0;
            nVar10.getClass();
            String strA = com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObject3);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.D, strA, this.N, R.id.parent_group_consent_toggle);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.D, strA, this.N, R.id.parent_group_li_toggle);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.D, strA, this.N, R.id.consent_toggle);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.D, strA, this.N, R.id.legitInt_toggle);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.D, strA, this.N, R.id.consent_toggle_non_iab);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.D, strA, this.N, R.id.parent_consent_toggle_non_iab);
        }
        this.m0.a(this.V, this.k0);
        d();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void c(String str, View view) {
        try {
            boolean zIsChecked = this.H.isChecked();
            SwitchCompat switchCompat = this.H;
            this.E.updatePurposeLegitInterest(str, zIsChecked);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
            bVar.b = str;
            bVar.c = zIsChecked ? 1 : 0;
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.g0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.Y;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
            a(switchCompat, zIsChecked);
            b(this.H, true);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in setting subgroup consent parent for parentGroupLegitIntToggle "), 6, "OneTrust");
        }
    }

    public final void d() {
        final String str = this.n0.d;
        this.G.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(str, view);
            }
        });
        this.L.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.b(str, view);
            }
        });
        this.H.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.c(str, view);
            }
        });
        this.I.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.d(str, view);
            }
        });
        this.K.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.e(str, view);
            }
        });
        e();
    }

    public final /* synthetic */ void e(String str, View view) {
        a(str, this.K.isChecked(), this.K);
        a(str, this.K.isChecked());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void f(String str, View view) {
        boolean zIsChecked = this.J.isChecked();
        SwitchCompat switchCompat = this.J;
        this.E.updatePurposeLegitInterest(str, zIsChecked);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
        bVar.b = str;
        bVar.c = zIsChecked ? 1 : 0;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.g0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.Y;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
        a(switchCompat, zIsChecked);
    }

    public final void g() {
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVar = this.j0;
        String str = tVar.n.e;
        String str2 = tVar.o.e;
        this.G.setContentDescription(str);
        this.I.setContentDescription(str);
        this.K.setContentDescription(str);
        this.L.setContentDescription(str);
        this.J.setContentDescription(str2);
        this.H.setContentDescription(str2);
    }

    public final void h() {
        if (!this.c0 || this.R == null || !com.onetrust.otpublishers.headless.UI.mobiledatautils.f.b(this.d0)) {
            this.t.setVisibility(8);
            this.u.setVisibility(8);
            this.x.setVisibility(8);
            this.y.setVisibility(8);
            return;
        }
        if (this.R.equals("bottom")) {
            this.y.setVisibility(0);
            this.t.setVisibility(8);
            this.u.setVisibility(8);
        } else if (this.R.equals("top")) {
            this.t.setVisibility(0);
            this.u.setVisibility(0);
            this.x.setVisibility(8);
            this.y.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == R.id.back_to_pc) {
            dismiss();
            com.onetrust.otpublishers.headless.UI.adapter.d dVar = this.F;
            if (dVar != null) {
                dVar.a(4);
                return;
            }
            return;
        }
        boolean z = false;
        if (id == R.id.vendors_list_link || id == R.id.vendors_list_link_below || id == R.id.vendors_list_link_parent || id == R.id.vendors_list_link_parent_below_combined) {
            if (this.W.isAdded() || getActivity() == null) {
                return;
            }
            try {
                if (!this.d0.optBoolean("IsIabPurpose") && com.onetrust.otpublishers.headless.UI.mobiledatautils.f.a(this.d0)) {
                    z = true;
                }
                Bundle bundleA = z ? this.n0.a(this.h0) : this.n0.b(this.h0);
                bundleA.putBoolean("generalVendors", z);
                this.W.setArguments(bundleA);
                u uVar = this.W;
                uVar.f = this;
                uVar.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(uVar), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.g0;
                com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(12);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.Y;
                nVar.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
                return;
            } catch (JSONException e) {
                C0164n.a("error thrown onClick: Vendor list link ", e, 6, "OTPCDetail");
                return;
            }
        }
        if (id == R.id.view_legal_text) {
            com.onetrust.otpublishers.headless.Internal.d.a(this.D, this.n0.h);
            return;
        }
        if (id == R.id.view_legal_text_below || id == R.id.view_legal_text_parent || id == R.id.view_legal_text_parent_below_combined || id == R.id.view_legal_text_parent_below) {
            com.onetrust.otpublishers.headless.Internal.d.a(this.D, this.n0.h);
            return;
        }
        if (id != R.id.sdk_list_link && id != R.id.sdk_list_link_child && id != R.id.sdk_list_link_child_below && id != R.id.sdk_list_link_parent_below_combined) {
            if (id == R.id.view_iab_illustration || id == R.id.illustration_link_parent) {
                OTConfiguration oTConfiguration = this.k0;
                JSONObject jSONObject = this.d0;
                ViewOnClickListenerC0211g viewOnClickListenerC0211g = new ViewOnClickListenerC0211g();
                Bundle bundle = new Bundle();
                bundle.putString(LaunchRulesEngineConstants.Transform.TRANSFORM_TO_STRING, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
                viewOnClickListenerC0211g.setArguments(bundle);
                viewOnClickListenerC0211g.l = oTConfiguration;
                viewOnClickListenerC0211g.p = jSONObject;
                viewOnClickListenerC0211g.g = this.E;
                if (viewOnClickListenerC0211g.isAdded()) {
                    return;
                }
                viewOnClickListenerC0211g.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(viewOnClickListenerC0211g), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
                return;
            }
            return;
        }
        if (this.X.isAdded() || getActivity() == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject2 = this.d0;
            if (!jSONObject2.optBoolean("ShowSubgroup", false) || jSONObject2.getJSONArray("FirstPartyCookies").length() > 0) {
                arrayList.add(jSONObject2.getString("CustomGroupId"));
            }
            if (this.d0.has("SubGroups") && this.d0.optBoolean("ShowSubgroup", false)) {
                JSONArray jSONArray = this.d0.getJSONArray("SubGroups");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    if (!jSONObject3.optBoolean("ShowSubgroup", false) || jSONObject3.getJSONArray("FirstPartyCookies").length() > 0) {
                        arrayList.add(jSONObject3.getString("CustomGroupId"));
                    }
                }
            }
            bundle2.putString("OT_GROUP_ID_LIST", arrayList.toString());
            bundle2.putString("GroupName", this.d0.getString("GroupName"));
            bundle2.putString("CustomGroupId", this.d0.getString("CustomGroupId"));
            bundle2.putString("sdkLevelOptOutShow", this.o0);
            bundle2.putString("SDK_LIST_VIEW_TITLE", this.j0.q.a.e);
            bundle2.putString("ALWAYS_ACTIVE_TEXT", this.j0.p.e);
            bundle2.putString("ALWAYS_ACTIVE_TEXT_COLOR", this.j0.p.c);
        } catch (JSONException e2) {
            C0159i.a(e2, new StringBuilder("error in passing sdklist : "), 6, "OTPCDetail");
        }
        this.X.setArguments(bundle2);
        C0215k c0215k = this.X;
        c0215k.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(c0215k), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.g0;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.B;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext != null && this.E == null) {
            this.E = new OTPublishersHeadlessSDK(applicationContext);
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x02de  */
    /* JADX WARN: Code duplicated, block: B:77:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:83:0x0306  */
    /* JADX WARN: Code duplicated, block: B:92:0x0349  */
    /* JADX WARN: Code duplicated, block: B:94:0x034d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0354  */
    /* JADX WARN: Code duplicated, block: B:98:0x0367  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        JSONObject jSONObject;
        this.D = getContext();
        u.a aVar2 = u.p;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.Y;
        OTConfiguration oTConfiguration = this.k0;
        aVar2.getClass();
        u uVarA = u.a.a(aVar3, oTConfiguration);
        this.W = uVarA;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.E;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        uVarA.g = oTPublishersHeadlessSDK;
        OTConfiguration oTConfiguration2 = this.k0;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
        Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)});
        C0215k c0215k = new C0215k();
        c0215k.setArguments(bundleBundleOf);
        c0215k.d = oTConfiguration2;
        this.X = c0215k;
        Intrinsics.checkNotNullParameter(this, "listener");
        c0215k.f = this;
        C0215k c0215k2 = this.X;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.E;
        c0215k2.getClass();
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK2, "otPublishersHeadlessSDK");
        c0215k2.c = oTPublishersHeadlessSDK2;
        this.g0 = new com.onetrust.otpublishers.headless.UI.Helper.n();
        Bundle arguments = getArguments();
        this.n0 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.f();
        if (arguments != null) {
            string = arguments.getString("SUBGROUP_ARRAY");
            this.T = arguments.getInt("PARENT_POSITION");
            this.o0 = arguments.getString("sdkLevelOptOutShow");
        } else {
            string = "";
        }
        int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a(this.D, this.k0);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.f fVar = this.n0;
        Context context = this.D;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.E;
        fVar.getClass();
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            try {
                JSONObject jSONObject2 = new JSONObject(string);
                fVar.a = jSONObject2;
                fVar.e = jSONObject2.optBoolean("ShowSubgroup", false);
                fVar.f = fVar.a.optBoolean("ShowSubgroupToggle", false);
                fVar.g = fVar.a.optBoolean("ShowSubGroupDescription", false);
                fVar.b = fVar.a.optString("Type", "");
                fVar.c = fVar.a.optString("Type").equalsIgnoreCase("IAB2_STACK") || fVar.a.optString("Type").equalsIgnoreCase("IAB2V2_STACK");
                fVar.d = fVar.a.optString("CustomGroupId");
                com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = new com.onetrust.otpublishers.headless.UI.UIProperty.y(iA, context);
                fVar.l = yVar.c();
                fVar.m = yVar.a.b();
                JSONObject legacyPreferenceCenterData = oTPublishersHeadlessSDK3.getLegacyPreferenceCenterData();
                if (legacyPreferenceCenterData != null) {
                    fVar.h = legacyPreferenceCenterData.optString("IabLegalTextUrl");
                    fVar.i = legacyPreferenceCenterData.optBoolean("IsIabEnabled");
                    fVar.j = legacyPreferenceCenterData.optString("IabType");
                    fVar.n = oTPublishersHeadlessSDK3;
                    fVar.o = context;
                    fVar.k = legacyPreferenceCenterData.optString("PCGrpDescType", "");
                    com.onetrust.otpublishers.headless.UI.UIProperty.C c = fVar.l.p;
                    if (com.onetrust.otpublishers.headless.Internal.d.d(c.e)) {
                        c.e = legacyPreferenceCenterData.optString("AlwaysActiveText", "");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                        String str = c.c;
                        String strOptString = legacyPreferenceCenterData.optString("PcLinksTextColor");
                        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                            str = !com.onetrust.otpublishers.headless.Internal.d.d(strOptString) ? strOptString : "#3860BE";
                        }
                        c.c = str;
                    }
                    com.onetrust.otpublishers.headless.UI.UIProperty.t tVar = fVar.l;
                    tVar.p = c;
                    if (com.onetrust.otpublishers.headless.Internal.d.d(tVar.f)) {
                        fVar.l.f = legacyPreferenceCenterData.getString("PcTextColor");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.d(fVar.l.a)) {
                        fVar.l.a = legacyPreferenceCenterData.getString("PcBackgroundColor");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.d(fVar.l.e)) {
                        fVar.l.e = "#d1d1d1";
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.d(fVar.l.c)) {
                        fVar.l.c = "#67B54B";
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.d(fVar.l.d)) {
                        fVar.l.d = "#788381";
                    }
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.f.a(fVar.l.k, fVar.a, legacyPreferenceCenterData);
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.f.a(fVar.l.l, fVar.a, legacyPreferenceCenterData);
                    com.onetrust.otpublishers.headless.UI.UIProperty.C c2 = fVar.l.n;
                    String strOptString2 = legacyPreferenceCenterData.optString("BConsentText");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(c2.c)) {
                        c2.c = legacyPreferenceCenterData.optString("PcTextColor");
                    }
                    c2.e = strOptString2;
                    com.onetrust.otpublishers.headless.UI.UIProperty.C c3 = fVar.l.o;
                    String strOptString3 = legacyPreferenceCenterData.optString("BLegitInterestText");
                    if (com.onetrust.otpublishers.headless.Internal.d.d(c3.c)) {
                        c3.c = legacyPreferenceCenterData.optString("PcTextColor");
                    }
                    c3.e = strOptString3;
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.f.a(fVar.l.q, legacyPreferenceCenterData.optString("ThirdPartyCookieListText", "First Party Cookies"), legacyPreferenceCenterData);
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.f.a(fVar.l.r, legacyPreferenceCenterData.getString("VendorListText"), legacyPreferenceCenterData);
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.f.a(fVar.l.s, legacyPreferenceCenterData.optString("PCVendorFullLegalText", ""), legacyPreferenceCenterData);
                    fVar.l.t.b = legacyPreferenceCenterData.optString("PCenterBackText");
                    fVar.l.s.e = legacyPreferenceCenterData.optString("PCPrivacyLinkActionAriaLabel");
                }
            } catch (JSONException e) {
                C0164n.a("No Data found to initialize PC Detail Config, ", e, 6, "PC Detail");
            }
        }
        this.d0 = this.n0.a;
        if (this.m0 == null) {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar3 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
            this.m0 = eVar3;
            if (!eVar3.a(iA, this.D, this.E)) {
                dismiss();
                return null;
            }
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar4 = this.m0;
        if (eVar4 != null) {
            this.Z = eVar4.o;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.f fVar2 = this.n0;
        this.j0 = fVar2.l;
        this.l0 = fVar2.m;
        Context context2 = this.D;
        SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string2);
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z3) {
            if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences2, string3);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string4 = sharedPreferences.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string4);
        if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string4);
            } catch (JSONException e2) {
                C0159i.a(e2, new StringBuilder("Error on getting vendor count for categories : "), 6, "OTSPUtils");
                jSONObject = new JSONObject();
            }
        }
        this.p0 = jSONObject;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.g0;
        Context context3 = this.D;
        int i = R.layout.ot_preference_center_details_fragment;
        nVar.getClass();
        View viewA = com.onetrust.otpublishers.headless.UI.Helper.n.a(context3, layoutInflater, viewGroup, i);
        this.O = (RelativeLayout) viewA.findViewById(R.id.main_sub_layout);
        this.b = (TextView) viewA.findViewById(R.id.parent_group_name);
        this.g = (TextView) viewA.findViewById(R.id.parent_group_desc);
        this.f = (TextView) viewA.findViewById(R.id.sub_group_name);
        this.h = (TextView) viewA.findViewById(R.id.sub_group_desc);
        this.S = (FrameLayout) viewA.findViewById(R.id.group_layout);
        this.N = (RelativeLayout) viewA.findViewById(R.id.pc_details_main_layout);
        this.d = (TextView) viewA.findViewById(R.id.tv_consent);
        this.e = (TextView) viewA.findViewById(R.id.tv_legit_Int);
        this.G = viewA.findViewById(R.id.parent_group_consent_toggle);
        this.I = viewA.findViewById(R.id.consent_toggle);
        this.J = viewA.findViewById(R.id.legitInt_toggle);
        this.U = (ImageView) viewA.findViewById(R.id.back_to_pc);
        this.i = (TextView) viewA.findViewById(R.id.vendors_list_link);
        this.k = (TextView) viewA.findViewById(R.id.view_legal_text);
        this.c = (TextView) viewA.findViewById(R.id.parent_tv_consent);
        this.j = (TextView) viewA.findViewById(R.id.parent_tv_legit_Int);
        this.H = viewA.findViewById(R.id.parent_group_li_toggle);
        this.K = viewA.findViewById(R.id.consent_toggle_non_iab);
        this.L = viewA.findViewById(R.id.parent_consent_toggle_non_iab);
        this.M = viewA.findViewById(R.id.rv_pc_details);
        this.m = (TextView) viewA.findViewById(R.id.alwaysActiveText);
        this.l = (TextView) viewA.findViewById(R.id.alwaysActiveTextChild);
        this.z = (TextView) viewA.findViewById(R.id.alwaysActiveText_non_iab);
        this.n = (TextView) viewA.findViewById(R.id.vendors_list_link_below);
        this.o = (TextView) viewA.findViewById(R.id.view_legal_text_below);
        this.q = (TextView) viewA.findViewById(R.id.vendors_list_link_parent);
        this.r = (TextView) viewA.findViewById(R.id.view_legal_text_parent);
        this.s = (TextView) viewA.findViewById(R.id.view_legal_text_parent_below);
        this.t = (TextView) viewA.findViewById(R.id.sdk_list_link);
        this.u = (TextView) viewA.findViewById(R.id.sdk_list_link_child);
        this.x = (TextView) viewA.findViewById(R.id.sdk_list_link_parent_below_combined);
        this.y = (TextView) viewA.findViewById(R.id.sdk_list_link_child_below);
        this.v = (TextView) viewA.findViewById(R.id.vendors_list_link_parent_below_combined);
        this.w = (TextView) viewA.findViewById(R.id.view_legal_text_parent_below_combined);
        this.A = (TextView) viewA.findViewById(R.id.parent_alwaysActiveText_non_iab);
        this.V = (TextView) viewA.findViewById(R.id.view_powered_by_logo);
        this.p = (TextView) viewA.findViewById(R.id.view_iab_illustration);
        this.q0 = (TextView) viewA.findViewById(R.id.illustration_link_parent);
        this.M.setHasFixedSize(true);
        this.M.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.U.setOnClickListener(this);
        this.i.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.q0.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.q.setOnClickListener(this);
        this.r.setOnClickListener(this);
        this.v.setOnClickListener(this);
        this.w.setOnClickListener(this);
        this.s.setOnClickListener(this);
        this.t.setOnClickListener(this);
        this.u.setOnClickListener(this);
        this.x.setOnClickListener(this);
        this.y.setOnClickListener(this);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("OTPCDetail", this.D, viewA);
        try {
            b();
        } catch (JSONException e3) {
            C0159i.a(e3, new StringBuilder("error in populating views with data "), 6, "OneTrust");
        }
        return viewA;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        this.Y = null;
        this.F = null;
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        c();
    }

    public final void e() {
        final String str = this.n0.d;
        this.J.setChecked(this.E.getPurposeLegitInterestLocal(str) == 1);
        if (this.E.getPurposeLegitInterestLocal(str) == 1) {
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.g0;
            Context context = this.D;
            SwitchCompat switchCompat = this.J;
            com.onetrust.otpublishers.headless.UI.UIProperty.t tVar = this.n0.l;
            String str2 = tVar.e;
            String str3 = tVar.c;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(context, switchCompat, str2, str3);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.g0;
            Context context2 = this.D;
            SwitchCompat switchCompat2 = this.J;
            com.onetrust.otpublishers.headless.UI.UIProperty.t tVar2 = this.n0.l;
            String str4 = tVar2.e;
            String str5 = tVar2.d;
            nVar2.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(context2, switchCompat2, str4, str5);
        }
        this.J.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.f(str, view);
            }
        });
    }

    public final void f() {
        TextView textView = this.k;
        textView.setPaintFlags(textView.getPaintFlags() | 8);
        TextView textView2 = this.o;
        textView2.setPaintFlags(textView2.getPaintFlags() | 8);
        TextView textView3 = this.p;
        textView3.setPaintFlags(textView3.getPaintFlags() | 8);
        TextView textView4 = this.q0;
        textView4.setPaintFlags(textView4.getPaintFlags() | 8);
        TextView textView5 = this.r;
        textView5.setPaintFlags(textView5.getPaintFlags() | 8);
        TextView textView6 = this.s;
        textView6.setPaintFlags(textView6.getPaintFlags() | 8);
        this.w.setPaintFlags(this.s.getPaintFlags() | 8);
        TextView textView7 = this.i;
        textView7.setPaintFlags(textView7.getPaintFlags() | 8);
        TextView textView8 = this.n;
        textView8.setPaintFlags(textView8.getPaintFlags() | 8);
        TextView textView9 = this.q;
        textView9.setPaintFlags(textView9.getPaintFlags() | 8);
        TextView textView10 = this.v;
        textView10.setPaintFlags(textView10.getPaintFlags() | 8);
        TextView textView11 = this.u;
        textView11.setPaintFlags(textView11.getPaintFlags() | 8);
        TextView textView12 = this.t;
        textView12.setPaintFlags(textView12.getPaintFlags() | 8);
        TextView textView13 = this.x;
        textView13.setPaintFlags(textView13.getPaintFlags() | 8);
        TextView textView14 = this.y;
        textView14.setPaintFlags(textView14.getPaintFlags() | 8);
    }

    public final /* synthetic */ void a(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.B = (BottomSheetDialog) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.g0;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.B;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
        this.B.setCancelable(false);
        BottomSheetDialog bottomSheetDialog2 = this.B;
        if (bottomSheetDialog2 != null && (jSONObject = this.d0) != null) {
            this.g0.getClass();
            bottomSheetDialog2.setTitle(com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObject));
        }
        this.B.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 4) {
            return false;
        }
        dismiss();
        com.onetrust.otpublishers.headless.UI.adapter.d dVar = this.F;
        if (dVar == null) {
            return false;
        }
        dVar.a(4);
        return false;
    }

    public final void a(TextView textView) {
        if (com.onetrust.otpublishers.headless.Internal.d.e(this.m0.M)) {
            textView.setVisibility(8);
            if (com.onetrust.otpublishers.headless.UI.Helper.n.b(this.d0)) {
                this.p.setVisibility(0);
                if (com.onetrust.otpublishers.headless.Internal.a.a(this.d0.optJSONArray("SubGroups"))) {
                    return;
                }
                this.q0.setVisibility(0);
                return;
            }
            return;
        }
        textView.setVisibility(0);
    }

    public final /* synthetic */ void d(String str, View view) {
        a(str, this.I.isChecked(), this.I);
        a(str, this.I.isChecked());
    }

    public final void a(String str, View view) {
        try {
            a(str, this.G.isChecked(), this.G);
            SwitchCompat switchCompat = this.G;
            JSONArray jSONArrayOptJSONArray = this.d0.optJSONArray("FirstPartyCookies");
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray) && jSONArrayOptJSONArray.length() > 0) {
                a(str, switchCompat.isChecked());
            }
            b(this.G, false);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in setting subgroup consent parent for parentGroupConsentToggle "), 6, "OneTrust");
        }
    }

    public final void b(String str, View view) {
        try {
            a(str, this.L.isChecked(), this.L);
            SwitchCompat switchCompat = this.L;
            JSONArray jSONArrayOptJSONArray = this.d0.optJSONArray("FirstPartyCookies");
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray) && jSONArrayOptJSONArray.length() > 0) {
                a(str, switchCompat.isChecked());
            }
            b(this.L, false);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in setting subgroup consent parent for parentGroupConsentToggleNonIab "), 6, "OneTrust");
        }
    }

    public final void c() {
        String str = this.n0.d;
        boolean z = this.E.getPurposeConsentLocal(str) == 1;
        if (this.a) {
            boolean z2 = this.E.getPurposeLegitInterestLocal(str) == 1;
            this.G.setChecked(z);
            this.H.setChecked(z2);
            a(this.G, z);
            a(this.H, z2);
            this.I.setChecked(z);
            a(this.I, z);
            this.J.setChecked(z2);
            a(this.J, z2);
            return;
        }
        this.L.setChecked(z);
        a(this.L, z);
        this.K.setChecked(z);
        a(this.K, z);
    }

    public final void a(String str, boolean z, SwitchCompat switchCompat) {
        C0155e.a("Updating consent of parent :", z, 3, "OTPCDetail");
        this.E.updatePurposeConsent(str, z);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(7);
        bVar.b = str;
        bVar.c = z ? 1 : 0;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.g0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.Y;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
        a(switchCompat, z);
    }

    public final void a(SwitchCompat switchCompat, boolean z) {
        if (z) {
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.g0;
            Context context = this.D;
            com.onetrust.otpublishers.headless.UI.UIProperty.t tVar = this.n0.l;
            String str = tVar.e;
            String str2 = tVar.c;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(context, switchCompat, str, str2);
            return;
        }
        com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.g0;
        Context context2 = this.D;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVar2 = this.n0.l;
        String str3 = tVar2.e;
        String str4 = tVar2.d;
        nVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(context2, switchCompat, str3, str4);
    }

    public final void a(String str, boolean z) {
        JSONArray jSONArrayB = new com.onetrust.otpublishers.headless.Internal.Helper.K(this.D).b(str);
        for (int i = 0; i < jSONArrayB.length(); i++) {
            try {
                this.E.updateSDKConsentStatus(jSONArrayB.get(i).toString(), z);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error while Updating consent of SDK "), 6, "OTPCDetail");
            }
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            dismiss();
            com.onetrust.otpublishers.headless.UI.adapter.d dVar = this.F;
            if (dVar != null) {
                dVar.a(i);
            }
        }
        if (i == 3) {
            u.a aVar = u.p;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.Y;
            OTConfiguration oTConfiguration = this.k0;
            aVar.getClass();
            u uVarA = u.a.a(aVar2, oTConfiguration);
            this.W = uVarA;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.E;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            uVarA.g = oTPublishersHeadlessSDK;
        }
    }

    public final void b(SwitchCompat switchCompat, boolean z) throws JSONException {
        if (this.d0.has("SubGroups")) {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.f fVar = this.n0;
            JSONArray jSONArray = this.d0.getJSONArray("SubGroups");
            boolean zIsChecked = switchCompat.isChecked();
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.E;
            fVar.getClass();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                boolean zOptBoolean = jSONObject.optBoolean("HasConsentOptOut", false);
                String string = jSONObject.getString("CustomGroupId");
                if (z) {
                    if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(string) >= 0) {
                        oTPublishersHeadlessSDK.updatePurposeLegitInterest(string, zIsChecked);
                    }
                } else if (zOptBoolean) {
                    oTPublishersHeadlessSDK.updatePurposeConsent(string, zIsChecked);
                    JSONArray jSONArrayB = new com.onetrust.otpublishers.headless.Internal.Helper.K(fVar.o).b(string);
                    OTLogger.a("PC Detail", 4, "SDKs of group : " + string + " is " + jSONArrayB);
                    for (int i2 = 0; i2 < jSONArrayB.length(); i2++) {
                        try {
                            fVar.n.updateSDKConsentStatus(jSONArrayB.get(i2).toString(), zIsChecked);
                        } catch (JSONException e) {
                            C0159i.a(e, new StringBuilder("Error in setting group sdk status "), 6, "OneTrust");
                        }
                    }
                }
            }
            this.C.notifyDataSetChanged();
        }
    }

    public final void a(String str, boolean z, boolean z2) {
        if (!z2) {
            if (this.a) {
                this.G.setChecked(z);
                this.E.updatePurposeConsent(str, z);
                a(this.G, z);
                return;
            } else {
                this.L.setChecked(z);
                this.E.updatePurposeConsent(str, z);
                a(this.L, z);
                return;
            }
        }
        this.H.setChecked(z);
        this.E.updatePurposeLegitInterest(str, z);
        a(this.H, z);
    }

    @Override // com.onetrust.otpublishers.headless.UI.adapter.h
    public final void a() {
        c();
        com.onetrust.otpublishers.headless.UI.adapter.c cVar = this.C;
        if (cVar != null) {
            cVar.notifyDataSetChanged();
        }
    }
}

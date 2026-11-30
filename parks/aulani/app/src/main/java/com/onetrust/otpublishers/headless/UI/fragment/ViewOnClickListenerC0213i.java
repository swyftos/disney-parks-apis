package com.onetrust.otpublishers.headless.UI.fragment;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.os.BundleKt;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0154d;
import com.onetrust.otpublishers.headless.Internal.Helper.C0155e;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ViewOnClickListenerC0213i extends BottomSheetDialogFragment implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a, com.onetrust.otpublishers.headless.UI.adapter.h {
    public C0215k A;
    public C0206b B;
    public OTConfiguration D;
    public com.onetrust.otpublishers.headless.UI.Helper.n E;
    public com.onetrust.otpublishers.headless.UI.UIProperty.s F;
    public View G;
    public View H;
    public View I;
    public View J;
    public View K;
    public View L;
    public TextView M;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.e N;
    public TextView O;
    public TextView P;
    public View Q;
    public View R;
    public int S;
    public boolean T;
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public TextView j;
    public RecyclerView k;
    public Button l;
    public Button m;
    public Button n;
    public BottomSheetDialog o;
    public ImageView p;
    public ImageView q;
    public ImageView r;
    public TextView s;
    public Button t;
    public RelativeLayout u;
    public Context v;
    public LinearLayout w;
    public LinearLayout x;
    public OTPublishersHeadlessSDK y;
    public u z;
    public com.onetrust.otpublishers.headless.Internal.Event.a C = new com.onetrust.otpublishers.headless.Internal.Event.a();
    public boolean U = true;

    public final void a(com.onetrust.otpublishers.headless.UI.Helper.c cVar, ImageView imageView, TextView textView, Button button) {
        imageView.setVisibility(cVar.o);
        imageView.setContentDescription(cVar.d());
        textView.setVisibility(cVar.s);
        imageView.getDrawable().setTint(Color.parseColor(cVar.e()));
        int i = 0;
        if (cVar.t == 0) {
            button.setVisibility(0);
            button.setText(cVar.d());
            button.setTextColor(Color.parseColor(cVar.e()));
            if (!com.onetrust.otpublishers.headless.Internal.d.d(cVar.a.b)) {
                button.setTextSize(Float.parseFloat(cVar.q));
            }
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.E;
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = cVar.a;
            OTConfiguration oTConfiguration = this.D;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(button, iVar, oTConfiguration);
            com.onetrust.otpublishers.headless.UI.Helper.n.a(this.v, button, cVar.r, cVar.b, cVar.d);
        } else if (cVar.s == 0) {
            textView.setText(cVar.d());
            textView.setTextColor(Color.parseColor(cVar.e()));
            com.onetrust.otpublishers.headless.UI.UIProperty.s sVar = this.F;
            if (sVar == null || sVar.a) {
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            }
        }
        View view = this.K;
        if (cVar.s == 8 && cVar.o == 8 && cVar.t == 8) {
            i = 8;
        }
        view.setVisibility(i);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:20:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:21:0x00df  */
    /* JADX WARN: Code duplicated, block: B:24:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:35:0x0141  */
    /* JADX WARN: Code duplicated, block: B:37:0x0145  */
    /* JADX WARN: Code duplicated, block: B:38:0x014c  */
    /* JADX WARN: Code duplicated, block: B:41:0x015e  */
    public final void b() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z2;
        boolean zH;
        String proxyDomainURLString;
        com.onetrust.otpublishers.headless.UI.Helper.c cVar = this.N.i;
        this.q.setVisibility(cVar.o);
        this.q.setContentDescription(this.N.u.P.a());
        if (cVar.o == 0) {
            int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a((Context) requireActivity(), true);
            int iA2 = com.onetrust.otpublishers.headless.UI.Helper.n.a((Context) requireActivity(), false) / 2;
            int i = iA / 9;
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ot_margin_very_small);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iA2, i);
            layoutParams.addRule(14);
            layoutParams.setMargins(0, dimensionPixelSize, 0, 0);
            this.q.setLayoutParams(layoutParams);
            if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(this.v)) {
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iA2, i);
                layoutParams2.addRule(18);
                layoutParams2.setMargins(0, dimensionPixelSize, getResources().getDimensionPixelSize(R.dimen.ot_logo_margin), 0);
                this.q.setLayoutParams(layoutParams2);
            }
            Context context = this.v;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                zH = com.onetrust.otpublishers.headless.cmp.g.h(context);
                z2 = false;
            } else {
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z3) {
                    if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        hVar = null;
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
                            hVar = null;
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
                        hVar = null;
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                boolean z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z4) {
                    if (C0158h.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                z2 = false;
                zH = sharedPreferences.getBoolean("OTT_LOAD_OFFLINE_DATA", false);
            }
            if (zH) {
                OTConfiguration oTConfiguration = this.D;
                if (oTConfiguration == null || oTConfiguration.getPcLogo() == null) {
                    return;
                }
                OTLogger.a("PreferenceCenter", 3, "Loading offline logo for PC.");
                this.q.setImageDrawable(this.D.getPcLogo());
                return;
            }
            if (com.onetrust.otpublishers.headless.Internal.Network.g.b(this.v)) {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.v.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
                    z2 = true;
                }
                C0155e.a("isConnected = ", z2, 4, "NWUtils");
                if (!z2) {
                    OTConfiguration oTConfiguration2 = this.D;
                    if (oTConfiguration2 == null || oTConfiguration2.getPcLogo() == null) {
                        return;
                    }
                    OTLogger.a("PreferenceCenter", 3, "Loading offline set logo for PC.");
                    this.q.setImageDrawable(this.D.getPcLogo());
                    return;
                }
            }
            String strD = cVar.d();
            try {
                proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.PCLogo(new URL(strD)));
            } catch (MalformedURLException e) {
                OTLogger.a("PreferenceCenter", 6, "Error while fetching PC Logo using proxy" + e.getMessage());
                proxyDomainURLString = null;
            }
            com.onetrust.otpublishers.headless.UI.extensions.f.a(R.drawable.ic_ot, 10000, this.q, proxyDomainURLString, strD, "Preference Center");
        }
    }

    public final void c() {
        com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar = this.N;
        if (eVar.z != null) {
            a(eVar, this.f);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar2 = this.N;
            if (eVar2.A != null) {
                a(eVar2, this.j);
            } else {
                this.j.setVisibility(8);
            }
            a(this.N, this.g);
        } else {
            this.f.setVisibility(8);
            this.g.setVisibility(8);
            this.j.setVisibility(8);
            this.r.setVisibility(8);
            this.L.setVisibility(8);
        }
        if ("true".equals(this.N.G)) {
            a(this.N, this.i);
            a(this.N, this.h);
        } else {
            this.i.setVisibility(8);
            this.h.setVisibility(8);
        }
    }

    public final void d() {
        String str = this.N.t;
        C0154d.a("setSectionDividerColor PC: ", 3, str, "OT_Automation");
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(str, this.G);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(str, this.H);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(str, this.Q);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(str, this.R);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(str, this.I);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(str, this.J);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(str, this.L);
    }

    public final void e() {
        if (!this.T) {
            this.R.setVisibility(8);
        }
        if (this.O.getVisibility() == 8) {
            this.Q.setVisibility(8);
        }
        if (!this.N.K || !this.U) {
            this.R.setVisibility(8);
            if (!this.T) {
                this.O.setVisibility(8);
                this.Q.setVisibility(8);
                this.I.setVisibility(8);
            }
        }
        if (this.N.p.length() > 0) {
            return;
        }
        this.P.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_allow_all) {
            this.y.saveConsent(OTConsentInteractionType.PC_ALLOW_ALL);
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(8);
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.C;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
            bVar2.d = OTConsentInteractionType.PC_ALLOW_ALL;
            com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.C;
            nVar2.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar2, aVar2);
            a(1, false);
            return;
        }
        if (id == R.id.btn_confirm_choices) {
            this.y.saveConsent(OTConsentInteractionType.PC_CONFIRM);
            com.onetrust.otpublishers.headless.UI.Helper.n nVar3 = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.b bVar3 = new com.onetrust.otpublishers.headless.Internal.Event.b(10);
            com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.C;
            nVar3.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar3, aVar3);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar4 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
            bVar4.d = OTConsentInteractionType.PC_CONFIRM;
            com.onetrust.otpublishers.headless.UI.Helper.n nVar4 = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar4 = this.C;
            nVar4.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar4, aVar4);
            a(1, false);
            return;
        }
        if (id == R.id.close_pc || id == R.id.close_pc_text || id == R.id.close_pc_button) {
            this.y.resetUpdatedConsent();
            com.onetrust.otpublishers.headless.UI.Helper.n nVar5 = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.b bVar5 = new com.onetrust.otpublishers.headless.Internal.Event.b(6);
            com.onetrust.otpublishers.headless.Internal.Event.a aVar5 = this.C;
            nVar5.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar5, aVar5);
            a(2, true);
            return;
        }
        if (id == R.id.btn_reject_PC) {
            this.y.saveConsent(OTConsentInteractionType.PC_REJECT_ALL);
            com.onetrust.otpublishers.headless.UI.Helper.n nVar6 = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.b bVar6 = new com.onetrust.otpublishers.headless.Internal.Event.b(9);
            com.onetrust.otpublishers.headless.Internal.Event.a aVar6 = this.C;
            nVar6.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar6, aVar6);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar7 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
            bVar7.d = OTConsentInteractionType.PC_REJECT_ALL;
            com.onetrust.otpublishers.headless.UI.Helper.n nVar7 = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar7 = this.C;
            nVar7.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar7, aVar7);
            a(1, false);
            return;
        }
        if (id == R.id.view_all_vendors) {
            if (this.z.isAdded() || getActivity() == null) {
                OTLogger.a("PreferenceCenter", 6, "Show Vendors: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", false);
            this.z.setArguments(bundle);
            u uVar = this.z;
            uVar.f = this;
            uVar.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(uVar), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            com.onetrust.otpublishers.headless.UI.Helper.n nVar8 = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.b bVar8 = new com.onetrust.otpublishers.headless.Internal.Event.b(12);
            com.onetrust.otpublishers.headless.Internal.Event.a aVar8 = this.C;
            nVar8.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar8, aVar8);
            return;
        }
        if (id == R.id.cookie_policy_link) {
            com.onetrust.otpublishers.headless.Internal.d.a(this.v, this.N.q);
            return;
        }
        if (id == R.id.text_copy) {
            Context context = this.v;
            TextView textView = this.g;
            String str = this.N.u.s;
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("copiedText", textView.getText().toString()));
            Toast.makeText(context, str, 0).show();
            return;
        }
        if (id == R.id.view_all_sdks) {
            if (this.A.isAdded() || getActivity() == null) {
                OTLogger.a("PreferenceCenter", 6, "renderSDKListFragment: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle2 = new Bundle();
            com.onetrust.otpublishers.headless.UI.mobiledatautils.g gVar = new com.onetrust.otpublishers.headless.UI.mobiledatautils.g();
            gVar.a(this.S, this.v, this.y);
            if (com.onetrust.otpublishers.headless.UI.mobiledatautils.g.a(com.onetrust.otpublishers.headless.Internal.Helper.I.a(gVar.b)).isEmpty()) {
                this.U = false;
            }
            bundle2.putString("OT_GROUP_ID_LIST", com.onetrust.otpublishers.headless.UI.mobiledatautils.g.a(com.onetrust.otpublishers.headless.Internal.Helper.I.a(gVar.b)).toString());
            bundle2.putString("sdkLevelOptOutShow", this.N.H);
            com.onetrust.otpublishers.headless.UI.Helper.c cVar = this.N.w;
            bundle2.putString("ALWAYS_ACTIVE_TEXT", cVar.d());
            bundle2.putString("ALWAYS_ACTIVE_TEXT_COLOR", cVar.e());
            this.A.setArguments(bundle2);
            C0215k c0215k = this.A;
            c0215k.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(c0215k), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.E;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.o;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
    }

    public final void onCreate(Bundle bundle) {
        Context applicationContext;
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(getContext(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) && (applicationContext = requireContext().getApplicationContext()) != null && this.y == null) {
            this.y = new OTPublishersHeadlessSDK(applicationContext);
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.i$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x02a8 A[Catch: RuntimeException -> 0x0448, TryCatch #0 {RuntimeException -> 0x0448, blocks: (B:8:0x0232, B:12:0x026a, B:14:0x0275, B:16:0x0289, B:26:0x02db, B:32:0x02e6, B:36:0x02f4, B:38:0x02fc, B:41:0x0305, B:43:0x0341, B:45:0x0345, B:47:0x0358, B:49:0x0382, B:50:0x0391, B:52:0x041d, B:53:0x0431, B:46:0x034f, B:13:0x0270, B:17:0x02a8, B:19:0x02ac, B:21:0x02b7, B:23:0x02cb, B:20:0x02b2), top: B:58:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x02ac A[Catch: RuntimeException -> 0x0448, TryCatch #0 {RuntimeException -> 0x0448, blocks: (B:8:0x0232, B:12:0x026a, B:14:0x0275, B:16:0x0289, B:26:0x02db, B:32:0x02e6, B:36:0x02f4, B:38:0x02fc, B:41:0x0305, B:43:0x0341, B:45:0x0345, B:47:0x0358, B:49:0x0382, B:50:0x0391, B:52:0x041d, B:53:0x0431, B:46:0x034f, B:13:0x0270, B:17:0x02a8, B:19:0x02ac, B:21:0x02b7, B:23:0x02cb, B:20:0x02b2), top: B:58:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x02b2 A[Catch: RuntimeException -> 0x0448, TryCatch #0 {RuntimeException -> 0x0448, blocks: (B:8:0x0232, B:12:0x026a, B:14:0x0275, B:16:0x0289, B:26:0x02db, B:32:0x02e6, B:36:0x02f4, B:38:0x02fc, B:41:0x0305, B:43:0x0341, B:45:0x0345, B:47:0x0358, B:49:0x0382, B:50:0x0391, B:52:0x041d, B:53:0x0431, B:46:0x034f, B:13:0x0270, B:17:0x02a8, B:19:0x02ac, B:21:0x02b7, B:23:0x02cb, B:20:0x02b2), top: B:58:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x02cb A[Catch: RuntimeException -> 0x0448, TryCatch #0 {RuntimeException -> 0x0448, blocks: (B:8:0x0232, B:12:0x026a, B:14:0x0275, B:16:0x0289, B:26:0x02db, B:32:0x02e6, B:36:0x02f4, B:38:0x02fc, B:41:0x0305, B:43:0x0341, B:45:0x0345, B:47:0x0358, B:49:0x0382, B:50:0x0391, B:52:0x041d, B:53:0x0431, B:46:0x034f, B:13:0x0270, B:17:0x02a8, B:19:0x02ac, B:21:0x02b7, B:23:0x02cb, B:20:0x02b2), top: B:58:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x02d8  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        this.v = getContext();
        u.a aVar2 = u.p;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.C;
        OTConfiguration oTConfiguration = this.D;
        aVar2.getClass();
        u uVarA = u.a.a(aVar3, oTConfiguration);
        this.z = uVarA;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        uVarA.g = oTPublishersHeadlessSDK;
        OTConfiguration oTConfiguration2 = this.D;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
        Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)});
        C0215k c0215k = new C0215k();
        c0215k.setArguments(bundleBundleOf);
        c0215k.d = oTConfiguration2;
        this.A = c0215k;
        Intrinsics.checkNotNullParameter(this, "listener");
        c0215k.f = this;
        C0215k c0215k2 = this.A;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.y;
        c0215k2.getClass();
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK2, "otPublishersHeadlessSDK");
        c0215k2.c = oTPublishersHeadlessSDK2;
        this.E = new com.onetrust.otpublishers.headless.UI.Helper.n();
        View viewA = com.onetrust.otpublishers.headless.UI.Helper.n.a(this.v, layoutInflater, viewGroup, R.layout.fragment_ot_pc);
        RecyclerView recyclerViewFindViewById = viewA.findViewById(R.id.preferences_list);
        this.k = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.k.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.k.setNestedScrollingEnabled(false);
        this.u = (RelativeLayout) viewA.findViewById(R.id.pc_layout);
        this.w = (LinearLayout) viewA.findViewById(R.id.footer_layout);
        this.x = (LinearLayout) viewA.findViewById(R.id.allow_all_layout);
        this.b = (TextView) viewA.findViewById(R.id.main_text);
        this.c = (TextView) viewA.findViewById(R.id.preferences_header);
        this.m = (Button) viewA.findViewById(R.id.btn_confirm_choices);
        this.a = (TextView) viewA.findViewById(R.id.main_info_text);
        this.p = (ImageView) viewA.findViewById(R.id.close_pc);
        this.s = (TextView) viewA.findViewById(R.id.close_pc_text);
        this.t = (Button) viewA.findViewById(R.id.close_pc_button);
        this.O = (TextView) viewA.findViewById(R.id.ot_pc_vendor_sdk_list_section_header);
        this.P = (TextView) viewA.findViewById(R.id.view_all_sdks);
        this.Q = viewA.findViewById(R.id.ot_pc_vendor_sdk_list_header_line_break);
        this.R = viewA.findViewById(R.id.ot_pc_vendor_list_line_break);
        this.d = (TextView) viewA.findViewById(R.id.view_all_vendors);
        this.n = (Button) viewA.findViewById(R.id.btn_reject_PC);
        this.l = (Button) viewA.findViewById(R.id.btn_allow_all);
        this.e = (TextView) viewA.findViewById(R.id.cookie_policy_link);
        this.q = (ImageView) viewA.findViewById(R.id.pc_logo);
        this.r = (ImageView) viewA.findViewById(R.id.text_copy);
        this.G = viewA.findViewById(R.id.ot_pc_vendor_sdk_list_section_divider);
        this.L = viewA.findViewById(R.id.dsId_divider);
        this.H = viewA.findViewById(R.id.ot_pc_allow_all_layout_top_divider);
        this.I = viewA.findViewById(R.id.ot_pc_preferences_header_top_divider);
        this.J = viewA.findViewById(R.id.ot_pc_preferences_list_top_divider);
        this.K = viewA.findViewById(R.id.pc_title_divider);
        this.f = (TextView) viewA.findViewById(R.id.dsid_title);
        this.g = (TextView) viewA.findViewById(R.id.dsid);
        this.h = (TextView) viewA.findViewById(R.id.time_stamp);
        this.i = (TextView) viewA.findViewById(R.id.time_stamp_title);
        this.j = (TextView) viewA.findViewById(R.id.dsid_description);
        this.M = (TextView) viewA.findViewById(R.id.view_powered_by_logo);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.E;
        LinearLayout linearLayout = this.w;
        Context context = this.v;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(linearLayout, context);
        this.l.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.s.setOnClickListener(this);
        this.t.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.P.setOnClickListener(this);
        this.r.setOnClickListener(this);
        this.N = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.v, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("PreferenceCenter", this.v, viewA);
            int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a(this.v, this.D);
            this.S = iA;
            if (!this.N.a(iA, this.v, this.y)) {
                dismiss();
            }
            this.F = this.N.v;
            try {
                com.onetrust.otpublishers.headless.UI.mobiledatautils.g gVar = new com.onetrust.otpublishers.headless.UI.mobiledatautils.g();
                gVar.a(this.S, this.v, this.y);
                this.U = !com.onetrust.otpublishers.headless.UI.mobiledatautils.g.a(com.onetrust.otpublishers.headless.Internal.Helper.I.a(gVar.b)).isEmpty();
                Context context2 = this.v;
                SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                String str = "";
                if (z2) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string);
                        z = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z = true;
                            hVar = hVar2;
                            aVar = null;
                        } else {
                            z = false;
                            aVar = null;
                        }
                    }
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                        hVar = hVar3;
                        aVar = null;
                    } else {
                        z = false;
                        aVar = null;
                        hVar = null;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                String string2 = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                    str = string2;
                }
                this.T = "IAB2".equalsIgnoreCase(str) || "IAB2V2".equalsIgnoreCase(str);
                a(this.N.a, this.b);
                ViewCompat.setAccessibilityHeading(this.b, true);
                a(this.N.b, this.a);
                a(this.N.e, this.e);
                ViewCompat.setAccessibilityDelegate(this.e, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(this.N.u.S.a()));
                TextView textView = this.e;
                com.onetrust.otpublishers.headless.UI.UIProperty.s sVar = this.F;
                if (sVar == null || sVar.a) {
                    textView.setPaintFlags(textView.getPaintFlags() | 8);
                }
                a(this.N.f, this.O);
                ViewCompat.setAccessibilityHeading(this.O, true);
                a(this.N.g, this.d);
                a(this.N.h, this.P);
                String str2 = this.N.s;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                    com.onetrust.otpublishers.headless.UI.Helper.i.a(this.d, str2);
                    com.onetrust.otpublishers.headless.UI.Helper.i.a(this.P, str2);
                    com.onetrust.otpublishers.headless.UI.Helper.n.a(this.r, str2);
                }
                b();
                com.onetrust.otpublishers.headless.UI.Helper.c cVar = this.N.j;
                a(cVar, this.c);
                ViewCompat.setAccessibilityHeading(this.c, true);
                com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar2 = this.N;
                com.onetrust.otpublishers.headless.UI.Helper.c cVar2 = eVar2.k;
                com.onetrust.otpublishers.headless.UI.Helper.c cVar3 = eVar2.l;
                com.onetrust.otpublishers.headless.UI.Helper.c cVar4 = eVar2.m;
                a(cVar2.r, cVar3.r, cVar4.r);
                a(cVar2, this.l);
                a(cVar3, this.n);
                a(cVar4, this.m);
                this.k.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.d(this.v, this.N, this.y, this.C, this, this.D));
                String str3 = this.N.r;
                this.u.setBackgroundColor(Color.parseColor(str3));
                this.k.setBackgroundColor(Color.parseColor(str3));
                this.w.setBackgroundColor(Color.parseColor(str3));
                OTLogger.a("OT_Automation", 3, "BG color PC: " + str3);
                a(this.N.n, this.p, this.s, this.t);
                d();
                if (this.N.J) {
                    com.onetrust.otpublishers.headless.UI.Helper.n.a(this.L);
                    com.onetrust.otpublishers.headless.UI.Helper.n.a(this.G);
                    com.onetrust.otpublishers.headless.UI.Helper.n.a(this.H);
                    com.onetrust.otpublishers.headless.UI.Helper.n.a(this.I);
                }
                this.J.setVisibility(cVar.o);
                c();
                this.N.a(this.M, this.D);
                e();
                return viewA;
            } catch (RuntimeException e) {
                OTLogger.a("PreferenceCenter", 6, "error while populating  PC fields" + e.getMessage());
            }
        }
        return viewA;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        this.C = null;
    }

    public final void a(C0202c c0202c, C0202c c0202c2, C0202c c0202c3) {
        int i = c0202c.n;
        int i2 = c0202c2.n;
        int i3 = c0202c3.n;
        if (i == 0 && i2 == 0 && i3 == 0) {
            OTLogger.a("PreferenceCenter", 3, "Reordering PC buttons not required");
            return;
        }
        try {
            OTLogger.a("PreferenceCenter", 3, "Reordering PC buttons as per admin configuration");
            HashMap map = new HashMap();
            map.put(Integer.valueOf(i), this.l);
            map.put(Integer.valueOf(i2), this.n);
            map.put(Integer.valueOf(i3), this.m);
            TreeMap treeMap = new TreeMap(map);
            this.x.removeAllViews();
            this.w.removeAllViews();
            for (Map.Entry entry : treeMap.entrySet()) {
                if (((Integer) entry.getKey()).intValue() < 10) {
                    this.x.addView((View) entry.getValue());
                } else {
                    this.w.addView((View) entry.getValue());
                }
            }
            if (i > 10 || i2 > 10 || i3 > 10) {
                return;
            }
            this.w.setVisibility(4);
            this.w.setElevation(0.0f);
            this.w.setBackgroundColor(0);
            this.w.setPaddingRelative(0, 0, 0, 0);
        } catch (Exception e) {
            OTLogger.a("PreferenceCenter", 6, "Reordering PC buttons failed, falling back to default:" + e);
            this.x.removeAllViews();
            this.w.removeAllViews();
            this.x.addView(this.l);
            this.x.addView(this.n);
            this.w.addView(this.m);
            this.w.setVisibility(0);
        }
    }

    public final void a(DialogInterface dialogInterface) {
        this.o = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.E;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            BottomSheetDialog bottomSheetDialog = this.o;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(fragmentActivityRequireActivity, bottomSheetDialog);
        }
        this.o.setCancelable(false);
        this.o.setCanceledOnTouchOutside(false);
        this.o.setTitle(this.N.u.l);
        this.o.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.i$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.E;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(6);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.C;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
        a(2, true);
        return true;
    }

    public final void a(com.onetrust.otpublishers.headless.UI.Helper.c cVar, Button button) {
        button.setText(cVar.d());
        button.setVisibility(cVar.o);
        button.setTextColor(Color.parseColor(cVar.e()));
        if (!com.onetrust.otpublishers.headless.Internal.d.d(cVar.a.b)) {
            button.setTextSize(Float.parseFloat(cVar.q));
        }
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.E;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = cVar.a;
        OTConfiguration oTConfiguration = this.D;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(button, iVar, oTConfiguration);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.v, button, cVar.r, cVar.b, cVar.d);
    }

    public final void a(com.onetrust.otpublishers.headless.UI.Helper.c cVar, TextView textView) {
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.E;
        Context context = this.v;
        String strD = cVar.d();
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.b(context, textView, strD);
        textView.setVisibility(cVar.o);
        textView.setTextColor(Color.parseColor(cVar.e()));
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, cVar.p);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(cVar.q)) {
            textView.setTextSize(Float.parseFloat(cVar.q));
        }
        com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.E;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = cVar.a;
        OTConfiguration oTConfiguration = this.D;
        nVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, iVar, oTConfiguration);
    }

    public final void a(com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar, TextView textView) {
        if (textView.equals(this.f)) {
            String str = eVar.z;
            String str2 = eVar.u.B.e;
            if (!"true".equals(str) && com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
            textView.setText(eVar.B.e);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e.a(textView, eVar.B, eVar.j, this.D);
            this.r.setContentDescription(eVar.u.V.b());
            return;
        }
        if (textView.equals(this.j)) {
            String str3 = eVar.A;
            String str4 = eVar.u.G.e;
            if (!"true".equals(str3) && com.onetrust.otpublishers.headless.Internal.d.d(str4)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.E;
            Context context = this.v;
            String str5 = eVar.C.e;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.b(context, textView, str5);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e.a(textView, eVar.C, eVar.b, this.D);
            return;
        }
        if (textView.equals(this.g)) {
            textView.setText(eVar.D.e);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e.a(textView, eVar.D, eVar.x, this.D);
        } else if (textView.equals(this.i)) {
            textView.setText(eVar.F.e);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e.a(textView, eVar.F, eVar.j, this.D);
        } else if (textView.equals(this.h)) {
            textView.setText(eVar.E.e);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e.a(textView, eVar.E, eVar.x, this.D);
        }
    }

    public final void a(int i, boolean z) {
        dismiss();
        C0206b c0206b = this.B;
        if (c0206b != null) {
            c0206b.a(i);
            return;
        }
        if (z) {
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
            bVar.d = OTConsentInteractionType.PC_CLOSE;
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.C;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            a(i, false);
        }
        if (i == 3) {
            u.a aVar = u.p;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.C;
            OTConfiguration oTConfiguration = this.D;
            aVar.getClass();
            u uVarA = u.a.a(aVar2, oTConfiguration);
            this.z = uVarA;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            uVarA.g = oTPublishersHeadlessSDK;
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.adapter.h
    public final void a() {
        if (this.k.getAdapter() != null) {
            com.onetrust.otpublishers.headless.UI.adapter.d dVar = (com.onetrust.otpublishers.headless.UI.adapter.d) this.k.getAdapter();
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar = dVar.l;
            JSONArray jSONArray = eVar.p;
            dVar.d = jSONArray;
            dVar.h = eVar.u;
            dVar.notifyItemRangeChanged(0, jSONArray.length());
        }
    }
}

package com.onetrust.otpublishers.headless.UI.fragment;

import android.annotation.SuppressLint;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public class e1 extends com.google.android.material.bottomsheet.b implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a, com.onetrust.otpublishers.headless.UI.adapter.t {
    public r1 A;
    public i0 B;
    public OTConfiguration D;
    public com.onetrust.otpublishers.headless.UI.Helper.m E;
    public com.onetrust.otpublishers.headless.UI.UIProperty.x F;
    public View G;
    public View H;
    public View I;
    public View J;
    public View K;
    public View L;
    public TextView M;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.e N;
    public TextView O;
    public TextView Q;
    public View R;
    public View S;
    public int T;
    public boolean V;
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
    public com.google.android.material.bottomsheet.a o;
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
    public v2 z;
    public com.onetrust.otpublishers.headless.Internal.Event.a C = new com.onetrust.otpublishers.headless.Internal.Event.a();
    public boolean W = true;

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            h0(i, false);
        }
        if (i == 3) {
            v2.a aVar = v2.p;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.C;
            OTConfiguration oTConfiguration = this.D;
            aVar.getClass();
            v2 v2VarA = v2.a.a(aVar2, oTConfiguration);
            this.z = v2VarA;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            v2VarA.g = oTPublishersHeadlessSDK;
        }
    }

    public final void h0(int i, boolean z) {
        dismiss();
        i0 i0Var = this.B;
        if (i0Var != null) {
            i0Var.a(i);
            return;
        }
        if (z) {
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
            bVar.d = OTConsentInteractionType.PC_CLOSE;
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.C;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
        }
    }

    public final void j0(DialogInterface dialogInterface) {
        this.o = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.E;
            androidx.fragment.app.r rVarRequireActivity = requireActivity();
            com.google.android.material.bottomsheet.a aVar = this.o;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.u(rVarRequireActivity, aVar);
        }
        this.o.setCancelable(false);
        this.o.setCanceledOnTouchOutside(false);
        this.o.setTitle(this.N.u.l);
        this.o.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.d1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.a.q0(dialogInterface2, i, keyEvent);
            }
        });
    }

    @SuppressLint({"WrongConstant"})
    public final void k0(com.onetrust.otpublishers.headless.UI.Helper.d dVar, Button button) {
        button.setText(dVar.e());
        button.setVisibility(dVar.o);
        button.setTextColor(Color.parseColor(dVar.f()));
        if (!com.onetrust.otpublishers.headless.Internal.d.v(dVar.a.b)) {
            button.setTextSize(Float.parseFloat(dVar.q));
        }
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.E;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = dVar.a;
        OTConfiguration oTConfiguration = this.D;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.p(button, nVar, oTConfiguration);
        com.onetrust.otpublishers.headless.UI.Helper.m.k(this.v, button, dVar.r, dVar.b, dVar.d);
    }

    @SuppressLint({"WrongConstant"})
    public final void l0(com.onetrust.otpublishers.headless.UI.Helper.d dVar, ImageView imageView, TextView textView, Button button) {
        imageView.setVisibility(dVar.o);
        imageView.setContentDescription(dVar.e());
        textView.setVisibility(dVar.s);
        imageView.getDrawable().setTint(Color.parseColor(dVar.f()));
        int i = 0;
        if (dVar.t == 0) {
            button.setVisibility(0);
            button.setText(dVar.e());
            button.setTextColor(Color.parseColor(dVar.f()));
            if (!com.onetrust.otpublishers.headless.Internal.d.v(dVar.a.b)) {
                button.setTextSize(Float.parseFloat(dVar.q));
            }
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.E;
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = dVar.a;
            OTConfiguration oTConfiguration = this.D;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.p(button, nVar, oTConfiguration);
            com.onetrust.otpublishers.headless.UI.Helper.m.k(this.v, button, dVar.r, dVar.b, dVar.d);
        } else if (dVar.s == 0) {
            textView.setText(dVar.e());
            textView.setTextColor(Color.parseColor(dVar.f()));
            com.onetrust.otpublishers.headless.UI.UIProperty.x xVar = this.F;
            if (xVar == null || xVar.a) {
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            }
        }
        View view = this.K;
        if (dVar.s == 8 && dVar.o == 8 && dVar.t == 8) {
            i = 8;
        }
        view.setVisibility(i);
    }

    @SuppressLint({"WrongConstant"})
    public final void m0(com.onetrust.otpublishers.headless.UI.Helper.d dVar, TextView textView) {
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.E;
        Context context = this.v;
        String strE = dVar.e();
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.z(context, textView, strE);
        textView.setVisibility(dVar.o);
        textView.setTextColor(Color.parseColor(dVar.f()));
        com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, dVar.p);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(dVar.q)) {
            textView.setTextSize(Float.parseFloat(dVar.q));
        }
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.E;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = dVar.a;
        OTConfiguration oTConfiguration = this.D;
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView, nVar, oTConfiguration);
    }

    public final void o0(com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3) {
        int i = hVar.n;
        int i2 = hVar2.n;
        int i3 = hVar3.n;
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

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == mi0.d.btn_allow_all) {
            this.y.saveConsent(OTConsentInteractionType.PC_ALLOW_ALL);
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(8);
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.C;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
            bVar2.d = OTConsentInteractionType.PC_ALLOW_ALL;
            com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.C;
            mVar2.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar2, aVar2);
            h0(1, false);
            return;
        }
        if (id == mi0.d.btn_confirm_choices) {
            this.y.saveConsent(OTConsentInteractionType.PC_CONFIRM);
            com.onetrust.otpublishers.headless.UI.Helper.m mVar3 = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.b bVar3 = new com.onetrust.otpublishers.headless.Internal.Event.b(10);
            com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.C;
            mVar3.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar3, aVar3);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar4 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
            bVar4.d = OTConsentInteractionType.PC_CONFIRM;
            com.onetrust.otpublishers.headless.UI.Helper.m mVar4 = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar4 = this.C;
            mVar4.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar4, aVar4);
            h0(1, false);
            return;
        }
        if (id == mi0.d.close_pc || id == mi0.d.close_pc_text || id == mi0.d.close_pc_button) {
            this.y.resetUpdatedConsent();
            com.onetrust.otpublishers.headless.UI.Helper.m mVar5 = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.b bVar5 = new com.onetrust.otpublishers.headless.Internal.Event.b(6);
            com.onetrust.otpublishers.headless.Internal.Event.a aVar5 = this.C;
            mVar5.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar5, aVar5);
            h0(2, true);
            return;
        }
        if (id == mi0.d.btn_reject_PC) {
            this.y.saveConsent(OTConsentInteractionType.PC_REJECT_ALL);
            com.onetrust.otpublishers.headless.UI.Helper.m mVar6 = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.b bVar6 = new com.onetrust.otpublishers.headless.Internal.Event.b(9);
            com.onetrust.otpublishers.headless.Internal.Event.a aVar6 = this.C;
            mVar6.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar6, aVar6);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar7 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
            bVar7.d = OTConsentInteractionType.PC_REJECT_ALL;
            com.onetrust.otpublishers.headless.UI.Helper.m mVar7 = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar7 = this.C;
            mVar7.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar7, aVar7);
            h0(1, false);
            return;
        }
        if (id == mi0.d.view_all_vendors) {
            if (this.z.isAdded() || getActivity() == null) {
                OTLogger.a("PreferenceCenter", 6, "Show Vendors: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", false);
            this.z.setArguments(bundle);
            v2 v2Var = this.z;
            v2Var.f = this;
            v2Var.show(requireActivity().getSupportFragmentManager().r().u(v2Var), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            com.onetrust.otpublishers.headless.UI.Helper.m mVar8 = this.E;
            com.onetrust.otpublishers.headless.Internal.Event.b bVar8 = new com.onetrust.otpublishers.headless.Internal.Event.b(12);
            com.onetrust.otpublishers.headless.Internal.Event.a aVar8 = this.C;
            mVar8.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar8, aVar8);
            return;
        }
        if (id == mi0.d.cookie_policy_link) {
            com.onetrust.otpublishers.headless.Internal.d.g(this.v, this.N.q);
            return;
        }
        if (id == mi0.d.text_copy) {
            Context context = this.v;
            TextView textView = this.g;
            String str = this.N.u.s;
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("copiedText", textView.getText().toString()));
            Toast.makeText(context, str, 0).show();
            return;
        }
        if (id == mi0.d.view_all_sdks) {
            if (this.A.isAdded() || getActivity() == null) {
                OTLogger.a("PreferenceCenter", 6, "renderSDKListFragment: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle2 = new Bundle();
            com.onetrust.otpublishers.headless.UI.mobiledatautils.g gVar = new com.onetrust.otpublishers.headless.UI.mobiledatautils.g();
            gVar.b(this.T, this.v, this.y);
            if (com.onetrust.otpublishers.headless.UI.mobiledatautils.g.a(com.onetrust.otpublishers.headless.Internal.Helper.j.a(gVar.b)).isEmpty()) {
                this.W = false;
            }
            bundle2.putString("OT_GROUP_ID_LIST", com.onetrust.otpublishers.headless.UI.mobiledatautils.g.a(com.onetrust.otpublishers.headless.Internal.Helper.j.a(gVar.b)).toString());
            bundle2.putString("sdkLevelOptOutShow", this.N.H);
            com.onetrust.otpublishers.headless.UI.Helper.d dVar = this.N.w;
            bundle2.putString("ALWAYS_ACTIVE_TEXT", dVar.e());
            bundle2.putString("ALWAYS_ACTIVE_TEXT_COLOR", dVar.f());
            this.A.setArguments(bundle2);
            r1 r1Var = this.A;
            r1Var.show(requireActivity().getSupportFragmentManager().r().u(r1Var), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.E;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.o;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
    }

    public final void onCreate(Bundle bundle) {
        Context applicationContext;
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(getContext(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) && (applicationContext = requireContext().getApplicationContext()) != null && this.y == null) {
            this.y = new OTPublishersHeadlessSDK(applicationContext);
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.c1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.j0(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x02ab A[Catch: RuntimeException -> 0x0270, TryCatch #0 {RuntimeException -> 0x0270, blocks: (B:8:0x0232, B:12:0x026a, B:16:0x0278, B:18:0x028c, B:28:0x02de, B:34:0x02e9, B:38:0x02f7, B:40:0x02ff, B:43:0x0308, B:45:0x0344, B:47:0x0348, B:49:0x035b, B:51:0x0385, B:52:0x0394, B:54:0x041f, B:55:0x0433, B:48:0x0352, B:15:0x0273, B:20:0x02ab, B:22:0x02af, B:24:0x02ba, B:26:0x02ce, B:23:0x02b5), top: B:59:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x02af A[Catch: RuntimeException -> 0x0270, TryCatch #0 {RuntimeException -> 0x0270, blocks: (B:8:0x0232, B:12:0x026a, B:16:0x0278, B:18:0x028c, B:28:0x02de, B:34:0x02e9, B:38:0x02f7, B:40:0x02ff, B:43:0x0308, B:45:0x0344, B:47:0x0348, B:49:0x035b, B:51:0x0385, B:52:0x0394, B:54:0x041f, B:55:0x0433, B:48:0x0352, B:15:0x0273, B:20:0x02ab, B:22:0x02af, B:24:0x02ba, B:26:0x02ce, B:23:0x02b5), top: B:59:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x02b5 A[Catch: RuntimeException -> 0x0270, TryCatch #0 {RuntimeException -> 0x0270, blocks: (B:8:0x0232, B:12:0x026a, B:16:0x0278, B:18:0x028c, B:28:0x02de, B:34:0x02e9, B:38:0x02f7, B:40:0x02ff, B:43:0x0308, B:45:0x0344, B:47:0x0348, B:49:0x035b, B:51:0x0385, B:52:0x0394, B:54:0x041f, B:55:0x0433, B:48:0x0352, B:15:0x0273, B:20:0x02ab, B:22:0x02af, B:24:0x02ba, B:26:0x02ce, B:23:0x02b5), top: B:59:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x02ce A[Catch: RuntimeException -> 0x0270, TryCatch #0 {RuntimeException -> 0x0270, blocks: (B:8:0x0232, B:12:0x026a, B:16:0x0278, B:18:0x028c, B:28:0x02de, B:34:0x02e9, B:38:0x02f7, B:40:0x02ff, B:43:0x0308, B:45:0x0344, B:47:0x0348, B:49:0x035b, B:51:0x0385, B:52:0x0394, B:54:0x041f, B:55:0x0433, B:48:0x0352, B:15:0x0273, B:20:0x02ab, B:22:0x02af, B:24:0x02ba, B:26:0x02ce, B:23:0x02b5), top: B:59:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x02db  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        this.v = getContext();
        v2.a aVar2 = v2.p;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.C;
        OTConfiguration oTConfiguration = this.D;
        aVar2.getClass();
        v2 v2VarA = v2.a.a(aVar3, oTConfiguration);
        this.z = v2VarA;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        v2VarA.g = oTPublishersHeadlessSDK;
        OTConfiguration oTConfiguration2 = this.D;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
        Bundle bundleA = t4.e.a(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)});
        r1 r1Var = new r1();
        r1Var.setArguments(bundleA);
        r1Var.d = oTConfiguration2;
        this.A = r1Var;
        Intrinsics.checkNotNullParameter(this, "listener");
        r1Var.f = this;
        r1 r1Var2 = this.A;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.y;
        r1Var2.getClass();
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK2, "otPublishersHeadlessSDK");
        r1Var2.c = oTPublishersHeadlessSDK2;
        this.E = new com.onetrust.otpublishers.headless.UI.Helper.m();
        View viewD = com.onetrust.otpublishers.headless.UI.Helper.m.d(this.v, layoutInflater, viewGroup, mi0.e.fragment_ot_pc);
        RecyclerView recyclerViewFindViewById = viewD.findViewById(mi0.d.preferences_list);
        this.k = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.k.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.k.setNestedScrollingEnabled(false);
        this.u = (RelativeLayout) viewD.findViewById(mi0.d.pc_layout);
        this.w = (LinearLayout) viewD.findViewById(mi0.d.footer_layout);
        this.x = (LinearLayout) viewD.findViewById(mi0.d.allow_all_layout);
        this.b = (TextView) viewD.findViewById(mi0.d.main_text);
        this.c = (TextView) viewD.findViewById(mi0.d.preferences_header);
        this.m = (Button) viewD.findViewById(mi0.d.btn_confirm_choices);
        this.a = (TextView) viewD.findViewById(mi0.d.main_info_text);
        this.p = (ImageView) viewD.findViewById(mi0.d.close_pc);
        this.s = (TextView) viewD.findViewById(mi0.d.close_pc_text);
        this.t = (Button) viewD.findViewById(mi0.d.close_pc_button);
        this.O = (TextView) viewD.findViewById(mi0.d.ot_pc_vendor_sdk_list_section_header);
        this.Q = (TextView) viewD.findViewById(mi0.d.view_all_sdks);
        this.R = viewD.findViewById(mi0.d.ot_pc_vendor_sdk_list_header_line_break);
        this.S = viewD.findViewById(mi0.d.ot_pc_vendor_list_line_break);
        this.d = (TextView) viewD.findViewById(mi0.d.view_all_vendors);
        this.n = (Button) viewD.findViewById(mi0.d.btn_reject_PC);
        this.l = (Button) viewD.findViewById(mi0.d.btn_allow_all);
        this.e = (TextView) viewD.findViewById(mi0.d.cookie_policy_link);
        this.q = (ImageView) viewD.findViewById(mi0.d.pc_logo);
        this.r = (ImageView) viewD.findViewById(mi0.d.text_copy);
        this.G = viewD.findViewById(mi0.d.ot_pc_vendor_sdk_list_section_divider);
        this.L = viewD.findViewById(mi0.d.dsId_divider);
        this.H = viewD.findViewById(mi0.d.ot_pc_allow_all_layout_top_divider);
        this.I = viewD.findViewById(mi0.d.ot_pc_preferences_header_top_divider);
        this.J = viewD.findViewById(mi0.d.ot_pc_preferences_list_top_divider);
        this.K = viewD.findViewById(mi0.d.pc_title_divider);
        this.f = (TextView) viewD.findViewById(mi0.d.dsid_title);
        this.g = (TextView) viewD.findViewById(mi0.d.dsid);
        this.h = (TextView) viewD.findViewById(mi0.d.time_stamp);
        this.i = (TextView) viewD.findViewById(mi0.d.time_stamp_title);
        this.j = (TextView) viewD.findViewById(mi0.d.dsid_description);
        this.M = (TextView) viewD.findViewById(mi0.d.view_powered_by_logo);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.E;
        LinearLayout linearLayout = this.w;
        Context context = this.v;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.o(linearLayout, context);
        this.l.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.s.setOnClickListener(this);
        this.t.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.Q.setOnClickListener(this);
        this.r.setOnClickListener(this);
        this.N = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(this.v, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("PreferenceCenter", this.v, viewD);
            int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(this.v, this.D);
            this.T = iA;
            if (!this.N.k(iA, this.v, this.y)) {
                dismiss();
            }
            this.F = this.N.v;
            try {
                com.onetrust.otpublishers.headless.UI.mobiledatautils.g gVar = new com.onetrust.otpublishers.headless.UI.mobiledatautils.g();
                gVar.b(this.T, this.v, this.y);
                this.W = !com.onetrust.otpublishers.headless.UI.mobiledatautils.g.a(com.onetrust.otpublishers.headless.Internal.Helper.j.a(gVar.b)).isEmpty();
                Context context2 = this.v;
                SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                String str = "";
                if (z2) {
                    if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string);
                        z = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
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
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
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
                if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                String string2 = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                    str = string2;
                }
                this.V = "IAB2".equalsIgnoreCase(str) || "IAB2V2".equalsIgnoreCase(str);
                m0(this.N.a, this.b);
                androidx.core.view.r0.o0(this.b, true);
                m0(this.N.b, this.a);
                m0(this.N.e, this.e);
                androidx.core.view.r0.n0(this.e, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(this.N.u.S.a()));
                TextView textView = this.e;
                com.onetrust.otpublishers.headless.UI.UIProperty.x xVar = this.F;
                if (xVar == null || xVar.a) {
                    textView.setPaintFlags(textView.getPaintFlags() | 8);
                }
                m0(this.N.f, this.O);
                androidx.core.view.r0.o0(this.O, true);
                m0(this.N.g, this.d);
                m0(this.N.h, this.Q);
                String str2 = this.N.s;
                if (!com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                    com.onetrust.otpublishers.headless.UI.Helper.j.d(this.d, str2);
                    com.onetrust.otpublishers.headless.UI.Helper.j.d(this.Q, str2);
                    com.onetrust.otpublishers.headless.UI.Helper.m.q(this.r, str2);
                }
                r0();
                com.onetrust.otpublishers.headless.UI.Helper.d dVar = this.N.j;
                m0(dVar, this.c);
                androidx.core.view.r0.o0(this.c, true);
                com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar2 = this.N;
                com.onetrust.otpublishers.headless.UI.Helper.d dVar2 = eVar2.k;
                com.onetrust.otpublishers.headless.UI.Helper.d dVar3 = eVar2.l;
                com.onetrust.otpublishers.headless.UI.Helper.d dVar4 = eVar2.m;
                o0(dVar2.r, dVar3.r, dVar4.r);
                k0(dVar2, this.l);
                k0(dVar3, this.n);
                k0(dVar4, this.m);
                this.k.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.n(this.v, this.N, this.y, this.C, this, this.D));
                String str3 = this.N.r;
                this.u.setBackgroundColor(Color.parseColor(str3));
                this.k.setBackgroundColor(Color.parseColor(str3));
                this.w.setBackgroundColor(Color.parseColor(str3));
                OTLogger.a("OT_Automation", 3, "BG color PC: " + str3);
                l0(this.N.n, this.p, this.s, this.t);
                t0();
                if (this.N.J) {
                    com.onetrust.otpublishers.headless.UI.Helper.m.n(this.L);
                    com.onetrust.otpublishers.headless.UI.Helper.m.n(this.G);
                    com.onetrust.otpublishers.headless.UI.Helper.m.n(this.H);
                    com.onetrust.otpublishers.headless.UI.Helper.m.n(this.I);
                }
                this.J.setVisibility(dVar.o);
                s0();
                this.N.d(this.M, this.D);
                u0();
                return viewD;
            } catch (RuntimeException e) {
                OTLogger.a("PreferenceCenter", 6, "error while populating  PC fields" + e.getMessage());
            }
        }
        return viewD;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.l*/.onDestroyView();
        this.C = null;
    }

    public final void p0(com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar, TextView textView) {
        if (textView.equals(this.f)) {
            String str = eVar.z;
            String str2 = eVar.u.B.e;
            if ("true".equals(str) || !com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            textView.setText(eVar.B.e);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e.e(textView, eVar.B, eVar.j, this.D);
            this.r.setContentDescription(eVar.u.V.b());
            return;
        }
        if (textView.equals(this.j)) {
            String str3 = eVar.A;
            String str4 = eVar.u.G.e;
            if ("true".equals(str3) || !com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.E;
            Context context = this.v;
            String str5 = eVar.C.e;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.z(context, textView, str5);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e.e(textView, eVar.C, eVar.b, this.D);
            return;
        }
        if (textView.equals(this.g)) {
            textView.setText(eVar.D.e);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e.e(textView, eVar.D, eVar.x, this.D);
        } else if (textView.equals(this.i)) {
            textView.setText(eVar.F.e);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e.e(textView, eVar.F, eVar.j, this.D);
        } else if (textView.equals(this.h)) {
            textView.setText(eVar.E.e);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e.e(textView, eVar.E, eVar.x, this.D);
        }
    }

    public final /* synthetic */ boolean q0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.E;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(6);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.C;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
        h0(2, true);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:21:0x00da  */
    /* JADX WARN: Code duplicated, block: B:22:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:25:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:26:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:35:0x013f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0143  */
    /* JADX WARN: Code duplicated, block: B:38:0x014a  */
    /* JADX WARN: Code duplicated, block: B:41:0x015c  */
    @SuppressLint({"WrongConstant"})
    public final void r0() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z2;
        boolean zU;
        String proxyDomainURLString;
        com.onetrust.otpublishers.headless.UI.Helper.d dVar = this.N.i;
        this.q.setVisibility(dVar.o);
        this.q.setContentDescription(this.N.u.P.a());
        if (dVar.o == 0) {
            int iB = com.onetrust.otpublishers.headless.UI.Helper.m.b(requireActivity(), true);
            int iB2 = com.onetrust.otpublishers.headless.UI.Helper.m.b(requireActivity(), false) / 2;
            int i = iB / 9;
            int dimensionPixelSize = getResources().getDimensionPixelSize(mi0.b.ot_margin_very_small);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iB2, i);
            layoutParams.addRule(14);
            layoutParams.setMargins(0, dimensionPixelSize, 0, 0);
            this.q.setLayoutParams(layoutParams);
            if (com.onetrust.otpublishers.headless.Internal.Helper.j.e(this.v)) {
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iB2, i);
                layoutParams2.addRule(18);
                layoutParams2.setMargins(0, dimensionPixelSize, getResources().getDimensionPixelSize(mi0.b.ot_logo_margin), 0);
                this.q.setLayoutParams(layoutParams2);
            }
            Context context = this.v;
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                zU = com.onetrust.otpublishers.headless.cmp.h.u(context);
                z2 = false;
            } else {
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
                boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z3) {
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        hVar = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z4) {
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                z2 = false;
                zU = sharedPreferences.getBoolean("OTT_LOAD_OFFLINE_DATA", false);
            }
            if (zU) {
                OTConfiguration oTConfiguration = this.D;
                if (oTConfiguration == null || oTConfiguration.getPcLogo() == null) {
                    return;
                }
                OTLogger.a("PreferenceCenter", 3, "Loading offline logo for PC.");
                this.q.setImageDrawable(this.D.getPcLogo());
                return;
            }
            if (com.onetrust.otpublishers.headless.Internal.Network.n.c(this.v)) {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.v.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
                    z2 = true;
                }
                com.onetrust.otpublishers.headless.Internal.Helper.x.a("isConnected = ", z2, 4, "NWUtils");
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
            String strE = dVar.e();
            try {
                proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.PCLogo(new URL(strE)));
            } catch (MalformedURLException e) {
                OTLogger.a("PreferenceCenter", 6, "Error while fetching PC Logo using proxy" + e.getMessage());
                proxyDomainURLString = null;
            }
            com.onetrust.otpublishers.headless.UI.extensions.g.a(mi0.c.ic_ot, 10000, this.q, proxyDomainURLString, strE, "Preference Center");
        }
    }

    public final void s0() {
        com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar = this.N;
        if (eVar.z != null) {
            p0(eVar, this.f);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar2 = this.N;
            if (eVar2.A != null) {
                p0(eVar2, this.j);
            } else {
                this.j.setVisibility(8);
            }
            p0(this.N, this.g);
        } else {
            this.f.setVisibility(8);
            this.g.setVisibility(8);
            this.j.setVisibility(8);
            this.r.setVisibility(8);
            this.L.setVisibility(8);
        }
        if ("true".equals(this.N.G)) {
            p0(this.N, this.i);
            p0(this.N, this.h);
        } else {
            this.i.setVisibility(8);
            this.h.setVisibility(8);
        }
    }

    public final void t0() {
        String str = this.N.t;
        com.onetrust.otpublishers.headless.Internal.Helper.w.a("setSectionDividerColor PC: ", 3, str, "OT_Automation");
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(str, this.G);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(str, this.H);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(str, this.R);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(str, this.S);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(str, this.I);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(str, this.J);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(str, this.L);
    }

    public final void u0() {
        if (!this.V) {
            this.S.setVisibility(8);
        }
        if (this.O.getVisibility() == 8) {
            this.R.setVisibility(8);
        }
        if (!this.N.K || !this.W) {
            this.S.setVisibility(8);
            if (!this.V) {
                this.O.setVisibility(8);
                this.R.setVisibility(8);
                this.I.setVisibility(8);
            }
        }
        if (this.N.p.length() > 0) {
            return;
        }
        this.Q.setVisibility(8);
    }

    @Override // com.onetrust.otpublishers.headless.UI.adapter.t
    public final void a() {
        if (this.k.getAdapter() != null) {
            com.onetrust.otpublishers.headless.UI.adapter.n nVar = (com.onetrust.otpublishers.headless.UI.adapter.n) this.k.getAdapter();
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar = nVar.l;
            JSONArray jSONArray = eVar.p;
            nVar.d = jSONArray;
            nVar.h = eVar.u;
            nVar.notifyItemRangeChanged(0, jSONArray.length());
        }
    }
}

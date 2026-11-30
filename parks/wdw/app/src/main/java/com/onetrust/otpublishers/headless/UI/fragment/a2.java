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
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a2 extends com.google.android.material.bottomsheet.b implements View.OnClickListener {
    public ImageButton a;
    public RecyclerView b;
    public Button c;
    public com.google.android.material.bottomsheet.a d;
    public com.onetrust.otpublishers.headless.UI.adapter.v e;
    public RelativeLayout f;
    public Context g;
    public RelativeLayout h;
    public OTPublishersHeadlessSDK i;
    public a j;
    public List<String> k = new ArrayList();
    public List<String> l = new ArrayList();
    public com.onetrust.otpublishers.headless.UI.UIProperty.b0 m;
    public View n;
    public OTConfiguration o;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.d p;
    public TextView q;

    public interface a {
        void a(List<String> list, boolean z);
    }

    public final /* synthetic */ void h0(DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        this.d = aVar;
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d dVar = this.p;
        Context context = this.g;
        dVar.getClass();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(context, aVar);
        this.d.setCancelable(false);
        this.d.setCanceledOnTouchOutside(false);
        this.d.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.z1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.a.j0(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final /* synthetic */ boolean j0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.d.h(i, keyEvent)) {
            return false;
        }
        this.l = this.k;
        dismiss();
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == mi0.d.btn_apply_filter) {
            this.j.a(this.e.c, this.e.c.isEmpty());
            dismiss();
        } else if (id == mi0.d.ot_cancel_filter) {
            this.l = this.k;
            dismiss();
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d dVar = this.p;
        Context context = this.g;
        com.google.android.material.bottomsheet.a aVar = this.d;
        dVar.getClass();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(context, aVar);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        if (this.i == null) {
            dismiss();
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.y1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.h0(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0118  */
    /* JADX WARN: Code duplicated, block: B:18:0x011c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0122  */
    /* JADX WARN: Code duplicated, block: B:22:0x0133  */
    /* JADX WARN: Code duplicated, block: B:23:0x013f  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        Typeface otTypeFaceMap2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Context context = getContext();
        this.g = context;
        this.p = new com.onetrust.otpublishers.headless.UI.mobiledatautils.d();
        int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(context, this.o);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.g gVar = new com.onetrust.otpublishers.headless.UI.mobiledatautils.g();
        gVar.b(iA, this.g, this.i);
        this.m = gVar.a;
        Context context2 = this.g;
        int i = mi0.e.fragment_ot_sdk_list_filter;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context2) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context2, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("OTSDKListFragment", this.g, viewInflate);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(mi0.d.filter_list);
        this.b = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.a = (ImageButton) viewInflate.findViewById(mi0.d.ot_cancel_filter);
        this.h = (RelativeLayout) viewInflate.findViewById(mi0.d.footer_layout);
        this.c = (Button) viewInflate.findViewById(mi0.d.btn_apply_filter);
        this.f = (RelativeLayout) viewInflate.findViewById(mi0.d.filter_layout);
        this.n = viewInflate.findViewById(mi0.d.view1);
        this.q = (TextView) viewInflate.findViewById(mi0.d.ot_filter_title);
        this.c.setOnClickListener(this);
        this.a.setOnClickListener(this);
        JSONArray jSONArrayA = com.onetrust.otpublishers.headless.Internal.Helper.j.a(gVar.b);
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            Context context3 = this.g;
            Intrinsics.checkNotNullParameter(context3, "ctx");
            new JSONObject();
            new JSONObject();
            Intrinsics.checkNotNull(context3);
            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z2) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences, string);
                    z = true;
                    aVar = aVar2;
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                        aVar = null;
                    } else {
                        z = false;
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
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
            String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
            String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
            if (strA != null && strA.length() != 0) {
                new JSONObject(strA);
            }
            if (string2 != null && string2.length() != 0) {
                new JSONObject(string2);
            }
            jSONArrayA = new JSONArray();
            String string3 = sharedPreferences.getString("OT_CMP_PC_GROUPS", "");
            if (string3 != null && string3.length() != 0) {
                jSONArrayA = new JSONArray(string3);
            }
        }
        com.onetrust.otpublishers.headless.UI.adapter.v vVar = new com.onetrust.otpublishers.headless.UI.adapter.v(com.onetrust.otpublishers.headless.UI.mobiledatautils.g.e(jSONArrayA), this.l, this.o, gVar, this);
        this.e = vVar;
        this.b.setAdapter(vVar);
        com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0Var = this.m;
        if (b0Var != null) {
            String str = b0Var.a;
            this.f.setBackgroundColor(Color.parseColor(str));
            this.h.setBackgroundColor(Color.parseColor(str));
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.m.p;
            androidx.core.view.r0.o0(this.q, true);
            String str2 = cVar.c;
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                this.a.getDrawable().setTint(Color.parseColor(str2));
                this.a.setBackgroundColor(0);
            }
            TextView textView = this.q;
            textView.setText(cVar.e);
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
            OTConfiguration oTConfiguration = this.o;
            String str3 = nVar.d;
            if (com.onetrust.otpublishers.headless.Internal.d.v(str3) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str3)) == null) {
                int iA2 = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                    com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA2);
                } else {
                    textView.setTypeface(Typeface.create(nVar.a, iA2));
                }
            } else {
                textView.setTypeface(otTypeFaceMap2);
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
                textView.setTextSize(Float.parseFloat(nVar.b));
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
                textView.setTextColor(Color.parseColor(cVar.c));
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
            this.q.setText(this.m.u);
            this.a.setContentDescription(cVar.e);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = this.m.r;
            Button button = this.c;
            button.setText(hVar2.e());
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar2 = hVar2.a;
            OTConfiguration oTConfiguration2 = this.o;
            String str4 = nVar2.d;
            if (com.onetrust.otpublishers.headless.Internal.d.v(str4) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str4)) == null) {
                int style = nVar2.c;
                if (style == -1 && (typeface = button.getTypeface()) != null) {
                    style = typeface.getStyle();
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar2.a)) {
                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                } else {
                    button.setTypeface(Typeface.create(nVar2.a, style));
                }
            } else {
                button.setTypeface(otTypeFaceMap);
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar2.b)) {
                button.setTextSize(Float.parseFloat(nVar2.b));
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar2.f())) {
                button.setTextColor(Color.parseColor(hVar2.f()));
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.k(this.g, button, hVar2, hVar2.b, hVar2.d);
            String str5 = this.m.b;
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str5)) {
                this.n.setBackgroundColor(Color.parseColor(str5));
            }
        }
        return viewInflate;
    }
}

package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class I extends BottomSheetDialogFragment implements com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d, View.OnKeyListener, View.OnFocusChangeListener {
    public Button A;
    public Button B;
    public LinearLayout C;
    public Button D;
    public String E;
    public final String F = "#00FFFFFF";
    public TextView G;
    public ImageView H;
    public ImageView I;
    public ImageView J;
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public RecyclerView f;
    public Context g;
    public TextView h;
    public OTPublishersHeadlessSDK i;
    public JSONObject j;
    public LinearLayout k;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.c l;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.d m;
    public View n;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c o;
    public LinearLayout p;
    public LinearLayout q;
    public TextView r;
    public CheckBox s;
    public CheckBox t;
    public CheckBox u;
    public CheckBox v;
    public ImageButton w;
    public int x;
    public LinearLayout y;
    public LinearLayout z;

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d
    public final void a() {
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d
    public final void a(int i) {
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d
    public final void a(int i, boolean z, boolean z2) {
    }

    public final /* synthetic */ boolean b(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        i();
        return true;
    }

    public final /* synthetic */ void c() {
        this.q.performAccessibilityAction(64, null);
    }

    public final void d() {
        boolean z = this.i.getPurposeConsentLocal(this.j.optString("CustomGroupId")) == 1;
        boolean z2 = this.i.getPurposeLegitInterestLocal(this.j.optString("CustomGroupId")) == 1;
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.this.a.a(this.x, z, z2);
        dismiss();
    }

    /* JADX WARN: Code duplicated, block: B:129:0x01a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x011f A[Catch: JSONException -> 0x0256, TryCatch #1 {JSONException -> 0x0256, blocks: (B:11:0x00c9, B:15:0x00e4, B:17:0x00ef, B:19:0x0103, B:29:0x0156, B:32:0x0164, B:34:0x016f, B:36:0x0183, B:48:0x01d0, B:54:0x01dc, B:61:0x0221, B:63:0x0233, B:64:0x024e, B:60:0x021c, B:59:0x0203, B:33:0x016a, B:37:0x019d, B:41:0x01a4, B:45:0x01b3, B:47:0x01c7, B:44:0x01ac, B:16:0x00ea, B:20:0x011f, B:22:0x0123, B:24:0x012e, B:26:0x0142, B:23:0x0129, B:56:0x01fc), top: B:128:0x00c9, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0123 A[Catch: JSONException -> 0x0256, TryCatch #1 {JSONException -> 0x0256, blocks: (B:11:0x00c9, B:15:0x00e4, B:17:0x00ef, B:19:0x0103, B:29:0x0156, B:32:0x0164, B:34:0x016f, B:36:0x0183, B:48:0x01d0, B:54:0x01dc, B:61:0x0221, B:63:0x0233, B:64:0x024e, B:60:0x021c, B:59:0x0203, B:33:0x016a, B:37:0x019d, B:41:0x01a4, B:45:0x01b3, B:47:0x01c7, B:44:0x01ac, B:16:0x00ea, B:20:0x011f, B:22:0x0123, B:24:0x012e, B:26:0x0142, B:23:0x0129, B:56:0x01fc), top: B:128:0x00c9, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0129 A[Catch: JSONException -> 0x0256, TryCatch #1 {JSONException -> 0x0256, blocks: (B:11:0x00c9, B:15:0x00e4, B:17:0x00ef, B:19:0x0103, B:29:0x0156, B:32:0x0164, B:34:0x016f, B:36:0x0183, B:48:0x01d0, B:54:0x01dc, B:61:0x0221, B:63:0x0233, B:64:0x024e, B:60:0x021c, B:59:0x0203, B:33:0x016a, B:37:0x019d, B:41:0x01a4, B:45:0x01b3, B:47:0x01c7, B:44:0x01ac, B:16:0x00ea, B:20:0x011f, B:22:0x0123, B:24:0x012e, B:26:0x0142, B:23:0x0129, B:56:0x01fc), top: B:128:0x00c9, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0142 A[Catch: JSONException -> 0x0256, TryCatch #1 {JSONException -> 0x0256, blocks: (B:11:0x00c9, B:15:0x00e4, B:17:0x00ef, B:19:0x0103, B:29:0x0156, B:32:0x0164, B:34:0x016f, B:36:0x0183, B:48:0x01d0, B:54:0x01dc, B:61:0x0221, B:63:0x0233, B:64:0x024e, B:60:0x021c, B:59:0x0203, B:33:0x016a, B:37:0x019d, B:41:0x01a4, B:45:0x01b3, B:47:0x01c7, B:44:0x01ac, B:16:0x00ea, B:20:0x011f, B:22:0x0123, B:24:0x012e, B:26:0x0142, B:23:0x0129, B:56:0x01fc), top: B:128:0x00c9, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0151  */
    /* JADX WARN: Code duplicated, block: B:37:0x019d A[Catch: JSONException -> 0x0256, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0256, blocks: (B:11:0x00c9, B:15:0x00e4, B:17:0x00ef, B:19:0x0103, B:29:0x0156, B:32:0x0164, B:34:0x016f, B:36:0x0183, B:48:0x01d0, B:54:0x01dc, B:61:0x0221, B:63:0x0233, B:64:0x024e, B:60:0x021c, B:59:0x0203, B:33:0x016a, B:37:0x019d, B:41:0x01a4, B:45:0x01b3, B:47:0x01c7, B:44:0x01ac, B:16:0x00ea, B:20:0x011f, B:22:0x0123, B:24:0x012e, B:26:0x0142, B:23:0x0129, B:56:0x01fc), top: B:128:0x00c9, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x01ac A[Catch: JSONException -> 0x0256, TryCatch #1 {JSONException -> 0x0256, blocks: (B:11:0x00c9, B:15:0x00e4, B:17:0x00ef, B:19:0x0103, B:29:0x0156, B:32:0x0164, B:34:0x016f, B:36:0x0183, B:48:0x01d0, B:54:0x01dc, B:61:0x0221, B:63:0x0233, B:64:0x024e, B:60:0x021c, B:59:0x0203, B:33:0x016a, B:37:0x019d, B:41:0x01a4, B:45:0x01b3, B:47:0x01c7, B:44:0x01ac, B:16:0x00ea, B:20:0x011f, B:22:0x0123, B:24:0x012e, B:26:0x0142, B:23:0x0129, B:56:0x01fc), top: B:128:0x00c9, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x01c7 A[Catch: JSONException -> 0x0256, TryCatch #1 {JSONException -> 0x0256, blocks: (B:11:0x00c9, B:15:0x00e4, B:17:0x00ef, B:19:0x0103, B:29:0x0156, B:32:0x0164, B:34:0x016f, B:36:0x0183, B:48:0x01d0, B:54:0x01dc, B:61:0x0221, B:63:0x0233, B:64:0x024e, B:60:0x021c, B:59:0x0203, B:33:0x016a, B:37:0x019d, B:41:0x01a4, B:45:0x01b3, B:47:0x01c7, B:44:0x01ac, B:16:0x00ea, B:20:0x011f, B:22:0x0123, B:24:0x012e, B:26:0x0142, B:23:0x0129, B:56:0x01fc), top: B:128:0x00c9, inners: #0 }] */
    public final void e() {
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        JSONObject jSONObject;
        this.o = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.b bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
        com.onetrust.otpublishers.headless.UI.Helper.n.b(this.g, this.a, com.onetrust.otpublishers.headless.UI.Helper.i.a(this.j));
        this.d.setText(bVarB.b);
        this.e.setText(bVarB.c);
        TextView textView = this.h;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.o;
        JSONObject jSONObject2 = this.j;
        cVar.getClass();
        String strReplace = new SpannableStringBuilder(Html.fromHtml(jSONObject2.optString("DescriptionLegal"), null, new com.onetrust.otpublishers.headless.UI.Helper.n.a())).toString().replace("\n\n", "\n\n• ").concat("*").replace("\n\n• *", "");
        textView.setVisibility((com.onetrust.otpublishers.headless.Internal.d.d(strReplace) || !cVar.e || "*".equals(strReplace)) ? 8 : 0);
        com.onetrust.otpublishers.headless.UI.Helper.n.b(this.g, this.h, new SpannableStringBuilder(Html.fromHtml(this.j.optString("DescriptionLegal"), null, new com.onetrust.otpublishers.headless.UI.Helper.n.a())).toString().replace("\n\n", "\n\n• ").concat("*").replace("\n\n• *", ""));
        this.A.setText(this.o.j.T.a.e);
        this.B.setText(this.o.o);
        this.w.setVisibility(0);
        try {
            Context context = this.g;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z2) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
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
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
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
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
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
            boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z3) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    try {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } catch (JSONException e) {
                        e = e;
                        C0159i.a(e, new StringBuilder("json exception on vendor count calculation"), 6, "OneTrust");
                    }
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            String string3 = sharedPreferences.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
            OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string3);
            if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(string3);
                } catch (JSONException e2) {
                    OTLogger.a("OTSPUtils", 6, "Error on getting vendor count for categories : " + e2.getMessage());
                    jSONObject = new JSONObject();
                }
            }
            JSONObject jSONObject3 = this.j;
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar2 = this.o;
            String strA = com.onetrust.otpublishers.headless.UI.Helper.n.a(context, jSONObject, jSONObject3, cVar2.f, cVar2.e);
            if (com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
                this.G.setVisibility(8);
            } else {
                this.G.setVisibility(0);
                this.G.setText(strA);
                this.G.setTextColor(Color.parseColor(this.o.c()));
            }
        } catch (JSONException e3) {
            e = e3;
            C0159i.a(e, new StringBuilder("json exception on vendor count calculation"), 6, "OneTrust");
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.a(this.j))) {
            this.b.setVisibility(8);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.n.b(this.g, this.b, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.a(this.j));
        }
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar3 = this.o;
        this.E = com.onetrust.otpublishers.headless.UI.Helper.i.b(cVar3.a());
        String strC = cVar3.c();
        this.b.setTextColor(Color.parseColor(strC));
        this.a.setTextColor(Color.parseColor(strC));
        this.k.setBackgroundColor(Color.parseColor(this.E));
        this.n.setBackgroundColor(Color.parseColor(strC));
        this.c.setTextColor(Color.parseColor(strC));
        this.h.setTextColor(Color.parseColor(strC));
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.A, cVar3.j.N);
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.B, cVar3.j.N);
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.D, cVar3.j.N);
        a(strC, this.F);
        b(strC, this.F);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, cVar3.j.N, (ImageView) this.w, cVar3.c());
        this.H.getDrawable().setTint(Color.parseColor(cVar3.c()));
        this.J.getDrawable().setTint(Color.parseColor(cVar3.c()));
        this.I.getDrawable().setTint(Color.parseColor(cVar3.c()));
        this.p.setVisibility(this.o.c(this.j));
        this.q.setVisibility(this.o.c(this.j));
        if (this.j.optBoolean("IsIabPurpose")) {
            this.p.setVisibility(this.j.optBoolean("HasConsentOptOut") ? 0 : 8);
            this.q.setVisibility(this.j.optBoolean("HasLegIntOptOut") ? 0 : 8);
        }
        if (this.p.getVisibility() == 0) {
            this.w.setNextFocusDownId(R.id.tv_sg_card_on);
        } else {
            this.w.setNextFocusDownId(R.id.tv_category_desc);
        }
        this.y.setVisibility(this.j.optBoolean("IsIabPurpose") ? 0 : 8);
        this.z.setVisibility((this.j.optBoolean("IsIabPurpose") && com.onetrust.otpublishers.headless.UI.Helper.n.b(this.j)) ? 0 : 8);
        this.C.setVisibility(this.o.b(this.j));
        this.D.setText(this.o.j.U.a.e);
        if (this.j.optString("Status").contains("always")) {
            this.p.setVisibility(8);
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar4 = this.o;
            String str2 = cVar4.j.J.e;
            if (str2 == null) {
                str2 = cVar4.b;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                this.r.setVisibility(0);
                this.r.setText(str2);
                this.r.setTextColor(Color.parseColor(this.o.c()));
            }
        } else if (this.o.d()) {
            this.u.setVisibility(8);
            this.v.setVisibility(8);
            TextView textView2 = this.d;
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar5 = this.o;
            if (this.j.optBoolean("IsIabPurpose")) {
                str = cVar5.g;
            } else {
                cVar5.getClass();
                str = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b().p;
            }
            textView2.setText(str);
            this.e.setText(this.o.h);
            int i = (!this.o.i || this.i.getPurposeLegitInterestLocal(this.j.optString("CustomGroupId")) <= -1) ? 8 : 0;
            this.q.setVisibility(i);
            this.t.setVisibility(i);
            this.s.setVisibility(0);
        }
        this.c.setVisibility(8);
        JSONObject jSONObject4 = this.j;
        if (!jSONObject4.has("SubGroups") || !jSONObject4.optBoolean("ShowSubgroup")) {
            this.n.setVisibility(8);
            return;
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.d dVar = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.d((JSONArray) Objects.requireNonNull(this.j.optJSONArray("SubGroups")), this.g, this.i, this);
        this.m = dVar;
        this.f.setAdapter(dVar);
        this.c.setText(bVarB.d);
        this.c.setVisibility(0);
        this.n.setVisibility(this.q.getVisibility());
    }

    public final void f() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("right_docked_dialog");
        if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
            JSONObject jSONObject = this.j;
            ViewOnFocusChangeListenerC0186l viewOnFocusChangeListenerC0186l = new ViewOnFocusChangeListenerC0186l();
            Bundle bundle = new Bundle();
            bundle.putString("TVIllustration", "GroupDetails");
            viewOnFocusChangeListenerC0186l.setArguments(bundle);
            boolean z = viewOnFocusChangeListenerC0186l.e != null;
            viewOnFocusChangeListenerC0186l.e = jSONObject;
            if (z) {
                viewOnFocusChangeListenerC0186l.b();
            }
            viewOnFocusChangeListenerC0186l.show(childFragmentManager, "");
        }
    }

    public final void g() {
        HashMap map = new HashMap();
        map.put(this.j.optString("CustomGroupId"), this.j.optString("Type"));
        A0.a(null, null, this.i, map, true, false).show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
    }

    public final void h() {
        LinearLayout linearLayout = this.p;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            this.p.requestFocus();
            new Handler().postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.I$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b();
                }
            }, 100L);
            return;
        }
        LinearLayout linearLayout2 = this.q;
        if (linearLayout2 != null && linearLayout2.getVisibility() == 0) {
            this.q.requestFocus();
            new Handler().postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.I$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.c();
                }
            }, 100L);
            return;
        }
        TextView textView = this.b;
        if (textView != null) {
            textView.requestFocus();
            this.b.sendAccessibilityEvent(32768);
        }
    }

    public final void i() {
        if (this.o.d()) {
            CheckBox checkBox = this.t;
            checkBox.setChecked(!checkBox.isChecked());
        } else {
            if (this.v.isChecked()) {
                return;
            }
            a(false);
            this.u.setChecked(false);
            this.v.setChecked(true);
            this.x = 1;
        }
    }

    public final void j() {
        if (this.o.d()) {
            boolean z = !this.s.isChecked();
            this.s.setChecked(z);
            a(z);
            this.x = this.x > 1 ? 3 : 1;
            return;
        }
        if (this.u.isChecked()) {
            return;
        }
        a(true);
        this.u.setChecked(true);
        this.v.setChecked(false);
        this.x = 1;
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setStyle(0, R.style.OTRightSlideSheetStyle);
        this.g = getContext();
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.I$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.I$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.g;
        int i = R.layout.ot_pc_subgroupdetail_tv;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        a(viewInflate);
        e();
        AccessibilityManager accessibilityManager = (AccessibilityManager) C0180h.a(this.g, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager == null) {
            return viewInflate;
        }
        ViewCompat.setAccessibilityHeading(this.a, true);
        ViewCompat.setAccessibilityHeading(this.c, true);
        this.w.setContentDescription(this.o.r);
        ViewCompat.setAccessibilityDelegate(this.p, new B(this));
        this.q.setAccessibilityDelegate(new C(this));
        this.B.setAccessibilityDelegate(new D(this));
        this.A.setAccessibilityDelegate(new E(this));
        this.D.setAccessibilityDelegate(new F(this));
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == R.id.tv_sg_card_on) {
            if (z) {
                C0202c c0202c = this.o.j.N;
                a(c0202c.j, c0202c.i);
            } else {
                a(this.o.c(), this.F);
            }
        }
        if (view.getId() == R.id.tv_sg_card_off) {
            if (z) {
                C0202c c0202c2 = this.o.j.N;
                b(c0202c2.j, c0202c2.i);
            } else {
                b(this.o.c(), this.F);
            }
        }
        if (view.getId() == R.id.list_of_partners_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.A, this.o.j.N);
        }
        if (view.getId() == R.id.list_of_policy_link_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.B, this.o.j.N);
        }
        if (view.getId() == R.id.list_of_sdks_sg_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.D, this.o.j.N);
        }
        if (view.getId() == R.id.tv_sub_grp_back) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.o;
            C0202c c0202c3 = cVar.j.N;
            ImageButton imageButton = this.w;
            boolean z2 = com.onetrust.otpublishers.headless.UI.Helper.i.a;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c3, imageButton, cVar.c());
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.g)) {
            return true;
        }
        if (!this.o.d()) {
            if (view.getId() == R.id.tv_sg_card_on && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
                if (!this.u.isChecked()) {
                    a(true);
                    this.u.setChecked(true);
                    this.v.setChecked(false);
                    this.x = 1;
                }
            } else if (view.getId() == R.id.tv_sg_card_off && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21 && !this.v.isChecked()) {
                a(false);
                this.u.setChecked(false);
                this.v.setChecked(true);
                this.x = 1;
            }
            ViewCompat.setAccessibilityDelegate(this.d, new G(this));
            ViewCompat.setAccessibilityDelegate(this.e, new H(this));
            this.d.sendAccessibilityEvent(2048);
        } else if (view.getId() == R.id.tv_sg_card_on && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            boolean z = !this.s.isChecked();
            this.s.setChecked(z);
            a(z);
        } else if (view.getId() == R.id.tv_sg_card_off && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            CheckBox checkBox = this.t;
            checkBox.setChecked(!checkBox.isChecked());
        }
        if (view.getId() == R.id.list_of_partners_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            g();
            return true;
        }
        if (view.getId() == R.id.list_of_policy_link_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            f();
            return true;
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            d();
            return true;
        }
        if (view.getId() != R.id.list_of_sdks_sg_tv || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.j.optString("CustomGroupId"));
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
        U u = new U();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        u.setArguments(bundle);
        u.b = null;
        u.i = arrayList;
        u.w = oTPublishersHeadlessSDK;
        u.x = null;
        u.show(getChildFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        return true;
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        int purposeLegitInterestLocal = this.i.getPurposeLegitInterestLocal(this.j.optString("CustomGroupId"));
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.o;
        char c = (!cVar.i || purposeLegitInterestLocal <= -1) ? '\b' : (char) 0;
        if (cVar.d()) {
            if (c == 0) {
                this.t.setChecked(purposeLegitInterestLocal == 1);
            }
            this.s.setChecked(this.i.getPurposeConsentLocal(this.j.optString("CustomGroupId")) == 1);
            return;
        }
        if (this.i.getPurposeConsentLocal(this.j.optString("CustomGroupId")) == 1) {
            this.u.setChecked(true);
        } else {
            this.v.setChecked(true);
        }
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        if (getDialog() == null || (window = getDialog().getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 8388613;
        attributes.width = getResources().getDimensionPixelSize(R.dimen.ot_detail_dialog_width);
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(R.style.OTRightDialogAnimation);
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.i.b(this.o.a())));
    }

    public final /* synthetic */ void b(View view) {
        d();
    }

    public final /* synthetic */ void a(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(requireActivity(), bottomSheetDialog);
        }
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        JSONObject jSONObject = this.j;
        if (jSONObject != null) {
            bottomSheetDialog.setTitle(jSONObject.optString("GroupName"));
        }
    }

    public final /* synthetic */ void b() {
        this.p.performAccessibilityAction(64, null);
    }

    public final void b(String str, String str2) {
        int[][] iArr = {new int[]{android.R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(iArr, iArr2, this.t);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(iArr, iArr2, this.v);
        this.e.setTextColor(Color.parseColor(str));
        this.q.setBackgroundColor(Color.parseColor(str2));
        com.onetrust.otpublishers.headless.UI.Helper.i.a(this.e, str);
    }

    public final /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            d();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        if (this.B.hasFocus() && com.onetrust.otpublishers.headless.accessibility.a.a(this.g) != null) {
            f();
            return true;
        }
        if (this.p.hasFocus() && com.onetrust.otpublishers.headless.accessibility.a.a(this.g) != null) {
            j();
            return true;
        }
        if (this.q.hasFocus() && com.onetrust.otpublishers.headless.accessibility.a.a(this.g) != null) {
            i();
            return true;
        }
        if (!this.A.hasFocus()) {
            return false;
        }
        g();
        return true;
    }

    public final void a(View view) {
        this.a = (TextView) view.findViewById(R.id.tv_category_title);
        this.b = (TextView) view.findViewById(R.id.tv_category_desc);
        this.f = view.findViewById(R.id.tv_subgroup_list);
        this.c = (TextView) view.findViewById(R.id.subgroup_list_title);
        this.n = view.findViewById(R.id.ot_grp_dtl_sg_div);
        this.k = (LinearLayout) view.findViewById(R.id.tv_grp_detail_lyt);
        this.p = (LinearLayout) view.findViewById(R.id.tv_sg_card_on);
        this.q = (LinearLayout) view.findViewById(R.id.tv_sg_card_off);
        this.u = (CheckBox) view.findViewById(R.id.tv_consent_on_sg_cb);
        this.v = (CheckBox) view.findViewById(R.id.tv_consent_off_sg_cb);
        this.d = (TextView) view.findViewById(R.id.group_status_on_tv);
        this.e = (TextView) view.findViewById(R.id.group_status_off_tv);
        this.h = (TextView) view.findViewById(R.id.ot_iab_legal_desc_tv);
        this.r = (TextView) view.findViewById(R.id.always_active_status_iab);
        this.s = (CheckBox) view.findViewById(R.id.tv_consent_cb);
        this.t = (CheckBox) view.findViewById(R.id.tv_li_cb);
        this.w = (ImageButton) view.findViewById(R.id.tv_sub_grp_back);
        this.G = (TextView) view.findViewById(R.id.sg_tv_vendor_count);
        this.f.setHasFixedSize(true);
        this.f.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.p.setOnFocusChangeListener(this);
        this.q.setOnFocusChangeListener(this);
        this.w.setOnKeyListener(this);
        this.h.setOnKeyListener(this);
        this.w.setOnFocusChangeListener(this);
        this.C = (LinearLayout) view.findViewById(R.id.card_list_of_sdks_sg);
        this.D = (Button) view.findViewById(R.id.list_of_sdks_sg_tv);
        this.H = (ImageView) view.findViewById(R.id.ot_list_of_partners_arrow);
        this.I = (ImageView) view.findViewById(R.id.ot_list_of_policy_arrow);
        this.J = (ImageView) view.findViewById(R.id.ot_sdk_list_arrow);
        this.t.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.I$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.a(compoundButton, z);
            }
        });
        this.y = (LinearLayout) view.findViewById(R.id.card_list_of_partners);
        this.A = (Button) view.findViewById(R.id.list_of_partners_tv);
        this.z = (LinearLayout) view.findViewById(R.id.card_list_of_policy_link);
        this.B = (Button) view.findViewById(R.id.list_of_policy_link_tv);
        this.A.setOnKeyListener(this);
        this.A.setOnFocusChangeListener(this);
        this.B.setOnKeyListener(this);
        this.B.setOnFocusChangeListener(this);
        this.D.setOnKeyListener(this);
        this.D.setOnFocusChangeListener(this);
        this.p.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.I$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return this.f$0.a(view2, i, keyEvent);
            }
        });
        this.q.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.I$$ExternalSyntheticLambda2
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return this.f$0.b(view2, i, keyEvent);
            }
        });
        this.w.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.I$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.b(view2);
            }
        });
    }

    public final /* synthetic */ boolean a(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        j();
        return true;
    }

    public final void a(boolean z) {
        String strOptString = this.j.optString("CustomGroupId");
        OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        this.i.updatePurposeConsent(strOptString, z);
        if (this.j.optBoolean("IsIabPurpose")) {
            return;
        }
        new com.onetrust.otpublishers.headless.Internal.Helper.K(requireContext()).a(this.i, strOptString, z);
    }

    public final void a(CompoundButton compoundButton, boolean z) {
        String string;
        this.i.updatePurposeLegitInterest(this.j.optString("CustomGroupId"), z);
        OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        int i = 0;
        if (this.j.has("SubGroups") && com.onetrust.otpublishers.headless.Internal.d.d(this.j.optString("Parent"))) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
            JSONObject jSONObject = this.j;
            while (i < jSONObject.getJSONArray("SubGroups").length()) {
                try {
                    oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("SubGroups").getJSONObject(i).optString("CustomGroupId"), z);
                    i++;
                } catch (Exception e) {
                    C0160j.a(e, new StringBuilder("error while updating subgroup LI status on TV, err : "), 6, "OneTrust");
                }
            }
        } else if (!this.j.has("SubGroups") && !com.onetrust.otpublishers.headless.Internal.d.d(this.j.optString("Parent"))) {
            String strOptString = this.j.optString("Parent");
            if (!z) {
                this.i.updatePurposeLegitInterest(strOptString, false);
            } else {
                try {
                    com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.i;
                    JSONObject jSONObject2 = cVarB.c;
                    JSONArray jSONArrayNames = jSONObject2.names();
                    if (jSONArrayNames instanceof JSONArray) {
                        JSONArray jSONArray = jSONArrayNames;
                        string = JSONArrayInstrumentation.toString(jSONArrayNames);
                    } else {
                        string = jSONArrayNames.toString();
                    }
                    if (string.contains(strOptString)) {
                        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(strOptString);
                        while (true) {
                            if (i < jSONArrayOptJSONArray.length()) {
                                if (oTPublishersHeadlessSDK2.getPurposeLegitInterestLocal(jSONArrayOptJSONArray.getString(i)) == 0) {
                                    break;
                                } else {
                                    i++;
                                }
                            } else {
                                this.i.updatePurposeLegitInterest(strOptString, true);
                                break;
                            }
                        }
                    }
                } catch (JSONException e2) {
                    C0159i.a(e2, new StringBuilder("error while updating parent LI status on TV, err: "), 6, "OneTrust");
                }
            }
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.d dVar = this.m;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
        int i2 = this.x;
        int i3 = 2;
        if (i2 != 0 && i2 != 2) {
            i3 = 3;
        }
        this.x = i3;
    }

    public final void a(String str, String str2) {
        int[][] iArr = {new int[]{android.R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(iArr, iArr2, this.s);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(iArr, iArr2, this.u);
        this.r.setTextColor(Color.parseColor(str));
        this.d.setTextColor(Color.parseColor(str));
        this.p.setBackgroundColor(Color.parseColor(str2));
        com.onetrust.otpublishers.headless.UI.Helper.i.a(this.d, str);
    }
}

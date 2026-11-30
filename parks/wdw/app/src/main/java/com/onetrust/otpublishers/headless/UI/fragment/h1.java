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
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class h1 extends com.google.android.material.bottomsheet.b implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a {
    public ImageButton a;
    public RecyclerView b;
    public Button c;
    public com.google.android.material.bottomsheet.a d;
    public com.onetrust.otpublishers.headless.UI.adapter.p e;
    public RelativeLayout f;
    public Context g;
    public RelativeLayout h;
    public OTPublishersHeadlessSDK i;
    public a j;
    public Map<String, String> k;
    public Map<String, String> l;
    public com.onetrust.otpublishers.headless.UI.UIProperty.a m;
    public OTConfiguration n;
    public View o;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.d p;
    public String q;
    public TextView r;

    public interface a {
        void a(Map<String, String> map);
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            a aVar = this.j;
            com.onetrust.otpublishers.headless.UI.adapter.p pVar = this.e;
            OTLogger.a("OneTrust", 4, "Purposes to pass on apply filters : " + pVar.e);
            aVar.a(pVar.e);
            dismiss();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0065  */
    /* JADX WARN: Code duplicated, block: B:12:0x0069  */
    /* JADX WARN: Code duplicated, block: B:13:0x006f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0080  */
    /* JADX WARN: Code duplicated, block: B:17:0x008c  */
    public final JSONArray h0() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Context context = this.g;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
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
        JSONArray jSONArray = new JSONArray();
        String string3 = sharedPreferences.getString("OT_CMP_PC_GROUPS", "");
        return (string3 == null || string3.length() == 0) ? jSONArray : new JSONArray(string3);
    }

    public final /* synthetic */ void j0(DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        this.d = aVar;
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d dVar = this.p;
        Context context = this.g;
        dVar.getClass();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(context, aVar);
        this.d.setCancelable(false);
        this.d.setCanceledOnTouchOutside(false);
        this.d.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.g1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.a.k0(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final /* synthetic */ boolean k0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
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
        if (id != mi0.d.btn_apply_filter) {
            if (id == mi0.d.ot_cancel_filter) {
                this.l = this.k;
                dismiss();
                return;
            }
            return;
        }
        a aVar = this.j;
        com.onetrust.otpublishers.headless.UI.adapter.p pVar = this.e;
        OTLogger.a("OneTrust", 4, "Purposes to pass on apply filters : " + pVar.e);
        aVar.a(pVar.e);
        dismiss();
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
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.f1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.j0(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:120:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:122:0x0303 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0305  */
    /* JADX WARN: Code duplicated, block: B:124:0x030b  */
    /* JADX WARN: Code duplicated, block: B:127:0x031c  */
    /* JADX WARN: Code duplicated, block: B:128:0x033d  */
    /* JADX WARN: Code duplicated, block: B:130:0x0343  */
    /* JADX WARN: Code duplicated, block: B:131:0x034a  */
    /* JADX WARN: Code duplicated, block: B:134:0x035c  */
    /* JADX WARN: Code duplicated, block: B:135:0x036e  */
    /* JADX WARN: Code duplicated, block: B:138:0x037b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x037d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0385  */
    /* JADX WARN: Code duplicated, block: B:143:0x0398  */
    /* JADX WARN: Code duplicated, block: B:146:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:148:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:149:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:152:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:153:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:156:0x03df  */
    /* JADX WARN: Code duplicated, block: B:159:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:161:0x0406  */
    /* JADX WARN: Code duplicated, block: B:164:0x040b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x040f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x0411  */
    /* JADX WARN: Code duplicated, block: B:168:0x0414  */
    /* JADX WARN: Code duplicated, block: B:175:0x0436  */
    /* JADX WARN: Code duplicated, block: B:178:0x0441 A[Catch: JSONException -> 0x0453, TryCatch #1 {JSONException -> 0x0453, blocks: (B:176:0x043b, B:178:0x0441, B:180:0x0449), top: B:238:0x043b }] */
    /* JADX WARN: Code duplicated, block: B:185:0x046f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0474  */
    /* JADX WARN: Code duplicated, block: B:189:0x047e  */
    /* JADX WARN: Code duplicated, block: B:192:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:194:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:197:0x04f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:203:0x050c  */
    /* JADX WARN: Code duplicated, block: B:204:0x0516  */
    /* JADX WARN: Code duplicated, block: B:207:0x0521  */
    /* JADX WARN: Code duplicated, block: B:210:0x0532  */
    /* JADX WARN: Code duplicated, block: B:213:0x055c  */
    /* JADX WARN: Code duplicated, block: B:216:0x057e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:220:0x058a  */
    /* JADX WARN: Code duplicated, block: B:222:0x058f  */
    /* JADX WARN: Code duplicated, block: B:227:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:228:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:231:0x05be  */
    /* JADX WARN: Code duplicated, block: B:234:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:244:0x0422 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x010c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0119  */
    /* JADX WARN: Code duplicated, block: B:52:0x011f A[Catch: JSONException -> 0x00c2, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00c2, blocks: (B:25:0x00b5, B:43:0x0102, B:49:0x010d, B:52:0x011f, B:31:0x00ca, B:35:0x00d1, B:39:0x00de, B:41:0x00f2, B:38:0x00d8, B:59:0x0158), top: B:237:0x0069 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x031c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.onetrust.otpublishers.headless.UI.UIProperty.a] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r20v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v12 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v5, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v50, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65 */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        ?? r3;
        ?? r1;
        ?? r4;
        ?? r2;
        int i;
        JSONArray jSONArrayJ;
        JSONArray jSONArray;
        int i2;
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        String str2;
        TextView textView;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar;
        String str3;
        int iA;
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        Button button;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar2;
        String str4;
        int style;
        Typeface typeface;
        Typeface otTypeFaceMap;
        Typeface otTypeFaceMap2;
        Context context;
        SharedPreferences sharedPreferences;
        boolean z;
        String str5;
        int i3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        int i4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        SharedPreferences sharedPreferences2;
        boolean z2;
        int i5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strP;
        SharedPreferences sharedPreferences3;
        String string;
        JSONObject jSONObject;
        String str6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strP2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVarA;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        boolean z3;
        String string2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        String str7 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
        Context context2 = getContext();
        this.g = context2;
        this.p = new com.onetrust.otpublishers.headless.UI.mobiledatautils.d();
        int i6 = mi0.e.fragment_ot_purpose_list;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context2) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context2, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i6, viewGroup, false) : layoutInflater.inflate(i6, viewGroup, false);
        int iA2 = com.onetrust.otpublishers.headless.UI.Helper.m.a(this.g, this.n);
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar5 = this.m;
        Context context3 = this.g;
        ?? r5 = this.i;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3 = null;
        try {
            ?? r20 = com.onetrust.otpublishers.headless.cmp.h.a;
            try {
                try {
                    try {
                        if (r20 != 0) {
                            com.onetrust.otpublishers.headless.UI.UIProperty.a aVar6 = aVar5;
                            try {
                                SharedPreferences sharedPreferences4 = context3.getSharedPreferences(str7, 0);
                                boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                                if (z4) {
                                    try {
                                        if (com.onetrust.otpublishers.headless.Internal.b.b((z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string3 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                            str = "activeprofileId = ";
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                                            aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences4, string3);
                                            hVar2 = null;
                                        }
                                        z3 = true;
                                        if (!com.onetrust.otpublishers.headless.cmp.h.a && z3) {
                                            sharedPreferences4 = aVar4;
                                        } else if (z3) {
                                            sharedPreferences4 = hVar2;
                                        }
                                        string2 = sharedPreferences4.getString("OT_CMP_PC_DATA", "");
                                        if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                            r4 = 0;
                                            r2 = aVar6;
                                        } else {
                                            JSONObject jSONObject2 = new JSONObject(string2);
                                            com.onetrust.otpublishers.headless.UI.UIProperty.e eVar6 = new com.onetrust.otpublishers.headless.UI.UIProperty.e(context3);
                                            new com.onetrust.otpublishers.headless.UI.UIProperty.t(context3);
                                            Intrinsics.checkNotNullParameter(context3, "context");
                                            aVarA = com.onetrust.otpublishers.headless.UI.UIProperty.k.a(eVar6.l(), new com.onetrust.otpublishers.headless.cmp.c(iA2, context3).a(jSONObject2, new JSONObject(), true));
                                            r5 = jSONObject2;
                                            r20 = aVar6;
                                        }
                                    } catch (JSONException e) {
                                        e = e;
                                        str = "activeprofileId = ";
                                        r20 = aVar6;
                                        r5 = 0;
                                        r1 = r20;
                                        r3 = r5;
                                        com.onetrust.otpublishers.headless.Internal.Helper.g0.a("failed to initialize SDK list filter data, e: ", e, 6, "VendorListFilter");
                                        r2 = r1;
                                        r4 = r3;
                                        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(mi0.d.filter_list);
                                        this.b = recyclerViewFindViewById;
                                        recyclerViewFindViewById.setHasFixedSize(true);
                                        this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                                        this.a = (ImageButton) viewInflate.findViewById(mi0.d.ot_cancel_filter);
                                        this.h = (RelativeLayout) viewInflate.findViewById(mi0.d.footer_layout);
                                        this.c = (Button) viewInflate.findViewById(mi0.d.btn_apply_filter);
                                        this.h = (RelativeLayout) viewInflate.findViewById(mi0.d.footer_layout);
                                        this.f = (RelativeLayout) viewInflate.findViewById(mi0.d.filter_layout);
                                        this.o = viewInflate.findViewById(mi0.d.cancel_divider);
                                        this.r = (TextView) viewInflate.findViewById(mi0.d.ot_filter_title);
                                        this.c.setOnClickListener(this);
                                        this.a.setOnClickListener(this);
                                        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("VendorsList", this.g, viewInflate);
                                        this.m = r2;
                                        if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
                                            i = 0;
                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                jSONArrayJ = com.onetrust.otpublishers.headless.UI.Helper.m.j(h0());
                                            } else {
                                                jSONArrayJ = com.onetrust.otpublishers.headless.UI.Helper.m.j(com.onetrust.otpublishers.headless.Internal.Helper.j.a(r4));
                                            }
                                            jSONArray = jSONArrayJ;
                                        } else if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                            jSONArray = com.onetrust.otpublishers.headless.Internal.Helper.s0.c(new JSONArray(), h0());
                                            i = 0;
                                        } else {
                                            context = this.g;
                                            jSONArray = new JSONArray();
                                            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                            z = com.onetrust.otpublishers.headless.cmp.h.a;
                                            if (z) {
                                                if (z) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                    String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    str5 = str;
                                                    OTLogger.a("OTCMP", 3, str5 + string4);
                                                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string4);
                                                    i4 = 1;
                                                    i3 = 0;
                                                } else {
                                                    str5 = str;
                                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                        i3 = 0;
                                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        i3 = 0;
                                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                    }
                                                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                        aVar3 = null;
                                                        i4 = 1;
                                                    } else {
                                                        i4 = i3;
                                                        aVar3 = null;
                                                    }
                                                }
                                            } else {
                                                str5 = str;
                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                    i3 = 0;
                                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    i3 = 0;
                                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar3 = null;
                                                    i4 = 1;
                                                } else {
                                                    i4 = i3;
                                                    aVar3 = null;
                                                }
                                            }
                                            sharedPreferences2 = context.getSharedPreferences(str7, i3);
                                            z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                                            try {
                                                if (z2) {
                                                    if (z2) {
                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
                                                    } else {
                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
                                                    }
                                                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                        String string5 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                        StringBuilder sbA = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str5, string5, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                        strP2 = dVar2.p(string5);
                                                        if (strP2 == null) {
                                                            strP2 = dVar2.o();
                                                        }
                                                        i = 0;
                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.n0.a(sbA, strP2, context, 0));
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                                        if (i4 != 0) {
                                                            sharedPreferences3 = hVar3;
                                                        } else {
                                                            sharedPreferences3 = sharedPreferences;
                                                        }
                                                    } else if (i4 != 0) {
                                                        sharedPreferences3 = hVar3;
                                                    } else {
                                                        sharedPreferences3 = sharedPreferences;
                                                    }
                                                    string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                                        jSONObject = new JSONObject();
                                                    } else {
                                                        try {
                                                            jSONObject = new JSONObject(string);
                                                        } catch (JSONException e2) {
                                                            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e2, new StringBuilder("error while returning culture domain data, err: "), 6, "OneTrust");
                                                            jSONObject = new JSONObject();
                                                        }
                                                    }
                                                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                                                        com.onetrust.otpublishers.headless.Internal.Helper.s0.c(jSONArray, jSONObject.getJSONArray("Groups"));
                                                    }
                                                    str6 = "GeneralVendors";
                                                    OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                                                } else {
                                                    sharedPreferences = sharedPreferences;
                                                    i5 = i3;
                                                }
                                                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                                                    com.onetrust.otpublishers.headless.Internal.Helper.s0.c(jSONArray, jSONObject.getJSONArray("Groups"));
                                                }
                                                str6 = "GeneralVendors";
                                            } catch (JSONException e3) {
                                                str6 = "GeneralVendors";
                                                com.onetrust.otpublishers.headless.Internal.Helper.g0.a("error while filtering groups : ", e3, 6, str6);
                                            }
                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i5);
                                            } else {
                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i5);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                strP = dVar.p(string6);
                                                if (strP == null) {
                                                    strP = dVar.o();
                                                }
                                                i = 0;
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.n0.a(sb, strP, context, 0));
                                            } else {
                                                i = 0;
                                            }
                                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                                if (i4 != 0) {
                                                    sharedPreferences3 = hVar3;
                                                } else {
                                                    sharedPreferences3 = sharedPreferences;
                                                }
                                            } else if (i4 != 0) {
                                                sharedPreferences3 = hVar3;
                                            } else {
                                                sharedPreferences3 = sharedPreferences;
                                            }
                                            string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                                jSONObject = new JSONObject(string);
                                            } else {
                                                jSONObject = new JSONObject();
                                            }
                                            OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                                        }
                                        i2 = i;
                                        com.onetrust.otpublishers.headless.UI.adapter.p pVar = new com.onetrust.otpublishers.headless.UI.adapter.p(jSONArray, this.l, this.m, this.n, this, this.q);
                                        this.e = pVar;
                                        this.b.setAdapter(pVar);
                                        aVar = this.m;
                                        if (aVar != null) {
                                            this.f.setBackgroundColor(Color.parseColor(aVar.a));
                                            this.h.setBackgroundColor(Color.parseColor(this.m.a));
                                            androidx.core.view.r0.o0(this.r, true);
                                            cVar = this.m.q;
                                            str2 = cVar.c;
                                            if (!com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                                                this.a.getDrawable().setTint(Color.parseColor(str2));
                                                this.a.setBackgroundColor(i2);
                                            }
                                            textView = this.r;
                                            textView.setText(cVar.e);
                                            nVar = cVar.a;
                                            OTConfiguration oTConfiguration = this.n;
                                            str3 = nVar.d;
                                            if (com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
                                                iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
                                                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                                                    com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
                                                } else {
                                                    textView.setTypeface(Typeface.create(nVar.a, iA));
                                                }
                                            } else {
                                                iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
                                                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                                                    textView.setTypeface(Typeface.create(nVar.a, iA));
                                                } else {
                                                    com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
                                                }
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
                                                textView.setTextSize(Float.parseFloat(nVar.b));
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
                                                textView.setTextColor(Color.parseColor(cVar.c));
                                            }
                                            com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
                                            this.r.setText(this.m.p);
                                            this.a.setContentDescription(cVar.e);
                                            aVar2 = this.m;
                                            hVar = aVar2.w;
                                            if (!com.onetrust.otpublishers.headless.Internal.d.v(aVar2.b)) {
                                                this.o.setBackgroundColor(Color.parseColor(this.m.b));
                                            }
                                            button = this.c;
                                            button.setText(hVar.e());
                                            nVar2 = hVar.a;
                                            OTConfiguration oTConfiguration2 = this.n;
                                            str4 = nVar2.d;
                                            if (com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                                                style = nVar2.c;
                                                if (style == -1) {
                                                    style = typeface.getStyle();
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar2.a)) {
                                                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                                                } else {
                                                    button.setTypeface(Typeface.create(nVar2.a, style));
                                                }
                                            } else {
                                                style = nVar2.c;
                                                if (style == -1) {
                                                    style = typeface.getStyle();
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar2.a)) {
                                                    button.setTypeface(Typeface.create(nVar2.a, style));
                                                } else {
                                                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                                                }
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar2.b)) {
                                                button.setTextSize(Float.parseFloat(nVar2.b));
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.f())) {
                                                button.setTextColor(Color.parseColor(hVar.f()));
                                            }
                                            com.onetrust.otpublishers.headless.UI.Helper.m.k(this.g, button, hVar, hVar.b, hVar.d);
                                        }
                                        return viewInflate;
                                    }
                                    RecyclerView recyclerViewFindViewById2 = viewInflate.findViewById(mi0.d.filter_list);
                                    this.b = recyclerViewFindViewById2;
                                    recyclerViewFindViewById2.setHasFixedSize(true);
                                    this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                                    this.a = (ImageButton) viewInflate.findViewById(mi0.d.ot_cancel_filter);
                                    this.h = (RelativeLayout) viewInflate.findViewById(mi0.d.footer_layout);
                                    this.c = (Button) viewInflate.findViewById(mi0.d.btn_apply_filter);
                                    this.h = (RelativeLayout) viewInflate.findViewById(mi0.d.footer_layout);
                                    this.f = (RelativeLayout) viewInflate.findViewById(mi0.d.filter_layout);
                                    this.o = viewInflate.findViewById(mi0.d.cancel_divider);
                                    this.r = (TextView) viewInflate.findViewById(mi0.d.ot_filter_title);
                                    this.c.setOnClickListener(this);
                                    this.a.setOnClickListener(this);
                                    com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("VendorsList", this.g, viewInflate);
                                    this.m = r2;
                                    if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
                                        i = 0;
                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                            jSONArrayJ = com.onetrust.otpublishers.headless.UI.Helper.m.j(h0());
                                        } else {
                                            jSONArrayJ = com.onetrust.otpublishers.headless.UI.Helper.m.j(com.onetrust.otpublishers.headless.Internal.Helper.j.a(r4));
                                        }
                                        jSONArray = jSONArrayJ;
                                    } else if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                        jSONArray = com.onetrust.otpublishers.headless.Internal.Helper.s0.c(new JSONArray(), h0());
                                        i = 0;
                                    } else {
                                        context = this.g;
                                        jSONArray = new JSONArray();
                                        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                        z = com.onetrust.otpublishers.headless.cmp.h.a;
                                        if (z) {
                                            str5 = str;
                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                i3 = 0;
                                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                i3 = 0;
                                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar3 = null;
                                                i4 = 1;
                                            } else {
                                                i4 = i3;
                                                aVar3 = null;
                                            }
                                        } else {
                                            if (z) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                String string7 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                                str5 = str;
                                                OTLogger.a("OTCMP", 3, str5 + string7);
                                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string7);
                                                i4 = 1;
                                                i3 = 0;
                                            } else {
                                                str5 = str;
                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                    i3 = 0;
                                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    i3 = 0;
                                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar3 = null;
                                                    i4 = 1;
                                                } else {
                                                    i4 = i3;
                                                    aVar3 = null;
                                                }
                                            }
                                        }
                                        sharedPreferences2 = context.getSharedPreferences(str7, i3);
                                        z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                                        if (z2) {
                                            if (z2) {
                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
                                            } else {
                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                StringBuilder sbA2 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str5, string8, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                strP2 = dVar2.p(string8);
                                                if (strP2 == null) {
                                                    strP2 = dVar2.o();
                                                }
                                                i = 0;
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.n0.a(sbA2, strP2, context, 0));
                                            } else {
                                                i5 = 0;
                                            }
                                            if (!com.onetrust.otpublishers.headless.cmp.h.a && i4 != 0) {
                                                sharedPreferences3 = aVar3;
                                            } else if (i4 != 0) {
                                                sharedPreferences3 = hVar3;
                                            } else {
                                                sharedPreferences3 = sharedPreferences;
                                            }
                                            string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                                jSONObject = new JSONObject(string);
                                            } else {
                                                jSONObject = new JSONObject();
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject) && jSONObject.has("Groups")) {
                                                com.onetrust.otpublishers.headless.Internal.Helper.s0.c(jSONArray, jSONObject.getJSONArray("Groups"));
                                            }
                                            str6 = "GeneralVendors";
                                            OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                                        } else {
                                            sharedPreferences = sharedPreferences;
                                            i5 = i3;
                                        }
                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i5);
                                        } else {
                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i5);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            String string9 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                            strP = dVar.p(string9);
                                            if (strP == null) {
                                                strP = dVar.o();
                                            }
                                            i = 0;
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.n0.a(sb2, strP, context, 0));
                                        } else {
                                            i = 0;
                                        }
                                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                            if (i4 != 0) {
                                                sharedPreferences3 = hVar3;
                                            } else {
                                                sharedPreferences3 = sharedPreferences;
                                            }
                                        } else if (i4 != 0) {
                                            sharedPreferences3 = hVar3;
                                        } else {
                                            sharedPreferences3 = sharedPreferences;
                                        }
                                        string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                            jSONObject = new JSONObject(string);
                                        } else {
                                            jSONObject = new JSONObject();
                                        }
                                        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                                            com.onetrust.otpublishers.headless.Internal.Helper.s0.c(jSONArray, jSONObject.getJSONArray("Groups"));
                                        }
                                        str6 = "GeneralVendors";
                                        OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                                    }
                                    i2 = i;
                                    com.onetrust.otpublishers.headless.UI.adapter.p pVar2 = new com.onetrust.otpublishers.headless.UI.adapter.p(jSONArray, this.l, this.m, this.n, this, this.q);
                                    this.e = pVar2;
                                    this.b.setAdapter(pVar2);
                                    aVar = this.m;
                                    if (aVar != null) {
                                        this.f.setBackgroundColor(Color.parseColor(aVar.a));
                                        this.h.setBackgroundColor(Color.parseColor(this.m.a));
                                        androidx.core.view.r0.o0(this.r, true);
                                        cVar = this.m.q;
                                        str2 = cVar.c;
                                        if (!com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                                            this.a.getDrawable().setTint(Color.parseColor(str2));
                                            this.a.setBackgroundColor(i2);
                                        }
                                        textView = this.r;
                                        textView.setText(cVar.e);
                                        nVar = cVar.a;
                                        OTConfiguration oTConfiguration3 = this.n;
                                        str3 = nVar.d;
                                        if (com.onetrust.otpublishers.headless.Internal.d.v(str3) || oTConfiguration3 == null || (otTypeFaceMap2 = oTConfiguration3.getOtTypeFaceMap(str3)) == null) {
                                            iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
                                            if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                                                textView.setTypeface(Typeface.create(nVar.a, iA));
                                            } else {
                                                com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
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
                                        this.r.setText(this.m.p);
                                        this.a.setContentDescription(cVar.e);
                                        aVar2 = this.m;
                                        hVar = aVar2.w;
                                        if (!com.onetrust.otpublishers.headless.Internal.d.v(aVar2.b)) {
                                            this.o.setBackgroundColor(Color.parseColor(this.m.b));
                                        }
                                        button = this.c;
                                        button.setText(hVar.e());
                                        nVar2 = hVar.a;
                                        OTConfiguration oTConfiguration4 = this.n;
                                        str4 = nVar2.d;
                                        if (com.onetrust.otpublishers.headless.Internal.d.v(str4) || oTConfiguration4 == null || (otTypeFaceMap = oTConfiguration4.getOtTypeFaceMap(str4)) == null) {
                                            style = nVar2.c;
                                            if (style == -1 && (typeface = button.getTypeface()) != null) {
                                                style = typeface.getStyle();
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.d.v(nVar2.a)) {
                                                button.setTypeface(Typeface.create(nVar2.a, style));
                                            } else {
                                                button.setTypeface(Typeface.create(button.getTypeface(), style));
                                            }
                                        } else {
                                            button.setTypeface(otTypeFaceMap);
                                        }
                                        if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar2.b)) {
                                            button.setTextSize(Float.parseFloat(nVar2.b));
                                        }
                                        if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.f())) {
                                            button.setTextColor(Color.parseColor(hVar.f()));
                                        }
                                        com.onetrust.otpublishers.headless.UI.Helper.m.k(this.g, button, hVar, hVar.b, hVar.d);
                                    }
                                    return viewInflate;
                                }
                                str7 = str7;
                                str = "activeprofileId = ";
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    try {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } catch (JSONException e4) {
                                        e = e4;
                                        r20 = aVar6;
                                        r5 = 0;
                                        r1 = r20;
                                        r3 = r5;
                                        com.onetrust.otpublishers.headless.Internal.Helper.g0.a("failed to initialize SDK list filter data, e: ", e, 6, "VendorListFilter");
                                        r2 = r1;
                                        r4 = r3;
                                        RecyclerView recyclerViewFindViewById3 = viewInflate.findViewById(mi0.d.filter_list);
                                        this.b = recyclerViewFindViewById3;
                                        recyclerViewFindViewById3.setHasFixedSize(true);
                                        this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                                        this.a = (ImageButton) viewInflate.findViewById(mi0.d.ot_cancel_filter);
                                        this.h = (RelativeLayout) viewInflate.findViewById(mi0.d.footer_layout);
                                        this.c = (Button) viewInflate.findViewById(mi0.d.btn_apply_filter);
                                        this.h = (RelativeLayout) viewInflate.findViewById(mi0.d.footer_layout);
                                        this.f = (RelativeLayout) viewInflate.findViewById(mi0.d.filter_layout);
                                        this.o = viewInflate.findViewById(mi0.d.cancel_divider);
                                        this.r = (TextView) viewInflate.findViewById(mi0.d.ot_filter_title);
                                        this.c.setOnClickListener(this);
                                        this.a.setOnClickListener(this);
                                        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("VendorsList", this.g, viewInflate);
                                        this.m = r2;
                                        if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
                                            i = 0;
                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                jSONArrayJ = com.onetrust.otpublishers.headless.UI.Helper.m.j(h0());
                                            } else {
                                                jSONArrayJ = com.onetrust.otpublishers.headless.UI.Helper.m.j(com.onetrust.otpublishers.headless.Internal.Helper.j.a(r4));
                                            }
                                            jSONArray = jSONArrayJ;
                                        } else if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                            jSONArray = com.onetrust.otpublishers.headless.Internal.Helper.s0.c(new JSONArray(), h0());
                                            i = 0;
                                        } else {
                                            context = this.g;
                                            jSONArray = new JSONArray();
                                            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                            z = com.onetrust.otpublishers.headless.cmp.h.a;
                                            if (z) {
                                                str5 = str;
                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                    i3 = 0;
                                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    i3 = 0;
                                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar3 = null;
                                                    i4 = 1;
                                                } else {
                                                    i4 = i3;
                                                    aVar3 = null;
                                                }
                                            } else {
                                                if (z) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                    String string10 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    str5 = str;
                                                    OTLogger.a("OTCMP", 3, str5 + string10);
                                                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string10);
                                                    i4 = 1;
                                                    i3 = 0;
                                                } else {
                                                    str5 = str;
                                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                        i3 = 0;
                                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        i3 = 0;
                                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                    }
                                                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                        aVar3 = null;
                                                        i4 = 1;
                                                    } else {
                                                        i4 = i3;
                                                        aVar3 = null;
                                                    }
                                                }
                                            }
                                            sharedPreferences2 = context.getSharedPreferences(str7, i3);
                                            z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                                            if (z2) {
                                                if (z2) {
                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
                                                } else {
                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                    String string11 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    StringBuilder sbA3 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str5, string11, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                    dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                    strP2 = dVar2.p(string11);
                                                    if (strP2 == null) {
                                                        strP2 = dVar2.o();
                                                    }
                                                    i = 0;
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.n0.a(sbA3, strP2, context, 0));
                                                } else {
                                                    i5 = 0;
                                                }
                                                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                                    if (i4 != 0) {
                                                        sharedPreferences3 = hVar3;
                                                    } else {
                                                        sharedPreferences3 = sharedPreferences;
                                                    }
                                                } else if (i4 != 0) {
                                                    sharedPreferences3 = hVar3;
                                                } else {
                                                    sharedPreferences3 = sharedPreferences;
                                                }
                                                string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                                    jSONObject = new JSONObject(string);
                                                } else {
                                                    jSONObject = new JSONObject();
                                                }
                                                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                                                    com.onetrust.otpublishers.headless.Internal.Helper.s0.c(jSONArray, jSONObject.getJSONArray("Groups"));
                                                }
                                                str6 = "GeneralVendors";
                                                OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                                            } else {
                                                sharedPreferences = sharedPreferences;
                                                i5 = i3;
                                            }
                                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i5);
                                            } else {
                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i5);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                String string12 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                strP = dVar.p(string12);
                                                if (strP == null) {
                                                    strP = dVar.o();
                                                }
                                                i = 0;
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.n0.a(sb3, strP, context, 0));
                                            } else {
                                                i = 0;
                                            }
                                            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                                if (i4 != 0) {
                                                    sharedPreferences3 = hVar3;
                                                } else {
                                                    sharedPreferences3 = sharedPreferences;
                                                }
                                            } else if (i4 != 0) {
                                                sharedPreferences3 = hVar3;
                                            } else {
                                                sharedPreferences3 = sharedPreferences;
                                            }
                                            string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                                jSONObject = new JSONObject(string);
                                            } else {
                                                jSONObject = new JSONObject();
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                                                com.onetrust.otpublishers.headless.Internal.Helper.s0.c(jSONArray, jSONObject.getJSONArray("Groups"));
                                            }
                                            str6 = "GeneralVendors";
                                            OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                                        }
                                        i2 = i;
                                        com.onetrust.otpublishers.headless.UI.adapter.p pVar3 = new com.onetrust.otpublishers.headless.UI.adapter.p(jSONArray, this.l, this.m, this.n, this, this.q);
                                        this.e = pVar3;
                                        this.b.setAdapter(pVar3);
                                        aVar = this.m;
                                        if (aVar != null) {
                                            this.f.setBackgroundColor(Color.parseColor(aVar.a));
                                            this.h.setBackgroundColor(Color.parseColor(this.m.a));
                                            androidx.core.view.r0.o0(this.r, true);
                                            cVar = this.m.q;
                                            str2 = cVar.c;
                                            if (!com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                                                this.a.getDrawable().setTint(Color.parseColor(str2));
                                                this.a.setBackgroundColor(i2);
                                            }
                                            textView = this.r;
                                            textView.setText(cVar.e);
                                            nVar = cVar.a;
                                            OTConfiguration oTConfiguration5 = this.n;
                                            str3 = nVar.d;
                                            if (com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
                                                iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
                                                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                                                    textView.setTypeface(Typeface.create(nVar.a, iA));
                                                } else {
                                                    com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
                                                }
                                            } else {
                                                iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
                                                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                                                    textView.setTypeface(Typeface.create(nVar.a, iA));
                                                } else {
                                                    com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
                                                }
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
                                                textView.setTextSize(Float.parseFloat(nVar.b));
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
                                                textView.setTextColor(Color.parseColor(cVar.c));
                                            }
                                            com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
                                            this.r.setText(this.m.p);
                                            this.a.setContentDescription(cVar.e);
                                            aVar2 = this.m;
                                            hVar = aVar2.w;
                                            if (!com.onetrust.otpublishers.headless.Internal.d.v(aVar2.b)) {
                                                this.o.setBackgroundColor(Color.parseColor(this.m.b));
                                            }
                                            button = this.c;
                                            button.setText(hVar.e());
                                            nVar2 = hVar.a;
                                            OTConfiguration oTConfiguration6 = this.n;
                                            str4 = nVar2.d;
                                            if (com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                                                style = nVar2.c;
                                                if (style == -1) {
                                                    style = typeface.getStyle();
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar2.a)) {
                                                    button.setTypeface(Typeface.create(nVar2.a, style));
                                                } else {
                                                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                                                }
                                            } else {
                                                style = nVar2.c;
                                                if (style == -1) {
                                                    style = typeface.getStyle();
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar2.a)) {
                                                    button.setTypeface(Typeface.create(nVar2.a, style));
                                                } else {
                                                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                                                }
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar2.b)) {
                                                button.setTextSize(Float.parseFloat(nVar2.b));
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.f())) {
                                                button.setTextColor(Color.parseColor(hVar.f()));
                                            }
                                            com.onetrust.otpublishers.headless.UI.Helper.m.k(this.g, button, hVar, hVar.b, hVar.d);
                                        }
                                        return viewInflate;
                                    }
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar4 = null;
                                    z3 = true;
                                } else {
                                    aVar4 = null;
                                    hVar2 = null;
                                    z3 = false;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                    if (z3) {
                                        sharedPreferences4 = hVar2;
                                    }
                                } else if (z3) {
                                    sharedPreferences4 = hVar2;
                                }
                                string2 = sharedPreferences4.getString("OT_CMP_PC_DATA", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                                    r4 = 0;
                                    r2 = aVar6;
                                } else {
                                    JSONObject jSONObject3 = new JSONObject(string2);
                                    com.onetrust.otpublishers.headless.UI.UIProperty.e eVar7 = new com.onetrust.otpublishers.headless.UI.UIProperty.e(context3);
                                    new com.onetrust.otpublishers.headless.UI.UIProperty.t(context3);
                                    Intrinsics.checkNotNullParameter(context3, "context");
                                    aVarA = com.onetrust.otpublishers.headless.UI.UIProperty.k.a(eVar7.l(), new com.onetrust.otpublishers.headless.cmp.c(iA2, context3).a(jSONObject3, new JSONObject(), true));
                                    r5 = jSONObject3;
                                    r20 = aVar6;
                                }
                            } catch (JSONException e5) {
                                e = e5;
                                str7 = str7;
                            }
                            RecyclerView recyclerViewFindViewById4 = viewInflate.findViewById(mi0.d.filter_list);
                            this.b = recyclerViewFindViewById4;
                            recyclerViewFindViewById4.setHasFixedSize(true);
                            this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                            this.a = (ImageButton) viewInflate.findViewById(mi0.d.ot_cancel_filter);
                            this.h = (RelativeLayout) viewInflate.findViewById(mi0.d.footer_layout);
                            this.c = (Button) viewInflate.findViewById(mi0.d.btn_apply_filter);
                            this.h = (RelativeLayout) viewInflate.findViewById(mi0.d.footer_layout);
                            this.f = (RelativeLayout) viewInflate.findViewById(mi0.d.filter_layout);
                            this.o = viewInflate.findViewById(mi0.d.cancel_divider);
                            this.r = (TextView) viewInflate.findViewById(mi0.d.ot_filter_title);
                            this.c.setOnClickListener(this);
                            this.a.setOnClickListener(this);
                            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("VendorsList", this.g, viewInflate);
                            this.m = r2;
                            if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
                                i = 0;
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    jSONArrayJ = com.onetrust.otpublishers.headless.UI.Helper.m.j(h0());
                                } else {
                                    jSONArrayJ = com.onetrust.otpublishers.headless.UI.Helper.m.j(com.onetrust.otpublishers.headless.Internal.Helper.j.a(r4));
                                }
                                jSONArray = jSONArrayJ;
                            } else if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                jSONArray = com.onetrust.otpublishers.headless.Internal.Helper.s0.c(new JSONArray(), h0());
                                i = 0;
                            } else {
                                context = this.g;
                                jSONArray = new JSONArray();
                                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                z = com.onetrust.otpublishers.headless.cmp.h.a;
                                if (z) {
                                    str5 = str;
                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                        i3 = 0;
                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        i3 = 0;
                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar3 = null;
                                        i4 = 1;
                                    } else {
                                        i4 = i3;
                                        aVar3 = null;
                                    }
                                } else {
                                    if (z) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string13 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                        str5 = str;
                                        OTLogger.a("OTCMP", 3, str5 + string13);
                                        aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string13);
                                        i4 = 1;
                                        i3 = 0;
                                    } else {
                                        str5 = str;
                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                            i3 = 0;
                                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            i3 = 0;
                                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar3 = null;
                                            i4 = 1;
                                        } else {
                                            i4 = i3;
                                            aVar3 = null;
                                        }
                                    }
                                }
                                sharedPreferences2 = context.getSharedPreferences(str7, i3);
                                z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                                if (z2) {
                                    if (z2) {
                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
                                    } else {
                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string14 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                        StringBuilder sbA4 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str5, string14, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                        strP2 = dVar2.p(string14);
                                        if (strP2 == null) {
                                            strP2 = dVar2.o();
                                        }
                                        i = 0;
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.n0.a(sbA4, strP2, context, 0));
                                    } else {
                                        i5 = 0;
                                    }
                                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                        if (i4 != 0) {
                                            sharedPreferences3 = hVar3;
                                        } else {
                                            sharedPreferences3 = sharedPreferences;
                                        }
                                    } else if (i4 != 0) {
                                        sharedPreferences3 = hVar3;
                                    } else {
                                        sharedPreferences3 = sharedPreferences;
                                    }
                                    string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                        jSONObject = new JSONObject(string);
                                    } else {
                                        jSONObject = new JSONObject();
                                    }
                                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                                        com.onetrust.otpublishers.headless.Internal.Helper.s0.c(jSONArray, jSONObject.getJSONArray("Groups"));
                                    }
                                    str6 = "GeneralVendors";
                                    OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                                } else {
                                    sharedPreferences = sharedPreferences;
                                    i5 = i3;
                                }
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i5);
                                } else {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i5);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string15 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                    strP = dVar.p(string15);
                                    if (strP == null) {
                                        strP = dVar.o();
                                    }
                                    i = 0;
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.n0.a(sb4, strP, context, 0));
                                } else {
                                    i = 0;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                                    if (i4 != 0) {
                                        sharedPreferences3 = hVar3;
                                    } else {
                                        sharedPreferences3 = sharedPreferences;
                                    }
                                } else if (i4 != 0) {
                                    sharedPreferences3 = hVar3;
                                } else {
                                    sharedPreferences3 = sharedPreferences;
                                }
                                string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                                    jSONObject = new JSONObject(string);
                                } else {
                                    jSONObject = new JSONObject();
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                                    com.onetrust.otpublishers.headless.Internal.Helper.s0.c(jSONArray, jSONObject.getJSONArray("Groups"));
                                }
                                str6 = "GeneralVendors";
                                OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                            }
                            i2 = i;
                            com.onetrust.otpublishers.headless.UI.adapter.p pVar4 = new com.onetrust.otpublishers.headless.UI.adapter.p(jSONArray, this.l, this.m, this.n, this, this.q);
                            this.e = pVar4;
                            this.b.setAdapter(pVar4);
                            aVar = this.m;
                            if (aVar != null) {
                                this.f.setBackgroundColor(Color.parseColor(aVar.a));
                                this.h.setBackgroundColor(Color.parseColor(this.m.a));
                                androidx.core.view.r0.o0(this.r, true);
                                cVar = this.m.q;
                                str2 = cVar.c;
                                if (!com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                                    this.a.getDrawable().setTint(Color.parseColor(str2));
                                    this.a.setBackgroundColor(i2);
                                }
                                textView = this.r;
                                textView.setText(cVar.e);
                                nVar = cVar.a;
                                OTConfiguration oTConfiguration7 = this.n;
                                str3 = nVar.d;
                                if (com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
                                    iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                                        textView.setTypeface(Typeface.create(nVar.a, iA));
                                    } else {
                                        com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
                                    }
                                } else {
                                    iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                                        textView.setTypeface(Typeface.create(nVar.a, iA));
                                    } else {
                                        com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
                                    }
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
                                    textView.setTextSize(Float.parseFloat(nVar.b));
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
                                    textView.setTextColor(Color.parseColor(cVar.c));
                                }
                                com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
                                this.r.setText(this.m.p);
                                this.a.setContentDescription(cVar.e);
                                aVar2 = this.m;
                                hVar = aVar2.w;
                                if (!com.onetrust.otpublishers.headless.Internal.d.v(aVar2.b)) {
                                    this.o.setBackgroundColor(Color.parseColor(this.m.b));
                                }
                                button = this.c;
                                button.setText(hVar.e());
                                nVar2 = hVar.a;
                                OTConfiguration oTConfiguration8 = this.n;
                                str4 = nVar2.d;
                                if (com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                                    style = nVar2.c;
                                    if (style == -1) {
                                        style = typeface.getStyle();
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(nVar2.a)) {
                                        button.setTypeface(Typeface.create(nVar2.a, style));
                                    } else {
                                        button.setTypeface(Typeface.create(button.getTypeface(), style));
                                    }
                                } else {
                                    style = nVar2.c;
                                    if (style == -1) {
                                        style = typeface.getStyle();
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.d.v(nVar2.a)) {
                                        button.setTypeface(Typeface.create(nVar2.a, style));
                                    } else {
                                        button.setTypeface(Typeface.create(button.getTypeface(), style));
                                    }
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar2.b)) {
                                    button.setTextSize(Float.parseFloat(nVar2.b));
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.f())) {
                                    button.setTextColor(Color.parseColor(hVar.f()));
                                }
                                com.onetrust.otpublishers.headless.UI.Helper.m.k(this.g, button, hVar, hVar.b, hVar.d);
                            }
                            return viewInflate;
                        }
                        r20 = aVar5;
                        str7 = str7;
                        str = "activeprofileId = ";
                        JSONObject legacyPreferenceCenterData = r5.getLegacyPreferenceCenterData();
                        com.onetrust.otpublishers.headless.UI.UIProperty.e eVar8 = new com.onetrust.otpublishers.headless.UI.UIProperty.e(context3);
                        com.onetrust.otpublishers.headless.UI.UIProperty.t tVar = new com.onetrust.otpublishers.headless.UI.UIProperty.t(context3);
                        Intrinsics.checkNotNullParameter(context3, "context");
                        aVarA = com.onetrust.otpublishers.headless.UI.UIProperty.k.a(eVar8.l(), tVar.i(iA2));
                        r5 = legacyPreferenceCenterData;
                        String str8 = aVarA.a;
                        String strOptString = r5.optString("PcBackgroundColor");
                        if (!com.onetrust.otpublishers.headless.Internal.d.v(str8)) {
                            strOptString = str8;
                        } else if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                            strOptString = iA2 == 11 ? "#2F2F2F" : "#FFFFFF";
                        }
                        aVarA.a = strOptString;
                        String str9 = aVarA.h;
                        String strOptString2 = r5.optString("PcButtonColor");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(str9)) {
                            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                                str9 = iA2 == 11 ? "#80BE5A" : "#6CC04A";
                            } else {
                                str9 = strOptString2;
                            }
                        }
                        aVarA.h = str9;
                        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = aVarA.t;
                        String str10 = cVar2.c;
                        String strOptString3 = r5.optString("PcTextColor");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(str10)) {
                            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                                str10 = iA2 == 11 ? "#FFFFFF" : "#696969";
                            } else {
                                str10 = strOptString3;
                            }
                        }
                        cVar2.c = str10;
                        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar4 = aVarA.w;
                        if (com.onetrust.otpublishers.headless.Internal.d.v(hVar4.e())) {
                            hVar4.g = r5.optString("PCenterApplyFiltersText");
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.v(hVar4.f())) {
                            hVar4.g = r5.optString("PcButtonTextColor");
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.v(hVar4.b)) {
                            hVar4.g = r5.optString("PcButtonColor");
                        }
                        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = aVarA.q;
                        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar3.e)) {
                            cVar3.e = r5.optString("PCenterCancelFiltersText");
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar3.c)) {
                            cVar3.e = r5.optString("PcTextColor");
                        }
                        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar4 = aVarA.t;
                        r2 = aVarA;
                        r4 = r5;
                        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar4.c)) {
                            cVar4.e = r5.optString("PcTextColor");
                            r2 = aVarA;
                            r4 = r5;
                        }
                    } catch (JSONException e6) {
                        e = e6;
                        r1 = aVarA;
                        r3 = r5;
                        com.onetrust.otpublishers.headless.Internal.Helper.g0.a("failed to initialize SDK list filter data, e: ", e, 6, "VendorListFilter");
                        r2 = r1;
                        r4 = r3;
                    }
                } catch (JSONException e7) {
                    e = e7;
                    r20 = r20;
                }
            } catch (JSONException e8) {
                e = e8;
                r1 = r20;
                r3 = r5;
                com.onetrust.otpublishers.headless.Internal.Helper.g0.a("failed to initialize SDK list filter data, e: ", e, 6, "VendorListFilter");
                r2 = r1;
                r4 = r3;
                RecyclerView recyclerViewFindViewById5 = viewInflate.findViewById(mi0.d.filter_list);
                this.b = recyclerViewFindViewById5;
                recyclerViewFindViewById5.setHasFixedSize(true);
                this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                this.a = (ImageButton) viewInflate.findViewById(mi0.d.ot_cancel_filter);
                this.h = (RelativeLayout) viewInflate.findViewById(mi0.d.footer_layout);
                this.c = (Button) viewInflate.findViewById(mi0.d.btn_apply_filter);
                this.h = (RelativeLayout) viewInflate.findViewById(mi0.d.footer_layout);
                this.f = (RelativeLayout) viewInflate.findViewById(mi0.d.filter_layout);
                this.o = viewInflate.findViewById(mi0.d.cancel_divider);
                this.r = (TextView) viewInflate.findViewById(mi0.d.ot_filter_title);
                this.c.setOnClickListener(this);
                this.a.setOnClickListener(this);
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("VendorsList", this.g, viewInflate);
                this.m = r2;
                if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
                    i = 0;
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        jSONArrayJ = com.onetrust.otpublishers.headless.UI.Helper.m.j(h0());
                    } else {
                        jSONArrayJ = com.onetrust.otpublishers.headless.UI.Helper.m.j(com.onetrust.otpublishers.headless.Internal.Helper.j.a(r4));
                    }
                    jSONArray = jSONArrayJ;
                } else if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    jSONArray = com.onetrust.otpublishers.headless.Internal.Helper.s0.c(new JSONArray(), h0());
                    i = 0;
                } else {
                    context = this.g;
                    jSONArray = new JSONArray();
                    sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z) {
                        str5 = str;
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            i3 = 0;
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            i3 = 0;
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar3 = null;
                            i4 = 1;
                        } else {
                            i4 = i3;
                            aVar3 = null;
                        }
                    } else {
                        if (z) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string16 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            str5 = str;
                            OTLogger.a("OTCMP", 3, str5 + string16);
                            aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string16);
                            i4 = 1;
                            i3 = 0;
                        } else {
                            str5 = str;
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                i3 = 0;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i3 = 0;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                                i4 = 1;
                            } else {
                                i4 = i3;
                                aVar3 = null;
                            }
                        }
                    }
                    sharedPreferences2 = context.getSharedPreferences(str7, i3);
                    z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z2) {
                        if (z2) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string17 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sbA5 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str5, string17, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            strP2 = dVar2.p(string17);
                            if (strP2 == null) {
                                strP2 = dVar2.o();
                            }
                            i = 0;
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.n0.a(sbA5, strP2, context, 0));
                        } else {
                            i5 = 0;
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                            if (i4 != 0) {
                                sharedPreferences3 = hVar3;
                            } else {
                                sharedPreferences3 = sharedPreferences;
                            }
                        } else if (i4 != 0) {
                            sharedPreferences3 = hVar3;
                        } else {
                            sharedPreferences3 = sharedPreferences;
                        }
                        string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            jSONObject = new JSONObject(string);
                        } else {
                            jSONObject = new JSONObject();
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                            com.onetrust.otpublishers.headless.Internal.Helper.s0.c(jSONArray, jSONObject.getJSONArray("Groups"));
                        }
                        str6 = "GeneralVendors";
                        OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                    } else {
                        sharedPreferences = sharedPreferences;
                        i5 = i3;
                    }
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i5);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i5);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string18 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strP = dVar.p(string18);
                        if (strP == null) {
                            strP = dVar.o();
                        }
                        i = 0;
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.n0.a(sb5, strP, context, 0));
                    } else {
                        i = 0;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (i4 != 0) {
                            sharedPreferences3 = hVar3;
                        } else {
                            sharedPreferences3 = sharedPreferences;
                        }
                    } else if (i4 != 0) {
                        sharedPreferences3 = hVar3;
                    } else {
                        sharedPreferences3 = sharedPreferences;
                    }
                    string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        jSONObject = new JSONObject(string);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                        com.onetrust.otpublishers.headless.Internal.Helper.s0.c(jSONArray, jSONObject.getJSONArray("Groups"));
                    }
                    str6 = "GeneralVendors";
                    OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                }
                i2 = i;
                com.onetrust.otpublishers.headless.UI.adapter.p pVar5 = new com.onetrust.otpublishers.headless.UI.adapter.p(jSONArray, this.l, this.m, this.n, this, this.q);
                this.e = pVar5;
                this.b.setAdapter(pVar5);
                aVar = this.m;
                if (aVar != null) {
                    this.f.setBackgroundColor(Color.parseColor(aVar.a));
                    this.h.setBackgroundColor(Color.parseColor(this.m.a));
                    androidx.core.view.r0.o0(this.r, true);
                    cVar = this.m.q;
                    str2 = cVar.c;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                        this.a.getDrawable().setTint(Color.parseColor(str2));
                        this.a.setBackgroundColor(i2);
                    }
                    textView = this.r;
                    textView.setText(cVar.e);
                    nVar = cVar.a;
                    OTConfiguration oTConfiguration9 = this.n;
                    str3 = nVar.d;
                    if (com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
                        iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                            textView.setTypeface(Typeface.create(nVar.a, iA));
                        } else {
                            com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
                        }
                    } else {
                        iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                            textView.setTypeface(Typeface.create(nVar.a, iA));
                        } else {
                            com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
                        }
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
                        textView.setTextSize(Float.parseFloat(nVar.b));
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
                        textView.setTextColor(Color.parseColor(cVar.c));
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
                    this.r.setText(this.m.p);
                    this.a.setContentDescription(cVar.e);
                    aVar2 = this.m;
                    hVar = aVar2.w;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(aVar2.b)) {
                        this.o.setBackgroundColor(Color.parseColor(this.m.b));
                    }
                    button = this.c;
                    button.setText(hVar.e());
                    nVar2 = hVar.a;
                    OTConfiguration oTConfiguration10 = this.n;
                    str4 = nVar2.d;
                    if (com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                        style = nVar2.c;
                        if (style == -1) {
                            style = typeface.getStyle();
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.v(nVar2.a)) {
                            button.setTypeface(Typeface.create(nVar2.a, style));
                        } else {
                            button.setTypeface(Typeface.create(button.getTypeface(), style));
                        }
                    } else {
                        style = nVar2.c;
                        if (style == -1) {
                            style = typeface.getStyle();
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.v(nVar2.a)) {
                            button.setTypeface(Typeface.create(nVar2.a, style));
                        } else {
                            button.setTypeface(Typeface.create(button.getTypeface(), style));
                        }
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar2.b)) {
                        button.setTextSize(Float.parseFloat(nVar2.b));
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.f())) {
                        button.setTextColor(Color.parseColor(hVar.f()));
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.m.k(this.g, button, hVar, hVar.b, hVar.d);
                }
                return viewInflate;
            }
        } catch (JSONException e9) {
            e = e9;
            str7 = str7;
            str = "activeprofileId = ";
            r3 = 0;
            r1 = aVar5;
        }
        RecyclerView recyclerViewFindViewById6 = viewInflate.findViewById(mi0.d.filter_list);
        this.b = recyclerViewFindViewById6;
        recyclerViewFindViewById6.setHasFixedSize(true);
        this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.a = (ImageButton) viewInflate.findViewById(mi0.d.ot_cancel_filter);
        this.h = (RelativeLayout) viewInflate.findViewById(mi0.d.footer_layout);
        this.c = (Button) viewInflate.findViewById(mi0.d.btn_apply_filter);
        this.h = (RelativeLayout) viewInflate.findViewById(mi0.d.footer_layout);
        this.f = (RelativeLayout) viewInflate.findViewById(mi0.d.filter_layout);
        this.o = viewInflate.findViewById(mi0.d.cancel_divider);
        this.r = (TextView) viewInflate.findViewById(mi0.d.ot_filter_title);
        this.c.setOnClickListener(this);
        this.a.setOnClickListener(this);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("VendorsList", this.g, viewInflate);
        this.m = r2;
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
            i = 0;
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                jSONArrayJ = com.onetrust.otpublishers.headless.UI.Helper.m.j(h0());
            } else {
                jSONArrayJ = com.onetrust.otpublishers.headless.UI.Helper.m.j(com.onetrust.otpublishers.headless.Internal.Helper.j.a(r4));
            }
            jSONArray = jSONArrayJ;
        } else if (com.onetrust.otpublishers.headless.cmp.h.a) {
            jSONArray = com.onetrust.otpublishers.headless.Internal.Helper.s0.c(new JSONArray(), h0());
            i = 0;
        } else {
            context = this.g;
            jSONArray = new JSONArray();
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            z = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z) {
                str5 = str;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    i3 = 0;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i3 = 0;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar3 = null;
                    i4 = 1;
                } else {
                    i4 = i3;
                    aVar3 = null;
                }
            } else {
                if (z) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string19 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    str5 = str;
                    OTLogger.a("OTCMP", 3, str5 + string19);
                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string19);
                    i4 = 1;
                    i3 = 0;
                } else {
                    str5 = str;
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        i3 = 0;
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        i3 = 0;
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar3 = null;
                        i4 = 1;
                    } else {
                        i4 = i3;
                        aVar3 = null;
                    }
                }
            }
            sharedPreferences2 = context.getSharedPreferences(str7, i3);
            z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z2) {
                if (z2) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string110 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sbA6 = com.onetrust.otpublishers.headless.Internal.Helper.u.a(str5, string110, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strP2 = dVar2.p(string110);
                    if (strP2 == null) {
                        strP2 = dVar2.o();
                    }
                    i = 0;
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.n0.a(sbA6, strP2, context, 0));
                } else {
                    i5 = 0;
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (i4 != 0) {
                        sharedPreferences3 = hVar3;
                    } else {
                        sharedPreferences3 = sharedPreferences;
                    }
                } else if (i4 != 0) {
                    sharedPreferences3 = hVar3;
                } else {
                    sharedPreferences3 = sharedPreferences;
                }
                string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    jSONObject = new JSONObject(string);
                } else {
                    jSONObject = new JSONObject();
                }
                if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                    com.onetrust.otpublishers.headless.Internal.Helper.s0.c(jSONArray, jSONObject.getJSONArray("Groups"));
                }
                str6 = "GeneralVendors";
                OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
            } else {
                sharedPreferences = sharedPreferences;
                i5 = i3;
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i5);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i5);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string111 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                strP = dVar.p(string111);
                if (strP == null) {
                    strP = dVar.o();
                }
                i = 0;
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.n0.a(sb6, strP, context, 0));
            } else {
                i = 0;
            }
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                if (i4 != 0) {
                    sharedPreferences3 = hVar3;
                } else {
                    sharedPreferences3 = sharedPreferences;
                }
            } else if (i4 != 0) {
                sharedPreferences3 = hVar3;
            } else {
                sharedPreferences3 = sharedPreferences;
            }
            string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = new JSONObject();
            }
            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                com.onetrust.otpublishers.headless.Internal.Helper.s0.c(jSONArray, jSONObject.getJSONArray("Groups"));
            }
            str6 = "GeneralVendors";
            OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
        }
        i2 = i;
        com.onetrust.otpublishers.headless.UI.adapter.p pVar6 = new com.onetrust.otpublishers.headless.UI.adapter.p(jSONArray, this.l, this.m, this.n, this, this.q);
        this.e = pVar6;
        this.b.setAdapter(pVar6);
        aVar = this.m;
        if (aVar != null) {
            this.f.setBackgroundColor(Color.parseColor(aVar.a));
            this.h.setBackgroundColor(Color.parseColor(this.m.a));
            androidx.core.view.r0.o0(this.r, true);
            cVar = this.m.q;
            str2 = cVar.c;
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                this.a.getDrawable().setTint(Color.parseColor(str2));
                this.a.setBackgroundColor(i2);
            }
            textView = this.r;
            textView.setText(cVar.e);
            nVar = cVar.a;
            OTConfiguration oTConfiguration11 = this.n;
            str3 = nVar.d;
            if (com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
                iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                    textView.setTypeface(Typeface.create(nVar.a, iA));
                } else {
                    com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
                }
            } else {
                iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                    textView.setTypeface(Typeface.create(nVar.a, iA));
                } else {
                    com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
                }
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
                textView.setTextSize(Float.parseFloat(nVar.b));
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
                textView.setTextColor(Color.parseColor(cVar.c));
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
            this.r.setText(this.m.p);
            this.a.setContentDescription(cVar.e);
            aVar2 = this.m;
            hVar = aVar2.w;
            if (!com.onetrust.otpublishers.headless.Internal.d.v(aVar2.b)) {
                this.o.setBackgroundColor(Color.parseColor(this.m.b));
            }
            button = this.c;
            button.setText(hVar.e());
            nVar2 = hVar.a;
            OTConfiguration oTConfiguration12 = this.n;
            str4 = nVar2.d;
            if (com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                style = nVar2.c;
                if (style == -1) {
                    style = typeface.getStyle();
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar2.a)) {
                    button.setTypeface(Typeface.create(nVar2.a, style));
                } else {
                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                }
            } else {
                style = nVar2.c;
                if (style == -1) {
                    style = typeface.getStyle();
                }
                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar2.a)) {
                    button.setTypeface(Typeface.create(nVar2.a, style));
                } else {
                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                }
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar2.b)) {
                button.setTextSize(Float.parseFloat(nVar2.b));
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.f())) {
                button.setTextColor(Color.parseColor(hVar.f()));
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.k(this.g, button, hVar, hVar.b, hVar.d);
        }
        return viewInflate;
    }
}

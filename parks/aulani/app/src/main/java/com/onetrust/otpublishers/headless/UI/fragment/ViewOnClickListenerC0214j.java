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
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0152b;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ViewOnClickListenerC0214j extends BottomSheetDialogFragment implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a {
    public ImageButton a;
    public RecyclerView b;
    public Button c;
    public BottomSheetDialog d;
    public com.onetrust.otpublishers.headless.UI.adapter.e e;
    public RelativeLayout f;
    public Context g;
    public RelativeLayout h;
    public OTPublishersHeadlessSDK i;
    public a j;
    public Map<String, String> k;
    public Map<String, String> l;
    public com.onetrust.otpublishers.headless.UI.UIProperty.A m;
    public OTConfiguration n;
    public View o;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.d p;
    public String q;
    public TextView r;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.j$a */
    public interface a {
        void a(Map<String, String> map);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0066  */
    /* JADX WARN: Code duplicated, block: B:12:0x006a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0070  */
    /* JADX WARN: Code duplicated, block: B:16:0x0081  */
    /* JADX WARN: Code duplicated, block: B:17:0x008d  */
    public final JSONArray a() {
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
        boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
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

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id != R.id.btn_apply_filter) {
            if (id == R.id.ot_cancel_filter) {
                this.l = this.k;
                dismiss();
                return;
            }
            return;
        }
        a aVar = this.j;
        com.onetrust.otpublishers.headless.UI.adapter.e eVar = this.e;
        OTLogger.a("OneTrust", 4, "Purposes to pass on apply filters : " + eVar.e);
        aVar.a(eVar.e);
        dismiss();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d dVar = this.p;
        Context context = this.g;
        BottomSheetDialog bottomSheetDialog = this.d;
        dVar.getClass();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(context, bottomSheetDialog);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        if (this.i == null) {
            dismiss();
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.j$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x02db  */
    /* JADX WARN: Code duplicated, block: B:117:0x02df  */
    /* JADX WARN: Code duplicated, block: B:118:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:120:0x0302 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0304  */
    /* JADX WARN: Code duplicated, block: B:122:0x030a  */
    /* JADX WARN: Code duplicated, block: B:125:0x031b  */
    /* JADX WARN: Code duplicated, block: B:126:0x033d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0343  */
    /* JADX WARN: Code duplicated, block: B:129:0x034a  */
    /* JADX WARN: Code duplicated, block: B:132:0x035c  */
    /* JADX WARN: Code duplicated, block: B:133:0x036e  */
    /* JADX WARN: Code duplicated, block: B:136:0x037b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x037d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0385  */
    /* JADX WARN: Code duplicated, block: B:141:0x0398  */
    /* JADX WARN: Code duplicated, block: B:144:0x03af  */
    /* JADX WARN: Code duplicated, block: B:146:0x03be  */
    /* JADX WARN: Code duplicated, block: B:147:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:150:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:151:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:154:0x03de  */
    /* JADX WARN: Code duplicated, block: B:157:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:159:0x0404  */
    /* JADX WARN: Code duplicated, block: B:162:0x0409 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x040d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x040f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0412  */
    /* JADX WARN: Code duplicated, block: B:173:0x0434  */
    /* JADX WARN: Code duplicated, block: B:176:0x043f A[Catch: JSONException -> 0x0451, TryCatch #0 {JSONException -> 0x0451, blocks: (B:174:0x0439, B:176:0x043f, B:178:0x0447), top: B:235:0x0439 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x046e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0473  */
    /* JADX WARN: Code duplicated, block: B:186:0x047c  */
    /* JADX WARN: Code duplicated, block: B:190:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:192:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:195:0x04f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:199:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:201:0x050a  */
    /* JADX WARN: Code duplicated, block: B:202:0x0514  */
    /* JADX WARN: Code duplicated, block: B:205:0x051f  */
    /* JADX WARN: Code duplicated, block: B:208:0x0530  */
    /* JADX WARN: Code duplicated, block: B:211:0x055a  */
    /* JADX WARN: Code duplicated, block: B:214:0x057c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x0588  */
    /* JADX WARN: Code duplicated, block: B:220:0x058d  */
    /* JADX WARN: Code duplicated, block: B:225:0x059f  */
    /* JADX WARN: Code duplicated, block: B:226:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:229:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:232:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:241:0x0420 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0105  */
    /* JADX WARN: Code duplicated, block: B:46:0x0112  */
    /* JADX WARN: Code duplicated, block: B:47:0x0118 A[Catch: JSONException -> 0x0248, TRY_LEAVE, TryCatch #5 {JSONException -> 0x0248, blocks: (B:21:0x00ae, B:38:0x00fb, B:44:0x0106, B:47:0x0118, B:25:0x00bf, B:29:0x00c8, B:33:0x00d6, B:35:0x00ea, B:32:0x00d0, B:55:0x0153), top: B:239:0x0068 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.onetrust.otpublishers.headless.UI.UIProperty.A] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v27, types: [com.onetrust.otpublishers.headless.UI.UIProperty.A] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.onetrust.otpublishers.headless.UI.UIProperty.A] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r20v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v45, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v6, types: [org.json.JSONObject] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        ?? r4;
        ?? r1;
        int i;
        JSONArray jSONArrayA;
        JSONArray jSONArray;
        int i2;
        com.onetrust.otpublishers.headless.UI.UIProperty.A a2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c;
        String str2;
        TextView textView;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar;
        String str3;
        int iA;
        com.onetrust.otpublishers.headless.UI.UIProperty.A a3;
        C0202c c0202c;
        Button button;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2;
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
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences sharedPreferences2;
        boolean z2;
        int i5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        SharedPreferences sharedPreferences3;
        String string;
        JSONObject jSONObject;
        String str6;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strD2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z3;
        String string2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        String str7 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
        Context context2 = getContext();
        this.g = context2;
        this.p = new com.onetrust.otpublishers.headless.UI.mobiledatautils.d();
        int i6 = R.layout.fragment_ot_purpose_list;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context2) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context2, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i6, viewGroup, false) : layoutInflater.inflate(i6, viewGroup, false);
        int iA2 = com.onetrust.otpublishers.headless.UI.Helper.n.a(this.g, this.n);
        ?? A = this.m;
        Context context3 = this.g;
        ?? r5 = this.i;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2 = null;
        try {
            ?? r20 = com.onetrust.otpublishers.headless.cmp.g.a;
            try {
                try {
                    try {
                        if (r20 != 0) {
                            r20 = A;
                            try {
                                SharedPreferences sharedPreferences4 = context3.getSharedPreferences(str7, 0);
                                boolean z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z4) {
                                    try {
                                        if (com.onetrust.otpublishers.headless.Internal.b.b((z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                            String string3 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                            str = "activeprofileId = ";
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences4, string3);
                                            hVar = null;
                                        }
                                        z3 = true;
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a && z3) {
                                            sharedPreferences4 = aVar2;
                                        } else if (z3) {
                                            sharedPreferences4 = hVar;
                                        }
                                        string2 = sharedPreferences4.getString("OT_CMP_PC_DATA", "");
                                        if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                            r4 = 0;
                                            r1 = r20;
                                        } else {
                                            JSONObject jSONObject2 = new JSONObject(string2);
                                            com.onetrust.otpublishers.headless.UI.UIProperty.E e = new com.onetrust.otpublishers.headless.UI.UIProperty.E(context3);
                                            new com.onetrust.otpublishers.headless.UI.UIProperty.o(context3);
                                            Intrinsics.checkNotNullParameter(context3, "context");
                                            A = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(e.g(), new com.onetrust.otpublishers.headless.cmp.c(iA2, context3).a(jSONObject2, new JSONObject(), true));
                                            r5 = jSONObject2;
                                            r20 = r20;
                                        }
                                    } catch (JSONException e2) {
                                        e = e2;
                                        str = "activeprofileId = ";
                                        r5 = 0;
                                        A = r20;
                                        C0164n.a("failed to initialize SDK list filter data, e: ", e, 6, "VendorListFilter");
                                        r1 = A;
                                        r4 = r5;
                                        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.filter_list);
                                        this.b = recyclerViewFindViewById;
                                        recyclerViewFindViewById.setHasFixedSize(true);
                                        this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                                        this.a = (ImageButton) viewInflate.findViewById(R.id.ot_cancel_filter);
                                        this.h = (RelativeLayout) viewInflate.findViewById(R.id.footer_layout);
                                        this.c = (Button) viewInflate.findViewById(R.id.btn_apply_filter);
                                        this.h = (RelativeLayout) viewInflate.findViewById(R.id.footer_layout);
                                        this.f = (RelativeLayout) viewInflate.findViewById(R.id.filter_layout);
                                        this.o = viewInflate.findViewById(R.id.cancel_divider);
                                        this.r = (TextView) viewInflate.findViewById(R.id.ot_filter_title);
                                        this.c.setOnClickListener(this);
                                        this.a.setOnClickListener(this);
                                        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("VendorsList", this.g, viewInflate);
                                        this.m = r1;
                                        if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
                                            i = 0;
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                jSONArrayA = com.onetrust.otpublishers.headless.UI.Helper.n.a(a());
                                            } else {
                                                jSONArrayA = com.onetrust.otpublishers.headless.UI.Helper.n.a(com.onetrust.otpublishers.headless.Internal.Helper.I.a((JSONObject) r4));
                                            }
                                            jSONArray = jSONArrayA;
                                        } else if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            jSONArray = com.onetrust.otpublishers.headless.Internal.Helper.y.a(new JSONArray(), a());
                                            i = 0;
                                        } else {
                                            context = this.g;
                                            jSONArray = new JSONArray();
                                            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                            z = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (z) {
                                                if (z) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                    String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    str5 = str;
                                                    OTLogger.a("OTCMP", 3, str5 + string4);
                                                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string4);
                                                    i4 = 1;
                                                    i3 = 0;
                                                } else {
                                                    str5 = str;
                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        i3 = 0;
                                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        i3 = 0;
                                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                    }
                                                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                        aVar = null;
                                                        i4 = 1;
                                                    } else {
                                                        i4 = i3;
                                                        aVar = null;
                                                    }
                                                }
                                            } else {
                                                str5 = str;
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    i3 = 0;
                                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    i3 = 0;
                                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar = null;
                                                    i4 = 1;
                                                } else {
                                                    i4 = i3;
                                                    aVar = null;
                                                }
                                            }
                                            sharedPreferences2 = context.getSharedPreferences(str7, i3);
                                            z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            try {
                                                if (z2) {
                                                    if (z2) {
                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
                                                    } else {
                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
                                                    }
                                                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                        String string5 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                        StringBuilder sbA = C0152b.a(str5, string5, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                        strD2 = dVar2.d(string5);
                                                        if (strD2 == null) {
                                                            strD2 = dVar2.d();
                                                        }
                                                        i = 0;
                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sbA, strD2, context, 0));
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        if (i4 != 0) {
                                                            sharedPreferences3 = hVar2;
                                                        } else {
                                                            sharedPreferences3 = sharedPreferences;
                                                        }
                                                    } else if (i4 != 0) {
                                                        sharedPreferences3 = hVar2;
                                                    } else {
                                                        sharedPreferences3 = sharedPreferences;
                                                    }
                                                    string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                                                        jSONObject = new JSONObject();
                                                    } else {
                                                        try {
                                                            jSONObject = new JSONObject(string);
                                                        } catch (JSONException e3) {
                                                            C0159i.a(e3, new StringBuilder("error while returning culture domain data, err: "), 6, "OneTrust");
                                                            jSONObject = new JSONObject();
                                                        }
                                                    }
                                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                                                        com.onetrust.otpublishers.headless.Internal.Helper.y.a(jSONArray, jSONObject.getJSONArray("Groups"));
                                                    }
                                                    str6 = "GeneralVendors";
                                                    OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                                                } else {
                                                    sharedPreferences = sharedPreferences;
                                                    i5 = i3;
                                                }
                                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                                                    com.onetrust.otpublishers.headless.Internal.Helper.y.a(jSONArray, jSONObject.getJSONArray("Groups"));
                                                }
                                                str6 = "GeneralVendors";
                                            } catch (JSONException e4) {
                                                str6 = "GeneralVendors";
                                                C0164n.a("error while filtering groups : ", e4, 6, str6);
                                            }
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i5);
                                            } else {
                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i5);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                strD = dVar.d(string6);
                                                if (strD == null) {
                                                    strD = dVar.d();
                                                }
                                                i = 0;
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sb, strD, context, 0));
                                            } else {
                                                i = 0;
                                            }
                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                if (i4 != 0) {
                                                    sharedPreferences3 = hVar2;
                                                } else {
                                                    sharedPreferences3 = sharedPreferences;
                                                }
                                            } else if (i4 != 0) {
                                                sharedPreferences3 = hVar2;
                                            } else {
                                                sharedPreferences3 = sharedPreferences;
                                            }
                                            string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                            if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                                                jSONObject = new JSONObject(string);
                                            } else {
                                                jSONObject = new JSONObject();
                                            }
                                            OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                                        }
                                        i2 = i;
                                        com.onetrust.otpublishers.headless.UI.adapter.e eVar6 = new com.onetrust.otpublishers.headless.UI.adapter.e(jSONArray, this.l, this.m, this.n, this, this.q);
                                        this.e = eVar6;
                                        this.b.setAdapter(eVar6);
                                        a2 = this.m;
                                        if (a2 != null) {
                                            this.f.setBackgroundColor(Color.parseColor(a2.a));
                                            this.h.setBackgroundColor(Color.parseColor(this.m.a));
                                            ViewCompat.setAccessibilityHeading(this.r, true);
                                            c = this.m.q;
                                            str2 = c.c;
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                                                this.a.getDrawable().setTint(Color.parseColor(str2));
                                                this.a.setBackgroundColor(i2);
                                            }
                                            textView = this.r;
                                            textView.setText(c.e);
                                            iVar = c.a;
                                            OTConfiguration oTConfiguration = this.n;
                                            str3 = iVar.d;
                                            if (com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                                                iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
                                                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                                                    com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
                                                } else {
                                                    textView.setTypeface(Typeface.create(iVar.a, iA));
                                                }
                                            } else {
                                                iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
                                                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                                                    textView.setTypeface(Typeface.create(iVar.a, iA));
                                                } else {
                                                    com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
                                                }
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
                                                textView.setTextSize(Float.parseFloat(iVar.b));
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                                                textView.setTextColor(Color.parseColor(c.c));
                                            }
                                            com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, c.b);
                                            this.r.setText(this.m.p);
                                            this.a.setContentDescription(c.e);
                                            a3 = this.m;
                                            c0202c = a3.w;
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(a3.b)) {
                                                this.o.setBackgroundColor(Color.parseColor(this.m.b));
                                            }
                                            button = this.c;
                                            button.setText(c0202c.d());
                                            iVar2 = c0202c.a;
                                            OTConfiguration oTConfiguration2 = this.n;
                                            str4 = iVar2.d;
                                            if (com.onetrust.otpublishers.headless.Internal.d.d(str4)) {
                                                style = iVar2.c;
                                                if (style == -1) {
                                                    style = typeface.getStyle();
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar2.a)) {
                                                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                                                } else {
                                                    button.setTypeface(Typeface.create(iVar2.a, style));
                                                }
                                            } else {
                                                style = iVar2.c;
                                                if (style == -1) {
                                                    style = typeface.getStyle();
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar2.a)) {
                                                    button.setTypeface(Typeface.create(iVar2.a, style));
                                                } else {
                                                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                                                }
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar2.b)) {
                                                button.setTextSize(Float.parseFloat(iVar2.b));
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.e())) {
                                                button.setTextColor(Color.parseColor(c0202c.e()));
                                            }
                                            com.onetrust.otpublishers.headless.UI.Helper.n.a(this.g, button, c0202c, c0202c.b, c0202c.d);
                                        }
                                        return viewInflate;
                                    }
                                    RecyclerView recyclerViewFindViewById2 = viewInflate.findViewById(R.id.filter_list);
                                    this.b = recyclerViewFindViewById2;
                                    recyclerViewFindViewById2.setHasFixedSize(true);
                                    this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                                    this.a = (ImageButton) viewInflate.findViewById(R.id.ot_cancel_filter);
                                    this.h = (RelativeLayout) viewInflate.findViewById(R.id.footer_layout);
                                    this.c = (Button) viewInflate.findViewById(R.id.btn_apply_filter);
                                    this.h = (RelativeLayout) viewInflate.findViewById(R.id.footer_layout);
                                    this.f = (RelativeLayout) viewInflate.findViewById(R.id.filter_layout);
                                    this.o = viewInflate.findViewById(R.id.cancel_divider);
                                    this.r = (TextView) viewInflate.findViewById(R.id.ot_filter_title);
                                    this.c.setOnClickListener(this);
                                    this.a.setOnClickListener(this);
                                    com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("VendorsList", this.g, viewInflate);
                                    this.m = r1;
                                    if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
                                        i = 0;
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            jSONArrayA = com.onetrust.otpublishers.headless.UI.Helper.n.a(a());
                                        } else {
                                            jSONArrayA = com.onetrust.otpublishers.headless.UI.Helper.n.a(com.onetrust.otpublishers.headless.Internal.Helper.I.a((JSONObject) r4));
                                        }
                                        jSONArray = jSONArrayA;
                                    } else if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        jSONArray = com.onetrust.otpublishers.headless.Internal.Helper.y.a(new JSONArray(), a());
                                        i = 0;
                                    } else {
                                        context = this.g;
                                        jSONArray = new JSONArray();
                                        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                        z = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z) {
                                            str5 = str;
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                i3 = 0;
                                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                i3 = 0;
                                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar = null;
                                                i4 = 1;
                                            } else {
                                                i4 = i3;
                                                aVar = null;
                                            }
                                        } else {
                                            if (z) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                String string7 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                                str5 = str;
                                                OTLogger.a("OTCMP", 3, str5 + string7);
                                                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string7);
                                                i4 = 1;
                                                i3 = 0;
                                            } else {
                                                str5 = str;
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    i3 = 0;
                                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    i3 = 0;
                                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar = null;
                                                    i4 = 1;
                                                } else {
                                                    i4 = i3;
                                                    aVar = null;
                                                }
                                            }
                                        }
                                        sharedPreferences2 = context.getSharedPreferences(str7, i3);
                                        z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z2) {
                                            if (z2) {
                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
                                            } else {
                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                StringBuilder sbA2 = C0152b.a(str5, string8, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                strD2 = dVar2.d(string8);
                                                if (strD2 == null) {
                                                    strD2 = dVar2.d();
                                                }
                                                i = 0;
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sbA2, strD2, context, 0));
                                            } else {
                                                i5 = 0;
                                            }
                                            if (!com.onetrust.otpublishers.headless.cmp.g.a && i4 != 0) {
                                                sharedPreferences3 = aVar;
                                            } else if (i4 != 0) {
                                                sharedPreferences3 = hVar2;
                                            } else {
                                                sharedPreferences3 = sharedPreferences;
                                            }
                                            string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                            if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                                                jSONObject = new JSONObject(string);
                                            } else {
                                                jSONObject = new JSONObject();
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) && jSONObject.has("Groups")) {
                                                com.onetrust.otpublishers.headless.Internal.Helper.y.a(jSONArray, jSONObject.getJSONArray("Groups"));
                                            }
                                            str6 = "GeneralVendors";
                                            OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                                        } else {
                                            sharedPreferences = sharedPreferences;
                                            i5 = i3;
                                        }
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i5);
                                        } else {
                                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i5);
                                        }
                                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            String string9 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                            strD = dVar.d(string9);
                                            if (strD == null) {
                                                strD = dVar.d();
                                            }
                                            i = 0;
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sb2, strD, context, 0));
                                        } else {
                                            i = 0;
                                        }
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (i4 != 0) {
                                                sharedPreferences3 = hVar2;
                                            } else {
                                                sharedPreferences3 = sharedPreferences;
                                            }
                                        } else if (i4 != 0) {
                                            sharedPreferences3 = hVar2;
                                        } else {
                                            sharedPreferences3 = sharedPreferences;
                                        }
                                        string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                        if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                                            jSONObject = new JSONObject(string);
                                        } else {
                                            jSONObject = new JSONObject();
                                        }
                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                                            com.onetrust.otpublishers.headless.Internal.Helper.y.a(jSONArray, jSONObject.getJSONArray("Groups"));
                                        }
                                        str6 = "GeneralVendors";
                                        OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                                    }
                                    i2 = i;
                                    com.onetrust.otpublishers.headless.UI.adapter.e eVar7 = new com.onetrust.otpublishers.headless.UI.adapter.e(jSONArray, this.l, this.m, this.n, this, this.q);
                                    this.e = eVar7;
                                    this.b.setAdapter(eVar7);
                                    a2 = this.m;
                                    if (a2 != null) {
                                        this.f.setBackgroundColor(Color.parseColor(a2.a));
                                        this.h.setBackgroundColor(Color.parseColor(this.m.a));
                                        ViewCompat.setAccessibilityHeading(this.r, true);
                                        c = this.m.q;
                                        str2 = c.c;
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                                            this.a.getDrawable().setTint(Color.parseColor(str2));
                                            this.a.setBackgroundColor(i2);
                                        }
                                        textView = this.r;
                                        textView.setText(c.e);
                                        iVar = c.a;
                                        OTConfiguration oTConfiguration3 = this.n;
                                        str3 = iVar.d;
                                        if (com.onetrust.otpublishers.headless.Internal.d.d(str3) || oTConfiguration3 == null || (otTypeFaceMap2 = oTConfiguration3.getOtTypeFaceMap(str3)) == null) {
                                            iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
                                            if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                                                textView.setTypeface(Typeface.create(iVar.a, iA));
                                            } else {
                                                com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
                                            }
                                        } else {
                                            textView.setTypeface(otTypeFaceMap2);
                                        }
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
                                            textView.setTextSize(Float.parseFloat(iVar.b));
                                        }
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                                            textView.setTextColor(Color.parseColor(c.c));
                                        }
                                        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, c.b);
                                        this.r.setText(this.m.p);
                                        this.a.setContentDescription(c.e);
                                        a3 = this.m;
                                        c0202c = a3.w;
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(a3.b)) {
                                            this.o.setBackgroundColor(Color.parseColor(this.m.b));
                                        }
                                        button = this.c;
                                        button.setText(c0202c.d());
                                        iVar2 = c0202c.a;
                                        OTConfiguration oTConfiguration4 = this.n;
                                        str4 = iVar2.d;
                                        if (com.onetrust.otpublishers.headless.Internal.d.d(str4) || oTConfiguration4 == null || (otTypeFaceMap = oTConfiguration4.getOtTypeFaceMap(str4)) == null) {
                                            style = iVar2.c;
                                            if (style == -1 && (typeface = button.getTypeface()) != null) {
                                                style = typeface.getStyle();
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.d.d(iVar2.a)) {
                                                button.setTypeface(Typeface.create(iVar2.a, style));
                                            } else {
                                                button.setTypeface(Typeface.create(button.getTypeface(), style));
                                            }
                                        } else {
                                            button.setTypeface(otTypeFaceMap);
                                        }
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar2.b)) {
                                            button.setTextSize(Float.parseFloat(iVar2.b));
                                        }
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.e())) {
                                            button.setTextColor(Color.parseColor(c0202c.e()));
                                        }
                                        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.g, button, c0202c, c0202c.b, c0202c.d);
                                    }
                                    return viewInflate;
                                }
                                str7 = str7;
                                str = "activeprofileId = ";
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    try {
                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                    } catch (JSONException e5) {
                                        e = e5;
                                        r5 = 0;
                                        A = r20;
                                        C0164n.a("failed to initialize SDK list filter data, e: ", e, 6, "VendorListFilter");
                                        r1 = A;
                                        r4 = r5;
                                        RecyclerView recyclerViewFindViewById3 = viewInflate.findViewById(R.id.filter_list);
                                        this.b = recyclerViewFindViewById3;
                                        recyclerViewFindViewById3.setHasFixedSize(true);
                                        this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                                        this.a = (ImageButton) viewInflate.findViewById(R.id.ot_cancel_filter);
                                        this.h = (RelativeLayout) viewInflate.findViewById(R.id.footer_layout);
                                        this.c = (Button) viewInflate.findViewById(R.id.btn_apply_filter);
                                        this.h = (RelativeLayout) viewInflate.findViewById(R.id.footer_layout);
                                        this.f = (RelativeLayout) viewInflate.findViewById(R.id.filter_layout);
                                        this.o = viewInflate.findViewById(R.id.cancel_divider);
                                        this.r = (TextView) viewInflate.findViewById(R.id.ot_filter_title);
                                        this.c.setOnClickListener(this);
                                        this.a.setOnClickListener(this);
                                        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("VendorsList", this.g, viewInflate);
                                        this.m = r1;
                                        if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
                                            i = 0;
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                jSONArrayA = com.onetrust.otpublishers.headless.UI.Helper.n.a(a());
                                            } else {
                                                jSONArrayA = com.onetrust.otpublishers.headless.UI.Helper.n.a(com.onetrust.otpublishers.headless.Internal.Helper.I.a((JSONObject) r4));
                                            }
                                            jSONArray = jSONArrayA;
                                        } else if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            jSONArray = com.onetrust.otpublishers.headless.Internal.Helper.y.a(new JSONArray(), a());
                                            i = 0;
                                        } else {
                                            context = this.g;
                                            jSONArray = new JSONArray();
                                            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                            z = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (z) {
                                                str5 = str;
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    i3 = 0;
                                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    i3 = 0;
                                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                    aVar = null;
                                                    i4 = 1;
                                                } else {
                                                    i4 = i3;
                                                    aVar = null;
                                                }
                                            } else {
                                                if (z) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                    String string10 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    str5 = str;
                                                    OTLogger.a("OTCMP", 3, str5 + string10);
                                                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string10);
                                                    i4 = 1;
                                                    i3 = 0;
                                                } else {
                                                    str5 = str;
                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        i3 = 0;
                                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        i3 = 0;
                                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                    }
                                                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                        aVar = null;
                                                        i4 = 1;
                                                    } else {
                                                        i4 = i3;
                                                        aVar = null;
                                                    }
                                                }
                                            }
                                            sharedPreferences2 = context.getSharedPreferences(str7, i3);
                                            z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (z2) {
                                                if (z2) {
                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
                                                } else {
                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                    String string11 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    StringBuilder sbA3 = C0152b.a(str5, string11, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                    dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                    strD2 = dVar2.d(string11);
                                                    if (strD2 == null) {
                                                        strD2 = dVar2.d();
                                                    }
                                                    i = 0;
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sbA3, strD2, context, 0));
                                                } else {
                                                    i5 = 0;
                                                }
                                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    if (i4 != 0) {
                                                        sharedPreferences3 = hVar2;
                                                    } else {
                                                        sharedPreferences3 = sharedPreferences;
                                                    }
                                                } else if (i4 != 0) {
                                                    sharedPreferences3 = hVar2;
                                                } else {
                                                    sharedPreferences3 = sharedPreferences;
                                                }
                                                string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                                                    jSONObject = new JSONObject(string);
                                                } else {
                                                    jSONObject = new JSONObject();
                                                }
                                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                                                    com.onetrust.otpublishers.headless.Internal.Helper.y.a(jSONArray, jSONObject.getJSONArray("Groups"));
                                                }
                                                str6 = "GeneralVendors";
                                                OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                                            } else {
                                                sharedPreferences = sharedPreferences;
                                                i5 = i3;
                                            }
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i5);
                                            } else {
                                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i5);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                String string12 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                strD = dVar.d(string12);
                                                if (strD == null) {
                                                    strD = dVar.d();
                                                }
                                                i = 0;
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sb3, strD, context, 0));
                                            } else {
                                                i = 0;
                                            }
                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                if (i4 != 0) {
                                                    sharedPreferences3 = hVar2;
                                                } else {
                                                    sharedPreferences3 = sharedPreferences;
                                                }
                                            } else if (i4 != 0) {
                                                sharedPreferences3 = hVar2;
                                            } else {
                                                sharedPreferences3 = sharedPreferences;
                                            }
                                            string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                            if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                                                jSONObject = new JSONObject(string);
                                            } else {
                                                jSONObject = new JSONObject();
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                                                com.onetrust.otpublishers.headless.Internal.Helper.y.a(jSONArray, jSONObject.getJSONArray("Groups"));
                                            }
                                            str6 = "GeneralVendors";
                                            OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                                        }
                                        i2 = i;
                                        com.onetrust.otpublishers.headless.UI.adapter.e eVar8 = new com.onetrust.otpublishers.headless.UI.adapter.e(jSONArray, this.l, this.m, this.n, this, this.q);
                                        this.e = eVar8;
                                        this.b.setAdapter(eVar8);
                                        a2 = this.m;
                                        if (a2 != null) {
                                            this.f.setBackgroundColor(Color.parseColor(a2.a));
                                            this.h.setBackgroundColor(Color.parseColor(this.m.a));
                                            ViewCompat.setAccessibilityHeading(this.r, true);
                                            c = this.m.q;
                                            str2 = c.c;
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                                                this.a.getDrawable().setTint(Color.parseColor(str2));
                                                this.a.setBackgroundColor(i2);
                                            }
                                            textView = this.r;
                                            textView.setText(c.e);
                                            iVar = c.a;
                                            OTConfiguration oTConfiguration5 = this.n;
                                            str3 = iVar.d;
                                            if (com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                                                iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
                                                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                                                    textView.setTypeface(Typeface.create(iVar.a, iA));
                                                } else {
                                                    com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
                                                }
                                            } else {
                                                iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
                                                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                                                    textView.setTypeface(Typeface.create(iVar.a, iA));
                                                } else {
                                                    com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
                                                }
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
                                                textView.setTextSize(Float.parseFloat(iVar.b));
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                                                textView.setTextColor(Color.parseColor(c.c));
                                            }
                                            com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, c.b);
                                            this.r.setText(this.m.p);
                                            this.a.setContentDescription(c.e);
                                            a3 = this.m;
                                            c0202c = a3.w;
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(a3.b)) {
                                                this.o.setBackgroundColor(Color.parseColor(this.m.b));
                                            }
                                            button = this.c;
                                            button.setText(c0202c.d());
                                            iVar2 = c0202c.a;
                                            OTConfiguration oTConfiguration6 = this.n;
                                            str4 = iVar2.d;
                                            if (com.onetrust.otpublishers.headless.Internal.d.d(str4)) {
                                                style = iVar2.c;
                                                if (style == -1) {
                                                    style = typeface.getStyle();
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar2.a)) {
                                                    button.setTypeface(Typeface.create(iVar2.a, style));
                                                } else {
                                                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                                                }
                                            } else {
                                                style = iVar2.c;
                                                if (style == -1) {
                                                    style = typeface.getStyle();
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar2.a)) {
                                                    button.setTypeface(Typeface.create(iVar2.a, style));
                                                } else {
                                                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                                                }
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar2.b)) {
                                                button.setTextSize(Float.parseFloat(iVar2.b));
                                            }
                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.e())) {
                                                button.setTextColor(Color.parseColor(c0202c.e()));
                                            }
                                            com.onetrust.otpublishers.headless.UI.Helper.n.a(this.g, button, c0202c, c0202c.b, c0202c.d);
                                        }
                                        return viewInflate;
                                    }
                                } else {
                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z3 = true;
                                } else {
                                    aVar2 = null;
                                    hVar = null;
                                    z3 = false;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z3) {
                                        sharedPreferences4 = hVar;
                                    }
                                } else if (z3) {
                                    sharedPreferences4 = hVar;
                                }
                                string2 = sharedPreferences4.getString("OT_CMP_PC_DATA", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                                    r4 = 0;
                                    r1 = r20;
                                } else {
                                    JSONObject jSONObject3 = new JSONObject(string2);
                                    com.onetrust.otpublishers.headless.UI.UIProperty.E e6 = new com.onetrust.otpublishers.headless.UI.UIProperty.E(context3);
                                    new com.onetrust.otpublishers.headless.UI.UIProperty.o(context3);
                                    Intrinsics.checkNotNullParameter(context3, "context");
                                    A = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(e6.g(), new com.onetrust.otpublishers.headless.cmp.c(iA2, context3).a(jSONObject3, new JSONObject(), true));
                                    r5 = jSONObject3;
                                    r20 = r20;
                                }
                            } catch (JSONException e7) {
                                e = e7;
                                str7 = str7;
                            }
                            RecyclerView recyclerViewFindViewById4 = viewInflate.findViewById(R.id.filter_list);
                            this.b = recyclerViewFindViewById4;
                            recyclerViewFindViewById4.setHasFixedSize(true);
                            this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                            this.a = (ImageButton) viewInflate.findViewById(R.id.ot_cancel_filter);
                            this.h = (RelativeLayout) viewInflate.findViewById(R.id.footer_layout);
                            this.c = (Button) viewInflate.findViewById(R.id.btn_apply_filter);
                            this.h = (RelativeLayout) viewInflate.findViewById(R.id.footer_layout);
                            this.f = (RelativeLayout) viewInflate.findViewById(R.id.filter_layout);
                            this.o = viewInflate.findViewById(R.id.cancel_divider);
                            this.r = (TextView) viewInflate.findViewById(R.id.ot_filter_title);
                            this.c.setOnClickListener(this);
                            this.a.setOnClickListener(this);
                            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("VendorsList", this.g, viewInflate);
                            this.m = r1;
                            if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
                                i = 0;
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    jSONArrayA = com.onetrust.otpublishers.headless.UI.Helper.n.a(a());
                                } else {
                                    jSONArrayA = com.onetrust.otpublishers.headless.UI.Helper.n.a(com.onetrust.otpublishers.headless.Internal.Helper.I.a((JSONObject) r4));
                                }
                                jSONArray = jSONArrayA;
                            } else if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                jSONArray = com.onetrust.otpublishers.headless.Internal.Helper.y.a(new JSONArray(), a());
                                i = 0;
                            } else {
                                context = this.g;
                                jSONArray = new JSONArray();
                                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                z = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z) {
                                    str5 = str;
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        i3 = 0;
                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        i3 = 0;
                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar = null;
                                        i4 = 1;
                                    } else {
                                        i4 = i3;
                                        aVar = null;
                                    }
                                } else {
                                    if (z) {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string13 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                        str5 = str;
                                        OTLogger.a("OTCMP", 3, str5 + string13);
                                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string13);
                                        i4 = 1;
                                        i3 = 0;
                                    } else {
                                        str5 = str;
                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                            i3 = 0;
                                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            i3 = 0;
                                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar = null;
                                            i4 = 1;
                                        } else {
                                            i4 = i3;
                                            aVar = null;
                                        }
                                    }
                                }
                                sharedPreferences2 = context.getSharedPreferences(str7, i3);
                                z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                                if (z2) {
                                    if (z2) {
                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
                                    } else {
                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string14 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                        StringBuilder sbA4 = C0152b.a(str5, string14, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                        strD2 = dVar2.d(string14);
                                        if (strD2 == null) {
                                            strD2 = dVar2.d();
                                        }
                                        i = 0;
                                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sbA4, strD2, context, 0));
                                    } else {
                                        i5 = 0;
                                    }
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (i4 != 0) {
                                            sharedPreferences3 = hVar2;
                                        } else {
                                            sharedPreferences3 = sharedPreferences;
                                        }
                                    } else if (i4 != 0) {
                                        sharedPreferences3 = hVar2;
                                    } else {
                                        sharedPreferences3 = sharedPreferences;
                                    }
                                    string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                                        jSONObject = new JSONObject(string);
                                    } else {
                                        jSONObject = new JSONObject();
                                    }
                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                                        com.onetrust.otpublishers.headless.Internal.Helper.y.a(jSONArray, jSONObject.getJSONArray("Groups"));
                                    }
                                    str6 = "GeneralVendors";
                                    OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                                } else {
                                    sharedPreferences = sharedPreferences;
                                    i5 = i3;
                                }
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i5);
                                } else {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i5);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string15 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                    strD = dVar.d(string15);
                                    if (strD == null) {
                                        strD = dVar.d();
                                    }
                                    i = 0;
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sb4, strD, context, 0));
                                } else {
                                    i = 0;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (i4 != 0) {
                                        sharedPreferences3 = hVar2;
                                    } else {
                                        sharedPreferences3 = sharedPreferences;
                                    }
                                } else if (i4 != 0) {
                                    sharedPreferences3 = hVar2;
                                } else {
                                    sharedPreferences3 = sharedPreferences;
                                }
                                string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                                    jSONObject = new JSONObject(string);
                                } else {
                                    jSONObject = new JSONObject();
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                                    com.onetrust.otpublishers.headless.Internal.Helper.y.a(jSONArray, jSONObject.getJSONArray("Groups"));
                                }
                                str6 = "GeneralVendors";
                                OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                            }
                            i2 = i;
                            com.onetrust.otpublishers.headless.UI.adapter.e eVar9 = new com.onetrust.otpublishers.headless.UI.adapter.e(jSONArray, this.l, this.m, this.n, this, this.q);
                            this.e = eVar9;
                            this.b.setAdapter(eVar9);
                            a2 = this.m;
                            if (a2 != null) {
                                this.f.setBackgroundColor(Color.parseColor(a2.a));
                                this.h.setBackgroundColor(Color.parseColor(this.m.a));
                                ViewCompat.setAccessibilityHeading(this.r, true);
                                c = this.m.q;
                                str2 = c.c;
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                                    this.a.getDrawable().setTint(Color.parseColor(str2));
                                    this.a.setBackgroundColor(i2);
                                }
                                textView = this.r;
                                textView.setText(c.e);
                                iVar = c.a;
                                OTConfiguration oTConfiguration7 = this.n;
                                str3 = iVar.d;
                                if (com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                                    iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
                                    if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                                        textView.setTypeface(Typeface.create(iVar.a, iA));
                                    } else {
                                        com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
                                    }
                                } else {
                                    iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
                                    if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                                        textView.setTypeface(Typeface.create(iVar.a, iA));
                                    } else {
                                        com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
                                    }
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
                                    textView.setTextSize(Float.parseFloat(iVar.b));
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                                    textView.setTextColor(Color.parseColor(c.c));
                                }
                                com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, c.b);
                                this.r.setText(this.m.p);
                                this.a.setContentDescription(c.e);
                                a3 = this.m;
                                c0202c = a3.w;
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(a3.b)) {
                                    this.o.setBackgroundColor(Color.parseColor(this.m.b));
                                }
                                button = this.c;
                                button.setText(c0202c.d());
                                iVar2 = c0202c.a;
                                OTConfiguration oTConfiguration8 = this.n;
                                str4 = iVar2.d;
                                if (com.onetrust.otpublishers.headless.Internal.d.d(str4)) {
                                    style = iVar2.c;
                                    if (style == -1) {
                                        style = typeface.getStyle();
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.d.d(iVar2.a)) {
                                        button.setTypeface(Typeface.create(iVar2.a, style));
                                    } else {
                                        button.setTypeface(Typeface.create(button.getTypeface(), style));
                                    }
                                } else {
                                    style = iVar2.c;
                                    if (style == -1) {
                                        style = typeface.getStyle();
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.d.d(iVar2.a)) {
                                        button.setTypeface(Typeface.create(iVar2.a, style));
                                    } else {
                                        button.setTypeface(Typeface.create(button.getTypeface(), style));
                                    }
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar2.b)) {
                                    button.setTextSize(Float.parseFloat(iVar2.b));
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.e())) {
                                    button.setTextColor(Color.parseColor(c0202c.e()));
                                }
                                com.onetrust.otpublishers.headless.UI.Helper.n.a(this.g, button, c0202c, c0202c.b, c0202c.d);
                            }
                            return viewInflate;
                        }
                        r20 = A;
                        str7 = str7;
                        str = "activeprofileId = ";
                        JSONObject legacyPreferenceCenterData = r5.getLegacyPreferenceCenterData();
                        com.onetrust.otpublishers.headless.UI.UIProperty.E e8 = new com.onetrust.otpublishers.headless.UI.UIProperty.E(context3);
                        com.onetrust.otpublishers.headless.UI.UIProperty.o oVar = new com.onetrust.otpublishers.headless.UI.UIProperty.o(context3);
                        Intrinsics.checkNotNullParameter(context3, "context");
                        A = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(e8.g(), oVar.b(iA2));
                        r5 = legacyPreferenceCenterData;
                        String str8 = A.a;
                        String strOptString = r5.optString("PcBackgroundColor");
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(str8)) {
                            strOptString = str8;
                        } else if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                            strOptString = iA2 == 11 ? "#2F2F2F" : "#FFFFFF";
                        }
                        A.a = strOptString;
                        String str9 = A.h;
                        String strOptString2 = r5.optString("PcButtonColor");
                        if (com.onetrust.otpublishers.headless.Internal.d.d(str9)) {
                            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                                str9 = iA2 == 11 ? "#80BE5A" : "#6CC04A";
                            } else {
                                str9 = strOptString2;
                            }
                        }
                        A.h = str9;
                        com.onetrust.otpublishers.headless.UI.UIProperty.C c2 = A.t;
                        String str10 = c2.c;
                        String strOptString3 = r5.optString("PcTextColor");
                        if (com.onetrust.otpublishers.headless.Internal.d.d(str10)) {
                            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                                str10 = iA2 == 11 ? "#FFFFFF" : "#696969";
                            } else {
                                str10 = strOptString3;
                            }
                        }
                        c2.c = str10;
                        C0202c c0202c2 = A.w;
                        if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c2.d())) {
                            c0202c2.g = r5.optString("PCenterApplyFiltersText");
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c2.e())) {
                            c0202c2.g = r5.optString("PcButtonTextColor");
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c2.b)) {
                            c0202c2.g = r5.optString("PcButtonColor");
                        }
                        com.onetrust.otpublishers.headless.UI.UIProperty.C c3 = A.q;
                        if (com.onetrust.otpublishers.headless.Internal.d.d(c3.e)) {
                            c3.e = r5.optString("PCenterCancelFiltersText");
                        }
                        if (com.onetrust.otpublishers.headless.Internal.d.d(c3.c)) {
                            c3.e = r5.optString("PcTextColor");
                        }
                        com.onetrust.otpublishers.headless.UI.UIProperty.C c4 = A.t;
                        r1 = A;
                        r4 = r5;
                        if (com.onetrust.otpublishers.headless.Internal.d.d(c4.c)) {
                            c4.e = r5.optString("PcTextColor");
                            r1 = A;
                            r4 = r5;
                        }
                    } catch (JSONException e9) {
                        e = e9;
                        C0164n.a("failed to initialize SDK list filter data, e: ", e, 6, "VendorListFilter");
                        r1 = A;
                        r4 = r5;
                    }
                } catch (JSONException e10) {
                    e = e10;
                    A = r20;
                    C0164n.a("failed to initialize SDK list filter data, e: ", e, 6, "VendorListFilter");
                    r1 = A;
                    r4 = r5;
                    RecyclerView recyclerViewFindViewById5 = viewInflate.findViewById(R.id.filter_list);
                    this.b = recyclerViewFindViewById5;
                    recyclerViewFindViewById5.setHasFixedSize(true);
                    this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                    this.a = (ImageButton) viewInflate.findViewById(R.id.ot_cancel_filter);
                    this.h = (RelativeLayout) viewInflate.findViewById(R.id.footer_layout);
                    this.c = (Button) viewInflate.findViewById(R.id.btn_apply_filter);
                    this.h = (RelativeLayout) viewInflate.findViewById(R.id.footer_layout);
                    this.f = (RelativeLayout) viewInflate.findViewById(R.id.filter_layout);
                    this.o = viewInflate.findViewById(R.id.cancel_divider);
                    this.r = (TextView) viewInflate.findViewById(R.id.ot_filter_title);
                    this.c.setOnClickListener(this);
                    this.a.setOnClickListener(this);
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("VendorsList", this.g, viewInflate);
                    this.m = r1;
                    if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
                        i = 0;
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            jSONArrayA = com.onetrust.otpublishers.headless.UI.Helper.n.a(a());
                        } else {
                            jSONArrayA = com.onetrust.otpublishers.headless.UI.Helper.n.a(com.onetrust.otpublishers.headless.Internal.Helper.I.a((JSONObject) r4));
                        }
                        jSONArray = jSONArrayA;
                    } else if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        jSONArray = com.onetrust.otpublishers.headless.Internal.Helper.y.a(new JSONArray(), a());
                        i = 0;
                    } else {
                        context = this.g;
                        jSONArray = new JSONArray();
                        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z) {
                            str5 = str;
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                i3 = 0;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i3 = 0;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar = null;
                                i4 = 1;
                            } else {
                                i4 = i3;
                                aVar = null;
                            }
                        } else {
                            if (z) {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string16 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                str5 = str;
                                OTLogger.a("OTCMP", 3, str5 + string16);
                                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string16);
                                i4 = 1;
                                i3 = 0;
                            } else {
                                str5 = str;
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    i3 = 0;
                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i3 = 0;
                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar = null;
                                    i4 = 1;
                                } else {
                                    i4 = i3;
                                    aVar = null;
                                }
                            }
                        }
                        sharedPreferences2 = context.getSharedPreferences(str7, i3);
                        z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z2) {
                            if (z2) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string17 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sbA5 = C0152b.a(str5, string17, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                strD2 = dVar2.d(string17);
                                if (strD2 == null) {
                                    strD2 = dVar2.d();
                                }
                                i = 0;
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sbA5, strD2, context, 0));
                            } else {
                                i5 = 0;
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (i4 != 0) {
                                    sharedPreferences3 = hVar2;
                                } else {
                                    sharedPreferences3 = sharedPreferences;
                                }
                            } else if (i4 != 0) {
                                sharedPreferences3 = hVar2;
                            } else {
                                sharedPreferences3 = sharedPreferences;
                            }
                            string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                            if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                                jSONObject = new JSONObject(string);
                            } else {
                                jSONObject = new JSONObject();
                            }
                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                                com.onetrust.otpublishers.headless.Internal.Helper.y.a(jSONArray, jSONObject.getJSONArray("Groups"));
                            }
                            str6 = "GeneralVendors";
                            OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                        } else {
                            sharedPreferences = sharedPreferences;
                            i5 = i3;
                        }
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i5);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i5);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string18 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            strD = dVar.d(string18);
                            if (strD == null) {
                                strD = dVar.d();
                            }
                            i = 0;
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sb5, strD, context, 0));
                        } else {
                            i = 0;
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                            if (i4 != 0) {
                                sharedPreferences3 = hVar2;
                            } else {
                                sharedPreferences3 = sharedPreferences;
                            }
                        } else if (i4 != 0) {
                            sharedPreferences3 = hVar2;
                        } else {
                            sharedPreferences3 = sharedPreferences;
                        }
                        string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                            jSONObject = new JSONObject(string);
                        } else {
                            jSONObject = new JSONObject();
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                            com.onetrust.otpublishers.headless.Internal.Helper.y.a(jSONArray, jSONObject.getJSONArray("Groups"));
                        }
                        str6 = "GeneralVendors";
                        OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
                    }
                    i2 = i;
                    com.onetrust.otpublishers.headless.UI.adapter.e eVar10 = new com.onetrust.otpublishers.headless.UI.adapter.e(jSONArray, this.l, this.m, this.n, this, this.q);
                    this.e = eVar10;
                    this.b.setAdapter(eVar10);
                    a2 = this.m;
                    if (a2 != null) {
                        this.f.setBackgroundColor(Color.parseColor(a2.a));
                        this.h.setBackgroundColor(Color.parseColor(this.m.a));
                        ViewCompat.setAccessibilityHeading(this.r, true);
                        c = this.m.q;
                        str2 = c.c;
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                            this.a.getDrawable().setTint(Color.parseColor(str2));
                            this.a.setBackgroundColor(i2);
                        }
                        textView = this.r;
                        textView.setText(c.e);
                        iVar = c.a;
                        OTConfiguration oTConfiguration9 = this.n;
                        str3 = iVar.d;
                        if (com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                            iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
                            if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                                textView.setTypeface(Typeface.create(iVar.a, iA));
                            } else {
                                com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
                            }
                        } else {
                            iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
                            if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                                textView.setTypeface(Typeface.create(iVar.a, iA));
                            } else {
                                com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
                            }
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
                            textView.setTextSize(Float.parseFloat(iVar.b));
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                            textView.setTextColor(Color.parseColor(c.c));
                        }
                        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, c.b);
                        this.r.setText(this.m.p);
                        this.a.setContentDescription(c.e);
                        a3 = this.m;
                        c0202c = a3.w;
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(a3.b)) {
                            this.o.setBackgroundColor(Color.parseColor(this.m.b));
                        }
                        button = this.c;
                        button.setText(c0202c.d());
                        iVar2 = c0202c.a;
                        OTConfiguration oTConfiguration10 = this.n;
                        str4 = iVar2.d;
                        if (com.onetrust.otpublishers.headless.Internal.d.d(str4)) {
                            style = iVar2.c;
                            if (style == -1) {
                                style = typeface.getStyle();
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.d(iVar2.a)) {
                                button.setTypeface(Typeface.create(iVar2.a, style));
                            } else {
                                button.setTypeface(Typeface.create(button.getTypeface(), style));
                            }
                        } else {
                            style = iVar2.c;
                            if (style == -1) {
                                style = typeface.getStyle();
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.d(iVar2.a)) {
                                button.setTypeface(Typeface.create(iVar2.a, style));
                            } else {
                                button.setTypeface(Typeface.create(button.getTypeface(), style));
                            }
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar2.b)) {
                            button.setTextSize(Float.parseFloat(iVar2.b));
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.e())) {
                            button.setTextColor(Color.parseColor(c0202c.e()));
                        }
                        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.g, button, c0202c, c0202c.b, c0202c.d);
                    }
                    return viewInflate;
                }
            } catch (JSONException e11) {
                e = e11;
            }
        } catch (JSONException e12) {
            e = e12;
            str7 = str7;
            str = "activeprofileId = ";
            r5 = 0;
        }
        RecyclerView recyclerViewFindViewById6 = viewInflate.findViewById(R.id.filter_list);
        this.b = recyclerViewFindViewById6;
        recyclerViewFindViewById6.setHasFixedSize(true);
        this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.a = (ImageButton) viewInflate.findViewById(R.id.ot_cancel_filter);
        this.h = (RelativeLayout) viewInflate.findViewById(R.id.footer_layout);
        this.c = (Button) viewInflate.findViewById(R.id.btn_apply_filter);
        this.h = (RelativeLayout) viewInflate.findViewById(R.id.footer_layout);
        this.f = (RelativeLayout) viewInflate.findViewById(R.id.filter_layout);
        this.o = viewInflate.findViewById(R.id.cancel_divider);
        this.r = (TextView) viewInflate.findViewById(R.id.ot_filter_title);
        this.c.setOnClickListener(this);
        this.a.setOnClickListener(this);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("VendorsList", this.g, viewInflate);
        this.m = r1;
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
            i = 0;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                jSONArrayA = com.onetrust.otpublishers.headless.UI.Helper.n.a(a());
            } else {
                jSONArrayA = com.onetrust.otpublishers.headless.UI.Helper.n.a(com.onetrust.otpublishers.headless.Internal.Helper.I.a((JSONObject) r4));
            }
            jSONArray = jSONArrayA;
        } else if (com.onetrust.otpublishers.headless.cmp.g.a) {
            jSONArray = com.onetrust.otpublishers.headless.Internal.Helper.y.a(new JSONArray(), a());
            i = 0;
        } else {
            context = this.g;
            jSONArray = new JSONArray();
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            z = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z) {
                str5 = str;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    i3 = 0;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i3 = 0;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    i4 = 1;
                } else {
                    i4 = i3;
                    aVar = null;
                }
            } else {
                if (z) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string19 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    str5 = str;
                    OTLogger.a("OTCMP", 3, str5 + string19);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string19);
                    i4 = 1;
                    i3 = 0;
                } else {
                    str5 = str;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        i3 = 0;
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        i3 = 0;
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        i4 = 1;
                    } else {
                        i4 = i3;
                        aVar = null;
                    }
                }
            }
            sharedPreferences2 = context.getSharedPreferences(str7, i3);
            z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z2) {
                if (z2) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i3);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i3);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string110 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sbA6 = C0152b.a(str5, string110, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strD2 = dVar2.d(string110);
                    if (strD2 == null) {
                        strD2 = dVar2.d();
                    }
                    i = 0;
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sbA6, strD2, context, 0));
                } else {
                    i5 = 0;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (i4 != 0) {
                        sharedPreferences3 = hVar2;
                    } else {
                        sharedPreferences3 = sharedPreferences;
                    }
                } else if (i4 != 0) {
                    sharedPreferences3 = hVar2;
                } else {
                    sharedPreferences3 = sharedPreferences;
                }
                string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject = new JSONObject(string);
                } else {
                    jSONObject = new JSONObject();
                }
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                    com.onetrust.otpublishers.headless.Internal.Helper.y.a(jSONArray, jSONObject.getJSONArray("Groups"));
                }
                str6 = "GeneralVendors";
                OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
            } else {
                sharedPreferences = sharedPreferences;
                i5 = i3;
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i5);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i5);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string111 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                strD = dVar.d(string111);
                if (strD == null) {
                    strD = dVar.d();
                }
                i = 0;
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sb6, strD, context, 0));
            } else {
                i = 0;
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (i4 != 0) {
                    sharedPreferences3 = hVar2;
                } else {
                    sharedPreferences3 = sharedPreferences;
                }
            } else if (i4 != 0) {
                sharedPreferences3 = hVar2;
            } else {
                sharedPreferences3 = sharedPreferences;
            }
            string = sharedPreferences3.getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = new JSONObject();
            }
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                com.onetrust.otpublishers.headless.Internal.Helper.y.a(jSONArray, jSONObject.getJSONArray("Groups"));
            }
            str6 = "GeneralVendors";
            OTLogger.a(str6, 4, "General Vendor Linked Groups on Filter: " + jSONArray);
        }
        i2 = i;
        com.onetrust.otpublishers.headless.UI.adapter.e eVar11 = new com.onetrust.otpublishers.headless.UI.adapter.e(jSONArray, this.l, this.m, this.n, this, this.q);
        this.e = eVar11;
        this.b.setAdapter(eVar11);
        a2 = this.m;
        if (a2 != null) {
            this.f.setBackgroundColor(Color.parseColor(a2.a));
            this.h.setBackgroundColor(Color.parseColor(this.m.a));
            ViewCompat.setAccessibilityHeading(this.r, true);
            c = this.m.q;
            str2 = c.c;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                this.a.getDrawable().setTint(Color.parseColor(str2));
                this.a.setBackgroundColor(i2);
            }
            textView = this.r;
            textView.setText(c.e);
            iVar = c.a;
            OTConfiguration oTConfiguration11 = this.n;
            str3 = iVar.d;
            if (com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                    textView.setTypeface(Typeface.create(iVar.a, iA));
                } else {
                    com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
                }
            } else {
                iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                    textView.setTypeface(Typeface.create(iVar.a, iA));
                } else {
                    com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
                }
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
                textView.setTextSize(Float.parseFloat(iVar.b));
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                textView.setTextColor(Color.parseColor(c.c));
            }
            com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, c.b);
            this.r.setText(this.m.p);
            this.a.setContentDescription(c.e);
            a3 = this.m;
            c0202c = a3.w;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(a3.b)) {
                this.o.setBackgroundColor(Color.parseColor(this.m.b));
            }
            button = this.c;
            button.setText(c0202c.d());
            iVar2 = c0202c.a;
            OTConfiguration oTConfiguration12 = this.n;
            str4 = iVar2.d;
            if (com.onetrust.otpublishers.headless.Internal.d.d(str4)) {
                style = iVar2.c;
                if (style == -1) {
                    style = typeface.getStyle();
                }
                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar2.a)) {
                    button.setTypeface(Typeface.create(iVar2.a, style));
                } else {
                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                }
            } else {
                style = iVar2.c;
                if (style == -1) {
                    style = typeface.getStyle();
                }
                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar2.a)) {
                    button.setTypeface(Typeface.create(iVar2.a, style));
                } else {
                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                }
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar2.b)) {
                button.setTextSize(Float.parseFloat(iVar2.b));
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.e())) {
                button.setTextColor(Color.parseColor(c0202c.e()));
            }
            com.onetrust.otpublishers.headless.UI.Helper.n.a(this.g, button, c0202c, c0202c.b, c0202c.d);
        }
        return viewInflate;
    }

    public final /* synthetic */ void a(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        this.d = bottomSheetDialog;
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d dVar = this.p;
        Context context = this.g;
        dVar.getClass();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(context, bottomSheetDialog);
        this.d.setCancelable(false);
        this.d.setCanceledOnTouchOutside(false);
        this.d.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.j$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(i, keyEvent)) {
            return false;
        }
        this.l = this.k;
        dismiss();
        return false;
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            a aVar = this.j;
            com.onetrust.otpublishers.headless.UI.adapter.e eVar = this.e;
            OTLogger.a("OneTrust", 4, "Purposes to pass on apply filters : " + eVar.e);
            aVar.a(eVar.e);
            dismiss();
        }
    }
}

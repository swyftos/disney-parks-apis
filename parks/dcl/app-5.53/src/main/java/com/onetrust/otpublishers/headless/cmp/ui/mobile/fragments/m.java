package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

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
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import java.util.Map;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class m extends BottomSheetDialogFragment implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a {
    public ImageButton a;
    public RecyclerView b;
    public Button c;
    public BottomSheetDialog d;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.h e;
    public RelativeLayout f;
    public Context g;
    public RelativeLayout h;
    public OTPublishersHeadlessSDK i;
    public a j;
    public Map<String, String> k;
    public Map<String, String> l;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A m;
    public OTConfiguration n;
    public View o;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c p;
    public String q;
    public TextView r;

    public interface a {
        void a(Map<String, String> map);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006d  */
    /* JADX WARN: Code duplicated, block: B:12:0x0071  */
    /* JADX WARN: Code duplicated, block: B:13:0x0077  */
    /* JADX WARN: Code duplicated, block: B:16:0x0088  */
    /* JADX WARN: Code duplicated, block: B:17:0x0094  */
    public final JSONArray a() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        Context context = this.g;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                gVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    gVar = null;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                gVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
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
        if (id != R$id.btn_apply_filter) {
            if (id == R$id.ot_cancel_filter) {
                this.l = this.k;
                dismiss();
                return;
            }
            return;
        }
        a aVar = this.j;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.h hVar = this.e;
        OTLogger.a("OneTrust", 4, "Purposes to pass on apply filters : " + hVar.e);
        aVar.a(hVar.e);
        dismiss();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c cVar = this.p;
        Context context = this.g;
        BottomSheetDialog bottomSheetDialog = this.d;
        cVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(context, bottomSheetDialog);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        if (this.i == null) {
            dismiss();
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.m$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0286  */
    /* JADX WARN: Code duplicated, block: B:106:0x0296 A[Catch: JSONException -> 0x02b9, TryCatch #3 {JSONException -> 0x02b9, blocks: (B:104:0x0290, B:106:0x0296, B:110:0x02ab, B:112:0x02b5, B:115:0x02bb, B:118:0x02c8, B:120:0x02ce, B:124:0x02df, B:126:0x02e9), top: B:184:0x0290 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:109:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:112:0x02b5 A[Catch: JSONException -> 0x02b9, TryCatch #3 {JSONException -> 0x02b9, blocks: (B:104:0x0290, B:106:0x0296, B:110:0x02ab, B:112:0x02b5, B:115:0x02bb, B:118:0x02c8, B:120:0x02ce, B:124:0x02df, B:126:0x02e9), top: B:184:0x0290 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:120:0x02ce A[Catch: JSONException -> 0x02b9, TryCatch #3 {JSONException -> 0x02b9, blocks: (B:104:0x0290, B:106:0x0296, B:110:0x02ab, B:112:0x02b5, B:115:0x02bb, B:118:0x02c8, B:120:0x02ce, B:124:0x02df, B:126:0x02e9), top: B:184:0x0290 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:123:0x02de  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e9 A[Catch: JSONException -> 0x02b9, TRY_LEAVE, TryCatch #3 {JSONException -> 0x02b9, blocks: (B:104:0x0290, B:106:0x0296, B:110:0x02ab, B:112:0x02b5, B:115:0x02bb, B:118:0x02c8, B:120:0x02ce, B:124:0x02df, B:126:0x02e9), top: B:184:0x0290 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x030b  */
    /* JADX WARN: Code duplicated, block: B:133:0x032b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0355  */
    /* JADX WARN: Code duplicated, block: B:138:0x037b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:142:0x0387  */
    /* JADX WARN: Code duplicated, block: B:144:0x0395  */
    /* JADX WARN: Code duplicated, block: B:145:0x039f  */
    /* JADX WARN: Code duplicated, block: B:148:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:151:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:154:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:157:0x040d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x0419  */
    /* JADX WARN: Code duplicated, block: B:163:0x041e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0430  */
    /* JADX WARN: Code duplicated, block: B:169:0x043a  */
    /* JADX WARN: Code duplicated, block: B:172:0x044d  */
    /* JADX WARN: Code duplicated, block: B:175:0x045e  */
    /* JADX WARN: Code duplicated, block: B:191:0x02ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x02ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0101  */
    /* JADX WARN: Code duplicated, block: B:47:0x010f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0113 A[Catch: JSONException -> 0x0073, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0073, blocks: (B:15:0x006f, B:22:0x0087, B:24:0x009b, B:39:0x00f7, B:45:0x0103, B:48:0x0113, B:27:0x00be, B:31:0x00c5, B:35:0x00d1, B:37:0x00e5, B:34:0x00cb, B:21:0x007d), top: B:178:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x013b A[Catch: JSONException -> 0x019d, TRY_ENTER, TryCatch #4 {JSONException -> 0x019d, blocks: (B:49:0x0126, B:53:0x013b, B:59:0x0148, B:68:0x0168, B:77:0x0188, B:79:0x0194, B:82:0x019f, B:84:0x01a7, B:85:0x01af, B:87:0x01b7, B:88:0x01bd, B:90:0x01c7, B:91:0x01cf, B:93:0x01d7, B:94:0x01dd, B:96:0x01e7, B:71:0x017c, B:62:0x015b), top: B:186:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0141  */
    /* JADX WARN: Code duplicated, block: B:56:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0145  */
    /* JADX WARN: Code duplicated, block: B:58:0x0147  */
    /* JADX WARN: Code duplicated, block: B:61:0x015a  */
    /* JADX WARN: Code duplicated, block: B:62:0x015b A[Catch: JSONException -> 0x019d, TryCatch #4 {JSONException -> 0x019d, blocks: (B:49:0x0126, B:53:0x013b, B:59:0x0148, B:68:0x0168, B:77:0x0188, B:79:0x0194, B:82:0x019f, B:84:0x01a7, B:85:0x01af, B:87:0x01b7, B:88:0x01bd, B:90:0x01c7, B:91:0x01cf, B:93:0x01d7, B:94:0x01dd, B:96:0x01e7, B:71:0x017c, B:62:0x015b), top: B:186:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0161  */
    /* JADX WARN: Code duplicated, block: B:65:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0165  */
    /* JADX WARN: Code duplicated, block: B:67:0x0167  */
    /* JADX WARN: Code duplicated, block: B:70:0x017a  */
    /* JADX WARN: Code duplicated, block: B:71:0x017c A[Catch: JSONException -> 0x019d, TryCatch #4 {JSONException -> 0x019d, blocks: (B:49:0x0126, B:53:0x013b, B:59:0x0148, B:68:0x0168, B:77:0x0188, B:79:0x0194, B:82:0x019f, B:84:0x01a7, B:85:0x01af, B:87:0x01b7, B:88:0x01bd, B:90:0x01c7, B:91:0x01cf, B:93:0x01d7, B:94:0x01dd, B:96:0x01e7, B:71:0x017c, B:62:0x015b), top: B:186:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0182  */
    /* JADX WARN: Code duplicated, block: B:74:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0186  */
    /* JADX WARN: Code duplicated, block: B:76:0x0187  */
    /* JADX WARN: Code duplicated, block: B:79:0x0194 A[Catch: JSONException -> 0x019d, TryCatch #4 {JSONException -> 0x019d, blocks: (B:49:0x0126, B:53:0x013b, B:59:0x0148, B:68:0x0168, B:77:0x0188, B:79:0x0194, B:82:0x019f, B:84:0x01a7, B:85:0x01af, B:87:0x01b7, B:88:0x01bd, B:90:0x01c7, B:91:0x01cf, B:93:0x01d7, B:94:0x01dd, B:96:0x01e7, B:71:0x017c, B:62:0x015b), top: B:186:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01a7 A[Catch: JSONException -> 0x019d, TryCatch #4 {JSONException -> 0x019d, blocks: (B:49:0x0126, B:53:0x013b, B:59:0x0148, B:68:0x0168, B:77:0x0188, B:79:0x0194, B:82:0x019f, B:84:0x01a7, B:85:0x01af, B:87:0x01b7, B:88:0x01bd, B:90:0x01c7, B:91:0x01cf, B:93:0x01d7, B:94:0x01dd, B:96:0x01e7, B:71:0x017c, B:62:0x015b), top: B:186:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b7 A[Catch: JSONException -> 0x019d, TryCatch #4 {JSONException -> 0x019d, blocks: (B:49:0x0126, B:53:0x013b, B:59:0x0148, B:68:0x0168, B:77:0x0188, B:79:0x0194, B:82:0x019f, B:84:0x01a7, B:85:0x01af, B:87:0x01b7, B:88:0x01bd, B:90:0x01c7, B:91:0x01cf, B:93:0x01d7, B:94:0x01dd, B:96:0x01e7, B:71:0x017c, B:62:0x015b), top: B:186:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01c7 A[Catch: JSONException -> 0x019d, TryCatch #4 {JSONException -> 0x019d, blocks: (B:49:0x0126, B:53:0x013b, B:59:0x0148, B:68:0x0168, B:77:0x0188, B:79:0x0194, B:82:0x019f, B:84:0x01a7, B:85:0x01af, B:87:0x01b7, B:88:0x01bd, B:90:0x01c7, B:91:0x01cf, B:93:0x01d7, B:94:0x01dd, B:96:0x01e7, B:71:0x017c, B:62:0x015b), top: B:186:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01d7 A[Catch: JSONException -> 0x019d, TryCatch #4 {JSONException -> 0x019d, blocks: (B:49:0x0126, B:53:0x013b, B:59:0x0148, B:68:0x0168, B:77:0x0188, B:79:0x0194, B:82:0x019f, B:84:0x01a7, B:85:0x01af, B:87:0x01b7, B:88:0x01bd, B:90:0x01c7, B:91:0x01cf, B:93:0x01d7, B:94:0x01dd, B:96:0x01e7, B:71:0x017c, B:62:0x015b), top: B:186:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01e7 A[Catch: JSONException -> 0x019d, TRY_LEAVE, TryCatch #4 {JSONException -> 0x019d, blocks: (B:49:0x0126, B:53:0x013b, B:59:0x0148, B:68:0x0168, B:77:0x0188, B:79:0x0194, B:82:0x019f, B:84:0x01a7, B:85:0x01af, B:87:0x01b7, B:88:0x01bd, B:90:0x01c7, B:91:0x01cf, B:93:0x01d7, B:94:0x01dd, B:96:0x01e7, B:71:0x017c, B:62:0x015b), top: B:186:0x0126 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v19 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v20 */
    /* JADX WARN: Type inference failed for: r18v21 */
    /* JADX WARN: Type inference failed for: r18v22 */
    /* JADX WARN: Type inference failed for: r18v23 */
    /* JADX WARN: Type inference failed for: r18v24 */
    /* JADX WARN: Type inference failed for: r18v25 */
    /* JADX WARN: Type inference failed for: r18v26 */
    /* JADX WARN: Type inference failed for: r18v27 */
    /* JADX WARN: Type inference failed for: r18v29 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v30 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ?? r18;
        ?? r19;
        JSONArray jSONArrayA;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        String str;
        TextView textView;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar;
        String str2;
        int iA;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a3;
        C0150c c0150c;
        Button button;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar2;
        String str3;
        int style;
        Typeface typeface;
        Typeface otTypeFaceMap;
        Typeface otTypeFaceMap2;
        JSONArray jSONArrayA2;
        int i;
        ?? r110;
        JSONObject jSONObject;
        ?? r7;
        String str4;
        String str5;
        JSONArray jSONArrayOptJSONArray;
        int i2;
        JSONObject jSONObject2;
        String str6;
        Object obj;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        String string;
        JSONObject jSONObject3;
        String str7;
        String strOptString;
        String str8;
        String str9;
        String strOptString2;
        String str10;
        String strOptString3;
        C0150c c0150c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3;
        Object obj2;
        Object obj3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        String str11 = "generalVendorsIds";
        Context context = getContext();
        this.g = context;
        this.p = new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c();
        int i3 = R$layout.fragment_ot_purpose_list;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.c(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i3, viewGroup, false) : layoutInflater.inflate(i3, viewGroup, false);
        int iA2 = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(this.g, this.n);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a4 = this.m;
        Context context2 = this.g;
        try {
            SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
            ?? r111 = com.onetrust.otpublishers.headless.cmp.h.a;
            try {
                if (r111 != 0) {
                    if (r111 != 0) {
                        Object obj4 = "cmpKeyName";
                        try {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            obj3 = obj4;
                        } catch (JSONException e) {
                            e = e;
                            str11 = "generalVendorsIds";
                            r111 = obj4;
                            a4 = a4;
                            r18 = r111;
                            OTLogger.a("VendorListFilter", 6, "failed to initialize SDK list filter data, e: " + e);
                            r19 = r18;
                            RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R$id.filter_list);
                            this.b = recyclerViewFindViewById;
                            recyclerViewFindViewById.setHasFixedSize(true);
                            this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                            this.a = (ImageButton) viewInflate.findViewById(R$id.ot_cancel_filter);
                            this.h = (RelativeLayout) viewInflate.findViewById(R$id.footer_layout);
                            this.c = (Button) viewInflate.findViewById(R$id.btn_apply_filter);
                            this.h = (RelativeLayout) viewInflate.findViewById(R$id.footer_layout);
                            this.f = (RelativeLayout) viewInflate.findViewById(R$id.filter_layout);
                            this.o = viewInflate.findViewById(R$id.cancel_divider);
                            this.r = (TextView) viewInflate.findViewById(R$id.ot_filter_title);
                            this.c.setOnClickListener(this);
                            this.a.setOnClickListener(this);
                            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a("VendorsList", this.g, viewInflate);
                            this.m = a4;
                            if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
                                jSONArrayA = new JSONArray();
                                jSONArrayA2 = a();
                                i = 0;
                                r110 = r19;
                                while (i < jSONArrayA2.length()) {
                                    try {
                                        jSONObject = jSONArrayA2.getJSONObject(i);
                                        Intrinsics.checkNotNullParameter("GeneralVendorsIds", "nonCMPKeyName");
                                        r7 = r110;
                                        str4 = str11;
                                        Intrinsics.checkNotNullParameter(str4, (String) r7);
                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                            str5 = str4;
                                        } else {
                                            str5 = "GeneralVendorsIds";
                                        }
                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray(str5))) {
                                            jSONArrayA.put(jSONObject);
                                        }
                                        jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                                            for (i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                                jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                                                Intrinsics.checkNotNullParameter("GeneralVendorsIds", "nonCMPKeyName");
                                                Intrinsics.checkNotNullParameter(str4, (String) r7);
                                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                                    str6 = str4;
                                                } else {
                                                    str6 = "GeneralVendorsIds";
                                                }
                                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.optJSONArray(str6))) {
                                                    jSONArrayA.put(jSONObject2);
                                                }
                                            }
                                        }
                                        i++;
                                        r110 = r7;
                                        str11 = str4;
                                    } catch (JSONException e2) {
                                        OTLogger.a("GeneralVendors", 6, "error while filtering groups: " + e2);
                                    }
                                }
                            } else {
                                jSONArrayA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(a());
                            }
                            com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.h hVar = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.h(jSONArrayA, this.l, this.m, this.n, this, this.q);
                            this.e = hVar;
                            this.b.setAdapter(hVar);
                            a2 = this.m;
                            if (a2 != null) {
                                this.f.setBackgroundColor(Color.parseColor(a2.a));
                                this.h.setBackgroundColor(Color.parseColor(this.m.a));
                                ViewCompat.setAccessibilityHeading(this.r, true);
                                c = this.m.r;
                                str = c.c;
                                if (!com.onetrust.otpublishers.headless.Internal.d.a(str)) {
                                    this.a.getDrawable().setTint(Color.parseColor(str));
                                    this.a.setBackgroundColor(0);
                                }
                                textView = this.r;
                                textView.setText(c.e);
                                iVar = c.a;
                                OTConfiguration oTConfiguration = this.n;
                                str2 = iVar.d;
                                if (com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
                                    iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
                                    if (com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
                                        textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
                                    } else {
                                        textView.setTypeface(Typeface.create(iVar.a, iA));
                                    }
                                } else {
                                    iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
                                    if (com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
                                        textView.setTypeface(Typeface.create(iVar.a, iA));
                                    } else {
                                        textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
                                    }
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar.b)) {
                                    textView.setTextSize(Float.parseFloat(iVar.b));
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.a(c.c)) {
                                    textView.setTextColor(Color.parseColor(c.c));
                                }
                                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.b);
                                this.r.setText(this.m.o);
                                this.a.setContentDescription(c.e);
                                a3 = this.m;
                                c0150c = a3.x;
                                if (!com.onetrust.otpublishers.headless.Internal.d.a(a3.b)) {
                                    this.o.setBackgroundColor(Color.parseColor(this.m.b));
                                }
                                button = this.c;
                                button.setText(c0150c.g);
                                iVar2 = c0150c.a;
                                OTConfiguration oTConfiguration2 = this.n;
                                str3 = iVar2.d;
                                if (com.onetrust.otpublishers.headless.Internal.d.a(str3)) {
                                    style = iVar2.c;
                                    if (style == -1) {
                                        style = typeface.getStyle();
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.d.a(iVar2.a)) {
                                        button.setTypeface(Typeface.create(button.getTypeface(), style));
                                    } else {
                                        button.setTypeface(Typeface.create(iVar2.a, style));
                                    }
                                } else {
                                    style = iVar2.c;
                                    if (style == -1) {
                                        style = typeface.getStyle();
                                    }
                                    if (com.onetrust.otpublishers.headless.Internal.d.a(iVar2.a)) {
                                        button.setTypeface(Typeface.create(iVar2.a, style));
                                    } else {
                                        button.setTypeface(Typeface.create(button.getTypeface(), style));
                                    }
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar2.b)) {
                                    button.setTextSize(Float.parseFloat(iVar2.b));
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.c)) {
                                    button.setTextColor(Color.parseColor(c0150c.c));
                                }
                                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(this.g, button, c0150c, c0150c.b, c0150c.d);
                            }
                            return viewInflate;
                        }
                    } else {
                        obj3 = "cmpKeyName";
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    obj = obj3;
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string2);
                        obj2 = obj3;
                    }
                    z = true;
                    r111 = obj2;
                    if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
                        sharedPreferences = aVar;
                    } else if (z) {
                        sharedPreferences = gVar;
                    }
                    string = sharedPreferences.getString("OT_CMP_PC_DATA", "");
                    if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                        a4 = a4;
                        r19 = r111;
                    } else {
                        jSONObject3 = new JSONObject(string);
                        a4 = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.y(context2).a(iA2, jSONObject3, new JSONObject());
                        try {
                            str7 = a4.a;
                            strOptString = jSONObject3.optString("PcBackgroundColor");
                            str8 = "#FFFFFF";
                            if (com.onetrust.otpublishers.headless.Internal.d.a(str7)) {
                                if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
                                    str7 = strOptString;
                                } else if (iA2 == 11) {
                                    str7 = "#2F2F2F";
                                } else {
                                    str7 = "#FFFFFF";
                                }
                            }
                            a4.a = str7;
                            str9 = a4.h;
                            strOptString2 = jSONObject3.optString("PcButtonColor");
                            if (com.onetrust.otpublishers.headless.Internal.d.a(str9)) {
                                if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString2)) {
                                    str9 = strOptString2;
                                } else if (iA2 == 11) {
                                    str9 = "#80BE5A";
                                } else {
                                    str9 = "#6CC04A";
                                }
                            }
                            a4.h = str9;
                            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c4 = a4.u;
                            str10 = c4.c;
                            strOptString3 = jSONObject3.optString("PcTextColor");
                            if (!com.onetrust.otpublishers.headless.Internal.d.a(str10)) {
                                str8 = str10;
                            } else if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString3)) {
                                str8 = strOptString3;
                            } else if (iA2 == 11) {
                                str8 = "#696969";
                            }
                            c4.c = str8;
                            c0150c2 = a4.x;
                            if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c2.g)) {
                                c0150c2.g = jSONObject3.optString("PCenterApplyFiltersText");
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c2.c)) {
                                c0150c2.g = jSONObject3.optString("PcButtonTextColor");
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c2.b)) {
                                c0150c2.g = jSONObject3.optString("PcButtonColor");
                            }
                            c2 = a4.r;
                            if (com.onetrust.otpublishers.headless.Internal.d.a(c2.e)) {
                                c2.e = jSONObject3.optString("PCenterCancelFiltersText");
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.a(c2.c)) {
                                c2.e = jSONObject3.optString("PcTextColor");
                            }
                            c3 = a4.u;
                            r19 = r111;
                            if (com.onetrust.otpublishers.headless.Internal.d.a(c3.c)) {
                                c3.e = jSONObject3.optString("PcTextColor");
                                r19 = r111;
                            }
                        } catch (JSONException e3) {
                            e = e3;
                            r18 = r111;
                            OTLogger.a("VendorListFilter", 6, "failed to initialize SDK list filter data, e: " + e);
                            r19 = r18;
                        }
                    }
                    RecyclerView recyclerViewFindViewById2 = viewInflate.findViewById(R$id.filter_list);
                    this.b = recyclerViewFindViewById2;
                    recyclerViewFindViewById2.setHasFixedSize(true);
                    this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                    this.a = (ImageButton) viewInflate.findViewById(R$id.ot_cancel_filter);
                    this.h = (RelativeLayout) viewInflate.findViewById(R$id.footer_layout);
                    this.c = (Button) viewInflate.findViewById(R$id.btn_apply_filter);
                    this.h = (RelativeLayout) viewInflate.findViewById(R$id.footer_layout);
                    this.f = (RelativeLayout) viewInflate.findViewById(R$id.filter_layout);
                    this.o = viewInflate.findViewById(R$id.cancel_divider);
                    this.r = (TextView) viewInflate.findViewById(R$id.ot_filter_title);
                    this.c.setOnClickListener(this);
                    this.a.setOnClickListener(this);
                    com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a("VendorsList", this.g, viewInflate);
                    this.m = a4;
                    if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
                        jSONArrayA = new JSONArray();
                        jSONArrayA2 = a();
                        i = 0;
                        r110 = r19;
                        while (i < jSONArrayA2.length()) {
                            jSONObject = jSONArrayA2.getJSONObject(i);
                            Intrinsics.checkNotNullParameter("GeneralVendorsIds", "nonCMPKeyName");
                            r7 = r110;
                            str4 = str11;
                            Intrinsics.checkNotNullParameter(str4, (String) r7);
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                str5 = str4;
                            } else {
                                str5 = "GeneralVendorsIds";
                            }
                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray(str5))) {
                                jSONArrayA.put(jSONObject);
                            }
                            jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                                while (i2 < jSONArrayOptJSONArray.length()) {
                                    jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                                    Intrinsics.checkNotNullParameter("GeneralVendorsIds", "nonCMPKeyName");
                                    Intrinsics.checkNotNullParameter(str4, (String) r7);
                                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                        str6 = str4;
                                    } else {
                                        str6 = "GeneralVendorsIds";
                                    }
                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.optJSONArray(str6))) {
                                        jSONArrayA.put(jSONObject2);
                                    }
                                }
                            }
                            i++;
                            r110 = r7;
                            str11 = str4;
                        }
                    } else {
                        jSONArrayA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(a());
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.h hVar2 = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.h(jSONArrayA, this.l, this.m, this.n, this, this.q);
                    this.e = hVar2;
                    this.b.setAdapter(hVar2);
                    a2 = this.m;
                    if (a2 != null) {
                        this.f.setBackgroundColor(Color.parseColor(a2.a));
                        this.h.setBackgroundColor(Color.parseColor(this.m.a));
                        ViewCompat.setAccessibilityHeading(this.r, true);
                        c = this.m.r;
                        str = c.c;
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(str)) {
                            this.a.getDrawable().setTint(Color.parseColor(str));
                            this.a.setBackgroundColor(0);
                        }
                        textView = this.r;
                        textView.setText(c.e);
                        iVar = c.a;
                        OTConfiguration oTConfiguration3 = this.n;
                        str2 = iVar.d;
                        if (com.onetrust.otpublishers.headless.Internal.d.a(str2) || oTConfiguration3 == null || (otTypeFaceMap2 = oTConfiguration3.getOtTypeFaceMap(str2)) == null) {
                            iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
                            if (com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
                                textView.setTypeface(Typeface.create(iVar.a, iA));
                            } else {
                                textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
                            }
                        } else {
                            textView.setTypeface(otTypeFaceMap2);
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar.b)) {
                            textView.setTextSize(Float.parseFloat(iVar.b));
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(c.c)) {
                            textView.setTextColor(Color.parseColor(c.c));
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.b);
                        this.r.setText(this.m.o);
                        this.a.setContentDescription(c.e);
                        a3 = this.m;
                        c0150c = a3.x;
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(a3.b)) {
                            this.o.setBackgroundColor(Color.parseColor(this.m.b));
                        }
                        button = this.c;
                        button.setText(c0150c.g);
                        iVar2 = c0150c.a;
                        OTConfiguration oTConfiguration4 = this.n;
                        str3 = iVar2.d;
                        if (com.onetrust.otpublishers.headless.Internal.d.a(str3) || oTConfiguration4 == null || (otTypeFaceMap = oTConfiguration4.getOtTypeFaceMap(str3)) == null) {
                            style = iVar2.c;
                            if (style == -1 && (typeface = button.getTypeface()) != null) {
                                style = typeface.getStyle();
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.a(iVar2.a)) {
                                button.setTypeface(Typeface.create(iVar2.a, style));
                            } else {
                                button.setTypeface(Typeface.create(button.getTypeface(), style));
                            }
                        } else {
                            button.setTypeface(otTypeFaceMap);
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar2.b)) {
                            button.setTextSize(Float.parseFloat(iVar2.b));
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.c)) {
                            button.setTextColor(Color.parseColor(c0150c.c));
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(this.g, button, c0150c, c0150c.b, c0150c.d);
                    }
                    return viewInflate;
                }
                obj = "cmpKeyName";
                str11 = "generalVendorsIds";
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    try {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } catch (JSONException e4) {
                        e = e4;
                        r111 = obj;
                        a4 = a4;
                        r18 = r111;
                        OTLogger.a("VendorListFilter", 6, "failed to initialize SDK list filter data, e: " + e);
                        r19 = r18;
                        RecyclerView recyclerViewFindViewById3 = viewInflate.findViewById(R$id.filter_list);
                        this.b = recyclerViewFindViewById3;
                        recyclerViewFindViewById3.setHasFixedSize(true);
                        this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                        this.a = (ImageButton) viewInflate.findViewById(R$id.ot_cancel_filter);
                        this.h = (RelativeLayout) viewInflate.findViewById(R$id.footer_layout);
                        this.c = (Button) viewInflate.findViewById(R$id.btn_apply_filter);
                        this.h = (RelativeLayout) viewInflate.findViewById(R$id.footer_layout);
                        this.f = (RelativeLayout) viewInflate.findViewById(R$id.filter_layout);
                        this.o = viewInflate.findViewById(R$id.cancel_divider);
                        this.r = (TextView) viewInflate.findViewById(R$id.ot_filter_title);
                        this.c.setOnClickListener(this);
                        this.a.setOnClickListener(this);
                        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a("VendorsList", this.g, viewInflate);
                        this.m = a4;
                        if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
                            jSONArrayA = new JSONArray();
                            jSONArrayA2 = a();
                            i = 0;
                            r110 = r19;
                            while (i < jSONArrayA2.length()) {
                                jSONObject = jSONArrayA2.getJSONObject(i);
                                Intrinsics.checkNotNullParameter("GeneralVendorsIds", "nonCMPKeyName");
                                r7 = r110;
                                str4 = str11;
                                Intrinsics.checkNotNullParameter(str4, (String) r7);
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    str5 = str4;
                                } else {
                                    str5 = "GeneralVendorsIds";
                                }
                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray(str5))) {
                                    jSONArrayA.put(jSONObject);
                                }
                                jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                                    while (i2 < jSONArrayOptJSONArray.length()) {
                                        jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                                        Intrinsics.checkNotNullParameter("GeneralVendorsIds", "nonCMPKeyName");
                                        Intrinsics.checkNotNullParameter(str4, (String) r7);
                                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                            str6 = str4;
                                        } else {
                                            str6 = "GeneralVendorsIds";
                                        }
                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.optJSONArray(str6))) {
                                            jSONArrayA.put(jSONObject2);
                                        }
                                    }
                                }
                                i++;
                                r110 = r7;
                                str11 = str4;
                            }
                        } else {
                            jSONArrayA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(a());
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.h hVar3 = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.h(jSONArrayA, this.l, this.m, this.n, this, this.q);
                        this.e = hVar3;
                        this.b.setAdapter(hVar3);
                        a2 = this.m;
                        if (a2 != null) {
                            this.f.setBackgroundColor(Color.parseColor(a2.a));
                            this.h.setBackgroundColor(Color.parseColor(this.m.a));
                            ViewCompat.setAccessibilityHeading(this.r, true);
                            c = this.m.r;
                            str = c.c;
                            if (!com.onetrust.otpublishers.headless.Internal.d.a(str)) {
                                this.a.getDrawable().setTint(Color.parseColor(str));
                                this.a.setBackgroundColor(0);
                            }
                            textView = this.r;
                            textView.setText(c.e);
                            iVar = c.a;
                            OTConfiguration oTConfiguration5 = this.n;
                            str2 = iVar.d;
                            if (com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
                                iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
                                if (com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
                                    textView.setTypeface(Typeface.create(iVar.a, iA));
                                } else {
                                    textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
                                }
                            } else {
                                iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
                                if (com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
                                    textView.setTypeface(Typeface.create(iVar.a, iA));
                                } else {
                                    textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
                                }
                            }
                            if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar.b)) {
                                textView.setTextSize(Float.parseFloat(iVar.b));
                            }
                            if (!com.onetrust.otpublishers.headless.Internal.d.a(c.c)) {
                                textView.setTextColor(Color.parseColor(c.c));
                            }
                            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.b);
                            this.r.setText(this.m.o);
                            this.a.setContentDescription(c.e);
                            a3 = this.m;
                            c0150c = a3.x;
                            if (!com.onetrust.otpublishers.headless.Internal.d.a(a3.b)) {
                                this.o.setBackgroundColor(Color.parseColor(this.m.b));
                            }
                            button = this.c;
                            button.setText(c0150c.g);
                            iVar2 = c0150c.a;
                            OTConfiguration oTConfiguration6 = this.n;
                            str3 = iVar2.d;
                            if (com.onetrust.otpublishers.headless.Internal.d.a(str3)) {
                                style = iVar2.c;
                                if (style == -1) {
                                    style = typeface.getStyle();
                                }
                                if (com.onetrust.otpublishers.headless.Internal.d.a(iVar2.a)) {
                                    button.setTypeface(Typeface.create(iVar2.a, style));
                                } else {
                                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                                }
                            } else {
                                style = iVar2.c;
                                if (style == -1) {
                                    style = typeface.getStyle();
                                }
                                if (com.onetrust.otpublishers.headless.Internal.d.a(iVar2.a)) {
                                    button.setTypeface(Typeface.create(iVar2.a, style));
                                } else {
                                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                                }
                            }
                            if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar2.b)) {
                                button.setTextSize(Float.parseFloat(iVar2.b));
                            }
                            if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.c)) {
                                button.setTextColor(Color.parseColor(c0150c.c));
                            }
                            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(this.g, button, c0150c, c0150c.b, c0150c.d);
                        }
                        return viewInflate;
                    }
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    obj2 = obj;
                    z = true;
                    r111 = obj2;
                } else {
                    aVar = null;
                    z = false;
                    r111 = obj;
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z) {
                        sharedPreferences = gVar;
                    }
                } else if (z) {
                    sharedPreferences = gVar;
                }
                string = sharedPreferences.getString("OT_CMP_PC_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                    a4 = a4;
                    r19 = r111;
                } else {
                    jSONObject3 = new JSONObject(string);
                    a4 = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.y(context2).a(iA2, jSONObject3, new JSONObject());
                    str7 = a4.a;
                    strOptString = jSONObject3.optString("PcBackgroundColor");
                    str8 = "#FFFFFF";
                    if (com.onetrust.otpublishers.headless.Internal.d.a(str7)) {
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
                            str7 = strOptString;
                        } else if (iA2 == 11) {
                            str7 = "#2F2F2F";
                        } else {
                            str7 = "#FFFFFF";
                        }
                    }
                    a4.a = str7;
                    str9 = a4.h;
                    strOptString2 = jSONObject3.optString("PcButtonColor");
                    if (com.onetrust.otpublishers.headless.Internal.d.a(str9)) {
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString2)) {
                            str9 = strOptString2;
                        } else if (iA2 == 11) {
                            str9 = "#80BE5A";
                        } else {
                            str9 = "#6CC04A";
                        }
                    }
                    a4.h = str9;
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c5 = a4.u;
                    str10 = c5.c;
                    strOptString3 = jSONObject3.optString("PcTextColor");
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(str10)) {
                        str8 = str10;
                    } else if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString3)) {
                        str8 = strOptString3;
                    } else if (iA2 == 11) {
                        str8 = "#696969";
                    }
                    c5.c = str8;
                    c0150c2 = a4.x;
                    if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c2.g)) {
                        c0150c2.g = jSONObject3.optString("PCenterApplyFiltersText");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c2.c)) {
                        c0150c2.g = jSONObject3.optString("PcButtonTextColor");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c2.b)) {
                        c0150c2.g = jSONObject3.optString("PcButtonColor");
                    }
                    c2 = a4.r;
                    if (com.onetrust.otpublishers.headless.Internal.d.a(c2.e)) {
                        c2.e = jSONObject3.optString("PCenterCancelFiltersText");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.a(c2.c)) {
                        c2.e = jSONObject3.optString("PcTextColor");
                    }
                    c3 = a4.u;
                    r19 = r111;
                    if (com.onetrust.otpublishers.headless.Internal.d.a(c3.c)) {
                        c3.e = jSONObject3.optString("PcTextColor");
                        r19 = r111;
                    }
                }
            } catch (JSONException e5) {
                e = e5;
            }
        } catch (JSONException e6) {
            e = e6;
            r18 = "cmpKeyName";
            str11 = "generalVendorsIds";
        }
        RecyclerView recyclerViewFindViewById4 = viewInflate.findViewById(R$id.filter_list);
        this.b = recyclerViewFindViewById4;
        recyclerViewFindViewById4.setHasFixedSize(true);
        this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.a = (ImageButton) viewInflate.findViewById(R$id.ot_cancel_filter);
        this.h = (RelativeLayout) viewInflate.findViewById(R$id.footer_layout);
        this.c = (Button) viewInflate.findViewById(R$id.btn_apply_filter);
        this.h = (RelativeLayout) viewInflate.findViewById(R$id.footer_layout);
        this.f = (RelativeLayout) viewInflate.findViewById(R$id.filter_layout);
        this.o = viewInflate.findViewById(R$id.cancel_divider);
        this.r = (TextView) viewInflate.findViewById(R$id.ot_filter_title);
        this.c.setOnClickListener(this);
        this.a.setOnClickListener(this);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a("VendorsList", this.g, viewInflate);
        this.m = a4;
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
            jSONArrayA = new JSONArray();
            jSONArrayA2 = a();
            i = 0;
            r110 = r19;
            while (i < jSONArrayA2.length()) {
                jSONObject = jSONArrayA2.getJSONObject(i);
                Intrinsics.checkNotNullParameter("GeneralVendorsIds", "nonCMPKeyName");
                r7 = r110;
                str4 = str11;
                Intrinsics.checkNotNullParameter(str4, (String) r7);
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    str5 = str4;
                } else {
                    str5 = "GeneralVendorsIds";
                }
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray(str5))) {
                    jSONArrayA.put(jSONObject);
                }
                jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                    while (i2 < jSONArrayOptJSONArray.length()) {
                        jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                        Intrinsics.checkNotNullParameter("GeneralVendorsIds", "nonCMPKeyName");
                        Intrinsics.checkNotNullParameter(str4, (String) r7);
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            str6 = str4;
                        } else {
                            str6 = "GeneralVendorsIds";
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.optJSONArray(str6))) {
                            jSONArrayA.put(jSONObject2);
                        }
                    }
                }
                i++;
                r110 = r7;
                str11 = str4;
            }
        } else {
            jSONArrayA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(a());
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.h hVar4 = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.h(jSONArrayA, this.l, this.m, this.n, this, this.q);
        this.e = hVar4;
        this.b.setAdapter(hVar4);
        a2 = this.m;
        if (a2 != null) {
            this.f.setBackgroundColor(Color.parseColor(a2.a));
            this.h.setBackgroundColor(Color.parseColor(this.m.a));
            ViewCompat.setAccessibilityHeading(this.r, true);
            c = this.m.r;
            str = c.c;
            if (!com.onetrust.otpublishers.headless.Internal.d.a(str)) {
                this.a.getDrawable().setTint(Color.parseColor(str));
                this.a.setBackgroundColor(0);
            }
            textView = this.r;
            textView.setText(c.e);
            iVar = c.a;
            OTConfiguration oTConfiguration7 = this.n;
            str2 = iVar.d;
            if (com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
                iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
                if (com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
                    textView.setTypeface(Typeface.create(iVar.a, iA));
                } else {
                    textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
                }
            } else {
                iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
                if (com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
                    textView.setTypeface(Typeface.create(iVar.a, iA));
                } else {
                    textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
                }
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar.b)) {
                textView.setTextSize(Float.parseFloat(iVar.b));
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.a(c.c)) {
                textView.setTextColor(Color.parseColor(c.c));
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.b);
            this.r.setText(this.m.o);
            this.a.setContentDescription(c.e);
            a3 = this.m;
            c0150c = a3.x;
            if (!com.onetrust.otpublishers.headless.Internal.d.a(a3.b)) {
                this.o.setBackgroundColor(Color.parseColor(this.m.b));
            }
            button = this.c;
            button.setText(c0150c.g);
            iVar2 = c0150c.a;
            OTConfiguration oTConfiguration8 = this.n;
            str3 = iVar2.d;
            if (com.onetrust.otpublishers.headless.Internal.d.a(str3)) {
                style = iVar2.c;
                if (style == -1) {
                    style = typeface.getStyle();
                }
                if (com.onetrust.otpublishers.headless.Internal.d.a(iVar2.a)) {
                    button.setTypeface(Typeface.create(iVar2.a, style));
                } else {
                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                }
            } else {
                style = iVar2.c;
                if (style == -1) {
                    style = typeface.getStyle();
                }
                if (com.onetrust.otpublishers.headless.Internal.d.a(iVar2.a)) {
                    button.setTypeface(Typeface.create(iVar2.a, style));
                } else {
                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                }
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar2.b)) {
                button.setTextSize(Float.parseFloat(iVar2.b));
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.c)) {
                button.setTextColor(Color.parseColor(c0150c.c));
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(this.g, button, c0150c, c0150c.b, c0150c.d);
        }
        return viewInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void a(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        this.d = bottomSheetDialog;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c cVar = this.p;
        Context context = this.g;
        cVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(context, bottomSheetDialog);
        this.d.setCancelable(false);
        this.d.setCanceledOnTouchOutside(false);
        this.d.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.m$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (!com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(i, keyEvent)) {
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
            com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.h hVar = this.e;
            OTLogger.a("OneTrust", 4, "Purposes to pass on apply filters : " + hVar.e);
            aVar.a(hVar.e);
            dismiss();
        }
    }
}

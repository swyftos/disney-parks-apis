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
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class u extends BottomSheetDialogFragment implements View.OnClickListener {
    public ImageButton a;
    public RecyclerView b;
    public Button c;
    public BottomSheetDialog d;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.k e;
    public RelativeLayout f;
    public Context g;
    public RelativeLayout h;
    public OTPublishersHeadlessSDK i;
    public a j;
    public List<String> k = new ArrayList();
    public List<String> l = new ArrayList();
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w m;
    public View n;
    public OTConfiguration o;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c p;
    public TextView q;

    public interface a {
        void a(List<String> list, boolean z);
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
        this.d.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.u$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == R$id.btn_apply_filter) {
            this.j.a(this.e.c, this.e.c.isEmpty());
            dismiss();
        } else if (id == R$id.ot_cancel_filter) {
            this.l = this.k;
            dismiss();
        }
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
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.u$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:103:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:105:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:111:0x0305  */
    /* JADX WARN: Code duplicated, block: B:112:0x0311  */
    /* JADX WARN: Code duplicated, block: B:115:0x0318 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x031c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x031e  */
    /* JADX WARN: Code duplicated, block: B:121:0x032e  */
    /* JADX WARN: Code duplicated, block: B:126:0x033c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0355  */
    /* JADX WARN: Code duplicated, block: B:138:0x0382  */
    /* JADX WARN: Code duplicated, block: B:140:0x0386  */
    /* JADX WARN: Code duplicated, block: B:143:0x038d  */
    /* JADX WARN: Code duplicated, block: B:146:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:149:0x03d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:155:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:156:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:159:0x040e  */
    /* JADX WARN: Code duplicated, block: B:162:0x041f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0454 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:169:0x0460  */
    /* JADX WARN: Code duplicated, block: B:171:0x0465  */
    /* JADX WARN: Code duplicated, block: B:176:0x0477  */
    /* JADX WARN: Code duplicated, block: B:177:0x0481  */
    /* JADX WARN: Code duplicated, block: B:180:0x0494  */
    /* JADX WARN: Code duplicated, block: B:183:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:186:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00df A[Catch: JSONException -> 0x0086, TryCatch #0 {JSONException -> 0x0086, blocks: (B:15:0x007a, B:33:0x00c6, B:39:0x00d1, B:42:0x00df, B:51:0x0119, B:60:0x013e, B:69:0x0163, B:71:0x0171, B:72:0x017b, B:74:0x0183, B:75:0x018d, B:77:0x0195, B:78:0x019d, B:80:0x01a9, B:81:0x01b3, B:83:0x01bb, B:84:0x01c3, B:86:0x01cf, B:63:0x0155, B:54:0x0130, B:45:0x010c, B:21:0x008f, B:25:0x0096, B:29:0x00a4, B:31:0x00b8, B:28:0x009e), top: B:188:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0109  */
    /* JADX WARN: Code duplicated, block: B:45:0x010c A[Catch: JSONException -> 0x0086, TryCatch #0 {JSONException -> 0x0086, blocks: (B:15:0x007a, B:33:0x00c6, B:39:0x00d1, B:42:0x00df, B:51:0x0119, B:60:0x013e, B:69:0x0163, B:71:0x0171, B:72:0x017b, B:74:0x0183, B:75:0x018d, B:77:0x0195, B:78:0x019d, B:80:0x01a9, B:81:0x01b3, B:83:0x01bb, B:84:0x01c3, B:86:0x01cf, B:63:0x0155, B:54:0x0130, B:45:0x010c, B:21:0x008f, B:25:0x0096, B:29:0x00a4, B:31:0x00b8, B:28:0x009e), top: B:188:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0112  */
    /* JADX WARN: Code duplicated, block: B:48:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0115  */
    /* JADX WARN: Code duplicated, block: B:50:0x0117  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0130 A[Catch: JSONException -> 0x0086, TryCatch #0 {JSONException -> 0x0086, blocks: (B:15:0x007a, B:33:0x00c6, B:39:0x00d1, B:42:0x00df, B:51:0x0119, B:60:0x013e, B:69:0x0163, B:71:0x0171, B:72:0x017b, B:74:0x0183, B:75:0x018d, B:77:0x0195, B:78:0x019d, B:80:0x01a9, B:81:0x01b3, B:83:0x01bb, B:84:0x01c3, B:86:0x01cf, B:63:0x0155, B:54:0x0130, B:45:0x010c, B:21:0x008f, B:25:0x0096, B:29:0x00a4, B:31:0x00b8, B:28:0x009e), top: B:188:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0136  */
    /* JADX WARN: Code duplicated, block: B:57:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x013a  */
    /* JADX WARN: Code duplicated, block: B:59:0x013d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0154  */
    /* JADX WARN: Code duplicated, block: B:63:0x0155 A[Catch: JSONException -> 0x0086, TryCatch #0 {JSONException -> 0x0086, blocks: (B:15:0x007a, B:33:0x00c6, B:39:0x00d1, B:42:0x00df, B:51:0x0119, B:60:0x013e, B:69:0x0163, B:71:0x0171, B:72:0x017b, B:74:0x0183, B:75:0x018d, B:77:0x0195, B:78:0x019d, B:80:0x01a9, B:81:0x01b3, B:83:0x01bb, B:84:0x01c3, B:86:0x01cf, B:63:0x0155, B:54:0x0130, B:45:0x010c, B:21:0x008f, B:25:0x0096, B:29:0x00a4, B:31:0x00b8, B:28:0x009e), top: B:188:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x015b  */
    /* JADX WARN: Code duplicated, block: B:66:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x015f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0162  */
    /* JADX WARN: Code duplicated, block: B:71:0x0171 A[Catch: JSONException -> 0x0086, TryCatch #0 {JSONException -> 0x0086, blocks: (B:15:0x007a, B:33:0x00c6, B:39:0x00d1, B:42:0x00df, B:51:0x0119, B:60:0x013e, B:69:0x0163, B:71:0x0171, B:72:0x017b, B:74:0x0183, B:75:0x018d, B:77:0x0195, B:78:0x019d, B:80:0x01a9, B:81:0x01b3, B:83:0x01bb, B:84:0x01c3, B:86:0x01cf, B:63:0x0155, B:54:0x0130, B:45:0x010c, B:21:0x008f, B:25:0x0096, B:29:0x00a4, B:31:0x00b8, B:28:0x009e), top: B:188:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0183 A[Catch: JSONException -> 0x0086, TryCatch #0 {JSONException -> 0x0086, blocks: (B:15:0x007a, B:33:0x00c6, B:39:0x00d1, B:42:0x00df, B:51:0x0119, B:60:0x013e, B:69:0x0163, B:71:0x0171, B:72:0x017b, B:74:0x0183, B:75:0x018d, B:77:0x0195, B:78:0x019d, B:80:0x01a9, B:81:0x01b3, B:83:0x01bb, B:84:0x01c3, B:86:0x01cf, B:63:0x0155, B:54:0x0130, B:45:0x010c, B:21:0x008f, B:25:0x0096, B:29:0x00a4, B:31:0x00b8, B:28:0x009e), top: B:188:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0195 A[Catch: JSONException -> 0x0086, TryCatch #0 {JSONException -> 0x0086, blocks: (B:15:0x007a, B:33:0x00c6, B:39:0x00d1, B:42:0x00df, B:51:0x0119, B:60:0x013e, B:69:0x0163, B:71:0x0171, B:72:0x017b, B:74:0x0183, B:75:0x018d, B:77:0x0195, B:78:0x019d, B:80:0x01a9, B:81:0x01b3, B:83:0x01bb, B:84:0x01c3, B:86:0x01cf, B:63:0x0155, B:54:0x0130, B:45:0x010c, B:21:0x008f, B:25:0x0096, B:29:0x00a4, B:31:0x00b8, B:28:0x009e), top: B:188:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01a9 A[Catch: JSONException -> 0x0086, TryCatch #0 {JSONException -> 0x0086, blocks: (B:15:0x007a, B:33:0x00c6, B:39:0x00d1, B:42:0x00df, B:51:0x0119, B:60:0x013e, B:69:0x0163, B:71:0x0171, B:72:0x017b, B:74:0x0183, B:75:0x018d, B:77:0x0195, B:78:0x019d, B:80:0x01a9, B:81:0x01b3, B:83:0x01bb, B:84:0x01c3, B:86:0x01cf, B:63:0x0155, B:54:0x0130, B:45:0x010c, B:21:0x008f, B:25:0x0096, B:29:0x00a4, B:31:0x00b8, B:28:0x009e), top: B:188:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01bb A[Catch: JSONException -> 0x0086, TryCatch #0 {JSONException -> 0x0086, blocks: (B:15:0x007a, B:33:0x00c6, B:39:0x00d1, B:42:0x00df, B:51:0x0119, B:60:0x013e, B:69:0x0163, B:71:0x0171, B:72:0x017b, B:74:0x0183, B:75:0x018d, B:77:0x0195, B:78:0x019d, B:80:0x01a9, B:81:0x01b3, B:83:0x01bb, B:84:0x01c3, B:86:0x01cf, B:63:0x0155, B:54:0x0130, B:45:0x010c, B:21:0x008f, B:25:0x0096, B:29:0x00a4, B:31:0x00b8, B:28:0x009e), top: B:188:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01cf A[Catch: JSONException -> 0x0086, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0086, blocks: (B:15:0x007a, B:33:0x00c6, B:39:0x00d1, B:42:0x00df, B:51:0x0119, B:60:0x013e, B:69:0x0163, B:71:0x0171, B:72:0x017b, B:74:0x0183, B:75:0x018d, B:77:0x0195, B:78:0x019d, B:80:0x01a9, B:81:0x01b3, B:83:0x01bb, B:84:0x01c3, B:86:0x01cf, B:63:0x0155, B:54:0x0130, B:45:0x010c, B:21:0x008f, B:25:0x0096, B:29:0x00a4, B:31:0x00b8, B:28:0x009e), top: B:188:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0201  */
    /* JADX WARN: Code duplicated, block: B:95:0x0217  */
    /* JADX WARN: Code duplicated, block: B:98:0x02af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x02b1  */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x02c8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.String] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        ?? r17;
        ?? r18;
        Context context;
        int i;
        View viewInflate;
        ?? r0;
        SharedPreferences sharedPreferences;
        boolean z;
        int i2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        int i3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        String strA;
        String string;
        JSONArray jSONArray;
        String string2;
        int i4;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar;
        String str2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        String str3;
        TextView textView;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar;
        String str4;
        int iA;
        C0150c c0150c;
        Button button;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar2;
        String str5;
        int style;
        Typeface typeface;
        String str6;
        Typeface otTypeFaceMap;
        Typeface otTypeFaceMap2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2;
        boolean z2;
        String string3;
        String str7;
        String strOptString;
        String str8;
        String strOptString2;
        String str9;
        String strOptString3;
        C0150c c0150c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3;
        String str10;
        String str11;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        String str12 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
        Context context2 = getContext();
        this.g = context2;
        this.p = new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c();
        int iA2 = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(context2, this.o);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.d dVar = new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.d();
        Context context3 = this.g;
        try {
            SharedPreferences sharedPreferences2 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            str12 = com.onetrust.otpublishers.headless.cmp.h.a;
            try {
                if (str12 != 0) {
                    try {
                        str11 = str12;
                        if (com.onetrust.otpublishers.headless.Internal.b.b((str12 != 0 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            str = "activeprofileId = ";
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string4);
                            gVar2 = null;
                            str10 = str12;
                        }
                        z2 = true;
                        str12 = str10;
                        if (!com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                            sharedPreferences2 = aVar2;
                        } else if (z2) {
                            sharedPreferences2 = gVar2;
                        }
                        string3 = sharedPreferences2.getString("OT_CMP_PC_DATA", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.a(string3)) {
                            r18 = str12;
                        } else {
                            dVar.b = new JSONObject(string3);
                            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVarA = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.y(context3).a(iA2, dVar.b);
                            dVar.a = wVarA;
                            str7 = wVarA.a;
                            strOptString = dVar.b.optString("PcBackgroundColor");
                            if (!com.onetrust.otpublishers.headless.Internal.d.a(str7)) {
                                strOptString = str7;
                            } else if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
                                if (iA2 == 11) {
                                    strOptString = "#2F2F2F";
                                } else {
                                    strOptString = "#FFFFFF";
                                }
                            }
                            wVarA.a = strOptString;
                            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar2 = dVar.a;
                            str8 = wVar2.o;
                            strOptString2 = dVar.b.optString("PcButtonColor");
                            if (com.onetrust.otpublishers.headless.Internal.d.a(str8)) {
                                if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString2)) {
                                    str8 = strOptString2;
                                } else if (iA2 == 11) {
                                    str8 = "#80BE5A";
                                } else {
                                    str8 = "#6CC04A";
                                }
                            }
                            wVar2.o = str8;
                            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c4 = dVar.a.q;
                            str9 = c4.c;
                            strOptString3 = dVar.b.optString("PcTextColor");
                            if (com.onetrust.otpublishers.headless.Internal.d.a(str9)) {
                                if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString3)) {
                                    str9 = strOptString3;
                                } else if (iA2 == 11) {
                                    str9 = "#FFFFFF";
                                } else {
                                    str9 = "#696969";
                                }
                            }
                            c4.c = str9;
                            c0150c2 = dVar.a.r;
                            if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c2.g)) {
                                c0150c2.g = dVar.b.optString("PCenterApplyFiltersText");
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c2.c)) {
                                c0150c2.c = dVar.b.optString("PcButtonTextColor");
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c2.b)) {
                                c0150c2.b = dVar.b.optString("PcButtonColor");
                            }
                            c2 = dVar.a.p;
                            if (com.onetrust.otpublishers.headless.Internal.d.a(c2.e)) {
                                c2.e = dVar.b.optString("PCenterCancelFiltersText");
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.a(c2.c)) {
                                c2.c = dVar.b.optString("PcTextColor");
                            }
                            c3 = dVar.a.q;
                            r18 = str12;
                            if (com.onetrust.otpublishers.headless.Internal.d.a(c3.c)) {
                                c3.c = dVar.b.optString("PcTextColor");
                                r18 = str12;
                            }
                        }
                    } catch (JSONException e) {
                        e = e;
                        str = "activeprofileId = ";
                        r17 = str12;
                        OTLogger.a("OTSDKListFilter", 6, "failed to initialize SDK list filter data, e: " + e);
                        r18 = r17;
                        this.m = dVar.a;
                        context = this.g;
                        i = R$layout.fragment_ot_sdk_list_filter;
                        if (com.onetrust.otpublishers.headless.Internal.d.c(context)) {
                            viewInflate = layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false);
                        } else {
                            viewInflate = layoutInflater.inflate(i, viewGroup, false);
                        }
                        View view = viewInflate;
                        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a("OTSDKListFragment", this.g, view);
                        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.filter_list);
                        this.b = recyclerViewFindViewById;
                        recyclerViewFindViewById.setHasFixedSize(true);
                        this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                        this.a = (ImageButton) view.findViewById(R$id.ot_cancel_filter);
                        this.h = (RelativeLayout) view.findViewById(R$id.footer_layout);
                        this.c = (Button) view.findViewById(R$id.btn_apply_filter);
                        this.f = (RelativeLayout) view.findViewById(R$id.filter_layout);
                        this.n = view.findViewById(R$id.view1);
                        this.q = (TextView) view.findViewById(R$id.ot_filter_title);
                        this.c.setOnClickListener(this);
                        this.a.setOnClickListener(this);
                        r0 = this.g;
                        Intrinsics.checkNotNullParameter((Object) r0, "ctx");
                        new JSONObject();
                        new JSONObject();
                        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(r0));
                        Intrinsics.checkNotNull((Object) r0);
                        sharedPreferences = r0.getSharedPreferences(r18, 0);
                        z = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z) {
                            if (z) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, str + string5);
                                com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(r0, sharedPreferences, string5);
                                i3 = 1;
                                aVar = aVar3;
                                i2 = 0;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    i2 = 0;
                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i2 = 0;
                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(r0, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    i3 = 1;
                                    aVar = null;
                                } else {
                                    i3 = i2;
                                    aVar = null;
                                }
                            }
                            gVar = null;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                i2 = 0;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i2 = 0;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(r0, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                i3 = 1;
                                aVar = null;
                            } else {
                                i3 = i2;
                                aVar = null;
                                gVar = null;
                            }
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                            if (i3 != 0) {
                                sharedPreferences = gVar;
                            }
                        } else if (i3 != 0) {
                            sharedPreferences = gVar;
                        }
                        strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
                        string = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
                        if (strA != null) {
                            new JSONObject(strA);
                        }
                        if (string != null) {
                            new JSONObject(string);
                        }
                        jSONArray = new JSONArray();
                        string2 = sharedPreferences.getString("OT_CMP_PC_GROUPS", "");
                        if (string2 != null) {
                            jSONArray = new JSONArray(string2);
                        }
                        i4 = i2;
                        com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.k kVar = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.k(com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.d.b(jSONArray), this.l, this.o, dVar, this);
                        this.e = kVar;
                        this.b.setAdapter(kVar);
                        wVar = this.m;
                        if (wVar != null) {
                            str2 = wVar.a;
                            if (str2 != null) {
                                str2 = "#FFFFFF";
                            } else {
                                str2 = "#FFFFFF";
                            }
                            this.f.setBackgroundColor(Color.parseColor(str2));
                            this.h.setBackgroundColor(Color.parseColor(str2));
                            c = this.m.p;
                            ViewCompat.setAccessibilityHeading(this.q, true);
                            str3 = c.c;
                            if (!com.onetrust.otpublishers.headless.Internal.d.a(str3)) {
                                this.a.getDrawable().setTint(Color.parseColor(str3));
                                this.a.setBackgroundColor(i4);
                            }
                            textView = this.q;
                            textView.setText(c.e);
                            iVar = c.a;
                            OTConfiguration oTConfiguration = this.o;
                            str4 = iVar.d;
                            if (com.onetrust.otpublishers.headless.Internal.d.a(str4)) {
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
                            this.q.setText(this.m.u);
                            this.a.setContentDescription(c.e);
                            c0150c = this.m.r;
                            button = this.c;
                            button.setText(c0150c.g);
                            iVar2 = c0150c.a;
                            OTConfiguration oTConfiguration2 = this.o;
                            str5 = iVar2.d;
                            if (com.onetrust.otpublishers.headless.Internal.d.a(str5)) {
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
                            str6 = this.m.b;
                            if (!com.onetrust.otpublishers.headless.Internal.d.a(str6)) {
                                this.n.setBackgroundColor(Color.parseColor(str6));
                            }
                        }
                        return view;
                    }
                    this.m = dVar.a;
                    context = this.g;
                    i = R$layout.fragment_ot_sdk_list_filter;
                    if (com.onetrust.otpublishers.headless.Internal.d.c(context)) {
                        viewInflate = layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false);
                    } else {
                        viewInflate = layoutInflater.inflate(i, viewGroup, false);
                    }
                    View view2 = viewInflate;
                    com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a("OTSDKListFragment", this.g, view2);
                    RecyclerView recyclerViewFindViewById2 = view2.findViewById(R$id.filter_list);
                    this.b = recyclerViewFindViewById2;
                    recyclerViewFindViewById2.setHasFixedSize(true);
                    this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
                    this.a = (ImageButton) view2.findViewById(R$id.ot_cancel_filter);
                    this.h = (RelativeLayout) view2.findViewById(R$id.footer_layout);
                    this.c = (Button) view2.findViewById(R$id.btn_apply_filter);
                    this.f = (RelativeLayout) view2.findViewById(R$id.filter_layout);
                    this.n = view2.findViewById(R$id.view1);
                    this.q = (TextView) view2.findViewById(R$id.ot_filter_title);
                    this.c.setOnClickListener(this);
                    this.a.setOnClickListener(this);
                    r0 = this.g;
                    Intrinsics.checkNotNullParameter((Object) r0, "ctx");
                    new JSONObject();
                    new JSONObject();
                    LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(r0));
                    Intrinsics.checkNotNull((Object) r0);
                    sharedPreferences = r0.getSharedPreferences(r18, 0);
                    z = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z) {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            i2 = 0;
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            i2 = 0;
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(r0, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            i3 = 1;
                            aVar = null;
                        } else {
                            i3 = i2;
                            aVar = null;
                            gVar = null;
                        }
                    } else {
                        if (z) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string6 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str + string6);
                            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(r0, sharedPreferences, string6);
                            i3 = 1;
                            aVar = aVar4;
                            i2 = 0;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                i2 = 0;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i2 = 0;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(r0, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                i3 = 1;
                                aVar = null;
                            } else {
                                i3 = i2;
                                aVar = null;
                            }
                        }
                        gVar = null;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a && i3 != 0) {
                        sharedPreferences = aVar;
                    } else if (i3 != 0) {
                        sharedPreferences = gVar;
                    }
                    strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
                    string = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
                    if (strA != null && strA.length() != 0) {
                        new JSONObject(strA);
                    }
                    if (string != null && string.length() != 0) {
                        new JSONObject(string);
                    }
                    jSONArray = new JSONArray();
                    string2 = sharedPreferences.getString("OT_CMP_PC_GROUPS", "");
                    if (string2 != null && string2.length() != 0) {
                        jSONArray = new JSONArray(string2);
                    }
                    i4 = i2;
                    com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.k kVar2 = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.k(com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.d.b(jSONArray), this.l, this.o, dVar, this);
                    this.e = kVar2;
                    this.b.setAdapter(kVar2);
                    wVar = this.m;
                    if (wVar != null) {
                        str2 = wVar.a;
                        if (str2 != null || str2.isEmpty()) {
                            str2 = "#FFFFFF";
                        }
                        this.f.setBackgroundColor(Color.parseColor(str2));
                        this.h.setBackgroundColor(Color.parseColor(str2));
                        c = this.m.p;
                        ViewCompat.setAccessibilityHeading(this.q, true);
                        str3 = c.c;
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(str3)) {
                            this.a.getDrawable().setTint(Color.parseColor(str3));
                            this.a.setBackgroundColor(i4);
                        }
                        textView = this.q;
                        textView.setText(c.e);
                        iVar = c.a;
                        OTConfiguration oTConfiguration3 = this.o;
                        str4 = iVar.d;
                        if (com.onetrust.otpublishers.headless.Internal.d.a(str4) || oTConfiguration3 == null || (otTypeFaceMap2 = oTConfiguration3.getOtTypeFaceMap(str4)) == null) {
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
                        this.q.setText(this.m.u);
                        this.a.setContentDescription(c.e);
                        c0150c = this.m.r;
                        button = this.c;
                        button.setText(c0150c.g);
                        iVar2 = c0150c.a;
                        OTConfiguration oTConfiguration4 = this.o;
                        str5 = iVar2.d;
                        if (com.onetrust.otpublishers.headless.Internal.d.a(str5) || oTConfiguration4 == null || (otTypeFaceMap = oTConfiguration4.getOtTypeFaceMap(str5)) == null) {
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
                        str6 = this.m.b;
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(str6)) {
                            this.n.setBackgroundColor(Color.parseColor(str6));
                        }
                    }
                    return view2;
                }
                str11 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
                str = "activeprofileId = ";
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    try {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } catch (JSONException e2) {
                        e = e2;
                        r17 = str11;
                        OTLogger.a("OTSDKListFilter", 6, "failed to initialize SDK list filter data, e: " + e);
                        r18 = r17;
                    }
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context3, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    str10 = str11;
                    z2 = true;
                    str12 = str10;
                } else {
                    aVar2 = null;
                    gVar2 = null;
                    z2 = false;
                    str12 = str11;
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z2) {
                        sharedPreferences2 = gVar2;
                    }
                } else if (z2) {
                    sharedPreferences2 = gVar2;
                }
                string3 = sharedPreferences2.getString("OT_CMP_PC_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.a(string3)) {
                    r18 = str12;
                } else {
                    dVar.b = new JSONObject(string3);
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVarA2 = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.y(context3).a(iA2, dVar.b);
                    dVar.a = wVarA2;
                    str7 = wVarA2.a;
                    strOptString = dVar.b.optString("PcBackgroundColor");
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(str7)) {
                        strOptString = str7;
                    } else if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
                        if (iA2 == 11) {
                            strOptString = "#2F2F2F";
                        } else {
                            strOptString = "#FFFFFF";
                        }
                    }
                    wVarA2.a = strOptString;
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar3 = dVar.a;
                    str8 = wVar3.o;
                    strOptString2 = dVar.b.optString("PcButtonColor");
                    if (com.onetrust.otpublishers.headless.Internal.d.a(str8)) {
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString2)) {
                            str8 = strOptString2;
                        } else if (iA2 == 11) {
                            str8 = "#80BE5A";
                        } else {
                            str8 = "#6CC04A";
                        }
                    }
                    wVar3.o = str8;
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c5 = dVar.a.q;
                    str9 = c5.c;
                    strOptString3 = dVar.b.optString("PcTextColor");
                    if (com.onetrust.otpublishers.headless.Internal.d.a(str9)) {
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString3)) {
                            str9 = strOptString3;
                        } else if (iA2 == 11) {
                            str9 = "#FFFFFF";
                        } else {
                            str9 = "#696969";
                        }
                    }
                    c5.c = str9;
                    c0150c2 = dVar.a.r;
                    if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c2.g)) {
                        c0150c2.g = dVar.b.optString("PCenterApplyFiltersText");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c2.c)) {
                        c0150c2.c = dVar.b.optString("PcButtonTextColor");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c2.b)) {
                        c0150c2.b = dVar.b.optString("PcButtonColor");
                    }
                    c2 = dVar.a.p;
                    if (com.onetrust.otpublishers.headless.Internal.d.a(c2.e)) {
                        c2.e = dVar.b.optString("PCenterCancelFiltersText");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.a(c2.c)) {
                        c2.c = dVar.b.optString("PcTextColor");
                    }
                    c3 = dVar.a.q;
                    r18 = str12;
                    if (com.onetrust.otpublishers.headless.Internal.d.a(c3.c)) {
                        c3.c = dVar.b.optString("PcTextColor");
                        r18 = str12;
                    }
                }
            } catch (JSONException e3) {
                e = e3;
                r17 = str12;
            }
        } catch (JSONException e4) {
            e = e4;
            str = "activeprofileId = ";
            r17 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
        }
        this.m = dVar.a;
        context = this.g;
        i = R$layout.fragment_ot_sdk_list_filter;
        if (com.onetrust.otpublishers.headless.Internal.d.c(context)) {
            viewInflate = layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false);
        } else {
            viewInflate = layoutInflater.inflate(i, viewGroup, false);
        }
        View view3 = viewInflate;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a("OTSDKListFragment", this.g, view3);
        RecyclerView recyclerViewFindViewById3 = view3.findViewById(R$id.filter_list);
        this.b = recyclerViewFindViewById3;
        recyclerViewFindViewById3.setHasFixedSize(true);
        this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.a = (ImageButton) view3.findViewById(R$id.ot_cancel_filter);
        this.h = (RelativeLayout) view3.findViewById(R$id.footer_layout);
        this.c = (Button) view3.findViewById(R$id.btn_apply_filter);
        this.f = (RelativeLayout) view3.findViewById(R$id.filter_layout);
        this.n = view3.findViewById(R$id.view1);
        this.q = (TextView) view3.findViewById(R$id.ot_filter_title);
        this.c.setOnClickListener(this);
        this.a.setOnClickListener(this);
        r0 = this.g;
        Intrinsics.checkNotNullParameter((Object) r0, "ctx");
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(r0));
        Intrinsics.checkNotNull((Object) r0);
        sharedPreferences = r0.getSharedPreferences(r18, 0);
        z = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z) {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                i2 = 0;
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                i2 = 0;
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(r0, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                i3 = 1;
                aVar = null;
            } else {
                i3 = i2;
                aVar = null;
                gVar = null;
            }
        } else {
            if (z) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string7 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, str + string7);
                com.onetrust.otpublishers.headless.Internal.Preferences.a aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(r0, sharedPreferences, string7);
                i3 = 1;
                aVar = aVar5;
                i2 = 0;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    i2 = 0;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i2 = 0;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) r0, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(r0, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    i3 = 1;
                    aVar = null;
                } else {
                    i3 = i2;
                    aVar = null;
                }
            }
            gVar = null;
        }
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            if (i3 != 0) {
                sharedPreferences = gVar;
            }
        } else if (i3 != 0) {
            sharedPreferences = gVar;
        }
        strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        string = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null) {
            new JSONObject(strA);
        }
        if (string != null) {
            new JSONObject(string);
        }
        jSONArray = new JSONArray();
        string2 = sharedPreferences.getString("OT_CMP_PC_GROUPS", "");
        if (string2 != null) {
            jSONArray = new JSONArray(string2);
        }
        i4 = i2;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.k kVar3 = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.k(com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.d.b(jSONArray), this.l, this.o, dVar, this);
        this.e = kVar3;
        this.b.setAdapter(kVar3);
        wVar = this.m;
        if (wVar != null) {
            str2 = wVar.a;
            if (str2 != null) {
                str2 = "#FFFFFF";
            } else {
                str2 = "#FFFFFF";
            }
            this.f.setBackgroundColor(Color.parseColor(str2));
            this.h.setBackgroundColor(Color.parseColor(str2));
            c = this.m.p;
            ViewCompat.setAccessibilityHeading(this.q, true);
            str3 = c.c;
            if (!com.onetrust.otpublishers.headless.Internal.d.a(str3)) {
                this.a.getDrawable().setTint(Color.parseColor(str3));
                this.a.setBackgroundColor(i4);
            }
            textView = this.q;
            textView.setText(c.e);
            iVar = c.a;
            OTConfiguration oTConfiguration5 = this.o;
            str4 = iVar.d;
            if (com.onetrust.otpublishers.headless.Internal.d.a(str4)) {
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
            this.q.setText(this.m.u);
            this.a.setContentDescription(c.e);
            c0150c = this.m.r;
            button = this.c;
            button.setText(c0150c.g);
            iVar2 = c0150c.a;
            OTConfiguration oTConfiguration6 = this.o;
            str5 = iVar2.d;
            if (com.onetrust.otpublishers.headless.Internal.d.a(str5)) {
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
            str6 = this.m.b;
            if (!com.onetrust.otpublishers.headless.Internal.d.a(str6)) {
                this.n.setBackgroundColor(Color.parseColor(str6));
            }
        }
        return view3;
    }

    public final /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (!com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(i, keyEvent)) {
            return false;
        }
        this.l = this.k;
        dismiss();
        return false;
    }
}

package com.onetrust.otpublishers.headless.UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ViewOnClickListenerC0210f extends BottomSheetDialogFragment implements View.OnClickListener {
    public String A;
    public com.onetrust.otpublishers.headless.Internal.Event.a B;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.e C;
    public String a;
    public TextView b;
    public TextView c;
    public TextView d;
    public RecyclerView e;
    public BottomSheetDialog f;
    public ImageView g;
    public Context h;
    public OTPublishersHeadlessSDK i;
    public JSONObject j;
    public SwitchCompat k;
    public RelativeLayout l;
    public RelativeLayout m;
    public LinearLayout n;
    public String o;
    public a p;
    public View q;
    public String r;
    public String s;
    public String t;
    public String u;
    public com.onetrust.otpublishers.headless.UI.UIProperty.z v;
    public OTConfiguration w;
    public com.onetrust.otpublishers.headless.UI.UIProperty.s x;
    public com.onetrust.otpublishers.headless.UI.Helper.n y;
    public String z;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.f$a */
    public interface a {
        void a();
    }

    public final /* synthetic */ void a(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.f = (BottomSheetDialog) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.y;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.f;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
        this.f.setCancelable(false);
        BottomSheetDialog bottomSheetDialog2 = this.f;
        if (bottomSheetDialog2 != null && (jSONObject = this.j) != null) {
            bottomSheetDialog2.setTitle(jSONObject.optString("Name"));
        }
        this.f.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.f$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final void b() {
        this.c.setOnClickListener(this);
        this.g.setOnClickListener(this);
        this.k.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.f$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(view);
            }
        });
    }

    public final void c() {
        String str = this.v.c;
        if (str != null && !com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            this.t = this.v.c;
        }
        String str2 = this.v.b;
        if (str2 != null && !com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
            this.s = this.v.b;
        }
        String str3 = this.v.d;
        if (str3 == null || com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
            return;
        }
        this.u = this.v.d;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == R.id.general_vendor_detail_back) {
            dismiss();
            this.p.a();
        } else if (id == R.id.general_vendors_privacy_notice) {
            com.onetrust.otpublishers.headless.Internal.d.a(this.h, this.a);
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.y;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.f;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        if (this.i == null) {
            dismiss();
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.f$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.h = getContext();
        this.C = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
        if (!this.C.a(com.onetrust.otpublishers.headless.UI.Helper.n.a(this.h, this.w), this.h, this.i)) {
            dismiss();
            return null;
        }
        Context context = this.h;
        int i = R.layout.ot_general_vendors_details_fragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        this.b = (TextView) viewInflate.findViewById(R.id.general_vendor_name);
        this.c = (TextView) viewInflate.findViewById(R.id.general_vendors_privacy_notice);
        this.l = (RelativeLayout) viewInflate.findViewById(R.id.general_vendor_detail_header);
        this.m = (RelativeLayout) viewInflate.findViewById(R.id.general_vendor_detail_RL);
        this.g = (ImageView) viewInflate.findViewById(R.id.general_vendor_detail_back);
        this.k = viewInflate.findViewById(R.id.general_consent_switch);
        this.n = (LinearLayout) viewInflate.findViewById(R.id.gvd_linearLyt);
        this.d = (TextView) viewInflate.findViewById(R.id.general_consent_title);
        this.q = viewInflate.findViewById(R.id.general_vendor_name_view);
        this.e = viewInflate.findViewById(R.id.general_vendor_sdk_list);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("VendorDetail", this.h, viewInflate);
        this.y = new com.onetrust.otpublishers.headless.UI.Helper.n();
        try {
            JSONObject legacyPreferenceCenterData = this.i.getLegacyPreferenceCenterData();
            if (legacyPreferenceCenterData != null) {
                b(legacyPreferenceCenterData);
                String strOptString = legacyPreferenceCenterData.optString("BConsentText");
                this.d.setText(strOptString);
                this.k.setContentDescription(strOptString);
                com.onetrust.otpublishers.headless.Internal.Helper.y yVarA = new com.onetrust.otpublishers.headless.Internal.Helper.y(this.h).a();
                if (getArguments() != null) {
                    String string = getArguments().getString("vendorId");
                    this.o = string;
                    this.j = this.i.getVendorDetails(OTVendorListMode.GENERAL, string);
                    a(legacyPreferenceCenterData);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(yVarA.c) || com.onetrust.otpublishers.headless.Internal.d.d(this.a)) {
                        this.c.setVisibility(8);
                    } else {
                        this.c.setText(yVarA.c);
                    }
                    if (legacyPreferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                        ViewCompat.setAccessibilityDelegate(this.c, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(legacyPreferenceCenterData.optString("PCPrivacyLinkActionAriaLabel")));
                    }
                    if (legacyPreferenceCenterData.has("PCenterBackText")) {
                        this.g.setContentDescription(legacyPreferenceCenterData.optString("PCenterBackText"));
                    }
                }
            }
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("error while populating Vendor Detail fields"), 6, "VendorDetail");
        }
        b();
        return viewInflate;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005d A[Catch: JSONException -> 0x0202, TryCatch #0 {JSONException -> 0x0202, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x0090, B:24:0x009c, B:26:0x00a7, B:28:0x00bb, B:32:0x00e7, B:44:0x014c, B:50:0x0157, B:52:0x0162, B:54:0x0172, B:60:0x0182, B:62:0x0192, B:64:0x01ab, B:66:0x01b7, B:68:0x01c3, B:70:0x01e0, B:72:0x01e4, B:74:0x01f2, B:69:0x01d1, B:31:0x00e3, B:25:0x00a2, B:33:0x00fa, B:35:0x00fe, B:37:0x010b, B:39:0x011f, B:43:0x013a, B:42:0x0136, B:36:0x0105, B:8:0x002a, B:12:0x005d, B:14:0x0061, B:16:0x006c, B:18:0x0080, B:15:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0061 A[Catch: JSONException -> 0x0202, TryCatch #0 {JSONException -> 0x0202, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x0090, B:24:0x009c, B:26:0x00a7, B:28:0x00bb, B:32:0x00e7, B:44:0x014c, B:50:0x0157, B:52:0x0162, B:54:0x0172, B:60:0x0182, B:62:0x0192, B:64:0x01ab, B:66:0x01b7, B:68:0x01c3, B:70:0x01e0, B:72:0x01e4, B:74:0x01f2, B:69:0x01d1, B:31:0x00e3, B:25:0x00a2, B:33:0x00fa, B:35:0x00fe, B:37:0x010b, B:39:0x011f, B:43:0x013a, B:42:0x0136, B:36:0x0105, B:8:0x002a, B:12:0x005d, B:14:0x0061, B:16:0x006c, B:18:0x0080, B:15:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0067 A[Catch: JSONException -> 0x0202, TryCatch #0 {JSONException -> 0x0202, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x0090, B:24:0x009c, B:26:0x00a7, B:28:0x00bb, B:32:0x00e7, B:44:0x014c, B:50:0x0157, B:52:0x0162, B:54:0x0172, B:60:0x0182, B:62:0x0192, B:64:0x01ab, B:66:0x01b7, B:68:0x01c3, B:70:0x01e0, B:72:0x01e4, B:74:0x01f2, B:69:0x01d1, B:31:0x00e3, B:25:0x00a2, B:33:0x00fa, B:35:0x00fe, B:37:0x010b, B:39:0x011f, B:43:0x013a, B:42:0x0136, B:36:0x0105, B:8:0x002a, B:12:0x005d, B:14:0x0061, B:16:0x006c, B:18:0x0080, B:15:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0080 A[Catch: JSONException -> 0x0202, TryCatch #0 {JSONException -> 0x0202, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x0090, B:24:0x009c, B:26:0x00a7, B:28:0x00bb, B:32:0x00e7, B:44:0x014c, B:50:0x0157, B:52:0x0162, B:54:0x0172, B:60:0x0182, B:62:0x0192, B:64:0x01ab, B:66:0x01b7, B:68:0x01c3, B:70:0x01e0, B:72:0x01e4, B:74:0x01f2, B:69:0x01d1, B:31:0x00e3, B:25:0x00a2, B:33:0x00fa, B:35:0x00fe, B:37:0x010b, B:39:0x011f, B:43:0x013a, B:42:0x0136, B:36:0x0105, B:8:0x002a, B:12:0x005d, B:14:0x0061, B:16:0x006c, B:18:0x0080, B:15:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00fa A[Catch: JSONException -> 0x0202, TryCatch #0 {JSONException -> 0x0202, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x0090, B:24:0x009c, B:26:0x00a7, B:28:0x00bb, B:32:0x00e7, B:44:0x014c, B:50:0x0157, B:52:0x0162, B:54:0x0172, B:60:0x0182, B:62:0x0192, B:64:0x01ab, B:66:0x01b7, B:68:0x01c3, B:70:0x01e0, B:72:0x01e4, B:74:0x01f2, B:69:0x01d1, B:31:0x00e3, B:25:0x00a2, B:33:0x00fa, B:35:0x00fe, B:37:0x010b, B:39:0x011f, B:43:0x013a, B:42:0x0136, B:36:0x0105, B:8:0x002a, B:12:0x005d, B:14:0x0061, B:16:0x006c, B:18:0x0080, B:15:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00fe A[Catch: JSONException -> 0x0202, TryCatch #0 {JSONException -> 0x0202, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x0090, B:24:0x009c, B:26:0x00a7, B:28:0x00bb, B:32:0x00e7, B:44:0x014c, B:50:0x0157, B:52:0x0162, B:54:0x0172, B:60:0x0182, B:62:0x0192, B:64:0x01ab, B:66:0x01b7, B:68:0x01c3, B:70:0x01e0, B:72:0x01e4, B:74:0x01f2, B:69:0x01d1, B:31:0x00e3, B:25:0x00a2, B:33:0x00fa, B:35:0x00fe, B:37:0x010b, B:39:0x011f, B:43:0x013a, B:42:0x0136, B:36:0x0105, B:8:0x002a, B:12:0x005d, B:14:0x0061, B:16:0x006c, B:18:0x0080, B:15:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0105 A[Catch: JSONException -> 0x0202, TryCatch #0 {JSONException -> 0x0202, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x0090, B:24:0x009c, B:26:0x00a7, B:28:0x00bb, B:32:0x00e7, B:44:0x014c, B:50:0x0157, B:52:0x0162, B:54:0x0172, B:60:0x0182, B:62:0x0192, B:64:0x01ab, B:66:0x01b7, B:68:0x01c3, B:70:0x01e0, B:72:0x01e4, B:74:0x01f2, B:69:0x01d1, B:31:0x00e3, B:25:0x00a2, B:33:0x00fa, B:35:0x00fe, B:37:0x010b, B:39:0x011f, B:43:0x013a, B:42:0x0136, B:36:0x0105, B:8:0x002a, B:12:0x005d, B:14:0x0061, B:16:0x006c, B:18:0x0080, B:15:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x011f A[Catch: JSONException -> 0x0202, TryCatch #0 {JSONException -> 0x0202, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x0090, B:24:0x009c, B:26:0x00a7, B:28:0x00bb, B:32:0x00e7, B:44:0x014c, B:50:0x0157, B:52:0x0162, B:54:0x0172, B:60:0x0182, B:62:0x0192, B:64:0x01ab, B:66:0x01b7, B:68:0x01c3, B:70:0x01e0, B:72:0x01e4, B:74:0x01f2, B:69:0x01d1, B:31:0x00e3, B:25:0x00a2, B:33:0x00fa, B:35:0x00fe, B:37:0x010b, B:39:0x011f, B:43:0x013a, B:42:0x0136, B:36:0x0105, B:8:0x002a, B:12:0x005d, B:14:0x0061, B:16:0x006c, B:18:0x0080, B:15:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0135  */
    /* JADX WARN: Code duplicated, block: B:42:0x0136 A[Catch: JSONException -> 0x0202, TryCatch #0 {JSONException -> 0x0202, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x0090, B:24:0x009c, B:26:0x00a7, B:28:0x00bb, B:32:0x00e7, B:44:0x014c, B:50:0x0157, B:52:0x0162, B:54:0x0172, B:60:0x0182, B:62:0x0192, B:64:0x01ab, B:66:0x01b7, B:68:0x01c3, B:70:0x01e0, B:72:0x01e4, B:74:0x01f2, B:69:0x01d1, B:31:0x00e3, B:25:0x00a2, B:33:0x00fa, B:35:0x00fe, B:37:0x010b, B:39:0x011f, B:43:0x013a, B:42:0x0136, B:36:0x0105, B:8:0x002a, B:12:0x005d, B:14:0x0061, B:16:0x006c, B:18:0x0080, B:15:0x0067), top: B:79:0x0005 }] */
    public final void onResume() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        super/*androidx.fragment.app.Fragment*/.onResume();
        try {
            Context context = this.h;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (z2) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        aVar = null;
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    z = false;
                    aVar = null;
                }
            }
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z3) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    String strD2 = dVar2.d(string2);
                    if (strD2 == null) {
                        strD2 = dVar2.d();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context.getSharedPreferences(sb.append(strD2).toString(), 0));
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strD = dVar.d(string3);
                        if (strD != null) {
                            strD = dVar.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context.getSharedPreferences(sb2.append(strD).toString(), 0));
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strD = dVar.d(string4);
                    if (strD != null) {
                        strD = dVar.d();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context.getSharedPreferences(sb3.append(strD).toString(), 0));
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            if (!sharedPreferences.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                this.k.setVisibility(8);
                this.d.setVisibility(8);
                this.q.setVisibility(8);
                return;
            }
            int i = this.j.getInt(OTVendorUtils.CONSENT_TYPE);
            if (i == 0) {
                this.k.setChecked(false);
                SwitchCompat switchCompat = this.k;
                if (this.u != null) {
                    switchCompat.getTrackDrawable().setTint(Color.parseColor(this.u));
                } else {
                    switchCompat.getTrackDrawable().setTint(ContextCompat.getColor(this.h, R.color.light_greyOT));
                }
                if (this.t != null) {
                    switchCompat.getThumbDrawable().setTint(Color.parseColor(this.t));
                    return;
                } else {
                    switchCompat.getThumbDrawable().setTint(ContextCompat.getColor(this.h, R.color.contentTextColorOT));
                    return;
                }
            }
            if (i == 1) {
                this.k.setChecked(true);
                a(this.k);
            } else if (i != 2) {
                this.k.setVisibility(8);
                this.d.setVisibility(8);
                this.q.setVisibility(8);
            } else {
                this.k.setChecked(true);
                a(this.k);
                this.k.setEnabled(false);
                this.k.setAlpha(0.5f);
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while setting toggle values"), 6, "VendorDetail");
        }
    }

    public final void b(JSONObject jSONObject) {
        try {
            int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a(this.h, this.w);
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = new com.onetrust.otpublishers.headless.UI.UIProperty.y(iA, this.h);
            this.v = yVar.d();
            this.x = yVar.a.b();
            com.onetrust.otpublishers.headless.UI.UIProperty.C c = this.v.e;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                this.r = c.c;
            } else {
                this.r = jSONObject.optString("PcTextColor");
            }
            String str = this.v.g.c;
            String strOptString = jSONObject.optString("PcTextColor");
            String str2 = "#696969";
            if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                    str = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str = strOptString;
                }
            }
            this.z = str;
            String str3 = this.v.f.c;
            String strOptString2 = jSONObject.optString("PcTextColor");
            if (com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    str3 = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str3 = strOptString2;
                }
            }
            this.A = str3;
            String str4 = this.v.h.c;
            String strOptString3 = jSONObject.optString("PcTextColor");
            if (com.onetrust.otpublishers.headless.Internal.d.d(str4)) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                    str4 = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str4 = strOptString3;
                }
            }
            String str5 = this.v.a;
            String strOptString4 = jSONObject.optString("PcBackgroundColor");
            if (com.onetrust.otpublishers.headless.Internal.d.d(str5)) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString4)) {
                    str5 = iA == 11 ? "#2F2F2F" : "#FFFFFF";
                } else {
                    str5 = strOptString4;
                }
            }
            String str6 = this.v.k;
            String strOptString5 = jSONObject.optString("PcTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str6)) {
                str2 = str6;
            } else if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString5)) {
                str2 = strOptString5;
            } else if (iA == 11) {
                str2 = "#FFFFFF";
            }
            c();
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.y;
            com.onetrust.otpublishers.headless.UI.UIProperty.C c2 = this.v.j.a;
            String strOptString6 = jSONObject.optString("PcLinksTextColor");
            nVar.getClass();
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c2.c)) {
                strOptString6 = c2.c;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.s sVar = this.x;
            if (sVar != null) {
                if (sVar.a) {
                    TextView textView = this.c;
                    textView.setPaintFlags(textView.getPaintFlags() | 8);
                }
            } else {
                TextView textView2 = this.c;
                textView2.setPaintFlags(textView2.getPaintFlags() | 8);
            }
            a();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(this.b, this.v.e.b);
            com.onetrust.otpublishers.headless.UI.Helper.n.a(this.d, this.v.h.b);
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = this.v.e.a;
            com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.y;
            TextView textView3 = this.b;
            OTConfiguration oTConfiguration = this.w;
            nVar2.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(textView3, iVar, oTConfiguration);
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = this.v.j.a.a;
            com.onetrust.otpublishers.headless.UI.Helper.n nVar3 = this.y;
            TextView textView4 = this.c;
            OTConfiguration oTConfiguration2 = this.w;
            nVar3.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(textView4, iVar2, oTConfiguration2);
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar3 = this.v.h.a;
            com.onetrust.otpublishers.headless.UI.Helper.n nVar4 = this.y;
            TextView textView5 = this.d;
            OTConfiguration oTConfiguration3 = this.w;
            nVar4.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(textView5, iVar3, oTConfiguration3);
            this.b.setTextColor(Color.parseColor(this.r));
            this.d.setTextColor(Color.parseColor(str4));
            this.m.setBackgroundColor(Color.parseColor(str5));
            this.l.setBackgroundColor(Color.parseColor(str5));
            this.n.setBackgroundColor(Color.parseColor(str5));
            this.g.setColorFilter(Color.parseColor(str2));
            this.c.setTextColor(Color.parseColor(strOptString6));
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while applying styles to Vendor details, err : "), 6, "OneTrust");
        }
    }

    public final boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(i, keyEvent)) {
            return false;
        }
        dismiss();
        this.p.a();
        return false;
    }

    public final void a(View view) {
        this.i.updateVendorConsent(OTVendorListMode.GENERAL, this.o, this.k.isChecked());
        if (this.k.isChecked()) {
            a(this.k);
        } else {
            SwitchCompat switchCompat = this.k;
            if (this.u != null) {
                switchCompat.getTrackDrawable().setTint(Color.parseColor(this.u));
            } else {
                switchCompat.getTrackDrawable().setTint(ContextCompat.getColor(this.h, R.color.light_greyOT));
            }
            if (this.t != null) {
                switchCompat.getThumbDrawable().setTint(Color.parseColor(this.t));
            } else {
                switchCompat.getThumbDrawable().setTint(ContextCompat.getColor(this.h, R.color.contentTextColorOT));
            }
        }
        String strOptString = this.j.optString("VendorCustomId");
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
        bVar.b = strOptString;
        bVar.c = this.k.isChecked() ? 1 : 0;
        bVar.e = OTVendorListMode.GENERAL;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.B;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final void a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = this.j;
        if (jSONObject2 != null) {
            this.b.setText(jSONObject2.getString("Name"));
            ViewCompat.setAccessibilityHeading(this.b, true);
            this.b.setLabelFor(R.id.general_consent_switch);
            this.a = this.j.getString("PrivacyPolicyUrl");
            String string = this.j.getString("Description");
            JSONArray jSONArray = this.j.getJSONArray("Sdks");
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray) && com.onetrust.otpublishers.headless.Internal.d.d(string) && !this.C.u.j) {
                return;
            }
            String strOptString = jSONObject.optString("PCenterCookiesListText");
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray)) {
                jSONArray = new JSONArray();
                strOptString = "";
            }
            JSONArray jSONArray2 = jSONArray;
            this.e.setLayoutManager(new LinearLayoutManager(this.h));
            this.e.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.a(this.h, jSONArray2, this.z, this.v, this.w, strOptString, Color.parseColor(this.A), this.v, string, this.C));
        }
    }

    public final void a() {
        if (!com.onetrust.otpublishers.headless.Internal.d.d(this.v.e.a.b)) {
            this.b.setTextSize(Float.parseFloat(this.v.e.a.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(this.v.h.a.b)) {
            this.d.setTextSize(Float.parseFloat(this.v.h.a.b));
        }
        String str = this.v.j.a.a.b;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            return;
        }
        this.c.setTextSize(Float.parseFloat(str));
    }

    public final void a(SwitchCompat switchCompat) {
        if (this.u != null) {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(this.u));
        } else {
            switchCompat.getTrackDrawable().setTint(ContextCompat.getColor(this.h, R.color.light_greyOT));
        }
        if (this.s != null) {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(this.s));
        } else {
            switchCompat.getThumbDrawable().setTint(ContextCompat.getColor(this.h, R.color.colorPrimaryOT));
        }
    }
}

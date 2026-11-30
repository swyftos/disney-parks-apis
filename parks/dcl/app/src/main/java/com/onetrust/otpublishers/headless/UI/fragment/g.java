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
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.x;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class g extends BottomSheetDialogFragment implements com.onetrust.otpublishers.headless.UI.adapter.e.a, View.OnClickListener, com.onetrust.otpublishers.headless.UI.a {
    public TextView a;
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
    public z m;
    public OTConfiguration n;
    public View o;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.b p;
    public String q;

    public interface a {
        void a(Map<String, String> map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        this.d = bottomSheetDialog;
        this.p.a(this.g, bottomSheetDialog);
        this.d.setCancelable(false);
        this.d.setCanceledOnTouchOutside(false);
        this.d.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.g$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(i, keyEvent)) {
            return false;
        }
        this.l = this.k;
        dismiss();
        return false;
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public void a(int i) {
        if (i == 1) {
            this.j.a(this.e.a());
            dismiss();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.btn_apply_filter) {
            this.j.a(this.e.a());
            dismiss();
        } else if (id == R$id.ot_cancel_filter) {
            this.l = this.k;
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.p.a(this.g, this.d);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.i == null) {
            dismiss();
        }
        FragmentActivity activity = getActivity();
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(activity, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                    str = string2;
                }
                if (!str.equals(OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN)) {
                    return;
                }
            }
            OTLogger.a(3, "OneTrust", "set theme to OT defined theme ");
            setStyle(0, R$style.OTSDKTheme);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.g$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        JSONException jSONException;
        z zVarC;
        JSONObject preferenceCenterData;
        JSONArray jSONArrayA;
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        Typeface otTypeFaceMap2;
        JSONObject jSONObject;
        Context context = getContext();
        this.g = context;
        this.p = new com.onetrust.otpublishers.headless.UI.mobiledatautils.b();
        int i = R$layout.fragment_ot_purpose_list;
        if (new com.onetrust.otpublishers.headless.Internal.b().h(context)) {
            layoutInflater = layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, false);
        int iA = com.onetrust.otpublishers.headless.UI.Helper.f.a(this.g, this.n);
        Context context2 = this.g;
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar = null;
        try {
            preferenceCenterData = this.i.getPreferenceCenterData();
            try {
                zVarC = new x(context2).c(iA);
                try {
                    String str = zVarC.a;
                    String strOptString = preferenceCenterData.optString("PcBackgroundColor");
                    String str2 = "#FFFFFF";
                    if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                        str = com.onetrust.otpublishers.headless.Internal.b.c(strOptString) ? iA == 11 ? "#2F2F2F" : "#FFFFFF" : strOptString;
                    }
                    zVarC.a = str;
                    String str3 = zVarC.h;
                    String strOptString2 = preferenceCenterData.optString("PcButtonColor");
                    if (com.onetrust.otpublishers.headless.Internal.b.c(str3)) {
                        str3 = com.onetrust.otpublishers.headless.Internal.b.c(strOptString2) ? iA == 11 ? "#80BE5A" : "#6CC04A" : strOptString2;
                    }
                    zVarC.h = str3;
                    b0 b0Var = zVarC.m;
                    String str4 = b0Var.c;
                    String strOptString3 = preferenceCenterData.optString("PcTextColor");
                    if (!com.onetrust.otpublishers.headless.Internal.b.c(str4)) {
                        str2 = str4;
                    } else if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
                        str2 = strOptString3;
                    } else if (iA != 11) {
                        str2 = "#696969";
                    }
                    b0Var.c = str2;
                    com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = zVarC.p;
                    cVar.g = preferenceCenterData.optString("PCenterApplyFiltersText");
                    if (com.onetrust.otpublishers.headless.Internal.b.c(cVar.b())) {
                        cVar.g = preferenceCenterData.optString("PcButtonTextColor");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.c(cVar.b)) {
                        cVar.g = preferenceCenterData.optString("PcButtonColor");
                    }
                    b0 b0Var2 = zVarC.j;
                    if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var2.e)) {
                        b0Var2.e = preferenceCenterData.optString("PCenterCancelFiltersText");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var2.c)) {
                        b0Var2.e = preferenceCenterData.optString("PcTextColor");
                    }
                    b0 b0Var3 = zVarC.m;
                    if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var3.c)) {
                        b0Var3.e = preferenceCenterData.optString("PcTextColor");
                    }
                } catch (JSONException e) {
                    jSONException = e;
                    OTLogger.a(6, "VendorListFilter", "failed to initialize SDK list filter data, e: " + jSONException);
                }
            } catch (JSONException e2) {
                jSONException = e2;
                zVarC = null;
            }
        } catch (JSONException e3) {
            jSONException = e3;
            zVarC = null;
            preferenceCenterData = null;
        }
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.filter_list);
        this.b = recyclerView;
        boolean z = true;
        recyclerView.setHasFixedSize(true);
        this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.a = (TextView) viewInflate.findViewById(R$id.ot_cancel_filter);
        this.h = (RelativeLayout) viewInflate.findViewById(R$id.footer_layout);
        this.c = (Button) viewInflate.findViewById(R$id.btn_apply_filter);
        this.h = (RelativeLayout) viewInflate.findViewById(R$id.footer_layout);
        this.f = (RelativeLayout) viewInflate.findViewById(R$id.filter_layout);
        this.o = viewInflate.findViewById(R$id.cancel_divider);
        this.c.setOnClickListener(this);
        this.a.setOnClickListener(this);
        this.m = zVarC;
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.q)) {
            Context context3 = this.g;
            jSONArrayA = new JSONArray();
            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (com.onetrust.otpublishers.headless.Internal.Helper.u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context3, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context3, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z = false;
            }
            if (z) {
                sharedPreferences = fVar;
            }
            String string = sharedPreferences.getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException e4) {
                    OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e4.getMessage());
                    jSONObject = new JSONObject();
                }
            }
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) && jSONObject.has("Groups")) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray("Groups");
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.getJSONArray("GeneralVendorsIds"))) {
                            jSONArrayA.put(jSONObject2);
                        }
                    }
                } catch (JSONException e5) {
                    OTLogger.a(6, "GeneralVendors", "error while filtering groups: " + e5);
                }
            }
            OTLogger.a(4, "GeneralVendors", "General Vendor Linked Groups on Filter: " + jSONArrayA);
        } else {
            jSONArrayA = new com.onetrust.otpublishers.headless.UI.Helper.f().a(com.onetrust.otpublishers.headless.Internal.Helper.u.a(preferenceCenterData));
        }
        com.onetrust.otpublishers.headless.UI.adapter.e eVar = new com.onetrust.otpublishers.headless.UI.adapter.e(jSONArrayA, this.l, this.m, this.n, this);
        this.e = eVar;
        this.b.setAdapter(eVar);
        z zVar = this.m;
        if (zVar != null) {
            this.f.setBackgroundColor(Color.parseColor(zVar.a));
            this.h.setBackgroundColor(Color.parseColor(this.m.a));
            b0 b0Var4 = this.m.j;
            TextView textView = this.a;
            textView.setText(b0Var4.e);
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = b0Var4.a;
            OTConfiguration oTConfiguration = this.n;
            String str5 = iVar.d;
            if (com.onetrust.otpublishers.headless.Internal.b.c(str5) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str5)) == null) {
                int style = iVar.c;
                if (style == -1 && (typeface = textView.getTypeface()) != null) {
                    style = typeface.getStyle();
                }
                textView.setTypeface(!com.onetrust.otpublishers.headless.Internal.b.c(iVar.a) ? Typeface.create(iVar.a, style) : Typeface.create(textView.getTypeface(), style));
            } else {
                textView.setTypeface(otTypeFaceMap2);
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar.b)) {
                textView.setTextSize(Float.parseFloat(iVar.b));
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var4.c)) {
                textView.setTextColor(Color.parseColor(b0Var4.c));
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var4.b)) {
                com.onetrust.otpublishers.headless.UI.Helper.f.a(textView, Integer.parseInt(b0Var4.b));
            }
            z zVar2 = this.m;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = zVar2.p;
            if (!com.onetrust.otpublishers.headless.Internal.b.c(zVar2.b)) {
                this.o.setBackgroundColor(Color.parseColor(this.m.b));
            }
            Button button = this.c;
            button.setText(cVar2.a());
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = cVar2.a;
            OTConfiguration oTConfiguration2 = this.n;
            String str6 = iVar2.d;
            if (com.onetrust.otpublishers.headless.Internal.b.c(str6) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str6)) == null) {
                int style2 = iVar2.c;
                if (style2 == -1 && (typeface2 = button.getTypeface()) != null) {
                    style2 = typeface2.getStyle();
                }
                button.setTypeface(!com.onetrust.otpublishers.headless.Internal.b.c(iVar2.a) ? Typeface.create(iVar2.a, style2) : Typeface.create(button.getTypeface(), style2));
            } else {
                button.setTypeface(otTypeFaceMap);
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar2.b)) {
                button.setTextSize(Float.parseFloat(iVar2.b));
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(cVar2.b())) {
                button.setTextColor(Color.parseColor(cVar2.b()));
            }
            com.onetrust.otpublishers.headless.UI.Helper.f.a(this.g, button, cVar2, cVar2.b, cVar2.d);
        }
        return viewInflate;
    }
}

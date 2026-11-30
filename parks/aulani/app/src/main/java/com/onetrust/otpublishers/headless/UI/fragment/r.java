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
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class r extends BottomSheetDialogFragment implements View.OnClickListener {
    public ImageButton a;
    public RecyclerView b;
    public Button c;
    public BottomSheetDialog d;
    public com.onetrust.otpublishers.headless.UI.adapter.i e;
    public RelativeLayout f;
    public Context g;
    public RelativeLayout h;
    public OTPublishersHeadlessSDK i;
    public a j;
    public List<String> k = new ArrayList();
    public List<String> l = new ArrayList();
    public com.onetrust.otpublishers.headless.UI.UIProperty.w m;
    public View n;
    public OTConfiguration o;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.d p;
    public TextView q;

    public interface a {
        void a(List<String> list, boolean z);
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
        this.d.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.r$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_apply_filter) {
            this.j.a(this.e.c, this.e.c.isEmpty());
            dismiss();
        } else if (id == R.id.ot_cancel_filter) {
            this.l = this.k;
            dismiss();
        }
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
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.r$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0119  */
    /* JADX WARN: Code duplicated, block: B:18:0x011d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0123  */
    /* JADX WARN: Code duplicated, block: B:22:0x0134  */
    /* JADX WARN: Code duplicated, block: B:23:0x0140  */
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
        int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a(context, this.o);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.g gVar = new com.onetrust.otpublishers.headless.UI.mobiledatautils.g();
        gVar.a(iA, this.g, this.i);
        this.m = gVar.a;
        Context context2 = this.g;
        int i = R.layout.fragment_ot_sdk_list_filter;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context2) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context2, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("OTSDKListFragment", this.g, viewInflate);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.filter_list);
        this.b = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.a = (ImageButton) viewInflate.findViewById(R.id.ot_cancel_filter);
        this.h = (RelativeLayout) viewInflate.findViewById(R.id.footer_layout);
        this.c = (Button) viewInflate.findViewById(R.id.btn_apply_filter);
        this.f = (RelativeLayout) viewInflate.findViewById(R.id.filter_layout);
        this.n = viewInflate.findViewById(R.id.view1);
        this.q = (TextView) viewInflate.findViewById(R.id.ot_filter_title);
        this.c.setOnClickListener(this);
        this.a.setOnClickListener(this);
        JSONArray jSONArrayA = com.onetrust.otpublishers.headless.Internal.Helper.I.a(gVar.b);
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            Context context3 = this.g;
            Intrinsics.checkNotNullParameter(context3, "ctx");
            new JSONObject();
            new JSONObject();
            Intrinsics.checkNotNull(context3);
            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z2) {
                if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences, string);
                    z = true;
                    aVar = aVar2;
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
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
        com.onetrust.otpublishers.headless.UI.adapter.i iVar = new com.onetrust.otpublishers.headless.UI.adapter.i(com.onetrust.otpublishers.headless.UI.mobiledatautils.g.b(jSONArrayA), this.l, this.o, gVar, this);
        this.e = iVar;
        this.b.setAdapter(iVar);
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = this.m;
        if (wVar != null) {
            String str = wVar.a;
            this.f.setBackgroundColor(Color.parseColor(str));
            this.h.setBackgroundColor(Color.parseColor(str));
            com.onetrust.otpublishers.headless.UI.UIProperty.C c = this.m.p;
            ViewCompat.setAccessibilityHeading(this.q, true);
            String str2 = c.c;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                this.a.getDrawable().setTint(Color.parseColor(str2));
                this.a.setBackgroundColor(0);
            }
            TextView textView = this.q;
            textView.setText(c.e);
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = c.a;
            OTConfiguration oTConfiguration = this.o;
            String str3 = iVar2.d;
            if (com.onetrust.otpublishers.headless.Internal.d.d(str3) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str3)) == null) {
                int iA2 = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar2.c);
                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar2.a)) {
                    com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA2);
                } else {
                    textView.setTypeface(Typeface.create(iVar2.a, iA2));
                }
            } else {
                textView.setTypeface(otTypeFaceMap2);
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar2.b)) {
                textView.setTextSize(Float.parseFloat(iVar2.b));
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                textView.setTextColor(Color.parseColor(c.c));
            }
            com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, c.b);
            this.q.setText(this.m.u);
            this.a.setContentDescription(c.e);
            C0202c c0202c = this.m.r;
            Button button = this.c;
            button.setText(c0202c.d());
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar3 = c0202c.a;
            OTConfiguration oTConfiguration2 = this.o;
            String str4 = iVar3.d;
            if (com.onetrust.otpublishers.headless.Internal.d.d(str4) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str4)) == null) {
                int style = iVar3.c;
                if (style == -1 && (typeface = button.getTypeface()) != null) {
                    style = typeface.getStyle();
                }
                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar3.a)) {
                    button.setTypeface(Typeface.create(button.getTypeface(), style));
                } else {
                    button.setTypeface(Typeface.create(iVar3.a, style));
                }
            } else {
                button.setTypeface(otTypeFaceMap);
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar3.b)) {
                button.setTextSize(Float.parseFloat(iVar3.b));
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.e())) {
                button.setTextColor(Color.parseColor(c0202c.e()));
            }
            com.onetrust.otpublishers.headless.UI.Helper.n.a(this.g, button, c0202c, c0202c.b, c0202c.d);
            String str5 = this.m.b;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str5)) {
                this.n.setBackgroundColor(Color.parseColor(str5));
            }
        }
        return viewInflate;
    }

    public final /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(i, keyEvent)) {
            return false;
        }
        this.l = this.k;
        dismiss();
        return false;
    }
}

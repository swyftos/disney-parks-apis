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
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.v;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class k extends BottomSheetDialogFragment implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.adapter.i.a {
    public TextView a;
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
    public v m;
    public View n;
    public OTConfiguration o;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.b p;

    public interface a {
        void a(List<String> list, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        this.d = bottomSheetDialog;
        this.p.a(this.g, bottomSheetDialog);
        this.d.setCancelable(false);
        this.d.setCanceledOnTouchOutside(false);
        this.d.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k$$ExternalSyntheticLambda1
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

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.btn_apply_filter) {
            this.j.a(this.e.c, this.e.c.isEmpty());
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
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(activity, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG)) {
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        Typeface otTypeFaceMap2;
        Context context = getContext();
        this.g = context;
        this.p = new com.onetrust.otpublishers.headless.UI.mobiledatautils.b();
        int iA = com.onetrust.otpublishers.headless.UI.Helper.f.a(context, this.o);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
        eVar.a(this.g, iA, this.i);
        this.m = eVar.a;
        Context context2 = this.g;
        int i = R$layout.fragment_ot_sdk_list_filter;
        if (new com.onetrust.otpublishers.headless.Internal.b().h(context2)) {
            layoutInflater = layoutInflater.cloneInContext(new ContextThemeWrapper(context2, R$style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.filter_list);
        this.b = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.b.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.a = (TextView) viewInflate.findViewById(R$id.ot_cancel_filter);
        this.h = (RelativeLayout) viewInflate.findViewById(R$id.footer_layout);
        this.c = (Button) viewInflate.findViewById(R$id.btn_apply_filter);
        this.f = (RelativeLayout) viewInflate.findViewById(R$id.filter_layout);
        this.n = viewInflate.findViewById(R$id.view1);
        this.c.setOnClickListener(this);
        this.a.setOnClickListener(this);
        com.onetrust.otpublishers.headless.UI.adapter.i iVar = new com.onetrust.otpublishers.headless.UI.adapter.i(eVar.b(com.onetrust.otpublishers.headless.Internal.Helper.u.a(eVar.b)), this.l, this.o, eVar, this);
        this.e = iVar;
        this.b.setAdapter(iVar);
        v vVar = this.m;
        if (vVar != null) {
            String str = vVar.a;
            this.f.setBackgroundColor(Color.parseColor(str));
            this.h.setBackgroundColor(Color.parseColor(str));
            b0 b0Var = this.m.k;
            TextView textView = this.a;
            textView.setText(b0Var.e);
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = b0Var.a;
            OTConfiguration oTConfiguration = this.o;
            String str2 = iVar2.d;
            if (com.onetrust.otpublishers.headless.Internal.b.c(str2) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
                int style = iVar2.c;
                if (style == -1 && (typeface = textView.getTypeface()) != null) {
                    style = typeface.getStyle();
                }
                textView.setTypeface(!com.onetrust.otpublishers.headless.Internal.b.c(iVar2.a) ? Typeface.create(iVar2.a, style) : Typeface.create(textView.getTypeface(), style));
            } else {
                textView.setTypeface(otTypeFaceMap2);
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar2.b)) {
                textView.setTextSize(Float.parseFloat(iVar2.b));
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var.c)) {
                textView.setTextColor(Color.parseColor(b0Var.c));
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var.b)) {
                com.onetrust.otpublishers.headless.UI.Helper.f.a(textView, Integer.parseInt(b0Var.b));
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.m.m;
            Button button = this.c;
            button.setText(cVar.a());
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar3 = cVar.a;
            OTConfiguration oTConfiguration2 = this.o;
            String str3 = iVar3.d;
            if (com.onetrust.otpublishers.headless.Internal.b.c(str3) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str3)) == null) {
                int style2 = iVar3.c;
                if (style2 == -1 && (typeface2 = button.getTypeface()) != null) {
                    style2 = typeface2.getStyle();
                }
                button.setTypeface(!com.onetrust.otpublishers.headless.Internal.b.c(iVar3.a) ? Typeface.create(iVar3.a, style2) : Typeface.create(button.getTypeface(), style2));
            } else {
                button.setTypeface(otTypeFaceMap);
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(iVar3.b)) {
                button.setTextSize(Float.parseFloat(iVar3.b));
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(cVar.b())) {
                button.setTextColor(Color.parseColor(cVar.b()));
            }
            com.onetrust.otpublishers.headless.UI.Helper.f.a(this.g, button, cVar, cVar.b, cVar.d);
            String str4 = this.m.b;
            if (!com.onetrust.otpublishers.headless.Internal.b.c(str4)) {
                this.n.setBackgroundColor(Color.parseColor(str4));
            }
        }
        return viewInflate;
    }
}

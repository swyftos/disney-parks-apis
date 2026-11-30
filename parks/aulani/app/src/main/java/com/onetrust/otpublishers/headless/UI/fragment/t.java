package com.onetrust.otpublishers.headless.UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Helper.O;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class t extends BottomSheetDialogFragment {
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public RecyclerView e;
    public BottomSheetDialog f;
    public ImageView g;
    public TextView h;
    public com.onetrust.otpublishers.headless.UI.adapter.l i;
    public OTPublishersHeadlessSDK j;
    public String k;
    public String l;
    public String m;
    public com.onetrust.otpublishers.headless.UI.Helper.n o;
    public int p;
    public O q;
    public boolean r;
    public JSONObject u;
    public com.onetrust.otpublishers.headless.UI.UIProperty.u v;
    public RelativeLayout w;
    public View x;
    public Context y;
    public final com.onetrust.otpublishers.headless.Internal.Event.a n = new com.onetrust.otpublishers.headless.Internal.Event.a();
    public ArrayList s = new ArrayList();
    public ArrayList t = new ArrayList();

    public final /* synthetic */ void a(DialogInterface dialogInterface) {
        this.f = (BottomSheetDialog) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.o;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.f;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
        this.f.setCancelable(false);
        this.f.setCanceledOnTouchOutside(false);
        this.f.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.t$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.o;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.f;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        this.y = applicationContext;
        if (applicationContext != null && this.j == null) {
            this.j = new OTPublishersHeadlessSDK(applicationContext);
        }
        this.o = new com.onetrust.otpublishers.headless.UI.Helper.n();
        try {
            this.u = this.j.getLegacyPreferenceCenterData();
        } catch (JSONException e) {
            C0164n.a("error while fetching PC Data ", e, 6, "UCPPurposeDetails");
        }
        if (getArguments() != null) {
            if (getArguments().getParcelableArrayList("CUSTOM_PREF_ARRAY") != null) {
                this.t = getArguments().getParcelableArrayList("CUSTOM_PREF_ARRAY");
            } else if (getArguments().getParcelableArrayList("TOPIC_PREF_ARRAY") != null) {
                this.s = getArguments().getParcelableArrayList("TOPIC_PREF_ARRAY");
            }
            this.k = getArguments().getString("ITEM_LABEL");
            this.l = getArguments().getString("ITEM_DESC");
            this.p = getArguments().getInt("ITEM_POSITION");
            this.m = getArguments().getString("TITLE_TEXT_COLOR");
            this.r = getArguments().getBoolean("PURPOSE_TOGGLE_STATE");
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.t$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        int i = R.layout.fragment_ot_uc_purposes_options;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a(context, (OTConfiguration) null);
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.E e = new com.onetrust.otpublishers.headless.UI.UIProperty.E(context);
            com.onetrust.otpublishers.headless.UI.UIProperty.o oVar = new com.onetrust.otpublishers.headless.UI.UIProperty.o(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.v = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(e.d(), oVar.a(iA), e.b());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        this.a = (TextView) viewInflate.findViewById(R.id.title);
        this.b = (TextView) viewInflate.findViewById(R.id.selected_item_title);
        this.c = (TextView) viewInflate.findViewById(R.id.selected_item_description);
        this.d = (TextView) viewInflate.findViewById(R.id.list_title);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.consent_preferences_selection_list);
        this.e = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.e.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.g = (ImageView) viewInflate.findViewById(R.id.back_cp);
        this.h = (TextView) viewInflate.findViewById(R.id.view_powered_by_logo);
        this.w = (RelativeLayout) viewInflate.findViewById(R.id.option_main_layout);
        this.x = viewInflate.findViewById(R.id.pc_title_divider);
        a();
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.o;
        Context context2 = this.y;
        TextView textView = this.b;
        String str = this.k;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.b(context2, textView, str);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.o;
        Context context3 = this.y;
        TextView textView2 = this.c;
        String str2 = this.l;
        nVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.b(context3, textView2, str2);
        String str3 = this.v.a;
        String strOptString = this.u.optString("PcBackgroundColor");
        if (com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
            str3 = strOptString;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.v;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c = uVar.I;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2 = uVar.A;
        String str4 = c.c;
        String str5 = com.onetrust.otpublishers.headless.Internal.d.d(str4) ? this.m : str4;
        String str6 = this.v.z.c;
        String str7 = this.m;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str6)) {
            str6 = str7;
        }
        String str8 = c2.c;
        String str9 = this.m;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str8)) {
            str8 = str9;
        }
        a(this.b, c, str5);
        a(this.c, c2, str5);
        a(this.d, c2, str5);
        this.a.setTextColor(Color.parseColor(str6));
        this.g.setColorFilter(Color.parseColor(str6));
        this.w.setBackgroundColor(Color.parseColor(str3));
        this.h.setVisibility(this.v.j ? 0 : 8);
        a(this.h, c2, str8);
        String str10 = this.v.b;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str10)) {
            this.x.setBackgroundColor(Color.parseColor(str10));
        }
        if (this.t.size() > 0) {
            this.d.setText(((com.onetrust.otpublishers.headless.UI.DataModels.b) this.t.get(this.p)).b);
            this.a.setText(((com.onetrust.otpublishers.headless.UI.DataModels.b) this.t.get(this.p)).b);
            this.i = new com.onetrust.otpublishers.headless.UI.adapter.l(((com.onetrust.otpublishers.headless.UI.DataModels.b) this.t.get(this.p)).f, "customPrefOptionType", ((com.onetrust.otpublishers.headless.UI.DataModels.b) this.t.get(this.p)).d, this.q, this.r, str5, this.v);
        } else if (this.s.size() > 0) {
            this.d.setText(((com.onetrust.otpublishers.headless.UI.DataModels.e) this.s.get(this.p)).a);
            this.a.setText(((com.onetrust.otpublishers.headless.UI.DataModels.e) this.s.get(this.p)).a);
            this.i = new com.onetrust.otpublishers.headless.UI.adapter.l(((com.onetrust.otpublishers.headless.UI.DataModels.e) this.s.get(this.p)).b, "topicOptionType", NewRelicUtils.NULL_STRING, this.q, this.r, str5, this.v);
        }
        this.e.setAdapter(this.i);
        return viewInflate;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public final boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 1) {
            this.n.a(new com.onetrust.otpublishers.headless.Internal.Event.b(6));
            dismiss();
        }
        return true;
    }

    public final void a() {
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.t$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(view);
            }
        });
    }

    public static void a(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.C c, String str) {
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            textView.setTextColor(Color.parseColor(str));
        }
        String str2 = c.a.b;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(str2));
    }

    public final void a(View view) {
        dismiss();
    }
}

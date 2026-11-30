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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.itinerary_cache.BuildConfig;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class i2 extends com.google.android.material.bottomsheet.b {
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public RecyclerView e;
    public com.google.android.material.bottomsheet.a f;
    public ImageView g;
    public TextView h;
    public com.onetrust.otpublishers.headless.UI.adapter.d0 i;
    public OTPublishersHeadlessSDK j;
    public String k;
    public String l;
    public String m;
    public com.onetrust.otpublishers.headless.UI.Helper.m o;
    public int p;
    public com.onetrust.otpublishers.headless.Internal.Helper.p q;
    public boolean r;
    public JSONObject u;
    public com.onetrust.otpublishers.headless.UI.UIProperty.z v;
    public RelativeLayout w;
    public View x;
    public Context y;
    public final com.onetrust.otpublishers.headless.Internal.Event.a n = new com.onetrust.otpublishers.headless.Internal.Event.a();
    public ArrayList s = new ArrayList();
    public ArrayList t = new ArrayList();

    public static void k0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, String str) {
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            textView.setTextColor(Color.parseColor(str));
        }
        String str2 = cVar.a.b;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(str2));
    }

    public final void a() {
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.f2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.j0(view);
            }
        });
    }

    public final /* synthetic */ void h0(DialogInterface dialogInterface) {
        this.f = (com.google.android.material.bottomsheet.a) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.o;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.f;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
        this.f.setCancelable(false);
        this.f.setCanceledOnTouchOutside(false);
        this.f.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.a.l0(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final void j0(View view) {
        dismiss();
    }

    public final boolean l0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 1) {
            this.n.a(new com.onetrust.otpublishers.headless.Internal.Event.b(6));
            dismiss();
        }
        return true;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.o;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.f;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        this.y = applicationContext;
        if (applicationContext != null && this.j == null) {
            this.j = new OTPublishersHeadlessSDK(applicationContext);
        }
        this.o = new com.onetrust.otpublishers.headless.UI.Helper.m();
        try {
            this.u = this.j.getLegacyPreferenceCenterData();
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.g0.a("error while fetching PC Data ", e, 6, "UCPPurposeDetails");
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
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.g2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.h0(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        int i = mi0.e.fragment_ot_uc_purposes_options;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(context, null);
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.e eVar = new com.onetrust.otpublishers.headless.UI.UIProperty.e(context);
            com.onetrust.otpublishers.headless.UI.UIProperty.t tVar = new com.onetrust.otpublishers.headless.UI.UIProperty.t(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.v = com.onetrust.otpublishers.headless.UI.UIProperty.k.l(eVar.h(), tVar.g(iA), eVar.d());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.a = (TextView) viewInflate.findViewById(mi0.d.title);
        this.b = (TextView) viewInflate.findViewById(mi0.d.selected_item_title);
        this.c = (TextView) viewInflate.findViewById(mi0.d.selected_item_description);
        this.d = (TextView) viewInflate.findViewById(mi0.d.list_title);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(mi0.d.consent_preferences_selection_list);
        this.e = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.e.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.g = (ImageView) viewInflate.findViewById(mi0.d.back_cp);
        this.h = (TextView) viewInflate.findViewById(mi0.d.view_powered_by_logo);
        this.w = (RelativeLayout) viewInflate.findViewById(mi0.d.option_main_layout);
        this.x = viewInflate.findViewById(mi0.d.pc_title_divider);
        a();
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.o;
        Context context2 = this.y;
        TextView textView = this.b;
        String str = this.k;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.z(context2, textView, str);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.o;
        Context context3 = this.y;
        TextView textView2 = this.c;
        String str2 = this.l;
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.z(context3, textView2, str2);
        String str3 = this.v.a;
        String strOptString = this.u.optString("PcBackgroundColor");
        if (com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
            str3 = strOptString;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.v;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = zVar.I;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = zVar.A;
        String str4 = cVar.c;
        String str5 = com.onetrust.otpublishers.headless.Internal.d.v(str4) ? this.m : str4;
        String str6 = this.v.z.c;
        String str7 = this.m;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str6)) {
            str6 = str7;
        }
        String str8 = cVar2.c;
        String str9 = this.m;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str8)) {
            str8 = str9;
        }
        k0(this.b, cVar, str5);
        k0(this.c, cVar2, str5);
        k0(this.d, cVar2, str5);
        this.a.setTextColor(Color.parseColor(str6));
        this.g.setColorFilter(Color.parseColor(str6));
        this.w.setBackgroundColor(Color.parseColor(str3));
        this.h.setVisibility(this.v.j ? 0 : 8);
        k0(this.h, cVar2, str8);
        String str10 = this.v.b;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str10)) {
            this.x.setBackgroundColor(Color.parseColor(str10));
        }
        if (this.t.size() > 0) {
            this.d.setText(((com.onetrust.otpublishers.headless.UI.DataModels.b) this.t.get(this.p)).b);
            this.a.setText(((com.onetrust.otpublishers.headless.UI.DataModels.b) this.t.get(this.p)).b);
            this.i = new com.onetrust.otpublishers.headless.UI.adapter.d0(((com.onetrust.otpublishers.headless.UI.DataModels.b) this.t.get(this.p)).f, "customPrefOptionType", ((com.onetrust.otpublishers.headless.UI.DataModels.b) this.t.get(this.p)).d, this.q, this.r, str5, this.v);
        } else if (this.s.size() > 0) {
            this.d.setText(((com.onetrust.otpublishers.headless.UI.DataModels.e) this.s.get(this.p)).a);
            this.a.setText(((com.onetrust.otpublishers.headless.UI.DataModels.e) this.s.get(this.p)).a);
            this.i = new com.onetrust.otpublishers.headless.UI.adapter.d0(((com.onetrust.otpublishers.headless.UI.DataModels.e) this.s.get(this.p)).b, "topicOptionType", BuildConfig.VERSION_NAME, this.q, this.r, str5, this.v);
        }
        this.e.setAdapter(this.i);
        return viewInflate;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.l*/.onDestroyView();
    }
}

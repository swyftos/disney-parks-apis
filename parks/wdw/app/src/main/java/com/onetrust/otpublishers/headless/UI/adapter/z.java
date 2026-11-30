package com.onetrust.otpublishers.headless.UI.adapter;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.UI.fragment.e2;
import com.onetrust.otpublishers.headless.UI.fragment.i2;
import java.util.ArrayList;
import java.util.Objects;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public final class z extends RecyclerView.h<a> implements com.onetrust.otpublishers.headless.UI.a {
    public final e2 a;
    public final String b;
    public final Context c;
    public final String d;
    public final String e;
    public final com.onetrust.otpublishers.headless.Internal.Helper.p f;
    public final ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.b> g;
    public final com.onetrust.otpublishers.headless.UI.UIProperty.c0 h;
    public final boolean i;
    public final com.onetrust.otpublishers.headless.UI.UIProperty.z j;

    public static class a extends RecyclerView.g0 {
        public final TextView a;
        public final TextView b;
        public final LinearLayout c;

        public a(View view) {
            super(view);
            this.b = (TextView) view.findViewById(mi0.d.item_title);
            this.a = (TextView) view.findViewById(mi0.d.item_status);
            this.c = (LinearLayout) view.findViewById(mi0.d.main_layout);
        }
    }

    public z(Context context, ArrayList arrayList, String str, String str2, com.onetrust.otpublishers.headless.UI.UIProperty.z zVar, String str3, e2 e2Var, com.onetrust.otpublishers.headless.Internal.Helper.p pVar, boolean z) {
        this.c = context;
        this.g = arrayList;
        this.e = str;
        this.d = str2;
        this.b = str3;
        this.j = zVar;
        this.a = e2Var;
        this.f = pVar;
        this.i = z;
        try {
            this.h = new com.onetrust.otpublishers.headless.UI.UIProperty.d0(context).d(pVar, com.onetrust.otpublishers.headless.UI.Helper.m.a(context, null));
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("error in parsing ucp data "), 6, "OneTrust");
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        e2 e2Var = this.a;
        if (e2Var != null) {
            e2Var.a(i);
        }
    }

    public final void b0(final a aVar) {
        com.onetrust.otpublishers.headless.UI.DataModels.b bVar = this.g.get(aVar.getAdapterPosition());
        String str = this.j.I.c;
        String str2 = this.b;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            str = str2;
        }
        TextView textView = aVar.b;
        String str3 = bVar.b;
        if (str3 != null) {
            textView.setText(str3);
        }
        if (str != null) {
            textView.setTextColor(Color.parseColor(str));
        }
        TextView textView2 = aVar.b;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.j.A;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.a.b)) {
            textView2.setTextSize(Float.parseFloat(cVar.a.b));
        }
        TextView textView3 = aVar.a;
        String str4 = this.h.b;
        if (str4 != null) {
            textView3.setText(str4);
        }
        if (str != null) {
            textView3.setTextColor(Color.parseColor(str));
        }
        TextView textView4 = aVar.a;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.j.A;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar2.a.b)) {
            textView4.setTextSize(Float.parseFloat(cVar2.a.b));
        }
        String str5 = this.j.h;
        String str6 = this.b;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str5)) {
            str5 = str6;
        }
        if (str5 != null) {
            com.onetrust.otpublishers.headless.UI.Helper.j.d(aVar.a, str5);
        }
        final i2 i2Var = new i2();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
        i2Var.setArguments(bundle);
        aVar.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.c0(i2Var, aVar, view);
            }
        });
    }

    public final void c0(i2 i2Var, a aVar, View view) {
        if (i2Var.isAdded()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("CUSTOM_PREF_ARRAY", this.g);
        bundle.putString("ITEM_LABEL", this.e);
        bundle.putString("ITEM_DESC", this.d);
        bundle.putInt("ITEM_POSITION", aVar.getAdapterPosition());
        bundle.putString("DESC_TEXT_COLOR", this.b);
        bundle.putString("TITLE_TEXT_COLOR", null);
        bundle.putBoolean("PURPOSE_TOGGLE_STATE", this.i);
        i2Var.setArguments(bundle);
        i2Var.q = this.f;
        androidx.fragment.app.r rVar = this.c;
        Objects.requireNonNull(rVar);
        i2Var.show(rVar.getSupportFragmentManager(), OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
    }

    public final int getItemCount() {
        return this.g.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        b0((a) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_uc_purposes_item_list, viewGroup, false));
    }
}

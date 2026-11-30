package com.onetrust.otpublishers.headless.UI.adapter;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.O;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.UIProperty.x;
import com.onetrust.otpublishers.headless.UI.UIProperty.y;
import java.util.ArrayList;
import java.util.Objects;
import org.json.JSONException;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class k extends RecyclerView.Adapter<a> implements com.onetrust.otpublishers.headless.UI.a {
    public final com.onetrust.otpublishers.headless.UI.fragment.s a;
    public final String b;
    public final Context c;
    public final String d;
    public final String e;
    public final O f;
    public final ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.b> g;
    public final x h;
    public final boolean i;
    public final u j;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final LinearLayout c;

        public a(View view) {
            super(view);
            this.b = (TextView) view.findViewById(R.id.item_title);
            this.a = (TextView) view.findViewById(R.id.item_status);
            this.c = (LinearLayout) view.findViewById(R.id.main_layout);
        }
    }

    public k(Context context, ArrayList arrayList, String str, String str2, u uVar, String str3, com.onetrust.otpublishers.headless.UI.fragment.s sVar, O o, boolean z) {
        this.c = context;
        this.g = arrayList;
        this.e = str;
        this.d = str2;
        this.b = str3;
        this.j = uVar;
        this.a = sVar;
        this.f = o;
        this.i = z;
        try {
            this.h = new y(context).a(o, com.onetrust.otpublishers.headless.UI.Helper.n.a(context, (OTConfiguration) null));
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error in parsing ucp data "), 6, "OneTrust");
        }
    }

    public final void a(final a aVar) {
        com.onetrust.otpublishers.headless.UI.DataModels.b bVar = this.g.get(aVar.getAdapterPosition());
        String str = this.j.I.c;
        String str2 = this.b;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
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
        C c = this.j.A;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.a.b)) {
            textView2.setTextSize(Float.parseFloat(c.a.b));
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
        C c2 = this.j.A;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c2.a.b)) {
            textView4.setTextSize(Float.parseFloat(c2.a.b));
        }
        String str5 = this.j.h;
        String str6 = this.b;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str5)) {
            str5 = str6;
        }
        if (str5 != null) {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(aVar.a, str5);
        }
        final com.onetrust.otpublishers.headless.UI.fragment.t tVar = new com.onetrust.otpublishers.headless.UI.fragment.t();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
        tVar.setArguments(bundle);
        aVar.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.k$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(tVar, aVar, view);
            }
        });
    }

    public final int getItemCount() {
        return this.g.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_uc_purposes_item_list, viewGroup, false));
    }

    public final void a(com.onetrust.otpublishers.headless.UI.fragment.t tVar, a aVar, View view) {
        if (tVar.isAdded()) {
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
        tVar.setArguments(bundle);
        tVar.q = this.f;
        tVar.show(((FragmentActivity) Objects.requireNonNull(this.c)).getSupportFragmentManager(), OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        com.onetrust.otpublishers.headless.UI.fragment.s sVar = this.a;
        if (sVar != null) {
            sVar.a(i);
        }
    }
}

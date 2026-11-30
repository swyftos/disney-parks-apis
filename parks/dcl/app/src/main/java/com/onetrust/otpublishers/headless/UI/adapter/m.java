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
import com.onetrust.otpublishers.headless.Internal.Helper.z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.w;
import com.onetrust.otpublishers.headless.UI.UIProperty.x;
import java.util.ArrayList;
import java.util.Objects;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class m extends RecyclerView.Adapter<a> implements com.onetrust.otpublishers.headless.UI.a {
    public String a;
    public Context b;
    public String c;
    public String d;
    public ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.e> e;
    public final com.onetrust.otpublishers.headless.UI.a f;
    public z g;
    public x h;
    public w i;
    public boolean j;
    public OTConfiguration k;
    public com.onetrust.otpublishers.headless.UI.UIProperty.t l;

    public static class a extends RecyclerView.ViewHolder {
        public TextView a;
        public TextView b;
        public LinearLayout c;

        public a(View view) {
            super(view);
            this.b = (TextView) view.findViewById(R$id.item_title);
            this.a = (TextView) view.findViewById(R$id.item_status);
            this.c = (LinearLayout) view.findViewById(R$id.main_layout);
        }
    }

    public m(Context context, ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.e> arrayList, String str, String str2, com.onetrust.otpublishers.headless.UI.UIProperty.t tVar, String str3, com.onetrust.otpublishers.headless.UI.a aVar, z zVar, boolean z, OTConfiguration oTConfiguration) {
        this.b = context;
        this.e = arrayList;
        this.d = str;
        this.c = str2;
        this.a = str3;
        this.l = tVar;
        this.f = aVar;
        this.g = zVar;
        this.j = z;
        try {
            this.h = new x(context);
            this.i = this.h.a(this.g, com.onetrust.otpublishers.headless.UI.Helper.f.a(this.b, oTConfiguration));
        } catch (JSONException e) {
            OTLogger.b("OneTrust", "error in parsing ucp data " + e.getMessage());
        }
        this.k = oTConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.onetrust.otpublishers.headless.UI.fragment.m mVar, a aVar, View view) {
        if (mVar.isAdded()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("TOPIC_PREF_ARRAY", this.e);
        bundle.putString("ITEM_LABEL", this.d);
        bundle.putString("ITEM_DESC", this.c);
        bundle.putInt("ITEM_POSITION", aVar.getAdapterPosition());
        bundle.putString("DESC_TEXT_COLOR", this.a);
        bundle.putString("TITLE_TEXT_COLOR", this.a);
        bundle.putBoolean("PURPOSE_TOGGLE_STATE", this.j);
        mVar.setArguments(bundle);
        mVar.r = this.g;
        mVar.k = this.f;
        FragmentActivity fragmentActivity = (FragmentActivity) this.b;
        Objects.requireNonNull(fragmentActivity);
        mVar.show(fragmentActivity.getSupportFragmentManager(), OTFragmentTags.OT_CONSENT_PREF_FRAGMENT_TAG);
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public void a(int i) {
        com.onetrust.otpublishers.headless.UI.a aVar = this.f;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_uc_purposes_item_list, viewGroup, false));
    }

    public void a(final a aVar) {
        com.onetrust.otpublishers.headless.UI.DataModels.e eVar = this.e.get(aVar.getAdapterPosition());
        String str = this.l.t.c;
        String str2 = this.a;
        if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            str = str2;
        }
        TextView textView = aVar.b;
        String str3 = eVar.a;
        if (str3 != null) {
            textView.setText(str3);
        }
        if (str != null) {
            textView.setTextColor(Color.parseColor(str));
        }
        TextView textView2 = aVar.b;
        b0 b0Var = this.l.l;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var.a.b)) {
            textView2.setTextSize(Float.parseFloat(b0Var.a.b));
        }
        TextView textView3 = aVar.a;
        String str4 = this.i.b;
        if (str4 != null) {
            textView3.setText(str4);
        }
        if (str != null) {
            textView3.setTextColor(Color.parseColor(str));
        }
        TextView textView4 = aVar.a;
        b0 b0Var2 = this.l.l;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var2.a.b)) {
            textView4.setTextSize(Float.parseFloat(b0Var2.a.b));
        }
        String str5 = this.l.g;
        String str6 = this.a;
        if (com.onetrust.otpublishers.headless.Internal.b.c(str5)) {
            str5 = str6;
        }
        if (str5 != null) {
            com.onetrust.otpublishers.headless.UI.Helper.d.a(aVar.a, str5);
        }
        OTConfiguration oTConfiguration = this.k;
        final com.onetrust.otpublishers.headless.UI.fragment.m mVar = new com.onetrust.otpublishers.headless.UI.fragment.m();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_CONSENT_PREF_FRAGMENT_TAG);
        mVar.setArguments(bundle);
        mVar.w = oTConfiguration;
        aVar.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.m$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(mVar, aVar, view);
            }
        });
    }
}

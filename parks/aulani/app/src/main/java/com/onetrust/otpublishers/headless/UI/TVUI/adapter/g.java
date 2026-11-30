package com.onetrust.otpublishers.headless.UI.TVUI.adapter;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.C0154d;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.O;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class g extends RecyclerView.Adapter<a> {
    public final O a;
    public final JSONArray b;
    public final String c;
    public ArrayList d;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final CheckBox b;
        public final LinearLayout c;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.ot_tv_filter_purpose);
            this.b = (CheckBox) view.findViewById(R.id.ot_tv_filter_item_cb);
            this.c = (LinearLayout) view.findViewById(R.id.ot_tv_filter_item_card);
        }
    }

    public g(JSONArray jSONArray, String str, ArrayList arrayList, O o) {
        new ArrayList();
        this.b = jSONArray;
        this.c = str;
        this.a = o;
        this.d = arrayList;
    }

    public final void a(final a aVar) {
        boolean z = false;
        aVar.setIsRecyclable(false);
        try {
            final com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
            JSONObject jSONObject = this.b.getJSONObject(aVar.getAdapterPosition());
            aVar.a.setText(jSONObject.optString("GroupName"));
            final String strOptString = jSONObject.optString("CustomGroupId", "");
            for (int i = 0; i < this.d.size(); i++) {
                if (((String) this.d.get(i)).trim().equals(strOptString)) {
                    z = true;
                    break;
                }
            }
            aVar.b.setChecked(z);
            final String strA = cVarB.a();
            aVar.c.setBackgroundColor(Color.parseColor(strA));
            aVar.a.setTextColor(Color.parseColor(this.c));
            a(aVar.b, Color.parseColor(this.c));
            aVar.c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.g$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z2) {
                    this.f$0.a(aVar, cVarB, strA, view, z2);
                }
            });
            aVar.c.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.g$$ExternalSyntheticLambda1
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                    return g.a(aVar, view, i2, keyEvent);
                }
            });
            aVar.c.setAccessibilityDelegate(new f(aVar));
            aVar.b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.g$$ExternalSyntheticLambda2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                    this.f$0.a(aVar, strOptString, compoundButton, z2);
                }
            });
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while parsing "), 6, "OneTrust");
        }
    }

    public final int getItemCount() {
        return this.b.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_tv_purpose_filter_item, viewGroup, false));
    }

    public final void a(a aVar, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar, String str, View view, boolean z) {
        if (z) {
            aVar.b.setImportantForAccessibility(1);
            aVar.c.setBackgroundColor(Color.parseColor(cVar.j.N.i));
            aVar.a.setTextColor(Color.parseColor(cVar.j.N.j));
            a(aVar.b, Color.parseColor(cVar.j.N.j));
            return;
        }
        aVar.b.setImportantForAccessibility(2);
        aVar.c.setBackgroundColor(Color.parseColor(str));
        aVar.a.setTextColor(Color.parseColor(this.c));
        a(aVar.b, Color.parseColor(this.c));
    }

    public static /* synthetic */ boolean a(a aVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        CheckBox checkBox = aVar.b;
        checkBox.setChecked(!checkBox.isChecked());
        return false;
    }

    public final void a(a aVar, String str, CompoundButton compoundButton, boolean z) {
        if (aVar.b.isChecked()) {
            if (this.d.contains(str)) {
                return;
            }
            this.d.add(str);
            this.a.g = this.d;
            C0154d.a("Purposes Added : ", 4, str, "OneTrust");
            return;
        }
        this.d.remove(str);
        this.a.g = this.d;
        C0154d.a("Purposes Removed : ", 4, str, "OneTrust");
    }

    public static void a(CheckBox checkBox, int i) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{android.R.attr.state_checked}, new int[0]}, new int[]{i, i}));
    }
}

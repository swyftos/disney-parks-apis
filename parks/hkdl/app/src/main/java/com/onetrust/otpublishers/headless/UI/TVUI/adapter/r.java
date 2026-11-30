package com.onetrust.otpublishers.headless.UI.TVUI.adapter;

import android.R;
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
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.c1;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class r extends RecyclerView.h<a> {
    public final c1 a;
    public final JSONArray b;
    public final String c;
    public ArrayList d;

    public static class a extends RecyclerView.f0 {
        public final TextView a;
        public final CheckBox b;
        public final LinearLayout c;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(nh0.d.Q3);
            this.b = (CheckBox) view.findViewById(nh0.d.N3);
            this.c = (LinearLayout) view.findViewById(nh0.d.M3);
        }
    }

    public r(JSONArray jSONArray, String str, ArrayList arrayList, c1 c1Var) {
        new ArrayList();
        this.b = jSONArray;
        this.c = str;
        this.a = c1Var;
        this.d = arrayList;
    }

    public static void I(CheckBox checkBox, int i) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i, i}));
    }

    public static /* synthetic */ boolean M(a aVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        CheckBox checkBox = aVar.b;
        checkBox.setChecked(!checkBox.isChecked());
        return false;
    }

    public final void J(final a aVar) {
        boolean z = false;
        aVar.setIsRecyclable(false);
        try {
            final com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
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
            final String strA = cVarH.a();
            aVar.c.setBackgroundColor(Color.parseColor(strA));
            aVar.a.setTextColor(Color.parseColor(this.c));
            I(aVar.b, Color.parseColor(this.c));
            aVar.c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.o
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z2) {
                    this.a.K(aVar, cVarH, strA, view, z2);
                }
            });
            aVar.c.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.p
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                    return r.M(aVar, view, i2, keyEvent);
                }
            });
            aVar.c.setAccessibilityDelegate(new n(aVar));
            aVar.b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.q
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                    this.a.L(aVar, strOptString, compoundButton, z2);
                }
            });
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("error while parsing "), 6, "OneTrust");
        }
    }

    public final void K(a aVar, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar, String str, View view, boolean z) {
        if (z) {
            aVar.b.setImportantForAccessibility(1);
            aVar.c.setBackgroundColor(Color.parseColor(cVar.j.N.i));
            aVar.a.setTextColor(Color.parseColor(cVar.j.N.j));
            I(aVar.b, Color.parseColor(cVar.j.N.j));
            return;
        }
        aVar.b.setImportantForAccessibility(2);
        aVar.c.setBackgroundColor(Color.parseColor(str));
        aVar.a.setTextColor(Color.parseColor(this.c));
        I(aVar.b, Color.parseColor(this.c));
    }

    public final void L(a aVar, String str, CompoundButton compoundButton, boolean z) {
        if (!aVar.b.isChecked()) {
            this.d.remove(str);
            this.a.g = this.d;
            com.onetrust.otpublishers.headless.Internal.Helper.w.a("Purposes Removed : ", 4, str, "OneTrust");
            return;
        }
        if (this.d.contains(str)) {
            return;
        }
        this.d.add(str);
        this.a.g = this.d;
        com.onetrust.otpublishers.headless.Internal.Helper.w.a("Purposes Added : ", 4, str, "OneTrust");
    }

    public final int getItemCount() {
        return this.b.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i) {
        J((a) f0Var);
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.J, viewGroup, false));
    }
}

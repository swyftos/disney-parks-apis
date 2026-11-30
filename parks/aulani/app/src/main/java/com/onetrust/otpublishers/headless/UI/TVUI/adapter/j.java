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
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.k0;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class j extends RecyclerView.Adapter<a> {
    public final k0 a;
    public final JSONArray b;
    public final String c;
    public HashMap d;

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

    public j(JSONArray jSONArray, String str, HashMap map, k0 k0Var) {
        this.d = new HashMap();
        this.b = jSONArray;
        this.c = str;
        this.a = k0Var;
        this.d = new HashMap(map);
    }

    public final void a(final a aVar) {
        boolean zContainsKey = false;
        aVar.setIsRecyclable(false);
        try {
            final com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
            JSONObject jSONObject = this.b.getJSONObject(aVar.getAdapterPosition());
            aVar.a.setText(jSONObject.getString("GroupName"));
            final String strOptString = jSONObject.optString("CustomGroupId", "");
            OTLogger.a("OneTrust", 4, "Purposes to pass on apply filters : " + this.d);
            if (this.d != null) {
                OTLogger.a("OneTrust", 4, "Purposes to pass on apply filters : " + this.d);
                zContainsKey = this.d.containsKey(strOptString);
            }
            aVar.b.setChecked(zContainsKey);
            final String strA = cVarB.a();
            aVar.c.setBackgroundColor(Color.parseColor(strA));
            aVar.a.setTextColor(Color.parseColor(this.c));
            a(aVar.b, Color.parseColor(this.c));
            aVar.c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.j$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.a(aVar, cVarB, strA, view, z);
                }
            });
            aVar.c.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.j$$ExternalSyntheticLambda1
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    return j.a(aVar, view, i, keyEvent);
                }
            });
            aVar.c.setAccessibilityDelegate(new i(aVar));
            final String string = jSONObject.getString("Type");
            aVar.b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.j$$ExternalSyntheticLambda2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    this.f$0.a(aVar, strOptString, string, compoundButton, z);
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
        aVar.c.setBackgroundColor(Color.parseColor(str));
        aVar.b.setImportantForAccessibility(2);
        aVar.a.setTextColor(Color.parseColor(this.c));
        a(aVar.b, Color.parseColor(this.c));
    }

    public static /* synthetic */ boolean a(a aVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21 || com.onetrust.otpublishers.headless.accessibility.a.c(view.getContext())) {
            return false;
        }
        CheckBox checkBox = aVar.b;
        checkBox.setChecked(!checkBox.isChecked());
        return false;
    }

    public final void a(a aVar, String str, String str2, CompoundButton compoundButton, boolean z) {
        if (aVar.b.isChecked()) {
            if (this.d.containsKey(str)) {
                return;
            }
            this.d.put(str, str2);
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

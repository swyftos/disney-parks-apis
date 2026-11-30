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
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.h3;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class z extends RecyclerView.h<a> {
    public final h3 a;
    public final JSONArray b;
    public final String c;
    public HashMap d;

    public static class a extends RecyclerView.g0 {
        public final TextView a;
        public final CheckBox b;
        public final LinearLayout c;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(mi0.d.ot_tv_filter_purpose);
            this.b = (CheckBox) view.findViewById(mi0.d.ot_tv_filter_item_cb);
            this.c = (LinearLayout) view.findViewById(mi0.d.ot_tv_filter_item_card);
        }
    }

    public z(JSONArray jSONArray, String str, HashMap map, h3 h3Var) {
        this.d = new HashMap();
        this.b = jSONArray;
        this.c = str;
        this.a = h3Var;
        this.d = new HashMap(map);
    }

    public static void b0(CheckBox checkBox, int i) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i, i}));
    }

    public static /* synthetic */ boolean f0(a aVar, View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21 || com.onetrust.otpublishers.headless.accessibility.d.m(view.getContext())) {
            return false;
        }
        CheckBox checkBox = aVar.b;
        checkBox.setChecked(!checkBox.isChecked());
        return false;
    }

    public final void c0(final a aVar) {
        boolean zContainsKey = false;
        aVar.setIsRecyclable(false);
        try {
            final com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
            JSONObject jSONObject = this.b.getJSONObject(aVar.getAdapterPosition());
            aVar.a.setText(jSONObject.getString("GroupName"));
            final String strOptString = jSONObject.optString("CustomGroupId", "");
            OTLogger.a("OneTrust", 4, "Purposes to pass on apply filters : " + this.d);
            if (this.d != null) {
                OTLogger.a("OneTrust", 4, "Purposes to pass on apply filters : " + this.d);
                zContainsKey = this.d.containsKey(strOptString);
            }
            aVar.b.setChecked(zContainsKey);
            final String strA = cVarH.a();
            aVar.c.setBackgroundColor(Color.parseColor(strA));
            aVar.a.setTextColor(Color.parseColor(this.c));
            b0(aVar.b, Color.parseColor(this.c));
            aVar.c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.w
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.a.d0(aVar, cVarH, strA, view, z);
                }
            });
            aVar.c.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.x
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    return z.f0(aVar, view, i, keyEvent);
                }
            });
            aVar.c.setAccessibilityDelegate(new v(aVar));
            final String string = jSONObject.getString(LSEventsConstantsKt.TYPE);
            aVar.b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.adapter.y
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    this.a.e0(aVar, strOptString, string, compoundButton, z);
                }
            });
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("error while parsing "), 6, "OneTrust");
        }
    }

    public final void d0(a aVar, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar, String str, View view, boolean z) {
        if (z) {
            aVar.b.setImportantForAccessibility(1);
            aVar.c.setBackgroundColor(Color.parseColor(cVar.j.N.i));
            aVar.a.setTextColor(Color.parseColor(cVar.j.N.j));
            b0(aVar.b, Color.parseColor(cVar.j.N.j));
            return;
        }
        aVar.c.setBackgroundColor(Color.parseColor(str));
        aVar.b.setImportantForAccessibility(2);
        aVar.a.setTextColor(Color.parseColor(this.c));
        b0(aVar.b, Color.parseColor(this.c));
    }

    public final void e0(a aVar, String str, String str2, CompoundButton compoundButton, boolean z) {
        if (!aVar.b.isChecked()) {
            this.d.remove(str);
            this.a.g = this.d;
            com.onetrust.otpublishers.headless.Internal.Helper.w.a("Purposes Removed : ", 4, str, "OneTrust");
            return;
        }
        if (this.d.containsKey(str)) {
            return;
        }
        this.d.put(str, str2);
        this.a.g = this.d;
        com.onetrust.otpublishers.headless.Internal.Helper.w.a("Purposes Added : ", 4, str, "OneTrust");
    }

    public final int getItemCount() {
        return this.b.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        c0((a) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_tv_purpose_filter_item, viewGroup, false));
    }
}

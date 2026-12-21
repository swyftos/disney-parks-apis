package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.R;
import android.content.Context;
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
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class g extends RecyclerView.Adapter<b> {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final JSONArray a;
    public final String b;
    public final Z c;
    public HashMap d;
    public final u e;

    public static final class a {
        public static final void a(Z z, HashMap map) {
            int i = g.$r8$clinit;
            z.getClass();
            Intrinsics.checkNotNullParameter(map, "updatedPurposes");
            z.e = map;
        }
    }

    public static final class b extends RecyclerView.ViewHolder {
        public final TextView a;
        public final CheckBox b;
        public final LinearLayout c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R$id.ot_tv_filter_purpose);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.ot_tv_filter_item_cb);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (CheckBox) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.ot_tv_filter_item_card);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (LinearLayout) viewFindViewById3;
        }

        public final LinearLayout a() {
            return this.c;
        }

        public final CheckBox b() {
            return this.b;
        }

        public final TextView c() {
            return this.a;
        }
    }

    public g(JSONArray jSONArray, String str, Map map, Z z, u uVar) {
        Intrinsics.checkNotNullParameter(jSONArray, "filterItems");
        Intrinsics.checkNotNullParameter(str, "pcTextColor");
        Intrinsics.checkNotNullParameter(map, "selectedMap");
        Intrinsics.checkNotNullParameter(z, "itemListener");
        this.a = jSONArray;
        this.b = str;
        this.c = z;
        this.d = new HashMap();
        this.d = new HashMap(map);
        this.e = uVar;
    }

    public final void a(final b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        bVar.setIsRecyclable(false);
        try {
            JSONObject jSONObject = this.a.getJSONObject(bVar.getAdapterPosition());
            bVar.c().setText(jSONObject.getString("GroupName"));
            final String strOptString = jSONObject.optString("CustomGroupId", "");
            bVar.b().setChecked(a().containsKey(strOptString));
            u uVar = this.e;
            final String strD = uVar != null ? uVar.d() : null;
            bVar.a().setBackgroundColor(Color.parseColor(strD));
            bVar.c().setTextColor(Color.parseColor(this.b));
            a(bVar.b(), Color.parseColor(this.b));
            bVar.a().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    g.a(bVar, this, strD, view, z);
                }
            });
            bVar.a().setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g$$ExternalSyntheticLambda1
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    return g.a(bVar, view, i, keyEvent);
                }
            });
            bVar.a().setAccessibilityDelegate(new h(bVar));
            final String string = jSONObject.getString("Type");
            bVar.b().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g$$ExternalSyntheticLambda2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    g.a(bVar, this, strOptString, string, compoundButton, z);
                }
            });
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "error while parsing " + e.getMessage());
        }
    }

    public final int getItemCount() {
        return this.a.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((b) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_tv_purpose_filter_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }

    public static final boolean a(b bVar, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 21) {
            return false;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (com.onetrust.otpublishers.headless.accessibility.a.d(context)) {
            return false;
        }
        CheckBox checkBox = bVar.b;
        checkBox.setChecked(!checkBox.isChecked());
        return false;
    }

    public static final void a(b bVar, g gVar, String str, String str2, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(gVar, "this$0");
        if (bVar.b().isChecked()) {
            if (gVar.d.containsKey(str)) {
                return;
            }
            HashMap map = gVar.d;
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNull(str2);
            map.put(str, str2);
            a.a(gVar.c, gVar.d);
            OTLogger.d("OneTrust", "Purposes Added : " + str);
            return;
        }
        gVar.d.remove(str);
        a.a(gVar.c, gVar.d);
        OTLogger.d("OneTrust", "Purposes Removed : " + str);
    }

    public static final void a(b bVar, g gVar, String str, View view, boolean z) {
        C0150c c0150c;
        C0150c c0150c2;
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(gVar, "this$0");
        if (z) {
            bVar.b.setImportantForAccessibility(1);
            u uVar = gVar.e;
            String str2 = null;
            String str3 = (uVar == null || (c0150c2 = uVar.L) == null) ? null : c0150c2.i;
            if (uVar != null && (c0150c = uVar.L) != null) {
                str2 = c0150c.j;
            }
            bVar.c.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str3));
            bVar.a.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str2));
            a(bVar.b, com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str2));
            return;
        }
        bVar.c.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, str));
        bVar.b.setImportantForAccessibility(2);
        bVar.a.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, gVar.b));
        a(bVar.b, com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, gVar.b));
    }

    public final HashMap a() {
        OTLogger.d("OneTrust", "Purposes to pass on apply filters : " + this.d);
        return this.d;
    }

    public static void a(CheckBox checkBox, int i) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i, i}));
    }
}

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
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.b2;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends RecyclerView.h<b> {
    public static final /* synthetic */ int f = 0;

    @NotNull
    public final JSONArray a;

    @NotNull
    public final String b;

    @NotNull
    public final b2 c;

    @NotNull
    public HashMap d;

    @Nullable
    public final com.onetrust.otpublishers.headless.UI.UIProperty.z e;

    public static final class a {
        public static final void a(b2 b2Var, HashMap map) {
            int i = w.f;
            b2Var.getClass();
            Intrinsics.checkNotNullParameter(map, "updatedPurposes");
            b2Var.e = map;
        }
    }

    public static final class b extends RecyclerView.g0 {

        @NotNull
        public final TextView a;

        @NotNull
        public final CheckBox b;

        @NotNull
        public final LinearLayout c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.ot_tv_filter_purpose);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(mi0.d.ot_tv_filter_item_cb);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (CheckBox) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(mi0.d.ot_tv_filter_item_card);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (LinearLayout) viewFindViewById3;
        }

        @NotNull
        public final LinearLayout c() {
            return this.c;
        }

        @NotNull
        public final CheckBox d() {
            return this.b;
        }

        @NotNull
        public final TextView e() {
            return this.a;
        }
    }

    public w(@NotNull JSONArray jSONArray, @NotNull String str, @NotNull Map map, @NotNull b2 b2Var, @Nullable com.onetrust.otpublishers.headless.UI.UIProperty.z zVar) {
        Intrinsics.checkNotNullParameter(jSONArray, "filterItems");
        Intrinsics.checkNotNullParameter(str, "pcTextColor");
        Intrinsics.checkNotNullParameter(map, "selectedMap");
        Intrinsics.checkNotNullParameter(b2Var, "itemListener");
        this.a = jSONArray;
        this.b = str;
        this.c = b2Var;
        this.d = new HashMap();
        this.d = new HashMap(map);
        this.e = zVar;
    }

    public static void c0(CheckBox checkBox, int i) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i, i}));
    }

    public static final void e0(b bVar, w wVar, String str, View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2;
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(wVar, "this$0");
        if (!z) {
            bVar.c.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, str));
            bVar.b.setImportantForAccessibility(2);
            bVar.a.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, wVar.b));
            c0(bVar.b, com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, wVar.b));
            return;
        }
        bVar.b.setImportantForAccessibility(1);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = wVar.e;
        String str2 = null;
        String str3 = (zVar == null || (hVar2 = zVar.N) == null) ? null : hVar2.i;
        if (zVar != null && (hVar = zVar.N) != null) {
            str2 = hVar.j;
        }
        bVar.c.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, str3));
        bVar.a.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, str2));
        c0(bVar.b, com.onetrust.otpublishers.headless.cmp.ui.b.b(0, str2));
    }

    public static final void f0(b bVar, w wVar, String str, String str2, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(wVar, "this$0");
        if (!bVar.d().isChecked()) {
            wVar.d.remove(str);
            a.a(wVar.c, wVar.d);
            OTLogger.h("OneTrust", "Purposes Removed : " + str);
            return;
        }
        if (wVar.d.containsKey(str)) {
            return;
        }
        HashMap map = wVar.d;
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(str2);
        map.put(str, str2);
        a.a(wVar.c, wVar.d);
        OTLogger.h("OneTrust", "Purposes Added : " + str);
    }

    public static final boolean g0(b bVar, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (com.onetrust.otpublishers.headless.accessibility.d.m(context)) {
            return false;
        }
        CheckBox checkBox = bVar.b;
        checkBox.setChecked(!checkBox.isChecked());
        return false;
    }

    @NotNull
    public final HashMap b0() {
        OTLogger.h("OneTrust", "Purposes to pass on apply filters : " + this.d);
        return this.d;
    }

    public final void d0(@NotNull final b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        bVar.setIsRecyclable(false);
        try {
            JSONObject jSONObject = this.a.getJSONObject(bVar.getAdapterPosition());
            bVar.e().setText(jSONObject.getString("GroupName"));
            final String strOptString = jSONObject.optString("CustomGroupId", "");
            bVar.d().setChecked(b0().containsKey(strOptString));
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.e;
            final String strQ = zVar != null ? zVar.q() : null;
            bVar.c().setBackgroundColor(Color.parseColor(strQ));
            bVar.e().setTextColor(Color.parseColor(this.b));
            c0(bVar.d(), Color.parseColor(this.b));
            bVar.c().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.t
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    w.e0(bVar, this, strQ, view, z);
                }
            });
            bVar.c().setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.u
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    return w.g0(bVar, view, i, keyEvent);
                }
            });
            bVar.c().setAccessibilityDelegate(new x(bVar));
            final String string = jSONObject.getString(LSEventsConstantsKt.TYPE);
            bVar.d().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.v
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    w.f0(bVar, this, strOptString, string, compoundButton, z);
                }
            });
        } catch (JSONException e) {
            OTLogger.g("OneTrust", "error while parsing " + e.getMessage());
        }
    }

    public final int getItemCount() {
        return this.a.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        d0((b) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_tv_purpose_filter_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }
}

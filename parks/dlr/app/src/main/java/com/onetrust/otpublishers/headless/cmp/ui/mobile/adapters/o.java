package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.UI.UIProperty.e0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class o extends RecyclerView.h<b> {
    public static final /* synthetic */ int h = 0;

    @NotNull
    public final JSONArray a;

    @NotNull
    public final String b;

    @Nullable
    public final e0 c;

    @Nullable
    public final OTConfiguration d;

    @NotNull
    public final String e;

    @Nullable
    public final JSONObject f;

    @Nullable
    public final String g;

    public static final class a {
        public static final void a(TextView textView, String str) {
            int i = o.h;
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            Intrinsics.checkNotNullExpressionValue(compoundDrawablesRelative, "getCompoundDrawablesRelative(...)");
            for (Drawable drawable : compoundDrawablesRelative) {
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
                }
            }
        }
    }

    public static final class b extends RecyclerView.g0 {

        @NotNull
        public final TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(tg0.d.r7);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
        }

        @NotNull
        public final TextView c() {
            return this.a;
        }
    }

    public o(@NotNull JSONArray jSONArray, @NotNull String str, @Nullable e0 e0Var, @Nullable OTConfiguration oTConfiguration, @Nullable JSONObject jSONObject, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TEXT_COLOR);
        Intrinsics.checkNotNullParameter(OTVendorListMode.IAB, "vendorMode");
        this.a = jSONArray;
        this.b = str;
        this.c = e0Var;
        this.d = oTConfiguration;
        this.e = OTVendorListMode.IAB;
        this.f = jSONObject;
        this.g = str2;
    }

    public final String I(b bVar, String str) throws JSONException {
        String string = this.a.getJSONObject(bVar.getAdapterPosition()).getString(str);
        if (this.f != null) {
            String strOptString = this.f.optString(this.a.getJSONObject(bVar.getAdapterPosition()).getString("id"));
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                Intrinsics.checkNotNull(strOptString);
                if (Integer.parseInt(strOptString) >= 0) {
                    string = string + " (" + strOptString + EADetailsManagerImpl.NAME_SPACER + this.g + ")";
                }
            }
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final void J(b bVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar;
        Typeface otTypeFaceMap;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar2;
        String str2;
        e0 e0Var = this.c;
        if (e0Var != null && (cVar3 = e0Var.g) != null && (nVar2 = cVar3.a) != null && (str2 = nVar2.b) != null && !com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            bVar.a.setTextSize(Float.parseFloat(str2));
        }
        e0 e0Var2 = this.c;
        if (e0Var2 != null && (cVar2 = e0Var2.g) != null && (str = cVar2.b) != null && !com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.a, str);
        }
        e0 e0Var3 = this.c;
        if (e0Var3 == null || (cVar = e0Var3.g) == null || (nVar = cVar.a) == null) {
            return;
        }
        TextView textView = bVar.a;
        OTConfiguration oTConfiguration = this.d;
        String str3 = nVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str3) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
        if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
            com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
        } else {
            textView.setTypeface(Typeface.create(nVar.a, iA));
        }
    }

    public final void K(@NotNull b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        bVar.setIsRecyclable(false);
        try {
            bVar.c().setText(I(bVar, StringsKt.equals(OTVendorListMode.GENERAL, this.e, true) ? "Name" : "name"));
            bVar.c().setTextColor(Color.parseColor(this.b));
            a.a(bVar.c(), this.b);
            if (this.c != null) {
                J(bVar);
            }
        } catch (Exception e) {
            OTLogger.g("OneTrust", "error while rendering purpose items in Vendor detail screen " + e.getMessage());
        }
    }

    public final int getItemCount() {
        return this.a.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        K((b) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(tg0.e.U, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }
}

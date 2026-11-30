package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.UI.UIProperty.e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends RecyclerView.h<a> {

    @NotNull
    public final Context a;

    @NotNull
    public final JSONArray b;

    @NotNull
    public final String c;

    @Nullable
    public final e0 d;

    @Nullable
    public final OTConfiguration e;

    @Nullable
    public final String f;

    @NotNull
    public final e0 g;

    @Nullable
    public final String h;

    @NotNull
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a i;

    public static final class a extends RecyclerView.g0 {

        @NotNull
        public final TextView a;

        @NotNull
        public final RelativeLayout b;

        @NotNull
        public final View c;

        @NotNull
        public final TextView d;

        @NotNull
        public final TextView e;

        @NotNull
        public final TextView f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.iab_illustration_purpose_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(mi0.d.iab_illustration_item_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (RelativeLayout) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(mi0.d.iab_illustration_purpose_item_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = viewFindViewById3;
            View viewFindViewById4 = view.findViewById(mi0.d.general_vendor_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(mi0.d.general_vendor_sdk_list_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.e = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(mi0.d.view_powered_by_logo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.f = (TextView) viewFindViewById6;
        }

        @NotNull
        public final TextView c() {
            return this.a;
        }

        @NotNull
        public final View d() {
            return this.c;
        }

        @NotNull
        public final RelativeLayout e() {
            return this.b;
        }

        @NotNull
        public final TextView f() {
            return this.f;
        }

        @NotNull
        public final TextView g() {
            return this.e;
        }

        @NotNull
        public final TextView h() {
            return this.d;
        }
    }

    public b(@NotNull Context context, @NotNull JSONArray jSONArray, @NotNull String str, @Nullable e0 e0Var, @Nullable OTConfiguration oTConfiguration, @NotNull e0 e0Var2, @NotNull com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TEXT_COLOR);
        Intrinsics.checkNotNullParameter(e0Var2, "uiProperty");
        Intrinsics.checkNotNullParameter(aVar, "pcData");
        this.a = context;
        this.b = jSONArray;
        this.c = str;
        this.d = e0Var;
        this.e = oTConfiguration;
        this.f = "";
        this.g = e0Var2;
        this.h = "";
        this.i = aVar;
    }

    public static void b0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.a.b)) {
            return;
        }
        com.onetrust.otpublishers.headless.cmp.constants.a.a(cVar.a.b, "uiProperty.fontProperty.fontSize");
        String str = cVar.a.b;
        if (str != null) {
            textView.setTextSize(Float.parseFloat(str));
        }
    }

    public final void c0(a aVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        Typeface otTypeFaceMap;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3;
        com.onetrust.otpublishers.headless.cmp.constants.a.a(this.d, "vendorDetailsUIProperty");
        e0 e0Var = this.d;
        if (e0Var != null && (cVar3 = e0Var.g) != null) {
            b0(aVar.a, cVar3);
        }
        e0 e0Var2 = this.d;
        if (e0Var2 != null && (cVar2 = e0Var2.g) != null && (str = cVar2.b) != null) {
            com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.a, str);
        }
        e0 e0Var3 = this.d;
        if (e0Var3 == null || (cVar = e0Var3.g) == null) {
            return;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        TextView textView = aVar.a;
        OTConfiguration oTConfiguration = this.e;
        String str2 = nVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str2) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) != null) {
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

    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(@NotNull a aVar, int i) {
        Intrinsics.checkNotNullParameter(aVar, "holder");
        aVar.setIsRecyclable(false);
        try {
            if (i == this.b.length() + 2) {
                aVar.c().setVisibility(8);
                aVar.g().setVisibility(8);
                aVar.h().setVisibility(8);
                com.onetrust.otpublishers.headless.cmp.ui.a.a(aVar.f(), this.e, this.i.b());
                return;
            }
            if (i > 1) {
                if (i == 2) {
                    aVar.d().setVisibility(8);
                }
                aVar.e().setVisibility(0);
                Context context = this.a;
                TextView textViewC = aVar.c();
                String string = this.b.getString(i - 2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.z(context, textViewC, string);
                aVar.c().setTextColor(Color.parseColor(this.c));
                if (this.d != null) {
                    c0(aVar);
                    return;
                }
                return;
            }
            if (i == 0) {
                aVar.c().setVisibility(8);
                aVar.g().setVisibility(8);
                aVar.f().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.h)) {
                    aVar.h().setVisibility(8);
                    return;
                }
                aVar.h().setVisibility(0);
                com.onetrust.otpublishers.headless.UI.Helper.m.z(this.a, aVar.h(), this.h);
                aVar.h().setTextColor(Color.parseColor(this.c));
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVarA = this.g.d().a();
                Intrinsics.checkNotNullExpressionValue(nVarA, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.r(aVar.h(), nVarA, this.e);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cVarD, "getDetailsSummaryDescriptionTextProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.h(), cVarD.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD2 = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cVarD2, "getDetailsSummaryDescriptionTextProperty(...)");
                b0(aVar.h(), cVarD2);
                return;
            }
            if (i == 1) {
                aVar.c().setVisibility(8);
                aVar.h().setVisibility(8);
                aVar.f().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.f)) {
                    aVar.g().setVisibility(8);
                    return;
                }
                aVar.g().setVisibility(0);
                aVar.g().setText(this.f);
                aVar.g().setTextColor(0);
                r0.o0(aVar.g(), true);
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVarA2 = this.g.e().a();
                Intrinsics.checkNotNullExpressionValue(nVarA2, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.r(aVar.g(), nVarA2, this.e);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarE = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cVarE, "getDetailsSummaryTitleTextProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.g(), cVarE.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarE2 = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cVarE2, "getDetailsSummaryTitleTextProperty(...)");
                b0(aVar.g(), cVarE2);
            }
        } catch (Exception e) {
            OTLogger.g("OneTrust", "error while rendering purpose items in Illustrations screen " + e.getMessage());
        }
    }

    public final int getItemCount() {
        return this.b.length() + 3;
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_iab_illustration_details_purpose_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}

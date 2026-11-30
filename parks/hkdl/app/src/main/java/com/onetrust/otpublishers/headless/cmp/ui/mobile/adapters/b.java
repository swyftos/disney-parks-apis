package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.q0;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.UI.UIProperty.e0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class b extends RecyclerView.h<a> {
    public final Context a;
    public final JSONArray b;
    public final String c;
    public final e0 d;
    public final OTConfiguration e;
    public final String f;
    public final e0 g;
    public final String h;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a i;

    public static final class a extends RecyclerView.f0 {
        public final TextView a;
        public final RelativeLayout b;
        public final View c;
        public final TextView d;
        public final TextView e;
        public final TextView f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(nh0.d.p2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(nh0.d.n2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (RelativeLayout) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(nh0.d.q2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = viewFindViewById3;
            View viewFindViewById4 = view.findViewById(nh0.d.N1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(nh0.d.U1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.e = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(nh0.d.U7);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.f = (TextView) viewFindViewById6;
        }

        public final TextView f() {
            return this.a;
        }

        public final View g() {
            return this.c;
        }

        public final RelativeLayout h() {
            return this.b;
        }

        public final TextView i() {
            return this.f;
        }

        public final TextView j() {
            return this.e;
        }

        public final TextView k() {
            return this.d;
        }
    }

    public b(Context context, JSONArray jSONArray, String str, e0 e0Var, OTConfiguration oTConfiguration, e0 e0Var2, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar) {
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

    public static void I(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.a.b)) {
            return;
        }
        com.onetrust.otpublishers.headless.cmp.constants.a.a(cVar.a.b, "uiProperty.fontProperty.fontSize");
        String str = cVar.a.b;
        if (str != null) {
            textView.setTextSize(Float.parseFloat(str));
        }
    }

    public final void J(a aVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        Typeface otTypeFaceMap;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3;
        com.onetrust.otpublishers.headless.cmp.constants.a.a(this.d, "vendorDetailsUIProperty");
        e0 e0Var = this.d;
        if (e0Var != null && (cVar3 = e0Var.g) != null) {
            I(aVar.a, cVar3);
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

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(a aVar, int i) {
        Intrinsics.checkNotNullParameter(aVar, "holder");
        aVar.setIsRecyclable(false);
        try {
            if (i == this.b.length() + 2) {
                aVar.f().setVisibility(8);
                aVar.j().setVisibility(8);
                aVar.k().setVisibility(8);
                com.onetrust.otpublishers.headless.cmp.ui.a.a(aVar.i(), this.e, this.i.b());
                return;
            }
            if (i > 1) {
                if (i == 2) {
                    aVar.g().setVisibility(8);
                }
                aVar.h().setVisibility(0);
                Context context = this.a;
                TextView textViewF = aVar.f();
                String string = this.b.getString(i - 2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.z(context, textViewF, string);
                aVar.f().setTextColor(Color.parseColor(this.c));
                if (this.d != null) {
                    J(aVar);
                    return;
                }
                return;
            }
            if (i == 0) {
                aVar.f().setVisibility(8);
                aVar.j().setVisibility(8);
                aVar.i().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.h)) {
                    aVar.k().setVisibility(8);
                    return;
                }
                aVar.k().setVisibility(0);
                com.onetrust.otpublishers.headless.UI.Helper.m.z(this.a, aVar.k(), this.h);
                aVar.k().setTextColor(Color.parseColor(this.c));
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVarA = this.g.d().a();
                Intrinsics.checkNotNullExpressionValue(nVarA, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.r(aVar.k(), nVarA, this.e);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cVarD, "getDetailsSummaryDescriptionTextProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.k(), cVarD.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD2 = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cVarD2, "getDetailsSummaryDescriptionTextProperty(...)");
                I(aVar.k(), cVarD2);
                return;
            }
            if (i == 1) {
                aVar.f().setVisibility(8);
                aVar.k().setVisibility(8);
                aVar.i().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.f)) {
                    aVar.j().setVisibility(8);
                    return;
                }
                aVar.j().setVisibility(0);
                aVar.j().setText(this.f);
                aVar.j().setTextColor(0);
                q0.m0(aVar.j(), true);
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVarA2 = this.g.e().a();
                Intrinsics.checkNotNullExpressionValue(nVarA2, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.r(aVar.j(), nVarA2, this.e);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarE = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cVarE, "getDetailsSummaryTitleTextProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.j(), cVarE.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarE2 = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cVarE2, "getDetailsSummaryTitleTextProperty(...)");
                I(aVar.j(), cVarE2);
            }
        } catch (Exception e) {
            OTLogger.g("OneTrust", "error while rendering purpose items in Illustrations screen " + e.getMessage());
        }
    }

    public final int getItemCount() {
        return this.b.length() + 3;
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.p, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}

package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.UI.UIProperty.e0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension({"SMAP\nOTCMPGeneralVendorDetailPurposeListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPGeneralVendorDetailPurposeListAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/adapters/OTCMPGeneralVendorDetailPurposeListAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n1#2:182\n*E\n"})
public final class a extends RecyclerView.h<b> {
    public static final /* synthetic */ int i = 0;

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

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.a$a, reason: collision with other inner class name */
    public static final class C0020a {
        public static final void a(TextView textView, String str) {
            int i = a.i;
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

        @NotNull
        public final TextView b;

        @NotNull
        public final TextView c;

        @NotNull
        public final TextView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.vd_purpose_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(mi0.d.general_vendor_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(mi0.d.general_vendor_sdk_list_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(mi0.d.view_powered_by_logo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
        }

        @NotNull
        public final TextView c() {
            return this.d;
        }

        @NotNull
        public final TextView d() {
            return this.c;
        }

        @NotNull
        public final TextView e() {
            return this.b;
        }

        @NotNull
        public final TextView f() {
            return this.a;
        }
    }

    public a(@NotNull Context context, @NotNull JSONArray jSONArray, @NotNull String str, @Nullable e0 e0Var, @Nullable OTConfiguration oTConfiguration, @Nullable String str2, @NotNull e0 e0Var2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TEXT_COLOR);
        Intrinsics.checkNotNullParameter(OTVendorListMode.GENERAL, "vendorMode");
        Intrinsics.checkNotNullParameter(e0Var2, "uiProperty");
        this.a = context;
        this.b = jSONArray;
        this.c = str;
        this.d = e0Var;
        this.e = oTConfiguration;
        this.f = str2;
        this.g = e0Var2;
        this.h = str3;
    }

    public static void b0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        Float floatOrNull;
        String str = cVar.a.b;
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null || (floatOrNull = StringsKt.toFloatOrNull(str)) == null) {
                return;
            }
            textView.setTextSize(floatOrNull.floatValue());
        }
    }

    public final void c0(b bVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        Typeface otTypeFaceMap;
        e0 e0Var = this.d;
        if (e0Var == null || (cVar = e0Var.g) == null) {
            return;
        }
        b0(bVar.a, cVar);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.a, cVar.b);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        TextView textView = bVar.a;
        OTConfiguration oTConfiguration = this.e;
        String str = nVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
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
    public final void onBindViewHolder(@NotNull b bVar, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        bVar.setIsRecyclable(false);
        try {
            if (i2 == this.b.length() + 2) {
                bVar.f().setVisibility(8);
                bVar.d().setVisibility(8);
                bVar.e().setVisibility(8);
                return;
            }
            if (i2 > 1) {
                bVar.f().setText(this.b.getString(i2 - 2));
                bVar.f().setTextColor(Color.parseColor(this.c));
                C0020a.a(bVar.f(), this.c);
                if (this.d != null) {
                    c0(bVar);
                    return;
                }
                return;
            }
            if (i2 == 0) {
                bVar.f().setVisibility(8);
                bVar.d().setVisibility(8);
                bVar.c().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.h)) {
                    bVar.e().setVisibility(8);
                    return;
                }
                bVar.e().setVisibility(0);
                com.onetrust.otpublishers.headless.UI.Helper.m.z(this.a, bVar.e(), this.h);
                bVar.e().setTextColor(Color.parseColor(this.c));
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVarA = this.g.d().a();
                Intrinsics.checkNotNullExpressionValue(nVarA, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.e(), nVarA, this.e);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cVarD, "getDetailsSummaryDescriptionTextProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.e(), cVarD.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD2 = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cVarD2, "getDetailsSummaryDescriptionTextProperty(...)");
                b0(bVar.e(), cVarD2);
                return;
            }
            if (i2 == 1) {
                bVar.f().setVisibility(8);
                bVar.e().setVisibility(8);
                bVar.c().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.f)) {
                    bVar.d().setVisibility(8);
                    return;
                }
                bVar.d().setVisibility(0);
                bVar.d().setText(this.f);
                String str = this.c;
                if (str != null && str.length() != 0) {
                    bVar.d().setTextColor(Color.parseColor(this.c));
                }
                r0.o0(bVar.d(), true);
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVarA2 = this.g.e().a();
                Intrinsics.checkNotNullExpressionValue(nVarA2, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.d(), nVarA2, this.e);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarE = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cVarE, "getDetailsSummaryTitleTextProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.d(), cVarE.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarE2 = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cVarE2, "getDetailsSummaryTitleTextProperty(...)");
                b0(bVar.d(), cVarE2);
            }
        } catch (Exception e) {
            OTLogger.g("OneTrust", "error while rendering purpose items in Vendor detail screen " + e.getMessage());
        }
    }

    public final int getItemCount() {
        return this.b.length() + 3;
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_general_vendor_details_purpose_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }
}

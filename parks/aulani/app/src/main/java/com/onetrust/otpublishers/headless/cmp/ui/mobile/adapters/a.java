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
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.l;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a extends RecyclerView.Adapter<b> {
    public static final /* synthetic */ int i = 0;
    public final Context a;
    public final JSONArray b;
    public final String c;
    public final z d;
    public final OTConfiguration e;
    public final String f;
    public final z g;
    public final String h;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.a$a, reason: collision with other inner class name */
    public static final class C0033a {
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

    public static final class b extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.vd_purpose_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.general_vendor_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.general_vendor_sdk_list_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.view_powered_by_logo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
        }

        public final TextView a() {
            return this.d;
        }

        public final TextView b() {
            return this.c;
        }

        public final TextView c() {
            return this.b;
        }

        public final TextView d() {
            return this.a;
        }
    }

    public a(Context context, JSONArray jSONArray, String str, z zVar, OTConfiguration oTConfiguration, String str2, z zVar2, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TEXT_COLOR);
        Intrinsics.checkNotNullParameter(OTVendorListMode.GENERAL, "vendorMode");
        Intrinsics.checkNotNullParameter(zVar2, "uiProperty");
        this.a = context;
        this.b = jSONArray;
        this.c = str;
        this.d = zVar;
        this.e = oTConfiguration;
        this.f = str2;
        this.g = zVar2;
        this.h = str3;
    }

    public static void a(TextView textView, C c) {
        Float floatOrNull;
        String str = c.a.b;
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

    public final int getItemCount() {
        return this.b.length() + 3;
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_general_vendor_details_purpose_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }

    public final void onBindViewHolder(b bVar, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        bVar.setIsRecyclable(false);
        try {
            if (i2 == this.b.length() + 2) {
                bVar.d().setVisibility(8);
                bVar.b().setVisibility(8);
                bVar.c().setVisibility(8);
                return;
            }
            if (i2 > 1) {
                bVar.d().setText(this.b.getString(i2 - 2));
                bVar.d().setTextColor(Color.parseColor(this.c));
                C0033a.a(bVar.d(), this.c);
                if (this.d != null) {
                    a(bVar);
                    return;
                }
                return;
            }
            if (i2 == 0) {
                bVar.d().setVisibility(8);
                bVar.b().setVisibility(8);
                bVar.a().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.h)) {
                    bVar.c().setVisibility(8);
                    return;
                }
                bVar.c().setVisibility(0);
                n.b(this.a, bVar.c(), this.h);
                bVar.c().setTextColor(Color.parseColor(this.c));
                i iVarA = this.g.d().a();
                Intrinsics.checkNotNullExpressionValue(iVarA, "getFontProperty(...)");
                n.a(bVar.c(), iVarA, this.e);
                C cD = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cD, "getDetailsSummaryDescriptionTextProperty(...)");
                n.a(bVar.c(), cD.b);
                C cD2 = this.g.d();
                Intrinsics.checkNotNullExpressionValue(cD2, "getDetailsSummaryDescriptionTextProperty(...)");
                a(bVar.c(), cD2);
                return;
            }
            if (i2 == 1) {
                bVar.d().setVisibility(8);
                bVar.c().setVisibility(8);
                bVar.a().setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.f)) {
                    bVar.b().setVisibility(8);
                    return;
                }
                bVar.b().setVisibility(0);
                bVar.b().setText(this.f);
                String str = this.c;
                if (str != null && str.length() != 0) {
                    bVar.b().setTextColor(Color.parseColor(this.c));
                }
                ViewCompat.setAccessibilityHeading(bVar.b(), true);
                i iVarA2 = this.g.e().a();
                Intrinsics.checkNotNullExpressionValue(iVarA2, "getFontProperty(...)");
                n.a(bVar.b(), iVarA2, this.e);
                C cE = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cE, "getDetailsSummaryTitleTextProperty(...)");
                n.a(bVar.b(), cE.b);
                C cE2 = this.g.e();
                Intrinsics.checkNotNullExpressionValue(cE2, "getDetailsSummaryTitleTextProperty(...)");
                a(bVar.b(), cE2);
            }
        } catch (Exception e) {
            OTLogger.c("OneTrust", "error while rendering purpose items in Vendor detail screen " + e.getMessage());
        }
    }

    public final void a(b bVar) {
        C c;
        Typeface otTypeFaceMap;
        z zVar = this.d;
        if (zVar == null || (c = zVar.g) == null) {
            return;
        }
        a(bVar.a, c);
        n.a(bVar.a, c.b);
        i iVar = c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        TextView textView = bVar.a;
        OTConfiguration oTConfiguration = this.e;
        String str = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = i.a(textView, iVar.c);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
            textView.setTypeface(Typeface.create(iVar.a, iA));
        } else {
            l.a(textView, iA);
        }
    }
}

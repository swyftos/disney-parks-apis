package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.UIProperty.e0;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class e {
    public final /* synthetic */ l a;
    public final /* synthetic */ JSONObject b;

    public e(l lVar, JSONObject jSONObject) {
        this.a = lVar;
        this.b = jSONObject;
    }

    public final void a(@Nullable JSONObject jSONObject) {
        OTLogger.c("VendorDetail", "onDisclosureFetched: " + jSONObject);
        if (jSONObject != null) {
            l lVar = this.a;
            JSONObject jSONObject2 = this.b;
            e0 e0Var = lVar.Y;
            if (e0Var != null) {
                com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.p pVar = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.p(jSONObject, e0Var, jSONObject2, lVar.Z, lVar.p0);
                try {
                    TextView textView = null;
                    if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                        RelativeLayout relativeLayout = lVar.v;
                        if (relativeLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureLyt");
                            relativeLayout = null;
                        }
                        relativeLayout.setVisibility(8);
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject) && jSONObject.has("disclosures") && jSONObject.getJSONArray("disclosures").length() > 0) {
                        RelativeLayout relativeLayout2 = lVar.v;
                        if (relativeLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureLyt");
                            relativeLayout2 = null;
                        }
                        relativeLayout2.setVisibility(0);
                        TextView textView2 = lVar.s;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
                            textView2 = null;
                        }
                        textView2.setVisibility(0);
                        RecyclerView recyclerView = lVar.J;
                        if (recyclerView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureRv");
                            recyclerView = null;
                        }
                        recyclerView.setLayoutManager(new LinearLayoutManager(lVar.y));
                        RecyclerView recyclerView2 = lVar.J;
                        if (recyclerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureRv");
                            recyclerView2 = null;
                        }
                        recyclerView2.setAdapter(pVar);
                    }
                    JSONArray jSONArray = new JSONArray();
                    if (jSONObject.has("domains")) {
                        jSONArray = jSONObject.getJSONArray("domains");
                    }
                    if (jSONArray != null) {
                        RelativeLayout relativeLayout3 = lVar.v;
                        if (relativeLayout3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureLyt");
                            relativeLayout3 = null;
                        }
                        relativeLayout3.setVisibility(0);
                        TextView textView3 = lVar.t;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                            textView3 = null;
                        }
                        textView3.setVisibility(0);
                        TextView textView4 = lVar.t;
                        if (textView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                            textView4 = null;
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = lVar.p0;
                        textView4.setText(cVar != null ? cVar.h() : null);
                        TextView textView5 = lVar.t;
                        if (textView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                            textView5 = null;
                        }
                        r0.o0(textView5, true);
                        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = lVar.p0;
                        com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.q qVar = cVar2 != null ? new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.q(jSONArray, cVar2, e0Var, lVar.Z) : null;
                        RecyclerView recyclerView3 = lVar.u;
                        if (recyclerView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("domainUsedRv");
                            recyclerView3 = null;
                        }
                        recyclerView3.setLayoutManager(new LinearLayoutManager(lVar.y));
                        RecyclerView recyclerView4 = lVar.u;
                        if (recyclerView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("domainUsedRv");
                            recyclerView4 = null;
                        }
                        recyclerView4.setAdapter(qVar);
                        Unit unit = Unit.INSTANCE;
                    }
                    TextView textView6 = lVar.t;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                    } else {
                        textView = textView6;
                    }
                    textView.setVisibility(8);
                    OTLogger.c("VendorDetail", "empty domains for vendor id " + lVar.O);
                } catch (JSONException e) {
                    OTLogger.g("VendorDetail", "showVendorDisclosureDetails: " + e);
                }
            }
        }
    }
}

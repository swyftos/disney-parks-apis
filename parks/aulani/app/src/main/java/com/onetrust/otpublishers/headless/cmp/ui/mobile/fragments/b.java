package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.g;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b {
    public final /* synthetic */ c a;
    public final /* synthetic */ JSONObject b;

    public b(c cVar, JSONObject jSONObject) {
        this.a = cVar;
        this.b = jSONObject;
    }

    public final void a(JSONObject jSONObject) {
        OTLogger.a("VendorDetail", "onDisclosureFetched: " + jSONObject);
        if (jSONObject != null) {
            c cVar = this.a;
            JSONObject jSONObject2 = this.b;
            z zVar = cVar.W;
            if (zVar != null) {
                com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.f fVar = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.f(jSONObject, zVar, jSONObject2, cVar.X, cVar.c0);
                try {
                    RecyclerView recyclerView = null;
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                        RelativeLayout relativeLayout = cVar.v;
                        if (relativeLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureLyt");
                            relativeLayout = null;
                        }
                        relativeLayout.setVisibility(8);
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) && jSONObject.has("disclosures") && jSONObject.getJSONArray("disclosures").length() > 0) {
                        RelativeLayout relativeLayout2 = cVar.v;
                        if (relativeLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureLyt");
                            relativeLayout2 = null;
                        }
                        relativeLayout2.setVisibility(0);
                        TextView textView = cVar.s;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
                            textView = null;
                        }
                        textView.setVisibility(0);
                        RecyclerView recyclerView2 = cVar.J;
                        if (recyclerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureRv");
                            recyclerView2 = null;
                        }
                        recyclerView2.setLayoutManager(new LinearLayoutManager(cVar.y));
                        RecyclerView recyclerView3 = cVar.J;
                        if (recyclerView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureRv");
                            recyclerView3 = null;
                        }
                        recyclerView3.setAdapter(fVar);
                    }
                    JSONArray jSONArray = new JSONArray();
                    if (jSONObject.has("domains")) {
                        jSONArray = jSONObject.getJSONArray("domains");
                    }
                    if (jSONArray != null) {
                        if (jSONArray.length() <= 0) {
                            jSONArray = null;
                        }
                        if (jSONArray != null) {
                            RelativeLayout relativeLayout3 = cVar.v;
                            if (relativeLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("disclosureLyt");
                                relativeLayout3 = null;
                            }
                            relativeLayout3.setVisibility(0);
                            TextView textView2 = cVar.t;
                            if (textView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                                textView2 = null;
                            }
                            textView2.setVisibility(0);
                            TextView textView3 = cVar.t;
                            if (textView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                                textView3 = null;
                            }
                            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = cVar.c0;
                            textView3.setText(cVar2 != null ? cVar2.h() : null);
                            TextView textView4 = cVar.t;
                            if (textView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                                textView4 = null;
                            }
                            ViewCompat.setAccessibilityHeading(textView4, true);
                            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3 = cVar.c0;
                            g gVar = cVar3 != null ? new g(jSONArray, cVar3, zVar, cVar.X) : null;
                            RecyclerView recyclerView4 = cVar.u;
                            if (recyclerView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("domainUsedRv");
                                recyclerView4 = null;
                            }
                            recyclerView4.setLayoutManager(new LinearLayoutManager(cVar.y));
                            RecyclerView recyclerView5 = cVar.u;
                            if (recyclerView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("domainUsedRv");
                            } else {
                                recyclerView = recyclerView5;
                            }
                            recyclerView.setAdapter(gVar);
                            Unit unit = Unit.INSTANCE;
                            return;
                        }
                    }
                    RecyclerView recyclerView6 = cVar.t;
                    if (recyclerView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                    } else {
                        recyclerView = recyclerView6;
                    }
                    recyclerView.setVisibility(8);
                    OTLogger.a("VendorDetail", "empty domains for vendor id " + cVar.O);
                } catch (JSONException e) {
                    OTLogger.c("VendorDetail", "showVendorDisclosureDetails: " + e);
                }
            }
        }
    }
}

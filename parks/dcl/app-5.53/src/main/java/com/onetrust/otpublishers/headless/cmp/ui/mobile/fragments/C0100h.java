package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTCMPIABVendorDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPIABVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPIABVendorDetailFragment$showDisclosureData$disclosureCallback$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,946:1\n1#2:947\n*E\n"})
public final class C0100h {
    public final /* synthetic */ ViewOnClickListenerC0101i a;
    public final /* synthetic */ JSONObject b;

    public C0100h(ViewOnClickListenerC0101i viewOnClickListenerC0101i, JSONObject jSONObject) {
        this.a = viewOnClickListenerC0101i;
        this.b = jSONObject;
    }

    public final void a(JSONObject jSONObject) {
        OTLogger.a("VendorDetail", "onDisclosureFetched: " + jSONObject);
        if (jSONObject != null) {
            ViewOnClickListenerC0101i viewOnClickListenerC0101i = this.a;
            JSONObject jSONObject2 = this.b;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar = viewOnClickListenerC0101i.W;
            if (zVar != null) {
                com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.f fVar = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.f(jSONObject, zVar, jSONObject2, viewOnClickListenerC0101i.X, viewOnClickListenerC0101i.c0);
                try {
                    RecyclerView recyclerView = null;
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                        RelativeLayout relativeLayout = viewOnClickListenerC0101i.v;
                        if (relativeLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureLyt");
                            relativeLayout = null;
                        }
                        relativeLayout.setVisibility(8);
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) && jSONObject.has("disclosures") && jSONObject.getJSONArray("disclosures").length() > 0) {
                        RelativeLayout relativeLayout2 = viewOnClickListenerC0101i.v;
                        if (relativeLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureLyt");
                            relativeLayout2 = null;
                        }
                        relativeLayout2.setVisibility(0);
                        TextView textView = viewOnClickListenerC0101i.s;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
                            textView = null;
                        }
                        textView.setVisibility(0);
                        RecyclerView recyclerView2 = viewOnClickListenerC0101i.J;
                        if (recyclerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disclosureRv");
                            recyclerView2 = null;
                        }
                        recyclerView2.setLayoutManager(new LinearLayoutManager(viewOnClickListenerC0101i.y));
                        RecyclerView recyclerView3 = viewOnClickListenerC0101i.J;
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
                            RelativeLayout relativeLayout3 = viewOnClickListenerC0101i.v;
                            if (relativeLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("disclosureLyt");
                                relativeLayout3 = null;
                            }
                            relativeLayout3.setVisibility(0);
                            TextView textView2 = viewOnClickListenerC0101i.t;
                            if (textView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                                textView2 = null;
                            }
                            textView2.setVisibility(0);
                            TextView textView3 = viewOnClickListenerC0101i.t;
                            if (textView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                                textView3 = null;
                            }
                            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar = viewOnClickListenerC0101i.c0;
                            textView3.setText(kVar != null ? kVar.h() : null);
                            TextView textView4 = viewOnClickListenerC0101i.t;
                            if (textView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                                textView4 = null;
                            }
                            ViewCompat.setAccessibilityHeading(textView4, true);
                            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar2 = viewOnClickListenerC0101i.c0;
                            com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.g gVar = kVar2 != null ? new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.g(jSONArray, kVar2, zVar, viewOnClickListenerC0101i.X) : null;
                            RecyclerView recyclerView4 = viewOnClickListenerC0101i.u;
                            if (recyclerView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("domainUsedRv");
                                recyclerView4 = null;
                            }
                            recyclerView4.setLayoutManager(new LinearLayoutManager(viewOnClickListenerC0101i.y));
                            RecyclerView recyclerView5 = viewOnClickListenerC0101i.u;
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
                    RecyclerView recyclerView6 = viewOnClickListenerC0101i.t;
                    if (recyclerView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                    } else {
                        recyclerView = recyclerView6;
                    }
                    recyclerView.setVisibility(8);
                    OTLogger.a("VendorDetail", "empty domains for vendor id " + viewOnClickListenerC0101i.O);
                } catch (JSONException e) {
                    OTLogger.c("VendorDetail", "showVendorDisclosureDetails: " + e);
                }
            }
        }
    }
}

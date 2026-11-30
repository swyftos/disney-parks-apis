package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.UI.UIProperty.d0;
import com.onetrust.otpublishers.headless.UI.UIProperty.e0;
import com.onetrust.otpublishers.headless.UI.adapter.j0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/l;", "Lcom/google/android/material/bottomsheet/b;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPIABVendorDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPIABVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPIABVendorDetailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,929:1\n1#2:930\n1855#3,2:931\n*S KotlinDebug\n*F\n+ 1 OTCMPIABVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPIABVendorDetailFragment\n*L\n344#1:931,2\n*E\n"})
public final class l extends com.google.android.material.bottomsheet.b implements View.OnClickListener {

    @Nullable
    public JSONObject A;
    public SwitchCompat B;
    public SwitchCompat C;
    public RecyclerView D;
    public RecyclerView E;
    public RecyclerView F;
    public RecyclerView G;
    public RecyclerView H;
    public RecyclerView I;
    public RecyclerView J;
    public RelativeLayout K;
    public RelativeLayout L;
    public LinearLayout M;
    public LinearLayout N;

    @Nullable
    public String O;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.fragment.k Q;
    public View R;
    public View S;

    @Nullable
    public String T;

    @Nullable
    public String V;

    @Nullable
    public String W;

    @Nullable
    public String X;

    @Nullable
    public e0 Y;

    @Nullable
    public OTConfiguration Z;

    @Nullable
    public String a;

    @Nullable
    public String b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.UIProperty.x h0;
    public TextView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.Helper.m m0;
    public TextView n;

    @Nullable
    public com.onetrust.otpublishers.headless.Internal.Event.a n0;
    public TextView o;
    public TextView o0;
    public TextView p;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.c p0;
    public TextView q;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a q0;
    public TextView r;
    public TextView s;
    public TextView t;
    public RecyclerView u;
    public RelativeLayout v;
    public com.google.android.material.bottomsheet.a w;
    public ImageView x;

    @Nullable
    public Context y;

    @Nullable
    public OTPublishersHeadlessSDK z;

    public static final void k0(final l lVar, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(lVar, "this$0");
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        lVar.w = (com.google.android.material.bottomsheet.a) dialogInterface;
        Dialog dialog = null;
        if (lVar.m0 != null) {
            androidx.fragment.app.r activity = lVar.getActivity();
            com.google.android.material.bottomsheet.a aVar = lVar.w;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                aVar = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
        }
        com.google.android.material.bottomsheet.a aVar2 = lVar.w;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            aVar2 = null;
        }
        aVar2.setCancelable(false);
        JSONObject jSONObject = lVar.A;
        if (jSONObject != null) {
            Dialog dialog2 = lVar.w;
            if (dialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                dialog2 = null;
            }
            dialog2.setTitle(jSONObject.optString("name"));
        }
        Dialog dialog3 = lVar.w;
        if (dialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
        } else {
            dialog = dialog3;
        }
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.k
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return l.p0(this.a, dialogInterface2, i, keyEvent);
            }
        });
    }

    public static final void l0(l lVar, View view) {
        Intrinsics.checkNotNullParameter(lVar, "this$0");
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
        String str = lVar.O;
        if (str == null) {
            str = "";
        }
        bVar.b = str;
        CompoundButton compoundButton = lVar.B;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            compoundButton = null;
        }
        bVar.c = compoundButton.isChecked() ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = lVar.n0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        bVar.e = OTVendorListMode.IAB;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = lVar.n0;
        if (aVar2 != null) {
            aVar2.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public static final void m0(l lVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(lVar, "this$0");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = lVar.z;
        if (oTPublishersHeadlessSDK != null) {
            String str = lVar.O;
            if (str == null) {
                str = "";
            }
            oTPublishersHeadlessSDK.updateVendorConsent(OTVendorListMode.IAB, str, z);
        }
        SwitchCompat switchCompat = null;
        if (z) {
            if (lVar.m0 != null) {
                Context contextRequireContext = lVar.requireContext();
                SwitchCompat switchCompat2 = lVar.B;
                if (switchCompat2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                } else {
                    switchCompat = switchCompat2;
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext, switchCompat, lVar.X, lVar.V);
                return;
            }
            return;
        }
        if (lVar.m0 != null) {
            Context contextRequireContext2 = lVar.requireContext();
            SwitchCompat switchCompat3 = lVar.B;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            } else {
                switchCompat = switchCompat3;
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext2, switchCompat, lVar.X, lVar.W);
        }
    }

    public static final boolean p0(l lVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(lVar, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (keyEvent.getAction() != 1 || i != 4) {
            return false;
        }
        lVar.dismiss();
        com.onetrust.otpublishers.headless.UI.fragment.k kVar = lVar.Q;
        if (kVar == null) {
            return false;
        }
        ((com.onetrust.otpublishers.headless.UI.viewmodel.d) kVar.a.b.getValue()).B();
        return false;
    }

    public static final void s0(l lVar, View view) {
        Intrinsics.checkNotNullParameter(lVar, "this$0");
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(16);
        String str = lVar.O;
        if (str == null) {
            str = "";
        }
        bVar.b = str;
        CompoundButton compoundButton = lVar.C;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
            compoundButton = null;
        }
        bVar.c = compoundButton.isChecked() ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = lVar.n0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public static final void t0(l lVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(lVar, "this$0");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = lVar.z;
        if (oTPublishersHeadlessSDK != null) {
            String str = lVar.O;
            if (str == null) {
                str = "";
            }
            oTPublishersHeadlessSDK.updateVendorLegitInterest(OTVendorListMode.IAB, str, z);
        }
        SwitchCompat switchCompat = null;
        if (z) {
            if (lVar.m0 != null) {
                Context contextRequireContext = lVar.requireContext();
                SwitchCompat switchCompat2 = lVar.C;
                if (switchCompat2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
                } else {
                    switchCompat = switchCompat2;
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext, switchCompat, lVar.X, lVar.V);
                return;
            }
            return;
        }
        if (lVar.m0 != null) {
            Context contextRequireContext2 = lVar.requireContext();
            SwitchCompat switchCompat3 = lVar.C;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
            } else {
                switchCompat = switchCompat3;
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext2, switchCompat, lVar.X, lVar.W);
        }
    }

    public final void a() {
        TextView textView = this.d;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
            textView = null;
        }
        textView.setOnClickListener(this);
        TextView textView2 = this.e;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
            textView2 = null;
        }
        textView2.setOnClickListener(this);
        ImageView imageView = this.x;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorDetailBack");
            imageView = null;
        }
        imageView.setOnClickListener(this);
        e0 e0Var = this.Y;
        this.X = e0Var != null ? e0Var.d : null;
        this.V = e0Var != null ? e0Var.b : null;
        this.W = e0Var != null ? e0Var.c : null;
        CompoundButton compoundButton = this.B;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            compoundButton = null;
        }
        compoundButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.g
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                l.m0(this.a, compoundButton2, z);
            }
        });
        CompoundButton compoundButton2 = this.C;
        if (compoundButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
            compoundButton2 = null;
        }
        compoundButton2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.h
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton3, boolean z) {
                l.t0(this.a, compoundButton3, z);
            }
        });
        View view2 = this.B;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                l.l0(this.a, view3);
            }
        });
        View view3 = this.C;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
        } else {
            view = view3;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                l.s0(this.a, view4);
            }
        });
    }

    public final void j0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        Typeface otTypeFaceMap;
        textView.setText(cVar.e);
        String str = cVar.c;
        if (str != null && str.length() != 0) {
            textView.setTextColor(Color.parseColor(cVar.c));
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.Z;
        String str2 = nVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str2) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
            int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
            } else {
                textView.setTypeface(Typeface.create(nVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        String str3 = nVar.b;
        if (str3 != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                textView.setTextSize(Float.parseFloat(str3));
            }
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
    }

    /* JADX WARN: Code duplicated, block: B:217:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    public final void o0(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject2;
        JSONArray jSONArray3;
        String str;
        String str2;
        JSONArray jSONArray4;
        JSONArray jSONArray5;
        String str3;
        JSONArray jSONArray6;
        JSONArray jSONArray7;
        String str4;
        JSONArray jSONArray8;
        JSONArray jSONArray9;
        String str5;
        JSONArray jSONArray10;
        JSONObject jSONObject3;
        JSONArray jSONArray11;
        String str6;
        String str7;
        JSONArray jSONArray12;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        e0 e0Var = this.Y;
        RecyclerView recyclerView = null;
        String str8 = (e0Var == null || (cVar = e0Var.g) == null) ? null : cVar.c;
        this.T = str8;
        if (str8 == null || str8.length() == 0) {
            str8 = null;
        }
        String str9 = str8 == null ? "#000000" : str8;
        JSONObject jSONObject4 = this.A;
        boolean z = true;
        if (((jSONObject4 == null || (jSONArray12 = jSONObject4.getJSONArray("purposes")) == null) ? 0 : jSONArray12.length()) > 0) {
            TextView textView = this.f;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeTitle");
                textView = null;
            }
            textView.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.p0;
            if (cVar2 != null && (str7 = cVar2.e) != null) {
                TextView textView2 = this.f;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("purposeTitle");
                    textView2 = null;
                }
                textView2.setText(str7);
                r0.o0(textView2, true);
                Unit unit = Unit.INSTANCE;
            }
            View view = this.D;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeRv");
                view = null;
            }
            view.setVisibility(0);
            RecyclerView recyclerView2 = this.D;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeRv");
                recyclerView2 = null;
            }
            recyclerView2.setLayoutManager(new LinearLayoutManager(this.y));
            RecyclerView recyclerView3 = this.D;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeRv");
                recyclerView3 = null;
            }
            recyclerView3.setNestedScrollingEnabled(false);
            if (jSONObject == null) {
                jSONObject3 = null;
            } else {
                JSONObject jSONObject5 = jSONObject.has("purposes") ? jSONObject : null;
                if (jSONObject5 != null) {
                    jSONObject3 = jSONObject5.getJSONObject("purposes");
                } else {
                    jSONObject3 = null;
                }
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3 = this.p0;
            String str10 = (cVar3 == null || (str6 = cVar3.l) == null) ? "" : str6;
            RecyclerView recyclerView4 = this.D;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeRv");
                recyclerView4 = null;
            }
            JSONObject jSONObject6 = this.A;
            recyclerView4.setAdapter((jSONObject6 == null || (jSONArray11 = jSONObject6.getJSONArray("purposes")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.o(jSONArray11, str9, this.Y, this.Z, jSONObject3, str10));
        }
        JSONObject jSONObject7 = this.A;
        if (((jSONObject7 == null || (jSONArray10 = jSONObject7.getJSONArray("legIntPurposes")) == null) ? 0 : jSONArray10.length()) > 0) {
            TextView textView3 = this.j;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPurposeTitle");
                textView3 = null;
            }
            textView3.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar4 = this.p0;
            if (cVar4 != null && (str5 = cVar4.f) != null) {
                TextView textView4 = this.j;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liPurposeTitle");
                    textView4 = null;
                }
                textView4.setText(str5);
                r0.o0(textView4, true);
                Unit unit2 = Unit.INSTANCE;
            }
            View view2 = this.F;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPurposeRv");
                view2 = null;
            }
            view2.setVisibility(0);
            RecyclerView recyclerView5 = this.F;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPurposeRv");
                recyclerView5 = null;
            }
            recyclerView5.setLayoutManager(new LinearLayoutManager(this.y));
            RecyclerView recyclerView6 = this.F;
            if (recyclerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPurposeRv");
                recyclerView6 = null;
            }
            recyclerView6.setNestedScrollingEnabled(false);
            RecyclerView recyclerView7 = this.F;
            if (recyclerView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPurposeRv");
                recyclerView7 = null;
            }
            JSONObject jSONObject8 = this.A;
            recyclerView7.setAdapter((jSONObject8 == null || (jSONArray9 = jSONObject8.getJSONArray("legIntPurposes")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.o(jSONArray9, str9, this.Y, this.Z, null, null));
        }
        JSONObject jSONObject9 = this.A;
        if (((jSONObject9 == null || (jSONArray8 = jSONObject9.getJSONArray("features")) == null) ? 0 : jSONArray8.length()) > 0) {
            TextView textView5 = this.k;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureTitle");
                textView5 = null;
            }
            textView5.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar5 = this.p0;
            if (cVar5 != null && (str4 = cVar5.i) != null) {
                TextView textView6 = this.k;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("featureTitle");
                    textView6 = null;
                }
                textView6.setText(str4);
                r0.o0(textView6, true);
                Unit unit3 = Unit.INSTANCE;
            }
            View view3 = this.G;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureRv");
                view3 = null;
            }
            view3.setVisibility(0);
            RecyclerView recyclerView8 = this.G;
            if (recyclerView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureRv");
                recyclerView8 = null;
            }
            recyclerView8.setLayoutManager(new LinearLayoutManager(this.y));
            RecyclerView recyclerView9 = this.G;
            if (recyclerView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureRv");
                recyclerView9 = null;
            }
            recyclerView9.setNestedScrollingEnabled(false);
            RecyclerView recyclerView10 = this.G;
            if (recyclerView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureRv");
                recyclerView10 = null;
            }
            JSONObject jSONObject10 = this.A;
            recyclerView10.setAdapter((jSONObject10 == null || (jSONArray7 = jSONObject10.getJSONArray("features")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.o(jSONArray7, str9, this.Y, this.Z, null, null));
        }
        JSONObject jSONObject11 = this.A;
        if (((jSONObject11 == null || (jSONArray6 = jSONObject11.getJSONArray("specialFeatures")) == null) ? 0 : jSONArray6.length()) > 0) {
            TextView textView7 = this.m;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spFeatureTitle");
                textView7 = null;
            }
            textView7.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar6 = this.p0;
            if (cVar6 != null && (str3 = cVar6.h) != null) {
                TextView textView8 = this.m;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("spFeatureTitle");
                    textView8 = null;
                }
                textView8.setText(str3);
                r0.o0(textView8, true);
                Unit unit4 = Unit.INSTANCE;
            }
            View view4 = this.H;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spFeatureRv");
                view4 = null;
            }
            view4.setVisibility(0);
            RecyclerView recyclerView11 = this.H;
            if (recyclerView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spFeatureRv");
                recyclerView11 = null;
            }
            recyclerView11.setLayoutManager(new LinearLayoutManager(this.y));
            RecyclerView recyclerView12 = this.H;
            if (recyclerView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spFeatureRv");
                recyclerView12 = null;
            }
            recyclerView12.setNestedScrollingEnabled(false);
            RecyclerView recyclerView13 = this.H;
            if (recyclerView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spFeatureRv");
                recyclerView13 = null;
            }
            JSONObject jSONObject12 = this.A;
            recyclerView13.setAdapter((jSONObject12 == null || (jSONArray5 = jSONObject12.getJSONArray("specialFeatures")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.o(jSONArray5, str9, this.Y, this.Z, null, null));
        }
        JSONObject jSONObject13 = this.A;
        if (((jSONObject13 == null || (jSONArray4 = jSONObject13.getJSONArray("specialPurposes")) == null) ? 0 : jSONArray4.length()) > 0) {
            TextView textView9 = this.l;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spPurposeTitle");
                textView9 = null;
            }
            textView9.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar7 = this.p0;
            if (cVar7 != null && (str2 = cVar7.g) != null) {
                TextView textView10 = this.l;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("spPurposeTitle");
                    textView10 = null;
                }
                textView10.setText(str2);
                r0.o0(textView10, true);
                Unit unit5 = Unit.INSTANCE;
            }
            View view5 = this.I;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spPurposeRv");
                view5 = null;
            }
            view5.setVisibility(0);
            RecyclerView recyclerView14 = this.I;
            if (recyclerView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spPurposeRv");
                recyclerView14 = null;
            }
            recyclerView14.setLayoutManager(new LinearLayoutManager(this.y));
            RecyclerView recyclerView15 = this.I;
            if (recyclerView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spPurposeRv");
                recyclerView15 = null;
            }
            recyclerView15.setNestedScrollingEnabled(false);
            if (jSONObject == null) {
                jSONObject2 = null;
            } else {
                if (!jSONObject.has("purposes")) {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONObject2 = jSONObject.getJSONObject("specialPurposes");
                } else {
                    jSONObject2 = null;
                }
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar8 = this.p0;
            String str11 = (cVar8 == null || (str = cVar8.l) == null) ? "" : str;
            RecyclerView recyclerView16 = this.I;
            if (recyclerView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spPurposeRv");
                recyclerView16 = null;
            }
            JSONObject jSONObject14 = this.A;
            recyclerView16.setAdapter((jSONObject14 == null || (jSONArray3 = jSONObject14.getJSONArray("specialPurposes")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.o(jSONArray3, str9, this.Y, this.Z, jSONObject2, str11));
        }
        JSONObject jSONObject15 = this.A;
        if (((jSONObject15 == null || (jSONArray2 = jSONObject15.getJSONArray("dataDeclaration")) == null) ? 0 : jSONArray2.length()) > 0) {
            TextView textView11 = this.g;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationTitle");
                textView11 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar9 = this.p0;
            textView11.setText(cVar9 != null ? cVar9.v : null);
            TextView textView12 = this.g;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationTitle");
                textView12 = null;
            }
            textView12.setVisibility(0);
            TextView textView13 = this.g;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationTitle");
                textView13 = null;
            }
            r0.o0(textView13, true);
            View view6 = this.E;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationRv");
                view6 = null;
            }
            view6.setVisibility(0);
            RecyclerView recyclerView17 = this.E;
            if (recyclerView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationRv");
                recyclerView17 = null;
            }
            recyclerView17.setLayoutManager(new LinearLayoutManager(this.y));
            String str12 = this.T;
            if (str12 != null && str12.length() != 0) {
                z = false;
            }
            if (z) {
                str12 = null;
            }
            String str13 = str12 == null ? "#000000" : str12;
            RecyclerView recyclerView18 = this.E;
            if (recyclerView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationRv");
                recyclerView18 = null;
            }
            JSONObject jSONObject16 = this.A;
            recyclerView18.setAdapter((jSONObject16 == null || (jSONArray = jSONObject16.getJSONArray("dataDeclaration")) == null) ? null : new j0(jSONArray, str13, this.Y, this.Z, null, null));
            RecyclerView recyclerView19 = this.E;
            if (recyclerView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationRv");
            } else {
                recyclerView = recyclerView19;
            }
            recyclerView.setNestedScrollingEnabled(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View view) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == mi0.d.vendor_detail_back) {
            dismiss();
            com.onetrust.otpublishers.headless.UI.fragment.k kVar = this.Q;
            if (kVar != null) {
                ((com.onetrust.otpublishers.headless.UI.viewmodel.d) kVar.a.b.getValue()).B();
                return;
            }
            return;
        }
        if (id == mi0.d.VD_vendors_privacy_notice) {
            String str2 = this.a;
            if (str2 != null) {
                com.onetrust.otpublishers.headless.Internal.d.g(requireContext(), str2);
                return;
            }
            return;
        }
        if (id != mi0.d.VD_vendors_li_privacy_notice || (str = this.b) == null) {
            return;
        }
        com.onetrust.otpublishers.headless.Internal.d.g(requireContext(), str);
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if (this.m0 != null) {
            androidx.fragment.app.r activity = getActivity();
            com.google.android.material.bottomsheet.a aVar = this.w;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                aVar = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        if (this.z == null && getActivity() != null) {
            this.z = new OTPublishersHeadlessSDK(requireActivity());
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                l.k0(this.a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.y = getContext();
        int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(requireContext(), this.Z);
        d0 d0Var = new d0(iA, requireContext());
        this.h0 = d0Var.g();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVarF = d0Var.f(iA, requireContext());
        this.p0 = cVarF;
        if (cVarF == null) {
            return null;
        }
        this.Y = cVarF.x();
        View viewD = com.onetrust.otpublishers.headless.UI.Helper.m.d(requireContext(), layoutInflater, viewGroup, mi0.e.ot_vendors_details_fragment);
        Intrinsics.checkNotNullExpressionValue(viewD, "getOTView(...)");
        View viewFindViewById = viewD.findViewById(mi0.d.VD_vendor_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.c = (TextView) viewFindViewById;
        View viewFindViewById2 = viewD.findViewById(mi0.d.VD_vendors_privacy_notice);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.d = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewD.findViewById(mi0.d.VD_vendors_li_privacy_notice);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.e = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewD.findViewById(mi0.d.vendor_detail_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.K = (RelativeLayout) viewFindViewById4;
        View viewFindViewById5 = viewD.findViewById(mi0.d.vendor_detail_RL);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.L = (RelativeLayout) viewFindViewById5;
        View viewFindViewById6 = viewD.findViewById(mi0.d.VD_page_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        View viewFindViewById7 = viewD.findViewById(mi0.d.vendor_detail_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.x = (ImageView) viewFindViewById7;
        SwitchCompat switchCompatFindViewById = viewD.findViewById(mi0.d.VD_consent_switch);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
        this.B = switchCompatFindViewById;
        SwitchCompat switchCompatFindViewById2 = viewD.findViewById(mi0.d.VD_LI_switch);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById2, "findViewById(...)");
        this.C = switchCompatFindViewById2;
        View viewFindViewById8 = viewD.findViewById(mi0.d.vd_linearLyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.M = (LinearLayout) viewFindViewById8;
        View viewFindViewById9 = viewD.findViewById(mi0.d.VD_consent_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.n = (TextView) viewFindViewById9;
        View viewFindViewById10 = viewD.findViewById(mi0.d.VD_LISwitch_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.o = (TextView) viewFindViewById10;
        View viewFindViewById11 = viewD.findViewById(mi0.d.name_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.R = viewFindViewById11;
        View viewFindViewById12 = viewD.findViewById(mi0.d.consent_title_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.S = viewFindViewById12;
        RecyclerView recyclerViewFindViewById = viewD.findViewById(mi0.d.vd_purpose_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.D = recyclerViewFindViewById;
        RecyclerView recyclerViewFindViewById2 = viewD.findViewById(mi0.d.vd_declaration_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById2, "findViewById(...)");
        this.E = recyclerViewFindViewById2;
        RecyclerView recyclerViewFindViewById3 = viewD.findViewById(mi0.d.vd_liPurpose_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById3, "findViewById(...)");
        this.F = recyclerViewFindViewById3;
        RecyclerView recyclerViewFindViewById4 = viewD.findViewById(mi0.d.vd_feature_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById4, "findViewById(...)");
        this.G = recyclerViewFindViewById4;
        RecyclerView recyclerViewFindViewById5 = viewD.findViewById(mi0.d.vd_spFeature_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById5, "findViewById(...)");
        this.H = recyclerViewFindViewById5;
        RecyclerView recyclerViewFindViewById6 = viewD.findViewById(mi0.d.vd_SpPurpose_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById6, "findViewById(...)");
        this.I = recyclerViewFindViewById6;
        View viewFindViewById13 = viewD.findViewById(mi0.d.VD_purpose_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.f = (TextView) viewFindViewById13;
        View viewFindViewById14 = viewD.findViewById(mi0.d.VD_declaration_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.g = (TextView) viewFindViewById14;
        View viewFindViewById15 = viewD.findViewById(mi0.d.VD_retention_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.h = (TextView) viewFindViewById15;
        View viewFindViewById16 = viewD.findViewById(mi0.d.VD_standard_retention_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.i = (TextView) viewFindViewById16;
        View viewFindViewById17 = viewD.findViewById(mi0.d.VD_LIPurpose_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.j = (TextView) viewFindViewById17;
        View viewFindViewById18 = viewD.findViewById(mi0.d.VD_Feature_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.k = (TextView) viewFindViewById18;
        View viewFindViewById19 = viewD.findViewById(mi0.d.VD_SpFeature_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.m = (TextView) viewFindViewById19;
        View viewFindViewById20 = viewD.findViewById(mi0.d.VD_SpPurpose_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.l = (TextView) viewFindViewById20;
        View viewFindViewById21 = viewD.findViewById(mi0.d.VD_lifespan_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.p = (TextView) viewFindViewById21;
        View viewFindViewById22 = viewD.findViewById(mi0.d.VD_lifespan_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.q = (TextView) viewFindViewById22;
        View viewFindViewById23 = viewD.findViewById(mi0.d.VD_lifespan_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.r = (TextView) viewFindViewById23;
        View viewFindViewById24 = viewD.findViewById(mi0.d.disclosure_RL);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.v = (RelativeLayout) viewFindViewById24;
        View viewFindViewById25 = viewD.findViewById(mi0.d.VD_disclosure_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.s = (TextView) viewFindViewById25;
        RecyclerView recyclerViewFindViewById7 = viewD.findViewById(mi0.d.VD_disclosure_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById7, "findViewById(...)");
        this.J = recyclerViewFindViewById7;
        View viewFindViewById26 = viewD.findViewById(mi0.d.scrollable_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.N = (LinearLayout) viewFindViewById26;
        View viewFindViewById27 = viewD.findViewById(mi0.d.view_powered_by_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        this.o0 = (TextView) viewFindViewById27;
        View viewFindViewById28 = viewD.findViewById(mi0.d.VD_domain_used_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
        this.t = (TextView) viewFindViewById28;
        RecyclerView recyclerViewFindViewById8 = viewD.findViewById(mi0.d.VD_domains_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById8, "findViewById(...)");
        this.u = recyclerViewFindViewById8;
        com.onetrust.otpublishers.headless.cmp.ui.a.b("VendorDetail", cVarF.w(), viewD);
        this.m0 = new com.onetrust.otpublishers.headless.UI.Helper.m();
        a();
        try {
            w0();
            return viewD;
        } catch (Exception e) {
            OTLogger.g("VendorDetail", "Rendering Vendor detail UI with OT data failed - " + e);
            return viewD;
        }
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        r0();
    }

    public final void r0() {
        JSONObject jSONObject = this.A;
        if (jSONObject == null) {
            return;
        }
        try {
            int i = jSONObject.getInt("consentStatus");
            JSONObject jSONObject2 = this.A;
            SwitchCompat switchCompat = null;
            Integer numValueOf = jSONObject2 != null ? Integer.valueOf(jSONObject2.getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE)) : null;
            if (i == 1) {
                SwitchCompat switchCompat2 = this.B;
                if (switchCompat2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                    switchCompat2 = null;
                }
                switchCompat2.setChecked(true);
                if (this.m0 != null) {
                    Context contextRequireContext = requireContext();
                    SwitchCompat switchCompat3 = this.B;
                    if (switchCompat3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                        switchCompat3 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext, switchCompat3, this.X, this.V);
                }
            } else if (i == 0) {
                SwitchCompat switchCompat4 = this.B;
                if (switchCompat4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                    switchCompat4 = null;
                }
                switchCompat4.setChecked(false);
                if (this.m0 != null) {
                    Context contextRequireContext2 = requireContext();
                    SwitchCompat switchCompat5 = this.B;
                    if (switchCompat5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                        switchCompat5 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext2, switchCompat5, this.X, this.W);
                }
            } else {
                View view = this.B;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                    view = null;
                }
                view.setVisibility(8);
                TextView textView = this.n;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentSwitchTitle");
                    textView = null;
                }
                textView.setVisibility(8);
                View view2 = this.R;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentView");
                    view2 = null;
                }
                view2.setVisibility(8);
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                SwitchCompat switchCompat6 = this.C;
                if (switchCompat6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
                    switchCompat6 = null;
                }
                switchCompat6.setChecked(true);
                if (this.m0 != null) {
                    Context contextRequireContext3 = requireContext();
                    SwitchCompat switchCompat7 = this.C;
                    if (switchCompat7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
                    } else {
                        switchCompat = switchCompat7;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext3, switchCompat, this.X, this.V);
                    return;
                }
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == 0) {
                SwitchCompat switchCompat8 = this.C;
                if (switchCompat8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
                    switchCompat8 = null;
                }
                switchCompat8.setChecked(false);
                if (this.m0 != null) {
                    Context contextRequireContext4 = requireContext();
                    SwitchCompat switchCompat9 = this.C;
                    if (switchCompat9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
                    } else {
                        switchCompat = switchCompat9;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext4, switchCompat, this.X, this.W);
                    return;
                }
                return;
            }
            View view3 = this.C;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
                view3 = null;
            }
            view3.setVisibility(8);
            TextView textView2 = this.o;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legIntSwitchTitle");
                textView2 = null;
            }
            textView2.setVisibility(8);
            SwitchCompat switchCompat10 = this.S;
            if (switchCompat10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listView");
            } else {
                switchCompat = switchCompat10;
            }
            switchCompat.setVisibility(8);
        } catch (Exception e) {
            OTLogger.g("VendorDetail", "error while setting toggle values" + e.getMessage());
        }
    }

    public final void u0(JSONObject jSONObject) throws JSONException {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = this.p0;
        if (cVar == null || !cVar.z()) {
            return;
        }
        TextView textView = this.h;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retentionTitle");
            textView = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.p0;
        textView.setText(cVar2 != null ? cVar2.d() : null);
        TextView textView3 = this.h;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retentionTitle");
            textView3 = null;
        }
        r0.o0(textView3, true);
        if (jSONObject == null || !jSONObject.has("stdRetention") || com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.getString("stdRetention"))) {
            return;
        }
        String string = jSONObject.getString("stdRetention");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            return;
        }
        Intrinsics.checkNotNull(string);
        if (Integer.parseInt(string) >= 0) {
            TextView textView4 = this.i;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("standardRetentionDetail");
                textView4 = null;
            }
            textView4.setVisibility(0);
            TextView textView5 = this.h;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("retentionTitle");
                textView5 = null;
            }
            textView5.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3 = this.p0;
            String strE = cVar3 != null ? cVar3.e() : null;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar4 = this.p0;
            String str = strE + " (" + string + " " + (cVar4 != null ? cVar4.m() : null) + ")";
            TextView textView6 = this.i;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("standardRetentionDetail");
            } else {
                textView2 = textView6;
            }
            textView2.setText(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:325:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:327:0x0503  */
    /* JADX WARN: Code duplicated, block: B:328:0x050a  */
    /* JADX WARN: Code duplicated, block: B:331:0x051c  */
    /* JADX WARN: Code duplicated, block: B:332:0x0528  */
    /* JADX WARN: Code duplicated, block: B:361:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:363:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:364:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:367:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:368:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:424:0x0717  */
    /* JADX WARN: Code duplicated, block: B:426:0x071b  */
    /* JADX WARN: Code duplicated, block: B:427:0x0722  */
    /* JADX WARN: Code duplicated, block: B:430:0x0734  */
    /* JADX WARN: Code duplicated, block: B:431:0x073f  */
    public final void w0() throws JSONException {
        JSONObject vendorDetails;
        String strOptString;
        String strOptString2;
        JSONObject jSONObject;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        boolean z3;
        String syncProfile;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.o oVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar4;
        String str;
        e0 e0Var = this.Y;
        if (e0Var != null) {
            TextView textView = this.c;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                textView = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar5 = e0Var.e;
            Intrinsics.checkNotNullExpressionValue(cVar5, "getTitleTextProperty(...)");
            j0(textView, cVar5);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar4 = this.q0;
            if (aVar4 != null && (zVar3 = aVar4.k) != null && (cVar4 = zVar3.I) != null && (str = cVar4.c) != null) {
                Intrinsics.checkNotNull(str);
                if (str.length() > 0) {
                    TextView textView2 = this.c;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                        textView2 = null;
                    }
                    textView2.setTextColor(Color.parseColor(str));
                }
            }
            TextView textView3 = this.n;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentSwitchTitle");
                textView3 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar6 = e0Var.h;
            Intrinsics.checkNotNullExpressionValue(cVar6, "getConsentTitleTextProperty(...)");
            j0(textView3, cVar6);
            TextView textView4 = this.o;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legIntSwitchTitle");
                textView4 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar7 = e0Var.i;
            Intrinsics.checkNotNullExpressionValue(cVar7, "getLegitInterestTitleTextProperty(...)");
            j0(textView4, cVar7);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar8 = e0Var.j.a;
            Intrinsics.checkNotNullExpressionValue(cVar8, "getLinkTextProperty(...)");
            TextView textView5 = this.d;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                textView5 = null;
            }
            j0(textView5, cVar8);
            TextView textView6 = this.e;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
                textView6 = null;
            }
            j0(textView6, cVar8);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar9 = e0Var.f;
            Intrinsics.checkNotNullExpressionValue(cVar9, "getDetailsSummaryTitleTextProperty(...)");
            TextView textView7 = this.f;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeTitle");
                textView7 = null;
            }
            j0(textView7, cVar9);
            TextView textView8 = this.g;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationTitle");
                textView8 = null;
            }
            j0(textView8, cVar9);
            TextView textView9 = this.h;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("retentionTitle");
                textView9 = null;
            }
            j0(textView9, cVar9);
            TextView textView10 = this.j;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPurposeTitle");
                textView10 = null;
            }
            j0(textView10, cVar9);
            TextView textView11 = this.l;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spPurposeTitle");
                textView11 = null;
            }
            j0(textView11, cVar9);
            TextView textView12 = this.m;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spFeatureTitle");
                textView12 = null;
            }
            j0(textView12, cVar9);
            TextView textView13 = this.k;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureTitle");
                textView13 = null;
            }
            j0(textView13, cVar9);
            TextView textView14 = this.p;
            if (textView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanLabel");
                textView14 = null;
            }
            j0(textView14, cVar9);
            TextView textView15 = this.s;
            if (textView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
                textView15 = null;
            }
            j0(textView15, cVar9);
            TextView textView16 = this.t;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                textView16 = null;
            }
            j0(textView16, cVar9);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar10 = e0Var.g;
            Intrinsics.checkNotNullExpressionValue(cVar10, "getDetailsSummaryDescriptionTextProperty(...)");
            TextView textView17 = this.q;
            if (textView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanValue");
                textView17 = null;
            }
            j0(textView17, cVar10);
            TextView textView18 = this.r;
            if (textView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanDesc");
                textView18 = null;
            }
            j0(textView18, cVar10);
            TextView textView19 = this.i;
            if (textView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("standardRetentionDetail");
                textView19 = null;
            }
            j0(textView19, cVar10);
            String str2 = e0Var.a;
            String str3 = e0Var.l.a;
            Intrinsics.checkNotNullExpressionValue(str3, "getColor(...)");
            com.onetrust.otpublishers.headless.UI.UIProperty.x xVar = this.h0;
            if (xVar == null) {
                TextView textView20 = this.d;
                if (textView20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                    textView20 = null;
                }
                TextView textView21 = this.d;
                if (textView21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                    textView21 = null;
                }
                textView20.setPaintFlags(textView21.getPaintFlags() | 8);
                TextView textView22 = this.e;
                if (textView22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
                    textView22 = null;
                }
                TextView textView23 = this.e;
                if (textView23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
                    textView23 = null;
                }
                textView22.setPaintFlags(textView23.getPaintFlags() | 8);
            } else if (xVar.a) {
                TextView textView24 = this.d;
                if (textView24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                    textView24 = null;
                }
                TextView textView25 = this.d;
                if (textView25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                    textView25 = null;
                }
                textView24.setPaintFlags(textView25.getPaintFlags() | 8);
                TextView textView26 = this.e;
                if (textView26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
                    textView26 = null;
                }
                TextView textView27 = this.e;
                if (textView27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
                    textView27 = null;
                }
                textView26.setPaintFlags(textView27.getPaintFlags() | 8);
            }
            if (str2 != null && str2.length() != 0) {
                RelativeLayout relativeLayout = this.L;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailContent");
                    relativeLayout = null;
                }
                relativeLayout.setBackgroundColor(Color.parseColor(str2));
                RelativeLayout relativeLayout2 = this.K;
                if (relativeLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailHeader");
                    relativeLayout2 = null;
                }
                relativeLayout2.setBackgroundColor(Color.parseColor(str2));
                LinearLayout linearLayout = this.N;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollablePurposes");
                    linearLayout = null;
                }
                linearLayout.setBackgroundColor(Color.parseColor(str2));
                LinearLayout linearLayout2 = this.M;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdLinearLyt");
                    linearLayout2 = null;
                }
                linearLayout2.setBackgroundColor(Color.parseColor(str2));
            }
            if (str3 != null && str3.length() != 0) {
                ImageView imageView = this.x;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailBack");
                    imageView = null;
                }
                imageView.setColorFilter(Color.parseColor(str3), PorterDuff.Mode.SRC_IN);
            }
        }
        e0 e0Var2 = this.Y;
        String str4 = (e0Var2 == null || (cVar3 = e0Var2.h) == null) ? null : cVar3.e;
        View view = this.B;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            view = null;
        }
        view.setContentDescription(str4);
        e0 e0Var3 = this.Y;
        String str5 = (e0Var3 == null || (cVar2 = e0Var3.i) == null) ? null : cVar2.e;
        View view2 = this.C;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
            view2 = null;
        }
        view2.setContentDescription(str5);
        TextView textView28 = this.d;
        if (textView28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
            textView28 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar11 = this.p0;
        textView28.setText(cVar11 != null ? cVar11.c : null);
        TextView textView29 = this.e;
        if (textView29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
            textView29 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar12 = this.p0;
        textView29.setText(cVar12 != null ? cVar12.d : null);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar5 = this.q0;
        String strA = (aVar5 == null || (zVar2 = aVar5.k) == null || (qVar = zVar2.S) == null) ? null : qVar.a();
        TextView textView30 = this.d;
        if (textView30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
            textView30 = null;
        }
        r0.n0(textView30, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(strA));
        TextView textView31 = this.e;
        if (textView31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
            textView31 = null;
        }
        r0.n0(textView31, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(strA));
        TextView textView32 = this.d;
        if (textView32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
            textView32 = null;
        }
        TextView textView33 = this.e;
        if (textView33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
            textView33 = null;
        }
        for (TextView textView34 : CollectionsKt.listOf(new TextView[]{textView32, textView33})) {
            String string = textView34.getText().toString();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar6 = this.q0;
            textView34.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.b(string, (aVar6 == null || (zVar = aVar6.k) == null) ? null : zVar.d0));
        }
        ImageView imageView2 = this.x;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorDetailBack");
            imageView2 = null;
        }
        e0 e0Var4 = this.Y;
        imageView2.setContentDescription((e0Var4 == null || (oVar = e0Var4.l) == null) ? null : oVar.b());
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String string2 = arguments != null ? arguments.getString("vendorId") : null;
            this.O = string2;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.z;
            if (oTPublishersHeadlessSDK != null) {
                if (string2 == null) {
                    string2 = "";
                }
                vendorDetails = oTPublishersHeadlessSDK.getVendorDetails(OTVendorListMode.IAB, string2);
            } else {
                vendorDetails = null;
            }
            this.A = vendorDetails;
            if (vendorDetails != null) {
                String string3 = vendorDetails.getString("name");
                JSONObject jSONObject2 = this.A;
                JSONObject jSONObjectOptJSONObject = jSONObject2 != null ? jSONObject2.optJSONObject("dataRetention") : null;
                TextView textView35 = this.c;
                if (textView35 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                    textView35 = null;
                }
                textView35.setText(string3);
                TextView textView36 = this.c;
                if (textView36 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                    textView36 = null;
                }
                r0.o0(textView36, true);
                if (string3 != null && string3.length() != 0 && com.onetrust.otpublishers.headless.UI.mobiledatautils.d.i(requireContext())) {
                    Context contextRequireContext = requireContext();
                    LinearLayout linearLayout3 = this.M;
                    if (linearLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdLinearLyt");
                        linearLayout3 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(contextRequireContext, string3, linearLayout3, mi0.d.VD_consent_switch);
                    Context contextRequireContext2 = requireContext();
                    LinearLayout linearLayout4 = this.M;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdLinearLyt");
                        linearLayout4 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(contextRequireContext2, string3, linearLayout4, mi0.d.VD_LI_switch);
                }
                JSONObject jSONObject3 = this.A;
                JSONObject jSONObjectOptJSONObject2 = jSONObject3 != null ? jSONObject3.optJSONObject("urls") : null;
                if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject2) || jSONObjectOptJSONObject2 == null) {
                    strOptString = "";
                } else {
                    strOptString = jSONObjectOptJSONObject2.optString("privacy");
                    Intrinsics.checkNotNull(strOptString);
                }
                this.a = strOptString;
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                    TextView textView37 = this.d;
                    if (textView37 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                        textView37 = null;
                    }
                    textView37.setVisibility(8);
                }
                JSONObject jSONObject4 = this.A;
                JSONObject jSONObjectOptJSONObject3 = jSONObject4 != null ? jSONObject4.optJSONObject("urls") : null;
                if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject3) || jSONObjectOptJSONObject3 == null) {
                    strOptString2 = "";
                } else {
                    strOptString2 = jSONObjectOptJSONObject3.optString("legIntClaim");
                    Intrinsics.checkNotNull(strOptString2);
                }
                this.b = strOptString2;
                if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                    TextView textView38 = this.e;
                    if (textView38 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
                        textView38 = null;
                    }
                    textView38.setVisibility(0);
                }
                TextView textView39 = this.p;
                if (textView39 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanLabel");
                    textView39 = null;
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar13 = this.p0;
                String str6 = String.format("%s:", Arrays.copyOf(new Object[]{cVar13 != null ? cVar13.j : null}, 1));
                Intrinsics.checkNotNullExpressionValue(str6, "format(format, *args)");
                textView39.setText(str6);
                TextView textView40 = this.r;
                if (textView40 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanDesc");
                    textView40 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar14 = this.p0;
                textView40.setText(cVar14 != null ? cVar14.p : null);
                TextView textView41 = this.r;
                if (textView41 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanDesc");
                    textView41 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar15 = this.p0;
                textView41.setText(cVar15 != null ? cVar15.p : null);
                JSONObject jSONObject5 = this.A;
                if (jSONObject5 != null && (cVar = this.p0) != null) {
                    TextView textView42 = this.q;
                    if (textView42 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanValue");
                        textView42 = null;
                    }
                    textView42.setText(com.onetrust.otpublishers.headless.cmp.h.b(jSONObject5.optLong("cookieMaxAgeSeconds"), cVar));
                }
                JSONObject jSONObject6 = this.A;
                if (jSONObject6 == null || !jSONObject6.has("deviceStorageDisclosureUrl")) {
                    jSONObject = jSONObjectOptJSONObject;
                    RelativeLayout relativeLayout3 = this.v;
                    if (relativeLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("disclosureLyt");
                        relativeLayout3 = null;
                    }
                    relativeLayout3.setVisibility(8);
                } else {
                    TextView textView43 = this.s;
                    if (textView43 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
                        textView43 = null;
                    }
                    textView43.setVisibility(8);
                    TextView textView44 = this.s;
                    if (textView44 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
                        textView44 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar16 = this.p0;
                    String str7 = String.format("%s:", Arrays.copyOf(new Object[]{cVar16 != null ? cVar16.o : null}, 1));
                    Intrinsics.checkNotNullExpressionValue(str7, "format(format, *args)");
                    textView44.setText(str7);
                    TextView textView45 = this.s;
                    if (textView45 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
                        textView45 = null;
                    }
                    r0.o0(textView45, true);
                    JSONObject jSONObject7 = this.A;
                    String string4 = jSONObject7 != null ? jSONObject7.getString("deviceStorageDisclosureUrl") : null;
                    Context contextRequireContext3 = requireContext();
                    SharedPreferences sharedPreferences = contextRequireContext3.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                    boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z4) {
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext3, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext3, sharedPreferences, string5);
                            z = true;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext3, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextRequireContext3, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar = null;
                                z = true;
                            } else {
                                aVar = null;
                                z = false;
                            }
                        }
                        hVar = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext3, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextRequireContext3, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                            z = true;
                        } else {
                            aVar = null;
                            z = false;
                            hVar = null;
                        }
                    }
                    if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                        sharedPreferences = aVar;
                    } else if (z) {
                        sharedPreferences = hVar;
                    }
                    String string6 = sharedPreferences.getString("OT_CMP_PURPOSE_LIST_FOR_VENDOR_DETAILS", "");
                    JSONObject jSONObject8 = new JSONObject();
                    if (string6 != null && string6.length() != 0) {
                        jSONObject8 = new JSONObject(string6);
                    }
                    JSONObject jSONObject9 = new JSONObject();
                    if (jSONObject8.has("purposes")) {
                        jSONObject9 = jSONObject8.getJSONObject("purposes");
                        Intrinsics.checkNotNullExpressionValue(jSONObject9, "getJSONObject(...)");
                    }
                    if (string4 != null && string4.length() != 0) {
                        e eVar4 = new e(this, jSONObject9);
                        Context contextRequireContext4 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                        Intrinsics.checkNotNullParameter(contextRequireContext4, "requestContext");
                        SharedPreferences sharedPreferences2 = contextRequireContext4.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                        boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z5) {
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                jSONObject = jSONObjectOptJSONObject;
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext4, sharedPreferences2, string7);
                                hVar2 = null;
                            } else {
                                jSONObject = jSONObjectOptJSONObject;
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextRequireContext4, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                } else {
                                    aVar2 = null;
                                    hVar2 = null;
                                    z2 = false;
                                }
                            }
                            z2 = true;
                        } else {
                            jSONObject = jSONObjectOptJSONObject;
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextRequireContext4, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                z2 = true;
                            } else {
                                aVar2 = null;
                                hVar2 = null;
                                z2 = false;
                            }
                        }
                        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                            sharedPreferences2 = aVar2;
                        } else if (z2) {
                            sharedPreferences2 = hVar2;
                        }
                        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
                        OTSdkParams oTSdkParamsU = com.onetrust.otpublishers.headless.Internal.d.u(contextRequireContext4);
                        Intrinsics.checkNotNullExpressionValue(oTSdkParamsU, "getSDKParams(...)");
                        Intrinsics.checkNotNull(sharedPreferences2.getString("OTT_BLOBLOCATION", ""));
                        Intrinsics.checkNotNull(sharedPreferences2.getString("OTT_DOMAIN", ""));
                        Intrinsics.checkNotNull(sharedPreferences2.getString("OTT_LANG_CODE", ""));
                        com.onetrust.otpublishers.headless.cmp.h.w(contextRequireContext4);
                        Intrinsics.checkNotNullExpressionValue(com.onetrust.otpublishers.headless.Internal.Network.h.b(contextRequireContext4.getString(mi0.f.ot_sdk_version_name), oTSdkParamsU), "getSDKVersion(...)");
                        oTSdkParamsU.getOTCountryCode();
                        oTSdkParamsU.getOTRegionCode();
                        sharedPreferences2.getString("OT_CMP_OT_CONSENT_STR", "");
                        Intrinsics.checkNotNullParameter(sharedPreferences2, "sharedPreferences");
                        String string8 = sharedPreferences2.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
                        if (string8 == null || string8.length() == 0) {
                            sharedPreferences2.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
                        }
                        Intrinsics.checkNotNullParameter(sharedPreferences2, "sharedPreferences");
                        sharedPreferences2.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, "");
                        Intrinsics.checkNotNullParameter(sharedPreferences2, "sharedPreferences");
                        sharedPreferences2.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, "");
                        OTProfileSyncParams otProfileSyncParams = oTSdkParamsU.getOtProfileSyncParams();
                        if (otProfileSyncParams != null) {
                            String syncProfileAuth = otProfileSyncParams.getSyncProfileAuth();
                            if (syncProfileAuth != null && syncProfileAuth.length() != 0) {
                                otProfileSyncParams.getSyncProfileAuth();
                            }
                            String identifier = otProfileSyncParams.getIdentifier();
                            if (identifier != null && identifier.length() != 0) {
                                otProfileSyncParams.getIdentifier();
                            }
                            String identifierType = otProfileSyncParams.getIdentifierType();
                            if (identifierType != null && identifierType.length() != 0) {
                                otProfileSyncParams.getIdentifierType();
                            }
                        }
                        if (otProfileSyncParams == null || (syncProfile = otProfileSyncParams.getSyncProfile()) == null || syncProfile.length() == 0 || !Boolean.parseBoolean(otProfileSyncParams.getSyncProfile())) {
                            OTLogger.a("NetworkRequestHandler", 4, "OT Profile Sync params not set, sending syncProfile false.");
                        }
                        String uCPurposeFlowEnabled = oTSdkParamsU.getUCPurposeFlowEnabled();
                        if (uCPurposeFlowEnabled != null && uCPurposeFlowEnabled.length() > 0) {
                            Boolean.parseBoolean(oTSdkParamsU.getUCPurposeFlowEnabled());
                        }
                        Intrinsics.checkNotNullParameter(contextRequireContext4, "context");
                        SharedPreferences sharedPreferences3 = contextRequireContext4.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                        boolean z6 = com.onetrust.otpublishers.headless.cmp.h.a;
                        if (z6) {
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z6 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string9 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext4, sharedPreferences3, string9);
                                hVar3 = null;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, "OTT_DEFAULT_USER", 0);
                                }
                                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextRequireContext4, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar3 = null;
                                } else {
                                    aVar3 = null;
                                    hVar3 = null;
                                    z3 = false;
                                }
                            }
                            z3 = true;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextRequireContext4, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                                z3 = true;
                            } else {
                                aVar3 = null;
                                hVar3 = null;
                                z3 = false;
                            }
                        }
                        if (com.onetrust.otpublishers.headless.cmp.h.a && z3) {
                            sharedPreferences3 = aVar3;
                        } else if (z3) {
                            sharedPreferences3 = hVar3;
                        }
                        sharedPreferences3.getBoolean("OT_CMP_ADD_RENAME_HEADER", false);
                        Intrinsics.checkNotNullParameter(string4, "disclosureUrl");
                        Intrinsics.checkNotNullParameter(eVar4, "disclosureCallback");
                        OTLogger.a("OTCMP", 3, "IAB Vendor Disclosure API called ");
                        ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(string4).enqueue(new com.onetrust.otpublishers.headless.cmp.api.o(new JSONObject[1], eVar4));
                    }
                    o0(jSONObjectOptJSONObject);
                    u0(jSONObjectOptJSONObject);
                }
                jSONObjectOptJSONObject = jSONObject;
                o0(jSONObjectOptJSONObject);
                u0(jSONObjectOptJSONObject);
            }
        }
        TextView textView46 = this.o0;
        if (textView46 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otPoweredByLogo");
            textView46 = null;
        }
        OTConfiguration oTConfiguration = this.Z;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar7 = this.q0;
        com.onetrust.otpublishers.headless.cmp.ui.a.a(textView46, oTConfiguration, aVar7 != null ? aVar7.k : null);
    }
}

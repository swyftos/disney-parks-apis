package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.r0;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.UI.fragment.r1;
import com.onetrust.otpublishers.headless.UI.fragment.v2;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\bB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/x;", "Lcom/google/android/material/bottomsheet/b;", "Landroid/view/View$OnClickListener;", "", "Lcom/onetrust/otpublishers/headless/UI/a;", "Lcom/onetrust/otpublishers/headless/UI/adapter/t;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPPCDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPPCDetailsFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPPCDetailsFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1670:1\n1#2:1671\n1855#3,2:1672\n*S KotlinDebug\n*F\n+ 1 OTCMPPCDetailsFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPPCDetailsFragment\n*L\n1366#1:1672,2\n*E\n"})
public final class x extends com.google.android.material.bottomsheet.b implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a, com.onetrust.otpublishers.headless.UI.adapter.t {
    public static final /* synthetic */ int D0 = 0;
    public TextView A;
    public String A0;
    public TextView B;
    public String B0;
    public TextView C;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.b C0;
    public NestedScrollView D;

    @Nullable
    public com.google.android.material.bottomsheet.a E;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.j F;

    @Nullable
    public Context G;

    @Nullable
    public OTPublishersHeadlessSDK H;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.n I;
    public SwitchCompat J;
    public SwitchCompat K;
    public SwitchCompat L;
    public SwitchCompat M;
    public SwitchCompat N;
    public SwitchCompat O;
    public RecyclerView Q;
    public RelativeLayout R;
    public RelativeLayout S;

    @Nullable
    public String T;
    public FrameLayout W;
    public int X;
    public ImageView Y;
    public TextView Z;

    @Nullable
    public JSONObject a;
    public boolean b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;

    @Nullable
    public v2 h0;
    public TextView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;

    @Nullable
    public r1 m0;
    public TextView n;
    public TextView o;
    public boolean o0;
    public TextView p;
    public boolean p0;
    public TextView q;
    public boolean q0;
    public TextView r;
    public boolean r0;
    public TextView s;

    @Nullable
    public JSONObject s0;
    public TextView t;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.Helper.m t0;
    public TextView u;
    public TextView v;

    @Nullable
    public String v0;
    public TextView w;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.UIProperty.y w0;
    public TextView x;

    @Nullable
    public OTConfiguration x0;
    public TextView y;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a y0;
    public TextView z;

    @Nullable
    public String z0;

    @NotNull
    public String V = "bottom";

    @Nullable
    public com.onetrust.otpublishers.headless.Internal.Event.a n0 = new com.onetrust.otpublishers.headless.Internal.Event.a();

    @NotNull
    public final HashMap u0 = new HashMap();

    public static final class a {
        @NotNull
        public static x a(@Nullable com.onetrust.otpublishers.headless.Internal.Event.a aVar, @Nullable OTConfiguration oTConfiguration, @NotNull com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2) {
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(aVar2, "pcDataConfig");
            x xVar = new x();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
            xVar.setArguments(bundle);
            xVar.n0 = aVar;
            xVar.x0 = oTConfiguration;
            xVar.y0 = aVar2;
            return xVar;
        }

        public static final void b(ArrayList arrayList, JSONObject jSONObject) throws JSONException {
            int i = x.D0;
            if (!jSONObject.optBoolean("ShowSubgroup", false) || jSONObject.getJSONArray("firstPartyCookies").length() > 0) {
                String string = jSONObject.getString("groupId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(string);
            }
        }

        public static final boolean c(int i) {
            int i2 = x.D0;
            return i == mi0.d.view_legal_text_below || i == mi0.d.view_legal_text_parent || i == mi0.d.view_legal_text_parent_below_combined || i == mi0.d.view_legal_text_parent_below;
        }

        public static final boolean d(int i) {
            int i2 = x.D0;
            return i == mi0.d.sdk_list_link || i == mi0.d.sdk_list_link_child || i == mi0.d.sdk_list_link_child_below || i == mi0.d.sdk_list_link_parent_below_combined;
        }

        public static final boolean e(int i) {
            int i2 = x.D0;
            return i == mi0.d.vendors_list_link || i == mi0.d.vendors_list_link_below || i == mi0.d.vendors_list_link_parent || i == mi0.d.vendors_list_link_parent_below_combined;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void A0(x xVar, View view) {
        Intrinsics.checkNotNullParameter(xVar, "this$0");
        try {
            String str = xVar.B0;
            SwitchCompat switchCompat = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str = null;
            }
            CompoundButton compoundButton = xVar.K;
            if (compoundButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                compoundButton = null;
            }
            boolean zIsChecked = compoundButton.isChecked();
            SwitchCompat switchCompat2 = xVar.K;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                switchCompat2 = null;
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = xVar.H;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.updatePurposeLegitInterest(str, zIsChecked);
            }
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
            bVar.b = str;
            bVar.c = zIsChecked ? 1 : 0;
            if (xVar.t0 != null) {
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, xVar.n0);
            }
            Intrinsics.checkNotNull(switchCompat2);
            xVar.k0(switchCompat2, zIsChecked);
            SwitchCompat switchCompat3 = xVar.K;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            } else {
                switchCompat = switchCompat3;
            }
            xVar.x0(switchCompat, true);
        } catch (JSONException e) {
            OTLogger.g("OneTrust", "Error in setting subgroup consent parent for parentGroupLegitIntToggle " + e.getMessage());
        }
    }

    public static final void C0(x xVar, View view) {
        Intrinsics.checkNotNullParameter(xVar, "this$0");
        String str = xVar.B0;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
            str = null;
        }
        CompoundButton compoundButton = xVar.L;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            compoundButton = null;
        }
        boolean zIsChecked = compoundButton.isChecked();
        SwitchCompat switchCompat = xVar.L;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            switchCompat = null;
        }
        xVar.s0(str, zIsChecked, switchCompat);
        CompoundButton compoundButton2 = xVar.L;
        if (compoundButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            compoundButton2 = null;
        }
        boolean zIsChecked2 = compoundButton2.isChecked();
        String str3 = xVar.B0;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
        } else {
            str2 = str3;
        }
        xVar.r0(str2, zIsChecked2);
    }

    public static final void E0(x xVar, View view) {
        Intrinsics.checkNotNullParameter(xVar, "this$0");
        String str = xVar.B0;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
            str = null;
        }
        CompoundButton compoundButton = xVar.N;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            compoundButton = null;
        }
        boolean zIsChecked = compoundButton.isChecked();
        SwitchCompat switchCompat = xVar.N;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            switchCompat = null;
        }
        xVar.s0(str, zIsChecked, switchCompat);
        CompoundButton compoundButton2 = xVar.N;
        if (compoundButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            compoundButton2 = null;
        }
        boolean zIsChecked2 = compoundButton2.isChecked();
        String str3 = xVar.B0;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
        } else {
            str2 = str3;
        }
        xVar.r0(str2, zIsChecked2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void G0(x xVar, View view) {
        Intrinsics.checkNotNullParameter(xVar, "this$0");
        String str = xVar.B0;
        SwitchCompat switchCompat = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
            str = null;
        }
        CompoundButton compoundButton = xVar.M;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
            compoundButton = null;
        }
        boolean zIsChecked = compoundButton.isChecked();
        SwitchCompat switchCompat2 = xVar.M;
        if (switchCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
        } else {
            switchCompat = switchCompat2;
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = xVar.H;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updatePurposeLegitInterest(str, zIsChecked);
        }
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
        bVar.b = str;
        bVar.c = zIsChecked ? 1 : 0;
        if (xVar.t0 != null) {
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, xVar.n0);
        }
        Intrinsics.checkNotNull(switchCompat);
        xVar.k0(switchCompat, zIsChecked);
    }

    public static final void o0(final x xVar, DialogInterface dialogInterface) {
        String strOptString;
        Intrinsics.checkNotNullParameter(xVar, "this$0");
        com.google.android.material.bottomsheet.a aVar = dialogInterface instanceof com.google.android.material.bottomsheet.a ? (com.google.android.material.bottomsheet.a) dialogInterface : null;
        xVar.E = aVar;
        if (aVar != null) {
            if (xVar.t0 != null) {
                com.onetrust.otpublishers.headless.UI.Helper.m.u(xVar.getActivity(), aVar);
            }
            aVar.setCancelable(false);
            JSONObject jSONObject = xVar.s0;
            if (jSONObject != null && (strOptString = jSONObject.optString("groupName")) != null) {
                Intrinsics.checkNotNull(strOptString);
                aVar.setTitle(strOptString);
            }
            aVar.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.w
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return x.v0(this.a, dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    public static final void p0(x xVar, View view) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(xVar, "this$0");
        try {
            String str = xVar.B0;
            SwitchCompat switchCompat = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str = null;
            }
            CompoundButton compoundButton = xVar.J;
            if (compoundButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                compoundButton = null;
            }
            boolean zIsChecked = compoundButton.isChecked();
            SwitchCompat switchCompat2 = xVar.J;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                switchCompat2 = null;
            }
            xVar.s0(str, zIsChecked, switchCompat2);
            String str2 = xVar.B0;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str2 = null;
            }
            CompoundButton compoundButton2 = xVar.J;
            if (compoundButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                compoundButton2 = null;
            }
            JSONObject jSONObject = xVar.s0;
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("firstPartyCookies")) != null && jSONArrayOptJSONArray.length() > 0) {
                xVar.r0(str2, compoundButton2.isChecked());
            }
            SwitchCompat switchCompat3 = xVar.J;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            } else {
                switchCompat = switchCompat3;
            }
            xVar.x0(switchCompat, false);
        } catch (JSONException e) {
            OTLogger.g("OneTrust", "Error in setting subgroup consent parent for parentGroupConsentToggle " + e.getMessage());
        }
    }

    public static final boolean v0(x xVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(xVar, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (keyEvent.getAction() != 1 || i != 4) {
            return false;
        }
        xVar.dismiss();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.n nVar = xVar.I;
        if (nVar == null) {
            return false;
        }
        nVar.a(4);
        return false;
    }

    public static final void y0(x xVar, View view) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(xVar, "this$0");
        try {
            String str = xVar.B0;
            SwitchCompat switchCompat = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str = null;
            }
            CompoundButton compoundButton = xVar.O;
            if (compoundButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                compoundButton = null;
            }
            boolean zIsChecked = compoundButton.isChecked();
            SwitchCompat switchCompat2 = xVar.O;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                switchCompat2 = null;
            }
            xVar.s0(str, zIsChecked, switchCompat2);
            String str2 = xVar.B0;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str2 = null;
            }
            CompoundButton compoundButton2 = xVar.O;
            if (compoundButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                compoundButton2 = null;
            }
            JSONObject jSONObject = xVar.s0;
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("firstPartyCookies")) != null && jSONArrayOptJSONArray.length() > 0) {
                xVar.r0(str2, compoundButton2.isChecked());
            }
            SwitchCompat switchCompat3 = xVar.O;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
            } else {
                switchCompat = switchCompat3;
            }
            xVar.x0(switchCompat, false);
        } catch (JSONException e) {
            OTLogger.g("OneTrust", "Error in setting subgroup consent parent for parentGroupConsentToggleNonIab " + e.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:142:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:317:0x045f  */
    /* JADX WARN: Code duplicated, block: B:319:0x0463  */
    /* JADX WARN: Code duplicated, block: B:321:0x0467  */
    /* JADX WARN: Code duplicated, block: B:324:0x0473  */
    /* JADX WARN: Code duplicated, block: B:326:0x047b  */
    /* JADX WARN: Code duplicated, block: B:328:0x047f  */
    /* JADX WARN: Code duplicated, block: B:331:0x048b  */
    /* JADX WARN: Code duplicated, block: B:334:0x0498  */
    /* JADX WARN: Code duplicated, block: B:337:0x04a3  */
    public final void B0() throws JSONException {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar;
        View view;
        TextView textView5;
        View view2;
        TextView textView6;
        View view3;
        TextView textView7;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3;
        JSONObject jSONObject;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar4;
        String str;
        String str2;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.y0;
        this.b = aVar != null && aVar.b;
        S0();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar2 = this.C0;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar2 = null;
        }
        this.v0 = bVar2.b;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar3 = this.C0;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar3 = null;
        }
        this.r0 = bVar3.i;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar4 = this.C0;
        if (bVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar4 = null;
        }
        String str3 = bVar4.g;
        this.V = str3;
        if (str3 == null || str3.length() == 0) {
            this.V = "bottom";
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar5 = this.C0;
        if (bVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar5 = null;
        }
        if (bVar5.e) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar6 = this.C0;
            if (bVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar6 = null;
            }
            if (bVar6.i && (str2 = this.V) != null) {
                if (Intrinsics.areEqual(str2, "bottom")) {
                    TextView textView8 = this.z;
                    if (textView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
                        textView8 = null;
                    }
                    textView8.setVisibility(0);
                } else if (Intrinsics.areEqual(this.V, "top")) {
                    TextView textView9 = this.z;
                    if (textView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
                        textView9 = null;
                    }
                    textView9.setVisibility(8);
                    TextView textView10 = this.v;
                    if (textView10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
                        textView10 = null;
                    }
                    textView10.setVisibility(0);
                }
            }
            JSONObject jSONObject2 = this.s0;
            if (jSONObject2 != null) {
                TextView textView11 = this.x;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
                    textView11 = null;
                }
                TextView textView12 = this.s;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
                    textView12 = null;
                }
                u0(jSONObject2, textView11, textView12, this.V);
            }
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar7 = this.C0;
            if (bVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar7 = null;
            }
            if (!bVar7.f) {
                T0();
                JSONObject jSONObject3 = this.s0;
                if (jSONObject3 != null) {
                    TextView textView13 = this.o;
                    if (textView13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showVendorListBottom");
                        textView13 = null;
                    }
                    TextView textView14 = this.j;
                    if (textView14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                        textView14 = null;
                    }
                    u0(jSONObject3, textView13, textView14, this.V);
                }
            }
        }
        RelativeLayout relativeLayout = this.R;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
            relativeLayout = null;
        }
        relativeLayout.setPadding(0, 0, 0, 80);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.y0;
        if (aVar2 == null || !aVar2.b) {
            textView = this.j;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                textView = null;
            }
            textView.setVisibility(8);
            textView2 = this.f;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                textView2 = null;
            }
            textView2.setVisibility(8);
            textView3 = this.k;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                textView3 = null;
            }
            textView3.setVisibility(8);
            textView4 = this.l;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                textView4 = null;
            }
            textView4.setVisibility(8);
            bVar = this.C0;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar = null;
            }
            if (!bVar.f) {
                T0();
            }
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar8 = this.C0;
            if (bVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar8 = null;
            }
            if (!bVar8.f || (str = this.V) == null) {
                textView = this.j;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                    textView = null;
                }
                textView.setVisibility(8);
                textView2 = this.f;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                    textView2 = null;
                }
                textView2.setVisibility(8);
                textView3 = this.k;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                    textView3 = null;
                }
                textView3.setVisibility(8);
                textView4 = this.l;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    textView4 = null;
                }
                textView4.setVisibility(8);
                bVar = this.C0;
                if (bVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                    bVar = null;
                }
                if (!bVar.f) {
                    T0();
                }
            } else if (Intrinsics.areEqual(str, "bottom")) {
                TextView textView15 = this.o;
                if (textView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorListBottom");
                    textView15 = null;
                }
                textView15.setVisibility(0);
                TextView textView16 = this.f;
                if (textView16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                    textView16 = null;
                }
                textView16.setVisibility(0);
                TextView textView17 = this.k;
                if (textView17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                    textView17 = null;
                }
                textView17.setVisibility(0);
                TextView textView18 = this.j;
                if (textView18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                    textView18 = null;
                }
                textView18.setVisibility(8);
                TextView textView19 = this.p;
                if (textView19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
                    textView19 = null;
                }
                h0(textView19);
                TextView textView20 = this.l;
                if (textView20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    textView20 = null;
                }
                textView20.setVisibility(8);
            } else if (Intrinsics.areEqual(this.V, "top")) {
                TextView textView21 = this.j;
                if (textView21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                    textView21 = null;
                }
                textView21.setVisibility(0);
                TextView textView22 = this.f;
                if (textView22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                    textView22 = null;
                }
                textView22.setVisibility(0);
                TextView textView23 = this.k;
                if (textView23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                    textView23 = null;
                }
                textView23.setVisibility(0);
                TextView textView24 = this.l;
                if (textView24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    textView24 = null;
                }
                h0(textView24);
                TextView textView25 = this.o;
                if (textView25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorListBottom");
                    textView25 = null;
                }
                textView25.setVisibility(8);
                TextView textView26 = this.p;
                if (textView26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
                    textView26 = null;
                }
                textView26.setVisibility(8);
            }
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = this.w0;
        this.T = (yVar == null || (cVar4 = yVar.m) == null) ? null : cVar4.e;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar9 = this.C0;
        if (bVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar9 = null;
        }
        if (bVar9.e) {
            w0();
        } else {
            RelativeLayout relativeLayout2 = this.S;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("singleItemLayout");
                relativeLayout2 = null;
            }
            relativeLayout2.setPadding(0, 0, 0, 0);
            TextView textView27 = this.v;
            if (textView27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
                textView27 = null;
            }
            textView27.setVisibility(8);
            FrameLayout frameLayout = this.W;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupLayout");
                frameLayout = null;
            }
            frameLayout.setVisibility(0);
            View view4 = this.Q;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGroupRv");
                view4 = null;
            }
            view4.setVisibility(8);
            TextView textView28 = this.c;
            if (textView28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupName");
                textView28 = null;
            }
            textView28.setVisibility(8);
            TextView textView29 = this.i;
            if (textView29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupDesc");
                textView29 = null;
            }
            if (com.onetrust.otpublishers.headless.Internal.d.v(this.T)) {
                textView29.setVisibility(8);
            } else {
                textView29.setVisibility(0);
            }
            TextView textView30 = this.h;
            if (textView30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                textView30 = null;
            }
            textView30.setVisibility(8);
            View view5 = this.J;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                view5 = null;
            }
            view5.setVisibility(8);
            View view6 = this.K;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                view6 = null;
            }
            view6.setVisibility(8);
            TextView textView31 = this.d;
            if (textView31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                textView31 = null;
            }
            textView31.setVisibility(8);
            TextView textView32 = this.k;
            if (textView32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                textView32 = null;
            }
            textView32.setVisibility(8);
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar2 = this.w0;
            String str4 = (yVar2 == null || (cVar = yVar2.k) == null) ? null : cVar.e;
            TextView textView33 = this.g;
            if (textView33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGroupName");
                textView33 = null;
            }
            textView33.setText(str4);
            TextView textView34 = this.g;
            if (textView34 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGroupName");
                textView34 = null;
            }
            r0.o0(textView34, true);
            TextView textView35 = this.c;
            if (textView35 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupName");
                textView35 = null;
            }
            r0.o0(textView35, true);
            if (this.t0 != null) {
                Context contextRequireContext = requireContext();
                TextView textView36 = this.i;
                if (textView36 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupDesc");
                    textView36 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext, textView36, this.T);
            }
            if (this.t0 != null) {
                Context contextRequireContext2 = requireContext();
                TextView textView37 = this.h;
                if (textView37 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                    textView37 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext2, textView37, this.T);
            }
            if (StringsKt.equals(this.v0, "legal", true)) {
                String str5 = this.A0;
                if (str5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupType");
                    str5 = null;
                }
                if (!Intrinsics.areEqual(str5, "COOKIE")) {
                    if (this.t0 != null) {
                        Context contextRequireContext3 = requireContext();
                        TextView textView38 = this.i;
                        if (textView38 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupDesc");
                            textView38 = null;
                        }
                        com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext3, textView38, this.T);
                    }
                    TextView textView39 = this.p;
                    if (textView39 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
                        textView39 = null;
                    }
                    textView39.setVisibility(8);
                    TextView textView40 = this.t;
                    if (textView40 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                        textView40 = null;
                    }
                    textView40.setVisibility(8);
                    TextView textView41 = this.l;
                    if (textView41 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                        textView41 = null;
                    }
                    textView41.setVisibility(8);
                    TextView textView42 = this.u;
                    if (textView42 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
                        textView42 = null;
                    }
                    textView42.setVisibility(8);
                }
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar10 = this.C0;
            if (bVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar10 = null;
            }
            this.p0 = bVar10.c;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar11 = this.C0;
            if (bVar11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar11 = null;
            }
            this.q0 = bVar11.d;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar12 = this.C0;
            if (bVar12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar12 = null;
            }
            if (bVar12.a) {
                View view7 = this.L;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                    view7 = null;
                }
                view7.setVisibility(8);
                View view8 = this.J;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                    view8 = null;
                }
                view8.setVisibility(8);
                View view9 = this.M;
                if (view9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                    view9 = null;
                }
                view9.setVisibility(8);
                View view10 = this.K;
                if (view10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                    view10 = null;
                }
                view10.setVisibility(8);
                TextView textView43 = this.k;
                if (textView43 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                    textView43 = null;
                }
                textView43.setVisibility(8);
                TextView textView44 = this.f;
                if (textView44 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                    textView44 = null;
                }
                textView44.setVisibility(8);
                if (this.b) {
                    TextView textView45 = this.d;
                    if (textView45 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                        textView45 = null;
                    }
                    textView45.setVisibility(8);
                    TextView textView46 = this.n;
                    if (textView46 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveText");
                        textView46 = null;
                    }
                    textView46.setVisibility(8);
                    TextView textView47 = this.B;
                    if (textView47 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveTextNonIab");
                        textView47 = null;
                    }
                    textView47.setVisibility(8);
                    TextView textView48 = this.e;
                    if (textView48 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentText");
                        textView48 = null;
                    }
                    textView48.setVisibility(0);
                    TextView textView49 = this.m;
                    if (textView49 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveText");
                        textView49 = null;
                    }
                    textView49.setVisibility(0);
                } else {
                    TextView textView50 = this.e;
                    if (textView50 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentText");
                        textView50 = null;
                    }
                    textView50.setVisibility(8);
                    TextView textView51 = this.m;
                    if (textView51 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveText");
                        textView51 = null;
                    }
                    textView51.setVisibility(8);
                    TextView textView52 = this.B;
                    if (textView52 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveTextNonIab");
                        textView52 = null;
                    }
                    textView52.setVisibility(0);
                }
            } else {
                if (this.p0) {
                    String str6 = this.A0;
                    if (str6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupType");
                        str6 = null;
                    }
                    if (!Intrinsics.areEqual(str6, "IAB2_PURPOSE")) {
                        String str7 = this.A0;
                        if (str7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupType");
                            str7 = null;
                        }
                        if (!Intrinsics.areEqual(str7, "IAB2V2_PURPOSE")) {
                            view = this.M;
                            if (view == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                view = null;
                            }
                            view.setVisibility(4);
                            textView5 = this.f;
                            if (textView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                textView5 = null;
                            }
                            textView5.setVisibility(8);
                            view2 = this.K;
                            if (view2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                                view2 = null;
                            }
                            view2.setVisibility(8);
                            textView6 = this.k;
                            if (textView6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                                textView6 = null;
                            }
                            textView6.setVisibility(8);
                        } else if (this.o0) {
                            view3 = this.M;
                            if (view3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                view3 = null;
                            }
                            view3.setVisibility(0);
                            textView7 = this.f;
                            if (textView7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                textView7 = null;
                            }
                            textView7.setVisibility(0);
                        } else {
                            view = this.M;
                            if (view == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                view = null;
                            }
                            view.setVisibility(4);
                            textView5 = this.f;
                            if (textView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                textView5 = null;
                            }
                            textView5.setVisibility(8);
                            view2 = this.K;
                            if (view2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                                view2 = null;
                            }
                            view2.setVisibility(8);
                            textView6 = this.k;
                            if (textView6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                                textView6 = null;
                            }
                            textView6.setVisibility(8);
                        }
                    } else if (this.o0) {
                        view3 = this.M;
                        if (view3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                            view3 = null;
                        }
                        view3.setVisibility(0);
                        textView7 = this.f;
                        if (textView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                            textView7 = null;
                        }
                        textView7.setVisibility(0);
                    } else {
                        view = this.M;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                            view = null;
                        }
                        view.setVisibility(4);
                        textView5 = this.f;
                        if (textView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                            textView5 = null;
                        }
                        textView5.setVisibility(8);
                        view2 = this.K;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                            view2 = null;
                        }
                        view2.setVisibility(8);
                        textView6 = this.k;
                        if (textView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                            textView6 = null;
                        }
                        textView6.setVisibility(8);
                    }
                } else {
                    view = this.M;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                        view = null;
                    }
                    view.setVisibility(4);
                    textView5 = this.f;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                        textView5 = null;
                    }
                    textView5.setVisibility(8);
                    view2 = this.K;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                        view2 = null;
                    }
                    view2.setVisibility(8);
                    textView6 = this.k;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                        textView6 = null;
                    }
                    textView6.setVisibility(8);
                }
                if (!this.q0) {
                    View view11 = this.L;
                    if (view11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                        view11 = null;
                    }
                    view11.setVisibility(8);
                    TextView textView53 = this.e;
                    if (textView53 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentText");
                        textView53 = null;
                    }
                    textView53.setVisibility(8);
                    View view12 = this.J;
                    if (view12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                        view12 = null;
                    }
                    view12.setVisibility(8);
                    TextView textView54 = this.d;
                    if (textView54 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                        textView54 = null;
                    }
                    textView54.setVisibility(8);
                } else if (this.b) {
                    View view13 = this.L;
                    if (view13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                        view13 = null;
                    }
                    view13.setVisibility(0);
                    TextView textView55 = this.e;
                    if (textView55 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentText");
                        textView55 = null;
                    }
                    textView55.setVisibility(0);
                } else {
                    View view14 = this.L;
                    if (view14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                        view14 = null;
                    }
                    view14.setVisibility(8);
                    TextView textView56 = this.e;
                    if (textView56 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentText");
                        textView56 = null;
                    }
                    textView56.setVisibility(8);
                    View view15 = this.N;
                    if (view15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
                        view15 = null;
                    }
                    view15.setVisibility(0);
                    View view16 = this.O;
                    if (view16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                        view16 = null;
                    }
                    view16.setVisibility(8);
                }
            }
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVar3 = this.w0;
        if (yVar3 != null && (cVar3 = yVar3.p) != null && (jSONObject = this.s0) != null && jSONObject.optInt("consentToggleStatus") == 2 && com.onetrust.otpublishers.headless.Internal.d.v(cVar3.e)) {
            TextView textView57 = this.d;
            if (textView57 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                textView57 = null;
            }
            textView57.setVisibility(8);
            TextView textView58 = this.n;
            if (textView58 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveText");
                textView58 = null;
            }
            textView58.setVisibility(8);
            TextView textView59 = this.m;
            if (textView59 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveText");
                textView59 = null;
            }
            textView59.setVisibility(8);
            TextView textView60 = this.e;
            if (textView60 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentText");
                textView60 = null;
            }
            textView60.setVisibility(8);
        }
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.i(requireContext())) {
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar4 = this.w0;
            String str8 = (yVar4 == null || (cVar2 = yVar4.k) == null) ? null : cVar2.e;
            if (str8 != null) {
                Context contextRequireContext4 = requireContext();
                RelativeLayout relativeLayout3 = this.R;
                if (relativeLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout3 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(contextRequireContext4, str8, relativeLayout3, mi0.d.parent_group_consent_toggle);
                Context contextRequireContext5 = requireContext();
                RelativeLayout relativeLayout4 = this.R;
                if (relativeLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout4 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(contextRequireContext5, str8, relativeLayout4, mi0.d.parent_group_li_toggle);
                Context contextRequireContext6 = requireContext();
                RelativeLayout relativeLayout5 = this.R;
                if (relativeLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout5 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(contextRequireContext6, str8, relativeLayout5, mi0.d.consent_toggle);
                Context contextRequireContext7 = requireContext();
                RelativeLayout relativeLayout6 = this.R;
                if (relativeLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout6 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(contextRequireContext7, str8, relativeLayout6, mi0.d.legitInt_toggle);
                Context contextRequireContext8 = requireContext();
                RelativeLayout relativeLayout7 = this.R;
                if (relativeLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout7 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(contextRequireContext8, str8, relativeLayout7, mi0.d.consent_toggle_non_iab);
                Context contextRequireContext9 = requireContext();
                RelativeLayout relativeLayout8 = this.R;
                if (relativeLayout8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout8 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(contextRequireContext9, str8, relativeLayout8, mi0.d.parent_consent_toggle_non_iab);
            }
        }
        TextView textView61 = this.Z;
        if (textView61 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otPoweredByLogo");
            textView61 = null;
        }
        OTConfiguration oTConfiguration = this.x0;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = this.y0;
        com.onetrust.otpublishers.headless.cmp.ui.a.a(textView61, oTConfiguration, aVar3 != null ? aVar3.k : null);
        M0();
    }

    public final void D0() throws JSONException {
        JSONObject jSONObject = this.s0;
        if (jSONObject != null) {
            if (jSONObject.has("children") || jSONObject.getJSONArray("children").length() > 0) {
                JSONArray jSONArray = jSONObject.getJSONArray("children");
                Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (jSONObject2.getBoolean("isIabPurpose")) {
                        HashMap map = this.u0;
                        String string = jSONObject2.getString("groupId");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = jSONObject2.getString("type");
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        map.put(string, string2);
                    }
                }
            }
        }
    }

    public final void F0() {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.C0;
        SwitchCompat switchCompat = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar = null;
        }
        String str = bVar.h;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
        boolean z = false;
        boolean z2 = oTPublishersHeadlessSDK != null && oTPublishersHeadlessSDK.getPurposeConsentLocal(str) == 1;
        if (!this.b) {
            SwitchCompat switchCompat2 = this.O;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                switchCompat2 = null;
            }
            switchCompat2.setChecked(z2);
            SwitchCompat switchCompat3 = this.O;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                switchCompat3 = null;
            }
            k0(switchCompat3, z2);
            SwitchCompat switchCompat4 = this.N;
            if (switchCompat4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
                switchCompat4 = null;
            }
            switchCompat4.setChecked(z2);
            SwitchCompat switchCompat5 = this.N;
            if (switchCompat5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            } else {
                switchCompat = switchCompat5;
            }
            k0(switchCompat, z2);
            return;
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.H;
        if (oTPublishersHeadlessSDK2 != null && oTPublishersHeadlessSDK2.getPurposeLegitInterestLocal(str) == 1) {
            z = true;
        }
        SwitchCompat switchCompat6 = this.J;
        if (switchCompat6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            switchCompat6 = null;
        }
        switchCompat6.setChecked(z2);
        SwitchCompat switchCompat7 = this.K;
        if (switchCompat7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            switchCompat7 = null;
        }
        switchCompat7.setChecked(z);
        SwitchCompat switchCompat8 = this.J;
        if (switchCompat8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            switchCompat8 = null;
        }
        k0(switchCompat8, z2);
        SwitchCompat switchCompat9 = this.K;
        if (switchCompat9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            switchCompat9 = null;
        }
        k0(switchCompat9, z);
        SwitchCompat switchCompat10 = this.L;
        if (switchCompat10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            switchCompat10 = null;
        }
        switchCompat10.setChecked(z2);
        SwitchCompat switchCompat11 = this.L;
        if (switchCompat11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            switchCompat11 = null;
        }
        k0(switchCompat11, z2);
        SwitchCompat switchCompat12 = this.M;
        if (switchCompat12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
            switchCompat12 = null;
        }
        switchCompat12.setChecked(z);
        SwitchCompat switchCompat13 = this.M;
        if (switchCompat13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
        } else {
            switchCompat = switchCompat13;
        }
        k0(switchCompat, z);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    public final void K0() {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB2;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVarK;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB3;
        boolean z;
        JSONArray jSONArray;
        r1 r1Var = this.m0;
        boolean z2 = true;
        if ((r1Var == null || !r1Var.isAdded()) && getActivity() != null) {
            Bundle bundle = new Bundle();
            try {
                ArrayList arrayList = new ArrayList();
                JSONObject jSONObject = this.s0;
                Intrinsics.checkNotNull(jSONObject);
                a.b(arrayList, jSONObject);
                JSONObject jSONObject2 = this.s0;
                String strE = null;
                Boolean boolValueOf = jSONObject2 != null ? Boolean.valueOf(jSONObject2.optBoolean("ShowSubgroup", false)) : null;
                if (com.onetrust.otpublishers.headless.cmp.h.a.d()) {
                    JSONObject jSONObject3 = this.s0;
                    if (jSONObject3 == null || !jSONObject3.has("children")) {
                        z = false;
                    } else {
                        JSONObject jSONObject4 = this.s0;
                        if (((jSONObject4 == null || (jSONArray = jSONObject4.getJSONArray("children")) == null) ? 0 : jSONArray.length()) > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
                JSONObject jSONObject5 = this.s0;
                if (jSONObject5 == null || !jSONObject5.has(com.onetrust.otpublishers.headless.cmp.h.a.b("SubGroups", "children"))) {
                    z2 = false;
                }
                if (z2 && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    JSONObject jSONObject6 = this.s0;
                    JSONArray jSONArray2 = jSONObject6 != null ? jSONObject6.getJSONArray(com.onetrust.otpublishers.headless.cmp.h.a.b("SubGroups", "children")) : null;
                    if (jSONArray2 != null) {
                        int length = jSONArray2.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject7 = jSONArray2.getJSONObject(i);
                            Intrinsics.checkNotNull(jSONObject7);
                            a.b(arrayList, jSONObject7);
                        }
                    }
                }
                bundle.putString("OT_GROUP_ID_LIST", arrayList.toString());
                JSONObject jSONObject8 = this.s0;
                bundle.putString("GroupName", jSONObject8 != null ? jSONObject8.getString(com.onetrust.otpublishers.headless.cmp.h.a.b("GroupName", "groupName")) : null);
                JSONObject jSONObject9 = this.s0;
                bundle.putString("CustomGroupId", jSONObject9 != null ? jSONObject9.getString(com.onetrust.otpublishers.headless.cmp.h.a.b("CustomGroupId", "groupId")) : null);
                bundle.putString("sdkLevelOptOutShow", this.z0);
                com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = this.w0;
                bundle.putString("SDK_LIST_VIEW_TITLE", (yVar == null || (qVarK = yVar.k()) == null || (cVarB3 = qVarK.b()) == null) ? null : cVarB3.c());
                com.onetrust.otpublishers.headless.UI.UIProperty.y yVar2 = this.w0;
                bundle.putString("ALWAYS_ACTIVE_TEXT", (yVar2 == null || (cVarB2 = yVar2.b()) == null) ? null : cVarB2.c());
                com.onetrust.otpublishers.headless.UI.UIProperty.y yVar3 = this.w0;
                if (yVar3 != null && (cVarB = yVar3.b()) != null) {
                    strE = cVarB.e();
                }
                bundle.putString("ALWAYS_ACTIVE_TEXT_COLOR", strE);
            } catch (JSONException e) {
                OTLogger.g("OTPCDetail", "error in passing sdklist : " + e.getMessage());
            }
            r1 r1Var2 = this.m0;
            if (r1Var2 != null) {
                r1Var2.setArguments(bundle);
            }
            r1 r1Var3 = this.m0;
            if (r1Var3 != null) {
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.k(requireActivity(), r1Var3, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
            }
        }
    }

    public final void L0() {
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.y0;
        TextView textView = null;
        String str = (aVar == null || (zVar = aVar.k) == null) ? null : zVar.y;
        if (str == null || str.length() == 0) {
            return;
        }
        TextView textView2 = this.q;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabIllustration");
            textView2 = null;
        }
        r0.n0(textView2, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView3 = this.r;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("illustrationLinkParent");
            textView3 = null;
        }
        r0.n0(textView3, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView4 = this.z;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
            textView4 = null;
        }
        r0.n0(textView4, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView5 = this.A;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListBelow");
            textView5 = null;
        }
        r0.n0(textView5, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView6 = this.v;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
            textView6 = null;
        }
        r0.n0(textView6, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView7 = this.w;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKList");
            textView7 = null;
        }
        r0.n0(textView7, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView8 = this.x;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
            textView8 = null;
        }
        r0.n0(textView8, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView9 = this.s;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
            textView9 = null;
        }
        r0.n0(textView9, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView10 = this.o;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListBottom");
            textView10 = null;
        }
        r0.n0(textView10, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView11 = this.j;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
        } else {
            textView = textView11;
        }
        r0.n0(textView, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
    }

    public final void M0() {
        View view = this.J;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                x.p0(this.a, view3);
            }
        });
        View view3 = this.O;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                x.y0(this.a, view4);
            }
        });
        View view4 = this.K;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            view4 = null;
        }
        view4.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                x.A0(this.a, view5);
            }
        });
        View view5 = this.L;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            view5 = null;
        }
        view5.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                x.C0(this.a, view6);
            }
        });
        View view6 = this.N;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
        } else {
            view2 = view6;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                x.E0(this.a, view7);
            }
        });
        P0();
    }

    public final void O0() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        TextView textView8;
        TextView textView9;
        TextView textView10;
        TextView textView11;
        TextView textView12;
        TextView textView13;
        TextView textView14;
        TextView textView15;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.y0;
        String str = (aVar == null || (zVar = aVar.k) == null) ? null : zVar.d0;
        TextView textView16 = this.j;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
            textView = null;
        } else {
            textView = textView16;
        }
        TextView textView17 = this.o;
        if (textView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListBottom");
            textView2 = null;
        } else {
            textView2 = textView17;
        }
        TextView textView18 = this.s;
        if (textView18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
            textView3 = null;
        } else {
            textView3 = textView18;
        }
        TextView textView19 = this.x;
        if (textView19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
            textView4 = null;
        } else {
            textView4 = textView19;
        }
        TextView textView20 = this.w;
        if (textView20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKList");
            textView5 = null;
        } else {
            textView5 = textView20;
        }
        TextView textView21 = this.v;
        if (textView21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
            textView6 = null;
        } else {
            textView6 = textView21;
        }
        TextView textView22 = this.A;
        if (textView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListBelow");
            textView7 = null;
        } else {
            textView7 = textView22;
        }
        TextView textView23 = this.z;
        if (textView23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
            textView8 = null;
        } else {
            textView8 = textView23;
        }
        TextView textView24 = this.u;
        if (textView24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
            textView9 = null;
        } else {
            textView9 = textView24;
        }
        TextView textView25 = this.t;
        if (textView25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
            textView10 = null;
        } else {
            textView10 = textView25;
        }
        TextView textView26 = this.l;
        if (textView26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
            textView11 = null;
        } else {
            textView11 = textView26;
        }
        TextView textView27 = this.p;
        if (textView27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
            textView12 = null;
        } else {
            textView12 = textView27;
        }
        TextView textView28 = this.y;
        if (textView28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
            textView13 = null;
        } else {
            textView13 = textView28;
        }
        TextView textView29 = this.q;
        if (textView29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabIllustration");
            textView14 = null;
        } else {
            textView14 = textView29;
        }
        TextView textView30 = this.r;
        if (textView30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("illustrationLinkParent");
            textView15 = null;
        } else {
            textView15 = textView30;
        }
        for (TextView textView31 : CollectionsKt.listOf(new TextView[]{textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15})) {
            textView31.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.b(textView31.getText().toString(), str));
        }
    }

    public final void P0() {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
        if (oTPublishersHeadlessSDK != null) {
            String str = this.B0;
            View view = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str = null;
            }
            int purposeLegitInterestLocal = oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(str);
            SwitchCompat switchCompat = this.M;
            if (switchCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                switchCompat = null;
            }
            switchCompat.setChecked(purposeLegitInterestLocal == 1);
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = this.w0;
            if (yVar != null) {
                if (purposeLegitInterestLocal == 1) {
                    Context context = this.G;
                    if (context != null && this.t0 != null) {
                        SwitchCompat switchCompat2 = this.M;
                        if (switchCompat2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                            switchCompat2 = null;
                        }
                        com.onetrust.otpublishers.headless.UI.Helper.m.m(context, switchCompat2, yVar.e, yVar.c);
                    }
                } else {
                    Context context2 = this.G;
                    if (context2 != null && this.t0 != null) {
                        SwitchCompat switchCompat3 = this.M;
                        if (switchCompat3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                            switchCompat3 = null;
                        }
                        com.onetrust.otpublishers.headless.UI.Helper.m.m(context2, switchCompat3, yVar.e, yVar.d);
                    }
                }
            }
            View view2 = this.M;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
            } else {
                view = view2;
            }
            view.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    x.G0(this.a, view3);
                }
            });
        }
    }

    public final void Q0() {
        TextView textView = this.l;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
            textView = null;
        }
        TextView textView3 = this.l;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
            textView3 = null;
        }
        textView.setPaintFlags(textView3.getPaintFlags() | 8);
        TextView textView4 = this.p;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
            textView4 = null;
        }
        TextView textView5 = this.p;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
            textView5 = null;
        }
        textView4.setPaintFlags(textView5.getPaintFlags() | 8);
        TextView textView6 = this.q;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabIllustration");
            textView6 = null;
        }
        TextView textView7 = this.q;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabIllustration");
            textView7 = null;
        }
        textView6.setPaintFlags(textView7.getPaintFlags() | 8);
        TextView textView8 = this.r;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("illustrationLinkParent");
            textView8 = null;
        }
        TextView textView9 = this.r;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("illustrationLinkParent");
            textView9 = null;
        }
        textView8.setPaintFlags(textView9.getPaintFlags() | 8);
        TextView textView10 = this.t;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
            textView10 = null;
        }
        TextView textView11 = this.t;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
            textView11 = null;
        }
        textView10.setPaintFlags(textView11.getPaintFlags() | 8);
        TextView textView12 = this.u;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
            textView12 = null;
        }
        TextView textView13 = this.u;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
            textView13 = null;
        }
        textView12.setPaintFlags(textView13.getPaintFlags() | 8);
        TextView textView14 = this.y;
        if (textView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
            textView14 = null;
        }
        TextView textView15 = this.u;
        if (textView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
            textView15 = null;
        }
        textView14.setPaintFlags(textView15.getPaintFlags() | 8);
        TextView textView16 = this.j;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
            textView16 = null;
        }
        TextView textView17 = this.j;
        if (textView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
            textView17 = null;
        }
        textView16.setPaintFlags(textView17.getPaintFlags() | 8);
        TextView textView18 = this.o;
        if (textView18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListBottom");
            textView18 = null;
        }
        TextView textView19 = this.o;
        if (textView19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListBottom");
            textView19 = null;
        }
        textView18.setPaintFlags(textView19.getPaintFlags() | 8);
        TextView textView20 = this.s;
        if (textView20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
            textView20 = null;
        }
        TextView textView21 = this.s;
        if (textView21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
            textView21 = null;
        }
        textView20.setPaintFlags(textView21.getPaintFlags() | 8);
        TextView textView22 = this.x;
        if (textView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
            textView22 = null;
        }
        TextView textView23 = this.x;
        if (textView23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
            textView23 = null;
        }
        textView22.setPaintFlags(textView23.getPaintFlags() | 8);
        TextView textView24 = this.w;
        if (textView24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKList");
            textView24 = null;
        }
        TextView textView25 = this.w;
        if (textView25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKList");
            textView25 = null;
        }
        textView24.setPaintFlags(textView25.getPaintFlags() | 8);
        TextView textView26 = this.v;
        if (textView26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
            textView26 = null;
        }
        TextView textView27 = this.v;
        if (textView27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
            textView27 = null;
        }
        textView26.setPaintFlags(textView27.getPaintFlags() | 8);
        TextView textView28 = this.z;
        if (textView28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
            textView28 = null;
        }
        TextView textView29 = this.z;
        if (textView29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
            textView29 = null;
        }
        textView28.setPaintFlags(textView29.getPaintFlags() | 8);
        TextView textView30 = this.A;
        if (textView30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListBelow");
            textView30 = null;
        }
        TextView textView31 = this.A;
        if (textView31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListBelow");
        } else {
            textView2 = textView31;
        }
        textView30.setPaintFlags(textView2.getPaintFlags() | 8);
    }

    public final void R0() {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = this.w0;
        View view = null;
        String str = (yVar == null || (cVar2 = yVar.n) == null) ? null : cVar2.e;
        String str2 = (yVar == null || (cVar = yVar.o) == null) ? null : cVar.e;
        View view2 = this.J;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            view2 = null;
        }
        view2.setContentDescription(str);
        View view3 = this.L;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            view3 = null;
        }
        view3.setContentDescription(str);
        View view4 = this.N;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            view4 = null;
        }
        view4.setContentDescription(str);
        View view5 = this.O;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
            view5 = null;
        }
        view5.setContentDescription(str);
        View view6 = this.M;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
            view6 = null;
        }
        view6.setContentDescription(str2);
        View view7 = this.K;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
        } else {
            view = view7;
        }
        view.setContentDescription(str2);
    }

    public final void S0() {
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = this.w0;
            if (yVar != null) {
                RelativeLayout relativeLayout = this.R;
                ImageView imageView = null;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout = null;
                }
                relativeLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-1, yVar.d()));
                TextView textView = this.c;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupName");
                    textView = null;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarO = yVar.o();
                Intrinsics.checkNotNullExpressionValue(cVarO, "getSummaryTitleTextProperty(...)");
                j0(textView, cVarO);
                TextView textView2 = this.g;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subGroupName");
                    textView2 = null;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarM = yVar.m();
                Intrinsics.checkNotNullExpressionValue(cVarM, "getSubTitleTextProperty(...)");
                j0(textView2, cVarM);
                TextView textView3 = this.e;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentText");
                    textView3 = null;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarE = yVar.e();
                Intrinsics.checkNotNullExpressionValue(cVarE, "getConsentTitleTextProperty(...)");
                j0(textView3, cVarE);
                TextView textView4 = this.d;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                    textView4 = null;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarE2 = yVar.e();
                Intrinsics.checkNotNullExpressionValue(cVarE2, "getConsentTitleTextProperty(...)");
                j0(textView4, cVarE2);
                TextView textView5 = this.f;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                    textView5 = null;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarI = yVar.i();
                Intrinsics.checkNotNullExpressionValue(cVarI, "getLegitInterestTitleTextProperty(...)");
                j0(textView5, cVarI);
                TextView textView6 = this.k;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                    textView6 = null;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarI2 = yVar.i();
                Intrinsics.checkNotNullExpressionValue(cVarI2, "getLegitInterestTitleTextProperty(...)");
                j0(textView6, cVarI2);
                TextView textView7 = this.h;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                    textView7 = null;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarN = yVar.n();
                Intrinsics.checkNotNullExpressionValue(cVarN, "getSummaryTitleDescriptionTextProperty(...)");
                j0(textView7, cVarN);
                TextView textView8 = this.i;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupDesc");
                    textView8 = null;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarN2 = yVar.n();
                Intrinsics.checkNotNullExpressionValue(cVarN2, "getSummaryTitleDescriptionTextProperty(...)");
                j0(textView8, cVarN2);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB = yVar.b();
                Intrinsics.checkNotNullExpressionValue(cVarB, "getAlwaysActiveTextProperty(...)");
                TextView textView9 = this.m;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveText");
                    textView9 = null;
                }
                j0(textView9, cVarB);
                TextView textView10 = this.n;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveText");
                    textView10 = null;
                }
                j0(textView10, cVarB);
                TextView textView11 = this.B;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveTextNonIab");
                    textView11 = null;
                }
                j0(textView11, cVarB);
                TextView textView12 = this.C;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveTextNonIab");
                    textView12 = null;
                }
                j0(textView12, cVarB);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB2 = yVar.p().b();
                Intrinsics.checkNotNullExpressionValue(cVarB2, "getLinkTextProperty(...)");
                TextView textView13 = this.j;
                if (textView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                    textView13 = null;
                }
                j0(textView13, cVarB2);
                TextView textView14 = this.o;
                if (textView14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorListBottom");
                    textView14 = null;
                }
                j0(textView14, cVarB2);
                TextView textView15 = this.s;
                if (textView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
                    textView15 = null;
                }
                j0(textView15, cVarB2);
                TextView textView16 = this.x;
                if (textView16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
                    textView16 = null;
                }
                j0(textView16, cVarB2);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB3 = yVar.k().b();
                Intrinsics.checkNotNullExpressionValue(cVarB3, "getLinkTextProperty(...)");
                TextView textView17 = this.w;
                if (textView17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showSDKList");
                    textView17 = null;
                }
                j0(textView17, cVarB3);
                TextView textView18 = this.v;
                if (textView18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
                    textView18 = null;
                }
                j0(textView18, cVarB3);
                TextView textView19 = this.A;
                if (textView19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showSDKListBelow");
                    textView19 = null;
                }
                j0(textView19, cVarB3);
                TextView textView20 = this.z;
                if (textView20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
                    textView20 = null;
                }
                j0(textView20, cVarB3);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB4 = yVar.f().b();
                Intrinsics.checkNotNullExpressionValue(cVarB4, "getLinkTextProperty(...)");
                TextView textView21 = this.u;
                if (textView21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
                    textView21 = null;
                }
                j0(textView21, cVarB4);
                TextView textView22 = this.t;
                if (textView22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                    textView22 = null;
                }
                j0(textView22, cVarB4);
                TextView textView23 = this.l;
                if (textView23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    textView23 = null;
                }
                j0(textView23, cVarB4);
                TextView textView24 = this.p;
                if (textView24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
                    textView24 = null;
                }
                j0(textView24, cVarB4);
                TextView textView25 = this.q;
                if (textView25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iabIllustration");
                    textView25 = null;
                }
                j0(textView25, cVarB4);
                TextView textView26 = this.r;
                if (textView26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("illustrationLinkParent");
                    textView26 = null;
                }
                j0(textView26, cVarB4);
                TextView textView27 = this.y;
                if (textView27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                    textView27 = null;
                }
                j0(textView27, cVarB4);
                L0();
                com.onetrust.otpublishers.headless.UI.UIProperty.q qVarF = yVar.f();
                Intrinsics.checkNotNullExpressionValue(qVarF, "getFullLegalTextLinkProperty(...)");
                TextView textView28 = this.u;
                if (textView28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
                    textView28 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.g(qVarF.a(), textView28);
                TextView textView29 = this.t;
                if (textView29 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                    textView29 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.g(qVarF.a(), textView29);
                TextView textView30 = this.l;
                if (textView30 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    textView30 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.g(qVarF.a(), textView30);
                TextView textView31 = this.p;
                if (textView31 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
                    textView31 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.g(qVarF.a(), textView31);
                TextView textView32 = this.y;
                if (textView32 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                    textView32 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.g(qVarF.a(), textView32);
                R0();
                ImageView imageView2 = this.Y;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("back");
                    imageView2 = null;
                }
                imageView2.setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, yVar.c().a()));
                ImageView imageView3 = this.Y;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("back");
                } else {
                    imageView = imageView3;
                }
                imageView.setContentDescription(yVar.c().b());
                Q0();
                O0();
            }
        } catch (IllegalArgumentException e) {
            OTLogger.g("OneTrust", "Error while applying Styles to PC Details view, err : " + e.getMessage());
        }
    }

    public final void T0() {
        String str;
        TextView textView = null;
        if (!this.r0 || (str = this.V) == null) {
            TextView textView2 = this.v;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
                textView2 = null;
            }
            textView2.setVisibility(8);
            TextView textView3 = this.w;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSDKList");
                textView3 = null;
            }
            textView3.setVisibility(8);
            TextView textView4 = this.z;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
                textView4 = null;
            }
            textView4.setVisibility(8);
            TextView textView5 = this.A;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSDKListBelow");
            } else {
                textView = textView5;
            }
            textView.setVisibility(8);
            return;
        }
        if (Intrinsics.areEqual(str, "bottom")) {
            TextView textView6 = this.A;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSDKListBelow");
                textView6 = null;
            }
            textView6.setVisibility(0);
            TextView textView7 = this.v;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
                textView7 = null;
            }
            textView7.setVisibility(8);
            TextView textView8 = this.w;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSDKList");
            } else {
                textView = textView8;
            }
            textView.setVisibility(8);
            return;
        }
        if (Intrinsics.areEqual(this.V, "top")) {
            TextView textView9 = this.v;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
                textView9 = null;
            }
            textView9.setVisibility(0);
            TextView textView10 = this.w;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSDKList");
                textView10 = null;
            }
            textView10.setVisibility(0);
            TextView textView11 = this.z;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
                textView11 = null;
            }
            textView11.setVisibility(8);
            TextView textView12 = this.A;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSDKListBelow");
            } else {
                textView = textView12;
            }
            textView.setVisibility(8);
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            dismiss();
            com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.n nVar = this.I;
            if (nVar != null) {
                nVar.a(i);
            }
        }
        if (i == 3) {
            v2.a aVar = v2.p;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.n0;
            OTConfiguration oTConfiguration = this.x0;
            aVar.getClass();
            v2 v2VarA = v2.a.a(aVar2, oTConfiguration);
            this.h0 = v2VarA;
            Intrinsics.checkNotNull(v2VarA);
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            v2VarA.g = oTPublishersHeadlessSDK;
        }
    }

    public final void h0(TextView textView) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.y0;
        if (aVar == null || !aVar.b) {
            textView.setVisibility(0);
            return;
        }
        textView.setVisibility(8);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.C0;
        TextView textView2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar = null;
        }
        if (bVar.l) {
            TextView textView3 = this.q;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iabIllustration");
                textView3 = null;
            }
            textView3.setVisibility(0);
            JSONObject jSONObject = this.s0;
            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONObject != null ? jSONObject.optJSONArray("children") : null)) {
                return;
            }
            TextView textView4 = this.r;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("illustrationLinkParent");
            } else {
                textView2 = textView4;
            }
            textView2.setVisibility(0);
        }
    }

    public final void j0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        Typeface otTypeFaceMap;
        if (cVar.f == 0) {
            if (this.t0 != null) {
                com.onetrust.otpublishers.headless.UI.Helper.m.z(requireContext(), textView, cVar.e);
            }
            String str = cVar.c;
            if (str != null && str.length() != 0) {
                textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, cVar.c));
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
            Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
            OTConfiguration oTConfiguration = this.x0;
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
    }

    public final void k0(SwitchCompat switchCompat, boolean z) {
        if (z) {
            if (this.t0 != null) {
                Context contextRequireContext = requireContext();
                com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = this.w0;
                com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext, switchCompat, yVar != null ? yVar.e : null, yVar != null ? yVar.c : null);
                return;
            }
            return;
        }
        if (this.t0 != null) {
            Context contextRequireContext2 = requireContext();
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar2 = this.w0;
            com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext2, switchCompat, yVar2 != null ? yVar2.e : null, yVar2 != null ? yVar2.d : null);
        }
    }

    public final void l0(@NotNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        this.H = oTPublishersHeadlessSDK;
    }

    public final void m0(@Nullable com.onetrust.otpublishers.headless.UI.a aVar) {
        this.I = (com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.n) aVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View view) {
        JSONObject jSONObject;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        Bundle bundleZ0;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == mi0.d.back_to_pc) {
            dismiss();
            com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.n nVar = this.I;
            if (nVar != null) {
                nVar.a(4);
                return;
            }
            return;
        }
        if (!a.e(id)) {
            if (id == mi0.d.view_legal_text || a.c(id)) {
                return;
            }
            if (a.d(id)) {
                K0();
                return;
            }
            if ((id != mi0.d.view_iab_illustration && id != mi0.d.illustration_link_parent) || (jSONObject = this.s0) == null || (aVar = this.y0) == null || (oTPublishersHeadlessSDK = this.H) == null) {
                return;
            }
            o oVarA = o.a.a(this.x0, jSONObject, aVar);
            oVarA.j0(oTPublishersHeadlessSDK);
            if (oVarA.isAdded()) {
                return;
            }
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.k(requireActivity(), oVarA, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            return;
        }
        v2 v2Var = this.h0;
        boolean z = true;
        if ((v2Var == null || !v2Var.isAdded()) && getActivity() != null) {
            try {
                JSONObject jSONObject2 = this.s0;
                if (jSONObject2 == null || jSONObject2.optBoolean("isIabPurpose")) {
                    z = false;
                } else {
                    JSONObject jSONObject3 = this.s0;
                    if (jSONObject3 == null) {
                        jSONObject3 = new JSONObject();
                    }
                    if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.f.e(jSONObject3)) {
                        z = false;
                    }
                }
                if (z) {
                    bundleZ0 = com.onetrust.otpublishers.headless.Internal.Preferences.c.a(this.u0, this.s0);
                    Intrinsics.checkNotNull(bundleZ0);
                } else {
                    bundleZ0 = z0();
                }
                bundleZ0.putBoolean("generalVendors", z);
                v2 v2Var2 = this.h0;
                if (v2Var2 != null) {
                    v2Var2.setArguments(bundleZ0);
                    v2Var2.t0(this);
                    androidx.fragment.app.r activity = getActivity();
                    if (activity != null) {
                        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.k(activity, v2Var2, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                    }
                }
                if (this.t0 != null) {
                    com.onetrust.otpublishers.headless.UI.Helper.m.v(new com.onetrust.otpublishers.headless.Internal.Event.b(12), this.n0);
                }
            } catch (JSONException e) {
                OTLogger.g("OTPCDetail", "error thrown onClick: Vendor list link " + e);
            }
        }
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if (this.t0 != null) {
            com.onetrust.otpublishers.headless.UI.Helper.m.u(getActivity(), this.E);
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = requireContext().getApplicationContext();
        if (applicationContext != null && this.H == null) {
            this.H = new OTPublishersHeadlessSDK(applicationContext);
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.p
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                x.o0(this.a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x045d  */
    /* JADX WARN: Code duplicated, block: B:137:0x04da  */
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.G = requireContext();
        v2.a aVar = v2.p;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.n0;
        OTConfiguration oTConfiguration = this.x0;
        aVar.getClass();
        v2 v2VarA = v2.a.a(aVar2, oTConfiguration);
        this.h0 = v2VarA;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
        if (oTPublishersHeadlessSDK != null) {
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            v2VarA.g = oTPublishersHeadlessSDK;
            OTConfiguration oTConfiguration2 = this.x0;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
            Bundle bundleA = t4.e.a(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)});
            r1 r1Var = new r1();
            r1Var.setArguments(bundleA);
            r1Var.d = oTConfiguration2;
            this.m0 = r1Var;
            Intrinsics.checkNotNullParameter(this, "listener");
            r1Var.f = this;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            r1Var.c = oTPublishersHeadlessSDK;
        }
        this.t0 = new com.onetrust.otpublishers.headless.UI.Helper.m();
        Bundle arguments = getArguments();
        TextView textView = null;
        if (arguments != null) {
            String string = arguments.getString("SUBGROUP_ARRAY");
            this.X = arguments.getInt("PARENT_POSITION");
            this.s0 = string != null ? new JSONObject(string) : null;
        }
        int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(requireContext(), this.x0);
        Context contextRequireContext = requireContext();
        com.onetrust.otpublishers.headless.UI.UIProperty.e eVar = new com.onetrust.otpublishers.headless.UI.UIProperty.e(contextRequireContext);
        new com.onetrust.otpublishers.headless.UI.UIProperty.t(contextRequireContext);
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        JSONObject jSONObject = this.a;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = this.y0;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVarK = com.onetrust.otpublishers.headless.UI.UIProperty.k.k(eVar.f(), new com.onetrust.otpublishers.headless.cmp.e(iA, contextRequireContext).e(jSONObject, this.s0, aVar3, true).l, eVar.d());
        aVar3.l = yVarK;
        this.y0 = aVar3;
        this.w0 = yVarK;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = aVar3.n;
        if (bVar != null) {
            this.C0 = bVar;
            this.o0 = bVar.c;
            this.A0 = bVar.k;
            this.B0 = bVar.h;
        }
        this.z0 = String.valueOf(aVar3.g);
        View viewD = this.t0 != null ? com.onetrust.otpublishers.headless.UI.Helper.m.d(requireContext(), layoutInflater, viewGroup, mi0.e.ot_preference_center_details_fragment) : null;
        if (viewD == null) {
            return null;
        }
        View viewFindViewById = viewD.findViewById(mi0.d.main_sub_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.S = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = viewD.findViewById(mi0.d.parent_group_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.c = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewD.findViewById(mi0.d.parent_group_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.h = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewD.findViewById(mi0.d.sub_group_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.g = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewD.findViewById(mi0.d.sub_group_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.i = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewD.findViewById(mi0.d.group_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.W = (FrameLayout) viewFindViewById6;
        View viewFindViewById7 = viewD.findViewById(mi0.d.pc_details_main_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.R = (RelativeLayout) viewFindViewById7;
        View viewFindViewById8 = viewD.findViewById(mi0.d.tv_consent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.e = (TextView) viewFindViewById8;
        View viewFindViewById9 = viewD.findViewById(mi0.d.tv_legit_Int);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.f = (TextView) viewFindViewById9;
        SwitchCompat switchCompatFindViewById = viewD.findViewById(mi0.d.parent_group_consent_toggle);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
        this.J = switchCompatFindViewById;
        SwitchCompat switchCompatFindViewById2 = viewD.findViewById(mi0.d.consent_toggle);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById2, "findViewById(...)");
        this.L = switchCompatFindViewById2;
        SwitchCompat switchCompatFindViewById3 = viewD.findViewById(mi0.d.legitInt_toggle);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById3, "findViewById(...)");
        this.M = switchCompatFindViewById3;
        View viewFindViewById10 = viewD.findViewById(mi0.d.back_to_pc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.Y = (ImageView) viewFindViewById10;
        View viewFindViewById11 = viewD.findViewById(mi0.d.vendors_list_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.j = (TextView) viewFindViewById11;
        View viewFindViewById12 = viewD.findViewById(mi0.d.view_legal_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.l = (TextView) viewFindViewById12;
        View viewFindViewById13 = viewD.findViewById(mi0.d.parent_tv_consent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.d = (TextView) viewFindViewById13;
        View viewFindViewById14 = viewD.findViewById(mi0.d.parent_tv_legit_Int);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.k = (TextView) viewFindViewById14;
        SwitchCompat switchCompatFindViewById4 = viewD.findViewById(mi0.d.parent_group_li_toggle);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById4, "findViewById(...)");
        this.K = switchCompatFindViewById4;
        SwitchCompat switchCompatFindViewById5 = viewD.findViewById(mi0.d.consent_toggle_non_iab);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById5, "findViewById(...)");
        this.N = switchCompatFindViewById5;
        SwitchCompat switchCompatFindViewById6 = viewD.findViewById(mi0.d.parent_consent_toggle_non_iab);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById6, "findViewById(...)");
        this.O = switchCompatFindViewById6;
        RecyclerView recyclerViewFindViewById = viewD.findViewById(mi0.d.rv_pc_details);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.Q = recyclerViewFindViewById;
        View viewFindViewById15 = viewD.findViewById(mi0.d.alwaysActiveText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.n = (TextView) viewFindViewById15;
        View viewFindViewById16 = viewD.findViewById(mi0.d.alwaysActiveTextChild);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.m = (TextView) viewFindViewById16;
        View viewFindViewById17 = viewD.findViewById(mi0.d.alwaysActiveText_non_iab);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.B = (TextView) viewFindViewById17;
        View viewFindViewById18 = viewD.findViewById(mi0.d.vendors_list_link_below);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.o = (TextView) viewFindViewById18;
        View viewFindViewById19 = viewD.findViewById(mi0.d.view_legal_text_below);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.p = (TextView) viewFindViewById19;
        View viewFindViewById20 = viewD.findViewById(mi0.d.vendors_list_link_parent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.s = (TextView) viewFindViewById20;
        View viewFindViewById21 = viewD.findViewById(mi0.d.view_legal_text_parent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.t = (TextView) viewFindViewById21;
        View viewFindViewById22 = viewD.findViewById(mi0.d.view_legal_text_parent_below);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.u = (TextView) viewFindViewById22;
        View viewFindViewById23 = viewD.findViewById(mi0.d.sdk_list_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.v = (TextView) viewFindViewById23;
        View viewFindViewById24 = viewD.findViewById(mi0.d.sdk_list_link_child);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.w = (TextView) viewFindViewById24;
        View viewFindViewById25 = viewD.findViewById(mi0.d.sdk_list_link_parent_below_combined);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.z = (TextView) viewFindViewById25;
        View viewFindViewById26 = viewD.findViewById(mi0.d.sdk_list_link_child_below);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.A = (TextView) viewFindViewById26;
        View viewFindViewById27 = viewD.findViewById(mi0.d.vendors_list_link_parent_below_combined);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        this.x = (TextView) viewFindViewById27;
        View viewFindViewById28 = viewD.findViewById(mi0.d.view_legal_text_parent_below_combined);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
        this.y = (TextView) viewFindViewById28;
        View viewFindViewById29 = viewD.findViewById(mi0.d.parent_alwaysActiveText_non_iab);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById29, "findViewById(...)");
        this.C = (TextView) viewFindViewById29;
        View viewFindViewById30 = viewD.findViewById(mi0.d.view_powered_by_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById30, "findViewById(...)");
        this.Z = (TextView) viewFindViewById30;
        View viewFindViewById31 = viewD.findViewById(mi0.d.view_iab_illustration);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById31, "findViewById(...)");
        this.q = (TextView) viewFindViewById31;
        View viewFindViewById32 = viewD.findViewById(mi0.d.illustration_link_parent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById32, "findViewById(...)");
        this.r = (TextView) viewFindViewById32;
        NestedScrollView nestedScrollViewFindViewById = viewD.findViewById(mi0.d.ot_pc_detail_scroll_view);
        Intrinsics.checkNotNullExpressionValue(nestedScrollViewFindViewById, "findViewById(...)");
        this.D = nestedScrollViewFindViewById;
        RecyclerView recyclerView = this.Q;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGroupRv");
            recyclerView = null;
        }
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView2 = this.Q;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGroupRv");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        ImageView imageView = this.Y;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("back");
            imageView = null;
        }
        imageView.setOnClickListener(this);
        TextView textView2 = this.j;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
            textView2 = null;
        }
        textView2.setOnClickListener(this);
        TextView textView3 = this.l;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
            textView3 = null;
        }
        textView3.setOnClickListener(this);
        TextView textView4 = this.p;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
            textView4 = null;
        }
        textView4.setOnClickListener(this);
        TextView textView5 = this.q;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabIllustration");
            textView5 = null;
        }
        textView5.setOnClickListener(this);
        TextView textView6 = this.r;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("illustrationLinkParent");
            textView6 = null;
        }
        textView6.setOnClickListener(this);
        TextView textView7 = this.o;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListBottom");
            textView7 = null;
        }
        textView7.setOnClickListener(this);
        TextView textView8 = this.s;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
            textView8 = null;
        }
        textView8.setOnClickListener(this);
        TextView textView9 = this.t;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
            textView9 = null;
        }
        textView9.setOnClickListener(this);
        TextView textView10 = this.x;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
            textView10 = null;
        }
        textView10.setOnClickListener(this);
        TextView textView11 = this.y;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
            textView11 = null;
        }
        textView11.setOnClickListener(this);
        TextView textView12 = this.u;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
            textView12 = null;
        }
        textView12.setOnClickListener(this);
        TextView textView13 = this.v;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
            textView13 = null;
        }
        textView13.setOnClickListener(this);
        TextView textView14 = this.w;
        if (textView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKList");
            textView14 = null;
        }
        textView14.setOnClickListener(this);
        TextView textView15 = this.z;
        if (textView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
            textView15 = null;
        }
        textView15.setOnClickListener(this);
        TextView textView16 = this.A;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListBelow");
            textView16 = null;
        }
        textView16.setOnClickListener(this);
        com.onetrust.otpublishers.headless.cmp.ui.a.b("OTPCDetail", aVar3.a, viewD);
        B0();
        TextView textView17 = this.m;
        if (textView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveText");
            textView17 = null;
        }
        if (textView17.getVisibility() == 0) {
            TextView textView18 = this.i;
            if (textView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupDesc");
                textView18 = null;
            }
            if (textView18.getVisibility() == 0 && !Intrinsics.areEqual(this.V, "top")) {
                TextView textView19 = this.i;
                if (textView19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupDesc");
                    textView19 = null;
                }
                ViewGroup.LayoutParams layoutParams = textView19.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                TextView textView20 = this.e;
                if (textView20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentText");
                    textView20 = null;
                }
                if (textView20.getVisibility() != 0) {
                    layoutParams2.addRule(3, mi0.d.alwaysActiveTextChild);
                } else {
                    TextView textView21 = this.e;
                    if (textView21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentText");
                        textView21 = null;
                    }
                    float textSize = textView21.getTextSize();
                    TextView textView22 = this.m;
                    if (textView22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveText");
                        textView22 = null;
                    }
                    if (textSize > textView22.getTextSize()) {
                        layoutParams2.addRule(3, mi0.d.tv_consent);
                    } else {
                        layoutParams2.addRule(3, mi0.d.alwaysActiveTextChild);
                    }
                }
                TextView textView23 = this.i;
                if (textView23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupDesc");
                    textView23 = null;
                }
                textView23.setLayoutParams(layoutParams2);
            }
        }
        TextView textView24 = this.n;
        if (textView24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveText");
            textView24 = null;
        }
        if (textView24.getVisibility() == 0) {
            TextView textView25 = this.h;
            if (textView25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                textView25 = null;
            }
            if (textView25.getVisibility() == 0 && !Intrinsics.areEqual(this.V, "top")) {
                View view = this.D;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                    view = null;
                }
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                TextView textView26 = this.d;
                if (textView26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                    textView26 = null;
                }
                if (textView26.getVisibility() != 0) {
                    layoutParams4.addRule(3, mi0.d.alwaysActiveText);
                } else {
                    TextView textView27 = this.d;
                    if (textView27 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                        textView27 = null;
                    }
                    float textSize2 = textView27.getTextSize();
                    TextView textView28 = this.n;
                    if (textView28 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveText");
                        textView28 = null;
                    }
                    if (textSize2 > textView28.getTextSize()) {
                        layoutParams4.addRule(3, mi0.d.parent_tv_consent);
                    } else {
                        layoutParams4.addRule(3, mi0.d.alwaysActiveText);
                    }
                }
                View view2 = this.D;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                    view2 = null;
                }
                view2.setLayoutParams(layoutParams4);
            }
        }
        TextView textView29 = this.c;
        if (textView29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupName");
        } else {
            textView = textView29;
        }
        r0.o0(textView, true);
        return viewD;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.l*/.onDestroyView();
        this.n0 = null;
        this.I = null;
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        F0();
    }

    public final void q0(String str) {
        TextView textView = null;
        if (str == null || com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            TextView textView2 = this.h;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
            } else {
                textView = textView2;
            }
            textView.setVisibility(8);
            return;
        }
        if (this.t0 != null) {
            Context contextRequireContext = requireContext();
            TextView textView3 = this.h;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                textView3 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext, textView3, str);
        }
        TextView textView4 = this.h;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
        } else {
            textView = textView4;
        }
        textView.setVisibility(0);
    }

    public final void r0(String str, boolean z) {
        JSONArray jSONArrayH = new com.onetrust.otpublishers.headless.Internal.Helper.l(requireContext()).h(str);
        int length = jSONArrayH.length();
        for (int i = 0; i < length; i++) {
            try {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
                if (oTPublishersHeadlessSDK != null) {
                    oTPublishersHeadlessSDK.updateSDKConsentStatus(jSONArrayH.get(i).toString(), z);
                }
            } catch (JSONException e) {
                OTLogger.g("OTPCDetail", "Error while Updating consent of SDK " + e.getMessage());
            }
        }
    }

    public final void s0(String str, boolean z, SwitchCompat switchCompat) {
        OTLogger.c("OTPCDetail", "Updating consent of parent :" + z);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updatePurposeConsent(str, z);
        }
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(7);
        bVar.b(str);
        bVar.a(z ? 1 : 0);
        if (this.t0 != null) {
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, this.n0);
        }
        Intrinsics.checkNotNull(switchCompat);
        k0(switchCompat, z);
    }

    public final void t0(@Nullable String str, boolean z, boolean z2) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2;
        SwitchCompat switchCompat = null;
        if (z2) {
            SwitchCompat switchCompat2 = this.K;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                switchCompat2 = null;
            }
            switchCompat2.setChecked(z);
            if (str != null && (oTPublishersHeadlessSDK = this.H) != null) {
                oTPublishersHeadlessSDK.updatePurposeLegitInterest(str, z);
            }
            SwitchCompat switchCompat3 = this.K;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            } else {
                switchCompat = switchCompat3;
            }
            k0(switchCompat, z);
            return;
        }
        if (this.b) {
            SwitchCompat switchCompat4 = this.J;
            if (switchCompat4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                switchCompat4 = null;
            }
            switchCompat4.setChecked(z);
            if (str != null && (oTPublishersHeadlessSDK2 = this.H) != null) {
                oTPublishersHeadlessSDK2.updatePurposeConsent(str, z);
            }
            SwitchCompat switchCompat5 = this.J;
            if (switchCompat5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            } else {
                switchCompat = switchCompat5;
            }
            k0(switchCompat, z);
            return;
        }
        SwitchCompat switchCompat6 = this.O;
        if (switchCompat6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
            switchCompat6 = null;
        }
        switchCompat6.setChecked(z);
        if (str != null) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.H;
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK3);
            oTPublishersHeadlessSDK3.updatePurposeConsent(str, z);
        }
        SwitchCompat switchCompat7 = this.O;
        if (switchCompat7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
        } else {
            switchCompat = switchCompat7;
        }
        k0(switchCompat, z);
    }

    public final void u0(@NotNull JSONObject jSONObject, @NotNull TextView textView, @NotNull TextView textView2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(jSONObject, "groupData");
        Intrinsics.checkNotNullParameter(textView, "linkViewBottom");
        Intrinsics.checkNotNullParameter(textView2, "linkViewTop");
        Intrinsics.checkNotNullParameter(str, "linkPosition");
        if (jSONObject.getBoolean("isIabPurpose")) {
            return;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.C0;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar = null;
        }
        String str2 = bVar.n;
        if (str2 == null || str2.length() == 0 || !com.onetrust.otpublishers.headless.UI.mobiledatautils.f.e(jSONObject)) {
            return;
        }
        if (StringsKt.equals("top", str, true)) {
            textView2.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar3 = this.C0;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            } else {
                bVar2 = bVar3;
            }
            textView2.setText(bVar2.n);
            return;
        }
        textView.setVisibility(0);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar4 = this.C0;
        if (bVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
        } else {
            bVar2 = bVar4;
        }
        textView.setText(bVar2.n);
    }

    /* JADX WARN: Code duplicated, block: B:259:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:260:0x03df  */
    /* JADX WARN: Code duplicated, block: B:262:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:264:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:266:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:269:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:271:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:273:0x0402  */
    /* JADX WARN: Code duplicated, block: B:276:0x040f  */
    /* JADX WARN: Code duplicated, block: B:280:0x041b  */
    /* JADX WARN: Code duplicated, block: B:283:0x0426  */
    /* JADX WARN: Code duplicated, block: B:286:0x0431  */
    /* JADX WARN: Code duplicated, block: B:289:0x043c  */
    public final void w0() throws JSONException {
        int i;
        View view;
        TextView textView;
        View view2;
        TextView textView2;
        TextView textView3;
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        View view3;
        TextView textView4;
        View view4;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        JSONObject jSONObject;
        View view5 = this.Q;
        TextView textView8 = null;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGroupRv");
            view5 = null;
        }
        view5.setVisibility(0);
        FrameLayout frameLayout = this.W;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupLayout");
            frameLayout = null;
        }
        frameLayout.setVisibility(8);
        TextView textView9 = this.c;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupName");
            textView9 = null;
        }
        textView9.setVisibility(0);
        TextView textView10 = this.h;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
            textView10 = null;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.T)) {
            textView10.setVisibility(8);
        } else {
            textView10.setVisibility(0);
        }
        View view6 = this.J;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            view6 = null;
        }
        view6.setVisibility(0);
        View view7 = this.K;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            view7 = null;
        }
        view7.setVisibility(0);
        TextView textView11 = this.d;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
            textView11 = null;
        }
        textView11.setVisibility(0);
        TextView textView12 = this.k;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
            textView12 = null;
        }
        textView12.setVisibility(0);
        RelativeLayout relativeLayout3 = this.S;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("singleItemLayout");
            relativeLayout3 = null;
        }
        relativeLayout3.setPadding(0, 0, 0, 60);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.C0;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar = null;
        }
        if (bVar.f) {
            String str = this.V;
            if (str != null) {
                if (Intrinsics.areEqual(str, "bottom")) {
                    TextView textView13 = this.x;
                    if (textView13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
                        textView13 = null;
                    }
                    textView13.setVisibility(0);
                    TextView textView14 = this.y;
                    if (textView14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                        textView14 = null;
                    }
                    textView14.setVisibility(0);
                    TextView textView15 = this.s;
                    if (textView15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
                        textView15 = null;
                    }
                    textView15.setVisibility(8);
                    TextView textView16 = this.t;
                    if (textView16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                        textView16 = null;
                    }
                    textView16.setVisibility(8);
                    RelativeLayout relativeLayout4 = this.R;
                    if (relativeLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                        relativeLayout4 = null;
                    }
                    relativeLayout4.setPadding(0, 0, 0, 80);
                } else if (Intrinsics.areEqual(this.V, "top")) {
                    TextView textView17 = this.s;
                    if (textView17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
                        textView17 = null;
                    }
                    textView17.setVisibility(0);
                    TextView textView18 = this.t;
                    if (textView18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                        textView18 = null;
                    }
                    textView18.setVisibility(0);
                    TextView textView19 = this.x;
                    if (textView19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
                        textView19 = null;
                    }
                    textView19.setVisibility(8);
                    TextView textView20 = this.y;
                    if (textView20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                        textView20 = null;
                    }
                    textView20.setVisibility(8);
                }
            }
        } else {
            JSONArray jSONArray = new JSONArray();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar2 = this.C0;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar2 = null;
            }
            if (bVar2.e) {
                JSONObject jSONObject2 = this.s0;
                jSONArray = jSONObject2 != null ? jSONObject2.getJSONArray("children") : null;
                if (jSONArray == null) {
                    jSONArray = new JSONArray();
                }
            }
            int length = jSONArray.length();
            int i2 = 0;
            while (i2 < length) {
                String string = jSONArray.getJSONObject(i2).getString("type");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                JSONArray jSONArray2 = jSONArray;
                if (StringsKt.contains$default(string, "IAB", false, 2, textView8)) {
                    if (Intrinsics.areEqual(this.V, "bottom")) {
                        TextView textView21 = this.x;
                        if (textView21 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
                            textView21 = textView8;
                        }
                        textView21.setVisibility(0);
                        TextView textView22 = this.s;
                        if (textView22 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
                            textView22 = textView8;
                        }
                        textView22.setVisibility(8);
                        if (StringsKt.equals(this.v0, "user_friendly", true)) {
                            TextView textView23 = this.y;
                            if (textView23 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                                textView23 = textView8;
                            }
                            textView23.setVisibility(0);
                            TextView textView24 = this.t;
                            if (textView24 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                                textView24 = textView8;
                            }
                            textView24.setVisibility(8);
                        } else if (StringsKt.equals(this.v0, "legal", true)) {
                            TextView textView25 = this.y;
                            if (textView25 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                                textView25 = textView8;
                            }
                            textView25.setVisibility(8);
                            TextView textView26 = this.t;
                            if (textView26 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                                textView26 = textView8;
                            }
                            textView26.setVisibility(8);
                        }
                        View view8 = this.R;
                        if (view8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                            view8 = textView8;
                        }
                        view8.setPadding(0, 0, 0, 80);
                    } else if (Intrinsics.areEqual(this.V, "top")) {
                        TextView textView27 = this.s;
                        if (textView27 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
                            textView27 = textView8;
                        }
                        textView27.setVisibility(0);
                        TextView textView28 = this.x;
                        if (textView28 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
                            textView28 = textView8;
                        }
                        textView28.setVisibility(8);
                        if (StringsKt.equals(this.v0, "user_friendly", true)) {
                            TextView textView29 = this.y;
                            if (textView29 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                                textView29 = null;
                            }
                            textView29.setVisibility(8);
                            TextView textView30 = this.t;
                            if (textView30 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                                textView30 = null;
                            }
                            textView30.setVisibility(0);
                        } else if (StringsKt.equals(this.v0, "legal", true)) {
                            TextView textView31 = this.y;
                            if (textView31 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                                textView31 = null;
                            }
                            textView31.setVisibility(8);
                            TextView textView32 = this.t;
                            if (textView32 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                                textView32 = null;
                            }
                            textView32.setVisibility(8);
                        }
                    }
                }
                i2++;
                jSONArray = jSONArray2;
                textView8 = null;
            }
            Unit unit = Unit.INSTANCE;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.y0;
        if (aVar2 != null && aVar2.b) {
            TextView textView33 = this.y;
            if (textView33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                textView33 = null;
            }
            textView33.setVisibility(8);
            TextView textView34 = this.t;
            if (textView34 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                textView34 = null;
            }
            textView34.setVisibility(8);
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar3 = this.C0;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar3 = null;
        }
        if (bVar3.a) {
            View view9 = this.Q;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGroupRv");
                view9 = null;
            }
            view9.setPadding(0, 60, 0, 100);
        }
        if (this.t0 != null) {
            Context contextRequireContext = requireContext();
            TextView textView35 = this.h;
            if (textView35 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                textView35 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext, textView35, this.T);
        }
        if (StringsKt.equals(this.v0, "legal", true)) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar4 = this.C0;
            if (bVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar4 = null;
            }
            if (Intrinsics.areEqual(bVar4.k, "COOKIE")) {
                TextView textView36 = this.p;
                if (textView36 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
                    textView36 = null;
                }
                textView36.setVisibility(8);
                TextView textView37 = this.t;
                if (textView37 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                    textView37 = null;
                }
                textView37.setVisibility(8);
                TextView textView38 = this.l;
                if (textView38 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    textView38 = null;
                }
                textView38.setVisibility(8);
                TextView textView39 = this.u;
                if (textView39 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
                    textView39 = null;
                }
                textView39.setVisibility(8);
                q0(this.T);
            } else {
                TextView textView40 = this.p;
                if (textView40 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
                    textView40 = null;
                }
                textView40.setVisibility(8);
                TextView textView41 = this.t;
                if (textView41 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                    textView41 = null;
                }
                textView41.setVisibility(8);
                TextView textView42 = this.l;
                if (textView42 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    textView42 = null;
                }
                textView42.setVisibility(8);
                TextView textView43 = this.u;
                if (textView43 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
                    textView43 = null;
                }
                textView43.setVisibility(8);
                TextView textView44 = this.y;
                if (textView44 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                    textView44 = null;
                }
                textView44.setVisibility(8);
                q0(this.T);
            }
        }
        Context context = this.G;
        if (context == null || (aVar = this.y0) == null || (oTPublishersHeadlessSDK = this.H) == null || (jSONObject = this.s0) == null) {
            i = 2;
        } else {
            i = 2;
            this.F = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.j(this, context, this.X, this.x0, aVar, oTPublishersHeadlessSDK, jSONObject);
        }
        RecyclerView recyclerView = this.Q;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGroupRv");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.F);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar5 = this.C0;
        if (bVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar5 = null;
        }
        this.p0 = bVar5.c;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar6 = this.C0;
        if (bVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar6 = null;
        }
        this.q0 = bVar6.d;
        JSONObject jSONObject3 = this.s0;
        if (jSONObject3 == null || jSONObject3.optInt("consentToggleStatus") != i) {
            String str2 = this.A0;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupType");
                str2 = null;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.B(str2)) {
                String str3 = this.A0;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupType");
                    str3 = null;
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.z(str3)) {
                    TextView textView45 = this.c;
                    if (textView45 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupName");
                        textView45 = null;
                    }
                    textView45.setPadding(0, 0, 0, 25);
                    if (this.p0) {
                        String str4 = this.A0;
                        if (str4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupType");
                            str4 = null;
                        }
                        if (!Intrinsics.areEqual(str4, "IAB2_PURPOSE")) {
                            String str5 = this.A0;
                            if (str5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupType");
                                str5 = null;
                            }
                            if (!Intrinsics.areEqual(str5, "IAB2V2_PURPOSE")) {
                                view = this.M;
                                if (view == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                    view = null;
                                }
                                view.setVisibility(8);
                                textView = this.f;
                                if (textView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                    textView = null;
                                }
                                textView.setVisibility(8);
                                view2 = this.K;
                                if (view2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                                    view2 = null;
                                }
                                view2.setVisibility(8);
                                textView2 = this.k;
                                if (textView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                                    textView2 = null;
                                }
                                textView2.setVisibility(8);
                            } else if (this.o0) {
                                view = this.M;
                                if (view == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                    view = null;
                                }
                                view.setVisibility(8);
                                textView = this.f;
                                if (textView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                    textView = null;
                                }
                                textView.setVisibility(8);
                                view2 = this.K;
                                if (view2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                                    view2 = null;
                                }
                                view2.setVisibility(8);
                                textView2 = this.k;
                                if (textView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                                    textView2 = null;
                                }
                                textView2.setVisibility(8);
                            } else if (this.b) {
                                view4 = this.M;
                                if (view4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                    view4 = null;
                                }
                                view4.setVisibility(0);
                                textView5 = this.f;
                                if (textView5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                    textView5 = null;
                                }
                                textView5.setVisibility(0);
                            } else {
                                view3 = this.M;
                                if (view3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                    view3 = null;
                                }
                                view3.setVisibility(8);
                                textView4 = this.f;
                                if (textView4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                    textView4 = null;
                                }
                                textView4.setVisibility(8);
                            }
                        } else if (this.o0) {
                            view = this.M;
                            if (view == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                view = null;
                            }
                            view.setVisibility(8);
                            textView = this.f;
                            if (textView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                textView = null;
                            }
                            textView.setVisibility(8);
                            view2 = this.K;
                            if (view2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                                view2 = null;
                            }
                            view2.setVisibility(8);
                            textView2 = this.k;
                            if (textView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                                textView2 = null;
                            }
                            textView2.setVisibility(8);
                        } else if (this.b) {
                            view4 = this.M;
                            if (view4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                view4 = null;
                            }
                            view4.setVisibility(0);
                            textView5 = this.f;
                            if (textView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                textView5 = null;
                            }
                            textView5.setVisibility(0);
                        } else {
                            view3 = this.M;
                            if (view3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                view3 = null;
                            }
                            view3.setVisibility(8);
                            textView4 = this.f;
                            if (textView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                textView4 = null;
                            }
                            textView4.setVisibility(8);
                        }
                    } else {
                        view = this.M;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                            view = null;
                        }
                        view.setVisibility(8);
                        textView = this.f;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                            textView = null;
                        }
                        textView.setVisibility(8);
                        view2 = this.K;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                            view2 = null;
                        }
                        view2.setVisibility(8);
                        textView2 = this.k;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                            textView2 = null;
                        }
                        textView2.setVisibility(8);
                    }
                    if (!this.q0) {
                        View view10 = this.L;
                        if (view10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                            view10 = null;
                        }
                        view10.setVisibility(8);
                        TextView textView46 = this.e;
                        if (textView46 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("consentText");
                            textView46 = null;
                        }
                        textView46.setVisibility(8);
                        View view11 = this.J;
                        if (view11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                            view11 = null;
                        }
                        view11.setVisibility(8);
                        TextView textView47 = this.d;
                        if (textView47 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                            textView3 = null;
                        } else {
                            textView3 = textView47;
                        }
                        textView3.setVisibility(8);
                        return;
                    }
                    if (this.b) {
                        View view12 = this.L;
                        if (view12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                            view12 = null;
                        }
                        view12.setVisibility(0);
                        TextView textView48 = this.e;
                        if (textView48 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("consentText");
                            textView48 = null;
                        }
                        textView48.setVisibility(0);
                        RelativeLayout relativeLayout5 = this.R;
                        if (relativeLayout5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                            relativeLayout5 = null;
                        }
                        relativeLayout5.setPadding(0, 0, 0, 100);
                        return;
                    }
                    View view13 = this.L;
                    if (view13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                        view13 = null;
                    }
                    view13.setVisibility(8);
                    TextView textView49 = this.e;
                    if (textView49 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentText");
                        textView49 = null;
                    }
                    textView49.setVisibility(8);
                    View view14 = this.J;
                    if (view14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                        view14 = null;
                    }
                    view14.setVisibility(8);
                    TextView textView50 = this.d;
                    if (textView50 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                        textView50 = null;
                    }
                    textView50.setVisibility(8);
                    View view15 = this.N;
                    if (view15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
                        view15 = null;
                    }
                    view15.setVisibility(0);
                    View view16 = this.O;
                    if (view16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                        view16 = null;
                    }
                    view16.setVisibility(0);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(this.T)) {
                        TextView textView51 = this.h;
                        if (textView51 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                            textView51 = null;
                        }
                        textView51.setVisibility(8);
                        RelativeLayout relativeLayout6 = this.R;
                        if (relativeLayout6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                            relativeLayout = null;
                        } else {
                            relativeLayout = relativeLayout6;
                        }
                        relativeLayout.setPadding(0, 0, 0, 0);
                        return;
                    }
                    TextView textView52 = this.h;
                    if (textView52 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                        textView52 = null;
                    }
                    textView52.setVisibility(0);
                    RelativeLayout relativeLayout7 = this.R;
                    if (relativeLayout7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                        relativeLayout2 = null;
                    } else {
                        relativeLayout2 = relativeLayout7;
                    }
                    relativeLayout2.setPadding(0, 0, 0, 80);
                    return;
                }
            }
        }
        View view17 = this.L;
        if (view17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            view17 = null;
        }
        view17.setVisibility(8);
        View view18 = this.N;
        if (view18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            view18 = null;
        }
        view18.setVisibility(8);
        View view19 = this.J;
        if (view19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            view19 = null;
        }
        view19.setVisibility(8);
        View view20 = this.O;
        if (view20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
            view20 = null;
        }
        view20.setVisibility(8);
        View view21 = this.M;
        if (view21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
            view21 = null;
        }
        view21.setVisibility(8);
        View view22 = this.K;
        if (view22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            view22 = null;
        }
        view22.setVisibility(8);
        TextView textView53 = this.k;
        if (textView53 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
            textView53 = null;
        }
        textView53.setVisibility(8);
        TextView textView54 = this.f;
        if (textView54 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
            textView54 = null;
        }
        textView54.setVisibility(8);
        TextView textView55 = this.e;
        if (textView55 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentText");
            textView55 = null;
        }
        textView55.setVisibility(8);
        if (this.b) {
            TextView textView56 = this.d;
            if (textView56 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                textView56 = null;
            }
            textView56.setVisibility(0);
            TextView textView57 = this.n;
            if (textView57 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveText");
                textView57 = null;
            }
            textView57.setVisibility(0);
            TextView textView58 = this.C;
            if (textView58 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveTextNonIab");
                textView7 = null;
            } else {
                textView7 = textView58;
            }
            textView7.setVisibility(8);
            return;
        }
        TextView textView59 = this.d;
        if (textView59 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
            textView59 = null;
        }
        textView59.setVisibility(8);
        TextView textView60 = this.n;
        if (textView60 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveText");
            textView60 = null;
        }
        textView60.setVisibility(8);
        TextView textView61 = this.C;
        if (textView61 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveTextNonIab");
            textView6 = null;
        } else {
            textView6 = textView61;
        }
        textView6.setVisibility(0);
    }

    public final void x0(SwitchCompat switchCompat, boolean z) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.C0;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar = null;
        }
        if (bVar.e) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
            if (oTPublishersHeadlessSDK != null) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                com.onetrust.otpublishers.headless.cmp.consent.a aVar = new com.onetrust.otpublishers.headless.cmp.consent.a(contextRequireContext);
                JSONObject jSONObject = this.s0;
                JSONArray jSONArray = jSONObject != null ? jSONObject.getJSONArray("children") : null;
                if (jSONArray == null) {
                    jSONArray = new JSONArray();
                } else {
                    Intrinsics.checkNotNull(jSONArray);
                }
                aVar.f(jSONArray, switchCompat.isChecked(), z, oTPublishersHeadlessSDK);
            }
            com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.j jVar = this.F;
            if (jVar != null) {
                jVar.notifyDataSetChanged();
            }
        }
    }

    public final Bundle z0() {
        Bundle bundle = new Bundle();
        try {
            JSONObject jSONObject = this.s0;
            if (jSONObject != null) {
                if (!StringsKt.equals(jSONObject.optString("type"), "IAB2_STACK", true) && !StringsKt.equals(jSONObject.optString("type"), "IAB2V2_STACK", true) && jSONObject.getBoolean("isIabPurpose")) {
                    HashMap map = this.u0;
                    String str = this.B0;
                    String str2 = null;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupId");
                        str = null;
                    }
                    String str3 = this.A0;
                    if (str3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupType");
                    } else {
                        str2 = str3;
                    }
                    map.put(str, str2);
                }
                D0();
                bundle.putBoolean("IS_FILTERED_VENDOR_LIST", true);
                bundle.putString("PURPOSE_MAP", this.u0.toString());
            }
            return bundle;
        } catch (JSONException e) {
            OTLogger.g("OTPCDetail", "error in parsing vendorlist link on setCategoriesForVendorList: " + e.getMessage());
            return bundle;
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.adapter.t
    public final void a() {
        F0();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.j jVar = this.F;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
        }
    }
}

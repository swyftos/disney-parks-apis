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
import androidx.core.os.BundleKt;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.K;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.l;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.E;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.o;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import com.onetrust.otpublishers.headless.UI.adapter.h;
import com.onetrust.otpublishers.headless.UI.fragment.C0215k;
import com.onetrust.otpublishers.headless.UI.fragment.u;
import com.onetrust.otpublishers.headless.cmp.g;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\bB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/e;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "", "Lcom/onetrust/otpublishers/headless/UI/a;", "Lcom/onetrust/otpublishers/headless/UI/adapter/h;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class e extends BottomSheetDialogFragment implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a, h {
    public static final /* synthetic */ int q0 = 0;
    public TextView A;
    public TextView B;
    public TextView C;
    public NestedScrollView D;
    public BottomSheetDialog E;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.c F;
    public Context G;
    public OTPublishersHeadlessSDK H;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d I;
    public SwitchCompat J;
    public SwitchCompat K;
    public SwitchCompat L;
    public SwitchCompat M;
    public SwitchCompat N;
    public SwitchCompat O;
    public RecyclerView P;
    public RelativeLayout Q;
    public RelativeLayout R;
    public String S;
    public FrameLayout U;
    public int V;
    public ImageView W;
    public TextView X;
    public u Y;
    public C0215k Z;
    public JSONObject a;
    public boolean b;
    public boolean b0;
    public TextView c;
    public boolean c0;
    public TextView d;
    public boolean d0;
    public TextView e;
    public boolean e0;
    public TextView f;
    public JSONObject f0;
    public TextView g;
    public n g0;
    public TextView h;
    public TextView i;
    public String i0;
    public TextView j;
    public t j0;
    public TextView k;
    public OTConfiguration k0;
    public TextView l;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a l0;
    public TextView m;
    public String m0;
    public TextView n;
    public String n0;
    public TextView o;
    public String o0;
    public TextView p;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.b p0;
    public TextView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public TextView u;
    public TextView v;
    public TextView w;
    public TextView x;
    public TextView y;
    public TextView z;
    public String T = "bottom";
    public com.onetrust.otpublishers.headless.Internal.Event.a a0 = new com.onetrust.otpublishers.headless.Internal.Event.a();
    public final HashMap h0 = new HashMap();

    public static final void b(e eVar, View view) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(eVar, "this$0");
        try {
            String str = eVar.o0;
            SwitchCompat switchCompat = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str = null;
            }
            CompoundButton compoundButton = eVar.O;
            if (compoundButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                compoundButton = null;
            }
            boolean zIsChecked = compoundButton.isChecked();
            SwitchCompat switchCompat2 = eVar.O;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                switchCompat2 = null;
            }
            eVar.a(str, zIsChecked, switchCompat2);
            String str2 = eVar.o0;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str2 = null;
            }
            CompoundButton compoundButton2 = eVar.O;
            if (compoundButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                compoundButton2 = null;
            }
            JSONObject jSONObject = eVar.f0;
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("firstPartyCookies")) != null && jSONArrayOptJSONArray.length() > 0) {
                eVar.a(str2, compoundButton2.isChecked());
            }
            SwitchCompat switchCompat3 = eVar.O;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
            } else {
                switchCompat = switchCompat3;
            }
            eVar.b(switchCompat, false);
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "Error in setting subgroup consent parent for parentGroupConsentToggleNonIab " + e.getMessage());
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
    public static final void f(e eVar, View view) {
        Intrinsics.checkNotNullParameter(eVar, "this$0");
        String str = eVar.o0;
        SwitchCompat switchCompat = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
            str = null;
        }
        CompoundButton compoundButton = eVar.M;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
            compoundButton = null;
        }
        boolean zIsChecked = compoundButton.isChecked();
        SwitchCompat switchCompat2 = eVar.M;
        if (switchCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
        } else {
            switchCompat = switchCompat2;
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = eVar.H;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updatePurposeLegitInterest(str, zIsChecked);
        }
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
        bVar.b = str;
        bVar.c = zIsChecked ? 1 : 0;
        if (eVar.g0 != null) {
            n.a(bVar, eVar.a0);
        }
        Intrinsics.checkNotNull(switchCompat);
        eVar.a(switchCompat, zIsChecked);
    }

    public final void a(TextView textView, C c) {
        Typeface otTypeFaceMap;
        if (c.f == 0) {
            if (this.g0 != null) {
                n.b(requireContext(), textView, c.e);
            }
            String str = c.c;
            if (str != null && str.length() != 0) {
                textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c.c));
            }
            i iVar = c.a;
            Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
            OTConfiguration oTConfiguration = this.k0;
            String str2 = iVar.d;
            if (com.onetrust.otpublishers.headless.Internal.d.d(str2) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
                int iA = i.a(textView, iVar.c);
                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                    l.a(textView, iA);
                } else {
                    textView.setTypeface(Typeface.create(iVar.a, iA));
                }
            } else {
                textView.setTypeface(otTypeFaceMap);
            }
            String str3 = iVar.b;
            if (str3 != null) {
                if (str3.length() <= 0) {
                    str3 = null;
                }
                if (str3 != null) {
                    textView.setTextSize(Float.parseFloat(str3));
                }
            }
            n.a(textView, c.b);
        }
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        try {
            JSONObject jSONObject = this.f0;
            if (jSONObject != null) {
                if (!StringsKt.equals(jSONObject.optString("type"), "IAB2_STACK", true) && !StringsKt.equals(jSONObject.optString("type"), "IAB2V2_STACK", true) && jSONObject.getBoolean("isIabPurpose")) {
                    HashMap map = this.h0;
                    String str = this.o0;
                    String str2 = null;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupId");
                        str = null;
                    }
                    String str3 = this.n0;
                    if (str3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupType");
                    } else {
                        str2 = str3;
                    }
                    map.put(str, str2);
                }
                e();
                bundle.putBoolean("IS_FILTERED_VENDOR_LIST", true);
                bundle.putString("PURPOSE_MAP", this.h0.toString());
            }
            return bundle;
        } catch (JSONException e) {
            OTLogger.c("OTPCDetail", "error in parsing vendorlist link on setCategoriesForVendorList: " + e.getMessage());
            return bundle;
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:133:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:142:0x01de  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:317:0x0461  */
    /* JADX WARN: Code duplicated, block: B:319:0x0465  */
    /* JADX WARN: Code duplicated, block: B:321:0x0469  */
    /* JADX WARN: Code duplicated, block: B:324:0x0475  */
    /* JADX WARN: Code duplicated, block: B:326:0x047d  */
    /* JADX WARN: Code duplicated, block: B:328:0x0481  */
    /* JADX WARN: Code duplicated, block: B:331:0x048d  */
    /* JADX WARN: Code duplicated, block: B:334:0x049a  */
    /* JADX WARN: Code duplicated, block: B:337:0x04a5  */
    public final void d() throws JSONException {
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
        C c;
        C c2;
        C c3;
        JSONObject jSONObject;
        C c4;
        String str;
        String str2;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.l0;
        this.b = aVar != null && aVar.b;
        n();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar2 = this.p0;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar2 = null;
        }
        this.i0 = bVar2.b;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar3 = this.p0;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar3 = null;
        }
        this.e0 = bVar3.i;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar4 = this.p0;
        if (bVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar4 = null;
        }
        String str3 = bVar4.g;
        this.T = str3;
        if (str3 == null || str3.length() == 0) {
            this.T = "bottom";
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar5 = this.p0;
        if (bVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar5 = null;
        }
        if (bVar5.e) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar6 = this.p0;
            if (bVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar6 = null;
            }
            if (bVar6.i && (str2 = this.T) != null) {
                if (Intrinsics.areEqual(str2, "bottom")) {
                    TextView textView8 = this.z;
                    if (textView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
                        textView8 = null;
                    }
                    textView8.setVisibility(0);
                } else if (Intrinsics.areEqual(this.T, "top")) {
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
            JSONObject jSONObject2 = this.f0;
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
                a(jSONObject2, textView11, textView12, this.T);
            }
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar7 = this.p0;
            if (bVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar7 = null;
            }
            if (!bVar7.f) {
                o();
                JSONObject jSONObject3 = this.f0;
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
                    a(jSONObject3, textView13, textView14, this.T);
                }
            }
        }
        RelativeLayout relativeLayout = this.Q;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
            relativeLayout = null;
        }
        relativeLayout.setPadding(0, 0, 0, 80);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.l0;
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
            bVar = this.p0;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar = null;
            }
            if (!bVar.f) {
                o();
            }
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar8 = this.p0;
            if (bVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar8 = null;
            }
            if (!bVar8.f || (str = this.T) == null) {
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
                bVar = this.p0;
                if (bVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                    bVar = null;
                }
                if (!bVar.f) {
                    o();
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
                a(textView19);
                TextView textView20 = this.l;
                if (textView20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    textView20 = null;
                }
                textView20.setVisibility(8);
            } else if (Intrinsics.areEqual(this.T, "top")) {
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
                a(textView24);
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
        t tVar = this.j0;
        this.S = (tVar == null || (c4 = tVar.m) == null) ? null : c4.e;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar9 = this.p0;
        if (bVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar9 = null;
        }
        if (bVar9.e) {
            b();
        } else {
            RelativeLayout relativeLayout2 = this.R;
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
            FrameLayout frameLayout = this.U;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupLayout");
                frameLayout = null;
            }
            frameLayout.setVisibility(0);
            View view4 = this.P;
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
            if (com.onetrust.otpublishers.headless.Internal.d.d(this.S)) {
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
            t tVar2 = this.j0;
            String str4 = (tVar2 == null || (c = tVar2.k) == null) ? null : c.e;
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
            ViewCompat.setAccessibilityHeading(textView34, true);
            TextView textView35 = this.c;
            if (textView35 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupName");
                textView35 = null;
            }
            ViewCompat.setAccessibilityHeading(textView35, true);
            if (this.g0 != null) {
                Context contextRequireContext = requireContext();
                TextView textView36 = this.i;
                if (textView36 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupDesc");
                    textView36 = null;
                }
                n.b(contextRequireContext, textView36, this.S);
            }
            if (this.g0 != null) {
                Context contextRequireContext2 = requireContext();
                TextView textView37 = this.h;
                if (textView37 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                    textView37 = null;
                }
                n.b(contextRequireContext2, textView37, this.S);
            }
            if (StringsKt.equals(this.i0, "legal", true)) {
                String str5 = this.n0;
                if (str5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupType");
                    str5 = null;
                }
                if (!Intrinsics.areEqual(str5, "COOKIE")) {
                    if (this.g0 != null) {
                        Context contextRequireContext3 = requireContext();
                        TextView textView38 = this.i;
                        if (textView38 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupDesc");
                            textView38 = null;
                        }
                        n.b(contextRequireContext3, textView38, this.S);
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
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar10 = this.p0;
            if (bVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar10 = null;
            }
            this.c0 = bVar10.c;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar11 = this.p0;
            if (bVar11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar11 = null;
            }
            this.d0 = bVar11.d;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar12 = this.p0;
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
                if (this.c0) {
                    String str6 = this.n0;
                    if (str6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupType");
                        str6 = null;
                    }
                    if (!Intrinsics.areEqual(str6, "IAB2_PURPOSE")) {
                        String str7 = this.n0;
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
                        } else if (this.b0) {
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
                    } else if (this.b0) {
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
                if (!this.d0) {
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
        t tVar3 = this.j0;
        if (tVar3 != null && (c3 = tVar3.p) != null && (jSONObject = this.f0) != null && jSONObject.optInt("consentToggleStatus") == 2 && com.onetrust.otpublishers.headless.Internal.d.d(c3.e)) {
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
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(requireContext())) {
            t tVar4 = this.j0;
            String str8 = (tVar4 == null || (c2 = tVar4.k) == null) ? null : c2.e;
            if (str8 != null) {
                Context contextRequireContext4 = requireContext();
                RelativeLayout relativeLayout3 = this.Q;
                if (relativeLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout3 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(contextRequireContext4, str8, relativeLayout3, R.id.parent_group_consent_toggle);
                Context contextRequireContext5 = requireContext();
                RelativeLayout relativeLayout4 = this.Q;
                if (relativeLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout4 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(contextRequireContext5, str8, relativeLayout4, R.id.parent_group_li_toggle);
                Context contextRequireContext6 = requireContext();
                RelativeLayout relativeLayout5 = this.Q;
                if (relativeLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout5 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(contextRequireContext6, str8, relativeLayout5, R.id.consent_toggle);
                Context contextRequireContext7 = requireContext();
                RelativeLayout relativeLayout6 = this.Q;
                if (relativeLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout6 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(contextRequireContext7, str8, relativeLayout6, R.id.legitInt_toggle);
                Context contextRequireContext8 = requireContext();
                RelativeLayout relativeLayout7 = this.Q;
                if (relativeLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout7 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(contextRequireContext8, str8, relativeLayout7, R.id.consent_toggle_non_iab);
                Context contextRequireContext9 = requireContext();
                RelativeLayout relativeLayout8 = this.Q;
                if (relativeLayout8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout8 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(contextRequireContext9, str8, relativeLayout8, R.id.parent_consent_toggle_non_iab);
            }
        }
        TextView textView61 = this.X;
        if (textView61 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otPoweredByLogo");
            textView61 = null;
        }
        OTConfiguration oTConfiguration = this.k0;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = this.l0;
        com.onetrust.otpublishers.headless.cmp.ui.a.a(textView61, oTConfiguration, aVar3 != null ? aVar3.k : null);
        i();
    }

    public final void e() throws JSONException {
        JSONObject jSONObject = this.f0;
        if (jSONObject != null) {
            if (jSONObject.has("children") || jSONObject.getJSONArray("children").length() > 0) {
                JSONArray jSONArray = jSONObject.getJSONArray("children");
                Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (jSONObject2.getBoolean("isIabPurpose")) {
                        HashMap map = this.h0;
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

    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    public final void g() {
        C cB;
        C cB2;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVarK;
        C cB3;
        boolean z;
        JSONArray jSONArray;
        C0215k c0215k = this.Z;
        if ((c0215k == null || !c0215k.isAdded()) && getActivity() != null) {
            Bundle bundle = new Bundle();
            try {
                ArrayList arrayList = new ArrayList();
                JSONObject jSONObject = this.f0;
                Intrinsics.checkNotNull(jSONObject);
                a.a(arrayList, jSONObject);
                JSONObject jSONObject2 = this.f0;
                String strC = null;
                Boolean boolValueOf = jSONObject2 != null ? Boolean.valueOf(jSONObject2.optBoolean("ShowSubgroup", false)) : null;
                if (g.a.c()) {
                    JSONObject jSONObject3 = this.f0;
                    if (jSONObject3 == null || !jSONObject3.has("children")) {
                        z = false;
                    } else {
                        JSONObject jSONObject4 = this.f0;
                        if (((jSONObject4 == null || (jSONArray = jSONObject4.getJSONArray("children")) == null) ? 0 : jSONArray.length()) > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
                JSONObject jSONObject5 = this.f0;
                if (jSONObject5 != null && jSONObject5.has(g.a.a("SubGroups", "children")) && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    JSONObject jSONObject6 = this.f0;
                    JSONArray jSONArray2 = jSONObject6 != null ? jSONObject6.getJSONArray(g.a.a("SubGroups", "children")) : null;
                    if (jSONArray2 != null) {
                        int length = jSONArray2.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject7 = jSONArray2.getJSONObject(i);
                            Intrinsics.checkNotNull(jSONObject7);
                            a.a(arrayList, jSONObject7);
                        }
                    }
                }
                bundle.putString("OT_GROUP_ID_LIST", arrayList.toString());
                JSONObject jSONObject8 = this.f0;
                bundle.putString("GroupName", jSONObject8 != null ? jSONObject8.getString(g.a.a("GroupName", "groupName")) : null);
                JSONObject jSONObject9 = this.f0;
                bundle.putString("CustomGroupId", jSONObject9 != null ? jSONObject9.getString(g.a.a("CustomGroupId", "groupId")) : null);
                bundle.putString("sdkLevelOptOutShow", this.m0);
                t tVar = this.j0;
                bundle.putString("SDK_LIST_VIEW_TITLE", (tVar == null || (lVarK = tVar.k()) == null || (cB3 = lVarK.b()) == null) ? null : cB3.b());
                t tVar2 = this.j0;
                bundle.putString("ALWAYS_ACTIVE_TEXT", (tVar2 == null || (cB2 = tVar2.b()) == null) ? null : cB2.b());
                t tVar3 = this.j0;
                if (tVar3 != null && (cB = tVar3.b()) != null) {
                    strC = cB.c();
                }
                bundle.putString("ALWAYS_ACTIVE_TEXT_COLOR", strC);
            } catch (JSONException e) {
                OTLogger.c("OTPCDetail", "error in passing sdklist : " + e.getMessage());
            }
            C0215k c0215k2 = this.Z;
            if (c0215k2 != null) {
                c0215k2.setArguments(bundle);
            }
            C0215k c0215k3 = this.Z;
            if (c0215k3 != null) {
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(requireActivity(), c0215k3, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
            }
        }
    }

    public final void h() {
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.l0;
        TextView textView = null;
        String str = (aVar == null || (uVar = aVar.k) == null) ? null : uVar.y;
        if (str == null || str.length() == 0) {
            return;
        }
        TextView textView2 = this.q;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabIllustration");
            textView2 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView2, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView3 = this.r;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("illustrationLinkParent");
            textView3 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView3, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView4 = this.z;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
            textView4 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView4, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView5 = this.A;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListBelow");
            textView5 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView5, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView6 = this.v;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
            textView6 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView6, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView7 = this.w;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKList");
            textView7 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView7, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView8 = this.x;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
            textView8 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView8, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView9 = this.s;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
            textView9 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView9, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView10 = this.o;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListBottom");
            textView10 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView10, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
        TextView textView11 = this.j;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
        } else {
            textView = textView11;
        }
        ViewCompat.setAccessibilityDelegate(textView, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(str));
    }

    public final void i() {
        View view = this.J;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                e.a(this.f$0, view3);
            }
        });
        View view3 = this.O;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                e.b(this.f$0, view4);
            }
        });
        View view4 = this.K;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            view4 = null;
        }
        view4.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                e.c(this.f$0, view5);
            }
        });
        View view5 = this.L;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            view5 = null;
        }
        view5.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                e.d(this.f$0, view6);
            }
        });
        View view6 = this.N;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
        } else {
            view2 = view6;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                e.e(this.f$0, view7);
            }
        });
        k();
    }

    public final void j() {
        TextView textView;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.l0;
        String str = (aVar == null || (uVar = aVar.k) == null) ? null : uVar.d0;
        TextView textView2 = this.j;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
            textView2 = null;
        }
        TextView textView3 = this.o;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListBottom");
            textView3 = null;
        }
        TextView textView4 = this.s;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
            textView4 = null;
        }
        TextView textView5 = this.x;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
            textView5 = null;
        }
        TextView textView6 = this.w;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKList");
            textView6 = null;
        }
        TextView textView7 = this.v;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
            textView7 = null;
        }
        TextView textView8 = this.A;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListBelow");
            textView8 = null;
        }
        TextView textView9 = this.z;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
            textView9 = null;
        }
        TextView textView10 = this.u;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
            textView10 = null;
        }
        TextView textView11 = this.t;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
            textView11 = null;
        }
        TextView textView12 = this.l;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
            textView12 = null;
        }
        TextView textView13 = this.p;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
            textView13 = null;
        }
        TextView textView14 = this.y;
        if (textView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
            textView14 = null;
        }
        TextView textView15 = this.q;
        if (textView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabIllustration");
            textView15 = null;
        }
        TextView textView16 = this.r;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("illustrationLinkParent");
            textView = null;
        } else {
            textView = textView16;
        }
        for (TextView textView17 : CollectionsKt.listOf(new TextView[]{textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView})) {
            textView17.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(textView17.getText().toString(), str));
        }
    }

    public final void k() {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
        if (oTPublishersHeadlessSDK != null) {
            String str = this.o0;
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
            t tVar = this.j0;
            if (tVar != null) {
                if (purposeLegitInterestLocal == 1) {
                    Context context = this.G;
                    if (context != null && this.g0 != null) {
                        SwitchCompat switchCompat2 = this.M;
                        if (switchCompat2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                            switchCompat2 = null;
                        }
                        n.a(context, switchCompat2, tVar.e, tVar.c);
                    }
                } else {
                    Context context2 = this.G;
                    if (context2 != null && this.g0 != null) {
                        SwitchCompat switchCompat3 = this.M;
                        if (switchCompat3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                            switchCompat3 = null;
                        }
                        n.a(context2, switchCompat3, tVar.e, tVar.d);
                    }
                }
            }
            View view2 = this.M;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
            } else {
                view = view2;
            }
            view.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    e.f(this.f$0, view3);
                }
            });
        }
    }

    public final void l() {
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

    public final void m() {
        C c;
        C c2;
        t tVar = this.j0;
        SwitchCompat switchCompat = null;
        String str = (tVar == null || (c2 = tVar.n) == null) ? null : c2.e;
        String str2 = (tVar == null || (c = tVar.o) == null) ? null : c.e;
        SwitchCompat switchCompat2 = this.J;
        if (switchCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            switchCompat2 = null;
        }
        switchCompat2.setContentDescription(str);
        SwitchCompat switchCompat3 = this.L;
        if (switchCompat3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            switchCompat3 = null;
        }
        switchCompat3.setContentDescription(str);
        SwitchCompat switchCompat4 = this.N;
        if (switchCompat4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            switchCompat4 = null;
        }
        switchCompat4.setContentDescription(str);
        SwitchCompat switchCompat5 = this.O;
        if (switchCompat5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
            switchCompat5 = null;
        }
        switchCompat5.setContentDescription(str);
        SwitchCompat switchCompat6 = this.M;
        if (switchCompat6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
            switchCompat6 = null;
        }
        switchCompat6.setContentDescription(str2);
        SwitchCompat switchCompat7 = this.K;
        if (switchCompat7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
        } else {
            switchCompat = switchCompat7;
        }
        switchCompat.setContentDescription(str2);
    }

    public final void n() {
        try {
            t tVar = this.j0;
            if (tVar != null) {
                RelativeLayout relativeLayout = this.Q;
                ImageView imageView = null;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout = null;
                }
                relativeLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, tVar.d()));
                TextView textView = this.c;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupName");
                    textView = null;
                }
                C cO = tVar.o();
                Intrinsics.checkNotNullExpressionValue(cO, "getSummaryTitleTextProperty(...)");
                a(textView, cO);
                TextView textView2 = this.g;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subGroupName");
                    textView2 = null;
                }
                C cM = tVar.m();
                Intrinsics.checkNotNullExpressionValue(cM, "getSubTitleTextProperty(...)");
                a(textView2, cM);
                TextView textView3 = this.e;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentText");
                    textView3 = null;
                }
                C cE = tVar.e();
                Intrinsics.checkNotNullExpressionValue(cE, "getConsentTitleTextProperty(...)");
                a(textView3, cE);
                TextView textView4 = this.d;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                    textView4 = null;
                }
                C cE2 = tVar.e();
                Intrinsics.checkNotNullExpressionValue(cE2, "getConsentTitleTextProperty(...)");
                a(textView4, cE2);
                TextView textView5 = this.f;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                    textView5 = null;
                }
                C cI = tVar.i();
                Intrinsics.checkNotNullExpressionValue(cI, "getLegitInterestTitleTextProperty(...)");
                a(textView5, cI);
                TextView textView6 = this.k;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                    textView6 = null;
                }
                C cI2 = tVar.i();
                Intrinsics.checkNotNullExpressionValue(cI2, "getLegitInterestTitleTextProperty(...)");
                a(textView6, cI2);
                TextView textView7 = this.h;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                    textView7 = null;
                }
                C cN = tVar.n();
                Intrinsics.checkNotNullExpressionValue(cN, "getSummaryTitleDescriptionTextProperty(...)");
                a(textView7, cN);
                TextView textView8 = this.i;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupDesc");
                    textView8 = null;
                }
                C cN2 = tVar.n();
                Intrinsics.checkNotNullExpressionValue(cN2, "getSummaryTitleDescriptionTextProperty(...)");
                a(textView8, cN2);
                C cB = tVar.b();
                Intrinsics.checkNotNullExpressionValue(cB, "getAlwaysActiveTextProperty(...)");
                TextView textView9 = this.m;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveText");
                    textView9 = null;
                }
                a(textView9, cB);
                TextView textView10 = this.n;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveText");
                    textView10 = null;
                }
                a(textView10, cB);
                TextView textView11 = this.B;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveTextNonIab");
                    textView11 = null;
                }
                a(textView11, cB);
                TextView textView12 = this.C;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveTextNonIab");
                    textView12 = null;
                }
                a(textView12, cB);
                C cB2 = tVar.p().b();
                Intrinsics.checkNotNullExpressionValue(cB2, "getLinkTextProperty(...)");
                TextView textView13 = this.j;
                if (textView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                    textView13 = null;
                }
                a(textView13, cB2);
                TextView textView14 = this.o;
                if (textView14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorListBottom");
                    textView14 = null;
                }
                a(textView14, cB2);
                TextView textView15 = this.s;
                if (textView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
                    textView15 = null;
                }
                a(textView15, cB2);
                TextView textView16 = this.x;
                if (textView16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
                    textView16 = null;
                }
                a(textView16, cB2);
                C cB3 = tVar.k().b();
                Intrinsics.checkNotNullExpressionValue(cB3, "getLinkTextProperty(...)");
                TextView textView17 = this.w;
                if (textView17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showSDKList");
                    textView17 = null;
                }
                a(textView17, cB3);
                TextView textView18 = this.v;
                if (textView18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
                    textView18 = null;
                }
                a(textView18, cB3);
                TextView textView19 = this.A;
                if (textView19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showSDKListBelow");
                    textView19 = null;
                }
                a(textView19, cB3);
                TextView textView20 = this.z;
                if (textView20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
                    textView20 = null;
                }
                a(textView20, cB3);
                C cB4 = tVar.f().b();
                Intrinsics.checkNotNullExpressionValue(cB4, "getLinkTextProperty(...)");
                TextView textView21 = this.u;
                if (textView21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
                    textView21 = null;
                }
                a(textView21, cB4);
                TextView textView22 = this.t;
                if (textView22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                    textView22 = null;
                }
                a(textView22, cB4);
                TextView textView23 = this.l;
                if (textView23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    textView23 = null;
                }
                a(textView23, cB4);
                TextView textView24 = this.p;
                if (textView24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
                    textView24 = null;
                }
                a(textView24, cB4);
                TextView textView25 = this.q;
                if (textView25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iabIllustration");
                    textView25 = null;
                }
                a(textView25, cB4);
                TextView textView26 = this.r;
                if (textView26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("illustrationLinkParent");
                    textView26 = null;
                }
                a(textView26, cB4);
                TextView textView27 = this.y;
                if (textView27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                    textView27 = null;
                }
                a(textView27, cB4);
                h();
                com.onetrust.otpublishers.headless.UI.UIProperty.l lVarF = tVar.f();
                Intrinsics.checkNotNullExpressionValue(lVarF, "getFullLegalTextLinkProperty(...)");
                TextView textView28 = this.u;
                if (textView28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
                    textView28 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(lVarF.a(), textView28);
                TextView textView29 = this.t;
                if (textView29 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                    textView29 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(lVarF.a(), textView29);
                TextView textView30 = this.l;
                if (textView30 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    textView30 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(lVarF.a(), textView30);
                TextView textView31 = this.p;
                if (textView31 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
                    textView31 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(lVarF.a(), textView31);
                TextView textView32 = this.y;
                if (textView32 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                    textView32 = null;
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(lVarF.a(), textView32);
                m();
                ImageView imageView2 = this.W;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("back");
                    imageView2 = null;
                }
                imageView2.setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, tVar.c().a()));
                ImageView imageView3 = this.W;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("back");
                } else {
                    imageView = imageView3;
                }
                imageView.setContentDescription(tVar.c().b());
                l();
                j();
            }
        } catch (IllegalArgumentException e) {
            OTLogger.c("OneTrust", "Error while applying Styles to PC Details view, err : " + e.getMessage());
        }
    }

    public final void o() {
        String str;
        TextView textView = null;
        if (!this.e0 || (str = this.T) == null) {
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
        if (Intrinsics.areEqual(this.T, "top")) {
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

    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        JSONObject jSONObject;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        Bundle bundleC;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == R.id.back_to_pc) {
            dismiss();
            com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d dVar = this.I;
            if (dVar != null) {
                dVar.a(4);
                return;
            }
            return;
        }
        if (!a.c(id)) {
            if (id == R.id.view_legal_text || a.a(id)) {
                return;
            }
            if (a.b(id)) {
                g();
                return;
            }
            if ((id != R.id.view_iab_illustration && id != R.id.illustration_link_parent) || (jSONObject = this.f0) == null || (aVar = this.l0) == null || (oTPublishersHeadlessSDK = this.H) == null) {
                return;
            }
            d dVarA = d.a.a(this.k0, jSONObject, aVar);
            dVarA.a(oTPublishersHeadlessSDK);
            if (dVarA.isAdded()) {
                return;
            }
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(requireActivity(), dVarA, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            return;
        }
        u uVar = this.Y;
        boolean z = true;
        if ((uVar == null || !uVar.isAdded()) && getActivity() != null) {
            try {
                JSONObject jSONObject2 = this.f0;
                if (jSONObject2 == null || jSONObject2.optBoolean("isIabPurpose")) {
                    z = false;
                } else {
                    JSONObject jSONObject3 = this.f0;
                    if (jSONObject3 == null) {
                        jSONObject3 = new JSONObject();
                    }
                    if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.f.a(jSONObject3)) {
                        z = false;
                    }
                }
                if (z) {
                    bundleC = com.onetrust.otpublishers.headless.Internal.Preferences.c.a(this.h0, this.f0);
                    Intrinsics.checkNotNull(bundleC);
                } else {
                    bundleC = c();
                }
                bundleC.putBoolean("generalVendors", z);
                u uVar2 = this.Y;
                if (uVar2 != null) {
                    uVar2.setArguments(bundleC);
                    uVar2.a(this);
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(activity, uVar2, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                    }
                }
                if (this.g0 != null) {
                    n.a(new com.onetrust.otpublishers.headless.Internal.Event.b(12), this.a0);
                }
            } catch (JSONException e) {
                OTLogger.c("OTPCDetail", "error thrown onClick: Vendor list link " + e);
            }
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if (this.g0 != null) {
            n.a(getActivity(), this.E);
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = requireContext().getApplicationContext();
        if (applicationContext != null && this.H == null) {
            this.H = new OTPublishersHeadlessSDK(applicationContext);
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                e.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x045f  */
    /* JADX WARN: Code duplicated, block: B:137:0x04dc  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.G = requireContext();
        u.a aVar = u.p;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.a0;
        OTConfiguration oTConfiguration = this.k0;
        aVar.getClass();
        u uVarA = u.a.a(aVar2, oTConfiguration);
        this.Y = uVarA;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
        if (oTPublishersHeadlessSDK != null) {
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            uVarA.g = oTPublishersHeadlessSDK;
            OTConfiguration oTConfiguration2 = this.k0;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
            Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)});
            C0215k c0215k = new C0215k();
            c0215k.setArguments(bundleBundleOf);
            c0215k.d = oTConfiguration2;
            this.Z = c0215k;
            Intrinsics.checkNotNullParameter(this, "listener");
            c0215k.f = this;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            c0215k.c = oTPublishersHeadlessSDK;
        }
        this.g0 = new n();
        Bundle arguments = getArguments();
        TextView textView = null;
        if (arguments != null) {
            String string = arguments.getString("SUBGROUP_ARRAY");
            this.V = arguments.getInt("PARENT_POSITION");
            this.f0 = string != null ? new JSONObject(string) : null;
        }
        int iA = n.a(requireContext(), this.k0);
        Context contextRequireContext = requireContext();
        E e = new E(contextRequireContext);
        new o(contextRequireContext);
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        JSONObject jSONObject = this.a;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = this.l0;
        t tVarA = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(e.c(), new com.onetrust.otpublishers.headless.cmp.e(iA, contextRequireContext).a(jSONObject, this.f0, aVar3, true).l, e.b());
        aVar3.l = tVarA;
        this.l0 = aVar3;
        this.j0 = tVarA;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = aVar3.n;
        if (bVar != null) {
            this.p0 = bVar;
            this.b0 = bVar.c;
            this.n0 = bVar.k;
            this.o0 = bVar.h;
        }
        this.m0 = String.valueOf(aVar3.g);
        View viewA = this.g0 != null ? n.a(requireContext(), layoutInflater, viewGroup, R.layout.ot_preference_center_details_fragment) : null;
        if (viewA == null) {
            return null;
        }
        View viewFindViewById = viewA.findViewById(R.id.main_sub_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.R = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = viewA.findViewById(R.id.parent_group_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.c = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewA.findViewById(R.id.parent_group_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.h = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewA.findViewById(R.id.sub_group_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.g = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewA.findViewById(R.id.sub_group_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.i = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewA.findViewById(R.id.group_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.U = (FrameLayout) viewFindViewById6;
        View viewFindViewById7 = viewA.findViewById(R.id.pc_details_main_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.Q = (RelativeLayout) viewFindViewById7;
        View viewFindViewById8 = viewA.findViewById(R.id.tv_consent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.e = (TextView) viewFindViewById8;
        View viewFindViewById9 = viewA.findViewById(R.id.tv_legit_Int);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.f = (TextView) viewFindViewById9;
        SwitchCompat switchCompatFindViewById = viewA.findViewById(R.id.parent_group_consent_toggle);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
        this.J = switchCompatFindViewById;
        SwitchCompat switchCompatFindViewById2 = viewA.findViewById(R.id.consent_toggle);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById2, "findViewById(...)");
        this.L = switchCompatFindViewById2;
        SwitchCompat switchCompatFindViewById3 = viewA.findViewById(R.id.legitInt_toggle);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById3, "findViewById(...)");
        this.M = switchCompatFindViewById3;
        View viewFindViewById10 = viewA.findViewById(R.id.back_to_pc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.W = (ImageView) viewFindViewById10;
        View viewFindViewById11 = viewA.findViewById(R.id.vendors_list_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.j = (TextView) viewFindViewById11;
        View viewFindViewById12 = viewA.findViewById(R.id.view_legal_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.l = (TextView) viewFindViewById12;
        View viewFindViewById13 = viewA.findViewById(R.id.parent_tv_consent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.d = (TextView) viewFindViewById13;
        View viewFindViewById14 = viewA.findViewById(R.id.parent_tv_legit_Int);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.k = (TextView) viewFindViewById14;
        SwitchCompat switchCompatFindViewById4 = viewA.findViewById(R.id.parent_group_li_toggle);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById4, "findViewById(...)");
        this.K = switchCompatFindViewById4;
        SwitchCompat switchCompatFindViewById5 = viewA.findViewById(R.id.consent_toggle_non_iab);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById5, "findViewById(...)");
        this.N = switchCompatFindViewById5;
        SwitchCompat switchCompatFindViewById6 = viewA.findViewById(R.id.parent_consent_toggle_non_iab);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById6, "findViewById(...)");
        this.O = switchCompatFindViewById6;
        RecyclerView recyclerViewFindViewById = viewA.findViewById(R.id.rv_pc_details);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.P = recyclerViewFindViewById;
        View viewFindViewById15 = viewA.findViewById(R.id.alwaysActiveText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.n = (TextView) viewFindViewById15;
        View viewFindViewById16 = viewA.findViewById(R.id.alwaysActiveTextChild);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.m = (TextView) viewFindViewById16;
        View viewFindViewById17 = viewA.findViewById(R.id.alwaysActiveText_non_iab);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.B = (TextView) viewFindViewById17;
        View viewFindViewById18 = viewA.findViewById(R.id.vendors_list_link_below);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.o = (TextView) viewFindViewById18;
        View viewFindViewById19 = viewA.findViewById(R.id.view_legal_text_below);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.p = (TextView) viewFindViewById19;
        View viewFindViewById20 = viewA.findViewById(R.id.vendors_list_link_parent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.s = (TextView) viewFindViewById20;
        View viewFindViewById21 = viewA.findViewById(R.id.view_legal_text_parent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.t = (TextView) viewFindViewById21;
        View viewFindViewById22 = viewA.findViewById(R.id.view_legal_text_parent_below);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.u = (TextView) viewFindViewById22;
        View viewFindViewById23 = viewA.findViewById(R.id.sdk_list_link);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.v = (TextView) viewFindViewById23;
        View viewFindViewById24 = viewA.findViewById(R.id.sdk_list_link_child);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.w = (TextView) viewFindViewById24;
        View viewFindViewById25 = viewA.findViewById(R.id.sdk_list_link_parent_below_combined);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.z = (TextView) viewFindViewById25;
        View viewFindViewById26 = viewA.findViewById(R.id.sdk_list_link_child_below);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.A = (TextView) viewFindViewById26;
        View viewFindViewById27 = viewA.findViewById(R.id.vendors_list_link_parent_below_combined);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        this.x = (TextView) viewFindViewById27;
        View viewFindViewById28 = viewA.findViewById(R.id.view_legal_text_parent_below_combined);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
        this.y = (TextView) viewFindViewById28;
        View viewFindViewById29 = viewA.findViewById(R.id.parent_alwaysActiveText_non_iab);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById29, "findViewById(...)");
        this.C = (TextView) viewFindViewById29;
        View viewFindViewById30 = viewA.findViewById(R.id.view_powered_by_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById30, "findViewById(...)");
        this.X = (TextView) viewFindViewById30;
        View viewFindViewById31 = viewA.findViewById(R.id.view_iab_illustration);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById31, "findViewById(...)");
        this.q = (TextView) viewFindViewById31;
        View viewFindViewById32 = viewA.findViewById(R.id.illustration_link_parent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById32, "findViewById(...)");
        this.r = (TextView) viewFindViewById32;
        NestedScrollView nestedScrollViewFindViewById = viewA.findViewById(R.id.ot_pc_detail_scroll_view);
        Intrinsics.checkNotNullExpressionValue(nestedScrollViewFindViewById, "findViewById(...)");
        this.D = nestedScrollViewFindViewById;
        RecyclerView recyclerView = this.P;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGroupRv");
            recyclerView = null;
        }
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView2 = this.P;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGroupRv");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        ImageView imageView = this.W;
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
        com.onetrust.otpublishers.headless.cmp.ui.a.a("OTPCDetail", aVar3.a, viewA);
        d();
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
            if (textView18.getVisibility() == 0 && !Intrinsics.areEqual(this.T, "top")) {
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
                    layoutParams2.addRule(3, R.id.alwaysActiveTextChild);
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
                        layoutParams2.addRule(3, R.id.tv_consent);
                    } else {
                        layoutParams2.addRule(3, R.id.alwaysActiveTextChild);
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
            if (textView25.getVisibility() == 0 && !Intrinsics.areEqual(this.T, "top")) {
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
                    layoutParams4.addRule(3, R.id.alwaysActiveText);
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
                        layoutParams4.addRule(3, R.id.parent_tv_consent);
                    } else {
                        layoutParams4.addRule(3, R.id.alwaysActiveText);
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
        ViewCompat.setAccessibilityHeading(textView, true);
        return viewA;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        this.a0 = null;
        this.I = null;
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        f();
    }

    public static final class a {
        public static e a(com.onetrust.otpublishers.headless.Internal.Event.a aVar, OTConfiguration oTConfiguration, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2) {
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(aVar2, "pcDataConfig");
            e eVar = new e();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
            eVar.setArguments(bundle);
            eVar.a0 = aVar;
            eVar.k0 = oTConfiguration;
            eVar.l0 = aVar2;
            return eVar;
        }

        public static final boolean b(int i) {
            int i2 = e.q0;
            return i == R.id.sdk_list_link || i == R.id.sdk_list_link_child || i == R.id.sdk_list_link_child_below || i == R.id.sdk_list_link_parent_below_combined;
        }

        public static final boolean c(int i) {
            int i2 = e.q0;
            return i == R.id.vendors_list_link || i == R.id.vendors_list_link_below || i == R.id.vendors_list_link_parent || i == R.id.vendors_list_link_parent_below_combined;
        }

        public static final boolean a(int i) {
            int i2 = e.q0;
            return i == R.id.view_legal_text_below || i == R.id.view_legal_text_parent || i == R.id.view_legal_text_parent_below_combined || i == R.id.view_legal_text_parent_below;
        }

        public static final void a(ArrayList arrayList, JSONObject jSONObject) throws JSONException {
            int i = e.q0;
            if (!jSONObject.optBoolean("ShowSubgroup", false) || jSONObject.getJSONArray("firstPartyCookies").length() > 0) {
                String string = jSONObject.getString("groupId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(string);
            }
        }
    }

    public final void f() {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.p0;
        SwitchCompat switchCompat = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar = null;
        }
        String str = bVar.h;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
        boolean z = false;
        boolean z2 = oTPublishersHeadlessSDK != null && oTPublishersHeadlessSDK.getPurposeConsentLocal(str) == 1;
        if (this.b) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.H;
            if (oTPublishersHeadlessSDK2 != null && oTPublishersHeadlessSDK2.getPurposeLegitInterestLocal(str) == 1) {
                z = true;
            }
            SwitchCompat switchCompat2 = this.J;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                switchCompat2 = null;
            }
            switchCompat2.setChecked(z2);
            SwitchCompat switchCompat3 = this.K;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                switchCompat3 = null;
            }
            switchCompat3.setChecked(z);
            SwitchCompat switchCompat4 = this.J;
            if (switchCompat4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                switchCompat4 = null;
            }
            a(switchCompat4, z2);
            SwitchCompat switchCompat5 = this.K;
            if (switchCompat5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                switchCompat5 = null;
            }
            a(switchCompat5, z);
            SwitchCompat switchCompat6 = this.L;
            if (switchCompat6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                switchCompat6 = null;
            }
            switchCompat6.setChecked(z2);
            SwitchCompat switchCompat7 = this.L;
            if (switchCompat7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                switchCompat7 = null;
            }
            a(switchCompat7, z2);
            SwitchCompat switchCompat8 = this.M;
            if (switchCompat8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                switchCompat8 = null;
            }
            switchCompat8.setChecked(z);
            SwitchCompat switchCompat9 = this.M;
            if (switchCompat9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
            } else {
                switchCompat = switchCompat9;
            }
            a(switchCompat, z);
            return;
        }
        SwitchCompat switchCompat10 = this.O;
        if (switchCompat10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
            switchCompat10 = null;
        }
        switchCompat10.setChecked(z2);
        SwitchCompat switchCompat11 = this.O;
        if (switchCompat11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
            switchCompat11 = null;
        }
        a(switchCompat11, z2);
        SwitchCompat switchCompat12 = this.N;
        if (switchCompat12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            switchCompat12 = null;
        }
        switchCompat12.setChecked(z2);
        SwitchCompat switchCompat13 = this.N;
        if (switchCompat13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
        } else {
            switchCompat = switchCompat13;
        }
        a(switchCompat, z2);
    }

    public static final void e(e eVar, View view) {
        Intrinsics.checkNotNullParameter(eVar, "this$0");
        String str = eVar.o0;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
            str = null;
        }
        CompoundButton compoundButton = eVar.N;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            compoundButton = null;
        }
        boolean zIsChecked = compoundButton.isChecked();
        SwitchCompat switchCompat = eVar.N;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            switchCompat = null;
        }
        eVar.a(str, zIsChecked, switchCompat);
        CompoundButton compoundButton2 = eVar.N;
        if (compoundButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            compoundButton2 = null;
        }
        boolean zIsChecked2 = compoundButton2.isChecked();
        String str3 = eVar.o0;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
        } else {
            str2 = str3;
        }
        eVar.a(str2, zIsChecked2);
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
    public static final void c(e eVar, View view) {
        Intrinsics.checkNotNullParameter(eVar, "this$0");
        try {
            String str = eVar.o0;
            SwitchCompat switchCompat = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str = null;
            }
            CompoundButton compoundButton = eVar.K;
            if (compoundButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                compoundButton = null;
            }
            boolean zIsChecked = compoundButton.isChecked();
            SwitchCompat switchCompat2 = eVar.K;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                switchCompat2 = null;
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = eVar.H;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.updatePurposeLegitInterest(str, zIsChecked);
            }
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
            bVar.b = str;
            bVar.c = zIsChecked ? 1 : 0;
            if (eVar.g0 != null) {
                n.a(bVar, eVar.a0);
            }
            Intrinsics.checkNotNull(switchCompat2);
            eVar.a(switchCompat2, zIsChecked);
            SwitchCompat switchCompat3 = eVar.K;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            } else {
                switchCompat = switchCompat3;
            }
            eVar.b(switchCompat, true);
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "Error in setting subgroup consent parent for parentGroupLegitIntToggle " + e.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:258:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:260:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:262:0x0400  */
    /* JADX WARN: Code duplicated, block: B:264:0x0404  */
    /* JADX WARN: Code duplicated, block: B:267:0x0410  */
    /* JADX WARN: Code duplicated, block: B:269:0x0418  */
    /* JADX WARN: Code duplicated, block: B:271:0x041c  */
    /* JADX WARN: Code duplicated, block: B:274:0x0429  */
    /* JADX WARN: Code duplicated, block: B:276:0x0431  */
    /* JADX WARN: Code duplicated, block: B:278:0x0437  */
    /* JADX WARN: Code duplicated, block: B:281:0x0442  */
    /* JADX WARN: Code duplicated, block: B:284:0x044d  */
    /* JADX WARN: Code duplicated, block: B:287:0x0458  */
    public final void b() throws JSONException {
        String str;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        RecyclerView recyclerView5;
        RecyclerView recyclerView6;
        RecyclerView recyclerView7;
        RecyclerView recyclerView8;
        RecyclerView recyclerView9;
        RecyclerView recyclerView10;
        RecyclerView recyclerView11;
        RecyclerView recyclerView12;
        RecyclerView recyclerView13;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        JSONObject jSONObject;
        View view = this.P;
        String str2 = "subGroupRv";
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGroupRv");
            view = null;
        }
        view.setVisibility(0);
        FrameLayout frameLayout = this.U;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupLayout");
            frameLayout = null;
        }
        frameLayout.setVisibility(8);
        TextView textView = this.c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupName");
            textView = null;
        }
        textView.setVisibility(0);
        TextView textView2 = this.h;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
            textView2 = null;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(this.S)) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        View view2 = this.J;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            view2 = null;
        }
        view2.setVisibility(0);
        View view3 = this.K;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            view3 = null;
        }
        view3.setVisibility(0);
        TextView textView3 = this.d;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = this.k;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
            textView4 = null;
        }
        textView4.setVisibility(0);
        RelativeLayout relativeLayout = this.R;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("singleItemLayout");
            relativeLayout = null;
        }
        relativeLayout.setPadding(0, 0, 0, 60);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.p0;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar = null;
        }
        String str3 = "showVendorListParent";
        if (bVar.f) {
            String str4 = this.T;
            if (str4 != null) {
                if (Intrinsics.areEqual(str4, "bottom")) {
                    TextView textView5 = this.x;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
                        textView5 = null;
                    }
                    textView5.setVisibility(0);
                    TextView textView6 = this.y;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                        textView6 = null;
                    }
                    textView6.setVisibility(0);
                    TextView textView7 = this.s;
                    if (textView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
                        textView7 = null;
                    }
                    textView7.setVisibility(8);
                    TextView textView8 = this.t;
                    if (textView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                        textView8 = null;
                    }
                    textView8.setVisibility(8);
                    RelativeLayout relativeLayout2 = this.Q;
                    if (relativeLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                        relativeLayout2 = null;
                    }
                    relativeLayout2.setPadding(0, 0, 0, 80);
                } else if (Intrinsics.areEqual(this.T, "top")) {
                    TextView textView9 = this.s;
                    if (textView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
                        textView9 = null;
                    }
                    textView9.setVisibility(0);
                    TextView textView10 = this.t;
                    if (textView10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                        textView10 = null;
                    }
                    textView10.setVisibility(0);
                    TextView textView11 = this.x;
                    if (textView11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
                        textView11 = null;
                    }
                    textView11.setVisibility(8);
                    TextView textView12 = this.y;
                    if (textView12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                        textView12 = null;
                    }
                    textView12.setVisibility(8);
                }
            }
            str = "subGroupRv";
            recyclerView = null;
        } else {
            JSONArray jSONArray = new JSONArray();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar2 = this.p0;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                bVar2 = null;
            }
            if (bVar2.e) {
                JSONObject jSONObject2 = this.f0;
                jSONArray = jSONObject2 != null ? jSONObject2.getJSONArray("children") : null;
                if (jSONArray == null) {
                    jSONArray = new JSONArray();
                }
            }
            int length = jSONArray.length();
            int i = 0;
            while (i < length) {
                String string = jSONArray.getJSONObject(i).getString("type");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                JSONArray jSONArray2 = jSONArray;
                String str5 = str3;
                String str6 = str2;
                if (StringsKt.contains$default(string, "IAB", false, 2, (Object) null)) {
                    if (Intrinsics.areEqual(this.T, "bottom")) {
                        TextView textView13 = this.x;
                        if (textView13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
                            textView13 = null;
                        }
                        textView13.setVisibility(0);
                        TextView textView14 = this.s;
                        if (textView14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str5);
                            textView14 = null;
                        }
                        textView14.setVisibility(8);
                        if (StringsKt.equals(this.i0, "user_friendly", true)) {
                            TextView textView15 = this.y;
                            if (textView15 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                                textView15 = null;
                            }
                            textView15.setVisibility(0);
                            TextView textView16 = this.t;
                            if (textView16 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                                textView16 = null;
                            }
                            textView16.setVisibility(8);
                        } else if (StringsKt.equals(this.i0, "legal", true)) {
                            TextView textView17 = this.y;
                            if (textView17 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                                textView17 = null;
                            }
                            textView17.setVisibility(8);
                            TextView textView18 = this.t;
                            if (textView18 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                                textView18 = null;
                            }
                            textView18.setVisibility(8);
                        }
                        RelativeLayout relativeLayout3 = this.Q;
                        if (relativeLayout3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                            relativeLayout3 = null;
                        }
                        relativeLayout3.setPadding(0, 0, 0, 80);
                    } else if (Intrinsics.areEqual(this.T, "top")) {
                        TextView textView19 = this.s;
                        if (textView19 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str5);
                            textView19 = null;
                        }
                        textView19.setVisibility(0);
                        TextView textView20 = this.x;
                        if (textView20 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
                            textView20 = null;
                        }
                        textView20.setVisibility(8);
                        if (StringsKt.equals(this.i0, "user_friendly", true)) {
                            TextView textView21 = this.y;
                            if (textView21 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                                textView21 = null;
                            }
                            textView21.setVisibility(8);
                            TextView textView22 = this.t;
                            if (textView22 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                                textView22 = null;
                            }
                            textView22.setVisibility(0);
                        } else if (StringsKt.equals(this.i0, "legal", true)) {
                            TextView textView23 = this.y;
                            if (textView23 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                                textView23 = null;
                            }
                            textView23.setVisibility(8);
                            TextView textView24 = this.t;
                            if (textView24 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                                textView24 = null;
                            }
                            textView24.setVisibility(8);
                        }
                    }
                }
                i++;
                str2 = str6;
                jSONArray = jSONArray2;
                str3 = str5;
            }
            str = str2;
            recyclerView = null;
            Unit unit = Unit.INSTANCE;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.l0;
        if (aVar2 != null && aVar2.b) {
            RecyclerView recyclerView14 = this.y;
            if (recyclerView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                recyclerView14 = recyclerView;
            }
            recyclerView14.setVisibility(8);
            RecyclerView recyclerView15 = this.t;
            if (recyclerView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                recyclerView15 = recyclerView;
            }
            recyclerView15.setVisibility(8);
        }
        RecyclerView recyclerView16 = this.p0;
        if (recyclerView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            recyclerView16 = recyclerView;
        }
        if (recyclerView16.a) {
            RecyclerView recyclerView17 = this.P;
            if (recyclerView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                recyclerView17 = recyclerView;
            }
            recyclerView17.setPadding(0, 60, 0, 100);
        }
        if (this.g0 != null) {
            Context contextRequireContext = requireContext();
            RecyclerView recyclerView18 = this.h;
            if (recyclerView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                recyclerView18 = recyclerView;
            }
            n.b(contextRequireContext, recyclerView18, this.S);
        }
        if (StringsKt.equals(this.i0, "legal", true)) {
            RecyclerView recyclerView19 = this.p0;
            if (recyclerView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                recyclerView19 = recyclerView;
            }
            if (!Intrinsics.areEqual(recyclerView19.k, "COOKIE")) {
                RecyclerView recyclerView20 = this.p;
                if (recyclerView20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
                    recyclerView20 = recyclerView;
                }
                recyclerView20.setVisibility(8);
                RecyclerView recyclerView21 = this.t;
                if (recyclerView21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                    recyclerView21 = recyclerView;
                }
                recyclerView21.setVisibility(8);
                RecyclerView recyclerView22 = this.l;
                if (recyclerView22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    recyclerView22 = recyclerView;
                }
                recyclerView22.setVisibility(8);
                RecyclerView recyclerView23 = this.u;
                if (recyclerView23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
                    recyclerView23 = recyclerView;
                }
                recyclerView23.setVisibility(8);
                RecyclerView recyclerView24 = this.y;
                if (recyclerView24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                    recyclerView24 = recyclerView;
                }
                recyclerView24.setVisibility(8);
                a(this.S);
            } else {
                RecyclerView recyclerView25 = this.p;
                if (recyclerView25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
                    recyclerView25 = recyclerView;
                }
                recyclerView25.setVisibility(8);
                RecyclerView recyclerView26 = this.t;
                if (recyclerView26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                    recyclerView26 = recyclerView;
                }
                recyclerView26.setVisibility(8);
                RecyclerView recyclerView27 = this.l;
                if (recyclerView27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    recyclerView27 = recyclerView;
                }
                recyclerView27.setVisibility(8);
                RecyclerView recyclerView28 = this.u;
                if (recyclerView28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
                    recyclerView28 = recyclerView;
                }
                recyclerView28.setVisibility(8);
                a(this.S);
            }
        }
        Context context = this.G;
        if (context != null && (aVar = this.l0) != null && (oTPublishersHeadlessSDK = this.H) != null && (jSONObject = this.f0) != null) {
            this.F = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.c(this, context, this.V, this.k0, aVar, oTPublishersHeadlessSDK, jSONObject);
        }
        RecyclerView recyclerView29 = this.P;
        if (recyclerView29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            recyclerView29 = recyclerView;
        }
        recyclerView29.setAdapter(this.F);
        RecyclerView recyclerView30 = this.p0;
        if (recyclerView30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            recyclerView30 = recyclerView;
        }
        this.c0 = recyclerView30.c;
        RecyclerView recyclerView31 = this.p0;
        if (recyclerView31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            recyclerView31 = recyclerView;
        }
        this.d0 = recyclerView31.d;
        JSONObject jSONObject3 = this.f0;
        if (jSONObject3 == null || jSONObject3.optInt("consentToggleStatus") != 2) {
            RecyclerView recyclerView32 = this.n0;
            if (recyclerView32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupType");
                recyclerView32 = recyclerView;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.g((String) recyclerView32)) {
                RecyclerView recyclerView33 = this.n0;
                if (recyclerView33 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupType");
                    recyclerView33 = recyclerView;
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.f((String) recyclerView33)) {
                    RecyclerView recyclerView34 = this.c;
                    if (recyclerView34 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupName");
                        recyclerView34 = recyclerView;
                    }
                    recyclerView34.setPadding(0, 0, 0, 25);
                    if (this.c0) {
                        RecyclerView recyclerView35 = this.n0;
                        if (recyclerView35 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupType");
                            recyclerView35 = recyclerView;
                        }
                        if (!Intrinsics.areEqual(recyclerView35, "IAB2_PURPOSE")) {
                            RecyclerView recyclerView36 = this.n0;
                            if (recyclerView36 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupType");
                                recyclerView36 = recyclerView;
                            }
                            if (Intrinsics.areEqual(recyclerView36, "IAB2V2_PURPOSE")) {
                                if (this.b0) {
                                    if (this.b) {
                                        recyclerView10 = this.M;
                                        if (recyclerView10 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                            recyclerView10 = recyclerView;
                                        }
                                        recyclerView10.setVisibility(0);
                                        recyclerView11 = this.f;
                                        if (recyclerView11 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                            recyclerView11 = recyclerView;
                                        }
                                        recyclerView11.setVisibility(0);
                                    } else {
                                        recyclerView8 = this.M;
                                        if (recyclerView8 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                            recyclerView8 = recyclerView;
                                        }
                                        recyclerView8.setVisibility(8);
                                        recyclerView9 = this.f;
                                        if (recyclerView9 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                            recyclerView9 = recyclerView;
                                        }
                                        recyclerView9.setVisibility(8);
                                    }
                                } else {
                                    recyclerView2 = this.M;
                                    if (recyclerView2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                        recyclerView2 = recyclerView;
                                    }
                                    recyclerView2.setVisibility(8);
                                    recyclerView3 = this.f;
                                    if (recyclerView3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                        recyclerView3 = recyclerView;
                                    }
                                    recyclerView3.setVisibility(8);
                                    recyclerView4 = this.K;
                                    if (recyclerView4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                                        recyclerView4 = recyclerView;
                                    }
                                    recyclerView4.setVisibility(8);
                                    recyclerView5 = this.k;
                                    if (recyclerView5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                                        recyclerView5 = recyclerView;
                                    }
                                    recyclerView5.setVisibility(8);
                                }
                            } else {
                                recyclerView2 = this.M;
                                if (recyclerView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                    recyclerView2 = recyclerView;
                                }
                                recyclerView2.setVisibility(8);
                                recyclerView3 = this.f;
                                if (recyclerView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                    recyclerView3 = recyclerView;
                                }
                                recyclerView3.setVisibility(8);
                                recyclerView4 = this.K;
                                if (recyclerView4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                                    recyclerView4 = recyclerView;
                                }
                                recyclerView4.setVisibility(8);
                                recyclerView5 = this.k;
                                if (recyclerView5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                                    recyclerView5 = recyclerView;
                                }
                                recyclerView5.setVisibility(8);
                            }
                        } else if (this.b0) {
                            if (this.b) {
                                recyclerView10 = this.M;
                                if (recyclerView10 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                    recyclerView10 = recyclerView;
                                }
                                recyclerView10.setVisibility(0);
                                recyclerView11 = this.f;
                                if (recyclerView11 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                    recyclerView11 = recyclerView;
                                }
                                recyclerView11.setVisibility(0);
                            } else {
                                recyclerView8 = this.M;
                                if (recyclerView8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                    recyclerView8 = recyclerView;
                                }
                                recyclerView8.setVisibility(8);
                                recyclerView9 = this.f;
                                if (recyclerView9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                    recyclerView9 = recyclerView;
                                }
                                recyclerView9.setVisibility(8);
                            }
                        } else {
                            recyclerView2 = this.M;
                            if (recyclerView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                                recyclerView2 = recyclerView;
                            }
                            recyclerView2.setVisibility(8);
                            recyclerView3 = this.f;
                            if (recyclerView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                                recyclerView3 = recyclerView;
                            }
                            recyclerView3.setVisibility(8);
                            recyclerView4 = this.K;
                            if (recyclerView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                                recyclerView4 = recyclerView;
                            }
                            recyclerView4.setVisibility(8);
                            recyclerView5 = this.k;
                            if (recyclerView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                                recyclerView5 = recyclerView;
                            }
                            recyclerView5.setVisibility(8);
                        }
                    } else {
                        recyclerView2 = this.M;
                        if (recyclerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                            recyclerView2 = recyclerView;
                        }
                        recyclerView2.setVisibility(8);
                        recyclerView3 = this.f;
                        if (recyclerView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                            recyclerView3 = recyclerView;
                        }
                        recyclerView3.setVisibility(8);
                        recyclerView4 = this.K;
                        if (recyclerView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                            recyclerView4 = recyclerView;
                        }
                        recyclerView4.setVisibility(8);
                        recyclerView5 = this.k;
                        if (recyclerView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                            recyclerView5 = recyclerView;
                        }
                        recyclerView5.setVisibility(8);
                    }
                    if (this.d0) {
                        if (this.b) {
                            RecyclerView recyclerView37 = this.L;
                            if (recyclerView37 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                                recyclerView37 = recyclerView;
                            }
                            recyclerView37.setVisibility(0);
                            RecyclerView recyclerView38 = this.e;
                            if (recyclerView38 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("consentText");
                                recyclerView38 = recyclerView;
                            }
                            recyclerView38.setVisibility(0);
                            RecyclerView recyclerView39 = this.Q;
                            if (recyclerView39 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                                recyclerView39 = recyclerView;
                            }
                            recyclerView39.setPadding(0, 0, 0, 100);
                            return;
                        }
                        RecyclerView recyclerView40 = this.L;
                        if (recyclerView40 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                            recyclerView40 = recyclerView;
                        }
                        recyclerView40.setVisibility(8);
                        RecyclerView recyclerView41 = this.e;
                        if (recyclerView41 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("consentText");
                            recyclerView41 = recyclerView;
                        }
                        recyclerView41.setVisibility(8);
                        RecyclerView recyclerView42 = this.J;
                        if (recyclerView42 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                            recyclerView42 = recyclerView;
                        }
                        recyclerView42.setVisibility(8);
                        RecyclerView recyclerView43 = this.d;
                        if (recyclerView43 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                            recyclerView43 = recyclerView;
                        }
                        recyclerView43.setVisibility(8);
                        RecyclerView recyclerView44 = this.N;
                        if (recyclerView44 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
                            recyclerView44 = recyclerView;
                        }
                        recyclerView44.setVisibility(0);
                        RecyclerView recyclerView45 = this.O;
                        if (recyclerView45 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                            recyclerView45 = recyclerView;
                        }
                        recyclerView45.setVisibility(0);
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(this.S)) {
                            RecyclerView recyclerView46 = this.h;
                            if (recyclerView46 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                                recyclerView46 = recyclerView;
                            }
                            recyclerView46.setVisibility(0);
                            RecyclerView recyclerView47 = this.Q;
                            if (recyclerView47 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                                recyclerView47 = recyclerView;
                            }
                            recyclerView47.setPadding(0, 0, 0, 80);
                            return;
                        }
                        RecyclerView recyclerView48 = this.h;
                        if (recyclerView48 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                            recyclerView48 = recyclerView;
                        }
                        recyclerView48.setVisibility(8);
                        RecyclerView recyclerView49 = this.Q;
                        if (recyclerView49 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                            recyclerView7 = recyclerView;
                        } else {
                            recyclerView7 = recyclerView49;
                        }
                        recyclerView7.setPadding(0, 0, 0, 0);
                        return;
                    }
                    RecyclerView recyclerView50 = this.L;
                    if (recyclerView50 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                        recyclerView50 = recyclerView;
                    }
                    recyclerView50.setVisibility(8);
                    RecyclerView recyclerView51 = this.e;
                    if (recyclerView51 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentText");
                        recyclerView51 = recyclerView;
                    }
                    recyclerView51.setVisibility(8);
                    RecyclerView recyclerView52 = this.J;
                    if (recyclerView52 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                        recyclerView52 = recyclerView;
                    }
                    recyclerView52.setVisibility(8);
                    RecyclerView recyclerView53 = this.d;
                    if (recyclerView53 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                        recyclerView6 = recyclerView;
                    } else {
                        recyclerView6 = recyclerView53;
                    }
                    recyclerView6.setVisibility(8);
                    return;
                }
            }
        }
        RecyclerView recyclerView54 = this.L;
        if (recyclerView54 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            recyclerView54 = recyclerView;
        }
        recyclerView54.setVisibility(8);
        RecyclerView recyclerView55 = this.N;
        if (recyclerView55 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            recyclerView55 = recyclerView;
        }
        recyclerView55.setVisibility(8);
        RecyclerView recyclerView56 = this.J;
        if (recyclerView56 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            recyclerView56 = recyclerView;
        }
        recyclerView56.setVisibility(8);
        RecyclerView recyclerView57 = this.O;
        if (recyclerView57 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
            recyclerView57 = recyclerView;
        }
        recyclerView57.setVisibility(8);
        RecyclerView recyclerView58 = this.M;
        if (recyclerView58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
            recyclerView58 = recyclerView;
        }
        recyclerView58.setVisibility(8);
        RecyclerView recyclerView59 = this.K;
        if (recyclerView59 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            recyclerView59 = recyclerView;
        }
        recyclerView59.setVisibility(8);
        RecyclerView recyclerView60 = this.k;
        if (recyclerView60 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
            recyclerView60 = recyclerView;
        }
        recyclerView60.setVisibility(8);
        RecyclerView recyclerView61 = this.f;
        if (recyclerView61 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
            recyclerView61 = recyclerView;
        }
        recyclerView61.setVisibility(8);
        RecyclerView recyclerView62 = this.e;
        if (recyclerView62 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentText");
            recyclerView62 = recyclerView;
        }
        recyclerView62.setVisibility(8);
        if (this.b) {
            RecyclerView recyclerView63 = this.d;
            if (recyclerView63 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                recyclerView63 = recyclerView;
            }
            recyclerView63.setVisibility(0);
            RecyclerView recyclerView64 = this.n;
            if (recyclerView64 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveText");
                recyclerView64 = recyclerView;
            }
            recyclerView64.setVisibility(0);
            RecyclerView recyclerView65 = this.C;
            if (recyclerView65 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveTextNonIab");
                recyclerView13 = recyclerView;
            } else {
                recyclerView13 = recyclerView65;
            }
            recyclerView13.setVisibility(8);
            return;
        }
        RecyclerView recyclerView66 = this.d;
        if (recyclerView66 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
            recyclerView66 = recyclerView;
        }
        recyclerView66.setVisibility(8);
        RecyclerView recyclerView67 = this.n;
        if (recyclerView67 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveText");
            recyclerView67 = recyclerView;
        }
        recyclerView67.setVisibility(8);
        RecyclerView recyclerView68 = this.C;
        if (recyclerView68 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentAlwaysActiveTextNonIab");
            recyclerView12 = recyclerView;
        } else {
            recyclerView12 = recyclerView68;
        }
        recyclerView12.setVisibility(0);
    }

    public static final void a(final e eVar, DialogInterface dialogInterface) {
        String strOptString;
        Intrinsics.checkNotNullParameter(eVar, "this$0");
        BottomSheetDialog bottomSheetDialog = dialogInterface instanceof BottomSheetDialog ? (BottomSheetDialog) dialogInterface : null;
        eVar.E = bottomSheetDialog;
        if (bottomSheetDialog != null) {
            if (eVar.g0 != null) {
                n.a(eVar.getActivity(), bottomSheetDialog);
            }
            bottomSheetDialog.setCancelable(false);
            JSONObject jSONObject = eVar.f0;
            if (jSONObject != null && (strOptString = jSONObject.optString("groupName")) != null) {
                Intrinsics.checkNotNull(strOptString);
                bottomSheetDialog.setTitle(strOptString);
            }
            bottomSheetDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return e.a(this.f$0, dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    public static final boolean a(e eVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(eVar, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (keyEvent.getAction() != 1 || i != 4) {
            return false;
        }
        eVar.dismiss();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d dVar = eVar.I;
        if (dVar == null) {
            return false;
        }
        dVar.a(4);
        return false;
    }

    public final void a(JSONObject jSONObject, TextView textView, TextView textView2, String str) {
        Intrinsics.checkNotNullParameter(jSONObject, "groupData");
        Intrinsics.checkNotNullParameter(textView, "linkViewBottom");
        Intrinsics.checkNotNullParameter(textView2, "linkViewTop");
        Intrinsics.checkNotNullParameter(str, "linkPosition");
        if (jSONObject.getBoolean("isIabPurpose")) {
            return;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.p0;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            bVar = null;
        }
        String str2 = bVar.n;
        if (str2 == null || str2.length() == 0 || !com.onetrust.otpublishers.headless.UI.mobiledatautils.f.a(jSONObject)) {
            return;
        }
        if (StringsKt.equals("top", str, true)) {
            textView2.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar3 = this.p0;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            } else {
                bVar2 = bVar3;
            }
            textView2.setText(bVar2.n);
            return;
        }
        textView.setVisibility(0);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar4 = this.p0;
        if (bVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
        } else {
            bVar2 = bVar4;
        }
        textView.setText(bVar2.n);
    }

    public final void a(TextView textView) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.l0;
        if (aVar != null && aVar.b) {
            textView.setVisibility(8);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.p0;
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
                JSONObject jSONObject = this.f0;
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject != null ? jSONObject.optJSONArray("children") : null)) {
                    return;
                }
                TextView textView4 = this.r;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("illustrationLinkParent");
                } else {
                    textView2 = textView4;
                }
                textView2.setVisibility(0);
                return;
            }
            return;
        }
        textView.setVisibility(0);
    }

    public static final void a(e eVar, View view) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(eVar, "this$0");
        try {
            String str = eVar.o0;
            SwitchCompat switchCompat = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str = null;
            }
            CompoundButton compoundButton = eVar.J;
            if (compoundButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                compoundButton = null;
            }
            boolean zIsChecked = compoundButton.isChecked();
            SwitchCompat switchCompat2 = eVar.J;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                switchCompat2 = null;
            }
            eVar.a(str, zIsChecked, switchCompat2);
            String str2 = eVar.o0;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str2 = null;
            }
            CompoundButton compoundButton2 = eVar.J;
            if (compoundButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                compoundButton2 = null;
            }
            JSONObject jSONObject = eVar.f0;
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("firstPartyCookies")) != null && jSONArrayOptJSONArray.length() > 0) {
                eVar.a(str2, compoundButton2.isChecked());
            }
            SwitchCompat switchCompat3 = eVar.J;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            } else {
                switchCompat = switchCompat3;
            }
            eVar.b(switchCompat, false);
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "Error in setting subgroup consent parent for parentGroupConsentToggle " + e.getMessage());
        }
    }

    public final void a(String str, boolean z, SwitchCompat switchCompat) {
        OTLogger.a("OTPCDetail", "Updating consent of parent :" + z);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updatePurposeConsent(str, z);
        }
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(7);
        bVar.a(str);
        bVar.a(z ? 1 : 0);
        if (this.g0 != null) {
            n.a(bVar, this.a0);
        }
        Intrinsics.checkNotNull(switchCompat);
        a(switchCompat, z);
    }

    public final void a(SwitchCompat switchCompat, boolean z) {
        if (z) {
            if (this.g0 != null) {
                Context contextRequireContext = requireContext();
                t tVar = this.j0;
                n.a(contextRequireContext, switchCompat, tVar != null ? tVar.e : null, tVar != null ? tVar.c : null);
                return;
            }
            return;
        }
        if (this.g0 != null) {
            Context contextRequireContext2 = requireContext();
            t tVar2 = this.j0;
            n.a(contextRequireContext2, switchCompat, tVar2 != null ? tVar2.e : null, tVar2 != null ? tVar2.d : null);
        }
    }

    public final void a(String str, boolean z) {
        JSONArray jSONArrayB = new K(requireContext()).b(str);
        int length = jSONArrayB.length();
        for (int i = 0; i < length; i++) {
            try {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
                if (oTPublishersHeadlessSDK != null) {
                    oTPublishersHeadlessSDK.updateSDKConsentStatus(jSONArrayB.get(i).toString(), z);
                }
            } catch (JSONException e) {
                OTLogger.c("OTPCDetail", "Error while Updating consent of SDK " + e.getMessage());
            }
        }
    }

    public final void a(String str) {
        TextView textView = null;
        if (str != null && !com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            if (this.g0 != null) {
                Context contextRequireContext = requireContext();
                TextView textView2 = this.h;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                    textView2 = null;
                }
                n.b(contextRequireContext, textView2, str);
            }
            TextView textView3 = this.h;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
            } else {
                textView = textView3;
            }
            textView.setVisibility(0);
            return;
        }
        TextView textView4 = this.h;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
        } else {
            textView = textView4;
        }
        textView.setVisibility(8);
    }

    public final void a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        this.H = oTPublishersHeadlessSDK;
    }

    public final void a(com.onetrust.otpublishers.headless.UI.a aVar) {
        this.I = (com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d) aVar;
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            dismiss();
            com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d dVar = this.I;
            if (dVar != null) {
                dVar.a(i);
            }
        }
        if (i == 3) {
            u.a aVar = u.p;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.a0;
            OTConfiguration oTConfiguration = this.k0;
            aVar.getClass();
            u uVarA = u.a.a(aVar2, oTConfiguration);
            this.Y = uVarA;
            Intrinsics.checkNotNull(uVarA);
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            uVarA.g = oTPublishersHeadlessSDK;
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.adapter.h
    public final void a() {
        f();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.c cVar = this.F;
        if (cVar != null) {
            cVar.notifyDataSetChanged();
        }
    }

    public final void a(String str, boolean z, boolean z2) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2;
        SwitchCompat switchCompat = null;
        if (!z2) {
            if (this.b) {
                SwitchCompat switchCompat2 = this.J;
                if (switchCompat2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                    switchCompat2 = null;
                }
                switchCompat2.setChecked(z);
                if (str != null && (oTPublishersHeadlessSDK2 = this.H) != null) {
                    oTPublishersHeadlessSDK2.updatePurposeConsent(str, z);
                }
                SwitchCompat switchCompat3 = this.J;
                if (switchCompat3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                } else {
                    switchCompat = switchCompat3;
                }
                a(switchCompat, z);
                return;
            }
            SwitchCompat switchCompat4 = this.O;
            if (switchCompat4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                switchCompat4 = null;
            }
            switchCompat4.setChecked(z);
            if (str != null) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.H;
                Intrinsics.checkNotNull(oTPublishersHeadlessSDK3);
                oTPublishersHeadlessSDK3.updatePurposeConsent(str, z);
            }
            SwitchCompat switchCompat5 = this.O;
            if (switchCompat5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
            } else {
                switchCompat = switchCompat5;
            }
            a(switchCompat, z);
            return;
        }
        SwitchCompat switchCompat6 = this.K;
        if (switchCompat6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            switchCompat6 = null;
        }
        switchCompat6.setChecked(z);
        if (str != null && (oTPublishersHeadlessSDK = this.H) != null) {
            oTPublishersHeadlessSDK.updatePurposeLegitInterest(str, z);
        }
        SwitchCompat switchCompat7 = this.K;
        if (switchCompat7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
        } else {
            switchCompat = switchCompat7;
        }
        a(switchCompat, z);
    }

    public static final void d(e eVar, View view) {
        Intrinsics.checkNotNullParameter(eVar, "this$0");
        String str = eVar.o0;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
            str = null;
        }
        CompoundButton compoundButton = eVar.L;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            compoundButton = null;
        }
        boolean zIsChecked = compoundButton.isChecked();
        SwitchCompat switchCompat = eVar.L;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            switchCompat = null;
        }
        eVar.a(str, zIsChecked, switchCompat);
        CompoundButton compoundButton2 = eVar.L;
        if (compoundButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            compoundButton2 = null;
        }
        boolean zIsChecked2 = compoundButton2.isChecked();
        String str3 = eVar.o0;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
        } else {
            str2 = str3;
        }
        eVar.a(str2, zIsChecked2);
    }

    public final void b(SwitchCompat switchCompat, boolean z) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.p0;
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
                JSONObject jSONObject = this.f0;
                JSONArray jSONArray = jSONObject != null ? jSONObject.getJSONArray("children") : null;
                if (jSONArray == null) {
                    jSONArray = new JSONArray();
                } else {
                    Intrinsics.checkNotNull(jSONArray);
                }
                aVar.a(jSONArray, switchCompat.isChecked(), z, oTPublishersHeadlessSDK);
            }
            com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.c cVar = this.F;
            if (cVar != null) {
                cVar.notifyDataSetChanged();
            }
        }
    }
}

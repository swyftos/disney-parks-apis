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
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/k;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "", "Lcom/onetrust/otpublishers/headless/UI/a;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPPCDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPPCDetailsFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPPCDetailsFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1698:1\n1#2:1699\n1855#3,2:1700\n*S KotlinDebug\n*F\n+ 1 OTCMPPCDetailsFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPPCDetailsFragment\n*L\n1383#1:1700,2\n*E\n"})
public final class ViewOnClickListenerC0103k extends BottomSheetDialogFragment implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a {
    public static final /* synthetic */ int $r8$clinit = 0;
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
    public v Y;
    public n Z;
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
    public com.onetrust.otpublishers.headless.cmp.ui.helper.l g0;
    public TextView h;
    public TextView i;
    public String i0;
    public TextView j;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t j0;
    public TextView k;
    public OTConfiguration k0;
    public TextView l;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.f l0;
    public TextView m;
    public String m0;
    public TextView n;
    public String n0;
    public TextView o;
    public String o0;
    public TextView p;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.g p0;
    public TextView q;
    public boolean q0;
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
    public static final void f(ViewOnClickListenerC0103k viewOnClickListenerC0103k, View view) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0103k, "this$0");
        String str = viewOnClickListenerC0103k.o0;
        SwitchCompat switchCompat = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
            str = null;
        }
        CompoundButton compoundButton = viewOnClickListenerC0103k.M;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
            compoundButton = null;
        }
        boolean zIsChecked = compoundButton.isChecked();
        SwitchCompat switchCompat2 = viewOnClickListenerC0103k.M;
        if (switchCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
        } else {
            switchCompat = switchCompat2;
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = viewOnClickListenerC0103k.H;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updatePurposeLegitInterest(str, zIsChecked);
        }
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
        bVar.b = str;
        bVar.c = zIsChecked ? 1 : 0;
        if (viewOnClickListenerC0103k.g0 != null) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, viewOnClickListenerC0103k.a0);
        }
        Intrinsics.checkNotNull(switchCompat);
        viewOnClickListenerC0103k.a(switchCompat, zIsChecked);
    }

    public final void a(TextView textView, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c) {
        Typeface otTypeFaceMap;
        if (c.f == 0) {
            if (this.g0 != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(requireContext(), textView, c.e);
            }
            String str = c.c;
            if (str != null && str.length() != 0) {
                textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c.c));
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c.a;
            Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
            OTConfiguration oTConfiguration = this.k0;
            String str2 = iVar.d;
            if (com.onetrust.otpublishers.headless.Internal.d.a(str2) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
                int iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
                if (com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
                    textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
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
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.b);
        }
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        try {
            JSONObject jSONObject = this.f0;
            if (jSONObject != null) {
                if (!StringsKt.equals(jSONObject.optString(AnalyticsAttribute.TYPE_ATTRIBUTE), "IAB2_STACK", true) && !StringsKt.equals(jSONObject.optString(AnalyticsAttribute.TYPE_ATTRIBUTE), "IAB2V2_STACK", true) && jSONObject.getBoolean("isIabPurpose")) {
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
                d();
                bundle.putBoolean("IS_FILTERED_VENDOR_LIST", true);
                bundle.putString("PURPOSE_MAP", this.h0.toString());
            }
            return bundle;
        } catch (JSONException e) {
            OTLogger.c("OTPCDetail", "error in parsing vendorlist link on setCategoriesForVendorList: " + e.getMessage());
            return bundle;
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:135:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:152:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:159:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:162:0x0206  */
    /* JADX WARN: Code duplicated, block: B:165:0x0211  */
    /* JADX WARN: Code duplicated, block: B:168:0x0219  */
    /* JADX WARN: Code duplicated, block: B:350:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:352:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:354:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:357:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:359:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:361:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:364:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:367:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:370:0x04eb  */
    public final void c() throws JSONException {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar;
        TextView textView;
        TextView textView2;
        TextView textView3;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar2;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar3;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar4;
        String str;
        String str2;
        TextView textView4;
        View view;
        TextView textView5;
        View view2;
        TextView textView6;
        View view3;
        TextView textView7;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c4;
        JSONObject jSONObject;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c5;
        String str3;
        String str4;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.l0;
        this.b = fVar != null && fVar.b;
        l();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar5 = this.p0;
        if (gVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            gVar5 = null;
        }
        this.i0 = gVar5.b;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar6 = this.p0;
        if (gVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            gVar6 = null;
        }
        this.e0 = gVar6.i;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar7 = this.p0;
        if (gVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            gVar7 = null;
        }
        String str5 = gVar7.g;
        this.T = str5;
        if (str5 == null || str5.length() == 0) {
            this.T = "bottom";
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar8 = this.p0;
        if (gVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            gVar8 = null;
        }
        if (gVar8.e) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar9 = this.p0;
            if (gVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                gVar9 = null;
            }
            if (gVar9.i && (str4 = this.T) != null) {
                if (Intrinsics.areEqual(str4, "bottom")) {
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
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar10 = this.p0;
            if (gVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                gVar10 = null;
            }
            if (!gVar10.f) {
                m();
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
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar2 = this.l0;
        if (fVar2 == null || !fVar2.b) {
            gVar = this.p0;
            if (gVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                gVar = null;
            }
            if (!gVar.e) {
                gVar3 = this.p0;
                if (gVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                    gVar3 = null;
                }
                if (!gVar3.f) {
                    gVar4 = this.p0;
                    if (gVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                        gVar4 = null;
                    }
                    str = gVar4.n;
                    if (str != null && str.length() != 0 && (str2 = this.T) != null && !Intrinsics.areEqual(str2, "top")) {
                        textView4 = this.j;
                        if (textView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                            textView4 = null;
                        }
                        textView4.setVisibility(8);
                    }
                }
            }
            textView = this.f;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                textView = null;
            }
            textView.setVisibility(8);
            textView2 = this.k;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                textView2 = null;
            }
            textView2.setVisibility(8);
            textView3 = this.l;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                textView3 = null;
            }
            textView3.setVisibility(8);
            gVar2 = this.p0;
            if (gVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                gVar2 = null;
            }
            if (!gVar2.f) {
                m();
            }
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar11 = this.p0;
            if (gVar11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                gVar11 = null;
            }
            if (!gVar11.f || (str3 = this.T) == null) {
                gVar = this.p0;
                if (gVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                    gVar = null;
                }
                if (!gVar.e) {
                    gVar3 = this.p0;
                    if (gVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                        gVar3 = null;
                    }
                    if (!gVar3.f) {
                        gVar4 = this.p0;
                        if (gVar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                            gVar4 = null;
                        }
                        str = gVar4.n;
                        if (str != null) {
                            textView4 = this.j;
                            if (textView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                                textView4 = null;
                            }
                            textView4.setVisibility(8);
                        }
                    }
                }
                textView = this.f;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                    textView = null;
                }
                textView.setVisibility(8);
                textView2 = this.k;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                    textView2 = null;
                }
                textView2.setVisibility(8);
                textView3 = this.l;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    textView3 = null;
                }
                textView3.setVisibility(8);
                gVar2 = this.p0;
                if (gVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                    gVar2 = null;
                }
                if (!gVar2.f) {
                    m();
                }
            } else if (Intrinsics.areEqual(str3, "bottom")) {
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
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar = this.j0;
        this.S = (tVar == null || (c5 = tVar.m) == null) ? null : c5.e;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar12 = this.p0;
        if (gVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            gVar12 = null;
        }
        if (gVar12.e) {
            a();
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
            if (com.onetrust.otpublishers.headless.Internal.d.a(this.S)) {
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
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar2 = this.j0;
            String str6 = (tVar2 == null || (c2 = tVar2.k) == null) ? null : c2.e;
            TextView textView33 = this.g;
            if (textView33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGroupName");
                textView33 = null;
            }
            textView33.setText(str6);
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
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(contextRequireContext, textView36, this.S);
            }
            if (this.g0 != null) {
                Context contextRequireContext2 = requireContext();
                TextView textView37 = this.h;
                if (textView37 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                    textView37 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(contextRequireContext2, textView37, this.S);
            }
            if (StringsKt.equals(this.i0, "legal", true)) {
                String str7 = this.n0;
                if (str7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupType");
                    str7 = null;
                }
                if (!Intrinsics.areEqual(str7, "COOKIE")) {
                    if (this.g0 != null) {
                        Context contextRequireContext3 = requireContext();
                        TextView textView38 = this.i;
                        if (textView38 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupDesc");
                            textView38 = null;
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(contextRequireContext3, textView38, this.S);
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
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar13 = this.p0;
            if (gVar13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                gVar13 = null;
            }
            this.c0 = gVar13.c;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar14 = this.p0;
            if (gVar14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                gVar14 = null;
            }
            this.d0 = gVar14.d;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar15 = this.p0;
            if (gVar15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                gVar15 = null;
            }
            if (gVar15.a) {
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
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar3 = this.j0;
                    String str8 = (tVar3 == null || (c = tVar3.p) == null) ? null : c.e;
                    if (str8 != null && str8.length() != 0) {
                        TextView textView52 = this.B;
                        if (textView52 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveTextNonIab");
                            textView52 = null;
                        }
                        textView52.setVisibility(0);
                    }
                }
            } else {
                if (this.c0) {
                    String str9 = this.n0;
                    if (str9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupType");
                        str9 = null;
                    }
                    if (!Intrinsics.areEqual(str9, "IAB2_PURPOSE")) {
                        String str10 = this.n0;
                        if (str10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupType");
                            str10 = null;
                        }
                        if (!Intrinsics.areEqual(str10, "IAB2V2_PURPOSE")) {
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
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar4 = this.j0;
        if (tVar4 != null && (c4 = tVar4.p) != null && (jSONObject = this.f0) != null && jSONObject.optInt("consentToggleStatus") == 2 && com.onetrust.otpublishers.headless.Internal.d.a(c4.e)) {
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
        if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(requireContext())) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar5 = this.j0;
            String str11 = (tVar5 == null || (c3 = tVar5.k) == null) ? null : c3.e;
            if (str11 != null) {
                Context contextRequireContext4 = requireContext();
                RelativeLayout relativeLayout3 = this.Q;
                if (relativeLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout3 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(contextRequireContext4, str11, relativeLayout3, R$id.parent_group_consent_toggle);
                Context contextRequireContext5 = requireContext();
                RelativeLayout relativeLayout4 = this.Q;
                if (relativeLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout4 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(contextRequireContext5, str11, relativeLayout4, R$id.parent_group_li_toggle);
                Context contextRequireContext6 = requireContext();
                RelativeLayout relativeLayout5 = this.Q;
                if (relativeLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout5 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(contextRequireContext6, str11, relativeLayout5, R$id.consent_toggle);
                Context contextRequireContext7 = requireContext();
                RelativeLayout relativeLayout6 = this.Q;
                if (relativeLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout6 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(contextRequireContext7, str11, relativeLayout6, R$id.legitInt_toggle);
                Context contextRequireContext8 = requireContext();
                RelativeLayout relativeLayout7 = this.Q;
                if (relativeLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout7 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(contextRequireContext8, str11, relativeLayout7, R$id.consent_toggle_non_iab);
                Context contextRequireContext9 = requireContext();
                RelativeLayout relativeLayout8 = this.Q;
                if (relativeLayout8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                    relativeLayout8 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(contextRequireContext9, str11, relativeLayout8, R$id.parent_consent_toggle_non_iab);
            }
        }
        TextView textView61 = this.X;
        if (textView61 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otPoweredByLogo");
            textView61 = null;
        }
        OTConfiguration oTConfiguration = this.k0;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar3 = this.l0;
        com.onetrust.otpublishers.headless.cmp.ui.a.a(textView61, oTConfiguration, fVar3 != null ? fVar3.k : null);
        g();
    }

    public final void d() throws JSONException {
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
                        String string2 = jSONObject2.getString(AnalyticsAttribute.TYPE_ATTRIBUTE);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        map.put(string, string2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    public final void e() {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarK;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB3;
        boolean z;
        JSONArray jSONArray;
        n nVar = this.Z;
        boolean z2 = true;
        if ((nVar == null || !nVar.isAdded()) && getActivity() != null) {
            Bundle bundle = new Bundle();
            try {
                ArrayList arrayList = new ArrayList();
                JSONObject jSONObject = this.f0;
                Intrinsics.checkNotNull(jSONObject);
                a.a(arrayList, jSONObject);
                JSONObject jSONObject2 = this.f0;
                String strC = null;
                Boolean boolValueOf = jSONObject2 != null ? Boolean.valueOf(jSONObject2.optBoolean("ShowSubgroup", false)) : null;
                if (com.onetrust.otpublishers.headless.cmp.h.a.c()) {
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
                if (jSONObject5 == null || !jSONObject5.has(com.onetrust.otpublishers.headless.cmp.h.a.a("SubGroups", "children"))) {
                    z2 = false;
                }
                if (z2 && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    JSONObject jSONObject6 = this.f0;
                    JSONArray jSONArray2 = jSONObject6 != null ? jSONObject6.getJSONArray(com.onetrust.otpublishers.headless.cmp.h.a.a("SubGroups", "children")) : null;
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
                bundle.putString("GroupName", jSONObject8 != null ? jSONObject8.getString(com.onetrust.otpublishers.headless.cmp.h.a.a("GroupName", "groupName")) : null);
                JSONObject jSONObject9 = this.f0;
                bundle.putString("CustomGroupId", jSONObject9 != null ? jSONObject9.getString(com.onetrust.otpublishers.headless.cmp.h.a.a("CustomGroupId", "groupId")) : null);
                bundle.putString("sdkLevelOptOutShow", this.m0);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar = this.j0;
                bundle.putString("SDK_LIST_VIEW_TITLE", (tVar == null || (lVarK = tVar.k()) == null || (cB3 = lVarK.b()) == null) ? null : cB3.b());
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar2 = this.j0;
                bundle.putString("ALWAYS_ACTIVE_TEXT", (tVar2 == null || (cB2 = tVar2.b()) == null) ? null : cB2.b());
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar3 = this.j0;
                if (tVar3 != null && (cB = tVar3.b()) != null) {
                    strC = cB.c();
                }
                bundle.putString("ALWAYS_ACTIVE_TEXT_COLOR", strC);
            } catch (JSONException e) {
                OTLogger.c("OTPCDetail", "error in passing sdklist : " + e.getMessage());
            }
            n nVar2 = this.Z;
            if (nVar2 != null) {
                nVar2.setArguments(bundle);
            }
            n nVar3 = this.Z;
            if (nVar3 != null) {
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.b(requireActivity(), nVar3, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
            }
        }
    }

    public final void g() {
        View view = this.J;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.k$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ViewOnClickListenerC0103k.a(this.f$0, view3);
            }
        });
        View view3 = this.O;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.k$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ViewOnClickListenerC0103k.b(this.f$0, view4);
            }
        });
        View view4 = this.K;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            view4 = null;
        }
        view4.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.k$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                ViewOnClickListenerC0103k.c(this.f$0, view5);
            }
        });
        View view5 = this.L;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            view5 = null;
        }
        view5.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.k$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                ViewOnClickListenerC0103k.d(this.f$0, view6);
            }
        });
        View view6 = this.N;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
        } else {
            view2 = view6;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.k$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                ViewOnClickListenerC0103k.e(this.f$0, view7);
            }
        });
        i();
    }

    public final void h() {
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
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.l0;
        String str = (fVar == null || (uVar = fVar.k) == null) ? null : uVar.b0;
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
            textView31.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(textView31.getText().toString(), str));
        }
    }

    public final void i() {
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
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar = this.j0;
            if (tVar != null) {
                if (purposeLegitInterestLocal == 1) {
                    Context context = this.G;
                    if (context != null && this.g0 != null) {
                        SwitchCompat switchCompat2 = this.M;
                        if (switchCompat2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                            switchCompat2 = null;
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(context, switchCompat2, tVar.e, tVar.c);
                    }
                } else {
                    Context context2 = this.G;
                    if (context2 != null && this.g0 != null) {
                        SwitchCompat switchCompat3 = this.M;
                        if (switchCompat3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
                            switchCompat3 = null;
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(context2, switchCompat3, tVar.e, tVar.d);
                    }
                }
            }
            View view2 = this.M;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupLegIntToggle");
            } else {
                view = view2;
            }
            view.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.k$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewOnClickListenerC0103k.f(this.f$0, view3);
                }
            });
        }
    }

    public final void j() {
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

    public final void k() {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar = this.j0;
        View view = null;
        String str = (tVar == null || (c2 = tVar.n) == null) ? null : c2.e;
        String str2 = (tVar == null || (c = tVar.o) == null) ? null : c.e;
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

    public final void l() {
        try {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar = this.j0;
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
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cO = tVar.o();
                Intrinsics.checkNotNullExpressionValue(cO, "getSummaryTitleTextProperty(...)");
                a(textView, cO);
                TextView textView2 = this.g;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subGroupName");
                    textView2 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cM = tVar.m();
                Intrinsics.checkNotNullExpressionValue(cM, "getSubTitleTextProperty(...)");
                a(textView2, cM);
                TextView textView3 = this.e;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentText");
                    textView3 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cE = tVar.e();
                Intrinsics.checkNotNullExpressionValue(cE, "getConsentTitleTextProperty(...)");
                a(textView3, cE);
                TextView textView4 = this.d;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                    textView4 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cE2 = tVar.e();
                Intrinsics.checkNotNullExpressionValue(cE2, "getConsentTitleTextProperty(...)");
                a(textView4, cE2);
                TextView textView5 = this.f;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("legitIntText");
                    textView5 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cI = tVar.i();
                Intrinsics.checkNotNullExpressionValue(cI, "getLegitInterestTitleTextProperty(...)");
                a(textView5, cI);
                TextView textView6 = this.k;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentLegitIntText");
                    textView6 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cI2 = tVar.i();
                Intrinsics.checkNotNullExpressionValue(cI2, "getLegitInterestTitleTextProperty(...)");
                a(textView6, cI2);
                TextView textView7 = this.h;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                    textView7 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cN = tVar.n();
                Intrinsics.checkNotNullExpressionValue(cN, "getSummaryTitleDescriptionTextProperty(...)");
                a(textView7, cN);
                TextView textView8 = this.i;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupDesc");
                    textView8 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cN2 = tVar.n();
                Intrinsics.checkNotNullExpressionValue(cN2, "getSummaryTitleDescriptionTextProperty(...)");
                a(textView8, cN2);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB = tVar.b();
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
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB2 = tVar.p().b();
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
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB3 = tVar.k().b();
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
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB4 = tVar.f().b();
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
                f();
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarF = tVar.f();
                Intrinsics.checkNotNullExpressionValue(lVarF, "getFullLegalTextLinkProperty(...)");
                TextView textView28 = this.u;
                if (textView28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
                    textView28 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(textView28, lVarF.a());
                TextView textView29 = this.t;
                if (textView29 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                    textView29 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(textView29, lVarF.a());
                TextView textView30 = this.l;
                if (textView30 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    textView30 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(textView30, lVarF.a());
                TextView textView31 = this.p;
                if (textView31 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
                    textView31 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(textView31, lVarF.a());
                TextView textView32 = this.y;
                if (textView32 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                    textView32 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(textView32, lVarF.a());
                k();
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
                j();
                h();
            }
        } catch (Exception e) {
            OTLogger.c("OneTrust", "Error while applying Styles to PC Details view, err : " + e.getMessage());
        }
    }

    public final void m() {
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
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        Bundle bundleB;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == R$id.back_to_pc) {
            dismiss();
            com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d dVar = this.I;
            if (dVar != null) {
                dVar.a(4);
                return;
            }
            return;
        }
        if (!a.c(id)) {
            if (id == R$id.view_legal_text || a.a(id)) {
                return;
            }
            if (a.b(id)) {
                e();
                return;
            }
            if ((id != R$id.view_iab_illustration && id != R$id.illustration_link_parent) || (jSONObject = this.f0) == null || (fVar = this.l0) == null || (oTPublishersHeadlessSDK = this.H) == null) {
                return;
            }
            ViewOnClickListenerC0102j viewOnClickListenerC0102jA = ViewOnClickListenerC0102j.a.a(this.k0, jSONObject, fVar);
            viewOnClickListenerC0102jA.a(oTPublishersHeadlessSDK);
            if (viewOnClickListenerC0102jA.isAdded()) {
                return;
            }
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.b(requireActivity(), viewOnClickListenerC0102jA, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            return;
        }
        v vVar = this.Y;
        boolean z = true;
        if ((vVar == null || !vVar.isAdded()) && getActivity() != null) {
            try {
                JSONObject jSONObject2 = this.f0;
                if (jSONObject2 == null || jSONObject2.optBoolean("isIabPurpose")) {
                    z = false;
                } else {
                    JSONObject jSONObject3 = this.f0;
                    if (jSONObject3 == null) {
                        jSONObject3 = new JSONObject();
                    }
                    if (!a(jSONObject3)) {
                        z = false;
                    }
                }
                if (z) {
                    bundleB = com.onetrust.otpublishers.headless.Internal.Preferences.c.a(this.h0, this.f0);
                    Intrinsics.checkNotNull(bundleB);
                } else {
                    bundleB = b();
                }
                bundleB.putBoolean("generalVendors", z);
                v vVar2 = this.Y;
                if (vVar2 != null) {
                    vVar2.setArguments(bundleB);
                    vVar2.a(this);
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.b(activity, vVar2, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                    }
                }
                if (this.g0 != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(new com.onetrust.otpublishers.headless.Internal.Event.b(12), this.a0);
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
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(getActivity(), this.E);
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        if (bundle != null && this.a == null) {
            OTLogger.a("OTPCDetail", 6, "Fragment restored after process death without data — dismissing");
            this.q0 = true;
            dismissAllowingStateLoss();
        } else {
            setRetainInstance(true);
            Context applicationContext = requireContext().getApplicationContext();
            if (applicationContext != null && this.H == null) {
                this.H = new OTPublishersHeadlessSDK(applicationContext);
            }
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        if (this.q0) {
            dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.k$$ExternalSyntheticLambda5
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    ViewOnClickListenerC0103k.a(dialogInterface);
                }
            });
            return dialogOnCreateDialog;
        }
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.k$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ViewOnClickListenerC0103k.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:211:0x067f  */
    /* JADX WARN: Code duplicated, block: B:245:0x0705  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws JSONException {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        TextView textView = null;
        if (this.q0) {
            return null;
        }
        this.G = requireContext();
        v.a aVar = v.n;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.a0;
        OTConfiguration oTConfiguration = this.k0;
        aVar.getClass();
        v vVarA = v.a.a(aVar2, oTConfiguration);
        this.Y = vVarA;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
        if (oTPublishersHeadlessSDK != null) {
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            vVarA.g = oTPublishersHeadlessSDK;
            OTConfiguration oTConfiguration2 = this.k0;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
            Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)});
            n nVar = new n();
            nVar.setArguments(bundleBundleOf);
            nVar.d = oTConfiguration2;
            this.Z = nVar;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            nVar.c = oTPublishersHeadlessSDK;
        }
        this.g0 = new com.onetrust.otpublishers.headless.cmp.ui.helper.l();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("SUBGROUP_ARRAY");
            this.V = arguments.getInt("PARENT_POSITION");
            this.f0 = string != null ? new JSONObject(string) : null;
        }
        int iA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(requireContext(), this.k0);
        Context contextRequireContext = requireContext();
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D d = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D(contextRequireContext);
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        JSONObject jSONObject = this.a;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.l0;
        JSONObject jSONObject2 = this.f0;
        JSONObject jSONObjectA = d.a();
        JSONObject jSONObject3 = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_PURPOSE_DETAILS_THEME)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_PURPOSE_DETAILS_THEME);
        if (jSONObject3 != null) {
            tVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t();
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                tVar.a = jSONObject3.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) {
                tVar.b = jSONObject3.getString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                tVar.c = jSONObject3.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                tVar.d = jSONObject3.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                tVar.e = jSONObject3.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                tVar.f = jSONObject3.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_GROUP_SUMMARY)) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_GROUP_SUMMARY);
                if (jSONObject4.has(OTUXParamsKeys.OT_UX_TITLE)) {
                    JSONObject jSONObject5 = jSONObject4.getJSONObject(OTUXParamsKeys.OT_UX_TITLE);
                    tVar.k = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.e(jSONObject5);
                    tVar.l = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.e(jSONObject5);
                }
                if (jSONObject4.has("description")) {
                    tVar.m = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.e(jSONObject4.getJSONObject("description"));
                }
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_CONSENT_TITLE)) {
                tVar.n = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.e(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_CONSENT_TITLE));
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_LEGITIMATE_INTEREST_TITLE)) {
                tVar.o = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.e(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_LEGITIMATE_INTEREST_TITLE));
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_TOGGLE_ALWAYS_ACTIVE_STATUS)) {
                tVar.p = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.e(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_TOGGLE_ALWAYS_ACTIVE_STATUS));
            }
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject6 = jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    tVar.r = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.c(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST));
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_LINK_SDK_LIST)) {
                    tVar.q = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.c(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_LINK_SDK_LIST));
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_LINK_FULL_LEGAL_TEXT)) {
                    tVar.s = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.c(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_LINK_FULL_LEGAL_TEXT));
                }
            }
        } else {
            tVar = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVarA = new com.onetrust.otpublishers.headless.cmp.f(iA, contextRequireContext).a(jSONObject, jSONObject2, fVar, true);
        if (fVarA != null) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar2 = fVarA.l;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.s sVarB = d.b();
            if (tVar == null) {
                if (sVarB != null && !com.onetrust.otpublishers.headless.Internal.d.a(sVarB.b)) {
                    String str = sVarB.b;
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar = tVar2.r;
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c = lVar.a;
                    c.c = str;
                    lVar.a = c;
                    tVar2.r = lVar;
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar2 = tVar2.q;
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2 = lVar2.a;
                    lVar2.a = c2;
                    tVar2.q = lVar2;
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar3 = tVar2.s;
                    c2.c = str;
                    lVar3.a = c2;
                    tVar2.s = lVar3;
                }
                tVar = tVar2;
            } else {
                String str2 = tVar.a;
                String str3 = tVar2.a;
                if (com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
                    str2 = str3;
                }
                if (str2 != null && !com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
                    tVar.a = str2;
                }
                String str4 = tVar.f;
                String str5 = tVar2.t.a;
                if (com.onetrust.otpublishers.headless.Internal.d.a(str4)) {
                    str4 = str5;
                }
                if (str4 != null && !com.onetrust.otpublishers.headless.Internal.d.a(str4)) {
                    tVar.f = str4;
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVar = tVar2.t;
                    jVar.a = str4;
                    tVar.t = jVar;
                }
                String str6 = tVar.c;
                String str7 = tVar2.c;
                if (com.onetrust.otpublishers.headless.Internal.d.a(str6)) {
                    str6 = str7;
                }
                if (str6 != null && !com.onetrust.otpublishers.headless.Internal.d.a(str6)) {
                    tVar.c = str6;
                }
                String str8 = tVar.d;
                String str9 = tVar2.d;
                if (com.onetrust.otpublishers.headless.Internal.d.a(str8)) {
                    str8 = str9;
                }
                if (str8 != null && !com.onetrust.otpublishers.headless.Internal.d.a(str8)) {
                    tVar.d = str8;
                }
                tVar.k = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.c(tVar.k, tVar2.k);
                tVar.l = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.c(tVar.l, tVar2.l);
                tVar.m = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.c(tVar.m, tVar2.m);
                tVar.n = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.c(tVar.n, tVar2.n);
                tVar.o = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.c(tVar.o, tVar2.o);
                tVar.p = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.c(tVar.p, tVar2.p);
                if (com.onetrust.otpublishers.headless.cmp.h.a && !com.onetrust.otpublishers.headless.Internal.d.a(tVar2.p.e)) {
                    tVar.p.e = tVar2.p.e;
                }
                tVar.r = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.a(tVar.r, tVar2.r, sVarB);
                tVar.q = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.a(tVar.q, tVar2.q, sVarB);
                tVar.s = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.a(tVar.s, tVar2.s, sVarB);
            }
            fVar.l = tVar;
        }
        this.l0 = fVar;
        if (fVar != null) {
            this.j0 = fVar.l;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar = fVar.n;
            if (gVar != null) {
                this.p0 = gVar;
                this.b0 = gVar.c;
                this.n0 = gVar.k;
                this.o0 = gVar.h;
            }
            this.m0 = String.valueOf(fVar.g);
            View viewA = this.g0 != null ? com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(requireContext(), layoutInflater, viewGroup, R$layout.ot_preference_center_details_fragment) : null;
            if (viewA != null) {
                View viewFindViewById = viewA.findViewById(R$id.main_sub_layout);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.R = (RelativeLayout) viewFindViewById;
                View viewFindViewById2 = viewA.findViewById(R$id.parent_group_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.c = (TextView) viewFindViewById2;
                View viewFindViewById3 = viewA.findViewById(R$id.parent_group_desc);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.h = (TextView) viewFindViewById3;
                View viewFindViewById4 = viewA.findViewById(R$id.sub_group_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                this.g = (TextView) viewFindViewById4;
                View viewFindViewById5 = viewA.findViewById(R$id.sub_group_desc);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                this.i = (TextView) viewFindViewById5;
                View viewFindViewById6 = viewA.findViewById(R$id.group_layout);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                this.U = (FrameLayout) viewFindViewById6;
                View viewFindViewById7 = viewA.findViewById(R$id.pc_details_main_layout);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
                this.Q = (RelativeLayout) viewFindViewById7;
                View viewFindViewById8 = viewA.findViewById(R$id.tv_consent);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
                this.e = (TextView) viewFindViewById8;
                View viewFindViewById9 = viewA.findViewById(R$id.tv_legit_Int);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
                this.f = (TextView) viewFindViewById9;
                SwitchCompat switchCompatFindViewById = viewA.findViewById(R$id.parent_group_consent_toggle);
                Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
                this.J = switchCompatFindViewById;
                SwitchCompat switchCompatFindViewById2 = viewA.findViewById(R$id.consent_toggle);
                Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById2, "findViewById(...)");
                this.L = switchCompatFindViewById2;
                SwitchCompat switchCompatFindViewById3 = viewA.findViewById(R$id.legitInt_toggle);
                Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById3, "findViewById(...)");
                this.M = switchCompatFindViewById3;
                View viewFindViewById10 = viewA.findViewById(R$id.back_to_pc);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
                this.W = (ImageView) viewFindViewById10;
                View viewFindViewById11 = viewA.findViewById(R$id.vendors_list_link);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
                this.j = (TextView) viewFindViewById11;
                View viewFindViewById12 = viewA.findViewById(R$id.view_legal_text);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
                this.l = (TextView) viewFindViewById12;
                View viewFindViewById13 = viewA.findViewById(R$id.parent_tv_consent);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
                this.d = (TextView) viewFindViewById13;
                View viewFindViewById14 = viewA.findViewById(R$id.parent_tv_legit_Int);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
                this.k = (TextView) viewFindViewById14;
                SwitchCompat switchCompatFindViewById4 = viewA.findViewById(R$id.parent_group_li_toggle);
                Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById4, "findViewById(...)");
                this.K = switchCompatFindViewById4;
                SwitchCompat switchCompatFindViewById5 = viewA.findViewById(R$id.consent_toggle_non_iab);
                Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById5, "findViewById(...)");
                this.N = switchCompatFindViewById5;
                SwitchCompat switchCompatFindViewById6 = viewA.findViewById(R$id.parent_consent_toggle_non_iab);
                Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById6, "findViewById(...)");
                this.O = switchCompatFindViewById6;
                RecyclerView recyclerViewFindViewById = viewA.findViewById(R$id.rv_pc_details);
                Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
                this.P = recyclerViewFindViewById;
                View viewFindViewById15 = viewA.findViewById(R$id.alwaysActiveText);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
                this.n = (TextView) viewFindViewById15;
                View viewFindViewById16 = viewA.findViewById(R$id.alwaysActiveTextChild);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
                this.m = (TextView) viewFindViewById16;
                View viewFindViewById17 = viewA.findViewById(R$id.alwaysActiveText_non_iab);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
                this.B = (TextView) viewFindViewById17;
                View viewFindViewById18 = viewA.findViewById(R$id.vendors_list_link_below);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
                this.o = (TextView) viewFindViewById18;
                View viewFindViewById19 = viewA.findViewById(R$id.view_legal_text_below);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
                this.p = (TextView) viewFindViewById19;
                View viewFindViewById20 = viewA.findViewById(R$id.vendors_list_link_parent);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
                this.s = (TextView) viewFindViewById20;
                View viewFindViewById21 = viewA.findViewById(R$id.view_legal_text_parent);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
                this.t = (TextView) viewFindViewById21;
                View viewFindViewById22 = viewA.findViewById(R$id.view_legal_text_parent_below);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
                this.u = (TextView) viewFindViewById22;
                View viewFindViewById23 = viewA.findViewById(R$id.sdk_list_link);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
                this.v = (TextView) viewFindViewById23;
                View viewFindViewById24 = viewA.findViewById(R$id.sdk_list_link_child);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
                this.w = (TextView) viewFindViewById24;
                View viewFindViewById25 = viewA.findViewById(R$id.sdk_list_link_parent_below_combined);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
                this.z = (TextView) viewFindViewById25;
                View viewFindViewById26 = viewA.findViewById(R$id.sdk_list_link_child_below);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
                this.A = (TextView) viewFindViewById26;
                View viewFindViewById27 = viewA.findViewById(R$id.vendors_list_link_parent_below_combined);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
                this.x = (TextView) viewFindViewById27;
                View viewFindViewById28 = viewA.findViewById(R$id.view_legal_text_parent_below_combined);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
                this.y = (TextView) viewFindViewById28;
                View viewFindViewById29 = viewA.findViewById(R$id.parent_alwaysActiveText_non_iab);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById29, "findViewById(...)");
                this.C = (TextView) viewFindViewById29;
                View viewFindViewById30 = viewA.findViewById(R$id.view_powered_by_logo);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById30, "findViewById(...)");
                this.X = (TextView) viewFindViewById30;
                View viewFindViewById31 = viewA.findViewById(R$id.view_iab_illustration);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById31, "findViewById(...)");
                this.q = (TextView) viewFindViewById31;
                View viewFindViewById32 = viewA.findViewById(R$id.illustration_link_parent);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById32, "findViewById(...)");
                this.r = (TextView) viewFindViewById32;
                NestedScrollView nestedScrollViewFindViewById = viewA.findViewById(R$id.ot_pc_detail_scroll_view);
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
                com.onetrust.otpublishers.headless.cmp.ui.a.a("OTPCDetail", fVar.a, viewA);
                c();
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
                            layoutParams2.addRule(3, R$id.alwaysActiveTextChild);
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
                                layoutParams2.addRule(3, R$id.tv_consent);
                            } else {
                                layoutParams2.addRule(3, R$id.alwaysActiveTextChild);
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
                            layoutParams4.addRule(3, R$id.alwaysActiveText);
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
                                layoutParams4.addRule(3, R$id.parent_tv_consent);
                            } else {
                                layoutParams4.addRule(3, R$id.alwaysActiveText);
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
        }
        return null;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        this.a0 = null;
        this.I = null;
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar = this.p0;
        if (gVar == null || this.l0 == null) {
            OTLogger.a("OTPCDetail", 6, "Required data not initialized — dismissing fragment");
            dismissAllowingStateLoss();
            return;
        }
        String str = gVar.h;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
        boolean z = false;
        boolean z2 = oTPublishersHeadlessSDK != null && oTPublishersHeadlessSDK.getPurposeConsentLocal(str) == 1;
        SwitchCompat switchCompat = null;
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
            a(switchCompat3, z2);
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
            a(switchCompat, z2);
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
        a(switchCompat8, z2);
        SwitchCompat switchCompat9 = this.K;
        if (switchCompat9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            switchCompat9 = null;
        }
        a(switchCompat9, z);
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
        a(switchCompat11, z2);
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
        a(switchCompat, z);
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.k$a */
    public static final class a {
        public static ViewOnClickListenerC0103k a(com.onetrust.otpublishers.headless.Internal.Event.a aVar, OTConfiguration oTConfiguration, com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar) {
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(fVar, "pcDataConfig");
            ViewOnClickListenerC0103k viewOnClickListenerC0103k = new ViewOnClickListenerC0103k();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
            viewOnClickListenerC0103k.setArguments(bundle);
            viewOnClickListenerC0103k.a0 = aVar;
            viewOnClickListenerC0103k.k0 = oTConfiguration;
            viewOnClickListenerC0103k.l0 = fVar;
            return viewOnClickListenerC0103k;
        }

        public static final boolean b(int i) {
            int i2 = ViewOnClickListenerC0103k.$r8$clinit;
            return i == R$id.sdk_list_link || i == R$id.sdk_list_link_child || i == R$id.sdk_list_link_child_below || i == R$id.sdk_list_link_parent_below_combined;
        }

        public static final boolean c(int i) {
            int i2 = ViewOnClickListenerC0103k.$r8$clinit;
            return i == R$id.vendors_list_link || i == R$id.vendors_list_link_below || i == R$id.vendors_list_link_parent || i == R$id.vendors_list_link_parent_below_combined;
        }

        public static final boolean a(int i) {
            int i2 = ViewOnClickListenerC0103k.$r8$clinit;
            return i == R$id.view_legal_text_below || i == R$id.view_legal_text_parent || i == R$id.view_legal_text_parent_below_combined || i == R$id.view_legal_text_parent_below;
        }

        public static final void a(ArrayList arrayList, JSONObject jSONObject) throws JSONException {
            int i = ViewOnClickListenerC0103k.$r8$clinit;
            if (!jSONObject.optBoolean("ShowSubgroup", false) || jSONObject.getJSONArray("firstPartyCookies").length() > 0) {
                String string = jSONObject.getString("groupId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(string);
            }
        }
    }

    public final void f() {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.l0;
        TextView textView = null;
        String str = (fVar == null || (uVar = fVar.k) == null) ? null : uVar.w;
        if (str == null || str.length() == 0) {
            return;
        }
        TextView textView2 = this.q;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabIllustration");
            textView2 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView2, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(str));
        TextView textView3 = this.r;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("illustrationLinkParent");
            textView3 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView3, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(str));
        TextView textView4 = this.z;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParentBelow");
            textView4 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView4, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(str));
        TextView textView5 = this.A;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListBelow");
            textView5 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView5, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(str));
        TextView textView6 = this.v;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKListParent");
            textView6 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView6, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(str));
        TextView textView7 = this.w;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showSDKList");
            textView7 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView7, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(str));
        TextView textView8 = this.x;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParentBottomCombined");
            textView8 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView8, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(str));
        TextView textView9 = this.s;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListParent");
            textView9 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView9, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(str));
        TextView textView10 = this.o;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorListBottom");
            textView10 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView10, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(str));
        TextView textView11 = this.j;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
        } else {
            textView = textView11;
        }
        ViewCompat.setAccessibilityDelegate(textView, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(str));
    }

    public static final void d(ViewOnClickListenerC0103k viewOnClickListenerC0103k, View view) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0103k, "this$0");
        String str = viewOnClickListenerC0103k.o0;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
            str = null;
        }
        CompoundButton compoundButton = viewOnClickListenerC0103k.L;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            compoundButton = null;
        }
        boolean zIsChecked = compoundButton.isChecked();
        SwitchCompat switchCompat = viewOnClickListenerC0103k.L;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            switchCompat = null;
        }
        viewOnClickListenerC0103k.a(str, zIsChecked, switchCompat);
        CompoundButton compoundButton2 = viewOnClickListenerC0103k.L;
        if (compoundButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
            compoundButton2 = null;
        }
        boolean zIsChecked2 = compoundButton2.isChecked();
        String str3 = viewOnClickListenerC0103k.o0;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
        } else {
            str2 = str3;
        }
        viewOnClickListenerC0103k.a(str2, zIsChecked2);
    }

    public static final void b(ViewOnClickListenerC0103k viewOnClickListenerC0103k, View view) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0103k, "this$0");
        try {
            String str = viewOnClickListenerC0103k.o0;
            SwitchCompat switchCompat = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str = null;
            }
            CompoundButton compoundButton = viewOnClickListenerC0103k.O;
            if (compoundButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                compoundButton = null;
            }
            boolean zIsChecked = compoundButton.isChecked();
            SwitchCompat switchCompat2 = viewOnClickListenerC0103k.O;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                switchCompat2 = null;
            }
            viewOnClickListenerC0103k.a(str, zIsChecked, switchCompat2);
            String str2 = viewOnClickListenerC0103k.o0;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str2 = null;
            }
            CompoundButton compoundButton2 = viewOnClickListenerC0103k.O;
            if (compoundButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                compoundButton2 = null;
            }
            JSONObject jSONObject = viewOnClickListenerC0103k.f0;
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("firstPartyCookies")) != null && jSONArrayOptJSONArray.length() > 0) {
                viewOnClickListenerC0103k.a(str2, compoundButton2.isChecked());
            }
            SwitchCompat switchCompat3 = viewOnClickListenerC0103k.O;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
            } else {
                switchCompat = switchCompat3;
            }
            viewOnClickListenerC0103k.b(switchCompat, false);
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "Error in setting subgroup consent parent for parentGroupConsentToggleNonIab " + e.getMessage());
        }
    }

    public static final void a(DialogInterface dialogInterface) {
        dialogInterface.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.app.Dialog, com.google.android.material.bottomsheet.BottomSheetDialog] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public static final void a(final ViewOnClickListenerC0103k viewOnClickListenerC0103k, DialogInterface dialogInterface) {
        String strOptString;
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0103k, "this$0");
        ?? r3 = dialogInterface instanceof BottomSheetDialog ? (BottomSheetDialog) dialogInterface : 0;
        viewOnClickListenerC0103k.E = r3;
        if (r3 != 0) {
            if (viewOnClickListenerC0103k.g0 != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(viewOnClickListenerC0103k.getActivity(), (BottomSheetDialog) r3);
            }
            r3.setCancelable(false);
            JSONObject jSONObject = viewOnClickListenerC0103k.f0;
            if (jSONObject != null && (strOptString = jSONObject.optString("groupName")) != null) {
                Intrinsics.checkNotNull(strOptString);
                r3.setTitle(strOptString);
            }
            r3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.k$$ExternalSyntheticLambda8
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return ViewOnClickListenerC0103k.a(this.f$0, dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    public static final boolean a(ViewOnClickListenerC0103k viewOnClickListenerC0103k, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0103k, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (keyEvent.getAction() != 1 || i != 4) {
            return false;
        }
        viewOnClickListenerC0103k.dismiss();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d dVar = viewOnClickListenerC0103k.I;
        if (dVar == null) {
            return false;
        }
        dVar.a(4);
        return false;
    }

    public final void b(SwitchCompat switchCompat, boolean z) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar = this.p0;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            gVar = null;
        }
        if (gVar.e) {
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

    public final void a(JSONObject jSONObject, TextView textView, TextView textView2, String str) {
        Intrinsics.checkNotNullParameter(jSONObject, "groupData");
        Intrinsics.checkNotNullParameter(textView, "linkViewBottom");
        Intrinsics.checkNotNullParameter(textView2, "linkViewTop");
        Intrinsics.checkNotNullParameter(str, "linkPosition");
        if (jSONObject.getBoolean("isIabPurpose")) {
            return;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar = this.p0;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar2 = null;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            gVar = null;
        }
        String str2 = gVar.n;
        if (str2 == null || str2.length() == 0 || !a(jSONObject)) {
            return;
        }
        if (StringsKt.equals("top", str, true)) {
            textView2.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar3 = this.p0;
            if (gVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            } else {
                gVar2 = gVar3;
            }
            textView2.setText(gVar2.n);
            return;
        }
        textView.setVisibility(0);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar4 = this.p0;
        if (gVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
        } else {
            gVar2 = gVar4;
        }
        textView.setText(gVar2.n);
    }

    public final void a(TextView textView) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.l0;
        if (fVar != null && fVar.b) {
            textView.setVisibility(8);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar = this.p0;
            TextView textView2 = null;
            if (gVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                gVar = null;
            }
            if (gVar.l) {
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

    public static final void a(ViewOnClickListenerC0103k viewOnClickListenerC0103k, View view) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0103k, "this$0");
        try {
            String str = viewOnClickListenerC0103k.o0;
            SwitchCompat switchCompat = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str = null;
            }
            CompoundButton compoundButton = viewOnClickListenerC0103k.J;
            if (compoundButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                compoundButton = null;
            }
            boolean zIsChecked = compoundButton.isChecked();
            SwitchCompat switchCompat2 = viewOnClickListenerC0103k.J;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                switchCompat2 = null;
            }
            viewOnClickListenerC0103k.a(str, zIsChecked, switchCompat2);
            String str2 = viewOnClickListenerC0103k.o0;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str2 = null;
            }
            CompoundButton compoundButton2 = viewOnClickListenerC0103k.J;
            if (compoundButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                compoundButton2 = null;
            }
            JSONObject jSONObject = viewOnClickListenerC0103k.f0;
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("firstPartyCookies")) != null && jSONArrayOptJSONArray.length() > 0) {
                viewOnClickListenerC0103k.a(str2, compoundButton2.isChecked());
            }
            SwitchCompat switchCompat3 = viewOnClickListenerC0103k.J;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
            } else {
                switchCompat = switchCompat3;
            }
            viewOnClickListenerC0103k.b(switchCompat, false);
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
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, this.a0);
        }
        Intrinsics.checkNotNull(switchCompat);
        a(switchCompat, z);
    }

    public static final void e(ViewOnClickListenerC0103k viewOnClickListenerC0103k, View view) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0103k, "this$0");
        String str = viewOnClickListenerC0103k.o0;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
            str = null;
        }
        CompoundButton compoundButton = viewOnClickListenerC0103k.N;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            compoundButton = null;
        }
        boolean zIsChecked = compoundButton.isChecked();
        SwitchCompat switchCompat = viewOnClickListenerC0103k.N;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            switchCompat = null;
        }
        viewOnClickListenerC0103k.a(str, zIsChecked, switchCompat);
        CompoundButton compoundButton2 = viewOnClickListenerC0103k.N;
        if (compoundButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
            compoundButton2 = null;
        }
        boolean zIsChecked2 = compoundButton2.isChecked();
        String str3 = viewOnClickListenerC0103k.o0;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
        } else {
            str2 = str3;
        }
        viewOnClickListenerC0103k.a(str2, zIsChecked2);
    }

    public final void a(SwitchCompat switchCompat, boolean z) {
        if (z) {
            if (this.g0 != null) {
                Context contextRequireContext = requireContext();
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar = this.j0;
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext, switchCompat, tVar != null ? tVar.e : null, tVar != null ? tVar.c : null);
                return;
            }
            return;
        }
        if (this.g0 != null) {
            Context contextRequireContext2 = requireContext();
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar2 = this.j0;
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext2, switchCompat, tVar2 != null ? tVar2.e : null, tVar2 != null ? tVar2.d : null);
        }
    }

    public final void a(String str, boolean z) {
        JSONArray jSONArrayB = new com.onetrust.otpublishers.headless.Internal.Helper.l(requireContext()).b(str);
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

    /* JADX WARN: Code duplicated, block: B:259:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:260:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:262:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:264:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:266:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:269:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:271:0x0402  */
    /* JADX WARN: Code duplicated, block: B:273:0x0406  */
    /* JADX WARN: Code duplicated, block: B:276:0x0413  */
    /* JADX WARN: Code duplicated, block: B:280:0x041f  */
    /* JADX WARN: Code duplicated, block: B:283:0x042a  */
    /* JADX WARN: Code duplicated, block: B:286:0x0435  */
    /* JADX WARN: Code duplicated, block: B:289:0x0440  */
    public final void a() throws JSONException {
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
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        JSONObject jSONObject;
        View view5 = this.P;
        TextView textView8 = null;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGroupRv");
            view5 = null;
        }
        view5.setVisibility(0);
        FrameLayout frameLayout = this.U;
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
        if (!com.onetrust.otpublishers.headless.Internal.d.a(this.S)) {
            textView10.setVisibility(0);
        } else {
            textView10.setVisibility(8);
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
        RelativeLayout relativeLayout3 = this.R;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("singleItemLayout");
            relativeLayout3 = null;
        }
        relativeLayout3.setPadding(0, 0, 0, 60);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar = this.p0;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            gVar = null;
        }
        if (gVar.f) {
            String str = this.T;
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
                    RelativeLayout relativeLayout4 = this.Q;
                    if (relativeLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                        relativeLayout4 = null;
                    }
                    relativeLayout4.setPadding(0, 0, 0, 80);
                } else if (Intrinsics.areEqual(this.T, "top")) {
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
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar2 = this.p0;
            if (gVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                gVar2 = null;
            }
            if (gVar2.e) {
                JSONObject jSONObject2 = this.f0;
                jSONArray = jSONObject2 != null ? jSONObject2.getJSONArray("children") : null;
                if (jSONArray == null) {
                    jSONArray = new JSONArray();
                }
            }
            int length = jSONArray.length();
            int i2 = 0;
            while (i2 < length) {
                String string = jSONArray.getJSONObject(i2).getString(AnalyticsAttribute.TYPE_ATTRIBUTE);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                JSONArray jSONArray2 = jSONArray;
                if (StringsKt.contains$default(string, "IAB", false, 2, textView8)) {
                    if (Intrinsics.areEqual(this.T, "bottom")) {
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
                        if (StringsKt.equals(this.i0, "user_friendly", true)) {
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
                        } else if (StringsKt.equals(this.i0, "legal", true)) {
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
                        View view8 = this.Q;
                        if (view8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                            view8 = textView8;
                        }
                        view8.setPadding(0, 0, 0, 80);
                    } else if (Intrinsics.areEqual(this.T, "top")) {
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
                        if (StringsKt.equals(this.i0, "user_friendly", true)) {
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
                        } else if (StringsKt.equals(this.i0, "legal", true)) {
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
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar2 = this.l0;
        if (fVar2 != null && fVar2.b) {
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
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar3 = this.p0;
        if (gVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            gVar3 = null;
        }
        if (gVar3.a) {
            View view9 = this.P;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGroupRv");
                view9 = null;
            }
            view9.setPadding(0, 60, 0, 100);
        }
        if (this.g0 != null) {
            Context contextRequireContext = requireContext();
            TextView textView35 = this.h;
            if (textView35 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                textView35 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(contextRequireContext, textView35, this.S);
        }
        if (StringsKt.equals(this.i0, "legal", true)) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar4 = this.p0;
            if (gVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeData");
                gVar4 = null;
            }
            if (!Intrinsics.areEqual(gVar4.k, "COOKIE")) {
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
                TextView textView40 = this.y;
                if (textView40 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottomCombined");
                    textView40 = null;
                }
                textView40.setVisibility(8);
                a(this.S);
            } else {
                TextView textView41 = this.p;
                if (textView41 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextBottom");
                    textView41 = null;
                }
                textView41.setVisibility(8);
                TextView textView42 = this.t;
                if (textView42 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParent");
                    textView42 = null;
                }
                textView42.setVisibility(8);
                TextView textView43 = this.l;
                if (textView43 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalText");
                    textView43 = null;
                }
                textView43.setVisibility(8);
                TextView textView44 = this.u;
                if (textView44 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showLegalTextParentBottom");
                    textView44 = null;
                }
                textView44.setVisibility(8);
                a(this.S);
            }
        }
        Context context = this.G;
        if (context == null || (fVar = this.l0) == null || (oTPublishersHeadlessSDK = this.H) == null || (jSONObject = this.f0) == null) {
            i = 2;
        } else {
            i = 2;
            this.F = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.c(this, context, this.V, this.k0, fVar, oTPublishersHeadlessSDK, jSONObject);
        }
        RecyclerView recyclerView = this.P;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGroupRv");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.F);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar5 = this.p0;
        if (gVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            gVar5 = null;
        }
        this.c0 = gVar5.c;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar6 = this.p0;
        if (gVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeData");
            gVar6 = null;
        }
        this.d0 = gVar6.d;
        JSONObject jSONObject3 = this.f0;
        if (jSONObject3 == null || jSONObject3.optInt("consentToggleStatus") != i) {
            String str2 = this.n0;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupType");
                str2 = null;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.c(str2)) {
                String str3 = this.n0;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupType");
                    str3 = null;
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.b(str3)) {
                    TextView textView45 = this.c;
                    if (textView45 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupName");
                        textView45 = null;
                    }
                    textView45.setPadding(0, 0, 0, 25);
                    if (this.c0) {
                        String str4 = this.n0;
                        if (str4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupType");
                            str4 = null;
                        }
                        if (!Intrinsics.areEqual(str4, "IAB2_PURPOSE")) {
                            String str5 = this.n0;
                            if (str5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupType");
                                str5 = null;
                            }
                            if (Intrinsics.areEqual(str5, "IAB2V2_PURPOSE")) {
                                if (this.b0) {
                                    if (this.b) {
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
                        } else if (this.b0) {
                            if (this.b) {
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
                    if (this.d0) {
                        if (this.b) {
                            View view10 = this.L;
                            if (view10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                                view10 = null;
                            }
                            view10.setVisibility(0);
                            TextView textView46 = this.e;
                            if (textView46 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("consentText");
                                textView46 = null;
                            }
                            textView46.setVisibility(0);
                            RelativeLayout relativeLayout5 = this.Q;
                            if (relativeLayout5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                                relativeLayout5 = null;
                            }
                            relativeLayout5.setPadding(0, 0, 0, 100);
                            return;
                        }
                        View view11 = this.L;
                        if (view11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                            view11 = null;
                        }
                        view11.setVisibility(8);
                        TextView textView47 = this.e;
                        if (textView47 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("consentText");
                            textView47 = null;
                        }
                        textView47.setVisibility(8);
                        View view12 = this.J;
                        if (view12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                            view12 = null;
                        }
                        view12.setVisibility(8);
                        TextView textView48 = this.d;
                        if (textView48 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                            textView48 = null;
                        }
                        textView48.setVisibility(8);
                        View view13 = this.N;
                        if (view13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggleNonIab");
                            view13 = null;
                        }
                        view13.setVisibility(0);
                        View view14 = this.O;
                        if (view14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggleNonIab");
                            view14 = null;
                        }
                        view14.setVisibility(0);
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(this.S)) {
                            TextView textView49 = this.h;
                            if (textView49 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                                textView49 = null;
                            }
                            textView49.setVisibility(0);
                            RelativeLayout relativeLayout6 = this.Q;
                            if (relativeLayout6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                                relativeLayout2 = null;
                            } else {
                                relativeLayout2 = relativeLayout6;
                            }
                            relativeLayout2.setPadding(0, 0, 0, 80);
                            return;
                        }
                        TextView textView50 = this.h;
                        if (textView50 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                            textView50 = null;
                        }
                        textView50.setVisibility(8);
                        RelativeLayout relativeLayout7 = this.Q;
                        if (relativeLayout7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
                            relativeLayout = null;
                        } else {
                            relativeLayout = relativeLayout7;
                        }
                        relativeLayout.setPadding(0, 0, 0, 0);
                        return;
                    }
                    View view15 = this.L;
                    if (view15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupConsentToggle");
                        view15 = null;
                    }
                    view15.setVisibility(8);
                    TextView textView51 = this.e;
                    if (textView51 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentText");
                        textView51 = null;
                    }
                    textView51.setVisibility(8);
                    View view16 = this.J;
                    if (view16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentGroupConsentToggle");
                        view16 = null;
                    }
                    view16.setVisibility(8);
                    TextView textView52 = this.d;
                    if (textView52 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parentConsentText");
                        textView3 = null;
                    } else {
                        textView3 = textView52;
                    }
                    textView3.setVisibility(8);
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
    public static final void c(ViewOnClickListenerC0103k viewOnClickListenerC0103k, View view) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0103k, "this$0");
        try {
            String str = viewOnClickListenerC0103k.o0;
            SwitchCompat switchCompat = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupId");
                str = null;
            }
            CompoundButton compoundButton = viewOnClickListenerC0103k.K;
            if (compoundButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                compoundButton = null;
            }
            boolean zIsChecked = compoundButton.isChecked();
            SwitchCompat switchCompat2 = viewOnClickListenerC0103k.K;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
                switchCompat2 = null;
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = viewOnClickListenerC0103k.H;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.updatePurposeLegitInterest(str, zIsChecked);
            }
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
            bVar.b = str;
            bVar.c = zIsChecked ? 1 : 0;
            if (viewOnClickListenerC0103k.g0 != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, viewOnClickListenerC0103k.a0);
            }
            Intrinsics.checkNotNull(switchCompat2);
            viewOnClickListenerC0103k.a(switchCompat2, zIsChecked);
            SwitchCompat switchCompat3 = viewOnClickListenerC0103k.K;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentGroupLegitIntToggle");
            } else {
                switchCompat = switchCompat3;
            }
            viewOnClickListenerC0103k.b(switchCompat, true);
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "Error in setting subgroup consent parent for parentGroupLegitIntToggle " + e.getMessage());
        }
    }

    public final void a(String str) {
        TextView textView = null;
        if (str != null && !com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            if (this.g0 != null) {
                Context contextRequireContext = requireContext();
                TextView textView2 = this.h;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentGroupDesc");
                    textView2 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(contextRequireContext, textView2, str);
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
            v.a aVar = v.n;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.a0;
            OTConfiguration oTConfiguration = this.k0;
            aVar.getClass();
            v vVarA = v.a.a(aVar2, oTConfiguration);
            this.Y = vVarA;
            Intrinsics.checkNotNull(vVarA);
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.H;
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            vVarA.g = oTPublishersHeadlessSDK;
        }
    }

    public static boolean a(JSONObject jSONObject) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(jSONObject, "groupJSON");
        boolean zA = com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray("generalVendorsIds"));
        if (!jSONObject.has("children") && !zA) {
            return true;
        }
        if (!jSONObject.has("children") || jSONObject.getBoolean("isIabPurpose")) {
            z = false;
        } else {
            JSONArray jSONArray = jSONObject.getJSONArray("children");
            int length = jSONArray.length();
            z = false;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2.getBoolean("isIabPurpose")) {
                    return false;
                }
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.optJSONArray("generalVendorsIds"))) {
                    z = true;
                }
            }
        }
        return !zA || z;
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
}

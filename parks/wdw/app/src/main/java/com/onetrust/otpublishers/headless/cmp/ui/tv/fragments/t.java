package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00032\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/t;", "Lcom/google/android/material/bottomsheet/b;", "Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/k2$a;", "", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPTVParentContainerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVParentContainerFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVParentContainerFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,549:1\n1#2:550\n*E\n"})
public final class t extends com.google.android.material.bottomsheet.b implements k2.a {
    public static final /* synthetic */ int m = 0;

    @Nullable
    public BottomSheetBehavior<View> a;

    @Nullable
    public FrameLayout b;

    @Nullable
    public com.google.android.material.bottomsheet.a c;

    @Nullable
    public androidx.fragment.app.r d;

    @Nullable
    public OTPublishersHeadlessSDK e;

    @Nullable
    public com.onetrust.otpublishers.headless.Internal.Event.a f;
    public int g;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.Helper.m h;
    public int i;

    @Nullable
    public i1 j;

    @Nullable
    public k2 k;

    @Nullable
    public OTConfiguration l;

    @SourceDebugExtension({"SMAP\nOTCMPTVParentContainerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVParentContainerFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVParentContainerFragment$fetchPCDataIfRequired$callback$1\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,549:1\n39#2,12:550\n*S KotlinDebug\n*F\n+ 1 OTCMPTVParentContainerFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVParentContainerFragment$fetchPCDataIfRequired$callback$1\n*L\n482#1:550,12\n*E\n"})
    public static final class a implements OTCallback {
        public final /* synthetic */ boolean b;

        public a(boolean z) {
            this.b = z;
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onFailure(@NotNull OTResponse oTResponse) {
            Intrinsics.checkNotNullParameter(oTResponse, "e");
            i1 i1Var = t.this.j;
            if (i1Var != null) {
                i1Var.y0();
            }
            OTLogger.g("OTCMP", "Failed to fetch PC Data : " + oTResponse);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x005c  */
        /* JADX WARN: Code duplicated, block: B:14:0x0060  */
        /* JADX WARN: Code duplicated, block: B:15:0x0066  */
        /* JADX WARN: Code duplicated, block: B:18:0x0077  */
        /* JADX WARN: Code duplicated, block: B:19:0x0083  */
        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onSuccess(@NotNull OTResponse oTResponse) {
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
            boolean z;
            Intrinsics.checkNotNullParameter(oTResponse, "otSuccessResponse");
            androidx.fragment.app.r rVar = t.this.d;
            if (rVar != null) {
                SharedPreferences sharedPreferences = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z2) {
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string);
                        z = true;
                        aVar = aVar2;
                        hVar = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z = true;
                            aVar = null;
                        } else {
                            aVar = null;
                            hVar = null;
                            z = false;
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                        aVar = null;
                    } else {
                        aVar = null;
                        hVar = null;
                        z = false;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                Intrinsics.checkNotNullExpressionValue(editorEdit, "editor");
                editorEdit.putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false);
                editorEdit.apply();
            }
            i1 i1Var = t.this.j;
            if (i1Var != null) {
                i1Var.y0();
            }
            if (!this.b) {
                t.this.p0(null, false, false);
                return;
            }
            t tVar = t.this;
            tVar.getClass();
            OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(5);
            bVar.f = oTUIDisplayReason;
            if (tVar.h != null) {
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, tVar.f);
            }
            tVar.a();
            tVar.s0(1);
        }
    }

    public static final void m0(t tVar, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(tVar, "this$0");
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        tVar.c = aVar;
        tVar.k0(aVar);
        com.google.android.material.bottomsheet.a aVar2 = tVar.c;
        Intrinsics.checkNotNull(aVar2);
        FrameLayout frameLayout = (FrameLayout) aVar2.findViewById(qa0.g.design_bottom_sheet);
        tVar.b = frameLayout;
        if (frameLayout != null) {
            Intrinsics.checkNotNull(frameLayout);
            tVar.a = BottomSheetBehavior.from(frameLayout);
        }
        com.google.android.material.bottomsheet.a aVar3 = tVar.c;
        Intrinsics.checkNotNull(aVar3);
        aVar3.setCancelable(false);
        com.google.android.material.bottomsheet.a aVar4 = tVar.c;
        Intrinsics.checkNotNull(aVar4);
        aVar4.setCanceledOnTouchOutside(false);
        BottomSheetBehavior<View> bottomSheetBehavior = tVar.a;
        Intrinsics.checkNotNull(bottomSheetBehavior);
        bottomSheetBehavior.setSkipCollapsed(true);
        BottomSheetBehavior<View> bottomSheetBehavior2 = tVar.a;
        Intrinsics.checkNotNull(bottomSheetBehavior2);
        bottomSheetBehavior2.setHideable(false);
        BottomSheetBehavior<View> bottomSheetBehavior3 = tVar.a;
        Intrinsics.checkNotNull(bottomSheetBehavior3);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (tVar.getActivity() != null) {
            tVar.requireActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        } else {
            OTLogger.a("OneTrust", 6, "TV: getActivity() returned null");
        }
        bottomSheetBehavior3.setPeekHeight(displayMetrics.heightPixels);
        com.google.android.material.bottomsheet.a aVar5 = tVar.c;
        Intrinsics.checkNotNull(aVar5);
        aVar5.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return t.r0(dialogInterface2, i, keyEvent);
            }
        });
    }

    public static final void o0(t tVar, String str, int i) {
        Intrinsics.checkNotNullParameter(tVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "$interactionType");
        OTLogger.a("OneTrust", 4, "Saving Consent on BG thread");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = tVar.e;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
        oTPublishersHeadlessSDK.saveConsent(str);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = tVar.h;
        Intrinsics.checkNotNull(mVar);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(i);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = tVar.f;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = str;
        if (tVar.h != null) {
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar2, tVar.f);
        }
    }

    public static final boolean r0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return false;
    }

    public final void a() {
        this.i = 1;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
        Intrinsics.checkNotNull(aVar);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, "fragmentTag");
        Intrinsics.checkNotNullParameter(aVar, "otEventListenerSetter");
        Intrinsics.checkNotNullParameter(this, "listener");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        k2 k2Var = new k2();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        k2Var.setArguments(bundle);
        Intrinsics.checkNotNullParameter(aVar, "eventListenerSetter");
        k2Var.d = aVar;
        Intrinsics.checkNotNullParameter(this, "actionListener");
        k2Var.c = this;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        k2Var.b = oTPublishersHeadlessSDK;
        this.k = k2Var;
        androidx.fragment.app.n0 n0VarR = getChildFragmentManager().r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
        int i = mi0.d.tv_main_lyt;
        k2 k2Var2 = this.k;
        Intrinsics.checkNotNull(k2Var2);
        n0VarR.v(i, k2Var2).i(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG).k();
    }

    public final void j0(final int i, final String str) {
        new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.r
            @Override // java.lang.Runnable
            public final void run() {
                t.o0(this.a, str, i);
            }
        }).start();
        dismiss();
    }

    public final void k0(com.google.android.material.bottomsheet.a aVar) {
        if (getActivity() != null && aVar == null) {
            OTLogger.a("OTTV", 3, "setupFullHeight: null instance found, recreating bottomSheetDialog");
            aVar = new com.google.android.material.bottomsheet.a(requireActivity());
        }
        Intrinsics.checkNotNull(aVar);
        FrameLayout frameLayout = (FrameLayout) aVar.findViewById(mi0.d.design_bottom_sheet);
        this.b = frameLayout;
        if (frameLayout != null) {
            Intrinsics.checkNotNull(frameLayout);
            this.a = BottomSheetBehavior.from(frameLayout);
            FrameLayout frameLayout2 = this.b;
            Intrinsics.checkNotNull(frameLayout2);
            ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (getActivity() != null) {
                requireActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            } else {
                OTLogger.a("OneTrust", 6, "TV: getActivity() returned null");
            }
            int i = displayMetrics.heightPixels;
            if (layoutParams != null) {
                layoutParams.height = i;
            }
            FrameLayout frameLayout3 = this.b;
            Intrinsics.checkNotNull(frameLayout3);
            frameLayout3.setLayoutParams(layoutParams);
            FrameLayout frameLayout4 = this.b;
            Intrinsics.checkNotNull(frameLayout4);
            frameLayout4.setBackgroundColor(0);
            BottomSheetBehavior<View> bottomSheetBehavior = this.a;
            Intrinsics.checkNotNull(bottomSheetBehavior);
            bottomSheetBehavior.setState(3);
        }
    }

    public final void l0(@Nullable com.onetrust.otpublishers.headless.Internal.Event.a aVar) {
        LogInstrumentation.d("TV", "setEventListener: " + aVar);
        this.f = aVar;
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        k0(this.c);
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        androidx.fragment.app.r activity = getActivity();
        this.d = activity;
        if (activity != null && this.e == null) {
            this.e = new OTPublishersHeadlessSDK(requireContext());
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        if (this.g == 0) {
            this.i = 0;
            OTConfiguration oTConfiguration = this.l;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_BANNER_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(this, "actionListener");
            i1 i1Var = new i1();
            Bundle bundle2 = new Bundle();
            bundle2.putString("OTBannerTVFragment", OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
            i1Var.setArguments(bundle2);
            i1Var.D = this;
            i1Var.G = oTConfiguration;
            this.j = i1Var;
            androidx.fragment.app.n0 n0VarR = getChildFragmentManager().r();
            Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
            s0(0);
            int i = mi0.d.tv_main_lyt;
            i1 i1Var2 = this.j;
            Intrinsics.checkNotNull(i1Var2);
            n0VarR.v(i, i1Var2).i(OTFragmentTags.OT_BANNER_FRAGMENT_TAG).k();
        } else {
            a();
        }
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h().s = this.g;
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.q
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                t.m0(this.a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.h = new com.onetrust.otpublishers.headless.UI.Helper.m();
        Context contextRequireContext = requireContext();
        int i = mi0.e.ot_pc_main_tvfragment;
        return com.onetrust.otpublishers.headless.Internal.d.E(contextRequireContext) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(contextRequireContext, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
    }

    public final void p0(HashMap map, boolean z, boolean z2) {
        z3 z3Var;
        if (this.h != null) {
            com.onetrust.otpublishers.headless.UI.Helper.m.v(new com.onetrust.otpublishers.headless.Internal.Event.b(12), this.f);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
        if (oTPublishersHeadlessSDK != null) {
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            z3Var = new z3();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            z3Var.setArguments(bundle);
            z3Var.d = aVar;
            z3Var.c = this;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            z3Var.b = oTPublishersHeadlessSDK;
            z3Var.l = oTPublishersHeadlessSDK.getOtVendorUtils();
            if (map != null) {
                Intrinsics.checkNotNullParameter(map, "purposeMap");
                z3Var.k = z;
                z3Var.j = map;
            }
            z3Var.E = OTVendorListMode.IAB;
            if (z2) {
                z3Var.E = OTVendorListMode.GOOGLE;
            }
        } else {
            z3Var = null;
        }
        if (z3Var != null) {
            z3Var.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        }
    }

    public final void q0(boolean z) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        LinearLayout linearLayout = null;
        if (!com.onetrust.otpublishers.headless.cmp.h.v(contextRequireContext)) {
            if (!z) {
                p0(null, false, false);
                return;
            }
            OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(5);
            bVar.f = oTUIDisplayReason;
            if (this.h != null) {
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, this.f);
            }
            a();
            s0(1);
            return;
        }
        a aVar = new a(z);
        i1 i1Var = this.j;
        if (i1Var != null) {
            LinearLayout linearLayout2 = i1Var.B;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            } else {
                linearLayout = linearLayout2;
            }
            linearLayout.setVisibility(0);
        }
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        com.onetrust.otpublishers.headless.cmp.api.b bVar2 = new com.onetrust.otpublishers.headless.cmp.api.b(contextRequireContext2);
        String str = com.onetrust.otpublishers.headless.cmp.h.b;
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
        Intrinsics.checkNotNullParameter(aVar, "callback");
        Intrinsics.checkNotNullParameter(str, "environment");
        bVar2.e(contextRequireContext2, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.j(bVar2, str, oTPublishersHeadlessSDK, aVar));
    }

    public final void s0(int i) {
        i1 i1Var;
        Bundle bundleRequireArguments;
        i1 i1Var2 = this.j;
        if (i1Var2 == null || i1Var2.getArguments() == null || (i1Var = this.j) == null || (bundleRequireArguments = i1Var.requireArguments()) == null) {
            return;
        }
        bundleRequireArguments.putInt("OT_TV_FOCUSED_BTN", i);
    }

    public final void a(int i) {
        String str;
        if (i == 14) {
            j0(10, OTConsentInteractionType.PC_CONFIRM);
        }
        if (i == 11) {
            j0(3, OTConsentInteractionType.BANNER_ALLOW_ALL);
        }
        if (i == 12) {
            j0(4, OTConsentInteractionType.BANNER_REJECT_ALL);
        }
        if (i == 21) {
            j0(8, OTConsentInteractionType.PC_ALLOW_ALL);
        }
        if (i == 22) {
            j0(9, OTConsentInteractionType.PC_REJECT_ALL);
        }
        if (i == 13) {
            j0(2, OTConsentInteractionType.BANNER_CLOSE);
        }
        if (i == 16) {
            j0(2, OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING);
        }
        if (i == 15) {
            this.i = 3;
            s0(2);
            q0(false);
        }
        if (i == 17) {
            this.i = 5;
            p0(null, false, false);
        }
        if (i == 18) {
            this.i = 4;
            p0(null, false, true);
        }
        if (i == 32) {
            j0(20, OTConsentInteractionType.VENDOR_LIST_REJECT_ALL);
        }
        if (i == 31) {
            j0(19, OTConsentInteractionType.VENDOR_LIST_ALLOW_ALL);
        }
        if (i == 33) {
            j0(14, OTConsentInteractionType.VENDOR_LIST_CONFIRM);
        }
        if (i == 23) {
            int i2 = this.i;
            String str2 = OTConsentInteractionType.PC_CLOSE;
            if (i2 == 0) {
                com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.h;
                Intrinsics.checkNotNull(mVar);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(2);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
                mVar.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
                str = OTConsentInteractionType.BANNER_CLOSE;
            } else {
                str = OTConsentInteractionType.PC_CLOSE;
            }
            if (this.i == 1) {
                com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.h;
                Intrinsics.checkNotNull(mVar2);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(6);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.f;
                mVar2.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar2, aVar2);
                this.i = 0;
            } else {
                str2 = str;
            }
            if (this.i == 3) {
                com.onetrust.otpublishers.headless.UI.Helper.m mVar3 = this.h;
                Intrinsics.checkNotNull(mVar3);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar3 = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.f;
                mVar3.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar3, aVar3);
                this.i = 0;
            }
            int i3 = this.i;
            if (i3 == 4 || 5 == i3) {
                com.onetrust.otpublishers.headless.UI.Helper.m mVar4 = this.h;
                Intrinsics.checkNotNull(mVar4);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar4 = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar4 = this.f;
                mVar4.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar4, aVar4);
                this.i = 1;
            }
            if (this.i == 6) {
                com.onetrust.otpublishers.headless.UI.Helper.m mVar5 = this.h;
                Intrinsics.checkNotNull(mVar5);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar5 = new com.onetrust.otpublishers.headless.Internal.Event.b(26);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar5 = this.f;
                mVar5.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar5, aVar5);
                this.i = 1;
            }
            if (!Intrinsics.areEqual(str2, OTConsentInteractionType.BANNER_CLOSE)) {
                getChildFragmentManager().i1();
            }
            if (getChildFragmentManager().y0() <= 1 && !Intrinsics.areEqual(str2, OTConsentInteractionType.BANNER_CLOSE)) {
                com.onetrust.otpublishers.headless.Internal.Event.b bVar6 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
                bVar6.d = str2;
                if (this.h != null) {
                    com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar6, this.f);
                }
                dismiss();
            }
        }
        if (i == 42) {
            j0(22, OTConsentInteractionType.SDK_LIST_REJECT_ALL);
        }
        if (i == 41) {
            j0(21, OTConsentInteractionType.SDK_LIST_ALLOW_ALL);
        }
        if (i == 43) {
            j0(23, OTConsentInteractionType.SDK_LIST_CONFIRM);
        }
    }
}

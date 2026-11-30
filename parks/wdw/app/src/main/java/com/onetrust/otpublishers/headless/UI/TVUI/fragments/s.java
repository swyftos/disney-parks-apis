package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class s extends com.google.android.material.bottomsheet.b {
    public BottomSheetBehavior<View> a;
    public FrameLayout b;
    public com.google.android.material.bottomsheet.a c;
    public androidx.fragment.app.r d;
    public OTPublishersHeadlessSDK e;
    public com.onetrust.otpublishers.headless.Internal.Event.a f;
    public int g;
    public com.onetrust.otpublishers.headless.UI.Helper.m h;
    public int i;
    public e2 j;
    public OTConfiguration k;

    public static /* synthetic */ boolean o0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return false;
    }

    public final void a() {
        this.i = 1;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
        q0 q0Var = new q0();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        q0Var.setArguments(bundle);
        q0Var.d = aVar;
        q0Var.c = this;
        q0Var.b = oTPublishersHeadlessSDK;
        getChildFragmentManager().r().v(mi0.d.tv_main_lyt, q0Var).i(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG).k();
    }

    public final void h0(final int i, final String str) {
        new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.l0(str, i);
            }
        }).start();
        dismiss();
    }

    public final void j0(DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        this.c = aVar;
        k0(aVar);
        FrameLayout frameLayout = (FrameLayout) this.c.findViewById(qa0.g.design_bottom_sheet);
        this.b = frameLayout;
        if (frameLayout != null) {
            this.a = BottomSheetBehavior.from(frameLayout);
        }
        this.c.setCancelable(false);
        this.c.setCanceledOnTouchOutside(false);
        this.a.setSkipCollapsed(true);
        this.a.setHideable(false);
        BottomSheetBehavior<View> bottomSheetBehavior = this.a;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (getActivity() != null) {
            getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        } else {
            OTLogger.a("OneTrust", 6, "TV: getActivity() returned null");
        }
        bottomSheetBehavior.setPeekHeight(displayMetrics.heightPixels);
        this.c.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.c
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return s.o0(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final void k0(com.google.android.material.bottomsheet.a aVar) {
        if (getActivity() != null && aVar == null) {
            OTLogger.a("OTTV", 3, "setupFullHeight: null instance found, recreating bottomSheetDialog");
            aVar = new com.google.android.material.bottomsheet.a(getActivity());
        }
        FrameLayout frameLayout = (FrameLayout) aVar.findViewById(mi0.d.design_bottom_sheet);
        this.b = frameLayout;
        if (frameLayout != null) {
            this.a = BottomSheetBehavior.from(frameLayout);
            ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (getActivity() != null) {
                getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            } else {
                OTLogger.a("OneTrust", 6, "TV: getActivity() returned null");
            }
            int i = displayMetrics.heightPixels;
            if (layoutParams != null) {
                layoutParams.height = i;
            }
            this.b.setLayoutParams(layoutParams);
            this.a.setState(3);
        }
    }

    public final void l0(String str, int i) {
        OTLogger.a("OneTrust", 4, "Saving Consent on BG thread");
        this.e.saveConsent(str);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.h;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(i);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = str;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.h;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.f;
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar2, aVar2);
    }

    public final void m0(HashMap map, boolean z, boolean z2) {
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.h;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(12);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
        r.h0(this.f, this, this.e, map, z, z2).show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        k0(this.c);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        androidx.fragment.app.r activity = getActivity();
        this.d = activity;
        if (activity != null && this.e == null) {
            this.e = new OTPublishersHeadlessSDK(activity);
        }
        try {
            if (this.d != null) {
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e().b(this.d);
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                cVarH.m(this.d);
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g().b(this.d);
                this.h = new com.onetrust.otpublishers.headless.UI.Helper.m();
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().a = cVarH.j(this.d);
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().f(this.d);
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a().a = cVarH.j(this.d);
            }
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error while initializing data on TV, err = "), 6, "OneTrust");
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        if (this.g != 0) {
            a();
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h().s = 1;
            return;
        }
        this.i = 0;
        OTConfiguration oTConfiguration = this.k;
        e2 e2Var = new e2();
        Bundle bundle2 = new Bundle();
        bundle2.putString("OTBannerTVFragment", OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
        e2Var.setArguments(bundle2);
        e2Var.h = this;
        e2Var.B = oTConfiguration;
        this.j = e2Var;
        androidx.fragment.app.n0 n0VarR = getChildFragmentManager().r();
        p0(0);
        n0VarR.v(mi0.d.tv_main_lyt, this.j).i(OTFragmentTags.OT_BANNER_FRAGMENT_TAG).k();
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h().s = 0;
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.b
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.j0(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        androidx.fragment.app.r rVar = this.d;
        int i = mi0.e.ot_pc_main_tvfragment;
        return com.onetrust.otpublishers.headless.Internal.d.E(rVar) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(rVar, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
    }

    public final void p0(int i) {
        e2 e2Var = this.j;
        if (e2Var == null || e2Var.getArguments() == null) {
            return;
        }
        this.j.getArguments().putInt("OT_TV_FOCUSED_BTN", i);
    }

    public final void a(int i) {
        if (i == 14) {
            h0(10, OTConsentInteractionType.PC_CONFIRM);
        }
        if (i == 11) {
            h0(3, OTConsentInteractionType.BANNER_ALLOW_ALL);
        }
        if (i == 12) {
            h0(4, OTConsentInteractionType.BANNER_REJECT_ALL);
        }
        if (i == 21) {
            h0(8, OTConsentInteractionType.PC_ALLOW_ALL);
        }
        if (i == 22) {
            h0(9, OTConsentInteractionType.PC_REJECT_ALL);
        }
        if (i == 13) {
            h0(2, OTConsentInteractionType.BANNER_CLOSE);
        }
        if (i == 16) {
            h0(2, OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING);
        }
        if (i == 15) {
            this.i = 3;
            p0(2);
            m0(null, false, false);
        }
        if (i == 17) {
            this.i = 5;
            m0(null, false, false);
        }
        if (i == 18) {
            this.i = 4;
            m0(null, false, true);
        }
        if (i == 32) {
            h0(20, OTConsentInteractionType.VENDOR_LIST_REJECT_ALL);
        }
        if (i == 31) {
            h0(19, OTConsentInteractionType.VENDOR_LIST_ALLOW_ALL);
        }
        if (i == 33) {
            h0(14, OTConsentInteractionType.VENDOR_LIST_CONFIRM);
        }
        if (i == 23) {
            if (this.i == 0) {
                com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.h;
                com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(2);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
                mVar.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
                bVar2.d = OTConsentInteractionType.BANNER_CLOSE;
                com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.h;
                com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.f;
                mVar2.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar2, aVar2);
                dismiss();
            }
            if (this.i == 1) {
                com.onetrust.otpublishers.headless.UI.Helper.m mVar3 = this.h;
                com.onetrust.otpublishers.headless.Internal.Event.b bVar3 = new com.onetrust.otpublishers.headless.Internal.Event.b(6);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.f;
                mVar3.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar3, aVar3);
                this.i = 0;
                getChildFragmentManager().i1();
                if (getChildFragmentManager().y0() <= 1) {
                    com.onetrust.otpublishers.headless.Internal.Event.b bVar4 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
                    bVar4.d = OTConsentInteractionType.PC_CLOSE;
                    com.onetrust.otpublishers.headless.UI.Helper.m mVar4 = this.h;
                    com.onetrust.otpublishers.headless.Internal.Event.a aVar4 = this.f;
                    mVar4.getClass();
                    com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar4, aVar4);
                    dismiss();
                }
            }
            if (this.i == 3) {
                com.onetrust.otpublishers.headless.UI.Helper.m mVar5 = this.h;
                com.onetrust.otpublishers.headless.Internal.Event.b bVar5 = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar5 = this.f;
                mVar5.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar5, aVar5);
                this.i = 0;
            }
            int i2 = this.i;
            if (i2 == 4 || 5 == i2) {
                com.onetrust.otpublishers.headless.UI.Helper.m mVar6 = this.h;
                com.onetrust.otpublishers.headless.Internal.Event.b bVar6 = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar6 = this.f;
                mVar6.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar6, aVar6);
                this.i = 1;
            }
            if (this.i == 6) {
                com.onetrust.otpublishers.headless.UI.Helper.m mVar7 = this.h;
                com.onetrust.otpublishers.headless.Internal.Event.b bVar7 = new com.onetrust.otpublishers.headless.Internal.Event.b(26);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar7 = this.f;
                mVar7.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar7, aVar7);
                this.i = 1;
            }
        }
        if (i == 42) {
            h0(22, OTConsentInteractionType.SDK_LIST_REJECT_ALL);
        }
        if (i == 41) {
            h0(21, OTConsentInteractionType.SDK_LIST_ALLOW_ALL);
        }
        if (i == 43) {
            h0(23, OTConsentInteractionType.SDK_LIST_CONFIRM);
        }
    }
}

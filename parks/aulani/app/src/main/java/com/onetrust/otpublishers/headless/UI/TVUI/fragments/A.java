package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import java.util.HashMap;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class A extends BottomSheetDialogFragment {
    public BottomSheetBehavior<View> a;
    public FrameLayout b;
    public BottomSheetDialog c;
    public FragmentActivity d;
    public OTPublishersHeadlessSDK e;
    public com.onetrust.otpublishers.headless.Internal.Event.a f;
    public int g;
    public com.onetrust.otpublishers.headless.UI.Helper.n h;
    public int i;
    public ViewOnKeyListenerC0169a j;
    public OTConfiguration k;

    public static /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return false;
    }

    public final void b(int i) {
        ViewOnKeyListenerC0169a viewOnKeyListenerC0169a = this.j;
        if (viewOnKeyListenerC0169a == null || viewOnKeyListenerC0169a.getArguments() == null) {
            return;
        }
        this.j.getArguments().putInt("OT_TV_FOCUSED_BTN", i);
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        a(this.c);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        FragmentActivity activity = getActivity();
        this.d = activity;
        if (activity != null && this.e == null) {
            this.e = new OTPublishersHeadlessSDK(activity);
        }
        try {
            if (this.d != null) {
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b().a(this.d);
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                cVarB.c(this.d);
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b().a(this.d);
                this.h = new com.onetrust.otpublishers.headless.UI.Helper.n();
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().a = cVarB.b(this.d);
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().c(this.d);
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a().a = cVarB.b(this.d);
            }
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("error while initializing data on TV, err = "), 6, "OneTrust");
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        if (this.g != 0) {
            a();
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b().s = 1;
            return;
        }
        this.i = 0;
        OTConfiguration oTConfiguration = this.k;
        ViewOnKeyListenerC0169a viewOnKeyListenerC0169a = new ViewOnKeyListenerC0169a();
        Bundle bundle2 = new Bundle();
        bundle2.putString("OTBannerTVFragment", OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
        viewOnKeyListenerC0169a.setArguments(bundle2);
        viewOnKeyListenerC0169a.h = this;
        viewOnKeyListenerC0169a.B = oTConfiguration;
        this.j = viewOnKeyListenerC0169a;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        b(0);
        fragmentTransactionBeginTransaction.replace(R.id.tv_main_lyt, this.j).addToBackStack(OTFragmentTags.OT_BANNER_FRAGMENT_TAG).commit();
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b().s = 0;
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentActivity fragmentActivity = this.d;
        int i = R.layout.ot_pc_main_tvfragment;
        return com.onetrust.otpublishers.headless.Internal.d.i(fragmentActivity) ? layoutInflater.cloneInContext(new ContextThemeWrapper(fragmentActivity, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
    }

    public final void a() {
        this.i = 1;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
        J j = new J();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        j.setArguments(bundle);
        j.d = aVar;
        j.c = this;
        j.b = oTPublishersHeadlessSDK;
        getChildFragmentManager().beginTransaction().replace(R.id.tv_main_lyt, j).addToBackStack(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG).commit();
    }

    public final void a(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        this.c = bottomSheetDialog;
        a(bottomSheetDialog);
        FrameLayout frameLayout = (FrameLayout) this.c.findViewById(com.google.android.material.R.id.design_bottom_sheet);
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
        this.c.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return A.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final void a(BottomSheetDialog bottomSheetDialog) {
        if (getActivity() != null && bottomSheetDialog == null) {
            OTLogger.a("OTTV", 3, "setupFullHeight: null instance found, recreating bottomSheetDialog");
            bottomSheetDialog = new BottomSheetDialog(getActivity());
        }
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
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

    public final void a(int i) {
        if (i == 14) {
            a(10, OTConsentInteractionType.PC_CONFIRM);
        }
        if (i == 11) {
            a(3, OTConsentInteractionType.BANNER_ALLOW_ALL);
        }
        if (i == 12) {
            a(4, OTConsentInteractionType.BANNER_REJECT_ALL);
        }
        if (i == 21) {
            a(8, OTConsentInteractionType.PC_ALLOW_ALL);
        }
        if (i == 22) {
            a(9, OTConsentInteractionType.PC_REJECT_ALL);
        }
        if (i == 13) {
            a(2, OTConsentInteractionType.BANNER_CLOSE);
        }
        if (i == 16) {
            a(2, OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING);
        }
        if (i == 15) {
            this.i = 3;
            b(2);
            a((HashMap) null, false, false);
        }
        if (i == 17) {
            this.i = 5;
            a((HashMap) null, false, false);
        }
        if (i == 18) {
            this.i = 4;
            a((HashMap) null, false, true);
        }
        if (i == 32) {
            a(20, OTConsentInteractionType.VENDOR_LIST_REJECT_ALL);
        }
        if (i == 31) {
            a(19, OTConsentInteractionType.VENDOR_LIST_ALLOW_ALL);
        }
        if (i == 33) {
            a(14, OTConsentInteractionType.VENDOR_LIST_CONFIRM);
        }
        if (i == 23) {
            if (this.i == 0) {
                com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.h;
                com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(2);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
                nVar.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
                bVar2.d = OTConsentInteractionType.BANNER_CLOSE;
                com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.h;
                com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.f;
                nVar2.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar2, aVar2);
                dismiss();
            }
            if (this.i == 1) {
                com.onetrust.otpublishers.headless.UI.Helper.n nVar3 = this.h;
                com.onetrust.otpublishers.headless.Internal.Event.b bVar3 = new com.onetrust.otpublishers.headless.Internal.Event.b(6);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.f;
                nVar3.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar3, aVar3);
                this.i = 0;
                getChildFragmentManager().popBackStack();
                if (getChildFragmentManager().getBackStackEntryCount() <= 1) {
                    com.onetrust.otpublishers.headless.Internal.Event.b bVar4 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
                    bVar4.d = OTConsentInteractionType.PC_CLOSE;
                    com.onetrust.otpublishers.headless.UI.Helper.n nVar4 = this.h;
                    com.onetrust.otpublishers.headless.Internal.Event.a aVar4 = this.f;
                    nVar4.getClass();
                    com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar4, aVar4);
                    dismiss();
                }
            }
            if (this.i == 3) {
                com.onetrust.otpublishers.headless.UI.Helper.n nVar5 = this.h;
                com.onetrust.otpublishers.headless.Internal.Event.b bVar5 = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar5 = this.f;
                nVar5.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar5, aVar5);
                this.i = 0;
            }
            int i2 = this.i;
            if (i2 == 4 || 5 == i2) {
                com.onetrust.otpublishers.headless.UI.Helper.n nVar6 = this.h;
                com.onetrust.otpublishers.headless.Internal.Event.b bVar6 = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar6 = this.f;
                nVar6.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar6, aVar6);
                this.i = 1;
            }
            if (this.i == 6) {
                com.onetrust.otpublishers.headless.UI.Helper.n nVar7 = this.h;
                com.onetrust.otpublishers.headless.Internal.Event.b bVar7 = new com.onetrust.otpublishers.headless.Internal.Event.b(26);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar7 = this.f;
                nVar7.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar7, aVar7);
                this.i = 1;
            }
        }
        if (i == 42) {
            a(22, OTConsentInteractionType.SDK_LIST_REJECT_ALL);
        }
        if (i == 41) {
            a(21, OTConsentInteractionType.SDK_LIST_ALLOW_ALL);
        }
        if (i == 43) {
            a(23, OTConsentInteractionType.SDK_LIST_CONFIRM);
        }
    }

    public final void a(final int i, final String str) {
        new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.A$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(str, i);
            }
        }).start();
        dismiss();
    }

    public final void a(String str, int i) {
        OTLogger.a("OneTrust", 4, "Saving Consent on BG thread");
        this.e.saveConsent(str);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.h;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(i);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = str;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.h;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.f;
        nVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar2, aVar2);
    }

    public final void a(HashMap map, boolean z, boolean z2) {
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.h;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(12);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
        A0.a(this.f, this, this.e, map, z, z2).show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
    }
}

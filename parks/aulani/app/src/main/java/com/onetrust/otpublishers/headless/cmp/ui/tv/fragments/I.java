package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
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
import com.onetrust.otpublishers.headless.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00032\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/I;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/h$a;", "", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class I extends BottomSheetDialogFragment implements ViewOnKeyListenerC0224h.a {
    public static final /* synthetic */ int m = 0;
    public BottomSheetBehavior<View> a;
    public FrameLayout b;
    public BottomSheetDialog c;
    public FragmentActivity d;
    public OTPublishersHeadlessSDK e;
    public com.onetrust.otpublishers.headless.Internal.Event.a f;
    public int g;
    public com.onetrust.otpublishers.headless.UI.Helper.n h;
    public int i;
    public ViewOnKeyListenerC0217a j;
    public ViewOnKeyListenerC0224h k;
    public OTConfiguration l;

    public static final class a implements OTCallback {
        public final /* synthetic */ boolean b;

        public a(boolean z) {
            this.b = z;
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onFailure(OTResponse oTResponse) {
            Intrinsics.checkNotNullParameter(oTResponse, "e");
            ViewOnKeyListenerC0217a viewOnKeyListenerC0217a = I.this.j;
            if (viewOnKeyListenerC0217a != null) {
                viewOnKeyListenerC0217a.c();
            }
            OTLogger.c("OTCMP", "Failed to fetch PC Data : " + oTResponse);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x005d  */
        /* JADX WARN: Code duplicated, block: B:14:0x0061  */
        /* JADX WARN: Code duplicated, block: B:15:0x0067  */
        /* JADX WARN: Code duplicated, block: B:18:0x0078  */
        /* JADX WARN: Code duplicated, block: B:19:0x0084  */
        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onSuccess(OTResponse oTResponse) {
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
            boolean z;
            Intrinsics.checkNotNullParameter(oTResponse, "otSuccessResponse");
            FragmentActivity fragmentActivity = I.this.d;
            if (fragmentActivity != null) {
                SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z2) {
                    if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string);
                        z = true;
                        aVar = aVar2;
                        hVar = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                            z = true;
                        } else {
                            aVar = null;
                            hVar = null;
                            z = false;
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        hVar = null;
                        z = false;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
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
            ViewOnKeyListenerC0217a viewOnKeyListenerC0217a = I.this.j;
            if (viewOnKeyListenerC0217a != null) {
                viewOnKeyListenerC0217a.c();
            }
            if (!this.b) {
                I.this.a((HashMap) null, false, false);
                return;
            }
            I i = I.this;
            i.getClass();
            OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(5);
            bVar.f = oTUIDisplayReason;
            if (i.h != null) {
                com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, i.f);
            }
            i.b(true);
            i.b(1);
        }
    }

    public static final boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return false;
    }

    public final void b(boolean z) {
        this.i = 1;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
        Intrinsics.checkNotNull(aVar);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, "fragmentTag");
        Intrinsics.checkNotNullParameter(aVar, "otEventListenerSetter");
        Intrinsics.checkNotNullParameter(this, "listener");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        ViewOnKeyListenerC0224h viewOnKeyListenerC0224h = new ViewOnKeyListenerC0224h();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        viewOnKeyListenerC0224h.setArguments(bundle);
        Intrinsics.checkNotNullParameter(aVar, "eventListenerSetter");
        viewOnKeyListenerC0224h.d = aVar;
        Intrinsics.checkNotNullParameter(this, "actionListener");
        viewOnKeyListenerC0224h.c = this;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        viewOnKeyListenerC0224h.b = oTPublishersHeadlessSDK;
        viewOnKeyListenerC0224h.p = z;
        this.k = viewOnKeyListenerC0224h;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        int i = R.id.tv_main_lyt;
        ViewOnKeyListenerC0224h viewOnKeyListenerC0224h2 = this.k;
        Intrinsics.checkNotNull(viewOnKeyListenerC0224h2);
        fragmentTransactionBeginTransaction.replace(i, viewOnKeyListenerC0224h2).addToBackStack(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG).commit();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        a(this.c);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        FragmentActivity activity = getActivity();
        this.d = activity;
        if (activity != null && this.e == null) {
            this.e = new OTPublishersHeadlessSDK(requireContext());
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        if (this.g == 0) {
            this.i = 0;
            OTConfiguration oTConfiguration = this.l;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_BANNER_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(this, "actionListener");
            ViewOnKeyListenerC0217a viewOnKeyListenerC0217a = new ViewOnKeyListenerC0217a();
            Bundle bundle2 = new Bundle();
            bundle2.putString("OTBannerTVFragment", OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
            viewOnKeyListenerC0217a.setArguments(bundle2);
            viewOnKeyListenerC0217a.D = this;
            viewOnKeyListenerC0217a.G = oTConfiguration;
            this.j = viewOnKeyListenerC0217a;
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            b(0);
            int i = R.id.tv_main_lyt;
            ViewOnKeyListenerC0217a viewOnKeyListenerC0217a2 = this.j;
            Intrinsics.checkNotNull(viewOnKeyListenerC0217a2);
            fragmentTransactionBeginTransaction.replace(i, viewOnKeyListenerC0217a2).addToBackStack(OTFragmentTags.OT_BANNER_FRAGMENT_TAG).commit();
        } else {
            b(false);
        }
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b().s = this.g;
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.I$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                I.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.h = new com.onetrust.otpublishers.headless.UI.Helper.n();
        Context contextRequireContext = requireContext();
        int i = R.layout.ot_pc_main_tvfragment;
        return com.onetrust.otpublishers.headless.Internal.d.i(contextRequireContext) ? layoutInflater.cloneInContext(new ContextThemeWrapper(contextRequireContext, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
    }

    public static final void a(I i, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(i, "this$0");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        i.c = bottomSheetDialog;
        i.a(bottomSheetDialog);
        BottomSheetDialog bottomSheetDialog2 = i.c;
        Intrinsics.checkNotNull(bottomSheetDialog2);
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog2.findViewById(com.google.android.material.R.id.design_bottom_sheet);
        i.b = frameLayout;
        if (frameLayout != null) {
            Intrinsics.checkNotNull(frameLayout);
            i.a = BottomSheetBehavior.from(frameLayout);
        }
        BottomSheetDialog bottomSheetDialog3 = i.c;
        Intrinsics.checkNotNull(bottomSheetDialog3);
        bottomSheetDialog3.setCancelable(false);
        BottomSheetDialog bottomSheetDialog4 = i.c;
        Intrinsics.checkNotNull(bottomSheetDialog4);
        bottomSheetDialog4.setCanceledOnTouchOutside(false);
        BottomSheetBehavior<View> bottomSheetBehavior = i.a;
        Intrinsics.checkNotNull(bottomSheetBehavior);
        bottomSheetBehavior.setSkipCollapsed(true);
        BottomSheetBehavior<View> bottomSheetBehavior2 = i.a;
        Intrinsics.checkNotNull(bottomSheetBehavior2);
        bottomSheetBehavior2.setHideable(false);
        BottomSheetBehavior<View> bottomSheetBehavior3 = i.a;
        Intrinsics.checkNotNull(bottomSheetBehavior3);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (i.getActivity() != null) {
            i.requireActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        } else {
            OTLogger.a("OneTrust", 6, "TV: getActivity() returned null");
        }
        bottomSheetBehavior3.setPeekHeight(displayMetrics.heightPixels);
        BottomSheetDialog bottomSheetDialog5 = i.c;
        Intrinsics.checkNotNull(bottomSheetDialog5);
        bottomSheetDialog5.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.I$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i2, KeyEvent keyEvent) {
                return I.a(dialogInterface2, i2, keyEvent);
            }
        });
    }

    public final void a(BottomSheetDialog bottomSheetDialog) {
        if (getActivity() != null && bottomSheetDialog == null) {
            OTLogger.a("OTTV", 3, "setupFullHeight: null instance found, recreating bottomSheetDialog");
            bottomSheetDialog = new BottomSheetDialog(requireActivity());
        }
        Intrinsics.checkNotNull(bottomSheetDialog);
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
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

    public final void a(com.onetrust.otpublishers.headless.Internal.Event.a aVar) {
        Log.d("TV", "setEventListener: " + aVar);
        this.f = aVar;
    }

    public final void a(int i) {
        String str;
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
            a(false);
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
            int i2 = this.i;
            String str2 = OTConsentInteractionType.PC_CLOSE;
            if (i2 == 0) {
                com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.h;
                Intrinsics.checkNotNull(nVar);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(2);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
                nVar.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
                str = OTConsentInteractionType.BANNER_CLOSE;
            } else {
                str = OTConsentInteractionType.PC_CLOSE;
            }
            if (this.i == 1) {
                com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.h;
                Intrinsics.checkNotNull(nVar2);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(6);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.f;
                nVar2.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar2, aVar2);
                this.i = 0;
            } else {
                str2 = str;
            }
            if (this.i == 3) {
                com.onetrust.otpublishers.headless.UI.Helper.n nVar3 = this.h;
                Intrinsics.checkNotNull(nVar3);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar3 = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.f;
                nVar3.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar3, aVar3);
                this.i = 0;
            }
            int i3 = this.i;
            if (i3 == 4 || 5 == i3) {
                com.onetrust.otpublishers.headless.UI.Helper.n nVar4 = this.h;
                Intrinsics.checkNotNull(nVar4);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar4 = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar4 = this.f;
                nVar4.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar4, aVar4);
                this.i = 1;
            }
            if (this.i == 6) {
                com.onetrust.otpublishers.headless.UI.Helper.n nVar5 = this.h;
                Intrinsics.checkNotNull(nVar5);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar5 = new com.onetrust.otpublishers.headless.Internal.Event.b(26);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar5 = this.f;
                nVar5.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar5, aVar5);
                this.i = 1;
            }
            if (!Intrinsics.areEqual(str2, OTConsentInteractionType.BANNER_CLOSE)) {
                getChildFragmentManager().popBackStack();
            }
            if (getChildFragmentManager().getBackStackEntryCount() <= 1 && !Intrinsics.areEqual(str2, OTConsentInteractionType.BANNER_CLOSE)) {
                com.onetrust.otpublishers.headless.Internal.Event.b bVar6 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
                bVar6.d = str2;
                if (this.h != null) {
                    com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar6, this.f);
                }
                dismiss();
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
        new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.I$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                I.a(this.f$0, str, i);
            }
        }).start();
        dismiss();
    }

    public static final void a(I i, String str, int i2) {
        Intrinsics.checkNotNullParameter(i, "this$0");
        Intrinsics.checkNotNullParameter(str, "$interactionType");
        OTLogger.a("OneTrust", 4, "Saving Consent on BG thread");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = i.e;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
        oTPublishersHeadlessSDK.saveConsent(str);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = i.h;
        Intrinsics.checkNotNull(nVar);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(i2);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = i.f;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = str;
        if (i.h != null) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar2, i.f);
        }
    }

    public final void a(HashMap map, boolean z, boolean z2) {
        s0 s0Var;
        if (this.h != null) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(new com.onetrust.otpublishers.headless.Internal.Event.b(12), this.f);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
        if (oTPublishersHeadlessSDK != null) {
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            s0Var = new s0();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            s0Var.setArguments(bundle);
            s0Var.d = aVar;
            s0Var.c = this;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            s0Var.b = oTPublishersHeadlessSDK;
            s0Var.l = oTPublishersHeadlessSDK.getOtVendorUtils();
            if (map != null) {
                Intrinsics.checkNotNullParameter(map, "purposeMap");
                s0Var.k = z;
                s0Var.j = map;
            }
            s0Var.E = OTVendorListMode.IAB;
            if (z2) {
                s0Var.E = OTVendorListMode.GOOGLE;
            }
        } else {
            s0Var = null;
        }
        if (s0Var != null) {
            s0Var.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        }
    }

    public final void b(int i) {
        ViewOnKeyListenerC0217a viewOnKeyListenerC0217a;
        Bundle bundleRequireArguments;
        ViewOnKeyListenerC0217a viewOnKeyListenerC0217a2 = this.j;
        if (viewOnKeyListenerC0217a2 == null || viewOnKeyListenerC0217a2.getArguments() == null || (viewOnKeyListenerC0217a = this.j) == null || (bundleRequireArguments = viewOnKeyListenerC0217a.requireArguments()) == null) {
            return;
        }
        bundleRequireArguments.putInt("OT_TV_FOCUSED_BTN", i);
    }

    public final void a(boolean z) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        LinearLayout linearLayout = null;
        if (!com.onetrust.otpublishers.headless.cmp.g.i(contextRequireContext)) {
            if (z) {
                OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
                com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(5);
                bVar.f = oTUIDisplayReason;
                if (this.h != null) {
                    com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, this.f);
                }
                b(true);
                b(1);
                return;
            }
            a((HashMap) null, false, false);
            return;
        }
        a aVar = new a(z);
        ViewOnKeyListenerC0217a viewOnKeyListenerC0217a = this.j;
        if (viewOnKeyListenerC0217a != null) {
            LinearLayout linearLayout2 = viewOnKeyListenerC0217a.B;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            } else {
                linearLayout = linearLayout2;
            }
            linearLayout.setVisibility(0);
        }
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        com.onetrust.otpublishers.headless.cmp.api.a aVar2 = new com.onetrust.otpublishers.headless.cmp.api.a(contextRequireContext2);
        String str = com.onetrust.otpublishers.headless.cmp.g.b;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
        Intrinsics.checkNotNullParameter(aVar, "callback");
        Intrinsics.checkNotNullParameter(str, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
        aVar2.a(contextRequireContext2, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.i(aVar2, str, oTPublishersHeadlessSDK, aVar));
    }
}

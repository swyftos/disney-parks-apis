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
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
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
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00032\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/B;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/h$a;", "", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPTVParentContainerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVParentContainerFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVParentContainerFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,603:1\n1#2:604\n*E\n"})
public final class B extends BottomSheetDialogFragment implements ViewOnKeyListenerC0119h.a {
    public static final /* synthetic */ int $r8$clinit = 0;
    public BottomSheetBehavior<View> a;
    public FrameLayout b;
    public BottomSheetDialog c;
    public FragmentActivity d;
    public OTPublishersHeadlessSDK e;
    public com.onetrust.otpublishers.headless.Internal.Event.a f;
    public int g;
    public com.onetrust.otpublishers.headless.cmp.ui.helper.l h;
    public int i;
    public ViewOnKeyListenerC0105a j;
    public ViewOnKeyListenerC0119h k;
    public OTConfiguration l;

    @SourceDebugExtension({"SMAP\nOTCMPTVParentContainerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVParentContainerFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVParentContainerFragment$fetchPCDataIfRequired$callback$1\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,603:1\n39#2,12:604\n*S KotlinDebug\n*F\n+ 1 OTCMPTVParentContainerFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVParentContainerFragment$fetchPCDataIfRequired$callback$1\n*L\n505#1:604,12\n*E\n"})
    public static final class a implements OTCallback {
        public final /* synthetic */ boolean b;
        public final /* synthetic */ FragmentActivity c;

        public a(boolean z, FragmentActivity fragmentActivity) {
            this.b = z;
            this.c = fragmentActivity;
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onFailure(OTResponse oTResponse) {
            FragmentActivity activity;
            Intrinsics.checkNotNullParameter(oTResponse, "e");
            if (!B.this.isAdded() || (activity = B.this.getActivity()) == null || activity.isFinishing()) {
                OTLogger.a("OTCMP", "OTCMPTVParentContainerFragment: Fragment not attached, skipping error handling");
                return;
            }
            ViewOnKeyListenerC0105a viewOnKeyListenerC0105a = B.this.j;
            if (viewOnKeyListenerC0105a != null) {
                viewOnKeyListenerC0105a.c();
            }
            com.onetrust.otpublishers.headless.cmp.b bVar = new com.onetrust.otpublishers.headless.cmp.b(this.c);
            JSONObject jSONObjectF = bVar.f();
            String strJ = bVar.j();
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectF) || strJ.length() == 0) {
                OTLogger.c("OTCMP", "Failed to fetch PC Data and no cached data available: " + oTResponse);
                return;
            }
            OTLogger.d("OTCMP", "OTCMPTVParentContainerFragment: Network fetch failed. Falling back to cached/offline PC data.");
            if (this.b) {
                B.this.a();
            } else {
                B.this.a((HashMap) null, false, false);
            }
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0070  */
        /* JADX WARN: Code duplicated, block: B:20:0x0074  */
        /* JADX WARN: Code duplicated, block: B:21:0x007a  */
        /* JADX WARN: Code duplicated, block: B:24:0x008b  */
        /* JADX WARN: Code duplicated, block: B:25:0x0096  */
        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onSuccess(OTResponse oTResponse) {
            FragmentActivity activity;
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
            com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
            Intrinsics.checkNotNullParameter(oTResponse, "otSuccessResponse");
            if (!B.this.isAdded() || (activity = B.this.getActivity()) == null || activity.isFinishing()) {
                OTLogger.a("OTCMP", 3, "OTCMPTVParentContainerFragment: Fragment not attached, skipping UI update");
                return;
            }
            FragmentActivity fragmentActivity = B.this.d;
            if (fragmentActivity != null) {
                SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
                boolean z2 = true;
                if (z) {
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string);
                        gVar = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
                            aVar = null;
                            gVar = null;
                            z2 = false;
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                        gVar = null;
                        z2 = false;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                    sharedPreferences = aVar;
                } else if (z2) {
                    sharedPreferences = gVar;
                }
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                Intrinsics.checkNotNullExpressionValue(editorEdit, "editor");
                editorEdit.putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false);
                editorEdit.apply();
            }
            ViewOnKeyListenerC0105a viewOnKeyListenerC0105a = B.this.j;
            if (viewOnKeyListenerC0105a != null) {
                viewOnKeyListenerC0105a.c();
            }
            if (this.b) {
                B.this.a();
            } else {
                B.this.a((HashMap) null, false, false);
            }
        }
    }

    public static final boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return false;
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
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        if (this.g == 0) {
            this.i = 0;
            OTConfiguration oTConfiguration = this.l;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_BANNER_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(this, "actionListener");
            ViewOnKeyListenerC0105a viewOnKeyListenerC0105a = new ViewOnKeyListenerC0105a();
            Bundle bundle2 = new Bundle();
            bundle2.putString("OTBannerTVFragment", OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
            viewOnKeyListenerC0105a.setArguments(bundle2);
            viewOnKeyListenerC0105a.E = this;
            viewOnKeyListenerC0105a.H = oTConfiguration;
            this.j = viewOnKeyListenerC0105a;
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            b(0);
            int i = R$id.tv_main_lyt;
            ViewOnKeyListenerC0105a viewOnKeyListenerC0105a2 = this.j;
            Intrinsics.checkNotNull(viewOnKeyListenerC0105a2);
            fragmentTransactionBeginTransaction.replace(i, viewOnKeyListenerC0105a2).addToBackStack(OTFragmentTags.OT_BANNER_FRAGMENT_TAG).commit();
        } else {
            b(false);
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.datautils.a.a().a = this.g;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.B$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                B.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.h = new com.onetrust.otpublishers.headless.cmp.ui.helper.l();
        Context contextRequireContext = requireContext();
        int i = R$layout.ot_pc_main_tvfragment;
        return com.onetrust.otpublishers.headless.Internal.d.c(contextRequireContext) ? layoutInflater.cloneInContext(new ContextThemeWrapper(contextRequireContext, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        FragmentActivity fragmentActivity = this.d;
        if (fragmentActivity == null || com.onetrust.otpublishers.headless.cmp.h.i(fragmentActivity)) {
            return;
        }
        ViewOnKeyListenerC0105a viewOnKeyListenerC0105a = this.j;
        if (viewOnKeyListenerC0105a != null) {
            viewOnKeyListenerC0105a.c();
        }
        OTLogger.a("OTCMP", 3, "OTCMPTVParentContainerFragment: Recovering from background - data available");
    }

    public final void b(boolean z) {
        this.i = 1;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
        Intrinsics.checkNotNull(aVar);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
        OTConfiguration oTConfiguration = this.l;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, "fragmentTag");
        Intrinsics.checkNotNullParameter(aVar, "otEventListenerSetter");
        Intrinsics.checkNotNullParameter(this, "listener");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        ViewOnKeyListenerC0119h viewOnKeyListenerC0119h = new ViewOnKeyListenerC0119h();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        viewOnKeyListenerC0119h.setArguments(bundle);
        Intrinsics.checkNotNullParameter(aVar, "eventListenerSetter");
        viewOnKeyListenerC0119h.d = aVar;
        Intrinsics.checkNotNullParameter(this, "actionListener");
        viewOnKeyListenerC0119h.c = this;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        viewOnKeyListenerC0119h.b = oTPublishersHeadlessSDK;
        viewOnKeyListenerC0119h.A = oTConfiguration;
        viewOnKeyListenerC0119h.u = z;
        this.k = viewOnKeyListenerC0119h;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        int i = R$id.tv_main_lyt;
        ViewOnKeyListenerC0119h viewOnKeyListenerC0119h2 = this.k;
        Intrinsics.checkNotNull(viewOnKeyListenerC0119h2);
        fragmentTransactionBeginTransaction.replace(i, viewOnKeyListenerC0119h2).addToBackStack(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG).commit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(B b, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(b, "this$0");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        b.c = bottomSheetDialog;
        b.a(bottomSheetDialog);
        AppCompatDialog appCompatDialog = b.c;
        Intrinsics.checkNotNull(appCompatDialog);
        FrameLayout frameLayout = (FrameLayout) appCompatDialog.findViewById(com.google.android.material.R$id.design_bottom_sheet);
        b.b = frameLayout;
        if (frameLayout != null) {
            Intrinsics.checkNotNull(frameLayout);
            b.a = BottomSheetBehavior.from(frameLayout);
        }
        BottomSheetDialog bottomSheetDialog2 = b.c;
        Intrinsics.checkNotNull(bottomSheetDialog2);
        bottomSheetDialog2.setCancelable(false);
        BottomSheetDialog bottomSheetDialog3 = b.c;
        Intrinsics.checkNotNull(bottomSheetDialog3);
        bottomSheetDialog3.setCanceledOnTouchOutside(false);
        BottomSheetBehavior<View> bottomSheetBehavior = b.a;
        Intrinsics.checkNotNull(bottomSheetBehavior);
        bottomSheetBehavior.setSkipCollapsed(true);
        BottomSheetBehavior<View> bottomSheetBehavior2 = b.a;
        Intrinsics.checkNotNull(bottomSheetBehavior2);
        bottomSheetBehavior2.setHideable(false);
        BottomSheetBehavior<View> bottomSheetBehavior3 = b.a;
        Intrinsics.checkNotNull(bottomSheetBehavior3);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (b.getActivity() != null) {
            b.requireActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        } else {
            OTLogger.a("OneTrust", 6, "TV: getActivity() returned null");
        }
        bottomSheetBehavior3.setPeekHeight(displayMetrics.heightPixels);
        AppCompatDialog appCompatDialog2 = b.c;
        Intrinsics.checkNotNull(appCompatDialog2);
        appCompatDialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.B$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return B.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.app.Dialog, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    public final void a(BottomSheetDialog bottomSheetDialog) {
        ?? bottomSheetDialog2 = bottomSheetDialog;
        bottomSheetDialog2 = bottomSheetDialog;
        if (getActivity() != null && bottomSheetDialog == null) {
            OTLogger.a("OTTV", 3, "setupFullHeight: null instance found, recreating bottomSheetDialog");
            bottomSheetDialog2 = new BottomSheetDialog(requireActivity());
        }
        Intrinsics.checkNotNull((Object) bottomSheetDialog2);
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog2.findViewById(R$id.design_bottom_sheet);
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
        LogInstrumentation.d("TV", "setEventListener: " + aVar);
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
                com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = this.h;
                Intrinsics.checkNotNull(lVar);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(2);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
                lVar.getClass();
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, aVar);
                str = OTConsentInteractionType.BANNER_CLOSE;
            } else {
                str = OTConsentInteractionType.PC_CLOSE;
            }
            if (this.i == 1) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar2 = this.h;
                Intrinsics.checkNotNull(lVar2);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(6);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.f;
                lVar2.getClass();
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar2, aVar2);
                this.i = 0;
            } else {
                str2 = str;
            }
            if (this.i == 3) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar3 = this.h;
                Intrinsics.checkNotNull(lVar3);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar3 = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.f;
                lVar3.getClass();
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar3, aVar3);
                this.i = 0;
            }
            int i3 = this.i;
            if (i3 == 4 || 5 == i3) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar4 = this.h;
                Intrinsics.checkNotNull(lVar4);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar4 = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar4 = this.f;
                lVar4.getClass();
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar4, aVar4);
                this.i = 1;
            }
            if (this.i == 6) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar5 = this.h;
                Intrinsics.checkNotNull(lVar5);
                com.onetrust.otpublishers.headless.Internal.Event.b bVar5 = new com.onetrust.otpublishers.headless.Internal.Event.b(26);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar5 = this.f;
                lVar5.getClass();
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar5, aVar5);
                this.i = 1;
            }
            if (!Intrinsics.areEqual(str2, OTConsentInteractionType.BANNER_CLOSE)) {
                getChildFragmentManager().popBackStack();
            }
            if (getChildFragmentManager().getBackStackEntryCount() <= 1 && !Intrinsics.areEqual(str2, OTConsentInteractionType.BANNER_CLOSE)) {
                com.onetrust.otpublishers.headless.Internal.Event.b bVar6 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
                bVar6.d = str2;
                if (this.h != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar6, this.f);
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
        new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.B$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                B.a(this.f$0, str, i);
            }
        }).start();
        dismiss();
    }

    public static final void a(B b, String str, int i) {
        Intrinsics.checkNotNullParameter(b, "this$0");
        Intrinsics.checkNotNullParameter(str, "$interactionType");
        OTLogger.a("OneTrust", 4, "Saving Consent on BG thread");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = b.e;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
        oTPublishersHeadlessSDK.saveConsent(str);
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = b.h;
        Intrinsics.checkNotNull(lVar);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(i);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = b.f;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, aVar);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = str;
        if (b.h != null) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar2, b.f);
        }
    }

    public final void a(HashMap map, boolean z, boolean z2) {
        a0 a0Var;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isAdded()) {
            OTLogger.a("OTCMP", 3, "Vendor list fragment already showing, ignoring duplicate request");
            return;
        }
        if (this.h != null) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(new com.onetrust.otpublishers.headless.Internal.Event.b(12), this.f);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
        if (oTPublishersHeadlessSDK != null) {
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.f;
            OTConfiguration oTConfiguration = this.l;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            a0Var = new a0();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            a0Var.setArguments(bundle);
            a0Var.d = aVar;
            a0Var.c = this;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            a0Var.b = oTPublishersHeadlessSDK;
            a0Var.l = oTPublishersHeadlessSDK.getOtVendorUtils();
            if (map != null) {
                Intrinsics.checkNotNullParameter(map, "purposeMap");
                a0Var.k = z;
                a0Var.j = map;
            }
            a0Var.C = OTVendorListMode.IAB;
            a0Var.E = oTConfiguration;
            if (z2) {
                a0Var.C = OTVendorListMode.GOOGLE;
            }
        } else {
            a0Var = null;
        }
        if (a0Var != null) {
            a0Var.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        }
    }

    public final void b(int i) {
        ViewOnKeyListenerC0105a viewOnKeyListenerC0105a;
        Bundle bundleRequireArguments;
        ViewOnKeyListenerC0105a viewOnKeyListenerC0105a2 = this.j;
        if (viewOnKeyListenerC0105a2 == null || viewOnKeyListenerC0105a2.getArguments() == null || (viewOnKeyListenerC0105a = this.j) == null || (bundleRequireArguments = viewOnKeyListenerC0105a.requireArguments()) == null) {
            return;
        }
        bundleRequireArguments.putInt("OT_TV_FOCUSED_BTN", i);
    }

    public final void a() {
        OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(5);
        bVar.f = oTUIDisplayReason;
        if (this.h != null) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, this.f);
        }
        b(true);
        b(1);
    }

    public final void a(boolean z) {
        Context context = this.d;
        if (context == null) {
            OTLogger.a("OTCMP", 6, "OTCMPTVParentContainerFragment: Context is null, cannot fetch PC data");
            return;
        }
        LinearLayout linearLayout = null;
        if (!com.onetrust.otpublishers.headless.cmp.h.i(context)) {
            if (z) {
                a();
                return;
            } else {
                a((HashMap) null, false, false);
                return;
            }
        }
        a aVar = new a(z, context);
        ViewOnKeyListenerC0105a viewOnKeyListenerC0105a = this.j;
        if (viewOnKeyListenerC0105a != null) {
            LinearLayout linearLayout2 = viewOnKeyListenerC0105a.C;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            } else {
                linearLayout = linearLayout2;
            }
            linearLayout.setVisibility(0);
        }
        com.onetrust.otpublishers.headless.cmp.api.a aVar2 = new com.onetrust.otpublishers.headless.cmp.api.a(context);
        String str = com.onetrust.otpublishers.headless.cmp.h.b;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
        Intrinsics.checkNotNullParameter(aVar, "callback");
        Intrinsics.checkNotNullParameter(str, "environment");
        aVar2.a(context, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.i(aVar2, str, oTPublishersHeadlessSDK, aVar));
    }
}

package com.disney.wdpro.photopasslib.ar_plus.consent.presentation.ui;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.URLSpan;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.fragment.app.r;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.ui.model.BipaConsentAnalytics;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.viewmodel.ARPlusConsentViewModel;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.lal.consent.presentation.ui.models.OnSpanClickListener;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.extentions.ViewKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBanner;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerView;
import com.disney.wdpro.photopasslib.ui.util.PillButtonExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.TextViewExtensionsKt;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import com.disney.wdpro.support.dashboard.PillButton;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qa0.g;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0001UB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b(\u0010\u001cJ\u0019\u0010+\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010JR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006V"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/ui/ARPlusConsentSheetDialogFragment;", "Lcom/google/android/material/bottomsheet/b;", "Lcom/disney/wdpro/photopasslib/lal/consent/presentation/ui/models/OnSpanClickListener;", "<init>", "()V", "Landroid/view/View;", "view", "", "setUpView", "(Landroid/view/View;)V", "Lcom/google/android/material/bottomsheet/a;", "bottomSheetDialog", "setupBehavior", "(Lcom/google/android/material/bottomsheet/a;)V", "", "getWindowHeight", "()I", "initListeners", "initObserver", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/ui/ARPlusConsentUIData;", "arPlusConsentUIData", "updateUIData", "(Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/ui/ARPlusConsentUIData;)V", "sendAcceptCTAAnalytics", "sendDeclineCTAAnalytics", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "Landroid/text/style/URLSpan;", "span", "onSpanClickListener", "(Landroid/text/style/URLSpan;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "getBannerHelper", "()Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "setBannerHelper", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;)V", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/viewmodel/ARPlusConsentViewModel;", "arPlusConsentViewModel$delegate", "Lkotlin/Lazy;", "getArPlusConsentViewModel", "()Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/viewmodel/ARPlusConsentViewModel;", "arPlusConsentViewModel", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "bodyTextView", "Lcom/disney/wdpro/support/dashboard/PillButton;", "acceptButton", "Lcom/disney/wdpro/support/dashboard/PillButton;", "Lcom/disney/wdpro/support/views/HyperionButton;", "declineButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "Lcom/disney/wdpro/support/accessibility/DisneyCheckBox;", "termsCheckBox", "Lcom/disney/wdpro/support/accessibility/DisneyCheckBox;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusConsentSheetDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusConsentSheetDialogFragment.kt\ncom/disney/wdpro/photopasslib/ar_plus/consent/presentation/ui/ARPlusConsentSheetDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 4 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$1\n*L\n1#1,228:1\n1#2:229\n23#3,3:230\n26#3:234\n23#4:233\n*S KotlinDebug\n*F\n+ 1 ARPlusConsentSheetDialogFragment.kt\ncom/disney/wdpro/photopasslib/ar_plus/consent/presentation/ui/ARPlusConsentSheetDialogFragment\n*L\n63#1:230,3\n63#1:234\n63#1:233\n*E\n"})
public final class ARPlusConsentSheetDialogFragment extends com.google.android.material.bottomsheet.b implements OnSpanClickListener {
    private static final int MARGIN_TOP = 100;
    private PillButton acceptButton;

    @Inject
    public k analyticsHelper;

    /* JADX INFO: renamed from: arPlusConsentViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy arPlusConsentViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.consent.presentation.ui.a
        public final Object invoke() {
            return ARPlusConsentSheetDialogFragment.arPlusConsentViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public PhotoPassBannerHelper bannerHelper;
    private TextView bodyTextView;
    private HyperionButton declineButton;
    private DisneyCheckBox termsCheckBox;
    private TextView titleTextView;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/ui/ARPlusConsentSheetDialogFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/ui/ARPlusConsentSheetDialogFragment;", "MARGIN_TOP", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ARPlusConsentSheetDialogFragment newInstance() {
            return new ARPlusConsentSheetDialogFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.consent.presentation.ui.ARPlusConsentSheetDialogFragment$initObserver$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ARPlusConsentUIData, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, ARPlusConsentSheetDialogFragment.class, "updateUIData", "updateUIData(Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/ui/ARPlusConsentUIData;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ARPlusConsentUIData) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(ARPlusConsentUIData aRPlusConsentUIData) {
            Intrinsics.checkNotNullParameter(aRPlusConsentUIData, "p0");
            ((ARPlusConsentSheetDialogFragment) ((CallableReference) this).receiver).updateUIData(aRPlusConsentUIData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ARPlusConsentViewModel arPlusConsentViewModel_delegate$lambda$0(ARPlusConsentSheetDialogFragment aRPlusConsentSheetDialogFragment) {
        r rVarRequireActivity = aRPlusConsentSheetDialogFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (ARPlusConsentViewModel) v1.f(rVarRequireActivity, aRPlusConsentSheetDialogFragment.getViewModelFactory()).a(ARPlusConsentViewModel.class);
    }

    private final ARPlusConsentViewModel getArPlusConsentViewModel() {
        return (ARPlusConsentViewModel) this.arPlusConsentViewModel.getValue();
    }

    private final int getWindowHeight() {
        WindowManager windowManager;
        Display defaultDisplay;
        Context context = getContext();
        if (context == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        r activity = getActivity();
        if (activity != null && (windowManager = activity.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return (displayMetrics.heightPixels - (ViewKt.getStatusBarHeight(context) + 100)) - (ViewKt.isNavigationBarVisible(context) ? ViewKt.getNavigationBarHeight(context) : 0);
    }

    private final void initListeners() {
        DisneyCheckBox disneyCheckBox = this.termsCheckBox;
        View view = null;
        if (disneyCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("termsCheckBox");
            disneyCheckBox = null;
        }
        disneyCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.consent.presentation.ui.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ARPlusConsentSheetDialogFragment.initListeners$lambda$0(this.a, compoundButton, z);
            }
        });
        View view2 = this.acceptButton;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acceptButton");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.consent.presentation.ui.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ARPlusConsentSheetDialogFragment.initListeners$lambda$1(this.a, view3);
            }
        });
        View view3 = this.declineButton;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("declineButton");
        } else {
            view = view3;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.consent.presentation.ui.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ARPlusConsentSheetDialogFragment.initListeners$lambda$2(this.a, view4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$0(ARPlusConsentSheetDialogFragment aRPlusConsentSheetDialogFragment, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        PillButton pillButton = null;
        if (z) {
            PillButton pillButton2 = aRPlusConsentSheetDialogFragment.acceptButton;
            if (pillButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("acceptButton");
            } else {
                pillButton = pillButton2;
            }
            PillButtonExtensionsKt.enableButton(pillButton);
            return;
        }
        PillButton pillButton3 = aRPlusConsentSheetDialogFragment.acceptButton;
        if (pillButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acceptButton");
        } else {
            pillButton = pillButton3;
        }
        PillButtonExtensionsKt.disableButton(pillButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$1(ARPlusConsentSheetDialogFragment aRPlusConsentSheetDialogFragment, View view) {
        aRPlusConsentSheetDialogFragment.sendAcceptCTAAnalytics();
        aRPlusConsentSheetDialogFragment.getArPlusConsentViewModel().setBipaConsent(true);
        aRPlusConsentSheetDialogFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$2(ARPlusConsentSheetDialogFragment aRPlusConsentSheetDialogFragment, View view) {
        aRPlusConsentSheetDialogFragment.sendDeclineCTAAnalytics();
        aRPlusConsentSheetDialogFragment.getArPlusConsentViewModel().setBipaConsent(false);
        aRPlusConsentSheetDialogFragment.dismiss();
    }

    private final void initObserver() {
        com.disney.wdpro.photopasscommons.ext.d.b(this, getArPlusConsentViewModel().getArPlusConsentUIData(), new AnonymousClass1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0(ARPlusConsentSheetDialogFragment aRPlusConsentSheetDialogFragment, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        aRPlusConsentSheetDialogFragment.setupBehavior((com.google.android.material.bottomsheet.a) dialogInterface);
    }

    private final void sendAcceptCTAAnalytics() {
        CBAnalytics acceptCTA;
        BipaConsentAnalytics bipaConsentAnalytics = getArPlusConsentViewModel().getBipaConsentAnalytics();
        if (bipaConsentAnalytics == null || (acceptCTA = bipaConsentAnalytics.getAcceptCTA()) == null) {
            return;
        }
        m mVarD = new m.a(acceptCTA.getAction()).a(acceptCTA.getData()).d();
        getAnalyticsHelper().l(mVarD);
        getAnalyticsHelper().d(AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA_LENS, ARPlusConsentSheetDialogFragment.class.getSimpleName(), mVarD.b());
    }

    private final void sendDeclineCTAAnalytics() {
        CBAnalytics declineCTA;
        BipaConsentAnalytics bipaConsentAnalytics = getArPlusConsentViewModel().getBipaConsentAnalytics();
        if (bipaConsentAnalytics == null || (declineCTA = bipaConsentAnalytics.getDeclineCTA()) == null) {
            return;
        }
        m mVarD = new m.a(declineCTA.getAction()).a(declineCTA.getData()).d();
        getAnalyticsHelper().l(mVarD);
        getAnalyticsHelper().d(AnalyticsTrackActions.STATE_AR_PLUS_LAL_CAMERA_LENS, ARPlusConsentSheetDialogFragment.class.getSimpleName(), mVarD.b());
    }

    private final void setUpView(View view) {
        View viewFindViewById = view.findViewById(R.id.textViewTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.titleTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.textViewBody);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.bodyTextView = (TextView) viewFindViewById2;
        DisneyCheckBox disneyCheckBoxFindViewById = view.findViewById(R.id.checkBoxTerms);
        Intrinsics.checkNotNullExpressionValue(disneyCheckBoxFindViewById, "findViewById(...)");
        this.termsCheckBox = disneyCheckBoxFindViewById;
        PillButton pillButtonFindViewById = view.findViewById(R.id.buttonAccept);
        Intrinsics.checkNotNullExpressionValue(pillButtonFindViewById, "findViewById(...)");
        PillButton pillButton = pillButtonFindViewById;
        this.acceptButton = pillButton;
        View view2 = null;
        if (pillButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acceptButton");
            pillButton = null;
        }
        PillButtonExtensionsKt.disableButton(pillButton);
        View view3 = this.acceptButton;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acceptButton");
        } else {
            view2 = view3;
        }
        ViewKt.setAccessibilityRoleDescription(view2, Button.class);
        HyperionButton hyperionButtonFindViewById = view.findViewById(R.id.buttonDecline);
        Intrinsics.checkNotNullExpressionValue(hyperionButtonFindViewById, "findViewById(...)");
        this.declineButton = hyperionButtonFindViewById;
    }

    private final void setupBehavior(com.google.android.material.bottomsheet.a bottomSheetDialog) {
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
        if (frameLayout == null) {
            return;
        }
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setSkipCollapsed(true);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = getWindowHeight();
        }
        frameLayout.setLayoutParams(layoutParams);
        bottomSheetBehaviorFrom.setState(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateUIData(ARPlusConsentUIData arPlusConsentUIData) {
        TextView textView = this.titleTextView;
        DisneyCheckBox disneyCheckBox = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
            textView = null;
        }
        textView.setText(arPlusConsentUIData.getTitle());
        TextView textView2 = this.titleTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
            textView2 = null;
        }
        r0.o0(textView2, true);
        TextView textView3 = this.titleTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
            textView3 = null;
        }
        textView3.setContentDescription(arPlusConsentUIData.getTitle() + Constants.WHITE_SPACE_STRING + PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.lal_term_scroll)));
        TextView textView4 = this.bodyTextView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bodyTextView");
            textView4 = null;
        }
        TextViewExtensionsKt.setHtml(textView4, arPlusConsentUIData.getBody(), this);
        TextView textView5 = this.acceptButton;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acceptButton");
            textView5 = null;
        }
        textView5.setText(arPlusConsentUIData.getAccept());
        TextView textView6 = this.declineButton;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("declineButton");
            textView6 = null;
        }
        textView6.setText(arPlusConsentUIData.getDecline());
        DisneyCheckBox disneyCheckBox2 = this.termsCheckBox;
        if (disneyCheckBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("termsCheckBox");
        } else {
            disneyCheckBox = disneyCheckBox2;
        }
        disneyCheckBox.setText(arPlusConsentUIData.getTerms() + Constants.WHITE_SPACE_STRING + PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.bipa_checkbox_required)));
    }

    @NotNull
    public final k getAnalyticsHelper() {
        k kVar = this.analyticsHelper;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    @NotNull
    public final PhotoPassBannerHelper getBannerHelper() {
        PhotoPassBannerHelper photoPassBannerHelper = this.bannerHelper;
        if (photoPassBannerHelper != null) {
            return photoPassBannerHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerHelper");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Window window;
        View decorView;
        super/*androidx.fragment.app.l*/.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        View viewFindViewById = (dialog == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.findViewById(g.touch_outside);
        if (viewFindViewById != null) {
            viewFindViewById.setClickable(false);
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.l*/.onCreate(savedInstanceState);
        r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        setStyle(0, R.style.ARPlusBottomSheetDialogTheme);
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.consent.presentation.ui.e
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ARPlusConsentSheetDialogFragment.onCreateDialog$lambda$0(this.a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_ar_bipa_consent, container, false);
    }

    @Override // com.disney.wdpro.photopasslib.lal.consent.presentation.ui.models.OnSpanClickListener
    public void onSpanClickListener(@Nullable URLSpan span) {
        r activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(span != null ? span.getURL() : null));
            try {
                activity.startActivity(intent);
                Unit unit = Unit.INSTANCE;
            } catch (ActivityNotFoundException unused) {
                View view = getView();
                if (view != null) {
                    PhotoPassBanner.INSTANCE.make(view).setMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.lal_generic_error))).setBannerType(PhotoPassBannerView.PhotoPassBannerType.LEGACY).show();
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        setUpView(view);
        initListeners();
        initObserver();
    }

    public final void setAnalyticsHelper(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.analyticsHelper = kVar;
    }

    public final void setBannerHelper(@NotNull PhotoPassBannerHelper photoPassBannerHelper) {
        Intrinsics.checkNotNullParameter(photoPassBannerHelper, "<set-?>");
        this.bannerHelper = photoPassBannerHelper;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}

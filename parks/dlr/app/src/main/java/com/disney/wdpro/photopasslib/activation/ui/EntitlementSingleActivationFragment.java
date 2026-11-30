package com.disney.wdpro.photopasslib.activation.ui;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.dto.CBActivationDTO;
import com.disney.wdpro.photopass.services.dto.CBActivationDocument;
import com.disney.wdpro.photopass.services.dto.CBEntitlementDTO;
import com.disney.wdpro.photopass.services.model.Activation;
import com.disney.wdpro.photopasslib.ActivationParams;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.util.TextViewExtensionsKt;
import com.disney.wdpro.profile_ui.utils.ProfilePreference;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 t2\u00020\u0001:\u0001tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0019\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010UR\u0016\u0010Z\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010UR\u0016\u0010[\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010UR\u0016\u0010\\\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010UR\u0016\u0010]\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010b\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010^R\u001b\u0010g\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010D\u001a\u0004\be\u0010fR\u001b\u0010k\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010D\u001a\u0004\bi\u0010jR\u001b\u0010n\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010D\u001a\u0004\bm\u0010%R\u001b\u0010s\u001a\u00020o8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010D\u001a\u0004\bq\u0010r¨\u0006u"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementSingleActivationFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "startActivation", "setUpObservers", "observableActivateEntitlement", "", "errorMessage", "showErrorBanner", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/photopass/services/model/Activation;", "activation", "getErrorMessage", "(Lcom/disney/wdpro/photopass/services/model/Activation;)Ljava/lang/String;", "dismissSpinner", "Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;", "activationScreenInfo", "setTitle", "(Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;)V", "navigateBack", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "servicesConfig", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "getServicesConfig", "()Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "setServicesConfig", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig;)V", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "getBannerHelper", "()Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "setBannerHelper", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/commons/x;", "appTimeZone", "Lcom/disney/wdpro/commons/x;", "getAppTimeZone", "()Lcom/disney/wdpro/commons/x;", "setAppTimeZone", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/photopasslib/activation/ui/ActivationViewModel;", "activationViewModel$delegate", "Lkotlin/Lazy;", "getActivationViewModel", "()Lcom/disney/wdpro/photopasslib/activation/ui/ActivationViewModel;", "activationViewModel", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "currentPark", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "Ljava/util/Date;", "photoCaptureDate", "Ljava/util/Date;", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "entitlementUI", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "formattedDate", "Ljava/lang/String;", "Landroid/widget/TextView;", "headerTitle", "Landroid/widget/TextView;", "Landroid/widget/ImageView;", "headerCloseButton", "Landroid/widget/ImageView;", "entitlementActivationTitle", "entitlementActivationSubtitle", "entitlementActivationCaption", "entitlementActivationDisclaimer", "progressSpinner", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "progressSpinnerIndicator", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "lineBreak", "Lcom/disney/wdpro/photopasslib/ActivationParams;", "parameters$delegate", "getParameters", "()Lcom/disney/wdpro/photopasslib/ActivationParams;", "parameters", "singleParameters$delegate", "getSingleParameters", "()Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "singleParameters", "thirtyDayMMRange$delegate", "getThirtyDayMMRange", "thirtyDayMMRange", "", "displayBuyNewMM$delegate", "getDisplayBuyNewMM", "()Z", "displayBuyNewMM", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEntitlementSingleActivationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntitlementSingleActivationFragment.kt\ncom/disney/wdpro/photopasslib/activation/ui/EntitlementSingleActivationFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 4 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$1\n+ 5 PhotoPassExtensions.kt\ncom/disney/wdpro/photopasslib/ui/util/PhotoPassExtensionsUtils\n*L\n1#1,268:1\n1#2:269\n23#3,3:270\n26#3:274\n23#4:273\n631#5,4:275\n631#5,4:279\n*S KotlinDebug\n*F\n+ 1 EntitlementSingleActivationFragment.kt\ncom/disney/wdpro/photopasslib/activation/ui/EntitlementSingleActivationFragment\n*L\n67#1:270,3\n67#1:274\n67#1:273\n86#1:275,4\n90#1:279,4\n*E\n"})
public final class EntitlementSingleActivationFragment extends com.disney.wdpro.commons.f {

    @Inject
    public com.disney.wdpro.commons.x appTimeZone;

    @Inject
    public PhotoPassBannerHelper bannerHelper;
    private PhotoPassPark currentPark;
    private TextView entitlementActivationCaption;
    private TextView entitlementActivationDisclaimer;
    private TextView entitlementActivationSubtitle;
    private TextView entitlementActivationTitle;
    private EntitlementUI entitlementUI;
    private String formattedDate;
    private ImageView headerCloseButton;
    private TextView headerTitle;
    private View lineBreak;
    private Date photoCaptureDate;
    private View progressSpinner;
    private VistaRadialLoader progressSpinnerIndicator;

    @Inject
    public PhotoPassConfig servicesConfig;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: activationViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activationViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.q
        public final Object invoke() {
            return EntitlementSingleActivationFragment.activationViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: parameters$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parameters = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.r
        public final Object invoke() {
            return EntitlementSingleActivationFragment.parameters_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: singleParameters$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy singleParameters = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.s
        public final Object invoke() {
            return EntitlementSingleActivationFragment.singleParameters_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: thirtyDayMMRange$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy thirtyDayMMRange = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.t
        public final Object invoke() {
            return EntitlementSingleActivationFragment.thirtyDayMMRange_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: displayBuyNewMM$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy displayBuyNewMM = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.k
        public final Object invoke() {
            return Boolean.valueOf(EntitlementSingleActivationFragment.displayBuyNewMM_delegate$lambda$0(this.a));
        }
    });

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementSingleActivationFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementSingleActivationFragment;", "params", "Landroid/os/Bundle;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEntitlementSingleActivationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntitlementSingleActivationFragment.kt\ncom/disney/wdpro/photopasslib/activation/ui/EntitlementSingleActivationFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n1#2:269\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EntitlementSingleActivationFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            EntitlementSingleActivationFragment entitlementSingleActivationFragment = new EntitlementSingleActivationFragment();
            entitlementSingleActivationFragment.setArguments(params);
            return entitlementSingleActivationFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhotoPassPark.values().length];
            try {
                iArr[PhotoPassPark.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPassPark.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.activation.ui.EntitlementSingleActivationFragment$setUpObservers$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<CBActivationDocument, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, EntitlementSingleActivationFragment.class, "setTitle", "setTitle(Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CBActivationDocument) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CBActivationDocument cBActivationDocument) {
            Intrinsics.checkNotNullParameter(cBActivationDocument, "p0");
            ((EntitlementSingleActivationFragment) ((CallableReference) this).receiver).setTitle(cBActivationDocument);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActivationViewModel activationViewModel_delegate$lambda$0(EntitlementSingleActivationFragment entitlementSingleActivationFragment) {
        androidx.fragment.app.r rVarRequireActivity = entitlementSingleActivationFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (ActivationViewModel) v1.f(rVarRequireActivity, entitlementSingleActivationFragment.getViewModelFactory()).a(ActivationViewModel.class);
    }

    private final void dismissSpinner() {
        View view;
        VistaRadialLoader vistaRadialLoader = this.progressSpinnerIndicator;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressSpinnerIndicator");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.stop();
        View view2 = this.progressSpinner;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressSpinner");
            view = null;
        } else {
            view = view2;
        }
        com.disney.wdpro.photopasscommons.ext.r.d(view, false, 0L, 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean displayBuyNewMM_delegate$lambda$0(EntitlementSingleActivationFragment entitlementSingleActivationFragment) {
        Bundle arguments = entitlementSingleActivationFragment.getArguments();
        Boolean boolValueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean(EntitlementActivationActivity.DISPLAY_BUY_NEW_MEMORY_MAKER, false)) : null;
        Intrinsics.checkNotNull(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
        return boolValueOf.booleanValue();
    }

    private final ActivationViewModel getActivationViewModel() {
        return (ActivationViewModel) this.activationViewModel.getValue();
    }

    private final boolean getDisplayBuyNewMM() {
        return ((Boolean) this.displayBuyNewMM.getValue()).booleanValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getErrorMessage(Activation activation) throws NoWhenBranchMatchedException {
        EntitlementUI entitlementUI = null;
        if (Intrinsics.areEqual(activation != null ? activation.getErrorCode() : null, "409")) {
            return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.memory_maker_existing_activation_error_message));
        }
        if (activation != null && activation.getErrorMessage().length() != 0) {
            return activation.getErrorMessage();
        }
        Enum r4 = this.currentPark;
        if (r4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentPark");
            r4 = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[r4.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.memory_maker_activation_failed_message));
            }
            throw new NoWhenBranchMatchedException();
        }
        ActivationViewModel activationViewModel = getActivationViewModel();
        EntitlementUI entitlementUI2 = this.entitlementUI;
        if (entitlementUI2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementUI");
        } else {
            entitlementUI = entitlementUI2;
        }
        return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(activationViewModel.getDlrActivationFailedMessageRes(entitlementUI.getEntitlementType())));
    }

    private final ActivationParams getParameters() {
        return (ActivationParams) this.parameters.getValue();
    }

    private final EntitlementUI getSingleParameters() {
        return (EntitlementUI) this.singleParameters.getValue();
    }

    private final String getThirtyDayMMRange() {
        return (String) this.thirtyDayMMRange.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateBack() {
        getActivationViewModel().navigateTo(EntitlementActivationNavigation.NavigateBack.INSTANCE);
    }

    private final void observableActivateEntitlement() {
        getActivationViewModel().getActivationSuccessLiveData().observe(this, new s0() { // from class: com.disney.wdpro.photopasslib.activation.ui.o
            public final void onChanged(Object obj) {
                EntitlementSingleActivationFragment.observableActivateEntitlement$lambda$0(this.a, (Activation) obj);
            }
        });
        getActivationViewModel().getActivationErrorLiveData().observe(this, new s0() { // from class: com.disney.wdpro.photopasslib.activation.ui.p
            public final void onChanged(Object obj) {
                EntitlementSingleActivationFragment.observableActivateEntitlement$lambda$1(this.a, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableActivateEntitlement$lambda$0(EntitlementSingleActivationFragment entitlementSingleActivationFragment, Activation activation) {
        entitlementSingleActivationFragment.dismissSpinner();
        if (activation.getEntitlementId().length() <= 0 && !activation.getNewlyRedeemed()) {
            entitlementSingleActivationFragment.showErrorBanner(entitlementSingleActivationFragment.getErrorMessage(activation));
        } else {
            entitlementSingleActivationFragment.getActivationViewModel().navigateTo(EntitlementActivationNavigation.NavigateToFinishActivationSuccessful.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableActivateEntitlement$lambda$1(EntitlementSingleActivationFragment entitlementSingleActivationFragment, String str) {
        entitlementSingleActivationFragment.dismissSpinner();
        entitlementSingleActivationFragment.showErrorBanner(entitlementSingleActivationFragment.getErrorMessage(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(EntitlementSingleActivationFragment entitlementSingleActivationFragment) {
        entitlementSingleActivationFragment.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(EntitlementSingleActivationFragment entitlementSingleActivationFragment, View view) {
        entitlementSingleActivationFragment.getActivationViewModel().navigateTo(EntitlementActivationNavigation.NavigateToPurchaseFlow.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActivationParams parameters_delegate$lambda$0(EntitlementSingleActivationFragment entitlementSingleActivationFragment) {
        Parcelable parcelable;
        Bundle arguments = entitlementSingleActivationFragment.getArguments();
        ActivationParams activationParams = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(EntitlementActivationActivity.KEY_ENTITLEMENT_ITEMS, ActivationParams.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(EntitlementActivationActivity.KEY_ENTITLEMENT_ITEMS);
                parcelable = (ActivationParams) (parcelable2 instanceof ActivationParams ? parcelable2 : null);
            }
            activationParams = (ActivationParams) parcelable;
        }
        Intrinsics.checkNotNull(activationParams);
        return activationParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTitle(CBActivationDocument activationScreenInfo) {
        TextView textView = this.headerTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
            textView = null;
        }
        CBActivationDTO activation = activationScreenInfo.getActivation();
        textView.setText(activation != null ? activation.getTitle() : null);
    }

    private final void setUpObservers() {
        com.disney.wdpro.photopasscommons.ext.d.b(this, getActivationViewModel().getActivationScreenInfo(), new AnonymousClass1(this));
        observableActivateEntitlement();
    }

    private final void showErrorBanner(String errorMessage) {
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            getBannerHelper().showErrorBannerListener(errorMessage, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.photopasslib.activation.ui.EntitlementSingleActivationFragment$showErrorBanner$1$1
                public void onErrorBannerDismiss(String tag) {
                }

                public void onErrorBannerRetry(String tag) {
                    this.this$0.startActivation();
                }
            }, activity, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntitlementUI singleParameters_delegate$lambda$0(EntitlementSingleActivationFragment entitlementSingleActivationFragment) {
        Parcelable parcelable;
        Bundle arguments = entitlementSingleActivationFragment.getArguments();
        EntitlementUI entitlementUI = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(EntitlementActivationActivity.KEY_SINGLE_ENTITLEMENT_ITEM, EntitlementUI.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(EntitlementActivationActivity.KEY_SINGLE_ENTITLEMENT_ITEM);
                parcelable = (EntitlementUI) (parcelable2 instanceof EntitlementUI ? parcelable2 : null);
            }
            entitlementUI = (EntitlementUI) parcelable;
        }
        Intrinsics.checkNotNull(entitlementUI);
        return entitlementUI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startActivation() {
        View view;
        EntitlementUI entitlementUI = this.entitlementUI;
        Date date = null;
        if (entitlementUI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementUI");
            entitlementUI = null;
        }
        VistaRadialLoader vistaRadialLoader = this.progressSpinnerIndicator;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressSpinnerIndicator");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.u();
        View view2 = this.progressSpinner;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressSpinner");
            view = null;
        } else {
            view = view2;
        }
        com.disney.wdpro.photopasscommons.ext.r.g(view, false, 0L, 3, (Object) null);
        ActivationViewModel activationViewModel = getActivationViewModel();
        String entitlementId = entitlementUI.getEntitlementId();
        Date date2 = this.photoCaptureDate;
        if (date2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureDate");
        } else {
            date = date2;
        }
        activationViewModel.activateEntitlement(entitlementId, date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String thirtyDayMMRange_delegate$lambda$0(EntitlementSingleActivationFragment entitlementSingleActivationFragment) {
        Bundle arguments = entitlementSingleActivationFragment.getArguments();
        String string = arguments != null ? arguments.getString(EntitlementActivationActivity.ENTITLEMENT_DATE_MONTH_RANGE) : null;
        Intrinsics.checkNotNull(string);
        return string;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final com.disney.wdpro.commons.x getAppTimeZone() {
        com.disney.wdpro.commons.x xVar = this.appTimeZone;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appTimeZone");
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
    public final PhotoPassConfig getServicesConfig() {
        PhotoPassConfig photoPassConfig = this.servicesConfig;
        if (photoPassConfig != null) {
            return photoPassConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("servicesConfig");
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

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        this.currentPark = getServicesConfig().getParkAffiliation();
        this.photoCaptureDate = getParameters().getMediaItem().getCaptureDate();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.activate_mm_entitlement, container, false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String thirtyDayMMRange;
        String strReplace;
        String disclaimer;
        String subtitle;
        TextView textView;
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R.id.entitlement_activation_custom_header_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.headerTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.entitlement_activation_custom_header_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.headerCloseButton = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.entitlement_activation_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.entitlementActivationTitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.entitlement_activation_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.entitlementActivationSubtitle = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.entitlement_activation_caption);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.entitlementActivationCaption = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.entitlement_activation_disclaimer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.entitlementActivationDisclaimer = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.entitlement_loading_spinner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.progressSpinner = viewFindViewById7;
        VistaRadialLoader vistaRadialLoaderFindViewById = view.findViewById(R.id.entitlement_loading_spinner_indicator);
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById, "findViewById(...)");
        VistaRadialLoader vistaRadialLoader = vistaRadialLoaderFindViewById;
        this.progressSpinnerIndicator = vistaRadialLoader;
        PhotoPassPark photoPassPark = null;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressSpinnerIndicator");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g((String) null, (com.disney.wdpro.support.radial_spinner.i) null, com.disney.wdpro.support.radial_spinner.h.MEDIUM, (com.disney.wdpro.support.radial_spinner.f) null, (com.disney.wdpro.support.radial_spinner.d) null, (Function0) null, (Function0) null, ProfilePreference.UPDATE_PROFILE_REQUEST_CODE, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("Loader", EntitlementSingleActivationFragment.class.getSimpleName(), com.disney.wdpro.analytics.t.c.PHOTOPASS, (com.disney.wdpro.analytics.t.b) null, (Map) null, 24, (DefaultConstructorMarker) null));
        View viewFindViewById8 = view.findViewById(R.id.entitlement_activation_line_break);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.lineBreak = viewFindViewById8;
        ImageView imageView = this.headerCloseButton;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerCloseButton");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.activation.ui.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.a.navigateBack();
            }
        });
        com.disney.wdpro.photopasscommons.ext.g.a(this, new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.l
            public final Object invoke() {
                return EntitlementSingleActivationFragment.onViewCreated$lambda$1(this.a);
            }
        });
        EntitlementUI singleParameters = getSingleParameters();
        this.entitlementUI = singleParameters;
        if (singleParameters == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementUI");
            singleParameters = null;
        }
        if (singleParameters.getEntitlementType().isMemoryMaker()) {
            thirtyDayMMRange = getThirtyDayMMRange();
        } else {
            SimpleDateFormat simpleDateFormatE = getAppTimeZone().E();
            Date date = this.photoCaptureDate;
            if (date == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoCaptureDate");
                date = null;
            }
            thirtyDayMMRange = simpleDateFormatE.format(date);
            Intrinsics.checkNotNull(thirtyDayMMRange);
        }
        this.formattedDate = thirtyDayMMRange;
        TextView textView2 = this.entitlementActivationTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementActivationTitle");
            textView2 = null;
        }
        EntitlementUI entitlementUI = this.entitlementUI;
        if (entitlementUI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementUI");
            entitlementUI = null;
        }
        CBEntitlementDTO cbActivationDocument = entitlementUI.getCbActivationDocument();
        textView2.setText(cbActivationDocument != null ? cbActivationDocument.getTitle() : null);
        TextView textView3 = this.entitlementActivationCaption;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementActivationCaption");
            textView3 = null;
        }
        EntitlementUI entitlementUI2 = this.entitlementUI;
        if (entitlementUI2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementUI");
            entitlementUI2 = null;
        }
        CBEntitlementDTO cbActivationDocument2 = entitlementUI2.getCbActivationDocument();
        textView3.setText(cbActivationDocument2 != null ? cbActivationDocument2.getCaption() : null);
        TextView textView4 = this.entitlementActivationCaption;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementActivationCaption");
            textView4 = null;
        }
        CharSequence text = textView4.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() == 0) {
            TextView textView5 = this.entitlementActivationCaption;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entitlementActivationCaption");
                textView = null;
            } else {
                textView = textView5;
            }
            com.disney.wdpro.photopasscommons.ext.r.d(textView, false, 0L, 3, (Object) null);
            View view3 = this.lineBreak;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lineBreak");
                view2 = null;
            } else {
                view2 = view3;
            }
            com.disney.wdpro.photopasscommons.ext.r.d(view2, false, 0L, 3, (Object) null);
        }
        EntitlementUI entitlementUI3 = this.entitlementUI;
        if (entitlementUI3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementUI");
            entitlementUI3 = null;
        }
        CBEntitlementDTO cbActivationDocument3 = entitlementUI3.getCbActivationDocument();
        if (cbActivationDocument3 == null || (subtitle = cbActivationDocument3.getSubtitle()) == null) {
            strReplace = null;
        } else {
            String string = getString(R.string.pp_activation_mm_date_placeholder);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = this.formattedDate;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("formattedDate");
                str = null;
            }
            strReplace = StringsKt.replace(subtitle, string, str, false);
        }
        TextView textView6 = this.entitlementActivationSubtitle;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementActivationSubtitle");
            textView6 = null;
        }
        textView6.setText(strReplace);
        EntitlementUI entitlementUI4 = this.entitlementUI;
        if (entitlementUI4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementUI");
            entitlementUI4 = null;
        }
        CBEntitlementDTO cbActivationDocument4 = entitlementUI4.getCbActivationDocument();
        if (cbActivationDocument4 != null && (disclaimer = cbActivationDocument4.getDisclaimer()) != null) {
            TextView textView7 = this.entitlementActivationDisclaimer;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entitlementActivationDisclaimer");
                textView7 = null;
            }
            TextViewExtensionsKt.setHtml$default(textView7, disclaimer, null, 2, null);
        }
        View viewFindViewById9 = view.findViewById(R.id.entitlement_btn_redeem);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        Button button = (Button) viewFindViewById9;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.activation.ui.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                this.a.startActivation();
            }
        });
        button.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.activate_photopass_entitlement)));
        View viewFindViewById10 = view.findViewById(R.id.entitlement_purchase_new_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        View viewFindViewById11 = view.findViewById(R.id.entitlement_btn_buy_new);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        Button button2 = (Button) viewFindViewById11;
        PhotoPassPark photoPassPark2 = this.currentPark;
        if (photoPassPark2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentPark");
        } else {
            photoPassPark = photoPassPark2;
        }
        int i = photoPassPark == PhotoPassPark.WDW ? R.string.memory_make_purchase_new_wdw : R.string.memory_make_purchase_new_dlr;
        button2.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(i)));
        button2.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getResources().getString(i)));
        com.disney.wdpro.photopasscommons.ext.r.e(viewFindViewById10, getDisplayBuyNewMM());
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.activation.ui.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                EntitlementSingleActivationFragment.onViewCreated$lambda$4(this.a, view4);
            }
        });
        setUpObservers();
    }

    public final void setAppTimeZone(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.appTimeZone = xVar;
    }

    public final void setBannerHelper(@NotNull PhotoPassBannerHelper photoPassBannerHelper) {
        Intrinsics.checkNotNullParameter(photoPassBannerHelper, "<set-?>");
        this.bannerHelper = photoPassBannerHelper;
    }

    public final void setServicesConfig(@NotNull PhotoPassConfig photoPassConfig) {
        Intrinsics.checkNotNullParameter(photoPassConfig, "<set-?>");
        this.servicesConfig = photoPassConfig;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}

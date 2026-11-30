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
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.dto.CBActivationDTO;
import com.disney.wdpro.photopass.services.dto.CBActivationDocument;
import com.disney.wdpro.photopass.services.model.Activation;
import com.disney.wdpro.photopasslib.ActivationParams;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.profile_ui.utils.ProfilePreference;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 w2\u00020\u0001:\u0001wB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u001f\u0010\u0011\u001a\u0004\u0018\u00010\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0003J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0003J\u0019\u0010-\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J+\u00103\u001a\u00020\u00042\u0006\u00100\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u0001012\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0013H\u0016¢\u0006\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001b\u0010X\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010^\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010`\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010h\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010dR\u0016\u0010i\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010dR\u0016\u0010j\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010dR\u0016\u0010k\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010dR\u0016\u0010l\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010aR\u0016\u0010n\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010p\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u001b\u0010v\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010U\u001a\u0004\bt\u0010u¨\u0006x"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Landroid/view/View;", "selectedView", "", "setOneDayView", "(Landroid/view/View;)V", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "entitlement", "setDLRMultiDay", "(Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;Landroid/view/View;)V", "buildCommonUIComponents", "buildCommonHeader", "", PhotoPassDetailViewActivity.KEY_ENTITLEMENTS, "getValidEntitlement", "(Ljava/util/List;)Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "", "format", "Ljava/util/Date;", "captureDate", "", "numberOfDays", "buildCaptureDateStringRange", "(Ljava/lang/String;Ljava/util/Date;I)Ljava/lang/String;", "startActivation", "setUpObservers", "observableActivateEntitlement", "errorMessage", "showErrorBanner", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/photopass/services/model/Activation;", "activation", "getErrorMessage", "(Lcom/disney/wdpro/photopass/services/model/Activation;)Ljava/lang/String;", "dismissSpinner", "Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;", "activationScreenInfo", "setActivationCBDoc", "(Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;)V", "navigateBack", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "servicesConfig", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "getServicesConfig", "()Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "setServicesConfig", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig;)V", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "getBannerHelper", "()Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "setBannerHelper", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/commons/x;", "appTimeZone", "Lcom/disney/wdpro/commons/x;", "getAppTimeZone", "()Lcom/disney/wdpro/commons/x;", "setAppTimeZone", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/photopasslib/activation/ui/ActivationViewModel;", "activationViewModel$delegate", "Lkotlin/Lazy;", "getActivationViewModel", "()Lcom/disney/wdpro/photopasslib/activation/ui/ActivationViewModel;", "activationViewModel", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "currentPark", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "photoCaptureDate", "Ljava/util/Date;", "entitlementUI", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "baseView", "Landroid/view/View;", "Landroid/widget/TextView;", "headerTitle", "Landroid/widget/TextView;", "Landroid/widget/ImageView;", "headerCloseButton", "Landroid/widget/ImageView;", "title", "description", "body", "date", "progressSpinner", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "progressSpinnerIndicator", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "activationScreenDoc", "Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;", "Lcom/disney/wdpro/photopasslib/ActivationParams;", "parameters$delegate", "getParameters", "()Lcom/disney/wdpro/photopasslib/ActivationParams;", "parameters", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEntitlementActivationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntitlementActivationFragment.kt\ncom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 5 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$1\n+ 6 PhotoPassExtensions.kt\ncom/disney/wdpro/photopasslib/ui/util/PhotoPassExtensionsUtils\n*L\n1#1,308:1\n1#2:309\n774#3:310\n865#3,2:311\n23#4,3:313\n26#4:317\n23#5:316\n631#6,4:318\n*S KotlinDebug\n*F\n+ 1 EntitlementActivationFragment.kt\ncom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationFragment\n*L\n217#1:310\n217#1:311,2\n60#1:313,3\n60#1:317\n60#1:316\n80#1:318,4\n*E\n"})
public final class EntitlementActivationFragment extends com.disney.wdpro.commons.f {
    private CBActivationDocument activationScreenDoc;

    @Inject
    public com.disney.wdpro.commons.x appTimeZone;

    @Inject
    public PhotoPassBannerHelper bannerHelper;
    private View baseView;
    private TextView body;
    private PhotoPassPark currentPark;
    private TextView date;
    private TextView description;

    @Nullable
    private EntitlementUI entitlementUI;
    private ImageView headerCloseButton;
    private TextView headerTitle;
    private Date photoCaptureDate;
    private View progressSpinner;
    private VistaRadialLoader progressSpinnerIndicator;

    @Inject
    public PhotoPassConfig servicesConfig;
    private TextView title;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: activationViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activationViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.g
        public final Object invoke() {
            return EntitlementActivationFragment.activationViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: parameters$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parameters = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.h
        public final Object invoke() {
            return EntitlementActivationFragment.parameters_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationFragment;", "params", "Landroid/os/Bundle;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEntitlementActivationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntitlementActivationFragment.kt\ncom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n1#2:309\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EntitlementActivationFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            EntitlementActivationFragment entitlementActivationFragment = new EntitlementActivationFragment();
            entitlementActivationFragment.setArguments(params);
            return entitlementActivationFragment;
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.activation.ui.EntitlementActivationFragment$setUpObservers$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<CBActivationDocument, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, EntitlementActivationFragment.class, "setActivationCBDoc", "setActivationCBDoc(Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CBActivationDocument) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CBActivationDocument cBActivationDocument) {
            Intrinsics.checkNotNullParameter(cBActivationDocument, "p0");
            ((EntitlementActivationFragment) ((CallableReference) this).receiver).setActivationCBDoc(cBActivationDocument);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActivationViewModel activationViewModel_delegate$lambda$0(EntitlementActivationFragment entitlementActivationFragment) {
        androidx.fragment.app.r rVarRequireActivity = entitlementActivationFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (ActivationViewModel) v1.f(rVarRequireActivity, entitlementActivationFragment.getViewModelFactory()).a(ActivationViewModel.class);
    }

    private final String buildCaptureDateStringRange(String format, Date captureDate, int numberOfDays) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(captureDate);
        calendar.add(6, numberOfDays);
        String str = getAppTimeZone().E().format(captureDate);
        String str2 = getAppTimeZone().E().format(calendar.getTime());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format(format, Arrays.copyOf(new Object[]{str, str2}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    private final void buildCommonHeader(View selectedView) {
        View viewFindViewById = selectedView.findViewById(R.id.entitlement_activation_custom_header_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.headerTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = selectedView.findViewById(R.id.entitlement_activation_custom_header_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.headerCloseButton = imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerCloseButton");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.activation.ui.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.navigateBack();
            }
        });
        com.disney.wdpro.photopasscommons.ext.g.a(this, new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.d
            public final Object invoke() {
                return EntitlementActivationFragment.buildCommonHeader$lambda$1(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildCommonHeader$lambda$1(EntitlementActivationFragment entitlementActivationFragment) {
        entitlementActivationFragment.navigateBack();
        return Unit.INSTANCE;
    }

    private final void buildCommonUIComponents(View selectedView) {
        buildCommonHeader(selectedView);
        View viewFindViewById = selectedView.findViewById(R.id.activatingTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.title = (TextView) viewFindViewById;
        View viewFindViewById2 = selectedView.findViewById(R.id.activatingBody);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.body = (TextView) viewFindViewById2;
        View viewFindViewById3 = selectedView.findViewById(R.id.activatingDescription);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.description = (TextView) viewFindViewById3;
        View viewFindViewById4 = selectedView.findViewById(R.id.photo_pass_plus_date);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.date = (TextView) viewFindViewById4;
    }

    private final void dismissSpinner() {
        VistaRadialLoader vistaRadialLoader = this.progressSpinnerIndicator;
        View view = null;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressSpinnerIndicator");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.stop();
        View view2 = this.progressSpinner;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressSpinner");
        } else {
            view = view2;
        }
        view.setVisibility(8);
    }

    private final ActivationViewModel getActivationViewModel() {
        return (ActivationViewModel) this.activationViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getErrorMessage(Activation activation) throws NoWhenBranchMatchedException {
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
        EntitlementUI entitlementUI = this.entitlementUI;
        return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(activationViewModel.getDlrActivationFailedMessageRes(entitlementUI != null ? entitlementUI.getEntitlementType() : null)));
    }

    private final ActivationParams getParameters() {
        return (ActivationParams) this.parameters.getValue();
    }

    private final EntitlementUI getValidEntitlement(List<EntitlementUI> entitlements) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : entitlements) {
            EntitlementUI entitlementUI = (EntitlementUI) obj;
            if (entitlementUI.getStatus().unRedeemedEntitlements() && entitlementUI.getEntitlementType().isSupported()) {
                arrayList.add(obj);
            }
        }
        return (EntitlementUI) CollectionsKt.firstOrNull(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateBack() {
        getActivationViewModel().navigateTo(EntitlementActivationNavigation.NavigateBack.INSTANCE);
    }

    private final void observableActivateEntitlement() {
        com.disney.wdpro.photopasscommons.ext.d.b(this, getActivationViewModel().getActivationSuccessLiveData(), new Function1() { // from class: com.disney.wdpro.photopasslib.activation.ui.e
            public final Object invoke(Object obj) {
                return EntitlementActivationFragment.observableActivateEntitlement$lambda$0(this.a, (Activation) obj);
            }
        });
        com.disney.wdpro.photopasscommons.ext.d.b(this, getActivationViewModel().getActivationErrorLiveData(), new Function1() { // from class: com.disney.wdpro.photopasslib.activation.ui.f
            public final Object invoke(Object obj) {
                return EntitlementActivationFragment.observableActivateEntitlement$lambda$1(this.a, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observableActivateEntitlement$lambda$0(EntitlementActivationFragment entitlementActivationFragment, Activation activation) {
        entitlementActivationFragment.dismissSpinner();
        if (activation.getEntitlementId().length() <= 0 && !activation.getNewlyRedeemed()) {
            entitlementActivationFragment.showErrorBanner(entitlementActivationFragment.getErrorMessage(activation));
        } else {
            entitlementActivationFragment.getActivationViewModel().navigateTo(EntitlementActivationNavigation.NavigateToFinishActivationSuccessful.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observableActivateEntitlement$lambda$1(EntitlementActivationFragment entitlementActivationFragment, String str) {
        entitlementActivationFragment.dismissSpinner();
        entitlementActivationFragment.showErrorBanner(entitlementActivationFragment.getErrorMessage(null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActivationParams parameters_delegate$lambda$0(EntitlementActivationFragment entitlementActivationFragment) {
        Parcelable parcelable;
        Bundle arguments = entitlementActivationFragment.getArguments();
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
    public final void setActivationCBDoc(CBActivationDocument activationScreenInfo) {
        this.activationScreenDoc = activationScreenInfo;
        TextView textView = this.headerTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
            textView = null;
        }
        CBActivationDocument cBActivationDocument = this.activationScreenDoc;
        if (cBActivationDocument == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activationScreenDoc");
            cBActivationDocument = null;
        }
        CBActivationDTO activation = cBActivationDocument.getActivation();
        textView.setText(activation != null ? activation.getTitle() : null);
    }

    private final void setDLRMultiDay(EntitlementUI entitlement, View selectedView) {
        String strBuildCaptureDateStringRange;
        buildCommonUIComponents(selectedView);
        TextView textView = null;
        if (entitlement.getEntitlementType().isOneWeekDLRMemoryMaker()) {
            String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.dlr_one_week_photopass_plus));
            TextView textView2 = this.title;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title");
                textView2 = null;
            }
            textView2.setText(strAsPhotoPassGlueText);
            TextView textView3 = this.title;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title");
                textView3 = null;
            }
            String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.header_for_accessibility)), Arrays.copyOf(new Object[]{strAsPhotoPassGlueText}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView3.setContentDescription(str);
            TextView textView4 = this.description;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("description");
                textView4 = null;
            }
            textView4.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.dlr_one_week_message_body_one)));
            TextView textView5 = this.body;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("body");
                textView5 = null;
            }
            textView5.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.dlr_one_week_message_body_two)));
            String strAsPhotoPassGlueText2 = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.pp_activation_date_range_format));
            Date date = this.photoCaptureDate;
            if (date == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoCaptureDate");
                date = null;
            }
            strBuildCaptureDateStringRange = buildCaptureDateStringRange(strAsPhotoPassGlueText2, date, 6);
            View view = this.baseView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("baseView");
                view = null;
            }
            View viewFindViewById = view.findViewById(R.id.activatingBodyFooter);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ((TextView) viewFindViewById).setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.dlr_one_week_message_body_three)));
        } else {
            SimpleDateFormat simpleDateFormatE = getAppTimeZone().E();
            Date date2 = this.photoCaptureDate;
            if (date2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoCaptureDate");
                date2 = null;
            }
            strBuildCaptureDateStringRange = simpleDateFormatE.format(date2);
            Intrinsics.checkNotNullExpressionValue(strBuildCaptureDateStringRange, "format(...)");
        }
        TextView textView6 = this.date;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("date");
            textView6 = null;
        }
        textView6.setText(strBuildCaptureDateStringRange);
        TextView textView7 = this.date;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("date");
        } else {
            textView = textView7;
        }
        textView.setContentDescription(strBuildCaptureDateStringRange);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setOneDayView(View selectedView) throws NoWhenBranchMatchedException {
        buildCommonUIComponents(selectedView);
        Enum r8 = this.currentPark;
        TextView textView = null;
        if (r8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentPark");
            r8 = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[r8.ordinal()];
        if (i == 1) {
            String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.dlr_one_day_photopass_plus));
            TextView textView2 = this.title;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title");
                textView2 = null;
            }
            textView2.setText(strAsPhotoPassGlueText);
            TextView textView3 = this.title;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title");
                textView3 = null;
            }
            String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.header_for_accessibility)), Arrays.copyOf(new Object[]{strAsPhotoPassGlueText}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView3.setContentDescription(str);
            TextView textView4 = this.description;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("description");
                textView4 = null;
            }
            textView4.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.dlr_one_day_message_body_one)));
            TextView textView5 = this.body;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("body");
                textView5 = null;
            }
            textView5.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.dlr_one_day_message_body_two)));
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            String strAsPhotoPassGlueText2 = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.memory_maker_one_day));
            TextView textView6 = this.title;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title");
                textView6 = null;
            }
            textView6.setText(strAsPhotoPassGlueText2);
            TextView textView7 = this.title;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title");
                textView7 = null;
            }
            String str2 = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.header_for_accessibility)), Arrays.copyOf(new Object[]{strAsPhotoPassGlueText2}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView7.setContentDescription(str2);
            TextView textView8 = this.description;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("description");
                textView8 = null;
            }
            textView8.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.memory_maker_message_body_four)));
            TextView textView9 = this.body;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("body");
                textView9 = null;
            }
            textView9.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.memory_maker_activate_message)));
        }
        SimpleDateFormat simpleDateFormatE = getAppTimeZone().E();
        Date date = this.photoCaptureDate;
        if (date == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureDate");
            date = null;
        }
        String str3 = simpleDateFormatE.format(date);
        TextView textView10 = this.date;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("date");
            textView10 = null;
        }
        textView10.setText(str3);
        TextView textView11 = this.date;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("date");
        } else {
            textView = textView11;
        }
        textView.setContentDescription(str3);
    }

    private final void setUpObservers() {
        observableActivateEntitlement();
        com.disney.wdpro.photopasscommons.ext.d.b(this, getActivationViewModel().getActivationScreenInfo(), new AnonymousClass1(this));
    }

    private final void showErrorBanner(String errorMessage) {
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            getBannerHelper().showErrorBannerListener(errorMessage, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.photopasslib.activation.ui.EntitlementActivationFragment$showErrorBanner$1$1
                public void onErrorBannerDismiss(String tag) {
                }

                public void onErrorBannerRetry(String tag) {
                    this.this$0.startActivation();
                }
            }, activity, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startActivation() {
        EntitlementUI entitlementUI = this.entitlementUI;
        if (entitlementUI != null) {
            VistaRadialLoader vistaRadialLoader = this.progressSpinnerIndicator;
            Date date = null;
            if (vistaRadialLoader == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressSpinnerIndicator");
                vistaRadialLoader = null;
            }
            vistaRadialLoader.u();
            View view = this.progressSpinner;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressSpinner");
                view = null;
            }
            view.setVisibility(0);
            ActivationViewModel activationViewModel = getActivationViewModel();
            String entitlementId = entitlementUI.getEntitlementId();
            Date date2 = this.photoCaptureDate;
            if (date2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoCaptureDate");
            } else {
                date = date2;
            }
            if (activationViewModel.activateEntitlement(entitlementId, date) != null) {
                return;
            }
        }
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            PhotoPassBannerHelper.showErrorBanner$default(getBannerHelper(), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.pp_entitlement_not_supported)), activity, null, 4, null);
            Unit unit = Unit.INSTANCE;
        }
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setUpObservers();
        EntitlementUI validEntitlement = getValidEntitlement(getParameters().getEntitlements());
        this.entitlementUI = validEntitlement;
        if (validEntitlement == null || !(validEntitlement.getEntitlementType().isMemoryMaker() || validEntitlement.getEntitlementType().isOneWeekDLRMemoryMaker())) {
            i = R.layout.activate_one_day_entitlement;
        } else {
            Enum r15 = this.currentPark;
            if (r15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentPark");
                r15 = null;
            }
            i = WhenMappings.$EnumSwitchMapping$0[r15.ordinal()] == 1 ? R.layout.activate_dlr_multi_day_entitlement : R.layout.activate_mdx_multi_day_entitlement;
        }
        View viewInflate = inflater.inflate(i, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.baseView = viewInflate;
        if (i == R.layout.activate_one_day_entitlement) {
            if (viewInflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("baseView");
                viewInflate = null;
            }
            setOneDayView(viewInflate);
        } else if (i == R.layout.activate_dlr_multi_day_entitlement) {
            EntitlementUI entitlementUI = this.entitlementUI;
            if (entitlementUI != null) {
                if (viewInflate == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("baseView");
                    viewInflate = null;
                }
                setDLRMultiDay(entitlementUI, viewInflate);
            }
        } else if (i == R.layout.activate_mdx_multi_day_entitlement) {
            if (viewInflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("baseView");
                viewInflate = null;
            }
            buildCommonHeader(viewInflate);
        }
        View view = this.baseView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseView");
            view = null;
        }
        View viewFindViewById = view.findViewById(R.id.loading_spinner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.progressSpinner = viewFindViewById;
        View view2 = this.baseView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseView");
            view2 = null;
        }
        VistaRadialLoader vistaRadialLoaderFindViewById = view2.findViewById(R.id.loading_spinner_indicator);
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById, "findViewById(...)");
        VistaRadialLoader vistaRadialLoader = vistaRadialLoaderFindViewById;
        this.progressSpinnerIndicator = vistaRadialLoader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressSpinnerIndicator");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g((String) null, (com.disney.wdpro.support.radial_spinner.i) null, com.disney.wdpro.support.radial_spinner.h.MEDIUM, (com.disney.wdpro.support.radial_spinner.f) null, (com.disney.wdpro.support.radial_spinner.d) null, (Function0) null, (Function0) null, ProfilePreference.UPDATE_PROFILE_REQUEST_CODE, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("Loader", EntitlementActivationFragment.class.getSimpleName(), com.disney.wdpro.analytics.t.c.PHOTOPASS, (com.disney.wdpro.analytics.t.b) null, (Map) null, 24, (DefaultConstructorMarker) null));
        View view3 = this.baseView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseView");
            view3 = null;
        }
        View viewFindViewById2 = view3.findViewById(R.id.btn_redeem);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ((Button) viewFindViewById2).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.activation.ui.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                this.a.startActivation();
            }
        });
        View view4 = this.baseView;
        if (view4 != null) {
            return view4;
        }
        Intrinsics.throwUninitializedPropertyAccessException("baseView");
        return null;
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

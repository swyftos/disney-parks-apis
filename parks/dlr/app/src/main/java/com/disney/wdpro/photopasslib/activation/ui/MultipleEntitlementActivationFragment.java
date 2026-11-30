package com.disney.wdpro.photopasslib.activation.ui;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.dto.CBActivationDTO;
import com.disney.wdpro.photopass.services.dto.CBActivationDocument;
import com.disney.wdpro.photopasslib.ActivationParams;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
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

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 c2\u00020\u00012\u00020\u0002:\u0001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u0004R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010JR\u001c\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u001f0X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010;\u001a\u0004\b]\u0010^R\u001b\u0010b\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010;\u001a\u0004\ba\u0010\u001c¨\u0006d"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationAdapter$MultipleEntitlementActivationAdapterListener;", "<init>", "()V", "", "setUpObservers", "Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;", "activationScreenInfo", "setActivationDocumentInfo", "(Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;)V", "navigateBack", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "", "position", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "entitlementUI", "onItemClickListener", "(ILcom/disney/wdpro/photopasslib/domain/EntitlementUI;)V", "onPurchaseNewMMClickListener", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "servicesConfig", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "getServicesConfig", "()Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "setServicesConfig", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/commons/x;", "appTimeZone", "Lcom/disney/wdpro/commons/x;", "getAppTimeZone", "()Lcom/disney/wdpro/commons/x;", "setAppTimeZone", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/photopasslib/activation/ui/ActivationViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/photopasslib/activation/ui/ActivationViewModel;", "viewModel", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "currentPark", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "Ljava/util/Date;", "photoCaptureDate", "Ljava/util/Date;", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", PhotoPassDetailViewActivity.MEDIA_ITEM_UI, "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "Landroid/widget/TextView;", "headerTitle", "Landroid/widget/TextView;", "Landroid/widget/ImageView;", "headerCloseButton", "Landroid/widget/ImageView;", "Landroidx/recyclerview/widget/RecyclerView;", "multipleEntitlementRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationAdapter;", "multipleEntitlementActivationAdapter", "Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationAdapter;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "activateMultipleMMEntitlementContent", "Landroidx/constraintlayout/widget/ConstraintLayout;", "promptSubtitle", "", "entitlementUIList", "Ljava/util/List;", "Lcom/disney/wdpro/photopasslib/ActivationParams;", "parameters$delegate", "getParameters", "()Lcom/disney/wdpro/photopasslib/ActivationParams;", "parameters", "thirtyDayMMRange$delegate", "getThirtyDayMMRange", "thirtyDayMMRange", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultipleEntitlementActivationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipleEntitlementActivationFragment.kt\ncom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationFragment\n+ 2 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 3 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$1\n+ 4 PhotoPassExtensions.kt\ncom/disney/wdpro/photopasslib/ui/util/PhotoPassExtensionsUtils\n*L\n1#1,144:1\n23#2,3:145\n26#2:149\n23#3:148\n631#4,4:150\n*S KotlinDebug\n*F\n+ 1 MultipleEntitlementActivationFragment.kt\ncom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationFragment\n*L\n51#1:145,3\n51#1:149\n51#1:148\n67#1:150,4\n*E\n"})
public final class MultipleEntitlementActivationFragment extends com.disney.wdpro.commons.f implements MultipleEntitlementActivationAdapter.MultipleEntitlementActivationAdapterListener {
    private ConstraintLayout activateMultipleMMEntitlementContent;

    @Inject
    public com.disney.wdpro.commons.x appTimeZone;
    private PhotoPassPark currentPark;
    private List<EntitlementUI> entitlementUIList;
    private ImageView headerCloseButton;
    private TextView headerTitle;
    private MediaItemUI mediaItemUI;
    private MultipleEntitlementActivationAdapter multipleEntitlementActivationAdapter;
    private RecyclerView multipleEntitlementRecyclerView;
    private Date photoCaptureDate;
    private TextView promptSubtitle;

    @Inject
    public PhotoPassConfig servicesConfig;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.w
        public final Object invoke() {
            return MultipleEntitlementActivationFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: parameters$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parameters = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.x
        public final Object invoke() {
            return MultipleEntitlementActivationFragment.parameters_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: thirtyDayMMRange$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy thirtyDayMMRange = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.y
        public final Object invoke() {
            return MultipleEntitlementActivationFragment.thirtyDayMMRange_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationFragment;", "params", "Landroid/os/Bundle;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMultipleEntitlementActivationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipleEntitlementActivationFragment.kt\ncom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1#2:145\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MultipleEntitlementActivationFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            MultipleEntitlementActivationFragment multipleEntitlementActivationFragment = new MultipleEntitlementActivationFragment();
            multipleEntitlementActivationFragment.setArguments(params);
            return multipleEntitlementActivationFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.activation.ui.MultipleEntitlementActivationFragment$setUpObservers$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<CBActivationDocument, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, MultipleEntitlementActivationFragment.class, "setActivationDocumentInfo", "setActivationDocumentInfo(Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CBActivationDocument) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CBActivationDocument cBActivationDocument) {
            Intrinsics.checkNotNullParameter(cBActivationDocument, "p0");
            ((MultipleEntitlementActivationFragment) ((CallableReference) this).receiver).setActivationDocumentInfo(cBActivationDocument);
        }
    }

    private final ActivationParams getParameters() {
        return (ActivationParams) this.parameters.getValue();
    }

    private final String getThirtyDayMMRange() {
        return (String) this.thirtyDayMMRange.getValue();
    }

    private final ActivationViewModel getViewModel() {
        return (ActivationViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateBack() {
        getViewModel().navigateTo(EntitlementActivationNavigation.NavigateBack.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(MultipleEntitlementActivationFragment multipleEntitlementActivationFragment) {
        multipleEntitlementActivationFragment.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActivationParams parameters_delegate$lambda$0(MultipleEntitlementActivationFragment multipleEntitlementActivationFragment) {
        Parcelable parcelable;
        Bundle arguments = multipleEntitlementActivationFragment.getArguments();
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
    public final void setActivationDocumentInfo(CBActivationDocument activationScreenInfo) {
        TextView textView = this.headerTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerTitle");
            textView = null;
        }
        CBActivationDTO activation = activationScreenInfo.getActivation();
        textView.setText(activation != null ? activation.getTitle() : null);
        TextView textView2 = this.promptSubtitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promptSubtitle");
            textView2 = null;
        }
        CBActivationDTO activation2 = activationScreenInfo.getActivation();
        textView2.setText(activation2 != null ? activation2.getSubtitle() : null);
    }

    private final void setUpObservers() {
        com.disney.wdpro.photopasscommons.ext.d.b(this, getViewModel().getActivationScreenInfo(), new AnonymousClass1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String thirtyDayMMRange_delegate$lambda$0(MultipleEntitlementActivationFragment multipleEntitlementActivationFragment) {
        Bundle arguments = multipleEntitlementActivationFragment.getArguments();
        String string = arguments != null ? arguments.getString(EntitlementActivationActivity.ENTITLEMENT_DATE_MONTH_RANGE) : null;
        Intrinsics.checkNotNull(string);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActivationViewModel viewModel_delegate$lambda$0(MultipleEntitlementActivationFragment multipleEntitlementActivationFragment) {
        androidx.fragment.app.r rVarRequireActivity = multipleEntitlementActivationFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (ActivationViewModel) v1.f(rVarRequireActivity, multipleEntitlementActivationFragment.getViewModelFactory()).a(ActivationViewModel.class);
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
        this.mediaItemUI = getParameters().getMediaItem();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.entitlementUIList = PhotoPassExtensionsUtils.getValidEntitlements(getParameters().getEntitlements());
        return inflater.inflate(R.layout.activate_multiple_mm_entitlement, container, false);
    }

    @Override // com.disney.wdpro.photopasslib.activation.ui.MultipleEntitlementActivationAdapter.MultipleEntitlementActivationAdapterListener
    public void onItemClickListener(int position, @NotNull EntitlementUI entitlementUI) {
        Intrinsics.checkNotNullParameter(entitlementUI, "entitlementUI");
        getViewModel().navigateTo(new EntitlementActivationNavigation.NavigateToEntitlementActivation(entitlementUI));
    }

    @Override // com.disney.wdpro.photopasslib.activation.ui.MultipleEntitlementActivationAdapter.MultipleEntitlementActivationAdapterListener
    public void onPurchaseNewMMClickListener() {
        getViewModel().navigateTo(EntitlementActivationNavigation.NavigateToPurchaseFlow.INSTANCE);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R.id.entitlement_activation_custom_header_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.headerTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.entitlement_activation_custom_header_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.headerCloseButton = (ImageView) viewFindViewById2;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.activation_multiple_mm_entitlement_content);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.activateMultipleMMEntitlementContent = constraintLayoutFindViewById;
        View viewFindViewById3 = view.findViewById(R.id.prompt_for_multiple_entitlement_activation);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.promptSubtitle = (TextView) viewFindViewById3;
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.activation_multiple_mm_entitlement_recycler);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.multipleEntitlementRecyclerView = recyclerViewFindViewById;
        ImageView imageView = this.headerCloseButton;
        List<EntitlementUI> list = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerCloseButton");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.activation.ui.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.navigateBack();
            }
        });
        com.disney.wdpro.photopasscommons.ext.g.a(this, new Function0() { // from class: com.disney.wdpro.photopasslib.activation.ui.a0
            public final Object invoke() {
                return MultipleEntitlementActivationFragment.onViewCreated$lambda$1(this.a);
            }
        });
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PhotoPassPark photoPassPark = this.currentPark;
        if (photoPassPark == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentPark");
            photoPassPark = null;
        }
        this.multipleEntitlementActivationAdapter = new MultipleEntitlementActivationAdapter(context, photoPassPark, this);
        View view2 = this.multipleEntitlementRecyclerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multipleEntitlementRecyclerView");
            view2 = null;
        }
        view2.setLayoutManager(new LinearLayoutManager(view2.getContext(), 1, false));
        MultipleEntitlementActivationAdapter multipleEntitlementActivationAdapter = this.multipleEntitlementActivationAdapter;
        if (multipleEntitlementActivationAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multipleEntitlementActivationAdapter");
            multipleEntitlementActivationAdapter = null;
        }
        view2.setAdapter(multipleEntitlementActivationAdapter);
        SimpleDateFormat simpleDateFormatE = getAppTimeZone().E();
        Date date = this.photoCaptureDate;
        if (date == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureDate");
            date = null;
        }
        String str = simpleDateFormatE.format(date);
        MultipleEntitlementActivationAdapter multipleEntitlementActivationAdapter2 = this.multipleEntitlementActivationAdapter;
        if (multipleEntitlementActivationAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multipleEntitlementActivationAdapter");
            multipleEntitlementActivationAdapter2 = null;
        }
        List<EntitlementUI> list2 = this.entitlementUIList;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementUIList");
        } else {
            list = list2;
        }
        Intrinsics.checkNotNull(str);
        multipleEntitlementActivationAdapter2.setMultipleEntitlementItems(list, str, getThirtyDayMMRange());
        setUpObservers();
    }

    public final void setAppTimeZone(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.appTimeZone = xVar;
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

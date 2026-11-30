package com.disney.wdpro.photopasslib.ar_plus.lens.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.fragment.app.r;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBBackCtA;
import com.disney.wdpro.photopass.services.dto.CBLinkedText;
import com.disney.wdpro.photopass.services.dto.CBRestrictionsDescription;
import com.disney.wdpro.photopass.services.dto.CBRestrictionsDocument;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopasscommons.ext.g;
import com.disney.wdpro.photopasscommons.ext.i;
import com.disney.wdpro.photopasscommons.ext.o;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensViewModel;
import com.disney.wdpro.photopasslib.databinding.FragmentArPlusRestrictionsBinding;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.ui.NavigationType;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ARPlusRestrictionsFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "setUpListeners", "navigateBack", "setUpView", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "analytics", "sendAnalytics", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "sendOnBackButtonClickedAnalytics", "processLinkedText", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/databinding/FragmentArPlusRestrictionsBinding;", "binding$delegate", "Lcom/disney/wdpro/photopasscommons/ext/i;", "getBinding", "()Lcom/disney/wdpro/photopasslib/databinding/FragmentArPlusRestrictionsBinding;", "binding", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensViewModel;", "viewModel", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusRestrictionsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusRestrictionsFragment.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ARPlusRestrictionsFragment\n+ 2 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 3 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$1\n*L\n1#1,147:1\n23#2,3:148\n26#2:152\n23#3:151\n*S KotlinDebug\n*F\n+ 1 ARPlusRestrictionsFragment.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ARPlusRestrictionsFragment\n*L\n36#1:148,3\n36#1:152\n36#1:151\n*E\n"})
public final class ARPlusRestrictionsFragment extends f {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final i binding = g.b(this, ARPlusRestrictionsFragment$binding$2.INSTANCE);

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.a
        public final Object invoke() {
            return ARPlusRestrictionsFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ARPlusRestrictionsFragment.class, "binding", "getBinding()Lcom/disney/wdpro/photopasslib/databinding/FragmentArPlusRestrictionsBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ARPlusRestrictionsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ARPlusRestrictionsFragment;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ARPlusRestrictionsFragment newInstance() {
            return new ARPlusRestrictionsFragment();
        }

        private Companion() {
        }
    }

    private final FragmentArPlusRestrictionsBinding getBinding() {
        return (FragmentArPlusRestrictionsBinding) this.binding.c(this, $$delegatedProperties[0]);
    }

    private final ARPlusExploreLensViewModel getViewModel() {
        return (ARPlusExploreLensViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateBack() {
        sendOnBackButtonClickedAnalytics();
        getViewModel().navigateBack();
    }

    private final void processLinkedText() {
        CBRestrictionsDescription description;
        List<CBLinkedText> linkedTexts;
        String text;
        CBRestrictionsDocument restrictionsScreen = getViewModel().getExploreContent().getRestrictionsScreen();
        if (restrictionsScreen == null || (description = restrictionsScreen.getDescription()) == null || (linkedTexts = description.getLinkedTexts()) == null) {
            return;
        }
        for (final CBLinkedText cBLinkedText : linkedTexts) {
            String type = cBLinkedText.getType();
            if (Intrinsics.areEqual(type, NavigationType.DEEPLINK.getTypeName())) {
                String text2 = cBLinkedText.getText();
                if (text2 != null) {
                    TextView textView = getBinding().arPlusRestrictionsDetails;
                    Intrinsics.checkNotNullExpressionValue(textView, "arPlusRestrictionsDetails");
                    o.a(textView, text2, false, new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.b
                        public final Object invoke() {
                            return ARPlusRestrictionsFragment.processLinkedText$lambda$0$0$0(cBLinkedText, this);
                        }
                    });
                }
            } else if (Intrinsics.areEqual(type, NavigationType.URL.getTypeName()) && (text = cBLinkedText.getText()) != null) {
                TextView textView2 = getBinding().arPlusRestrictionsDetails;
                Intrinsics.checkNotNullExpressionValue(textView2, "arPlusRestrictionsDetails");
                o.a(textView2, text, false, new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.c
                    public final Object invoke() {
                        return ARPlusRestrictionsFragment.processLinkedText$lambda$0$1$0(cBLinkedText, this);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processLinkedText$lambda$0$0$0(CBLinkedText cBLinkedText, ARPlusRestrictionsFragment aRPlusRestrictionsFragment) {
        CBAnalytics analytics;
        String navigateTo = cBLinkedText.getNavigateTo();
        if (navigateTo != null && (analytics = cBLinkedText.getAnalytics()) != null) {
            aRPlusRestrictionsFragment.sendAnalytics(analytics);
            aRPlusRestrictionsFragment.getViewModel().navigateToRestrictionsWithDeeplink(navigateTo);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processLinkedText$lambda$0$1$0(CBLinkedText cBLinkedText, ARPlusRestrictionsFragment aRPlusRestrictionsFragment) {
        CBAnalytics analytics;
        String navigateTo = cBLinkedText.getNavigateTo();
        if (navigateTo != null && (analytics = cBLinkedText.getAnalytics()) != null) {
            aRPlusRestrictionsFragment.sendAnalytics(analytics);
            aRPlusRestrictionsFragment.getViewModel().navigateToRestrictionsWithUrl(navigateTo);
        }
        return Unit.INSTANCE;
    }

    private final void sendAnalytics(CBAnalytics analytics) {
        ((f) this).analyticsHelper.l(new m.a(analytics.getAction()).a(analytics.getData()).d());
    }

    private final void sendOnBackButtonClickedAnalytics() {
        CBBackCtA backCTA;
        CBAnalytics analytics;
        CBRestrictionsDocument restrictionsScreen = getViewModel().getExploreContent().getRestrictionsScreen();
        if (restrictionsScreen == null || (backCTA = restrictionsScreen.getBackCTA()) == null || (analytics = backCTA.getAnalytics()) == null) {
            return;
        }
        ((f) this).analyticsHelper.l(new m.a(analytics.getAction()).a(analytics.getData()).d());
    }

    private final void setUpListeners() {
        g.a(this, new Function0() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.d
            public final Object invoke() {
                return ARPlusRestrictionsFragment.setUpListeners$lambda$0(this.a);
            }
        });
        getBinding().arPlusRestrictionHeader.arPlusHeaderBackButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.navigateBack();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpListeners$lambda$0(ARPlusRestrictionsFragment aRPlusRestrictionsFragment) {
        aRPlusRestrictionsFragment.navigateBack();
        return Unit.INSTANCE;
    }

    private final void setUpView() {
        FragmentArPlusRestrictionsBinding binding = getBinding();
        CBRestrictionsDocument restrictionsScreen = getViewModel().getExploreContent().getRestrictionsScreen();
        if (restrictionsScreen != null) {
            TextView textView = binding.arPlusRestrictionsDetails;
            CBRestrictionsDescription description = restrictionsScreen.getDescription();
            textView.setText(description != null ? description.getText() : null);
            TextView textView2 = binding.arPlusRestrictionHeader.arPlusHeaderTitle;
            CBText screenTitle = restrictionsScreen.getScreenTitle();
            textView2.setText(screenTitle != null ? screenTitle.getText() : null);
            CBText screenTitle2 = restrictionsScreen.getScreenTitle();
            textView2.setContentDescription(screenTitle2 != null ? screenTitle2.getAccessibility() : null);
            processLinkedText();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ARPlusExploreLensViewModel viewModel_delegate$lambda$0(ARPlusRestrictionsFragment aRPlusRestrictionsFragment) {
        r rVarRequireActivity = aRPlusRestrictionsFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (ARPlusExploreLensViewModel) v1.f(rVarRequireActivity, aRPlusRestrictionsFragment.getViewModelFactory()).a(ARPlusExploreLensViewModel.class);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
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
        r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_ar_plus_restrictions, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        CBAnalytics screenAnalytics;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        setUpView();
        setUpListeners();
        r0.o0(getBinding().arPlusRestrictionHeader.arPlusHeaderTitle, true);
        CBRestrictionsDocument restrictionsScreen = getViewModel().getExploreContent().getRestrictionsScreen();
        if (restrictionsScreen != null && (screenAnalytics = restrictionsScreen.getScreenAnalytics()) != null) {
            sendAnalytics(screenAnalytics);
        }
        Context context = getContext();
        if (context == null || !com.disney.wdpro.photopasscommons.ext.b.b(context)) {
            return;
        }
        getBinding().arPlusRestrictionHeader.arPlusHeaderTitle.sendAccessibilityEvent(8);
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}

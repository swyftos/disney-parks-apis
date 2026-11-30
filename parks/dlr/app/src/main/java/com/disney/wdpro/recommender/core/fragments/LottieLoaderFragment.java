package com.disney.wdpro.recommender.core.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.databinding.LottieLoaderFragmentBinding;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.RecommenderAccessibilityUtils;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0014J\u000e\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\tJ\u0018\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u0007J\u0006\u0010$\u001a\u00020\u001aJ\u0006\u0010%\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006'"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "<init>", "()V", LottieLoaderFragment.ARG_LOADING_MESSAGE, "", LottieLoaderFragment.ARG_SHOW_WHITE_BACKGROUND, "", LottieLoaderFragment.ARG_TEXT_COLOR, "", "Ljava/lang/Integer;", "binding", "Lcom/disney/wdpro/recommender/databinding/LottieLoaderFragmentBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/LottieLoaderFragmentBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "inject", "provider", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "setTextColor", "color", "showLoading", "message", "onWhiteBackground", "hideLoading", "isLoadingVisible", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LottieLoaderFragment extends RecommenderBaseFragment {

    @NotNull
    public static final String ARG_LOADING_MESSAGE = "loadingMessage";

    @NotNull
    public static final String ARG_SHOW_WHITE_BACKGROUND = "showWhiteBackground";

    @NotNull
    public static final String ARG_TEXT_COLOR = "textColor";

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, LottieLoaderFragment$binding$2.INSTANCE);

    @Nullable
    private String loadingMessage;
    private boolean showWhiteBackground;

    @Nullable
    private Integer textColor;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(LottieLoaderFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/LottieLoaderFragmentBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment$Companion;", "", "<init>", "()V", "ARG_LOADING_MESSAGE", "", "ARG_SHOW_WHITE_BACKGROUND", "ARG_TEXT_COLOR", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ LottieLoaderFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final LottieLoaderFragment newInstance(@Nullable Bundle args) {
            LottieLoaderFragment lottieLoaderFragment = new LottieLoaderFragment();
            lottieLoaderFragment.setArguments(args);
            return lottieLoaderFragment;
        }

        private Companion() {
        }
    }

    private final LottieLoaderFragmentBinding getBinding() {
        return (LottieLoaderFragmentBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    public static /* synthetic */ void showLoading$default(LottieLoaderFragment lottieLoaderFragment, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        lottieLoaderFragment.showLoading(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLoading$lambda$0(LottieLoaderFragment lottieLoaderFragment) {
        if (lottieLoaderFragment.isVisible()) {
            RecommenderAccessibilityUtils.Companion companion = RecommenderAccessibilityUtils.INSTANCE;
            TextView textView = lottieLoaderFragment.getBinding().loaderText;
            Intrinsics.checkNotNullExpressionValue(textView, "loaderText");
            companion.requestAccessibilityFocus(textView);
        }
    }

    public final void hideLoading() {
        getBinding().loader.stop();
        getBinding().loaderText.setVisibility(8);
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        getBinding().loader.setVisibility(8);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    protected void inject(@NotNull RecommenderComponentProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.inject(provider);
        provider.getRecommenderComponent().inject(this);
    }

    public final boolean isLoadingVisible() {
        return getView() != null && getBinding().loader.getVisibility() == 0;
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.loadingMessage = arguments.getString(ARG_LOADING_MESSAGE, "");
            this.showWhiteBackground = arguments.getBoolean(ARG_SHOW_WHITE_BACKGROUND, true);
            this.textColor = Integer.valueOf(arguments.getInt(ARG_TEXT_COLOR, -1));
        }
        return inflater.inflate(R.layout.lottie_loader_fragment, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getBinding().loader.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i("", "", (Integer) null, 4, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.MEDIUM, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("RecommenderStackLoader", Reflection.getOrCreateKotlinClass(LottieLoaderFragment.class).getSimpleName(), com.disney.wdpro.analytics.t.c.MA, com.disney.wdpro.analytics.t.b.FULL, MapsKt.emptyMap()));
        hideLoading();
        String str = this.loadingMessage;
        if (str != null && str.length() > 0) {
            showLoading(str, this.showWhiteBackground);
        }
        Integer num = this.textColor;
        if (num != null && (iIntValue = num.intValue()) != -1) {
            setTextColor(iIntValue);
        }
        com.disney.wdpro.support.util.b.z(getBinding().loaderText, new String[]{this.loadingMessage});
    }

    public final void setTextColor(int color) {
        getBinding().loaderText.setTextColor(color);
    }

    public final void showLoading(@NotNull String message, boolean onWhiteBackground) {
        Intrinsics.checkNotNullParameter(message, "message");
        View view = getView();
        if (view != null) {
            view.setVisibility(0);
        }
        getBinding().loaderText.setVisibility(0);
        getBinding().loaderText.setText(message);
        if (onWhiteBackground) {
            getBinding().loaderText.setTextColor(getResources().getColor(R.color.hyperion_slate_900, null));
        }
        getBinding().loader.setVisibility(0);
        getBinding().loader.u();
        com.disney.wdpro.support.util.b.C(getBinding().loaderText, message);
        getBinding().loaderText.post(new Runnable() { // from class: com.disney.wdpro.recommender.core.fragments.f2
            @Override // java.lang.Runnable
            public final void run() {
                LottieLoaderFragment.showLoading$lambda$0(this.a);
            }
        });
    }
}

package com.disney.wdpro.opp.dine.mvvm.webpage.presentation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.webpage.di.MobileOrderWebPageSubcomponent;
import com.disney.wdpro.opp.dine.mvvm.webpage.presentation.MobileOrderWebPageFragment;
import com.disney.wdpro.opp.dine.mvvm.webpage.presentation.composable.WebViewComposableKt;
import com.disney.wdpro.opp.dine.mvvm.webpage.presentation.composable.WebViewComposableModel;
import com.disney.wdpro.support.anim.e;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.h;
import n1.i0;
import n1.j4;
import n1.m;
import n1.v4;
import n1.w;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sp.b;
import v1.v;
import x2.d0;
import xp.a;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 /2\u00020\u0001:\u00020/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001a\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R(\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001b\u0010.\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00063²\u0006\f\u00102\u001a\u0002018\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "scheme", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "overrideUrlLoading", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "context", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/disney/wdpro/opp/dine/mvvm/webpage/di/MobileOrderWebPageSubcomponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/webpage/di/MobileOrderWebPageSubcomponent;", "Lcom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageFragment$Listener;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageViewModel;", "viewModel", "Companion", "Listener", "Lcom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageViewModel$WebPageState;", "model", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderWebPageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderWebPageFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,162:1\n34#2,3:163\n37#2:167\n34#3:166\n70#4:168\n66#4,10:169\n77#4:221\n80#5,6:179\n87#5,3:194\n90#5,2:203\n94#5:220\n391#6,9:185\n400#6:205\n401#6,2:218\n4360#7,6:197\n1282#8,6:206\n1282#8,6:212\n85#9:222\n*S KotlinDebug\n*F\n+ 1 MobileOrderWebPageFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageFragment\n*L\n44#1:163,3\n44#1:167\n44#1:166\n89#1:168\n89#1:169,10\n89#1:221\n89#1:179,6\n89#1:194,3\n89#1:203,2\n89#1:220\n89#1:185,9\n89#1:205\n89#1:218,2\n89#1:197,6\n95#1:206,6\n103#1:212,6\n87#1:222\n*E\n"})
public final class MobileOrderWebPageFragment extends MobileOrderBaseFragment {

    @NotNull
    private static final String ARG_HEADER_TITLE = "ARG_HEADER_TITLE";

    @NotNull
    private static final String ARG_PURPOSE = "ARG_PURPOSE";

    @NotNull
    private static final String ARG_URL = "ARG_URL";

    @NotNull
    private static final String HTTPS_SCHEME = "https";

    @NotNull
    private static final String HTTP_SCHEME = "http";

    @NotNull
    private static final String MAILTO_SCHEME = "mailto";
    private static final int PURPOSE_TERMS_AND_CONDITIONS = 0;
    private static final int PURPOSE_URL = 1;

    @Nullable
    private MobileOrderWebPageSubcomponent component;

    @Nullable
    private Listener listener;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: l30.d
        public final Object invoke() {
            return MobileOrderWebPageFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderWebPageViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", MobileOrderWebPageFragment.ARG_PURPOSE, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, MobileOrderWebPageFragment.ARG_URL, MobileOrderWebPageFragment.ARG_HEADER_TITLE, "PURPOSE_TERMS_AND_CONDITIONS", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "PURPOSE_URL", "HTTP_SCHEME", "HTTPS_SCHEME", "MAILTO_SCHEME", "createNavigationEntryForTermsAndConditions", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "createNavigationEntryForUrl", "headerTitle", "url", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final FragmentNavigationEntry createNavigationEntryForTermsAndConditions() {
            Bundle bundle = new Bundle();
            bundle.putInt(MobileOrderWebPageFragment.ARG_PURPOSE, 0);
            MobileOrderWebPageFragment mobileOrderWebPageFragment = new MobileOrderWebPageFragment();
            mobileOrderWebPageFragment.setArguments(bundle);
            return new FragmentNavigationEntry.b(mobileOrderWebPageFragment).withAnimations(new e()).k();
        }

        @Nullable
        public final FragmentNavigationEntry createNavigationEntryForUrl(@Nullable String headerTitle, @Nullable String url) {
            Bundle bundle = new Bundle();
            bundle.putInt(MobileOrderWebPageFragment.ARG_PURPOSE, 1);
            bundle.putString(MobileOrderWebPageFragment.ARG_URL, url);
            bundle.putString(MobileOrderWebPageFragment.ARG_HEADER_TITLE, headerTitle);
            MobileOrderWebPageFragment mobileOrderWebPageFragment = new MobileOrderWebPageFragment();
            mobileOrderWebPageFragment.setArguments(bundle);
            return new FragmentNavigationEntry.b(mobileOrderWebPageFragment).withAnimations(new e()).k();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/webpage/presentation/MobileOrderWebPageFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "mobileOrderWebPageSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/webpage/di/MobileOrderWebPageSubcomponent;", "getMobileOrderWebPageSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/webpage/di/MobileOrderWebPageSubcomponent;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @Nullable
        MobileOrderWebPageSubcomponent getMobileOrderWebPageSubComponent();
    }

    private final MobileOrderWebPageViewModel getViewModel() {
        return (MobileOrderWebPageViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0(final MobileOrderWebPageFragment mobileOrderWebPageFragment, m mVar, int i) {
        m mVar2;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-760544725, i, -1, "com.disney.wdpro.opp.dine.mvvm.webpage.presentation.MobileOrderWebPageFragment.onCreateView.<anonymous>.<anonymous> (MobileOrderWebPageFragment.kt:86)");
            }
            v4 v4VarA = j4.a(mobileOrderWebPageFragment.getViewModel().getWebPageState(), (CoroutineContext) null, mVar, 0, 1);
            OppActionsActivity oppActions = mobileOrderWebPageFragment.getOppActions();
            if (oppActions != null) {
                String title = onCreateView$lambda$0$0$0(v4VarA).getTitle();
                if (title == null) {
                    title = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                oppActions.setHeaderTitle(title);
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            d0 d0VarI = q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = c.e(mVar, aVar);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            String url = onCreateView$lambda$0$0$0(v4VarA).getUrl();
            String content = onCreateView$lambda$0$0$0(v4VarA).getContent();
            String baseUrl = onCreateView$lambda$0$0$0(v4VarA).getBaseUrl();
            boolean zP = mVar.P(mobileOrderWebPageFragment);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new Function2() { // from class: l30.a
                    public final Object invoke(Object obj, Object obj2) {
                        return Boolean.valueOf(MobileOrderWebPageFragment.onCreateView$lambda$0$0$1$0$0(this.a, (WebView) obj, (WebResourceRequest) obj2));
                    }
                };
                mVar.G(objN);
            }
            Function2 function2 = (Function2) objN;
            boolean zP2 = mVar.P(mobileOrderWebPageFragment);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == m.a.a()) {
                objN2 = new Function2() { // from class: l30.b
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderWebPageFragment.onCreateView$lambda$0$0$1$1$0(this.a, (WebView) obj, (String) obj2);
                    }
                };
                mVar.G(objN2);
            }
            WebViewComposableKt.WebViewComposable(new WebViewComposableModel(url, baseUrl, content, function2, (Function2) objN2), mVar, 0);
            if (onCreateView$lambda$0$0$0(v4VarA).getLoading()) {
                mVar.s(-1862475498);
                mVar2 = mVar;
                b.b(androidx.compose.ui.graphics.i0.b.k(), a.d(), mVar2, 6);
            } else {
                mVar2 = mVar;
                mVar2.s(-1866859363);
            }
            mVar2.q();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final MobileOrderWebPageViewModel.WebPageState onCreateView$lambda$0$0$0(v4<MobileOrderWebPageViewModel.WebPageState> v4Var) {
        return (MobileOrderWebPageViewModel.WebPageState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateView$lambda$0$0$1$0$0(MobileOrderWebPageFragment mobileOrderWebPageFragment, WebView webView, WebResourceRequest webResourceRequest) {
        Intrinsics.checkNotNullParameter(webResourceRequest, "request");
        if (!mobileOrderWebPageFragment.overrideUrlLoading(webResourceRequest.getUrl().getScheme())) {
            return false;
        }
        mobileOrderWebPageFragment.startActivity(new Intent("android.intent.action.VIEW", webResourceRequest.getUrl()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$1$1$0(MobileOrderWebPageFragment mobileOrderWebPageFragment, WebView webView, String str) {
        mobileOrderWebPageFragment.getViewModel().onPageFinished();
        return Unit.INSTANCE;
    }

    private final boolean overrideUrlLoading(String scheme) {
        return Intrinsics.areEqual(scheme, HTTP_SCHEME) || Intrinsics.areEqual(scheme, HTTPS_SCHEME) || Intrinsics.areEqual(scheme, MAILTO_SCHEME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderWebPageViewModel viewModel_delegate$lambda$0(MobileOrderWebPageFragment mobileOrderWebPageFragment) {
        return (MobileOrderWebPageViewModel) v1.d(mobileOrderWebPageFragment, mobileOrderWebPageFragment.getViewModelFactory()).a(MobileOrderWebPageViewModel.class);
    }

    @NotNull
    public final k<MobileOrderWebPageViewModel> getViewModelFactory() {
        k<MobileOrderWebPageViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        MobileOrderWebPageSubcomponent mobileOrderWebPageSubComponent = listener != null ? listener.getMobileOrderWebPageSubComponent() : null;
        this.component = mobileOrderWebPageSubComponent;
        if (mobileOrderWebPageSubComponent != null) {
            mobileOrderWebPageSubComponent.inject(this);
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setContent(v.c(-760544725, true, new Function2() { // from class: l30.c
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderWebPageFragment.onCreateView$lambda$0$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(ARG_PURPOSE)) {
            return;
        }
        int i = arguments.getInt(ARG_PURPOSE);
        if (i == 0) {
            getViewModel().loadTermsAndConditions();
            return;
        }
        if (i != 1) {
            return;
        }
        MobileOrderWebPageViewModel viewModel = getViewModel();
        String string = arguments.getString(ARG_HEADER_TITLE, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = arguments.getString(ARG_URL, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        viewModel.loadWebPage(string, string2);
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderWebPageViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}

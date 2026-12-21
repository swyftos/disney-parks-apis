package co.ujet.android.clean.presentation.webpage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import co.ujet.android.R;
import co.ujet.android.api.lib.b;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.presentation.menu.MenuFragment;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.common.util.WebViewUtil;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.extensions.FragmentExtensionsKt$registerNavigationBarMenu$menuProvider$1;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.WebViewInstrumentation;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/clean/presentation/webpage/WebPageFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/clean/presentation/webpage/WebPageContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@Instrumented
@SourceDebugExtension({"SMAP\nWebPageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebPageFragment.kt\nco/ujet/android/clean/presentation/webpage/WebPageFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,352:1\n1#2:353\n477#3:354\n*S KotlinDebug\n*F\n+ 1 WebPageFragment.kt\nco/ujet/android/clean/presentation/webpage/WebPageFragment\n*L\n206#1:354\n*E\n"})
public final class WebPageFragment extends BaseFragment implements WebPageContract.View {
    public WebPageContract.Presenter e;
    public WebView f;
    public ViewGroup g;
    public ViewGroup h;
    public MenuItem i;
    public MenuItem j;
    public Locale k;
    public boolean l;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"Lco/ujet/android/clean/presentation/webpage/WebPageFragment$Companion;", "", "", "ARGS_FAQ_TYPE", "Ljava/lang/String;", "", "ICON_ALPHA_VALUE_127", "I", "ICON_ALPHA_VALUE_255", "TAG_FORMAT", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static String a() {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            return b.a(new Object[]{0}, 1, Locale.ENGLISH, "WebPageFragment", "format(...)");
        }
    }

    @Keep
    public WebPageFragment() {
    }

    public static final void a(WebPageFragment webPageFragment) {
        WebView webView = webPageFragment.f;
        if (webView != null) {
            boolean zCanGoBack = webView.canGoBack();
            MenuItem menuItem = webPageFragment.i;
            if (menuItem != null) {
                menuItem.setEnabled(zCanGoBack);
            }
        }
        MenuItem menuItem2 = webPageFragment.i;
        Drawable icon = menuItem2 != null ? menuItem2.getIcon() : null;
        int i = 127;
        if (icon != null) {
            MenuItem menuItem3 = webPageFragment.i;
            icon.setAlpha((menuItem3 == null || !menuItem3.isEnabled()) ? 127 : 255);
        }
        WebView webView2 = webPageFragment.f;
        if (webView2 != null) {
            boolean zCanGoForward = webView2.canGoForward();
            MenuItem menuItem4 = webPageFragment.j;
            if (menuItem4 != null) {
                menuItem4.setEnabled(zCanGoForward);
            }
        }
        MenuItem menuItem5 = webPageFragment.j;
        Drawable icon2 = menuItem5 != null ? menuItem5.getIcon() : null;
        if (icon2 == null) {
            return;
        }
        MenuItem menuItem6 = webPageFragment.j;
        if (menuItem6 != null && menuItem6.isEnabled()) {
            i = 255;
        }
        icon2.setAlpha(i);
    }

    @Override // co.ujet.android.clean.presentation.webpage.WebPageContract.View
    public final boolean E1() {
        WebView webView = this.f;
        return (webView == null || TextUtils.isEmpty(webView.getUrl())) ? false : true;
    }

    @Override // co.ujet.android.clean.presentation.webpage.WebPageContract.View
    public final void Y() {
        Intent intent = new Intent("android.intent.action.VIEW");
        WebView webView = this.f;
        intent.setData(Uri.parse(webView != null ? webView.getUrl() : null));
        startActivity(intent);
    }

    @Override // co.ujet.android.clean.presentation.webpage.WebPageContract.View
    public final void Z() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        WebView webView = this.f;
        intent.putExtra("android.intent.extra.TEXT", webView != null ? webView.getUrl() : null);
        WebView webView2 = this.f;
        intent.putExtra("android.intent.extra.SUBJECT", webView2 != null ? webView2.getTitle() : null);
        startActivity(Intent.createChooser(intent, getString(R.string.ujet_faq_menu_share_via)));
    }

    public final void b(View view) {
        view.post(new Runnable() { // from class: co.ujet.android.clean.presentation.webpage.WebPageFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WebPageFragment.b(this.f$0);
            }
        });
    }

    @Override // co.ujet.android.clean.presentation.webpage.WebPageContract.View
    public final void c(int i) {
        MenuFragment menuFragment = new MenuFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("menu_id", 0);
        menuFragment.setArguments(bundle);
        FragmentHelper.a(this, menuFragment, MenuFragment.Companion.a(0));
    }

    @Override // co.ujet.android.clean.presentation.webpage.WebPageContract.View
    public final void e0() {
        WebView webView = this.f;
        if (webView != null) {
            webView.reload();
        }
    }

    @Override // co.ujet.android.clean.presentation.webpage.WebPageContract.View
    public final void h() {
        getParentFragmentManager().popBackStack();
    }

    @Override // co.ujet.android.clean.presentation.webpage.WebPageContract.View
    public final void j0() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        WebView webView = this.f;
        clipboardManager.setPrimaryClip(ClipData.newPlainText("URL", webView != null ? webView.getUrl() : null));
        Toast.makeText(context, R.string.ujet_faq_url_copied, 1).show();
    }

    @Override // co.ujet.android.clean.presentation.webpage.WebPageContract.View
    public final void l1() {
        WebView webView;
        WebView webView2 = this.f;
        if (webView2 == null || !webView2.canGoForward() || (webView = this.f) == null) {
            return;
        }
        webView.goForward();
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        this.k = LocaleUtil.a(activity);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.l = arguments.getBoolean("faq_type", false);
        }
        UjetContext ujetContextM0 = m0();
        Intrinsics.checkNotNullParameter(activity, "context");
        LocalRepository localRepository = LocalRepository.getInstance(activity, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        boolean z = this.l;
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(activity, "context");
        this.e = new WebPagePresenter(this, ujetContextM0, localRepository, z, useCaseHandlerD, new GetCompany(Injection.d(activity)));
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (WebViewUtil.b(activity)) {
                Logger.f("Web view is disabled", new Object[0]);
                WebViewUtil.a(activity);
                return null;
            }
            layoutInflater.inflate(R.layout.ujet_fragment_faq, viewGroup, false);
            Locale locale = this.k;
            if (locale != null) {
                LocaleUtil.a((Context) activity, locale);
            }
        }
        View viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_faq, viewGroup, false);
        WebView webView = (WebView) viewInflate.findViewById(R.id.web_view);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebPageFragment$onCreateView$2$1(webView, this));
        this.f = webView;
        FancyButton fancyButton = (FancyButton) viewInflate.findViewById(R.id.ujet_contact_support_button);
        if (fancyButton != null) {
            UjetViewStyler.stylePrimaryButton(p0(), fancyButton);
            fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.webpage.WebPageFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WebPageFragment.a(this.f$0, view);
                }
            });
        }
        FancyButton fancyButton2 = (FancyButton) viewInflate.findViewById(R.id.ujet_more_topics_button);
        if (fancyButton2 != null) {
            UjetViewStyler.styleFlatButton(p0(), fancyButton2);
            UjetViewStyler.styleButtonIconColor(p0(), fancyButton2);
            fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.webpage.WebPageFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WebPageFragment.b(this.f$0, view);
                }
            });
        }
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.ujet_contact_support_footer);
        this.g = viewGroup2;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.still_need_help);
        if (textView != null) {
            UjetViewStyler.overrideTypeface(p0(), textView);
            UjetViewStyler.stylePrimaryText(p0(), textView);
        }
        this.h = (ViewGroup) viewInflate.findViewById(R.id.ujet_more_topics_footer);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.more_topics_text);
        if (textView2 != null) {
            UjetViewStyler.overrideTypeface(p0(), textView2);
            UjetViewStyler.stylePrimaryText(p0(), textView2);
        }
        ViewGroup viewGroup3 = this.h;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        UjetViewStyler.styleDialogBackground(ujetStyleP0, viewInflate);
        int i = R.menu.ujet_menu_faq;
        Function1<Menu, Unit> function1 = new Function1<Menu, Unit>() { // from class: co.ujet.android.clean.presentation.webpage.WebPageFragment$setupNavigationBarMenu$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Menu menu = (Menu) obj;
                Intrinsics.checkNotNullParameter(menu, "menu");
                this.a.i = menu.findItem(R.id.ujet_menu_item_faq_go_back);
                this.a.j = menu.findItem(R.id.ujet_menu_item_faq_go_forward);
                WebPageFragment.a(this.a);
                if (menu.size() >= 1) {
                    this.a.K(String.valueOf(menu.getItem(0).getTitle()));
                }
                return Unit.INSTANCE;
            }
        };
        Function1<Integer, Boolean> function2 = new Function1<Integer, Boolean>() { // from class: co.ujet.android.clean.presentation.webpage.WebPageFragment$setupNavigationBarMenu$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                boolean z;
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue == R.id.ujet_menu_item_faq_copy_link) {
                    WebPageContract.Presenter presenter = this.a.e;
                    if (presenter != null) {
                        WebPagePresenter webPagePresenter = (WebPagePresenter) presenter;
                        if (webPagePresenter.a.isActive()) {
                            webPagePresenter.a.j0();
                        }
                    }
                } else if (iIntValue == R.id.ujet_menu_item_faq_share) {
                    WebPageContract.Presenter presenter2 = this.a.e;
                    if (presenter2 != null) {
                        WebPagePresenter webPagePresenter2 = (WebPagePresenter) presenter2;
                        if (webPagePresenter2.a.isActive()) {
                            webPagePresenter2.a.Z();
                        }
                    }
                } else if (iIntValue == R.id.ujet_menu_item_faq_open_with) {
                    WebPageContract.Presenter presenter3 = this.a.e;
                    if (presenter3 != null) {
                        WebPagePresenter webPagePresenter3 = (WebPagePresenter) presenter3;
                        if (webPagePresenter3.a.isActive()) {
                            webPagePresenter3.a.Y();
                        }
                    }
                } else if (iIntValue == R.id.ujet_menu_item_faq_refresh) {
                    WebPageContract.Presenter presenter4 = this.a.e;
                    if (presenter4 != null) {
                        WebPagePresenter webPagePresenter4 = (WebPagePresenter) presenter4;
                        if (webPagePresenter4.a.isActive()) {
                            webPagePresenter4.a.e0();
                        }
                    }
                } else if (iIntValue == R.id.ujet_menu_item_faq_go_back) {
                    WebPageContract.Presenter presenter5 = this.a.e;
                    if (presenter5 != null) {
                        WebPagePresenter webPagePresenter5 = (WebPagePresenter) presenter5;
                        if (webPagePresenter5.a.isActive()) {
                            webPagePresenter5.a.w1();
                        }
                    }
                } else {
                    if (iIntValue != R.id.ujet_menu_item_faq_go_forward) {
                        if (iIntValue == 16908332) {
                            WebPageFragment webPageFragment = this.a;
                            if (webPageFragment.l) {
                                webPageFragment.getParentFragmentManager().popBackStack();
                            }
                            return Boolean.valueOf(z);
                        }
                        z = false;
                        return Boolean.valueOf(z);
                    }
                    WebPageContract.Presenter presenter6 = this.a.e;
                    if (presenter6 != null) {
                        WebPagePresenter webPagePresenter6 = (WebPagePresenter) presenter6;
                        if (webPagePresenter6.a.isActive()) {
                            webPagePresenter6.a.l1();
                        }
                    }
                }
                z = true;
                return Boolean.valueOf(z);
            }
        };
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(function1, "menuCallback");
        Intrinsics.checkNotNullParameter(function2, "itemSelectedCallback");
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "viewLifecycleOwner");
            FragmentExtensionsKt$registerNavigationBarMenu$menuProvider$1 fragmentExtensionsKt$registerNavigationBarMenu$menuProvider$1 = new FragmentExtensionsKt$registerNavigationBarMenu$menuProvider$1(i, function1, null, activity2, function2);
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.core.view.MenuHost");
            activity2.addMenuProvider(fragmentExtensionsKt$registerNavigationBarMenu$menuProvider$1, viewLifecycleOwner);
        }
        b(viewInflate);
        return viewInflate;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null && WebViewUtil.b(activity)) {
            Logger.f("Web view is disabled", new Object[0]);
            WebViewUtil.a(activity);
        } else {
            WebPageContract.Presenter presenter = this.e;
            if (presenter != null) {
                ((WebPagePresenter) presenter).a();
            }
        }
    }

    @Override // co.ujet.android.clean.presentation.webpage.WebPageContract.View
    public final void w1() {
        WebView webView;
        WebView webView2 = this.f;
        if (webView2 == null || !webView2.canGoBack() || (webView = this.f) == null) {
            return;
        }
        webView.goBack();
    }

    @Override // co.ujet.android.clean.presentation.webpage.WebPageContract.View
    public final void y(String str) {
        Intrinsics.checkNotNullParameter(str, "url");
        WebView webView = this.f;
        if (webView != null) {
            WebViewInstrumentation.loadUrl(webView, str);
        }
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(0);
    }

    public static final void b(final WebPageFragment webPageFragment) {
        Intrinsics.checkNotNullParameter(webPageFragment, "this$0");
        FragmentActivity activity = webPageFragment.getActivity();
        Toolbar toolbarFindViewById = activity != null ? activity.findViewById(R.id.toolbar) : null;
        if (toolbarFindViewById == null) {
            return;
        }
        Sequence sequenceFilter = SequencesKt.filter(ViewGroupKt.getChildren(toolbarFindViewById), new Function1<Object, Boolean>() { // from class: co.ujet.android.clean.presentation.webpage.WebPageFragment$handleKeyboardAccessibility$lambda$10$$inlined$filterIsInstance$1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(obj instanceof ActionMenuView);
            }
        });
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, (View) SequencesKt.last(ViewGroupKt.getChildren((ViewGroup) SequencesKt.last(sequenceFilter))), null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.webpage.WebPageFragment$handleKeyboardAccessibility$1$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                WebView webView = this.a.f;
                if (webView != null) {
                    webView.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, null, 246, null);
    }

    public static final void a(WebPageFragment webPageFragment, View view) {
        Intrinsics.checkNotNullParameter(webPageFragment, "this$0");
        WebPageContract.Presenter presenter = webPageFragment.e;
        if (presenter != null) {
            WebPagePresenter webPagePresenter = (WebPagePresenter) presenter;
            if (webPagePresenter.a.isActive()) {
                boolean z = webPagePresenter.g;
                WebPageContract.View view2 = webPagePresenter.a;
                if (z) {
                    view2.h();
                } else {
                    view2.c(0);
                }
            }
        }
    }

    public static final void b(WebPageFragment webPageFragment, View view) {
        Intrinsics.checkNotNullParameter(webPageFragment, "this$0");
        WebPageContract.Presenter presenter = webPageFragment.e;
        if (presenter != null) {
            WebPagePresenter webPagePresenter = (WebPagePresenter) presenter;
            if (webPagePresenter.a.isActive()) {
                boolean z = webPagePresenter.g;
                WebPageContract.View view2 = webPagePresenter.a;
                if (z) {
                    view2.h();
                } else {
                    view2.c(0);
                }
            }
        }
    }
}

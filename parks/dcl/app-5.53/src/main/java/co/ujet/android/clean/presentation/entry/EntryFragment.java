package co.ujet.android.clean.presentation.entry;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import co.ujet.android.R;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.audiblemessage.usecase.GetAudibleMessages;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.company.FaqSetting;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.clean.presentation.language.LanguageFragment;
import co.ujet.android.clean.presentation.menu.MenuFragment;
import co.ujet.android.clean.presentation.webpage.WebPageFragment;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.extensions.FragmentExtensionsKt;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import co.ujet.android.ui.util.StyleUtil;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/clean/presentation/entry/EntryFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/clean/presentation/entry/EntryContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nEntryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryFragment.kt\nco/ujet/android/clean/presentation/entry/EntryFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,317:1\n329#2,4:318\n1#3:322\n*S KotlinDebug\n*F\n+ 1 EntryFragment.kt\nco/ujet/android/clean/presentation/entry/EntryFragment\n*L\n105#1:318,4\n*E\n"})
public final class EntryFragment extends BaseFragment implements EntryContract.View {
    public EntryPresenter e;
    public TextView f;
    public FancyButton g;
    public String h;
    public boolean i;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/clean/presentation/entry/EntryFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public EntryFragment() {
    }

    public static final void a(final EntryFragment entryFragment) {
        Intrinsics.checkNotNullParameter(entryFragment, "this$0");
        FragmentActivity activity = entryFragment.getActivity();
        Toolbar toolbar = activity != null ? (Toolbar) activity.findViewById(R.id.toolbar) : null;
        if (toolbar == null) {
            return;
        }
        ActionMenuItemView actionMenuItemViewA = BaseFragment.a(toolbar, R.id.ujet_menu_item_entry_language);
        if (actionMenuItemViewA != null) {
            actionMenuItemViewA.setFocusable(true);
            actionMenuItemViewA.setFocusableInTouchMode(true);
            AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, actionMenuItemViewA, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.entry.EntryFragment$handleKeyboardAccessibility$1$1$1
                {
                    super(1);
                }

                public final Object invoke(Object obj) {
                    Intrinsics.checkNotNullParameter((View) obj, "it");
                    FancyButton fancyButton = this.a.g;
                    if (fancyButton != null) {
                        fancyButton.requestFocus();
                    }
                    return Boolean.TRUE;
                }
            }, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.entry.EntryFragment$handleKeyboardAccessibility$1$1$2
                {
                    super(1);
                }

                public final Object invoke(Object obj) {
                    Intrinsics.checkNotNullParameter((View) obj, "it");
                    EntryPresenter entryPresenter = this.a.e;
                    if (entryPresenter != null && entryPresenter.f.isActive()) {
                        entryPresenter.f.b0();
                    }
                    return Boolean.TRUE;
                }
            }, null, null, 214, null);
        }
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, entryFragment.g, null, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.entry.EntryFragment$handleKeyboardAccessibility$1$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                View view = this.a.a;
                if (view != null) {
                    view.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, 238, null);
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, entryFragment.a, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.entry.EntryFragment$handleKeyboardAccessibility$1$3
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                FancyButton fancyButton = this.a.g;
                if (fancyButton != null) {
                    fancyButton.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, null, null, null, 252, null);
    }

    @Override // co.ujet.android.clean.presentation.entry.EntryContract.View
    public final void C() {
        FancyButton fancyButton = this.g;
        if (fancyButton != null) {
            fancyButton.setEnabled(false);
        }
        FancyButton fancyButton2 = this.g;
        if (fancyButton2 != null) {
            fancyButton2.setIndicatorVisible(true);
        }
    }

    @Override // co.ujet.android.clean.presentation.entry.EntryContract.View
    public final void I(boolean z) {
        this.i = z;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.invalidateOptionsMenu();
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [android.content.Context, co.ujet.android.clean.presentation.UjetBaseActivity] */
    @Override // co.ujet.android.clean.presentation.entry.EntryContract.View
    public final ChooseLanguage M1() {
        FragmentActivity activity = getActivity();
        Locale locale = null;
        if (activity == null || !isAdded() || !(activity instanceof UjetBaseActivity)) {
            return null;
        }
        ?? r3 = (UjetBaseActivity) activity;
        Locale locale2 = r3.a;
        if (locale2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originLocale");
        } else {
            locale = locale2;
        }
        LocaleUtil.a((Context) r3, locale);
        Intrinsics.checkNotNullParameter(activity, "context");
        return new ChooseLanguage(Injection.i(activity));
    }

    public final void b(View view) {
        FancyButton fancyButton = (FancyButton) view.findViewById(R.id.next_button);
        if (fancyButton != null) {
            UjetViewStyler.stylePrimaryButton(p0(), fancyButton);
            fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.entry.EntryFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    EntryFragment.a(this.f$0, view2);
                }
            });
        } else {
            fancyButton = null;
        }
        this.g = fancyButton;
    }

    @Override // co.ujet.android.clean.presentation.entry.EntryContract.View
    public final void b0() {
        FragmentHelper.a(this, new LanguageFragment(), "LanguageFragment");
    }

    @Override // co.ujet.android.clean.presentation.entry.EntryContract.View
    public final void b1() {
        int i = R.string.ujet_error_server;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        String string = activity.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "activity.getString(errorStringId)");
        Toast.makeText((Context) activity, (CharSequence) string, 1).show();
    }

    @Override // co.ujet.android.clean.presentation.entry.EntryContract.View
    public final void d(String str) {
        FragmentManager fragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentTransaction fragmentTransactionDetach;
        FragmentTransaction fragmentTransactionAttach;
        Intrinsics.checkNotNullParameter(str, "languageCode");
        String[] stringArray = getResources().getStringArray(R.array.ujet_language_codes);
        Intrinsics.checkNotNullExpressionValue(stringArray, "resources.getStringArray…rray.ujet_language_codes)");
        String[] stringArray2 = getResources().getStringArray(R.array.ujet_language_names);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "resources.getStringArray…rray.ujet_language_names)");
        int length = stringArray.length;
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(stringArray[i], str)) {
                this.h = stringArray2[i];
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.invalidateOptionsMenu();
        }
        UjetBaseActivity activity2 = getActivity();
        if (activity2 == null || !(activity2 instanceof UjetBaseActivity) || !activity2.t(str) || (fragmentManager = getFragmentManager()) == null || (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) == null || (fragmentTransactionDetach = fragmentTransactionBeginTransaction.detach(this)) == null || (fragmentTransactionAttach = fragmentTransactionDetach.attach(this)) == null) {
            return;
        }
        fragmentTransactionAttach.commitAllowingStateLoss();
    }

    @Override // co.ujet.android.clean.presentation.entry.EntryContract.View
    public final void finish() {
        FragmentActivity activity;
        if (isAdded() && (activity = getActivity()) != null) {
            activity.finish();
        }
    }

    @Override // co.ujet.android.clean.presentation.entry.EntryContract.View
    public final void n() {
        MenuFragment menuFragment = new MenuFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("menu_id", 0);
        menuFragment.setArguments(bundle);
        FragmentHelper.a(this, menuFragment, MenuFragment.Companion.a(0));
    }

    @Override // co.ujet.android.clean.presentation.entry.EntryContract.View
    public final void o1() {
        FancyButton fancyButton = this.g;
        if (fancyButton != null) {
            fancyButton.setEnabled(true);
        }
        FancyButton fancyButton2 = this.g;
        if (fancyButton2 != null) {
            fancyButton2.setIndicatorVisible(false);
        }
        FancyButton fancyButton3 = this.g;
        if (fancyButton3 != null) {
            fancyButton3.setText(getString(R.string.ujet_common_next));
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            finish();
            return;
        }
        setRetainInstance(true);
        UjetContext ujetContextM0 = m0();
        Intrinsics.checkNotNullParameter(activity, "context");
        LocalRepository localRepository = LocalRepository.getInstance(activity, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(activity, "context");
        GetCompany getCompany = new GetCompany(Injection.d(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        ChooseLanguage chooseLanguage = new ChooseLanguage(Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        this.e = new EntryPresenter(ujetContextM0, localRepository, this, useCaseHandlerD, getCompany, chooseLanguage, new GetAudibleMessages(Injection.b(activity), Injection.i(activity)));
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_entry, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        ((LinearLayout) viewInflate.findViewById(R.id.entry_layout)).setBackgroundColor(p0().getPrimaryBackgroundColor());
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.company_name_background);
        this.f = (TextView) frameLayout.findViewById(R.id.company_name);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.company_logo);
        if (p0().getCompanyLogo() != null) {
            frameLayout.setVisibility(4);
            imageView.setVisibility(0);
            imageView.setImageDrawable(p0().getCompanyLogo());
        } else {
            frameLayout.setVisibility(0);
            frameLayout.setBackgroundColor(p0().getColorPrimary());
            TextView textView = this.f;
            if (textView != null) {
                UjetViewStyler.overrideTypeface(p0(), textView);
            }
            imageView.setVisibility(4);
        }
        u();
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.customer_support);
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(textView2, "customerSupportTextView");
        UjetViewStyler.overrideTypeface(ujetStyleP0, textView2);
        UjetViewStyler.stylePrimaryText(p0(), textView2);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.runs_on_ujet);
        UjetStyle ujetStyleP1 = p0();
        Intrinsics.checkNotNullExpressionValue(textView3, "runsOnUjetTextView");
        UjetViewStyler.overrideTypeface(ujetStyleP1, textView3);
        textView3.setTextColor(p0().getColorPrimary());
        b(viewInflate);
        if (Degrees.a(Degrees.a(getContext()))) {
            FrameLayout frameLayout2 = (FrameLayout) viewInflate.findViewById(R.id.company_name_container);
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "handleLandscapeOrientation$lambda$1");
            ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Context context = frameLayout2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            marginLayoutParams.height = (int) DesignUtil.dpToPx(context, 130);
            marginLayoutParams.topMargin = 0;
            frameLayout2.setLayoutParams(marginLayoutParams);
        }
        FragmentExtensionsKt.a(this, R.menu.ujet_menu_entry, new Function1<MenuItem, Unit>() { // from class: co.ujet.android.clean.presentation.entry.EntryFragment$setupNavigationBarMenu$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                CharSequence title;
                MenuItem menuItem = (MenuItem) obj;
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                menuItem.setTitle(this.a.h);
                menuItem.setEnabled(this.a.i);
                Context context2 = this.a.getContext();
                if (context2 != null) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Typeface typeFace = UjetStyle.INSTANCE.getInstance(context2, (co.ujet.android.modulemanager.entrypoints.configuration.Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(co.ujet.android.modulemanager.entrypoints.configuration.Configuration.class)).getTypeFace();
                    if (typeFace != null && (title = menuItem.getTitle()) != null && title.length() != 0) {
                        SpannableString spannableString = new SpannableString(menuItem.getTitle());
                        spannableString.setSpan(new StyleUtil.CustomTypefaceSpan(typeFace), 0, spannableString.length(), 0);
                        menuItem.setTitle(spannableString);
                    }
                }
                EntryFragment entryFragment = this.a;
                if (entryFragment.i) {
                    entryFragment.K(String.valueOf(menuItem.getTitle()));
                }
                return Unit.INSTANCE;
            }
        }, new Function1<Integer, Boolean>() { // from class: co.ujet.android.clean.presentation.entry.EntryFragment$setupNavigationBarMenu$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                boolean z;
                if (((Number) obj).intValue() == R.id.ujet_menu_item_entry_language) {
                    EntryPresenter entryPresenter = this.a.e;
                    if (entryPresenter != null && entryPresenter.f.isActive()) {
                        entryPresenter.f.b0();
                    }
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        return viewInflate;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f = null;
        this.g = null;
    }

    public final void onDetach() {
        super.onDetach();
        this.f = null;
        this.g = null;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        FragmentActivity activity;
        super.onResume();
        EntryPresenter entryPresenter = this.e;
        if (entryPresenter != null) {
            entryPresenter.a();
        }
        u();
        q0();
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        if (!accessibilityUtil.isBackButtonClicked() || (activity = getActivity()) == null) {
            return;
        }
        ArrayList<View> arrayList = new ArrayList<>();
        activity.findViewById(R.id.toolbar).findViewsWithText(arrayList, this.h, 1);
        if (arrayList.isEmpty()) {
            return;
        }
        View view = arrayList.get(0);
        Intrinsics.checkNotNullExpressionValue(view, "menuOutView[0]");
        Object systemService = activity.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        accessibilityUtil.setupInitialFocus((AccessibilityManager) systemService, view);
    }

    @Override // co.ujet.android.clean.presentation.entry.EntryContract.View
    public final void q() {
        FragmentHelper.a(this, new WebPageFragment(), WebPageFragment.Companion.a());
    }

    public final void q0() {
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: co.ujet.android.clean.presentation.entry.EntryFragment$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    EntryFragment.a(this.f$0);
                }
            });
        }
    }

    @Override // co.ujet.android.clean.presentation.entry.EntryContract.View
    public final void r(String str) {
        Intrinsics.checkNotNullParameter(str, "companyName");
        TextView textView = this.f;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    public static final void a(EntryFragment entryFragment, View view) {
        Company company;
        FaqSetting faqSettingE;
        String str;
        Intrinsics.checkNotNullParameter(entryFragment, "this$0");
        EntryPresenter entryPresenter = entryFragment.e;
        if (entryPresenter == null || !entryPresenter.f.isActive()) {
            return;
        }
        Company company2 = entryPresenter.h;
        if (company2 == null || company2.e() == null || (company = entryPresenter.h) == null || (faqSettingE = company.e()) == null || !faqSettingE.b() || !((str = entryPresenter.e.c) == null || str.length() == 0)) {
            entryPresenter.f.n();
        } else {
            entryPresenter.f.q();
        }
    }
}

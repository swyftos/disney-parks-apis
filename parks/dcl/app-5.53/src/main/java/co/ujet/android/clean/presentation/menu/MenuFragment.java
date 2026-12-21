package co.ujet.android.clean.presentation.menu;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.R;
import co.ujet.android.activity.UjetActivity;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.b;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.channel.ChannelFragment;
import co.ujet.android.app.channel.ChannelRouter;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.app.error.AlertDialogFragment;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.audiblemessage.usecase.GetAudibleMessages;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetMenu;
import co.ujet.android.clean.domain.menu.usecase.GetMenuPath;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import co.ujet.android.clean.domain.menu.usecase.SaveSelectedMenu;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.presentation.webpage.WebPageFragment;
import co.ujet.android.common.util.VoipAvailability;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.extensions.FragmentExtensionsKt;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.picker.Picker;
import co.ujet.android.ui.picker.PickerSettings;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/clean/presentation/menu/MenuFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/clean/presentation/menu/MenuContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMenuFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuFragment.kt\nco/ujet/android/clean/presentation/menu/MenuFragment\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,398:1\n26#2:399\n26#2:400\n11102#3:401\n11437#3,3:402\n*S KotlinDebug\n*F\n+ 1 MenuFragment.kt\nco/ujet/android/clean/presentation/menu/MenuFragment\n*L\n47#1:399\n81#1:400\n289#1:401\n289#1:402,3\n*E\n"})
public final class MenuFragment extends BaseFragment implements MenuContract.View {
    public static final /* synthetic */ int n = 0;
    public Picker e;
    public FancyButton f;
    public TextView g;
    public MenuPresenter h;
    public boolean i;
    public boolean j;
    public Menu[] k = new Menu[0];
    public int l;
    public ActionMenuItemView m;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0004¨\u0006\u000e"}, d2 = {"Lco/ujet/android/clean/presentation/menu/MenuFragment$Companion;", "", "", "ARGS_FAQ_STATUS", "Ljava/lang/String;", "ARGS_FETCH_AUDIBLE_MESSAGES", "ARGS_MENU_ID", "", "REQUEST_CODE_ALERT_RESPONSE", "I", "TAG", "TAG_FORMAT", "UJET_MENU", "UJET_PICKER_SELECTED_POSITION", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static String a(int i) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            return b.a(new Object[]{Integer.valueOf(i)}, 1, Locale.ENGLISH, "MenuFragment_%d", "format(...)");
        }
    }

    @Keep
    public MenuFragment() {
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final void E() {
        FancyButton fancyButton = this.f;
        if (fancyButton != null) {
            fancyButton.setEnabled(false);
        }
        FancyButton fancyButton2 = this.f;
        if (fancyButton2 != null) {
            fancyButton2.setIndicatorVisible(true);
        }
        int i = R.string.ujet_common_loading;
        Picker picker = this.e;
        if (picker != null) {
            picker.setVisibility(4);
        }
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(i);
        }
        TextView textView2 = this.g;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(0);
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final void F(boolean z) {
        ActionMenuItemView actionMenuItemView;
        View view;
        FancyButton fancyButton;
        FancyButton fancyButton2 = this.f;
        if (fancyButton2 != null) {
            fancyButton2.setEnabled(z);
        }
        FancyButton fancyButton3 = this.f;
        if (fancyButton3 != null) {
            fancyButton3.setIndicatorVisible(!z);
        }
        if (!z || (actionMenuItemView = this.m) == null || actionMenuItemView.isFocused() || (view = this.a) == null || view.isFocused() || (fancyButton = this.f) == null) {
            return;
        }
        fancyButton.requestFocus();
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final void K0() {
        if (isActive() && getParentFragmentManager().findFragmentByTag("AlertDialogFragment") == null) {
            String string = getString(R.string.ujet_menu_disabled);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_menu_disabled)");
            AlertDialogFragment.Companion.a("MenuFragment", 1000, string, true).show(getParentFragmentManager(), "AlertDialogFragment");
        }
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final void O1() {
        ChannelFragment channelFragment = new ChannelFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("fetch_menu_details", false);
        channelFragment.setArguments(bundle);
        FragmentHelper.a(this, channelFragment, "ChannelFragment");
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final void W0() {
        FragmentActivity activity;
        String string = getString(R.string.ujet_error_server);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_error_server)");
        if (isActive() && (activity = getActivity()) != null) {
            Toast.makeText((Context) activity, (CharSequence) string, 1).show();
        }
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final void a(String str, Bundle bundle) {
        MenuPresenter menuPresenter;
        Intrinsics.checkNotNullParameter(str, "requestKey");
        Intrinsics.checkNotNullParameter(bundle, "result");
        if (Intrinsics.areEqual("MenuFragment", str)) {
            int i = bundle.getInt("request_code");
            int i2 = bundle.getInt("result_code");
            if (i == 1000) {
                if ((i2 == -1 || i2 == 0) && (menuPresenter = this.h) != null) {
                    menuPresenter.d.finish();
                }
            }
        }
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final void c(int i) {
        MenuFragment menuFragment = new MenuFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("menu_id", i);
        menuFragment.setArguments(bundle);
        FragmentHelper.a(this, menuFragment, Companion.a(i));
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final void e() {
        FragmentActivity activity = getActivity();
        Intent intent = activity != null ? activity.getIntent() : null;
        if (intent == null) {
            return;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
        startActivity(intent);
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final void finish() {
        FragmentActivity activity;
        if (isActive() && (activity = getActivity()) != null) {
            activity.finish();
        }
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final void h() {
        getParentFragmentManager().popBackStack();
    }

    @Override // co.ujet.android.app.common.BaseFragment, co.ujet.android.clean.presentation.BaseView
    public final boolean isActive() {
        return isAdded() && !isStateSaved();
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final void l(String str) {
        Intrinsics.checkNotNullParameter(str, "title");
        L(str);
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            finish();
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i2 = arguments.getInt("menu_id", 0);
            this.i = arguments.getBoolean("faq_status", false);
            this.j = arguments.getBoolean("fetch_audible_messages", false);
            i = i2;
        } else {
            i = 0;
        }
        Configuration configurationA = Configuration.Companion.a();
        UjetContext ujetContextM0 = m0();
        Intrinsics.checkNotNullParameter(activity, "context");
        LocalRepository localRepository = LocalRepository.getInstance(activity, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        UploadRepository uploadRepositoryP = Injection.p(activity);
        Intrinsics.checkNotNullParameter(activity, "context");
        GetCompany getCompany = new GetCompany(Injection.d(activity));
        ApiManager apiManagerL0 = l0();
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(activity, "context");
        GetMenus getMenus = new GetMenus(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetMenuPath getMenuPath = new GetMenuPath(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetSelectedMenu getSelectedMenu = new GetSelectedMenu(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        ChannelRouter channelRouter = new ChannelRouter(this, activity, configurationA, ujetContextM0, localRepository, uploadRepositoryP, getCompany, apiManagerL0, useCaseHandlerD, getMenus, getMenuPath, getSelectedMenu, new ChooseLanguage(Injection.i(activity)), Injection.e(activity));
        Parcelable[] parcelableArray = bundle != null ? bundle.getParcelableArray("UJET_MENU") : null;
        Menu[] menuArr = parcelableArray instanceof Menu[] ? (Menu[]) parcelableArray : null;
        if (menuArr == null) {
            menuArr = new Menu[0];
        }
        this.k = menuArr;
        this.l = bundle != null ? bundle.getInt("ujet_picker_selected_position") : 0;
        Configuration configurationA2 = Configuration.Companion.a();
        UjetContext ujetContextM1 = m0();
        Intrinsics.checkNotNullParameter(activity, "context");
        LocalRepository localRepository2 = LocalRepository.getInstance(activity, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository2, "getInstance(context, provideConfiguration())");
        boolean z = this.i;
        boolean z2 = this.j;
        UseCaseHandler useCaseHandlerD2 = Injection.d();
        Intrinsics.checkNotNullParameter(activity, "context");
        GetCompany getCompany2 = new GetCompany(Injection.d(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetMenu getMenu = new GetMenu(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetMenus getMenus2 = new GetMenus(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetSelectedMenu getSelectedMenu2 = new GetSelectedMenu(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        SaveSelectedMenu saveSelectedMenu = new SaveSelectedMenu(Injection.k(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        MenuPresenter menuPresenter = new MenuPresenter(configurationA2, ujetContextM1, localRepository2, this, i, z, z2, useCaseHandlerD2, getCompany2, getMenu, getMenus2, getSelectedMenu2, saveSelectedMenu, new GetAudibleMessages(Injection.b(activity), Injection.i(activity)), Injection.e(activity), channelRouter, this.k, this.l);
        this.h = menuPresenter;
        channelRouter.a(menuPresenter);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_single_choice, viewGroup, false);
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        UjetViewStyler.styleFragmentBackground(ujetStyleP0, viewInflate);
        Picker picker = (Picker) viewInflate.findViewById(R.id.picker);
        this.e = picker;
        if (picker != null) {
            picker.setOnClickItemPickerListener(new Picker.PickerItemClickListener() { // from class: co.ujet.android.clean.presentation.menu.MenuFragment.onCreateView.1
                @Override // co.ujet.android.ui.picker.Picker.PickerItemClickListener
                public final String getLanguageCode(String str) {
                    return null;
                }

                @Override // co.ujet.android.ui.picker.Picker.PickerItemClickListener
                public final void onCenterItemChanged(int i) {
                    MenuFragment menuFragment = MenuFragment.this;
                    menuFragment.l = i;
                    MenuPresenter menuPresenter = menuFragment.h;
                    if (menuPresenter != null) {
                        menuPresenter.u = i;
                    }
                }

                @Override // co.ujet.android.ui.picker.Picker.PickerItemClickListener
                public final void onItemClickPicker(int i, int i2, String str) {
                    Intrinsics.checkNotNullParameter(str, "valueResult");
                    MenuFragment menuFragment = MenuFragment.this;
                    MenuPresenter menuPresenter = menuFragment.h;
                    if (menuPresenter != null) {
                        menuPresenter.u = i2;
                    }
                    FancyButton fancyButton = menuFragment.f;
                    if (fancyButton != null) {
                        fancyButton.requestFocus();
                    }
                }
            });
        }
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.title_view);
        TextView textView4 = null;
        if (textView3 != null) {
            UjetViewStyler.overrideTypeface(p0(), textView3);
            UjetViewStyler.stylePrimaryText(p0(), textView3);
            textView3.setText(getString(R.string.ujet_menu_title));
            textView = textView3;
        } else {
            textView = null;
        }
        TextView textView5 = (TextView) viewInflate.findViewById(R.id.description);
        if (textView5 != null) {
            UjetViewStyler.overrideTypeface(p0(), textView5);
            UjetViewStyler.styleSecondaryText(p0(), textView5);
            textView5.setText(getString(R.string.ujet_menu_description));
            textView2 = textView5;
        } else {
            textView2 = null;
        }
        FancyButton fancyButton = (FancyButton) viewInflate.findViewById(R.id.next_button);
        if (fancyButton != null) {
            fancyButton.setText(getString(R.string.ujet_common_next));
            UjetViewStyler.stylePrimaryButton(p0(), fancyButton);
            fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.menu.MenuFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MenuFragment.a(this.f$0, view);
                }
            });
        } else {
            fancyButton = null;
        }
        this.f = fancyButton;
        TextView textView6 = (TextView) viewInflate.findViewById(R.id.state);
        if (textView6 != null) {
            UjetViewStyler.styleSecondaryText(p0(), textView6);
            UjetViewStyler.overrideTypeface(p0(), textView6);
            textView4 = textView6;
        }
        this.g = textView4;
        Picker picker2 = this.e;
        if (picker2 != null) {
            picker2.setNestedScrollable(true);
        }
        Picker picker3 = this.e;
        if (picker3 != null) {
            picker3.registerGlobalLayoutListener((RelativeLayout) viewInflate.findViewById(R.id.main_container), textView, textView2, this.f, this.e, Degrees.a(Degrees.a(getContext())));
        }
        FragmentExtensionsKt.a(this, R.menu.ujet_menu_exit, new Function1<MenuItem, Unit>() { // from class: co.ujet.android.clean.presentation.menu.MenuFragment.onCreateView.4
            public final Object invoke(Object obj) {
                MenuItem menuItem = (MenuItem) obj;
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                MenuFragment menuFragment = MenuFragment.this;
                String strValueOf = String.valueOf(menuItem.getTitle());
                int i = MenuFragment.n;
                menuFragment.K(strValueOf);
                return Unit.INSTANCE;
            }
        }, new Function1<Integer, Boolean>() { // from class: co.ujet.android.clean.presentation.menu.MenuFragment.onCreateView.5
            public final Object invoke(Object obj) {
                boolean z;
                if (((Number) obj).intValue() == R.id.ujet_menu_item_exit) {
                    MenuFragment.this.finish();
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
    public final void onDestroy() {
        super.onDestroy();
        MenuPresenter menuPresenter = this.h;
        if (menuPresenter != null) {
            menuPresenter.p.D.removeCallbacksAndMessages(null);
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        Picker picker = this.e;
        if (picker != null) {
            picker.clearResources();
        }
        this.e = null;
        this.f = null;
        this.g = null;
    }

    public final void onPause() {
        ChannelRouter channelRouter;
        Activity activity;
        super.onPause();
        MenuPresenter menuPresenter = this.h;
        if (menuPresenter == null || (activity = (channelRouter = menuPresenter.p).b) == null) {
            return;
        }
        channelRouter.s.b(activity);
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        super.onResume();
        MenuPresenter menuPresenter = this.h;
        if (menuPresenter != null) {
            menuPresenter.p.b();
        }
        q0();
    }

    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putParcelableArray("UJET_MENU", this.k);
        bundle.putInt("ujet_picker_selected_position", this.l);
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final void p() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Toast.makeText((Context) activity, R.string.ujet_menu_updated_alert, 1).show();
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final void q() {
        WebPageFragment webPageFragment = new WebPageFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("faq_type", true);
        webPageFragment.setArguments(bundle);
        String strA = WebPageFragment.Companion.a();
        FragmentManager fragmentManager = getFragmentManager();
        if (!isAdded() || fragmentManager == null) {
            return;
        }
        fragmentManager.beginTransaction().add(R.id.fragment_container, webPageFragment, strA).addToBackStack(getTag()).setTransition(4097).commitAllowingStateLoss();
    }

    public final void q0() {
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: co.ujet.android.clean.presentation.menu.MenuFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MenuFragment.a(this.f$0);
                }
            });
        }
        AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, this.a, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.menu.MenuFragment$handleKeyboardAccessibility$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                Picker picker = this.a.e;
                if (picker != null) {
                    picker.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, null, null, null, 252, null);
    }

    public static final void a(final MenuFragment menuFragment) {
        Intrinsics.checkNotNullParameter(menuFragment, "this$0");
        FragmentActivity activity = menuFragment.getActivity();
        Toolbar toolbar = activity != null ? (Toolbar) activity.findViewById(R.id.toolbar) : null;
        if (toolbar == null) {
            return;
        }
        ActionMenuItemView actionMenuItemViewA = BaseFragment.a(toolbar, R.id.ujet_menu_item_exit);
        menuFragment.m = actionMenuItemViewA;
        AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, actionMenuItemViewA, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.menu.MenuFragment$handleKeyboardAccessibility$1$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                Picker picker = this.a.e;
                if (picker != null) {
                    picker.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.menu.MenuFragment$handleKeyboardAccessibility$1$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                this.a.finish();
                return Boolean.TRUE;
            }
        }, null, null, 214, null);
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final boolean a(double d) {
        VoipAvailability voipAvailability;
        UjetActivity activity = getActivity();
        if (activity == null || !(activity instanceof UjetActivity) || (voipAvailability = activity.n) == null) {
            return true;
        }
        return voipAvailability.a(d);
    }

    public static final void a(MenuFragment menuFragment, View view) {
        Menu menu;
        Intrinsics.checkNotNullParameter(menuFragment, "this$0");
        MenuPresenter menuPresenter = menuFragment.h;
        if (menuPresenter != null) {
            Menu[] menuArr = menuPresenter.t;
            int length = menuArr != null ? menuArr.length : 0;
            int i = menuPresenter.u;
            if (length <= i || i < 0) {
                menuPresenter.b();
            } else {
                if (menuArr == null || (menu = menuArr[i]) == null) {
                    return;
                }
                menuPresenter.v = i;
                menuPresenter.b(menu);
            }
        }
    }

    @Override // co.ujet.android.clean.presentation.menu.MenuContract.View
    public final void a(Menu[] menuArr, int i) {
        Intrinsics.checkNotNullParameter(menuArr, "menus");
        this.k = menuArr;
        ArrayList arrayList = new ArrayList(menuArr.length);
        for (Menu menu : menuArr) {
            String name = menu.getName();
            menu.isLeafMenu();
            arrayList.add(new MenuListItem(name));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = ((MenuListItem) it.next()).a;
            Intrinsics.checkNotNullExpressionValue(str, "item.name");
            arrayList2.add(str);
        }
        PickerSettings pickerSettingsBuild = new PickerSettings.Builder().withBackgroundColor(p0().getPickerBackgroundColor()).withItems(arrayList2, i).build();
        Picker picker = this.e;
        if (picker != null) {
            picker.setSettings(pickerSettingsBuild, this.f);
            UjetViewStyler.stylePickerView(p0(), picker);
            picker.setVisibility(0);
        }
        TextView textView = this.g;
        if (textView == null) {
            return;
        }
        textView.setVisibility(4);
    }
}

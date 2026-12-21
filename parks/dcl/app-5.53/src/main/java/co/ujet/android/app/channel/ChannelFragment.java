package co.ujet.android.app.channel;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import co.ujet.android.activity.UjetActivity;
import co.ujet.android.api.ApiManager;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.chat.MarkdownUtil;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.app.error.AlertDialogFragment;
import co.ujet.android.app.loadingstate.ChannelType;
import co.ujet.android.app.loadingstate.LoadingStateFragment;
import co.ujet.android.app.loadingstate.LoadingStatePresenter;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.audiblemessage.usecase.GetAudibleMessages;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetMenuPath;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import co.ujet.android.clean.domain.menu.usecase.SaveSelectedMenu;
import co.ujet.android.clean.entity.common.Quadruple;
import co.ujet.android.clean.entity.menu.Channels;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.channel.Channel;
import co.ujet.android.clean.entity.menu.channel.ChatChannel;
import co.ujet.android.clean.entity.menu.channel.EmailChannel;
import co.ujet.android.clean.entity.menu.channel.ExternalDeflectionLinks;
import co.ujet.android.clean.entity.menu.channel.InstantCallChannel;
import co.ujet.android.clean.entity.menu.channel.PstnCallChannel;
import co.ujet.android.clean.entity.menu.channel.ScheduledCallChannel;
import co.ujet.android.clean.entity.menu.channel.VoicemailChannel;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.common.util.TimeUtil;
import co.ujet.android.common.util.VoipAvailability;
import co.ujet.android.commons.domain.ExternalDeflectionLink;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.extensions.FragmentExtensionsKt;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.ui.R;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import cx.ujet.android.markdown.widgets.MarkdownTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lco/ujet/android/app/channel/ChannelFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/app/channel/ChannelContract$View;", "Lco/ujet/android/app/channel/LoadingStateInteractor;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nChannelFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelFragment.kt\nco/ujet/android/app/channel/ChannelFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Locale.kt\nandroidx/core/text/LocaleKt\n*L\n1#1,709:1\n1#2:710\n33#3:711\n*S KotlinDebug\n*F\n+ 1 ChannelFragment.kt\nco/ujet/android/app/channel/ChannelFragment\n*L\n603#1:711\n*E\n"})
public final class ChannelFragment extends BaseFragment implements ChannelContract.View, LoadingStateInteractor {
    public static final /* synthetic */ int j = 0;
    public ChannelPresenter e;
    public TextView f;
    public MarkdownTextView g;
    public LinearLayout h;
    public int i;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"Lco/ujet/android/app/channel/ChannelFragment$Companion;", "", "", "ARGS_IS_LEAF_MENU", "Ljava/lang/String;", "", "REQUEST_CODE_ALERT_RESPONSE", "I", "RESOURCE_NOT_FOUND", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ChannelType.values().length];
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[4] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[3] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    @Keep
    public ChannelFragment() {
    }

    @Override // co.ujet.android.app.channel.ChannelContract.View
    public final String F(String str) {
        List listSplit$default;
        List listReversed;
        Context context = getContext();
        if (context != null) {
            Locale localeA = LocaleUtil.a(context);
            Intrinsics.checkNotNullExpressionValue(localeA, "getCurrentLocale(context)");
            if (TextUtils.getLayoutDirectionFromLocale(localeA) == 1) {
                if (str == null || (listSplit$default = StringsKt.split$default(str, new String[]{" / "}, false, 0, 6, (Object) null)) == null || (listReversed = listSplit$default.reversed()) == null) {
                    return null;
                }
                return CollectionsKt.joinToString$default(listReversed, " / ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            }
        }
        return str;
    }

    public final StateListDrawable O(boolean z) {
        int pickerBackgroundColor;
        int channelBorderColor;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ujet_channel_button_stroke);
        float buttonRadius = p0().getButtonRadius();
        if (z) {
            pickerBackgroundColor = p0().getDisabledChannelViewColor();
            channelBorderColor = p0().getDisabledChannelViewColor();
        } else {
            pickerBackgroundColor = p0().getPickerBackgroundColor();
            channelBorderColor = p0().getChannelBorderColor();
        }
        return DesignUtil.getStateListDrawable(DesignUtil.createRoundedRectangleDrawable(pickerBackgroundColor, channelBorderColor, dimensionPixelSize, buttonRadius), DesignUtil.createRoundedRectangleDrawable(p0().getColorPrimary(), p0().getChannelBorderColor(), dimensionPixelSize, buttonRadius));
    }

    @Override // co.ujet.android.app.channel.ChannelContract.View
    public final void a(String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "requestKey");
        Intrinsics.checkNotNullParameter(bundle, "result");
        if (Intrinsics.areEqual("ChannelFragment", str)) {
            int i = bundle.getInt("request_code");
            int i2 = bundle.getInt("result_code");
            if (i == 1000 && i2 == -1) {
                ChannelPresenter channelPresenter = this.e;
                if (channelPresenter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    channelPresenter = null;
                }
                if (channelPresenter.e.isActive()) {
                    channelPresenter.e.finish();
                }
            }
        }
    }

    @Override // co.ujet.android.app.channel.ChannelContract.View
    public final void e() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            Intent intent = activity.getIntent();
            activity.finish();
            startActivity(intent);
        }
    }

    @Override // co.ujet.android.app.channel.ChannelContract.View
    public final void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            activity.finish();
        }
    }

    @Override // co.ujet.android.app.channel.ChannelContract.View
    public final void g() {
        String string = getString(co.ujet.android.R.string.ujet_menu_disabled);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_menu_disabled)");
        if (isAdded()) {
            AlertDialogFragment.Companion.a("ChannelFragment", 1000, string, true).show(getParentFragmentManager(), "AlertDialogFragment");
        }
    }

    @Override // co.ujet.android.app.channel.ChannelContract.View
    public final void o(int i) {
        String string;
        String str;
        ChannelPresenter channelPresenter = this.e;
        if (channelPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            channelPresenter = null;
        }
        if (channelPresenter.c()) {
            return;
        }
        int i2 = co.ujet.android.R.id.ujet_channel_instant_call;
        View view = getView();
        View viewFindViewById = view != null ? view.findViewById(co.ujet.android.R.id.channels_container) : null;
        View viewFindViewById2 = viewFindViewById != null ? viewFindViewById.findViewById(i2) : null;
        TextView textView = viewFindViewById2 != null ? (TextView) viewFindViewById2.findViewById(co.ujet.android.R.id.channel_description) : null;
        if (textView == null) {
            return;
        }
        String string2 = "";
        if (i >= 0) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                string = getString(co.ujet.android.R.string.ujet_channel_menu_waiting_time, new Object[]{TimeUtil.a(activity, i)});
                str = "getString(R.string.ujet_…aiting_time, waitTimeStr)";
            }
            textView.setText(string2);
        }
        string = getString(co.ujet.android.R.string.ujet_channel_menu_waiting_time, new Object[]{""});
        str = "getString(R.string.ujet_…el_menu_waiting_time, \"\")";
        Intrinsics.checkNotNullExpressionValue(string, str);
        string2 = HtmlCompat.fromHtml(string, 0).toString();
        textView.setText(string2);
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        Context applicationContext = activity != null ? activity.getApplicationContext() : null;
        if (applicationContext == null) {
            return;
        }
        Bundle arguments = getArguments();
        boolean z = arguments != null ? arguments.getBoolean("fetch_menu_details", false) : false;
        FragmentActivity activity2 = getActivity();
        Configuration configurationA = Configuration.Companion.a();
        UjetContext ujetContextM0 = m0();
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        LocalRepository localRepository = LocalRepository.getInstance(applicationContext, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        UploadRepository uploadRepositoryP = Injection.p(applicationContext);
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        GetCompany getCompany = new GetCompany(Injection.d(applicationContext));
        ApiManager apiManagerL0 = l0();
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        GetMenus getMenus = new GetMenus(Injection.k(applicationContext), Injection.i(applicationContext));
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        GetMenuPath getMenuPath = new GetMenuPath(Injection.k(applicationContext), Injection.i(applicationContext));
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        GetSelectedMenu getSelectedMenu = new GetSelectedMenu(Injection.k(applicationContext), Injection.i(applicationContext));
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        ChannelRouter channelRouter = new ChannelRouter(this, activity2, configurationA, ujetContextM0, localRepository, uploadRepositoryP, getCompany, apiManagerL0, useCaseHandlerD, getMenus, getMenuPath, getSelectedMenu, new ChooseLanguage(Injection.i(applicationContext)), Injection.e(applicationContext));
        Configuration configurationA2 = Configuration.Companion.a();
        UjetContext ujetContextM1 = m0();
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        LocalRepository localRepository2 = LocalRepository.getInstance(applicationContext, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository2, "getInstance(context, provideConfiguration())");
        ApiManager apiManagerL1 = l0();
        UseCaseHandler useCaseHandlerD2 = Injection.d();
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        GetCompany getCompany2 = new GetCompany(Injection.d(applicationContext));
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        GetMenus getMenus2 = new GetMenus(Injection.k(applicationContext), Injection.i(applicationContext));
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        GetMenuPath getMenuPath2 = new GetMenuPath(Injection.k(applicationContext), Injection.i(applicationContext));
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        GetSelectedMenu getSelectedMenu2 = new GetSelectedMenu(Injection.k(applicationContext), Injection.i(applicationContext));
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        GetAudibleMessages getAudibleMessages = new GetAudibleMessages(Injection.b(applicationContext), Injection.i(applicationContext));
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        ChannelPresenter channelPresenter = new ChannelPresenter(configurationA2, ujetContextM1, localRepository2, apiManagerL1, this, useCaseHandlerD2, getCompany2, getMenus2, getMenuPath2, getSelectedMenu2, getAudibleMessages, new SaveSelectedMenu(Injection.k(applicationContext)), this, z, channelRouter);
        this.e = channelPresenter;
        channelRouter.a(channelPresenter);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(co.ujet.android.R.layout.ujet_fragment_channels, viewGroup, false);
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        UjetViewStyler.styleFragmentBackground(ujetStyleP0, viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(co.ujet.android.R.id.title_view);
        this.f = textView;
        if (textView != null) {
            UjetViewStyler.overrideTypeface(p0(), textView);
            UjetViewStyler.stylePrimaryText(p0(), textView);
            textView.setText(getString(co.ujet.android.R.string.ujet_channel_title));
            u(true);
            textView.setVisibility(4);
        }
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(co.ujet.android.R.id.channels_container);
        linearLayout.setVisibility(4);
        this.h = linearLayout;
        MarkdownTextView markdownTextViewFindViewById = viewInflate.findViewById(co.ujet.android.R.id.description);
        this.g = markdownTextViewFindViewById;
        if (markdownTextViewFindViewById != null) {
            markdownTextViewFindViewById.setGravity(1);
            UjetViewStyler.overrideTypeface(p0(), markdownTextViewFindViewById);
            UjetViewStyler.styleSecondaryText(p0(), markdownTextViewFindViewById);
            markdownTextViewFindViewById.setText(co.ujet.android.R.string.ujet_channel_description);
            markdownTextViewFindViewById.setVisibility(4);
        }
        FragmentExtensionsKt.a(this, co.ujet.android.R.menu.ujet_menu_exit, new Function1<MenuItem, Unit>() { // from class: co.ujet.android.app.channel.ChannelFragment.onCreateView.4
            public final Object invoke(Object obj) {
                MenuItem menuItem = (MenuItem) obj;
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                ChannelFragment channelFragment = ChannelFragment.this;
                String strValueOf = String.valueOf(menuItem.getTitle());
                int i = ChannelFragment.j;
                channelFragment.K(strValueOf);
                return Unit.INSTANCE;
            }
        }, new Function1<Integer, Boolean>() { // from class: co.ujet.android.app.channel.ChannelFragment.onCreateView.5
            public final Object invoke(Object obj) {
                boolean z;
                if (((Number) obj).intValue() == co.ujet.android.R.id.ujet_menu_item_exit) {
                    ChannelFragment.this.finish();
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        if (Degrees.a(Degrees.a(getContext()))) {
            ScrollView scrollView = (ScrollView) viewInflate.findViewById(co.ujet.android.R.id.channel_list_view);
            Context context = scrollView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            int iDpToPx = (int) DesignUtil.dpToPx(context, 50);
            Context context2 = scrollView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            scrollView.setPadding(iDpToPx, 0, (int) DesignUtil.dpToPx(context2, 50), 0);
        }
        return viewInflate;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroy() {
        ChannelPresenter channelPresenter = this.e;
        if (channelPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            channelPresenter = null;
        }
        channelPresenter.o.D.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f = null;
        this.g = null;
        this.h = null;
    }

    public final void onPause() {
        super.onPause();
        ChannelPresenter channelPresenter = this.e;
        if (channelPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            channelPresenter = null;
        }
        ChannelRouter channelRouter = channelPresenter.o;
        Activity activity = channelRouter.b;
        if (activity != null) {
            channelRouter.s.b(activity);
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        super.onResume();
        String string = getString(co.ujet.android.R.string.ujet_common_support);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_common_support)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String upperCase = string.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        L(upperCase);
        ChannelPresenter channelPresenter = this.e;
        if (channelPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            channelPresenter = null;
        }
        channelPresenter.o.b();
        q0();
    }

    @Override // co.ujet.android.app.channel.ChannelContract.View
    public final void p() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            Toast.makeText((Context) activity, co.ujet.android.R.string.ujet_menu_updated_alert, 1).show();
        }
    }

    @Override // co.ujet.android.app.channel.ChannelContract.View
    public final void q(int i) {
        String string;
        String str;
        int i2 = co.ujet.android.R.id.ujet_channel_chat;
        View view = getView();
        View viewFindViewById = view != null ? view.findViewById(co.ujet.android.R.id.channels_container) : null;
        View viewFindViewById2 = viewFindViewById != null ? viewFindViewById.findViewById(i2) : null;
        TextView textView = viewFindViewById2 != null ? (TextView) viewFindViewById2.findViewById(co.ujet.android.R.id.channel_description) : null;
        if (textView == null) {
            return;
        }
        String string2 = "";
        if (i >= 0) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                string = getString(co.ujet.android.R.string.ujet_channel_menu_waiting_time, new Object[]{TimeUtil.a(activity, i)});
                str = "getString(R.string.ujet_…aiting_time, waitTimeStr)";
            }
            textView.setText(string2);
        }
        string = getString(co.ujet.android.R.string.ujet_channel_menu_waiting_time, new Object[]{""});
        str = "getString(R.string.ujet_…el_menu_waiting_time, \"\")";
        Intrinsics.checkNotNullExpressionValue(string, str);
        string2 = HtmlCompat.fromHtml(string, 0).toString();
        textView.setText(string2);
    }

    public final void q0() {
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: co.ujet.android.app.channel.ChannelFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ChannelFragment.a(this.f$0);
                }
            });
        }
    }

    public final void u(boolean z) {
        TextView textView = this.f;
        ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (z) {
            if (layoutParams2 != null) {
                layoutParams2.addRule(15);
            }
        } else if (layoutParams2 != null) {
            layoutParams2.removeRule(15);
        }
        TextView textView2 = this.f;
        if (textView2 == null) {
            return;
        }
        textView2.setLayoutParams(layoutParams2);
    }

    @Override // co.ujet.android.app.channel.ChannelContract.View
    public final void y() {
        String string = getString(co.ujet.android.R.string.ujet_error_insufficient_data_connectivity);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…icient_data_connectivity)");
        if (isAdded()) {
            AlertDialogFragment.Companion.a("ChannelFragment", 1000, string, true).show(getParentFragmentManager(), "AlertDialogFragment");
        }
    }

    public static final void a(final ChannelFragment channelFragment) {
        Intrinsics.checkNotNullParameter(channelFragment, "this$0");
        FragmentActivity activity = channelFragment.getActivity();
        Toolbar toolbar = activity != null ? (Toolbar) activity.findViewById(co.ujet.android.R.id.toolbar) : null;
        if (toolbar == null) {
            return;
        }
        ActionMenuItemView actionMenuItemViewA = BaseFragment.a(toolbar, co.ujet.android.R.id.ujet_menu_item_exit);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, actionMenuItemViewA, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.channel.ChannelFragment$handleKeyboardAccessibility$1$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                View childAt;
                Intrinsics.checkNotNullParameter((View) obj, "it");
                LinearLayout linearLayout = this.a.h;
                if (linearLayout != null && (childAt = linearLayout.getChildAt(0)) != null) {
                    childAt.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.channel.ChannelFragment$handleKeyboardAccessibility$1$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                this.a.finish();
                return Boolean.TRUE;
            }
        }, null, null, 214, null);
        LinearLayout linearLayout = channelFragment.h;
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, linearLayout != null ? linearLayout.getChildAt(0) : null, null, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.channel.ChannelFragment$handleKeyboardAccessibility$1$3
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
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, channelFragment.a, new Function1<View, Boolean>() { // from class: co.ujet.android.app.channel.ChannelFragment$handleKeyboardAccessibility$1$4
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                View childAt;
                Intrinsics.checkNotNullParameter((View) obj, "it");
                LinearLayout linearLayout2 = this.a.h;
                if (linearLayout2 != null && (childAt = linearLayout2.getChildAt(0)) != null) {
                    childAt.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, null, null, null, 252, null);
    }

    @Override // co.ujet.android.app.channel.ChannelContract.View
    public final boolean a(double d) {
        UjetActivity activity = getActivity();
        if (activity == null || !isAdded()) {
            return true;
        }
        if (!(activity instanceof UjetActivity)) {
            return false;
        }
        VoipAvailability voipAvailability = activity.n;
        return voipAvailability != null ? voipAvailability.a(d) : true;
    }

    @Override // co.ujet.android.app.channel.LoadingStateInteractor
    public final void a(GetMenus.ResponseValue responseValue) {
        Intrinsics.checkNotNullParameter(responseValue, "response");
        LoadingStateFragment loadingStateFragment = (LoadingStateFragment) getParentFragmentManager().findFragmentByTag("LoadingStateFragment");
        if (loadingStateFragment != null) {
            Intrinsics.checkNotNullParameter(responseValue, "response");
            LoadingStatePresenter loadingStatePresenter = loadingStateFragment.h;
            if (loadingStatePresenter != null) {
                loadingStatePresenter.a(responseValue);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01bf  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(Quadruple quadruple, boolean z, boolean z2, final Channel channel, final ExternalDeflectionLink externalDeflectionLink) {
        StateListDrawable stateListDrawable;
        StateListDrawable stateListDrawable2;
        Drawable drawable;
        Drawable.ConstantState constantState;
        Context context = getContext();
        if (context != null && isAdded()) {
            View view = getView();
            LinearLayout linearLayout = view != null ? (LinearLayout) view.findViewById(co.ujet.android.R.id.channels_container) : null;
            if (linearLayout == null) {
                return;
            }
            View viewInflate = LayoutInflater.from(context).inflate(co.ujet.android.R.layout.ujet_channel_list_item, (ViewGroup) null);
            ImageView imageView = (ImageView) viewInflate.findViewById(co.ujet.android.R.id.channel_icon);
            TextView textView = (TextView) viewInflate.findViewById(co.ujet.android.R.id.channel_name);
            TextView textView2 = (TextView) viewInflate.findViewById(co.ujet.android.R.id.channel_description);
            Integer num = (Integer) quadruple.a;
            if (num != null) {
                int iIntValue = num.intValue();
                Integer num2 = (Integer) quadruple.b;
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    String str = (String) quadruple.c;
                    String str2 = (String) quadruple.d;
                    viewInflate.setId(iIntValue);
                    viewInflate.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.channel.ChannelFragment$$ExternalSyntheticLambda2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ChannelFragment.a(channel, this, externalDeflectionLink, view2);
                        }
                    });
                    viewInflate.setVisibility(0);
                    if (channel != null) {
                        Context context2 = getContext();
                        if (context2 == null || (drawable = ContextCompat.getDrawable(context2, iIntValue2)) == null || (constantState = drawable.getConstantState()) == null) {
                            stateListDrawable2 = null;
                        } else {
                            Drawable drawableNewDrawable = constantState.newDrawable();
                            Intrinsics.checkNotNullExpressionValue(drawableNewDrawable, "originConstantState.newDrawable()");
                            Drawable drawableNewDrawable2 = constantState.newDrawable();
                            Intrinsics.checkNotNullExpressionValue(drawableNewDrawable2, "originConstantState.newDrawable()");
                            drawableNewDrawable2.setColorFilter(new PorterDuffColorFilter(p0().getChannelIconColor(), PorterDuff.Mode.SRC_ATOP));
                            stateListDrawable2 = DesignUtil.getStateListDrawable(drawableNewDrawable, drawableNewDrawable2);
                        }
                        imageView.setImageDrawable(stateListDrawable2);
                    } else {
                        imageView.setImageResource(iIntValue2);
                    }
                    imageView.setVisibility(ResizeTextAccessibilityUtil.INSTANCE.getFontAndDisplaySize(context) >= 2.75f ? 8 : 0);
                    if (str == null || str.length() == 0) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(str);
                        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(textView, "channelName");
                        accessibilityUtil.addButtonRole(textView);
                        textView.setVisibility(0);
                    }
                    if (str2 == null || str2.length() == 0) {
                        textView2.setVisibility(8);
                    } else {
                        textView2.setText(str2);
                        textView2.setVisibility(0);
                    }
                    UjetStyle ujetStyleP0 = p0();
                    Intrinsics.checkNotNullExpressionValue(textView, "channelName");
                    UjetViewStyler.overrideTypeface(ujetStyleP0, textView);
                    UjetStyle ujetStyleP1 = p0();
                    Intrinsics.checkNotNullExpressionValue(textView2, "channelDescription");
                    UjetViewStyler.overrideTypeface(ujetStyleP1, textView2);
                    if (!z || z2) {
                        if (channel instanceof InstantCallChannel) {
                            ChannelPresenter channelPresenter = this.e;
                            if (channelPresenter == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                                channelPresenter = null;
                            }
                            if (channelPresenter.c()) {
                                viewInflate.setBackground(O(true));
                                viewInflate.setClickable(false);
                                textView.setTextColor(p0().getDisabledTextColor());
                                textView2.setText(getString(co.ujet.android.R.string.ujet_error_insufficient_data_connectivity));
                                textView2.setTextColor(p0().getDisabledTextColor());
                            } else {
                                viewInflate.setBackground(O(false));
                                viewInflate.setClickable(true);
                                textView.setTextColor(DesignUtil.getColorStateList(p0().getColorPrimary(), DesignUtil.getColor(context, R.color.ujet_white)));
                                UjetViewStyler.styleSecondaryText(p0(), textView2);
                            }
                        } else {
                            viewInflate.setBackground(O(false));
                            viewInflate.setClickable(true);
                            textView.setTextColor(DesignUtil.getColorStateList(p0().getColorPrimary(), DesignUtil.getColor(context, R.color.ujet_white)));
                            UjetViewStyler.styleSecondaryText(p0(), textView2);
                        }
                        stateListDrawable = null;
                    } else {
                        viewInflate.setBackground(O(true));
                        viewInflate.setClickable(false);
                        textView.setTextColor(p0().getDisabledTextColor());
                        textView2.setTextColor(p0().getTextLoadingViewColor());
                        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ujet_channel_button_stroke);
                        float buttonRadius = p0().getButtonRadius();
                        stateListDrawable = DesignUtil.getStateListDrawable(DesignUtil.createRoundedRectangleDrawable(p0().getTextLoadingViewColor(), p0().getTextLoadingViewColor(), dimensionPixelSize, buttonRadius), DesignUtil.createRoundedRectangleDrawable(p0().getTextFocusBackgroundColor(), p0().getPickerSeparatorColor(), dimensionPixelSize, buttonRadius));
                    }
                    textView2.setBackground(stateListDrawable);
                    ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.setMargins(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.ujet_channel_list_view_bottom_margin));
                    linearLayout.addView(viewInflate, layoutParams2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(Channel channel, ChannelFragment channelFragment, ExternalDeflectionLink externalDeflectionLink, View view) {
        Object[] objArr;
        List listH;
        Channels channels;
        Intrinsics.checkNotNullParameter(channelFragment, "this$0");
        ArrayList arrayListA = null;
        ChannelPresenter channelPresenter = null;
        arrayListA = null;
        if (channel != null) {
            ChannelPresenter channelPresenter2 = channelFragment.e;
            if (channelPresenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                channelPresenter = channelPresenter2;
            }
            channelPresenter.a(channel);
            return;
        }
        if (externalDeflectionLink != null) {
            ChannelPresenter channelPresenter3 = channelFragment.e;
            if (channelPresenter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                channelPresenter3 = null;
            }
            channelPresenter3.getClass();
            Intrinsics.checkNotNullParameter(externalDeflectionLink, "externalDeflectionLink");
            channelPresenter3.a(channelPresenter3.q);
            Menu menu = channelPresenter3.q;
            String recordingOption = menu != null ? menu.getRecordingOption() : null;
            if (recordingOption != null && recordingOption.length() != 0) {
                Intrinsics.areEqual("record_ask_user", recordingOption);
            }
            ChannelRouter channelRouter = channelPresenter3.o;
            Menu menu2 = channelPresenter3.q;
            if (menu2 != null && (channels = menu2.getChannels()) != null) {
                arrayListA = channels.a(channelPresenter3.r);
            }
            if (arrayListA != null && (!arrayListA.isEmpty()) && arrayListA.size() == 1) {
                Channel channel2 = (Channel) arrayListA.get(0);
                if ((channel2 instanceof ExternalDeflectionLinks) && (listH = ((ExternalDeflectionLinks) channel2).h()) != null && listH.size() == 1) {
                    objArr = true;
                } else {
                    objArr = false;
                }
            } else {
                objArr = false;
            }
            boolean z = channelPresenter3.u && objArr == true;
            channelRouter.getClass();
            Intrinsics.checkNotNullParameter(externalDeflectionLink, "externalDeflectionLink");
            channelRouter.i.b(channelRouter.j, new GetMenus.RequestValues(false, channelRouter.d.c, true), new ChannelRouter$getCachedRootMenus$1(channelRouter));
            String url = externalDeflectionLink.getUrl();
            if (url == null || url.length() == 0) {
                return;
            }
            Logger.b("start external deflection links", new Object[0]);
            channelRouter.v = z;
            channelRouter.b(url, externalDeflectionLink.getDeflectionType());
        }
    }

    @Override // co.ujet.android.app.channel.ChannelContract.View
    public final void a(ChannelType channelType) {
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        LoadingStateFragment loadingStateFragment = new LoadingStateFragment();
        Bundle bundle = new Bundle();
        bundle.putString("channel_type", channelType.name());
        loadingStateFragment.setArguments(bundle);
        FragmentHelper.a(this, loadingStateFragment, "LoadingStateFragment");
    }

    @Override // co.ujet.android.app.channel.ChannelContract.View
    public final void a(String str, String str2) {
        TextView textView;
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            if (str != null && (textView = this.f) != null) {
                textView.setText(str);
            }
            TextView textView2 = this.g;
            if (textView2 != null) {
                UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
                ujetViewStyler.styleRemoteChatText(p0(), textView2);
                UjetViewStyler.styleRemoteChatLinkText$default(ujetViewStyler, p0(), textView2, false, 4, null);
                if (str2 != null) {
                    List list = MarkdownUtil.a;
                    Context applicationContext = activity.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
                    MarkdownUtil.a(applicationContext, textView2, str2, "after_hours", false, 88);
                }
            }
        }
    }

    @Override // co.ujet.android.app.channel.ChannelContract.View
    public final void a(ArrayList arrayList, boolean z, boolean z2, final boolean z3) {
        Quadruple quadruple;
        Intrinsics.checkNotNullParameter(arrayList, "enabledChannels");
        Context context = getContext();
        if (context != null && isAdded()) {
            View view = getView();
            final LinearLayout linearLayout = view != null ? (LinearLayout) view.findViewById(co.ujet.android.R.id.channels_container) : null;
            if (linearLayout == null) {
                return;
            }
            linearLayout.removeAllViews();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Channel channel = (Channel) it.next();
                if (channel.getIsEnabled()) {
                    if (channel instanceof ExternalDeflectionLinks) {
                        List<ExternalDeflectionLink> listH = ((ExternalDeflectionLinks) channel).h();
                        if (listH != null) {
                            for (ExternalDeflectionLink externalDeflectionLink : listH) {
                                if (externalDeflectionLink.getEnabled()) {
                                    String mobileIconId = externalDeflectionLink.getMobileIconId();
                                    int identifier = 0;
                                    if (mobileIconId != null) {
                                        int iLastIndexOf$default = StringsKt.lastIndexOf$default(mobileIconId, '.', 0, false, 6, (Object) null);
                                        if (iLastIndexOf$default >= 0) {
                                            mobileIconId = mobileIconId.substring(0, iLastIndexOf$default);
                                            Intrinsics.checkNotNullExpressionValue(mobileIconId, "substring(...)");
                                        }
                                        identifier = getResources().getIdentifier(mobileIconId, "drawable", context.getPackageName());
                                    }
                                    if (identifier == 0) {
                                        identifier = co.ujet.android.R.drawable.ujet_ic_external_deflection_links;
                                    }
                                    a(new Quadruple(Integer.valueOf(co.ujet.android.R.id.ujet_channel_external_deflection_links), Integer.valueOf(identifier), externalDeflectionLink.getDisplayName(), externalDeflectionLink.getCallToAction()), z, z2, null, externalDeflectionLink);
                                }
                            }
                        }
                    } else {
                        if (channel instanceof EmailChannel) {
                            quadruple = new Quadruple(Integer.valueOf(co.ujet.android.R.id.ujet_channel_email), Integer.valueOf(co.ujet.android.R.drawable.ujet_ic_email), getString(co.ujet.android.R.string.ujet_channel_menu_email), null);
                        } else if (channel instanceof ChatChannel) {
                            quadruple = new Quadruple(Integer.valueOf(co.ujet.android.R.id.ujet_channel_chat), Integer.valueOf(co.ujet.android.R.drawable.ujet_ic_chat), getString(co.ujet.android.R.string.ujet_channel_menu_chat), getString(co.ujet.android.R.string.ujet_channel_menu_waiting_time));
                        } else if (channel instanceof InstantCallChannel) {
                            quadruple = new Quadruple(Integer.valueOf(co.ujet.android.R.id.ujet_channel_instant_call), Integer.valueOf(co.ujet.android.R.drawable.ujet_ic_call_now), getString(co.ujet.android.R.string.ujet_channel_menu_instant_call), getString(co.ujet.android.R.string.ujet_channel_menu_waiting_time));
                        } else if (channel instanceof PstnCallChannel) {
                            quadruple = new Quadruple(Integer.valueOf(co.ujet.android.R.id.ujet_channel_phone_call), Integer.valueOf(co.ujet.android.R.drawable.ujet_ic_call_now), getString(co.ujet.android.R.string.ujet_channel_menu_instant_call), null);
                        } else if (channel instanceof ScheduledCallChannel) {
                            quadruple = new Quadruple(Integer.valueOf(co.ujet.android.R.id.ujet_channel_scheduled_call), Integer.valueOf(co.ujet.android.R.drawable.ujet_ic_scheduled), getString(co.ujet.android.R.string.ujet_channel_menu_scheduled_call), getString(co.ujet.android.R.string.ujet_channel_menu_scheduled_call_subtitle));
                        } else {
                            if (!(channel instanceof VoicemailChannel)) {
                                throw new IllegalArgumentException("Invalid channel type: " + channel);
                            }
                            quadruple = new Quadruple(Integer.valueOf(co.ujet.android.R.id.ujet_channel_voicemail), Integer.valueOf(co.ujet.android.R.drawable.ujet_ic_voicemail), getString(co.ujet.android.R.string.ujet_channel_menu_voicemail), null);
                        }
                        a(quadruple, z, z2, channel, null);
                    }
                }
            }
            ViewTreeObserver viewTreeObserver = linearLayout.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: co.ujet.android.app.channel.ChannelFragment$registerGlobalLayoutListener$1
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        Pair pair;
                        linearLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        ChannelFragment channelFragment = this;
                        int i = ChannelFragment.j;
                        channelFragment.u(false);
                        if (z3 || this.i <= 0) {
                            TextView textView = this.f;
                            if (textView != null) {
                                textView.setPadding(textView.getPaddingLeft(), 0, textView.getPaddingRight(), textView.getPaddingBottom());
                            }
                            TextView textView2 = this.f;
                            int height = textView2 != null ? textView2.getHeight() : 0;
                            MarkdownTextView markdownTextView = this.g;
                            int height2 = markdownTextView != null ? markdownTextView.getHeight() : 0;
                            int height3 = height + height2 + linearLayout.getHeight() + this.getResources().getDimensionPixelSize(R.dimen.ujet_channel_list_view_top_margin) + this.getResources().getDimensionPixelSize(R.dimen.ujet_channel_text_start_margin);
                            int dimensionPixelSize = this.getResources().getDimensionPixelSize(R.dimen.ujet_channel_top_margin);
                            View view2 = this.getView();
                            int height4 = view2 != null ? view2.getHeight() - (dimensionPixelSize * 2) : 0;
                            int dimensionPixelSize2 = this.getResources().getDimensionPixelSize(R.dimen.ujet_channel_extra_scrollable_margin) + dimensionPixelSize;
                            int i2 = (height4 - height3) / 2;
                            if (i2 < dimensionPixelSize) {
                                pair = new Pair(Integer.valueOf(dimensionPixelSize2), Integer.valueOf(dimensionPixelSize2 - this.getResources().getDimensionPixelSize(R.dimen.ujet_channel_view_padding)));
                            } else if (i2 < dimensionPixelSize2 * 2) {
                                Integer numValueOf = Integer.valueOf((dimensionPixelSize / 2) + i2);
                                View view3 = this.getView();
                                pair = new Pair(numValueOf, Integer.valueOf(view3 != null ? view3.getPaddingBottom() : 0));
                            } else {
                                Integer numValueOf2 = Integer.valueOf(i2 + dimensionPixelSize);
                                View view4 = this.getView();
                                pair = new Pair(numValueOf2, Integer.valueOf(view4 != null ? view4.getPaddingBottom() : 0));
                            }
                            int iIntValue = ((Number) pair.component1()).intValue();
                            int iIntValue2 = ((Number) pair.component2()).intValue();
                            TextView textView3 = this.f;
                            if (textView3 != null) {
                                textView3.setPadding(textView3.getPaddingLeft(), iIntValue, textView3.getPaddingRight(), textView3.getPaddingBottom());
                            }
                            View view5 = this.getView();
                            if (view5 != null) {
                                view5.setPadding(view5.getPaddingLeft(), view5.getPaddingTop(), view5.getPaddingRight(), iIntValue2);
                            }
                            ChannelFragment channelFragment2 = this;
                            channelFragment2.i = iIntValue;
                            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(channelFragment2), (CoroutineContext) null, (CoroutineStart) null, new ChannelFragment$registerGlobalLayoutListener$1$onGlobalLayout$4(linearLayout, this, null), 3, (Object) null);
                        }
                    }
                });
            }
        }
    }

    @Override // co.ujet.android.app.channel.ChannelContract.View
    public final void a(String str, ChannelType channelType) {
        int i;
        if (isAdded()) {
            switch (channelType == null ? -1 : WhenMappings.a[channelType.ordinal()]) {
                case 1:
                    i = co.ujet.android.R.string.ujet_channel_description_chat;
                    break;
                case 2:
                case 3:
                    i = co.ujet.android.R.string.ujet_channel_description_call;
                    break;
                case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                    i = co.ujet.android.R.string.ujet_channel_description_voicemail;
                    break;
                case 5:
                    i = co.ujet.android.R.string.ujet_channel_description_scheduled_call;
                    break;
                case 6:
                    i = co.ujet.android.R.string.ujet_channel_description_email;
                    break;
                default:
                    i = co.ujet.android.R.string.ujet_channel_description;
                    break;
            }
            MarkdownTextView markdownTextView = this.g;
            if (markdownTextView != null) {
                markdownTextView.setGravity(1);
            }
            MarkdownTextView markdownTextView2 = this.g;
            if (markdownTextView2 == null) {
                return;
            }
            markdownTextView2.setText(HtmlCompat.fromHtml(getString(i, new Object[]{str}), 0));
        }
    }
}

package co.ujet.android.app.loadingstate;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentResultListener;
import co.ujet.android.R;
import co.ujet.android.activity.UjetActivity;
import co.ujet.android.activity.incomingcall.UjetScheduleTimePickerActivity;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.a;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment;
import co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerFragment;
import co.ujet.android.app.chat.MarkdownUtil;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.app.confirmation.ConfirmationDialogFragment;
import co.ujet.android.app.error.AlertDialogFragment;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.deflectedevent.usecase.SendDeflectedEvent;
import co.ujet.android.clean.domain.menu.usecase.GetMenuPath;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import co.ujet.android.clean.entity.deflectedevent.DeflectedEventData;
import co.ujet.android.clean.entity.deflectedevent.DeflectedEventRequest;
import co.ujet.android.clean.entity.menu.Channels;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.channel.VoiceCallChannel;
import co.ujet.android.clean.entity.psa.PreSessionSmartActionSetting;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager;
import co.ujet.android.clean.presentation.email.EmailFragment;
import co.ujet.android.clean.presentation.message.MessageFragment;
import co.ujet.android.clean.presentation.psa.PsaFragment;
import co.ujet.android.common.ui.CircleImageView;
import co.ujet.android.common.util.ApplicationUtil;
import co.ujet.android.common.util.EmailUtil;
import co.ujet.android.common.util.PermissionUtil;
import co.ujet.android.common.util.RecordingPermissionUtils;
import co.ujet.android.common.util.VoipAvailability;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.constant.CallCreateType;
import co.ujet.android.extensions.FragmentExtensionsKt;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.service.UjetCallService;
import co.ujet.android.service.UjetChatService;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lco/ujet/android/app/loadingstate/LoadingStateFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/app/loadingstate/LoadingStateContract$View;", "Lco/ujet/android/common/util/VoipAvailability$VoipAvailabilityCallback;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class LoadingStateFragment extends BaseFragment implements LoadingStateContract.View, VoipAvailability.VoipAvailabilityCallback {
    public static final /* synthetic */ int i = 0;
    public ChannelType e;
    public boolean f;
    public boolean g;
    public LoadingStatePresenter h;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\u000b"}, d2 = {"Lco/ujet/android/app/loadingstate/LoadingStateFragment$Companion;", "", "", "ARGS_CHANNEL_TYPE", "Ljava/lang/String;", "ARGS_FETCH_ROOT_MENUS", "", "REQUEST_CODE_ALERT_RESPONSE", "I", "REQUEST_CODE_CONFIRMATION_DIALOG_RESPONSE", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void B(String str) {
        Intrinsics.checkNotNullParameter(str, "url");
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        finish();
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final boolean C0() {
        return getActivity() != null && PermissionUtil.a((Context) getActivity());
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void G() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
            SharedPreferences sharedPreferencesB = RecordingPermissionUtils.Companion.b(applicationContext);
            int i2 = sharedPreferencesB.getInt("menu_id", Integer.MIN_VALUE);
            String string = sharedPreferencesB.getString("voice_mail_reason", null);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && isAdded()) {
                activity2.finish();
                if (string != null && string.length() != 0) {
                    Injection.e(activity2).a(string, "voicemail");
                }
                int i3 = UjetCallService.K;
                UjetCallService.Companion.a(activity2, i2, string, false);
            }
        }
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void J() {
        PermissionUtil.a(this, 1);
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void J0() {
        PermissionUtil.a(this, 2);
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void P() {
        UjetActivity activity = getActivity();
        VoipAvailability voipAvailability = activity instanceof UjetActivity ? activity.n : null;
        if (voipAvailability != null) {
            Intrinsics.checkNotNullParameter(this, "voipAvailabilityCallback");
            voipAvailability.l = this;
        }
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void S() {
        Toast.makeText((Context) getActivity(), R.string.ujet_error_no_email_client, 1).show();
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final boolean a(double d) {
        UjetActivity activity = getActivity();
        VoipAvailability voipAvailability = activity instanceof UjetActivity ? activity.n : null;
        if (voipAvailability != null) {
            return voipAvailability.a(d);
        }
        return true;
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "recordingPermission");
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
            RecordingPermissionUtils.Companion.a(str, applicationContext);
        }
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final boolean c0() {
        UjetActivity activity = getActivity();
        VoipAvailability voipAvailability = activity instanceof UjetActivity ? activity.n : null;
        if (voipAvailability != null) {
            return voipAvailability.k;
        }
        return true;
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void d(String str, String str2) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(str, "email");
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            if (str2 != null && str2.length() != 0) {
                DeflectedEventManager deflectedEventManagerE = Injection.e(activity);
                deflectedEventManagerE.a();
                String str3 = deflectedEventManagerE.h;
                if (str3 != null && (i3 = deflectedEventManagerE.g) > 0) {
                    deflectedEventManagerE.a(new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.a(str3, str2, str, i3))));
                }
            }
            DeflectedEventManager deflectedEventManagerE2 = Injection.e(activity);
            deflectedEventManagerE2.a();
            String str4 = deflectedEventManagerE2.h;
            if (str4 != null && (i2 = deflectedEventManagerE2.g) > 0) {
                deflectedEventManagerE2.a(new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.a(str4, i2, str, str2, deflectedEventManagerE2.k))));
            }
        }
        EmailFragment emailFragment = new EmailFragment();
        Bundle bundle = new Bundle();
        bundle.putString("customer_email", str);
        bundle.putString("email_deflection_type", str2);
        bundle.putBoolean("deflected_from_call", false);
        emailFragment.setArguments(bundle);
        FragmentHelper.a(this, emailFragment, "EmailFragment");
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void e() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Intent intent = activity.getIntent();
        activity.finish();
        startActivity(intent);
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void f(int i2, String str) {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            activity.finish();
            if (str != null && str.length() != 0) {
                Injection.e(activity).a(str, "voicemail");
            }
            int i3 = UjetCallService.K;
            UjetCallService.Companion.a(activity, i2, str, false);
        }
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void g() {
        String string = getString(R.string.ujet_menu_disabled);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_menu_disabled)");
        if (isAdded()) {
            AlertDialogFragment.Companion.a("LoadingStateFragment", 1000, string, true).show(getParentFragmentManager(), "AlertDialogFragment");
        }
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void h(String str) {
        Intrinsics.checkNotNullParameter(CallCreateType.InAppIvrCall, "callCreateType");
        b("manual_redirection", "phone", str);
        FragmentHelper.a(this, PhoneNumberInputFragment.Companion.a(str, false, "manual_redirection"), "PhoneNumberInputFragment");
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void m() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            List list = MarkdownUtil.a;
            int i2 = R.string.ujet_ask_to_record_description;
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
            String string = getString(i2, new Object[]{ApplicationUtil.c(applicationContext)});
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…vity.applicationContext))");
            String string2 = MarkdownUtil.a(string).toString();
            String string3 = getString(R.string.ujet_channel_title);
            String string4 = getString(R.string.ujet_common_yes);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(R.string.ujet_common_yes)");
            String string5 = getString(R.string.ujet_common_no);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(R.string.ujet_common_no)");
            ConfirmationDialogFragment.Companion.a("LoadingStateFragment", 1007, string3, string2, string4, string5).show(getParentFragmentManager(), "Confirmation Dialog Fragment");
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("channel_type") : null;
        this.e = string != null ? ChannelType.valueOf(string) : ChannelType.ChannelNone;
        Bundle arguments2 = getArguments();
        this.f = arguments2 != null ? arguments2.getBoolean("fetch_menu_details", false) : false;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Configuration configurationA = Configuration.Companion.a();
        Intrinsics.checkNotNullParameter(activity, "context");
        LocalRepository localRepository = LocalRepository.getInstance(activity, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        ApiManager apiManagerL0 = l0();
        UjetContext ujetContextM0 = m0();
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(activity, "context");
        GetCompany getCompany = new GetCompany(Injection.d(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetMenuPath getMenuPath = new GetMenuPath(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetMenus getMenus = new GetMenus(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        this.h = new LoadingStatePresenter(configurationA, localRepository, apiManagerL0, this, ujetContextM0, useCaseHandlerD, getCompany, getMenuPath, getMenus, new GetSelectedMenu(Injection.k(activity), Injection.i(activity)), Injection.e(activity), this.f);
        q0();
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [android.view.View, co.ujet.android.common.ui.CircleImageView] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        String string;
        String str;
        String string2;
        String str2;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        ChannelType channelType = this.e;
        ChannelType channelType2 = ChannelType.ChannelCall;
        if (channelType == channelType2) {
            i2 = R.layout.ujet_fragment_loading_state_call;
        } else {
            i2 = channelType == ChannelType.ChannelChat ? R.layout.ujet_fragment_loading_state_chat : R.layout.ujet_fragment_loading_state_common;
        }
        View viewInflate = layoutInflater.inflate(i2, viewGroup, false);
        ?? r6 = (CircleImageView) viewInflate.findViewById(R.id.agent_avatar);
        if (p0().getDefaultAvatar() != null && r6 != 0) {
            r6.setBackground(null);
            r6.setImageResource(android.R.color.transparent);
            r6.setImageDrawable(p0().getDefaultAvatar());
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.title);
        if (textView != null) {
            ChannelType channelType3 = this.e;
            if (channelType3 == ChannelType.ChannelRedirectionWebsite) {
                string2 = getString(R.string.ujet_loading_state_website);
                str2 = "getString(R.string.ujet_loading_state_website)";
            } else if (channelType3 == ChannelType.ChannelEmail) {
                string2 = getString(R.string.ujet_loading_state_email);
                str2 = "getString(R.string.ujet_loading_state_email)";
            } else {
                string2 = getString(R.string.ujet_loading_state_common);
                str2 = "getString(R.string.ujet_loading_state_common)";
            }
            Intrinsics.checkNotNullExpressionValue(string2, str2);
            textView.setText(string2);
            UjetViewStyler.overrideTypeface(p0(), textView);
            UjetViewStyler.stylePrimaryText(p0(), textView);
        }
        ChannelType channelType4 = this.e;
        ChannelType channelType5 = ChannelType.ChannelChat;
        if (channelType4 == channelType5 || channelType4 == ChannelType.ChannelRedirectionWebsite || channelType4 == ChannelType.ChannelEmail) {
            viewInflate.setBackgroundColor(p0().getPrimaryBackgroundColor());
        } else {
            UjetStyle ujetStyleP0 = p0();
            Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
            UjetViewStyler.styleFragmentBackground(ujetStyleP0, viewInflate);
        }
        ChannelType channelType6 = this.e;
        if (channelType6 == channelType5) {
            string = getString(R.string.ujet_chat_title);
            str = "getString(R.string.ujet_chat_title)";
        } else if (channelType6 == channelType2 || channelType6 == ChannelType.ChannelVoiceMail) {
            string = getString(R.string.ujet_common_call);
            str = "getString(R.string.ujet_common_call)";
        } else if (channelType6 == ChannelType.ChannelEmail) {
            string = getString(R.string.ujet_channel_menu_email);
            str = "getString(R.string.ujet_channel_menu_email)";
        } else {
            string = getString(R.string.ujet_common_support);
            str = "getString(R.string.ujet_common_support)";
        }
        Intrinsics.checkNotNullExpressionValue(string, str);
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            UjetBaseActivity ujetBaseActivity = activity instanceof UjetBaseActivity ? (UjetBaseActivity) activity : null;
            if (ujetBaseActivity != null) {
                ActionBar supportActionBar = ujetBaseActivity.getSupportActionBar();
                if (supportActionBar != null) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                    String upperCase = string.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    supportActionBar.setTitle(upperCase);
                }
                ActionBar supportActionBar2 = ujetBaseActivity.getSupportActionBar();
                if (supportActionBar2 != null) {
                    supportActionBar2.setDisplayHomeAsUpEnabled(true);
                }
            }
        }
        FragmentExtensionsKt.a(this, this.e == channelType5 ? R.menu.ujet_menu_chat : R.menu.ujet_menu_exit, new Function1<MenuItem, Unit>() { // from class: co.ujet.android.app.loadingstate.LoadingStateFragment.onCreateView.1
            public final Object invoke(Object obj) {
                MenuItem menuItem = (MenuItem) obj;
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                LoadingStateFragment loadingStateFragment = LoadingStateFragment.this;
                String strValueOf = String.valueOf(menuItem.getTitle());
                int i3 = LoadingStateFragment.i;
                loadingStateFragment.K(strValueOf);
                if (LoadingStateFragment.this.e == ChannelType.ChannelChat) {
                    menuItem.setEnabled(false);
                }
                return Unit.INSTANCE;
            }
        }, new Function1<Integer, Boolean>() { // from class: co.ujet.android.app.loadingstate.LoadingStateFragment.onCreateView.2
            public final Object invoke(Object obj) {
                boolean z;
                if (((Number) obj).intValue() == R.id.ujet_menu_item_exit) {
                    FragmentActivity activity2 = LoadingStateFragment.this.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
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

    @Override // co.ujet.android.common.util.VoipAvailability.VoipAvailabilityCallback
    public final void onFinished() {
        Channels channels;
        ArrayList arrayListA;
        LoadingStatePresenter loadingStatePresenter = this.h;
        if (loadingStatePresenter == null || !loadingStatePresenter.d.isActive()) {
            return;
        }
        if (!loadingStatePresenter.d.a(loadingStatePresenter.o)) {
            if (!loadingStatePresenter.q) {
                loadingStatePresenter.d.y();
                return;
            }
            Menu menu = loadingStatePresenter.n;
            if (menu == null || (channels = menu.getChannels()) == null || (arrayListA = channels.a(loadingStatePresenter.m)) == null) {
                return;
            }
            loadingStatePresenter.a(arrayListA);
            return;
        }
        Menu menu2 = loadingStatePresenter.n;
        if (menu2 != null) {
            Channels channels2 = menu2.getChannels();
            VoiceCallChannel voiceCallChannel = channels2 != null ? channels2.getVoiceCallChannel() : null;
            PreSessionSmartActionSetting preSessionSmartAction = menu2.getSdkMenuSetting().getPreSessionSmartAction();
            if (preSessionSmartAction != null) {
                SmartActionManager.b(preSessionSmartAction);
                SmartActionManager.a(preSessionSmartAction);
                SmartActionManager.o = preSessionSmartAction.e();
                loadingStatePresenter.s = preSessionSmartAction.a(menu2, voiceCallChannel);
            }
            loadingStatePresenter.b(menu2);
        }
    }

    public final void onPause() {
        ActionBar supportActionBar;
        UjetBaseActivity activity = getActivity();
        UjetBaseActivity ujetBaseActivity = activity instanceof UjetBaseActivity ? activity : null;
        if (this.e == ChannelType.ChannelCall && ujetBaseActivity != null && ujetBaseActivity.getSupportActionBar() != null && (supportActionBar = ujetBaseActivity.getSupportActionBar()) != null) {
            supportActionBar.show();
        }
        super.onPause();
    }

    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        LoadingStatePresenter loadingStatePresenter;
        Menu menu;
        Menu menu2;
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantResults");
        super.onRequestPermissionsResult(i2, strArr, iArr);
        if (i2 == 2 && PermissionUtil.a((Context) getActivity())) {
            LoadingStatePresenter loadingStatePresenter2 = this.h;
            if (loadingStatePresenter2 == null || (menu2 = loadingStatePresenter2.n) == null) {
                return;
            }
            loadingStatePresenter2.a(menu2.getId(), "temporary_redirection");
            return;
        }
        if (i2 != 1 || !PermissionUtil.a((Context) getActivity()) || (loadingStatePresenter = this.h) == null || (menu = loadingStatePresenter.n) == null) {
            return;
        }
        loadingStatePresenter.a(menu);
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        ActionBar supportActionBar;
        super.onResume();
        if (this.g) {
            finish();
            return;
        }
        UjetBaseActivity activity = getActivity();
        UjetBaseActivity ujetBaseActivity = activity instanceof UjetBaseActivity ? activity : null;
        if (this.e == ChannelType.ChannelCall && ujetBaseActivity != null && ujetBaseActivity.getSupportActionBar() != null && (supportActionBar = ujetBaseActivity.getSupportActionBar()) != null) {
            supportActionBar.hide();
        }
        LoadingStatePresenter loadingStatePresenter = this.h;
        if (loadingStatePresenter != null) {
            loadingStatePresenter.a();
        }
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void p(int i2) {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            activity.finish();
            boolean z = UjetChatService.J;
            Intrinsics.checkNotNullParameter(activity, "context");
            Intent intent = new Intent((Context) activity, (Class<?>) UjetChatService.class);
            intent.putExtra("menu_id", i2);
            ContextCompat.startForegroundService(activity, intent);
        }
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final boolean p1() {
        return getActivity() != null && PermissionUtil.a((Context) getActivity());
    }

    public final void q0() {
        getParentFragmentManager().setFragmentResultListener("LoadingStateFragment", this, new FragmentResultListener() { // from class: co.ujet.android.app.loadingstate.LoadingStateFragment$$ExternalSyntheticLambda0
            public final void onFragmentResult(String str, Bundle bundle) {
                LoadingStateFragment.a(this.f$0, str, bundle);
            }
        });
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final boolean s0() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("message/rfc822");
        return activity.getPackageManager().queryIntentActivities(intent, 0).size() > 0;
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void w(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        MessageFragment messageFragment = new MessageFragment();
        Bundle bundle = new Bundle();
        bundle.putString("title", null);
        bundle.putString("message", str);
        messageFragment.setArguments(bundle);
        FragmentHelper.b(this, messageFragment, "MessageFragment");
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void y() {
        String string = getString(R.string.ujet_error_insufficient_data_connectivity);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…icient_data_connectivity)");
        if (isAdded()) {
            AlertDialogFragment.Companion.a("LoadingStateFragment", 1000, string, true).show(getParentFragmentManager(), "AlertDialogFragment");
        }
    }

    public final void b(String str, String str2, String str3) {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            if (str3 == null || str3.length() == 0) {
                Injection.e(activity).a(str, str2);
            } else {
                Injection.e(activity).a("over_capacity", str2, str3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0080 A[PHI: r3
  0x0080: PHI (r3v2 co.ujet.android.app.loadingstate.LoadingStatePresenter) = 
  (r3v1 co.ujet.android.app.loadingstate.LoadingStatePresenter)
  (r3v5 co.ujet.android.app.loadingstate.LoadingStatePresenter)
 binds: [B:36:0x007b, B:27:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void a(LoadingStateFragment loadingStateFragment, String str, Bundle bundle) {
        LoadingStatePresenter loadingStatePresenter;
        String str2;
        Intrinsics.checkNotNullParameter(loadingStateFragment, "this$0");
        Intrinsics.checkNotNullParameter(str, "requestKey");
        Intrinsics.checkNotNullParameter(bundle, "result");
        if (Intrinsics.areEqual("LoadingStateFragment", str)) {
            int i2 = bundle.getInt("request_code");
            int i3 = bundle.getInt("result_code");
            if (i2 == 1000 && i3 == -1) {
                LoadingStatePresenter loadingStatePresenter2 = loadingStateFragment.h;
                if (loadingStatePresenter2 == null || !loadingStatePresenter2.d.isActive()) {
                    return;
                }
                loadingStatePresenter2.d.finish();
                return;
            }
            if (i2 == 1007) {
                if (i3 != -1) {
                    if (i3 != 0) {
                        return;
                    }
                    loadingStateFragment.finish();
                    return;
                }
                if (bundle.getBoolean("extras_first_button_clicked", false)) {
                    loadingStatePresenter = loadingStateFragment.h;
                    if (loadingStatePresenter == null || !loadingStatePresenter.d.isActive()) {
                        return;
                    }
                    if (loadingStatePresenter.r) {
                        str2 = "recording_permission_granted";
                    } else {
                        str2 = "recording_permission_not_asked";
                    }
                } else {
                    if (!bundle.getBoolean("extras_second_button_clicked", false) || (loadingStatePresenter = loadingStateFragment.h) == null || !loadingStatePresenter.d.isActive()) {
                        return;
                    }
                    if (loadingStatePresenter.r) {
                        str2 = "recording_permission_denied";
                    } else {
                        str2 = "recording_permission_not_asked";
                    }
                }
                loadingStatePresenter.d.b(str2);
                loadingStatePresenter.d.G();
            }
        }
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void f(String str, String str2) {
        ChannelType channelType = ChannelType.ChannelEmail;
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        Intrinsics.checkNotNullParameter(str, "email");
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        PsaFragment psaFragment = new PsaFragment();
        Bundle bundle = new Bundle();
        bundle.putString("psa_channel_type", "ChannelEmail");
        bundle.putString("psa_email", str);
        bundle.putString("psa_deflection_type", str2);
        psaFragment.setArguments(bundle);
        FragmentHelper.a(this, psaFragment, "PSA Fragment");
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "url");
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            try {
                Injection.e(activity).d(str, str2);
                startActivity(intent);
                this.g = true;
            } catch (ActivityNotFoundException unused) {
                Toast.makeText((Context) activity, R.string.ujet_invalid_url_message, 1).show();
                Logger.d("Invalid url configured in external deflection link", new Object[0]);
            }
        }
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void b(boolean z, String str) {
        if (str != null && str.length() != 0) {
            b(str, "scheduled_call", null);
        }
        if (z) {
            FragmentActivity activity = getActivity();
            if (activity != null && isAdded()) {
                activity.finish();
                int i2 = UjetScheduleTimePickerActivity.g;
                UjetScheduleTimePickerActivity.Companion.a(activity, str);
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("schedule_call_deflection_type", str);
        ScheduleTimePickerFragment scheduleTimePickerFragment = new ScheduleTimePickerFragment();
        scheduleTimePickerFragment.setArguments(bundle);
        FragmentHelper.a(this, scheduleTimePickerFragment, "ScheduleTimePickerFragment");
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void a(int i2, String str) {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
            RecordingPermissionUtils.Companion.a(i2, str, applicationContext);
        }
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void a(String str, String str2, String str3) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(str, "email");
        Intrinsics.checkNotNullParameter(str2, "subject");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && isAdded()) {
            if (str3 != null && str3.length() != 0) {
                DeflectedEventManager deflectedEventManagerE = Injection.e(activity2);
                deflectedEventManagerE.a();
                String str4 = deflectedEventManagerE.h;
                if (str4 != null && (i3 = deflectedEventManagerE.g) > 0) {
                    deflectedEventManagerE.a(new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.a(str4, str3, str, i3))));
                }
            }
            DeflectedEventManager deflectedEventManagerE2 = Injection.e(activity2);
            deflectedEventManagerE2.a();
            String str5 = deflectedEventManagerE2.h;
            if (str5 != null && (i2 = deflectedEventManagerE2.g) > 0) {
                deflectedEventManagerE2.a(new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.a(str5, i2, str, str3, deflectedEventManagerE2.k))));
            }
        }
        activity.finish();
        int i4 = R.string.ujet_email_subject;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(i4, new Object[]{a.a(new Object[]{str2}, 1, "[%s]", "format(...)")});
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_….format(\"[%s]\", subject))");
        EmailUtil.a(activity, str, string);
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void a(String str, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(CallCreateType.InAppIvrCall, "callCreateType");
        b(str2, "phone", str);
        FragmentHelper.a(this, PhoneNumberInputFragment.Companion.a(str, z, str2), "PhoneNumberInputFragment");
    }

    @Override // co.ujet.android.app.loadingstate.LoadingStateContract.View
    public final void a(ChannelType channelType, int i2) {
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        FragmentHelper.a(this, PsaFragment.Companion.a(channelType, i2), "PSA Fragment");
    }
}

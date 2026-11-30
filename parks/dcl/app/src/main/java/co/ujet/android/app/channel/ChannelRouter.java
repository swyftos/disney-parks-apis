package co.ujet.android.app.channel;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.p001activity.result.ActivityResultCallback;
import androidx.p001activity.result.ActivityResultLauncher;
import androidx.p001activity.result.contract.ActivityResultContracts$RequestMultiplePermissions;
import co.ujet.android.R;
import co.ujet.android.UjetErrorCode;
import co.ujet.android.activity.incomingcall.UjetScheduleTimePickerActivity;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.a;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.call.incall.InCallFragment;
import co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment;
import co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerFragment;
import co.ujet.android.app.chat.ChatFragment;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.app.confirmation.ConfirmationDialogFragment;
import co.ujet.android.app.loadingstate.ChannelType;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.UseCaseHandlerKtxKt;
import co.ujet.android.clean.domain.UseCaseHandlerKtxKt$executeImmediate$3;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.deflectedevent.usecase.SendDeflectedEvent;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetMenuPath;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.deflectedevent.DeflectedEventData;
import co.ujet.android.clean.entity.deflectedevent.DeflectedEventRequest;
import co.ujet.android.clean.entity.menu.Channels;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.MenuContactOption;
import co.ujet.android.clean.entity.menu.channel.Channel;
import co.ujet.android.clean.entity.menu.channel.ChatChannel;
import co.ujet.android.clean.entity.menu.channel.EmailChannel;
import co.ujet.android.clean.entity.menu.channel.ExternalDeflectionLinks;
import co.ujet.android.clean.entity.menu.channel.InstantCallChannel;
import co.ujet.android.clean.entity.menu.channel.PstnCallChannel;
import co.ujet.android.clean.entity.menu.channel.ScheduledCallChannel;
import co.ujet.android.clean.entity.menu.channel.VoicemailChannel;
import co.ujet.android.clean.entity.psa.PreSessionSmartActionSetting;
import co.ujet.android.clean.presentation.deflectedevent.DeflectedEventManager;
import co.ujet.android.clean.presentation.email.EmailFragment;
import co.ujet.android.clean.presentation.message.MessageFragment;
import co.ujet.android.clean.presentation.psa.PsaFragment;
import co.ujet.android.common.util.ApplicationUtil;
import co.ujet.android.common.util.EmailUtil;
import co.ujet.android.common.util.PermissionUtil;
import co.ujet.android.common.util.PsaUtil;
import co.ujet.android.common.util.RecordingPermissionUtils;
import co.ujet.android.common.util.ServiceUtil;
import co.ujet.android.commons.domain.ExternalDeflectionLink;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.constant.CommunicationType;
import co.ujet.android.data.constant.EmailDeflectionType;
import co.ujet.android.data.model.WaitTimes;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.receiver.NetworkConnectionReceiver;
import co.ujet.android.service.UjetCallService;
import co.ujet.android.service.UjetChatService;
import co.ujet.android.service.call.CallManager;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.routers.PsaRouter;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.location.GeofenceStatusCodes;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/app/channel/ChannelRouter;", "", "Companion", "Delegate", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nChannelRouter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelRouter.kt\nco/ujet/android/app/channel/ChannelRouter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,969:1\n774#2:970\n865#2,2:971\n1863#2,2:973\n1863#2,2:975\n*S KotlinDebug\n*F\n+ 1 ChannelRouter.kt\nco/ujet/android/app/channel/ChannelRouter\n*L\n180#1:970\n180#1:971,2\n180#1:973,2\n254#1:975,2\n*E\n"})
public final class ChannelRouter {
    public static final long F = TimeUnit.MINUTES.toMillis(5);
    public static final /* synthetic */ int G = 0;
    public boolean A;
    public boolean B;
    public boolean C;
    public final Handler D;
    public ActivityResultLauncher E;
    public final Fragment a;
    public final Activity b;
    public final Configuration c;
    public final UjetContext d;
    public final LocalRepository e;
    public final UploadRepository f;
    public final GetCompany g;
    public final ApiManager h;
    public final UseCaseHandler i;
    public final GetMenus j;
    public final GetMenuPath k;
    public final GetSelectedMenu l;
    public final ChooseLanguage m;
    public final DeflectedEventManager n;
    public Delegate o;
    public Menu p;
    public Channel q;
    public Company r;
    public final NetworkConnectionReceiver s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lco/ujet/android/app/channel/ChannelRouter$Companion;", "", "", "REQUEST_CODE_CONFIRMATION_DIALOG_RESPONSE", "I", "REQUEST_CODE_WARNING_DIALOG_RESPONSE", "", "WARNING_DIALOG_TIMER", "J", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/channel/ChannelRouter$Delegate;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface Delegate {
        void a();

        void a(String str, Bundle bundle);
    }

    public ChannelRouter(Fragment fragment, FragmentActivity fragmentActivity, Configuration configuration, UjetContext ujetContext, LocalRepository localRepository, UploadRepository uploadRepository, GetCompany getCompany, ApiManager apiManager, UseCaseHandler useCaseHandler, GetMenus getMenus, GetMenuPath getMenuPath, GetSelectedMenu getSelectedMenu, ChooseLanguage chooseLanguage, DeflectedEventManager deflectedEventManager) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(uploadRepository, "uploadRepository");
        Intrinsics.checkNotNullParameter(getCompany, "getCompany");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getMenus, "getMenus");
        Intrinsics.checkNotNullParameter(getMenuPath, "getMenuPath");
        Intrinsics.checkNotNullParameter(getSelectedMenu, "getSelectedMenu");
        Intrinsics.checkNotNullParameter(chooseLanguage, "chooseLanguage");
        Intrinsics.checkNotNullParameter(deflectedEventManager, "deflectedEventManager");
        this.a = fragment;
        this.b = fragmentActivity;
        this.c = configuration;
        this.d = ujetContext;
        this.e = localRepository;
        this.f = uploadRepository;
        this.g = getCompany;
        this.h = apiManager;
        this.i = useCaseHandler;
        this.j = getMenus;
        this.k = getMenuPath;
        this.l = getSelectedMenu;
        this.m = chooseLanguage;
        this.n = deflectedEventManager;
        this.s = new NetworkConnectionReceiver(null, null);
        this.D = new Handler(Looper.getMainLooper());
    }

    public final Intent a(ArrayList arrayList, boolean z) {
        Activity activityA = a();
        if (activityA == null) {
            return null;
        }
        Context context = activityA.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String strD = PsaUtil.Companion.d(context);
        String strE = PsaUtil.Companion.e(context);
        String strC = PsaUtil.Companion.c(context);
        if (strD == null) {
            return null;
        }
        a(strD, strC);
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        Intent intent2 = new Intent("android.intent.action.SEND_MULTIPLE");
        intent2.putExtra("android.intent.extra.EMAIL", new String[]{strD});
        String strB = EmailUtil.b(activityA);
        if (strB.length() > 0) {
            intent2.putExtra("android.intent.extra.TEXT", EmailUtil.a(strB + EmailUtil.a(activityA)));
            intent2.putExtra("android.intent.extra.HTML_TEXT", strB + EmailUtil.a(activityA));
        }
        if (strE != null && strE.length() > 0) {
            intent2.putExtra("android.intent.extra.SUBJECT", activityA.getString(R.string.ujet_email_subject, "[" + strE + "]"));
        }
        if (z) {
            intent2.setSelector(intent);
        } else {
            intent2.setType("*/*");
        }
        if (!arrayList.isEmpty()) {
            intent2.putExtra("android.intent.extra.STREAM", arrayList);
        }
        return intent2;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009e A[PHI: r0
  0x009e: PHI (r0v10 co.ujet.android.app.channel.ChannelRouter$Delegate) = (r0v3 co.ujet.android.app.channel.ChannelRouter$Delegate), (r0v13 co.ujet.android.app.channel.ChannelRouter$Delegate) binds: [B:31:0x009c, B:11:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    public final void b() {
        Delegate delegate;
        String tag;
        if (this.a instanceof PsaFragment) {
            if (this.C) {
                Activity activityA = a();
                if (activityA != null) {
                    Context applicationContext = activityA.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
                    PsaUtil.Companion.a(applicationContext);
                    this.e.setOngoingPsa(false);
                    this.f.b(MediaFile.Status.Selected);
                    this.f.b(MediaFile.Status.Pending);
                    SmartActionManager.b();
                    activityA.finish();
                }
            } else {
                delegate = this.o;
                if (delegate != null) {
                    delegate.a();
                }
            }
        } else if (this.z) {
            this.D.removeCallbacksAndMessages(null);
            if (this.A) {
                Activity activityA2 = a();
                if (activityA2 != null) {
                    activityA2.finish();
                }
            } else {
                Activity activityA3 = a();
                if (activityA3 != null) {
                    int i = ConfirmationDialogFragment.x;
                    Fragment fragment = this.a;
                    if (fragment != null && (tag = fragment.getTag()) != null) {
                        String string = activityA3.getString(R.string.ujet_external_deflection_link_message);
                        String string2 = activityA3.getString(R.string.ujet_common_yes);
                        Intrinsics.checkNotNullExpressionValue(string2, "activity.getString(R.string.ujet_common_yes)");
                        String string3 = activityA3.getString(R.string.ujet_common_no);
                        Intrinsics.checkNotNullExpressionValue(string3, "activity.getString(R.string.ujet_common_no)");
                        ConfirmationDialogFragment.Companion.a(tag, C4Constants.WebSocketError.MESSAGE_TO_BIG, string, null, string2, string3).show(this.a.getParentFragmentManager(), "Confirmation Dialog Fragment");
                    }
                }
            }
        } else {
            delegate = this.o;
            if (delegate != null) {
                delegate.a();
            }
        }
        Activity activity = this.b;
        if (activity != null) {
            this.s.a(activity);
        }
    }

    public final boolean c() {
        Channels channels;
        ArrayList arrayListA;
        Menu menu = this.p;
        return (menu == null || (channels = menu.getChannels()) == null || (arrayListA = channels.a(null)) == null || arrayListA.size() != 1 || this.c.m) ? false : true;
    }

    public final void e() {
        final String tag;
        Fragment fragment = this.a;
        if (fragment == null || (tag = fragment.getTag()) == null) {
            return;
        }
        this.a.getParentFragmentManager().setFragmentResultListener(tag, this.a, new FragmentResultListener() { // from class: co.ujet.android.app.channel.ChannelRouter$$ExternalSyntheticLambda1
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                ChannelRouter.a(tag, this, str, bundle);
            }
        });
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = this.a.registerForActivityResult(new ActivityResultContracts$RequestMultiplePermissions(), new ActivityResultCallback() { // from class: co.ujet.android.app.channel.ChannelRouter$$ExternalSyntheticLambda2
            @Override // androidx.p001activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ChannelRouter.a(this.f$0, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "fragment.registerForActi…issionsResult()\n        }");
        this.E = activityResultLauncherRegisterForActivityResult;
    }

    public final void f() {
        ActivityResultLauncher activityResultLauncher = null;
        if (Build.VERSION.SDK_INT >= 31) {
            String[] strArr = {"android.permission.RECORD_AUDIO", "android.permission.BLUETOOTH_CONNECT"};
            ActivityResultLauncher activityResultLauncher2 = this.E;
            if (activityResultLauncher2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("permissionResultLauncher");
            } else {
                activityResultLauncher = activityResultLauncher2;
            }
            activityResultLauncher.launch(strArr);
            return;
        }
        String[] strArr2 = {"android.permission.RECORD_AUDIO"};
        ActivityResultLauncher activityResultLauncher3 = this.E;
        if (activityResultLauncher3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionResultLauncher");
        } else {
            activityResultLauncher = activityResultLauncher3;
        }
        activityResultLauncher.launch(strArr2);
    }

    public final void g() {
        Activity activityA = a();
        if (activityA == null) {
            return;
        }
        String str = activityA.getPackageName() + ".ujet.fileprovider";
        Context applicationContext = activityA.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        PsaRouter.a(this, applicationContext, this.x, str);
    }

    public final Activity a() {
        Fragment fragment = this.a;
        if (fragment == null || !fragment.isAdded()) {
            return null;
        }
        return this.b;
    }

    public final void d() {
        if (this.B) {
            Menu menu = this.p;
            if (menu != null) {
                int id = menu.getId();
                Activity activityA = a();
                if (activityA != null) {
                    Context applicationContext = activityA.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
                    RecordingPermissionUtils.Companion.a(id, "temporary_redirection", applicationContext);
                }
                a(id, "temporary_redirection");
                return;
            }
            return;
        }
        Menu menu2 = this.p;
        Channel channel = this.q;
        if (menu2 != null && channel != null) {
            a(menu2, channel, this.r);
            return;
        }
        Logger.f("onCallPermissionsGranted() called while selectedMenu=" + menu2 + ", selectedChannel=" + channel, new Object[0]);
    }

    public static Uri a(Context context, String str, File file) {
        try {
            Uri uriForFile = FileProvider.getUriForFile(context, str, file);
            Intrinsics.checkNotNullExpressionValue(uriForFile, "{\n            FileProvid…uthority, file)\n        }");
            return uriForFile;
        } catch (Exception e) {
            String name = file.getName();
            e.printStackTrace();
            Logger.f("Couldn't get Uri for file " + name + ": " + Unit.INSTANCE, new Object[0]);
            Uri uri = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(uri, "{\n            Logger.w(\"…      Uri.EMPTY\n        }");
            return uri;
        }
    }

    public final void c(String email, String str, String str2) {
        Intrinsics.checkNotNullParameter(email, "email");
        Activity activityA = a();
        if (activityA == null) {
            return;
        }
        a(email, str2);
        int i = R.string.ujet_email_subject;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = activityA.getString(i, a.a(new Object[]{str}, 1, "[%s]", "format(...)"));
        Intrinsics.checkNotNullExpressionValue(string, "activity.getString(R.str….format(\"[%s]\", subject))");
        EmailUtil.a(activityA, email, string);
    }

    public final void a(Delegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.o = delegate;
        e();
        this.i.b(this.g, new GetCompany.RequestValues(true, 0), new UseCase.UseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.app.channel.ChannelRouter$refreshIsEmailEnhancementEnabled$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                Company company;
                GetCompany.ResponseValue responseValue = (GetCompany.ResponseValue) obj;
                if (responseValue == null || (company = responseValue.a) == null) {
                    return;
                }
                this.a.x = company.j();
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                Logger.f("Couldn't get cached company data", new Object[0]);
            }
        });
        this.i.b(this.l, new GetSelectedMenu.RequestValues(this.d.c), new UseCase.UseCaseCallback<GetSelectedMenu.ResponseValue>() { // from class: co.ujet.android.app.channel.ChannelRouter$refreshIsAskToRecordEnabled$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetSelectedMenu.ResponseValue response = (GetSelectedMenu.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                Menu menu = response.a;
                String recordingOption = menu != null ? menu.getRecordingOption() : null;
                this.a.y = (recordingOption == null || recordingOption.length() == 0) ? false : Intrinsics.areEqual("record_ask_user", recordingOption);
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                this.a.y = false;
            }
        });
    }

    public final void a(boolean z) {
        String str;
        if (this.y) {
            str = z ? "recording_permission_granted" : "recording_permission_denied";
        } else {
            str = "recording_permission_not_asked";
        }
        Activity activityA = a();
        if (activityA != null) {
            Context applicationContext = activityA.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
            RecordingPermissionUtils.Companion.a(str, applicationContext);
        }
        Activity activityA2 = a();
        if (activityA2 == null) {
            return;
        }
        Context applicationContext2 = activityA2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "activity.applicationContext");
        SharedPreferences sharedPreferencesB = RecordingPermissionUtils.Companion.b(applicationContext2);
        b(sharedPreferencesB.getInt("menu_id", Integer.MIN_VALUE), sharedPreferencesB.getString("voice_mail_reason", null));
    }

    public final void b(String email, String str, String str2) {
        Lazy lazy = SmartActionManager.a;
        ChannelType channelType = ChannelType.ChannelEmail;
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        SmartActionManager.n = channelType;
        Fragment fragment = this.a;
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type co.ujet.android.app.common.BaseFragment");
        BaseFragment baseFragment = (BaseFragment) fragment;
        boolean z = this.w;
        boolean z2 = this.x;
        Intrinsics.checkNotNullParameter(this, "channelRouter");
        Intrinsics.checkNotNullParameter(baseFragment, "baseFragment");
        Intrinsics.checkNotNullParameter(email, "email");
        if (z) {
            int i = PsaFragment.r;
            Intrinsics.checkNotNullParameter(channelType, "channelType");
            PsaFragment psaFragment = new PsaFragment();
            Bundle bundle = new Bundle();
            bundle.putString("psa_channel_type", "ChannelEmail");
            bundle.putString("psa_email", email);
            bundle.putString("psa_deflection_type", str2);
            bundle.putString("psa_email_title", str);
            psaFragment.setArguments(bundle);
            PsaRouter.a(baseFragment, psaFragment);
            return;
        }
        if (z2) {
            Logger.b("start enhanced email support", new Object[0]);
            Intrinsics.checkNotNullParameter(email, "email");
            a(email, str2);
            Fragment fragment2 = this.a;
            Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type co.ujet.android.app.common.BaseFragment");
            EmailFragment emailFragment = new EmailFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putString("customer_email", email);
            bundle2.putString("email_deflection_type", str2);
            bundle2.putBoolean("deflected_from_call", false);
            emailFragment.setArguments(bundle2);
            FragmentHelper.a((BaseFragment) fragment2, emailFragment, "EmailFragment");
            return;
        }
        c(email, str, str2);
    }

    public static final void a(String fragmentTag, ChannelRouter this$0, String requestKey, Bundle result) {
        Fragment fragment;
        Activity activityA;
        Activity activityA2;
        Delegate delegate;
        Intrinsics.checkNotNullParameter(fragmentTag, "$fragmentTag");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(fragmentTag, requestKey)) {
            int i = result.getInt("request_code");
            int i2 = result.getInt("result_code");
            if (i == 1004) {
                if (i2 == -1) {
                    if (result.getBoolean("extras_first_button_clicked", false)) {
                        this$0.a(true);
                        return;
                    } else {
                        if (result.getBoolean("extras_second_button_clicked", false)) {
                            this$0.a(false);
                            return;
                        }
                        return;
                    }
                }
                if (i2 == 0 && this$0.t && this$0.c() && (fragment = this$0.a) != null && fragment.isAdded() && (activityA = this$0.a()) != null) {
                    activityA.finish();
                    return;
                }
                return;
            }
            if (i != 1009) {
                Delegate delegate2 = this$0.o;
                if (delegate2 != null) {
                    delegate2.a(requestKey, result);
                    return;
                }
                return;
            }
            if (i2 != -1) {
                if (i2 == 0 && (delegate = this$0.o) != null) {
                    delegate.a();
                    return;
                }
                return;
            }
            if (result.getBoolean("extras_first_button_clicked", false)) {
                activityA2 = this$0.a();
                if (activityA2 == null) {
                    return;
                }
            } else {
                if (!result.getBoolean("extras_second_button_clicked", false)) {
                    return;
                }
                if (!this$0.u || !this$0.v) {
                    Delegate delegate3 = this$0.o;
                    if (delegate3 != null) {
                        delegate3.a();
                        return;
                    }
                    return;
                }
                activityA2 = this$0.a();
                if (activityA2 == null) {
                    return;
                }
            }
            activityA2.finish();
        }
    }

    public final void b(String str, String str2) {
        Activity activityA = a();
        if (activityA == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        try {
            Injection.e(activityA).d(str, str2);
            activityA.startActivity(intent);
            this.z = true;
            this.D.postDelayed(new Runnable() { // from class: co.ujet.android.app.channel.ChannelRouter$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ChannelRouter.a(this.f$0);
                }
            }, F);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(activityA, R.string.ujet_invalid_url_message, 1).show();
            Logger.d("Invalid url configured in external deflection link", new Object[0]);
        }
    }

    public final void b(int i, String str) {
        FragmentManager parentFragmentManager;
        FragmentManager parentFragmentManager2;
        Activity activityA = a();
        if (activityA == null) {
            return;
        }
        if (this.s.a()) {
            Injection.n(activityA).a(UjetErrorCode.NETWORK_ERROR.getErrorCode());
            return;
        }
        if (!ServiceUtil.a(activityA.getApplicationContext(), UjetCallService.class)) {
            activityA.finish();
            if (str != null && str.length() > 0) {
                Injection.e(activityA).a(str, "voicemail");
            }
            int i2 = UjetCallService.K;
            UjetCallService.Companion.a(activityA, i, str, false);
            return;
        }
        Fragment fragment = this.a;
        if (fragment != null && (parentFragmentManager2 = fragment.getParentFragmentManager()) != null) {
            parentFragmentManager2.popBackStack();
        }
        Fragment fragment2 = this.a;
        Fragment fragmentFindFragmentByTag = (fragment2 == null || (parentFragmentManager = fragment2.getParentFragmentManager()) == null) ? null : parentFragmentManager.findFragmentByTag("InCallFragment");
        if (fragmentFindFragmentByTag == null || !(fragmentFindFragmentByTag instanceof InCallFragment)) {
            Toast.makeText(activityA, R.string.ujet_error_call_create_fail_android, 1).show();
            activityA.finish();
            return;
        }
        InCallFragment inCallFragment = (InCallFragment) fragmentFindFragmentByTag;
        inCallFragment.f(true);
        UjetCallService ujetCallService = inCallFragment.F;
        if (ujetCallService == null) {
            inCallFragment.N = i;
            return;
        }
        String strC = RecordingPermissionUtils.Companion.c(ujetCallService);
        CallManager callManager = ujetCallService.i;
        if (callManager != null) {
            callManager.a(i, (String) null, strC);
        }
    }

    public static final void a(ChannelRouter this$0, Map map) {
        FragmentManager parentFragmentManager;
        Channels channels;
        ArrayList arrayListA;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity activityA = this$0.a();
        Context applicationContext = activityA != null ? activityA.getApplicationContext() : null;
        if (applicationContext == null) {
            return;
        }
        Logger.b("permission result", new Object[0]);
        if (PermissionUtil.a(applicationContext)) {
            this$0.d();
            return;
        }
        Activity activityA2 = this$0.a();
        if (activityA2 == null) {
            return;
        }
        UseCaseHandlerKtxKt.a(this$0.i, this$0.m, new ChooseLanguage.RequestValues(), new ChannelRouter$getPreferredLanguage$1(this$0));
        Toast.makeText(activityA2, R.string.ujet_error_ujet_audio_permission_denied_android, 1).show();
        if (this$0.a instanceof ChannelFragment) {
            Menu menu = this$0.p;
            if (menu == null || (channels = menu.getChannels()) == null || (arrayListA = channels.a(this$0.r)) == null || arrayListA.size() != 1) {
                Menu menu2 = this$0.p;
                if ((menu2 != null ? menu2.getRedirect() : null) == null) {
                    return;
                }
            }
            if (this$0.t) {
                Activity activityA3 = this$0.a();
                if (activityA3 == null) {
                    return;
                }
                activityA3.finish();
                return;
            }
            Fragment fragment = this$0.a;
            if (fragment == null || (parentFragmentManager = fragment.getParentFragmentManager()) == null) {
                return;
            }
            parentFragmentManager.popBackStack();
        }
    }

    public final void a(Menu selectedMenu, MenuContactOption redirection) {
        Intrinsics.checkNotNullParameter(selectedMenu, "selectedMenu");
        Intrinsics.checkNotNullParameter(redirection, "redirection");
        Fragment fragment = this.a;
        if (fragment == null || !fragment.isAdded()) {
            return;
        }
        this.p = selectedMenu;
        if (redirection.e()) {
            this.n.b("url", redirection.a());
            String strA = redirection.a();
            Intrinsics.checkNotNullExpressionValue(strA, "redirection.data");
            Activity activityA = a();
            if (activityA == null) {
                return;
            }
            activityA.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strA)));
            Activity activityA2 = a();
            if (activityA2 == null) {
                return;
            }
            activityA2.finish();
            return;
        }
        if (redirection.d()) {
            String strA2 = redirection.a();
            if (strA2 != null && strA2.length() != 0) {
                String strA3 = redirection.a();
                a("manual_redirection", "phone", strA3);
                Fragment fragment2 = this.a;
                Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type co.ujet.android.app.common.BaseFragment");
                int i = PhoneNumberInputFragment.q;
                FragmentHelper.b((BaseFragment) fragment2, PhoneNumberInputFragment.Companion.a(strA3, false, "manual_redirection"), "PhoneNumberInputFragment");
                return;
            }
            String str = this.c.d;
            a("manual_redirection", "phone", str);
            Fragment fragment3 = this.a;
            Intrinsics.checkNotNull(fragment3, "null cannot be cast to non-null type co.ujet.android.app.common.BaseFragment");
            int i2 = PhoneNumberInputFragment.q;
            FragmentHelper.b((BaseFragment) fragment3, PhoneNumberInputFragment.Companion.a(str, false, "manual_redirection"), "PhoneNumberInputFragment");
            return;
        }
        if (redirection.c()) {
            this.n.b("message", (String) null);
            String strA4 = redirection.a();
            Fragment fragment4 = this.a;
            Intrinsics.checkNotNull(fragment4, "null cannot be cast to non-null type co.ujet.android.app.common.BaseFragment");
            MessageFragment messageFragment = new MessageFragment();
            Bundle bundle = new Bundle();
            bundle.putString("title", null);
            bundle.putString("message", strA4);
            messageFragment.setArguments(bundle);
            FragmentHelper.b((BaseFragment) fragment4, messageFragment, "MessageFragment");
            return;
        }
        if (redirection.f()) {
            this.B = true;
            Activity activityA3 = a();
            Context applicationContext = activityA3 != null ? activityA3.getApplicationContext() : null;
            if (!(applicationContext != null ? PermissionUtil.a(applicationContext) : false)) {
                f();
                return;
            }
            int id = selectedMenu.getId();
            Activity activityA4 = a();
            if (activityA4 != null) {
                Context applicationContext2 = activityA4.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "activity.applicationContext");
                RecordingPermissionUtils.Companion.a(id, "temporary_redirection", applicationContext2);
            }
            a(id, "temporary_redirection");
        }
    }

    public final void a(final Menu menu, Channel channel, Company company) {
        List links;
        Context applicationContext;
        String strG;
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.p = menu;
        this.q = channel;
        this.r = company;
        boolean zK = false;
        this.x = company != null ? company.j() : false;
        String recordingOption = menu.getRecordingOption();
        this.y = (recordingOption == null || recordingOption.length() == 0) ? false : Intrinsics.areEqual("record_ask_user", recordingOption);
        this.i.b(this.j, new GetMenus.RequestValues(false, this.d.c, true), new ChannelRouter$getCachedRootMenus$1(this));
        PreSessionSmartActionSetting preSessionSmartActionSettingB = menu.getSdkMenuSetting().b();
        if (preSessionSmartActionSettingB != null) {
            SmartActionManager.b(preSessionSmartActionSettingB);
            SmartActionManager.a(preSessionSmartActionSettingB);
            SmartActionManager.o = preSessionSmartActionSettingB.e();
            this.w = preSessionSmartActionSettingB.a(menu, channel);
        }
        if (channel instanceof EmailChannel) {
            EmailChannel emailChannel = (EmailChannel) channel;
            final String email = emailChannel.getEmail();
            EmailDeflectionType emailDeflectionTypeG = emailChannel.g();
            final String lowerCase = emailDeflectionTypeG != null ? emailDeflectionTypeG.name().toLowerCase() : null;
            if (email == null || email.length() == 0) {
                Activity activityA = a();
                if (activityA == null) {
                    return;
                }
                activityA.finish();
                return;
            }
            if (this.x) {
                b(email, null, lowerCase);
                return;
            }
            Activity activityA2 = a();
            if (activityA2 != null) {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("message/rfc822");
                if (activityA2.getPackageManager().queryIntentActivities(intent, 0).size() > 0) {
                    UseCaseHandler useCaseHandler = this.i;
                    GetMenuPath useCase = this.k;
                    GetMenuPath.RequestValues requestValue = new GetMenuPath.RequestValues(menu.getId(), this.d.c);
                    Function1<GetMenuPath.ResponseValue, Unit> onSuccess = new Function1<GetMenuPath.ResponseValue, Unit>() { // from class: co.ujet.android.app.channel.ChannelRouter$onEmailSelected$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Unit invoke(GetMenuPath.ResponseValue responseValue) {
                            ChannelRouter channelRouter = this.a;
                            String str = email;
                            String str2 = responseValue.a;
                            String str3 = lowerCase;
                            int i = ChannelRouter.G;
                            channelRouter.b(str, str2, str3);
                            return Unit.INSTANCE;
                        }
                    };
                    Function0<Unit> onError = new Function0<Unit>() { // from class: co.ujet.android.app.channel.ChannelRouter$onEmailSelected$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            ChannelRouter channelRouter = this.a;
                            String str = email;
                            String name = menu.getName();
                            String str2 = lowerCase;
                            int i = ChannelRouter.G;
                            channelRouter.b(str, name, str2);
                            return Unit.INSTANCE;
                        }
                    };
                    Intrinsics.checkNotNullParameter(useCaseHandler, "<this>");
                    Intrinsics.checkNotNullParameter(useCase, "useCase");
                    Intrinsics.checkNotNullParameter(requestValue, "requestValue");
                    Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                    Intrinsics.checkNotNullParameter(onError, "onError");
                    useCaseHandler.b(useCase, requestValue, new UseCaseHandlerKtxKt$executeImmediate$3(onSuccess, onError));
                    return;
                }
            }
            Activity activityA3 = a();
            if (activityA3 == null) {
                return;
            }
            Toast.makeText(activityA3, R.string.ujet_error_no_email_client, 1).show();
            return;
        }
        if (channel instanceof InstantCallChannel) {
            Activity activityA4 = a();
            applicationContext = activityA4 != null ? activityA4.getApplicationContext() : null;
            if (!(applicationContext != null ? PermissionUtil.a(applicationContext) : false)) {
                f();
                return;
            }
            Lazy lazy = SmartActionManager.a;
            SmartActionManager.r = CommunicationType.IncomingCall;
            Fragment fragment = this.a;
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type co.ujet.android.app.common.BaseFragment");
            PsaRouter.a(this, (BaseFragment) fragment, this.w, ChannelType.ChannelCall, menu);
            return;
        }
        if (channel instanceof PstnCallChannel) {
            PstnCallChannel pstnCallChannel = (PstnCallChannel) channel;
            Logger.d("PSTN call selected", new Object[0]);
            String str = pstnCallChannel.a;
            if (str != null && str.length() != 0) {
                String str2 = pstnCallChannel.a;
                String deflectionReason = pstnCallChannel.getDeflectionReason();
                a(deflectionReason, "phone", str2);
                Company company2 = this.r;
                zK = company2 != null ? company2.k() : false;
                Fragment fragment2 = this.a;
                Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type co.ujet.android.app.common.BaseFragment");
                int i = PhoneNumberInputFragment.q;
                FragmentHelper.a((BaseFragment) fragment2, PhoneNumberInputFragment.Companion.a(str2, zK, deflectionReason), "PhoneNumberInputFragment");
                return;
            }
            Company company3 = this.r;
            if (company3 == null || (strG = company3.g()) == null) {
                strG = this.c.d;
            }
            String deflectionReason2 = pstnCallChannel.getDeflectionReason();
            a(deflectionReason2, "phone", strG);
            Company company4 = this.r;
            zK = company4 != null ? company4.k() : false;
            Fragment fragment3 = this.a;
            Intrinsics.checkNotNull(fragment3, "null cannot be cast to non-null type co.ujet.android.app.common.BaseFragment");
            int i2 = PhoneNumberInputFragment.q;
            FragmentHelper.a((BaseFragment) fragment3, PhoneNumberInputFragment.Companion.a(strG, zK, deflectionReason2), "PhoneNumberInputFragment");
            return;
        }
        if (channel instanceof ScheduledCallChannel) {
            ScheduledCallChannel scheduledCallChannel = (ScheduledCallChannel) channel;
            Activity activityA5 = a();
            Context applicationContext2 = activityA5 != null ? activityA5.getApplicationContext() : null;
            if (applicationContext2 == null ? false : PermissionUtil.a(applicationContext2)) {
                if (this.t && c()) {
                    zK = true;
                }
                String str3 = scheduledCallChannel.a;
                if (str3 != null && str3.length() > 0) {
                    a(str3, "scheduled_call", (String) null);
                }
                if (zK) {
                    Activity activityA6 = a();
                    if (activityA6 == null) {
                        return;
                    }
                    activityA6.finish();
                    int i3 = UjetScheduleTimePickerActivity.g;
                    UjetScheduleTimePickerActivity.Companion.a(activityA6, str3);
                    return;
                }
                Fragment fragment4 = this.a;
                Intrinsics.checkNotNull(fragment4, "null cannot be cast to non-null type co.ujet.android.app.common.BaseFragment");
                int i4 = ScheduleTimePickerFragment.m;
                Bundle bundle = new Bundle();
                bundle.putString("schedule_call_deflection_type", str3);
                ScheduleTimePickerFragment scheduleTimePickerFragment = new ScheduleTimePickerFragment();
                scheduleTimePickerFragment.setArguments(bundle);
                FragmentHelper.a((BaseFragment) fragment4, scheduleTimePickerFragment, "ScheduleTimePickerFragment");
                return;
            }
            f();
            return;
        }
        if (channel instanceof ChatChannel) {
            Lazy lazy2 = SmartActionManager.a;
            SmartActionManager.r = CommunicationType.Chat;
            Fragment fragment5 = this.a;
            Intrinsics.checkNotNull(fragment5, "null cannot be cast to non-null type co.ujet.android.app.common.BaseFragment");
            PsaRouter.a(this, (BaseFragment) fragment5, this.w, ChannelType.ChannelChat, menu);
            return;
        }
        if (channel instanceof VoicemailChannel) {
            VoicemailChannel voicemailChannel = (VoicemailChannel) channel;
            Activity activityA7 = a();
            applicationContext = activityA7 != null ? activityA7.getApplicationContext() : null;
            if (applicationContext != null ? PermissionUtil.a(applicationContext) : false) {
                a(menu.getId(), voicemailChannel.a);
                return;
            } else {
                f();
                return;
            }
        }
        if (!(channel instanceof ExternalDeflectionLinks) || (links = ((ExternalDeflectionLinks) channel).getLinks()) == null) {
            return;
        }
        ArrayList<ExternalDeflectionLink> arrayList = new ArrayList();
        for (Object obj : links) {
            if (((ExternalDeflectionLink) obj).getEnabled()) {
                arrayList.add(obj);
            }
        }
        for (ExternalDeflectionLink externalDeflectionLink : arrayList) {
            boolean z = c() && links.size() == 1;
            String url = externalDeflectionLink.getUrl();
            if (url != null && url.length() != 0) {
                Logger.b("start external deflection links", new Object[0]);
                this.v = z;
                b(url, externalDeflectionLink.getDeflectionType());
            }
        }
    }

    public final void a(String str, String str2) {
        int i;
        int i2;
        Activity activityA = a();
        if (activityA == null) {
            return;
        }
        if (str2 != null && str2.length() > 0) {
            DeflectedEventManager deflectedEventManagerE = Injection.e(activityA);
            deflectedEventManagerE.a();
            String str3 = deflectedEventManagerE.h;
            if (str3 != null && (i2 = deflectedEventManagerE.g) > 0) {
                deflectedEventManagerE.a(new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.a(str3, str2, str, i2))));
            }
        }
        DeflectedEventManager deflectedEventManagerE2 = Injection.e(activityA);
        deflectedEventManagerE2.a();
        String str4 = deflectedEventManagerE2.h;
        if (str4 == null || (i = deflectedEventManagerE2.g) <= 0) {
            return;
        }
        deflectedEventManagerE2.a(new SendDeflectedEvent.RequestValues(DeflectedEventRequest.a(DeflectedEventData.a(str4, i, str, str2, deflectedEventManagerE2.k))));
    }

    public final void a(String str, String str2, String str3) {
        Activity activityA = a();
        Unit unit = null;
        Context applicationContext = activityA != null ? activityA.getApplicationContext() : null;
        if (applicationContext == null) {
            return;
        }
        if (str3 != null) {
            Injection.e(applicationContext).a(str, str2, str3);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            Injection.e(applicationContext).a(str, str2);
        }
    }

    public final void a(String authority) {
        Intent intentA;
        Intrinsics.checkNotNullParameter(authority, "authority");
        UseCaseHandlerKtxKt.a(this.i, this.m, new ChooseLanguage.RequestValues(), new ChannelRouter$getPreferredLanguage$1(this));
        Activity activityA = a();
        if (activityA == null) {
            return;
        }
        ArrayList arrayListC = SmartActionManager.c();
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListC.iterator();
        while (it.hasNext()) {
            File file = ((MediaFile) it.next()).getFile();
            if (file != null) {
                Context applicationContext = activityA.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
                arrayList.add(a(applicationContext, authority, file));
                Logger.b("File " + file.getName() + " exists: " + file.exists() + "  can read: " + file.canRead(), new Object[0]);
            }
        }
        Activity activityA2 = a();
        if (activityA2 == null || (intentA = a(arrayList, true)) == null) {
            return;
        }
        Activity activityA3 = a();
        if (activityA3 != null && intentA.resolveActivityInfo(activityA3.getPackageManager(), 0) != null) {
            activityA2.startActivity(Intent.createChooser(intentA, activityA2.getString(R.string.ujet_email_send_to)));
            this.C = true;
            return;
        }
        Intent intentA2 = a(arrayList, false);
        if ((intentA2 != null ? intentA2.resolveActivity(activityA2.getPackageManager()) : null) != null) {
            activityA2.startActivity(intentA2);
            return;
        }
        Context applicationContext2 = activityA2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "activity.applicationContext");
        String strD = PsaUtil.Companion.d(applicationContext2);
        if (strD == null) {
            return;
        }
        Context applicationContext3 = activityA2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext3, "activity.applicationContext");
        String strE = PsaUtil.Companion.e(applicationContext3);
        int i = R.string.ujet_email_subject;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = activityA2.getString(i, a.a(new Object[]{strE}, 1, "[%s]", "format(...)"));
        Intrinsics.checkNotNullExpressionValue(string, "activity.getString(R.str….format(\"[%s]\", subject))");
        EmailUtil.a(activityA2, strD, string);
    }

    public static final void a(ChannelRouter this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.A = true;
    }

    public final void a(int i, String str) {
        String tag;
        if (str == null) {
            final LocalRepository localRepository = this.e;
            ApiManager apiManager = this.h;
            int iA = localRepository.getCallRepository().a();
            String language = localRepository.getUserPreferredLanguage();
            if (iA == 0) {
                Intrinsics.checkNotNullExpressionValue(language, "language");
                apiManager.a(i, language, new ApiCallback<WaitTimes>() { // from class: co.ujet.android.app.channel.ChannelRouter$setExpectedCallWaitTime$1
                    @Override // co.ujet.android.api.lib.ApiCallback
                    public final void a(HttpRequest httpRequest, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        long jCoerceAtLeast = (((long) RangesKt.coerceAtLeast(30, 86400)) * 1000) + System.currentTimeMillis();
                        localRepository.getCallRepository().a(86400);
                        localRepository.getCallRepository().b(jCoerceAtLeast);
                    }

                    @Override // co.ujet.android.api.lib.ApiCallback
                    public final void a(HttpRequest httpRequest, ApiResponse response) {
                        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                        Intrinsics.checkNotNullParameter(response, "response");
                        WaitTimes waitTimes = (WaitTimes) response.c;
                        int iB = (response.a != 200 || waitTimes == null) ? 86400 : waitTimes.b();
                        long jCoerceAtLeast = (((long) RangesKt.coerceAtLeast(30, iB)) * 1000) + System.currentTimeMillis();
                        localRepository.getCallRepository().a(iB);
                        localRepository.getCallRepository().b(jCoerceAtLeast);
                    }
                });
            } else {
                localRepository.getCallRepository().b((((long) RangesKt.coerceAtLeast(30, iA)) * 1000) + System.currentTimeMillis());
            }
            if (this.y) {
                Activity activityA = a();
                if (activityA != null) {
                    Context applicationContext = activityA.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
                    RecordingPermissionUtils.Companion.a(i, null, applicationContext);
                }
                Activity activityA2 = a();
                if (activityA2 == null) {
                    return;
                }
                String string = HtmlCompat.fromHtml(activityA2.getString(R.string.ujet_ask_to_record_description, ApplicationUtil.c(activityA2)), 0).toString();
                int i2 = ConfirmationDialogFragment.x;
                Fragment fragment = this.a;
                if (fragment == null || (tag = fragment.getTag()) == null) {
                    return;
                }
                String string2 = activityA2.getString(R.string.ujet_channel_title);
                String string3 = activityA2.getString(R.string.ujet_common_yes);
                Intrinsics.checkNotNullExpressionValue(string3, "activity.getString(R.string.ujet_common_yes)");
                String string4 = activityA2.getString(R.string.ujet_common_no);
                Intrinsics.checkNotNullExpressionValue(string4, "activity.getString(R.string.ujet_common_no)");
                ConfirmationDialogFragment.Companion.a(tag, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION, string2, string, string3, string4).show(this.a.getParentFragmentManager(), "Confirmation Dialog Fragment");
                return;
            }
            Activity activityA3 = a();
            if (activityA3 != null) {
                Context applicationContext2 = activityA3.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "activity.applicationContext");
                RecordingPermissionUtils.Companion.a("recording_permission_not_asked", applicationContext2);
            }
            b(i, (String) null);
            return;
        }
        Activity activityA4 = a();
        if (activityA4 != null) {
            Context applicationContext3 = activityA4.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "activity.applicationContext");
            RecordingPermissionUtils.Companion.a(i, str, applicationContext3);
        }
        b(i, str);
    }

    public final void a(int i) {
        FragmentManager parentFragmentManager;
        FragmentManager parentFragmentManager2;
        Activity context = a();
        if (context == null) {
            return;
        }
        if (!ServiceUtil.a(context.getApplicationContext(), UjetChatService.class)) {
            context.finish();
            boolean z = UjetChatService.J;
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) UjetChatService.class);
            intent.putExtra("menu_id", i);
            ContextCompat.startForegroundService(context, intent);
            return;
        }
        Fragment fragment = this.a;
        if (fragment != null && (parentFragmentManager2 = fragment.getParentFragmentManager()) != null) {
            parentFragmentManager2.popBackStack();
        }
        Fragment fragment2 = this.a;
        Fragment fragmentFindFragmentByTag = (fragment2 == null || (parentFragmentManager = fragment2.getParentFragmentManager()) == null) ? null : parentFragmentManager.findFragmentByTag("ChatFragment");
        if (fragmentFindFragmentByTag == null || !(fragmentFindFragmentByTag instanceof ChatFragment)) {
            Toast.makeText(context, R.string.ujet_error_chat_connect_fail_android, 1).show();
            context.finish();
        } else {
            ChatFragment chatFragment = (ChatFragment) fragmentFindFragmentByTag;
            chatFragment.f(true);
            chatFragment.k(i);
        }
    }
}

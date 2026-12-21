package co.ujet.android.clean.presentation.email;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import co.ujet.android.R;
import co.ujet.android.UjetEventListener;
import co.ujet.android.UjetEventType;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.a;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.app.common.MenuData;
import co.ujet.android.app.csat.UjetCsatActivity;
import co.ujet.android.app.survey.UjetSurveyActivity;
import co.ujet.android.clean.data.email.EmailRepositoryImpl;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.email.usecase.SendEmail;
import co.ujet.android.clean.domain.enduser.usecase.GetEndUser;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetMenuPath;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.clean.presentation.media.source.MediaSourceDialogFragment;
import co.ujet.android.common.util.EventNotificationDataHelper;
import co.ujet.android.common.util.StringUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.libs.graffiti.Graffiti;
import co.ujet.android.commons.libs.graffiti.misc.GraffitiChaining;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.commons.util.FileUtil;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.constant.EmailStatus;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.extensions.FragmentExtensionsKt;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.receiver.NetworkConnectionReceiver;
import co.ujet.android.service.UjetChatService;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.textview.AutoResizeTextView;
import co.ujet.android.ui.util.DesignUtil;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/clean/presentation/email/EmailFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/clean/presentation/email/EmailContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nEmailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmailFragment.kt\nco/ujet/android/clean/presentation/email/EmailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,770:1\n1#2:771\n13411#3,3:772\n*S KotlinDebug\n*F\n+ 1 EmailFragment.kt\nco/ujet/android/clean/presentation/email/EmailFragment\n*L\n683#1:772,3\n*E\n"})
public final class EmailFragment extends BaseFragment implements EmailContract.View {
    public static final /* synthetic */ int E = 0;
    public String A;
    public String B;
    public EmailPresenter e;
    public AutoResizeTextView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public FancyButton n;
    public EditText o;
    public EditText p;
    public EditText q;
    public ImageView r;
    public RelativeLayout[] s;
    public String u;
    public String v;
    public boolean w;
    public boolean x;
    public LinearLayout y;
    public RelativeLayout z;
    public final NetworkConnectionReceiver t = new NetworkConnectionReceiver(null, null);
    public final List C = Arrays.asList(MediaFile.Status.Selected, MediaFile.Status.Pending);
    public final Handler D = new Handler(Looper.getMainLooper());

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004¨\u0006\u0010"}, d2 = {"Lco/ujet/android/clean/presentation/email/EmailFragment$Companion;", "", "", "ARGS_DEFLECTION_TYPE", "Ljava/lang/String;", "ARGS_EMAIL", "ARGS_IS_DEFLECTED_FROM_CALL", "", "NUMBER_OF_ITEMS_PER_SCREEN", "D", "", "REQUEST_CODE_ATTACHMENT_RESPONSE", "I", "REQUEST_CODE_CHANGES_LOST_ALERT_RESPONSE", "REQUEST_CODE_EMAIL_DELIVERED_ALERT_RESPONSE", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public static final void a(EmailFragment emailFragment, String str, String str2) {
        Intrinsics.checkNotNullParameter(emailFragment, "this$0");
        Intrinsics.checkNotNullParameter(str, "$attachmentText");
        Intrinsics.checkNotNullParameter(str2, "$sizeLimit");
        TextView textView = emailFragment.j;
        if (textView == null) {
            return;
        }
        textView.setContentDescription(str + " " + emailFragment.getString(R.string.ujet_common_optional) + " " + str2);
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void A() {
        TextView textView = this.g;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final boolean A0() {
        EditText editText = this.q;
        return String.valueOf(editText != null ? editText.getText() : null).length() > 0;
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void C() {
        FancyButton fancyButton = this.n;
        if (fancyButton != null) {
            fancyButton.setEnabled(false);
        }
        FancyButton fancyButton2 = this.n;
        if (fancyButton2 != null) {
            fancyButton2.setIndicatorVisible(true);
        }
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void D(boolean z) {
        ImageView imageView;
        FragmentActivity activity;
        ImageView imageView2 = this.r;
        if (imageView2 != null) {
            imageView2.setVisibility(z ? 0 : 8);
        }
        if (!z || !this.x || (imageView = this.r) == null || (activity = getActivity()) == null) {
            return;
        }
        imageView.requestFocus();
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        Object systemService = activity.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        accessibilityUtil.setupInitialFocus((AccessibilityManager) systemService, imageView);
    }

    public final void D0() {
        getParentFragmentManager().setFragmentResultListener("EmailFragment", this, new FragmentResultListener() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$$ExternalSyntheticLambda7
            public final void onFragmentResult(String str, Bundle bundle) {
                EmailFragment.a(this.f$0, str, bundle);
            }
        });
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void H() {
        y0();
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void I1() {
        RelativeLayout.LayoutParams layoutParams;
        TextView textView;
        EditText editText = this.q;
        if (TextUtils.isEmpty(String.valueOf(editText != null ? editText.getText() : null))) {
            TextView textView2 = this.i;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = this.k;
            ViewGroup.LayoutParams layoutParams2 = textView3 != null ? textView3.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams3 = layoutParams2 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams3 != null) {
                TextView textView4 = this.i;
                if (textView4 == null) {
                    return;
                } else {
                    layoutParams3.addRule(3, textView4.getId());
                }
            }
            TextView textView5 = this.l;
            ViewGroup.LayoutParams layoutParams4 = textView5 != null ? textView5.getLayoutParams() : null;
            layoutParams = layoutParams4 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams4 : null;
            if (layoutParams == null || (textView = this.i) == null) {
                return;
            }
        } else {
            TextView textView6 = this.i;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            TextView textView7 = this.k;
            ViewGroup.LayoutParams layoutParams5 = textView7 != null ? textView7.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams6 = layoutParams5 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams6 != null) {
                TextView textView8 = this.g;
                if (textView8 == null) {
                    return;
                } else {
                    layoutParams6.addRule(3, textView8.getId());
                }
            }
            TextView textView9 = this.l;
            ViewGroup.LayoutParams layoutParams7 = textView9 != null ? textView9.getLayoutParams() : null;
            layoutParams = layoutParams7 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams7 : null;
            if (layoutParams == null || (textView = this.g) == null) {
                return;
            }
        }
        layoutParams.addRule(3, textView.getId());
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void J(boolean z) {
        TextView textView;
        if (getActivity() == null || !isAdded() || (textView = this.m) == null) {
            return;
        }
        textView.setVisibility(z ? 0 : 8);
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void R1() {
        Intrinsics.checkNotNullParameter("EmailFragment", "requestKey");
        Bundle bundle = new Bundle();
        bundle.putString("args_request_key", "EmailFragment");
        bundle.putInt("args_request_code", 101);
        MediaSourceDialogFragment mediaSourceDialogFragment = new MediaSourceDialogFragment();
        mediaSourceDialogFragment.setArguments(bundle);
        FragmentManager fragmentManager = getFragmentManager();
        if (!isAdded() || fragmentManager == null) {
            return;
        }
        fragmentManager.beginTransaction().add(mediaSourceDialogFragment, "MediaSourceDialogFragment").commitAllowingStateLoss();
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void b(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "eventData");
        Injection.c();
        Intrinsics.checkNotNullParameter(map, "eventData");
        UjetEventListener ujetEventListener = UjetInternal.INSTANCE.getUjetEventListener();
        if (ujetEventListener != null) {
            ujetEventListener.onEvent(UjetEventType.EmailSubmitted, map);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void c(boolean z, boolean z2) {
        String string;
        String string2;
        int i;
        if (!isAdded() || isStateSaved()) {
            return;
        }
        if (z) {
            string = getString(R.string.ujet_email_dismiss_alert_title);
            string2 = getString(R.string.ujet_email_dismiss_alert_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(string.ujet_email_dismiss_alert_message)");
            i = 100;
        } else if (z2) {
            string2 = getString(R.string.ujet_email_sent_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(string.ujet_email_sent_message)");
            SmartActionManager.b();
            i = 102;
            string = null;
        } else {
            string = getString(R.string.ujet_email_sending_error_title);
            string2 = getString(R.string.ujet_email_sending_error_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(string.ujet_email_sending_error_message)");
            i = 0;
        }
        EmailAlertDialogFragment.Companion.a("EmailFragment", i, string, string2, z, z2).show(getParentFragmentManager(), "EmailAlertDialogFragment");
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void f1() {
        FancyButton fancyButton = this.n;
        if (fancyButton != null) {
            fancyButton.setEnabled(true);
        }
        FancyButton fancyButton2 = this.n;
        if (fancyButton2 != null) {
            fancyButton2.setIndicatorVisible(false);
        }
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void g(boolean z) {
        FancyButton fancyButton = this.n;
        if (fancyButton == null) {
            return;
        }
        fancyButton.setEnabled(z);
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void i(String str) {
        Intrinsics.checkNotNullParameter(str, "endUserName");
        EditText editText = this.o;
        if (editText != null) {
            editText.setText(str);
        }
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void j() {
        FragmentActivity activity = getActivity();
        if (activity == null || !isAdded()) {
            return;
        }
        int i = UjetCsatActivity.i;
        UjetCsatActivity.Companion.a(activity);
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void m(String str) {
        Intrinsics.checkNotNullParameter(str, "endUserEmailId");
        EditText editText = this.p;
        if (editText != null) {
            editText.setText(str);
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        D0();
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            this.v = arguments != null ? arguments.getString("email_deflection_type") : null;
            Bundle arguments2 = getArguments();
            this.w = arguments2 != null ? arguments2.getBoolean("deflected_from_call", false) : false;
            Bundle arguments3 = getArguments();
            this.u = arguments3 != null ? arguments3.getString("customer_email") : null;
        }
        setRetainInstance(true);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        UjetContext ujetContextM = Injection.m(activity);
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(activity, "context");
        GetSelectedMenu getSelectedMenu = new GetSelectedMenu(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetMenuPath getMenuPath = new GetMenuPath(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetMenus getMenus = new GetMenus(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        ChooseLanguage chooseLanguage = new ChooseLanguage(Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetEndUser getEndUser = new GetEndUser(Injection.g(activity));
        UploadRepository uploadRepositoryP = Injection.p(activity);
        Intrinsics.checkNotNullParameter(activity, "context");
        LocalRepository localRepository = LocalRepository.getInstance(activity, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        Intrinsics.checkNotNullParameter(activity, "context");
        ApiManager apiManagerA = Injection.a(activity);
        if (EmailRepositoryImpl.b == null) {
            EmailRepositoryImpl.b = new EmailRepositoryImpl(apiManagerA);
        }
        EmailRepositoryImpl emailRepositoryImpl = EmailRepositoryImpl.b;
        Intrinsics.checkNotNullExpressionValue(emailRepositoryImpl, "getInstance(provideApiClient(context))");
        this.e = new EmailPresenter(ujetContextM, this, useCaseHandlerD, getSelectedMenu, getMenuPath, getMenus, chooseLanguage, getEndUser, uploadRepositoryP, localRepository, new SendEmail(emailRepositoryImpl), Injection.e(activity), this.u, this.v, this.w);
        this.x = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        AutoResizeTextView autoResizeTextView;
        ImageView imageView;
        ImageButton imageButton;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_email, viewGroup, false);
        viewInflate.setBackgroundColor(p0().getPrimaryBackgroundColor());
        TextView textView = (TextView) viewInflate.findViewById(R.id.end_user_name);
        if (textView != null) {
            UjetViewStyler.stylePrimaryText(p0(), textView);
            UjetViewStyler.overrideTypeface(p0(), textView);
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.end_user_name_optional_text);
        if (textView2 != null) {
            UjetViewStyler.styleSecondaryText(p0(), textView2);
            UjetViewStyler.overrideTypeface(p0(), textView2);
            textView2.setText("(" + getString(R.string.ujet_common_optional) + ")");
        }
        EditText editText = (EditText) viewInflate.findViewById(R.id.name_edit_text);
        if (editText != null) {
            editText.setBackground(v0());
            editText.setTextColor(p0().getTextSecondaryColor());
            editText.setHintTextColor(p0().getPickerTextNoCenterColor());
            UjetViewStyler.overrideTypeface(p0(), editText);
            AccessibilityUtil.INSTANCE.overrideContentDescription(editText, getString(R.string.ujet_email_name_input_hint) + " " + getString(R.string.ujet_common_optional));
        } else {
            editText = null;
        }
        this.o = editText;
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.end_user_email);
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(textView3, "emailTextView");
        UjetViewStyler.stylePrimaryText(ujetStyleP0, textView3);
        UjetViewStyler.overrideTypeface(p0(), textView3);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.end_user_email_optional_text);
        if (textView4 != null) {
            UjetViewStyler.styleSecondaryText(p0(), textView4);
            UjetViewStyler.overrideTypeface(p0(), textView4);
            textView4.setText("(" + getString(R.string.ujet_survey_required_text) + ")");
        }
        TextView textView5 = (TextView) viewInflate.findViewById(R.id.email_edit_text_warning);
        this.h = textView5;
        if (textView5 != null) {
            UjetViewStyler.overrideTypeface(p0(), textView5);
        }
        TextView textView6 = this.h;
        if (textView6 != null) {
            textView6.setAccessibilityLiveRegion(1);
        }
        final EditText editText2 = (EditText) viewInflate.findViewById(R.id.email_edit_text);
        if (editText2 != null) {
            editText2.setBackground(v0());
            editText2.setTextColor(p0().getTextSecondaryColor());
            editText2.setHintTextColor(p0().getPickerTextNoCenterColor());
            UjetViewStyler.overrideTypeface(p0(), editText2);
            AccessibilityUtil.INSTANCE.overrideContentDescription(editText2, getString(R.string.ujet_email_email_input_hint) + " " + getString(R.string.ujet_survey_required_text));
            editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    EmailFragment.a(this.f$0, editText2, view, z);
                }
            });
        } else {
            editText2 = null;
        }
        this.p = editText2;
        TextView textView7 = (TextView) viewInflate.findViewById(R.id.message_text_view);
        UjetStyle ujetStyleP1 = p0();
        Intrinsics.checkNotNullExpressionValue(textView7, "messageTextView");
        UjetViewStyler.stylePrimaryText(ujetStyleP1, textView7);
        UjetViewStyler.overrideTypeface(p0(), textView7);
        TextView textView8 = (TextView) viewInflate.findViewById(R.id.message_text_view_optional_text);
        if (textView8 != null) {
            UjetViewStyler.styleSecondaryText(p0(), textView8);
            UjetViewStyler.overrideTypeface(p0(), textView8);
            textView8.setText("(" + getString(R.string.ujet_survey_required_text) + ")");
        }
        AppCompatTextView appCompatTextView = (AutoResizeTextView) viewInflate.findViewById(R.id.instruction_message);
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
            UjetViewStyler.styleSecondaryText(p0(), appCompatTextView);
            UjetViewStyler.overrideTypeface(p0(), appCompatTextView);
            autoResizeTextView = appCompatTextView;
        } else {
            autoResizeTextView = 0;
        }
        this.f = autoResizeTextView;
        TextView textView9 = (TextView) viewInflate.findViewById(R.id.message_edit_text_warning);
        this.i = textView9;
        if (textView9 != null) {
            textView9.setAccessibilityLiveRegion(1);
        }
        TextView textView10 = this.i;
        if (textView10 != null) {
            UjetViewStyler.overrideTypeface(p0(), textView10);
        }
        final EditText editText3 = (EditText) viewInflate.findViewById(R.id.message_edit_text);
        if (editText3 != null) {
            editText3.setBackground(v0());
            editText3.setTextColor(p0().getTextSecondaryColor());
            editText3.setHintTextColor(p0().getPickerTextNoCenterColor());
            UjetViewStyler.overrideTypeface(p0(), editText3);
            AccessibilityUtil.INSTANCE.overrideContentDescription(editText3, getString(R.string.ujet_email_message_input_hint) + " " + getString(R.string.ujet_survey_required_text));
            editText3.addTextChangedListener(new TextWatcher() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$onCreateView$10$1
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    Intrinsics.checkNotNullParameter(editable, "editable");
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                    EmailPresenter emailPresenter = this.a.e;
                    if (emailPresenter != null) {
                        String string = charSequence.toString();
                        if (emailPresenter.b.isActive()) {
                            emailPresenter.r = !TextUtils.isEmpty(string) && string.length() <= 10000;
                            if (TextUtils.isEmpty(string) || string.length() <= 8750.0f) {
                                emailPresenter.b.A();
                            } else {
                                emailPresenter.b.b(string.length());
                            }
                            emailPresenter.b.g(emailPresenter.d());
                        }
                    }
                }
            });
            editText3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    EmailFragment.a(this.f$0, view, z);
                }
            });
            final String strG = SmartActionManager.g();
            if (strG.length() > 0) {
                editText3.post(new Runnable() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        EmailFragment.a(editText3, strG);
                    }
                });
            }
        } else {
            editText3 = null;
        }
        this.q = editText3;
        TextView textView11 = (TextView) viewInflate.findViewById(R.id.max_length_warning);
        if (textView11 != null) {
            textView11.setTextColor(p0().getColorText());
            UjetViewStyler.overrideTypeface(p0(), textView11);
            textView11.setAccessibilityLiveRegion(1);
            textView11.setVisibility(8);
        } else {
            textView11 = null;
        }
        this.g = textView11;
        TextView textView12 = (TextView) viewInflate.findViewById(R.id.attachment_text_view);
        if (textView12 != null) {
            UjetViewStyler.stylePrimaryText(p0(), textView12);
            UjetViewStyler.overrideTypeface(p0(), textView12);
        } else {
            textView12 = null;
        }
        this.k = textView12;
        TextView textView13 = (TextView) viewInflate.findViewById(R.id.attachment_text_view_optional_text);
        if (textView13 != null) {
            UjetViewStyler.styleSecondaryText(p0(), textView13);
            UjetViewStyler.overrideTypeface(p0(), textView13);
            textView13.setText("(" + getString(R.string.ujet_common_optional) + ")");
        } else {
            textView13 = null;
        }
        this.l = textView13;
        TextView textView14 = (TextView) viewInflate.findViewById(R.id.size_limit_text);
        if (textView14 != null) {
            UjetViewStyler.styleSecondaryText(p0(), textView14);
            UjetViewStyler.overrideTypeface(p0(), textView14);
            textView14.setAccessibilityLiveRegion(1);
            textView14.addTextChangedListener(new TextWatcher() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$onCreateView$14$1
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    Intrinsics.checkNotNullParameter(editable, "editable");
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                    EmailFragment emailFragment = this.a;
                    if (emailFragment.x) {
                        return;
                    }
                    emailFragment.x1();
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                }
            });
        } else {
            textView14 = null;
        }
        this.j = textView14;
        TextView textView15 = (TextView) viewInflate.findViewById(R.id.attachment_missing_warning);
        if (textView15 != null) {
            textView15.setAccessibilityLiveRegion(1);
            textView15.setContentDescription(getString(R.string.ujet_email_attachments_error_psa));
            textView15.setVisibility(8);
            UjetViewStyler.overrideTypeface(p0(), textView15);
        } else {
            textView15 = null;
        }
        this.m = textView15;
        final FancyButton fancyButton = (FancyButton) viewInflate.findViewById(R.id.send_button);
        if (fancyButton != null) {
            fancyButton.setText(getString(R.string.ujet_common_send));
            UjetViewStyler.stylePrimaryButton(p0(), fancyButton);
            fancyButton.setCustomTypeFace(p0().getTypeFace());
            fancyButton.setEnabled(false);
            fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EmailFragment.a(this.f$0, fancyButton, view);
                }
            });
        } else {
            fancyButton = null;
        }
        this.n = fancyButton;
        this.y = (LinearLayout) viewInflate.findViewById(R.id.attachment_preview_layout);
        View viewFindViewById = viewInflate.findViewById(R.id.attachment_1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.attachment_1)");
        View viewFindViewById2 = viewInflate.findViewById(R.id.attachment_2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.attachment_2)");
        View viewFindViewById3 = viewInflate.findViewById(R.id.attachment_3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.attachment_3)");
        View viewFindViewById4 = viewInflate.findViewById(R.id.attachment_4);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "view.findViewById(R.id.attachment_4)");
        View viewFindViewById5 = viewInflate.findViewById(R.id.attachment_5);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "view.findViewById(R.id.attachment_5)");
        this.s = new RelativeLayout[]{viewFindViewById, viewFindViewById2, viewFindViewById3, viewFindViewById4, viewFindViewById5};
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.attachment_add);
        this.z = relativeLayout;
        if (relativeLayout == null || (imageView = (ImageView) relativeLayout.findViewById(R.id.imageView)) == null) {
            imageView = null;
        } else {
            imageView.setClickable(true);
            imageView.setContentDescription(getString(R.string.ujet_email_attachments_title) + "+" + getString(R.string.ujet_common_optional));
            AccessibilityUtil.INSTANCE.addButtonRole(imageView);
            if (q0() != null) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                DisplayMetrics displayMetricsQ0 = q0();
                layoutParams.width = (int) (((double) (displayMetricsQ0 != null ? displayMetricsQ0.widthPixels : 0)) / 3.5d);
                FancyButton fancyButton2 = this.n;
                ViewGroup.LayoutParams layoutParams2 = fancyButton2 != null ? fancyButton2.getLayoutParams() : null;
                if (layoutParams2 != null) {
                    DisplayMetrics displayMetricsQ1 = q0();
                    layoutParams2.width = displayMetricsQ1 != null ? displayMetricsQ1.widthPixels : 0;
                }
                imageView.requestLayout();
            }
            imageView.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EmailFragment.a(this.f$0, view);
                }
            });
        }
        this.r = imageView;
        RelativeLayout relativeLayout2 = this.z;
        if (relativeLayout2 != null && (imageButton = (ImageButton) relativeLayout2.findViewById(R.id.removeButton)) != null) {
            imageButton.setClickable(true);
            imageButton.setContentDescription(getString(R.string.ujet_email_attachments_remove_alert_message));
            imageButton.setVisibility(8);
        }
        FragmentExtensionsKt.a(this, R.menu.ujet_menu_exit, new Function1<MenuItem, Unit>() { // from class: co.ujet.android.clean.presentation.email.EmailFragment.onCreateView.19
            public final Object invoke(Object obj) {
                MenuItem menuItem = (MenuItem) obj;
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                EmailFragment emailFragment = EmailFragment.this;
                String strValueOf = String.valueOf(menuItem.getTitle());
                int i = EmailFragment.E;
                emailFragment.K(strValueOf);
                return Unit.INSTANCE;
            }
        }, new Function1<Integer, Boolean>() { // from class: co.ujet.android.clean.presentation.email.EmailFragment.onCreateView.20
            public final Object invoke(Object obj) {
                int iIntValue = ((Number) obj).intValue();
                boolean z = false;
                if (iIntValue != R.id.ujet_menu_item_exit) {
                    if (iIntValue == 16908332) {
                        EmailPresenter emailPresenter = EmailFragment.this.e;
                        if (emailPresenter != null) {
                            emailPresenter.e();
                        }
                    }
                    return Boolean.valueOf(z);
                }
                EmailPresenter emailPresenter2 = EmailFragment.this.e;
                if (emailPresenter2 != null && emailPresenter2.b.isActive()) {
                    if (emailPresenter2.b.A0() || emailPresenter2.x) {
                        emailPresenter2.b.c(true, false);
                    } else {
                        emailPresenter2.a();
                    }
                }
                z = true;
                return Boolean.valueOf(z);
            }
        });
        ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
        Context context = viewInflate.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context)) {
            ScrollView scrollView = (ScrollView) viewInflate.findViewById(R.id.scroll_view_container);
            Context context2 = scrollView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            int iDpToPx = (int) DesignUtil.dpToPx(context2, 20);
            Context context3 = scrollView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            scrollView.setPadding(iDpToPx, 0, (int) DesignUtil.dpToPx(context3, 20), 0);
        }
        if (getActivity() != null && isAdded()) {
            UjetBaseActivity activity = getActivity();
            ActionBar supportActionBar = activity != null ? activity.getSupportActionBar() : null;
            if (supportActionBar != null) {
                String string = getString(R.string.ujet_channel_menu_email);
                Intrinsics.checkNotNullExpressionValue(string, "getString(string.ujet_channel_menu_email)");
                String upperCase = string.toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                supportActionBar.setTitle(upperCase);
                supportActionBar.setDisplayHomeAsUpEnabled(true);
            }
        }
        y0();
        return viewInflate;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroy() {
        super.onDestroy();
        EmailPresenter emailPresenter = this.e;
        if (emailPresenter != null) {
            emailPresenter.i.b();
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f = null;
        this.g = null;
        this.m = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.y = null;
        this.z = null;
        this.D.removeCallbacksAndMessages(null);
    }

    public final void onDetach() {
        super.onDetach();
        getParentFragmentManager().clearFragmentResultListener("EmailFragment");
    }

    public final void onPause() {
        super.onPause();
        Context activity = getActivity();
        if (activity != null) {
            this.t.b(activity);
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        super.onResume();
        EmailPresenter emailPresenter = this.e;
        if (emailPresenter != null) {
            emailPresenter.g();
        }
        Context activity = getActivity();
        if (activity != null) {
            this.t.a(activity);
        }
        x0();
    }

    public final DisplayMetrics q0() {
        WindowManager windowManager;
        Display defaultDisplay;
        if (getActivity() == null || !isAdded()) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        FragmentActivity activity = getActivity();
        if (activity != null && (windowManager = activity.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return displayMetrics;
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void r(boolean z) {
        if (z) {
            finish();
        } else {
            getParentFragmentManager().popBackStack();
        }
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void t() {
        Logger.b("Stopping potentially ongoing chats", new Object[0]);
        Context context = getContext();
        if (context != null) {
            context.stopService(new Intent(getContext(), (Class<?>) UjetChatService.class));
        }
    }

    public final StateListDrawable v0() {
        int dimensionPixelSize = getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_channel_button_stroke);
        float buttonRadius = p0().getButtonRadius();
        return DesignUtil.getStateListDrawable(DesignUtil.createRoundedRectangleDrawable(p0().getPrimaryBackgroundColor(), p0().getPickerSeparatorColor(), dimensionPixelSize, buttonRadius), DesignUtil.createRoundedRectangleDrawable(p0().getTextFocusBackgroundColor(), p0().getPickerSeparatorColor(), dimensionPixelSize, buttonRadius));
    }

    public final void x0() {
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    EmailFragment.a(this.f$0);
                }
            });
        }
        AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, this.a, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$handleKeyboardAccessibility$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                EditText editText = this.a.o;
                if (editText != null) {
                    editText.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$handleKeyboardAccessibility$3
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                EmailPresenter emailPresenter = this.a.e;
                if (emailPresenter != null) {
                    emailPresenter.e();
                }
                return Boolean.TRUE;
            }
        }, null, null, 220, null);
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void x1() {
        final String strA;
        TextView textView = this.j;
        if (textView != null) {
            textView.setContentDescription("");
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        UploadRepository uploadRepositoryP = Injection.p(activity);
        List list = this.C;
        Intrinsics.checkNotNullExpressionValue(list, "pendingUploadStatuses");
        double fileSizeInMB = FileUtil.getFileSizeInMB(uploadRepositoryP.b(list));
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            return;
        }
        UploadRepository uploadRepositoryP2 = Injection.p(activity2);
        List list2 = this.C;
        Intrinsics.checkNotNullExpressionValue(list2, "pendingUploadStatuses");
        double fileSizeInMB2 = FileUtil.getFileSizeInMB(uploadRepositoryP2.c(list2));
        EmailPresenter emailPresenter = this.e;
        Integer numValueOf = emailPresenter != null ? Integer.valueOf(emailPresenter.c()) : null;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        final String strA2 = a.a(new Object[]{String.valueOf(numValueOf)}, 1, getString(R.string.ujet_email_attachments_title) + " (%1$s / 5)", "format(...)");
        if (numValueOf != null && numValueOf.intValue() == 0) {
            strA = getString(R.string.ujet_email_size_limit);
        } else if (numValueOf != null && numValueOf.intValue() == 5) {
            strA = a.a(new Object[]{String.valueOf(fileSizeInMB2)}, 1, getString(R.string.ujet_email_attachments_description) + " MB", "format(...)");
        } else {
            strA = a.a(new Object[]{String.valueOf(fileSizeInMB)}, 1, getString(R.string.ujet_email_attachments_remaining_description) + " MB", "format(...)");
        }
        Intrinsics.checkNotNullExpressionValue(strA, "when (count) {\n         …ize.toString())\n        }");
        this.D.postDelayed(new Runnable() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                EmailFragment.a(this.f$0, strA2, strA);
            }
        }, AccessibilityUtil.INSTANCE.getACCESSIBILITY_WAIT_TIMER());
    }

    public final void y0() {
        ViewParent parent;
        Context context = getContext();
        if (context == null) {
            return;
        }
        RelativeLayout[] relativeLayoutArr = this.s;
        if (relativeLayoutArr != null) {
            int length = relativeLayoutArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                RelativeLayout relativeLayout = relativeLayoutArr[i];
                int i3 = i2 + 1;
                ImageView imageView = (ImageView) relativeLayout.findViewById(R.id.imageView);
                ImageButton imageButton = (ImageButton) relativeLayout.findViewById(R.id.removeButton);
                DisplayMetrics displayMetricsQ0 = q0();
                int iDpToPx = displayMetricsQ0 != null ? (int) (((double) displayMetricsQ0.heightPixels) / 3.5d) : (int) DesignUtil.dpToPx(context, 80);
                DisplayMetrics displayMetricsQ1 = q0();
                int iDpToPx2 = displayMetricsQ1 != null ? (int) (((double) displayMetricsQ1.widthPixels) / 3.5d) : (int) DesignUtil.dpToPx(context, 100);
                if (q0() != null) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if (!Degrees.a(Degrees.a(context))) {
                        iDpToPx /= 2;
                    }
                    layoutParams.height = iDpToPx;
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    if (Degrees.a(Degrees.a(context))) {
                        iDpToPx2 /= 2;
                    }
                    layoutParams2.width = iDpToPx2;
                    imageView.requestLayout();
                }
                EmailPresenter emailPresenter = this.e;
                if (i2 < (emailPresenter != null ? emailPresenter.b().size() : 0)) {
                    EmailPresenter emailPresenter2 = this.e;
                    final MediaFile mediaFile = emailPresenter2 != null ? (MediaFile) emailPresenter2.b().get(i2) : null;
                    if (mediaFile == null) {
                        continue;
                    } else {
                        Intrinsics.checkNotNullExpressionValue(mediaFile, "presenter?.getUploadMedi… ?: return@forEachIndexed");
                        GraffitiChaining graffitiChainingDiskCache = Graffiti.INSTANCE.with(getActivity()).from(mediaFile.getThumbnailFilename()).diskCache(false);
                        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                        graffitiChainingDiskCache.into(imageView);
                        imageButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$$ExternalSyntheticLambda6
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                EmailFragment.a(this.f$0, mediaFile, view);
                            }
                        });
                        relativeLayout.setVisibility(0);
                        String originalFilename = mediaFile.getOriginalFilename();
                        if (originalFilename != null) {
                            String strSubstring = originalFilename.substring(StringsKt.lastIndexOf$default(originalFilename, "/", 0, false, 6, (Object) null) + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            imageView.setContentDescription(strSubstring);
                            if (this.x) {
                                ImageView imageView2 = this.r;
                                if (imageView2 == null) {
                                    return;
                                }
                                FragmentActivity activity = getActivity();
                                if (activity != null) {
                                    imageView2.requestFocus();
                                    AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
                                    Object systemService = activity.getSystemService("accessibility");
                                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                                    accessibilityUtil.setupInitialFocus((AccessibilityManager) systemService, imageView2);
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                } else {
                    relativeLayout.setVisibility(8);
                }
                i++;
                i2 = i3;
            }
        }
        LinearLayout linearLayout = this.y;
        if (linearLayout == null || (parent = linearLayout.getParent()) == null) {
            return;
        }
        RelativeLayout relativeLayout2 = this.z;
        parent.requestChildFocus(relativeLayout2, relativeLayout2);
    }

    public static final void a(final EmailFragment emailFragment) {
        Intrinsics.checkNotNullParameter(emailFragment, "this$0");
        FragmentActivity activity = emailFragment.getActivity();
        Toolbar toolbar = activity != null ? (Toolbar) activity.findViewById(R.id.toolbar) : null;
        if (toolbar == null) {
            return;
        }
        AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, BaseFragment.a(toolbar, R.id.ujet_menu_item_exit), null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$handleKeyboardAccessibility$1$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                EditText editText = this.a.o;
                if (editText != null) {
                    editText.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.email.EmailFragment$handleKeyboardAccessibility$1$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                EmailPresenter emailPresenter = this.a.e;
                if (emailPresenter != null && emailPresenter.b.isActive()) {
                    if (emailPresenter.b.A0() || emailPresenter.x) {
                        emailPresenter.b.c(true, false);
                    } else {
                        emailPresenter.a();
                    }
                }
                return Boolean.TRUE;
            }
        }, null, null, 214, null);
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void D(String str) {
        Intrinsics.checkNotNullParameter(str, "instructionMessage");
        AppCompatTextView appCompatTextView = this.f;
        if (appCompatTextView != null) {
            appCompatTextView.setText(str);
        }
        AppCompatTextView appCompatTextView2 = this.f;
        if (appCompatTextView2 == null) {
            return;
        }
        appCompatTextView2.setVisibility(0);
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void b(int i) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(R.string.ujet_text_limit);
        Intrinsics.checkNotNullExpressionValue(string, "getString(string.ujet_text_limit)");
        String strA = a.a(new Object[]{String.valueOf(i), String.valueOf(10000)}, 2, string, "format(...)");
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(strA);
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            textView2.setContentDescription(strA);
        }
        TextView textView3 = this.g;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(0);
    }

    public static final void a(EmailFragment emailFragment, View view, boolean z) {
        TextView textView;
        EmailPresenter emailPresenter;
        Intrinsics.checkNotNullParameter(emailFragment, "this$0");
        if (!z && (emailPresenter = emailFragment.e) != null && emailPresenter.b.isActive()) {
            emailPresenter.b.g(emailPresenter.d());
            emailPresenter.b.I1();
        }
        TextView textView2 = emailFragment.i;
        if (textView2 == null || textView2.getVisibility() != 0) {
            return;
        }
        String str = emailFragment.B;
        TextView textView3 = emailFragment.i;
        if (Intrinsics.areEqual(str, String.valueOf(textView3 != null ? textView3.getText() : null)) && (textView = emailFragment.i) != null) {
            textView.setContentDescription("");
        }
        TextView textView4 = emailFragment.i;
        emailFragment.B = String.valueOf(textView4 != null ? textView4.getText() : null);
        TextView textView5 = emailFragment.i;
        if (textView5 == null) {
            return;
        }
        textView5.setContentDescription(String.valueOf(textView5.getText()));
    }

    public static final void a(EditText editText, String str) {
        Intrinsics.checkNotNullParameter(editText, "$this_apply");
        Intrinsics.checkNotNullParameter(str, "$body");
        editText.setText(str);
    }

    public static final void a(EmailFragment emailFragment, FancyButton fancyButton, View view) {
        Context context;
        StringBuilder sb;
        int i;
        Intrinsics.checkNotNullParameter(emailFragment, "this$0");
        Intrinsics.checkNotNullParameter(fancyButton, "$this_apply");
        if (emailFragment.t.a()) {
            String string = emailFragment.getString(R.string.ujet_call_network_connection_lost);
            Intrinsics.checkNotNullExpressionValue(string, "getString(string.ujet_ca…_network_connection_lost)");
            if (!emailFragment.isAdded() || emailFragment.isStateSaved()) {
                return;
            }
            EmailAlertDialogFragment.Companion.a("EmailFragment", 0, emailFragment.getString(R.string.ujet_common_error), string, false, false).show(emailFragment.getParentFragmentManager(), "EmailAlertDialogFragment");
            return;
        }
        final EmailPresenter emailPresenter = emailFragment.e;
        if (emailPresenter == null || (context = fancyButton.getContext()) == null) {
            return;
        }
        EditText editText = emailFragment.p;
        String strValueOf = String.valueOf(editText != null ? editText.getText() : null);
        EditText editText2 = emailFragment.q;
        String strValueOf2 = String.valueOf(editText2 != null ? editText2.getText() : null);
        EditText editText3 = emailFragment.o;
        String strValueOf3 = String.valueOf(editText3 != null ? editText3.getText() : null);
        Logger.e("Email Send Button Clicked", new Object[0]);
        if (emailPresenter.b.isActive()) {
            boolean zH = SmartActionManager.h();
            if (emailPresenter.x) {
                String strConcat = strValueOf2.concat("<br/> <br/> ------- <br/>");
                if (zH) {
                    sb = new StringBuilder();
                    sb.append(strConcat);
                    i = R.string.ujet_psa_email_message_verified;
                } else {
                    sb = new StringBuilder();
                    sb.append(strConcat);
                    i = R.string.ujet_psa_email_message_unverified;
                }
                sb.append(context.getString(i));
                strValueOf2 = sb.toString();
            }
            String str = strValueOf2;
            emailPresenter.b.C();
            EmailContract.View view2 = emailPresenter.b;
            UjetEventType ujetEventType = UjetEventType.EmailSubmitted;
            MenuData menuData = new MenuData(String.valueOf(emailPresenter.n), emailPresenter.m.getName(), emailPresenter.p, emailPresenter.a.c);
            boolean z = emailPresenter.b().size() > 0;
            HashMap map = new HashMap();
            EventNotificationDataHelper.a(map);
            map.put("menu_name", menuData.b);
            map.put("menu_id", menuData.a);
            map.put("menu_path", menuData.c);
            if (!TextUtils.isEmpty(menuData.d)) {
                map.put("menu_key", menuData.d);
            }
            map.put("event_name", ujetEventType.getValue());
            map.put("has_attachments", Boolean.valueOf(z));
            view2.b(map);
            emailPresenter.j.setEmailSent(true);
            ArrayList<MediaFile> arrayListB = emailPresenter.b();
            UploadRepository uploadRepository = emailPresenter.i;
            MediaFile.Status status = MediaFile.Status.Uploading;
            uploadRepository.getClass();
            Intrinsics.checkNotNullParameter(arrayListB, "targetMedias");
            uploadRepository.c();
            for (MediaFile mediaFile : arrayListB) {
                if (mediaFile != null) {
                    mediaFile.setStatus(status);
                }
            }
            uploadRepository.d();
            emailPresenter.c.a(emailPresenter.k, new SendEmail.RequestValues(strValueOf, str, strValueOf3, String.valueOf(emailPresenter.n), emailPresenter.o, (MediaFile[]) arrayListB.toArray(new MediaFile[0])), new UseCase.UseCaseCallback<SendEmail.ResponseValue>() { // from class: co.ujet.android.clean.presentation.email.EmailPresenter.1
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    EmailStatus emailStatus;
                    SendEmail.ResponseValue responseValue = (SendEmail.ResponseValue) obj;
                    if (EmailPresenter.this.b.isActive()) {
                        EmailPresenter.this.b.f1();
                        String str2 = responseValue.a.status;
                        EmailStatus[] emailStatusArrValues = EmailStatus.values();
                        int length = emailStatusArrValues.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                emailStatus = null;
                                break;
                            }
                            emailStatus = emailStatusArrValues[i2];
                            if (emailStatus.a.equals(str2)) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                        if (emailStatus != EmailStatus.DELIVERED) {
                            EmailPresenter.this.b.c(false, false);
                            return;
                        }
                        if (!TextUtils.isEmpty(EmailPresenter.this.B)) {
                            EmailPresenter emailPresenter2 = EmailPresenter.this;
                            emailPresenter2.l.c(emailPresenter2.B, emailPresenter2.C);
                        }
                        EmailPresenter.this.b.c(false, true);
                    }
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    if (EmailPresenter.this.b.isActive()) {
                        EmailPresenter.this.b.f1();
                        EmailPresenter.this.b.c(false, false);
                    }
                }
            });
        }
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void b() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            activity.finish();
            int i = UjetSurveyActivity.i;
            UjetSurveyActivity.Companion.a(activity);
        }
    }

    public static final void a(EmailFragment emailFragment, View view) {
        Intrinsics.checkNotNullParameter(emailFragment, "this$0");
        EmailPresenter emailPresenter = emailFragment.e;
        if (emailPresenter != null && emailPresenter.b.isActive()) {
            emailPresenter.b.R1();
        }
        emailFragment.x = true;
    }

    public static final void a(EmailFragment emailFragment, EditText editText, View view, boolean z) {
        TextView textView;
        EmailPresenter emailPresenter;
        Intrinsics.checkNotNullParameter(emailFragment, "this$0");
        Intrinsics.checkNotNullParameter(editText, "$this_apply");
        if (!z && (emailPresenter = emailFragment.e) != null) {
            String string = editText.getText().toString();
            if (emailPresenter.b.isActive()) {
                emailPresenter.q = !TextUtils.isEmpty(string) && StringUtil.a(string);
                emailPresenter.b.a(Boolean.TRUE);
                emailPresenter.b.g(emailPresenter.d());
            }
        }
        TextView textView2 = emailFragment.h;
        if (textView2 == null || textView2.getVisibility() != 0) {
            return;
        }
        String str = emailFragment.A;
        TextView textView3 = emailFragment.h;
        if (Intrinsics.areEqual(str, String.valueOf(textView3 != null ? textView3.getText() : null)) && (textView = emailFragment.h) != null) {
            textView.setContentDescription("");
        }
        TextView textView4 = emailFragment.h;
        emailFragment.A = String.valueOf(textView4 != null ? textView4.getText() : null);
        TextView textView5 = emailFragment.h;
        if (textView5 == null) {
            return;
        }
        textView5.setContentDescription(String.valueOf(textView5.getText()));
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void a(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "eventData");
        Injection.c();
        Intrinsics.checkNotNullParameter(map, "eventData");
        UjetEventListener ujetEventListener = UjetInternal.INSTANCE.getUjetEventListener();
        if (ujetEventListener != null) {
            ujetEventListener.onEvent(UjetEventType.EmailClicked, map);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void a(EmailFragment emailFragment, MediaFile mediaFile, View view) {
        Intrinsics.checkNotNullParameter(emailFragment, "this$0");
        Intrinsics.checkNotNullParameter(mediaFile, "$mediaFile");
        EmailPresenter emailPresenter = emailFragment.e;
        if (emailPresenter != null) {
            Integer localId = mediaFile.getLocalId();
            if (localId == null) {
                return;
            }
            emailPresenter.i.c(localId.intValue());
            emailPresenter.h();
            if (emailPresenter.b.isActive() && !SmartActionManager.o) {
                emailPresenter.b.J(true);
                emailPresenter.b.g(emailPresenter.d());
            }
        }
        emailFragment.y0();
        emailFragment.x1();
    }

    public static final void a(EmailFragment emailFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(emailFragment, "this$0");
        Intrinsics.checkNotNullParameter(str, "requestKey");
        Intrinsics.checkNotNullParameter(bundle, "result");
        int i = bundle.getInt("request_code");
        int i2 = bundle.getInt("result_code");
        boolean z = bundle.getBoolean("extras_clicked_button_details", false);
        if (Intrinsics.areEqual("EmailFragment", str) && i2 == -1) {
            switch (i) {
                case AepUIConstants.SmallImageCard.DefaultStyle.IMAGE_WIDTH /* 100 */:
                    if (z) {
                        SmartActionManager.b();
                        EmailPresenter emailPresenter = emailFragment.e;
                        if (emailPresenter != null) {
                            emailPresenter.a();
                        }
                    }
                    break;
                case 101:
                    EmailPresenter emailPresenter2 = emailFragment.e;
                    if (emailPresenter2 != null) {
                        emailPresenter2.h();
                        if (emailPresenter2.b.isActive() && !SmartActionManager.o) {
                            emailPresenter2.b.J(false);
                            emailPresenter2.b.g(emailPresenter2.d());
                        }
                        emailPresenter2.b.x1();
                    }
                    break;
                case 102:
                    EmailPresenter emailPresenter3 = emailFragment.e;
                    if (emailPresenter3 != null) {
                        emailPresenter3.a();
                    }
                    break;
            }
        }
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void a(double d, double d2, int i) {
        String string;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String strA = a.a(new Object[]{String.valueOf(i)}, 1, getString(R.string.ujet_email_attachments_title) + " (%1$s / 5)", "format(...)");
        if (i == 0) {
            string = getString(R.string.ujet_email_size_limit);
        } else if (i != 5) {
            string = a.a(new Object[]{String.valueOf(d)}, 1, getString(R.string.ujet_email_attachments_remaining_description) + " MB", "format(...)");
        } else {
            string = a.a(new Object[]{String.valueOf(d2)}, 1, getString(R.string.ujet_email_attachments_description) + " MB", "format(...)");
        }
        Intrinsics.checkNotNullExpressionValue(string, "when (count) {\n         …ize.toString())\n        }");
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(strA);
        }
        TextView textView2 = this.j;
        if (textView2 == null) {
            return;
        }
        textView2.setText(string);
    }

    @Override // co.ujet.android.clean.presentation.email.EmailContract.View
    public final void a(Boolean bool) {
        TextView textView;
        int i;
        EditText editText = this.p;
        Object objValueOf = null;
        if (TextUtils.isEmpty(String.valueOf(editText != null ? editText.getText() : null))) {
            textView = this.h;
            if (textView != null) {
                i = R.string.ujet_email_email_input_error_empty;
                textView.setText(getString(i));
            }
        } else {
            textView = this.h;
            if (textView != null) {
                i = R.string.ujet_email_email_input_error_invalid;
                textView.setText(getString(i));
            }
        }
        if (this.e != null) {
            EditText editText2 = this.p;
            String strValueOf = String.valueOf(editText2 != null ? editText2.getText() : null);
            objValueOf = Boolean.valueOf(!TextUtils.isEmpty(strValueOf) && StringUtil.a(strValueOf));
        }
        TextView textView2 = this.h;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(Intrinsics.areEqual(objValueOf, Boolean.TRUE) ? 8 : 0);
    }
}

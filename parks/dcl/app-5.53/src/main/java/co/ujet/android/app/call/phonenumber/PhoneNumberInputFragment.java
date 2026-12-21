package co.ujet.android.app.call.phonenumber;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.os.BundleKt;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentResultListener;
import co.ujet.android.R;
import co.ujet.android.api.ApiManager;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.call.phonenumber.callCreate.CallCreateDelegate;
import co.ujet.android.app.call.regionCode.RegionCodeFragment;
import co.ujet.android.app.call.scheduled.confirm.ScheduleConfirmDialogFragment;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.app.confirmation.ConfirmationDialogFragment;
import co.ujet.android.app.csat.UjetCsatActivity;
import co.ujet.android.app.error.AlertDialogFragment;
import co.ujet.android.app.survey.UjetSurveyActivity;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.device.usecase.GetPhoneNumber;
import co.ujet.android.clean.domain.device.usecase.SavePhoneNumber;
import co.ujet.android.clean.domain.enduser.usecase.GetEndUser;
import co.ujet.android.clean.domain.inappivrcall.usecase.InformInAppIvrCall;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenuId;
import co.ujet.android.clean.entity.device.PhoneNumber;
import co.ujet.android.common.util.ApplicationUtil;
import co.ujet.android.common.util.RecordingPermissionUtils;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.constant.CallCreateType;
import co.ujet.android.extensions.FragmentExtensionsKt;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.io.Serializable;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/call/phonenumber/PhoneNumberInputFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/app/call/phonenumber/PhoneNumberInputContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPhoneNumberInputFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneNumberInputFragment.kt\nco/ujet/android/app/call/phonenumber/PhoneNumberInputFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,580:1\n1#2:581\n*E\n"})
public final class PhoneNumberInputFragment extends BaseFragment implements PhoneNumberInputContract.View {
    public static final /* synthetic */ int q = 0;
    public PhoneNumberInputPresenter e;
    public FancyButton f;
    public FancyButton g;
    public TextView h;
    public TextView i;
    public EditText j;
    public CallCreateType k;
    public boolean l;
    public String m;
    public LinearLayout n;
    public final View.OnClickListener o = new View.OnClickListener() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment$$ExternalSyntheticLambda2
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PhoneNumberInputFragment.a(this.f$0, view);
        }
    };
    public final PhoneNumberInputFragment$phoneNumberTextWatcher$1 p = new TextWatcher() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment$phoneNumberTextWatcher$1
        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            Intrinsics.checkNotNullParameter(editable, "s");
            PhoneNumberInputPresenter phoneNumberInputPresenter = this.a.e;
            if (phoneNumberInputPresenter != null) {
                phoneNumberInputPresenter.a(editable);
            }
            EditText editText = this.a.j;
            if (editText == null) {
                return;
            }
            String strReplace = new Regex(".").replace(editable, "$0 ");
            if (strReplace.length() == 0) {
                strReplace = "(201) 555-0123";
            }
            editText.setHint(strReplace);
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }
    };

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004¨\u0006\u000e"}, d2 = {"Lco/ujet/android/app/call/phonenumber/PhoneNumberInputFragment$Companion;", "", "", "ARGS_CALL_CREATE_TYPE", "Ljava/lang/String;", "ARGS_DEFLECTION_TYPE", "ARGS_IVR_PHONE_NUMBER", "ARGS_SCHEDULED_TIME", "ARGS_SKIP_BUTTON_VISIBILITY", "", "REQUEST_CODE_CONFIRMATION_DIALOG_RESPONSE", "I", "REQUEST_CODE_COUNTRY_CODE", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static PhoneNumberInputFragment a(String str, boolean z, String str2) {
            Intrinsics.checkNotNullParameter(CallCreateType.InAppIvrCall, "callCreateType");
            Bundle bundle = new Bundle();
            bundle.putString("call_create_type", "InAppIvrCall");
            bundle.putString("ivr_phone_number", str);
            bundle.putBoolean("skip_button_visibility", z);
            bundle.putString("phone_deflection_type", str2);
            PhoneNumberInputFragment phoneNumberInputFragment = new PhoneNumberInputFragment();
            phoneNumberInputFragment.setArguments(bundle);
            return phoneNumberInputFragment;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment$phoneNumberTextWatcher$1] */
    @Keep
    public PhoneNumberInputFragment() {
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void J(String str) {
        Intrinsics.checkNotNullParameter(str, "phoneNumberHint");
        EditText editText = this.j;
        if (editText == null) {
            return;
        }
        editText.setHint(str);
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void R() {
        Intrinsics.checkNotNullParameter("PhoneNumberInputFragment", "requestKey");
        RegionCodeFragment regionCodeFragment = new RegionCodeFragment();
        regionCodeFragment.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("args_request_key", "PhoneNumberInputFragment"), TuplesKt.to("args_request_code", 9)}));
        FragmentHelper.a(this, regionCodeFragment, "RegionCodeFragment");
    }

    public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_phone_number_input_in_app_ivr, viewGroup, false);
        UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        ujetViewStyler.styleFragmentBottomBackground(ujetStyleP0, viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R.id.title_view);
        UjetStyle ujetStyleP1 = p0();
        Intrinsics.checkNotNullExpressionValue(textView, "titleTextView");
        UjetViewStyler.overrideTypeface(ujetStyleP1, textView);
        UjetViewStyler.stylePrimaryText(p0(), textView);
        textView.setAllCaps(true);
        textView.setText(R.string.ujet_ask_phone_number_title_lite);
        textView.setContentDescription(getString(R.string.ujet_ask_phone_number_title_lite));
        b(viewInflate);
        EditText editText = this.j;
        if (editText != null) {
            editText.setTypeface(p0().getTypeFace());
        }
        final FancyButton fancyButton = (FancyButton) viewInflate.findViewById(R.id.skip_and_call_button);
        if (fancyButton != null) {
            UjetViewStyler.styleFlatButton(p0(), fancyButton);
            fancyButton.setVisibility(this.l ? 8 : 0);
            fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PhoneNumberInputFragment.a(this.f$0, fancyButton, view);
                }
            });
        } else {
            fancyButton = null;
        }
        this.g = fancyButton;
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.description);
        UjetStyle ujetStyleP2 = p0();
        Intrinsics.checkNotNullExpressionValue(textView2, "descriptionTextView");
        UjetViewStyler.overrideTypeface(ujetStyleP2, textView2);
        UjetViewStyler.styleSecondaryText(p0(), textView2);
        return viewInflate;
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void b(boolean z) {
        FancyButton fancyButton = this.f;
        if (fancyButton == null) {
            return;
        }
        fancyButton.setEnabled(z);
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void e(int i, String str) {
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            if (activity != null && isAdded() && str != null && str.length() != 0) {
                Injection.e(activity).a(i, str);
            }
            new ScheduleConfirmDialogFragment().show(getParentFragmentManager(), "ScheduleConfirmDialogFragment");
        }
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void h() {
        if (getParentFragmentManager().getBackStackEntryCount() > 1) {
            getParentFragmentManager().popBackStack();
        } else {
            finish();
        }
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void j() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            ActivityHelper.a(activity);
            int i = UjetCsatActivity.i;
            UjetCsatActivity.Companion.a(activity);
        }
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void m() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            int i = R.string.ujet_ask_to_record_description;
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
            String string = HtmlCompat.fromHtml(getString(i, new Object[]{ApplicationUtil.c(applicationContext)}), 0).toString();
            String string2 = getString(R.string.ujet_channel_title);
            String string3 = getString(R.string.ujet_common_yes);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.ujet_common_yes)");
            String string4 = getString(R.string.ujet_common_no);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(R.string.ujet_common_no)");
            ConfirmationDialogFragment.Companion.a("PhoneNumberInputFragment", 1005, string2, string, string3, string4).show(getParentFragmentManager(), "Confirmation Dialog Fragment");
        }
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void n(boolean z) {
        TextView textView = this.h;
        if (textView != null) {
            UjetViewStyler.overrideTypeface(p0(), textView);
            UjetViewStyler.styleSecondaryText(p0(), textView);
            textView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            finish();
            return;
        }
        if (getArguments() == null) {
            Logger.f("Call create type doesn't exists", new Object[0]);
            finish();
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("call_create_type")) == null) {
            return;
        }
        this.k = CallCreateType.valueOf(string);
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("ivr_phone_number") : null;
        Bundle arguments3 = getArguments();
        this.l = arguments3 != null ? arguments3.getBoolean("skip_button_visibility") : false;
        Bundle arguments4 = getArguments();
        this.m = arguments4 != null ? arguments4.getString("phone_deflection_type") : null;
        Bundle arguments5 = getArguments();
        Serializable serializable = arguments5 != null ? arguments5.getSerializable("scheduled_date") : null;
        Date date = serializable instanceof Date ? (Date) serializable : null;
        UjetContext ujetContextM0 = m0();
        Intrinsics.checkNotNullParameter(activity, "context");
        LocalRepository localRepository = LocalRepository.getInstance(activity, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        ApiManager apiManagerL0 = l0();
        CallCreateType callCreateType = this.k;
        if (callCreateType == null) {
            return;
        }
        String str = this.m;
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(activity, "context");
        SavePhoneNumber savePhoneNumber = new SavePhoneNumber(Injection.f(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetPhoneNumber getPhoneNumber = new GetPhoneNumber(Injection.f(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetCompany getCompany = new GetCompany(Injection.d(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetSelectedMenuId getSelectedMenuId = new GetSelectedMenuId(Injection.k(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetSelectedMenu getSelectedMenu = new GetSelectedMenu(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetEndUser getEndUser = new GetEndUser(Injection.g(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        ChooseLanguage chooseLanguage = new ChooseLanguage(Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        this.e = new PhoneNumberInputPresenter(activity, ujetContextM0, localRepository, apiManagerL0, callCreateType, string2, str, date, this, useCaseHandlerD, savePhoneNumber, getPhoneNumber, getCompany, getSelectedMenuId, getSelectedMenu, getEndUser, chooseLanguage, new InformInAppIvrCall(Injection.h(activity)));
        v0();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        if (this.k == CallCreateType.InAppIvrCall) {
            viewInflate = a(layoutInflater, viewGroup);
        } else {
            viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_phone_number_input, viewGroup, false);
            UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
            UjetStyle ujetStyleP0 = p0();
            Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
            ujetViewStyler.styleFragmentBottomBackground(ujetStyleP0, viewInflate);
            TextView textView = (TextView) viewInflate.findViewById(R.id.title_view);
            UjetStyle ujetStyleP1 = p0();
            Intrinsics.checkNotNullExpressionValue(textView, "titleTextView");
            UjetViewStyler.overrideTypeface(ujetStyleP1, textView);
            UjetViewStyler.stylePrimaryText(p0(), textView);
            textView.setText(getString(R.string.ujet_ask_phone_number_title));
            viewInflate.findViewById(R.id.description).setVisibility(8);
            this.h = (TextView) viewInflate.findViewById(R.id.disclaimer);
            n(false);
            b(viewInflate);
        }
        FragmentExtensionsKt.a(this, R.menu.ujet_menu_exit, new Function1<MenuItem, Unit>() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment.onCreateView.1
            public final Object invoke(Object obj) {
                MenuItem menuItem = (MenuItem) obj;
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                PhoneNumberInputFragment phoneNumberInputFragment = PhoneNumberInputFragment.this;
                String strValueOf = String.valueOf(menuItem.getTitle());
                int i = PhoneNumberInputFragment.q;
                phoneNumberInputFragment.K(strValueOf);
                return Unit.INSTANCE;
            }
        }, new Function1<Integer, Boolean>() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment.onCreateView.2
            public final Object invoke(Object obj) {
                int iIntValue = ((Number) obj).intValue();
                boolean z = true;
                if (iIntValue == R.id.ujet_menu_item_exit) {
                    PhoneNumberInputPresenter phoneNumberInputPresenter = PhoneNumberInputFragment.this.e;
                    if (phoneNumberInputPresenter != null) {
                        if (phoneNumberInputPresenter.g.isActive()) {
                            phoneNumberInputPresenter.g.finish();
                        }
                        phoneNumberInputPresenter.c();
                    }
                } else if (iIntValue == 16908332) {
                    Fragment fragmentFindFragmentByTag = PhoneNumberInputFragment.this.getParentFragmentManager().findFragmentByTag("LoadingStateFragment");
                    PhoneNumberInputFragment phoneNumberInputFragment = PhoneNumberInputFragment.this;
                    if (fragmentFindFragmentByTag != null) {
                        phoneNumberInputFragment.finish();
                    } else {
                        PhoneNumberInputPresenter phoneNumberInputPresenter2 = phoneNumberInputFragment.e;
                        if (phoneNumberInputPresenter2 != null) {
                            if (phoneNumberInputPresenter2.g.isActive()) {
                                phoneNumberInputPresenter2.g.h();
                                AccessibilityUtil.INSTANCE.setBackButtonClicked(true);
                            }
                            if (phoneNumberInputPresenter2.d == CallCreateType.InAppIvrCall) {
                                phoneNumberInputPresenter2.c();
                            }
                        }
                    }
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
        this.f = null;
        this.g = null;
        this.i = null;
        this.j = null;
        this.n = null;
        AccessibilityUtil.INSTANCE.setCountryCodeClicked(false);
        super.onDestroyView();
    }

    public final void onPause() {
        EditText editText = this.j;
        if (editText != null) {
            editText.removeTextChangedListener(this.p);
        }
        FragmentActivity activity = getActivity();
        Object systemService = activity != null ? activity.getSystemService("input_method") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        EditText editText2 = this.j;
        IBinder windowToken = editText2 != null ? editText2.getWindowToken() : null;
        if (windowToken != null) {
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
        super.onPause();
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        super.onResume();
        String string = getString(R.string.ujet_common_support);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_common_support)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String upperCase = string.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        L(upperCase);
        PhoneNumberInputPresenter phoneNumberInputPresenter = this.e;
        if (phoneNumberInputPresenter != null) {
            phoneNumberInputPresenter.d();
        }
        EditText editText = this.j;
        if (editText != null) {
            editText.addTextChangedListener(this.p);
        }
        if (AccessibilityUtil.INSTANCE.isCountryCodeClicked()) {
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                linearLayout.requestFocus();
            }
            LinearLayout linearLayout2 = this.n;
            if (linearLayout2 != null) {
                linearLayout2.sendAccessibilityEvent(8);
            }
        }
        q0();
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void p(String str) {
        Intrinsics.checkNotNullParameter(str, "countryCode");
        TextView textView = this.i;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.i;
        if (textView2 != null) {
            AccessibilityUtil.INSTANCE.addButtonRole(textView2);
        }
    }

    public final void q0() {
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    PhoneNumberInputFragment.a(this.f$0);
                }
            });
        }
    }

    public final void v0() {
        getParentFragmentManager().setFragmentResultListener("PhoneNumberInputFragment", this, new FragmentResultListener() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment$$ExternalSyntheticLambda4
            public final void onFragmentResult(String str, Bundle bundle) {
                PhoneNumberInputFragment.a(this.f$0, str, bundle);
            }
        });
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void x(String str) {
        Intrinsics.checkNotNullParameter(str, "phoneNumber");
        EditText editText = this.j;
        if (editText != null) {
            editText.setText(str);
        }
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void z1() {
        FragmentActivity activity = getActivity();
        Object systemService = activity != null ? activity.getSystemService("accessibility") : null;
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager != null) {
            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
            String string = getString(R.string.ujet_ask_phone_number_invalid_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…one_number_invalid_title)");
            accessibilityUtil.invokeTalkbackAnnouncementEvent(accessibilityManager, string);
        }
    }

    public static final void a(PhoneNumberInputFragment phoneNumberInputFragment, FancyButton fancyButton, View view) {
        Intrinsics.checkNotNullParameter(phoneNumberInputFragment, "this$0");
        Intrinsics.checkNotNullParameter(fancyButton, "$this_apply");
        FancyButton fancyButton2 = phoneNumberInputFragment.f;
        if (fancyButton2 != null) {
            fancyButton2.setEnabled(false);
        }
        FancyButton fancyButton3 = phoneNumberInputFragment.f;
        if (fancyButton3 != null) {
            fancyButton3.setIndicatorVisible(true);
        }
        fancyButton.setEnabled(false);
        PhoneNumberInputPresenter phoneNumberInputPresenter = phoneNumberInputFragment.e;
        if (phoneNumberInputPresenter != null) {
            if (phoneNumberInputPresenter.d == CallCreateType.InAppIvrCall) {
                phoneNumberInputPresenter.c();
            }
            CallCreateDelegate callCreateDelegate = phoneNumberInputPresenter.m;
            if (callCreateDelegate != null) {
                callCreateDelegate.a(null, phoneNumberInputPresenter.e, phoneNumberInputPresenter.f);
            }
        }
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "recordingPermission");
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
            RecordingPermissionUtils.Companion.a(str, applicationContext);
        }
    }

    public static final void a(final PhoneNumberInputFragment phoneNumberInputFragment) {
        Intrinsics.checkNotNullParameter(phoneNumberInputFragment, "this$0");
        FragmentActivity activity = phoneNumberInputFragment.getActivity();
        Toolbar toolbar = activity != null ? (Toolbar) activity.findViewById(R.id.toolbar) : null;
        if (toolbar == null) {
            return;
        }
        ActionMenuItemView actionMenuItemViewA = BaseFragment.a(toolbar, R.id.ujet_menu_item_exit);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, actionMenuItemViewA, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment$handleKeyboardAccessibility$1$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                LinearLayout linearLayout = this.a.n;
                if (linearLayout != null) {
                    linearLayout.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, null, 246, null);
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, phoneNumberInputFragment.a, new Function1<View, Boolean>() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment$handleKeyboardAccessibility$1$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                LinearLayout linearLayout = this.a.n;
                if (linearLayout != null) {
                    linearLayout.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, null, null, null, 252, null);
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, phoneNumberInputFragment.n, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment$handleKeyboardAccessibility$1$3
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                FancyButton fancyButton;
                Intrinsics.checkNotNullParameter((View) obj, "it");
                FancyButton fancyButton2 = this.a.f;
                if (fancyButton2 != null && fancyButton2.isEnabled() && (fancyButton = this.a.f) != null) {
                    fancyButton.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, null, 246, null);
    }

    public final void b(View view) {
        final FancyButton fancyButton = (FancyButton) view.findViewById(R.id.next_button);
        EditText editText = null;
        if (fancyButton != null) {
            fancyButton.setEnabled(false);
            fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PhoneNumberInputFragment.a(fancyButton, this, view2);
                }
            });
            UjetViewStyler.stylePrimaryButton(p0(), fancyButton);
        } else {
            fancyButton = null;
        }
        this.f = fancyButton;
        TextView textView = (TextView) view.findViewById(R.id.country_code);
        if (textView != null) {
            UjetViewStyler.overrideTypeface(p0(), textView);
            UjetViewStyler.stylePrimaryText(p0(), textView);
        } else {
            textView = null;
        }
        this.i = textView;
        ((ImageView) view.findViewById(R.id.country_code_icon)).setColorFilter(p0().getColorPrimary());
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.country_code_layout);
        linearLayout.setOnClickListener(this.o);
        this.n = linearLayout;
        EditText editText2 = (EditText) view.findViewById(R.id.phone_number);
        if (editText2 != null) {
            UjetViewStyler.INSTANCE.stylePrimaryEditText(p0(), editText2);
            UjetViewStyler.overrideTypeface(p0(), editText2);
            editText = editText2;
        }
        this.j = editText;
        if (editText != null) {
            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
            String string = getString(R.string.ujet_ask_phone_number_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_ask_phone_number_title)");
            accessibilityUtil.overrideContentDescription(editText, string);
        }
        view.findViewById(R.id.phone_number_under_bar).setBackgroundColor(p0().getColorPrimary());
        view.findViewById(R.id.phone_number_boundary).setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PhoneNumberInputFragment.b(this.f$0, view2);
            }
        });
        ((LinearLayout) view.findViewById(R.id.phone_number_layout)).setBackgroundColor(p0().getPickerBackgroundColor());
    }

    public static final void a(PhoneNumberInputFragment phoneNumberInputFragment, View view) {
        Intrinsics.checkNotNullParameter(phoneNumberInputFragment, "this$0");
        PhoneNumberInputPresenter phoneNumberInputPresenter = phoneNumberInputFragment.e;
        if (phoneNumberInputPresenter == null || !phoneNumberInputPresenter.g.isActive()) {
            return;
        }
        phoneNumberInputPresenter.g.R();
    }

    public static final void b(PhoneNumberInputFragment phoneNumberInputFragment, View view) {
        Intrinsics.checkNotNullParameter(phoneNumberInputFragment, "this$0");
        EditText editText = phoneNumberInputFragment.j;
        if (editText != null) {
            editText.requestFocus();
            editText.setSelection(editText.length());
            FragmentActivity activity = phoneNumberInputFragment.getActivity();
            Object systemService = activity != null ? activity.getSystemService("input_method") : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            EditText editText2 = phoneNumberInputFragment.j;
            if (editText2 == null) {
                return;
            }
            inputMethodManager.showSoftInput(editText2, 0);
        }
    }

    public static final void a(PhoneNumberInputFragment phoneNumberInputFragment, String str, Bundle bundle) {
        PhoneNumberInputPresenter phoneNumberInputPresenter;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(phoneNumberInputFragment, "this$0");
        Intrinsics.checkNotNullParameter(str, "requestKey");
        Intrinsics.checkNotNullParameter(bundle, "result");
        if (Intrinsics.areEqual("PhoneNumberInputFragment", str)) {
            int i = bundle.getInt("request_code");
            int i2 = bundle.getInt("result_code");
            if (i == 9) {
                if (i2 == -1) {
                    String string = bundle.getString("region_code");
                    PhoneNumberInputPresenter phoneNumberInputPresenter2 = phoneNumberInputFragment.e;
                    if (phoneNumberInputPresenter2 != null) {
                        phoneNumberInputPresenter2.n = string;
                        phoneNumberInputPresenter2.o = String.valueOf(phoneNumberInputPresenter2.x.getCountryCodeForRegion(string));
                        phoneNumberInputPresenter2.p = null;
                        phoneNumberInputPresenter2.a();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != 1005) {
                return;
            }
            if (i2 != -1) {
                if (i2 != 0) {
                    return;
                }
                FancyButton fancyButton = phoneNumberInputFragment.f;
                if (fancyButton != null) {
                    fancyButton.setIndicatorVisible(false);
                }
                FancyButton fancyButton2 = phoneNumberInputFragment.f;
                if (fancyButton2 == null) {
                    return;
                }
                fancyButton2.setEnabled(true);
                return;
            }
            if (bundle.getBoolean("extras_first_button_clicked", false)) {
                phoneNumberInputPresenter = phoneNumberInputFragment.e;
                if (phoneNumberInputPresenter == null || !phoneNumberInputPresenter.g.isActive()) {
                    return;
                }
                phoneNumberInputPresenter.g.b(phoneNumberInputPresenter.v ? "recording_permission_granted" : "recording_permission_not_asked");
                str2 = phoneNumberInputPresenter.o;
                if (str2 == null || (str3 = phoneNumberInputPresenter.p) == null) {
                    return;
                }
            } else {
                if (!bundle.getBoolean("extras_second_button_clicked", false) || (phoneNumberInputPresenter = phoneNumberInputFragment.e) == null || !phoneNumberInputPresenter.g.isActive()) {
                    return;
                }
                phoneNumberInputPresenter.g.b(phoneNumberInputPresenter.v ? "recording_permission_denied" : "recording_permission_not_asked");
                str2 = phoneNumberInputPresenter.o;
                if (str2 == null || (str3 = phoneNumberInputPresenter.p) == null) {
                    return;
                }
            }
            phoneNumberInputPresenter.a(str2, str3, phoneNumberInputPresenter.e);
        }
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void b() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            ActivityHelper.a(activity);
            int i = UjetSurveyActivity.i;
            UjetSurveyActivity.Companion.a(activity);
        }
    }

    public static final void a(FancyButton fancyButton, PhoneNumberInputFragment phoneNumberInputFragment, View view) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(fancyButton, "$this_apply");
        Intrinsics.checkNotNullParameter(phoneNumberInputFragment, "this$0");
        fancyButton.setEnabled(false);
        fancyButton.setIndicatorVisible(true);
        FancyButton fancyButton2 = phoneNumberInputFragment.g;
        if (fancyButton2 != null) {
            fancyButton2.setEnabled(false);
        }
        final PhoneNumberInputPresenter phoneNumberInputPresenter = phoneNumberInputFragment.e;
        if (phoneNumberInputPresenter != null) {
            Date date = phoneNumberInputPresenter.f;
            if (date != null && date.before(new Date())) {
                String string = phoneNumberInputPresenter.a.getString(R.string.ujet_schedule_time_error_title);
                Intrinsics.checkNotNullExpressionValue(string, "context.getString(string…chedule_time_error_title)");
                String string2 = phoneNumberInputPresenter.a.getString(R.string.ujet_schedule_time_error_message);
                Intrinsics.checkNotNullExpressionValue(string2, "context.getString(string…edule_time_error_message)");
                String string3 = phoneNumberInputPresenter.a.getString(R.string.ujet_common_reschedule);
                Intrinsics.checkNotNullExpressionValue(string3, "context.getString(string.ujet_common_reschedule)");
                phoneNumberInputPresenter.g.a(string, string2, string3, new Function0<Unit>() { // from class: co.ujet.android.app.call.phonenumber.PhoneNumberInputPresenter$confirm$1
                    {
                        super(0);
                    }

                    public final Object invoke() {
                        phoneNumberInputPresenter.g.h();
                        phoneNumberInputPresenter.c();
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            String str4 = phoneNumberInputPresenter.p;
            if (str4 == null || str4.length() == 0) {
                PhoneNumberInputContract.View view2 = phoneNumberInputPresenter.g;
                String string4 = phoneNumberInputPresenter.a.getString(R.string.ujet_ask_phone_number_invalid_message);
                Intrinsics.checkNotNullExpressionValue(string4, "context.getString(string…e_number_invalid_message)");
                view2.a(null, string4, null, null);
                return;
            }
            UseCaseHandler useCaseHandler = phoneNumberInputPresenter.h;
            SavePhoneNumber savePhoneNumber = phoneNumberInputPresenter.i;
            String str5 = phoneNumberInputPresenter.o;
            if (str5 == null || (str = phoneNumberInputPresenter.p) == null || (str2 = phoneNumberInputPresenter.n) == null) {
                return;
            }
            useCaseHandler.a(savePhoneNumber, new SavePhoneNumber.RequestValues(new PhoneNumber(str5, str, str2)));
            if (phoneNumberInputPresenter.g.isActive()) {
                if (phoneNumberInputPresenter.d == CallCreateType.Scheduled && phoneNumberInputPresenter.v) {
                    phoneNumberInputPresenter.g.m();
                    return;
                }
                phoneNumberInputPresenter.g.b("recording_permission_not_asked");
                String str6 = phoneNumberInputPresenter.o;
                if (str6 == null || (str3 = phoneNumberInputPresenter.p) == null) {
                    return;
                }
                phoneNumberInputPresenter.a(str6, str3, phoneNumberInputPresenter.e);
                if (phoneNumberInputPresenter.d == CallCreateType.InAppIvrCall) {
                    phoneNumberInputPresenter.c();
                }
            }
        }
    }

    @Override // co.ujet.android.app.call.phonenumber.PhoneNumberInputContract.View
    public final void a(String str, String str2, String str3, Function0 function0) {
        Intrinsics.checkNotNullParameter(str2, "errorMessage");
        if (isAdded()) {
            FancyButton fancyButton = this.f;
            if (fancyButton != null) {
                fancyButton.setEnabled(true);
            }
            FancyButton fancyButton2 = this.f;
            if (fancyButton2 != null) {
                fancyButton2.setIndicatorVisible(false);
            }
            Intrinsics.checkNotNullParameter(str2, "errorMessage");
            AlertDialogFragment alertDialogFragment = new AlertDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("title", str);
            bundle.putString("message", str2);
            bundle.putString("confirm_button_message", str3);
            bundle.putBoolean(AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, true);
            bundle.putBoolean("alert_icon_enabled", false);
            alertDialogFragment.setArguments(bundle);
            alertDialogFragment.s = function0;
            alertDialogFragment.show(getParentFragmentManager(), "AlertDialogFragment");
        }
    }
}

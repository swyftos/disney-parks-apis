package co.ujet.android.app.call.scheduled.timepicker;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.activity.UjetActivity;
import co.ujet.android.api.ApiManager;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.app.csat.UjetCsatActivity;
import co.ujet.android.app.survey.UjetSurveyActivity;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenuId;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.commons.util.TimeUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.constant.CallCreateType;
import co.ujet.android.extensions.FragmentExtensionsKt;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.picker.Picker;
import co.ujet.android.ui.picker.PickerSettings;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.widgets.UjetProgressBar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/call/scheduled/timepicker/ScheduleTimePickerFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/app/call/scheduled/timepicker/ScheduleTimePickerContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nScheduleTimePickerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScheduleTimePickerFragment.kt\nco/ujet/android/app/call/scheduled/timepicker/ScheduleTimePickerFragment\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,296:1\n26#2:297\n*S KotlinDebug\n*F\n+ 1 ScheduleTimePickerFragment.kt\nco/ujet/android/app/call/scheduled/timepicker/ScheduleTimePickerFragment\n*L\n64#1:297\n*E\n"})
public final class ScheduleTimePickerFragment extends BaseFragment implements ScheduleTimePickerContract.View {
    public static final /* synthetic */ int m = 0;
    public Picker e;
    public FancyButton f;
    public TextView g;
    public UjetProgressBar h;
    public ScheduleTimePickerPresenter i;
    public String j;
    public String[] k;
    public int l;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lco/ujet/android/app/call/scheduled/timepicker/ScheduleTimePickerFragment$Companion;", "", "", "ARGS_DEFLECTION_TYPE", "Ljava/lang/String;", "CACHED_SCHEDULE_CALL_TIME_SLOTS", "TAG", "UJET_PICKER_SELECTED_POSITION", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public ScheduleTimePickerFragment() {
    }

    public static final void a(final ScheduleTimePickerFragment scheduleTimePickerFragment) {
        Intrinsics.checkNotNullParameter(scheduleTimePickerFragment, "this$0");
        FragmentActivity activity = scheduleTimePickerFragment.getActivity();
        Toolbar toolbar = activity != null ? (Toolbar) activity.findViewById(R.id.toolbar) : null;
        if (toolbar == null) {
            return;
        }
        AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, BaseFragment.a(toolbar, R.id.ujet_menu_item_exit), null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerFragment$handleKeyboardAccessibility$1$1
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
        }, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerFragment$handleKeyboardAccessibility$1$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                ScheduleTimePickerPresenter scheduleTimePickerPresenter = this.a.i;
                if (scheduleTimePickerPresenter != null) {
                    if (scheduleTimePickerPresenter.e.isActive()) {
                        scheduleTimePickerPresenter.e.finish();
                    }
                    scheduleTimePickerPresenter.b();
                }
                return Boolean.TRUE;
            }
        }, null, null, 214, null);
    }

    @Override // co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerContract.View
    public final void E() {
        TextView textView = this.g;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            textView2.setText(R.string.ujet_common_loading);
        }
        UjetProgressBar ujetProgressBar = this.h;
        if (ujetProgressBar != null) {
            ujetProgressBar.setVisibility(0);
        }
        Picker picker = this.e;
        if (picker == null) {
            return;
        }
        picker.setVisibility(4);
    }

    @Override // co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerContract.View
    public final void G0() {
        TextView textView = this.g;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            textView2.setText(R.string.ujet_common_error);
        }
        UjetProgressBar ujetProgressBar = this.h;
        if (ujetProgressBar != null) {
            ujetProgressBar.setVisibility(4);
        }
        Picker picker = this.e;
        if (picker == null) {
            return;
        }
        picker.setVisibility(4);
    }

    @Override // co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerContract.View
    public final void V() {
        FancyButton fancyButton = this.f;
        if (fancyButton == null) {
            return;
        }
        fancyButton.setEnabled(true);
    }

    @Override // co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerContract.View
    public final void b() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            ActivityHelper.a(activity);
            int i = UjetSurveyActivity.i;
            UjetSurveyActivity.Companion.a(activity);
        }
    }

    @Override // co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerContract.View
    public final void e() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Intent intent = activity.getIntent();
        activity.finish();
        if (activity instanceof UjetActivity) {
            startActivity(intent);
        } else {
            UjetInternal.startUjetActivity();
        }
    }

    @Override // co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerContract.View
    public final void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerContract.View
    public final void h() {
        if (getParentFragmentManager().getBackStackEntryCount() > 1) {
            getParentFragmentManager().popBackStack();
        } else {
            finish();
        }
    }

    @Override // co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerContract.View
    public final void j() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            ActivityHelper.a(activity);
            int i = UjetCsatActivity.i;
            UjetCsatActivity.Companion.a(activity);
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.j = arguments != null ? arguments.getString("schedule_call_deflection_type") : null;
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.k = bundle != null ? bundle.getStringArray("ujet_cached_schedule_call_time_slots") : null;
        this.l = bundle != null ? bundle.getInt("ujet_picker_selected_position") : 0;
        UjetContext ujetContextM0 = m0();
        ApiManager apiManagerL0 = l0();
        Intrinsics.checkNotNullParameter(context, "context");
        LocalRepository localRepository = LocalRepository.getInstance(context, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(context, "context");
        GetSelectedMenuId getSelectedMenuId = new GetSelectedMenuId(Injection.k(context));
        Intrinsics.checkNotNullParameter(context, "context");
        ChooseLanguage chooseLanguage = new ChooseLanguage(Injection.i(context));
        String[] strArr = this.k;
        if (strArr == null) {
            strArr = new String[0];
        }
        this.i = new ScheduleTimePickerPresenter(context, ujetContextM0, apiManagerL0, localRepository, this, useCaseHandlerD, getSelectedMenuId, chooseLanguage, strArr, this.l);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_single_choice, viewGroup, false);
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        UjetViewStyler.styleFragmentBackground(ujetStyleP0, viewInflate);
        Picker picker = (Picker) viewInflate.findViewById(R.id.picker);
        this.e = picker;
        if (picker != null) {
            picker.setOnClickItemPickerListener(new Picker.PickerItemClickListener() { // from class: co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerFragment.onCreateView.1
                @Override // co.ujet.android.ui.picker.Picker.PickerItemClickListener
                public final String getLanguageCode(String str) {
                    return null;
                }

                @Override // co.ujet.android.ui.picker.Picker.PickerItemClickListener
                public final void onCenterItemChanged(int i) {
                    ScheduleTimePickerFragment scheduleTimePickerFragment = ScheduleTimePickerFragment.this;
                    scheduleTimePickerFragment.l = i;
                    ScheduleTimePickerPresenter scheduleTimePickerPresenter = scheduleTimePickerFragment.i;
                    if (scheduleTimePickerPresenter != null) {
                        scheduleTimePickerPresenter.l = i;
                    }
                }

                @Override // co.ujet.android.ui.picker.Picker.PickerItemClickListener
                public final void onItemClickPicker(int i, int i2, String str) {
                    Intrinsics.checkNotNullParameter(str, "valueResult");
                    ScheduleTimePickerFragment scheduleTimePickerFragment = ScheduleTimePickerFragment.this;
                    ScheduleTimePickerPresenter scheduleTimePickerPresenter = scheduleTimePickerFragment.i;
                    if (scheduleTimePickerPresenter != null) {
                        scheduleTimePickerPresenter.l = i2;
                    }
                    FancyButton fancyButton = scheduleTimePickerFragment.f;
                    if (fancyButton != null) {
                        fancyButton.requestFocus();
                    }
                }
            });
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.title_view);
        UjetStyle ujetStyleP1 = p0();
        Intrinsics.checkNotNullExpressionValue(textView, "titleTextView");
        UjetViewStyler.overrideTypeface(ujetStyleP1, textView);
        UjetViewStyler.stylePrimaryText(p0(), textView);
        textView.setText(getString(R.string.ujet_schedule_time_title));
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.description);
        UjetStyle ujetStyleP2 = p0();
        Intrinsics.checkNotNullExpressionValue(textView2, "descriptionTextView");
        UjetViewStyler.overrideTypeface(ujetStyleP2, textView2);
        UjetViewStyler.styleSecondaryText(p0(), textView2);
        textView2.setText(R.string.ujet_schedule_time_description);
        FancyButton fancyButton = (FancyButton) viewInflate.findViewById(R.id.next_button);
        TextView textView3 = null;
        if (fancyButton != null) {
            fancyButton.setEnabled(false);
            fancyButton.setText(getString(R.string.ujet_common_next));
            UjetViewStyler.stylePrimaryButton(p0(), fancyButton);
            fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ScheduleTimePickerFragment.a(this.f$0, view);
                }
            });
        } else {
            fancyButton = null;
        }
        this.f = fancyButton;
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.state);
        if (textView4 != null) {
            UjetViewStyler.styleSecondaryText(p0(), textView4);
            UjetViewStyler.overrideTypeface(p0(), textView4);
            textView3 = textView4;
        }
        this.g = textView3;
        UjetProgressBar ujetProgressBar = (UjetProgressBar) viewInflate.findViewById(R.id.progressBar);
        ujetProgressBar.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(ContextCompat.getColor(ujetProgressBar.getContext(), co.ujet.android.ui.R.color.ujet_gray_lighter), BlendModeCompat.SRC_IN));
        this.h = ujetProgressBar;
        Picker picker2 = this.e;
        if (picker2 != null) {
            picker2.setNestedScrollable(true);
        }
        Picker picker3 = this.e;
        if (picker3 != null) {
            picker3.registerGlobalLayoutListener((RelativeLayout) viewInflate.findViewById(R.id.main_container), textView, textView2, this.f, this.e, Degrees.a(Degrees.a(getContext())));
        }
        FragmentExtensionsKt.a(this, R.menu.ujet_menu_exit, new Function1<MenuItem, Unit>() { // from class: co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerFragment$setupNavigationBarMenu$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                MenuItem menuItem = (MenuItem) obj;
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                ScheduleTimePickerFragment scheduleTimePickerFragment = this.a;
                String strValueOf = String.valueOf(menuItem.getTitle());
                int i = ScheduleTimePickerFragment.m;
                scheduleTimePickerFragment.K(strValueOf);
                return Unit.INSTANCE;
            }
        }, new Function1<Integer, Boolean>() { // from class: co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerFragment$setupNavigationBarMenu$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                boolean z;
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue != R.id.ujet_menu_item_exit) {
                    if (iIntValue == 16908332) {
                        ScheduleTimePickerPresenter scheduleTimePickerPresenter = this.a.i;
                        if (scheduleTimePickerPresenter != null) {
                            if (scheduleTimePickerPresenter.e.isActive()) {
                                scheduleTimePickerPresenter.e.h();
                            }
                            scheduleTimePickerPresenter.b();
                        }
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
                ScheduleTimePickerPresenter scheduleTimePickerPresenter2 = this.a.i;
                if (scheduleTimePickerPresenter2 != null) {
                    if (scheduleTimePickerPresenter2.e.isActive()) {
                        scheduleTimePickerPresenter2.e.finish();
                    }
                    scheduleTimePickerPresenter2.b();
                }
                z = true;
                return Boolean.valueOf(z);
            }
        });
        return viewInflate;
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
        this.h = null;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        super.onResume();
        ScheduleTimePickerPresenter scheduleTimePickerPresenter = this.i;
        if (scheduleTimePickerPresenter != null) {
            scheduleTimePickerPresenter.c();
        }
        q0();
    }

    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putStringArray("ujet_cached_schedule_call_time_slots", this.k);
        bundle.putInt("ujet_picker_selected_position", this.l);
    }

    @Override // co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerContract.View
    public final void p() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Toast.makeText((Context) activity, R.string.ujet_menu_updated_alert, 1).show();
    }

    public final void q0() {
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ScheduleTimePickerFragment.a(this.f$0);
                }
            });
        }
        AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, this.a, new Function1<View, Boolean>() { // from class: co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerFragment$handleKeyboardAccessibility$2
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
        }, null, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerFragment$handleKeyboardAccessibility$3
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                ScheduleTimePickerPresenter scheduleTimePickerPresenter = this.a.i;
                if (scheduleTimePickerPresenter != null) {
                    if (scheduleTimePickerPresenter.e.isActive()) {
                        scheduleTimePickerPresenter.e.h();
                    }
                    scheduleTimePickerPresenter.b();
                }
                return Boolean.TRUE;
            }
        }, null, null, 220, null);
    }

    public static final void a(ScheduleTimePickerFragment scheduleTimePickerFragment, View view) {
        Intrinsics.checkNotNullParameter(scheduleTimePickerFragment, "this$0");
        ScheduleTimePickerPresenter scheduleTimePickerPresenter = scheduleTimePickerFragment.i;
        if (scheduleTimePickerPresenter != null) {
            String[] strArr = scheduleTimePickerPresenter.k;
            Date time = TimeUtil.INSTANCE.parseTime(strArr != null ? strArr[scheduleTimePickerPresenter.l] : null);
            if (scheduleTimePickerPresenter.e.isActive()) {
                scheduleTimePickerPresenter.e.a(time);
            }
        }
    }

    @Override // co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerContract.View
    public final void a(Date date) {
        CallCreateType callCreateType = CallCreateType.Scheduled;
        Intrinsics.checkNotNullParameter(callCreateType, "callCreateType");
        String str = this.j;
        Intrinsics.checkNotNullParameter(callCreateType, "callCreateType");
        Bundle bundle = new Bundle();
        bundle.putString("call_create_type", "Scheduled");
        bundle.putString("phone_deflection_type", str);
        bundle.putSerializable("scheduled_date", date);
        PhoneNumberInputFragment phoneNumberInputFragment = new PhoneNumberInputFragment();
        phoneNumberInputFragment.setArguments(bundle);
        FragmentHelper.a(this, phoneNumberInputFragment, "PhoneNumberInputFragment");
    }

    @Override // co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerContract.View
    public final void a(String[] strArr, int i) {
        Intrinsics.checkNotNullParameter(strArr, "items");
        this.k = strArr;
        PickerSettings pickerSettingsBuild = new PickerSettings.Builder().withBackgroundColor(p0().getPickerBackgroundColor()).withItems(strArr, i).build();
        Picker picker = this.e;
        if (picker != null) {
            picker.setSettings(pickerSettingsBuild, this.f);
            UjetViewStyler.stylePickerView(p0(), picker);
            picker.setVisibility(0);
        }
        TextView textView = this.g;
        if (textView != null) {
            textView.setVisibility(4);
        }
        UjetProgressBar ujetProgressBar = this.h;
        if (ujetProgressBar == null) {
            return;
        }
        ujetProgressBar.setVisibility(4);
    }
}

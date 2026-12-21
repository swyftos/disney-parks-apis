package co.ujet.android.app.call.incall;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import co.ujet.android.R;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment;
import co.ujet.android.app.call.phonenumber.PhoneNumberInputPresenter;
import co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerFragment;
import co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerPresenter;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.clean.presentation.email.EmailFragment;
import co.ujet.android.clean.presentation.email.EmailPresenter;
import co.ujet.android.common.util.WebViewUtil;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.constant.CallCreateType;
import co.ujet.android.libs.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/call/incall/UjetCallActivity;", "Lco/ujet/android/clean/presentation/UjetBaseActivity;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UjetCallActivity extends UjetBaseActivity {
    public static final /* synthetic */ int j = 0;
    public String g;
    public String h;
    public boolean i;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lco/ujet/android/app/call/incall/UjetCallActivity$Companion;", "", "", "EXTRA_ERROR_CODE", "Ljava/lang/String;", "EXTRA_ERROR_MESSAGE", "EXTRA_ERROR_REASON", "EXTRA_MENU_ID", "EXTRA_MESSAGE", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Intent intent) {
        if (intent != null && intent.hasExtra("error_reason")) {
            this.g = intent.getStringExtra("error_reason");
        }
        if (intent == null || !intent.hasExtra("error_code")) {
            return;
        }
        int intExtra = intent.getIntExtra("error_code", 0);
        String stringExtra = intent.hasExtra("error_message") ? intent.getStringExtra("error_message") : null;
        if (intExtra != 409 || stringExtra == null || stringExtra.length() == 0) {
            this.i = false;
            stringExtra = getString(R.string.ujet_error_call_connect_fail_android);
        } else {
            this.i = true;
        }
        this.h = stringExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void g2() {
        if (WebViewUtil.b(getApplicationContext())) {
            Logger.f("Web view is disabled", new Object[0]);
            WebViewUtil.a(getApplicationContext());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 1) {
            getSupportFragmentManager().popBackStack();
        } else {
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.ujet_activity_in_call);
        getWindow().setStatusBarColor(i2().getColorPrimary());
        ActivityHelper.b(this);
        a(getIntent());
        if (getSupportFragmentManager().findFragmentByTag("InCallFragment") == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            int i = R.id.fragment_container;
            int i2 = InCallFragment.Q;
            String str = this.g;
            String str2 = this.h;
            boolean z = this.i;
            InCallFragment inCallFragment = new InCallFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putString("error_reason", str);
            bundle2.putString("error_message", str2);
            bundle2.putBoolean("error_type", z);
            inCallFragment.setArguments(bundle2);
            fragmentTransactionBeginTransaction.add(i, inCallFragment, "InCallFragment").commit();
        }
        Logger.b("UjetCallActivity is created", new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0084 A[PHI: r7
  0x0084: PHI (r7v10 java.lang.Object) = (r7v12 java.lang.Object), (r7v13 java.lang.Object), (r7v14 java.lang.Object) binds: [B:28:0x006d, B:16:0x0044, B:9:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ScheduleTimePickerFragment scheduleTimePickerFragment;
        PhoneNumberInputFragment phoneNumberInputFragment;
        Object obj;
        EmailFragment emailFragment;
        Intrinsics.checkNotNullParameter(keyEvent, TextModalViewModel.CODE_POINT_EVENT);
        if (i != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i, keyEvent);
        }
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("EmailFragment");
        Fragment fragmentFindFragmentByTag2 = getSupportFragmentManager().findFragmentByTag("ScheduleTimePickerFragment");
        Fragment fragmentFindFragmentByTag3 = getSupportFragmentManager().findFragmentByTag("PhoneNumberInputFragment");
        if (fragmentFindFragmentByTag instanceof EmailFragment) {
            emailFragment = (EmailFragment) fragmentFindFragmentByTag;
            if (i == 4) {
                EmailPresenter emailPresenter = emailFragment.e;
                if (emailPresenter != null) {
                    obj = emailFragment;
                    emailPresenter.e();
                }
            } else {
                obj = scheduleTimePickerFragment;
                obj = phoneNumberInputFragment;
                obj = emailFragment;
                obj.getClass();
            }
        } else if (fragmentFindFragmentByTag3 instanceof PhoneNumberInputFragment) {
            phoneNumberInputFragment = (PhoneNumberInputFragment) fragmentFindFragmentByTag3;
            if (i == 4) {
                PhoneNumberInputPresenter phoneNumberInputPresenter = phoneNumberInputFragment.e;
                if (phoneNumberInputPresenter != null) {
                    if (phoneNumberInputPresenter.g.isActive()) {
                        obj = phoneNumberInputFragment;
                        phoneNumberInputPresenter.g.h();
                        AccessibilityUtil.INSTANCE.setBackButtonClicked(true);
                    }
                    obj = phoneNumberInputFragment;
                    if (phoneNumberInputPresenter.d == CallCreateType.InAppIvrCall) {
                        phoneNumberInputPresenter.c();
                    }
                }
            } else {
                obj = scheduleTimePickerFragment;
                obj = phoneNumberInputFragment;
                obj = emailFragment;
                obj.getClass();
            }
        } else if (fragmentFindFragmentByTag2 instanceof ScheduleTimePickerFragment) {
            scheduleTimePickerFragment = (ScheduleTimePickerFragment) fragmentFindFragmentByTag2;
            if (i == 4) {
                ScheduleTimePickerPresenter scheduleTimePickerPresenter = scheduleTimePickerFragment.i;
                if (scheduleTimePickerPresenter != null) {
                    if (scheduleTimePickerPresenter.e.isActive()) {
                        obj = scheduleTimePickerFragment;
                        scheduleTimePickerPresenter.e.h();
                    }
                    obj = scheduleTimePickerFragment;
                    scheduleTimePickerPresenter.b();
                }
            } else {
                obj = scheduleTimePickerFragment;
                obj = phoneNumberInputFragment;
                obj = emailFragment;
                obj.getClass();
            }
        } else if (getSupportFragmentManager().getBackStackEntryCount() > 1) {
            getSupportFragmentManager().popBackStack();
        } else {
            finish();
        }
        obj = scheduleTimePickerFragment;
        obj = phoneNumberInputFragment;
        obj = emailFragment;
        return true;
    }

    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onNewIntent(Intent intent) {
        String string;
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        Logger.d("Started the call activity with new intent", new Object[0]);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("InCallFragment");
        if (fragmentFindFragmentByTag != null) {
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
        }
        if (intent.hasExtra("ujet_menu_id")) {
            CallInterruptedDialogFragment callInterruptedDialogFragment = new CallInterruptedDialogFragment();
            Bundle extras = intent.getExtras();
            if (extras == null || (string = extras.getString("ujet_message_extra")) == null) {
                string = "";
            }
            Intrinsics.checkNotNullExpressionValue(string, "intent.extras?.getString(EXTRA_MESSAGE) ?: \"\"");
            Intrinsics.checkNotNullParameter(string, "message");
            callInterruptedDialogFragment.q = string;
            Bundle extras2 = intent.getExtras();
            callInterruptedDialogFragment.r = Integer.valueOf(extras2 != null ? extras2.getInt("ujet_menu_id") : 0);
            callInterruptedDialogFragment.show(fragmentTransactionBeginTransaction, "CallInterruptedDialogFragment");
            return;
        }
        a(intent);
        int i = R.id.fragment_container;
        int i2 = InCallFragment.Q;
        String str = this.g;
        String str2 = this.h;
        boolean z = this.i;
        InCallFragment inCallFragment = new InCallFragment();
        Bundle bundle = new Bundle();
        bundle.putString("error_reason", str);
        bundle.putString("error_message", str2);
        bundle.putBoolean("error_type", z);
        inCallFragment.setArguments(bundle);
        fragmentTransactionBeginTransaction.add(i, inCallFragment, "InCallFragment").commit();
    }
}

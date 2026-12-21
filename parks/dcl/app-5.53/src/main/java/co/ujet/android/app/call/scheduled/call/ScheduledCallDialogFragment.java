package co.ujet.android.app.call.scheduled.call;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import co.ujet.android.R;
import co.ujet.android.activity.incomingcall.UjetScheduleTimePickerActivity;
import co.ujet.android.api.ApiManager;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilder;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.common.util.RecordingPermissionUtils;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.constant.CallType;
import co.ujet.android.data.model.Call;
import co.ujet.android.internal.Configuration;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetViewStyler;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lco/ujet/android/app/call/scheduled/call/ScheduledCallDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/app/call/scheduled/call/ScheduledCallContract$View;", "<init>", "()V", "Companion", "OnScheduledCallListener", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ScheduledCallDialogFragment extends BaseDialogFragment implements ScheduledCallContract.View {
    public static final /* synthetic */ int u = 0;
    public FancyButton o;
    public FancyButton p;
    public TextView q;
    public ScheduledCallPresenter r;
    public OnScheduledCallListener s;
    public final ScheduledCallDialogFragment$broadcastReceiver$1 t = new BroadcastReceiver() { // from class: co.ujet.android.app.call.scheduled.call.ScheduledCallDialogFragment$broadcastReceiver$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Call call;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (CallType.a(intent.getStringExtra("callType")) == CallType.Scheduled) {
                int intExtra = intent.getIntExtra("callId", 0);
                ScheduledCallPresenter scheduledCallPresenter = this.a.r;
                if (scheduledCallPresenter == null || (call = scheduledCallPresenter.c.getCall()) == null || call.getId() != intExtra || !scheduledCallPresenter.b.isActive()) {
                    return;
                }
                scheduledCallPresenter.b.finish();
            }
        }
    };

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/call/scheduled/call/ScheduledCallDialogFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/scheduled/call/ScheduledCallDialogFragment$OnScheduledCallListener;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface OnScheduledCallListener {
        void I();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [co.ujet.android.app.call.scheduled.call.ScheduledCallDialogFragment$broadcastReceiver$1] */
    @Keep
    public ScheduledCallDialogFragment() {
    }

    public static final void a(ScheduledCallDialogFragment scheduledCallDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(scheduledCallDialogFragment, "this$0");
        ScheduledCallPresenter scheduledCallPresenter = scheduledCallDialogFragment.r;
        if (scheduledCallPresenter != null) {
            if (scheduledCallPresenter.b.isActive()) {
                scheduledCallPresenter.b.t0();
                scheduledCallPresenter.b.B0();
            }
            scheduledCallPresenter.a();
        }
    }

    public static final void b(ScheduledCallDialogFragment scheduledCallDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(scheduledCallDialogFragment, "this$0");
        ScheduledCallPresenter scheduledCallPresenter = scheduledCallDialogFragment.r;
        if (scheduledCallPresenter == null || !scheduledCallPresenter.b.isActive()) {
            return;
        }
        scheduledCallPresenter.b.finish();
    }

    @Override // co.ujet.android.app.call.scheduled.call.ScheduledCallContract.View
    public final void B0() {
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            Context applicationContext = activity != null ? activity.getApplicationContext() : null;
            if (applicationContext == null) {
                return;
            }
            RecordingPermissionUtils.Companion.a(applicationContext);
        }
    }

    @Override // co.ujet.android.app.call.scheduled.call.ScheduledCallContract.View
    public final void F() {
        TraceFieldInterface activity = getActivity();
        TraceFieldInterface traceFieldInterface = activity instanceof UjetBaseActivity ? (UjetBaseActivity) activity : null;
        if (traceFieldInterface == null) {
            return;
        }
        ActivityHelper.a(traceFieldInterface);
        int i = UjetScheduleTimePickerActivity.g;
        UjetScheduleTimePickerActivity.Companion.a(traceFieldInterface, null);
    }

    @Override // co.ujet.android.app.call.scheduled.call.ScheduledCallContract.View
    public final void G() {
        OnScheduledCallListener onScheduledCallListener = this.s;
        if (onScheduledCallListener != null) {
            onScheduledCallListener.I();
        }
    }

    @Override // co.ujet.android.app.call.scheduled.call.ScheduledCallContract.View
    public final void I() {
        OnScheduledCallListener onScheduledCallListener = this.s;
        if (onScheduledCallListener != null) {
            onScheduledCallListener.I();
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        if (getActivity() == null) {
            dismiss();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // co.ujet.android.app.call.scheduled.call.ScheduledCallContract.View
    public final void finish() {
        FragmentActivity activity;
        if (getActivity() == null || (activity = getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            OnScheduledCallListener activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type co.ujet.android.app.call.scheduled.call.ScheduledCallDialogFragment.OnScheduledCallListener");
            this.s = activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(getActivity() + " should implement OnScheduledCallListener");
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context context = getContext();
        if (context == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        LocalRepository localRepository = LocalRepository.getInstance(context, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        ApiManager apiManager = this.b;
        if (apiManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiManager");
            apiManager = null;
        }
        this.r = new ScheduledCallPresenter(context, this, localRepository, apiManager);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_scheduled_call;
        dialogBuilderImpl.e = dialogBuilderImpl.m.getResources().getString(R.string.ujet_scheduled_call_confirm_title);
        dialogBuilderImpl.d = -2;
        DialogBuilder dialogBuilderA = dialogBuilderImpl.a(false);
        dialogBuilderA.g = 17;
        Dialog dialogA = dialogBuilderA.a();
        TextView textView = (TextView) dialogA.findViewById(R.id.schedule_description);
        FancyButton fancyButton = null;
        if (textView != null) {
            UjetViewStyler.styleSecondaryText(O(), textView);
            UjetViewStyler.overrideTypeface(O(), textView);
            FragmentActivity activity = getActivity();
            textView.setText(activity != null ? activity.getString(R.string.ujet_common_loading) : null);
            textView.setGravity(17);
        } else {
            textView = null;
        }
        this.q = textView;
        FancyButton fancyButton2 = (FancyButton) dialogA.findViewById(R.id.buttonNagative);
        if (fancyButton2 != null) {
            fancyButton2.setVisibility(4);
            UjetViewStyler.styleInvertedButton(O(), fancyButton2);
            fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.scheduled.call.ScheduledCallDialogFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ScheduledCallDialogFragment.a(this.f$0, view);
                }
            });
        } else {
            fancyButton2 = null;
        }
        this.o = fancyButton2;
        FancyButton fancyButton3 = (FancyButton) dialogA.findViewById(R.id.buttonPositive);
        if (fancyButton3 != null) {
            fancyButton3.setVisibility(4);
            UjetViewStyler.stylePrimaryButton(O(), fancyButton3);
            fancyButton3.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.scheduled.call.ScheduledCallDialogFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ScheduledCallDialogFragment.b(this.f$0, view);
                }
            });
            fancyButton = fancyButton3;
        }
        this.p = fancyButton;
        FancyButton fancyButton4 = this.o;
        if (fancyButton4 != null) {
            fancyButton4.post(new Runnable() { // from class: co.ujet.android.app.call.scheduled.call.ScheduledCallDialogFragment$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    ScheduledCallDialogFragment.a(this.f$0);
                }
            });
        }
        return dialogA;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onPause() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        LocalBroadcastManager.getInstance(activity).unregisterReceiver(this.t);
        super.onPause();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onResume() {
        super.onResume();
        ScheduledCallPresenter scheduledCallPresenter = this.r;
        if (scheduledCallPresenter != null) {
            scheduledCallPresenter.d();
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        LocalBroadcastManager.getInstance(activity).registerReceiver(this.t, new IntentFilter("connect_call"));
    }

    @Override // co.ujet.android.app.call.scheduled.call.ScheduledCallContract.View
    public final void s(String str) {
        Intrinsics.checkNotNullParameter(str, "timeString");
        TextView textView = this.q;
        if (textView != null) {
            textView.setText(HtmlCompat.fromHtml(str, 0));
        }
        TextView textView2 = this.q;
        if (textView2 == null) {
            return;
        }
        textView2.setGravity(0);
    }

    @Override // co.ujet.android.app.call.scheduled.call.ScheduledCallContract.View
    public final void t0() {
        FancyButton fancyButton = this.o;
        if (fancyButton != null) {
            fancyButton.setVisibility(0);
        }
        FancyButton fancyButton2 = this.p;
        if (fancyButton2 == null) {
            return;
        }
        fancyButton2.setVisibility(0);
    }

    public static final void a(ScheduledCallDialogFragment scheduledCallDialogFragment) {
        Intrinsics.checkNotNullParameter(scheduledCallDialogFragment, "this$0");
        FancyButton fancyButton = scheduledCallDialogFragment.o;
        int height = fancyButton != null ? fancyButton.getHeight() : 60;
        FancyButton fancyButton2 = scheduledCallDialogFragment.p;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(height, fancyButton2 != null ? fancyButton2.getHeight() : 60);
        FancyButton fancyButton3 = scheduledCallDialogFragment.o;
        ViewGroup.LayoutParams layoutParams = fancyButton3 != null ? fancyButton3.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = iCoerceAtLeast;
        }
        FancyButton fancyButton4 = scheduledCallDialogFragment.p;
        ViewGroup.LayoutParams layoutParams2 = fancyButton4 != null ? fancyButton4.getLayoutParams() : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.height = iCoerceAtLeast;
    }
}

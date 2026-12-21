package co.ujet.android.app.call.scheduled.confirm;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.app.csat.UjetCsatActivity;
import co.ujet.android.app.survey.UjetSurveyActivity;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.common.util.TimeUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.internal.Configuration;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/call/scheduled/confirm/ScheduleConfirmDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/app/call/scheduled/confirm/ScheduleConfirmContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ScheduleConfirmDialogFragment extends BaseDialogFragment implements ScheduleConfirmContract.View {
    public TextView o;
    public ScheduleConfirmPresenter p;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/call/scheduled/confirm/ScheduleConfirmDialogFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public ScheduleConfirmDialogFragment() {
    }

    public static final void a(ScheduleConfirmDialogFragment scheduleConfirmDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(scheduleConfirmDialogFragment, "this$0");
        ScheduleConfirmPresenter scheduleConfirmPresenter = scheduleConfirmDialogFragment.p;
        if (scheduleConfirmPresenter == null || !scheduleConfirmPresenter.b.isActive()) {
            return;
        }
        scheduleConfirmPresenter.b.finish();
        scheduleConfirmPresenter.a();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        h();
        ScheduleConfirmPresenter scheduleConfirmPresenter = this.p;
        if (scheduleConfirmPresenter != null) {
            scheduleConfirmPresenter.b.h();
            scheduleConfirmPresenter.a();
        }
    }

    @Override // co.ujet.android.app.call.scheduled.confirm.ScheduleConfirmContract.View
    public final void b(Date date) {
        Intrinsics.checkNotNullParameter(date, "scheduledTime");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Locale localeA = LocaleUtil.a(activity);
        Intrinsics.checkNotNullExpressionValue(localeA, "getCurrentLocale(activity ?: return)");
        String strA = TimeUtil.a(date, localeA);
        String string = getString(R.string.ujet_scheduled_call_confirm_content, new Object[]{strA});
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…confirm_content, timeStr)");
        TextView textView = this.o;
        if (textView != null) {
            textView.setText(HtmlCompat.fromHtml(string, 0));
        }
        TextView textView2 = this.o;
        if (textView2 == null) {
            return;
        }
        String string2 = getString(R.string.ujet_scheduled_call_confirm_content);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_…led_call_confirm_content)");
        textView2.setContentDescription(StringsKt.removeSuffix(string2, " <b>%s</b>") + " " + strA);
    }

    @Override // co.ujet.android.app.call.scheduled.confirm.ScheduleConfirmContract.View
    public final void finish() {
        FragmentActivity activity;
        if (!isAdded() || (activity = getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    @Override // co.ujet.android.app.call.scheduled.confirm.ScheduleConfirmContract.View
    public final void h() {
        FragmentActivity activity;
        if (!isAdded() || (activity = getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    @Override // co.ujet.android.app.call.scheduled.confirm.ScheduleConfirmContract.View
    public final void j() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            ActivityHelper.a(activity);
            int i = UjetCsatActivity.i;
            UjetCsatActivity.Companion.a(activity);
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(activity, "context");
        LocalRepository localRepository = LocalRepository.getInstance(activity, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        this.p = new ScheduleConfirmPresenter(localRepository, this);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_schedule_confirm;
        dialogBuilderImpl.e = dialogBuilderImpl.m.getResources().getString(R.string.ujet_scheduled_call_confirm_title);
        dialogBuilderImpl.f = dialogBuilderImpl.m.getResources().getString(R.string.ujet_scheduled_call_confirm_content);
        dialogBuilderImpl.d = -2;
        dialogBuilderImpl.g = 17;
        Dialog dialogA = dialogBuilderImpl.a(false).a();
        TextView textView = (TextView) dialogA.findViewById(R.id.description);
        if (textView != null) {
            textView.setTextColor(O().getColorText());
            textView.setTypeface(O().getTypeFace(), 1);
        } else {
            textView = null;
        }
        this.o = textView;
        ImageView imageView = (ImageView) dialogA.findViewById(R.id.icon);
        imageView.setImageResource(R.drawable.ujet_ic_check);
        imageView.setColorFilter(O().getColorPrimary());
        View viewFindViewById = dialogA.findViewById(R.id.next_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "dialog.findViewById(R.id.next_button)");
        FancyButton fancyButton = (FancyButton) viewFindViewById;
        UjetStyle ujetStyleO = O();
        if (fancyButton != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO, fancyButton);
        }
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.scheduled.confirm.ScheduleConfirmDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScheduleConfirmDialogFragment.a(this.f$0, view);
            }
        });
        return dialogA;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.o = null;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onResume() {
        super.onResume();
        ScheduleConfirmPresenter scheduleConfirmPresenter = this.p;
        if (scheduleConfirmPresenter != null) {
            scheduleConfirmPresenter.b();
        }
    }

    @Override // co.ujet.android.app.call.scheduled.confirm.ScheduleConfirmContract.View
    public final void b() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            ActivityHelper.a(activity);
            int i = UjetSurveyActivity.i;
            UjetSurveyActivity.Companion.a(activity);
        }
    }
}

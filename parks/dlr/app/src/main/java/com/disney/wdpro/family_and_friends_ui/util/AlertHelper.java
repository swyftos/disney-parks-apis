package com.disney.wdpro.family_and_friends_ui.util;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.l;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.ProgressDialogFragment;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 +2\u00020\u0001:\u0001+B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\u0011\u001a\u00020\u00182\b\b\u0001\u0010\u0012\u001a\u00020\u0018¢\u0006\u0004\b\u0016\u0010\u0019J;\u0010\u001c\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020 ¢\u0006\u0004\b#\u0010\"J!\u0010$\u001a\u00020 2\b\b\u0001\u0010\u0011\u001a\u00020\u00182\b\b\u0001\u0010\u0012\u001a\u00020\u0018¢\u0006\u0004\b$\u0010%J\u001d\u0010$\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b$\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/AlertHelper;", "", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ProgressDialogFragment$ProgressDialogManager;", "progressDialogManager", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Landroidx/fragment/app/FragmentManager;Landroid/content/Context;Lcom/disney/wdpro/family_and_friends_ui/ui/view/ProgressDialogFragment$ProgressDialogManager;Lcom/disney/wdpro/analytics/k;)V", "Landroidx/fragment/app/l;", "alertDialog", "showAlertDialog", "(Landroidx/fragment/app/l;)Landroidx/fragment/app/l;", "", "title", AlertDialogFragment.MESSAGE, "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment$DialogListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment;", "showConfirmDialog", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment$DialogListener;)Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment;", "", "(II)Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment;", "positiveTextRes", "negativeTextRes", "showConfirmTwoButtonDialog", "(Ljava/lang/String;Ljava/lang/String;IILcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment$DialogListener;)Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment;", "showProgressDialog", "()Landroidx/fragment/app/l;", "", "hideProgressDialog", "()V", "showGenericErrorDialog", "sendErrorDialogTrackingAnalytics", "(II)V", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/fragment/app/FragmentManager;", "Landroid/content/Context;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ProgressDialogFragment$ProgressDialogManager;", "Lcom/disney/wdpro/analytics/k;", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AlertHelper {

    @NotNull
    public static final String TAG_ALERT_DIALOG = "alert_dialog";

    @NotNull
    public static final String TAG_CONFIRM_DIALOG = "confirm_dialog";

    @NotNull
    public static final String TAG_CONFIRM_TWO_BUTTON_DIALOG = "confirmtwobutton_dialog";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final Context context;

    @NotNull
    private final FragmentManager fragmentManager;

    @NotNull
    private final ProgressDialogFragment.ProgressDialogManager progressDialogManager;

    public AlertHelper(@NotNull FragmentManager fragmentManager, @NotNull Context context, @NotNull ProgressDialogFragment.ProgressDialogManager progressDialogManager, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(progressDialogManager, "progressDialogManager");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.fragmentManager = fragmentManager;
        this.context = context;
        this.progressDialogManager = progressDialogManager;
        this.analyticsHelper = kVar;
    }

    public final void hideProgressDialog() {
        this.progressDialogManager.hideProgressDialog();
    }

    public final void sendErrorDialogTrackingAnalytics(int title, int message) {
        sendErrorDialogTrackingAnalytics(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, title, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, message, new String[0]));
    }

    @NotNull
    public final l showAlertDialog(@NotNull l alertDialog) {
        Intrinsics.checkNotNullParameter(alertDialog, "alertDialog");
        this.fragmentManager.r().f(alertDialog, TAG_ALERT_DIALOG).l();
        return alertDialog;
    }

    @NotNull
    public final AlertDialogFragment showConfirmDialog(@NotNull String title, @NotNull String message, @Nullable AlertDialogFragment.DialogListener listener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, AlertDialogFragment.MESSAGE);
        AlertDialogFragment alertDialogFragmentNewInstanceOk = AlertDialogFragment.INSTANCE.newInstanceOk(title, message, listener);
        this.fragmentManager.r().f(alertDialogFragmentNewInstanceOk, TAG_CONFIRM_DIALOG).l();
        return alertDialogFragmentNewInstanceOk;
    }

    @NotNull
    public final AlertDialogFragment showConfirmTwoButtonDialog(@Nullable String title, @Nullable String message, int positiveTextRes, int negativeTextRes, @Nullable AlertDialogFragment.DialogListener listener) {
        AlertDialogFragment alertDialogFragmentNewInstanceCustomButtons = AlertDialogFragment.INSTANCE.newInstanceCustomButtons(title, message, positiveTextRes, negativeTextRes, listener);
        this.fragmentManager.r().f(alertDialogFragmentNewInstanceCustomButtons, TAG_CONFIRM_TWO_BUTTON_DIALOG).l();
        return alertDialogFragmentNewInstanceCustomButtons;
    }

    public final void showGenericErrorDialog() {
        showConfirmDialog(R.array.fnf_common_error_title, R.array.fnf_common_error_message);
        sendErrorDialogTrackingAnalytics(R.array.fnf_common_error_title, R.array.fnf_common_error_message);
    }

    @NotNull
    public final l showProgressDialog() {
        return ProgressDialogFragment.ProgressDialogManager.showProgressDialog$default(this.progressDialogManager, this.fragmentManager, 0, 2, null);
    }

    public final void sendErrorDialogTrackingAnalytics(@NotNull String title, @NotNull String message) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, AlertDialogFragment.MESSAGE);
        k kVar = this.analyticsHelper;
        Map mapR = kVar.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(AnalyticsConstants.ERROR_DIALOG_ALERT_TITLE, title);
        mapR.put(AnalyticsConstants.ERROR_DIALOG_ALERT_MESSAGE, message);
        Unit unit = Unit.INSTANCE;
        kVar.b(AnalyticsConstants.ERROR_DIALOG_TRACK_ACTION, mapR);
    }

    @NotNull
    public final AlertDialogFragment showConfirmDialog(int title, int message) {
        return showConfirmDialog(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, title, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, message, new String[0]), null);
    }
}

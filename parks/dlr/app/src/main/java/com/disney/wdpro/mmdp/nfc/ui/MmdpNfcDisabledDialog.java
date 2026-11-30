package com.disney.wdpro.mmdp.nfc.ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.nfc.model.MmdpNfcDisabledDialogConfig;
import com.disney.wdpro.mmdp.nfc.model.NfcDisabledDialogAction;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p90.b;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00030\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialog;", "", "activity", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "weakActivity", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "showDialog", "", "config", "Lcom/disney/wdpro/mmdp/nfc/model/MmdpNfcDisabledDialogConfig;", "NfcDisabledDialogListener", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpNfcDisabledDialog {

    @NotNull
    private final WeakReference<Activity> weakActivity;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialog$NfcDisabledDialogListener;", "Landroid/content/DialogInterface$OnClickListener;", "actionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/mmdp/nfc/model/NfcDisabledDialogAction;", "", "<init>", "(Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialog;Lkotlin/jvm/functions/Function1;)V", "onClick", "dialog", "Landroid/content/DialogInterface;", "buttonClicked", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class NfcDisabledDialogListener implements DialogInterface.OnClickListener {

        @NotNull
        private final Function1<NfcDisabledDialogAction, Unit> actionListener;
        final /* synthetic */ MmdpNfcDisabledDialog this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public NfcDisabledDialogListener(@NotNull MmdpNfcDisabledDialog mmdpNfcDisabledDialog, Function1<? super NfcDisabledDialogAction, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "actionListener");
            this.this$0 = mmdpNfcDisabledDialog;
            this.actionListener = function1;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(@NotNull DialogInterface dialog, int buttonClicked) {
            Activity activity;
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            if (buttonClicked == -2) {
                this.actionListener.invoke(NfcDisabledDialogAction.CLOSE);
            } else if (buttonClicked == -1 && (activity = (Activity) this.this$0.weakActivity.get()) != null) {
                Intent intent = new Intent("android.settings.NFC_SETTINGS");
                if (activity.getPackageManager().resolveActivity(intent, 65536) != null) {
                    activity.startActivity(intent);
                    this.actionListener.invoke(NfcDisabledDialogAction.SETTINGS);
                }
            }
            dialog.dismiss();
        }
    }

    public MmdpNfcDisabledDialog(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.weakActivity = new WeakReference<>(activity);
    }

    public final void showDialog(@NotNull MmdpNfcDisabledDialogConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        NfcDisabledDialogListener nfcDisabledDialogListener = new NfcDisabledDialogListener(this, config.getNfcDisabledDialogActionListener());
        Activity activity = this.weakActivity.get();
        if (activity != null) {
            new b(activity).O(config.getTitle()).C(config.getMessage()).L(config.getSettingsCta(), nfcDisabledDialogListener).F(config.getCloseCta(), nfcDisabledDialogListener).r();
        }
    }
}

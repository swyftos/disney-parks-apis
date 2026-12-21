package co.ujet.android;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\bH\u0016J8\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\bH\u0016J8\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\bH\u0016J8\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\bH\u0016J8\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\bH\u0016¨\u0006\u0010"}, d2 = {"Lco/ujet/android/CoBrowseAlertProvider;", "", "()V", "showCoBrowseConfirmationDialog", "", "context", "Landroid/content/Context;", "dialogInstance", "Lkotlin/Function1;", "Landroidx/fragment/app/DialogFragment;", "consentStatus", "", "showCoBrowseSessionActivationRequestDialog", "showCoBrowseSessionFullDeviceRequestDialog", "showCoBrowseSessionRemoteControlRequestDialog", "showStopCoBrowseConfirmationDialog", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CoBrowseAlertProvider {
    public void showCoBrowseConfirmationDialog(Context context, Function1<? super DialogFragment, Unit> dialogInstance, Function1<? super Boolean, Unit> consentStatus) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogInstance, "dialogInstance");
        Intrinsics.checkNotNullParameter(consentStatus, "consentStatus");
    }

    public void showCoBrowseSessionActivationRequestDialog(Context context, Function1<? super DialogFragment, Unit> dialogInstance, Function1<? super Boolean, Unit> consentStatus) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogInstance, "dialogInstance");
        Intrinsics.checkNotNullParameter(consentStatus, "consentStatus");
    }

    public void showCoBrowseSessionFullDeviceRequestDialog(Context context, Function1<? super DialogFragment, Unit> dialogInstance, Function1<? super Boolean, Unit> consentStatus) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogInstance, "dialogInstance");
        Intrinsics.checkNotNullParameter(consentStatus, "consentStatus");
    }

    public void showCoBrowseSessionRemoteControlRequestDialog(Context context, Function1<? super DialogFragment, Unit> dialogInstance, Function1<? super Boolean, Unit> consentStatus) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogInstance, "dialogInstance");
        Intrinsics.checkNotNullParameter(consentStatus, "consentStatus");
    }

    public void showStopCoBrowseConfirmationDialog(Context context, Function1<? super DialogFragment, Unit> dialogInstance, Function1<? super Boolean, Unit> consentStatus) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogInstance, "dialogInstance");
        Intrinsics.checkNotNullParameter(consentStatus, "consentStatus");
    }
}

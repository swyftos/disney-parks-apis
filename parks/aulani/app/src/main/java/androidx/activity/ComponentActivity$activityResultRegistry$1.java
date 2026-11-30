package androidx.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ActivityOptionsCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComponentActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JG\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\t2\u0006\u0010\n\u001a\u0002H\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"androidx/activity/ComponentActivity$activityResultRegistry$1", "Landroidx/activity/result/ActivityResultRegistry;", "onLaunch", "", "I", "O", "requestCode", "", "contract", "Landroidx/activity/result/contract/ActivityResultContract;", "input", "options", "Landroidx/core/app/ActivityOptionsCompat;", "(ILandroidx/activity/result/contract/ActivityResultContract;Ljava/lang/Object;Landroidx/core/app/ActivityOptionsCompat;)V", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ComponentActivity$activityResultRegistry$1 extends ActivityResultRegistry {
    final /* synthetic */ ComponentActivity this$0;

    /* JADX INFO: renamed from: $r8$lambda$GPRYQhThGKvRdyPr7x-fDY1xENA, reason: not valid java name */
    public static /* synthetic */ void m22$r8$lambda$GPRYQhThGKvRdyPr7xfDY1xENA(ComponentActivity$activityResultRegistry$1 r0, int r1, IntentSender.SendIntentException r2) {
        onLaunch$lambda$1(r0, r1, r2);
    }

    public static /* synthetic */ void $r8$lambda$Gga0ztmPNYcZ2Poj0VEtDPu4ouA(ComponentActivity$activityResultRegistry$1 r0, int r1, ActivityResultContract.SynchronousResult r2) {
        onLaunch$lambda$0(r0, r1, r2);
    }

    ComponentActivity$activityResultRegistry$1(ComponentActivity r1) {
        this.this$0 = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.activity.result.ActivityResultRegistry
    public <I, O> void onLaunch(final int r10, ActivityResultContract<I, O> r11, I r12, ActivityOptionsCompat r13) {
        Intrinsics.checkNotNullParameter(r11, "contract");
        ComponentActivity r0 = this.this$0;
        Context r1 = (Context) r0;
        final ActivityResultContract.SynchronousResult<O> r2 = r11.getSynchronousResult(r1, r12);
        if (r2 == null) goto L6;
        new Handler(Looper.getMainLooper()).post(new ComponentActivity$activityResultRegistry$1$$ExternalSyntheticLambda0(this, r10, r2));
        return;
    L6:
        Intent r14 = r11.createIntent(r1, r12);
        if (r14.getExtras() == null) goto L12;
        Bundle r15 = r14.getExtras();
        Intrinsics.checkNotNull(r15);
        if (r15.getClassLoader() != null) goto L12;
        r14.setExtrasClassLoader(r0.getClassLoader());
    L12:
        if (r14.hasExtra(ActivityResultContracts.StartActivityForResult.EXTRA_ACTIVITY_OPTIONS_BUNDLE) == false) goto L14;
        Bundle r16 = r14.getBundleExtra(ActivityResultContracts.StartActivityForResult.EXTRA_ACTIVITY_OPTIONS_BUNDLE);
        r14.removeExtra(ActivityResultContracts.StartActivityForResult.EXTRA_ACTIVITY_OPTIONS_BUNDLE);
    L17:
        Bundle r8 = r16;
        if (Intrinsics.areEqual(ActivityResultContracts.RequestMultiplePermissions.ACTION_REQUEST_PERMISSIONS, r14.getAction()) == false) goto L25;
        String[] r9 = r14.getStringArrayExtra(ActivityResultContracts.RequestMultiplePermissions.EXTRA_PERMISSIONS);
        if (r9 != null) goto L22;
        r9 = new String[0];
    L22:
        ActivityCompat.requestPermissions((Activity) r0, r9, r10);
        return;
    L25:
        if (Intrinsics.areEqual(ActivityResultContracts.StartIntentSenderForResult.ACTION_INTENT_SENDER_REQUEST, r14.getAction()) == false) goto L37;
        IntentSenderRequest r17 = (IntentSenderRequest) r14.getParcelableExtra(ActivityResultContracts.StartIntentSenderForResult.EXTRA_INTENT_SENDER_REQUEST);
        Activity r3 = (Activity) r0;     // Catch: IntentSender.SendIntentException -> L33
        Intrinsics.checkNotNull(r17);     // Catch: IntentSender.SendIntentException -> L33
        final int r4 = r10;
        ActivityCompat.startIntentSenderForResult(r3, r17.getIntentSender(), r4, r17.getFillInIntent(), r17.getFlagsMask(), r17.getFlagsValues(), 0, r8);     // Catch: IntentSender.SendIntentException -> L31
        return;
    L31:
        e = e;
    L35:
        final IntentSender.SendIntentException r18 = e;
        new Handler(Looper.getMainLooper()).post(new ComponentActivity$activityResultRegistry$1$$ExternalSyntheticLambda1(this, r4, r18));
        return;
    L33:
        e = e;
        r4 = r10;
        goto L35
    L37:
        ActivityCompat.startActivityForResult((Activity) r0, r14, r10, r8);
        return;
    L14:
        if (r13 == null) goto L16;
        r16 = r13.toBundle();
        goto L17
    L16:
        r16 = null;
        goto L17
    }

    private static final void onLaunch$lambda$0(ComponentActivity$activityResultRegistry$1 r0, int r1, ActivityResultContract.SynchronousResult r2) {
        r0.dispatchResult(r1, r2.getValue());
    }

    private static final void onLaunch$lambda$1(ComponentActivity$activityResultRegistry$1 r2, int r3, IntentSender.SendIntentException r4) {
        r2.dispatchResult(r3, 0, new Intent().setAction(ActivityResultContracts.StartIntentSenderForResult.ACTION_INTENT_SENDER_REQUEST).putExtra(ActivityResultContracts.StartIntentSenderForResult.EXTRA_SEND_INTENT_EXCEPTION, r4));
    }
}

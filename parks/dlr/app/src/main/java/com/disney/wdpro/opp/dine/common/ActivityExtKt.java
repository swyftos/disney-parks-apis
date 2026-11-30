package com.disney.wdpro.opp.dine.common;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/fragment/app/r;", OppStringUtils.EMPTY_STRING, "finishDelayMillis", OppStringUtils.EMPTY_STRING, "setResultCloseFlow", "(Landroidx/fragment/app/r;J)V", OppStringUtils.EMPTY_STRING, "requestCode", "Landroid/content/Intent;", "data", "onActivityResultCloseFlow", "(Landroidx/fragment/app/r;ILandroid/content/Intent;)V", "ACTIVITY_REQUEST_CODE_CLOSE_FLOW", "I", OppStringUtils.EMPTY_STRING, "EXTRA_CLOSE_FLOW_PARAM", "Ljava/lang/String;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ActivityExtKt {
    public static final int ACTIVITY_REQUEST_CODE_CLOSE_FLOW = 1101;

    @NotNull
    private static final String EXTRA_CLOSE_FLOW_PARAM = "mobile_order_close_flow";

    public static final void onActivityResultCloseFlow(@NotNull r rVar, int i, @Nullable Intent intent) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        if (i == 1101) {
            if (intent != null ? intent.getBooleanExtra(EXTRA_CLOSE_FLOW_PARAM, false) : false) {
                setResultCloseFlow$default(rVar, 0L, 1, null);
                rVar.finish();
                rVar.overridePendingTransition(0, 0);
            }
        }
    }

    public static final void setResultCloseFlow(@NotNull final r rVar, long j) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intent intent = new Intent();
        intent.putExtra(EXTRA_CLOSE_FLOW_PARAM, true);
        rVar.setResult(-1, intent);
        if (j > 0) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.util.d
                @Override // java.lang.Runnable
                public final void run() {
                    rVar.finish();
                }
            }, j);
        }
    }

    public static /* synthetic */ void setResultCloseFlow$default(r rVar, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        setResultCloseFlow(rVar, j);
    }
}

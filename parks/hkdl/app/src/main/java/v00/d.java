package v00;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/fragment/app/r;", "", "finishDelayMillis", "", "c", "(Landroidx/fragment/app/r;J)V", "", "requestCode", "Landroid/content/Intent;", "data", "b", "(Landroidx/fragment/app/r;ILandroid/content/Intent;)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class d {
    public static final void b(r rVar, int i, Intent intent) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        if (i == 1101) {
            if (intent != null ? intent.getBooleanExtra("mobile_order_close_flow", false) : false) {
                d(rVar, 0L, 1, null);
                rVar.finish();
                rVar.overridePendingTransition(0, 0);
            }
        }
    }

    public static final void c(final r rVar, long j) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intent intent = new Intent();
        intent.putExtra("mobile_order_close_flow", true);
        rVar.setResult(-1, intent);
        if (j > 0) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: v00.c
                @Override // java.lang.Runnable
                public final void run() {
                    d.e(rVar);
                }
            }, j);
        }
    }

    public static /* synthetic */ void d(r rVar, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        c(rVar, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(r rVar) {
        rVar.finish();
    }
}

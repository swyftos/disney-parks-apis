package co.ujet.android.smartaction.manager;

import co.ujet.android.internal.UjetInternal;
import java.util.TimerTask;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/smartaction/manager/SmartActionManager$delayReturnToUjet$1", "Ljava/util/TimerTask;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SmartActionManager$delayReturnToUjet$1 extends TimerTask {
    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (UjetInternal.isAnyCommunicationActivityRunning()) {
            return;
        }
        UjetInternal.startUjetActivity();
    }
}

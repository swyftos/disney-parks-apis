package com.disney.wdpro.family_and_friends_ui.util;

import android.os.Handler;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/TimerClickListener;", "Landroid/view/View$OnClickListener;", "millisToReenable", "", "<init>", "(J)V", "canActivate", "", "handler", "Landroid/os/Handler;", "runnable", "Ljava/lang/Runnable;", "onClick", "", "view", "Landroid/view/View;", "onClickWithTimer", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class TimerClickListener implements View.OnClickListener {
    private final long millisToReenable;
    private boolean canActivate = true;

    @NotNull
    private final Handler handler = new Handler();

    @NotNull
    private final Runnable runnable = new Runnable() { // from class: com.disney.wdpro.family_and_friends_ui.util.b
        @Override // java.lang.Runnable
        public final void run() {
            this.a.canActivate = true;
        }
    };

    public TimerClickListener(long j) {
        this.millisToReenable = j;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.canActivate) {
            this.handler.removeCallbacks(this.runnable);
            this.handler.postDelayed(this.runnable, this.millisToReenable);
            onClickWithTimer(view);
            this.canActivate = false;
        }
    }

    public abstract void onClickWithTimer(@NotNull View view);
}

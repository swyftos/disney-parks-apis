package com.disney.wdpro.photopassdownloads.ui.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import com.disney.wdpro.photopassdownloads.R$id;
import com.disney.wdpro.photopassdownloads.R$layout;
import com.disney.wdpro.photopassdownloads.R$string;
import com.disney.wdpro.photopassdownloads.models.SnackBarState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnackBarCard.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 12\u00020\u0001:\u00011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u00020\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0013¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u0013¢\u0006\u0004\b\u001e\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010*R\u001e\u0010+\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010*R\u001e\u0010,\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0014\u0010-\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.R\u0014\u00100\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.¨\u00062"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/ui/snackbar/SnackBarCard;", "", "Lcom/disney/wdpro/photopassdownloads/ui/snackbar/SnackBarContainer;", "snackBarContainer", "<init>", "(Lcom/disney/wdpro/photopassdownloads/ui/snackbar/SnackBarContainer;)V", "", "layoutRes", "", "title", "", "autoDismiss", "cardClickable", "", "show", "(ILjava/lang/String;ZZ)V", "shouldExecuteCallback", "dismissActive", "(Z)V", "Lkotlin/Function0;", "action", "setOnRetryListener", "(Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/photopassdownloads/ui/snackbar/SnackBarCard;", "listener", "setOnCardClickedListener", "Lcom/disney/wdpro/photopassdownloads/models/SnackBarState;", "state", "updateState", "(Lcom/disney/wdpro/photopassdownloads/models/SnackBarState;)V", "onShowListener", "setOnShowListener", "Lcom/disney/wdpro/photopassdownloads/ui/snackbar/SnackBarContainer;", "Landroid/view/View;", "activeCard", "Landroid/view/View;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "autoDismissRunnable", "Ljava/lang/Runnable;", "onRetryListener", "Lkotlin/jvm/functions/Function0;", "onDismissListener", "onCardClickedListener", "successText", "Ljava/lang/String;", "allFailedText", "partialFailedText", "Companion", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackBarCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackBarCard.kt\ncom/disney/wdpro/photopassdownloads/ui/snackbar/SnackBarCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
public final class SnackBarCard {
    private View activeCard;
    private final String allFailedText;
    private final Runnable autoDismissRunnable;
    private final Handler handler;
    private Function0<Unit> onCardClickedListener;
    private Function0<Unit> onDismissListener;
    private Function0<Unit> onRetryListener;
    private Function0<Unit> onShowListener;
    private final String partialFailedText;
    private final SnackBarContainer snackBarContainer;
    private final String successText;

    public SnackBarCard(SnackBarContainer snackBarContainer) {
        Intrinsics.checkNotNullParameter(snackBarContainer, "snackBarContainer");
        this.snackBarContainer = snackBarContainer;
        this.handler = new Handler(Looper.getMainLooper());
        this.autoDismissRunnable = new Runnable() { // from class: com.disney.wdpro.photopassdownloads.ui.snackbar.SnackBarCard$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.dismissActive(true);
            }
        };
        String string = snackBarContainer.getContext().getString(R$string.snackbar_success_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.successText = string;
        String string2 = snackBarContainer.getContext().getString(R$string.dpi_bulkdownload_status_failed_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.allFailedText = string2;
        String string3 = snackBarContainer.getContext().getString(R$string.dpi_bulkdownload_status_failed_partially_title);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.partialFailedText = string3;
    }

    public final SnackBarCard setOnRetryListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.onRetryListener = action;
        return this;
    }

    public final SnackBarCard setOnCardClickedListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onCardClickedListener = listener;
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void updateState(SnackBarState state) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(state, "state");
        if (Intrinsics.areEqual(state, SnackBarState.None.INSTANCE)) {
            return;
        }
        if (Intrinsics.areEqual(state, SnackBarState.Success.INSTANCE)) {
            show(R$layout.snackbar_download_success, this.successText, true, false);
        } else if (Intrinsics.areEqual(state, SnackBarState.PartialFailure.INSTANCE)) {
            show(R$layout.snackbar_download_failure, this.partialFailedText, false, true);
        } else {
            if (!Intrinsics.areEqual(state, SnackBarState.AllFailure.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            show(R$layout.snackbar_download_failure, this.allFailedText, false, true);
        }
    }

    private final void show(int layoutRes, String title, boolean autoDismiss, final boolean cardClickable) {
        Function0<Unit> function0 = this.onShowListener;
        if (function0 != null) {
            function0.invoke();
        }
        dismissActive(false);
        View viewInflateSnackBar$photopass_downloads_release = this.snackBarContainer.inflateSnackBar$photopass_downloads_release(layoutRes);
        viewInflateSnackBar$photopass_downloads_release.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.snackbar.SnackBarCard$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SnackBarCard.show$lambda$4(cardClickable, this, view);
            }
        });
        ((TextView) viewInflateSnackBar$photopass_downloads_release.findViewById(R$id.tv_snackbar_title)).setText(title);
        ((ImageButton) viewInflateSnackBar$photopass_downloads_release.findViewById(R$id.btn_close)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.snackbar.SnackBarCard$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.dismissActive(true);
            }
        });
        ImageButton imageButton = (ImageButton) viewInflateSnackBar$photopass_downloads_release.findViewById(R$id.btn_retry);
        if (imageButton != null) {
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.snackbar.SnackBarCard$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SnackBarCard.show$lambda$6(this.f$0, view);
                }
            });
        }
        this.activeCard = viewInflateSnackBar$photopass_downloads_release;
        if (autoDismiss) {
            this.handler.postDelayed(this.autoDismissRunnable, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$4(boolean z, SnackBarCard snackBarCard, View view) {
        Function0<Unit> function0;
        if (!z || (function0 = snackBarCard.onCardClickedListener) == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$6(SnackBarCard snackBarCard, View view) {
        snackBarCard.dismissActive(false);
        Function0<Unit> function0 = snackBarCard.onRetryListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissActive(final boolean shouldExecuteCallback) {
        this.handler.removeCallbacks(this.autoDismissRunnable);
        final View view = this.activeCard;
        if (view == null) {
            return;
        }
        this.activeCard = null;
        if (view.getParent() == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(view.getHeight());
        Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
        view.animate().alpha(0.0f).translationY(num != null ? num.intValue() : view.getResources().getDisplayMetrics().density * 80.0f).setDuration(200L).withEndAction(new Runnable() { // from class: com.disney.wdpro.photopassdownloads.ui.snackbar.SnackBarCard$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                SnackBarCard.dismissActive$lambda$8(this.f$0, view, shouldExecuteCallback);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dismissActive$lambda$8(SnackBarCard snackBarCard, View view, boolean z) {
        Function0<Unit> function0;
        snackBarCard.snackBarContainer.removeView(view);
        if (!z || (function0 = snackBarCard.onDismissListener) == null) {
            return;
        }
        function0.invoke();
    }

    public final SnackBarCard setOnShowListener(Function0<Unit> onShowListener) {
        Intrinsics.checkNotNullParameter(onShowListener, "onShowListener");
        this.onShowListener = onShowListener;
        return this;
    }
}

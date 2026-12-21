package com.disney.wdpro.photopassdownloads.ui.progress;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.disney.wdpro.photopassdownloads.R$id;
import com.disney.wdpro.photopassdownloads.R$plurals;
import com.disney.wdpro.photopassdownloads.domain.model.DownloadsScreenState;
import com.disney.wdpro.photopassdownloads.models.ProgressState;
import com.disney.wdpro.support.views.HyperionButton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DownloadProgressCard.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/ui/progress/DownloadProgressCard;", "", "Lcom/disney/wdpro/photopassdownloads/ui/progress/DownloadProgressContainer;", "host", "Landroid/view/View;", "card", "<init>", "(Lcom/disney/wdpro/photopassdownloads/ui/progress/DownloadProgressContainer;Landroid/view/View;)V", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState$InProgress;", "progressState", "", "estTimeInMin", "", "getProgressText", "(Lcom/disney/wdpro/photopassdownloads/models/ProgressState$InProgress;J)Ljava/lang/String;", "", "show", "()V", "hide", "text", "updateProgress", "(Ljava/lang/String;)Lcom/disney/wdpro/photopassdownloads/ui/progress/DownloadProgressCard;", "", "completed", "total", "updateProgressBar", "(II)V", "Landroid/content/Intent;", "intent", "label", "setViewAction", "(Landroid/content/Intent;Ljava/lang/String;)Lcom/disney/wdpro/photopassdownloads/ui/progress/DownloadProgressCard;", "Lcom/disney/wdpro/photopassdownloads/domain/model/DownloadsScreenState;", "state", "updateState", "(Lcom/disney/wdpro/photopassdownloads/domain/model/DownloadsScreenState;)V", "Lcom/disney/wdpro/photopassdownloads/ui/progress/DownloadProgressContainer;", "Landroid/view/View;", "Landroid/widget/TextView;", "progressText", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/views/HyperionButton;", "viewButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/ProgressBar;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadProgressCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadProgressCard.kt\ncom/disney/wdpro/photopassdownloads/ui/progress/DownloadProgressCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1#2:89\n*E\n"})
public final class DownloadProgressCard {
    private final View card;
    private final DownloadProgressContainer host;
    private final ProgressBar progressBar;
    private final TextView progressText;
    private final HyperionButton viewButton;

    public DownloadProgressCard(DownloadProgressContainer host, View card) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(card, "card");
        this.host = host;
        this.card = card;
        View viewFindViewById = card.findViewById(R$id.tv_progress);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.progressText = (TextView) viewFindViewById;
        HyperionButton hyperionButtonFindViewById = card.findViewById(R$id.btn_view);
        Intrinsics.checkNotNullExpressionValue(hyperionButtonFindViewById, "findViewById(...)");
        this.viewButton = hyperionButtonFindViewById;
        View viewFindViewById2 = card.findViewById(R$id.pb_download);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.progressBar = (ProgressBar) viewFindViewById2;
    }

    public final void show() {
        this.card.setVisibility(0);
    }

    public final void hide() {
        this.card.setVisibility(8);
    }

    public final DownloadProgressCard updateProgress(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.progressText.setText(text);
        return this;
    }

    public final void updateProgressBar(int completed, int total) {
        ObjectAnimator.ofInt(this.progressBar, "progress", (completed * 100) / total).setDuration(200L).start();
    }

    public static /* synthetic */ DownloadProgressCard setViewAction$default(DownloadProgressCard downloadProgressCard, Intent intent, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "View";
        }
        return downloadProgressCard.setViewAction(intent, str);
    }

    public final DownloadProgressCard setViewAction(final Intent intent, String label) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(label, "label");
        this.viewButton.setText(label);
        this.viewButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopassdownloads.ui.progress.DownloadProgressCard$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownloadProgressCard.setViewAction$lambda$2$lambda$1(intent, view);
            }
        });
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setViewAction$lambda$2$lambda$1(Intent intent, View view) {
        view.getContext().startActivity(intent);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void updateState(DownloadsScreenState state) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(state, "state");
        ProgressState progressState = state.getProgressState();
        if (progressState instanceof ProgressState.InProgress) {
            show();
            ProgressState.InProgress inProgress = (ProgressState.InProgress) progressState;
            updateProgressBar(inProgress.getCompleted(), inProgress.getTotal());
            updateProgress(getProgressText(inProgress, state.getEstimatedRemainingMinutes()));
            return;
        }
        if (!(progressState instanceof ProgressState.AllCompleted) && !(progressState instanceof ProgressState.AllFailed) && !(progressState instanceof ProgressState.Idle) && !(progressState instanceof ProgressState.PartialFailed)) {
            throw new NoWhenBranchMatchedException();
        }
        hide();
    }

    private final String getProgressText(ProgressState.InProgress progressState, long estTimeInMin) {
        String quantityString;
        if (1 <= estTimeInMin && estTimeInMin < 30) {
            int i = (int) estTimeInMin;
            quantityString = this.card.getResources().getQuantityString(R$plurals.download_time_remaining_plural, i, Integer.valueOf(i));
        } else {
            quantityString = "";
        }
        Intrinsics.checkNotNull(quantityString);
        String quantityString2 = this.card.getResources().getQuantityString(R$plurals.dpi_bulkdownload_notification_inprogress_subtitle, progressState.getTotal(), Integer.valueOf(progressState.getCompleted()), Integer.valueOf(progressState.getTotal()));
        Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
        return quantityString2 + " " + quantityString;
    }
}

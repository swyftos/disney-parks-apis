package com.disney.wdpro.virtualqueue.ui.redeem;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.z;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Position;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010 R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010#R\u0016\u0010$\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0011\u0010'\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/redeem/BarcodeScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$v;", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "virtualQueueAnalytics", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Position;", "position", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "guests", "Landroidx/recyclerview/widget/z;", "snapHelper", "Landroid/widget/TextView;", "textView", "", "size", "<init>", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Lcom/disney/wdpro/virtualqueue/service/model/Position;Ljava/util/List;Landroidx/recyclerview/widget/z;Landroid/widget/TextView;I)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "Lcom/disney/wdpro/virtualqueue/service/model/Position;", "Ljava/util/List;", "Landroidx/recyclerview/widget/z;", "Landroid/widget/TextView;", "I", "lastPosition", "getCurrentPosition", "()I", "currentPosition", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BarcodeScrollListener extends RecyclerView.v {
    public static final int $stable = 8;

    @NotNull
    private final List<LinkedGuest> guests;
    private int lastPosition;

    @NotNull
    private final Position position;

    @NotNull
    private final Queue queue;
    private final int size;

    @NotNull
    private final z snapHelper;

    @NotNull
    private final TextView textView;

    @NotNull
    private final VirtualQueueAnalytics virtualQueueAnalytics;

    @NotNull
    private final VirtualQueueThemer vqThemer;

    public BarcodeScrollListener(@NotNull VirtualQueueAnalytics virtualQueueAnalytics, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull Queue queue, @NotNull Position position, @NotNull List<LinkedGuest> list, @NotNull z zVar, @NotNull TextView textView, int i) {
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "virtualQueueAnalytics");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(list, "guests");
        Intrinsics.checkNotNullParameter(zVar, "snapHelper");
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.virtualQueueAnalytics = virtualQueueAnalytics;
        this.vqThemer = virtualQueueThemer;
        this.queue = queue;
        this.position = position;
        this.guests = list;
        this.snapHelper = zVar;
        this.textView = textView;
        this.size = i;
    }

    /* JADX INFO: renamed from: getCurrentPosition, reason: from getter */
    public final int getLastPosition() {
        return this.lastPosition;
    }

    public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
        View viewFindSnapView;
        int position;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        RecyclerView.q layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewFindSnapView = this.snapHelper.findSnapView(layoutManager)) == null || (position = layoutManager.getPosition(viewFindSnapView)) == this.lastPosition) {
            return;
        }
        int i = position + 1;
        this.textView.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.RedeemTicketIndicator, MapsKt.mapOf(new Pair[]{TuplesKt.to("current", String.valueOf(i)), TuplesKt.to("total", Integer.valueOf(this.size))}), null, false, 12, null));
        this.virtualQueueAnalytics.trackRedeemSwipe(i, this.position, this.queue, this.guests);
        this.lastPosition = position;
    }
}

package com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\n\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/ui/fragments/listeners/ScrollableLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "scrollEnabled", "", "setScrollEnabled", "", "canScrollVertically", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScrollableLayoutManager extends LinearLayoutManager {
    private boolean scrollEnabled;

    @Inject
    public ScrollableLayoutManager(@Nullable Context context) {
        super(context);
        this.scrollEnabled = true;
        setOrientation(1);
    }

    /* JADX INFO: renamed from: canScrollVertically, reason: from getter */
    public boolean getScrollEnabled() {
        return this.scrollEnabled;
    }

    public final void setScrollEnabled(boolean scrollEnabled) {
        this.scrollEnabled = scrollEnabled;
    }
}

package com.disney.wdpro.park.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.MediaLinkInfo;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.support.util.o;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/park/adapters/f;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/park/adapters/f$a;", "", "Lcom/disney/wdpro/facility/model/MediaLinkInfo$MediaLinkItem;", "mediaEntries", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "J", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/park/adapters/f$a;", "getItemCount", "()I", "holder", "position", "", "I", "(Lcom/disney/wdpro/park/adapters/f$a;I)V", "Ljava/util/List;", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends RecyclerView.h<a> {
    public static final int $stable = 8;

    @NotNull
    private final List<MediaLinkInfo.MediaLinkItem> mediaEntries;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/park/adapters/f$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/disney/wdpro/facility/model/MediaLinkInfo$MediaLinkItem;", "mediaItem", "", "c", "(Lcom/disney/wdpro/facility/model/MediaLinkInfo$MediaLinkItem;)V", "Landroid/widget/TextView;", "linkIcon", "Landroid/widget/TextView;", "linkTitle", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final TextView linkIcon;

        @NotNull
        private final TextView linkTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(w6.linkIcon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.linkIcon = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(w6.linkTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.linkTitle = (TextView) viewFindViewById2;
        }

        public final void c(@NotNull MediaLinkInfo.MediaLinkItem mediaItem) {
            Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
            this.linkIcon.setText(o.c(mediaItem.getIcon(), (String) null, 1, (Object) null));
            this.linkTitle.setText(mediaItem.getText());
        }
    }

    public f(@NotNull List<? extends MediaLinkInfo.MediaLinkItem> list) {
        Intrinsics.checkNotNullParameter(list, "mediaEntries");
        this.mediaEntries = list;
    }

    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.c(this.mediaEntries.get(position));
    }

    @NotNull
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(y6.link_media_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new a(viewInflate);
    }

    public int getItemCount() {
        return this.mediaEntries.size();
    }
}

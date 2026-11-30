package com.disney.wdpro.photopasslib.ui.cells.mediaitemui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasscommons.ext.ui.universaladapter.a;
import com.disney.wdpro.photopasscommons.ext.ui.universaladapter.c;
import com.disney.wdpro.photopasscommons.ext.ui.universaladapter.j;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.databinding.GalleryGridItemBinding;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.ui.cells.mediaitemui.MediaItemUICell;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/cells/mediaitemui/MediaItemUICell;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/a;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;", "<init>", "()V", "item", "", "belongsTo", "(Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;)Z", "", "type", "()I", "Landroid/view/ViewGroup;", "parent", "Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$g0;", "", "bind", "(Landroidx/recyclerview/widget/RecyclerView$g0;Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;)V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MediaItemUICell extends a<j> {

    @NotNull
    public static final MediaItemUICell INSTANCE = new MediaItemUICell();
    public static final int $stable = 8;

    private MediaItemUICell() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(j jVar, View view) {
        c cellClickListener = INSTANCE.getCellClickListener();
        if (cellClickListener != null) {
            cellClickListener.onCellClicked(jVar, Integer.valueOf(view.getId()));
        }
    }

    @NotNull
    public RecyclerView.g0 holder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GalleryGridItemBinding galleryGridItemBindingInflate = GalleryGridItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(galleryGridItemBindingInflate, "inflate(...)");
        return new MediaItemUIViewHolder(galleryGridItemBindingInflate, getCellAdapterDataListener());
    }

    public int type() {
        return R.layout.gallery_grid_item;
    }

    public boolean belongsTo(@Nullable j item) {
        return item instanceof MediaItemUI;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void bind(@NotNull RecyclerView.g0 holder, @Nullable final j item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof MediaItemUIViewHolder) && (item instanceof MediaItemUI)) {
            ((MediaItemUIViewHolder) holder).bind((MediaItemUI) item);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: u40.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MediaItemUICell.bind$lambda$0(item, view);
                }
            });
        }
    }
}

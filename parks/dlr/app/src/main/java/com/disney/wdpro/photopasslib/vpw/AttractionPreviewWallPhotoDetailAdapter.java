package com.disney.wdpro.photopasslib.vpw;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002!\"B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00132\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0016\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010 ¨\u0006#"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailAdapter$AttractionPreviewWallPhotoDetailViewHolder;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailAdapter$PhotoDetailAdapterActions;", "listener", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailAdapter$PhotoDetailAdapterActions;)V", "Landroid/view/ViewGroup;", "parent", "", "p1", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailAdapter$AttractionPreviewWallPhotoDetailViewHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailAdapter$AttractionPreviewWallPhotoDetailViewHolder;I)V", "itemCheckedCount", "", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;", "items", "setPhotoAdapterData", "(ILjava/util/List;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailAdapter$PhotoDetailAdapterActions;", "photoDetailItems", "Ljava/util/List;", "I", "PhotoDetailAdapterActions", "AttractionPreviewWallPhotoDetailViewHolder", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttractionPreviewWallPhotoDetailAdapter extends RecyclerView.h<AttractionPreviewWallPhotoDetailViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private final Context context;
    private int itemCheckedCount;

    @NotNull
    private final PhotoDetailAdapterActions listener;

    @NotNull
    private List<AttractionPreviewWallMedia> photoDetailItems;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailAdapter$AttractionPreviewWallPhotoDetailViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "photoDetailView", "<init>", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;", "attractionPreviewWallMedia", "", "bind", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;)V", "Landroid/widget/ImageView;", "imgPhotoDetail", "Landroid/widget/ImageView;", "Lcom/disney/wdpro/support/accessibility/DisneyCheckBox;", "checkboxPhotoDetail", "Lcom/disney/wdpro/support/accessibility/DisneyCheckBox;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class AttractionPreviewWallPhotoDetailViewHolder extends RecyclerView.g0 {

        @NotNull
        private final DisneyCheckBox checkboxPhotoDetail;

        @NotNull
        private final ImageView imgPhotoDetail;
        final /* synthetic */ AttractionPreviewWallPhotoDetailAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttractionPreviewWallPhotoDetailViewHolder(@NotNull AttractionPreviewWallPhotoDetailAdapter attractionPreviewWallPhotoDetailAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "photoDetailView");
            this.this$0 = attractionPreviewWallPhotoDetailAdapter;
            View viewFindViewById = view.findViewById(R.id.img_photo_detail);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.imgPhotoDetail = (ImageView) viewFindViewById;
            DisneyCheckBox disneyCheckBoxFindViewById = view.findViewById(R.id.checkbox_photo_detail);
            Intrinsics.checkNotNullExpressionValue(disneyCheckBoxFindViewById, "findViewById(...)");
            this.checkboxPhotoDetail = disneyCheckBoxFindViewById;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(AttractionPreviewWallPhotoDetailAdapter attractionPreviewWallPhotoDetailAdapter, AttractionPreviewWallPhotoDetailViewHolder attractionPreviewWallPhotoDetailViewHolder, int i, AttractionPreviewWallMedia attractionPreviewWallMedia, CompoundButton compoundButton, boolean z) {
            Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
            if (z) {
                attractionPreviewWallPhotoDetailAdapter.itemCheckedCount++;
                DisneyCheckBox disneyCheckBox = attractionPreviewWallPhotoDetailViewHolder.checkboxPhotoDetail;
                String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(attractionPreviewWallPhotoDetailAdapter.context.getString(R.string.apw_deselect_photo_checkbox_accessibility)), Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                disneyCheckBox.setContentDescription(str);
            } else {
                attractionPreviewWallPhotoDetailAdapter.itemCheckedCount--;
                DisneyCheckBox disneyCheckBox2 = attractionPreviewWallPhotoDetailViewHolder.checkboxPhotoDetail;
                String str2 = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(attractionPreviewWallPhotoDetailAdapter.context.getString(R.string.apw_select_photo_checkbox_accessibility)), Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                disneyCheckBox2.setContentDescription(str2);
            }
            attractionPreviewWallMedia.setSelected(z);
            attractionPreviewWallPhotoDetailAdapter.listener.updateSelection(attractionPreviewWallPhotoDetailViewHolder.getBindingAdapterPosition(), attractionPreviewWallPhotoDetailAdapter.itemCheckedCount, attractionPreviewWallMedia);
        }

        public final void bind(@NotNull final AttractionPreviewWallMedia attractionPreviewWallMedia) {
            Intrinsics.checkNotNullParameter(attractionPreviewWallMedia, "attractionPreviewWallMedia");
            PhotoPassExtensionsUtils.loadImageMedia$default(this.imgPhotoDetail, attractionPreviewWallMedia.getMediumUri(), null, 2, null);
            this.checkboxPhotoDetail.setChecked(attractionPreviewWallMedia.isSelected());
            this.checkboxPhotoDetail.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.this$0.context.getString(R.string.apw_decline_photo_selection_checkbox_text)));
            final int bindingAdapterPosition = getBindingAdapterPosition() + 1;
            ImageView imageView = this.imgPhotoDetail;
            String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.this$0.context.getString(R.string.apw_image_detail_view_accessibility)), Arrays.copyOf(new Object[]{Integer.valueOf(bindingAdapterPosition)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            imageView.setContentDescription(str);
            DisneyCheckBox disneyCheckBox = this.checkboxPhotoDetail;
            String str2 = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.this$0.context.getString(R.string.apw_select_photo_checkbox_accessibility)), Arrays.copyOf(new Object[]{Integer.valueOf(bindingAdapterPosition)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            disneyCheckBox.setContentDescription(str2);
            DisneyCheckBox disneyCheckBox2 = this.checkboxPhotoDetail;
            final AttractionPreviewWallPhotoDetailAdapter attractionPreviewWallPhotoDetailAdapter = this.this$0;
            disneyCheckBox2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.photopasslib.vpw.l
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    AttractionPreviewWallPhotoDetailAdapter.AttractionPreviewWallPhotoDetailViewHolder.bind$lambda$0(attractionPreviewWallPhotoDetailAdapter, this, bindingAdapterPosition, attractionPreviewWallMedia, compoundButton, z);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoDetailAdapter$PhotoDetailAdapterActions;", "", "updateSelection", "", "position", "", "itemCheckedCount", "attractionPreviewWallMedia", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface PhotoDetailAdapterActions {
        void updateSelection(int position, int itemCheckedCount, @NotNull AttractionPreviewWallMedia attractionPreviewWallMedia);
    }

    public AttractionPreviewWallPhotoDetailAdapter(@NotNull Context context, @NotNull PhotoDetailAdapterActions photoDetailAdapterActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(photoDetailAdapterActions, "listener");
        this.context = context;
        this.listener = photoDetailAdapterActions;
        this.photoDetailItems = CollectionsKt.emptyList();
    }

    public int getItemCount() {
        return this.photoDetailItems.size();
    }

    public final void setPhotoAdapterData(int itemCheckedCount, @NotNull List<AttractionPreviewWallMedia> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.itemCheckedCount = itemCheckedCount;
        this.photoDetailItems = items;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull AttractionPreviewWallPhotoDetailViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.photoDetailItems.get(position));
    }

    @NotNull
    public AttractionPreviewWallPhotoDetailViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int p1) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.attraction_preview_wall_photo_detail_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new AttractionPreviewWallPhotoDetailViewHolder(this, viewInflate);
    }
}

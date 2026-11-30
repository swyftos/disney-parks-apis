package com.disney.wdpro.photopasslib.vpw;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002,-B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00132\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0016\u0010&\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R&\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u001b0(j\b\u0012\u0004\u0012\u00020\u001b`)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorAdapter$PreviewWallPhotoSelectorAdapterHolder;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorAdapter$AttractionPreviewWallReviewPhotosActions;", "photoSelectorListener", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorAdapter$AttractionPreviewWallReviewPhotosActions;)V", "Landroid/view/ViewGroup;", "parent", "", "p1", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorAdapter$PreviewWallPhotoSelectorAdapterHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorAdapter$PreviewWallPhotoSelectorAdapterHolder;I)V", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "attractionPreviewWall", "setAttractionPreviewWallMediaItems", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;)V", "itemCheckedCount", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;", "attractionPreviewWallMedia", "updateGridItem", "(IILcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorAdapter$AttractionPreviewWallReviewPhotosActions;", "getPhotoSelectorListener", "()Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorAdapter$AttractionPreviewWallReviewPhotosActions;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "photoCheckedCount", "I", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "attractionPreviewWallMediaItems", "Ljava/util/ArrayList;", "AttractionPreviewWallReviewPhotosActions", "PreviewWallPhotoSelectorAdapterHolder", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttractionPreviewWallPhotoSelectorAdapter extends RecyclerView.h<PreviewWallPhotoSelectorAdapterHolder> {
    public static final int $stable = 8;
    private AttractionPreviewWall attractionPreviewWall;

    @NotNull
    private ArrayList<AttractionPreviewWallMedia> attractionPreviewWallMediaItems;

    @NotNull
    private final Context context;
    private int photoCheckedCount;

    @NotNull
    private final AttractionPreviewWallReviewPhotosActions photoSelectorListener;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&J\"\u0010\b\u001a\u00020\u00032\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\nH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorAdapter$AttractionPreviewWallReviewPhotosActions;", "", "itemSelectionChanged", "", "selections", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;", "imageClicked", "data", "Lkotlin/Triple;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AttractionPreviewWallReviewPhotosActions {
        void imageClicked(@NotNull Triple<Integer, Integer, AttractionPreviewWall> data);

        void itemSelectionChanged(@NotNull Pair<Integer, AttractionPreviewWallMedia> selections);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorAdapter$PreviewWallPhotoSelectorAdapterHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "view", "<init>", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;", "attractionPreviewWallMedia", "", "bind", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallMedia;)V", "Landroid/widget/ImageView;", "itemPhoto", "Landroid/widget/ImageView;", "Lcom/disney/wdpro/support/accessibility/DisneyCheckBox;", "itemCheckBox", "Lcom/disney/wdpro/support/accessibility/DisneyCheckBox;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PreviewWallPhotoSelectorAdapterHolder extends RecyclerView.g0 {

        @NotNull
        private final DisneyCheckBox itemCheckBox;

        @NotNull
        private final ImageView itemPhoto;
        final /* synthetic */ AttractionPreviewWallPhotoSelectorAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PreviewWallPhotoSelectorAdapterHolder(@NotNull AttractionPreviewWallPhotoSelectorAdapter attractionPreviewWallPhotoSelectorAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = attractionPreviewWallPhotoSelectorAdapter;
            View viewFindViewById = view.findViewById(R.id.img_attraction_preview_wall_item_photo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.itemPhoto = (ImageView) viewFindViewById;
            DisneyCheckBox disneyCheckBoxFindViewById = view.findViewById(R.id.checkbox_attraction_preview_wall);
            Intrinsics.checkNotNullExpressionValue(disneyCheckBoxFindViewById, "findViewById(...)");
            this.itemCheckBox = disneyCheckBoxFindViewById;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(AttractionPreviewWallPhotoSelectorAdapter attractionPreviewWallPhotoSelectorAdapter, PreviewWallPhotoSelectorAdapterHolder previewWallPhotoSelectorAdapterHolder, AttractionPreviewWallMedia attractionPreviewWallMedia, CompoundButton compoundButton, boolean z) {
            Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
            if (z) {
                attractionPreviewWallPhotoSelectorAdapter.photoCheckedCount++;
                previewWallPhotoSelectorAdapterHolder.itemCheckBox.setContentDescription(com.disney.wdpro.commons.utils.m.d(attractionPreviewWallPhotoSelectorAdapter.getContext().getString(R.string.apw_deselect_photo_checkbox_accessibility), com.disney.wdpro.commons.repository.b.Companion.d(), new Object[]{Integer.valueOf(previewWallPhotoSelectorAdapterHolder.getBindingAdapterPosition() + 1)}));
            } else {
                attractionPreviewWallPhotoSelectorAdapter.photoCheckedCount--;
                previewWallPhotoSelectorAdapterHolder.itemCheckBox.setContentDescription(com.disney.wdpro.commons.utils.m.d(attractionPreviewWallPhotoSelectorAdapter.getContext().getString(R.string.apw_select_photo_checkbox_accessibility), com.disney.wdpro.commons.repository.b.Companion.d(), new Object[]{Integer.valueOf(previewWallPhotoSelectorAdapterHolder.getBindingAdapterPosition() + 1)}));
            }
            attractionPreviewWallMedia.setSelected(z);
            attractionPreviewWallPhotoSelectorAdapter.getPhotoSelectorListener().itemSelectionChanged(new Pair<>(Integer.valueOf(attractionPreviewWallPhotoSelectorAdapter.photoCheckedCount), attractionPreviewWallMedia));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(AttractionPreviewWallPhotoSelectorAdapter attractionPreviewWallPhotoSelectorAdapter, PreviewWallPhotoSelectorAdapterHolder previewWallPhotoSelectorAdapterHolder, View view) {
            AttractionPreviewWallReviewPhotosActions photoSelectorListener = attractionPreviewWallPhotoSelectorAdapter.getPhotoSelectorListener();
            Integer numValueOf = Integer.valueOf(previewWallPhotoSelectorAdapterHolder.getBindingAdapterPosition());
            Integer numValueOf2 = Integer.valueOf(attractionPreviewWallPhotoSelectorAdapter.photoCheckedCount);
            AttractionPreviewWall attractionPreviewWall = attractionPreviewWallPhotoSelectorAdapter.attractionPreviewWall;
            if (attractionPreviewWall == null) {
                Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWall");
                attractionPreviewWall = null;
            }
            photoSelectorListener.imageClicked(new Triple<>(numValueOf, numValueOf2, attractionPreviewWall));
        }

        public final void bind(@NotNull final AttractionPreviewWallMedia attractionPreviewWallMedia) {
            Intrinsics.checkNotNullParameter(attractionPreviewWallMedia, "attractionPreviewWallMedia");
            PhotoPassExtensionsUtils.loadImageMedia$default(this.itemPhoto, attractionPreviewWallMedia.getMediumUri(), null, 2, null);
            this.itemCheckBox.setChecked(attractionPreviewWallMedia.isSelected());
            ImageView imageView = this.itemPhoto;
            String string = this.this$0.getContext().getString(R.string.apw_enlarge_photo_accessibility);
            com.disney.wdpro.commons.repository.b.a aVar = com.disney.wdpro.commons.repository.b.Companion;
            imageView.setContentDescription(com.disney.wdpro.commons.utils.m.d(string, aVar.d(), new Object[]{Integer.valueOf(getBindingAdapterPosition() + 1)}));
            this.itemCheckBox.setContentDescription(com.disney.wdpro.commons.utils.m.d(this.this$0.getContext().getString(R.string.apw_select_photo_checkbox_accessibility), aVar.d(), new Object[]{Integer.valueOf(getBindingAdapterPosition() + 1)}));
            DisneyCheckBox disneyCheckBox = this.itemCheckBox;
            final AttractionPreviewWallPhotoSelectorAdapter attractionPreviewWallPhotoSelectorAdapter = this.this$0;
            disneyCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.photopasslib.vpw.r
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    AttractionPreviewWallPhotoSelectorAdapter.PreviewWallPhotoSelectorAdapterHolder.bind$lambda$0(attractionPreviewWallPhotoSelectorAdapter, this, attractionPreviewWallMedia, compoundButton, z);
                }
            });
            ImageView imageView2 = this.itemPhoto;
            final AttractionPreviewWallPhotoSelectorAdapter attractionPreviewWallPhotoSelectorAdapter2 = this.this$0;
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.vpw.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AttractionPreviewWallPhotoSelectorAdapter.PreviewWallPhotoSelectorAdapterHolder.bind$lambda$1(attractionPreviewWallPhotoSelectorAdapter2, this, view);
                }
            });
        }
    }

    public AttractionPreviewWallPhotoSelectorAdapter(@NotNull Context context, @NotNull AttractionPreviewWallReviewPhotosActions attractionPreviewWallReviewPhotosActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attractionPreviewWallReviewPhotosActions, "photoSelectorListener");
        this.context = context;
        this.photoSelectorListener = attractionPreviewWallReviewPhotosActions;
        this.attractionPreviewWallMediaItems = new ArrayList<>();
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public int getItemCount() {
        return this.attractionPreviewWallMediaItems.size();
    }

    @NotNull
    public final AttractionPreviewWallReviewPhotosActions getPhotoSelectorListener() {
        return this.photoSelectorListener;
    }

    public final void setAttractionPreviewWallMediaItems(@NotNull AttractionPreviewWall attractionPreviewWall) {
        Intrinsics.checkNotNullParameter(attractionPreviewWall, "attractionPreviewWall");
        this.attractionPreviewWall = attractionPreviewWall;
        this.attractionPreviewWallMediaItems = new ArrayList<>(attractionPreviewWall.getAttractionPreviewWallMedia());
        notifyDataSetChanged();
    }

    public final void updateGridItem(int position, int itemCheckedCount, @NotNull AttractionPreviewWallMedia attractionPreviewWallMedia) {
        Intrinsics.checkNotNullParameter(attractionPreviewWallMedia, "attractionPreviewWallMedia");
        this.attractionPreviewWallMediaItems.set(position, attractionPreviewWallMedia);
        notifyItemChanged(position, attractionPreviewWallMedia);
    }

    public void onBindViewHolder(@NotNull PreviewWallPhotoSelectorAdapterHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AttractionPreviewWall attractionPreviewWall = this.attractionPreviewWall;
        if (attractionPreviewWall == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionPreviewWall");
            attractionPreviewWall = null;
        }
        holder.bind(attractionPreviewWall.getAttractionPreviewWallMedia().get(position));
    }

    @NotNull
    public PreviewWallPhotoSelectorAdapterHolder onCreateViewHolder(@NotNull ViewGroup parent, int p1) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.attraction_preview_wall_review_photo_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new PreviewWallPhotoSelectorAdapterHolder(this, viewInflate);
    }
}

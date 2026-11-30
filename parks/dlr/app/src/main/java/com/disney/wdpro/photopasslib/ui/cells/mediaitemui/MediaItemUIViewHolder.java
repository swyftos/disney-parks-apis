package com.disney.wdpro.photopasslib.ui.cells.mediaitemui;

import android.widget.ImageView;
import androidx.constraintlayout.widget.c;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasscommons.ext.ui.universaladapter.b;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.databinding.GalleryGridItemBinding;
import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaType;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.cells.storybookbanner.GalleryBannerCell;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/cells/mediaitemui/MediaItemUIViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/photopasslib/databinding/GalleryGridItemBinding;", "binding", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/b;", "cellAdapterDataListener", "<init>", "(Lcom/disney/wdpro/photopasslib/databinding/GalleryGridItemBinding;Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/b;)V", "", "getImgNumberForAccessibility", "()I", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", PhotoPassDetailViewActivity.MEDIA_ITEM_UI, "", "bind", "(Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;)V", "Lcom/disney/wdpro/photopasslib/databinding/GalleryGridItemBinding;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/b;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MediaItemUIViewHolder extends RecyclerView.g0 {
    public static final int $stable = 8;

    @NotNull
    private final GalleryGridItemBinding binding;

    @Nullable
    private final b cellAdapterDataListener;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaType.values().length];
            try {
                iArr[MediaType.PICTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaType.INVALID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaItemUIViewHolder(@NotNull GalleryGridItemBinding galleryGridItemBinding, @Nullable b bVar) {
        super(galleryGridItemBinding.getRoot());
        Intrinsics.checkNotNullParameter(galleryGridItemBinding, "binding");
        this.binding = galleryGridItemBinding;
        this.cellAdapterDataListener = bVar;
    }

    private final int getImgNumberForAccessibility() {
        int bindingAdapterPosition = getBindingAdapterPosition();
        if (bindingAdapterPosition >= 0 && bindingAdapterPosition < 101) {
            bindingAdapterPosition++;
        }
        b bVar = this.cellAdapterDataListener;
        return (bVar == null || !bVar.isCellTypeAtPosition(GalleryBannerCell.INSTANCE.type(), 0)) ? bindingAdapterPosition : bindingAdapterPosition - 1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void bind(@NotNull MediaItemUI mediaItemUI) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(mediaItemUI, PhotoPassDetailViewActivity.MEDIA_ITEM_UI);
        this.binding.gridItemCard.setTag(mediaItemUI.getGuestMediaId());
        c cVar = new c();
        MediaType mediaType = mediaItemUI.getMediaType();
        MediaType mediaType2 = MediaType.VIDEO;
        if (mediaType == mediaType2) {
            str = mediaItemUI.getArtCardMediumWidth() + ":" + mediaItemUI.getArtCardMediumHeight();
        } else {
            str = mediaItemUI.getMediaMediumWidth() + ":" + mediaItemUI.getMediaMediumHeight();
        }
        cVar.p(this.binding.itemContainer);
        cVar.W(this.binding.imgEncounterPhoto.getId(), str);
        cVar.i(this.binding.itemContainer);
        int i = WhenMappings.$EnumSwitchMapping$0[mediaItemUI.getMediaType().ordinal()];
        if (i == 1) {
            this.binding.imgVideoPlay.setVisibility(8);
            ImageView imageView = this.binding.imgEncounterPhoto;
            Intrinsics.checkNotNullExpressionValue(imageView, "imgEncounterPhoto");
            PhotoPassExtensionsUtils.loadImageMediaWithGlide(imageView, mediaItemUI.getMediaMediumUrl(), MediaType.PICTURE);
            this.binding.imgVideoThumbnailWatermark.setVisibility(8);
        } else if (i == 2) {
            this.binding.imgVideoPlay.setVisibility(0);
            ImageView imageView2 = this.binding.imgEncounterPhoto;
            Intrinsics.checkNotNullExpressionValue(imageView2, "imgEncounterPhoto");
            PhotoPassExtensionsUtils.loadImageMediaWithGlide(imageView2, mediaItemUI.getVideoThumbnailUrl(), mediaType2);
            if (mediaItemUI.getGuestEntitledToMedia()) {
                ImageView imageView3 = this.binding.imgVideoThumbnailWatermark;
                Intrinsics.checkNotNullExpressionValue(imageView3, "imgVideoThumbnailWatermark");
                r.d(imageView3, false, 0L, 3, (Object) null);
            } else {
                ImageView imageView4 = this.binding.imgVideoThumbnailWatermark;
                Intrinsics.checkNotNullExpressionValue(imageView4, "imgVideoThumbnailWatermark");
                r.g(imageView4, false, 0L, 3, (Object) null);
            }
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.binding.imgEncounterPhoto.setImageResource(R.drawable.no_image);
        }
        if (!com.disney.wdpro.support.util.b.r(((RecyclerView.g0) this).itemView.getContext()).t() || getBindingAdapterPosition() <= -1) {
            return;
        }
        int imgNumberForAccessibility = getImgNumberForAccessibility();
        ImageView imageView5 = this.binding.imgEncounterPhoto;
        String string = ((RecyclerView.g0) this).itemView.getContext().getResources().getString(R.string.pp_accessibility_gallery_item);
        Integer numValueOf = Integer.valueOf(imgNumberForAccessibility);
        b bVar = this.cellAdapterDataListener;
        imageView5.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(string, numValueOf, bVar != null ? Integer.valueOf(bVar.getCellTypeItemCount(mediaItemUI)) : null, mediaItemUI.getPark()));
    }
}

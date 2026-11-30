package com.disney.wdpro.mstemplate.ui.media;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter;
import com.disney.wdpro.mstemplate.bean.MediaData;
import com.disney.wdpro.mstemplate.bean.TemplateClip;
import com.disney.wdpro.mstemplate.databinding.ItemMediaSelectedBinding;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.disney.wdpro.mstemplate.utils.FormatExt;
import com.disney.wdpro.mstemplate.utils.ImageViewExtKt;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0007H\u0017J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u000e\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0007J\u000e\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\u0007H\u0002J\u0010\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$J\u0010\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020'H\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR.\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006("}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/media/MediaSelectedAdapter;", "Lcom/disney/wdpro/mstemplate/base/BaseViewBindingAdapter;", "Lcom/disney/wdpro/mstemplate/bean/TemplateClip;", "Lcom/disney/wdpro/mstemplate/databinding/ItemMediaSelectedBinding;", "<init>", "()V", "selectedPosition", "", "getSelectedPosition", "()I", "setSelectedPosition", "(I)V", "onDeleteClipListener", "Lkotlin/Function2;", "", "getOnDeleteClipListener", "()Lkotlin/jvm/functions/Function2;", "setOnDeleteClipListener", "(Lkotlin/jvm/functions/Function2;)V", ScanFragment.SERVICE_URL_ACTION_PARAM, "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "createBinding", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "deleteClip", "setSelected", "mediaData", "Lcom/disney/wdpro/mstemplate/bean/MediaData;", "findSelectedPosition", "hasSameMedia", "", "filePath", "", "formatDuration", "duration", "", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MediaSelectedAdapter extends BaseViewBindingAdapter<TemplateClip, ItemMediaSelectedBinding> {
    private Function2 onDeleteClipListener;
    private int selectedPosition;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$1$lambda$0(MediaSelectedAdapter mediaSelectedAdapter, TemplateClip templateClip, int i, AppCompatImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = mediaSelectedAdapter.onDeleteClipListener;
        if (function2 != null) {
            function2.invoke(templateClip, Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    private final int findSelectedPosition() {
        Iterator<TemplateClip> it = getItems().iterator();
        int i = -1;
        while (it.hasNext()) {
            i++;
            String filePath = it.next().getFilePath();
            if (filePath == null || StringsKt.isBlank(filePath)) {
                return i;
            }
        }
        return -1;
    }

    private final String formatDuration(long duration) {
        return FormatExt.objectFormat2String$default(FormatExt.INSTANCE, Float.valueOf(duration / 1000000.0f), null, 2, null) + "s";
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter
    @SuppressLint({"SetTextI18n"})
    public void bind(ItemMediaSelectedBinding binding, final TemplateClip item, final int position) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
        String filePath = item.getFilePath();
        if (position == this.selectedPosition) {
            binding.constraintLayoutClipItem.setBackgroundResource(R.drawable.bg_shape_media_select);
        } else {
            binding.constraintLayoutClipItem.setBackgroundResource(0);
        }
        if (filePath == null || StringsKt.isBlank(filePath)) {
            AppCompatImageView imgDeleteClip = binding.imgDeleteClip;
            Intrinsics.checkNotNullExpressionValue(imgDeleteClip, "imgDeleteClip");
            if (imgDeleteClip.getVisibility() == 0) {
                binding.imgDeleteClip.setVisibility(4);
            }
            binding.shapeImageView.setImageResource(R.color.color_3DE8E8EC);
            AppCompatTextView imgClipPosition = binding.imgClipPosition;
            Intrinsics.checkNotNullExpressionValue(imgClipPosition, "imgClipPosition");
            if (imgClipPosition.getVisibility() != 0) {
                binding.imgClipPosition.setVisibility(0);
            }
        } else {
            ShapeableImageView shapeImageView = binding.shapeImageView;
            Intrinsics.checkNotNullExpressionValue(shapeImageView, "shapeImageView");
            ImageViewExtKt.loadImage$default((ImageView) shapeImageView, filePath, false, 0, 0, 14, (Object) null);
            AppCompatImageView imgDeleteClip2 = binding.imgDeleteClip;
            Intrinsics.checkNotNullExpressionValue(imgDeleteClip2, "imgDeleteClip");
            if (imgDeleteClip2.getVisibility() != 0) {
                binding.imgDeleteClip.setVisibility(0);
            }
            AppCompatTextView imgClipPosition2 = binding.imgClipPosition;
            Intrinsics.checkNotNullExpressionValue(imgClipPosition2, "imgClipPosition");
            if (imgClipPosition2.getVisibility() == 0) {
                binding.imgClipPosition.setVisibility(4);
            }
        }
        binding.imgClipPosition.setText(String.valueOf(position + 1));
        if (item.getTrimIn() > 0) {
            binding.textClipDuration.setText("");
            binding.textClipDuration.setVisibility(8);
        } else {
            binding.textClipDuration.setVisibility(0);
            binding.textClipDuration.setText(formatDuration(item.getTrimDuration()));
        }
        ExtendedKt.clickWithTrigger$default(binding.imgDeleteClip, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.media.MediaSelectedAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MediaSelectedAdapter.bind$lambda$1$lambda$0(this.f$0, item, position, (AppCompatImageView) obj);
            }
        }, 1, null);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter
    public ItemMediaSelectedBinding createBinding(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemMediaSelectedBinding itemMediaSelectedBindingInflate = ItemMediaSelectedBinding.inflate(inflater, parent, false);
        Intrinsics.checkNotNullExpressionValue(itemMediaSelectedBindingInflate, "inflate(...)");
        return itemMediaSelectedBindingInflate;
    }

    public final void deleteClip(int position) {
        String filePath;
        TemplateClip item = getItem(position);
        if (item == null || (filePath = item.getFilePath()) == null || !(!StringsKt.isBlank(filePath))) {
            return;
        }
        int i = this.selectedPosition;
        if (i >= 0) {
            this.selectedPosition = -1;
            notifyItemChanged(i);
        }
        item.setFilePath("");
        notifyItemChanged(position);
        int iFindSelectedPosition = findSelectedPosition();
        this.selectedPosition = iFindSelectedPosition;
        if (position == iFindSelectedPosition || iFindSelectedPosition < 0) {
            return;
        }
        notifyItemChanged(iFindSelectedPosition);
    }

    public final Function2 getOnDeleteClipListener() {
        return this.onDeleteClipListener;
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final boolean hasSameMedia(String filePath) {
        if (filePath != null && !StringsKt.isBlank(filePath)) {
            Iterator<TemplateClip> it = getItems().iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(filePath, it.next().getFilePath())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void setOnDeleteClipListener(Function2 function2) {
        this.onDeleteClipListener = function2;
    }

    public final void setSelected(MediaData mediaData) {
        TemplateClip item;
        Intrinsics.checkNotNullParameter(mediaData, "mediaData");
        int i = this.selectedPosition;
        if (i < 0 || (item = getItem(i)) == null) {
            return;
        }
        item.setFilePath(mediaData.getThumbPath());
        notifyItemChanged(this.selectedPosition);
        int iFindSelectedPosition = findSelectedPosition();
        this.selectedPosition = iFindSelectedPosition;
        if (iFindSelectedPosition >= 0) {
            notifyItemChanged(iFindSelectedPosition);
        }
    }

    public final void setSelectedPosition(int i) {
        this.selectedPosition = i;
    }
}

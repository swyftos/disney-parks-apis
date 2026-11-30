package com.disney.wdpro.mstemplate.ui.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.mstemplate.base.HeaderFooterAdapter;
import com.disney.wdpro.mstemplate.bean.MediaData;
import com.disney.wdpro.mstemplate.databinding.CutItemMediaSelectBinding;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.disney.wdpro.mstemplate.utils.FormatExt;
import com.disney.wdpro.mstemplate.utils.ImageViewExtKt;
import com.disney.wdpro.mstemplate.utils.IntentExtKt;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0017J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/media/MediaSelectAdapter;", "Lcom/disney/wdpro/mstemplate/base/HeaderFooterAdapter;", "Lcom/disney/wdpro/mstemplate/bean/MediaData;", "Lcom/disney/wdpro/mstemplate/databinding/CutItemMediaSelectBinding;", "<init>", "()V", ScanFragment.SERVICE_URL_ACTION_PARAM, "", "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "createBinding", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MediaSelectAdapter extends HeaderFooterAdapter<MediaData, CutItemMediaSelectBinding> {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$1$lambda$0(CutItemMediaSelectBinding cutItemMediaSelectBinding, MediaData mediaData, AppCompatImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Context context = cutItemMediaSelectBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        IntentExtKt.startMediaPreview(context, mediaData.getThumbPath(), mediaData.getType());
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter
    @SuppressLint({"SetTextI18n"})
    public void bind(final CutItemMediaSelectBinding binding, final MediaData item, int position) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
        ExtendedKt.clickWithTrigger$default(binding.imagePreview, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.media.MediaSelectAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MediaSelectAdapter.bind$lambda$1$lambda$0(binding, item, (AppCompatImageView) obj);
            }
        }, 1, null);
        AppCompatImageView thumbnailImage = binding.thumbnailImage;
        Intrinsics.checkNotNullExpressionValue(thumbnailImage, "thumbnailImage");
        ImageViewExtKt.loadImage$default((ImageView) thumbnailImage, item.getThumbPath(), false, 0, 0, 14, (Object) null);
        if (item.getType() == 1) {
            if (item.getIsGif()) {
                AppCompatTextView textDuration = binding.textDuration;
                Intrinsics.checkNotNullExpressionValue(textDuration, "textDuration");
                if (textDuration.getVisibility() == 0) {
                    binding.textDuration.setVisibility(4);
                }
            } else {
                if (binding.textDuration.getVisibility() != 0) {
                    binding.textDuration.setVisibility(0);
                }
                binding.textDuration.setText(FormatExt.INSTANCE.sec2Time((int) (item.getDuration() / ((long) 1000))));
            }
            binding.textDuration.setText(FormatExt.INSTANCE.sec2Time((int) (item.getDuration() / ((long) 1000))));
        } else if (item.getType() == 2) {
            AppCompatTextView textDuration2 = binding.textDuration;
            Intrinsics.checkNotNullExpressionValue(textDuration2, "textDuration");
            if (textDuration2.getVisibility() == 0) {
                binding.textDuration.setVisibility(4);
            }
        }
        if (item.getSelectClipCount() <= 0) {
            binding.textSelectClipNum.setText("");
            binding.textSelectClipNum.setVisibility(8);
            binding.bgViewSelectedClip.setVisibility(8);
            return;
        }
        binding.textSelectClipNum.setText("x" + item.getSelectClipCount());
        binding.textSelectClipNum.setVisibility(0);
        binding.bgViewSelectedClip.setVisibility(0);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter
    public CutItemMediaSelectBinding createBinding(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        CutItemMediaSelectBinding cutItemMediaSelectBindingInflate = CutItemMediaSelectBinding.inflate(inflater, parent, false);
        Intrinsics.checkNotNullExpressionValue(cutItemMediaSelectBindingInflate, "inflate(...)");
        return cutItemMediaSelectBindingInflate;
    }
}

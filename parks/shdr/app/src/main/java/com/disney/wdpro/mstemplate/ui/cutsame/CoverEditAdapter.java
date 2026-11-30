package com.disney.wdpro.mstemplate.ui.cutsame;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter;
import com.disney.wdpro.mstemplate.databinding.ItemCoverEditBinding;
import com.disney.wdpro.mstemplate.utils.ImageViewExtKt;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.google.android.material.imageview.ShapeableImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/cutsame/CoverEditAdapter;", "Lcom/disney/wdpro/mstemplate/base/BaseViewBindingAdapter;", "", "Lcom/disney/wdpro/mstemplate/databinding/ItemCoverEditBinding;", "coverText", "<init>", "(Ljava/lang/String;)V", ScanFragment.SERVICE_URL_ACTION_PARAM, "", "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "createBinding", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CoverEditAdapter extends BaseViewBindingAdapter<String, ItemCoverEditBinding> {
    private String coverText;

    public CoverEditAdapter(String str) {
        this.coverText = str;
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter
    public void bind(ItemCoverEditBinding binding, String item, int position) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
        if (StringsKt.isBlank(item)) {
            item = null;
        }
        String str = item;
        if (str != null) {
            ShapeableImageView shapeImageView = binding.shapeImageView;
            Intrinsics.checkNotNullExpressionValue(shapeImageView, "shapeImageView");
            ImageViewExtKt.loadImage$default((ImageView) shapeImageView, str, false, 0, 0, 14, (Object) null);
        } else {
            binding.shapeImageView.setImageResource(R.color.color_2E2E2E);
        }
        binding.textClipCoverEdit.setText(this.coverText);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter
    public ItemCoverEditBinding createBinding(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemCoverEditBinding itemCoverEditBindingInflate = ItemCoverEditBinding.inflate(inflater, parent, false);
        Intrinsics.checkNotNullExpressionValue(itemCoverEditBindingInflate, "inflate(...)");
        return itemCoverEditBindingInflate;
    }
}

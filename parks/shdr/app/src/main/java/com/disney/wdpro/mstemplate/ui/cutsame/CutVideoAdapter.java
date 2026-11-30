package com.disney.wdpro.mstemplate.ui.cutsame;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.base.HeaderFooterAdapter;
import com.disney.wdpro.mstemplate.bean.MeicamVideoClip;
import com.disney.wdpro.mstemplate.bean.template.MeicamNvsTemplateFootageCorrespondingClipInfo;
import com.disney.wdpro.mstemplate.databinding.FragmentCutEditorItemBinding;
import com.disney.wdpro.mstemplate.engine.EditorController;
import com.disney.wdpro.mstemplate.utils.FormatExt;
import com.disney.wdpro.mstemplate.utils.ImageViewExtKt;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.google.android.material.imageview.ShapeableImageView;
import com.meicam.sdk.NvsAssetPackageManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J \u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/cutsame/CutVideoAdapter;", "Lcom/disney/wdpro/mstemplate/base/HeaderFooterAdapter;", "Lcom/disney/wdpro/mstemplate/bean/template/MeicamNvsTemplateFootageCorrespondingClipInfo;", "Lcom/disney/wdpro/mstemplate/databinding/FragmentCutEditorItemBinding;", "<init>", "()V", "mSelectIndex", "", "beforeSelectIndex", "getBeforeSelectIndex", "()I", "setBeforeSelectIndex", "(I)V", "setBackGroundImage", "", "imageView", "Landroid/widget/ImageView;", MapController.ITEM_LAYER_TAG, "selectIndex", "getSelectIndex", "setSelectIndex", "formatDuration", "", "duration", "", ScanFragment.SERVICE_URL_ACTION_PARAM, "binding", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "createBinding", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CutVideoAdapter extends HeaderFooterAdapter<MeicamNvsTemplateFootageCorrespondingClipInfo, FragmentCutEditorItemBinding> {
    private int mSelectIndex = -1;
    private int beforeSelectIndex = -1;

    private final String formatDuration(long duration) {
        return FormatExt.objectFormat2String$default(FormatExt.INSTANCE, Float.valueOf(duration / 1000000.0f), null, 2, null) + "s";
    }

    private final void setBackGroundImage(ImageView imageView, MeicamNvsTemplateFootageCorrespondingClipInfo item) {
        MeicamVideoClip videoClipByTemplateFootageCorrespondingClipInfo = EditorController.INSTANCE.getVideoClipByTemplateFootageCorrespondingClipInfo(item);
        if (videoClipByTemplateFootageCorrespondingClipInfo == null) {
            imageView.setImageResource(0);
            return;
        }
        if (TextUtils.isEmpty(videoClipByTemplateFootageCorrespondingClipInfo.getFilePath())) {
            imageView.setImageResource(0);
        } else if (((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) item).canReplace) {
            ImageViewExtKt.loadImage$default(imageView, videoClipByTemplateFootageCorrespondingClipInfo.getFilePath(), false, 0, 0, 14, (Object) null);
        } else {
            ImageViewExtKt.loadImage$default(imageView, item.getCover(), false, 0, 0, 14, (Object) null);
        }
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter
    public void bind(FragmentCutEditorItemBinding binding, MeicamNvsTemplateFootageCorrespondingClipInfo item, int position) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
        if (getMSelectIndex() == position) {
            binding.constraintLayoutClipItem.setBackgroundResource(R.drawable.bg_shape_media_select);
        } else {
            binding.constraintLayoutClipItem.setBackgroundResource(0);
        }
        binding.textClipDuration.setText(formatDuration(((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) item).outpoint - ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) item).inpoint));
        ShapeableImageView shapeImageView = binding.shapeImageView;
        Intrinsics.checkNotNullExpressionValue(shapeImageView, "shapeImageView");
        setBackGroundImage(shapeImageView, item);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter
    public FragmentCutEditorItemBinding createBinding(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        FragmentCutEditorItemBinding fragmentCutEditorItemBindingInflate = FragmentCutEditorItemBinding.inflate(inflater, parent, false);
        Intrinsics.checkNotNullExpressionValue(fragmentCutEditorItemBindingInflate, "inflate(...)");
        return fragmentCutEditorItemBindingInflate;
    }

    public final int getBeforeSelectIndex() {
        return this.beforeSelectIndex;
    }

    /* JADX INFO: renamed from: getSelectIndex, reason: from getter */
    public final int getMSelectIndex() {
        return this.mSelectIndex;
    }

    public final void setBeforeSelectIndex(int i) {
        this.beforeSelectIndex = i;
    }

    public final void setSelectIndex(int i) {
        this.mSelectIndex = i;
        notifyItemChanged(this.beforeSelectIndex);
        notifyItemChanged(this.mSelectIndex);
    }
}

package com.disney.wdpro.mstemplate.base;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.mstemplate.databinding.ItemFooterAdapterBinding;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J \u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mstemplate/base/FooterSpaceAdapter;", "Lcom/disney/wdpro/mstemplate/base/BaseViewBindingAdapter;", "", "Lcom/disney/wdpro/mstemplate/databinding/ItemFooterAdapterBinding;", "<init>", "()V", "initialize", "", ScanFragment.SERVICE_URL_ACTION_PARAM, "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "createBinding", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FooterSpaceAdapter extends BaseViewBindingAdapter<String, ItemFooterAdapterBinding> {
    @Override // com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter
    public void bind(ItemFooterAdapterBinding binding, String item, int position) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter
    public ItemFooterAdapterBinding createBinding(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemFooterAdapterBinding itemFooterAdapterBindingInflate = ItemFooterAdapterBinding.inflate(inflater, parent, false);
        Intrinsics.checkNotNullExpressionValue(itemFooterAdapterBindingInflate, "inflate(...)");
        return itemFooterAdapterBindingInflate;
    }

    public final void initialize() {
        BaseViewBindingAdapter.updateItemsDiff$default(this, CollectionsKt.listOf("footer"), null, null, 6, null);
    }
}

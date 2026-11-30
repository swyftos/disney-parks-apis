package com.disney.commerce.hkdlcommercelib.features.base;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceImageViewBinding;
import com.disney.hkdlcore.views.bases.HKDLBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/base/ImageAdapter;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseAdapter;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "onCreateViewHolder", "Lcom/disney/hkdlcore/views/bases/HKDLViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ImageAdapter extends HKDLBaseAdapter<String> {
    public static final int $stable = HKDLBaseAdapter.$stable;

    public ImageAdapter() {
        super(false, null, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.base.c
            public final Object invoke(Object obj, Object obj2) {
                return ImageAdapter._init_$lambda$0((LayoutInflater) obj, ((Integer) obj2).intValue());
            }
        }, null, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.base.d
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ImageAdapter._init_$lambda$1((HKDLViewHolder) obj, (String) obj2, ((Integer) obj3).intValue());
            }
        }, 11, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.a _init_$lambda$0(LayoutInflater layoutInflater, int i) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        CommerceImageViewBinding commerceImageViewBindingInflate = CommerceImageViewBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceImageViewBindingInflate, "inflate(...)");
        return commerceImageViewBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(HKDLViewHolder hKDLViewHolder, String str, int i) {
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(str, "model");
        s9.a binding = hKDLViewHolder.getBinding();
        Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceImageViewBinding");
        ImageView imageView = ((CommerceImageViewBinding) binding).imageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        v80.k.a(str, imageView, Integer.valueOf(R.drawable.card_placeholder));
        return Unit.INSTANCE;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseAdapter
    public HKDLViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        HKDLViewHolder hKDLViewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, viewType);
        hKDLViewHolderOnCreateViewHolder.getBinding().getRoot().setLayoutParams(new RecyclerView.r(-1, -1));
        return hKDLViewHolderOnCreateViewHolder;
    }
}

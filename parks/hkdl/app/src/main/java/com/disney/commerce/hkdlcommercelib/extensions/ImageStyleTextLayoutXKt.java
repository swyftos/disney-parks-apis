package com.disney.commerce.hkdlcommercelib.extensions;

import android.content.res.Resources;
import android.text.TextUtils;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdluilib.view.imagestyletextlayout.ImageStyleTextLayout;
import com.disney.hkdluilib.view.imagestyletextlayout.ImageStyleTextLayoutDisplayModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\u0006"}, d2 = {"maRelatedDiscountModel", "Lcom/disney/hkdluilib/view/imagestyletextlayout/ImageStyleTextLayoutDisplayModel;", "Lcom/disney/hkdluilib/view/imagestyletextlayout/ImageStyleTextLayout;", "text", C4Constants.LogDomain.DEFAULT, "contentDescriptionValue", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ImageStyleTextLayoutXKt {
    public static final ImageStyleTextLayoutDisplayModel maRelatedDiscountModel(ImageStyleTextLayout imageStyleTextLayout, String str, String str2) {
        Intrinsics.checkNotNullParameter(imageStyleTextLayout, "<this>");
        Intrinsics.checkNotNullParameter(str, "text");
        int i = R.array.discount_colors;
        return new ImageStyleTextLayoutDisplayModel((String) null, str2, h4.h.f(imageStyleTextLayout.getResources(), R.drawable.discount, (Resources.Theme) null), str, 0, 0, 0, R.dimen.font_size_12, i, R.font.twdc_font_medium, (Integer) null, (TextUtils.TruncateAt) null, 3185, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ImageStyleTextLayoutDisplayModel maRelatedDiscountModel$default(ImageStyleTextLayout imageStyleTextLayout, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return maRelatedDiscountModel(imageStyleTextLayout, str, str2);
    }
}

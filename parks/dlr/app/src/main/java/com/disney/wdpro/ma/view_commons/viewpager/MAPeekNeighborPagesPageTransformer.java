package com.disney.wdpro.ma.view_commons.viewpager;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.ma.support.core.primitive.MAInt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/viewpager/MAPeekNeighborPagesPageTransformer;", "Landroidx/viewpager2/widget/ViewPager2$k;", "Lcom/disney/wdpro/ma/support/core/primitive/MAInt$MANonNegativeInt;", "peekTranslation", "<init>", "(Lcom/disney/wdpro/ma/support/core/primitive/MAInt$MANonNegativeInt;)V", "Landroid/view/View;", "page", "", "position", "", "transformPage", "(Landroid/view/View;F)V", "Lcom/disney/wdpro/ma/support/core/primitive/MAInt$MANonNegativeInt;", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPeekNeighborPagesPageTransformer implements ViewPager2.k {

    @NotNull
    private final MAInt.MANonNegativeInt peekTranslation;

    public MAPeekNeighborPagesPageTransformer(@NotNull MAInt.MANonNegativeInt mANonNegativeInt) {
        Intrinsics.checkNotNullParameter(mANonNegativeInt, "peekTranslation");
        this.peekTranslation = mANonNegativeInt;
    }

    public void transformPage(@NotNull View page, float position) {
        Intrinsics.checkNotNullParameter(page, "page");
        page.setTranslationX(position * (-this.peekTranslation.getValue()));
    }
}

package com.disney.wdpro.ma.view_commons.viewpager;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.ma.support.core.primitive.MAInt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.xdatalayout.packet.DataLayout;

/* JADX INFO: compiled from: MAPeekNeighborPagesPageTransformer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/viewpager/MAPeekNeighborPagesPageTransformer;", "Landroidx/viewpager2/widget/ViewPager2$PageTransformer;", "peekTranslation", "Lcom/disney/wdpro/ma/support/core/primitive/MAInt$MANonNegativeInt;", "(Lcom/disney/wdpro/ma/support/core/primitive/MAInt$MANonNegativeInt;)V", "transformPage", "", DataLayout.ELEMENT, "Landroid/view/View;", "position", "", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAPeekNeighborPagesPageTransformer implements ViewPager2.PageTransformer {
    private final MAInt.MANonNegativeInt peekTranslation;

    public MAPeekNeighborPagesPageTransformer(MAInt.MANonNegativeInt peekTranslation) {
        Intrinsics.checkNotNullParameter(peekTranslation, "peekTranslation");
        this.peekTranslation = peekTranslation;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(View page, float position) {
        Intrinsics.checkNotNullParameter(page, "page");
        page.setTranslationX(position * (-this.peekTranslation.getValue()));
    }
}

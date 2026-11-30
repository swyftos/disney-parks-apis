package co.ujet.android.ui.util.viewpager;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.xdatalayout.packet.DataLayout;

/* JADX INFO: compiled from: DynamicHeightPageTransformer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lco/ujet/android/ui/util/viewpager/DynamicHeightPageTransformer;", "Landroidx/viewpager2/widget/ViewPager2$PageTransformer;", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "(Landroidx/viewpager2/widget/ViewPager2;)V", "maxHeight", "", "transformPage", "", DataLayout.ELEMENT, "Landroid/view/View;", "position", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DynamicHeightPageTransformer implements ViewPager2.PageTransformer {
    private int maxHeight;
    private final ViewPager2 viewPager;

    public DynamicHeightPageTransformer(ViewPager2 viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.viewPager = viewPager;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(final View page, float position) {
        Intrinsics.checkNotNullParameter(page, "page");
        page.post(new Runnable() { // from class: co.ujet.android.ui.util.viewpager.DynamicHeightPageTransformer$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DynamicHeightPageTransformer.transformPage$lambda$2(page, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void transformPage$lambda$2(View page, DynamicHeightPageTransformer this$0) {
        Intrinsics.checkNotNullParameter(page, "$page");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        page.measure(View.MeasureSpec.makeMeasureSpec(page.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        ViewPager2 viewPager2 = this$0.viewPager;
        ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
        int iMax = Math.max(this$0.maxHeight, page.getMeasuredHeight());
        this$0.maxHeight = iMax;
        layoutParams.height = iMax;
        viewPager2.setLayoutParams(layoutParams);
        this$0.viewPager.invalidate();
    }
}

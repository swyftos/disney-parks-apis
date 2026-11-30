package wu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class j implements z9.a {
    public final MALoaderLayout connectToMediaLoader;
    public final ConstraintLayout constraintLayoutWithStates;
    public final View divider1;
    public final View divider2;
    public final MAAssetView emptyMediaIcon;
    public final TextView itemPositionIndicatorTv;
    public final MAHyperionButton linkMediaBtn;
    public final MALoaderLayout loaderLayout;
    public final HawkeyeManageDetailsSectionView mediaActivationOrLostStatusSection;
    public final TextView mediaAddedDateTv;
    public final TextView mediaIdTv;
    public final View mediaListBackground;
    public final TextView mediaNameTv;
    public final ViewPager2 mediaViewPager;
    public final TextView noMediaTv;
    private final ScrollView rootView;

    private j(ScrollView scrollView, MALoaderLayout mALoaderLayout, ConstraintLayout constraintLayout, View view, View view2, MAAssetView mAAssetView, TextView textView, MAHyperionButton mAHyperionButton, MALoaderLayout mALoaderLayout2, HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView, TextView textView2, TextView textView3, View view3, TextView textView4, ViewPager2 viewPager2, TextView textView5) {
        this.rootView = scrollView;
        this.connectToMediaLoader = mALoaderLayout;
        this.constraintLayoutWithStates = constraintLayout;
        this.divider1 = view;
        this.divider2 = view2;
        this.emptyMediaIcon = mAAssetView;
        this.itemPositionIndicatorTv = textView;
        this.linkMediaBtn = mAHyperionButton;
        this.loaderLayout = mALoaderLayout2;
        this.mediaActivationOrLostStatusSection = hawkeyeManageDetailsSectionView;
        this.mediaAddedDateTv = textView2;
        this.mediaIdTv = textView3;
        this.mediaListBackground = view3;
        this.mediaNameTv = textView4;
        this.mediaViewPager = viewPager2;
        this.noMediaTv = textView5;
    }

    public static j a(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        View viewA2;
        MAAssetView mAAssetViewA;
        MAHyperionButton mAHyperionButtonA;
        MALoaderLayout mALoaderLayoutA;
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionViewA;
        View viewA3;
        ViewPager2 viewPager2A;
        int i = gu.l.connectToMediaLoader;
        MALoaderLayout mALoaderLayoutA2 = z9.b.a(view, i);
        if (mALoaderLayoutA2 != null && (constraintLayoutA = z9.b.a(view, (i = gu.l.constraintLayoutWithStates))) != null && (viewA = z9.b.a(view, (i = gu.l.divider1))) != null && (viewA2 = z9.b.a(view, (i = gu.l.divider2))) != null && (mAAssetViewA = z9.b.a(view, (i = gu.l.emptyMediaIcon))) != null) {
            i = gu.l.itemPositionIndicatorTv;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null && (mAHyperionButtonA = z9.b.a(view, (i = gu.l.linkMediaBtn))) != null && (mALoaderLayoutA = z9.b.a(view, (i = gu.l.loaderLayout))) != null && (hawkeyeManageDetailsSectionViewA = z9.b.a(view, (i = gu.l.mediaActivationOrLostStatusSection))) != null) {
                i = gu.l.mediaAddedDateTv;
                TextView textView2 = (TextView) z9.b.a(view, i);
                if (textView2 != null) {
                    i = gu.l.mediaIdTv;
                    TextView textView3 = (TextView) z9.b.a(view, i);
                    if (textView3 != null && (viewA3 = z9.b.a(view, (i = gu.l.mediaListBackground))) != null) {
                        i = gu.l.mediaNameTv;
                        TextView textView4 = (TextView) z9.b.a(view, i);
                        if (textView4 != null && (viewPager2A = z9.b.a(view, (i = gu.l.mediaViewPager))) != null) {
                            i = gu.l.noMediaTv;
                            TextView textView5 = (TextView) z9.b.a(view, i);
                            if (textView5 != null) {
                                return new j((ScrollView) view, mALoaderLayoutA2, constraintLayoutA, viewA, viewA2, mAAssetViewA, textView, mAHyperionButtonA, mALoaderLayoutA, hawkeyeManageDetailsSectionViewA, textView2, textView3, viewA3, textView4, viewPager2A, textView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static j c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(gu.n.hawkeye_fragment_manage_simple_media, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.rootView;
    }
}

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
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class g implements z9.a {
    public final HawkeyeManageDetailsSectionView activationStatusSection;
    public final View bandListBackground;
    public final MAIconWithTextCompoundView batteryStatusView;
    public final HawkeyeManageDetailsSectionView bluetoothSection;
    public final MALoaderLayout connectToMbpLoader;
    public final ConstraintLayout constraintLayoutWithStates;
    public final View divider1;
    public final View divider2;
    public final View divider3;
    public final View divider4;
    public final View divider5;
    public final View divider6;
    public final MAAssetView emptyMagicBandIcon;
    public final TextView errorDescription;
    public final MAAssetView errorIconImageView;
    public final View errorIconWithDescriptionAccessibilityView;
    public final TextView itemPositionIndicatorTv;
    public final HawkeyeManageDetailsSectionView lightUpThemeSection;
    public final MAHyperionButton linkNewMagicBandPlusBtn;
    public final MALoaderLayout loaderLayout;
    public final HawkeyeManageDetailsSectionView lostFoundStatusSection;
    public final TextView magicBandIdTv;
    public final TextView magicBandName;
    public final ViewPager2 magicBandsViewPager;
    public final HawkeyeManageDetailsSectionView mbPlusUpdatesSection;
    public final TextView noMagicBandDescription;
    private final ScrollView rootView;
    public final HawkeyeManageDetailsSectionView settingsSection;

    private g(ScrollView scrollView, HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView, View view, MAIconWithTextCompoundView mAIconWithTextCompoundView, HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView2, MALoaderLayout mALoaderLayout, ConstraintLayout constraintLayout, View view2, View view3, View view4, View view5, View view6, View view7, MAAssetView mAAssetView, TextView textView, MAAssetView mAAssetView2, View view8, TextView textView2, HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView3, MAHyperionButton mAHyperionButton, MALoaderLayout mALoaderLayout2, HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView4, TextView textView3, TextView textView4, ViewPager2 viewPager2, HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView5, TextView textView5, HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView6) {
        this.rootView = scrollView;
        this.activationStatusSection = hawkeyeManageDetailsSectionView;
        this.bandListBackground = view;
        this.batteryStatusView = mAIconWithTextCompoundView;
        this.bluetoothSection = hawkeyeManageDetailsSectionView2;
        this.connectToMbpLoader = mALoaderLayout;
        this.constraintLayoutWithStates = constraintLayout;
        this.divider1 = view2;
        this.divider2 = view3;
        this.divider3 = view4;
        this.divider4 = view5;
        this.divider5 = view6;
        this.divider6 = view7;
        this.emptyMagicBandIcon = mAAssetView;
        this.errorDescription = textView;
        this.errorIconImageView = mAAssetView2;
        this.errorIconWithDescriptionAccessibilityView = view8;
        this.itemPositionIndicatorTv = textView2;
        this.lightUpThemeSection = hawkeyeManageDetailsSectionView3;
        this.linkNewMagicBandPlusBtn = mAHyperionButton;
        this.loaderLayout = mALoaderLayout2;
        this.lostFoundStatusSection = hawkeyeManageDetailsSectionView4;
        this.magicBandIdTv = textView3;
        this.magicBandName = textView4;
        this.magicBandsViewPager = viewPager2;
        this.mbPlusUpdatesSection = hawkeyeManageDetailsSectionView5;
        this.noMagicBandDescription = textView5;
        this.settingsSection = hawkeyeManageDetailsSectionView6;
    }

    public static g a(View view) {
        View viewA;
        MAIconWithTextCompoundView mAIconWithTextCompoundViewA;
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionViewA;
        MALoaderLayout mALoaderLayoutA;
        ConstraintLayout constraintLayoutA;
        View viewA2;
        View viewA3;
        View viewA4;
        View viewA5;
        View viewA6;
        View viewA7;
        MAAssetView mAAssetViewA;
        MAAssetView mAAssetViewA2;
        View viewA8;
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionViewA2;
        MAHyperionButton mAHyperionButtonA;
        MALoaderLayout mALoaderLayoutA2;
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionViewA3;
        ViewPager2 viewPager2A;
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionViewA4;
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionViewA5;
        int i = gu.l.activationStatusSection;
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionViewA6 = z9.b.a(view, i);
        if (hawkeyeManageDetailsSectionViewA6 != null && (viewA = z9.b.a(view, (i = gu.l.bandListBackground))) != null && (mAIconWithTextCompoundViewA = z9.b.a(view, (i = gu.l.batteryStatusView))) != null && (hawkeyeManageDetailsSectionViewA = z9.b.a(view, (i = gu.l.bluetoothSection))) != null && (mALoaderLayoutA = z9.b.a(view, (i = gu.l.connectToMbpLoader))) != null && (constraintLayoutA = z9.b.a(view, (i = gu.l.constraintLayoutWithStates))) != null && (viewA2 = z9.b.a(view, (i = gu.l.divider1))) != null && (viewA3 = z9.b.a(view, (i = gu.l.divider2))) != null && (viewA4 = z9.b.a(view, (i = gu.l.divider3))) != null && (viewA5 = z9.b.a(view, (i = gu.l.divider4))) != null && (viewA6 = z9.b.a(view, (i = gu.l.divider5))) != null && (viewA7 = z9.b.a(view, (i = gu.l.divider6))) != null && (mAAssetViewA = z9.b.a(view, (i = gu.l.emptyMagicBandIcon))) != null) {
            i = gu.l.errorDescription;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null && (mAAssetViewA2 = z9.b.a(view, (i = gu.l.errorIconImageView))) != null && (viewA8 = z9.b.a(view, (i = gu.l.errorIconWithDescriptionAccessibilityView))) != null) {
                i = gu.l.itemPositionIndicatorTv;
                TextView textView2 = (TextView) z9.b.a(view, i);
                if (textView2 != null && (hawkeyeManageDetailsSectionViewA2 = z9.b.a(view, (i = gu.l.lightUpThemeSection))) != null && (mAHyperionButtonA = z9.b.a(view, (i = gu.l.linkNewMagicBandPlusBtn))) != null && (mALoaderLayoutA2 = z9.b.a(view, (i = gu.l.loaderLayout))) != null && (hawkeyeManageDetailsSectionViewA3 = z9.b.a(view, (i = gu.l.lostFoundStatusSection))) != null) {
                    i = gu.l.magicBandIdTv;
                    TextView textView3 = (TextView) z9.b.a(view, i);
                    if (textView3 != null) {
                        i = gu.l.magicBandName;
                        TextView textView4 = (TextView) z9.b.a(view, i);
                        if (textView4 != null && (viewPager2A = z9.b.a(view, (i = gu.l.magicBandsViewPager))) != null && (hawkeyeManageDetailsSectionViewA4 = z9.b.a(view, (i = gu.l.mbPlusUpdatesSection))) != null) {
                            i = gu.l.noMagicBandDescription;
                            TextView textView5 = (TextView) z9.b.a(view, i);
                            if (textView5 != null && (hawkeyeManageDetailsSectionViewA5 = z9.b.a(view, (i = gu.l.settingsSection))) != null) {
                                return new g((ScrollView) view, hawkeyeManageDetailsSectionViewA6, viewA, mAIconWithTextCompoundViewA, hawkeyeManageDetailsSectionViewA, mALoaderLayoutA, constraintLayoutA, viewA2, viewA3, viewA4, viewA5, viewA6, viewA7, mAAssetViewA, textView, mAAssetViewA2, viewA8, textView2, hawkeyeManageDetailsSectionViewA2, mAHyperionButtonA, mALoaderLayoutA2, hawkeyeManageDetailsSectionViewA3, textView3, textView4, viewPager2A, hawkeyeManageDetailsSectionViewA4, textView5, hawkeyeManageDetailsSectionViewA5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static g c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(gu.n.hawkeye_fragment_manage_mb_plus, viewGroup, false);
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

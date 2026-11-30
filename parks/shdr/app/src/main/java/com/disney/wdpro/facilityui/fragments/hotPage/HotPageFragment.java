package com.disney.wdpro.facilityui.fragments.hotPage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewpager2.widget.ViewPager2;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.databinding.FragmentHotPageBinding;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.BestSellerConfig;
import com.disney.wdpro.support.acp.model.ColorStateList;
import com.disney.wdpro.support.util.glide.GlideUtilKt;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 H2\u00020\u0001:\u0002HIB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J&\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u001a\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010*\u001a\u00020\u001dH\u0016J\b\u0010+\u001a\u00020\u0018H\u0016J\b\u0010,\u001a\u00020\u001dH\u0002J\b\u0010-\u001a\u00020\u001dH\u0002J\b\u0010.\u001a\u00020\u001dH\u0002J\b\u0010/\u001a\u00020\u001dH\u0002J\"\u00100\u001a\u00020!2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\b\u00104\u001a\u0004\u0018\u00010\u0018H\u0002J&\u00105\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00192\f\u00106\u001a\b\u0012\u0004\u0012\u00020807H\u0002J\u0010\u00109\u001a\u00020\u001d2\b\u0010:\u001a\u0004\u0018\u00010;J\u0010\u0010<\u001a\u00020\u001d2\b\u0010:\u001a\u0004\u0018\u00010;J\u001a\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010)\u001a\u00020!2\u0006\u0010?\u001a\u00020@H\u0002J\u0012\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0018H\u0003J\u0012\u0010D\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0018H\u0003J\u001c\u0010E\u001a\u0002022\b\u0010C\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010F\u001a\u000202H\u0002J\b\u0010G\u001a\u00020@H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/hotPage/HotPageFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "getFacilityUIManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "setFacilityUIManager", "(Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "acpConfig", "Lcom/disney/wdpro/support/acp/model/BestSellerConfig;", "viewPagerAdapter", "Lcom/disney/wdpro/facilityui/fragments/hotPage/HotPageViewPagerAdapter;", "viewPagerCallBack", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "tabTitleList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "viewBinding", "Lcom/disney/wdpro/facilityui/databinding/FragmentHotPageBinding;", "onAttach", "", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "onResume", "getAnalyticsPageName", "initUIComponents", "initPageFromAcp", "initToolbarLayout", "initTabLayout", "getTabLayoutCustomItem", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "titleString", "getTabTitleList", FinderAnalyticsConstants.MAIN_MAP_LIST_SCREEN_TYPE, "", "Lcom/disney/wdpro/facility/dto/FacilityCategoryDTO;", "tabSelected", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tabUnselected", "getDrawableFromAcp", "Landroid/graphics/drawable/Drawable;", "selected", "", "getColorFilterFromAcp", "Landroid/graphics/ColorFilter;", "colorString", "getTabItemImageColorFilter", "tryParseColor", "defaultColor", "isNeedChangeColor", "Companion", "ColorState", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HotPageFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private BestSellerConfig acpConfig;

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public FacilityUIManager facilityUIManager;
    private ArrayList<String> tabTitleList = new ArrayList<>();
    private FragmentHotPageBinding viewBinding;
    private HotPageViewPagerAdapter viewPagerAdapter;
    private ViewPager2.OnPageChangeCallback viewPagerCallBack;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/hotPage/HotPageFragment$ColorState;", "", "color", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getColor", "()Ljava/lang/String;", "SELECTED", "NORMAL", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum ColorState {
        SELECTED("#0064F0"),
        NORMAL("#29FFFFFF");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String color;

        ColorState(String str) {
            this.color = str;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final String getColor() {
            return this.color;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/hotPage/HotPageFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/facilityui/fragments/hotPage/HotPageFragment;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HotPageFragment newInstance() {
            return new HotPageFragment();
        }
    }

    @SuppressLint({"ResourceType"})
    private final ColorFilter getColorFilterFromAcp(String colorString) {
        return new PorterDuffColorFilter(tryParseColor$default(this, colorString, 0, 2, null), PorterDuff.Mode.SRC_OVER);
    }

    private final Drawable getDrawableFromAcp(View view, boolean selected) {
        ColorStateList tabBackgroundColor;
        ColorStateList tabBackgroundColor2;
        Drawable drawable = ContextCompat.getDrawable(view.getContext(), R.drawable.shape_gradient_grey_corner_bg_alpha);
        BestSellerConfig bestSellerConfig = this.acpConfig;
        String normal = null;
        String selected2 = (bestSellerConfig == null || (tabBackgroundColor2 = bestSellerConfig.getTabBackgroundColor()) == null) ? null : tabBackgroundColor2.getSelected();
        BestSellerConfig bestSellerConfig2 = this.acpConfig;
        if (bestSellerConfig2 != null && (tabBackgroundColor = bestSellerConfig2.getTabBackgroundColor()) != null) {
            normal = tabBackgroundColor.getNormal();
        }
        if (!selected) {
            selected2 = normal;
        }
        if (drawable != null) {
            drawable.setColorFilter(getColorFilterFromAcp(selected2));
        }
        return drawable;
    }

    @SuppressLint({"ResourceType"})
    private final ColorFilter getTabItemImageColorFilter(String colorString) {
        return new PorterDuffColorFilter(tryParseColor$default(this, colorString, 0, 2, null), PorterDuff.Mode.SRC_ATOP);
    }

    private final View getTabLayoutCustomItem(int size, int index, String titleString) {
        int iMeasureText;
        int iDipToPx;
        ColorStateList tabTextColor;
        String normal = null;
        View viewInflate = LayoutInflater.from(requireContext()).inflate(R.layout.item_hot_page_tab_custom_view, (ViewGroup) null);
        if (size <= 0) {
            Intrinsics.checkNotNull(viewInflate);
            return viewInflate;
        }
        View viewFindViewById = viewInflate.findViewById(R.id.hotPageTabItemTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        textView.setText(titleString);
        BestSellerConfig bestSellerConfig = this.acpConfig;
        if (bestSellerConfig != null && (tabTextColor = bestSellerConfig.getTabTextColor()) != null) {
            normal = tabTextColor.getNormal();
        }
        textView.setTextColor(tryParseColor(normal, getResources().getColor(com.disney.wdpro.support.R.color.white)));
        if (isNeedChangeColor()) {
            textView.setBackground(getDrawableFromAcp(textView, false));
        } else {
            textView.setBackgroundResource(R.drawable.shape_gradient_grey_corner_bg);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iMeasureText2 = (int) (((double) textView.getPaint().measureText(titleString)) * 1.2d);
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        int iDipToPx2 = iMeasureText2 + finderUtils.dipToPx(contextRequireContext, 28.0f);
        if (size == 1) {
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            int screenRealWidth = finderUtils.getScreenRealWidth(contextRequireContext2);
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            iDipToPx2 = screenRealWidth - finderUtils.dipToPx(contextRequireContext3, 14.0f);
        } else if (size == 2) {
            if (index == 0) {
                Context contextRequireContext4 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                int screenRealWidth2 = finderUtils.getScreenRealWidth(contextRequireContext4);
                Context contextRequireContext5 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                iDipToPx2 = (screenRealWidth2 - finderUtils.dipToPx(contextRequireContext5, 42.0f)) / 2;
            } else {
                Context contextRequireContext6 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
                int screenRealWidth3 = finderUtils.getScreenRealWidth(contextRequireContext6);
                Context contextRequireContext7 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "requireContext(...)");
                iMeasureText = (screenRealWidth3 - finderUtils.dipToPx(contextRequireContext7, 42.0f)) / 2;
                Context contextRequireContext8 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext8, "requireContext(...)");
                iDipToPx = finderUtils.dipToPx(contextRequireContext8, 14.0f);
                iDipToPx2 = iMeasureText + iDipToPx;
            }
        } else if (index == size - 1) {
            iMeasureText = (int) (((double) textView.getPaint().measureText(titleString)) * 1.2d);
            Context contextRequireContext9 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext9, "requireContext(...)");
            iDipToPx = finderUtils.dipToPx(contextRequireContext9, 42.0f);
            iDipToPx2 = iMeasureText + iDipToPx;
        }
        if (index == size - 1) {
            Context contextRequireContext10 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext10, "requireContext(...)");
            viewInflate.setPadding(0, 0, finderUtils.dipToPx(contextRequireContext10, 14.0f), 0);
        }
        layoutParams.width = iDipToPx2;
        viewInflate.setLayoutParams(layoutParams);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    private final ArrayList<String> getTabTitleList(List<? extends FacilityCategoryDTO> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        List<? extends FacilityCategoryDTO> list2 = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(Boolean.valueOf(arrayList.add(((FacilityCategoryDTO) it.next()).getName())));
        }
        this.tabTitleList = arrayList;
        return arrayList;
    }

    private final void initPageFromAcp() {
        String string;
        BestSellerConfig bestSellerConfig = getAcpUtils().getBestSellerConfig();
        if (bestSellerConfig == null) {
            return;
        }
        this.acpConfig = bestSellerConfig;
        FragmentHotPageBinding fragmentHotPageBinding = this.viewBinding;
        if (fragmentHotPageBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentHotPageBinding = null;
        }
        CollapsingToolbarLayout collapsingToolbarLayout = fragmentHotPageBinding.collapsingToolbar;
        BestSellerConfig bestSellerConfig2 = this.acpConfig;
        if (bestSellerConfig2 == null || (string = bestSellerConfig2.getBestSellerPageTitle()) == null) {
            string = getString(R.string.hot_page_best_seller_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        collapsingToolbarLayout.setTitle(string);
        BestSellerConfig bestSellerConfig3 = this.acpConfig;
        if (!TextUtils.isEmpty(bestSellerConfig3 != null ? bestSellerConfig3.getBestSellerFirstBackgroundColor() : null)) {
            BestSellerConfig bestSellerConfig4 = this.acpConfig;
            if (!TextUtils.isEmpty(bestSellerConfig4 != null ? bestSellerConfig4.getBestSellerSecondBackgroundColor() : null)) {
                BestSellerConfig bestSellerConfig5 = this.acpConfig;
                int color = Color.parseColor(bestSellerConfig5 != null ? bestSellerConfig5.getBestSellerFirstBackgroundColor() : null);
                BestSellerConfig bestSellerConfig6 = this.acpConfig;
                int[] iArr = {color, Color.parseColor(bestSellerConfig6 != null ? bestSellerConfig6.getBestSellerSecondBackgroundColor() : null)};
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setGradientType(0);
                gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                gradientDrawable.setColors(iArr);
                fragmentHotPageBinding.parentHotContainer.setBackground(gradientDrawable);
            }
        }
        BestSellerConfig bestSellerConfig7 = this.acpConfig;
        if (TextUtils.isEmpty(bestSellerConfig7 != null ? bestSellerConfig7.getBestSellerTopBannerUrlForAndroid() : null)) {
            return;
        }
        AppCompatImageView collapsingImageView = fragmentHotPageBinding.collapsingImageView;
        Intrinsics.checkNotNullExpressionValue(collapsingImageView, "collapsingImageView");
        BestSellerConfig bestSellerConfig8 = this.acpConfig;
        GlideUtilKt.loadUriWithDisneyStyle$default(collapsingImageView, bestSellerConfig8 != null ? bestSellerConfig8.getBestSellerTopBannerUrlForAndroid() : null, null, 2, null);
    }

    private final void initTabLayout() {
        List<FacilityCategoryDTO> listFindAllHomePageFacilityCategories = getFacilityUIManager().findAllHomePageFacilityCategories();
        if (listFindAllHomePageFacilityCategories.isEmpty()) {
            return;
        }
        final FragmentHotPageBinding fragmentHotPageBinding = this.viewBinding;
        HotPageViewPagerAdapter hotPageViewPagerAdapter = null;
        if (fragmentHotPageBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentHotPageBinding = null;
        }
        if (listFindAllHomePageFacilityCategories.size() == 1) {
            TabLayout tabLayout = fragmentHotPageBinding.hotPageTabLayout;
            tabLayout.setTabMode(1);
            tabLayout.setTabGravity(0);
            LinearLayoutCompat.LayoutParams layoutParams = new LinearLayoutCompat.LayoutParams(-1, -2);
            FinderUtils finderUtils = FinderUtils.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            int screenRealWidth = finderUtils.getScreenRealWidth(contextRequireContext);
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            ((LinearLayout.LayoutParams) layoutParams).width = screenRealWidth + finderUtils.dipToPx(contextRequireContext2, 96.0f);
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            layoutParams.setMargins(-finderUtils.dipToPx(contextRequireContext3, 48.0f), 0, 0, 0);
            tabLayout.setLayoutParams(layoutParams);
        }
        Intrinsics.checkNotNull(listFindAllHomePageFacilityCategories);
        int i = 0;
        for (Object obj : getTabTitleList(listFindAllHomePageFacilityCategories)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TabLayout tabLayout2 = fragmentHotPageBinding.hotPageTabLayout;
            tabLayout2.addTab(tabLayout2.newTab().setCustomView(getTabLayoutCustomItem(listFindAllHomePageFacilityCategories.size(), i, (String) obj)));
            i = i2;
        }
        fragmentHotPageBinding.hotPageTabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.disney.wdpro.facilityui.fragments.hotPage.HotPageFragment$initTabLayout$1$3
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            @SensorsDataInstrumented
            public void onTabSelected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                fragmentHotPageBinding.hotPageViewPager2.setCurrentItem(tab.getPosition(), false);
                this.tabSelected(tab);
                SensorsDataAutoTrackHelper.trackTabLayoutSelected(this, tab);
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                this.tabUnselected(tab);
            }
        });
        HotPageViewPagerAdapter hotPageViewPagerAdapter2 = new HotPageViewPagerAdapter(this);
        this.viewPagerAdapter = hotPageViewPagerAdapter2;
        hotPageViewPagerAdapter2.setModels(listFindAllHomePageFacilityCategories);
        ViewPager2 viewPager2 = fragmentHotPageBinding.hotPageViewPager2;
        HotPageViewPagerAdapter hotPageViewPagerAdapter3 = this.viewPagerAdapter;
        if (hotPageViewPagerAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPagerAdapter");
        } else {
            hotPageViewPagerAdapter = hotPageViewPagerAdapter3;
        }
        viewPager2.setAdapter(hotPageViewPagerAdapter);
        fragmentHotPageBinding.hotPageViewPager2.setUserInputEnabled(false);
        ViewPager2.OnPageChangeCallback onPageChangeCallback = new ViewPager2.OnPageChangeCallback() { // from class: com.disney.wdpro.facilityui.fragments.hotPage.HotPageFragment$initTabLayout$1$4
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                if (position < this.this$0.tabTitleList.size()) {
                    HashMap map = new HashMap();
                    map.put("screen_type", FinderAnalyticsConstants.FINDER_BEST_SELLER_SCREEN_TYPE);
                    map.put("page_name", FinderAnalyticsConstants.FINDER_BEST_SELLER_PAGE_NAME);
                    map.put(FinderAnalyticsConstants.FINDER_BEST_SELLER_KEY_CATEGORY, this.this$0.tabTitleList.get(position));
                    ((BaseFragment) this.this$0).analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_BEST_SELLER_EVENT_CLICK, map);
                }
                this.this$0.tabSelected(fragmentHotPageBinding.hotPageTabLayout.getTabAt(position));
                TabLayout tabLayout3 = fragmentHotPageBinding.hotPageTabLayout;
                tabLayout3.selectTab(tabLayout3.getTabAt(position));
            }
        };
        this.viewPagerCallBack = onPageChangeCallback;
        fragmentHotPageBinding.hotPageViewPager2.registerOnPageChangeCallback(onPageChangeCallback);
        fragmentHotPageBinding.hotPageViewPager2.setCurrentItem(0, false);
        TabLayout tabLayout3 = fragmentHotPageBinding.hotPageTabLayout;
        tabLayout3.selectTab(tabLayout3.getTabAt(0));
    }

    private final void initToolbarLayout() {
        final FragmentHotPageBinding fragmentHotPageBinding = this.viewBinding;
        if (fragmentHotPageBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentHotPageBinding = null;
        }
        fragmentHotPageBinding.appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: com.disney.wdpro.facilityui.fragments.hotPage.HotPageFragment$$ExternalSyntheticLambda0
            @Override // com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                HotPageFragment.initToolbarLayout$lambda$3$lambda$1(fragmentHotPageBinding, appBarLayout, i);
            }
        });
        fragmentHotPageBinding.collapsingToolbar.setExpandedTitleTextAppearance(com.disney.wdpro.support.R.style.TextAppearance_MuLan_Headline3);
        fragmentHotPageBinding.collapsingToolbar.setCollapsedTitleTextAppearance(com.disney.wdpro.support.R.style.TextAppearance_MuLan_Headline3);
        fragmentHotPageBinding.collapsingToolbar.setExpandedTitleColor(0);
        fragmentHotPageBinding.collapsingToolbar.setCollapsedTitleTextColor(-1);
        fragmentHotPageBinding.toolbarBackView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.hotPage.HotPageFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HotPageFragment.initToolbarLayout$lambda$3$lambda$2(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initToolbarLayout$lambda$3$lambda$1(FragmentHotPageBinding fragmentHotPageBinding, AppBarLayout appBarLayout, int i) {
        float fAbs = Math.abs(i) / appBarLayout.getTotalScrollRange();
        float f = 1 - fAbs;
        fragmentHotPageBinding.collapsingImageView.setAlpha(f);
        fragmentHotPageBinding.toolbarBackView.setAlpha(f);
        fragmentHotPageBinding.toolbarDiver.setAlpha(fAbs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initToolbarLayout$lambda$3$lambda$2(HotPageFragment hotPageFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        hotPageFragment.requireActivity().finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initUIComponents() {
        initPageFromAcp();
        initToolbarLayout();
        initTabLayout();
    }

    private final boolean isNeedChangeColor() {
        BestSellerConfig bestSellerConfig;
        ColorStateList tabBackgroundColor;
        String normal;
        BestSellerConfig bestSellerConfig2;
        ColorStateList tabBackgroundColor2;
        String selected;
        BestSellerConfig bestSellerConfig3 = this.acpConfig;
        return ((bestSellerConfig3 != null ? bestSellerConfig3.getTabBackgroundColor() : null) == null || (bestSellerConfig = this.acpConfig) == null || (tabBackgroundColor = bestSellerConfig.getTabBackgroundColor()) == null || (normal = tabBackgroundColor.getNormal()) == null || normal.length() <= 0 || (bestSellerConfig2 = this.acpConfig) == null || (tabBackgroundColor2 = bestSellerConfig2.getTabBackgroundColor()) == null || (selected = tabBackgroundColor2.getSelected()) == null || selected.length() <= 0) ? false : true;
    }

    private final int tryParseColor(String colorString, int defaultColor) {
        if (colorString != null && colorString.length() != 0) {
            try {
                return Color.parseColor(colorString);
            } catch (Exception unused) {
            }
        }
        return defaultColor;
    }

    static /* synthetic */ int tryParseColor$default(HotPageFragment hotPageFragment, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return hotPageFragment.tryParseColor(str, i);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final FacilityUIManager getFacilityUIManager() {
        FacilityUIManager facilityUIManager = this.facilityUIManager;
        if (facilityUIManager != null) {
            return facilityUIManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityUIManager");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((FacilityUIComponentProvider) applicationContext).getFacilityUiComponent().inject(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentHotPageBinding fragmentHotPageBindingInflate = FragmentHotPageBinding.inflate(inflater);
        this.viewBinding = fragmentHotPageBindingInflate;
        if (fragmentHotPageBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentHotPageBindingInflate = null;
        }
        CoordinatorLayout root = fragmentHotPageBindingInflate.getRoot();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.analyticsHelper.trackEvent("page_view", Maps.immutableEntry("screen_type", FinderAnalyticsConstants.FINDER_BEST_SELLER_SCREEN_TYPE), Maps.immutableEntry("page_name", FinderAnalyticsConstants.FINDER_BEST_SELLER_PAGE_NAME));
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initUIComponents();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setFacilityUIManager(FacilityUIManager facilityUIManager) {
        Intrinsics.checkNotNullParameter(facilityUIManager, "<set-?>");
        this.facilityUIManager = facilityUIManager;
    }

    public final void tabSelected(TabLayout.Tab tab) {
        View customView;
        ImageView imageView;
        ColorStateList tabBackgroundColor;
        View customView2;
        TextView textView;
        ColorStateList tabTextColor;
        String selected = null;
        if (tab != null && (customView2 = tab.getCustomView()) != null && (textView = (TextView) customView2.findViewById(R.id.hotPageTabItemTitle)) != null) {
            textView.setTextAppearance(com.disney.wdpro.support.R.style.TextAppearance_MuLan_Headline4);
            BestSellerConfig bestSellerConfig = this.acpConfig;
            textView.setTextColor(tryParseColor((bestSellerConfig == null || (tabTextColor = bestSellerConfig.getTabTextColor()) == null) ? null : tabTextColor.getSelected(), textView.getResources().getColor(com.disney.wdpro.support.R.color.white)));
            if (isNeedChangeColor()) {
                textView.setBackground(getDrawableFromAcp(textView, true));
            } else {
                textView.setBackgroundResource(R.drawable.shape_gradient_blue_corner_bg);
            }
        }
        if (tab == null || (customView = tab.getCustomView()) == null || (imageView = (ImageView) customView.findViewById(R.id.hotPageTabItemImage)) == null) {
            return;
        }
        imageView.setVisibility(0);
        if (isNeedChangeColor()) {
            BestSellerConfig bestSellerConfig2 = this.acpConfig;
            if (bestSellerConfig2 != null && (tabBackgroundColor = bestSellerConfig2.getTabBackgroundColor()) != null) {
                selected = tabBackgroundColor.getSelected();
            }
            imageView.setColorFilter(getTabItemImageColorFilter(selected));
        }
    }

    public final void tabUnselected(TabLayout.Tab tab) {
        View customView;
        ImageView imageView;
        View customView2;
        TextView textView;
        ColorStateList tabTextColor;
        if (tab != null && (customView2 = tab.getCustomView()) != null && (textView = (TextView) customView2.findViewById(R.id.hotPageTabItemTitle)) != null) {
            textView.setTextAppearance(com.disney.wdpro.support.R.style.TextAppearance_MuLan_Body_Small_Light);
            BestSellerConfig bestSellerConfig = this.acpConfig;
            textView.setTextColor(tryParseColor((bestSellerConfig == null || (tabTextColor = bestSellerConfig.getTabTextColor()) == null) ? null : tabTextColor.getNormal(), textView.getResources().getColor(com.disney.wdpro.support.R.color.white)));
            if (isNeedChangeColor()) {
                textView.setBackground(getDrawableFromAcp(textView, false));
            } else {
                textView.setBackgroundResource(R.drawable.shape_gradient_grey_corner_bg);
            }
        }
        if (tab == null || (customView = tab.getCustomView()) == null || (imageView = (ImageView) customView.findViewById(R.id.hotPageTabItemImage)) == null) {
            return;
        }
        imageView.setVisibility(4);
    }
}

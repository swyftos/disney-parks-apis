package com.disney.wdpro.smed_ui.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.smed_ui.adapter.FragmentManagerPagerAdapter;
import com.disney.wdpro.smed_ui.create_party.common.HarmonyNavigationEntriesProvider;
import com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsValue;
import com.disney.wdpro.smed_ui.service.manager.HarmonyManager;
import com.disney.wdpro.smed_ui.service.model.CurrentHistoryData;
import com.disney.wdpro.smed_ui.service.model.CurrentPrize;
import com.disney.wdpro.smed_ui.service.model.HarmonyImportantInformationData;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawHistoryData;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawMagicPrizeDetail;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawPrizeBean;
import com.disney.wdpro.smed_ui.service.model.PartyGuest;
import com.disney.wdpro.smed_ui.service.model.PartyMemberBean;
import com.disney.wdpro.smed_ui.service.model.PrizeAndPartyData;
import com.disney.wdpro.smed_ui.service.model.SmedQrcodeConfig;
import com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawCurrentFragment;
import com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawPastFragment;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.smed_ui.utils.OnActionClickListener;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.anim.SlideInOutFromRightAnimation;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.DisneyProgressDialog;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.google.android.material.tabs.TabLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000e\u0018\u0000 }2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001}B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010HH\u0014J\u0010\u0010I\u001a\u00020F2\u0006\u0010J\u001a\u000207H\u0016J\b\u0010K\u001a\u00020FH\u0014J\b\u0010L\u001a\u00020FH\u0002J\b\u0010M\u001a\u00020FH\u0002J\b\u0010N\u001a\u00020FH\u0002J\b\u0010O\u001a\u00020FH\u0016J\b\u0010P\u001a\u00020FH\u0016J\b\u0010Q\u001a\u00020FH\u0002J\u0010\u0010R\u001a\u00020F2\u0006\u0010S\u001a\u00020:H\u0007J\u0010\u0010T\u001a\u00020F2\u0006\u0010S\u001a\u00020:H\u0002J\b\u0010U\u001a\u00020FH\u0016J\u0010\u0010V\u001a\u00020F2\u0006\u0010S\u001a\u00020:H\u0002J*\u0010W\u001a\u00020F2\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010Y2\u0006\u0010[\u001a\u00020\\2\b\u0010]\u001a\u0004\u0018\u00010^H\u0002J\u0014\u0010_\u001a\u00020F*\u00020/2\u0006\u0010`\u001a\u00020aH\u0002J*\u0010b\u001a\u00020F2\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010Y2\u0006\u0010[\u001a\u00020\\2\b\u0010]\u001a\u0004\u0018\u00010^H\u0002J\u0014\u0010c\u001a\u00020F*\u00020/2\u0006\u0010d\u001a\u00020eH\u0002J\b\u0010f\u001a\u00020FH\u0002J\u0018\u0010g\u001a\u00020F2\u0006\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u000207H\u0002J\u0010\u0010k\u001a\u00020F2\u0006\u0010l\u001a\u00020\\H\u0016J \u0010m\u001a\u00020F2\u0006\u0010n\u001a\u00020\\2\u0006\u0010o\u001a\u00020p2\u0006\u0010q\u001a\u00020\\H\u0016J\u0010\u0010r\u001a\u00020F2\u0006\u0010n\u001a\u00020\\H\u0016J\b\u0010s\u001a\u00020FH\u0002J\u0010\u0010t\u001a\u00020F2\u0006\u0010n\u001a\u00020\\H\u0016J\u0010\u0010u\u001a\u00020F2\u0006\u0010v\u001a\u00020ZH\u0016J\u001c\u0010w\u001a\u00020F2\b\u0010x\u001a\u0004\u0018\u00010(2\b\u0010y\u001a\u0004\u0018\u00010(H\u0016J\b\u0010z\u001a\u00020FH\u0016J\b\u0010{\u001a\u00020FH\u0002J\b\u0010|\u001a\u00020FH\u0016R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010&\u001a\u0012\u0012\u0004\u0012\u00020(0'j\b\u0012\u0004\u0012\u00020(`)X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010*\u001a\u0012\u0012\u0004\u0012\u00020+0'j\b\u0012\u0004\u0012\u00020+`)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010.\u001a\u0012\u0012\u0004\u0012\u00020/0'j\b\u0012\u0004\u0012\u00020/`)X\u0082\u000e¢\u0006\u0002\n\u0000R.\u00100\u001a\"\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u000202\u0018\u000101j\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u000202\u0018\u0001`3X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020BX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082.¢\u0006\u0002\n\u0000¨\u0006~"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawHistoryActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "Lcom/disney/wdpro/smed_ui/utils/OnActionClickListener;", "Lcom/disney/wdpro/smed_ui/ui/fragment/LuckyDrawCurrentFragment$CurrentFragmentListener;", "Lcom/disney/wdpro/smed_ui/ui/fragment/LuckyDrawPastFragment$PastFragmentListener;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "<init>", "()V", "time", "Lcom/disney/wdpro/commons/Time;", "getTime", "()Lcom/disney/wdpro/commons/Time;", "setTime", "(Lcom/disney/wdpro/commons/Time;)V", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "getFacilityDAO", "()Lcom/disney/wdpro/facility/dao/FacilityDAO;", "setFacilityDAO", "(Lcom/disney/wdpro/facility/dao/FacilityDAO;)V", "harmonyManager", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;", "getHarmonyManager", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;", "setHarmonyManager", "(Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;)V", "harmonyAnalyticsHelper", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "getHarmonyAnalyticsHelper", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "setHarmonyAnalyticsHelper", "(Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;)V", "navigationEntriesProvider", "Lcom/disney/wdpro/smed_ui/create_party/common/HarmonyNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/smed_ui/create_party/common/HarmonyNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/smed_ui/create_party/common/HarmonyNavigationEntriesProvider;)V", "titles", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "fragments", "Landroidx/fragment/app/Fragment;", "pagerAdapter", "Lcom/disney/wdpro/smed_ui/adapter/FragmentManagerPagerAdapter;", "currentPrizes", "Lcom/disney/wdpro/smed_ui/service/model/CurrentPrize;", "magicPassImportantInformation", "Ljava/util/HashMap;", "Lcom/disney/wdpro/smed_ui/service/model/HarmonyImportantInformationData;", "Lkotlin/collections/HashMap;", "dialog", "Lcom/disney/wdpro/support/dialog/DisneyProgressDialog;", "needFresh", "", "isShareDialogShow", "dataEvent", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager$LuckyDrawCurrentEvent;", "selectCurrent", "luckDrawPastListener", "titleBackImageView", "Landroid/widget/ImageView;", "titleCenterTextView", "Landroid/widget/TextView;", "topTabLayout", "Lcom/google/android/material/tabs/TabLayout;", "fragmentViewPager", "Landroidx/viewpager/widget/ViewPager;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDialogShownState", "isShow", "onResume", "fetchCurrentData", "initTitle", "initLoadingDialog", "showDialog", "dismissDialog", "setOnClickListener", "onResponseCurrentEvent", "event", "showCurrentView", "showErrorBanner", "initData", "setGeneralPrizes", "currentOnlineList", "", "Lcom/disney/wdpro/smed_ui/service/model/PrizeAndPartyData;", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "", "qrcodeConfig", "Lcom/disney/wdpro/smed_ui/service/model/SmedQrcodeConfig;", "copyFromLuckyDrawPrizeBean", "bean", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawPrizeBean;", "setMagicalPrizes", "copyFromMagicPrizeDetail", "magicPrizeDetail", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawMagicPrizeDetail;", "showFragmentsByTabLayout", "changeTabStatus", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "selected", "onPageScrollStateChanged", "state", "onPageScrolled", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "positionOffset", "", "positionOffsetPixels", "onPageSelected", "showLuckyDrawHistoryFragments", "onRedeemClick", "navigateToPastDetailPage", "partyData", "navigateToWallPaperActivity", "downloadUrl", "recordDate", "navigateToSHDRPremiumLandingActivity", "showNetworkErrorBanner", "finish", "Companion", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LuckyDrawHistoryActivity extends BaseActivity implements OnActionClickListener, LuckyDrawCurrentFragment.CurrentFragmentListener, LuckyDrawPastFragment.PastFragmentListener, ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private HarmonyManager.LuckyDrawCurrentEvent dataEvent;
    private DisneyProgressDialog dialog;

    @Inject
    public FacilityDAO facilityDAO;
    private ViewPager fragmentViewPager;

    @Inject
    public HarmonyAnalyticsHelper harmonyAnalyticsHelper;

    @Inject
    public HarmonyManager harmonyManager;
    private boolean isShareDialogShow;
    private LuckyDrawPastFragment.PastFragmentListener luckDrawPastListener;
    private HashMap<String, HarmonyImportantInformationData> magicPassImportantInformation;

    @Inject
    public HarmonyNavigationEntriesProvider navigationEntriesProvider;
    private FragmentManagerPagerAdapter pagerAdapter;

    @Inject
    public Time time;
    private ImageView titleBackImageView;
    private TextView titleCenterTextView;
    private TabLayout topTabLayout;
    private final ArrayList<String> titles = new ArrayList<>();
    private final ArrayList<Fragment> fragments = new ArrayList<>();
    private ArrayList<CurrentPrize> currentPrizes = new ArrayList<>();
    private boolean needFresh = true;
    private boolean selectCurrent = true;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawHistoryActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) LuckyDrawHistoryActivity.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeTabStatus(TabLayout.Tab tab, boolean selected) {
        View customView = tab.getCustomView();
        TextView textView = customView != null ? (TextView) customView.findViewById(R.id.tab_bar_text_view) : null;
        View customView2 = tab.getCustomView();
        ImageView imageView = customView2 != null ? (ImageView) customView2.findViewById(R.id.tab_bar_indicator) : null;
        if (selected) {
            if (textView != null) {
                textView.setTextAppearance(com.disney.wdpro.support.R.style.TextAppearance_MuLan_Headline3);
            }
            if (imageView != null) {
                imageView.setBackgroundResource(R.drawable.shdr_mulan_tab_layout_indicator_bg);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setTextAppearance(com.disney.wdpro.support.R.style.TextAppearance_MuLan_Body);
        }
        if (imageView != null) {
            imageView.setBackgroundResource(R.color.fp_color_button_gray_tab_indicator);
        }
    }

    private final void copyFromLuckyDrawPrizeBean(CurrentPrize currentPrize, LuckyDrawPrizeBean luckyDrawPrizeBean) {
        String vid = luckyDrawPrizeBean.getVid();
        if (vid == null) {
            vid = "";
        }
        currentPrize.setVid(vid);
        String prizeCategory = luckyDrawPrizeBean.getPrizeCategory();
        if (prizeCategory == null) {
            prizeCategory = "";
        }
        currentPrize.setPrizeCategory(prizeCategory);
        String prizeType = luckyDrawPrizeBean.getPrizeType();
        if (prizeType == null) {
            prizeType = "";
        }
        currentPrize.setPrizeType(prizeType);
        String downloadUrl = luckyDrawPrizeBean.getDownloadUrl();
        if (downloadUrl == null) {
            downloadUrl = "";
        }
        currentPrize.setDownloadUrl(downloadUrl);
        String name = luckyDrawPrizeBean.getName();
        if (name == null) {
            name = "";
        }
        currentPrize.setName(name);
        String iconUrl = luckyDrawPrizeBean.getIconUrl();
        if (iconUrl == null) {
            iconUrl = "";
        }
        currentPrize.setIcon(iconUrl);
        String largeImageUrl = luckyDrawPrizeBean.getLargeImageUrl();
        if (largeImageUrl == null) {
            largeImageUrl = "";
        }
        currentPrize.setLargeImage(largeImageUrl);
        String status = luckyDrawPrizeBean.getStatus();
        if (status == null) {
            status = "";
        }
        currentPrize.setStatus(status);
        String termTitle = luckyDrawPrizeBean.getTermTitle();
        if (termTitle == null) {
            termTitle = "";
        }
        currentPrize.setTermTitle(termTitle);
        String term = luckyDrawPrizeBean.getTerm();
        if (term == null) {
            term = "";
        }
        currentPrize.setTerm(term);
        String startTime = luckyDrawPrizeBean.getStartTime();
        if (startTime == null) {
            startTime = "";
        }
        currentPrize.setStartTime(startTime);
        String endTime = luckyDrawPrizeBean.getEndTime();
        if (endTime == null) {
            endTime = "";
        }
        currentPrize.setEndTime(endTime);
        String ticketName = luckyDrawPrizeBean.getTicketName();
        if (ticketName == null) {
            ticketName = "";
        }
        currentPrize.setTicketName(ticketName);
        String recordDate = luckyDrawPrizeBean.getRecordDate();
        if (recordDate == null) {
            recordDate = "";
        }
        currentPrize.setRecordDate(recordDate);
        String sku = luckyDrawPrizeBean.getSku();
        currentPrize.setSku(sku != null ? sku : "");
    }

    private final void copyFromMagicPrizeDetail(CurrentPrize currentPrize, LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail) {
        String entitlementType = luckyDrawMagicPrizeDetail.getEntitlementType();
        if (entitlementType == null) {
            entitlementType = "";
        }
        currentPrize.setEntitlementType(entitlementType);
        String reason = luckyDrawMagicPrizeDetail.getReason();
        if (reason == null) {
            reason = "";
        }
        currentPrize.setReason(reason);
        currentPrize.setUsesAllowed(luckyDrawMagicPrizeDetail.getUsesAllowed());
        String startDateTime = luckyDrawMagicPrizeDetail.getStartDateTime();
        if (startDateTime == null) {
            startDateTime = "";
        }
        currentPrize.setStartDateTime(startDateTime);
        String endDateTime = luckyDrawMagicPrizeDetail.getEndDateTime();
        if (endDateTime == null) {
            endDateTime = "";
        }
        currentPrize.setEndDateTime(endDateTime);
        String ticketName = luckyDrawMagicPrizeDetail.getTicketName();
        currentPrize.setTicketName(ticketName != null ? ticketName : "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchCurrentData() {
        showDialog();
        getHarmonyManager().getLuckyDrawCurrent(this.authenticationManager.getUserSwid());
    }

    private final void initData(HarmonyManager.LuckyDrawCurrentEvent event) {
        CurrentHistoryData current;
        List<PrizeAndPartyData> onlinePrizeList;
        CurrentHistoryData current2;
        LuckyDrawHistoryData data = event.getPayload().getData();
        if (data != null && (current = data.getCurrent()) != null && (onlinePrizeList = current.getOnlinePrizeList()) != null && (!onlinePrizeList.isEmpty())) {
            LuckyDrawHistoryData data2 = event.getPayload().getData();
            SmedQrcodeConfig qrcodeConfig = data2 != null ? data2.getQrcodeConfig() : null;
            if (!this.currentPrizes.isEmpty()) {
                this.currentPrizes.clear();
            }
            LuckyDrawHistoryData data3 = event.getPayload().getData();
            List<PrizeAndPartyData> onlinePrizeList2 = (data3 == null || (current2 = data3.getCurrent()) == null) ? null : current2.getOnlinePrizeList();
            if (onlinePrizeList2 != null) {
                int i = 0;
                for (Object obj : onlinePrizeList2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_HISTORY_GENERAL, ((PrizeAndPartyData) obj).getPrizeCode(), true)) {
                        setGeneralPrizes(onlinePrizeList2, i, qrcodeConfig);
                    } else {
                        setMagicalPrizes(onlinePrizeList2, i, qrcodeConfig);
                        LuckyDrawHistoryData data4 = event.getPayload().getData();
                        this.magicPassImportantInformation = data4 != null ? data4.getMagicPassImportantInformation() : null;
                    }
                    i = i2;
                }
            }
        }
        Fragment fragment = this.fragments.get(0);
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawCurrentFragment");
        ((LuckyDrawCurrentFragment) fragment).setData(this.currentPrizes);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initLoadingDialog() {
        DisneyProgressDialog disneyProgressDialog = new DisneyProgressDialog(this, com.disney.wdpro.support.R.style.StyledDialog);
        this.dialog = disneyProgressDialog;
        disneyProgressDialog.setCancelable(true);
        DisneyProgressDialog disneyProgressDialog2 = this.dialog;
        DisneyProgressDialog disneyProgressDialog3 = null;
        if (disneyProgressDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            disneyProgressDialog2 = null;
        }
        disneyProgressDialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawHistoryActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f$0.finish();
            }
        });
        DisneyProgressDialog disneyProgressDialog4 = this.dialog;
        if (disneyProgressDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            disneyProgressDialog3 = disneyProgressDialog4;
        }
        disneyProgressDialog3.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawHistoryActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                LuckyDrawHistoryActivity.initLoadingDialog$lambda$2(this.f$0, dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initLoadingDialog$lambda$2(final LuckyDrawHistoryActivity luckyDrawHistoryActivity, DialogInterface dialogInterface) {
        TextView textView = luckyDrawHistoryActivity.titleCenterTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleCenterTextView");
            textView = null;
        }
        textView.postDelayed(new Runnable() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawHistoryActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                LuckyDrawHistoryActivity.initLoadingDialog$lambda$2$lambda$1(this.f$0);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initLoadingDialog$lambda$2$lambda$1(LuckyDrawHistoryActivity luckyDrawHistoryActivity) {
        if (luckyDrawHistoryActivity.dataEvent == null || luckyDrawHistoryActivity.fragments.isEmpty() || !(luckyDrawHistoryActivity.fragments.get(0) instanceof LuckyDrawCurrentFragment)) {
            return;
        }
        HarmonyManager.LuckyDrawCurrentEvent luckyDrawCurrentEvent = luckyDrawHistoryActivity.dataEvent;
        if (luckyDrawCurrentEvent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataEvent");
            luckyDrawCurrentEvent = null;
        }
        luckyDrawHistoryActivity.showCurrentView(luckyDrawCurrentEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initTitle() {
        TextView textView = this.titleCenterTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleCenterTextView");
            textView = null;
        }
        textView.setText(getString(R.string.harmony_history_title));
        this.titles.add(getString(R.string.harmony_history_tab_current));
        this.titles.add(getString(R.string.harmony_history_tab_past));
    }

    private final void setGeneralPrizes(List<PrizeAndPartyData> currentOnlineList, int index, SmedQrcodeConfig qrcodeConfig) {
        PrizeAndPartyData prizeAndPartyData;
        List<LuckyDrawPrizeBean> prizeResults;
        String name;
        if (currentOnlineList == null || (prizeAndPartyData = (PrizeAndPartyData) CollectionsKt.getOrNull(currentOnlineList, index)) == null || (prizeResults = prizeAndPartyData.getPrizeResults()) == null) {
            return;
        }
        int i = 0;
        for (Object obj : prizeResults) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LuckyDrawPrizeBean luckyDrawPrizeBean = (LuckyDrawPrizeBean) obj;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<PartyMemberBean> partyMembers = prizeAndPartyData.getPartyMembers();
            PartyMemberBean partyMemberBean = null;
            Object obj2 = null;
            if (partyMembers != null) {
                for (Object obj3 : partyMembers) {
                    if (Intrinsics.areEqual(((PartyMemberBean) obj3).getId(), luckyDrawPrizeBean.getVid())) {
                        obj2 = obj3;
                        break;
                    }
                }
                partyMemberBean = (PartyMemberBean) obj2;
            }
            if (partyMemberBean == null || (name = partyMemberBean.getName()) == null) {
                name = "";
            }
            luckyDrawPrizeBean.setTicketName(name);
            CurrentPrize currentPrize = new CurrentPrize(arrayList, arrayList2);
            copyFromLuckyDrawPrizeBean(currentPrize, luckyDrawPrizeBean);
            String prizeCode = prizeAndPartyData.getPrizeCode();
            currentPrize.setPrizeCode(prizeCode != null ? prizeCode : "");
            List<PartyMemberBean> partyMembers2 = prizeAndPartyData.getPartyMembers();
            currentPrize.setPartySize(partyMembers2 != null ? partyMembers2.size() : 0);
            currentPrize.setTitle(index == 0 && i == 0);
            currentPrize.setQrcodeConfig(qrcodeConfig);
            this.currentPrizes.add(currentPrize);
            i = i2;
        }
    }

    private final void setMagicalPrizes(List<PrizeAndPartyData> currentOnlineList, int index, SmedQrcodeConfig qrcodeConfig) {
        PrizeAndPartyData prizeAndPartyData;
        List<LuckyDrawPrizeBean> prizeResults;
        LuckyDrawPrizeBean luckyDrawPrizeBean;
        String name;
        if (currentOnlineList == null || (prizeAndPartyData = (PrizeAndPartyData) CollectionsKt.getOrNull(currentOnlineList, index)) == null || (prizeResults = prizeAndPartyData.getPrizeResults()) == null || (luckyDrawPrizeBean = (LuckyDrawPrizeBean) CollectionsKt.firstOrNull((List) prizeResults)) == null) {
            return;
        }
        int i = 0;
        for (Object obj : luckyDrawPrizeBean.getLuckyDrawMagicPrizeDetails()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LuckyDrawMagicPrizeDetail luckyDrawMagicPrizeDetail = (LuckyDrawMagicPrizeDetail) obj;
            PartyGuest partyGuest = (PartyGuest) CollectionsKt.firstOrNull((List) luckyDrawMagicPrizeDetail.getPartyGuests());
            if (partyGuest != null) {
                List<PartyMemberBean> partyMembers = prizeAndPartyData.getPartyMembers();
                PartyMemberBean partyMemberBean = null;
                Object obj2 = null;
                if (partyMembers != null) {
                    for (Object obj3 : partyMembers) {
                        if (Intrinsics.areEqual(((PartyMemberBean) obj3).getId(), partyGuest.getGuestId())) {
                            obj2 = obj3;
                            break;
                        }
                    }
                    partyMemberBean = (PartyMemberBean) obj2;
                }
                if (partyMemberBean == null || (name = partyMemberBean.getName()) == null) {
                    name = "";
                }
                luckyDrawMagicPrizeDetail.setTicketName(name);
            }
            CurrentPrize currentPrize = new CurrentPrize(luckyDrawMagicPrizeDetail.getPartyGuests(), luckyDrawMagicPrizeDetail.getExperiences());
            copyFromMagicPrizeDetail(currentPrize, luckyDrawMagicPrizeDetail);
            String prizeCategory = luckyDrawPrizeBean.getPrizeCategory();
            if (prizeCategory == null) {
                prizeCategory = "";
            }
            currentPrize.setPrizeCategory(prizeCategory);
            String prizeCode = prizeAndPartyData.getPrizeCode();
            currentPrize.setPrizeCode(prizeCode != null ? prizeCode : "");
            currentPrize.setPartyMemberList(prizeAndPartyData.getPartyMembers());
            currentPrize.setQrcodeConfig(qrcodeConfig);
            currentPrize.setTitle(index == 0 && i == 0);
            this.currentPrizes.add(currentPrize);
            i = i2;
        }
    }

    private final void setOnClickListener() {
        ImageView imageView = this.titleBackImageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBackImageView");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawHistoryActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LuckyDrawHistoryActivity.setOnClickListener$lambda$3(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setOnClickListener$lambda$3(LuckyDrawHistoryActivity luckyDrawHistoryActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        luckyDrawHistoryActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void showCurrentView(HarmonyManager.LuckyDrawCurrentEvent event) {
        if (!event.isSuccess() || event.getPayload() == null) {
            showErrorBanner();
        } else {
            initData(event);
        }
    }

    private final void showFragmentsByTabLayout() {
        ArrayList<Fragment> arrayList = this.fragments;
        ArrayList<String> arrayList2 = this.titles;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        this.pagerAdapter = new FragmentManagerPagerAdapter(arrayList, arrayList2, supportFragmentManager);
        ViewPager viewPager = this.fragmentViewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentViewPager");
            viewPager = null;
        }
        viewPager.setAdapter(this.pagerAdapter);
        ViewPager viewPager2 = this.fragmentViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentViewPager");
            viewPager2 = null;
        }
        viewPager2.setOnPageChangeListener(this);
        TabLayout tabLayout = this.topTabLayout;
        if (tabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topTabLayout");
            tabLayout = null;
        }
        ViewPager viewPager3 = this.fragmentViewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentViewPager");
            viewPager3 = null;
        }
        tabLayout.setupWithViewPager(viewPager3, false);
        TabLayout tabLayout2 = this.topTabLayout;
        if (tabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topTabLayout");
            tabLayout2 = null;
        }
        tabLayout2.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawHistoryActivity.showFragmentsByTabLayout.1
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                ViewPager viewPager4 = LuckyDrawHistoryActivity.this.fragmentViewPager;
                if (viewPager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fragmentViewPager");
                    viewPager4 = null;
                }
                viewPager4.setCurrentItem(tab.getPosition());
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            @SensorsDataInstrumented
            public void onTabSelected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                ViewPager viewPager4 = LuckyDrawHistoryActivity.this.fragmentViewPager;
                if (viewPager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fragmentViewPager");
                    viewPager4 = null;
                }
                viewPager4.setCurrentItem(tab.getPosition());
                LuckyDrawHistoryActivity.this.needFresh = tab.getPosition() == 0;
                LuckyDrawHistoryActivity.this.selectCurrent = tab.getPosition() == 0;
                LuckyDrawHistoryActivity.this.changeTabStatus(tab, true);
                SensorsDataAutoTrackHelper.trackTabLayoutSelected(this, tab);
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                LuckyDrawHistoryActivity.this.changeTabStatus(tab, false);
            }
        });
        int size = this.titles.size();
        for (int i = 0; i < size; i++) {
            TabLayout tabLayout3 = this.topTabLayout;
            if (tabLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topTabLayout");
                tabLayout3 = null;
            }
            TabLayout.Tab tabAt = tabLayout3.getTabAt(i);
            Intrinsics.checkNotNull(tabAt);
            tabAt.setCustomView(R.layout.tab_layout_lucky_draw_history);
            View customView = tabAt.getCustomView();
            Intrinsics.checkNotNull(customView);
            ((TextView) customView.findViewById(R.id.tab_bar_text_view)).setText(this.titles.get(tabAt.getPosition()));
            if (i == 0) {
                changeTabStatus(tabAt, true);
            } else {
                changeTabStatus(tabAt, false);
            }
        }
    }

    private final void showLuckyDrawHistoryFragments() {
        this.fragments.clear();
        int size = this.titles.size();
        for (int i = 0; i < size; i++) {
            if (i == 0) {
                this.fragments.add(new LuckyDrawCurrentFragment());
            } else {
                this.fragments.add(new LuckyDrawPastFragment());
            }
        }
        showFragmentsByTabLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showNetworkErrorBanner() {
        MulanBanner.from(getString(com.disney.wdpro.commons.R.string.common_no_internet_connection), this).setBannerType(MulanBanner.BannerType.ERROR).cancelable().show();
    }

    @Override // com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawPastFragment.PastFragmentListener
    public void dismissDialog() {
        DisneyProgressDialog disneyProgressDialog = this.dialog;
        DisneyProgressDialog disneyProgressDialog2 = null;
        if (disneyProgressDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            disneyProgressDialog = null;
        }
        if (disneyProgressDialog.isShowing()) {
            DisneyProgressDialog disneyProgressDialog3 = this.dialog;
            if (disneyProgressDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
            } else {
                disneyProgressDialog2 = disneyProgressDialog3;
            }
            disneyProgressDialog2.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(com.disney.wdpro.support.R.anim.do_nothing, com.disney.wdpro.support.R.anim.slide_out_to_right);
    }

    public final FacilityDAO getFacilityDAO() {
        FacilityDAO facilityDAO = this.facilityDAO;
        if (facilityDAO != null) {
            return facilityDAO;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityDAO");
        return null;
    }

    public final HarmonyAnalyticsHelper getHarmonyAnalyticsHelper() {
        HarmonyAnalyticsHelper harmonyAnalyticsHelper = this.harmonyAnalyticsHelper;
        if (harmonyAnalyticsHelper != null) {
            return harmonyAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("harmonyAnalyticsHelper");
        return null;
    }

    public final HarmonyManager getHarmonyManager() {
        HarmonyManager harmonyManager = this.harmonyManager;
        if (harmonyManager != null) {
            return harmonyManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("harmonyManager");
        return null;
    }

    public final HarmonyNavigationEntriesProvider getNavigationEntriesProvider() {
        HarmonyNavigationEntriesProvider harmonyNavigationEntriesProvider = this.navigationEntriesProvider;
        if (harmonyNavigationEntriesProvider != null) {
            return harmonyNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntriesProvider");
        return null;
    }

    public final Time getTime() {
        Time time = this.time;
        if (time != null) {
            return time;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawPastFragment.PastFragmentListener
    public void navigateToPastDetailPage(PrizeAndPartyData partyData) {
        Intrinsics.checkNotNullParameter(partyData, "partyData");
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(LuckyDrawPastDetailActivity.INSTANCE.createIntent(this, partyData)).withAnimations(new SlideInOutFromRightAnimation())).build());
    }

    @Override // com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawCurrentFragment.CurrentFragmentListener
    public void navigateToSHDRPremiumLandingActivity() {
        this.navigator.navigateTo((NavigationEntry) getNavigationEntriesProvider().getSmedToHybridPartyNavigationEntry());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawCurrentFragment.CurrentFragmentListener
    public void navigateToWallPaperActivity(String downloadUrl, String recordDate) {
        this.navigator.to(WallPaperActivity.INSTANCE.createIntent(this, downloadUrl, recordDate)).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lucky_draw_history);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider");
        ((HarmonyUIComponentProvider) application).getHarmonyUIComponent().inject(this);
        View viewFindViewById = findViewById(R.id.titleBackImageView);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        this.titleBackImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(com.disney.wdpro.support.R.id.titleCenterTextView);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.titleCenterTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.topTabLayout);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type com.google.android.material.tabs.TabLayout");
        this.topTabLayout = (TabLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.fragmentViewPager);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager");
        this.fragmentViewPager = (ViewPager) viewFindViewById4;
        initTitle();
        showLuckyDrawHistoryFragments();
        initLoadingDialog();
        setOnClickListener();
        this.luckDrawPastListener = this;
    }

    @Override // com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawCurrentFragment.CurrentFragmentListener
    public void onDialogShownState(boolean isShow) {
        this.isShareDialogShow = isShow;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        if (position == 0) {
            getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_HISTORY, HarmonyAnalyticsValue.CTA_TODAY_DRAW_LIST);
        } else {
            getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_HISTORY, HarmonyAnalyticsValue.CTA_PAST_DRAW_LIST);
        }
    }

    @Override // com.disney.wdpro.smed_ui.utils.OnActionClickListener
    public void onRedeemClick(int position) {
        getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_HISTORY, HarmonyAnalyticsValue.CTA_TODAY_DRAW_DETAIL);
        CurrentPrize currentPrize = this.currentPrizes.get(position);
        Intrinsics.checkNotNullExpressionValue(currentPrize, "get(...)");
        CurrentPrize currentPrize2 = currentPrize;
        Facility facilityFuzzyFindWithId = getFacilityDAO().fuzzyFindWithId(currentPrize2.getExperiences().get(0).getFacility());
        if (facilityFuzzyFindWithId == null) {
            return;
        }
        List<PartyGuest> partyGuests = currentPrize2.getPartyGuests();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(partyGuests, 10));
        Iterator<T> it = partyGuests.iterator();
        while (it.hasNext()) {
            arrayList.add(((PartyGuest) it.next()).getEntitlementId());
        }
        this.navigator.navigateTo((NavigationEntry) getNavigationEntriesProvider().getSmedToMyPlanDetailNavigationEntry(facilityFuzzyFindWithId.getId(), arrayList));
    }

    @Subscribe
    public final void onResponseCurrentEvent(HarmonyManager.LuckyDrawCurrentEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismissDialog();
        this.dataEvent = event;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        getHarmonyAnalyticsHelper().trackPageView(HarmonyAnalyticsValue.PAGE_HISTORY);
        Utils utils = Utils.INSTANCE;
        if (utils.isNetworkConnected(this) && this.needFresh && !this.isShareDialogShow) {
            fetchCurrentData();
        } else {
            if (utils.isNetworkConnected(this)) {
                return;
            }
            showNetworkErrorBanner();
        }
    }

    public final void setFacilityDAO(FacilityDAO facilityDAO) {
        Intrinsics.checkNotNullParameter(facilityDAO, "<set-?>");
        this.facilityDAO = facilityDAO;
    }

    public final void setHarmonyAnalyticsHelper(HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(harmonyAnalyticsHelper, "<set-?>");
        this.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
    }

    public final void setHarmonyManager(HarmonyManager harmonyManager) {
        Intrinsics.checkNotNullParameter(harmonyManager, "<set-?>");
        this.harmonyManager = harmonyManager;
    }

    public final void setNavigationEntriesProvider(HarmonyNavigationEntriesProvider harmonyNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(harmonyNavigationEntriesProvider, "<set-?>");
        this.navigationEntriesProvider = harmonyNavigationEntriesProvider;
    }

    public final void setTime(Time time) {
        Intrinsics.checkNotNullParameter(time, "<set-?>");
        this.time = time;
    }

    @Override // com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawPastFragment.PastFragmentListener
    public void showDialog() {
        DisneyProgressDialog disneyProgressDialog = this.dialog;
        DisneyProgressDialog disneyProgressDialog2 = null;
        if (disneyProgressDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            disneyProgressDialog = null;
        }
        if (disneyProgressDialog.isShowing()) {
            return;
        }
        DisneyProgressDialog disneyProgressDialog3 = this.dialog;
        if (disneyProgressDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            disneyProgressDialog2 = disneyProgressDialog3;
        }
        disneyProgressDialog2.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawPastFragment.PastFragmentListener
    public void showErrorBanner() {
        Banner.from(getString(com.disney.wdpro.commons.R.string.common_no_internet_connection), this).setBannerType(Banner.BannerType.ERROR).cancelable().withRetry().addListener(new ErrorBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawHistoryActivity.showErrorBanner.1
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
            public void onErrorBannerDismiss(String tag) {
            }

            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
            public void onErrorBannerRetry(String tag) {
                if (LuckyDrawHistoryActivity.this.selectCurrent) {
                    LuckyDrawHistoryActivity.this.fetchCurrentData();
                } else if (LuckyDrawHistoryActivity.this.fragments.size() == 2 && (LuckyDrawHistoryActivity.this.fragments.get(1) instanceof LuckyDrawPastFragment)) {
                    Object obj = LuckyDrawHistoryActivity.this.fragments.get(1);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawPastFragment");
                    ((LuckyDrawPastFragment) obj).fetchHistoryData();
                }
            }
        }).show();
    }
}

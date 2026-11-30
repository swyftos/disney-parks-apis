package com.disney.wdpro.tangram_ui.tabGroup;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import com.disney.wdpro.tangram_ui.notification.MarqueeViewAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.JsonElement;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\b&\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002=>B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J.\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J6\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\nH\u0002J\u001a\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002J\u001a\u0010 \u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u0019H\u0002J\u0010\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020#H&J\u001a\u0010$\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J\u001a\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0)2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u001c\u0010*\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010+\u001a\u00020\nH\u0002J\u001c\u0010,\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010-\u001a\u0004\u0018\u00010'H\u0002J\u0010\u0010.\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u000100J\u0010\u00101\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u000100J)\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\f2\u0012\u00104\u001a\n\u0012\u0006\b\u0001\u0012\u00020%05\"\u00020%H\u0002¢\u0006\u0002\u00106J\u0012\u00107\u001a\u00020\f2\b\u00108\u001a\u0004\u0018\u00010\u0019H\u0002J\u001a\u00109\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J*\u0010:\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010<H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/disney/wdpro/tangram_ui/tabGroup/BaseTabGroupCellWrapper;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupCellWrapperView;", "<init>", "()V", "tabGroupViewPagerAdapter", "Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupViewPagerAdapter;", "viewPageCallBack", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "currentItem", "", "isCurrentShowCalendar", "", "initWrapperView", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "beforeUnBindView", "view", "getCardStyle", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "initTabGroup", "initTabCTA", "tabLayoutData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "notificationData", "calendarCustomData", "Lcom/disney/wdpro/tangram_ui/tabGroup/CalendarCustomerData;", "refreshAllLayout", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "initNotification", "initCalendar", "calendarData", "initParkHour", "Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupCalendarView;", "getTabLayoutCustomItem", "Landroid/view/View;", "titleString", "", "getTabTitleList", "Ljava/util/ArrayList;", "getTabBaseData", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "setDefaultSelectIndex", "defaultSelect", "tabSelected", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tabUnselected", "showLayout", "show", "views", "", "(Z[Landroid/view/View;)V", "isShowLayout", "data", "isShowCurrentCTALayout", "isShowCalendarLayout", "relatedItemId", "", "Companion", "TabGroupCellStyle", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseTabGroupCellWrapper extends BaseCompositeCellWrapper<TabGroupCellWrapperView> {
    private static final int MAX_TAB_SIZE = 3;
    private static final String TAG_GROUP_CALENDAR_KEY = "Today Calendar";
    private static final String TAG_GROUP_NOTIFICATION_KEY = "Notification";
    private static final String TAG_GROUP_TAB_KEY = "Linkage Tab";
    private int currentItem;
    private boolean isCurrentShowCalendar;
    private TabGroupViewPagerAdapter tabGroupViewPagerAdapter;
    private ViewPager2.OnPageChangeCallback viewPageCallBack;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/tangram_ui/tabGroup/BaseTabGroupCellWrapper$TabGroupCellStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "defaultMarginBottom", "", "getDefaultMarginBottom", "()D", "parseWith", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class TabGroupCellStyle extends Style {
        private final double defaultMarginBottom;

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginBottom() {
            return this.defaultMarginBottom;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public void parseWith(SimpleStyle simpleStyle) {
            super.parseWith(simpleStyle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseData getTabBaseData(BaseData tabLayoutData, int index) {
        List<BaseData> subItems;
        if (tabLayoutData == null || (subItems = tabLayoutData.getSubItems()) == null) {
            return null;
        }
        return (BaseData) CollectionsKt.getOrNull(subItems, index);
    }

    private final View getTabLayoutCustomItem(TabGroupCellWrapperView wrapperView, String titleString) {
        View viewInflate = LayoutInflater.from(wrapperView.getContext()).inflate(R.layout.view_tab_group_cta_custom_item, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        textView.setText(titleString);
        ((LottieAnimationView) viewFindViewById2).setAnimation(R.raw.lottie_tab_group_indicator);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.width = (int) (((double) textView.getPaint().measureText(titleString)) * 1.2d);
        viewInflate.setLayoutParams(layoutParams);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    private final ArrayList<String> getTabTitleList(BaseData tabLayoutData) {
        List<BaseData> subItems;
        ArrayList<String> arrayList = new ArrayList<>();
        if (tabLayoutData != null && (subItems = tabLayoutData.getSubItems()) != null) {
            List<BaseData> list = subItems;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((BaseData) it.next()).getTitle());
                if (arrayList.size() == 3) {
                    break;
                }
                arrayList2.add(Unit.INSTANCE);
            }
        }
        return arrayList;
    }

    private final void initCalendar(TabGroupCellWrapperView wrapperView, final BaseData calendarData) {
        TabGroupCalendarView tabGroupCalendarView = wrapperView.getTabGroupCalendarView();
        tabGroupCalendarView.setCalendarData(calendarData);
        tabGroupCalendarView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.tabGroup.BaseTabGroupCellWrapper$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseTabGroupCellWrapper.initCalendar$lambda$5$lambda$4(this.f$0, calendarData, view);
            }
        });
        handleTrackEvents(wrapperView.getTabGroupCalendarView(), calendarData, TrackEventsSupport.TrackType.STATE);
        initParkHour(wrapperView.getTabGroupCalendarView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initCalendar$lambda$5$lambda$4(BaseTabGroupCellWrapper baseTabGroupCellWrapper, BaseData baseData, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Intrinsics.checkNotNull(view);
        BaseCell.handleClickAndTrackEvents$default(baseTabGroupCellWrapper, view, baseData, 0, 4, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    private final void initNotification(final TabGroupCellWrapperView wrapperView, BaseData notificationData) {
        NotificationCustomerData notificationCustomerData;
        if (notificationData == null) {
            notificationCustomerData = new NotificationCustomerData(null, 1, null);
        } else {
            JsonElement customDataJsonElement = notificationData.getCustomDataJsonElement();
            notificationCustomerData = (NotificationCustomerData) (customDataJsonElement == null ? null : TangramUtils.gson.fromJson(customDataJsonElement.toString(), NotificationCustomerData.class));
            if (notificationCustomerData == null) {
                notificationCustomerData = new NotificationCustomerData(null, 1, null);
            }
        }
        wrapperView.getTabGroupMarqueeView().setItemShowCount(1);
        wrapperView.getTabGroupMarqueeView().setFlipInterval(notificationCustomerData.getTimeInterval());
        wrapperView.getTabGroupMarqueeView().setInAnimation(R.anim.anim_marquee_in, 1000L);
        wrapperView.getTabGroupMarqueeView().setOutAnimation(R.anim.anim_marquee_out, 1000L);
        MarqueeViewAdapter marqueeViewAdapter = new MarqueeViewAdapter();
        wrapperView.getTabGroupMarqueeView().setAdapter(marqueeViewAdapter);
        marqueeViewAdapter.setDates(notificationData != null ? notificationData.getSubItems() : null);
        marqueeViewAdapter.setMarqueeViewOnItemClickListener(new MarqueeViewAdapter.OnItemClickListener() { // from class: com.disney.wdpro.tangram_ui.tabGroup.BaseTabGroupCellWrapper.initNotification.1
            @Override // com.disney.wdpro.tangram_ui.notification.MarqueeViewAdapter.OnItemClickListener
            public void onItemClick(Object bean) {
                BaseData baseData = (BaseData) bean;
                if (baseData == null) {
                    baseData = new BaseData();
                }
                BaseCell.handleClickAndTrackEvents$default(BaseTabGroupCellWrapper.this, wrapperView.getTabGroupMarqueeView(), baseData, 0, 4, null);
            }
        });
        handleTrackEvents(wrapperView.getTabGroupMarqueeView(), notificationData, TrackEventsSupport.TrackType.STATE);
    }

    private final void initTabCTA(final TabGroupCellWrapperView wrapperView, final BaseData tabLayoutData, final BaseData notificationData, final CalendarCustomerData calendarCustomData) {
        if (wrapperView.getContext() instanceof FragmentActivity) {
            ServiceManager serviceManager = getServiceManager();
            Object context = wrapperView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.tabGroupViewPagerAdapter = new TabGroupViewPagerAdapter(serviceManager, (FragmentActivity) context);
        } else {
            wrapperView.getContext();
        }
        TabGroupViewPagerAdapter tabGroupViewPagerAdapter = this.tabGroupViewPagerAdapter;
        if (tabGroupViewPagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabGroupViewPagerAdapter");
            tabGroupViewPagerAdapter = null;
        }
        tabGroupViewPagerAdapter.setModels(tabLayoutData != null ? tabLayoutData.getSubItems() : null);
        ViewPager2 tabGroupViewPager2 = wrapperView.getTabGroupViewPager2();
        TabGroupViewPagerAdapter tabGroupViewPagerAdapter2 = this.tabGroupViewPagerAdapter;
        if (tabGroupViewPagerAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabGroupViewPagerAdapter");
            tabGroupViewPagerAdapter2 = null;
        }
        tabGroupViewPager2.setAdapter(tabGroupViewPagerAdapter2);
        this.viewPageCallBack = new ViewPager2.OnPageChangeCallback() { // from class: com.disney.wdpro.tangram_ui.tabGroup.BaseTabGroupCellWrapper.initTabCTA.2
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                BaseCell.handleTrackEvents$default(BaseTabGroupCellWrapper.this, wrapperView.getTabGroupTabLayout(), BaseTabGroupCellWrapper.this.getTabBaseData(tabLayoutData, position), null, 4, null);
                BaseTabGroupCellWrapper.this.tabSelected(wrapperView.getTabGroupTabLayout().getTabAt(position));
                wrapperView.getTabGroupTabLayout().selectTab(wrapperView.getTabGroupTabLayout().getTabAt(position));
                BaseTabGroupCellWrapper.this.refreshAllLayout(wrapperView, tabLayoutData, notificationData, calendarCustomData, position);
            }
        };
        ViewPager2 tabGroupViewPager3 = wrapperView.getTabGroupViewPager2();
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.viewPageCallBack;
        if (onPageChangeCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPageCallBack");
            onPageChangeCallback = null;
        }
        tabGroupViewPager3.registerOnPageChangeCallback(onPageChangeCallback);
        wrapperView.getTabGroupViewPager2().setCurrentItem(this.currentItem, false);
        wrapperView.getTabGroupTabLayout().selectTab(wrapperView.getTabGroupTabLayout().getTabAt(this.currentItem));
        showLayout(isShowCalendarLayout(this.currentItem, tabLayoutData, calendarCustomData != null ? calendarCustomData.getRelatedItemId() : null), wrapperView.getTabGroupCalendarView());
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bf  */
    private final void initTabGroup(final TabGroupCellWrapperView wrapperView, SegmentBean cardData) {
        BaseData baseData;
        BaseData baseData2;
        BaseData baseData3;
        TabCustomerData tabCustomerData;
        CalendarCustomerData calendarCustomerData;
        Object next;
        Object next2;
        Object next3;
        List<BaseData> items = cardData.getItems();
        if (items != null) {
            Iterator<T> it = items.iterator();
            do {
                if (!it.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it.next();
            } while (!Intrinsics.areEqual(((BaseData) next3).getStringType(), TAG_GROUP_TAB_KEY));
            baseData = (BaseData) next3;
        } else {
            baseData = null;
        }
        List<BaseData> items2 = cardData.getItems();
        if (items2 != null) {
            Iterator<T> it2 = items2.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.areEqual(((BaseData) next2).getStringType(), TAG_GROUP_NOTIFICATION_KEY));
            baseData2 = (BaseData) next2;
        } else {
            baseData2 = null;
        }
        List<BaseData> items3 = cardData.getItems();
        if (items3 != null) {
            Iterator<T> it3 = items3.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!Intrinsics.areEqual(((BaseData) next).getStringType(), TAG_GROUP_CALENDAR_KEY));
            baseData3 = (BaseData) next;
        } else {
            baseData3 = null;
        }
        if (baseData == null) {
            tabCustomerData = new TabCustomerData(null, 1, null);
        } else {
            JsonElement customDataJsonElement = baseData.getCustomDataJsonElement();
            tabCustomerData = (TabCustomerData) (customDataJsonElement == null ? null : TangramUtils.gson.fromJson(customDataJsonElement.toString(), TabCustomerData.class));
            if (tabCustomerData == null) {
                tabCustomerData = new TabCustomerData(null, 1, null);
            }
        }
        if (baseData3 == null) {
            calendarCustomerData = new CalendarCustomerData(null, 1, null);
        } else {
            JsonElement customDataJsonElement2 = baseData3.getCustomDataJsonElement();
            calendarCustomerData = (CalendarCustomerData) (customDataJsonElement2 == null ? null : TangramUtils.gson.fromJson(customDataJsonElement2.toString(), CalendarCustomerData.class));
            if (calendarCustomerData == null) {
                calendarCustomerData = new CalendarCustomerData(null, 1, null);
            }
        }
        setDefaultSelectIndex(baseData, tabCustomerData.getDefaultSelect());
        Iterator<String> it4 = getTabTitleList(baseData).iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            wrapperView.getTabGroupTabLayout().addTab(wrapperView.getTabGroupTabLayout().newTab().setCustomView(getTabLayoutCustomItem(wrapperView, it4.next())));
        }
        wrapperView.getTabGroupTabLayout().addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.disney.wdpro.tangram_ui.tabGroup.BaseTabGroupCellWrapper.initTabGroup.1
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            @SensorsDataInstrumented
            public void onTabSelected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                wrapperView.getTabGroupViewPager2().setCurrentItem(tab.getPosition(), false);
                this.tabSelected(tab);
                SensorsDataAutoTrackHelper.trackTabLayoutSelected(this, tab);
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                this.tabUnselected(tab);
            }
        });
        initTabCTA(wrapperView, baseData, baseData2, calendarCustomerData);
        initNotification(wrapperView, baseData2);
        initCalendar(wrapperView, baseData3);
    }

    private final boolean isShowCalendarLayout(int position, BaseData tabLayoutData, List<String> relatedItemId) {
        BaseData baseData;
        List<BaseData> subItems;
        List<BaseData> subItems2;
        boolean zContains = false;
        if (tabLayoutData == null || (subItems2 = tabLayoutData.getSubItems()) == null || !subItems2.isEmpty()) {
            String id = null;
            Integer numValueOf = (tabLayoutData == null || (subItems = tabLayoutData.getSubItems()) == null) ? null : Integer.valueOf(subItems.size());
            Intrinsics.checkNotNull(numValueOf);
            if (position < numValueOf.intValue()) {
                if (relatedItemId != null) {
                    List<String> list = relatedItemId;
                    List<BaseData> subItems3 = tabLayoutData.getSubItems();
                    if (subItems3 != null && (baseData = (BaseData) CollectionsKt.getOrNull(subItems3, position)) != null) {
                        id = baseData.getId();
                    }
                    zContains = CollectionsKt.contains(list, id);
                }
                this.isCurrentShowCalendar = zContains;
                return zContains;
            }
        }
        return false;
    }

    private final boolean isShowCurrentCTALayout(int position, BaseData tabLayoutData) {
        List<BaseData> subItems;
        BaseData baseData;
        List<BaseData> subItems2;
        List<BaseData> subItems3;
        List<BaseData> subItems4;
        if (tabLayoutData == null || (subItems4 = tabLayoutData.getSubItems()) == null || !subItems4.isEmpty()) {
            Integer numValueOf = (tabLayoutData == null || (subItems3 = tabLayoutData.getSubItems()) == null) ? null : Integer.valueOf(subItems3.size());
            Intrinsics.checkNotNull(numValueOf);
            if (position >= numValueOf.intValue() || (subItems = tabLayoutData.getSubItems()) == null || (baseData = (BaseData) CollectionsKt.getOrNull(subItems, position)) == null || (subItems2 = baseData.getSubItems()) == null) {
                return false;
            }
            return !subItems2.isEmpty();
        }
        return false;
    }

    private final boolean isShowLayout(BaseData data) {
        List<BaseData> subItems;
        if (data == null || (subItems = data.getSubItems()) == null) {
            return false;
        }
        return !subItems.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshAllLayout(TabGroupCellWrapperView wrapperView, BaseData tabLayoutData, BaseData notificationData, CalendarCustomerData calendarCustomData, int position) {
        showLayout(isShowCalendarLayout(position, tabLayoutData, calendarCustomData != null ? calendarCustomData.getRelatedItemId() : null), wrapperView.getTabGroupCalendarView());
        showLayout(isShowLayout(notificationData), wrapperView.getTabGroupMarqueeView());
        showLayout(isShowLayout(tabLayoutData), wrapperView.getTabGroupTabLayout(), wrapperView.getTabGroupViewPager2());
        showLayout(isShowLayout(notificationData) && isShowLayout(tabLayoutData), wrapperView.getTabGroupViewDividerView());
    }

    private final void setDefaultSelectIndex(BaseData tabLayoutData, String defaultSelect) {
        List<BaseData> subItems;
        if (tabLayoutData == null || (subItems = tabLayoutData.getSubItems()) == null) {
            return;
        }
        int i = 0;
        for (Object obj : subItems) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((BaseData) obj).getId(), defaultSelect) && i < 3) {
                this.currentItem = i;
            }
            i = i2;
        }
    }

    private final void showLayout(boolean show, View... views) {
        int i = show ? 0 : 8;
        for (View view : views) {
            view.setVisibility(i);
        }
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void beforeUnBindView(TabGroupCellWrapperView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.beforeUnBindView(view);
        this.currentItem = view.getTabGroupViewPager2().getCurrentItem();
        showLayout(this.isCurrentShowCalendar, view.getTabGroupCalendarView());
        view.getTabGroupTabLayout().removeAllTabs();
        view.getTabGroupMarqueeView().resetFlipper();
        if (this.viewPageCallBack != null) {
            ViewPager2 tabGroupViewPager2 = view.getTabGroupViewPager2();
            ViewPager2.OnPageChangeCallback onPageChangeCallback = this.viewPageCallBack;
            if (onPageChangeCallback == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPageCallBack");
                onPageChangeCallback = null;
            }
            tabGroupViewPager2.unregisterOnPageChangeCallback(onPageChangeCallback);
        }
        TabGroupViewPagerAdapter tabGroupViewPagerAdapter = this.tabGroupViewPagerAdapter;
        if (tabGroupViewPagerAdapter != null) {
            if (tabGroupViewPagerAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabGroupViewPagerAdapter");
                tabGroupViewPagerAdapter = null;
            }
            tabGroupViewPagerAdapter.setModels(null);
        }
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.cell.BaseCompositeCell, com.disney.wdpro.tangram.structure.cell.CardAgency
    public Style getCardStyle() {
        return new TabGroupCellStyle();
    }

    public abstract void initParkHour(TabGroupCalendarView view);

    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(TabGroupCellWrapperView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        initTabGroup(wrapperView, cardData);
    }

    public final void tabSelected(TabLayout.Tab tab) {
        View customView;
        LottieAnimationView lottieAnimationView;
        View customView2;
        TextView textView;
        if (tab != null && (customView2 = tab.getCustomView()) != null && (textView = (TextView) customView2.findViewById(R.id.title)) != null) {
            textView.setTextAppearance(com.disney.wdpro.support.R.style.TextAppearance_MuLan_Headline2);
        }
        if (tab == null || (customView = tab.getCustomView()) == null || (lottieAnimationView = (LottieAnimationView) customView.findViewById(R.id.image)) == null) {
            return;
        }
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.playAnimation();
    }

    public final void tabUnselected(TabLayout.Tab tab) {
        View customView;
        LottieAnimationView lottieAnimationView;
        View customView2;
        TextView textView;
        if (tab != null && (customView2 = tab.getCustomView()) != null && (textView = (TextView) customView2.findViewById(R.id.title)) != null) {
            textView.setTextAppearance(com.disney.wdpro.support.R.style.TextAppearance_MuLan_Body_Light);
        }
        if (tab == null || (customView = tab.getCustomView()) == null || (lottieAnimationView = (LottieAnimationView) customView.findViewById(R.id.image)) == null) {
            return;
        }
        lottieAnimationView.setVisibility(4);
        lottieAnimationView.cancelAnimation();
    }
}

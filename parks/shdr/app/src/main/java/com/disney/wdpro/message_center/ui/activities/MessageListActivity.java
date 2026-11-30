package com.disney.wdpro.message_center.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.message_center.MessageCenterConstants;
import com.disney.wdpro.message_center.MessageType;
import com.disney.wdpro.message_center.R;
import com.disney.wdpro.message_center.di.MessageCenterComponentProvider;
import com.disney.wdpro.message_center.service.manager.MessageCenterManager;
import com.disney.wdpro.message_center.service.model.MessageList;
import com.disney.wdpro.message_center.service.model.UnreadMessageResult;
import com.disney.wdpro.message_center.ui.MessageListFragmentPagerAdapter;
import com.disney.wdpro.message_center.ui.fragments.BroadcastMessagesFragment;
import com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment;
import com.disney.wdpro.message_center.ui.fragments.PersonalMessagesFragment;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.android.material.tabs.TabLayout;
import com.google.common.collect.Maps;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.Subscribe;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MessageListActivity extends BaseActivity {
    private static final int MIN_INTERVAL_VALUE_CLICK = 1500;
    private ImageView broadCastTabRedDotImageView;
    private TextView broadCastTabTitleTextView;
    private BroadcastMessagesFragment broadcastFragment;
    private int currentMessageType;
    MessageCenterManager messageCenterManager;
    private MessageListFragmentPagerAdapter pagerAdapter;
    private PersonalMessagesFragment personalFragment;
    private ImageView personalTabRedDotImageView;
    private TextView personalTabTitleTextView;
    private TabLayout tabLayout;
    private UnreadMessageResult unreadMessageStatus;

    public static Intent createIntent(Context context, UnreadMessageResult unreadMessageResult) {
        Intent intent = new Intent(context, (Class<?>) MessageListActivity.class);
        if (unreadMessageResult != null) {
            intent.putExtra(MessageCenterConstants.EXTRA_UNREAD_STATUS_KEY, unreadMessageResult);
        }
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchMessageList() {
        MessageListBaseFragment currentFragment = getCurrentFragment();
        if (currentFragment.canLoadMore()) {
            this.messageCenterManager.noCache().fetchMessageList(currentFragment.getMessageTypeStr(), currentFragment.getPageIndex());
        }
    }

    private MessageListBaseFragment getCurrentFragment() {
        int i = this.currentMessageType;
        if (i == 0) {
            BroadcastMessagesFragment broadcastMessagesFragment = this.pagerAdapter.getBroadcastMessagesFragment();
            this.broadcastFragment = broadcastMessagesFragment;
            return broadcastMessagesFragment;
        }
        if (1 != i) {
            throw new RuntimeException("Wrong fragment type!");
        }
        PersonalMessagesFragment personalMessagesFragment = this.pagerAdapter.getPersonalMessagesFragment();
        this.personalFragment = personalMessagesFragment;
        return personalMessagesFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initTabView(int i) {
        TabLayout.Tab tabAt = this.tabLayout.getTabAt(i);
        if (tabAt != null) {
            tabAt.setCustomView(R.layout.message_tab_item);
            if (i == 0) {
                TextView textView = (TextView) tabAt.getCustomView().findViewById(R.id.tab_title_text_view);
                this.broadCastTabTitleTextView = textView;
                textView.setText(getString(R.string.message_type_broadcast));
                this.broadCastTabRedDotImageView = (ImageView) tabAt.getCustomView().findViewById(R.id.red_dot_image_view);
                return;
            }
            if (1 == i) {
                TextView textView2 = (TextView) tabAt.getCustomView().findViewById(R.id.tab_title_text_view);
                this.personalTabTitleTextView = textView2;
                textView2.setText(getString(R.string.message_type_personal));
                this.personalTabRedDotImageView = (ImageView) tabAt.getCustomView().findViewById(R.id.red_dot_image_view);
            }
        }
    }

    private void initTabViews() {
        for (MessageType messageType : MessageType.values()) {
            initTabView(messageType.getMessageType());
        }
    }

    private void setBroadcastRedDotVisiable(boolean z) {
        ImageView imageView = this.broadCastTabRedDotImageView;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    private void setPersonalRedDotVisiable(boolean z) {
        ImageView imageView = this.personalTabRedDotImageView;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setTabSelectedStyle(TextView textView, boolean z) {
        if (textView != null) {
            textView.setTextAppearance(this, z ? com.disney.wdpro.support.R.style.Avenir_Heavy_B1_D : com.disney.wdpro.support.R.style.Avenir_Roman_B2_B);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupToolbar() {
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        TextView textView = (TextView) findViewById(R.id.toolbar_title_textview);
        ((ImageView) findViewById(R.id.back_imageview)).setOnClickListener(new DebouncedOnClickListener(1500L) { // from class: com.disney.wdpro.message_center.ui.activities.MessageListActivity.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                MessageListActivity.this.finish();
            }
        });
        toolbar.setTitle("");
        textView.setText(R.string.inbox);
        textView.setTextAppearance(this, com.disney.wdpro.support.R.style.Avenir_Black_H2_D_Bold_ExtraBold);
        textView.setTypeface(DisneyFonts.getAvenirHeavyTypeface(this), 1);
        setSupportActionBar(toolbar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupViewpager() {
        ViewPager viewPager = (ViewPager) findViewById(R.id.viewPager);
        this.tabLayout = (TabLayout) findViewById(R.id.tabLayout);
        MessageListFragmentPagerAdapter messageListFragmentPagerAdapter = new MessageListFragmentPagerAdapter(getSupportFragmentManager());
        this.pagerAdapter = messageListFragmentPagerAdapter;
        this.broadcastFragment = messageListFragmentPagerAdapter.getBroadcastMessagesFragment();
        this.personalFragment = this.pagerAdapter.getPersonalMessagesFragment();
        viewPager.setAdapter(this.pagerAdapter);
        this.tabLayout.setupWithViewPager(viewPager);
        AccessibilityUtil.setTabsSuffix(this.tabLayout);
        initTabViews();
        this.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.disney.wdpro.message_center.ui.activities.MessageListActivity.2
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            @SensorsDataInstrumented
            public void onTabSelected(TabLayout.Tab tab) {
                MessageListActivity.this.currentMessageType = tab.getPosition();
                MessageListActivity.this.fetchMessageList();
                MessageListActivity.this.tabSelected();
                if (MessageListActivity.this.currentMessageType == 0) {
                    ((BaseActivity) MessageListActivity.this).analyticsHelper.trackAction(MessageCenterConstants.ACTION_BROADCAST, MessageCenterConstants.INBOX_LINK_CATEGORY_CONTEXT_ENTRY);
                } else {
                    ((BaseActivity) MessageListActivity.this).analyticsHelper.trackAction(MessageCenterConstants.ACTION_MINE, MessageCenterConstants.INBOX_LINK_CATEGORY_CONTEXT_ENTRY);
                }
                SensorsDataAutoTrackHelper.trackTabLayoutSelected(this, tab);
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
            }
        });
        this.currentMessageType = SharedPreferenceUtility.getInt(this, MessageCenterConstants.CURRENT_TYPE_KEY, 0);
        tabSelected();
        int i = this.currentMessageType;
        if (i == 0) {
            fetchMessageList();
        } else {
            this.tabLayout.getTabAt(i).select();
        }
    }

    private void showRedDot() {
        UnreadMessageResult unreadMessageResult = this.unreadMessageStatus;
        if (unreadMessageResult != null) {
            int i = this.currentMessageType;
            if (i == 0) {
                setBroadcastRedDotVisiable(false);
                setPersonalRedDotVisiable(this.unreadMessageStatus.isPersonalUnread());
            } else if (1 == i) {
                setBroadcastRedDotVisiable(unreadMessageResult.isBroadcastUnread());
                setPersonalRedDotVisiable(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void storeLatestTimeStamp(String str) {
        int i = this.currentMessageType;
        if (i == 0) {
            SharedPreferenceUtility.putString(this, MessageCenterConstants.BROADCAST_TIMESTAMP_KEY, str);
        } else if (1 == i) {
            SharedPreferenceUtility.putString(this, MessageCenterConstants.PERSONAL_TIMESTAMP_KEY, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tabSelected() {
        int i = this.currentMessageType;
        if (i == 0) {
            setTabSelectedStyle(this.broadCastTabTitleTextView, true);
            setTabSelectedStyle(this.personalTabTitleTextView, false);
            ImageView imageView = this.broadCastTabRedDotImageView;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        if (1 == i) {
            setTabSelectedStyle(this.broadCastTabTitleTextView, false);
            setTabSelectedStyle(this.personalTabTitleTextView, true);
            ImageView imageView2 = this.personalTabRedDotImageView;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            this.unreadMessageStatus = (UnreadMessageResult) intent.getSerializableExtra(MessageCenterConstants.EXTRA_UNREAD_STATUS_KEY);
        }
        setContentView(R.layout.message_list_activity);
        this.messageCenterManager = ((MessageCenterComponentProvider) getApplication()).getMessageCenterComponent().getMessageCenterManager();
        this.analyticsHelper.trackEvent("page_view", Maps.immutableEntry("screen_type", MessageCenterConstants.MESSAGE_CENTER_SCREEN_TYPE), Maps.immutableEntry("page_name", MessageCenterConstants.MESSAGE_CENTER_PROPERTY_PAGE_NAME));
        setupToolbar();
        setupViewpager();
        showRedDot();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onMessageDeleted(MessageCenterManager.DeleteMessageEvent deleteMessageEvent) {
        MessageListBaseFragment currentFragment = getCurrentFragment();
        currentFragment.showLoader(false);
        if (!deleteMessageEvent.isSuccess()) {
            Banner.from(getString(R.string.banner_service_error_deleting_message), MessageCenterConstants.ERROR_DELETE_MESSAGE, this).cancelable().withAnalytics(this.analyticsHelper, Banner.BannerType.ERROR).show();
        } else {
            currentFragment.deleteListItem();
            Banner.from(getString(R.string.delete_message_success), MessageCenterConstants.ERROR_DELETE_MESSAGE, this).cancelable().withAnalytics(this.analyticsHelper, Banner.BannerType.MESSAGE).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onMessageEvent(MessageCenterManager.MessageListEvent messageListEvent) {
        MessageListBaseFragment currentFragment = getCurrentFragment();
        currentFragment.showLoader(false);
        currentFragment.setNeedLoadData(false);
        if (!messageListEvent.isSuccess()) {
            Banner.from(getString(R.string.banner_service_error_retry_right_now), MessageCenterConstants.ERROR_FETCH_MESSAGE_LIST, this).cancelable().withAnalytics(this.analyticsHelper, Banner.BannerType.ERROR).show();
            return;
        }
        MessageList payload = messageListEvent.getPayload();
        int pageIndex = payload.getPageIndex();
        currentFragment.setTotalPages(payload.getTotalPages());
        storeLatestTimeStamp(payload.getTimeStamp());
        currentFragment.showMessageList(pageIndex, payload.getMessages());
        currentFragment.setPageIndex(pageIndex + 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onMessageMarkedRead(MessageCenterManager.MarkMessageReadEvent markMessageReadEvent) {
        MessageListBaseFragment currentFragment = getCurrentFragment();
        currentFragment.showLoader(false);
        if (markMessageReadEvent.isSuccess()) {
            currentFragment.markMessageRead();
        } else {
            Banner.from(getString(R.string.banner_service_error_retry_right_now), MessageCenterConstants.ERROR_MARK_MESSAGE_READ, this).cancelable().withAnalytics(this.analyticsHelper, Banner.BannerType.ERROR).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onPause() {
        super.onPause();
        SharedPreferenceUtility.putInt(this, MessageCenterConstants.CURRENT_TYPE_KEY, this.currentMessageType);
    }
}

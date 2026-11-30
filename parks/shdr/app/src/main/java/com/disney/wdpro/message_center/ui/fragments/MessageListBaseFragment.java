package com.disney.wdpro.message_center.ui.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.push.model.PushDeepLinkModel;
import com.disney.wdpro.message_center.MessageCenterConstants;
import com.disney.wdpro.message_center.R;
import com.disney.wdpro.message_center.di.MessageCenterComponentProvider;
import com.disney.wdpro.message_center.service.manager.MessageCenterManager;
import com.disney.wdpro.message_center.service.model.BaseMessageModel;
import com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity;
import com.disney.wdpro.shdr.deeplink.DeeplinkAnalyticsHelper;
import com.disney.wdpro.shdr.deeplink.DeeplinkUtil;
import com.disney.wdpro.sticky.StickyEventListener;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.RoundedCornerBitmapDrawable;
import com.disney.wdpro.support.widget.LineDividerItemDecoration;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.ProgressWheel;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public abstract class MessageListBaseFragment extends BaseFragment implements StickyEventListener {
    private static final int IMAGE_CORNER_RADIUS = 4;
    private static final int LOADING_DELAY = 600;
    private static final int MESSAGE_IMAGE_SIZE = 80;
    private int clickItemPosition;
    private int deleteItemPosition;
    private LinearLayout emptyMessageLayout;
    private boolean isLoaderShowing;
    private View markReadItemView;
    MessageCenterManager messageCenterManager;
    private List<BaseMessageModel> messageList;
    private RecyclerView messageRecyclerView;
    private MessagesAdapter messagesAdapter;
    private Loader messagesLoader;
    private boolean needLoadData = true;
    public int pageIndex;
    public int totalPages;

    /* JADX INFO: renamed from: com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment$2, reason: invalid class name */
    class AnonymousClass2 implements LoadMoreDataListener {
        public static /* synthetic */ void $r8$lambda$EGCI83zpUoPU1uDqXD8D8JV2z6k(AnonymousClass2 anonymousClass2) {
            MessageListBaseFragment messageListBaseFragment = MessageListBaseFragment.this;
            messageListBaseFragment.messageCenterManager.fetchMessageList(messageListBaseFragment.getMessageTypeStr(), MessageListBaseFragment.this.getPageIndex());
        }

        AnonymousClass2() {
        }

        @Override // com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment.LoadMoreDataListener
        public void loadMoreData() {
            if (!MessageListBaseFragment.this.isNetworkConnected()) {
                Banner.from(MessageListBaseFragment.this.getString(R.string.banner_service_error_retry_right_now), MessageCenterConstants.ERROR_DELETE_MESSAGE, MessageListBaseFragment.this.getActivity()).show();
                return;
            }
            MessageListBaseFragment.this.setNeedLoadData(true);
            if (MessageListBaseFragment.this.canLoadMore()) {
                MessageListBaseFragment.this.messageList.add(null);
                MessageListBaseFragment.this.messagesAdapter.notifyItemInserted(MessageListBaseFragment.this.messageList.size() - 1);
                MessageListBaseFragment.this.isLoaderShowing = true;
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MessageListBaseFragment.AnonymousClass2.$r8$lambda$EGCI83zpUoPU1uDqXD8D8JV2z6k(this.f$0);
                    }
                }, 600L);
                return;
            }
            MessageListBaseFragment messageListBaseFragment = MessageListBaseFragment.this;
            if (messageListBaseFragment.pageIndex == messageListBaseFragment.totalPages) {
                messageListBaseFragment.messageList.add(null);
                MessageListBaseFragment.this.messagesAdapter.notifyItemInserted(MessageListBaseFragment.this.messageList.size() - 1);
            }
        }
    }

    interface LoadMoreDataListener {
        void loadMoreData();
    }

    private class MessageListFooterHolder extends RecyclerView.ViewHolder {
        LinearLayout displayDurationLayout;
        TextView loadingTextView;
        ProgressWheel messageFooterLoader;

        public MessageListFooterHolder(View view) {
            super(view);
            this.loadingTextView = (TextView) view.findViewById(R.id.loading_text_view);
            this.messageFooterLoader = (ProgressWheel) view.findViewById(R.id.messages_footer_loader);
            this.displayDurationLayout = (LinearLayout) view.findViewById(R.id.message_footer_display_duration_layout);
        }
    }

    private class MessageViewHolder extends RecyclerView.ViewHolder {
        TextView contentTextView;
        ImageView messageIcon;
        Target roundMessageImageTarget;
        TextView timeTextView;
        TextView titleTextView;

        public MessageViewHolder(View view) {
            super(view);
            this.titleTextView = (TextView) view.findViewById(R.id.message_title_textview);
            this.contentTextView = (TextView) view.findViewById(R.id.message_content_textview);
            this.timeTextView = (TextView) view.findViewById(R.id.message_time_textview);
            this.messageIcon = (ImageView) view.findViewById(R.id.message_imageview);
            this.roundMessageImageTarget = new Target() { // from class: com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment.MessageViewHolder.1
                @Override // com.squareup.picasso.Target
                public void onBitmapFailed(Exception exc, Drawable drawable) {
                }

                @Override // com.squareup.picasso.Target
                public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
                    int iConvertDpToPixel = ViewUtil.convertDpToPixel(80.0f, MessageListBaseFragment.this.getContext());
                    RoundedCornerBitmapDrawable roundedCornerBitmapDrawable = new RoundedCornerBitmapDrawable(MessageListBaseFragment.this.getResources(), ViewUtil.bitmapScale(bitmap, iConvertDpToPixel, iConvertDpToPixel), 4.0f);
                    roundedCornerBitmapDrawable.setSquareBottom(false);
                    MessageViewHolder.this.messageIcon.setImageDrawable(roundedCornerBitmapDrawable);
                }

                @Override // com.squareup.picasso.Target
                public void onPrepareLoad(Drawable drawable) {
                }
            };
        }
    }

    @NBSInstrumented
    private class MessagesAdapter extends RecyclerView.Adapter implements View.OnClickListener, View.OnLongClickListener {
        private static final int VIEW_ITEM = 0;
        private static final int VIEW_PROGRESSS = 1;
        private boolean isLoading;
        private int lastVisibleItemPosition;
        private OnItemClickListener onItemClickListener = null;
        private LoadMoreDataListener moreDataListener = null;

        public MessagesAdapter() {
            MessageListBaseFragment.this.messageList = Lists.newArrayList();
            if (MessageListBaseFragment.this.messageRecyclerView.getLayoutManager() instanceof LinearLayoutManager) {
                final LinearLayoutManager linearLayoutManager = (LinearLayoutManager) MessageListBaseFragment.this.messageRecyclerView.getLayoutManager();
                MessageListBaseFragment.this.messageRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment.MessagesAdapter.1
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                        super.onScrolled(recyclerView, i, i2);
                        MessagesAdapter.this.lastVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                        int size = MessageListBaseFragment.this.messageList.size() - 1;
                        if (MessagesAdapter.this.isLoading || MessagesAdapter.this.lastVisibleItemPosition != size || MessageListBaseFragment.this.messageList.get(size) == null) {
                            return;
                        }
                        if (MessagesAdapter.this.moreDataListener != null) {
                            MessagesAdapter.this.moreDataListener.loadMoreData();
                        }
                        MessagesAdapter.this.isLoading = true;
                    }
                });
            }
        }

        public void addItems(List<BaseMessageModel> list) {
            MessageListBaseFragment.this.messageList.addAll(list);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (MessageListBaseFragment.this.messageList == null) {
                return 0;
            }
            return MessageListBaseFragment.this.messageList.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return MessageListBaseFragment.this.messageList.get(i) != null ? 0 : 1;
        }

        public void loadComplete() {
            this.isLoading = false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i);
            if (!(viewHolder instanceof MessageViewHolder)) {
                if (viewHolder instanceof MessageListFooterHolder) {
                    MessageListFooterHolder messageListFooterHolder = (MessageListFooterHolder) viewHolder;
                    MessageListBaseFragment messageListBaseFragment = MessageListBaseFragment.this;
                    if (messageListBaseFragment.pageIndex < messageListBaseFragment.totalPages) {
                        messageListFooterHolder.loadingTextView.setVisibility(0);
                        messageListFooterHolder.messageFooterLoader.setVisibility(0);
                        messageListFooterHolder.displayDurationLayout.setVisibility(8);
                        return;
                    } else {
                        messageListFooterHolder.loadingTextView.setVisibility(8);
                        messageListFooterHolder.messageFooterLoader.setVisibility(8);
                        messageListFooterHolder.displayDurationLayout.setVisibility(0);
                        return;
                    }
                }
                return;
            }
            BaseMessageModel baseMessageModel = (BaseMessageModel) MessageListBaseFragment.this.messageList.get(i);
            MessageViewHolder messageViewHolder = (MessageViewHolder) viewHolder;
            messageViewHolder.itemView.setTag(Integer.valueOf(i));
            messageViewHolder.titleTextView.setText(baseMessageModel.getTitle());
            messageViewHolder.contentTextView.setText(baseMessageModel.getContent());
            messageViewHolder.timeTextView.setText(baseMessageModel.getIntuitiveReceiveTime(MessageListBaseFragment.this.getContext()));
            messageViewHolder.itemView.setBackgroundColor(MessageListBaseFragment.this.getResources().getColor(baseMessageModel.isRead() ? com.disney.wdpro.support.R.color.white : com.disney.wdpro.support.R.color.snowball_background_blue));
            String imageUrl = baseMessageModel.getExtras() != null ? baseMessageModel.getExtras().getImageUrl() : null;
            if (TextUtils.isEmpty(imageUrl)) {
                messageViewHolder.messageIcon.setVisibility(8);
                return;
            }
            messageViewHolder.messageIcon.setVisibility(0);
            int iConvertDpToPixel = ViewUtil.convertDpToPixel(80.0f, MessageListBaseFragment.this.getContext());
            Picasso.get().load(imageUrl).config(Bitmap.Config.RGB_565).resize(iConvertDpToPixel, iConvertDpToPixel).centerCrop().into(messageViewHolder.roundMessageImageTarget);
        }

        @Override // android.view.View.OnClickListener
        @SensorsDataInstrumented
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            OnItemClickListener onItemClickListener = this.onItemClickListener;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(view, ((Integer) view.getTag()).intValue());
            }
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            if (i != 0) {
                return MessageListBaseFragment.this.new MessageListFooterHolder(layoutInflaterFrom.inflate(R.layout.message_list_footer, viewGroup, false));
            }
            View viewInflate = layoutInflaterFrom.inflate(R.layout.message_item, viewGroup, false);
            viewInflate.setOnClickListener(this);
            viewInflate.setOnLongClickListener(this);
            return MessageListBaseFragment.this.new MessageViewHolder(viewInflate);
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            boolean z;
            NBSActionInstrumentation.onLongClickEventEnter(view);
            OnItemClickListener onItemClickListener = this.onItemClickListener;
            if (onItemClickListener != null) {
                onItemClickListener.onItemLongClick(view, ((Integer) view.getTag()).intValue());
                z = true;
            } else {
                z = false;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return z;
        }

        public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
            this.onItemClickListener = onItemClickListener;
        }

        public void setOnMoreDataLoadListener(LoadMoreDataListener loadMoreDataListener) {
            this.moreDataListener = loadMoreDataListener;
        }
    }

    interface OnItemClickListener {
        void onItemClick(View view, int i);

        void onItemLongClick(View view, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goToDetailPage() {
        ComponentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        BaseMessageModel baseMessageModel = this.messageList.get(this.clickItemPosition);
        baseMessageModel.setRead(true);
        if (baseMessageModel.getExtras() != null) {
            BaseMessageModel.MessageExtras extras = baseMessageModel.getExtras();
            String deepLinkUrl = extras.getDeepLinkUrl();
            String webUrl = extras.getWebUrl();
            String hybridUrl = extras.getHybridUrl();
            String messageType = extras.getMessageType();
            this.analyticsHelper.trackEvent(MessageCenterConstants.MESSAGE_CENTER_INBOX_ITEM_CLICK, Maps.immutableEntry("screen_type", MessageCenterConstants.MESSAGE_CENTER_SCREEN_TYPE), Maps.immutableEntry("page_name", MessageCenterConstants.MESSAGE_CENTER_PROPERTY_PAGE_NAME), Maps.immutableEntry(MessageCenterConstants.MESSAGE_CENTER_INBOX_CATEGORY_KEY, this instanceof BroadcastMessagesFragment ? MessageCenterConstants.MESSAGE_CENTER_INBOX_CATEGORY_NEWS : "message"), Maps.immutableEntry(MessageCenterConstants.MESSAGE_CENTER_PROPERTY_MESSAGE_TITLE, baseMessageModel.getTitle()), Maps.immutableEntry(MessageCenterConstants.MESSAGE_CENTER_PROPERTY_MESSAGE_TXT, baseMessageModel.getContent()));
            if (!TextUtils.isEmpty(deepLinkUrl)) {
                Intent intent = new Intent((Context) activity, (Class<?>) DeepLinkDispatcherActivity.class);
                intent.setData(Uri.parse(baseMessageModel.getExtras().getDeepLinkUrl()));
                activity.startActivity(intent);
            } else if (!TextUtils.isEmpty(webUrl)) {
                DeeplinkUtil.handleWebUrlFlow(activity, webUrl);
            } else if (!TextUtils.isEmpty(hybridUrl)) {
                Intent intent2 = new Intent((Context) activity, (Class<?>) DeepLinkDispatcherActivity.class);
                intent2.setData(Uri.parse(activity.getString(com.disney.wdpro.shdr.deeplink.R.string.deeplink_shdr_scheme) + "://hybrid"));
                Bundle bundle = new Bundle();
                PushDeepLinkModel pushDeepLinkModel = new PushDeepLinkModel();
                pushDeepLinkModel.setHybridUrl(hybridUrl);
                bundle.putSerializable(JPushConstant.DEEPLINK_MODEL, pushDeepLinkModel);
                intent2.putExtras(bundle);
                intent2.addFlags(268435456);
                activity.startActivity(intent2);
            }
            trackMessageDetailAction(MessageCenterConstants.ACTION_OPEN_MESSAGE, baseMessageModel.getContent(), messageType, baseMessageModel.getMessageId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isNetworkConnected() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) getActivity().getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    private void removeLoadMoreItem(int i) {
        this.messageList.remove(i - 1);
        this.messagesAdapter.notifyItemRemoved(i);
        this.isLoaderShowing = false;
    }

    private void setLoadMoreDataListener() {
        this.messagesAdapter.setOnMoreDataLoadListener(new AnonymousClass2());
    }

    private void setOnItemClickListener() {
        this.messagesAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment.1
            @Override // com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment.OnItemClickListener
            public void onItemClick(View view, int i) {
                if (!MessageListBaseFragment.this.isNetworkConnected()) {
                    Banner.from(MessageListBaseFragment.this.getString(R.string.banner_service_error_retry_right_now), MessageCenterConstants.ERROR_DELETE_MESSAGE, MessageListBaseFragment.this.getActivity()).show();
                    return;
                }
                MessageListBaseFragment.this.setNeedLoadData(false);
                MessageListBaseFragment.this.clickItemPosition = i;
                BaseMessageModel baseMessageModel = (BaseMessageModel) MessageListBaseFragment.this.messageList.get(i);
                if (baseMessageModel.isRead()) {
                    MessageListBaseFragment.this.goToDetailPage();
                    return;
                }
                String messageId = baseMessageModel.getMessageId();
                MessageListBaseFragment.this.markReadItemView = view;
                MessageListBaseFragment.this.messageCenterManager.markMessageRead(messageId);
            }

            @Override // com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment.OnItemClickListener
            public void onItemLongClick(View view, final int i) {
                new AlertDialog.Builder(MessageListBaseFragment.this.getContext()).setMessage(R.string.delete_message_dialog_content).setPositiveButton(R.string.dialog_confirm, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment.1.1
                    @Override // android.content.DialogInterface.OnClickListener
                    @SensorsDataInstrumented
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        if (MessageListBaseFragment.this.isNetworkConnected()) {
                            BaseMessageModel baseMessageModel = (BaseMessageModel) MessageListBaseFragment.this.messageList.get(i);
                            String messageId = baseMessageModel.getMessageId();
                            MessageListBaseFragment.this.deleteItemPosition = i;
                            MessageListBaseFragment.this.showLoader(true);
                            MessageListBaseFragment.this.messageCenterManager.deleteMessage(messageId);
                            BaseMessageModel.MessageExtras extras = baseMessageModel.getExtras();
                            if (extras != null) {
                                MessageListBaseFragment.this.trackMessageDetailAction(MessageCenterConstants.ACTION_CONFIRM_DELETE, baseMessageModel.getContent(), extras.getMessageType(), messageId);
                            }
                        } else {
                            Banner.from(MessageListBaseFragment.this.getString(R.string.banner_service_error_retry_right_now), MessageCenterConstants.ERROR_DELETE_MESSAGE, MessageListBaseFragment.this.getActivity()).show();
                        }
                        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i2);
                    }
                }).setNegativeButton(com.disney.wdpro.support.R.string.dialog_cancel, (DialogInterface.OnClickListener) null).show();
            }
        });
    }

    private void showEmptyText(boolean z) {
        if (z) {
            this.emptyMessageLayout.setVisibility(0);
            this.messageRecyclerView.setVisibility(8);
        } else {
            this.emptyMessageLayout.setVisibility(8);
            this.messageRecyclerView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackMessageDetailAction(String str, String str2, String str3, String str4) {
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        defaultContext.put("alert.message", str2);
        if (!TextUtils.isEmpty(str3)) {
            defaultContext.put("message.type", str3);
        }
        defaultContext.put(DeeplinkAnalyticsHelper.MESSAGE_ID, str4);
        defaultContext.put("link.category", getAnalyticsCategory());
        this.analyticsHelper.trackAction(str, defaultContext);
    }

    public boolean canLoadMore() {
        int i = this.pageIndex;
        return (i < this.totalPages || i == 0) && isNeedLoadData();
    }

    public void deleteListItem() {
        this.messageList.remove(this.deleteItemPosition);
        if (this.messageList.size() == 1 && this.messageList.get(0) == null) {
            showEmptyText(true);
        } else {
            this.messagesAdapter.notifyItemRemoved(this.deleteItemPosition);
            this.messagesAdapter.notifyItemRangeChanged(this.deleteItemPosition, this.messageList.size());
        }
    }

    public abstract String getAnalyticsCategory();

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return null;
    }

    public abstract String getAnalyticsStateName();

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public abstract int getMessageType();

    public abstract String getMessageTypeStr();

    public int getPageIndex() {
        return this.pageIndex;
    }

    public boolean isNeedLoadData() {
        return this.needLoadData;
    }

    public void markMessageRead() {
        View view = this.markReadItemView;
        if (view != null) {
            view.setBackgroundColor(getResources().getColor(com.disney.wdpro.support.R.color.white));
        }
        goToDetailPage();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.messageCenterManager = ((MessageCenterComponentProvider) getActivity().getApplication()).getMessageCenterComponent().getMessageCenterManager();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(R.layout.message_list_fragment, viewGroup, false);
        this.messagesLoader = (Loader) viewInflate.findViewById(R.id.messages_loader);
        this.emptyMessageLayout = (LinearLayout) viewInflate.findViewById(R.id.empty_message_layout);
        this.messageRecyclerView = (RecyclerView) viewInflate.findViewById(R.id.message_recycler_view);
        LineDividerItemDecoration lineDividerItemDecoration = new LineDividerItemDecoration(getContext(), 0, 0);
        lineDividerItemDecoration.getDivider().setColorFilter(getContext().getResources().getColor(com.disney.wdpro.support.R.color.panel_gray), PorterDuff.Mode.SRC_ATOP);
        this.messageRecyclerView.addItemDecoration(lineDividerItemDecoration);
        this.messageRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
        MessagesAdapter messagesAdapter = new MessagesAdapter();
        this.messagesAdapter = messagesAdapter;
        this.messageRecyclerView.setAdapter(messagesAdapter);
        setOnItemClickListener();
        setLoadMoreDataListener();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    public void setNeedLoadData(boolean z) {
        this.needLoadData = z;
    }

    public void setPageIndex(int i) {
        this.pageIndex = i;
    }

    public void setTotalPages(int i) {
        this.totalPages = i;
    }

    public void showLoader(boolean z) {
        Loader loader = this.messagesLoader;
        if (loader == null) {
            return;
        }
        if (z) {
            loader.setVisibility(0);
        } else {
            loader.setVisibility(8);
        }
    }

    public void showMessageList(int i, List<BaseMessageModel> list) {
        if (i == 0 && (list == null || list.isEmpty())) {
            showEmptyText(true);
        } else {
            if (!this.messageList.isEmpty() && this.isLoaderShowing) {
                removeLoadMoreItem(this.messageList.size());
            }
            showEmptyText(false);
            if (i == 0 && this.totalPages == 1) {
                list.add(null);
            }
            this.messagesAdapter.addItems(list);
            this.messagesAdapter.notifyItemInserted(this.messageList.size());
            this.messagesAdapter.loadComplete();
        }
        String analyticsStateName = getAnalyticsStateName();
        if (i == 0) {
            this.analyticsHelper.trackStateWithSTEM(analyticsStateName, getClass().getSimpleName(), Maps.immutableEntry(MessageCenterConstants.STATE_MESSAGE_NUMBER, String.valueOf(this.messageList.size())));
            return;
        }
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        defaultContext.put("link.category", getAnalyticsCategory());
        defaultContext.put(MessageCenterConstants.STATE_LOAD_PAGES, String.valueOf(i + 1));
        defaultContext.put(MessageCenterConstants.STATE_MESSAGE_NUMBER, String.valueOf(this.messageList.size()));
        this.analyticsHelper.trackAction(MessageCenterConstants.ACTION_LOAD_MESSAGE, defaultContext);
    }
}

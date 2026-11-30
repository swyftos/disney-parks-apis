package com.disney.wdpro.zootopia_ui_lib.mailbox;

import android.app.AlertDialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.push.model.PushDeepLinkModel;
import com.disney.wdpro.message_center.MessageCenterConstants;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity;
import com.disney.wdpro.shdr.deeplink.DeeplinkUtil;
import com.disney.wdpro.shdr.deeplink.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.views.SlideRecyclerView;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrDefaultHandlerImpl;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaNavigationEntriesProvider;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaUIComponentProvider;
import com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsBuilder;
import com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsStandardKt;
import com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaUIAnalyticsConstants;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.disney.wdpro.zootopia_ui_lib.base.ZootopiaBaseFragment;
import com.disney.wdpro.zootopia_ui_lib.databinding.ZootopiaFragmentMailboxListBinding;
import com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.OnItemClickLister;
import com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.ZootopiaMailListAdapter;
import com.disney.wdpro.zootopia_ui_lib.mailbox.view.ZootopiaMailBoxRefreshHeader;
import com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel;
import com.disney.wdpro.zootopia_ui_lib.model.ZootopiaErrorBannerModel;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.AppDirectUrl;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ExtraData;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.MailListViewTypeWrapper;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaDeleteMessageModel;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMarkMessageReadModel;
import com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaMailBoxPageType;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 V2\u00020\u0001:\u0001VB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J$\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u0001032\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u001a\u00104\u001a\u00020+2\u0006\u00105\u001a\u00020/2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u00106\u001a\u00020+H\u0016J\b\u00107\u001a\u00020+H\u0016J\b\u00108\u001a\u00020+H\u0002J\b\u00109\u001a\u00020+H\u0002J\b\u0010:\u001a\u00020+H\u0002J\b\u0010;\u001a\u00020+H\u0002J\u001a\u0010<\u001a\u00020+2\u0006\u0010=\u001a\u00020>2\b\b\u0002\u0010?\u001a\u00020@H\u0002J\b\u0010A\u001a\u00020BH\u0002J\u0012\u0010C\u001a\u00020+2\b\b\u0002\u0010D\u001a\u00020EH\u0002J\b\u0010F\u001a\u00020+H\u0002J\u0010\u0010G\u001a\u00020+2\u0006\u0010H\u001a\u00020>H\u0002J\b\u0010I\u001a\u00020+H\u0002J\b\u0010J\u001a\u00020@H\u0002J\u0012\u0010K\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u00020@H\u0002J\b\u0010N\u001a\u00020+H\u0002J\u0018\u0010O\u001a\u00020+2\u0006\u0010P\u001a\u00020@2\u0006\u0010Q\u001a\u00020LH\u0002J\u0012\u0010R\u001a\u00020+2\b\u0010S\u001a\u0004\u0018\u00010)H\u0002J\u0018\u0010T\u001a\u00020+2\u0006\u0010P\u001a\u00020@2\u0006\u0010Q\u001a\u00020LH\u0002J\u0010\u0010U\u001a\u00020+2\u0006\u0010Q\u001a\u00020LH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082D¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/mailbox/ZootopiaMailBoxListFragment;", "Lcom/disney/wdpro/zootopia_ui_lib/base/ZootopiaBaseFragment;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "mailBoxViewModel", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/vm/ZootopiaMailBoxViewModel;", "getMailBoxViewModel", "()Lcom/disney/wdpro/zootopia_ui_lib/mailbox/vm/ZootopiaMailBoxViewModel;", "setMailBoxViewModel", "(Lcom/disney/wdpro/zootopia_ui_lib/mailbox/vm/ZootopiaMailBoxViewModel;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "zidInfoManager", "Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "getZidInfoManager", "()Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "setZidInfoManager", "(Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;)V", "navigationEntryProvider", "Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaNavigationEntriesProvider;", "getNavigationEntryProvider", "()Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaNavigationEntriesProvider;", "setNavigationEntryProvider", "(Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaNavigationEntriesProvider;)V", "mBindingView", "Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaFragmentMailboxListBinding;", "mMailListAdapter", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/ZootopiaMailListAdapter;", "mSourceType", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/ZootopiaMailBoxPageType;", "mBannerDeleteTag", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "showLoading", "dismissLoading", "parseArguments", "initViews", "registerObserver", "initDataListViews", "requestDataList", "isShowLoading", "", "pageIndex", "", "getRefreshPtrHandler", "Lcom/disney/wdpro/support/widget/pull_to_refresh/handler/PtrHandler;", "changeRefreshStatus", "delay", "", "refreshPageAsync", "showEmptyView", "isShow", "addLoadMoreListener", "getMessageListSize", "getMessageForIndex", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel;", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "requestLoadingMoreData", "showDeleteMessageTipsDialog", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "itemData", "deleteListItem", "messageId", "launchDetailPage", "trackItemClick", "Companion", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaMailBoxListFragment extends ZootopiaBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String KEY_SOURCE_TYPE = "key_source_type";

    @Inject
    public ACPUtils acpUtils;
    private ZootopiaFragmentMailboxListBinding mBindingView;
    private ZootopiaMailListAdapter mMailListAdapter;

    @Inject
    public ZootopiaMailBoxViewModel mailBoxViewModel;

    @Inject
    public ZootopiaNavigationEntriesProvider navigationEntryProvider;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Inject
    public ZootopiaZidInfoManager zidInfoManager;
    private ZootopiaMailBoxPageType mSourceType = ZootopiaMailBoxPageType.BROADCAST;
    private final String mBannerDeleteTag = MessageCenterConstants.ERROR_DELETE_MESSAGE;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/mailbox/ZootopiaMailBoxListFragment$Companion;", "", "<init>", "()V", "KEY_SOURCE_TYPE", "", "createFragment", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/ZootopiaMailBoxListFragment;", "sourceType", "Lcom/disney/wdpro/zootopia_ui_lib/ticketlist/ZootopiaMailBoxPageType;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ZootopiaMailBoxListFragment createFragment(ZootopiaMailBoxPageType sourceType) {
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            ZootopiaMailBoxListFragment zootopiaMailBoxListFragment = new ZootopiaMailBoxListFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(ZootopiaMailBoxListFragment.KEY_SOURCE_TYPE, sourceType);
            zootopiaMailBoxListFragment.setArguments(bundle);
            return zootopiaMailBoxListFragment;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ZootopiaMailBoxPageType.values().length];
            try {
                iArr[ZootopiaMailBoxPageType.BROADCAST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ZootopiaMailBoxPageType.COUPON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void addLoadMoreListener() {
        ZootopiaFragmentMailboxListBinding zootopiaFragmentMailboxListBinding = this.mBindingView;
        ZootopiaFragmentMailboxListBinding zootopiaFragmentMailboxListBinding2 = null;
        if (zootopiaFragmentMailboxListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentMailboxListBinding = null;
        }
        RecyclerView.LayoutManager layoutManager = zootopiaFragmentMailboxListBinding.rvMailList.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        final LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        ZootopiaFragmentMailboxListBinding zootopiaFragmentMailboxListBinding3 = this.mBindingView;
        if (zootopiaFragmentMailboxListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
        } else {
            zootopiaFragmentMailboxListBinding2 = zootopiaFragmentMailboxListBinding3;
        }
        zootopiaFragmentMailboxListBinding2.rvMailList.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListFragment.addLoadMoreListener.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                int messageListSize = this.getMessageListSize() - 1;
                if (iFindLastCompletelyVisibleItemPosition != messageListSize || this.getMailBoxViewModel().getIsStartedLoadingMore()) {
                    return;
                }
                ZootopiaMailBoxListItemModel messageForIndex = this.getMessageForIndex(messageListSize);
                if (messageForIndex == null || messageForIndex.getItemViewType() != MailListViewTypeWrapper.Hint.getValue()) {
                    ZootopiaMailBoxListItemModel messageForIndex2 = this.getMessageForIndex(messageListSize);
                    if ((messageForIndex2 == null || messageForIndex2.getItemViewType() != MailListViewTypeWrapper.LoadMore.getValue()) && this.getMailBoxViewModel().isCanLoadMore()) {
                        this.getMailBoxViewModel().setStartedLoadingMore(true);
                        this.getMailBoxViewModel().addLoadingMoreView();
                        int size = this.getMailBoxViewModel().getHistoryMessageList().size() - 1;
                        ZootopiaFragmentMailboxListBinding zootopiaFragmentMailboxListBinding4 = this.mBindingView;
                        if (zootopiaFragmentMailboxListBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
                            zootopiaFragmentMailboxListBinding4 = null;
                        }
                        SlideRecyclerView slideRecyclerView = zootopiaFragmentMailboxListBinding4.rvMailList;
                        if (size < 0) {
                            size = 0;
                        }
                        slideRecyclerView.smoothScrollToPosition(size);
                        this.requestLoadingMoreData();
                    }
                }
            }
        });
    }

    private final void changeRefreshStatus(long delay) {
        ZootopiaFragmentMailboxListBinding zootopiaFragmentMailboxListBinding = this.mBindingView;
        if (zootopiaFragmentMailboxListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentMailboxListBinding = null;
        }
        zootopiaFragmentMailboxListBinding.refreshLayout.postDelayed(new Runnable() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListFragment$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                ZootopiaMailBoxListFragment.changeRefreshStatus$lambda$10(this.f$0);
            }
        }, delay);
    }

    static /* synthetic */ void changeRefreshStatus$default(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 1000;
        }
        zootopiaMailBoxListFragment.changeRefreshStatus(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void changeRefreshStatus$lambda$10(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment) {
        ZootopiaFragmentMailboxListBinding zootopiaFragmentMailboxListBinding = zootopiaMailBoxListFragment.mBindingView;
        if (zootopiaFragmentMailboxListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentMailboxListBinding = null;
        }
        zootopiaFragmentMailboxListBinding.refreshLayout.refreshComplete();
    }

    private final void deleteListItem(String messageId) {
        getMailBoxViewModel().deleteMessage(messageId);
        if (getMailBoxViewModel().getHistoryMessageList().isEmpty()) {
            showEmptyView(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ZootopiaMailBoxListItemModel getMessageForIndex(int index) {
        List<ZootopiaMailBoxListItemModel> historyMessageList = getMailBoxViewModel().getHistoryMessageList();
        if (index >= historyMessageList.size() || index < 0) {
            return null;
        }
        return historyMessageList.get(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getMessageListSize() {
        return getMailBoxViewModel().getHistoryMessageList().size();
    }

    private final PtrHandler getRefreshPtrHandler() {
        return new PtrHandler() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListFragment.getRefreshPtrHandler.1
            @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
            public boolean checkCanDoRefresh(PtrBaseContainer frame, View content, View header) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                Intrinsics.checkNotNullParameter(content, "content");
                Intrinsics.checkNotNullParameter(header, "header");
                return PtrDefaultHandlerImpl.checkContentCanBePulledDown(frame, content, header);
            }

            @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
            public void onRefreshBegin(PtrBaseContainer frame) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                ZootopiaMailBoxListFragment.this.refreshPageAsync();
            }
        };
    }

    private final void initDataListViews() {
        ZootopiaFragmentMailboxListBinding zootopiaFragmentMailboxListBinding = this.mBindingView;
        ZootopiaFragmentMailboxListBinding zootopiaFragmentMailboxListBinding2 = null;
        if (zootopiaFragmentMailboxListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentMailboxListBinding = null;
        }
        zootopiaFragmentMailboxListBinding.rvMailList.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        this.mMailListAdapter = new ZootopiaMailListAdapter();
        ZootopiaFragmentMailboxListBinding zootopiaFragmentMailboxListBinding3 = this.mBindingView;
        if (zootopiaFragmentMailboxListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
        } else {
            zootopiaFragmentMailboxListBinding2 = zootopiaFragmentMailboxListBinding3;
        }
        zootopiaFragmentMailboxListBinding2.rvMailList.setAdapter(this.mMailListAdapter);
        ZootopiaMailListAdapter zootopiaMailListAdapter = this.mMailListAdapter;
        if (zootopiaMailListAdapter != null) {
            zootopiaMailListAdapter.setOnItemClickListener(new OnItemClickLister() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListFragment.initDataListViews.1
                @Override // com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.OnItemClickLister
                public void onItemClick(int position, ZootopiaMailBoxListItemModel itemData) {
                    Intrinsics.checkNotNullParameter(itemData, "itemData");
                    ZootopiaMailBoxListFragment.this.launchDetailPage(position, itemData);
                }

                @Override // com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.OnItemClickLister
                public void onItemDelete(int position, ZootopiaMailBoxListItemModel itemData) {
                    Intrinsics.checkNotNullParameter(itemData, "itemData");
                    ZootopiaMailBoxListFragment.this.showDeleteMessageTipsDialog(position, itemData);
                }
            });
        }
    }

    private final void initViews() {
        ZootopiaMailBoxRefreshHeader zootopiaMailBoxRefreshHeader = new ZootopiaMailBoxRefreshHeader(requireContext());
        ZootopiaFragmentMailboxListBinding zootopiaFragmentMailboxListBinding = this.mBindingView;
        if (zootopiaFragmentMailboxListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentMailboxListBinding = null;
        }
        PtrBaseContainer ptrBaseContainer = zootopiaFragmentMailboxListBinding.refreshLayout;
        ptrBaseContainer.setPtrHandler(getRefreshPtrHandler());
        ptrBaseContainer.addPtrUIHandler(zootopiaMailBoxRefreshHeader);
        ptrBaseContainer.setHeaderView(zootopiaMailBoxRefreshHeader);
        initDataListViews();
        addLoadMoreListener();
        requestDataList$default(this, true, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchDetailPage(int position, ZootopiaMailBoxListItemModel itemData) {
        boolean zIsRead;
        String linkType;
        String link;
        trackItemClick(itemData);
        String link2 = null;
        if (itemData instanceof ZootopiaMailBoxListItemModel.BroadcastModel) {
            ZootopiaMailBoxListItemModel.BroadcastModel broadcastModel = (ZootopiaMailBoxListItemModel.BroadcastModel) itemData;
            zIsRead = broadcastModel.getItemData().isRead();
            AppDirectUrl appDirectUrl = broadcastModel.getItemData().getAppDirectUrl();
            linkType = appDirectUrl != null ? appDirectUrl.getLinkType() : null;
            AppDirectUrl appDirectUrl2 = broadcastModel.getItemData().getAppDirectUrl();
            if (appDirectUrl2 != null) {
                link2 = appDirectUrl2.getLink();
            }
        } else {
            zIsRead = false;
            linkType = "";
            if (itemData instanceof ZootopiaMailBoxListItemModel.CouponModel) {
                ZootopiaMailBoxListItemModel.CouponModel couponModel = (ZootopiaMailBoxListItemModel.CouponModel) itemData;
                boolean zIsRead2 = couponModel.getItemData().isRead();
                AppDirectUrl appDirectUrl3 = couponModel.getItemData().getAppDirectUrl();
                String linkType2 = appDirectUrl3 != null ? appDirectUrl3.getLinkType() : null;
                AppDirectUrl appDirectUrl4 = couponModel.getItemData().getAppDirectUrl();
                if (appDirectUrl4 != null && (link = appDirectUrl4.getLink()) != null) {
                    linkType = link;
                }
                if (StringsKt.contains$default((CharSequence) linkType, (CharSequence) "?", false, 2, (Object) null)) {
                    ExtraData extraData = couponModel.getItemData().getExtraData();
                    String coupon_id = extraData != null ? extraData.getCoupon_id() : null;
                    ExtraData extraData2 = couponModel.getItemData().getExtraData();
                    link2 = linkType + "&ecouponVisualId=" + coupon_id + "&productInstanceId=" + (extraData2 != null ? extraData2.getCoupon_product_code() : null);
                } else {
                    ExtraData extraData3 = couponModel.getItemData().getExtraData();
                    String coupon_id2 = extraData3 != null ? extraData3.getCoupon_id() : null;
                    ExtraData extraData4 = couponModel.getItemData().getExtraData();
                    link2 = linkType + "?ecouponVisualId=" + coupon_id2 + "&productInstanceId=" + (extraData4 != null ? extraData4.getCoupon_product_code() : null);
                }
                zIsRead = zIsRead2;
                linkType = linkType2;
            }
        }
        if (!zIsRead) {
            getMailBoxViewModel().requestMarkMessageRead(itemData.getId());
        }
        if (link2 == null || link2.length() == 0 || linkType == null) {
            return;
        }
        int iHashCode = linkType.hashCode();
        if (iHashCode == -1406187218) {
            if (linkType.equals("Weblink")) {
                DeeplinkUtil.handleWebUrlFlow(getActivity(), link2);
                return;
            }
            return;
        }
        if (iHashCode != -728068074) {
            if (iHashCode == 693877510 && linkType.equals("Deeplink")) {
                Intent intent = new Intent((Context) getActivity(), (Class<?>) DeepLinkDispatcherActivity.class);
                intent.setData(Uri.parse(link2));
                intent.addFlags(268435456);
                ComponentActivity activity = getActivity();
                if (activity != null) {
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            return;
        }
        if (linkType.equals("Hybridlink")) {
            Intent intent2 = new Intent((Context) getActivity(), (Class<?>) DeepLinkDispatcherActivity.class);
            intent2.setData(Uri.parse(requireActivity().getString(R.string.deeplink_shdr_scheme) + "://hybrid"));
            Bundle bundle = new Bundle();
            PushDeepLinkModel pushDeepLinkModel = new PushDeepLinkModel();
            pushDeepLinkModel.setHybridUrl(link2);
            bundle.putSerializable(JPushConstant.DEEPLINK_MODEL, pushDeepLinkModel);
            intent2.putExtras(bundle);
            intent2.addFlags(268435456);
            ComponentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.startActivity(intent2);
            }
        }
    }

    private final void parseArguments() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(KEY_SOURCE_TYPE)) {
            return;
        }
        Serializable serializable = arguments.getSerializable(KEY_SOURCE_TYPE);
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.zootopia_ui_lib.ticketlist.ZootopiaMailBoxPageType");
        this.mSourceType = (ZootopiaMailBoxPageType) serializable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshPageAsync() {
        changeRefreshStatus(0L);
        requestDataList$default(this, false, 0, 2, null);
    }

    private final void registerObserver() {
        ZootopiaMailBoxViewModel mailBoxViewModel = getMailBoxViewModel();
        mailBoxViewModel.getLoadingStatusLiveData().observe(getViewLifecycleOwner(), new ZootopiaMailBoxListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxListFragment.registerObserver$lambda$9$lambda$2(this.f$0, (Boolean) obj);
            }
        }));
        mailBoxViewModel.getMailListLiveData().observe(getViewLifecycleOwner(), new ZootopiaMailBoxListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxListFragment.registerObserver$lambda$9$lambda$4(this.f$0, (List) obj);
            }
        }));
        mailBoxViewModel.getShowEmptyViewLiveData().observe(getViewLifecycleOwner(), new ZootopiaMailBoxListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxListFragment.registerObserver$lambda$9$lambda$5(this.f$0, (Boolean) obj);
            }
        }));
        mailBoxViewModel.getShowBottomErrorTipsLiveData().observe(getViewLifecycleOwner(), new ZootopiaMailBoxListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxListFragment.registerObserver$lambda$9$lambda$6(this.f$0, (ZootopiaErrorBannerModel) obj);
            }
        }));
        mailBoxViewModel.getDeleteMessageLiveData().observe(getViewLifecycleOwner(), new ZootopiaMailBoxListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxListFragment.registerObserver$lambda$9$lambda$7(this.f$0, (ZootopiaDeleteMessageModel) obj);
            }
        }));
        mailBoxViewModel.getMarkMessageReadLiveData().observe(getViewLifecycleOwner(), new ZootopiaMailBoxListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxListFragment.registerObserver$lambda$9$lambda$8(this.f$0, (ZootopiaMarkMessageReadModel) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerObserver$lambda$9$lambda$2(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        zootopiaMailBoxListFragment.showLoading(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerObserver$lambda$9$lambda$4(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment, List list) {
        zootopiaMailBoxListFragment.changeRefreshStatus(0L);
        ZootopiaMailListAdapter zootopiaMailListAdapter = zootopiaMailBoxListFragment.mMailListAdapter;
        if (zootopiaMailListAdapter != null) {
            zootopiaMailListAdapter.submitList(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerObserver$lambda$9$lambda$5(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment, Boolean bool) {
        changeRefreshStatus$default(zootopiaMailBoxListFragment, 0L, 1, null);
        Intrinsics.checkNotNull(bool);
        zootopiaMailBoxListFragment.showEmptyView(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerObserver$lambda$9$lambda$6(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment, ZootopiaErrorBannerModel zootopiaErrorBannerModel) {
        zootopiaMailBoxListFragment.changeRefreshStatus(0L);
        zootopiaMailBoxListFragment.showBottomErrorTips(zootopiaErrorBannerModel.getTitle(), zootopiaErrorBannerModel.getMessage(), zootopiaErrorBannerModel.isAutoClose());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerObserver$lambda$9$lambda$7(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment, ZootopiaDeleteMessageModel zootopiaDeleteMessageModel) {
        if (zootopiaDeleteMessageModel.isSuccess()) {
            zootopiaMailBoxListFragment.deleteListItem(zootopiaDeleteMessageModel.getId());
            MulanBanner.from(zootopiaMailBoxListFragment.getString(com.disney.wdpro.zootopia_ui_lib.R.string.zootopia_mailbox_delete_message_success), zootopiaMailBoxListFragment.mBannerDeleteTag, zootopiaMailBoxListFragment.requireActivity()).setBannerType(MulanBanner.BannerType.SUCCESS).setAutoCancelTime(2000).show();
        } else {
            MulanBanner.from(zootopiaMailBoxListFragment.getString(com.disney.wdpro.zootopia_ui_lib.R.string.zootopia_banner_service_error_deleting_message), zootopiaMailBoxListFragment.mBannerDeleteTag, zootopiaMailBoxListFragment.requireActivity()).setBannerType(MulanBanner.BannerType.ERROR).setAutoCancelTime(2000).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerObserver$lambda$9$lambda$8(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment, ZootopiaMarkMessageReadModel zootopiaMarkMessageReadModel) {
        if (zootopiaMarkMessageReadModel.isSuccess()) {
            zootopiaMailBoxListFragment.getMailBoxViewModel().updateReadStatus(zootopiaMarkMessageReadModel.getId());
        }
        return Unit.INSTANCE;
    }

    private final void requestDataList(boolean isShowLoading, int pageIndex) {
        int i = WhenMappings.$EnumSwitchMapping$0[this.mSourceType.ordinal()];
        if (i == 1) {
            getMailBoxViewModel().requestBroadcastListData(isShowLoading, pageIndex);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            getMailBoxViewModel().requestCouponListData(isShowLoading, pageIndex);
        }
    }

    static /* synthetic */ void requestDataList$default(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        zootopiaMailBoxListFragment.requestDataList(z, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestLoadingMoreData() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ZootopiaMailBoxListFragment.requestLoadingMoreData$lambda$11(this.f$0);
            }
        }, 600L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestLoadingMoreData$lambda$11(ZootopiaMailBoxListFragment zootopiaMailBoxListFragment) {
        zootopiaMailBoxListFragment.requestDataList(false, zootopiaMailBoxListFragment.getMailBoxViewModel().getNextPageIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDeleteMessageTipsDialog(int position, final ZootopiaMailBoxListItemModel itemData) {
        new AlertDialog.Builder(getContext()).setMessage(com.disney.wdpro.zootopia_ui_lib.R.string.zootopia_delete_message_dialog_content).setPositiveButton(com.disney.wdpro.zootopia_ui_lib.R.string.zootopia_mailbox_delete_message_dialog_confirm, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.ZootopiaMailBoxListFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ZootopiaMailBoxListFragment.showDeleteMessageTipsDialog$lambda$12(itemData, this, dialogInterface, i);
            }
        }).setNegativeButton(com.disney.wdpro.support.R.string.dialog_cancel, (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void showDeleteMessageTipsDialog$lambda$12(ZootopiaMailBoxListItemModel zootopiaMailBoxListItemModel, ZootopiaMailBoxListFragment zootopiaMailBoxListFragment, DialogInterface dialogInterface, int i) {
        zootopiaMailBoxListFragment.getMailBoxViewModel().requestDeleteMessage(zootopiaMailBoxListItemModel.getId(), true);
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    private final void showEmptyView(boolean isShow) {
        ZootopiaFragmentMailboxListBinding zootopiaFragmentMailboxListBinding = this.mBindingView;
        if (zootopiaFragmentMailboxListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentMailboxListBinding = null;
        }
        zootopiaFragmentMailboxListBinding.llEmptyView.setVisibility(isShow ? 0 : 8);
    }

    private final void trackItemClick(ZootopiaMailBoxListItemModel itemData) {
        String coupon_name;
        String coupon_id;
        String coupon_product_code;
        String coupon_type;
        String redemption_type;
        String redemption_method;
        if (itemData instanceof ZootopiaMailBoxListItemModel.BroadcastModel) {
            String title = ((ZootopiaMailBoxListItemModel.BroadcastModel) itemData).getItemData().getTitle();
            AnalyticsHelper analyticsHelper = this.analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
            ZootopiaAnalyticsStandardKt.createAnalyticsBuilder(ZootopiaUIAnalyticsConstants.EVENT_ZOOTOPIA_VIEW_MSG_CLICK, analyticsHelper).addZootopiaHubScreenTypeProperty().addPageNameProperty(ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_TOOLS_ZOOTOPIA_HUB_MAILBOX).addZootopiaIDProperty(getZidInfoManager().getZid()).addProperty(ZootopiaUIAnalyticsConstants.PROPERTY_KEY_CONTENT_NAME, title).track();
            return;
        }
        if (itemData instanceof ZootopiaMailBoxListItemModel.CouponModel) {
            ExtraData extraData = ((ZootopiaMailBoxListItemModel.CouponModel) itemData).getItemData().getExtraData();
            AnalyticsHelper analyticsHelper2 = this.analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(analyticsHelper2, "analyticsHelper");
            ZootopiaAnalyticsBuilder zootopiaAnalyticsBuilderAddZootopiaIDProperty = ZootopiaAnalyticsStandardKt.createAnalyticsBuilder(ZootopiaUIAnalyticsConstants.EVENT_ZOOTOPIA_VIEW_COUPON_CLICK, analyticsHelper2).addZootopiaHubScreenTypeProperty().addPageNameProperty(ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_TOOLS_ZOOTOPIA_HUB_MAILBOX).addZootopiaIDProperty(getZidInfoManager().getZid());
            String str = "";
            if (extraData == null || (coupon_name = extraData.getCoupon_name()) == null) {
                coupon_name = "";
            }
            ZootopiaAnalyticsBuilder zootopiaAnalyticsBuilderAddProperty = zootopiaAnalyticsBuilderAddZootopiaIDProperty.addProperty(ZootopiaUIAnalyticsConstants.PROPERTY_KEY_COUPON_NAME, coupon_name);
            if (extraData == null || (coupon_id = extraData.getCoupon_id()) == null) {
                coupon_id = "";
            }
            ZootopiaAnalyticsBuilder zootopiaAnalyticsBuilderAddProperty2 = zootopiaAnalyticsBuilderAddProperty.addProperty(ZootopiaUIAnalyticsConstants.PROPERTY_KEY_COUPON_ID, coupon_id);
            if (extraData == null || (coupon_product_code = extraData.getCoupon_product_code()) == null) {
                coupon_product_code = "";
            }
            ZootopiaAnalyticsBuilder zootopiaAnalyticsBuilderAddProperty3 = zootopiaAnalyticsBuilderAddProperty2.addProperty(ZootopiaUIAnalyticsConstants.PROPERTY_KEY_COUPON_PRODUCT_CODE, coupon_product_code);
            if (extraData == null || (coupon_type = extraData.getCoupon_type()) == null) {
                coupon_type = "";
            }
            ZootopiaAnalyticsBuilder zootopiaAnalyticsBuilderAddProperty4 = zootopiaAnalyticsBuilderAddProperty3.addProperty(ZootopiaUIAnalyticsConstants.PROPERTY_KEY_COUPON_TYPE, coupon_type);
            if (extraData == null || (redemption_type = extraData.getRedemption_type()) == null) {
                redemption_type = "";
            }
            ZootopiaAnalyticsBuilder zootopiaAnalyticsBuilderAddProperty5 = zootopiaAnalyticsBuilderAddProperty4.addProperty(ZootopiaUIAnalyticsConstants.PROPERTY_KEY_REDEMPTION_TYPE, redemption_type);
            if (extraData != null && (redemption_method = extraData.getRedemption_method()) != null) {
                str = redemption_method;
            }
            zootopiaAnalyticsBuilderAddProperty5.addProperty(ZootopiaUIAnalyticsConstants.PROPERTY_KEY_REDEMPTION_METHOD, str).track();
        }
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.base.ZootopiaBaseFragment
    public void dismissLoading() {
        ZootopiaFragmentMailboxListBinding zootopiaFragmentMailboxListBinding = this.mBindingView;
        if (zootopiaFragmentMailboxListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentMailboxListBinding = null;
        }
        zootopiaFragmentMailboxListBinding.loader.setVisibility(8);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.base.ZootopiaBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final ZootopiaMailBoxViewModel getMailBoxViewModel() {
        ZootopiaMailBoxViewModel zootopiaMailBoxViewModel = this.mailBoxViewModel;
        if (zootopiaMailBoxViewModel != null) {
            return zootopiaMailBoxViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mailBoxViewModel");
        return null;
    }

    public final ZootopiaNavigationEntriesProvider getNavigationEntryProvider() {
        ZootopiaNavigationEntriesProvider zootopiaNavigationEntriesProvider = this.navigationEntryProvider;
        if (zootopiaNavigationEntriesProvider != null) {
            return zootopiaNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntryProvider");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final ZootopiaZidInfoManager getZidInfoManager() {
        ZootopiaZidInfoManager zootopiaZidInfoManager = this.zidInfoManager;
        if (zootopiaZidInfoManager != null) {
            return zootopiaZidInfoManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("zidInfoManager");
        return null;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.base.ZootopiaBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.zootopia_ui_lib.ZootopiaUIComponentProvider");
        ((ZootopiaUIComponentProvider) application).getZootopiaUIComponent().inject(this);
        setMailBoxViewModel((ZootopiaMailBoxViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(ZootopiaMailBoxViewModel.class));
        parseArguments();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ZootopiaFragmentMailboxListBinding zootopiaFragmentMailboxListBindingInflate = ZootopiaFragmentMailboxListBinding.inflate(inflater, container, false);
        this.mBindingView = zootopiaFragmentMailboxListBindingInflate;
        if (zootopiaFragmentMailboxListBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentMailboxListBindingInflate = null;
        }
        ConstraintLayout root = zootopiaFragmentMailboxListBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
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

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initViews();
        registerObserver();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setMailBoxViewModel(ZootopiaMailBoxViewModel zootopiaMailBoxViewModel) {
        Intrinsics.checkNotNullParameter(zootopiaMailBoxViewModel, "<set-?>");
        this.mailBoxViewModel = zootopiaMailBoxViewModel;
    }

    public final void setNavigationEntryProvider(ZootopiaNavigationEntriesProvider zootopiaNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(zootopiaNavigationEntriesProvider, "<set-?>");
        this.navigationEntryProvider = zootopiaNavigationEntriesProvider;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    public final void setZidInfoManager(ZootopiaZidInfoManager zootopiaZidInfoManager) {
        Intrinsics.checkNotNullParameter(zootopiaZidInfoManager, "<set-?>");
        this.zidInfoManager = zootopiaZidInfoManager;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.base.ZootopiaBaseFragment
    public void showLoading() {
        ZootopiaFragmentMailboxListBinding zootopiaFragmentMailboxListBinding = this.mBindingView;
        if (zootopiaFragmentMailboxListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBindingView");
            zootopiaFragmentMailboxListBinding = null;
        }
        zootopiaFragmentMailboxListBinding.loader.setVisibility(0);
    }
}

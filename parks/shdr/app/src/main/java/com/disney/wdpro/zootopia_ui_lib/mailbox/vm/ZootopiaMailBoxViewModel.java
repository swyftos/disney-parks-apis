package com.disney.wdpro.zootopia_ui_lib.mailbox.vm;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.zootopia_ui_lib.R;
import com.disney.wdpro.zootopia_ui_lib.acp.ZootopiaExpansionAcpUtils;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import com.disney.wdpro.zootopia_ui_lib.http.mailbox.ZootopiaMailboxApi;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.MailListViewTypeWrapper;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaDeleteMessageModel;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaDeleteMessageResponse;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailboxListResponse;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailboxMessageModel;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMarkMessageReadModel;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMessageMarkReadResponse;
import com.disney.wdpro.zootopia_ui_lib.vm.ZootopiaBaseViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0007\u0018\u0000 L2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001LB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0,J\f\u0010-\u001a\b\u0012\u0004\u0012\u00020$0,J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020(0,J\u0016\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u000fJ\u0016\u00103\u001a\u0002002\u0006\u00101\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u000fJ\u0016\u00104\u001a\u0002002\u0006\u00105\u001a\u0002062\u0006\u00101\u001a\u00020\u0012J\u000e\u00107\u001a\u0002002\u0006\u00105\u001a\u000206J\u0010\u00108\u001a\u0002002\b\u00109\u001a\u0004\u0018\u000106J \u0010:\u001a\u0002002\u0006\u00101\u001a\u00020\u00122\u0006\u0010;\u001a\u0002062\u0006\u00102\u001a\u00020\u000fH\u0002J\u0018\u0010<\u001a\u0002002\u0006\u0010=\u001a\u00020>2\u0006\u0010;\u001a\u000206H\u0002J\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\u0010\u0010@\u001a\u0002002\b\u00105\u001a\u0004\u0018\u000106J\u0006\u0010A\u001a\u00020\u0012J\u0006\u0010B\u001a\u00020\u000fJ\u0006\u0010C\u001a\u000200J\u001e\u0010D\u001a\u0002002\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001f0F2\u0006\u0010;\u001a\u000206H\u0002J\b\u0010G\u001a\u000200H\u0002J\u0018\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e*\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0016\u0010I\u001a\u0002002\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\n\u0010K\u001a\u0004\u0018\u000106H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R'\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b \u0010!R!\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b%\u0010!R!\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001b\u001a\u0004\b)\u0010!¨\u0006M"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/mailbox/vm/ZootopiaMailBoxViewModel;", "Lcom/disney/wdpro/zootopia_ui_lib/vm/ZootopiaBaseViewModel;", "Lcom/disney/wdpro/zootopia_ui_lib/http/mailbox/ZootopiaMailboxApi;", "context", "Landroid/app/Application;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "apiClient", "zidInfoManager", "Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "<init>", "(Landroid/app/Application;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/zootopia_ui_lib/http/mailbox/ZootopiaMailboxApi;Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;)V", "mTotalPages", "", "mCurrentPageIndex", "isStartedLoadingMore", "", "()Z", "setStartedLoadingMore", "(Z)V", "mMailBoxAcp", "Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$MailBoxAcp;", "getMMailBoxAcp", "()Lcom/disney/wdpro/zootopia_ui_lib/acp/ZootopiaExpansionAcpUtils$MailBoxAcp;", "mMailBoxAcp$delegate", "Lkotlin/Lazy;", "_messageList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel;", "get_messageList", "()Landroidx/lifecycle/MutableLiveData;", "_messageList$delegate", "_deleteMessage", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaDeleteMessageModel;", "get_deleteMessage", "_deleteMessage$delegate", "_markMessageRead", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMarkMessageReadModel;", "get_markMessageRead", "_markMessageRead$delegate", "getMailListLiveData", "Landroidx/lifecycle/LiveData;", "getDeleteMessageLiveData", "getMarkMessageReadLiveData", "requestBroadcastListData", "", "isShowLoading", "pageIndex", "requestCouponListData", "requestDeleteMessage", "messageId", "", "requestMarkMessageRead", "updateReadStatus", "id", "sendRequest", "messageType", "parseResponse", "response", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailboxListResponse;", "getHistoryMessageList", "deleteMessage", "isCanLoadMore", "getNextPageIndex", "addLoadingMoreView", "addFooterData", "itemModelList", "", "loadMoreComplete", "removeLoadMoreData", "syncMessageList", "messageList", "getSpeciesClawUrl", "Companion", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaMailBoxViewModel extends ZootopiaBaseViewModel<ZootopiaMailboxApi> {
    public static final String MESSAGE_TYPE_BROADCAST = "zootopiainbox";
    public static final String MESSAGE_TYPE_COUPON = "zootopiaecoupon";

    /* JADX INFO: renamed from: _deleteMessage$delegate, reason: from kotlin metadata */
    private final Lazy _deleteMessage;

    /* JADX INFO: renamed from: _markMessageRead$delegate, reason: from kotlin metadata */
    private final Lazy _markMessageRead;

    /* JADX INFO: renamed from: _messageList$delegate, reason: from kotlin metadata */
    private final Lazy _messageList;
    private final ACPUtils acpUtils;
    private final ZootopiaMailboxApi apiClient;
    private final AuthenticationManager authenticationManager;
    private final Application context;
    private boolean isStartedLoadingMore;
    private int mCurrentPageIndex;

    /* JADX INFO: renamed from: mMailBoxAcp$delegate, reason: from kotlin metadata */
    private final Lazy mMailBoxAcp;
    private int mTotalPages;
    private final ZootopiaZidInfoManager zidInfoManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ZootopiaMailBoxViewModel(Application context, ACPUtils acpUtils, AuthenticationManager authenticationManager, ZootopiaMailboxApi apiClient, ZootopiaZidInfoManager zidInfoManager) {
        super(apiClient);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(zidInfoManager, "zidInfoManager");
        this.context = context;
        this.acpUtils = acpUtils;
        this.authenticationManager = authenticationManager;
        this.apiClient = apiClient;
        this.zidInfoManager = zidInfoManager;
        this.mMailBoxAcp = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ZootopiaMailBoxViewModel.mMailBoxAcp_delegate$lambda$0(this.f$0);
            }
        });
        this._messageList = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ZootopiaMailBoxViewModel._messageList_delegate$lambda$1();
            }
        });
        this._deleteMessage = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ZootopiaMailBoxViewModel._deleteMessage_delegate$lambda$2();
            }
        });
        this._markMessageRead = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ZootopiaMailBoxViewModel._markMessageRead_delegate$lambda$3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData _deleteMessage_delegate$lambda$2() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData _markMessageRead_delegate$lambda$3() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData _messageList_delegate$lambda$1() {
        return new MutableLiveData();
    }

    private final void addFooterData(List<ZootopiaMailBoxListItemModel> itemModelList, String messageType) {
        if (getNextPageIndex() >= this.mTotalPages) {
            itemModelList.add(new ZootopiaMailBoxListItemModel.HintModel("-1", messageType));
        }
    }

    private final ZootopiaExpansionAcpUtils.MailBoxAcp getMMailBoxAcp() {
        return (ZootopiaExpansionAcpUtils.MailBoxAcp) this.mMailBoxAcp.getValue();
    }

    private final String getSpeciesClawUrl() {
        return getMMailBoxAcp().getMailBoxSpeciesClaw(this.zidInfoManager.getSpeciesShortName());
    }

    private final MutableLiveData get_deleteMessage() {
        return (MutableLiveData) this._deleteMessage.getValue();
    }

    private final MutableLiveData get_markMessageRead() {
        return (MutableLiveData) this._markMessageRead.getValue();
    }

    private final MutableLiveData get_messageList() {
        return (MutableLiveData) this._messageList.getValue();
    }

    private final void loadMoreComplete() {
        this.isStartedLoadingMore = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZootopiaExpansionAcpUtils.MailBoxAcp mMailBoxAcp_delegate$lambda$0(ZootopiaMailBoxViewModel zootopiaMailBoxViewModel) {
        return new ZootopiaExpansionAcpUtils.MailBoxAcp(zootopiaMailBoxViewModel.acpUtils);
    }

    private final void parseResponse(ZootopiaMailboxListResponse response, String messageType) {
        List<ZootopiaMailboxMessageModel> list;
        ZootopiaMailboxListResponse data = response.getData();
        List<ZootopiaMailboxMessageModel> list2 = data != null ? data.getList() : null;
        ZootopiaMailboxListResponse data2 = response.getData();
        this.mCurrentPageIndex = data2 != null ? data2.getPageIndex() : 0;
        ZootopiaMailboxListResponse data3 = response.getData();
        this.mTotalPages = data3 != null ? data3.getTotalPages() : 0;
        if (this.mCurrentPageIndex == 0 && ((list = list2) == null || list.isEmpty())) {
            syncMessageList(CollectionsKt.emptyList());
            showEmptyView(true);
            return;
        }
        showEmptyView(false);
        ArrayList arrayList = new ArrayList();
        String speciesClawUrl = getSpeciesClawUrl();
        if (list2 != null) {
            for (ZootopiaMailboxMessageModel zootopiaMailboxMessageModel : list2) {
                zootopiaMailboxMessageModel.setSpeciesClaw(speciesClawUrl);
                if (Intrinsics.areEqual(messageType, MESSAGE_TYPE_BROADCAST)) {
                    String id = zootopiaMailboxMessageModel.getId();
                    arrayList.add(new ZootopiaMailBoxListItemModel.BroadcastModel(id != null ? id : "", zootopiaMailboxMessageModel));
                } else if (Intrinsics.areEqual(messageType, MESSAGE_TYPE_COUPON)) {
                    String id2 = zootopiaMailboxMessageModel.getId();
                    arrayList.add(new ZootopiaMailBoxListItemModel.CouponModel(id2 != null ? id2 : "", zootopiaMailboxMessageModel));
                }
            }
        }
        if (this.mCurrentPageIndex == 0) {
            addFooterData(arrayList, messageType);
            syncMessageList(CollectionsKt.toList(arrayList));
            return;
        }
        List<ZootopiaMailBoxListItemModel> historyMessageList = getHistoryMessageList();
        if (!historyMessageList.isEmpty()) {
            arrayList.addAll(0, removeLoadMoreData(historyMessageList));
        }
        addFooterData(arrayList, messageType);
        syncMessageList(CollectionsKt.toList(arrayList));
        loadMoreComplete();
    }

    private final List<ZootopiaMailBoxListItemModel> removeLoadMoreData(List<? extends ZootopiaMailBoxListItemModel> list) {
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        int size = mutableList.size() - 1;
        if (((ZootopiaMailBoxListItemModel) mutableList.get(size)).getItemViewType() == MailListViewTypeWrapper.LoadMore.getValue()) {
            mutableList.remove(size);
        }
        return CollectionsKt.toList(mutableList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZootopiaDeleteMessageResponse requestDeleteMessage$lambda$4(String str, ZootopiaMailboxApi it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.deleteMessage(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestDeleteMessage$lambda$5(ZootopiaMailBoxViewModel zootopiaMailBoxViewModel, String str, ZootopiaDeleteMessageResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getStatus(), "0")) {
            zootopiaMailBoxViewModel.get_deleteMessage().setValue(new ZootopiaDeleteMessageModel(str, true));
        } else {
            zootopiaMailBoxViewModel.get_deleteMessage().setValue(new ZootopiaDeleteMessageModel(str, false));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestDeleteMessage$lambda$6(ZootopiaMailBoxViewModel zootopiaMailBoxViewModel, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ZootopiaBaseViewModel.showBottomErrorBanner$default(zootopiaMailBoxViewModel, zootopiaMailBoxViewModel.context.getResources().getString(R.string.zootopia_banner_service_error_retry_right_now), null, false, 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZootopiaMessageMarkReadResponse requestMarkMessageRead$lambda$7(String str, ZootopiaMailboxApi it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.markMessageRead(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestMarkMessageRead$lambda$8(ZootopiaMailBoxViewModel zootopiaMailBoxViewModel, String str, ZootopiaMessageMarkReadResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getStatus(), "0")) {
            zootopiaMailBoxViewModel.get_markMessageRead().setValue(new ZootopiaMarkMessageReadModel(str, true));
        } else {
            zootopiaMailBoxViewModel.get_markMessageRead().setValue(new ZootopiaMarkMessageReadModel(str, false));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestMarkMessageRead$lambda$9(ZootopiaMailBoxViewModel zootopiaMailBoxViewModel, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ZootopiaBaseViewModel.showBottomErrorBanner$default(zootopiaMailBoxViewModel, zootopiaMailBoxViewModel.context.getResources().getString(R.string.zootopia_banner_service_error_retry_right_now), null, false, 6, null);
        return Unit.INSTANCE;
    }

    private final void sendRequest(boolean isShowLoading, final String messageType, final int pageIndex) {
        executeHttp(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxViewModel.sendRequest$lambda$11(messageType, pageIndex, (ZootopiaMailboxApi) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxViewModel.sendRequest$lambda$12(this.f$0, messageType, (ZootopiaMailboxListResponse) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxViewModel.sendRequest$lambda$13(this.f$0, (Throwable) obj);
            }
        }, Boolean.valueOf(isShowLoading));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZootopiaMailboxListResponse sendRequest$lambda$11(String str, int i, ZootopiaMailboxApi it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.requestMailboxList(str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendRequest$lambda$12(ZootopiaMailBoxViewModel zootopiaMailBoxViewModel, String str, ZootopiaMailboxListResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        zootopiaMailBoxViewModel.parseResponse(it, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendRequest$lambda$13(ZootopiaMailBoxViewModel zootopiaMailBoxViewModel, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ZootopiaBaseViewModel.showBottomErrorBanner$default(zootopiaMailBoxViewModel, zootopiaMailBoxViewModel.context.getResources().getString(R.string.zootopia_banner_service_error_retry_right_now), null, false, 6, null);
        return Unit.INSTANCE;
    }

    private final void syncMessageList(List<? extends ZootopiaMailBoxListItemModel> messageList) {
        get_messageList().setValue(messageList);
    }

    public final void addLoadingMoreView() {
        List<? extends ZootopiaMailBoxListItemModel> mutableList = CollectionsKt.toMutableList((Collection) getHistoryMessageList());
        mutableList.add(new ZootopiaMailBoxListItemModel.LoadMoreModel("-2"));
        syncMessageList(mutableList);
    }

    public final void deleteMessage(String messageId) {
        List arrayList;
        List list = (List) get_messageList().getValue();
        if (list == null || (arrayList = CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList();
        }
        List list2 = arrayList;
        int i = 0;
        int i2 = -1;
        for (Object obj : list2) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((ZootopiaMailBoxListItemModel) obj).getId(), messageId)) {
                i2 = i;
            }
            i = i3;
        }
        if (i2 > -1) {
            arrayList.remove(i2);
        }
        syncMessageList(CollectionsKt.toList(list2));
    }

    public final LiveData getDeleteMessageLiveData() {
        return get_deleteMessage();
    }

    public final List<ZootopiaMailBoxListItemModel> getHistoryMessageList() {
        List<ZootopiaMailBoxListItemModel> list = (List) get_messageList().getValue();
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final LiveData getMailListLiveData() {
        return get_messageList();
    }

    public final LiveData getMarkMessageReadLiveData() {
        return get_markMessageRead();
    }

    public final int getNextPageIndex() {
        return this.mCurrentPageIndex + 1;
    }

    public final boolean isCanLoadMore() {
        return getNextPageIndex() < this.mTotalPages;
    }

    /* JADX INFO: renamed from: isStartedLoadingMore, reason: from getter */
    public final boolean getIsStartedLoadingMore() {
        return this.isStartedLoadingMore;
    }

    public final void requestBroadcastListData(boolean isShowLoading, int pageIndex) {
        sendRequest(isShowLoading, MESSAGE_TYPE_BROADCAST, pageIndex);
    }

    public final void requestCouponListData(boolean isShowLoading, int pageIndex) {
        sendRequest(isShowLoading, MESSAGE_TYPE_COUPON, pageIndex);
    }

    public final void requestDeleteMessage(final String messageId, boolean isShowLoading) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        executeHttp(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxViewModel.requestDeleteMessage$lambda$4(messageId, (ZootopiaMailboxApi) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxViewModel.requestDeleteMessage$lambda$5(this.f$0, messageId, (ZootopiaDeleteMessageResponse) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxViewModel.requestDeleteMessage$lambda$6(this.f$0, (Throwable) obj);
            }
        }, Boolean.valueOf(isShowLoading));
    }

    public final void requestMarkMessageRead(final String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        executeHttp(new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxViewModel.requestMarkMessageRead$lambda$7(messageId, (ZootopiaMailboxApi) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxViewModel.requestMarkMessageRead$lambda$8(this.f$0, messageId, (ZootopiaMessageMarkReadResponse) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaMailBoxViewModel.requestMarkMessageRead$lambda$9(this.f$0, (Throwable) obj);
            }
        }, Boolean.FALSE);
    }

    public final void setStartedLoadingMore(boolean z) {
        this.isStartedLoadingMore = z;
    }

    public final void updateReadStatus(String id) {
        int i;
        if (id == null || id.length() == 0) {
            return;
        }
        List list = (List) get_messageList().getValue();
        List mutableList = list != null ? CollectionsKt.toMutableList((Collection) list) : null;
        if (mutableList != null) {
            int i2 = 0;
            i = -1;
            for (Object obj : mutableList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((ZootopiaMailBoxListItemModel) obj).getId(), id)) {
                    i = i2;
                }
                i2 = i3;
            }
        } else {
            i = -1;
        }
        if (i > -1) {
            Intrinsics.checkNotNull(mutableList);
            ZootopiaMailBoxListItemModel zootopiaMailBoxListItemModel = (ZootopiaMailBoxListItemModel) mutableList.get(i);
            if (zootopiaMailBoxListItemModel instanceof ZootopiaMailBoxListItemModel.BroadcastModel) {
                ZootopiaMailBoxListItemModel.BroadcastModel broadcastModel = (ZootopiaMailBoxListItemModel.BroadcastModel) zootopiaMailBoxListItemModel;
                mutableList.set(i, ZootopiaMailBoxListItemModel.BroadcastModel.copy$default(broadcastModel, null, ZootopiaMailboxMessageModel.copy$default(broadcastModel.getItemData(), null, true, null, null, null, null, null, null, null, 509, null), 1, null));
            } else if (zootopiaMailBoxListItemModel instanceof ZootopiaMailBoxListItemModel.CouponModel) {
                ZootopiaMailBoxListItemModel.CouponModel couponModel = (ZootopiaMailBoxListItemModel.CouponModel) zootopiaMailBoxListItemModel;
                mutableList.set(i, ZootopiaMailBoxListItemModel.CouponModel.copy$default(couponModel, null, ZootopiaMailboxMessageModel.copy$default(couponModel.getItemData(), null, true, null, null, null, null, null, null, null, 509, null), 1, null));
            }
            syncMessageList(CollectionsKt.toList(mutableList));
        }
    }
}

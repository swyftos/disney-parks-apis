package com.disney.wdpro.zootopia_ui_lib.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.zootopia_ui_lib.model.ZootopiaErrorBannerModel;
import com.disney.wdpro.zootopia_ui_lib.standard.ZootopiaHttpStandardKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\u000b\u0010\tJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0006¢\u0006\u0004\b\r\u0010\tJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\u000e\u0010\tJe\u0010\u0017\u001a\u00020\u0012\"\u0004\b\u0001\u0010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00102\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00102\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010\"\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010!\u001a\u00020\nH\u0004¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\nH\u0004¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010)R!\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R!\u00102\u001a\b\u0012\u0004\u0012\u00020\n0*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b1\u0010.R!\u00105\u001a\b\u0012\u0004\u0012\u00020\f0*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010,\u001a\u0004\b4\u0010.R!\u00108\u001a\b\u0012\u0004\u0012\u00020\n0*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u0010.¨\u00069"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/vm/ZootopiaBaseViewModel;", "C", "Landroidx/lifecycle/ViewModel;", "clientApi", "<init>", "(Ljava/lang/Object;)V", "Landroidx/lifecycle/LiveData;", "", "getShowToastLiveData", "()Landroidx/lifecycle/LiveData;", "", "getLoadingStatusLiveData", "Lcom/disney/wdpro/zootopia_ui_lib/model/ZootopiaErrorBannerModel;", "getShowBottomErrorTipsLiveData", "getShowEmptyViewLiveData", "T", "Lkotlin/Function1;", "block", "", "onResult", "", "onError", "isShowLoading", "executeHttp", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/Boolean;)V", "showLoading", "()V", "dismissLoading", "hintContent", "showToast", "(Ljava/lang/String;)V", "message", "title", "isAutoClose", "showBottomErrorBanner", "(Ljava/lang/String;Ljava/lang/String;Z)V", "isShow", "showEmptyView", "(Z)V", "Ljava/lang/Object;", "getClientApi", "()Ljava/lang/Object;", "Landroidx/lifecycle/MutableLiveData;", "_showToast$delegate", "Lkotlin/Lazy;", "get_showToast", "()Landroidx/lifecycle/MutableLiveData;", "_showToast", "_loadingStatus$delegate", "get_loadingStatus", "_loadingStatus", "_showBottomErrorBanner$delegate", "get_showBottomErrorBanner", "_showBottomErrorBanner", "_showEmptyView$delegate", "get_showEmptyView", "_showEmptyView", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ZootopiaBaseViewModel<C> extends ViewModel {
    private final C clientApi;

    /* JADX INFO: renamed from: _showToast$delegate, reason: from kotlin metadata */
    private final Lazy _showToast = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.vm.ZootopiaBaseViewModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return ZootopiaBaseViewModel._showToast_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: _loadingStatus$delegate, reason: from kotlin metadata */
    private final Lazy _loadingStatus = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.vm.ZootopiaBaseViewModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return ZootopiaBaseViewModel._loadingStatus_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: _showBottomErrorBanner$delegate, reason: from kotlin metadata */
    private final Lazy _showBottomErrorBanner = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.vm.ZootopiaBaseViewModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return ZootopiaBaseViewModel._showBottomErrorBanner_delegate$lambda$2();
        }
    });

    /* JADX INFO: renamed from: _showEmptyView$delegate, reason: from kotlin metadata */
    private final Lazy _showEmptyView = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.vm.ZootopiaBaseViewModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return ZootopiaBaseViewModel._showEmptyView_delegate$lambda$3();
        }
    });

    public ZootopiaBaseViewModel(C c) {
        this.clientApi = c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData _loadingStatus_delegate$lambda$1() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData _showBottomErrorBanner_delegate$lambda$2() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData _showEmptyView_delegate$lambda$3() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData _showToast_delegate$lambda$0() {
        return new MutableLiveData();
    }

    public static /* synthetic */ void executeHttp$default(ZootopiaBaseViewModel zootopiaBaseViewModel, Function1 function1, Function1 function2, Function1 function3, Boolean bool, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeHttp");
        }
        if ((i & 2) != 0) {
            function2 = null;
        }
        if ((i & 4) != 0) {
            function3 = null;
        }
        if ((i & 8) != 0) {
            bool = Boolean.FALSE;
        }
        zootopiaBaseViewModel.executeHttp(function1, function2, function3, bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object executeHttp$lambda$4(Function1 function1, ZootopiaBaseViewModel zootopiaBaseViewModel) {
        return function1.invoke(zootopiaBaseViewModel.clientApi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executeHttp$lambda$5(Boolean bool, ZootopiaBaseViewModel zootopiaBaseViewModel) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            zootopiaBaseViewModel.showLoading();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executeHttp$lambda$6(Boolean bool, ZootopiaBaseViewModel zootopiaBaseViewModel) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            zootopiaBaseViewModel.dismissLoading();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executeHttp$lambda$7(Function1 function1, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (function1 != null) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executeHttp$lambda$8(Function1 function1, Object obj) {
        if (function1 != null) {
            function1.invoke(obj);
        }
        return Unit.INSTANCE;
    }

    private final MutableLiveData get_loadingStatus() {
        return (MutableLiveData) this._loadingStatus.getValue();
    }

    private final MutableLiveData get_showBottomErrorBanner() {
        return (MutableLiveData) this._showBottomErrorBanner.getValue();
    }

    private final MutableLiveData get_showEmptyView() {
        return (MutableLiveData) this._showEmptyView.getValue();
    }

    private final MutableLiveData get_showToast() {
        return (MutableLiveData) this._showToast.getValue();
    }

    public static /* synthetic */ void showBottomErrorBanner$default(ZootopiaBaseViewModel zootopiaBaseViewModel, String str, String str2, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showBottomErrorBanner");
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            z = true;
        }
        zootopiaBaseViewModel.showBottomErrorBanner(str, str2, z);
    }

    protected final void dismissLoading() {
        get_loadingStatus().setValue(Boolean.FALSE);
    }

    protected <T> void executeHttp(final Function1 block, final Function1 onResult, final Function1 onError, final Boolean isShowLoading) {
        Intrinsics.checkNotNullParameter(block, "block");
        ZootopiaHttpStandardKt.sendRequest(ZootopiaHttpStandardKt.createRequestFlow(new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.vm.ZootopiaBaseViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ZootopiaBaseViewModel.executeHttp$lambda$4(block, this);
            }
        }), ViewModelKt.getViewModelScope(this), new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.vm.ZootopiaBaseViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ZootopiaBaseViewModel.executeHttp$lambda$5(isShowLoading, this);
            }
        }, new Function0() { // from class: com.disney.wdpro.zootopia_ui_lib.vm.ZootopiaBaseViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ZootopiaBaseViewModel.executeHttp$lambda$6(isShowLoading, this);
            }
        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.vm.ZootopiaBaseViewModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaBaseViewModel.executeHttp$lambda$7(onError, (Throwable) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.zootopia_ui_lib.vm.ZootopiaBaseViewModel$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ZootopiaBaseViewModel.executeHttp$lambda$8(onResult, obj);
            }
        });
    }

    public final C getClientApi() {
        return this.clientApi;
    }

    public final LiveData getLoadingStatusLiveData() {
        return get_loadingStatus();
    }

    public final LiveData getShowBottomErrorTipsLiveData() {
        return get_showBottomErrorBanner();
    }

    public final LiveData getShowEmptyViewLiveData() {
        return get_showEmptyView();
    }

    public final LiveData getShowToastLiveData() {
        return get_showToast();
    }

    protected final void showBottomErrorBanner(String message, String title, boolean isAutoClose) {
        if (message == null || message.length() == 0) {
            return;
        }
        get_showBottomErrorBanner().setValue(new ZootopiaErrorBannerModel(title, message, isAutoClose));
    }

    protected final void showEmptyView(boolean isShow) {
        get_showEmptyView().setValue(Boolean.valueOf(isShow));
    }

    protected final void showLoading() {
        get_loadingStatus().setValue(Boolean.TRUE);
    }

    protected final void showToast(String hintContent) {
        Intrinsics.checkNotNullParameter(hintContent, "hintContent");
        get_showToast().setValue(hintContent);
    }
}

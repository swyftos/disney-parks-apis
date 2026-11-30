package com.disney.wdpro.sag.find_merchandise.presentation;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012B\u0010\u0007\u001a>\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00060\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u0004J\u0006\u0010\u0017\u001a\u00020\u0006J\u0006\u0010\u0018\u001a\u00020\u0006J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RJ\u0010\u0007\u001a>\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseErrorCoordinator;", "", "canHandle", "Lkotlin/Function0;", "", "blankWebView", "", "showBanner", "Lkotlin/Function2;", "Lkotlin/ParameterName;", ServicesConstants.NAME, "onRetry", "onDismiss", "setBackCallbackEnabled", "Lkotlin/Function1;", "reload", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", ServicesConstants.VALUE, "isErrorBannerShown", "()Z", "onError", "loadBlankPage", "onReady", "reset", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class FindMerchandiseErrorCoordinator {
    public static final int $stable = 8;

    @NotNull
    private final Function0<Unit> blankWebView;

    @NotNull
    private final Function0<Boolean> canHandle;
    private boolean isErrorBannerShown;

    @NotNull
    private final Function0<Unit> reload;

    @NotNull
    private final Function1<Boolean, Unit> setBackCallbackEnabled;

    @NotNull
    private final Function2<Function0<Unit>, Function0<Unit>, Unit> showBanner;

    /* JADX INFO: renamed from: com.disney.wdpro.sag.find_merchandise.presentation.FindMerchandiseErrorCoordinator$onError$1, reason: invalid class name */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass1(Object obj) {
            super(0, obj, FindMerchandiseErrorCoordinator.class, "onRetry", "onRetry()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m242invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m242invoke() {
            ((FindMerchandiseErrorCoordinator) ((CallableReference) this).receiver).onRetry();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.find_merchandise.presentation.FindMerchandiseErrorCoordinator$onError$2, reason: invalid class name */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass2(Object obj) {
            super(0, obj, FindMerchandiseErrorCoordinator.class, "onDismiss", "onDismiss()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m243invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m243invoke() {
            ((FindMerchandiseErrorCoordinator) ((CallableReference) this).receiver).onDismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FindMerchandiseErrorCoordinator(@NotNull Function0<Boolean> function0, @NotNull Function0<Unit> function1, @NotNull Function2<? super Function0<Unit>, ? super Function0<Unit>, Unit> function2, @NotNull Function1<? super Boolean, Unit> function3, @NotNull Function0<Unit> function4) {
        Intrinsics.checkNotNullParameter(function0, "canHandle");
        Intrinsics.checkNotNullParameter(function1, "blankWebView");
        Intrinsics.checkNotNullParameter(function2, "showBanner");
        Intrinsics.checkNotNullParameter(function3, "setBackCallbackEnabled");
        Intrinsics.checkNotNullParameter(function4, "reload");
        this.canHandle = function0;
        this.blankWebView = function1;
        this.showBanner = function2;
        this.setBackCallbackEnabled = function3;
        this.reload = function4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDismiss() {
        if (((Boolean) this.canHandle.invoke()).booleanValue()) {
            this.isErrorBannerShown = false;
            this.setBackCallbackEnabled.invoke(Boolean.TRUE);
        }
    }

    public static /* synthetic */ void onError$default(FindMerchandiseErrorCoordinator findMerchandiseErrorCoordinator, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        findMerchandiseErrorCoordinator.onError(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRetry() {
        if (((Boolean) this.canHandle.invoke()).booleanValue()) {
            this.isErrorBannerShown = false;
            this.setBackCallbackEnabled.invoke(Boolean.TRUE);
            this.reload.invoke();
        }
    }

    /* JADX INFO: renamed from: isErrorBannerShown, reason: from getter */
    public final boolean getIsErrorBannerShown() {
        return this.isErrorBannerShown;
    }

    public final void onError(boolean loadBlankPage) {
        if (((Boolean) this.canHandle.invoke()).booleanValue() && !this.isErrorBannerShown) {
            this.isErrorBannerShown = true;
            this.setBackCallbackEnabled.invoke(Boolean.FALSE);
            if (loadBlankPage) {
                this.blankWebView.invoke();
            }
            this.showBanner.invoke(new AnonymousClass1(this), new AnonymousClass2(this));
        }
    }

    public final void onReady() {
        if (this.isErrorBannerShown) {
            return;
        }
        this.setBackCallbackEnabled.invoke(Boolean.TRUE);
    }

    public final void reset() {
        this.isErrorBannerShown = false;
    }
}

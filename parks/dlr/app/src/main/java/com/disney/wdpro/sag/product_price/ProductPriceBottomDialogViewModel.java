package com.disney.wdpro.sag.product_price;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.product_price.components.ProductPriceBottomDialogModel;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pp.h;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 *2\u00020\u0001:\u0003+,*B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u0010\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020#0&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "copyProvider", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "scanAndGoSession", "<init>", "(Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;Lcom/disney/wdpro/sag/ScanAndGoSession;)V", "", "dismissDialog", "()V", "announceAccessibilityItemAdded", "Lcom/disney/wdpro/sag/data/model/BagItem;", "product", "", "isPriceCheckerFlow", "start", "(Lcom/disney/wdpro/sag/data/model/BagItem;Z)V", "isAccessibilityEnabled", "showItemAddedToState", "(Z)V", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "Lcom/disney/wdpro/sag/data/model/BagItem;", "Z", "Lzm0/d0;", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogState;", "_productPriceBottomDialogScreenState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "productPriceBottomDialogScreenState", "Lkotlinx/coroutines/flow/StateFlow;", "getProductPriceBottomDialogScreenState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogEvents;", "mutableEventsLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/m0;", "getEventsLiveData", "()Landroidx/lifecycle/m0;", "eventsLiveData", "Companion", "ProductPriceBottomDialogState", "ProductPriceBottomDialogEvents", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProductPriceBottomDialogViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductPriceBottomDialogViewModel.kt\ncom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,158:1\n230#2,5:159\n*S KotlinDebug\n*F\n+ 1 ProductPriceBottomDialogViewModel.kt\ncom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel\n*L\n51#1:159,5\n*E\n"})
public final class ProductPriceBottomDialogViewModel extends r1 {
    private static final long ACCESSIBILITY_DELAY_TO_REQUEST_FOCUS_AFTER_ITEM_ADDED = 1000;
    private static final int CONTINUOUS_SCANNER_AUTO_DISMISS_IN_SECONDS = 5;

    @NotNull
    private final d0<ProductPriceBottomDialogState> _productPriceBottomDialogScreenState;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;
    private boolean isPriceCheckerFlow;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<ProductPriceBottomDialogEvents> mutableEventsLiveData;

    @Nullable
    private BagItem product;

    @NotNull
    private final StateFlow<ProductPriceBottomDialogState> productPriceBottomDialogScreenState;

    @NotNull
    private final ScanAndGoSession scanAndGoSession;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogEvents;", "", "<init>", "()V", "DismissDialogProduct", "AccessibilityAnnounce", "AccessibilityRequestFocusClose", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogEvents$AccessibilityAnnounce;", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogEvents$AccessibilityRequestFocusClose;", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogEvents$DismissDialogProduct;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class ProductPriceBottomDialogEvents {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogEvents$AccessibilityAnnounce;", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogEvents;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class AccessibilityAnnounce extends ProductPriceBottomDialogEvents {
            public static final int $stable = 0;

            @NotNull
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccessibilityAnnounce(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "message");
                this.message = str;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogEvents$AccessibilityRequestFocusClose;", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogEvents;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class AccessibilityRequestFocusClose extends ProductPriceBottomDialogEvents {
            public static final int $stable = 0;

            @NotNull
            public static final AccessibilityRequestFocusClose INSTANCE = new AccessibilityRequestFocusClose();

            private AccessibilityRequestFocusClose() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogEvents$DismissDialogProduct;", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogEvents;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class DismissDialogProduct extends ProductPriceBottomDialogEvents {
            public static final int $stable = 0;

            @NotNull
            public static final DismissDialogProduct INSTANCE = new DismissDialogProduct();

            private DismissDialogProduct() {
                super(null);
            }
        }

        public /* synthetic */ ProductPriceBottomDialogEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ProductPriceBottomDialogEvents() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogState;", "", "model", "Lcom/disney/wdpro/sag/product_price/components/ProductPriceBottomDialogModel;", "<init>", "(Lcom/disney/wdpro/sag/product_price/components/ProductPriceBottomDialogModel;)V", "getModel", "()Lcom/disney/wdpro/sag/product_price/components/ProductPriceBottomDialogModel;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ProductPriceBottomDialogState {
        public static final int $stable = 0;

        @NotNull
        private final ProductPriceBottomDialogModel model;

        public ProductPriceBottomDialogState(@NotNull ProductPriceBottomDialogModel productPriceBottomDialogModel) {
            Intrinsics.checkNotNullParameter(productPriceBottomDialogModel, "model");
            this.model = productPriceBottomDialogModel;
        }

        public static /* synthetic */ ProductPriceBottomDialogState copy$default(ProductPriceBottomDialogState productPriceBottomDialogState, ProductPriceBottomDialogModel productPriceBottomDialogModel, int i, Object obj) {
            if ((i & 1) != 0) {
                productPriceBottomDialogModel = productPriceBottomDialogState.model;
            }
            return productPriceBottomDialogState.copy(productPriceBottomDialogModel);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProductPriceBottomDialogModel getModel() {
            return this.model;
        }

        @NotNull
        public final ProductPriceBottomDialogState copy(@NotNull ProductPriceBottomDialogModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            return new ProductPriceBottomDialogState(model);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProductPriceBottomDialogState) && Intrinsics.areEqual(this.model, ((ProductPriceBottomDialogState) other).model);
        }

        @NotNull
        public final ProductPriceBottomDialogModel getModel() {
            return this.model;
        }

        public int hashCode() {
            return this.model.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductPriceBottomDialogState(model=" + this.model + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.product_price.ProductPriceBottomDialogViewModel$announceAccessibilityItemAdded$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.product_price.ProductPriceBottomDialogViewModel$announceAccessibilityItemAdded$1", f = "ProductPriceBottomDialogViewModel.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductPriceBottomDialogViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProductPriceBottomDialogViewModel.this.mutableEventsLiveData.postValue(new ProductPriceBottomDialogEvents.AccessibilityAnnounce(ProductPriceBottomDialogViewModel.this.copyProvider.getPriceCheckerDialogMMCCTAItemAdded()));
                this.label = 1;
                if (z0.b(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ProductPriceBottomDialogViewModel.this.mutableEventsLiveData.postValue(ProductPriceBottomDialogEvents.AccessibilityRequestFocusClose.INSTANCE);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.product_price.ProductPriceBottomDialogViewModel$dismissDialog$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.product_price.ProductPriceBottomDialogViewModel$dismissDialog$1", f = "ProductPriceBottomDialogViewModel.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00761 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00761(Continuation<? super C00761> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductPriceBottomDialogViewModel.this.new C00761(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Integer continuousScannerAutoDismissInSeconds = ProductPriceBottomDialogViewModel.this.scanAndGoSession.getContinuousScannerAutoDismissInSeconds();
                long duration = DurationKt.toDuration(continuousScannerAutoDismissInSeconds != null ? continuousScannerAutoDismissInSeconds.intValue() : 5, DurationUnit.SECONDS);
                this.label = 1;
                if (z0.c(duration, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ProductPriceBottomDialogViewModel.this.mutableEventsLiveData.postValue(ProductPriceBottomDialogEvents.DismissDialogProduct.INSTANCE);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.product_price.ProductPriceBottomDialogViewModel$showItemAddedToState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.product_price.ProductPriceBottomDialogViewModel$showItemAddedToState$1", f = "ProductPriceBottomDialogViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    @SourceDebugExtension({"SMAP\nProductPriceBottomDialogViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductPriceBottomDialogViewModel.kt\ncom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$showItemAddedToState$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,158:1\n230#2,5:159\n*S KotlinDebug\n*F\n+ 1 ProductPriceBottomDialogViewModel.kt\ncom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$showItemAddedToState$1\n*L\n85#1:159,5\n*E\n"})
    static final class C00771 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isAccessibilityEnabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00771(boolean z, Continuation<? super C00771> continuation) {
            super(2, continuation);
            this.$isAccessibilityEnabled = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductPriceBottomDialogViewModel.this.new C00771(this.$isAccessibilityEnabled, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            String name;
            float cost;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BagItem bagItem = ProductPriceBottomDialogViewModel.this.product;
            if (bagItem != null) {
                ProductPriceBottomDialogViewModel productPriceBottomDialogViewModel = ProductPriceBottomDialogViewModel.this;
                boolean z = this.$isAccessibilityEnabled;
                d0 d0Var = productPriceBottomDialogViewModel._productPriceBottomDialogScreenState;
                do {
                    value = d0Var.getValue();
                    name = bagItem.getName();
                    cost = bagItem.getCost();
                } while (!d0Var.b(value, ((ProductPriceBottomDialogState) value).copy(new ProductPriceBottomDialogModel(name, bagItem.getImage(), cost, bagItem.getSku(), productPriceBottomDialogViewModel.copyProvider.getProductToastMMCDescription(productPriceBottomDialogViewModel.isPriceCheckerFlow), productPriceBottomDialogViewModel.copyProvider.getPriceCheckerDialogMMCCTAItemAdded(), productPriceBottomDialogViewModel.copyProvider.getToastAddItemIconItemAdded(), productPriceBottomDialogViewModel.copyProvider.getProductToastMMCIcon(productPriceBottomDialogViewModel.isPriceCheckerFlow), productPriceBottomDialogViewModel.copyProvider.getProductToastDisclaimerText(productPriceBottomDialogViewModel.isPriceCheckerFlow), productPriceBottomDialogViewModel.copyProvider.getPriceCheckerDialogMMCCloseIcon(), h.Transactional))));
                if (z) {
                    productPriceBottomDialogViewModel.announceAccessibilityItemAdded();
                } else {
                    productPriceBottomDialogViewModel.dismissDialog();
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ProductPriceBottomDialogViewModel(@NotNull ScanAndGoCopyProvider scanAndGoCopyProvider, @NotNull ScanAndGoSession scanAndGoSession) {
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(scanAndGoSession, "scanAndGoSession");
        this.copyProvider = scanAndGoCopyProvider;
        this.scanAndGoSession = scanAndGoSession;
        d0<ProductPriceBottomDialogState> d0VarA = s0.a(new ProductPriceBottomDialogState(new ProductPriceBottomDialogModel(null, null, 0.0f, null, null, null, null, null, null, null, null, 2047, null)));
        this._productPriceBottomDialogScreenState = d0VarA;
        this.productPriceBottomDialogScreenState = k.c(d0VarA);
        this.mutableEventsLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void announceAccessibilityItemAdded() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissDialog() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00761(null), 3, (Object) null);
    }

    @NotNull
    public final m0<ProductPriceBottomDialogEvents> getEventsLiveData() {
        return this.mutableEventsLiveData;
    }

    @NotNull
    public final StateFlow<ProductPriceBottomDialogState> getProductPriceBottomDialogScreenState() {
        return this.productPriceBottomDialogScreenState;
    }

    public final void showItemAddedToState(boolean isAccessibilityEnabled) {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00771(isAccessibilityEnabled, null), 3, (Object) null);
    }

    public final void start(@Nullable BagItem product, boolean isPriceCheckerFlow) {
        Object value;
        ProductPriceBottomDialogState productPriceBottomDialogState;
        String name;
        float cost;
        this.product = product;
        this.isPriceCheckerFlow = isPriceCheckerFlow;
        if (product != null) {
            d0<ProductPriceBottomDialogState> d0Var = this._productPriceBottomDialogScreenState;
            do {
                value = d0Var.getValue();
                productPriceBottomDialogState = (ProductPriceBottomDialogState) value;
                name = product.getName();
                cost = product.getCost();
            } while (!d0Var.b(value, productPriceBottomDialogState.copy(new ProductPriceBottomDialogModel(name, product.getImage(), cost, product.getSku(), this.copyProvider.getProductToastMMCDescription(isPriceCheckerFlow), this.copyProvider.getProductToastCta(isPriceCheckerFlow), null, this.copyProvider.getProductToastMMCIcon(isPriceCheckerFlow), this.copyProvider.getProductToastDisclaimerText(isPriceCheckerFlow), this.copyProvider.getPriceCheckerDialogMMCCloseIcon(), isPriceCheckerFlow ? h.Secondary : h.Primary, 64, null))));
        }
    }
}

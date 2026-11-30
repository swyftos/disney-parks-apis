package com.disney.wdpro.sag.product_price;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.h;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.di.ScanAndGoComponent;
import com.disney.wdpro.sag.di.ScanAndGoComponentProvider;
import com.disney.wdpro.sag.product_price.components.ProductPriceBottomDialogKt;
import com.disney.wdpro.sag.product_price.components.ProductPriceBottomDialogModel;
import com.disney.wdpro.sag.product_price.di.ProductPriceBottomDialogModule;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.j4;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 <2\u00020\u0001:\u0002=<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0003R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001b\u0010/\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00108R\u0018\u0010:\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogFragment;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogEvents;", "event", "", "handleEvents", "(Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel$ProductPriceBottomDialogEvents;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "showItemAddedState", "Lcom/disney/wdpro/sag/di/ScanAndGoComponent;", "scanAndGoComponent", "Lcom/disney/wdpro/sag/di/ScanAndGoComponent;", "getScanAndGoComponent", "()Lcom/disney/wdpro/sag/di/ScanAndGoComponent;", "setScanAndGoComponent", "(Lcom/disney/wdpro/sag/di/ScanAndGoComponent;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogViewModel;", "viewModel", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogFragment$Listener;", "listener", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogFragment$Listener;", "Lcom/disney/wdpro/sag/data/model/BagItem;", ProductPriceBottomDialogFragment.ARG_PRICE_CHECKER_PRODUCT, "Lcom/disney/wdpro/sag/data/model/BagItem;", "", "showAddItemToBagCTA", "Z", "isPriceCheckerFlow", "closeButton", "Landroid/view/View;", "Companion", "Listener", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProductPriceBottomDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductPriceBottomDialogFragment.kt\ncom/disney/wdpro/sag/product_price/ProductPriceBottomDialogFragment\n+ 2 BundleExt.kt\ncom/disney/wdpro/fnb/commons/util/BundleExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,162:1\n16#2,4:163\n65#3,2:167\n50#3:169\n67#3:170\n1282#4,6:171\n1282#4,6:177\n1282#4,6:183\n*S KotlinDebug\n*F\n+ 1 ProductPriceBottomDialogFragment.kt\ncom/disney/wdpro/sag/product_price/ProductPriceBottomDialogFragment\n*L\n61#1:163,4\n72#1:167,2\n72#1:169\n72#1:170\n109#1:171,6\n115#1:177,6\n125#1:183,6\n*E\n"})
public final class ProductPriceBottomDialogFragment extends com.google.android.material.bottomsheet.b {

    @NotNull
    private static final String ARG_IS_PRICE_CHECKER_FLOW = "IsPriceCheckerFlow";

    @NotNull
    private static final String ARG_PRICE_CHECKER_PRODUCT = "product";

    @NotNull
    private static final String ARG_PRICE_CHECKER_SHOW_ADD_ITEM_CTA = "showAddItemCTA";

    @Nullable
    private View closeButton;

    @Nullable
    private Listener listener;

    @Nullable
    private BagItem product;
    public ScanAndGoComponent scanAndGoComponent;

    @Inject
    public k<ProductPriceBottomDialogViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.disney.wdpro.sag.product_price.b
        public final Object invoke() {
            return ProductPriceBottomDialogFragment.viewModel_delegate$lambda$0(this.a);
        }
    });
    private boolean showAddItemToBagCTA = true;
    private boolean isPriceCheckerFlow = true;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogFragment$Companion;", "", "<init>", "()V", "ARG_PRICE_CHECKER_SHOW_ADD_ITEM_CTA", "", "ARG_PRICE_CHECKER_PRODUCT", "ARG_IS_PRICE_CHECKER_FLOW", "newInstance", "Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogFragment;", ProductPriceBottomDialogFragment.ARG_PRICE_CHECKER_PRODUCT, "Lcom/disney/wdpro/sag/data/model/BagItem;", "showAddItemToBagCTA", "", "isPriceCheckerFlow", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ProductPriceBottomDialogFragment newInstance$default(Companion companion, BagItem bagItem, boolean z, boolean z2, int i, Object obj) {
            if ((i & 4) != 0) {
                z2 = false;
            }
            return companion.newInstance(bagItem, z, z2);
        }

        @NotNull
        public final ProductPriceBottomDialogFragment newInstance(@NotNull BagItem product, boolean showAddItemToBagCTA, boolean isPriceCheckerFlow) {
            Intrinsics.checkNotNullParameter(product, ProductPriceBottomDialogFragment.ARG_PRICE_CHECKER_PRODUCT);
            Bundle bundle = new Bundle();
            bundle.putParcelable(ProductPriceBottomDialogFragment.ARG_PRICE_CHECKER_PRODUCT, product);
            bundle.putBoolean(ProductPriceBottomDialogFragment.ARG_PRICE_CHECKER_SHOW_ADD_ITEM_CTA, showAddItemToBagCTA);
            bundle.putBoolean(ProductPriceBottomDialogFragment.ARG_IS_PRICE_CHECKER_FLOW, isPriceCheckerFlow);
            ProductPriceBottomDialogFragment productPriceBottomDialogFragment = new ProductPriceBottomDialogFragment();
            productPriceBottomDialogFragment.setArguments(bundle);
            return productPriceBottomDialogFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/product_price/ProductPriceBottomDialogFragment$Listener;", "", "onAddItem", "", ProductPriceBottomDialogFragment.ARG_PRICE_CHECKER_PRODUCT, "Lcom/disney/wdpro/sag/data/model/BagItem;", "isPriceCheckerFlow", "", "onDismiss", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface Listener {
        void onAddItem(@NotNull BagItem product, boolean isPriceCheckerFlow);

        void onDismiss();
    }

    private final ProductPriceBottomDialogViewModel getViewModel() {
        return (ProductPriceBottomDialogViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleEvents(ProductPriceBottomDialogViewModel.ProductPriceBottomDialogEvents event) {
        if (event instanceof ProductPriceBottomDialogViewModel.ProductPriceBottomDialogEvents.DismissDialogProduct) {
            dismiss();
            return;
        }
        if (event instanceof ProductPriceBottomDialogViewModel.ProductPriceBottomDialogEvents.AccessibilityAnnounce) {
            View view = getView();
            if (view != null) {
                view.announceForAccessibility(((ProductPriceBottomDialogViewModel.ProductPriceBottomDialogEvents.AccessibilityAnnounce) event).getMessage());
                return;
            }
            return;
        }
        if (event instanceof ProductPriceBottomDialogViewModel.ProductPriceBottomDialogEvents.AccessibilityRequestFocusClose) {
            View view2 = this.closeButton;
            if (view2 != null) {
                ViewExtKt.e(view2);
            }
            if (view2 != null) {
                view2.sendAccessibilityEvent(32768);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0(final ProductPriceBottomDialogFragment productPriceBottomDialogFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1277479711, i, -1, "com.disney.wdpro.sag.product_price.ProductPriceBottomDialogFragment.onCreateView.<anonymous> (ProductPriceBottomDialogFragment.kt:105)");
            }
            Function0 function0 = null;
            ProductPriceBottomDialogModel model = ((ProductPriceBottomDialogViewModel.ProductPriceBottomDialogState) j4.a(productPriceBottomDialogFragment.getViewModel().getProductPriceBottomDialogScreenState(), (CoroutineContext) null, mVar, 0, 1).getValue()).getModel();
            boolean zP = mVar.P(productPriceBottomDialogFragment);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.sag.product_price.c
                    public final Object invoke() {
                        return ProductPriceBottomDialogFragment.onCreateView$lambda$0$0$0(this.a);
                    }
                };
                mVar.G(objN);
            }
            Function0 function1 = (Function0) objN;
            final BagItem bagItem = productPriceBottomDialogFragment.product;
            if (bagItem == null) {
                mVar.s(-306795757);
            } else {
                mVar.s(-306795756);
                if (productPriceBottomDialogFragment.showAddItemToBagCTA) {
                    mVar.s(1540031072);
                    boolean zP2 = mVar.P(productPriceBottomDialogFragment) | mVar.P(bagItem);
                    Object objN2 = mVar.N();
                    if (zP2 || objN2 == m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.sag.product_price.d
                            public final Object invoke() {
                                return ProductPriceBottomDialogFragment.onCreateView$lambda$0$1$0$0(this.a, bagItem);
                            }
                        };
                        mVar.G(objN2);
                    }
                    function0 = (Function0) objN2;
                    mVar.q();
                } else {
                    mVar.s(1540300028);
                    mVar.q();
                }
            }
            mVar.q();
            Function0 function2 = function0;
            boolean zP3 = mVar.P(productPriceBottomDialogFragment);
            Object objN3 = mVar.N();
            if (zP3 || objN3 == m.a.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.sag.product_price.e
                    public final Object invoke(Object obj) {
                        return ProductPriceBottomDialogFragment.onCreateView$lambda$0$2$0(this.a, (View) obj);
                    }
                };
                mVar.G(objN3);
            }
            ProductPriceBottomDialogKt.ProductPriceBottomDialog(model, function1, function2, (Function1) objN3, mVar, 0, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$0(ProductPriceBottomDialogFragment productPriceBottomDialogFragment) {
        Listener listener = productPriceBottomDialogFragment.listener;
        if (listener != null) {
            listener.onDismiss();
        }
        productPriceBottomDialogFragment.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$1$0$0(ProductPriceBottomDialogFragment productPriceBottomDialogFragment, BagItem bagItem) {
        Listener listener = productPriceBottomDialogFragment.listener;
        if (listener != null) {
            listener.onAddItem(bagItem, productPriceBottomDialogFragment.isPriceCheckerFlow);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$2$0(ProductPriceBottomDialogFragment productPriceBottomDialogFragment, View view) {
        productPriceBottomDialogFragment.closeButton = view;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductPriceBottomDialogViewModel viewModel_delegate$lambda$0(ProductPriceBottomDialogFragment productPriceBottomDialogFragment) {
        return (ProductPriceBottomDialogViewModel) v1.d(productPriceBottomDialogFragment, productPriceBottomDialogFragment.getViewModelFactory()).a(ProductPriceBottomDialogViewModel.class);
    }

    @NotNull
    public final ScanAndGoComponent getScanAndGoComponent() {
        ScanAndGoComponent scanAndGoComponent = this.scanAndGoComponent;
        if (scanAndGoComponent != null) {
            return scanAndGoComponent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scanAndGoComponent");
        return null;
    }

    @NotNull
    public final k<ProductPriceBottomDialogViewModel> getViewModelFactory() {
        k<ProductPriceBottomDialogViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super/*androidx.fragment.app.l*/.onAttach(context);
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.sag.di.ScanAndGoComponentProvider");
        setScanAndGoComponent(((ScanAndGoComponentProvider) applicationContext).getScanAndGoComponent());
        Listener parentFragment = getParentFragment();
        this.listener = parentFragment instanceof Listener ? parentFragment : null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        super/*androidx.fragment.app.l*/.onCreate(savedInstanceState);
        setStyle(0, R.style.ProductPriceBottomSheetDialogTheme);
        Bundle arguments = getArguments();
        BagItem bagItem = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_PRICE_CHECKER_PRODUCT, BagItem.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_PRICE_CHECKER_PRODUCT);
                parcelable = (BagItem) (parcelable2 instanceof BagItem ? parcelable2 : null);
            }
            bagItem = (BagItem) parcelable;
        }
        this.product = bagItem;
        Bundle arguments2 = getArguments();
        this.showAddItemToBagCTA = arguments2 != null ? arguments2.getBoolean(ARG_PRICE_CHECKER_SHOW_ADD_ITEM_CTA) : false;
        Bundle arguments3 = getArguments();
        this.isPriceCheckerFlow = arguments3 != null ? arguments3.getBoolean(ARG_IS_PRICE_CHECKER_FLOW) : false;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.price_checker_dialog_layout, container, false);
        viewInflate.findViewById(R.id.priceCheckerComposeView).setContent(v.c(1277479711, true, new Function2() { // from class: com.disney.wdpro.sag.product_price.a
            public final Object invoke(Object obj, Object obj2) {
                return ProductPriceBottomDialogFragment.onCreateView$lambda$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        return viewInflate;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        getScanAndGoComponent().getProductPriceBottomDialogSubComponentBuilder().productPriceBottomDialogModule(new ProductPriceBottomDialogModule(this)).build().inject(this);
        m0<ProductPriceBottomDialogViewModel.ProductPriceBottomDialogEvents> eventsLiveData = getViewModel().getEventsLiveData();
        ViewModelExtKt.a(this, eventsLiveData);
        eventsLiveData.observe(this, new ProductPriceBottomDialogFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<ProductPriceBottomDialogViewModel.ProductPriceBottomDialogEvents, Unit>() { // from class: com.disney.wdpro.sag.product_price.ProductPriceBottomDialogFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m270invoke((ProductPriceBottomDialogViewModel.ProductPriceBottomDialogEvents) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m270invoke(ProductPriceBottomDialogViewModel.ProductPriceBottomDialogEvents productPriceBottomDialogEvents) {
                this.$receiver$inlined.handleEvents(productPriceBottomDialogEvents);
            }
        }));
        getViewModel().start(this.product, this.isPriceCheckerFlow);
    }

    public final void setScanAndGoComponent(@NotNull ScanAndGoComponent scanAndGoComponent) {
        Intrinsics.checkNotNullParameter(scanAndGoComponent, "<set-?>");
        this.scanAndGoComponent = scanAndGoComponent;
    }

    public final void setViewModelFactory(@NotNull k<ProductPriceBottomDialogViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }

    public final void showItemAddedState() {
        ProductPriceBottomDialogViewModel viewModel = getViewModel();
        Context context = getContext();
        boolean z = false;
        if (context != null && h.e(context)) {
            z = true;
        }
        viewModel.showItemAddedToState(z);
    }
}

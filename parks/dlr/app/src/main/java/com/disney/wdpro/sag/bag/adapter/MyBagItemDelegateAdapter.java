package com.disney.wdpro.sag.bag.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.util.h;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.bag.components.MobileCheckoutBagItemModel;
import com.disney.wdpro.sag.bag.components.MobileCheckoutSwipeableBagItemAnalytics;
import com.disney.wdpro.sag.bag.components.MobileCheckoutSwipeableBagItemCopy;
import com.disney.wdpro.sag.bag.components.MobileCheckoutSwipeableBagItemKt;
import com.disney.wdpro.sag.common.ScanAndGoParcelableViewType;
import com.disney.wdpro.sag.common.adapter.OnAccessibilityItemFocusedEvent;
import com.disney.wdpro.sag.common.ext.ScanAndGoExtensionsKt;
import com.disney.wdpro.sag.common.viewholder.ProductItemViewHolder;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.data.service.model.Prop65Warning;
import com.disney.wdpro.sag.databinding.ItemScanngoProductComposeBinding;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.ScanAndGoUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0019\u001a\u0018B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$MyBagItemViewHolder;", "Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;", "Lcom/disney/wdpro/sag/bag/adapter/OnBagAdapterEvent;", "bagListener", "Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;", "accessibilityItemListener", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/sag/bag/adapter/OnBagAdapterEvent;Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$MyBagItemViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$MyBagItemViewHolder;Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;)V", "Lcom/disney/wdpro/sag/bag/adapter/OnBagAdapterEvent;", "Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Companion", "Model", "MyBagItemViewHolder", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MyBagItemDelegateAdapter implements c<MyBagItemViewHolder, Model> {
    public static final int $stable = 0;
    public static final int FIRST_POSITION_ITEM_INDEX = 1;
    public static final int VIEW_TYPE = 4201;

    @NotNull
    private final OnAccessibilityItemFocusedEvent accessibilityItemListener;

    @NotNull
    private final OnBagAdapterEvent bagListener;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$MyBagItemViewHolder;", "Lcom/disney/wdpro/sag/common/viewholder/ProductItemViewHolder;", "binding", "Lcom/disney/wdpro/sag/databinding/ItemScanngoProductComposeBinding;", "parent", "Landroid/view/ViewGroup;", "copyProvider", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "bagItemActionListener", "Lcom/disney/wdpro/sag/bag/adapter/OnBagAdapterEvent;", "accessibilityItemListener", "Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;", "<init>", "(Lcom/disney/wdpro/sag/databinding/ItemScanngoProductComposeBinding;Landroid/view/ViewGroup;Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;Lcom/disney/wdpro/sag/bag/adapter/OnBagAdapterEvent;Lcom/disney/wdpro/sag/common/adapter/OnAccessibilityItemFocusedEvent;)V", "getBinding", "()Lcom/disney/wdpro/sag/databinding/ItemScanngoProductComposeBinding;", "getParent", "()Landroid/view/ViewGroup;", "bind", "", "model", "Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;", "itemCountForAccessibility", "", "getItemCountForAccessibility", "()I", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMyBagItemDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyBagItemDelegateAdapter.kt\ncom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$MyBagItemViewHolder\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,157:1\n1282#2,6:158\n1282#2,6:164\n1282#2,6:170\n1282#2,6:176\n1282#2,6:182\n1282#2,6:188\n*S KotlinDebug\n*F\n+ 1 MyBagItemDelegateAdapter.kt\ncom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$MyBagItemViewHolder\n*L\n139#1:158,6\n130#1:164,6\n133#1:170,6\n136#1:176,6\n126#1:182,6\n120#1:188,6\n*E\n"})
    public static final class MyBagItemViewHolder extends ProductItemViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final OnAccessibilityItemFocusedEvent accessibilityItemListener;

        @NotNull
        private final OnBagAdapterEvent bagItemActionListener;

        @NotNull
        private final ItemScanngoProductComposeBinding binding;

        @NotNull
        private final ScanAndGoCopyProvider copyProvider;

        @NotNull
        private final ViewGroup parent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyBagItemViewHolder(@NotNull ItemScanngoProductComposeBinding itemScanngoProductComposeBinding, @NotNull ViewGroup viewGroup, @NotNull ScanAndGoCopyProvider scanAndGoCopyProvider, @NotNull OnBagAdapterEvent onBagAdapterEvent, @NotNull OnAccessibilityItemFocusedEvent onAccessibilityItemFocusedEvent) {
            super(itemScanngoProductComposeBinding, viewGroup, 1);
            Intrinsics.checkNotNullParameter(itemScanngoProductComposeBinding, "binding");
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
            Intrinsics.checkNotNullParameter(onBagAdapterEvent, "bagItemActionListener");
            Intrinsics.checkNotNullParameter(onAccessibilityItemFocusedEvent, "accessibilityItemListener");
            this.binding = itemScanngoProductComposeBinding;
            this.parent = viewGroup;
            this.copyProvider = scanAndGoCopyProvider;
            this.bagItemActionListener = onBagAdapterEvent;
            this.accessibilityItemListener = onAccessibilityItemFocusedEvent;
            View view = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            ScanAndGoUtilsKt.onAccessibilityDelegateFocusedEvent(view, new Function1() { // from class: g60.h
                public final Object invoke(Object obj) {
                    return MyBagItemDelegateAdapter.MyBagItemViewHolder._init_$lambda$0(this.a, (View) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$0(MyBagItemViewHolder myBagItemViewHolder, View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            OnAccessibilityItemFocusedEvent onAccessibilityItemFocusedEvent = myBagItemViewHolder.accessibilityItemListener;
            View view2 = ((RecyclerView.g0) myBagItemViewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            onAccessibilityItemFocusedEvent.onAccessibilityFocused(view2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(final Model model, final MyBagItemViewHolder myBagItemViewHolder, String str, m mVar, int i) {
            String strBagMaxQuantityReachedMessage;
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(-1311332017, i, -1, "com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter.MyBagItemViewHolder.bind.<anonymous> (MyBagItemDelegateAdapter.kt:86)");
                }
                String sku = model.getSku();
                String productImage = model.getProductImage();
                float cost = model.getCost();
                float total = model.getTotal();
                int quantity = model.getQuantity();
                Integer maxQuantity = model.getMaxQuantity();
                Integer maxQuantity2 = model.getMaxQuantity();
                if (maxQuantity2 != null) {
                    strBagMaxQuantityReachedMessage = myBagItemViewHolder.copyProvider.bagMaxQuantityReachedMessage(maxQuantity2.intValue());
                } else {
                    strBagMaxQuantityReachedMessage = null;
                }
                MobileCheckoutBagItemModel mobileCheckoutBagItemModel = new MobileCheckoutBagItemModel(str, sku, productImage, cost, total, quantity, maxQuantity, strBagMaxQuantityReachedMessage, model.getDiscounts(), myBagItemViewHolder.getContentDescriptionForProductSku$scan_and_go_lib_release(model.getName(), ScanAndGoExtensionsKt.separateCharsBySpace(model.getSku())));
                MobileCheckoutSwipeableBagItemCopy mobileCheckoutSwipeableBagItemCopy = new MobileCheckoutSwipeableBagItemCopy(myBagItemViewHolder.copyProvider.getBagDialogConfirmationRemoveItemDismissIcon(), myBagItemViewHolder.copyProvider.getBagDialogConfirmationRemoveItemTitle(), myBagItemViewHolder.copyProvider.getBagDialogConfirmationRemoveItemCancel(), myBagItemViewHolder.copyProvider.getBagDialogConfirmationRemoveItemRemove(), myBagItemViewHolder.copyProvider.getBagDialogConfirmationRemoveItemRemove(), myBagItemViewHolder.copyProvider.getAccessibilityForRemoveItemButton(mobileCheckoutBagItemModel.getName()), myBagItemViewHolder.copyProvider.getDialogConfirmationRemoveAccessibilityDismissButton());
                boolean zP = mVar.P(myBagItemViewHolder) | mVar.P(model);
                Object objN = mVar.N();
                if (zP || objN == m.a.a()) {
                    objN = new Function0() { // from class: g60.j
                        public final Object invoke() {
                            return MyBagItemDelegateAdapter.MyBagItemViewHolder.bind$lambda$0$1$0(this.a, model);
                        }
                    };
                    mVar.G(objN);
                }
                Function0 function0 = (Function0) objN;
                boolean zP2 = mVar.P(myBagItemViewHolder) | mVar.P(model);
                Object objN2 = mVar.N();
                if (zP2 || objN2 == m.a.a()) {
                    objN2 = new Function0() { // from class: g60.k
                        public final Object invoke() {
                            return MyBagItemDelegateAdapter.MyBagItemViewHolder.bind$lambda$0$2$0(this.a, model);
                        }
                    };
                    mVar.G(objN2);
                }
                Function0 function1 = (Function0) objN2;
                boolean zP3 = mVar.P(myBagItemViewHolder) | mVar.P(model);
                Object objN3 = mVar.N();
                if (zP3 || objN3 == m.a.a()) {
                    objN3 = new Function0() { // from class: g60.l
                        public final Object invoke() {
                            return MyBagItemDelegateAdapter.MyBagItemViewHolder.bind$lambda$0$3$0(this.a, model);
                        }
                    };
                    mVar.G(objN3);
                }
                Function0 function2 = (Function0) objN3;
                boolean zP4 = mVar.P(myBagItemViewHolder) | mVar.P(model);
                Object objN4 = mVar.N();
                if (zP4 || objN4 == m.a.a()) {
                    objN4 = new Function0() { // from class: g60.m
                        public final Object invoke() {
                            return MyBagItemDelegateAdapter.MyBagItemViewHolder.bind$lambda$0$4$0(this.a, model);
                        }
                    };
                    mVar.G(objN4);
                }
                MobileCheckoutSwipeableBagItemAnalytics mobileCheckoutSwipeableBagItemAnalytics = new MobileCheckoutSwipeableBagItemAnalytics(function0, function1, function2, (Function0) objN4);
                boolean zE = h.e(((RecyclerView.g0) myBagItemViewHolder).itemView.getContext());
                boolean zP5 = mVar.P(myBagItemViewHolder) | mVar.P(model);
                Object objN5 = mVar.N();
                if (zP5 || objN5 == m.a.a()) {
                    objN5 = new Function1() { // from class: g60.n
                        public final Object invoke(Object obj) {
                            return MyBagItemDelegateAdapter.MyBagItemViewHolder.bind$lambda$0$5$0(this.a, model, (MobileCheckoutBagItemModel) obj);
                        }
                    };
                    mVar.G(objN5);
                }
                Function1 function3 = (Function1) objN5;
                boolean zP6 = mVar.P(myBagItemViewHolder) | mVar.P(model);
                Object objN6 = mVar.N();
                if (zP6 || objN6 == m.a.a()) {
                    objN6 = new Function1() { // from class: g60.o
                        public final Object invoke(Object obj) {
                            return MyBagItemDelegateAdapter.MyBagItemViewHolder.bind$lambda$0$6$0(this.a, model, ((Integer) obj).intValue());
                        }
                    };
                    mVar.G(objN6);
                }
                MobileCheckoutSwipeableBagItemKt.MobileCheckoutSwipeableBagItem(mobileCheckoutBagItemModel, mobileCheckoutSwipeableBagItemCopy, function3, (Function1) objN6, mobileCheckoutSwipeableBagItemAnalytics, zE, mVar, 0, 0);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$1$0(MyBagItemViewHolder myBagItemViewHolder, Model model) {
            myBagItemViewHolder.bagItemActionListener.onRemoveItemFromSwipe(model);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$2$0(MyBagItemViewHolder myBagItemViewHolder, Model model) {
            myBagItemViewHolder.bagItemActionListener.onConfirmDialogRemove(model);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$3$0(MyBagItemViewHolder myBagItemViewHolder, Model model) {
            myBagItemViewHolder.bagItemActionListener.onCancelDialogRemove(model);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$4$0(MyBagItemViewHolder myBagItemViewHolder, Model model) {
            myBagItemViewHolder.bagItemActionListener.onCancelDialogRemove(model);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$5$0(MyBagItemViewHolder myBagItemViewHolder, Model model, MobileCheckoutBagItemModel mobileCheckoutBagItemModel) {
            Intrinsics.checkNotNullParameter(mobileCheckoutBagItemModel, "it");
            myBagItemViewHolder.bagItemActionListener.onRemoveItem(model);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$6$0(MyBagItemViewHolder myBagItemViewHolder, Model model, int i) {
            myBagItemViewHolder.bagItemActionListener.onQuantityChangedItem(model, i);
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final Model model) {
            final String name;
            Intrinsics.checkNotNullParameter(model, "model");
            String prop65WarningsAsterisks = model.getProp65WarningsAsterisks();
            if (prop65WarningsAsterisks == null || prop65WarningsAsterisks.length() == 0) {
                name = model.getName();
            } else {
                name = model.getName() + " " + model.getProp65WarningsAsterisks();
            }
            this.binding.composeViewProduct.setContent(v.c(-1311332017, true, new Function2() { // from class: g60.i
                public final Object invoke(Object obj, Object obj2) {
                    return MyBagItemDelegateAdapter.MyBagItemViewHolder.bind$lambda$0(model, this, name, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }));
        }

        @NotNull
        public final ItemScanngoProductComposeBinding getBinding() {
            return this.binding;
        }

        @Override // com.disney.wdpro.sag.common.viewholder.ProductItemViewHolder
        public int getItemCountForAccessibility() {
            MyBagRecyclerAdapter adapter = getAdapter();
            MyBagRecyclerAdapter myBagRecyclerAdapter = adapter instanceof MyBagRecyclerAdapter ? adapter : null;
            if (myBagRecyclerAdapter != null) {
                return myBagRecyclerAdapter.getBagItemsCount();
            }
            return 0;
        }

        @NotNull
        public final ViewGroup getParent() {
            return this.parent;
        }
    }

    @Inject
    public MyBagItemDelegateAdapter(@NotNull OnBagAdapterEvent onBagAdapterEvent, @NotNull OnAccessibilityItemFocusedEvent onAccessibilityItemFocusedEvent, @NotNull ScanAndGoCopyProvider scanAndGoCopyProvider) {
        Intrinsics.checkNotNullParameter(onBagAdapterEvent, "bagListener");
        Intrinsics.checkNotNullParameter(onAccessibilityItemFocusedEvent, "accessibilityItemListener");
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        this.bagListener = onBagAdapterEvent;
        this.accessibilityItemListener = onAccessibilityItemFocusedEvent;
        this.copyProvider = scanAndGoCopyProvider;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MyBagItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemScanngoProductComposeBinding itemScanngoProductComposeBindingInflate = ItemScanngoProductComposeBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemScanngoProductComposeBindingInflate, "inflate(...)");
        return new MyBagItemViewHolder(itemScanngoProductComposeBindingInflate, parent, this.copyProvider, this.bagListener, this.accessibilityItemListener);
    }

    public void onBindViewHolder(@NotNull MyBagItemViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010*\u001a\u00020\nH\u0016J\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020\nJ\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010(R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%¨\u00063"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "productId", "", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, ServicesConstants.NAME, "cost", "", "total", "quantity", "", "maxQuantity", "uuid", "productImage", "prop65Warnings", "", "Lcom/disney/wdpro/sag/data/service/model/Prop65Warning;", "prop65WarningsAsterisks", "discounts", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts$DiscountResponse;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FFILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getProductId", "()Ljava/lang/String;", "getSku", "getName", "getCost", "()F", "getTotal", "getQuantity", "()I", "getMaxQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUuid", "getProductImage", "getProp65Warnings", "()Ljava/util/List;", "getProp65WarningsAsterisks", "setProp65WarningsAsterisks", "(Ljava/lang/String;)V", "getDiscounts", "getViewType", "containsProp65", "", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Model implements ScanAndGoParcelableViewType {
        private final float cost;

        @Nullable
        private final List<CartItemWithDiscounts.DiscountResponse> discounts;

        @Nullable
        private final Integer maxQuantity;

        @NotNull
        private final String name;

        @NotNull
        private final String productId;

        @Nullable
        private final String productImage;

        @NotNull
        private final List<Prop65Warning> prop65Warnings;

        @NotNull
        private String prop65WarningsAsterisks;
        private final int quantity;

        @NotNull
        private final String sku;
        private final float total;

        @Nullable
        private final String uuid;

        @NotNull
        public static final Parcelable.Creator<Model> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Model> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Model createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                float f = parcel.readFloat();
                float f2 = parcel.readFloat();
                int i = parcel.readInt();
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList2.add(Prop65Warning.CREATOR.createFromParcel(parcel));
                }
                String string6 = parcel.readString();
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i4 = parcel.readInt();
                    arrayList = new ArrayList(i4);
                    for (int i5 = 0; i5 != i4; i5++) {
                        arrayList.add(CartItemWithDiscounts.DiscountResponse.CREATOR.createFromParcel(parcel));
                    }
                }
                return new Model(string, string2, string3, f, f2, i, numValueOf, string4, string5, arrayList2, string6, arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Model[] newArray(int i) {
                return new Model[i];
            }
        }

        public Model(@NotNull String str, @NotNull String str2, @NotNull String str3, float f, float f2, int i, @Nullable Integer num, @Nullable String str4, @Nullable String str5, @NotNull List<Prop65Warning> list, @NotNull String str6, @Nullable List<CartItemWithDiscounts.DiscountResponse> list2) {
            Intrinsics.checkNotNullParameter(str, "productId");
            Intrinsics.checkNotNullParameter(str2, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
            Intrinsics.checkNotNullParameter(str3, ServicesConstants.NAME);
            Intrinsics.checkNotNullParameter(list, "prop65Warnings");
            Intrinsics.checkNotNullParameter(str6, "prop65WarningsAsterisks");
            this.productId = str;
            this.sku = str2;
            this.name = str3;
            this.cost = f;
            this.total = f2;
            this.quantity = i;
            this.maxQuantity = num;
            this.uuid = str4;
            this.productImage = str5;
            this.prop65Warnings = list;
            this.prop65WarningsAsterisks = str6;
            this.discounts = list2;
        }

        public final boolean containsProp65() {
            return !this.prop65Warnings.isEmpty();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final float getCost() {
            return this.cost;
        }

        @Nullable
        public final List<CartItemWithDiscounts.DiscountResponse> getDiscounts() {
            return this.discounts;
        }

        @Nullable
        public final Integer getMaxQuantity() {
            return this.maxQuantity;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        public final String getProductImage() {
            return this.productImage;
        }

        @NotNull
        public final List<Prop65Warning> getProp65Warnings() {
            return this.prop65Warnings;
        }

        @NotNull
        public final String getProp65WarningsAsterisks() {
            return this.prop65WarningsAsterisks;
        }

        public final int getQuantity() {
            return this.quantity;
        }

        @NotNull
        public final String getSku() {
            return this.sku;
        }

        public final float getTotal() {
            return this.total;
        }

        @Nullable
        public final String getUuid() {
            return this.uuid;
        }

        @Override // com.disney.wdpro.sag.common.ScanAndGoParcelableViewType
        public int getViewType() {
            return 4201;
        }

        public final void setProp65WarningsAsterisks(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.prop65WarningsAsterisks = str;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.productId);
            dest.writeString(this.sku);
            dest.writeString(this.name);
            dest.writeFloat(this.cost);
            dest.writeFloat(this.total);
            dest.writeInt(this.quantity);
            Integer num = this.maxQuantity;
            if (num == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
            }
            dest.writeString(this.uuid);
            dest.writeString(this.productImage);
            List<Prop65Warning> list = this.prop65Warnings;
            dest.writeInt(list.size());
            Iterator<Prop65Warning> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            dest.writeString(this.prop65WarningsAsterisks);
            List<CartItemWithDiscounts.DiscountResponse> list2 = this.discounts;
            if (list2 == null) {
                dest.writeInt(0);
                return;
            }
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<CartItemWithDiscounts.DiscountResponse> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }

        public /* synthetic */ Model(String str, String str2, String str3, float f, float f2, int i, Integer num, String str4, String str5, List list, String str6, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, f, f2, i, num, str4, str5, (i2 & 512) != 0 ? CollectionsKt.emptyList() : list, (i2 & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? "" : str6, (i2 & 2048) != 0 ? CollectionsKt.emptyList() : list2);
        }
    }
}

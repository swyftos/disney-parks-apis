package com.disney.commerce.hkdlcommercelib.features.checkout;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceCheckoutItemBinding;
import com.disney.hkdluilib.view.selectquantity.SelectQuantityButton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0019\u001aB\u007f\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\"\b\u0002\u0010\u000b\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016Ju\u0010\u0017\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u001e\u0010\n\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020\u00060\u00042\u001e\u0010\u000b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0017\u0010\rR$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R$\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0018R0\u0010\n\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0018R0\u0010\u000b\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutItemAdapter;", "Landroidx/recyclerview/widget/r;", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckOutItemDisplayModel;", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutItemAdapter$ItemViewHolder;", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "onClickUpdate", "onClickRubbishBin", "Lkotlin/Pair;", "onClickMinus", "onClickPlus", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutItemAdapter$ItemViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutItemAdapter$ItemViewHolder;I)V", "setOnClick", "Lkotlin/jvm/functions/Function1;", "Companion", "ItemViewHolder", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CheckoutItemAdapter extends androidx.recyclerview.widget.r<CheckOutItemDisplayModel, ItemViewHolder> {
    private Function1<? super Pair<Integer, Integer>, Unit> onClickMinus;
    private Function1<? super Pair<Integer, Integer>, Unit> onClickPlus;
    private Function1<? super Integer, Unit> onClickRubbishBin;
    private Function1<? super Integer, Unit> onClickUpdate;
    public static final int $stable = 8;
    private static final CheckoutItemAdapter$Companion$DIFF_CALLBACK$1 DIFF_CALLBACK = new androidx.recyclerview.widget.h.f<CheckOutItemDisplayModel>() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutItemAdapter$Companion$DIFF_CALLBACK$1
        public boolean areContentsTheSame(CheckOutItemDisplayModel oldItem, CheckOutItemDisplayModel newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getThumbnailUrl(), newItem.getThumbnailUrl()) && StringsKt.contentEquals(oldItem.getName(), newItem.getName()) && StringsKt.contentEquals(oldItem.getOptionItems(), newItem.getOptionItems()) && StringsKt.contentEquals(oldItem.getUpdateItemLabel(), newItem.getUpdateItemLabel()) && Intrinsics.areEqual(oldItem.getSelectQuantityDisplayModel(), newItem.getSelectQuantityDisplayModel()) && StringsKt.contentEquals(oldItem.getPrice(), newItem.getPrice()) && oldItem.isShowRubbishBin() == newItem.isShowRubbishBin() && Intrinsics.areEqual(oldItem.getDiffUtilId(), newItem.getDiffUtilId());
        }

        public boolean areItemsTheSame(CheckOutItemDisplayModel oldItem, CheckOutItemDisplayModel newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getDiffUtilId(), newItem.getDiffUtilId());
        }
    };

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0085\u0001\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n2\u001e\u0010\u000f\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000e\u0012\u0004\u0012\u00020\u000b0\n2\u001e\u0010\u0010\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000e\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutItemAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceCheckoutItemBinding;", "binding", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceCheckoutItemBinding;)V", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckOutItemDisplayModel;", "item", C4Constants.LogDomain.DEFAULT, "position", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "onClickUpdate", "onClickRubbishBin", "Lkotlin/Pair;", "onClickMinus", "onClickPlus", "bind", "(Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckOutItemDisplayModel;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceCheckoutItemBinding;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nCheckoutItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutItemAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutItemAdapter$ItemViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,162:1\n257#2,2:163\n257#2,2:165\n257#2,2:167\n257#2,2:169\n257#2,2:171\n257#2,2:173\n257#2,2:175\n*S KotlinDebug\n*F\n+ 1 CheckoutItemAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutItemAdapter$ItemViewHolder\n*L\n74#1:163,2\n89#1:165,2\n95#1:167,2\n97#1:169,2\n108#1:171,2\n118#1:173,2\n126#1:175,2\n*E\n"})
    public static final class ItemViewHolder extends RecyclerView.f0 {
        public static final int $stable = 8;
        private final CommerceCheckoutItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(CommerceCheckoutItemBinding commerceCheckoutItemBinding) {
            super(commerceCheckoutItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(commerceCheckoutItemBinding, "binding");
            this.binding = commerceCheckoutItemBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(Function1 function1, ItemViewHolder itemViewHolder, View view) {
            function1.invoke(Integer.valueOf(itemViewHolder.getBindingAdapterPosition()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2(Function1 function1, ItemViewHolder itemViewHolder, View view) {
            function1.invoke(Integer.valueOf(itemViewHolder.getBindingAdapterPosition()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$3(Function1 function1, ItemViewHolder itemViewHolder, int i) {
            function1.invoke(new Pair(Integer.valueOf(itemViewHolder.getBindingAdapterPosition()), Integer.valueOf(i)));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$4(Function1 function1, ItemViewHolder itemViewHolder, int i) {
            function1.invoke(new Pair(Integer.valueOf(itemViewHolder.getBindingAdapterPosition()), Integer.valueOf(i)));
            return Unit.INSTANCE;
        }

        public final void bind(CheckOutItemDisplayModel item, int position, final Function1<? super Integer, Unit> onClickUpdate, final Function1<? super Integer, Unit> onClickRubbishBin, final Function1<? super Pair<Integer, Integer>, Unit> onClickMinus, final Function1<? super Pair<Integer, Integer>, Unit> onClickPlus) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(onClickUpdate, "onClickUpdate");
            Intrinsics.checkNotNullParameter(onClickRubbishBin, "onClickRubbishBin");
            Intrinsics.checkNotNullParameter(onClickMinus, "onClickMinus");
            Intrinsics.checkNotNullParameter(onClickPlus, "onClickPlus");
            ImageView imageView = this.binding.thumbnail;
            imageView.setContentDescription(item.getImgContentDescription());
            imageView.setImportantForAccessibility(1);
            if (item.getThumbnailUrl() != null) {
                String string = item.getThumbnailUrl().toString();
                Intrinsics.checkNotNull(imageView);
                v80.k.b(string, imageView, (Integer) null, 4, (Object) null);
            } else {
                Intrinsics.checkNotNull(imageView);
                imageView.setVisibility(8);
            }
            this.binding.name.setContentDescription(item.getNameContentDescription());
            this.binding.name.setImportantForAccessibility(1);
            this.binding.name.setText(item.getName());
            this.binding.deleteButton.setContentDescription(item.getRubbishBinContentDescription());
            this.binding.deleteButton.setImportantForAccessibility(1);
            this.binding.deleteButton.setImageResource(R.drawable.icon_rubbish_bin);
            this.binding.deleteButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.p1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CheckoutItemAdapter.ItemViewHolder.bind$lambda$1(onClickRubbishBin, this, view);
                }
            });
            ImageView imageView2 = this.binding.deleteButton;
            Intrinsics.checkNotNullExpressionValue(imageView2, "deleteButton");
            imageView2.setVisibility(item.isShowRubbishBin() ? 0 : 8);
            this.binding.optionItems.setContentDescription(item.getOptionItemsContentDescription());
            this.binding.optionItems.setImportantForAccessibility(1);
            if (item.getOptionItems() != null) {
                this.binding.optionItems.setText(item.getOptionItems());
                TextView textView = this.binding.optionItems;
                Intrinsics.checkNotNullExpressionValue(textView, "optionItems");
                textView.setVisibility(0);
            } else {
                TextView textView2 = this.binding.optionItems;
                Intrinsics.checkNotNullExpressionValue(textView2, "optionItems");
                textView2.setVisibility(8);
            }
            this.binding.updateItem.setContentDescription(item.getUpdateItemContentDescription());
            this.binding.updateItem.setImportantForAccessibility(1);
            if (item.getUpdateItemLabel() != null) {
                this.binding.updateItem.setText(item.getUpdateItemLabel());
                this.binding.updateItem.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.q1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CheckoutItemAdapter.ItemViewHolder.bind$lambda$2(onClickUpdate, this, view);
                    }
                });
            } else {
                TextView textView3 = this.binding.updateItem;
                Intrinsics.checkNotNullExpressionValue(textView3, "updateItem");
                textView3.setVisibility(8);
            }
            if (item.getSelectQuantityDisplayModel() != null) {
                this.binding.selectQuantity.bind(item.getSelectQuantityDisplayModel(), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.r1
                    public final Object invoke(Object obj) {
                        return CheckoutItemAdapter.ItemViewHolder.bind$lambda$3(onClickMinus, this, ((Integer) obj).intValue());
                    }
                }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.s1
                    public final Object invoke(Object obj) {
                        return CheckoutItemAdapter.ItemViewHolder.bind$lambda$4(onClickPlus, this, ((Integer) obj).intValue());
                    }
                });
            } else {
                SelectQuantityButton selectQuantityButton = this.binding.selectQuantity;
                Intrinsics.checkNotNullExpressionValue(selectQuantityButton, "selectQuantity");
                selectQuantityButton.setVisibility(8);
            }
            this.binding.price.setContentDescription(item.getPriceContentDescription());
            this.binding.price.setImportantForAccessibility(1);
            if (item.getPrice() != null) {
                this.binding.price.setText(item.getPrice());
                return;
            }
            TextView textView4 = this.binding.price;
            Intrinsics.checkNotNullExpressionValue(textView4, "price");
            textView4.setVisibility(8);
        }
    }

    public CheckoutItemAdapter() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0(CheckoutItemAdapter checkoutItemAdapter, int i) {
        Function1<? super Integer, Unit> function1 = checkoutItemAdapter.onClickUpdate;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$1(CheckoutItemAdapter checkoutItemAdapter, int i) {
        Function1<? super Integer, Unit> function1 = checkoutItemAdapter.onClickRubbishBin;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$2(CheckoutItemAdapter checkoutItemAdapter, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        Function1<? super Pair<Integer, Integer>, Unit> function1 = checkoutItemAdapter.onClickMinus;
        if (function1 != null) {
            function1.invoke(pair);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$3(CheckoutItemAdapter checkoutItemAdapter, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        Function1<? super Pair<Integer, Integer>, Unit> function1 = checkoutItemAdapter.onClickPlus;
        if (function1 != null) {
            function1.invoke(pair);
        }
        return Unit.INSTANCE;
    }

    public final void setOnClick(Function1<? super Integer, Unit> onClickUpdate, Function1<? super Integer, Unit> onClickRubbishBin, Function1<? super Pair<Integer, Integer>, Unit> onClickMinus, Function1<? super Pair<Integer, Integer>, Unit> onClickPlus) {
        Intrinsics.checkNotNullParameter(onClickUpdate, "onClickUpdate");
        Intrinsics.checkNotNullParameter(onClickRubbishBin, "onClickRubbishBin");
        Intrinsics.checkNotNullParameter(onClickMinus, "onClickMinus");
        Intrinsics.checkNotNullParameter(onClickPlus, "onClickPlus");
        this.onClickUpdate = onClickUpdate;
        this.onClickRubbishBin = onClickRubbishBin;
        this.onClickMinus = onClickMinus;
        this.onClickPlus = onClickPlus;
    }

    public /* synthetic */ CheckoutItemAdapter(Function1 function1, Function1 function2, Function1 function3, Function1 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function1, (i & 2) != 0 ? null : function2, (i & 4) != 0 ? null : function3, (i & 8) != 0 ? null : function4);
    }

    public void onBindViewHolder(ItemViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.bind((CheckOutItemDisplayModel) item, position, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.l1
            public final Object invoke(Object obj) {
                return CheckoutItemAdapter.onBindViewHolder$lambda$0(this.a, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.m1
            public final Object invoke(Object obj) {
                return CheckoutItemAdapter.onBindViewHolder$lambda$1(this.a, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.n1
            public final Object invoke(Object obj) {
                return CheckoutItemAdapter.onBindViewHolder$lambda$2(this.a, (Pair) obj);
            }
        }, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.o1
            public final Object invoke(Object obj) {
                return CheckoutItemAdapter.onBindViewHolder$lambda$3(this.a, (Pair) obj);
            }
        });
    }

    public ItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CommerceCheckoutItemBinding commerceCheckoutItemBindingInflate = CommerceCheckoutItemBinding.inflate(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(commerceCheckoutItemBindingInflate, "inflate(...)");
        ItemViewHolder itemViewHolder = new ItemViewHolder(commerceCheckoutItemBindingInflate);
        ((RecyclerView.f0) itemViewHolder).itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return itemViewHolder;
    }

    public CheckoutItemAdapter(Function1<? super Integer, Unit> function1, Function1<? super Integer, Unit> function2, Function1<? super Pair<Integer, Integer>, Unit> function3, Function1<? super Pair<Integer, Integer>, Unit> function4) {
        super(DIFF_CALLBACK);
        this.onClickUpdate = function1;
        this.onClickRubbishBin = function2;
        this.onClickMinus = function3;
        this.onClickPlus = function4;
    }
}

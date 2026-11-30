package com.disney.wdpro.sag.bag.adapter;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagRecyclerAdapter;
import com.disney.wdpro.sag.bag.di.MyBagModule;
import com.disney.wdpro.sag.common.ScanAndGoParcelableViewType;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001+B'\b\u0007\u0012\u001c\b\u0001\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\u001b\u0010\u000eJ\u001d\u0010 \u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\f¢\u0006\u0004\b%\u0010\u0019J\r\u0010&\u001a\u00020\u0004¢\u0006\u0004\b&\u0010\u0013J\r\u0010'\u001a\u00020\u0004¢\u0006\u0004\b'\u0010\u0013J\r\u0010(\u001a\u00020\u0004¢\u0006\u0004\b(\u0010\u0013J\r\u0010)\u001a\u00020\u001c¢\u0006\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/sag/bag/adapter/MyBagRecyclerAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/sag/common/ScanAndGoParcelableViewType;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "<init>", "(Ljava/util/Map;)V", "", "Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;", "itemList", "", "addNewScannedProduct", "(Ljava/util/List;)V", "modelToRemove", "removeItemProduct", "(Lcom/disney/wdpro/sag/bag/adapter/MyBagItemDelegateAdapter$Model;Ljava/util/List;)V", "getBagItemsCount", "()I", "", "disclaimer", "showDisneyDiscountDisclaimer", "(Ljava/lang/String;)V", "removeDisneyDiscountDisclaimer", "()V", "models", "restoreItems", "", "discountsInCartEnabled", "Lcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$Model;", "model", "addOrRemoveDiscountsFaqLink", "(ZLcom/disney/wdpro/sag/bag/adapter/FooterBagDiscountsFaqDa$Model;)V", "Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Model;", "addDvicBanner", "(Lcom/disney/wdpro/sag/bag/adapter/DvicBannerDelegateAdapter$Model;)V", "removeDvicBanner", "getIndexLastItem", "getIndexFooter", "getIndexDisneyDiscount", "hasDisneyDiscount", "()Z", "Companion", "scan-and-go-lib_release"}, k = 1, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyBagRecyclerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyBagRecyclerAdapter.kt\ncom/disney/wdpro/sag/bag/adapter/MyBagRecyclerAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,130:1\n1788#2,4:131\n360#2,7:135\n360#2,7:142\n360#2,7:149\n360#2,7:156\n360#2,7:163\n360#2,7:170\n360#2,7:177\n*S KotlinDebug\n*F\n+ 1 MyBagRecyclerAdapter.kt\ncom/disney/wdpro/sag/bag/adapter/MyBagRecyclerAdapter\n*L\n47#1:131,4\n85#1:135,7\n92#1:142,7\n101#1:149,7\n102#1:156,7\n111#1:163,7\n120#1:170,7\n122#1:177,7\n*E\n"})
public final class MyBagRecyclerAdapter extends e<ScanAndGoParcelableViewType> {
    private static final int POSITION_FOR_ADDING_NEW_ITEM = 1;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MyBagRecyclerAdapter(@Named(MyBagModule.MY_BAG_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addNewScannedProduct$lambda$0(ScanAndGoParcelableViewType scanAndGoParcelableViewType) {
        return scanAndGoParcelableViewType instanceof MyBagItemDelegateAdapter.Model;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void removeItemProduct$default(MyBagRecyclerAdapter myBagRecyclerAdapter, MyBagItemDelegateAdapter.Model model, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        myBagRecyclerAdapter.removeItemProduct(model, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeItemProduct$lambda$0(ScanAndGoParcelableViewType scanAndGoParcelableViewType) {
        return scanAndGoParcelableViewType instanceof MyBagItemDelegateAdapter.Model;
    }

    public static /* synthetic */ void showDisneyDiscountDisclaimer$default(MyBagRecyclerAdapter myBagRecyclerAdapter, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        myBagRecyclerAdapter.showDisneyDiscountDisclaimer(str);
    }

    public final void addDvicBanner(@NotNull DvicBannerDelegateAdapter.Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        List list = ((e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((ScanAndGoParcelableViewType) it.next()).getViewType() == 4210) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            List list2 = ((e) this).items;
            Intrinsics.checkNotNullExpressionValue(list2, "items");
            Iterator it2 = list2.iterator();
            int i2 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i2 = -1;
                    break;
                } else {
                    if (((ScanAndGoParcelableViewType) it2.next()).getViewType() == 4209) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            if (i2 != -1) {
                int i3 = i2 + 1;
                ((e) this).items.add(i3, model);
                notifyItemInserted(i3);
            }
        }
    }

    public final void addNewScannedProduct(@NotNull List<MyBagItemDelegateAdapter.Model> itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        if (d.a(((e) this).items) || ((e) this).items.size() < 1) {
            return;
        }
        List list = ((e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        CollectionsKt.removeAll(list, new Function1() { // from class: g60.q
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MyBagRecyclerAdapter.addNewScannedProduct$lambda$0((ScanAndGoParcelableViewType) obj));
            }
        });
        List<MyBagItemDelegateAdapter.Model> list2 = itemList;
        ((e) this).items.addAll(1, list2);
        notifyItemInserted(1);
        notifyItemRangeChanged(2, list2.size() - 1);
    }

    public final void addOrRemoveDiscountsFaqLink(boolean discountsInCartEnabled, @NotNull FooterBagDiscountsFaqDa.Model model) {
        int indexFooter;
        Intrinsics.checkNotNullParameter(model, "model");
        int i = 0;
        if (!discountsInCartEnabled) {
            List list = ((e) this).items;
            Intrinsics.checkNotNullExpressionValue(list, "items");
            Iterator it = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else {
                    if (((ScanAndGoParcelableViewType) it.next()).getViewType() == 4209) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            if (i2 != -1) {
                ((e) this).items.remove(i2);
                notifyItemRemoved(i2);
                return;
            }
            return;
        }
        List list2 = ((e) this).items;
        Intrinsics.checkNotNullExpressionValue(list2, "items");
        Iterator it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            } else if (((ScanAndGoParcelableViewType) it2.next()).getViewType() == 4209) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1 && (indexFooter = getIndexFooter()) != -1) {
            int i3 = indexFooter + 1;
            ((e) this).items.add(i3, model);
            notifyItemInserted(i3);
        }
    }

    public final int getBagItemsCount() {
        List list = ((e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        List list2 = list;
        int i = 0;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return 0;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (((ScanAndGoParcelableViewType) it.next()).getViewType() == 4201 && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    public final int getIndexDisneyDiscount() {
        List list = ((e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((ScanAndGoParcelableViewType) it.next()) instanceof DisneyDiscountDelegateAdapter.Model) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final int getIndexFooter() {
        List list = ((e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((ScanAndGoParcelableViewType) it.next()) instanceof FooterCheckoutTotalWidgetDelegateAdapter.Model) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final int getIndexLastItem() {
        return getItemCount() - 1;
    }

    public final boolean hasDisneyDiscount() {
        return getIndexDisneyDiscount() >= 0;
    }

    public final void removeDisneyDiscountDisclaimer() {
        int indexDisneyDiscount = getIndexDisneyDiscount();
        if (indexDisneyDiscount >= 0) {
            ((e) this).items.remove(indexDisneyDiscount);
            notifyItemRemoved(indexDisneyDiscount);
        }
    }

    public final void removeDvicBanner() {
        List list = ((e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((ScanAndGoParcelableViewType) it.next()).getViewType() == 4210) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            ((e) this).items.remove(i);
            notifyItemRemoved(i);
        }
    }

    public final void removeItemProduct(@NotNull MyBagItemDelegateAdapter.Model modelToRemove, @Nullable List<MyBagItemDelegateAdapter.Model> itemList) {
        Intrinsics.checkNotNullParameter(modelToRemove, "modelToRemove");
        int iIndexOf = ((e) this).items.indexOf(modelToRemove);
        if (itemList != null) {
            List list = ((e) this).items;
            Intrinsics.checkNotNullExpressionValue(list, "items");
            CollectionsKt.removeAll(list, new Function1() { // from class: g60.p
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(MyBagRecyclerAdapter.removeItemProduct$lambda$0((ScanAndGoParcelableViewType) obj));
                }
            });
            ((e) this).items.addAll(1, itemList);
        } else if (iIndexOf >= 0) {
            ((e) this).items.remove(iIndexOf);
        }
        if (iIndexOf >= 0) {
            notifyItemRemoved(iIndexOf);
        }
        if (itemList != null) {
            notifyItemRangeChanged(1, itemList.size());
        }
    }

    public final void restoreItems(@NotNull List<? extends ScanAndGoParcelableViewType> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        ((e) this).items.clear();
        ((e) this).items.addAll(models);
        notifyDataSetChanged();
    }

    public final void showDisneyDiscountDisclaimer(@Nullable String disclaimer) {
        DisneyDiscountDelegateAdapter.Model model = new DisneyDiscountDelegateAdapter.Model(Integer.valueOf(R.drawable.ic_sparkle), disclaimer);
        int indexDisneyDiscount = getIndexDisneyDiscount();
        if (indexDisneyDiscount >= 0) {
            ((e) this).items.set(indexDisneyDiscount, model);
            notifyItemChanged(indexDisneyDiscount);
        } else {
            int indexFooter = getIndexFooter();
            ((e) this).items.add(indexFooter, model);
            notifyItemInserted(indexFooter);
        }
    }
}

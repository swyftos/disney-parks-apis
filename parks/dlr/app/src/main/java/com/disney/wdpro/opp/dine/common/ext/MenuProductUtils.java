package com.disney.wdpro.opp.dine.common.ext;

import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppDisclaimer;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.TypeDisclaimer;
import com.disney.wdpro.opp.dine.ui.model.ProductDisclaimerRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductInlineDisclaimerRecyclerModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003\u001a\u0010\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0003\u001a\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001*\u00020\u00032\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"filterIconDisclaimers", "", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OppDisclaimer;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "mapDisclaimerRecyclerModels", "Lcom/disney/wdpro/opp/dine/ui/model/ProductDisclaimerRecyclerModel;", "mapInlineDisclaimerRecyclerModels", "Lcom/disney/wdpro/opp/dine/ui/model/ProductInlineDisclaimerRecyclerModel;", "defaultIcon", "", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "MenuProductUtils")
@SourceDebugExtension({"SMAP\nMenuProductExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuProductExt.kt\ncom/disney/wdpro/opp/dine/common/ext/MenuProductUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,47:1\n774#2:48\n865#2,2:49\n774#2:51\n865#2,2:52\n1563#2:54\n1634#2,3:55\n774#2:58\n865#2,2:59\n1563#2:61\n1634#2,3:62\n*S KotlinDebug\n*F\n+ 1 MenuProductExt.kt\ncom/disney/wdpro/opp/dine/common/ext/MenuProductUtils\n*L\n16#1:48\n16#1:49,2\n24#1:51\n24#1:52,2\n25#1:54\n25#1:55,3\n33#1:58\n33#1:59,2\n34#1:61\n34#1:62,3\n*E\n"})
public final class MenuProductUtils {
    @NotNull
    public static final List<OppDisclaimer> filterIconDisclaimers(@NotNull MenuProduct menuProduct) {
        String mediaUrl;
        Intrinsics.checkNotNullParameter(menuProduct, "<this>");
        List<OppDisclaimer> disclaimers = menuProduct.getDisclaimers();
        Intrinsics.checkNotNullExpressionValue(disclaimers, "getDisclaimers(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : disclaimers) {
            OppDisclaimer oppDisclaimer = (OppDisclaimer) obj;
            if (oppDisclaimer.getType() == TypeDisclaimer.DISCLAIMER && (mediaUrl = oppDisclaimer.getMediaUrl()) != null && mediaUrl.length() != 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toList(arrayList);
    }

    @NotNull
    public static final List<ProductDisclaimerRecyclerModel> mapDisclaimerRecyclerModels(@NotNull MenuProduct menuProduct) {
        Intrinsics.checkNotNullParameter(menuProduct, "<this>");
        List<OppDisclaimer> disclaimers = menuProduct.getDisclaimers();
        Intrinsics.checkNotNullExpressionValue(disclaimers, "getDisclaimers(...)");
        ArrayList<OppDisclaimer> arrayList = new ArrayList();
        for (Object obj : disclaimers) {
            if (((OppDisclaimer) obj).getType() == TypeDisclaimer.DISCLAIMER) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (OppDisclaimer oppDisclaimer : arrayList) {
            arrayList2.add(new ProductDisclaimerRecyclerModel(oppDisclaimer.getTitle(), oppDisclaimer.getText(), oppDisclaimer.getMediaUrl()));
        }
        return CollectionsKt.toList(arrayList2);
    }

    @NotNull
    public static final List<ProductInlineDisclaimerRecyclerModel> mapInlineDisclaimerRecyclerModels(@NotNull MenuProduct menuProduct, int i) {
        Intrinsics.checkNotNullParameter(menuProduct, "<this>");
        List<OppDisclaimer> disclaimers = menuProduct.getDisclaimers();
        Intrinsics.checkNotNullExpressionValue(disclaimers, "getDisclaimers(...)");
        ArrayList<OppDisclaimer> arrayList = new ArrayList();
        for (Object obj : disclaimers) {
            if (((OppDisclaimer) obj).getType() == TypeDisclaimer.INLINE_DISCLAIMER) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (OppDisclaimer oppDisclaimer : arrayList) {
            arrayList2.add(new ProductInlineDisclaimerRecyclerModel(oppDisclaimer.getId(), oppDisclaimer.getTitle(), oppDisclaimer.getText(), oppDisclaimer.getLink(), oppDisclaimer.getMediaUrl(), true, i));
        }
        return CollectionsKt.toMutableList(arrayList2);
    }
}

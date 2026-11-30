package com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import com.disney.wdpro.dine.mvvm.common.adapter.ReceiptEntryModel;
import com.disney.wdpro.dine.mvvm.common.adapter.TotalPaymentModel;
import com.disney.wdpro.dine.mvvm.common.adapter.VisaLabelModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.LoaderViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.PaymentDetailModelWrapper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "<init>", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmRecyclerModelWrapper;", "model", "", "updateModelWrapper", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmRecyclerModelWrapper;)V", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "loaderModel", "showLoader", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;)V", "hideLoader", "()V", "getLoaderIndex", "()I", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineConfirmAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineConfirmAdapter.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ListExtensionsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1#2:66\n49#3:67\n50#3,4:75\n363#4,7:68\n363#4,7:79\n*S KotlinDebug\n*F\n+ 1 DineConfirmAdapter.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/DineConfirmAdapter\n*L\n58#1:67\n58#1:75,4\n58#1:68,7\n64#1:79,7\n*E\n"})
public final class DineConfirmAdapter extends com.disney.wdpro.commons.adapter.e<g> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineConfirmAdapter(@NotNull Map<Integer, ? extends com.disney.wdpro.commons.adapter.c<?, ?>> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    public final int getLoaderIndex() {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((g) it.next()) instanceof LoaderViewBinder.LoaderRecyclerModel) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void hideLoader() {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((g) it.next()) instanceof LoaderViewBinder.LoaderRecyclerModel) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(i);
            notifyItemRemoved(i);
        }
    }

    public final void showLoader(@NotNull LoaderViewBinder.LoaderRecyclerModel loaderModel) {
        Intrinsics.checkNotNullParameter(loaderModel, "loaderModel");
        if (((com.disney.wdpro.commons.adapter.e) this).items.contains(loaderModel)) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.add(loaderModel);
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        notifyItemInserted(CollectionsKt.getLastIndex(list));
    }

    public final void updateModelWrapper(@NotNull DineConfirmRecyclerModelWrapper model) {
        Intrinsics.checkNotNullParameter(model, "model");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        list.clear();
        list.add(model.getReservationDateRecyclerModel());
        list.add(model.getFacilityDetailsRecyclerModel());
        list.add(model.getReservationInfoRecyclerModel());
        List<g> addOnModels = model.getAddOnModels();
        if (addOnModels != null) {
            list.addAll(addOnModels);
        }
        list.add(model.getReservationContactRecyclerModel());
        PaymentDetailModelWrapper paymentDetailModelWrapper = model.getPaymentDetailModelWrapper();
        if (paymentDetailModelWrapper != null) {
            list.add(paymentDetailModelWrapper.getHeaderWithDescriptionModel());
            List<ReceiptEntryModel> purchaseEntryModels = paymentDetailModelWrapper.getPurchaseEntryModels();
            if (purchaseEntryModels != null) {
                list.addAll(purchaseEntryModels);
            }
            List<ReceiptEntryModel> calculationEntryModels = paymentDetailModelWrapper.getCalculationEntryModels();
            if (calculationEntryModels != null) {
                list.add(new HorizontalGrayLineDA.Model(null, null, null, null, 15, null));
                list.addAll(calculationEntryModels);
            }
            TotalPaymentModel totalPaymentModel = paymentDetailModelWrapper.getTotalPaymentModel();
            if (totalPaymentModel != null) {
                list.add(new HorizontalGrayLineDA.Model(null, null, null, null, 15, null));
                list.add(totalPaymentModel);
            }
            list.add(new HorizontalGrayLineDA.Model(null, null, null, null, 15, null));
            VisaLabelModel visaLabelModel = paymentDetailModelWrapper.getVisaLabelModel();
            if (visaLabelModel != null) {
                list.add(visaLabelModel);
            }
        }
        list.add(model.getPaymentInfoRecyclerModel());
        SpecialRequestRecyclerModel specialRequestRecyclerModel = model.getSpecialRequestRecyclerModel();
        if (specialRequestRecyclerModel != null) {
            list.add(specialRequestRecyclerModel);
        }
        ConflictItemRecyclerModel conflictItemRecyclerModel = model.getConflictItemRecyclerModel();
        if (conflictItemRecyclerModel != null) {
            list.add(conflictItemRecyclerModel);
        }
        list.add(model.getGuestPoliciesRecyclerModel());
        notifyDataSetChanged();
    }
}

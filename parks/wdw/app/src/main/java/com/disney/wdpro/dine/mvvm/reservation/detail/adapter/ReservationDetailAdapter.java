package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import com.disney.wdpro.dine.mvvm.common.adapter.ExpandableHeaderRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import com.disney.wdpro.dine.mvvm.common.adapter.ReceiptEntryModel;
import com.disney.wdpro.dine.mvvm.common.adapter.SimpleTextRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.CreditCardRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.LoaderViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.PaymentDetailModelWrapper;
import com.disney.wdpro.dinecheckin.checkin.interactor.adapter.ReservationDetailCheckInSectionDelegateAdapter;
import com.disney.wdpro.dinecheckin.services.checkin.model.AdapterExtensionsKt;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\rJ\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\rJ\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\rJ\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\rJ\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\rJ\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\rJ\u0015\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\rJ\u0015\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\rJ\u0015\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\rJ\r\u0010 \u001a\u00020\u000b¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0004¢\u0006\u0004\b$\u0010#¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "<init>", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "modelWrapper", "", "setInitialModelWrapper", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$Model;", "genericPageModel", "setGenericPage", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$Model;)V", "expandReservationDetails", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "expandableHeaderRecyclerModel", "collapseReservationDetails", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;)V", "expandAddOnDetails", "collapseAddOnDetails", "displayLoaderToReservationActions", "replaceLoaderWithReservationActions", "displayLoaderToCancelConfirmation", "showCancelConfirmation", "hideCancelConfirmation", "reservationDetailModelWrapper", "insertOrUpdateCheckInSection", "hideCheckInSection", "()V", "getLoaderIndex", "()I", "getDescriptionModelPosition", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReservationDetailAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationDetailAdapter.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ListExtensionsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,230:1\n1#2:231\n27#3,5:232\n38#3,5:237\n27#3,5:242\n27#3,5:247\n27#3,5:252\n27#3,5:257\n49#3:262\n50#3,4:270\n27#3,5:274\n27#3,5:279\n27#3,5:284\n49#3:289\n50#3,4:297\n27#3,5:301\n49#3:306\n50#3,4:314\n363#4,7:263\n363#4,7:290\n363#4,7:307\n363#4,7:318\n363#4,7:325\n*S KotlinDebug\n*F\n+ 1 ReservationDetailAdapter.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAdapter\n*L\n50#1:232,5\n94#1:237,5\n110#1:242,5\n126#1:247,5\n132#1:252,5\n142#1:257,5\n154#1:262\n154#1:270,4\n166#1:274,5\n178#1:279,5\n191#1:284,5\n205#1:289\n205#1:297,4\n211#1:301,5\n220#1:306\n220#1:314,4\n154#1:263,7\n205#1:290,7\n220#1:307,7\n226#1:318,7\n228#1:325,7\n*E\n"})
public final class ReservationDetailAdapter extends com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReservationDetailAdapter(@NotNull Map<Integer, ? extends com.disney.wdpro.commons.adapter.c<?, ?>> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    public final void collapseAddOnDetails(@NotNull ReservationDetailModelWrapper modelWrapper) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        ExpandableHeaderRecyclerModel addOnsExpandableHeaderModel = modelWrapper.getAddOnsExpandableHeaderModel();
        if (addOnsExpandableHeaderModel != null) {
            Intrinsics.checkNotNull(list);
            int iIndexOf = list.indexOf(addOnsExpandableHeaderModel);
            if (iIndexOf != -1) {
                list.set(iIndexOf, addOnsExpandableHeaderModel);
                notifyItemChanged(iIndexOf);
            }
        }
        ReservationDetailAddOnDetailsViewBinder.Model addOnDetailsModel = modelWrapper.getAddOnDetailsModel();
        if (addOnDetailsModel != null) {
            Intrinsics.checkNotNull(list);
            int iIndexOf2 = list.indexOf(addOnDetailsModel);
            if (iIndexOf2 != -1) {
                list.remove(iIndexOf2);
                notifyItemRemoved(iIndexOf2);
            }
        }
    }

    public final void collapseReservationDetails(@NotNull ExpandableHeaderRecyclerModel expandableHeaderRecyclerModel) {
        Intrinsics.checkNotNullParameter(expandableHeaderRecyclerModel, "expandableHeaderRecyclerModel");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        int iLastIndexOf = list.lastIndexOf(expandableHeaderRecyclerModel);
        if (iLastIndexOf != -1) {
            int size = ((com.disney.wdpro.commons.adapter.e) this).items.size();
            int i = iLastIndexOf + 1;
            ListIterator listIterator = ((com.disney.wdpro.commons.adapter.e) this).items.listIterator(i);
            while (listIterator.hasNext()) {
                listIterator.next();
                listIterator.remove();
            }
            notifyItemChanged(iLastIndexOf);
            notifyItemRangeRemoved(i, size - ((com.disney.wdpro.commons.adapter.e) this).items.size());
        }
    }

    public final void displayLoaderToCancelConfirmation(@NotNull ReservationDetailModelWrapper modelWrapper) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        int iIndexOf = list.indexOf(modelWrapper.getConfirmCancellationModel());
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.set(iIndexOf, modelWrapper.getLoaderModel());
            try {
                notifyItemChanged(iIndexOf);
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
        }
    }

    public final void displayLoaderToReservationActions(@NotNull ReservationDetailModelWrapper modelWrapper) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        ReservationActionsRecyclerModel reservationActionsRecyclerModel = modelWrapper.getReservationActionsRecyclerModel();
        Intrinsics.checkNotNull(reservationActionsRecyclerModel);
        int iIndexOf = list.indexOf(reservationActionsRecyclerModel);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.set(iIndexOf, modelWrapper.getLoaderModel());
            try {
                notifyItemChanged(iIndexOf);
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
        }
    }

    public final void expandAddOnDetails(@NotNull ReservationDetailModelWrapper modelWrapper) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        ExpandableHeaderRecyclerModel addOnsExpandableHeaderModel = modelWrapper.getAddOnsExpandableHeaderModel();
        if (addOnsExpandableHeaderModel != null) {
            List list = ((com.disney.wdpro.commons.adapter.e) this).items;
            Intrinsics.checkNotNullExpressionValue(list, "items");
            int iIndexOf = list.indexOf(addOnsExpandableHeaderModel);
            if (iIndexOf != -1) {
                List list2 = ((com.disney.wdpro.commons.adapter.e) this).items;
                list2.set(iIndexOf, addOnsExpandableHeaderModel);
                ReservationDetailAddOnDetailsViewBinder.Model addOnDetailsModel = modelWrapper.getAddOnDetailsModel();
                if (addOnDetailsModel != null) {
                    int i = iIndexOf + 1;
                    list2.add(i, addOnDetailsModel);
                    notifyItemInserted(i);
                }
                notifyItemChanged(iIndexOf);
            }
        }
    }

    public final void expandReservationDetails(@NotNull ReservationDetailModelWrapper modelWrapper) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        int iIndexOf = list.indexOf(modelWrapper.getReservationDetailsExpandableHeaderModel());
        if (iIndexOf != -1) {
            int size = ((com.disney.wdpro.commons.adapter.e) this).items.size();
            List list2 = ((com.disney.wdpro.commons.adapter.e) this).items;
            list2.set(iIndexOf, modelWrapper.getReservationDetailsExpandableHeaderModel());
            AdapterExtensionsKt.addIfPresent(this, modelWrapper.getPriceRangeRecyclerModel());
            AdapterExtensionsKt.addIfPresent(this, modelWrapper.getCuisineTypeRecyclerModel());
            AdapterExtensionsKt.addIfPresent(this, modelWrapper.getExperienceTypeRecyclerModel());
            AdapterExtensionsKt.addIfPresent(this, modelWrapper.getDescriptionRecyclerModel());
            SpecialRequestModelWrapper specialRequestModelWrapper = modelWrapper.getSpecialRequestModelWrapper();
            if (specialRequestModelWrapper != null) {
                list2.add(specialRequestModelWrapper.getHeaderWithDescriptionModel());
                Iterator<SpecialRequestTypeRecyclerModel> it = specialRequestModelWrapper.getSpecialRequestTypeModels().iterator();
                while (it.hasNext()) {
                    list2.add(it.next());
                    list2.add(new HorizontalGrayLineDA.Model(null, null, null, null, 15, null));
                }
                list2.add(specialRequestModelWrapper.getSpecialRequestContentDescription());
            }
            PaymentDetailModelWrapper paymentDetailModelWrapper = modelWrapper.getPaymentDetailModelWrapper();
            if (paymentDetailModelWrapper != null && paymentDetailModelWrapper.getTotalPaymentModel() != null) {
                list2.add(paymentDetailModelWrapper.getHeaderWithDescriptionModel());
                List<ReceiptEntryModel> purchaseEntryModels = paymentDetailModelWrapper.getPurchaseEntryModels();
                if (purchaseEntryModels != null) {
                    list2.addAll(purchaseEntryModels);
                    list2.add(new HorizontalGrayLineDA.Model(null, null, null, null, 15, null));
                }
                List<ReceiptEntryModel> calculationEntryModels = paymentDetailModelWrapper.getCalculationEntryModels();
                if (calculationEntryModels != null) {
                    list2.addAll(calculationEntryModels);
                    list2.add(new HorizontalGrayLineDA.Model(null, null, null, null, 15, null));
                }
                CreditCardRecyclerModel creditCardRecyclerModel = paymentDetailModelWrapper.getCreditCardRecyclerModel();
                if (creditCardRecyclerModel != null) {
                    list2.add(creditCardRecyclerModel);
                    list2.add(new HorizontalGrayLineDA.Model(null, null, null, null, 15, null));
                }
                list2.add(paymentDetailModelWrapper.getTotalPaymentModel());
            }
            AdapterExtensionsKt.addIfPresent(this, modelWrapper.getCakeBannerRecyclerModel());
            notifyItemChanged(iIndexOf);
            notifyItemRangeInserted(iIndexOf + 1, ((com.disney.wdpro.commons.adapter.e) this).items.size() - size);
        }
    }

    public final int getDescriptionModelPosition() {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((com.disney.wdpro.commons.adapter.g) it.next()) instanceof SimpleTextRecyclerModel) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final int getLoaderIndex() {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((com.disney.wdpro.commons.adapter.g) it.next()) instanceof LoaderViewBinder.LoaderRecyclerModel) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void hideCancelConfirmation(@NotNull ReservationDetailModelWrapper modelWrapper) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        int iIndexOf = list.indexOf(modelWrapper.getConfirmCancellationModel());
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.set(iIndexOf, modelWrapper.getReservationActionsRecyclerModel());
            try {
                notifyItemChanged(iIndexOf, Unit.INSTANCE);
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
        }
    }

    public final void hideCheckInSection() {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((com.disney.wdpro.commons.adapter.g) it.next()) instanceof ReservationDetailCheckInSectionDelegateAdapter.Model) {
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

    public final void insertOrUpdateCheckInSection(@NotNull ReservationDetailModelWrapper reservationDetailModelWrapper) {
        Intrinsics.checkNotNullParameter(reservationDetailModelWrapper, "reservationDetailModelWrapper");
        ReservationDetailCheckInSectionDelegateAdapter.Model checkInModel = reservationDetailModelWrapper.getCheckInModel();
        if (checkInModel != null) {
            List list = ((com.disney.wdpro.commons.adapter.e) this).items;
            Intrinsics.checkNotNullExpressionValue(list, "items");
            Iterator it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (((com.disney.wdpro.commons.adapter.g) it.next()) instanceof ReservationDetailCheckInSectionDelegateAdapter.Model) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                ((com.disney.wdpro.commons.adapter.e) this).items.set(i, checkInModel);
                notifyItemChanged(i);
                return;
            }
            List list2 = ((com.disney.wdpro.commons.adapter.e) this).items;
            Intrinsics.checkNotNullExpressionValue(list2, "items");
            int iIndexOf = list2.indexOf(reservationDetailModelWrapper.getReservationInfoRecyclerModel());
            if (iIndexOf != -1) {
                int i2 = iIndexOf + 1;
                ((com.disney.wdpro.commons.adapter.e) this).items.add(i2, checkInModel);
                notifyItemInserted(i2);
            }
        }
    }

    public final void replaceLoaderWithReservationActions(@NotNull ReservationDetailModelWrapper modelWrapper) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((com.disney.wdpro.commons.adapter.g) it.next()) instanceof LoaderViewBinder.LoaderRecyclerModel) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.set(i, modelWrapper.getReservationActionsRecyclerModel());
            try {
                notifyItemChanged(i);
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
        }
    }

    public final void setGenericPage(@NotNull GenericDineReservationDA.Model genericPageModel) {
        Intrinsics.checkNotNullParameter(genericPageModel, "genericPageModel");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        list.clear();
        list.add(genericPageModel);
        notifyDataSetChanged();
    }

    public final void setInitialModelWrapper(@NotNull ReservationDetailModelWrapper modelWrapper) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        list.clear();
        list.add(modelWrapper.getReservationDateRecyclerModel());
        list.add(modelWrapper.getFacilityDetailsRecyclerModel());
        list.add(modelWrapper.getReservationInfoRecyclerModel());
        List<com.disney.wdpro.commons.adapter.g> addOnModels = modelWrapper.getAddOnModels();
        if (addOnModels != null) {
            list.addAll(addOnModels);
        }
        AdapterExtensionsKt.addIfPresent(this, modelWrapper.getAddOnsExpandableHeaderModel());
        AdapterExtensionsKt.addIfPresent(this, modelWrapper.getCheckInModel());
        AdapterExtensionsKt.addIfPresent(this, modelWrapper.getGuestMessageRecyclerModel());
        AdapterExtensionsKt.addIfPresent(this, modelWrapper.getReservationActionsRecyclerModel());
        AdapterExtensionsKt.addIfPresent(this, modelWrapper.getReservationPartyRecyclerModel());
        AdapterExtensionsKt.addIfPresent(this, modelWrapper.getReservationFacilityMoreActionsRecyclerModel());
        list.add(modelWrapper.getReservationDetailsExpandableHeaderModel());
        notifyDataSetChanged();
    }

    public final void showCancelConfirmation(@NotNull ReservationDetailModelWrapper modelWrapper) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        ReservationActionsRecyclerModel reservationActionsRecyclerModel = modelWrapper.getReservationActionsRecyclerModel();
        Intrinsics.checkNotNull(reservationActionsRecyclerModel);
        int iIndexOf = list.indexOf(reservationActionsRecyclerModel);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.set(iIndexOf, modelWrapper.getConfirmCancellationModel());
            try {
                notifyItemChanged(iIndexOf, Unit.INSTANCE);
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
        }
    }
}

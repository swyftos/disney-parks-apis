package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/SelectedAddOnBottomSheetRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/SelectedAddOnBottomSheetDetailModel;", "addOnDetail", "", CBDineDetailConstants.SUBTITLE, "", "options", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/SelectedAddOnBottomSheetDetailModel;Ljava/lang/String;Ljava/util/List;)V", "", "getViewType", "()I", "", "shouldIncludePriceView", "()Z", "shouldIncludeMultiPriceView", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/SelectedAddOnBottomSheetDetailModel;", "getAddOnDetail", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/SelectedAddOnBottomSheetDetailModel;", "Ljava/lang/String;", "getSubtitle", "()Ljava/lang/String;", "Ljava/util/List;", "getOptions", "()Ljava/util/List;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectedAddOnBottomSheetRecyclerModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectedAddOnBottomSheetRecyclerModel.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/SelectedAddOnBottomSheetRecyclerModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,33:1\n1696#2,8:34\n*S KotlinDebug\n*F\n+ 1 SelectedAddOnBottomSheetRecyclerModel.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/SelectedAddOnBottomSheetRecyclerModel\n*L\n23#1:34,8\n*E\n"})
public final class SelectedAddOnBottomSheetRecyclerModel implements g {

    @NotNull
    private final SelectedAddOnBottomSheetDetailModel addOnDetail;

    @NotNull
    private final List<g> options;

    @Nullable
    private final String subtitle;

    public SelectedAddOnBottomSheetRecyclerModel(@NotNull SelectedAddOnBottomSheetDetailModel selectedAddOnBottomSheetDetailModel, @Nullable String str, @NotNull List<g> list) {
        Intrinsics.checkNotNullParameter(selectedAddOnBottomSheetDetailModel, "addOnDetail");
        Intrinsics.checkNotNullParameter(list, "options");
        this.addOnDetail = selectedAddOnBottomSheetDetailModel;
        this.subtitle = str;
        this.options = list;
    }

    @NotNull
    public final SelectedAddOnBottomSheetDetailModel getAddOnDetail() {
        return this.addOnDetail;
    }

    @NotNull
    public final List<g> getOptions() {
        return this.options;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 801;
    }

    public final boolean shouldIncludeMultiPriceView() {
        List<g> list = this.options;
        Integer numValueOf = null;
        if (!TypeIntrinsics.isMutableList(list)) {
            list = null;
        }
        if (list != null) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (hashSet.add(Integer.valueOf(((AddOnSelectionViewBinder.AddOnSelectionOptionModel) obj).getPrice().getCents()))) {
                    arrayList.add(obj);
                }
            }
            numValueOf = Integer.valueOf(arrayList.size());
        }
        return Intrinsics.areEqual(numValueOf, 1);
    }

    public final boolean shouldIncludePriceView() {
        return this.options.size() == 1;
    }

    public /* synthetic */ SelectedAddOnBottomSheetRecyclerModel(SelectedAddOnBottomSheetDetailModel selectedAddOnBottomSheetDetailModel, String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(selectedAddOnBottomSheetDetailModel, (i & 2) != 0 ? null : str, list);
    }
}

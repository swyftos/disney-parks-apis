package com.disney.wdpro.dine.mvvm.booking.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.model.FinderItemUtils;
import com.disney.wdpro.dine.mvvm.common.model.StringExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.TextViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.LayoutDineShowtimesGroupingBinding;
import com.disney.wdpro.dine.ui.databinding.RowDineBookingSearchCardChildViewBinding;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineViewUtils;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.ProgressWheel;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0014\u0015\u0016B\u0013\b\u0007\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00060\u0002R\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ActionListener;", "actionListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ActionListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ActionListener;", "getActionListener", "()Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ActionListener;", "Companion", "ViewHolder", "ActionListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchResultCardDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultCardDA.kt\ncom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,203:1\n1#2:204\n*E\n"})
public final class SearchResultCardDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, SearchResultCardRecyclerModel> {
    public static final int VIEW_TYPE = 201;

    @Nullable
    private final ActionListener actionListener;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\"\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ActionListener;", "", "onResultTimeSelected", "", "product", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "searchResultTimeModel", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "selectedResult", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;", "position", "", "onResultCardSelected", "waitTimeStatus", "Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "onViewAvailableOptionsSelected", "item", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionListener {
        void onResultCardSelected(@NotNull SearchResultCardRecyclerModel selectedResult, @Nullable WaitTimeStatus waitTimeStatus, int position);

        void onResultTimeSelected(@Nullable ExplorerDiningProduct product, @NotNull SearchResultTimeModel searchResultTimeModel, @NotNull SearchResultCardRecyclerModel selectedResult, int position);

        void onViewAvailableOptionsSelected(@NotNull SearchResultCardRecyclerModel item);
    }

    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0000¢\u0006\u0002\b\u001eJ\u0010\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J&\u0010 \u001a\u00020\u001b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/RowDineBookingSearchCardChildViewBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA;Landroid/view/ViewGroup;)V", "restaurantOrPackageName", "Landroid/widget/TextView;", "restaurantNameForPackage", "restaurantPark", "restaurantLocation", "adultPrice", "childPrice", "availableTimesLoader", "Lcom/disney/wdpro/support/widget/ProgressWheel;", "availableTimesLayout", "Landroid/widget/LinearLayout;", "viewAvailableOptionsButton", "Landroid/widget/Button;", "resultCardOpaqueLayer", "Landroid/view/View;", "defaultImage", "reservationImage", "Landroid/widget/ImageView;", "taxAndGratuityFooter", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;", "bind$dine_ui_release", "bindTimeBricks", "populateAvailableTimesCTAs", "searchResultTimeList", "", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "layoutMealPeriodPerShowtime", "Lcom/disney/wdpro/dine/ui/databinding/LayoutDineShowtimesGroupingBinding;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchResultCardDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultCardDA.kt\ncom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,203:1\n20#2:204\n221#3:205\n222#3:208\n221#3,2:213\n1915#4,2:206\n1586#4:209\n1661#4,3:210\n1915#4,2:215\n*S KotlinDebug\n*F\n+ 1 SearchResultCardDA.kt\ncom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ViewHolder\n*L\n50#1:204\n135#1:205\n135#1:208\n147#1:213,2\n136#1:206,2\n140#1:209\n140#1:210,3\n158#1:215,2\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<RowDineBookingSearchCardChildViewBinding> {

        @NotNull
        private final TextView adultPrice;

        @NotNull
        private final LinearLayout availableTimesLayout;

        @NotNull
        private final ProgressWheel availableTimesLoader;

        @NotNull
        private final TextView childPrice;

        @NotNull
        private final TextView defaultImage;

        @NotNull
        private final ImageView reservationImage;

        @NotNull
        private final TextView restaurantLocation;

        @NotNull
        private final TextView restaurantNameForPackage;

        @NotNull
        private final TextView restaurantOrPackageName;

        @NotNull
        private final TextView restaurantPark;

        @NotNull
        private final View resultCardOpaqueLayer;

        @NotNull
        private final TextView taxAndGratuityFooter;
        final /* synthetic */ SearchResultCardDA this$0;

        @NotNull
        private final Button viewAvailableOptionsButton;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull SearchResultCardDA searchResultCardDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = searchResultCardDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            RowDineBookingSearchCardChildViewBinding rowDineBookingSearchCardChildViewBindingInflate = RowDineBookingSearchCardChildViewBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(rowDineBookingSearchCardChildViewBindingInflate, "create(...)");
            super(rowDineBookingSearchCardChildViewBindingInflate);
            TextView textView = getBinding().tvDineSearchResultRestaurantOrPackageName;
            Intrinsics.checkNotNullExpressionValue(textView, "tvDineSearchResultRestaurantOrPackageName");
            this.restaurantOrPackageName = textView;
            TextView textView2 = getBinding().tvDineSearchResultRestaurantNameForPackage;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvDineSearchResultRestaurantNameForPackage");
            this.restaurantNameForPackage = textView2;
            TextView textView3 = getBinding().tvDineSearchResultRestaurantPark;
            Intrinsics.checkNotNullExpressionValue(textView3, "tvDineSearchResultRestaurantPark");
            this.restaurantPark = textView3;
            TextView textView4 = getBinding().tvDineSearchResultRestaurantLocation;
            Intrinsics.checkNotNullExpressionValue(textView4, "tvDineSearchResultRestaurantLocation");
            this.restaurantLocation = textView4;
            TextView textView5 = getBinding().tvDineSearchResultRestaurantAdultPrice;
            Intrinsics.checkNotNullExpressionValue(textView5, "tvDineSearchResultRestaurantAdultPrice");
            this.adultPrice = textView5;
            TextView textView6 = getBinding().tvDineSearchResultRestaurantChildPrice;
            Intrinsics.checkNotNullExpressionValue(textView6, "tvDineSearchResultRestaurantChildPrice");
            this.childPrice = textView6;
            ProgressWheel progressWheel = getBinding().pwDineSearchResultAvailableTimesLoader;
            Intrinsics.checkNotNullExpressionValue(progressWheel, "pwDineSearchResultAvailableTimesLoader");
            this.availableTimesLoader = progressWheel;
            LinearLayout linearLayout = getBinding().llAvailableTimes;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "llAvailableTimes");
            this.availableTimesLayout = linearLayout;
            HyperionButton hyperionButton = getBinding().buttonAvailableTimes;
            Intrinsics.checkNotNullExpressionValue(hyperionButton, "buttonAvailableTimes");
            this.viewAvailableOptionsButton = hyperionButton;
            View view = getBinding().vDineSearchResultCardOpaqueLayer;
            Intrinsics.checkNotNullExpressionValue(view, "vDineSearchResultCardOpaqueLayer");
            this.resultCardOpaqueLayer = view;
            TextView textView7 = getBinding().defaultImage;
            Intrinsics.checkNotNullExpressionValue(textView7, "defaultImage");
            this.defaultImage = textView7;
            ImageView imageView = getBinding().ivDineSearchResultReservationImage;
            Intrinsics.checkNotNullExpressionValue(imageView, "ivDineSearchResultReservationImage");
            this.reservationImage = imageView;
            TextView textView8 = getBinding().tvDineSearchResultTaxAndGratuityFooter;
            Intrinsics.checkNotNullExpressionValue(textView8, "tvDineSearchResultTaxAndGratuityFooter");
            this.taxAndGratuityFooter = textView8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2(View view) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$3(SearchResultCardDA searchResultCardDA, SearchResultCardRecyclerModel searchResultCardRecyclerModel, ViewHolder viewHolder, View view) {
            ActionListener actionListener = searchResultCardDA.getActionListener();
            if (actionListener != null) {
                actionListener.onResultCardSelected(searchResultCardRecyclerModel, searchResultCardRecyclerModel.getWaitTimeStatus(), viewHolder.getAdapterPosition());
            }
        }

        private final void bindTimeBricks(final SearchResultCardRecyclerModel item) {
            if (Intrinsics.areEqual(item.getShowViewAvailableOptionsCTA(), Boolean.TRUE)) {
                ViewExtensionsKt.setAsGone(this.availableTimesLayout);
                TextViewExtensionsKt.setTextWithVisibility(this.viewAvailableOptionsButton, getBinding().getRoot().getContext().getString(R.string.dine_booking_search_view_available_options));
                Button button = this.viewAvailableOptionsButton;
                final SearchResultCardDA searchResultCardDA = this.this$0;
                button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.adapter.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SearchResultCardDA.ViewHolder.bindTimeBricks$lambda$0(searchResultCardDA, item, view);
                    }
                });
                return;
            }
            this.availableTimesLayout.removeAllViews();
            ViewExtensionsKt.setAsVisible(this.availableTimesLayout);
            ViewExtensionsKt.setAsGone(this.viewAvailableOptionsButton);
            Map<ExplorerDiningProduct, List<SearchResultTimeModel>> searchResultTimeMap = item.getSearchResultTimeMap();
            if (searchResultTimeMap == null || searchResultTimeMap.isEmpty()) {
                LayoutDineShowtimesGroupingBinding layoutDineShowtimesGroupingBindingInflate = LayoutDineShowtimesGroupingBinding.inflate(LayoutInflater.from(getBinding().getRoot().getContext()), this.availableTimesLayout, false);
                Intrinsics.checkNotNullExpressionValue(layoutDineShowtimesGroupingBindingInflate, "inflate(...)");
                TextView textView = layoutDineShowtimesGroupingBindingInflate.tvDineSearchShowtimeName;
                Intrinsics.checkNotNullExpressionValue(textView, "tvDineSearchShowtimeName");
                ViewExtensionsKt.setAsGone(textView);
                List<SearchResultTimeModel> searchResultTimeList = item.getSearchResultTimeList();
                Intrinsics.checkNotNull(searchResultTimeList);
                populateAvailableTimesCTAs(searchResultTimeList, item, layoutDineShowtimesGroupingBindingInflate);
                this.availableTimesLayout.addView(layoutDineShowtimesGroupingBindingInflate.getRoot());
                return;
            }
            String id = item.getFinderItem().getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            if (StringsKt.contains((CharSequence) id, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true)) {
                HashMap map = new HashMap();
                Iterator<Map.Entry<ExplorerDiningProduct, List<SearchResultTimeModel>>> it = item.getSearchResultTimeMap().entrySet().iterator();
                while (it.hasNext()) {
                    for (SearchResultTimeModel searchResultTimeModel : it.next().getValue()) {
                        map.put(searchResultTimeModel.getFormattedTime(), searchResultTimeModel);
                    }
                }
                Collection collectionValues = map.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Collection collection = collectionValues;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    arrayList.add((SearchResultTimeModel) it2.next());
                }
                List<SearchResultTimeModel> listSorted = CollectionsKt.sorted(arrayList);
                LayoutDineShowtimesGroupingBinding layoutDineShowtimesGroupingBindingInflate2 = LayoutDineShowtimesGroupingBinding.inflate(LayoutInflater.from(getBinding().getRoot().getContext()), this.availableTimesLayout, false);
                Intrinsics.checkNotNullExpressionValue(layoutDineShowtimesGroupingBindingInflate2, "inflate(...)");
                TextView textView2 = layoutDineShowtimesGroupingBindingInflate2.tvDineSearchShowtimeName;
                Intrinsics.checkNotNullExpressionValue(textView2, "tvDineSearchShowtimeName");
                ViewExtensionsKt.setAsGone(textView2);
                populateAvailableTimesCTAs(listSorted, item, layoutDineShowtimesGroupingBindingInflate2);
                this.availableTimesLayout.addView(layoutDineShowtimesGroupingBindingInflate2.getRoot());
                return;
            }
            if (item.getChildFinderItem() == null) {
                String id2 = item.getFinderItem().getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                if (!StringsKt.contains((CharSequence) id2, (CharSequence) DineConstants.DINING_EVENT_ENTITY_TYPE, true)) {
                    LayoutDineShowtimesGroupingBinding layoutDineShowtimesGroupingBindingInflate3 = LayoutDineShowtimesGroupingBinding.inflate(LayoutInflater.from(getBinding().getRoot().getContext()), this.availableTimesLayout, false);
                    Intrinsics.checkNotNullExpressionValue(layoutDineShowtimesGroupingBindingInflate3, "inflate(...)");
                    TextView textView3 = layoutDineShowtimesGroupingBindingInflate3.tvDineSearchShowtimeName;
                    Intrinsics.checkNotNullExpressionValue(textView3, "tvDineSearchShowtimeName");
                    ViewExtensionsKt.setAsGone(textView3);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it3 = item.getSearchResultTimeMap().values().iterator();
                    while (it3.hasNext()) {
                        arrayList2.addAll((List) it3.next());
                    }
                    CollectionsKt.sort(arrayList2);
                    populateAvailableTimesCTAs(arrayList2, item, layoutDineShowtimesGroupingBindingInflate3);
                    this.availableTimesLayout.addView(layoutDineShowtimesGroupingBindingInflate3.getRoot());
                    return;
                }
            }
            for (Map.Entry<ExplorerDiningProduct, List<SearchResultTimeModel>> entry : item.getSearchResultTimeMap().entrySet()) {
                ExplorerDiningProduct key = entry.getKey();
                List<SearchResultTimeModel> value = entry.getValue();
                LayoutDineShowtimesGroupingBinding layoutDineShowtimesGroupingBindingInflate4 = LayoutDineShowtimesGroupingBinding.inflate(LayoutInflater.from(getBinding().getRoot().getContext()), this.availableTimesLayout, false);
                Intrinsics.checkNotNullExpressionValue(layoutDineShowtimesGroupingBindingInflate4, "inflate(...)");
                TextView textView4 = layoutDineShowtimesGroupingBindingInflate4.tvDineSearchShowtimeName;
                Intrinsics.checkNotNullExpressionValue(textView4, "tvDineSearchShowtimeName");
                TextViewExtensionsKt.setTextWithVisibility(textView4, getBinding().getRoot().getContext().getString(R.string.dine_booking_search_meal_times_for_showtime, key.getName()));
                populateAvailableTimesCTAs(value, item, layoutDineShowtimesGroupingBindingInflate4);
                this.availableTimesLayout.addView(layoutDineShowtimesGroupingBindingInflate4.getRoot());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindTimeBricks$lambda$0(SearchResultCardDA searchResultCardDA, SearchResultCardRecyclerModel searchResultCardRecyclerModel, View view) {
            ActionListener actionListener = searchResultCardDA.getActionListener();
            if (actionListener != null) {
                actionListener.onViewAvailableOptionsSelected(searchResultCardRecyclerModel);
            }
        }

        private final void populateAvailableTimesCTAs(List<SearchResultTimeModel> searchResultTimeList, final SearchResultCardRecyclerModel item, LayoutDineShowtimesGroupingBinding layoutMealPeriodPerShowtime) {
            int childCount = layoutMealPeriodPerShowtime.llAvailableTimesPerShowtime.getChildCount();
            int size = searchResultTimeList.size();
            for (int i = 0; i < childCount; i++) {
                View childAt = layoutMealPeriodPerShowtime.llAvailableTimesPerShowtime.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.Button");
                Button button = (Button) childAt;
                if (i < size) {
                    SearchResultTimeModel searchResultTimeModel = searchResultTimeList.get(i);
                    Intrinsics.checkNotNullExpressionValue(searchResultTimeModel, "get(...)");
                    final SearchResultTimeModel searchResultTimeModel2 = searchResultTimeModel;
                    button.setText(searchResultTimeModel2.getFormattedTime());
                    button.setContentDescription(searchResultTimeModel2.getFormattedTime());
                    button.setVisibility(0);
                    final SearchResultCardDA searchResultCardDA = this.this$0;
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.adapter.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            SearchResultCardDA.ViewHolder.populateAvailableTimesCTAs$lambda$0(searchResultCardDA, searchResultTimeModel2, item, this, view);
                        }
                    });
                } else {
                    button.setVisibility(8);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void populateAvailableTimesCTAs$lambda$0(SearchResultCardDA searchResultCardDA, SearchResultTimeModel searchResultTimeModel, SearchResultCardRecyclerModel searchResultCardRecyclerModel, ViewHolder viewHolder, View view) {
            ActionListener actionListener = searchResultCardDA.getActionListener();
            if (actionListener != null) {
                actionListener.onResultTimeSelected(searchResultTimeModel.getProduct(), searchResultTimeModel, searchResultCardRecyclerModel, viewHolder.getAdapterPosition());
            }
        }

        public final void bind$dine_ui_release(@NotNull final SearchResultCardRecyclerModel item) {
            String strS0;
            String ancestorParkOrEmpty;
            String ancestorLandOrEmpty;
            Intrinsics.checkNotNullParameter(item, "item");
            x finderItem = item.getFinderItem();
            ViewExtensionsKt.setAsVisible(this.availableTimesLayout);
            this.restaurantOrPackageName.setText(finderItem.getName());
            if (item.getChildFinderItem() != null) {
                TextViewExtensionsKt.setTextWithVisibility(this.restaurantNameForPackage, item.getChildFinderItem().getName());
                strS0 = item.getChildFinderItem().S0();
            } else {
                ViewExtensionsKt.setAsGone(this.restaurantNameForPackage);
                strS0 = finderItem.S0();
            }
            this.defaultImage.setVisibility(0);
            DineViewUtils.loadPlaceHolderImage(finderItem.E1(getBinding().getRoot().getContext()), getBinding().getRoot().getContext(), this.defaultImage);
            if (!y.b(strS0)) {
                DineViewUtils.loadRoundedImageFromUrl(strS0, getBinding().getRoot().getContext(), this.reservationImage, this.defaultImage);
            }
            if (Intrinsics.areEqual(item.getShowViewAvailableOptionsCTA(), Boolean.TRUE)) {
                String id = item.getFinderItem().getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                if (StringsKt.contains((CharSequence) id, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true)) {
                    TextViewExtensionsKt.setTextWithVisibility(this.restaurantPark, FinderItemUtils.getAncestorParkOrEmpty(finderItem));
                    TextViewExtensionsKt.setTextWithVisibility(this.restaurantLocation, FinderItemUtils.getAncestorLandOrEmpty(finderItem));
                } else {
                    ViewExtensionsKt.setAsGone(this.restaurantPark);
                    this.restaurantLocation.setText(getBinding().getRoot().getContext().getString(R.string.dine_booking_search_various_locations));
                }
                ViewExtensionsKt.setAsGone(this.adultPrice);
                ViewExtensionsKt.setAsGone(this.childPrice);
            } else {
                TextView textView = this.restaurantPark;
                x childFinderItem = item.getChildFinderItem();
                if (childFinderItem == null || (ancestorParkOrEmpty = FinderItemUtils.getAncestorParkOrEmpty(childFinderItem)) == null) {
                    ancestorParkOrEmpty = FinderItemUtils.getAncestorParkOrEmpty(finderItem);
                }
                TextViewExtensionsKt.setTextWithVisibility(textView, ancestorParkOrEmpty);
                TextView textView2 = this.restaurantLocation;
                x childFinderItem2 = item.getChildFinderItem();
                if (childFinderItem2 == null || (ancestorLandOrEmpty = FinderItemUtils.getAncestorLandOrEmpty(childFinderItem2)) == null) {
                    ancestorLandOrEmpty = FinderItemUtils.getAncestorLandOrEmpty(finderItem);
                }
                TextViewExtensionsKt.setTextWithVisibility(textView2, ancestorLandOrEmpty);
                String adultPrice = item.getAdultPrice();
                if (adultPrice != null) {
                    TextView textView3 = this.adultPrice;
                    Context context = getBinding().getRoot().getContext();
                    int i = R.string.dine_booking_search_price_range_label;
                    String string = getBinding().getRoot().getContext().getString(R.string.dine_booking_search_per_adult_label);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = context.getString(i, StringExtensionsKt.removeParenthesis(StringsKt.replace$default(adultPrice, string, "", false, 4, (Object) null)));
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    TextViewExtensionsKt.setTextWithVisibility(textView3, StringsKt.replace$default(string2, "to", StringUtils.DASH_SYMBOL, false, 4, (Object) null));
                    ViewExtensionsKt.setAsVisible(this.taxAndGratuityFooter);
                } else {
                    ViewExtensionsKt.setAsGone(this.adultPrice);
                }
                String childPrice = item.getChildPrice();
                if (childPrice != null) {
                    TextViewExtensionsKt.setTextWithVisibility(this.childPrice, getBinding().getRoot().getContext().getString(R.string.dine_booking_search_children_price_label, childPrice));
                } else {
                    ViewExtensionsKt.setAsGone(this.childPrice);
                }
            }
            if (item.getShowProgress()) {
                getBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.adapter.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SearchResultCardDA.ViewHolder.bind$lambda$2(view);
                    }
                });
                ViewExtensionsKt.setAsVisible(this.availableTimesLoader);
                ViewExtensionsKt.setAsGone(this.availableTimesLayout);
                ViewExtensionsKt.setAsGone(this.viewAvailableOptionsButton);
            } else {
                CardView root = getBinding().getRoot();
                final SearchResultCardDA searchResultCardDA = this.this$0;
                root.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.adapter.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SearchResultCardDA.ViewHolder.bind$lambda$3(searchResultCardDA, item, this, view);
                    }
                });
                ViewExtensionsKt.setAsGone(this.availableTimesLoader);
                bindTimeBricks(item);
            }
            this.resultCardOpaqueLayer.setVisibility(item.getEnabled() ? 8 : 0);
        }
    }

    @Inject
    public SearchResultCardDA(@Nullable ActionListener actionListener) {
        this.actionListener = actionListener;
    }

    @Nullable
    public final ActionListener getActionListener() {
        return this.actionListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@Nullable ViewGroup parent) {
        Intrinsics.checkNotNull(parent);
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@Nullable ViewHolder holder, @Nullable SearchResultCardRecyclerModel item) {
        if (item == null || holder == null) {
            return;
        }
        holder.bind$dine_ui_release(item);
    }
}

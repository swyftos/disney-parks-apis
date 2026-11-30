package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.TextViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiSeatingAreaCategoryItemBinding;
import com.disney.wdpro.facility.model.Facility;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000  2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003 !\"B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\u00192\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaWrapper;", "seatingAreaWrapper", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA$ActionListener;", "seatingAreaCategoryListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaWrapper;Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA$ActionListener;)V", "Landroid/content/Context;", "context", "", AnalyticsContextData.KEY_PRICE, "", "isEnabled", "Landroid/text/SpannableString;", "formatPricePerGuest", "(Landroid/content/Context;Ljava/lang/String;Z)Landroid/text/SpannableString;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaWrapper;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA$ActionListener;", "getSeatingAreaCategoryListener", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA$ActionListener;", "Companion", "ViewHolder", "ActionListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SeatingAreaCategoryDA implements c<ViewHolder, SeatingAreaCategoryRecyclerModel> {
    public static final int VIEW_TYPE = 1601;

    @NotNull
    private final ActionListener seatingAreaCategoryListener;

    @NotNull
    private final SeatingAreaWrapper seatingAreaWrapper;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA$ActionListener;", "", "onCategorySelected", "", "categoryId", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionListener {
        void onCategorySelected(@NotNull String categoryId);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiSeatingAreaCategoryItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA;Landroid/view/ViewGroup;)V", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSeatingAreaCategoryDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeatingAreaCategoryDA.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,132:1\n20#2:133\n1068#3:134\n1915#3:135\n1916#3:145\n540#4:136\n525#4,6:137\n221#5,2:143\n*S KotlinDebug\n*F\n+ 1 SeatingAreaCategoryDA.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA$ViewHolder\n*L\n38#1:133\n44#1:134\n44#1:135\n44#1:145\n45#1:136\n45#1:137,6\n45#1:143,2\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiSeatingAreaCategoryItemBinding> {
        final /* synthetic */ SeatingAreaCategoryDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull SeatingAreaCategoryDA seatingAreaCategoryDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = seatingAreaCategoryDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiSeatingAreaCategoryItemBinding dineUiSeatingAreaCategoryItemBindingInflate = DineUiSeatingAreaCategoryItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiSeatingAreaCategoryItemBindingInflate, "create(...)");
            super(dineUiSeatingAreaCategoryItemBindingInflate);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$3(SeatingAreaCategoryDA seatingAreaCategoryDA, SeatingAreaCategoryRecyclerModel seatingAreaCategoryRecyclerModel, View view) {
            seatingAreaCategoryDA.getSeatingAreaCategoryListener().onCategorySelected(seatingAreaCategoryRecyclerModel.getCategory());
        }

        public final void bind(@NotNull final SeatingAreaCategoryRecyclerModel item) {
            List<Facility.PricingGroup> listSortedWith;
            Intrinsics.checkNotNullParameter(item, "item");
            DineUiSeatingAreaCategoryItemBinding binding = getBinding();
            final SeatingAreaCategoryDA seatingAreaCategoryDA = this.this$0;
            DineUiSeatingAreaCategoryItemBinding dineUiSeatingAreaCategoryItemBinding = binding;
            Context context = dineUiSeatingAreaCategoryItemBinding.getRoot().getContext();
            TextView textView = dineUiSeatingAreaCategoryItemBinding.tvSeatingAreaCategoryTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "tvSeatingAreaCategoryTitle");
            TextViewExtensionsKt.setTextWithVisibility(textView, item.getCategory());
            List<Facility.PricingGroup> pricingGroups = item.getPricingGroups();
            if (pricingGroups != null && (listSortedWith = CollectionsKt.sortedWith(pricingGroups, new Comparator() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaCategoryDA$ViewHolder$bind$lambda$0$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((Facility.PricingGroup) t).getIdentifier(), ((Facility.PricingGroup) t2).getIdentifier());
                }
            })) != null) {
                for (Facility.PricingGroup pricingGroup : listSortedWith) {
                    Map<String, String> prices = item.getPrices();
                    if (prices != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, String> entry : prices.entrySet()) {
                            if (Intrinsics.areEqual(pricingGroup.getIdentifier(), entry.getKey()) && !StringsKt.isBlank(entry.getValue())) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                            linearLayout.setOrientation(0);
                            linearLayout.setFocusable(true);
                            linearLayout.setFocusableInTouchMode(true);
                            ViewExtensionsKt.setImportantForAccessibilityYes(linearLayout);
                            TextView textView2 = new TextView(context);
                            textView2.setText(pricingGroup.getText());
                            textView2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
                            ViewExtensionsKt.setImportantForAccessibilityNo(textView2);
                            if (item.getIsAvailable()) {
                                textView2.setTextAppearance(R.style.sb_B3N);
                            } else {
                                textView2.setTextAppearance(R.style.sb_B3G);
                            }
                            TextView textView3 = new TextView(context);
                            Intrinsics.checkNotNull(context);
                            textView3.setText(seatingAreaCategoryDA.formatPricePerGuest(context, (String) entry2.getValue(), item.getIsAvailable()));
                            textView3.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                            ViewExtensionsKt.setImportantForAccessibilityNo(textView3);
                            if (item.getIsAvailable()) {
                                textView3.setTextAppearance(R.style.sb_B3N);
                            } else {
                                textView3.setTextAppearance(R.style.sb_B3G);
                            }
                            linearLayout.addView(textView2);
                            linearLayout.addView(textView3);
                            dineUiSeatingAreaCategoryItemBinding.groupSeatingAreaCategory.addView(linearLayout);
                        }
                    }
                }
            }
            TextView textView4 = dineUiSeatingAreaCategoryItemBinding.tvSeatingAreaCategoryInfo;
            Intrinsics.checkNotNullExpressionValue(textView4, "tvSeatingAreaCategoryInfo");
            TextViewExtensionsKt.setTextWithVisibility(textView4, item.getInfo());
            if (!item.getIsAvailable()) {
                dineUiSeatingAreaCategoryItemBinding.tvSeatingAreaCategoryUnavailable.setText(seatingAreaCategoryDA.seatingAreaWrapper.categoryButtonUnavailableText());
                dineUiSeatingAreaCategoryItemBinding.btnSeatingAreaCategorySelect.setVisibility(4);
                dineUiSeatingAreaCategoryItemBinding.tvSeatingAreaCategoryUnavailable.setVisibility(0);
                dineUiSeatingAreaCategoryItemBinding.tvSeatingAreaCategoryTitle.setTextAppearance(R.style.sb_B1G);
                dineUiSeatingAreaCategoryItemBinding.tvSeatingAreaCategoryInfo.setTextAppearance(R.style.sb_B3G);
                return;
            }
            dineUiSeatingAreaCategoryItemBinding.btnSeatingAreaCategorySelect.setText(seatingAreaCategoryDA.seatingAreaWrapper.categoryButtonSelectableText());
            dineUiSeatingAreaCategoryItemBinding.btnSeatingAreaCategorySelect.setVisibility(0);
            dineUiSeatingAreaCategoryItemBinding.tvSeatingAreaCategoryUnavailable.setVisibility(4);
            TextView textView5 = dineUiSeatingAreaCategoryItemBinding.tvSeatingAreaCategoryTitle;
            textView5.setTextAppearance(R.style.sb_B1N);
            textView5.setTextColor(androidx.core.content.a.getColor(context, R.color.generic_dine_text));
            if (item.getIsEligible()) {
                dineUiSeatingAreaCategoryItemBinding.tvSeatingAreaCategoryInfo.setTextAppearance(R.style.sb_B3N);
            } else {
                dineUiSeatingAreaCategoryItemBinding.tvSeatingAreaCategoryInfo.setTextAppearance(R.style.sb_H3N);
            }
            dineUiSeatingAreaCategoryItemBinding.btnSeatingAreaCategorySelect.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SeatingAreaCategoryDA.ViewHolder.bind$lambda$0$3(seatingAreaCategoryDA, item, view);
                }
            });
        }
    }

    @Inject
    public SeatingAreaCategoryDA(@NotNull SeatingAreaWrapper seatingAreaWrapper, @NotNull ActionListener actionListener) {
        Intrinsics.checkNotNullParameter(seatingAreaWrapper, "seatingAreaWrapper");
        Intrinsics.checkNotNullParameter(actionListener, "seatingAreaCategoryListener");
        this.seatingAreaWrapper = seatingAreaWrapper;
        this.seatingAreaCategoryListener = actionListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SpannableString formatPricePerGuest(Context context, String price, boolean isEnabled) {
        if (!StringsKt.startsWith$default(price, "$", false, 2, (Object) null)) {
            price = "$" + price;
        }
        SpannableString spannableString = new SpannableString(price + this.seatingAreaWrapper.getGuestPricingSuffix());
        int i = isEnabled ? R.style.sb_H3N : R.style.sb_H3G;
        int i2 = R.style.sb_C2G;
        spannableString.setSpan(new TextAppearanceSpan(context, i), 0, price.length(), 33);
        spannableString.setSpan(new TextAppearanceSpan(context, i2), price.length(), spannableString.length(), 33);
        return spannableString;
    }

    @NotNull
    public final ActionListener getSeatingAreaCategoryListener() {
        return this.seatingAreaCategoryListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull SeatingAreaCategoryRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

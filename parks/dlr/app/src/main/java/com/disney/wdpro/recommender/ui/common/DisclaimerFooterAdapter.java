package com.disney.wdpro.recommender.ui.common;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.ItineraryDisclaimerFooterBinding;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0018\u0019B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/DisclaimerFooterAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/common/DisclaimerFooterAdapter$ViewHolder;", "Lcom/disney/wdpro/recommender/ui/common/DisclaimerFooterAdapter$ViewType;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/common/DisclaimerFooterAdapter$ViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/common/DisclaimerFooterAdapter$ViewHolder;Lcom/disney/wdpro/recommender/ui/common/DisclaimerFooterAdapter$ViewType;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "ViewType", "ViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class DisclaimerFooterAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, ViewType> {
    public static final int $stable = 8;

    @Inject
    public RecommenderThemer recommenderThemer;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/DisclaimerFooterAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/ItineraryDisclaimerFooterBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItineraryDisclaimerFooterBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryDisclaimerFooterBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryDisclaimerFooterBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItineraryDisclaimerFooterBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ItineraryDisclaimerFooterBinding itineraryDisclaimerFooterBinding) {
            super(itineraryDisclaimerFooterBinding.getRoot());
            Intrinsics.checkNotNullParameter(itineraryDisclaimerFooterBinding, "binding");
            this.binding = itineraryDisclaimerFooterBinding;
        }

        @NotNull
        public final ItineraryDisclaimerFooterBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0001H\u0016J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0001H\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\tHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/DisclaimerFooterAdapter$ViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "disclaimerText", "", "<init>", "(Ljava/lang/String;)V", "getDisclaimerText", "()Ljava/lang/String;", "getViewType", "", "compareContentTo", "", "other", "isTheSameAs", "component1", "copy", "equals", "", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 0;

        @NotNull
        private final String disclaimerText;

        public ViewType(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "disclaimerText");
            this.disclaimerText = str;
        }

        public static /* synthetic */ ViewType copy$default(ViewType viewType, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = viewType.disclaimerText;
            }
            return viewType.copy(str);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDisclaimerText() {
            return this.disclaimerText;
        }

        @NotNull
        public final ViewType copy(@NotNull String disclaimerText) {
            Intrinsics.checkNotNullParameter(disclaimerText, "disclaimerText");
            return new ViewType(disclaimerText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ViewType) && Intrinsics.areEqual(this.disclaimerText, ((ViewType) other).disclaimerText);
        }

        @NotNull
        public final String getDisclaimerText() {
            return this.disclaimerText;
        }

        public int getViewType() {
            return 1038;
        }

        public int hashCode() {
            return this.disclaimerText.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof ViewType;
        }

        @NotNull
        public String toString() {
            return "ViewType(disclaimerText=" + this.disclaimerText + ")";
        }
    }

    public DisclaimerFooterAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItineraryDisclaimerFooterBinding itineraryDisclaimerFooterBindingInflate = ItineraryDisclaimerFooterBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itineraryDisclaimerFooterBindingInflate, "inflate(...)");
        return new ViewHolder(itineraryDisclaimerFooterBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        ItineraryDisclaimerFooterBinding binding = holder.getBinding();
        binding.disclaimerFooterText.setText(item.getDisclaimerText());
        binding.disclaimerFooterIcon.setText(getRecommenderThemer().getPeptasiaIcon(MerlinIconType.ItineraryRecommendationsDisclaimerFooterIcon));
        String string = getRecommenderThemer().getString(MerlinStringType.ItineraryRecommendationsDisclaimerFooterIconColor);
        if (string.length() > 0) {
            binding.disclaimerFooterIcon.setTextColor(Color.parseColor(string));
        }
        String string2 = getRecommenderThemer().getString(MerlinStringType.ItineraryRecommendationsDisclaimerFooterIconBackgroundColor);
        if (string2.length() > 0) {
            binding.disclaimerFooterIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(string2)));
        }
    }
}

package com.disney.wdpro.recommender.ui.itinerary;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.databinding.ItineraryIndicatorHeaderBinding;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryIndicatorHeaderAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryIndicatorHeaderAdapter$ItineraryIndicatorHeaderAdapterViewHolder;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryIndicatorHeaderAdapter$ItineraryIndicatorHeaderAdapterViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryIndicatorHeaderAdapter$ItineraryIndicatorHeaderAdapterViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryIndicatorHeaderAdapter$ItineraryIndicatorHeaderAdapterViewHolder;Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryIndicatorHeaderAdapter$ItineraryIndicatorHeaderAdapterViewType;)V", "Companion", "ItineraryIndicatorHeaderAdapterViewType", "ItineraryIndicatorHeaderAdapterViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ItineraryIndicatorHeaderAdapter implements com.disney.wdpro.commons.adapter.c<ItineraryIndicatorHeaderAdapterViewHolder, ItineraryIndicatorHeaderAdapterViewType> {
    public static final int $stable = 0;
    public static final int ITINERARY_INDICATOR_HEADER_VIEW_TYPE = 1036;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryIndicatorHeaderAdapter$ItineraryIndicatorHeaderAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/ItineraryIndicatorHeaderBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItineraryIndicatorHeaderBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryIndicatorHeaderBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryIndicatorHeaderBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ItineraryIndicatorHeaderAdapterViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItineraryIndicatorHeaderBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItineraryIndicatorHeaderAdapterViewHolder(@NotNull ItineraryIndicatorHeaderBinding itineraryIndicatorHeaderBinding) {
            super(itineraryIndicatorHeaderBinding.getRoot());
            Intrinsics.checkNotNullParameter(itineraryIndicatorHeaderBinding, "binding");
            this.binding = itineraryIndicatorHeaderBinding;
        }

        @NotNull
        public final ItineraryIndicatorHeaderBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001H\u0016J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001H\u0016J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0011HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006 "}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryIndicatorHeaderAdapter$ItineraryIndicatorHeaderAdapterViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "header", "", "description", "icon", "iconColor", "iconBackgroundColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "getDescription", "getIcon", "getIconColor", "getIconBackgroundColor", "getViewType", "", "compareContentTo", "", "other", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ItineraryIndicatorHeaderAdapterViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 0;

        @NotNull
        private final String description;

        @NotNull
        private final String header;

        @NotNull
        private final String icon;

        @NotNull
        private final String iconBackgroundColor;

        @NotNull
        private final String iconColor;

        public ItineraryIndicatorHeaderAdapterViewType(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "header");
            Intrinsics.checkNotNullParameter(str2, "description");
            Intrinsics.checkNotNullParameter(str3, "icon");
            Intrinsics.checkNotNullParameter(str4, "iconColor");
            Intrinsics.checkNotNullParameter(str5, "iconBackgroundColor");
            this.header = str;
            this.description = str2;
            this.icon = str3;
            this.iconColor = str4;
            this.iconBackgroundColor = str5;
        }

        public static /* synthetic */ ItineraryIndicatorHeaderAdapterViewType copy$default(ItineraryIndicatorHeaderAdapterViewType itineraryIndicatorHeaderAdapterViewType, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = itineraryIndicatorHeaderAdapterViewType.header;
            }
            if ((i & 2) != 0) {
                str2 = itineraryIndicatorHeaderAdapterViewType.description;
            }
            if ((i & 4) != 0) {
                str3 = itineraryIndicatorHeaderAdapterViewType.icon;
            }
            if ((i & 8) != 0) {
                str4 = itineraryIndicatorHeaderAdapterViewType.iconColor;
            }
            if ((i & 16) != 0) {
                str5 = itineraryIndicatorHeaderAdapterViewType.iconBackgroundColor;
            }
            String str6 = str5;
            String str7 = str3;
            return itineraryIndicatorHeaderAdapterViewType.copy(str, str2, str7, str4, str6);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(other, this);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getIconColor() {
            return this.iconColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getIconBackgroundColor() {
            return this.iconBackgroundColor;
        }

        @NotNull
        public final ItineraryIndicatorHeaderAdapterViewType copy(@NotNull String header, @NotNull String description, @NotNull String icon, @NotNull String iconColor, @NotNull String iconBackgroundColor) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(iconColor, "iconColor");
            Intrinsics.checkNotNullParameter(iconBackgroundColor, "iconBackgroundColor");
            return new ItineraryIndicatorHeaderAdapterViewType(header, description, icon, iconColor, iconBackgroundColor);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItineraryIndicatorHeaderAdapterViewType)) {
                return false;
            }
            ItineraryIndicatorHeaderAdapterViewType itineraryIndicatorHeaderAdapterViewType = (ItineraryIndicatorHeaderAdapterViewType) other;
            return Intrinsics.areEqual(this.header, itineraryIndicatorHeaderAdapterViewType.header) && Intrinsics.areEqual(this.description, itineraryIndicatorHeaderAdapterViewType.description) && Intrinsics.areEqual(this.icon, itineraryIndicatorHeaderAdapterViewType.icon) && Intrinsics.areEqual(this.iconColor, itineraryIndicatorHeaderAdapterViewType.iconColor) && Intrinsics.areEqual(this.iconBackgroundColor, itineraryIndicatorHeaderAdapterViewType.iconBackgroundColor);
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getHeader() {
            return this.header;
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getIconBackgroundColor() {
            return this.iconBackgroundColor;
        }

        @NotNull
        public final String getIconColor() {
            return this.iconColor;
        }

        public int getViewType() {
            return ItineraryIndicatorHeaderAdapter.ITINERARY_INDICATOR_HEADER_VIEW_TYPE;
        }

        public int hashCode() {
            return (((((((this.header.hashCode() * 31) + this.description.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.iconColor.hashCode()) * 31) + this.iconBackgroundColor.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof ItineraryIndicatorHeaderAdapterViewType;
        }

        @NotNull
        public String toString() {
            return "ItineraryIndicatorHeaderAdapterViewType(header=" + this.header + ", description=" + this.description + ", icon=" + this.icon + ", iconColor=" + this.iconColor + ", iconBackgroundColor=" + this.iconBackgroundColor + ")";
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ItineraryIndicatorHeaderAdapterViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItineraryIndicatorHeaderBinding itineraryIndicatorHeaderBindingInflate = ItineraryIndicatorHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itineraryIndicatorHeaderBindingInflate, "inflate(...)");
        return new ItineraryIndicatorHeaderAdapterViewHolder(itineraryIndicatorHeaderBindingInflate);
    }

    public void onBindViewHolder(@NotNull ItineraryIndicatorHeaderAdapterViewHolder holder, @NotNull ItineraryIndicatorHeaderAdapterViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        ItineraryIndicatorHeaderBinding binding = holder.getBinding();
        binding.itineraryIndicatorIcon.setText(item.getIcon());
        binding.itineraryIndicatorIcon.setTextColor(Color.parseColor(item.getIconColor()));
        binding.itineraryIndicatorIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(item.getIconBackgroundColor())));
        binding.itineraryIndicatorHeaderText.setText(item.getHeader());
        binding.itineraryIndicatorDescriptionText.setText(item.getDescription());
        com.disney.wdpro.support.util.b.z(binding.itineraryIndicatorHeader, new String[]{binding.itineraryIndicatorHeaderText.getText().toString(), binding.itineraryIndicatorDescriptionText.getText().toString()});
    }
}
